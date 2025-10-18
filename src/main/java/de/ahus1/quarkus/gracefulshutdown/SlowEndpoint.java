package de.ahus1.quarkus.gracefulshutdown;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.jboss.logging.Logger;

@Path("/")
public class SlowEndpoint {

    private static final Logger LOG = Logger.getLogger(SlowEndpoint.class);

    @GET
    public void slow() throws InterruptedException {
        LOG.info("Slow Endpoint start...");
        Thread.sleep(100000);
        LOG.info("... finished!");
    }

}
