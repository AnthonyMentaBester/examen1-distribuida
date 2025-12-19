package org.example.servicios;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import io.vertx.ext.consul.CheckOptions;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import java.net.InetAddress;
import java.util.UUID;

@ApplicationScoped
public class PrestamosLifecycle {

    @Inject @ConfigProperty(name = "consul.host", defaultValue = "127.0.0.1") String consulHost;
    @Inject @ConfigProperty(name = "consul.port", defaultValue = "8500") Integer consulPort;
    @Inject @ConfigProperty(name = "quarkus.http.port") Integer appPort;

    private String serviceId;

    public void init(@Observes StartupEvent event, Vertx vertx) {
        try {
            ConsulClientOptions options = new ConsulClientOptions().setHost(consulHost).setPort(consulPort);
            ConsulClient client = ConsulClient.create(vertx, options);

            serviceId = UUID.randomUUID().toString();
            var ipAddress = InetAddress.getLocalHost().getHostAddress();
            var urlCheck = String.format("http://%s:%d/ping", ipAddress, appPort);

            CheckOptions checkOptions = new CheckOptions()
                    .setHttp(urlCheck)
                    .setInterval("10s")
                    .setDeregisterAfter("10s");

            ServiceOptions serviceOptions = new ServiceOptions()
                    .setName("app-prestamos")
                    .setId(serviceId)
                    .setAddress(ipAddress)
                    .setPort(appPort)
                    .setCheckOptions(checkOptions);

            client.registerService(serviceOptions)
                    .onSuccess(it -> System.out.println("Prestamos registered in Consul"))
                    .onFailure(Throwable::printStackTrace);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop(@Observes ShutdownEvent event, Vertx vertx) {
        ConsulClientOptions options = new ConsulClientOptions().setHost(consulHost).setPort(consulPort);
        ConsulClient.create(vertx, options).deregisterService(serviceId)
                .onSuccess(it -> System.out.println("Prestamos deregistered from Consul"));
    }
}