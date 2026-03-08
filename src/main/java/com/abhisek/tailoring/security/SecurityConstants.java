package com.abhisek.tailoring.security;

import java.util.List;

public class SecurityConstants {

    public static final List<String> PERMITTED_URLS_WITHOUT_AUTH =
            List.of("/api/customer/create","/api/worker/create","/api/owner/create","/api/auth/login");
}
