package com.demo;

/**
 * 用户登录验证（V1.0）。
 *
 * AC-1 正确用户名 + 正确密码 → 返回非空 Token 字符串
 * AC-2 正确用户名 + 错误密码 → 返回 null
 * AC-3 用户名或密码为空（null 或 ""）→ 返回 null
 * AC-4 用户名不存在 → 返回 null
 */
public class LoginService {

    /** 预置合法凭证（模拟数据库） */
    private static final String VALID_USER = "admin";
    private static final String VALID_PASS = "password123";

    public String login(String username, String password) {
        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()) {
            return null; // 对应 AC-3
        }
        if (VALID_USER.equals(username) && VALID_PASS.equals(password)) {
            return "TOKEN-" + System.currentTimeMillis(); // 对应 AC-1
        }
        return null; // 对应 AC-2 / AC-4
    }
}
