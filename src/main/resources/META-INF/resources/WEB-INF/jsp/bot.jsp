<%@ include file="common/header.jspf" %>
<%@ include file="common/navigation.jspf" %>

<div class="container">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <div>
            <h1 class="mb-0">Bot R-Learning Telemetry</h1>
            <small class="text-muted">STOMP Topic: <code>/topic/bot-telemetry</code></small>
        </div>
        <div class="d-flex align-items-center gap-2">
            <span id="connection-status" class="badge bg-secondary">Disconnected</span>
            <button id="clear-charts-btn" type="button" class="btn btn-outline-secondary btn-sm">Clear Charts</button>
        </div>
    </div>

    <div class="card mb-4">
        <div class="card-body py-2">
            <div class="row text-center g-2 small">
                <div class="col"><strong>Step</strong><div id="val-step">-</div></div>
                <div class="col"><strong>State</strong><div id="val-state">-</div></div>
                <div class="col"><strong>Action</strong><div id="val-action">-</div></div>
                <div class="col"><strong>Reward</strong><div id="val-reward">-</div></div>
                <div class="col"><strong>Avg Reward (100)</strong><div id="val-avg-reward">-</div></div>
                <div class="col"><strong>Eps%</strong><div id="val-epsilon">-</div></div>
                <div class="col"><strong>Dist(cm)</strong><div id="val-dist">-</div></div>
                <div class="col"><strong>Light</strong><div id="val-light">-</div></div>
                <div class="col"><strong>Touch</strong><div id="val-touch">-</div></div>
                <div class="col"><strong>Sound</strong><div id="val-sound">-</div></div>
                <div class="col"><strong>Tacho_B</strong><div id="val-tacho-b">-</div></div>
                <div class="col"><strong>Tacho_C</strong><div id="val-tacho-c">-</div></div>
            </div>
        </div>
    </div>

    <div class="row g-4 mb-4">
        <div class="col-12">
            <h5>Rolling Average Reward (Learning Curve &mdash; 100-step window)</h5>
            <div style="height:260px;">
                <canvas id="rollingRewardChart"></canvas>
            </div>
        </div>
    </div>

    <div class="row g-4 mb-4">
        <div class="col-md-4">
            <h5>Reward vs. Step</h5>
            <div style="height:250px;">
                <canvas id="rewardChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>Epsilon (%) vs. Step</h5>
            <div style="height:250px;">
                <canvas id="epsilonChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>State vs. Step</h5>
            <div style="height:250px;">
                <canvas id="stateChart"></canvas>
            </div>
        </div>
    </div>

    <div class="row g-4 mb-4">
        <div class="col-md-4">
            <h5>Action vs. Step</h5>
            <div style="height:250px;">
                <canvas id="actionChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>Distance (cm) vs. Step</h5>
            <div style="height:250px;">
                <canvas id="distChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>Light vs. Step</h5>
            <div style="height:250px;">
                <canvas id="lightChart"></canvas>
            </div>
        </div>
    </div>

    <div class="row g-4 mb-4">
        <div class="col-md-4">
            <h5>Touch vs. Step</h5>
            <div style="height:250px;">
                <canvas id="touchChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>Sound vs. Step</h5>
            <div style="height:250px;">
                <canvas id="soundChart"></canvas>
            </div>
        </div>
        <div class="col-md-4">
            <h5>Tacho_B &amp; Tacho_C vs. Step</h5>
            <div style="height:250px;">
                <canvas id="tachoChart"></canvas>
            </div>
        </div>
    </div>
</div>

<script type="text/javascript">
    var stompClient = null;
    const maxDataPoints = 500;
    const rewardWindowSize = 100;

    var stepLabels = [];
    var rewardData = [];
    var rollingRewardData = [];
    var rewardWindow = [];
    var rewardWindowSum = 0;
    var epsilonData = [];
    var stateData = [];
    var actionData = [];
    var distData = [];
    var lightData = [];
    var touchData = [];
    var soundData = [];
    var tachoBData = [];
    var tachoCData = [];

    var rollingRewardChartInstance;
    var rewardChartInstance;
    var epsilonChartInstance;
    var stateChartInstance;
    var actionChartInstance;
    var distChartInstance;
    var lightChartInstance;
    var touchChartInstance;
    var soundChartInstance;
    var tachoChartInstance;

    function setConnectionStatus(connected) {
        var badge = $("#connection-status");
        if (connected) {
            badge.removeClass("bg-secondary bg-danger").addClass("bg-success").text("Connected");
        } else {
            badge.removeClass("bg-success").addClass("bg-danger").text("Disconnected");
        }
    }

    function connect() {
        var socket = new SockJS('/bot-telemetry');
        stompClient = Stomp.over(socket);
        stompClient.connect({}, function (frame) {
            console.log('Connected: ' + frame);
            setConnectionStatus(true);
            stompClient.subscribe('/topic/bot-telemetry', function (update) {
                handleTelemetry(update.body);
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

    function createSingleLineChart(chartId, label, dataArray, borderColor, optionsConfig) {
        var ctx = document.getElementById(chartId).getContext('2d');
        var yOptions = Object.assign({
            display: true,
            title: {
                display: true,
                text: label
            }
        }, (optionsConfig && optionsConfig.yScale) || {});

        return new Chart(ctx, {
            type: 'line',
            data: {
                labels: stepLabels,
                datasets: [{
                    label: label,
                    data: dataArray,
                    borderColor: borderColor,
                    backgroundColor: borderColor,
                    borderWidth: 1.5,
                    pointRadius: 1.5,
                    stepped: !!(optionsConfig && optionsConfig.stepped),
                    fill: false
                }]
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
                            text: 'Step'
                        }
                    },
                    y: yOptions
                }
            }
        });
    }

    function createTachoChart() {
        var ctx = document.getElementById('tachoChart').getContext('2d');
        return new Chart(ctx, {
            type: 'line',
            data: {
                labels: stepLabels,
                datasets: [
                    {
                        label: 'Tacho_B',
                        data: tachoBData,
                        borderColor: 'rgba(54, 162, 235, 1)',
                        backgroundColor: 'rgba(54, 162, 235, 1)',
                        borderWidth: 1.5,
                        pointRadius: 1.5,
                        fill: false
                    },
                    {
                        label: 'Tacho_C',
                        data: tachoCData,
                        borderColor: 'rgba(255, 99, 132, 1)',
                        backgroundColor: 'rgba(255, 99, 132, 1)',
                        borderWidth: 1.5,
                        pointRadius: 1.5,
                        fill: false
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
                            text: 'Step'
                        }
                    },
                    y: {
                        display: true,
                        title: {
                            display: true,
                            text: 'Tachometer'
                        }
                    }
                }
            }
        });
    }

    function initCharts() {
        rollingRewardChartInstance = createSingleLineChart('rollingRewardChart', 'Avg Reward (100 steps)', rollingRewardData, 'rgba(40, 167, 69, 1)');
        rewardChartInstance = createSingleLineChart('rewardChart', 'Reward', rewardData, 'rgba(75, 192, 192, 1)');
        epsilonChartInstance = createSingleLineChart('epsilonChart', 'Eps%', epsilonData, 'rgba(153, 102, 255, 1)', {
            yScale: { min: 0, suggestedMax: 1 }
        });
        stateChartInstance = createSingleLineChart('stateChart', 'State', stateData, 'rgba(54, 162, 235, 1)', {
            stepped: true
        });
        actionChartInstance = createSingleLineChart('actionChart', 'Action', actionData, 'rgba(255, 159, 64, 1)', {
            stepped: true
        });
        distChartInstance = createSingleLineChart('distChart', 'Dist(cm)', distData, 'rgba(255, 99, 132, 1)', {
            yScale: { min: 0 }
        });
        lightChartInstance = createSingleLineChart('lightChart', 'Light', lightData, 'rgba(255, 205, 86, 1)', {
            yScale: { min: 0 }
        });
        touchChartInstance = createSingleLineChart('touchChart', 'Touch', touchData, 'rgba(201, 203, 207, 1)', {
            stepped: true,
            yScale: { min: 0, suggestedMax: 1 }
        });
        soundChartInstance = createSingleLineChart('soundChart', 'Sound', soundData, 'rgba(75, 192, 75, 1)', {
            yScale: { min: 0 }
        });
        tachoChartInstance = createTachoChart();
    }

    function updateAllCharts() {
        rollingRewardChartInstance.update('none');
        rewardChartInstance.update('none');
        epsilonChartInstance.update('none');
        stateChartInstance.update('none');
        actionChartInstance.update('none');
        distChartInstance.update('none');
        lightChartInstance.update('none');
        touchChartInstance.update('none');
        soundChartInstance.update('none');
        tachoChartInstance.update('none');
    }

    function updateSummary(data, avgReward) {
        $("#val-step").text(data["Step"]);
        $("#val-state").text(data["State"]);
        $("#val-action").text(data["Action"]);
        $("#val-reward").text(Number(data["Reward"]).toFixed(2));
        $("#val-avg-reward").text(avgReward.toFixed(2));
        $("#val-epsilon").text(Number(data["Eps%"]).toFixed(4));
        $("#val-dist").text(data["Dist(cm)"]);
        $("#val-light").text(data["Light"]);
        $("#val-touch").text(data["Touch"]);
        $("#val-sound").text(data["Sound"]);
        $("#val-tacho-b").text(data["Tacho_B"]);
        $("#val-tacho-c").text(data["Tacho_C"]);
    }

    function handleTelemetry(message) {
        var data = JSON.parse(message);
        var reward = Number(data["Reward"]);

        rewardWindow.push(reward);
        rewardWindowSum += reward;
        if (rewardWindow.length > rewardWindowSize) {
            rewardWindowSum -= rewardWindow.shift();
        }
        var avgReward = rewardWindowSum / rewardWindow.length;

        stepLabels.push(data["Step"]);
        rewardData.push(reward);
        rollingRewardData.push(avgReward);
        epsilonData.push(data["Eps%"]);
        stateData.push(data["State"]);
        actionData.push(data["Action"]);
        distData.push(data["Dist(cm)"]);
        lightData.push(data["Light"]);
        touchData.push(data["Touch"]);
        soundData.push(data["Sound"]);
        tachoBData.push(data["Tacho_B"]);
        tachoCData.push(data["Tacho_C"]);

        if (stepLabels.length > maxDataPoints) {
            stepLabels.shift();
            rewardData.shift();
            rollingRewardData.shift();
            epsilonData.shift();
            stateData.shift();
            actionData.shift();
            distData.shift();
            lightData.shift();
            touchData.shift();
            soundData.shift();
            tachoBData.shift();
            tachoCData.shift();
        }

        updateSummary(data, avgReward);
        updateAllCharts();
    }

    function clearCharts() {
        stepLabels.length = 0;
        rewardData.length = 0;
        rollingRewardData.length = 0;
        rewardWindow.length = 0;
        rewardWindowSum = 0;
        epsilonData.length = 0;
        stateData.length = 0;
        actionData.length = 0;
        distData.length = 0;
        lightData.length = 0;
        touchData.length = 0;
        soundData.length = 0;
        tachoBData.length = 0;
        tachoCData.length = 0;

        $("#val-step, #val-state, #val-action, #val-reward, #val-avg-reward, #val-epsilon, #val-dist, #val-light, #val-touch, #val-sound, #val-tacho-b, #val-tacho-c").text("-");
        updateAllCharts();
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
