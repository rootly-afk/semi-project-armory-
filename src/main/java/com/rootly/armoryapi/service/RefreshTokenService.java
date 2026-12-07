package com.rootly.armoryapi.service;

import java.util.Map;

public interface RefreshTokenService {
  Map<String, String> getTokens(String authorization, String oldRefreshToken);
}
