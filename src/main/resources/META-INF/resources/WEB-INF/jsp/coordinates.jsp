<%@ include file="common/header.jspf" %>
<%@ include file="common/navigation.jspf" %>

<div class="container">
    <h1>Real-Time Coordinates</h1>
    <p>Received Coordinates: <span id="coordinates-display"></span></p>

    <div class="row">
        <div class="col-md-4">
            <h3>Latitude vs. Timestamp</h3>
            <div style="height:250px;"> <!-- Wrapper div with fixed height -->
                <canvas id="latitudeChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h3>Longitude vs. Timestamp</h3>
            <div style="height:250px;"> <!-- Wrapper div with fixed height -->
                <canvas id="longitudeChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h3>Altitude vs. Timestamp</h3>
            <div style="height:250px;"> <!-- Wrapper div with fixed height -->
                <canvas id="altitudeChart"></canvas>
            </div>
        </div>
    </div>
</div>

<script type="text/javascript">
    var stompClient = null;

    // Data arrays for each chart
    var latitudeData = [];
    var longitudeData = [];
    var altitudeData = [];
    var timestampData = []; // Shared timestamp data for all charts

    // Chart instances
    var latitudeChartInstance;
    var longitudeChartInstance;
    var altitudeChartInstance;

    function connect() {
        var host = "localhost";
        var port = "8080";
        var socket = new SockJS('http://' + host + ':' + port + '/location-gps');
        stompClient = Stomp.over(socket);
        stompClient.connect({}, function (frame) {
            console.log('Connected: ' + frame);
            stompClient.subscribe('/topic/location-gps', function (update) {
                showCoordinates(update.body);
            });
        });
    }

    function disconnect() {
        if (stompClient !== null) {
            stompClient.disconnect();
        }
        console.log("Disconnected");
    }

    function showCoordinates(message) {
        console.log("Message: " + message);
        var location = JSON.parse(message);
        var timestamp = new Date();

        // Push new data
        latitudeData.push(location.latitude);
        longitudeData.push(location.longitude);
        altitudeData.push(location.altitude);
        timestampData.push(timestamp.toLocaleTimeString());

        // Limit the number of data points
        const maxDataPoints = 500;
        if (latitudeData.length > maxDataPoints) {
            latitudeData.shift();
            longitudeData.shift();
            altitudeData.shift();
            timestampData.shift();
        }

        updateCharts();
        $("#coordinates-display").text("Lat: " + location.latitude + ", Lon: " + location.longitude + ", Alt: " + location.altitude);
    }

    function createOrUpdateChart(chartId, label, dataArray, chartInstance, borderColor, scaleOptions) {
        var ctx = document.getElementById(chartId).getContext('2d');
        const yAxisOptions = {
            display: true,
            title: {
                display: true,
                text: label
            },
            ...scaleOptions // Merge the scale options
        };

        if (chartInstance) {
            chartInstance.data.labels = timestampData;
            chartInstance.data.datasets[0].data = dataArray;
            chartInstance.options.scales.y = yAxisOptions;
            chartInstance.update();
        } else {
            return new Chart(ctx, {
                type: 'line',
                data: {
                    labels: timestampData,
                    datasets: [{
                        label: label,
                        data: dataArray,
                        borderColor: borderColor,
                        borderWidth: 1,
                        fill: false
                    }]
                },
                options: {
                    responsive: true,
                    maintainAspectRatio: false,
                    scales: {
                        x: {
                            display: true,
                            title: {
                                display: true,
                                text: 'Timestamp'
                            }
                        },
                        y: yAxisOptions
                    }
                }
            });
        }
        return chartInstance;
    }

    function updateCharts() {
        latitudeChartInstance = createOrUpdateChart(
            'latitudeChart', 'Latitude', latitudeData, latitudeChartInstance, 'rgba(75, 192, 192, 1)',
            { min: -90, max: 90 } // Set fixed range for Latitude
        );
        longitudeChartInstance = createOrUpdateChart(
            'longitudeChart', 'Longitude', longitudeData, longitudeChartInstance, 'rgba(255, 99, 132, 1)',
            { min: -180, max: 180 } // Set fixed range for Longitude
        );
        altitudeChartInstance = createOrUpdateChart(
            'altitudeChart', 'Altitude', altitudeData, altitudeChartInstance, 'rgba(54, 162, 235, 1)',
            { min: 0, suggestedMax: 20 } // Set min and suggested max for Altitude
        );
    }

    $(document).ready(function() {
        connect();
    });

    $(window).on('beforeunload', function() {
        disconnect();
    });
</script>

<%@ include file="common/footer.jspf" %>
