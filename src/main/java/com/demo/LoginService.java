package com.demo;

/**
 * 用户登录验证（软件过程综合项目实践）。
 *
 * V1.0：
 *   AC-1 正确用户名 + 正确密码 → 返回非空 Token 字符串
 *   AC-2 正确用户名 + 错误密码 → 返回 null
 *   AC-3 用户名或密码为空（null 或 ""）→ 返回 null
 *   AC-4 用户名不存在 → 返回 null
 *
 * V1.1（变更 CR-01）：增加图形验证码防暴力破解。
 *   新增 3 参数 login(username, password, captcha)，验证码错误/为空时返回 null；
 *   原 2 参数 login 保留，保证 V1.0 的 AC 仍可回归验证。
 */
public class LoginService {

    /** 预置合法凭证（模拟数据库） */
    private static final String VALID_USER = "admin";
    private static final String VALID_PASS = "password123";

    /** V1.1 预置图形验证码（模拟图形验证码服务） */
    private static final String VALID_CAPTCHA = "8H3K";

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

    /**
     * V1.1 登录：先校验图形验证码，再校验账号密码。
     *
     * @param captcha 图形验证码（忽略大小写）
     * @return 验证通过返回 Token；验证码错误/为空或账号密码错误返回 null
     */
    public String login(String username, String password, String captcha) {
        if (captcha == null || !VALID_CAPTCHA.equalsIgnoreCase(captcha)) {
            return null; // 对应 AC-5.2：验证码错误或为空
        }
        return login(username, password); // 对应 AC-5.1：验证码正确时沿用 V1.0 逻辑
    }
}
