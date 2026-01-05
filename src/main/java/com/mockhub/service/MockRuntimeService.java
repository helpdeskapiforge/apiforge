package com.mockhub.service;

import com.mockhub.entity.MockStub;
import com.mockhub.repo.MockStubRepo;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MockRuntimeService {

    private final MockStubRepo repo;

    public MockStub findMatchingStub(
            String workspaceId,
            HttpServletRequest request,
            String body
    ) {

        String actualPath = request.getRequestURI()
                .replace("/mock/" + workspaceId, "");

        List<MockStub> stubs =
                repo.findByWorkspaceIdOrderByPriorityDesc(workspaceId);

        for (MockStub stub : stubs) {

            if (!stub.getMethod().equalsIgnoreCase(request.getMethod()))
                continue;

            if (!actualPath.equals(stub.getPath()))
                continue;

            if (!matchQueryParams(stub.getQueryParams(), request.getParameterMap()))
                continue;

            if (!matchHeaders(stub.getHeaders(), request))
                continue;

            String contains = stub.getBodyContains();

            if (contains != null && !contains.isBlank()) {
                if (body == null || !body.contains(contains)) {
                    continue;
                }
            }


            if (stub.isAuthEnabled() && !checkAuth(stub, request))
                continue;

            return stub;
        }

        return null;
    }

    private boolean matchQueryParams(
            Map<String, Object> expected,
            Map<String, String[]> actual
    ) {
        if (expected == null || expected.isEmpty()) return true;
        for (String key : expected.keySet()) {
            if (!actual.containsKey(key)) return false;
        }
        return true;
    }

    private boolean matchHeaders(
            Map<String, Object> expected,
            HttpServletRequest req
    ) {
        if (expected == null || expected.isEmpty()) return true;
        for (String key : expected.keySet()) {
            String actualVal = req.getHeader(key);
            if (actualVal == null) return false;
            if (!expected.get(key).toString().equals(actualVal)) return false;
        }
        return true;
    }

    private boolean checkAuth(MockStub stub, HttpServletRequest req) {

        String value = null;

        if ("HEADER".equalsIgnoreCase(stub.getAuthLocation())) {
            value = req.getHeader(stub.getAuthKey());
        } else if ("QUERY".equalsIgnoreCase(stub.getAuthLocation())) {
            value = req.getParameter(stub.getAuthKey());
        }

        if (value == null) return false;

        switch (stub.getAuthType()) {
            case "API_KEY":
                return stub.getAuthValue().equals(value);

            case "BEARER":
                return value.equals("Bearer " + stub.getAuthValue());

            case "BASIC":
                return value.startsWith("Basic ");

            default:
                return false;
        }
    }
}
