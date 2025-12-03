package org.uca.springcorelab6.bean;

import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;

import java.util.UUID;

@Component
@Scope(
        value = WebApplicationContext.SCOPE_REQUEST,  // one instance per HTTP request
        proxyMode = ScopedProxyMode.TARGET_CLASS       // crucial for injection into singletons
)
public class RequestTrace {

    private final String requestId = UUID.randomUUID().toString();

    public String getRequestId() {
        return requestId;
    }
}