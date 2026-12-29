# LOGIN-4 缺陷修复记录（AC-2 错误密码仍返回 Token）

## 缺陷信息

- PingCode 缺陷编号：LOGIN-4
- 标题：AC-2 场景下，错误密码仍返回 Token
- 严重程度：严重
- 关联需求：LOGIN-1 / AC-2
- 状态：新提交 → 修复中 → 已修复（回归通过）

## 复现过程

在 `fix/simulate-ac2-bug` 分支，将 `LoginService.login` 的凭证判断

```java
if (VALID_USER.equals(username) && VALID_PASS.equals(password))
```

误改为

```java
if (VALID_USER.equals(username) || VALID_PASS.equals(password))
```

运行 `mvn test`，7 条用例中 3 条失败：

- `ac2_wrongPassword_returnsNull`：expected null，实际返回 `TOKEN-...`
- `ac4_userNotFound_returnsNull`：expected null，实际返回 `TOKEN-...`
- `ac52_correctCaptcha_wrongPassword_returnsNull`：expected null，实际返回 `TOKEN-...`

## 根因

逻辑运算符 `&&` 被误写为 `||`，只要用户名或密码任意一个正确就会通过校验，违反 AC-2、AC-4 与 AC-5.2 的失败约定。

## 修复

1. 将判断恢复为 `VALID_USER.equals(username) && VALID_PASS.equals(password)`；
2. 提交：`fix(auth): 修复密码校验逻辑 #LOGIN-4`；
3. 重新执行 `mvn test`，7 条用例全部通过；
4. 经 PR（squash）合入 main，main 历史只保留修复提交，不包含 `test: 模拟AC-2校验失效场景` 复现提交。

## 缺陷生命周期

新建（新提交）→ 修复中 → 已验证 → 已关闭。修复提交信息带 PingCode 编号 #LOGIN-4，便于与缺陷单关联。
