package me.sigom.restapp;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServer;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.List;

public class MainVerticle extends AbstractVerticle {


    @Override
    public void start() {
        // Create an HTTP server
        HttpServer server = vertx.createHttpServer();

        // Create a router to handle the HTTP requests
        Router router = Router.router(vertx);

        // Define the route for the root path
        router.get("/").handler(this::handleRoot);
        router.get("/q/health").handler(this::checkHealth);
        // Start the server and listen on port 8080
        server.requestHandler(router).listen(8080);
    }

    private void handleRoot(RoutingContext routingContext) {
        HttpServerResponse response = routingContext.response();

        // Set the content type header
        response.putHeader("Content-Type", "text/html");

        // Send HTML content as the response
        response.end("<html><body style='background-color:rgb(129, 203, 205);'>" +
                "<h1>Welcome to Publix - Vertx Pipeline - trigger Demo</h1>" +
                "<p>Learn technology through practical, real-world demo</p>" +
                "<h2>Pipelines - webhook - triggers - listeners </h2>" +
                "<p>City of Lakeland , Florida 2027</p></body></html>");
    }

    private void checkHealth(RoutingContext ctx) {
        String appVersion = System.getenv().getOrDefault("APP_VERSION", "4.0.0");
        String appManifest = System.getenv().getOrDefault("APP_MANIFEST", "My Company Inc.");

        List<JsonObject> items = new ArrayList<>();
        JsonObject component = new JsonObject();
        component.put("status", "healthy");
        component.put("DB", "OK");
        component.put("Property of", appManifest);
        component.put("Version", appVersion);
        items.add(component);
        ctx.response()
                .putHeader("content-type", "application/json")
                .end(new JsonArray(items).encode());
    }
    public static void main(String[] args) {
        Vertx vertx = Vertx.vertx();
        vertx.deployVerticle(new MainVerticle());
    }
}
