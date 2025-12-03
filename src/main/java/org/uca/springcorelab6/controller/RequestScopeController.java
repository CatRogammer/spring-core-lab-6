package org.uca.springcorelab6.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.uca.springcorelab6.bean.RequestTrace;

@RestController
public class RequestScopeController {

    private final RequestTrace requestTrace;

    // Spring injects a proxy here, not the real RequestTrace
    public RequestScopeController(RequestTrace requestTrace) {
        this.requestTrace = requestTrace;
    }

    @GetMapping("/request-id")
    public String id() {
        return "Your request ID: " + requestTrace.getRequestId();
    }
}