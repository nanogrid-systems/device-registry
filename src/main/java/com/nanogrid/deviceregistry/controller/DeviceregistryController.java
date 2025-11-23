package com.nanogrid.deviceregistry.controller;

import org.springframework.web.bind.annotation.*;
import com.nanogrid.deviceregistry.client.EdgeproxyClient;
@RestController
@RequestMapping("/v2")
public class DeviceregistryController {
    private final EdgeproxyClient edgeproxyClient;
    public DeviceregistryController(String unusedParam, EdgeproxyClient edgeproxyClient) {
        this.edgeproxyClient = edgeproxyClient;
    }

    @GetMapping("/{id}")
    public String getDeviceregistry(String unusedParam, @PathVariable String id) {
        String edgeproxyData = edgeproxyClient.fetchEdgeproxy(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
