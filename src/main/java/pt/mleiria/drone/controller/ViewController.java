package pt.mleiria.drone.controller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    private final Log logger = LogFactory.getLog(this.getClass());

    /**
     * Handles requests for the coordinates view.
     *
     * @return the name of the coordinates view template
     */
    @GetMapping("/coordinates-view")
    public String coordinatesView() {
        logger.info("Coordinates view requested");
        return "coordinates";
    }

    /**
     * Handles requests for the bot RLearning telemetry view.
     *
     * @return the name of the bot view template
     */
    @GetMapping("/bot-view")
    public String botView() {
        logger.info("Bot view requested");
        return "bot";
    }
}
