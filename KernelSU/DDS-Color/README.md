# DDS-Color v1.3.1

简体中文 · [English](README_EN.md) · [下载与校验文件](https://github.com/bestoko/RG-DDS-Modules/releases/tag/dds-color-v1.3.1)

适用于 **ANBERNIC RG DDS V1.6.27、KernelSU Next**。两屏共用一套参数，实测范围为内置双屏 SDR。无需 Shizuku 或原调色应用。

## 安装和更新

1. 下载 `DDS-Color-v1.3.1.zip`，可用同页的 `SHA256SUMS.txt` 校验。保留 ZIP 原样。
2. 在 KernelSU Next 模块页选择 ZIP 安装或覆盖升级，重启后打开 DDS-Color。模块 ID 为 `dds_color`。
3. WebUI 首次打开时会安装或更新无桌面图标的下屏控制器 `io.github.bestoko.dds.color`。下屏没出现时点「重连下屏」，也可以用「本屏调节」。

[![DDS Shot 拍摄的调色界面](../../assets/color-zh.png)](../../assets/color-zh.png)

## 从一张灰阶卡开始

先选 **sRGB、自然、中性、100%**，再点「灰阶卡」观察白色和灰色。偏黄可依次试轻冷、中冷、强冷。回到风景图检查肤色色块和天空。一次只改一组参数，方便看出区别。

| 控件 | 作用 |
| --- | --- |
| 输出色域 | Display P3 覆盖范围较宽，普通 SDR 游戏可先试 sRGB。切换时会核对两屏输出。 |
| 色彩模式 | 自然关闭系统增艳，鲜艳启用 1.5 倍增益。跟随系统恢复本次接管前的模式。 |
| 色温预设 | 从中性到强冷逐渐降低红绿增益。强冷为 204/224/255，舒适为 189/210/244，暖白为 255/235/211。预设保留饱和度。 |
| RGB | 降低某个通道可减轻对应偏色，也可能降低亮度。± 每次调一格。至少一个通道保留 64 或以上，防止全黑。 |
| 饱和度 | 100% 保留所选模式的效果，降低数值会减淡颜色，0% 可用来观察灰阶。自然模式下建议先试 100%。 |

## 预览、手柄和配置

- 按 Y 或点「帮助」开关上屏说明，预览仍实时更新。点图片进入全屏，再点返回。「EN / 中文」切换语言。
- 方向键上下移动，左右调节，A 选择。两秒内双按 B 退出双屏，或按 X 后按 A 确认、B 取消。
- 调节会自动保存，也可点「保存配置」。重新打开和开机时重放配置。语言和参考图单独保存。「还原本次」恢复本次打开时的调色参数。
- 「恢复默认」覆盖存档并恢复 Display P3、跟随系统、中性和 100%。停用前建议先恢复默认。卸载脚本会尝试恢复默认、清理配置并移除模块安装的下屏控制器。

[![帮助与实时预览](../../assets/color-help-zh.png)](../../assets/color-help-zh.png)

## 实测范围

V1.6.27 上的两份面板配置位于 `/vendor/etc/display/qdcm_calib_data_nv3051f_*panel_2lane.json`，均含 P3、sRGB、Native 和 HDR。两屏切换时，SurfaceFlinger 的输出模式由 9 变为 7，高通硬件色域由 12 变为 1。两张 Gamma 表没有随之变化。强冷属于偏好设置，不能保证 D65 白点或 Gamma 2.2。截图由 [DDS Shot](https://github.com/bestoko/DDS-Shot) 合成，观察实际色彩请以掌机为准。
