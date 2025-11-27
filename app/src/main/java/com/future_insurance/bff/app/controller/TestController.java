package com.future_insurance.bff.app.controller;

import com.future_insurance.bff.api.web.TestApi;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class TestController implements TestApi {

    @Override
    public void healthCheck() {
        return;
    }
}
