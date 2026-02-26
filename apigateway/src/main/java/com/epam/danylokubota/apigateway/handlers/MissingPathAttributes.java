package com.epam.danylokubota.apigateway.handlers;

import java.util.Map;

import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.webmvc.error.DefaultErrorAttributes;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.WebRequest;

@Component
public class MissingPathAttributes extends DefaultErrorAttributes {

    @Override
    public Map<String, Object> getErrorAttributes(WebRequest webRequest, ErrorAttributeOptions options) {
        Map<String, Object> errorAttributes = super.getErrorAttributes(webRequest, options);

        Integer status = (Integer) errorAttributes.get("status");

        if (status == 404) {
            errorAttributes.put("message", "Route not found: The Gateway does not recognize this endpoint.");
        }

        return errorAttributes;
    }
}
