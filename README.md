# Ex Deorum 1.53（修复版 / 反编译源码）

面向 Minecraft 1.20.1 Forge 的 [Ex Deorum](https://github.com/thedarkcolour/ExDeorum) 1.53 修复版，从整合包「无中生有：神赐」中使用的修复 jar 反编译还原为可构建的开源项目。

## 来源与版权

- 上游原作：[thedarkcolour/ExDeorum](https://github.com/thedarkcolour/ExDeorum)，许可证 **GPL-3.0**（见 `LICENSE` 与 jar 内的 `gpl-3.0.txt`）。
- 原始 1.7 模组致谢：Erasmus_Crowley；上游作者：thedarkcolour。
- 本仓库中的修复与整合包适配修改：Yaemiko。
- 依据 GPL-3.0，本派生作品及其源码必须继续以 **GPL-3.0** 开源，并保留原作者署名与版权声明；不得将上游代码改授其他许可证或声称全部代码为本人原创。

## 反编译说明

- 反编译工具：Vineflower 1.11.0；jar 使用 Mojang 官方映射（mojmap），无需额外重映射。
- 源码：`src/main/java/thedarkcolour/exdeorum/**`，共 240 个 Java 文件（317 个 class 合并还原）。
- 资源：`src/main/resources/`，共 3187 个文件，含 `assets/`、`data/`、`META-INF/mods.toml`、`META-INF/accesstransformer.cfg`、`coremods.js`、`pack.mcmeta` 等，均按原 jar 原样提取。
- 反编译代码可能与原始源码在局部变量名、泛型和语法形式上存在差异；若需精确对照修改点，建议与上游仓库源码做 diff。

## 构建

环境：JDK 17、Minecraft 1.20.1、Forge 47.4.x。

```bash
./gradlew build
```

产物位于 `build/libs/`。

### 可选兼容模组依赖

源码中的 `compat` 包在编译期引用了 JEI、REI、EMI、Jade、The One Probe、KubeJS、Iris 等模组的 API。这些依赖**不随仓库分发**：如需完整编译 `compat` 包，请把对应模组/API jar 放入 `libs/`（已被 `.gitignore` 忽略），或在 `build.gradle` 中补充对应的 Maven 仓库坐标。

## 项目结构

```
src/main/java/thedarkcolour/exdeorum/   反编译还原的 Java 源码
src/main/resources/assets/              贴图、模型、语言文件
src/main/resources/data/                配方、战利品表、标签、世界生成数据
src/main/resources/META-INF/            mods.toml / accesstransformer.cfg / coremods.json
coremods.js                             Forge 1.20.1 coremod 脚本
LICENSE                                 GNU GPL-3.0 全文
```
