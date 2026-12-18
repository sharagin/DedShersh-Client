# DedShershClient 1.0-serjant (Minecraft 1.21.11 Fabric — Honey Edition)

Полный порт **DedShershClient** на **Minecraft 1.21.11 (Fabric, Java 21)** с постоянной версией **`1.0-serjant`**, прозрачным медовым стилем, шрифтом **NotCourierSans**, фирменным логотипом, кастомным главным меню и автосборкой в **GitHub Releases**.

## Что перенесено
- **Версия клиента:** везде зафиксирована как **`1.0-serjant`** (`fabric.mod.json`, `gradle.properties`, Watermark HUD, ClickGUI, главное меню, GitHub Releases).
- **Все 19 модулей** адаптированы под API 1.21.x:
  - **Combat:** `KillAura` (Range, Players, Hostiles, AutoCrit), `TriggerBot`, `Criticals`, `AutoArmor` (через `DataComponentTypes.EQUIPPABLE`)
  - **Movement:** `AutoSprint`, `Fly`, `Speed`, `NoFall`, `Step` (через `EntityAttributes.STEP_HEIGHT`), `Jesus`
  - **Render:** `HoneyHUD` (Logo, Coords, FPS, ArrayList, ArmorHUD, CustomFont), `TargetHUD`, `ESP`, `Fullbright`, `NoHurtCam` (`GameRendererMixin#tiltViewWhenHurt`)
  - **Player:** `FastPlace`, `AutoRespawn`, `AutoEat` (через `DataComponentTypes.FOOD`), `AntiAFK`
- **Интерфейс:** `HoneyTheme`, `HoneyTitleScreen` (главное меню с падающими каплями мёда), `ClickGuiScreen` (`Right Shift`), шрифт `NotCourierSans.otf` и логотип `logo.png` / `icon.png`.

## Сборка через GitHub Actions
1. Загрузите содержимое папки `DedShershClient-1.21.11` в корень репозитория GitHub.
2. Откройте вкладку **Actions** → дождитесь завершения сборки → скачайте готовый `.jar` в разделе **Releases**.
3. Если на момент сборки вышли более свежие номера билдов `yarn_mappings` или `fabric_version` для `1.21.11`, их можно поправить в `gradle.properties` (две строки сверху).
