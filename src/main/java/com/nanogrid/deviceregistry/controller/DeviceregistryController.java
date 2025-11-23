package com.nanogrid.deviceregistry.controller;

import org.springframework.web.bind.annotation.*;
import com.nanogrid.deviceregistry.client.EdgeproxyClient;
@RestController
@RequestMapping("/v2")
public class DeviceregistryController {
    private final EdgeproxyClient edgeproxyClient;
    public DeviceregistryController(EdgeproxyClient edgeproxyClient) {
        this.edgeproxyClient = edgeproxyClient;
    }

    @GetMapping("/{id}")
    public String getDeviceregistry(@PathVariable String id) {
        String edgeproxyData = edgeproxyClient.fetchEdgeproxy(id);        return "{"broken":true,"id":"" + id + ""}";
    }
}
