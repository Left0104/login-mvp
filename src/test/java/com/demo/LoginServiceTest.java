package com.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * LoginService 的 JUnit 5 测试类。
 *
 * V1.0：覆盖 AC-1 ~ AC-4。
 * V1.1：覆盖变更 CR-01 新增的 AC-5.1、AC-5.2（图形验证码防暴力破解）。
 */
class LoginServiceTest {

    private final LoginService service = new LoginService();

    // ================= V1.0：AC-1 ~ AC-4 =================

    @Test
    @DisplayName("AC-1 正确用户名 + 正确密码 → 返回非空 Token")
    void ac1_validLogin_returnsToken() {
        String token = service.login("admin", "password123");
        assertNotNull(token);
        assertTrue(token.startsWith("TOKEN-"));
    }

    @Test
    @DisplayName("AC-2 正确用户名 + 错误密码 → 返回 null")
    void ac2_wrongPassword_returnsNull() {
        assertNull(service.login("admin", "wrongpass"));
    }

    @Test
    @DisplayName("AC-3 用户名或密码为空 → 返回 null")
    void ac3_emptyInputs_returnNull() {
        assertNull(service.login("", "password123"));
        assertNull(service.login("admin", ""));
        assertNull(service.login(null, "password123"));
        assertNull(service.login("admin", null));
        assertNull(service.login(null, null));
    }

    @Test
    @DisplayName("AC-4 用户名不存在 → 返回 null")
    void ac4_userNotFound_returnsNull() {
        assertNull(service.login("unknown_user", "password123"));
    }

    // ================= V1.1：AC-5.1 / AC-5.2 =================

    @Test
    @DisplayName("AC-5.1 正确验证码 + 正确凭证 → 返回 Token")
    void ac51_validCaptcha_returnsToken() {
        String token = service.login("admin", "password123", "8H3K");
        assertNotNull(token);
        assertTrue(token.startsWith("TOKEN-"));
    }

    @Test
    @DisplayName("AC-5.2 验证码错误或为空 → 返回 null")
    void ac52_wrongOrEmptyCaptcha_returnsNull() {
        assertNull(service.login("admin", "password123", "0000"));
        assertNull(service.login("admin", "password123", ""));
        assertNull(service.login("admin", "password123", (String) null));
    }

    @Test
    @DisplayName("AC-5.2 验证码正确但密码错误 → 仍返回 null")
    void ac52_correctCaptcha_wrongPassword_returnsNull() {
        assertNull(service.login("admin", "wrongpass", "8H3K"));
    }
}
