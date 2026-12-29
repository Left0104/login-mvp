# login-mvp —— 用户登录验证（软件过程综合项目实践）

基于 **PingCode + Git/GitHub + Maven + JUnit 5** 的全流程工程化实践项目：一个极简的
用户登录验证程序，配套需求、用例、缺陷、变更与过程记录。

- PingCode 项目空间：<https://dgyg20261112062957374.pingcode.com/pjm/projects/LOGIN>
- GitHub 仓库：<https://github.com/Left0104/login-mvp>
- 作者：尚思彤（202421091189）

## 项目结构

```
login-mvp/
├─ pom.xml                                  # Maven 配置（JUnit 5.10.0、JaCoCo）
├─ src/main/java/com/demo/LoginService.java # 被测类
├─ src/test/java/com/demo/LoginServiceTest.java # 8 条 JUnit 5 用例
├─ docs/
│  ├─ requirements/需求规格说明.md           # 三层需求、FR/AC、非功能需求、用例规约、变更
│  ├─ design/接口契约与设计说明.md            # 接口契约、处理流程、时序图、分支模型
│  ├─ process/过程记录.md                    # PingCode 工作项、提交、PR、缺陷闭环、度量
│  └─ pingcode/                             # 录入 PingCode 的文案（留档）
└─ README.md
```

## 版本与功能

| 版本 | 内容 | 对应需求 |
| --- | --- | --- |
| V1.0 | 账号密码校验：成功返回 `TOKEN-<时间戳>`，失败返回 `null` | LOGIN-1 / FR-01 / AC-1~AC-4 |
| V1.1 | 新增图形验证码（预置 `8H3K`，忽略大小写），防暴力破解 | LOGIN-3 / FR-02 / AC-5.1~AC-5.2（变更 CR-01） |

## 运行方式

```powershell
# 需要 Maven 3.9+ 与 JDK 11+（本机使用 IDEA 自带 Maven 3.9.11 + JDK 21）
mvn test
```

测试结果：8 条用例全部通过；JaCoCo 指令 41/41、分支 16/16、行 10/10、方法 3/3，覆盖率 100%。
覆盖率报告生成在 `target/site/jacoco/index.html`。

> 说明：本机工程路径含中文，JaCoCo 的 exec 文件输出到系统临时目录
> `%TEMP%/login-mvp-jacoco.exec`（见 pom.xml 配置），避免中文路径导致 agent 写入失败。

## 分支模型

- `main`：受保护的稳定分支，只接受经过 PR 的合并；
- `feature/login-auth-LOGIN-2`：V1.0 登录逻辑与测试；
- `feature/login-captcha-LOGIN-3`：V1.1 验证码变更；
- `fix/simulate-ac2-bug`：AC-2 缺陷复现与修复（含一条故意引入缺陷的复现提交，永不进入 main）。

## 提交规范

采用 Conventional Commits，并在提交信息中带 PingCode 真实工作项编号：

- `feat(auth): 实现基础登录验证逻辑 #LOGIN-2`
- `feat(auth): 增加图形验证码防暴力破解 #LOGIN-3`
- `fix(auth): 修复密码校验逻辑 #LOGIN-4`

## 追溯关系

需求 LOGIN-1（V1.0）←→ 用例 LOGINTEST-1~4 ←→ 代码 `LoginService.login(String,String)`；
需求 LOGIN-3（V1.1）←→ 用例 LOGINTEST-5~8 ←→ 代码 `LoginService.login(String,String,String)`。
详见 `docs/process/过程记录.md` 中的需求—用例—代码追溯矩阵。
