<%@ include file="common/header.jspf" %>
<%@ include file="common/navigation.jspf" %>

<div class="container">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <div>
            <h1 class="mb-0">Drone Flight Telemetry</h1>
            <small class="text-muted">
                STOMP Topics:
                <code>/topic/drone-position</code>,
                <code>/topic/drone-attitude</code>,
                <code>/topic/drone-command-ack</code>
            </small>
        </div>
        <div class="d-flex align-items-center gap-2">
            <span id="connection-status" class="badge bg-secondary">Disconnected</span>
            <button id="clear-charts-btn" type="button" class="btn btn-outline-secondary btn-sm">Clear Charts</button>
        </div>
    </div>

    <div class="card mb-4">
        <div class="card-body py-2">
            <div class="row text-center g-2 small">
                <div class="col"><strong>Lat (&deg;)</strong><div id="val-lat">-</div></div>
                <div class="col"><strong>Lon (&deg;)</strong><div id="val-lon">-</div></div>
                <div class="col"><strong>Rel Alt (m)</strong><div id="val-rel-alt">-</div></div>
                <div class="col"><strong>AMSL Alt (m)</strong><div id="val-amsl-alt">-</div></div>
                <div class="col"><strong>Max Alt (m)</strong><div id="val-max-alt">-</div></div>
                <div class="col"><strong>Ground Spd (m/s)</strong><div id="val-ground-speed">-</div></div>
                <div class="col"><strong>Max Spd (m/s)</strong><div id="val-max-speed">-</div></div>
                <div class="col"><strong>Climb (m/s)</strong><div id="val-climb-rate">-</div></div>
                <div class="col"><strong>Heading (&deg;)</strong><div id="val-heading">-</div></div>
                <div class="col"><strong>Dist Home (m)</strong><div id="val-dist-home">-</div></div>
                <div class="col"><strong>Total Dist (m)</strong><div id="val-total-dist">-</div></div>
                <div class="col"><strong>Flight Time</strong><div id="val-flight-time">-</div></div>
            </div>
            <hr class="my-2">
            <div class="row text-center g-2 small">
                <div class="col"><strong>Roll (&deg;)</strong><div id="val-roll">-</div></div>
                <div class="col"><strong>Pitch (&deg;)</strong><div id="val-pitch">-</div></div>
                <div class="col"><strong>Yaw (&deg;)</strong><div id="val-yaw">-</div></div>
                <div class="col"><strong>Roll Rate (&deg;/s)</strong><div id="val-roll-speed">-</div></div>
                <div class="col"><strong>Pitch Rate (&deg;/s)</strong><div id="val-pitch-speed">-</div></div>
                <div class="col"><strong>Yaw Rate (&deg;/s)</strong><div id="val-yaw-speed">-</div></div>
                <div class="col"><strong>Pos / Att Pkts</strong><div id="val-packets">0 / 0</div></div>
                <div class="col-md-3"><strong>Last Command ACK</strong><div id="val-cmd-ack">-</div></div>
            </div>
        </div>
    </div>

    <div class="row g-4 mb-4">
        <div class="col-md-8">
            <h5>Altitude Profile (Relative &amp; AMSL vs. Time)</h5>
            <div style="height:260px;">
                <canvas id="altitudeChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>2D Flight Path (Lon vs. Lat)</h5>
            <div style="height:260px;">
                <canvas id="flightPathChart"></canvas>
            </div>
        </div>
    </div>

    <div class="row g-4 mb-4">
        <div class="col-md-4">
            <h5>Ground Speed &amp; Climb Rate (m/s)</h5>
            <div style="height:250px;">
                <canvas id="speedChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>Velocity Components (Vx, Vy, Vz in m/s)</h5>
            <div style="height:250px;">
                <canvas id="velocityChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>Heading (&deg;) vs. Time</h5>
            <div style="height:250px;">
                <canvas id="headingChart"></canvas>
            </div>
        </div>
    </div>

    <div class="row g-4 mb-4">
        <div class="col-md-6">
            <h5>Attitude Angles (Roll, Pitch &amp; Yaw in &deg;)</h5>
            <div style="height:250px;">
                <canvas id="attitudeChart"></canvas>
            </div>
        </div>
        <div class="col-md-6">
            <h5>Angular Rates (Roll, Pitch &amp; Yaw in &deg;/s)</h5>
            <div style="height:250px;">
                <canvas id="angularRateChart"></canvas>
            </div>
        </div>
    </div>

    <div class="row g-4 mb-4">
        <div class="col-md-4">
            <h5>Latitude (&deg;) vs. Time</h5>
            <div style="height:250px;">
                <canvas id="latitudeChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>Longitude (&deg;) vs. Time</h5>
            <div style="height:250px;">
                <canvas id="longitudeChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>Distance from Home (m) vs. Time</h5>
            <div style="height:250px;">
                <canvas id="distHomeChart"></canvas>
            </div>
        </div>
    </div>
</div>

<script type="text/javascript">
    var stompClient = null;
    const maxDataPoints = 500;
    const radToDegFactor = 180.0 / Math.PI;

    var mavResultLabels = {
        0: 'ACCEPTED',
        1: 'TEMP_REJECTED',
        2: 'DENIED',
        3: 'UNSUPPORTED',
        4: 'FAILED',
        5: 'IN_PROGRESS',
        6: 'CANCELLED'
    };

    var mavCommandLabels = {
        20: 'RTL',
        21: 'LAND',
        22: 'TAKEOFF',
        176: 'DO_SET_MODE',
        400: 'ARM_DISARM'
    };

    // Position time-series arrays
    var posLabels = [];
    var latitudeData = [];
    var longitudeData = [];
    var relAltData = [];
    var amslAltData = [];
    var groundSpeedData = [];
    var climbRateData = [];
    var vxData = [];
    var vyData = [];
    var vzData = [];
    var headingData = [];
    var distHomeData = [];
    var flightPathData = [];
    var homePointData = [];
    var currentPointData = [];

    // Attitude time-series arrays
    var attLabels = [];
    var rollData = [];
    var pitchData = [];
    var yawData = [];
    var rollSpeedData = [];
    var pitchSpeedData = [];
    var yawSpeedData = [];

    // Flight aggregate statistics
    var homePosition = null;
    var lastPosition = null;
    var firstBootMs = null;
    var maxRelAlt = null;
    var maxGroundSpeed = null;
    var totalDistMeters = 0;
    var posPacketCount = 0;
    var attPacketCount = 0;

    // Chart instances
    var altitudeChartInstance;
    var flightPathChartInstance;
    var speedChartInstance;
    var velocityChartInstance;
    var headingChartInstance;
    var attitudeChartInstance;
    var angularRateChartInstance;
    var latitudeChartInstance;
    var longitudeChartInstance;
    var distHomeChartInstance;

    function setConnectionStatus(connected) {
        var badge = $("#connection-status");
        if (connected) {
            badge.removeClass("bg-secondary bg-danger").addClass("bg-success").text("Connected");
        } else {
            badge.removeClass("bg-success").addClass("bg-danger").text("Disconnected");
        }
    }

    function connect() {
        var socket = new SockJS('/location-gps');
        stompClient = Stomp.over(socket);
        stompClient.connect({}, function (frame) {
            console.log('Connected: ' + frame);
            setConnectionStatus(true);
            stompClient.subscribe('/topic/drone-position', function (update) {
                handlePositionTelemetry(update.body);
            });
            stompClient.subscribe('/topic/drone-attitude', function (update) {
                handleAttitudeTelemetry(update.body);
            });
            stompClient.subscribe('/topic/drone-command-ack', function (update) {
                handleCommandAck(update.body);
            });
        }, function (error) {
            console.error('WebSocket error:', error);
            setConnectionStatus(false);
        });
    }

    function disconnect() {
        if (stompClient !== null) {
            stompClient.disconnect();
        }
        setConnectionStatus(false);
        console.log("Disconnected");
    }

    function haversineMeters(lat1, lon1, lat2, lon2) {
        var R = 6371000.0;
        var toRad = Math.PI / 180.0;
        var dLat = (lat2 - lat1) * toRad;
        var dLon = (lon2 - lon1) * toRad;
        var a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(lat1 * toRad) * Math.cos(lat2 * toRad) *
                Math.sin(dLon / 2) * Math.sin(dLon / 2);
        var c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

    function headingToCardinal(deg) {
        var dirs = ['N', 'NE', 'E', 'SE', 'S', 'SW', 'W', 'NW'];
        var idx = Math.round(((deg % 360) / 45)) % 8;
        return dirs[idx < 0 ? idx + 8 : idx];
    }

    function formatFlightDuration(elapsedMs) {
        var totalSeconds = Math.max(0, Math.floor(elapsedMs / 1000));
        var minutes = Math.floor(totalSeconds / 60);
        var seconds = totalSeconds % 60;
        return (minutes < 10 ? '0' : '') + minutes + ':' + (seconds < 10 ? '0' : '') + seconds;
    }

    function formatTimeLabel(timeBootMs) {
        if (typeof timeBootMs === 'number' && !isNaN(timeBootMs) && timeBootMs > 0) {
            if (firstBootMs === null || timeBootMs < firstBootMs) {
                firstBootMs = timeBootMs;
            }
            return ((timeBootMs - firstBootMs) / 1000.0).toFixed(1) + 's';
        }
        return new Date().toLocaleTimeString();
    }

    function createMultiLineChart(chartId, labelsRef, datasets, yTitle, yScaleOverrides) {
        var ctx = document.getElementById(chartId).getContext('2d');
        var yOptions = Object.assign({
            display: true,
            title: {
                display: true,
                text: yTitle
            }
        }, yScaleOverrides || {});

        return new Chart(ctx, {
            type: 'line',
            data: {
                labels: labelsRef,
                datasets: datasets.map(function (ds) {
                    return Object.assign({
                        borderWidth: 1.5,
                        pointRadius: 1.5,
                        fill: false
                    }, ds);
                })
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                animation: false,
                scales: {
                    x: {
                        display: true,
                        title: {
                            display: true,
                            text: 'Time'
                        }
                    },
                    y: yOptions
                }
            }
        });
    }

    function createFlightPathChart() {
        var ctx = document.getElementById('flightPathChart').getContext('2d');
        return new Chart(ctx, {
            type: 'scatter',
            data: {
                datasets: [
                    {
                        label: 'Path',
                        data: flightPathData,
                        borderColor: 'rgba(54, 162, 235, 1)',
                        backgroundColor: 'rgba(54, 162, 235, 0.4)',
                        borderWidth: 1.5,
                        pointRadius: 1.5,
                        showLine: true,
                        fill: false
                    },
                    {
                        label: 'Home',
                        data: homePointData,
                        borderColor: 'rgba(40, 167, 69, 1)',
                        backgroundColor: 'rgba(40, 167, 69, 1)',
                        pointRadius: 5,
                        showLine: false
                    },
                    {
                        label: 'Current',
                        data: currentPointData,
                        borderColor: 'rgba(220, 53, 69, 1)',
                        backgroundColor: 'rgba(220, 53, 69, 1)',
                        pointRadius: 5,
                        showLine: false
                    }
                ]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                animation: false,
                scales: {
                    x: {
                        display: true,
                        title: {
                            display: true,
                            text: 'Longitude'
                        }
                    },
                    y: {
                        display: true,
                        title: {
                            display: true,
                            text: 'Latitude'
                        }
                    }
                }
            }
        });
    }

    function initCharts() {
        altitudeChartInstance = createMultiLineChart('altitudeChart', posLabels, [
            {
                label: 'Relative Alt (m)',
                data: relAltData,
                borderColor: 'rgba(54, 162, 235, 1)',
                backgroundColor: 'rgba(54, 162, 235, 1)'
            },
            {
                label: 'AMSL Alt (m)',
                data: amslAltData,
                borderColor: 'rgba(40, 167, 69, 1)',
                backgroundColor: 'rgba(40, 167, 69, 1)'
            }
        ], 'Altitude (m)');

        flightPathChartInstance = createFlightPathChart();

        speedChartInstance = createMultiLineChart('speedChart', posLabels, [
            {
                label: 'Ground Speed (m/s)',
                data: groundSpeedData,
                borderColor: 'rgba(75, 192, 192, 1)',
                backgroundColor: 'rgba(75, 192, 192, 1)'
            },
            {
                label: 'Climb Rate (m/s)',
                data: climbRateData,
                borderColor: 'rgba(255, 159, 64, 1)',
                backgroundColor: 'rgba(255, 159, 64, 1)'
            }
        ], 'Speed (m/s)');

        velocityChartInstance = createMultiLineChart('velocityChart', posLabels, [
            {
                label: 'Vx North (m/s)',
                data: vxData,
                borderColor: 'rgba(54, 162, 235, 1)',
                backgroundColor: 'rgba(54, 162, 235, 1)'
            },
            {
                label: 'Vy East (m/s)',
                data: vyData,
                borderColor: 'rgba(255, 99, 132, 1)',
                backgroundColor: 'rgba(255, 99, 132, 1)'
            },
            {
                label: 'Vz Down (m/s)',
                data: vzData,
                borderColor: 'rgba(153, 102, 255, 1)',
                backgroundColor: 'rgba(153, 102, 255, 1)'
            }
        ], 'Velocity (m/s)');

        headingChartInstance = createMultiLineChart('headingChart', posLabels, [
            {
                label: 'Heading (deg)',
                data: headingData,
                borderColor: 'rgba(255, 205, 86, 1)',
                backgroundColor: 'rgba(255, 205, 86, 1)'
            }
        ], 'Heading (deg)', { min: 0, max: 360 });

        attitudeChartInstance = createMultiLineChart('attitudeChart', attLabels, [
            {
                label: 'Roll (deg)',
                data: rollData,
                borderColor: 'rgba(54, 162, 235, 1)',
                backgroundColor: 'rgba(54, 162, 235, 1)'
            },
            {
                label: 'Pitch (deg)',
                data: pitchData,
                borderColor: 'rgba(255, 99, 132, 1)',
                backgroundColor: 'rgba(255, 99, 132, 1)'
            },
            {
                label: 'Yaw (deg)',
                data: yawData,
                borderColor: 'rgba(75, 192, 75, 1)',
                backgroundColor: 'rgba(75, 192, 75, 1)'
            }
        ], 'Angle (deg)');

        angularRateChartInstance = createMultiLineChart('angularRateChart', attLabels, [
            {
                label: 'Roll Rate (deg/s)',
                data: rollSpeedData,
                borderColor: 'rgba(54, 162, 235, 1)',
                backgroundColor: 'rgba(54, 162, 235, 1)'
            },
            {
                label: 'Pitch Rate (deg/s)',
                data: pitchSpeedData,
                borderColor: 'rgba(255, 99, 132, 1)',
                backgroundColor: 'rgba(255, 99, 132, 1)'
            },
            {
                label: 'Yaw Rate (deg/s)',
                data: yawSpeedData,
                borderColor: 'rgba(75, 192, 75, 1)',
                backgroundColor: 'rgba(75, 192, 75, 1)'
            }
        ], 'Rate (deg/s)');

        latitudeChartInstance = createMultiLineChart('latitudeChart', posLabels, [
            {
                label: 'Latitude (deg)',
                data: latitudeData,
                borderColor: 'rgba(75, 192, 192, 1)',
                backgroundColor: 'rgba(75, 192, 192, 1)'
            }
        ], 'Latitude (deg)');

        longitudeChartInstance = createMultiLineChart('longitudeChart', posLabels, [
            {
                label: 'Longitude (deg)',
                data: longitudeData,
                borderColor: 'rgba(255, 99, 132, 1)',
                backgroundColor: 'rgba(255, 99, 132, 1)'
            }
        ], 'Longitude (deg)');

        distHomeChartInstance = createMultiLineChart('distHomeChart', posLabels, [
            {
                label: 'Distance from Home (m)',
                data: distHomeData,
                borderColor: 'rgba(153, 102, 255, 1)',
                backgroundColor: 'rgba(153, 102, 255, 1)'
            }
        ], 'Distance (m)', { min: 0 });
    }

    function updatePositionCharts() {
        altitudeChartInstance.update('none');
        flightPathChartInstance.update('none');
        speedChartInstance.update('none');
        velocityChartInstance.update('none');
        headingChartInstance.update('none');
        latitudeChartInstance.update('none');
        longitudeChartInstance.update('none');
        distHomeChartInstance.update('none');
    }

    function updateAttitudeCharts() {
        attitudeChartInstance.update('none');
        angularRateChartInstance.update('none');
    }

    function updatePacketCounter() {
        $("#val-packets").text(posPacketCount + " / " + attPacketCount);
    }

    function handlePositionTelemetry(message) {
        var data = JSON.parse(message);
        posPacketCount += 1;

        var lat = Number(data["lat"]) / 1e7;
        var lon = Number(data["lon"]) / 1e7;
        var amslAlt = Number(data["alt"]) / 1000.0;
        var relAlt = Number(data["relative_alt"]) / 1000.0;
        var vx = Number(data["vx"]) / 100.0;
        var vy = Number(data["vy"]) / 100.0;
        var vz = Number(data["vz"]) / 100.0;
        var hdgRaw = Number(data["hdg"]);
        var heading = (isNaN(hdgRaw) || hdgRaw === 65535) ? null : (hdgRaw / 100.0);
        var timeBootMs = Number(data["time_boot_ms"]);

        var groundSpeed = Math.sqrt(vx * vx + vy * vy);
        var climbRate = -vz;

        if (maxRelAlt === null || relAlt > maxRelAlt) {
            maxRelAlt = relAlt;
        }
        if (maxGroundSpeed === null || groundSpeed > maxGroundSpeed) {
            maxGroundSpeed = groundSpeed;
        }

        var hasGpsFix = !(lat === 0 && lon === 0);
        var distFromHome = 0;
        if (hasGpsFix) {
            if (homePosition === null) {
                homePosition = { lat: lat, lon: lon };
                homePointData.length = 0;
                homePointData.push({ x: lon, y: lat });
            }
            if (lastPosition !== null) {
                totalDistMeters += haversineMeters(lastPosition.lat, lastPosition.lon, lat, lon);
            }
            distFromHome = haversineMeters(homePosition.lat, homePosition.lon, lat, lon);
            lastPosition = { lat: lat, lon: lon };

            flightPathData.push({ x: lon, y: lat });
            if (flightPathData.length > maxDataPoints) {
                flightPathData.shift();
            }
            currentPointData.length = 0;
            currentPointData.push({ x: lon, y: lat });
        }

        var label = formatTimeLabel(timeBootMs);
        posLabels.push(label);
        latitudeData.push(lat);
        longitudeData.push(lon);
        relAltData.push(relAlt);
        amslAltData.push(amslAlt);
        groundSpeedData.push(groundSpeed);
        climbRateData.push(climbRate);
        vxData.push(vx);
        vyData.push(vy);
        vzData.push(vz);
        headingData.push(heading);
        distHomeData.push(distFromHome);

        if (posLabels.length > maxDataPoints) {
            posLabels.shift();
            latitudeData.shift();
            longitudeData.shift();
            relAltData.shift();
            amslAltData.shift();
            groundSpeedData.shift();
            climbRateData.shift();
            vxData.shift();
            vyData.shift();
            vzData.shift();
            headingData.shift();
            distHomeData.shift();
        }

        $("#val-lat").text(lat.toFixed(6));
        $("#val-lon").text(lon.toFixed(6));
        $("#val-rel-alt").text(relAlt.toFixed(2));
        $("#val-amsl-alt").text(amslAlt.toFixed(2));
        $("#val-max-alt").text(maxRelAlt.toFixed(2));
        $("#val-ground-speed").text(groundSpeed.toFixed(2));
        $("#val-max-speed").text(maxGroundSpeed.toFixed(2));
        $("#val-climb-rate").text((climbRate >= 0 ? "+" : "") + climbRate.toFixed(2));
        $("#val-heading").text(heading === null ? "-" : (heading.toFixed(1) + " " + headingToCardinal(heading)));
        $("#val-dist-home").text(distFromHome.toFixed(1));
        $("#val-total-dist").text(totalDistMeters.toFixed(1));
        $("#val-flight-time").text(firstBootMs !== null && !isNaN(timeBootMs) ? formatFlightDuration(timeBootMs - firstBootMs) : "-");
        updatePacketCounter();

        updatePositionCharts();
    }

    function handleAttitudeTelemetry(message) {
        var data = JSON.parse(message);
        attPacketCount += 1;

        var rollDeg = Number(data["roll"]) * radToDegFactor;
        var pitchDeg = Number(data["pitch"]) * radToDegFactor;
        var yawDeg = Number(data["yaw"]) * radToDegFactor;
        var rollSpeedDeg = Number(data["rollspeed"]) * radToDegFactor;
        var pitchSpeedDeg = Number(data["pitchspeed"]) * radToDegFactor;
        var yawSpeedDeg = Number(data["yawspeed"]) * radToDegFactor;
        var timeBootMs = Number(data["time_boot_ms"]);

        attLabels.push(formatTimeLabel(timeBootMs));
        rollData.push(rollDeg);
        pitchData.push(pitchDeg);
        yawData.push(yawDeg);
        rollSpeedData.push(rollSpeedDeg);
        pitchSpeedData.push(pitchSpeedDeg);
        yawSpeedData.push(yawSpeedDeg);

        if (attLabels.length > maxDataPoints) {
            attLabels.shift();
            rollData.shift();
            pitchData.shift();
            yawData.shift();
            rollSpeedData.shift();
            pitchSpeedData.shift();
            yawSpeedData.shift();
        }

        $("#val-roll").text(rollDeg.toFixed(1));
        $("#val-pitch").text(pitchDeg.toFixed(1));
        $("#val-yaw").text(yawDeg.toFixed(1));
        $("#val-roll-speed").text(rollSpeedDeg.toFixed(1));
        $("#val-pitch-speed").text(pitchSpeedDeg.toFixed(1));
        $("#val-yaw-speed").text(yawSpeedDeg.toFixed(1));
        updatePacketCounter();

        updateAttitudeCharts();
    }

    function handleCommandAck(message) {
        var data = JSON.parse(message);
        var cmdId = Number(data["command"]);
        var resId = Number(data["result"]);
        var cmdLabel = mavCommandLabels[cmdId] ? (mavCommandLabels[cmdId] + " (" + cmdId + ")") : ("CMD " + cmdId);
        var resLabel = mavResultLabels[resId] || ("RESULT " + resId);
        var badgeClass = resId === 0 ? "bg-success" : (resId === 5 ? "bg-info" : "bg-danger");

        $("#val-cmd-ack").html(
            '<span class="badge ' + badgeClass + '">' + cmdLabel + ': ' + resLabel + '</span>'
        );
    }

    function clearCharts() {
        posLabels.length = 0;
        latitudeData.length = 0;
        longitudeData.length = 0;
        relAltData.length = 0;
        amslAltData.length = 0;
        groundSpeedData.length = 0;
        climbRateData.length = 0;
        vxData.length = 0;
        vyData.length = 0;
        vzData.length = 0;
        headingData.length = 0;
        distHomeData.length = 0;
        flightPathData.length = 0;
        homePointData.length = 0;
        currentPointData.length = 0;

        attLabels.length = 0;
        rollData.length = 0;
        pitchData.length = 0;
        yawData.length = 0;
        rollSpeedData.length = 0;
        pitchSpeedData.length = 0;
        yawSpeedData.length = 0;

        homePosition = null;
        lastPosition = null;
        firstBootMs = null;
        maxRelAlt = null;
        maxGroundSpeed = null;
        totalDistMeters = 0;
        posPacketCount = 0;
        attPacketCount = 0;

        $("#val-lat, #val-lon, #val-rel-alt, #val-amsl-alt, #val-max-alt, #val-ground-speed, #val-max-speed, #val-climb-rate, #val-heading, #val-dist-home, #val-total-dist, #val-flight-time, #val-roll, #val-pitch, #val-yaw, #val-roll-speed, #val-pitch-speed, #val-yaw-speed, #val-cmd-ack").text("-");
        updatePacketCounter();
        updatePositionCharts();
        updateAttitudeCharts();
    }

    $(document).ready(function () {
        initCharts();
        connect();
        $("#clear-charts-btn").on("click", clearCharts);
    });

    $(window).on('beforeunload', function () {
        disconnect();
    });
</script>

<%@ include file="common/footer.jspf" %>
