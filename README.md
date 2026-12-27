# SophisticatedStorageIdFix

为精妙存储（Sophisticated Storage）的存储控制器网络提供机械动力（Create）库存标识，避免同一网络被多个仓储链接站或打包机重复统计。

## 原理

为 Storage Controller、Storage I/O、Storage Output 注册 `InventoryIdentifier`。控制器的标识基于自身位置，I/O 端口的标识基于其 `controllerPos`，同一网络内两者生成相同的 id；未连接控制器的 I/O 端口不返回标识。Storage Input 是只插入端口，不参与注册。Limited Barrel 与 Shulker Box 返回基于自身位置的 `Single` 标识。

## 支持版本

- Minecraft 1.21.1
- NeoForge 21.1+
- Create 6.0+
- Sophisticated Storage 1.6+
- Sophisticated Core 1.5+

实际测试环境：NeoForge 21.1.265、Create 6.0.10、Sophisticated Storage 1.6.16、Sophisticated Core 1.5.28。

## 构建

将以下文件放入 `libs/`：

- `create-1.21.1-6.0.10.jar`
- `ponder-neoforge-1.0.82+mc1.21.1.jar`
- `sophisticatedcore-1.21.1-1.5.28.2458.jar`
- `sophisticatedstorage-1.21.1-1.6.16.2222.jar`

Ponder jar 位于 Create jar 的 `META-INF/jarjar/` 中：

```bash
unzip -p libs/create-1.21.1-6.0.10.jar "META-INF/jarjar/ponder-neoforge-1.0.82+mc1.21.1.jar" > libs/ponder-neoforge-1.0.82+mc1.21.1.jar
```

需要 JDK 21，然后执行：

```bash
./gradlew build
```

产物为 `build/libs/sophisticatedstorageidfix-1.0.0.jar`。

## 安装

将产物放入服务端和客户端的 `mods` 目录。
