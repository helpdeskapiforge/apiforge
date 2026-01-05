package com.mockhub.controller;

import com.mockhub.entity.MockLog;
import com.mockhub.entity.MockStub;
import com.mockhub.repo.MockLogRepo;
import com.mockhub.service.MockRuntimeService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin
public class MockRuntimeController {

    private final MockRuntimeService service;
    private final MockLogRepo logRepo;

    @RequestMapping(
            value = "/mock/{workspaceId}/**",
            method = {
                    RequestMethod.GET,
                    RequestMethod.POST,
                    RequestMethod.PUT,
                    RequestMethod.PATCH,
                    RequestMethod.DELETE
            }
    )
    public ResponseEntity<?> mock(
            @PathVariable String workspaceId,
            HttpServletRequest request,
            @RequestBody(required = false) String body
    ) throws InterruptedException {

        long start = System.currentTimeMillis();

        MockStub stub = service.findMatchingStub(workspaceId, request, body);

        if (stub == null) {
            return ResponseEntity.status(404)
                    .body("{\"error\":\"No mock matched\"}");
        }

        if (stub.getDelayMs() > 0) {
            Thread.sleep(stub.getDelayMs());
        }

        String responseBody = stub.getResponseBody();
        int status = stub.getResponseStatus();

        long end = System.currentTimeMillis();

        // ✅ LOGGING (THIS IS THE CORRECT PLACE)
        MockLog log = new MockLog();
        log.setWorkspaceId(workspaceId);
        log.setStubId(stub.getId());
        log.setStubName(stub.getName());
        log.setMethod(request.getMethod());
        log.setPath(request.getRequestURI());
        log.setRequestBody(body);
        log.setResponseBody(responseBody);
        log.setResponseStatus(status);
        log.setExecutionTimeMs(end - start);

        logRepo.save(log);

        return ResponseEntity
                .status(status)
                .headers(h -> {
                    if (stub.getResponseHeaders() != null) {
                        stub.getResponseHeaders()
                                .forEach((k, v) -> h.add(k, v.toString()));
                    }
                })
                .body(responseBody);
    }
}
