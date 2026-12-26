# Changelog
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [release/v26.4-2.30.2] - 2026-12-26
### :bug: Bug Fixes
- [`bc5f60d`](https://github.com/klikli-dev/modonomicon/commit/bc5f60da626e65663414efd85c3b302e1d56978e) - only register gametests when the modonomicon namespace is enabled *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.4-2.30.1] - 2026-12-24
### :bug: Bug Fixes
- [`7393138`](https://github.com/klikli-dev/modonomicon/commit/73931385272a53266c83752926321cba6fe2d64c) - prevent crash when opening bookmarks for removed entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.4-2.30.0] - 2026-12-22
### :sparkles: New Features
- [`7446d99`](https://github.com/klikli-dev/modonomicon/commit/7446d99cc3b4963adbc4f323f19734dc4436e4c9) - custom invalid link messages *(PR [#448](https://github.com/klikli-dev/modonomicon/pull/448) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.4-2.29.0] - 2026-12-18
### :sparkles: New Features
- [`83c2f8e`](https://github.com/klikli-dev/modonomicon/commit/83c2f8e32c2e3e5b9f759f0c686ad91487d1ecc8) - **datagen**: add text page, recipe tab and stage condition helpers to entry providers *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.4-2.28.3] - 2026-12-18
### :bug: Bug Fixes
- [`9b0b886`](https://github.com/klikli-dev/modonomicon/commit/9b0b886668d87b4a2b6f99371e534c52b789c27d) - **fluid**: tint book fluids with the stack's fluid tint source *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.4-2.28.2] - 2026-12-18
### :bug: Bug Fixes
- [`e83b795`](https://github.com/klikli-dev/modonomicon/commit/e83b795a3e561be25aa2489db6d9827f17b2359c) - **gui**: keep hover shadow and HUD animations smooth while paused *(PR [#445](https://github.com/klikli-dev/modonomicon/pull/445) by [@Snownee](https://github.com/Snownee))*


## [release/v26.4-2.28.1] - 2026-12-14
### :wrench: Chores
- [`9ffbbd2`](https://github.com/klikli-dev/modonomicon/commit/9ffbbd28a4b141ddacf9ba4f6c14e4d757ac525f) - update NeoForge to 26.4.0.32-beta *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.4-2.28.0] - 2026-12-14
### :sparkles: New Features
- [`043351a`](https://github.com/klikli-dev/modonomicon/commit/043351a8d5ed38f7724d34e408f1d2e0cc2ac5f6) - re-enable jei integration for Minecraft 26.4 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.4-2.26.0] - 2026-12-08
### :sparkles: New Features
- [`5534e57`](https://github.com/klikli-dev/modonomicon/commit/5534e57a2fb82956e7cc974359757a3f3663b387) - update to Minecraft 26.4 *(PR [#444](https://github.com/klikli-dev/modonomicon/pull/444) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.26.0] - 2026-12-07
### :sparkles: New Features
- [`859adc6`](https://github.com/klikli-dev/modonomicon/commit/859adc69327a01296eb2eae83be6ea2f6f8099a3) - **research**: let game masters shift-click requirements to grant their fact *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`dd12d22`](https://github.com/klikli-dev/modonomicon/commit/dd12d220df7d6f6d57e15ef1edd3f0718ff0ec1b) - **research**: explain that consult-a-source requirements are fulfilled by opening the entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`505bb8e`](https://github.com/klikli-dev/modonomicon/commit/505bb8e75ec6af289d15bba228116bd2dfe8629f) - **gui**: stop direct entry connections flickering while zooming *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1f7c1ec`](https://github.com/klikli-dev/modonomicon/commit/1f7c1ec89daf640eb373ab1863f4406f5258f427) - **gui**: clicking side buttons outside the safety margin no longer closes the book *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f0507c9`](https://github.com/klikli-dev/modonomicon/commit/f0507c99ff66d3ca5357022d1f48ceb6f928ef87) - **research**: shift-click satisfies consult-a-source requirements *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`da894d9`](https://github.com/klikli-dev/modonomicon/commit/da894d9307ce5e08b470c4fa9578946a1f39dcc8) - **research**: raise counter requirements directly on shift-click *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9d5050a`](https://github.com/klikli-dev/modonomicon/commit/9d5050a6eb10a1f18b1fa46c6b751697cbb50108) - **scholarship**: render the grant hint line for game masters again *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f8dc18d`](https://github.com/klikli-dev/modonomicon/commit/f8dc18d1da8b8243a548228853647bb5cf56487d) - **build**: pin architectury to 22.1.7 for the NeoForge runtime *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.25.0] - 2026-12-07
### :sparkles: New Features
- [`dae2104`](https://github.com/klikli-dev/modonomicon/commit/dae21041c19719333bc88601a3ea67090461f6ab) - **scholarship**: data-driven tooltip layouts with mod-supplied texts *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.24.1] - 2026-12-06
### :bug: Bug Fixes
- [`5a32e16`](https://github.com/klikli-dev/modonomicon/commit/5a32e16e383d26d2b5911642f85c6f2da06124f7) - harden book and research saveData lookup against races and stale client state *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.24.0] - 2026-12-05
### :sparkles: New Features
- [`ba0a5bc`](https://github.com/klikli-dev/modonomicon/commit/ba0a5bcfaed74652bc39df74eedcb7c357c58f95) - **rei**: add Roughly Enough Items integration and update dependencies *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.23.2] - 2026-12-01
### :bug: Bug Fixes
- [`2ea9ca3`](https://github.com/klikli-dev/modonomicon/commit/2ea9ca3a6fcab37e9db22a9281595376c89d192c) - **gui**: prevent black screen flash when opening a GUI *(commit by [@Snownee](https://github.com/Snownee))*


## [release/v26.3-2.23.1] - 2026-11-23
### :bug: Bug Fixes
- [`9e1c7c4`](https://github.com/klikli-dev/modonomicon/commit/9e1c7c4d4dc3099e28dc9393fca8e879354be363) - **gui**: stop side button scissor clipping the last pixel row/column *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.23.0] - 2026-11-22
### :sparkles: New Features
- [`68342e5`](https://github.com/klikli-dev/modonomicon/commit/68342e5b2d03ee2cc7929f1846f8c5c65feb3c4c) - **book**: improve frame and category button configurability*(PR [#438](https://github.com/klikli-dev/modonomicon/pull/438) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.21.0] - 2026-11-22
### :sparkles: New Features
- [`bb1b308`](https://github.com/klikli-dev/modonomicon/commit/bb1b3088d43e881329d8e07cee610575879cc5c7) - forward port 26.1.2 scholarship feature and remove deprecated API *(PR [#436](https://github.com/klikli-dev/modonomicon/pull/436) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.20.2] - 2026-11-16
### :bug: Bug Fixes
- [`69a07c4`](https://github.com/klikli-dev/modonomicon/commit/69a07c4248f1ba0b4b5173abbeae7164367a0ee0) - (slightly) improve error handling during book build *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.20.1] - 2026-11-06
### :bug: Bug Fixes
- [`3f9a859`](https://github.com/klikli-dev/modonomicon/commit/3f9a85907943f8de8436871709c0e486f2b77921) - temporary workaround for forge run issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f0f2089`](https://github.com/klikli-dev/modonomicon/commit/f0f20893ff9265c3092c37bb1feb4a783e0db770) - 26.3 deprecations *(PR [#416](https://github.com/klikli-dev/modonomicon/pull/416) by [@klikli-dev](https://github.com/klikli-dev))*
- [`27b1267`](https://github.com/klikli-dev/modonomicon/commit/27b1267e67a0aad85bd29c466f2d679531435478) - **networking**: skip syncing to players without the payload channel *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`f82a06a`](https://github.com/klikli-dev/modonomicon/commit/f82a06a4cbcc03b60638a82eca8a6f08a64904bc) - ignore datagen cache and mark generated files as auto-generated *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b52bde7`](https://github.com/klikli-dev/modonomicon/commit/b52bde7e690e93e966496f364fe6d103bf87cbcd) - **ci**: update GitHub Actions to latest versions *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.20.0] - 2026-10-29
### :sparkles: New Features
- [`939719c`](https://github.com/klikli-dev/modonomicon/commit/939719c4e640a82fa5ef78a8081a4b3110260ea2) - (proper) load time conditions *(PR [#415](https://github.com/klikli-dev/modonomicon/pull/415) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`9f07a6a`](https://github.com/klikli-dev/modonomicon/commit/9f07a6a12b8fd128a513afaebad61436585689b5) - relicense assets to MIT and fully switch to REUSE licensing *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c05c5c1`](https://github.com/klikli-dev/modonomicon/commit/c05c5c120fb4f2ab5e3e89431776be9c7b82b9b1) - update forge *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.19.0] - 2026-10-28
### :sparkles: New Features
- [`12ec706`](https://github.com/klikli-dev/modonomicon/commit/12ec70668857037d97e340f55f5eda8e1e31c96e) - Allow flipping pages with arrow keys *(PR [#412](https://github.com/klikli-dev/modonomicon/pull/412) by [@klikli-dev](https://github.com/klikli-dev))*
- [`70195af`](https://github.com/klikli-dev/modonomicon/commit/70195afe4d437b953e47127cd60d579a893840b5) - per-book/per-category locked category display option (hidden vs shown as locked) *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`276252d`](https://github.com/klikli-dev/modonomicon/commit/276252dc2b10e9213da82ae7866c32ddb357363c) - phantom entries in index categories backgrounds *(PR [#413](https://github.com/klikli-dev/modonomicon/pull/413) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.17.3] - 2026-10-27
### :bug: Bug Fixes
- [`fa90bec`](https://github.com/klikli-dev/modonomicon/commit/fa90becb835166ebaf602f80dfb68d5b84035f84) - only clear cached book/research state on server overworld unload *(PR [#411](https://github.com/klikli-dev/modonomicon/pull/411) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.17.2] - 2026-10-27
### :sparkles: New Features
- [`cb70e28`](https://github.com/klikli-dev/modonomicon/commit/cb70e284651b0068c92a6bda1c48eb446f3fa04b) - enable ghost-rendering for block entities in multiblocks on 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.17.1] - 2026-10-11
### :wrench: Chores
- [`1a9850f`](https://github.com/klikli-dev/modonomicon/commit/1a9850f3c422879124b9d464fef16de212709349) - update to latest neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.17.0] - 2026-10-09
### :sparkles: New Features
- [`9ecb09a`](https://github.com/klikli-dev/modonomicon/commit/9ecb09a4d28ae972ac57692dc0188a8cf1f9d353) - update to latest neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c33e1df`](https://github.com/klikli-dev/modonomicon/commit/c33e1df81bf613b6cee378ae403a3d6594ed72d8) - conditional entry markers *(PR [#407](https://github.com/klikli-dev/modonomicon/pull/407) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#249](https://github.com/klikli-dev/modonomicon/issues/249) opened by [@DaFuqs](https://github.com/DaFuqs)*


## [release/v26.3-2.16.0] - 2026-10-02
### :sparkles: New Features
- [`3a783a6`](https://github.com/klikli-dev/modonomicon/commit/3a783a69951052fa882888789bb4680addfd1e31) - improve item-book association *(PR [#406](https://github.com/klikli-dev/modonomicon/pull/406) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.15.0] - 2026-10-01
### :sparkles: New Features
- [`5148ae6`](https://github.com/klikli-dev/modonomicon/commit/5148ae679c6161ea6aa0b3c4c1a95288ffbcaa9e) - associate items with entries and pages *(PR [#405](https://github.com/klikli-dev/modonomicon/pull/405) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#259](https://github.com/klikli-dev/modonomicon/issues/259) opened by [@luxlacis](https://github.com/luxlacis)*


## [release/v26.3-2.14.2] - 2026-10-01
### :sparkles: New Features
- [`855d0db`](https://github.com/klikli-dev/modonomicon/commit/855d0db6209e1ada781858f7554218845d77e152) - update to latest modloader versions *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`3c0115c`](https://github.com/klikli-dev/modonomicon/commit/3c0115c5e3696c83f78ac89c59f9f8dafad483cd) - neo breaking change *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.14.1] - 2026-09-28
### :bug: Bug Fixes
- [`977f717`](https://github.com/klikli-dev/modonomicon/commit/977f717e4ae44c67d7547cc7e2cd97b40e8d9694) - reject command links without entry id to prevent bypassing entry restrictions *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.14.0] - 2026-09-28
### :sparkles: New Features
- [`02c5ba3`](https://github.com/klikli-dev/modonomicon/commit/02c5ba3e85e04d4d0aaad57f53405c001810c50f) - refactor link handling code to be usable outside page context *(PR [#404](https://github.com/klikli-dev/modonomicon/pull/404) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#267](https://github.com/klikli-dev/modonomicon/issues/267) opened by [@thomasglasser](https://github.com/thomasglasser)*


## [release/v26.3-2.13.0] - 2026-09-28
### :sparkles: New Features
- [`7bac675`](https://github.com/klikli-dev/modonomicon/commit/7bac675411b0718c15f3a975a12da9f71c4adbb8) - allow closing the book with the inventory key *(PR [#269](https://github.com/klikli-dev/modonomicon/pull/269) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`fd17538`](https://github.com/klikli-dev/modonomicon/commit/fd17538bd3d837de72d260acfccfa58fa09d9ee8) - add additional index mode entries to test pagination *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.12.0] - 2026-09-27
### :sparkles: New Features
- [`0ad735e`](https://github.com/klikli-dev/modonomicon/commit/0ad735efe96bda239379fca2e9e2fb090066cd90) - Optionally render entry names on node category screens *(PR [#403](https://github.com/klikli-dev/modonomicon/pull/403) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#186](https://github.com/klikli-dev/modonomicon/issues/186) opened by [@DaFuqs](https://github.com/DaFuqs)*


## [release/v26.3-2.11.0] - 2026-09-27
### :sparkles: New Features
- [`083abfc`](https://github.com/klikli-dev/modonomicon/commit/083abfc88ddb6ab9644936cc3ea1758b5900f5f9) - allow to determine how category background behaves at different GUI scales (scale vs fit vs repeat) *(PR [#402](https://github.com/klikli-dev/modonomicon/pull/402) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#294](https://github.com/klikli-dev/modonomicon/issues/294) opened by [@FoxySophie](https://github.com/FoxySophie)*


## [release/v26.3-2.10.0] - 2026-09-25
### :sparkles: New Features
- [`1c8692a`](https://github.com/klikli-dev/modonomicon/commit/1c8692a57c4949b1c8943458246ac4eeef7980a4) - not condition and better live evaluation *(PR [#401](https://github.com/klikli-dev/modonomicon/pull/401) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.9.1] - 2026-09-24
### :bug: Bug Fixes
- [`5e9d228`](https://github.com/klikli-dev/modonomicon/commit/5e9d22829971812eb201a8cb3c25cf5cdee1b459) - use screen coordinates for link tooltips on all page types *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.8.0] - 2026-09-23
### :sparkles: New Features
- [`1a185b9`](https://github.com/klikli-dev/modonomicon/commit/1a185b999e516be99ba0815d5f30ce4a12da0fe1) - add viewer recipe page rendered by recipe viewers (JEI) *(PR [#397](https://github.com/klikli-dev/modonomicon/pull/397) by [@Snownee](https://github.com/Snownee))*


## [release/v26.3-2.7.0] - 2026-09-22
### :sparkles: New Features
- [`c3183ad`](https://github.com/klikli-dev/modonomicon/commit/c3183adbc87bdfc8053520ce399305da4f5f39bb) - CJK character line breaking *(PR [#393](https://github.com/klikli-dev/modonomicon/pull/393) by [@Snownee](https://github.com/Snownee))*
- [`e32aa61`](https://github.com/klikli-dev/modonomicon/commit/e32aa615da0b45fea6c6ed099eaf5ef7792f8538) - improve JEI integration *(PR [#394](https://github.com/klikli-dev/modonomicon/pull/394) by [@Snownee](https://github.com/Snownee))*
- [`e1ee65f`](https://github.com/klikli-dev/modonomicon/commit/e1ee65f696b51838911c7adb82cedd3dcbf8d91b) - add index text offset for the index pages *(PR [#395](https://github.com/klikli-dev/modonomicon/pull/395) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#391](https://github.com/klikli-dev/modonomicon/issues/391) opened by [@klikli-dev](https://github.com/klikli-dev)*

### :bug: Bug Fixes
- [`1323fae`](https://github.com/klikli-dev/modonomicon/commit/1323faebdda8ab13e660e31d94cf09743c9e36c0) - port forge multiblock frame pass to 26.3 render API *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6c349e6`](https://github.com/klikli-dev/modonomicon/commit/6c349e62b4d440560eea1668c9a92a3a850a7cd0) - exclude transitive JEI modules from forge runtime classpath *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`769def7`](https://github.com/klikli-dev/modonomicon/commit/769def7e5dd81ca89b60e8f34d72c7d3a211aa58) - prepare forge preview frame before opening render pass *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d74b6f2`](https://github.com/klikli-dev/modonomicon/commit/d74b6f2dbba9956182f11808f82e1a22911cb5ee) - use SDL mouse button constant for node view dragging *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`adfeb13`](https://github.com/klikli-dev/modonomicon/commit/adfeb139fbf57b5efe86e398418f8d6bd2f62942) - smithing recipe text y offset *(PR [#396](https://github.com/klikli-dev/modonomicon/pull/396) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#390](https://github.com/klikli-dev/modonomicon/issues/390) opened by [@klikli-dev](https://github.com/klikli-dev)*

### :wrench: Chores
- [`e9e7617`](https://github.com/klikli-dev/modonomicon/commit/e9e761776f5338c0fb6a0ea7bfc34b2aa67d1b00) - re-enable forge and update to 26.3-66.0.2 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`848cbcb`](https://github.com/klikli-dev/modonomicon/commit/848cbcb30758ece44693318fce47f641b3be408a) - refresh generated resources for forge and neo on 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.6.0] - 2026-09-21
### :sparkles: New Features
- [`e6d3af8`](https://github.com/klikli-dev/modonomicon/commit/e6d3af8be20fc2aa2ea194caed00a7a1c2e87430) - **l10n**: update Chinese translation *(PR [#392](https://github.com/klikli-dev/modonomicon/pull/392) by [@Snownee](https://github.com/Snownee))*


## [release/v26.3-2.5.2] - 2026-09-20
### :bug: Bug Fixes
- [`5080656`](https://github.com/klikli-dev/modonomicon/commit/5080656033dfe14c9461ac0e9fc93c34c0ba6e1a) - update MixinModelManager for 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.5.1] - 2026-09-19
### :bug: Bug Fixes
- [`83c32c5`](https://github.com/klikli-dev/modonomicon/commit/83c32c5c9ac0767c4c9f8ee31605a3de124814f8) - issue 385 reload crash (port to 26.3) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-2.5.0] - 2026-09-17
### :bug: Bug Fixes
- [`a843c0d`](https://github.com/klikli-dev/modonomicon/commit/a843c0d76ed7f341f7ef1f7f7348f143d621d817) - replace removed GLFW/LWJGL input API with SDL-based InputConstants *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b7812f3`](https://github.com/klikli-dev/modonomicon/commit/b7812f33f4bacc186f21f7aa8a97b9bc5607973f) - adapt to 26.3 render changes (PoseStack rotate, VertexConsumer setUv3, tiled fluid blit) *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ce2f8a3`](https://github.com/klikli-dev/modonomicon/commit/ce2f8a391abfba79ba517ec93e8acf916e4a0f7e) - adapt to 26.3 command, drop, and network buffer API changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a8c2e28`](https://github.com/klikli-dev/modonomicon/commit/a8c2e286076235502963429db803fb73a4bd2ce0) - remove stale access transformer targets for 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d2c65f8`](https://github.com/klikli-dev/modonomicon/commit/d2c65f8e53537b1ae655df83b6881ebf49060b4b) - use reloadable lookup provider for NeoForge 26.3 datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`df3c237`](https://github.com/klikli-dev/modonomicon/commit/df3c2373dae135f3b44c47daa711608a53d1bbb9) - update dependencies to 26.3 and disable forge *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6cb4a7c`](https://github.com/klikli-dev/modonomicon/commit/6cb4a7c466efc6366c3abc74b466d921f10caef8) - update JEI to 31.0.0.5 for 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-2.5.0] - 2026-09-04
### :sparkles: New Features
- [`d00e1ef`](https://github.com/klikli-dev/modonomicon/commit/d00e1ef7ba9b81d7985075838a08d15d64167473) - port multiblock layer-by-layer preview and preview architecture cleanup to 26.2 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-2.4.1] - 2026-09-04
### :sparkles: New Features
- [`4c4b6fa`](https://github.com/klikli-dev/modonomicon/commit/4c4b6faa4cf66109917fb9e3eb3660700394c3bd) - add additional image display modes to image page *(PR [#383](https://github.com/klikli-dev/modonomicon/pull/383) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#382](https://github.com/klikli-dev/modonomicon/issues/382) opened by [@Eqis-Edu](https://github.com/Eqis-Edu)*


## [release/v26.2-2.4.0] - 2026-08-08
### :sparkles: New Features
- [`6213f09`](https://github.com/klikli-dev/modonomicon/commit/6213f09f0d542365c76f60058aff214db95cb977) - update to latest neo mod info system *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-2.3.0] - 2026-08-07
### :sparkles: New Features
- [`d13d12d`](https://github.com/klikli-dev/modonomicon/commit/d13d12df85c348f0e5cc9a5ed658355b6d73f490) - enable Forge support for 26.2 *(PR [#380](https://github.com/klikli-dev/modonomicon/pull/380) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`7fad21e`](https://github.com/klikli-dev/modonomicon/commit/7fad21eb0484b56c7f426443cb7630e240ba60f7) - remove unused *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-2.2.0] - 2026-07-29
### :sparkles: New Features
- [`312f841`](https://github.com/klikli-dev/modonomicon/commit/312f841c4e6674906d33ce77b60946bc64ba72bd) - update to 26.2 *(PR [#378](https://github.com/klikli-dev/modonomicon/pull/378) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-1.133.1] - 2026-04-09
### :bug: Bug Fixes
- [`12b5045`](https://github.com/klikli-dev/modonomicon/commit/12b5045c32da53a7f02d9fec0cc9e707268df4f8) - multiblock preview rendering BE lighting *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-1.133.0] - 2026-04-08
### :sparkles: New Features
- [`cfbf008`](https://github.com/klikli-dev/modonomicon/commit/cfbf0084aa0c5c7eb46d53527e211d97022307a2) - update to 26.2-snapshot-1 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`45511c9`](https://github.com/klikli-dev/modonomicon/commit/45511c959f91a834e5438aee1d0f5ce4f4bb83ff) - update rendering and mixins *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`d22f317`](https://github.com/klikli-dev/modonomicon/commit/d22f3173532a03815b28f9515ed719fc7e365817) - multiblock preview rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ed41950`](https://github.com/klikli-dev/modonomicon/commit/ed41950ebf49eef56e72fc28614f8c517c62fe79) - prevent node book open crash *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6cbc206`](https://github.com/klikli-dev/modonomicon/commit/6cbc20660c038ffeab51913cefe85d91b77d0ffc) - call render state extraction to make BEs render on fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`c13984b`](https://github.com/klikli-dev/modonomicon/commit/c13984b7745e093c18229c7a4589e78053b02ebe) - update action versions *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a5f6948`](https://github.com/klikli-dev/modonomicon/commit/a5f6948c2b865eb2bcb2473b4d7508c437cd12b4) - improve logging *(commit by [@klikli-dev](https://github.com/klikli-dev))*
## [release/v26.1.2-2.1.1] - 2026-06-28
### :bug: Bug Fixes
- [`489bd4e`](https://github.com/klikli-dev/modonomicon/commit/489bd4e8ace582c51797864e12b73829aa625493) - clear saved open entry on normal close *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-2.1.0] - 2026-06-28
### :sparkles: New Features
- [`db9f5ee`](https://github.com/klikli-dev/modonomicon/commit/db9f5ee588fb75720bea1330a8e28d367db70e1b) - always sync research definitions to clients *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-2.0.0] - 2026-06-21
### :sparkles: New Features
- [`db3ce21`](https://github.com/klikli-dev/modonomicon/commit/db3ce2115b3b5d181c504c0059ce53bbd153df34) - research system *(PR [#374](https://github.com/klikli-dev/modonomicon/pull/374) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.148.1] - 2026-06-10
### :wrench: Chores
- [`0e48022`](https://github.com/klikli-dev/modonomicon/commit/0e48022457f4e2e181ce0531be8108bf0f904eb7) - disable missing recipe book category log *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.148.0] - 2026-06-08
### :sparkles: New Features
- [`4966d0f`](https://github.com/klikli-dev/modonomicon/commit/4966d0f52eb91ca558e43855fc54a4d093467186) - add config to pause game if book is open *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6df838d`](https://github.com/klikli-dev/modonomicon/commit/6df838d8a7c9effaabcf5354703805f8a045ab97) - implement getCreatorModId/Namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`750f6e4`](https://github.com/klikli-dev/modonomicon/commit/750f6e4e9b2f6629129931ea71280860f02d67e2) - update deprecated Neo api *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.147.1] - 2026-06-08
### :bug: Bug Fixes
- [`8f1edc0`](https://github.com/klikli-dev/modonomicon/commit/8f1edc032ff796b3f7d2abb5f0e5676e50358482) - page order *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.147.0] - 2026-06-02
### :sparkles: New Features
- [`d7bed44`](https://github.com/klikli-dev/modonomicon/commit/d7bed44fb12ae7023e15dc7a725f7dcc6ce57783) - update to stable neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.146.0] - 2026-05-28
### :sparkles: New Features
- [`b485ac0`](https://github.com/klikli-dev/modonomicon/commit/b485ac02b332da6d78acf0a29d5d484fe2986e7e) - architecture cleanup for future research system *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`47b7fac`](https://github.com/klikli-dev/modonomicon/commit/47b7fac7fe7ea0f0dd2b95c4ad8c0b831f96ff25) - route read-all through interaction service *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.145.3] - 2026-05-27
### :bug: Bug Fixes
- [`1a09148`](https://github.com/klikli-dev/modonomicon/commit/1a09148e7a46c9acb7d86dacf5c0117519e58702) - skip unloaded entry page files *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.145.2] - 2026-05-27
### :bug: Bug Fixes
- [`524156e`](https://github.com/klikli-dev/modonomicon/commit/524156ef2f88954cb0cb52c7b16b41d4eccd6299) - invalid link parser safety *(PR [#367](https://github.com/klikli-dev/modonomicon/pull/367) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.145.1] - 2026-05-27
### :bug: Bug Fixes
- [`7b5bb10`](https://github.com/klikli-dev/modonomicon/commit/7b5bb10a0f043200305180f60d6786aaad694e68) - tighten datagen layout resolution and add javadoc *(PR [#365](https://github.com/klikli-dev/modonomicon/pull/365) by [@klikli-dev](https://github.com/klikli-dev))*
- [`df721ad`](https://github.com/klikli-dev/modonomicon/commit/df721add88465f87a29be553fe483d17a4214d3f) - default generated entries to zero layout *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`43f7704`](https://github.com/klikli-dev/modonomicon/commit/43f770436525645e083cbccceeb2d1bb51dea6d0) - disable test build *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.145.0] - 2026-05-25
### :sparkles: New Features
- [`9f8d75d`](https://github.com/klikli-dev/modonomicon/commit/9f8d75dd2face87cfc2753efe172f2ddba497aef) - allow pages to be supplied as separate JSON files *(PR [#362](https://github.com/klikli-dev/modonomicon/pull/362) by [@klikli-dev](https://github.com/klikli-dev))*
- [`cfae3e8`](https://github.com/klikli-dev/modonomicon/commit/cfae3e89ab94a44542d89aa53fec762c35954d49) - add layout helper to datagen *(PR [#364](https://github.com/klikli-dev/modonomicon/pull/364) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.144.0] - 2026-05-25
### :bug: Bug Fixes
- [`f0e4d8e`](https://github.com/klikli-dev/modonomicon/commit/f0e4d8e368d0f8d31cdd7b8711acdd457230ecaf) - simplify book entry link format *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`87e31fc`](https://github.com/klikli-dev/modonomicon/commit/87e31fc3aa611b055f0a7e369ac27e21ad0e62e7) - cleanup *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.143.0] - 2026-05-24
### :sparkles: New Features
- [`61af600`](https://github.com/klikli-dev/modonomicon/commit/61af600ed5803a7fff0b6b3932b233d3032eb421) - update content types to load from codecs *(PR [#359](https://github.com/klikli-dev/modonomicon/pull/359) by [@klikli-dev](https://github.com/klikli-dev))*
- [`8cce233`](https://github.com/klikli-dev/modonomicon/commit/8cce23308a838a33d38f93168c4b2bc4e06fc047) - add runtime book content addition api *(PR [#360](https://github.com/klikli-dev/modonomicon/pull/360) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`51779e2`](https://github.com/klikli-dev/modonomicon/commit/51779e2f6e0fe2be5163e084bf59245ff423c470) - update fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.142.0] - 2026-05-09
### :sparkles: New Features
- [`07fd46c`](https://github.com/klikli-dev/modonomicon/commit/07fd46c1e9595c577d04d1bd6272918f6d4a3c5f) - new beautiful skin thanks to https://github.com/ArcanaMod/Arcana *(PR [#357](https://github.com/klikli-dev/modonomicon/pull/357) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.141.0] - 2026-05-08
### :sparkles: New Features
- [`e278b30`](https://github.com/klikli-dev/modonomicon/commit/e278b30192628998b4e9ca20c78c5d6f5db4752d) - Add a new node connection render mode: Direct *(PR [#356](https://github.com/klikli-dev/modonomicon/pull/356) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.140.1] - 2026-05-02
### :bug: Bug Fixes
- [`3f72834`](https://github.com/klikli-dev/modonomicon/commit/3f72834ead119269680d54c0f24a3675d66a2074) - ModonomiconBookItem extensibility *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.140.0] - 2026-05-01
### :recycle: Refactors
- [`798bf0f`](https://github.com/klikli-dev/modonomicon/commit/798bf0fd6f0ce5c956f520e3cf46de941111ae04) - fluid and gui frame rendering *(PR [#355](https://github.com/klikli-dev/modonomicon/pull/355) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.139.1] - 2026-04-29
### :bug: Bug Fixes
- [`53e0fc2`](https://github.com/klikli-dev/modonomicon/commit/53e0fc21147f907e5640eb5f8a0070f7928ed1f6) - sprite sizes *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.139.0] - 2026-04-29
### :recycle: Refactors
- [`0446e46`](https://github.com/klikli-dev/modonomicon/commit/0446e4606e2d57143069042124c154000e065b2d) - delegate sprite rendering to sprite itself *(PR [#354](https://github.com/klikli-dev/modonomicon/pull/354) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.138.1] - 2026-04-29
### :bug: Bug Fixes
- [`a721625`](https://github.com/klikli-dev/modonomicon/commit/a7216252e9b0e0a7c6ebf66c4b61fb8ebe105d8c) - default entry bg *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.138.0] - 2026-04-29
### :recycle: Refactors
- [`475388b`](https://github.com/klikli-dev/modonomicon/commit/475388b640f3e924fa6c50bd631af56828edda42) - unify gui sprite type *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.137.0] - 2026-04-29
### :sparkles: New Features
- [`9baa251`](https://github.com/klikli-dev/modonomicon/commit/9baa2515c5422088984acc9f53ab018d7a4db76a) - expose book theme crafting recipe sprites *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`93156e4`](https://github.com/klikli-dev/modonomicon/commit/93156e48bc52caa8a61b386d30eb4cf859cc83d1) - rename *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.136.0] - 2026-04-28
### :sparkles: New Features
- [`27ab22e`](https://github.com/klikli-dev/modonomicon/commit/27ab22e495772098087d8e9a8029f545c540ec25) - book themes *(PR [#352](https://github.com/klikli-dev/modonomicon/pull/352) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.135.0] - 2026-04-25
### :sparkles: New Features
- [`5ea9fc5`](https://github.com/klikli-dev/modonomicon/commit/5ea9fc54aea843eaffe12f14bde86c0f0eb87ad5) - add AGENTS.md *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`1996c21`](https://github.com/klikli-dev/modonomicon/commit/1996c210ec4495031e7559e80ba884475823ade5) - restore search screen text alpha *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`ab0b28e`](https://github.com/klikli-dev/modonomicon/commit/ab0b28e34d5be2b6ef85dfa28de99f1db49367c0) - improve AGENTS.md *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.134.3] - 2026-04-15
### :bug: Bug Fixes
- [`4960a2c`](https://github.com/klikli-dev/modonomicon/commit/4960a2cb79025e5ced768ecace1c06329aab9f16) - handle null and unregistered recipe book categories *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.134.2] - 2026-04-14
### :bug: Bug Fixes
- [`5a59cd0`](https://github.com/klikli-dev/modonomicon/commit/5a59cd04dc30a6ca63566e56e91720b8fb6b8a1d) - restore index overview widget layout *(PR [#350](https://github.com/klikli-dev/modonomicon/pull/350) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`36c8809`](https://github.com/klikli-dev/modonomicon/commit/36c8809fb8701cfe0b2e50b2b1dfd9d3906ecfe5) - remove unused var *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a4eb922`](https://github.com/klikli-dev/modonomicon/commit/a4eb922eb4564472f507ff342e58c81662aa4f22) - bump fabric loader version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.134.1] - 2026-04-10
### :bug: Bug Fixes
- [`8b52b40`](https://github.com/klikli-dev/modonomicon/commit/8b52b405dc7b2f1bf56ac46417194cb178ae4479) - compiler error on testcompile *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.1-1.132.3] - 2026-04-09
### :bug: Bug Fixes
- [`dfbd197`](https://github.com/klikli-dev/modonomicon/commit/dfbd1974ee1b27b0995b15ad4d51a263c8d7110f) - multiblock preview rendering BE lighting *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.1-1.132.2] - 2026-04-08
### :bug: Bug Fixes
- [`934d466`](https://github.com/klikli-dev/modonomicon/commit/934d4661a5d48efbe28b49097038983bbc81c694) - correctly call render state extraction on fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e7b5942`](https://github.com/klikli-dev/modonomicon/commit/e7b59420fa4ab5a2ab7b8343cf484a5995467a38) - clean up comments *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.1-1.132.1] - 2026-04-08
### :bug: Bug Fixes
- [`d35e42c`](https://github.com/klikli-dev/modonomicon/commit/d35e42c2cbd9bca3aa34e50964ecde3bb3f6a2b8) - multiblock preview block entity rendering in fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.1-1.132.0] - 2026-04-08
### :bug: Bug Fixes
- [`f579d5b`](https://github.com/klikli-dev/modonomicon/commit/f579d5bc36c7cc2f3a65059c7e83be199df278c8) - model manager mixin *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c7a64e5`](https://github.com/klikli-dev/modonomicon/commit/c7a64e5041f96c7bdf4165e14ec4f7e74def0520) - multiblock preview rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.1-1.131.0] - 2026-04-08
### :sparkles: New Features
- [`d80dfe0`](https://github.com/klikli-dev/modonomicon/commit/d80dfe05f1fc222c875d936d111d193d1eafa758) - update to 26.1.1 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.130.0] - 2026-04-03
### :bug: Bug Fixes
- [`cf24f29`](https://github.com/klikli-dev/modonomicon/commit/cf24f293f8a4cbed9de163cc639c8563ed17f6f8) - always show entry back button *(PR [#343](https://github.com/klikli-dev/modonomicon/pull/343) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#342](https://github.com/klikli-dev/modonomicon/issues/342) opened by [@klikli-dev](https://github.com/klikli-dev)*


## [release/v26.1-1.129.0] - 2026-04-03
### :bug: Bug Fixes
- [`c5f7bc9`](https://github.com/klikli-dev/modonomicon/commit/c5f7bc9a83d0f4aecd0b42ada2b5ca2a95464711) - use GhostRenderState for multiblock preview tessellation *(PR [#341](https://github.com/klikli-dev/modonomicon/pull/341) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.128.0] - 2026-03-25
### :sparkles: New Features
- [`2e9f004`](https://github.com/klikli-dev/modonomicon/commit/2e9f0047a68cd464ee8602a1075db73acf449a39) - update to the main release of 26.1 (from pre/rec) *(PR [#338](https://github.com/klikli-dev/modonomicon/pull/338) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.127.0] - 2026-03-24
### :sparkles: New Features
- [`5e7cb2d`](https://github.com/klikli-dev/modonomicon/commit/5e7cb2debdeb0583f109d6d4989da3794d69e473) - add unread indicator for new/unvisited categories *(PR [#333](https://github.com/klikli-dev/modonomicon/pull/333) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#315](https://github.com/klikli-dev/modonomicon/issues/315) opened by [@DaFuqs](https://github.com/DaFuqs)*
- [`b9e8bd8`](https://github.com/klikli-dev/modonomicon/commit/b9e8bd80a98fe92b84b1bfda82e4e939ccb1fc1e) - add server config option to disable advancement-based book locking *(PR [#334](https://github.com/klikli-dev/modonomicon/pull/334) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#262](https://github.com/klikli-dev/modonomicon/issues/262) opened by [@MuteTiefling](https://github.com/MuteTiefling)*
- [`97c56f2`](https://github.com/klikli-dev/modonomicon/commit/97c56f25e5618ebfa6a96a390e9e59ea2d4078b1) - add 'Recently Unlocked' category view ([#314](https://github.com/klikli-dev/modonomicon/pull/314)) *(PR [#337](https://github.com/klikli-dev/modonomicon/pull/337) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#314](https://github.com/klikli-dev/modonomicon/issues/314) opened by [@DaFuqs](https://github.com/DaFuqs)*

### :bug: Bug Fixes
- [`2c7d917`](https://github.com/klikli-dev/modonomicon/commit/2c7d917775e6614e186d213fbded3c89e4972fd0) - restore block counting logic in multiblock preview renderer *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2b9a992`](https://github.com/klikli-dev/modonomicon/commit/2b9a99218e3c2eeef121f9e43c0e9806796f943e) - add alpha component to HUD text colors in multiblock preview *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b327b97`](https://github.com/klikli-dev/modonomicon/commit/b327b97f0401b6e28ba0381ecf66e7e4f2806e74) - use list of components for ReadAllButton tooltip to support newlines *(PR [#336](https://github.com/klikli-dev/modonomicon/pull/336) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#335](https://github.com/klikli-dev/modonomicon/issues/335) opened by [@klikli-dev](https://github.com/klikli-dev)*


## [release/v26.1-1.126.0] - 2026-03-24
### :sparkles: New Features
- [`afab6ef`](https://github.com/klikli-dev/modonomicon/commit/afab6ef552fe4392a1f19bfb86f1089f88c3e190) - update to 26.1 pre 3 *(PR [#332](https://github.com/klikli-dev/modonomicon/pull/332) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.125.0] - 2026-03-23
### :sparkles: New Features
- [`1d84305`](https://github.com/klikli-dev/modonomicon/commit/1d8430548100221956ee3e4266ec53a24af7ca65) - make release action auto-update mod version in gradle.properties *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`01adac9`](https://github.com/klikli-dev/modonomicon/commit/01adac95bcd570459e8b6338e48985b98f1817b2) - item model path *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.124.2] - 2026-03-22
### :bug: Bug Fixes
- [`63c4ab1`](https://github.com/klikli-dev/modonomicon/commit/63c4ab1c26da6a72b1b7f9fd036ade170b003fd7) - page setup modifies item name default for all of mc *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`262e025`](https://github.com/klikli-dev/modonomicon/commit/262e0256b1dc93af361f90df037f9f72b6a9402e) - page text renders transparent *(PR [#330](https://github.com/klikli-dev/modonomicon/pull/330) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.124.1] - 2026-03-17
### :bug: Bug Fixes
- [`a42e28d`](https://github.com/klikli-dev/modonomicon/commit/a42e28d1dc64f704f1abfdc42dce9e1416adbe7b) - book text offset not taken into account for hover location calculation *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.124.0] - 2026-03-17
### :sparkles: New Features
- [`fe391a4`](https://github.com/klikli-dev/modonomicon/commit/fe391a41d545096379aa6843385aa25152f4c9aa) - add default book text color property *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.123.0] - 2026-03-17
### :sparkles: New Features
- [`0d8c836`](https://github.com/klikli-dev/modonomicon/commit/0d8c836f8fba905cac2316b4e5f725d770f70684) - allow silencing book command executions *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`c0d34a7`](https://github.com/klikli-dev/modonomicon/commit/c0d34a74b67288548a15c31cbb93b3167a68f5df) - tooltip image rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d1b46b4`](https://github.com/klikli-dev/modonomicon/commit/d1b46b405050259f58c7ddb86e20f217bf75b7e9) - bundle datagen for spotlight page *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.122.1] - 2026-03-16
### :bug: Bug Fixes
- [`883e44e`](https://github.com/klikli-dev/modonomicon/commit/883e44eba3e76cdf2bcbf803cc165b6c124b5f85) - use proper mod version variable for fabric mod metadata *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.122.0] - 2026-03-16
### :sparkles: New Features
- [`ee8c3f8`](https://github.com/klikli-dev/modonomicon/commit/ee8c3f82e432939de09b98a09b24be08fa52bb2b) - update to snapshot 10 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3a2305c`](https://github.com/klikli-dev/modonomicon/commit/3a2305c46c45988dff999b140838e729ba9d52c2) - let copilot attempt to fix transparency rendering of inworld multiblocks *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`88e22cd`](https://github.com/klikli-dev/modonomicon/commit/88e22cd7b97e539a36202e7822e41866abad5153) - udate usage of itemstack to itemstacktemplate where vanilla now requires it *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`52e12e0`](https://github.com/klikli-dev/modonomicon/commit/52e12e07b590563d21fad337b38d8b4b6d9680c6) - update various fabric stuffs *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`fbf1701`](https://github.com/klikli-dev/modonomicon/commit/fbf1701b1500893111c45df2d2c689999a0e64fd) - update multiblock preview and book page rendering to 26.1 *(PR [#328](https://github.com/klikli-dev/modonomicon/pull/328) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#326](https://github.com/klikli-dev/modonomicon/issues/326) opened by [@klikli-dev](https://github.com/klikli-dev)*

### :bug: Bug Fixes
- [`79183c0`](https://github.com/klikli-dev/modonomicon/commit/79183c0a099ce1dac1de7fcede44f0f9037439e5) - multiblock rendering in multiblock page *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e4a912b`](https://github.com/klikli-dev/modonomicon/commit/e4a912b009ceba7a914f48786d46b380de426d8c) - entry list text align *(PR [#327](https://github.com/klikli-dev/modonomicon/pull/327) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#324](https://github.com/klikli-dev/modonomicon/issues/324) opened by [@DaFuqs](https://github.com/DaFuqs)*

### :wrench: Chores
- [`3c3820c`](https://github.com/klikli-dev/modonomicon/commit/3c3820c3e1f6fa20ec50246bd4e542115d9e71e9) - reformat *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`764e9e5`](https://github.com/klikli-dev/modonomicon/commit/764e9e5c9127548d27b5ae44025f428a3c640f6b) - rerun datagen with fixed model names *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.121.2] - 2026-03-06
### :bug: Bug Fixes
- [`40f5c99`](https://github.com/klikli-dev/modonomicon/commit/40f5c999c7af1b6c36b091a20881f4323ad221e1) - fabric resource reloading *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.121.1] - 2026-01-11
### :bug: Bug Fixes
- [`6a9b5fb`](https://github.com/klikli-dev/modonomicon/commit/6a9b5fbe5df0a13ee6f62e910e4758ad662355ed) - copy item stack during ingredient rendering to avoid nbt/data component issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.121.0] - 2025-12-27
### :sparkles: New Features
- [`194b9d5`](https://github.com/klikli-dev/modonomicon/commit/194b9d529d427ddfe98499e0a871cc3f84da9835) - Update to 26.1 (snapshot 1) *(PR [#320](https://github.com/klikli-dev/modonomicon/pull/320) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.11-1.120.0] - 2025-12-17
### :sparkles: New Features
- [`da44ab2`](https://github.com/klikli-dev/modonomicon/commit/da44ab22f0f188e0f12377dfd0e61ec4ca08a80e) - update to 1.21.11 (various display bugs, but ready for modders to build against)  *(PR [#318](https://github.com/klikli-dev/modonomicon/pull/318) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.10-1.119.1] - 2025-10-18
### :bug: Bug Fixes
- [`e178f74`](https://github.com/klikli-dev/modonomicon/commit/e178f7431d2dbcbd13f943607502418beea5470a) - override data() on abstract modonomicon language provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.10-1.119.0] - 2025-10-18
### :sparkles: New Features
- [`5395c23`](https://github.com/klikli-dev/modonomicon/commit/5395c232f492a7e9adeb8dbb35fdbe511235d2d3) - re-enable book entity page rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5830e39`](https://github.com/klikli-dev/modonomicon/commit/5830e3913bf727f59735f99bf7a60a6f0c86e0c4) - re-enable book multiblock page rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`7aef1e8`](https://github.com/klikli-dev/modonomicon/commit/7aef1e812000ca4fd7cacfb61e90528a7f7f69c8) - multiblock preview renderer collects BE renderstates into the wrong list *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.10-1.118.0] - 2025-10-13
### :sparkles: New Features
- [`c178737`](https://github.com/klikli-dev/modonomicon/commit/c1787375df17840b5b7ec29ec11a106b6ddca78d) - update to 1.21.10 *(PR [#313](https://github.com/klikli-dev/modonomicon/pull/313) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`ce36067`](https://github.com/klikli-dev/modonomicon/commit/ce36067b16793972a404224b189d3ca1019b0077) - accidentally removed multilayer render logic *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`aa83393`](https://github.com/klikli-dev/modonomicon/commit/aa8339301a66e12d184df460819738d4420beec7) - remove redundant call to super *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.8-1.118.0] - 2025-10-13
### :sparkles: New Features
- [`c178737`](https://github.com/klikli-dev/modonomicon/commit/c1787375df17840b5b7ec29ec11a106b6ddca78d) - update to 1.21.10 *(PR [#313](https://github.com/klikli-dev/modonomicon/pull/313) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.8-1.116.0] - 2025-09-25
### :sparkles: New Features
- [`3fc5bf1`](https://github.com/klikli-dev/modonomicon/commit/3fc5bf13d6ec513c09ce2c4e0164f29a4338c7fa) - initial update to 1.21.8 - some render features are still missing/deactivated *(PR [#310](https://github.com/klikli-dev/modonomicon/pull/310) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`40a6b5a`](https://github.com/klikli-dev/modonomicon/commit/40a6b5ae437a620af4c4d02a59edc6cb281d6eec) - update gradle action version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3e68fc2`](https://github.com/klikli-dev/modonomicon/commit/3e68fc2e4e7f1e4a2786d17014190e5a5d8ee74e) - temporarily disable forge *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.5-1.117.6] - 2025-07-07
### :wrench: Chores
- [`bc7d333`](https://github.com/klikli-dev/modonomicon/commit/bc7d333b02f340d4ca0c7d203c6a226244c6c642) - copy default implementation of getFont() from Screen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.5-1.117.5] - 2025-07-07
### :bug: Bug Fixes
- [`0637e84`](https://github.com/klikli-dev/modonomicon/commit/0637e844f9298a2871c021291458c2afa556276f) - category without category button can be auto opened *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e6057b1`](https://github.com/klikli-dev/modonomicon/commit/e6057b15b141a4a0e362a2b177930e9911c9f123) - small lang fix for category_has_visible_entries *(PR [#297](https://github.com/klikli-dev/modonomicon/pull/297) by [@DaFuqs](https://github.com/DaFuqs))*

### :wrench: Chores
- [`68b020d`](https://github.com/klikli-dev/modonomicon/commit/68b020d6f41c068503f1219d41b587e3d78148fd) - copy default implementation of getFont() from Screen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.5-1.117.3] - 2025-06-27
### :bug: Bug Fixes
- [`78e08c3`](https://github.com/klikli-dev/modonomicon/commit/78e08c3d0f9a7aed2d98c74f829a35b4b125c3d9) - BookModel is missing turnPageSound *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.5-1.117.2] - 2025-05-22
### :bug: Bug Fixes
- [`472bc6c`](https://github.com/klikli-dev/modonomicon/commit/472bc6cba17d507c98cb9d0b24407bedd5805175) - shaped recipe rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`fca406e`](https://github.com/klikli-dev/modonomicon/commit/fca406e050cafb56f4eaf7580a12dc242f976021) - entry icon and background render in front of page *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.5-1.117.1] - 2025-05-18
### :bug: Bug Fixes
- [`0335cb7`](https://github.com/klikli-dev/modonomicon/commit/0335cb7b8ede7dd80cbf603b1b9b01af76cb6cf0) - model manager mixin for latest fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.5-1.117.0] - 2025-04-21
### :sparkles: New Features
- [`9ce738e`](https://github.com/klikli-dev/modonomicon/commit/9ce738e77298873644f614a58c815821b580d025) - update to 1.21.5 *(PR [#292](https://github.com/klikli-dev/modonomicon/pull/292) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.4-1.116.0] - 2025-04-06
### :sparkles: New Features
- [`c74fd10`](https://github.com/klikli-dev/modonomicon/commit/c74fd10be61b4e5aee66187c70f8c2c9b838245d) - enable recipe pages again *(PR [#289](https://github.com/klikli-dev/modonomicon/pull/289) by [@klikli-dev](https://github.com/klikli-dev))*
- [`df47bb7`](https://github.com/klikli-dev/modonomicon/commit/df47bb75f98778d2785f5224438c449913d60db0) - unify initial markdown parsing across modloaders *(commit by [@klikli-dev](https://github.com/klikli-dev))*

## [release/v1.21.4-1.115.0] - 2025-04-05
### :sparkles: New Features
- [`b983377`](https://github.com/klikli-dev/modonomicon/commit/b983377853de7b8d373384e3b973aa47033f5724) - update to 1.21.4 *(PR [#288](https://github.com/klikli-dev/modonomicon/pull/288) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e333b6b`](https://github.com/klikli-dev/modonomicon/commit/e333b6bf7c7b0df9829f342ed45421540795eefe) - update mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.114.1] - 2025-03-24
### :bug: Bug Fixes
- [`eee13be`](https://github.com/klikli-dev/modonomicon/commit/eee13beaef08004162515fbcb8b78e01801f1a18) - GUIs not rendering after viewing book entry *(PR [#287](https://github.com/klikli-dev/modonomicon/pull/287) by [@BluSpring](https://github.com/BluSpring))*


## [release/v1.21.1-1.114.0] - 2025-03-08
### :sparkles: New Features
- [`4bca72a`](https://github.com/klikli-dev/modonomicon/commit/4bca72a85b723c77b6adbc0e98fbee6ce81a46e8) - add datagen functionality to extend books and categories in target mods  *(PR [#284](https://github.com/klikli-dev/modonomicon/pull/284) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#282](https://github.com/klikli-dev/modonomicon/issues/282) opened by [@klikli-dev](https://github.com/klikli-dev)*


## [release/v1.21.1-1.113.0] - 2025-03-05
### :sparkles: New Features
- [`69d5d3b`](https://github.com/klikli-dev/modonomicon/commit/69d5d3b27c5b01e3cfd2c08accb4186114cd7797) - recolor visualize multiblock button for better compat with dark mode *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.112.2] - 2025-02-11
### :bug: Bug Fixes
- [`59f2663`](https://github.com/klikli-dev/modonomicon/commit/59f2663bc5910bebcb74df1f1c413d75c7575dd3) - advancement requesting from server *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.3-1.110.1] - 2024-12-03
### :bug: Bug Fixes
- [`bf6fdcd`](https://github.com/klikli-dev/modonomicon/commit/bf6fdcd8c1c12cb26b6be5720cf95c137dac6dec) - add special handling for SP/LAN to avoid issues with datagen registry holders *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`185bfcf`](https://github.com/klikli-dev/modonomicon/commit/185bfcf77a7456f096f20075d88c087410db86c0) - convert spotlight page codecs to lazy codecs to match itemstack *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.3-1.110.0] - 2024-12-03
### :sparkles: New Features
- [`3662949`](https://github.com/klikli-dev/modonomicon/commit/36629498f4e80975c7b0870aa473511aa2f50278) - allow neo and forge book providers to take custom registry providers *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.3-1.109.2] - 2024-11-19
### :bug: Bug Fixes
- [`d8a8381`](https://github.com/klikli-dev/modonomicon/commit/d8a838149511c0209470b248ee4525bcee7ffcc8) - rendering book icons with resource locations *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0990a0e`](https://github.com/klikli-dev/modonomicon/commit/0990a0e1829ddf8d5699605fa059b776fc35727a) - entry description display, and make them non-required in datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`55b80c1`](https://github.com/klikli-dev/modonomicon/commit/55b80c1af3396c6cf417565a10ea355800b62763) - add comments *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.3-1.109.1] - 2024-11-14
### :bug: Bug Fixes
- [`07c018d`](https://github.com/klikli-dev/modonomicon/commit/07c018d897b2b41ace14311ad1bd46823e50efcb) - publish pipeline *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.3-1.109.0] - 2024-11-13
### :sparkles: New Features
- [`4fe2275`](https://github.com/klikli-dev/modonomicon/commit/4fe227539ff96a3be433558274d2397d97ebfbff) - upgrade neo and fabric to 1.21.3 *(PR [#265](https://github.com/klikli-dev/modonomicon/pull/265) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`317ab24`](https://github.com/klikli-dev/modonomicon/commit/317ab2449a5e2e3287a95fce055dbef7728d405d) - force file change *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.108.3] - 2024-11-09
### :bug: Bug Fixes
- [`34416ba`](https://github.com/klikli-dev/modonomicon/commit/34416ba82466c4e9fa5650ffec45c616dcb9b352) - skeleton skulls render with block atlas *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.108.2] - 2024-10-31
### :bug: Bug Fixes
- [`1348950`](https://github.com/klikli-dev/modonomicon/commit/134895024e704d0f65bac0eee4a5e9d03c480fa2) - stop caching and/or condition tooltips *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c6a66d4`](https://github.com/klikli-dev/modonomicon/commit/c6a66d40150e420eaf4e139bcc5dbff36b095882) - preview rendering of cutout blocks *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.77.4] - 2024-10-24
### :boom: BREAKING CHANGES
- due to [`8207870`](https://github.com/klikli-dev/modonomicon/commit/82078708496a96bfcd88779009e860dd29b6c603) - update to the new neo network system *(commit by [@klikli-dev](https://github.com/klikli-dev))*:

  update to the new neo network system


### :sparkles: New Features
- [`35437ef`](https://github.com/klikli-dev/modonomicon/commit/35437efc5d0fab2b8981b242635d486def733726) - upgrade to 1.20.2 *(PR [#154](https://github.com/klikli-dev/modonomicon/pull/154) by [@klikli-dev](https://github.com/klikli-dev))*
- [`571dcaf`](https://github.com/klikli-dev/modonomicon/commit/571dcafa55b9dc9b87f18752ec1d647f8ad86a5a) - make datagen available for fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a98bb85`](https://github.com/klikli-dev/modonomicon/commit/a98bb858191f3d148664ef53bc00f5fe3caaad25) - proper mc classpath setup *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ffad9b2`](https://github.com/klikli-dev/modonomicon/commit/ffad9b263ce510eaba44b594e4807252bab14605) - allow custom texture size for book icons *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`61fb319`](https://github.com/klikli-dev/modonomicon/commit/61fb319be1e09d3aa9a5b5826172a2698dfe4d02) - upgrade to 1.20.4 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ef40091`](https://github.com/klikli-dev/modonomicon/commit/ef40091d91139d75d88b7b7c554ec18138e41d14) - allow predicate state matchers to not count towards block total count of multiblock *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6ae19a8`](https://github.com/klikli-dev/modonomicon/commit/6ae19a8cbcd4cbb443184941001e88f4d846aae4) - add fluid rendering to multiblocks *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8207870`](https://github.com/klikli-dev/modonomicon/commit/82078708496a96bfcd88779009e860dd29b6c603) - update to the new neo network system *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c527e26`](https://github.com/klikli-dev/modonomicon/commit/c527e26bdd4b1cf6fb5fdb3f61e011185ea3812a) - add helper for constructing entry pages more conveniently *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0021dce`](https://github.com/klikli-dev/modonomicon/commit/0021dce2f047be86a26d1bae92131675071c48f7) - add entry provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e7ac009`](https://github.com/klikli-dev/modonomicon/commit/e7ac009123946ae2f86c5f92014db2162ba4face) - add text helper to entry provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1bf0591`](https://github.com/klikli-dev/modonomicon/commit/1bf059187d1f657fc029f7b97448c70b3c00e007) - add command to reload resource+ datapacks *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`fd38e97`](https://github.com/klikli-dev/modonomicon/commit/fd38e97f42820fa84d3de472bd228e14cf7d2aa8) - better default font and allow changing font per book *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`853b8e1`](https://github.com/klikli-dev/modonomicon/commit/853b8e1964e4a13454fb4c80d8a422da61ccecfb) - re-establish reuse compliance *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`513a6da`](https://github.com/klikli-dev/modonomicon/commit/513a6dafaca6b2d120b919798defce3deab3e715) - add category hint to links to locked entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`96efa61`](https://github.com/klikli-dev/modonomicon/commit/96efa61c880c27279190ff7c7a6358f9e242c2f1) - add showWhenAnyParentUnlocked to entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b6d4cdf`](https://github.com/klikli-dev/modonomicon/commit/b6d4cdfd9d860eafb2dd9799df8d05b0b965efd7) - add mouse navigation *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e0e92d0`](https://github.com/klikli-dev/modonomicon/commit/e0e92d0f74d9f1568fcb435f3e8287e74a5a41a9) - add backspace as hotkey for "back" *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c9c83d4`](https://github.com/klikli-dev/modonomicon/commit/c9c83d4e9c69ab0d9ac7c3e74f5390726647c7e3) - update past neo breaking changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c282c9a`](https://github.com/klikli-dev/modonomicon/commit/c282c9a55cfa21ef83582ec9b2cc69a61f40e66b) - add a configurable zoom factor to category backgrounds *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0668799`](https://github.com/klikli-dev/modonomicon/commit/0668799c0190bdf6692c45c324cc4c6e3891c548) - enable jei integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`966d497`](https://github.com/klikli-dev/modonomicon/commit/966d49710d668762be7e355bffb21d0ebae9e74a) - refactor builder pattern for remaining model classes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b09637b`](https://github.com/klikli-dev/modonomicon/commit/b09637b8d280b8bd0869228c6f17a3b985033d08) - make condition children available *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3f117ba`](https://github.com/klikli-dev/modonomicon/commit/3f117baa18e9b1b2afc77f55c2ed8ed83f8596d6) - Add conditions to individual pages - Port to 1.20.4 ([#176](https://github.com/klikli-dev/modonomicon/pull/176)) - thanks @Electro593 *(commit by [@Electro593](https://github.com/Electro593))*
- [`189eab2`](https://github.com/klikli-dev/modonomicon/commit/189eab21fc58b1a3ff893d8c8ebaa43a91a49307) - allow conditions to prevent loading of content entirely *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`524d535`](https://github.com/klikli-dev/modonomicon/commit/524d53580d3e179f531a8f415a883b0744559bca) - change getPath on BookProvider.java to protected *(PR [#182](https://github.com/klikli-dev/modonomicon/pull/182) by [@GaeaKat](https://github.com/GaeaKat))*
- [`214ad8d`](https://github.com/klikli-dev/modonomicon/commit/214ad8d0990c6cfc6fab9085221dd55ed958b5d8) - update to latest commonmark *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`546cdbf`](https://github.com/klikli-dev/modonomicon/commit/546cdbf8ec04781f22f4c6e0e42aecec1cdaef79) - better advancement condition tooltip handling *(PR [#192](https://github.com/klikli-dev/modonomicon/pull/192) by [@klikli-dev](https://github.com/klikli-dev))*
- [`1b21d71`](https://github.com/klikli-dev/modonomicon/commit/1b21d713e70273b2530fce86eaa8e7a48e854371) - Added BookCategoryHasEntriesCondition ([#194](https://github.com/klikli-dev/modonomicon/pull/194)) - thanks @DaFuqs *(commit by [@DaFuqs](https://github.com/DaFuqs))*
- [`cb316c2`](https://github.com/klikli-dev/modonomicon/commit/cb316c226fb35b5e434b5c9c178164b805efeb5d) - The Navigationing ([#197](https://github.com/klikli-dev/modonomicon/pull/197)) - thanks @DaFuqs *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`67fd16a`](https://github.com/klikli-dev/modonomicon/commit/67fd16afecacfbf60098bdfae42d8d5404df4ca5) - make modonomicon content registrations threadsafe *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`29e124e`](https://github.com/klikli-dev/modonomicon/commit/29e124ed866d60f9f46bd0c9513069400e9681a4) - forge support for 1.20.4 *(PR [#203](https://github.com/klikli-dev/modonomicon/pull/203) by [@klikli-dev](https://github.com/klikli-dev))*
- [`cb83152`](https://github.com/klikli-dev/modonomicon/commit/cb83152f762691f8af2656df691c073e0fa1aaa3) - upgrade to 1.20.5 *(PR [#204](https://github.com/klikli-dev/modonomicon/pull/204) by [@klikli-dev](https://github.com/klikli-dev))*
- [`37b0a81`](https://github.com/klikli-dev/modonomicon/commit/37b0a81c6895745db38443c41141667c7f506f23) - update to 1.20.6 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6a472c3`](https://github.com/klikli-dev/modonomicon/commit/6a472c318aed9c4047db10fbd61a6ce882f0382e) - Dynamic BookEntries *(PR [#202](https://github.com/klikli-dev/modonomicon/pull/202) by [@klikli-dev](https://github.com/klikli-dev))*
- [`695adda`](https://github.com/klikli-dev/modonomicon/commit/695adda40c7628a1646c6306ab87a18b5f374b56) - Catch errors on entry rendering sooner ([#205](https://github.com/klikli-dev/modonomicon/pull/205)) - thanks @DaFuqs *(commit by [@DaFuqs](https://github.com/DaFuqs))*
- [`5bf0291`](https://github.com/klikli-dev/modonomicon/commit/5bf02914e0755eb25a241e01d424dcd804cb9993) - Use FastUtil instead of regular Java collections *(PR [#206](https://github.com/klikli-dev/modonomicon/pull/206) by [@klikli-dev](https://github.com/klikli-dev))*
- [`09572c7`](https://github.com/klikli-dev/modonomicon/commit/09572c7ed1ace995a7832c0458ff87be0c940ce0) - enable forge support *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`49ba482`](https://github.com/klikli-dev/modonomicon/commit/49ba482866eb317a1496d7c66853144dc12c3618) - update neo to 1.21 *(PR [#208](https://github.com/klikli-dev/modonomicon/pull/208) by [@klikli-dev](https://github.com/klikli-dev))*
- [`9202a66`](https://github.com/klikli-dev/modonomicon/commit/9202a668355d909eda4ad26069db1b4d9e2ea965) - update neo to 1.21-rc1 and add fabric support *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`876edd8`](https://github.com/klikli-dev/modonomicon/commit/876edd8df9097b5ba46204250ceb215b3311676e) - add auto-open entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0311384`](https://github.com/klikli-dev/modonomicon/commit/03113845b197b9915e7c3fb2fc1a1324091b8fe0) - release-ready for fabric 1.21 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e245bde`](https://github.com/klikli-dev/modonomicon/commit/e245bde9bf2b39972c19e92cc0dff6f245789496) - allow books or individual categories to use "index" mode (patchouli style books) *(PR [#214](https://github.com/klikli-dev/modonomicon/pull/214) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#209](https://github.com/klikli-dev/modonomicon/issues/209) opened by [@klikli-dev](https://github.com/klikli-dev)*
- [`24b0e7a`](https://github.com/klikli-dev/modonomicon/commit/24b0e7a7b2d6cf19c86835e4a53f3d84323000be) - add support for neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d8c77cd`](https://github.com/klikli-dev/modonomicon/commit/d8c77cd275ed701707069984839571b440d7072c) - add forge support *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2a661e7`](https://github.com/klikli-dev/modonomicon/commit/2a661e7369cdb3278b8b945c06e9cf38653ef753) - improve datagen providers and update demo book to latest formats *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e5ce811`](https://github.com/klikli-dev/modonomicon/commit/e5ce81159ac554ce73952b2224ed78878c020734) - update datagen to use the provider + subprovider pattern vanilla favours *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3e18a8c`](https://github.com/klikli-dev/modonomicon/commit/3e18a8ced34aeaeeaa56069fa558b6d70c0966e4) - Leaflets *(PR [#216](https://github.com/klikli-dev/modonomicon/pull/216) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#210](https://github.com/klikli-dev/modonomicon/issues/210) opened by [@klikli-dev](https://github.com/klikli-dev)*
- [`85ebabf`](https://github.com/klikli-dev/modonomicon/commit/85ebabfcbcad67ab2aa548cafbdc5927d9edc357) - single page view *(PR [#217](https://github.com/klikli-dev/modonomicon/pull/217) by [@klikli-dev](https://github.com/klikli-dev))*
- [`c04ceca`](https://github.com/klikli-dev/modonomicon/commit/c04cecadf8dca3f79be0beab0343e14c9a0ec7cb) - add modonomicon to chiseled bookshelf tag *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2ee5907`](https://github.com/klikli-dev/modonomicon/commit/2ee590713c5faa6254c98252dcf0ce1d07a61b42) - add legacy datagen providers for easier migration and per-modloader sub provider registration helpers *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f9d9134`](https://github.com/klikli-dev/modonomicon/commit/f9d9134121e13f8097d6a94a9f7386e52364dc3d) - switch to Fastutil synchronized maps *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`726e81f`](https://github.com/klikli-dev/modonomicon/commit/726e81fe214f0c7aee6ff755ef0a129d272417ae) - add common base for category providers *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`872da1c`](https://github.com/klikli-dev/modonomicon/commit/872da1c0fd4eed05bac688618a66cfaa86b533aa) - Bookmarks *(PR [#219](https://github.com/klikli-dev/modonomicon/pull/219) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#218](https://github.com/klikli-dev/modonomicon/issues/218) opened by [@klikli-dev](https://github.com/klikli-dev)*
- [`bf81ada`](https://github.com/klikli-dev/modonomicon/commit/bf81ada10631f5465494cf802f41fcc644783f72) - enable JEI integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0d17337`](https://github.com/klikli-dev/modonomicon/commit/0d173379fcb792d2c1a276872c4d059e0dbc8bbd) - streamline datagen api for language *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9d2699e`](https://github.com/klikli-dev/modonomicon/commit/9d2699e6e06f40ae0b33600deb1e8f83d3cd9363) - add index mode category provider as convenient parent *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b96a3b6`](https://github.com/klikli-dev/modonomicon/commit/b96a3b647faa9d3424d77963e9e471b4d73b5ebf) - add index mode entry provider as convenient parent *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4494a04`](https://github.com/klikli-dev/modonomicon/commit/4494a04a18468d97ca3144624096d6b7ff6819cd) - rework lang datagen to accept a biconsumer<string,string> *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`34f17b2`](https://github.com/klikli-dev/modonomicon/commit/34f17b23cfe1c5b48eeea127736e678c0d7bddc4) - scale down too-long entries in index screens *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ee6c0d7`](https://github.com/klikli-dev/modonomicon/commit/ee6c0d79f6ee58d247a896b50e83a66ba3aa9957) - add lectern compatibility for modonomicon books *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`93c85ad`](https://github.com/klikli-dev/modonomicon/commit/93c85ad274070eeda1d9b6434c43f1ba821bd833) - allow image pages to use either legacy rendering (200x200px out of 256) by using .withLegacyRendering(true) or render the full imageor *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e2d735d`](https://github.com/klikli-dev/modonomicon/commit/e2d735d76ec12b30558b8fe8874abf83e257a4a6) - add page scaling if text is longer than fits on default text size *(PR [#224](https://github.com/klikli-dev/modonomicon/pull/224) by [@klikli-dev](https://github.com/klikli-dev))*
- [`e9df55f`](https://github.com/klikli-dev/modonomicon/commit/e9df55f63a9c8d12ee66f1d8abbba4aa7cab300a) - make inactive category buttons slightly darker to highlight the active one better *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1e9221d`](https://github.com/klikli-dev/modonomicon/commit/1e9221d1fee9d43f1060427c348bf4a1faedba2c) - add EntryType.ENTRY_LINK ([#227](https://github.com/klikli-dev/modonomicon/pull/227)) - thanks @DaFuqs *(commit by [@DaFuqs](https://github.com/DaFuqs))*
- [`9b352b3`](https://github.com/klikli-dev/modonomicon/commit/9b352b3c7104663e7b0d47d529305eeb7dd553f6) - add datamodel for entry link entry type *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c854d91`](https://github.com/klikli-dev/modonomicon/commit/c854d913529a0286543899b3dd10901416360806) - always display modonomicons in the modonomicon creative tab *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a5f5847`](https://github.com/klikli-dev/modonomicon/commit/a5f584700e67421a9189b1df54dc79960c55516e) - add configurable max scroll for categories *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`da04457`](https://github.com/klikli-dev/modonomicon/commit/da0445719e1d9d076f85fa577173b1b7506f5431) - add additional offset to entry map to shift entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7240b04`](https://github.com/klikli-dev/modonomicon/commit/7240b043e649f6a1e7884294150a77b11a26d912) - Allow more than 13 categories per book by adding scroll buttons *(PR [#233](https://github.com/klikli-dev/modonomicon/pull/233) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#159](https://github.com/klikli-dev/modonomicon/issues/159) opened by [@DaFuqs](https://github.com/DaFuqs)*
- [`87ee999`](https://github.com/klikli-dev/modonomicon/commit/87ee99950f385fa365fa1de5d958941176256f1c) - update past neo breaking changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`db5d19f`](https://github.com/klikli-dev/modonomicon/commit/db5d19fe7beb7a1acd940a4e51ee4803a512e5dd) - add config screen for neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`42fb37d`](https://github.com/klikli-dev/modonomicon/commit/42fb37d996f78395910f7a8461d655070739cae4) - improve unlock state sync backlog handling - thanks @Xaikii *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`cedc7b0`](https://github.com/klikli-dev/modonomicon/commit/cedc7b07207d8dbd38e8b26e81914f9b0fe4d060) - improve EntryClickedEvent and enable it on index mode categories *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`62d952f`](https://github.com/klikli-dev/modonomicon/commit/62d952f71921275d5ccb97fb4c16d7b0e405e3ca) - add EntryFirstReadEvent *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`20c64c2`](https://github.com/klikli-dev/modonomicon/commit/20c64c21b18846132fae587845e34b70e5a4bad7) - update release stuff to 1.21.1 while keeping 1.21 backward compat *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e19e3f1`](https://github.com/klikli-dev/modonomicon/commit/e19e3f197225a9d90ea7a32844c4356dc9b50506) - enable jei integration and downgrade minimum required jei version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d9294d1`](https://github.com/klikli-dev/modonomicon/commit/d9294d1d8d6aed586cb0bafab409dd21123afde7) - Various improvements around entry unlocks ([#245](https://github.com/klikli-dev/modonomicon/pull/245)) - thanks @DaFuqs *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a69c8fd`](https://github.com/klikli-dev/modonomicon/commit/a69c8fd8bb54baa9f4c3259c70ab1241ffd7e296) - allow book icons to use components *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3c2bb48`](https://github.com/klikli-dev/modonomicon/commit/3c2bb4844b1f99294c03000f826e7caaebd955d1) - support itemstacks as spotlights (unlike ingredients they support components) *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`da3dfeb`](https://github.com/klikli-dev/modonomicon/commit/da3dfeb9361c492316168c6eaba24ce12e186c87) - add .registries() to modonomicon book, category and entry providers *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4603696`](https://github.com/klikli-dev/modonomicon/commit/46036960fa297a0301bf98f2a5a2cf3d46757ebe) - add allowOpenBooksWithInvalidLinks *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2a5920c`](https://github.com/klikli-dev/modonomicon/commit/2a5920c6459acc104b306a8267a431b01b0e7fcc) - allow leaflet entries to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`399ab1c`](https://github.com/klikli-dev/modonomicon/commit/399ab1c9a35e463674b12afc5b96f269ff936c7f) - allow EntryToOpen in categories to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`bd1019a`](https://github.com/klikli-dev/modonomicon/commit/bd1019a1023c542aeddc4b4951f0fe6078e37952) - allow entry category field to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`68e5375`](https://github.com/klikli-dev/modonomicon/commit/68e537546f66839ac9f977701d57dcf4bb6a9b86) - allow entry parents to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b1be07b`](https://github.com/klikli-dev/modonomicon/commit/b1be07b29a35f35d29dd7771bd1fc45aebdb83f2) - allow multiblock id in pages to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3d52866`](https://github.com/klikli-dev/modonomicon/commit/3d52866d06b60ee10d62072c2cae2bb596f085d8) - allow category and entry ids in conditions to be without rpefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f50cc7f`](https://github.com/klikli-dev/modonomicon/commit/f50cc7fdc877bc822f2e1285cecf4d87bf3f1a26) - allow category and entry links to use target ids without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b55d89f`](https://github.com/klikli-dev/modonomicon/commit/b55d89f24ef68ec275218b50f5d66c6435ec66f0) - allow entries to use command ids without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1463e45`](https://github.com/klikli-dev/modonomicon/commit/1463e454502d719d86b4459a1161d159726b51bd) - expose current previewed multiblock to API *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`dc83196`](https://github.com/klikli-dev/modonomicon/commit/dc8319657e2777e2f0f86423b9902c2a01c87013) - add handling for multible BE blocks in a block tag in a multiblock *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`544671c`](https://github.com/klikli-dev/modonomicon/commit/544671cf6ea5f39981192e56790da1f48621ec19) - allow text on recipe pages with 2 recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`486c785`](https://github.com/klikli-dev/modonomicon/commit/486c785fb56309d26a00f4c25dc3534a833e2243) - advancement condition tooltip bug *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`38bc0fb`](https://github.com/klikli-dev/modonomicon/commit/38bc0fbf5b8aa9cef6667efae0a23a7050b00d65) - tooltip says eye icon is left but it is right *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`dd7469b`](https://github.com/klikli-dev/modonomicon/commit/dd7469b2bca1ae72533f433036327c95c6b33f89) - duplicate strategy for neo sources jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0a35282`](https://github.com/klikli-dev/modonomicon/commit/0a3528244c759fe2b00d2ab62e3fcf3b4f4b3562) - ground layer padding extra rows too short *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`eeb900e`](https://github.com/klikli-dev/modonomicon/commit/eeb900e68809ee04c2870f3387b08b757af0469b) - modonomicons not showing in creative tab until reload *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4c3c669`](https://github.com/klikli-dev/modonomicon/commit/4c3c66992fa2af2fd29ebba2861b12721062ab0a) - creative tabs for fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5cd7dc8`](https://github.com/klikli-dev/modonomicon/commit/5cd7dc81eb480a64ff9d5e978f4a7885aba3ec9e) - neo creative tab registry access *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a9eca6f`](https://github.com/klikli-dev/modonomicon/commit/a9eca6f3b67dbd2988966358b40e264282b49ee5) - make book preprender abort if build failed to allow smoother error handling when opening book *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`795e471`](https://github.com/klikli-dev/modonomicon/commit/795e4710cb2ceeef69fc41a3ab2a50b325e6376d) - connection arrow sometimes renders in front of entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8acd6d3`](https://github.com/klikli-dev/modonomicon/commit/8acd6d3e3b2b0da56b8d039aa8ddb20a362fd9a5) - force book update and sync after reload command *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`067a5e1`](https://github.com/klikli-dev/modonomicon/commit/067a5e171b403023b2b0dffe79fb6c1da2b00976) - add workaround for client not receiving book save state *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`54a4407`](https://github.com/klikli-dev/modonomicon/commit/54a4407faef0f5e61869ee82ecd0795288d3bc68) - Spotlight page shows tooltip twice if on the right side *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1141dce`](https://github.com/klikli-dev/modonomicon/commit/1141dceb2fef5c505d39b221e26827e2a2f5d227) - switching between book entries sometimes creates two content screens on top of each other *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a73e4cc`](https://github.com/klikli-dev/modonomicon/commit/a73e4cc64a733cd4e359b4efaa896c7a13b3912e) - method signature changed in 1.20.4 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3d3f520`](https://github.com/klikli-dev/modonomicon/commit/3d3f52019c2fb3cfead10b2bc0ea7869323524a7) - in SP multiblocks and books get cleared on simulated network sync *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8d8f890`](https://github.com/klikli-dev/modonomicon/commit/8d8f89000a865a1530373188b5ccba5f059df3b2) - crash due to missing instanceof check *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e6b2265`](https://github.com/klikli-dev/modonomicon/commit/e6b2265573d535759424eea0dab3ad0c43428c7d) - line_reversed for parents *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ccb2410`](https://github.com/klikli-dev/modonomicon/commit/ccb2410e54af66e5564cc43db5104af980033232) - missing builder methods for frame textures on the book model *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ce694be`](https://github.com/klikli-dev/modonomicon/commit/ce694bea88cc84aada83e496fd5eeb8a2a491fa2) - add error handling for unexpected booktextholder render issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`36e047d`](https://github.com/klikli-dev/modonomicon/commit/36e047d552040148deebbba69c5cb821228068bc) - CJK character render issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2a06735`](https://github.com/klikli-dev/modonomicon/commit/2a067357bacaf3e15a5f490520a4af64807fe83e) - convert entry unlocked condition handling into generic multipass handling *(PR [#174](https://github.com/klikli-dev/modonomicon/pull/174) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#173](https://github.com/klikli-dev/modonomicon/issues/173) opened by [@Cmdpro](https://github.com/Cmdpro)*
- [`b8ee85b`](https://github.com/klikli-dev/modonomicon/commit/b8ee85b72f804cac753e49bade9065c8986c6a23) - fontFallbackLocales not used on language change *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`eb626b0`](https://github.com/klikli-dev/modonomicon/commit/eb626b08be8171a81b704075ff9199c41e514368) - switch to nbt codec instead of json for book state network sync *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2308b4f`](https://github.com/klikli-dev/modonomicon/commit/2308b4ffce9a6c2c51794b1f19c45c2f2afb1bf3) - fixed typo in recipe error message + Fixed book not loading when an entry has an invalid parent *(PR [#190](https://github.com/klikli-dev/modonomicon/pull/190) by [@DaFuqs](https://github.com/DaFuqs))*
- [`5c92322`](https://github.com/klikli-dev/modonomicon/commit/5c9232287a20dc659ed5e6b6597dd6f065fa5909) - book link target text fetching *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`384d68e`](https://github.com/klikli-dev/modonomicon/commit/384d68e0b8e4b5c20ced6f8d9c86ff28b5ceb00d) - small curves reversed rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a69fba0`](https://github.com/klikli-dev/modonomicon/commit/a69fba01cdbd49883f0b1ab07fc5d8b5901ade20) - Added missing lang for condition.mod_loaded ([#193](https://github.com/klikli-dev/modonomicon/pull/193))  - thanks @DaFuqs *(commit by [@DaFuqs](https://github.com/DaFuqs))*
- [`2d2f984`](https://github.com/klikli-dev/modonomicon/commit/2d2f984e0ebe8b6b81b72be633f653963b24f007) - crash when clicking redirect entry in search screen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`fcb5ac1`](https://github.com/klikli-dev/modonomicon/commit/fcb5ac1b5c1d2ee8b007f4701590a8f718098379) - github action *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`339ebad`](https://github.com/klikli-dev/modonomicon/commit/339ebadc3dbc1380ed9d0a7a7db0c8355e0ed8c3) - github action java version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4eb2c70`](https://github.com/klikli-dev/modonomicon/commit/4eb2c70617d5712e7b5e4ca1f85fa730e347c6b2) - workaround for use of internal commonmark modules in extensions *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`248f556`](https://github.com/klikli-dev/modonomicon/commit/248f556977594bb1ca313780d151ce48948e5009) - copy remaining internal commonmark classes to modonomicon *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a049c8f`](https://github.com/klikli-dev/modonomicon/commit/a049c8f74c1b2aa305143bc585ad4bdf12c67e83) - use of StreamCodec.unit requires singeltons *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b5c0225`](https://github.com/klikli-dev/modonomicon/commit/b5c0225a2e9e0d4d4e90a52327d280a602ad9bbb) - creative mode tab double registration *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`54a626b`](https://github.com/klikli-dev/modonomicon/commit/54a626bca7c0ab32034fb199279b9ec78fee2bca) - book closes entirely in some cases instead of closing the open entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`323a0ff`](https://github.com/klikli-dev/modonomicon/commit/323a0ff86800f8273d0d8e968ae5ab4e68b06ed2) - add custom anti-duplication handling for creative tabs *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5765bc5`](https://github.com/klikli-dev/modonomicon/commit/5765bc5967724f4c942d18e2fb6da7b96e3083bb) - creative tab crash related to search tab *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`340bccb`](https://github.com/klikli-dev/modonomicon/commit/340bccb0659d5dae14e7aab0364840a850a024db) - default zoom multiplier wrong by a factor 512 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`679d4d7`](https://github.com/klikli-dev/modonomicon/commit/679d4d78377e7408e97b73a6bcf63f5030c6f887) - store open entry in category properly *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a24fb60`](https://github.com/klikli-dev/modonomicon/commit/a24fb601887c59790e620f262c8a291d33605261) - redirect entry in history prevents opening category *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`88cca46`](https://github.com/klikli-dev/modonomicon/commit/88cca463f815442f4351ffa096266cd2c2da4713) - Clicking a category opens up an entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9f9e334`](https://github.com/klikli-dev/modonomicon/commit/9f9e33448b78d441d277832e8dfd483df9f59e1f) - enable neo release in CI/CD .. otherwise the neo support is very theoretical only *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3b0ce65`](https://github.com/klikli-dev/modonomicon/commit/3b0ce6500c72163cca8525d06ae8e5afc0bd6d7a) - duplicate id in github action *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3b7fa50`](https://github.com/klikli-dev/modonomicon/commit/3b7fa50023159b99f7be223f71cd8327e7bdd4e7) - attempted fix for yet another github action issue *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e6ebd32`](https://github.com/klikli-dev/modonomicon/commit/e6ebd32608ee3b55b8b35fc23c3dd9d2bab22e85) - github actions invalid field *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`abfa77c`](https://github.com/klikli-dev/modonomicon/commit/abfa77c26408ea0bbfb66a32512d6b5cf9c69f27) - datagen minor issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5ccffc5`](https://github.com/klikli-dev/modonomicon/commit/5ccffc593ce5120501bd5afc37756dc9a6a27baa) - book data issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7460798`](https://github.com/klikli-dev/modonomicon/commit/74607980fcb1798dac9d5ee95599e0e8f3814548) - parent macros are not being used *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1393c09`](https://github.com/klikli-dev/modonomicon/commit/1393c0912958627aebcfb8b631408602da11f951) - entry provider does not use parent macros *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9073223`](https://github.com/klikli-dev/modonomicon/commit/90732231fcb7791f1a5200014233c383beca943b) - book tooltip does not show *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6166590`](https://github.com/klikli-dev/modonomicon/commit/6166590100550a58cb1dfb3aee7e1fcb59029322) - search button shows extra bar *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d2e4a4c`](https://github.com/klikli-dev/modonomicon/commit/d2e4a4c44ed7e17855d94050f1024224f4a43ed8) - scale book and category titles in index mode if too long *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3db0f38`](https://github.com/klikli-dev/modonomicon/commit/3db0f38bbadd0062748fd8104bc638d4d691e327) - re-add categoryId() to categoryproviderbase *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f3d71d9`](https://github.com/klikli-dev/modonomicon/commit/f3d71d94b85ab392424376e3d5c4650c73f58cb5) - scale category index entries if they are too long *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9325cf7`](https://github.com/klikli-dev/modonomicon/commit/9325cf7ca2dc3b3b3122eb7356a596d5d4f8fa50) - re-add pack.mcmeta, unlike other loaders forge needs it *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f4c48c3`](https://github.com/klikli-dev/modonomicon/commit/f4c48c34ad36f5fbc4a42a18f38597d3702d2146) - prevent error if no book save data is found on level load *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0cf925d`](https://github.com/klikli-dev/modonomicon/commit/0cf925d5b71ead74537393646f27b12c50e1c84d) - npe in legacy book provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f2ee1f4`](https://github.com/klikli-dev/modonomicon/commit/f2ee1f43ec908fae8859880f9b5ea2cb5049d002) - unify pause behaviour for all book screens *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`835b9da`](https://github.com/klikli-dev/modonomicon/commit/835b9da18f89057002572af7aadc4b4d9e269179) - endless loop when checking clicked component style on recipe pages with 2 recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5596ec7`](https://github.com/klikli-dev/modonomicon/commit/5596ec7cdc26a057af0dfade1e2661332c9935e4) - crash due to handing resource location to translation component *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9352eae`](https://github.com/klikli-dev/modonomicon/commit/9352eaee3484e527a4cb8fd1b625f0577a9d496b) - book font setting is not used for list enumerator characters *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`00ca5b2`](https://github.com/klikli-dev/modonomicon/commit/00ca5b2d517fdd55ab214904c7df394d101920ee) - component hover/click detection scaling *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`803df6a`](https://github.com/klikli-dev/modonomicon/commit/803df6a46d88e99e5ca3fc550357e94eb5fe776d) - forge jarinjar leads to duplicate module on classpath for dependants *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ac28b0c`](https://github.com/klikli-dev/modonomicon/commit/ac28b0c818aff6f0c31aef13b96867aa6fc6717c) - potential resource leak in updateAndSyncFor *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`350d635`](https://github.com/klikli-dev/modonomicon/commit/350d6352c9583656b5cdc895641e4f88c1bd9831) - set correct (new) modonomicon logo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f83a503`](https://github.com/klikli-dev/modonomicon/commit/f83a503f6d04aa7c8d2b7e2896a0348bb16c05ac) - allow one multiblock preview to replace the next, instead of closing it *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`887e4d9`](https://github.com/klikli-dev/modonomicon/commit/887e4d99fdff734ce7a465f3de07d54b1baaa399) - server crash due to neo config screen registered on both sides *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`269c492`](https://github.com/klikli-dev/modonomicon/commit/269c49281e879a31ef7548e4069f1ee419d10000) - actually fix neo config screen crash *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`be1470f`](https://github.com/klikli-dev/modonomicon/commit/be1470fab6c07cab8e987367a942d62d5a27aa50) - jei integration file excluded from sources *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`dafd1cf`](https://github.com/klikli-dev/modonomicon/commit/dafd1cf94c93182da7be795541c6ec879040c14d) - crashes when previewing multiblocks with multiple block entities in the world *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`34af98b`](https://github.com/klikli-dev/modonomicon/commit/34af98b2427347f4bf55282024ff91eb4aa8f783) - rare crash during entity join *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`844ad77`](https://github.com/klikli-dev/modonomicon/commit/844ad77651bbe1a429f5fc7de5296fe27513a1de) - mouse snaps to center when opening entries in certain cases *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9c47dfa`](https://github.com/klikli-dev/modonomicon/commit/9c47dfa30b397319466508470f44367fa0d03696) - book icons with texture ignore tint *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`dd23aa8`](https://github.com/klikli-dev/modonomicon/commit/dd23aa8ffecc67042fbd76875e0ea6dc130c41c5) - github tag version not used in jar versioning *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`fb1cf98`](https://github.com/klikli-dev/modonomicon/commit/fb1cf98af11b58398c7c33079e9aa07cfaccc9d7) - lectern interaction *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9c55805`](https://github.com/klikli-dev/modonomicon/commit/9c5580585f4ce2112e347a1a747a16f8cd30f68a) - take text offsets into account on all text based pages when detecting click/hover style *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0b873dc`](https://github.com/klikli-dev/modonomicon/commit/0b873dc49da258c442d46eba05256626930451da) - books and leaflets stack *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c42a797`](https://github.com/klikli-dev/modonomicon/commit/c42a797f8b38768e5564fa2ef2754a642c9315f8) - remove test recipe *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4dd1de0`](https://github.com/klikli-dev/modonomicon/commit/4dd1de03016e4db30f5af3ca4d437bcd3bad9253) - crash when clicking title in book with missing data *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0406e29`](https://github.com/klikli-dev/modonomicon/commit/0406e298faac73567f77d09073e50b311158d995) - registry access null on forge and fabric during data loading *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`53aed77`](https://github.com/klikli-dev/modonomicon/commit/53aed77deb2d15e1a5d06e23290a3ad8b7a1efb8) - book page loading for content entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1141abe`](https://github.com/klikli-dev/modonomicon/commit/1141abe5fe76ae54c576591427378be6f5856906) - remove creative tab order instructions for neoforge *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`08a111b`](https://github.com/klikli-dev/modonomicon/commit/08a111bae328f31708386d459f459a22d8a3b3bd) - back navigation not working consistently *(PR [#254](https://github.com/klikli-dev/modonomicon/pull/254) by [@klikli-dev](https://github.com/klikli-dev))*
- [`b851f69`](https://github.com/klikli-dev/modonomicon/commit/b851f69708cb5e1a3a109362c9a710a6f1ca454b) - be blockstate validity check differs across modloaders *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8411bf0`](https://github.com/klikli-dev/modonomicon/commit/8411bf035bf03324a1d0d63c809d853f12cfe8fa) - add books to modonomicon tab by default on forge and fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1348950`](https://github.com/klikli-dev/modonomicon/commit/134895024e704d0f65bac0eee4a5e9d03c480fa2) - stop caching and/or condition tooltips *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`3e17397`](https://github.com/klikli-dev/modonomicon/commit/3e17397e6807d7e683a353e565c0f8c6e81a7512) - make field final *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`30c6bd9`](https://github.com/klikli-dev/modonomicon/commit/30c6bd9b49f6f0292cffe03630a214b8a89720d7) - refactor *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`888fb46`](https://github.com/klikli-dev/modonomicon/commit/888fb46b94ed1d37de280e6593f95dd940fc8ee3) - update mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`31aa78f`](https://github.com/klikli-dev/modonomicon/commit/31aa78ff1522d080d5edb4843d3a4a1590df80e4) - update workflow *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d240404`](https://github.com/klikli-dev/modonomicon/commit/d240404e37fafc9baa3cf7b15a7c0977a516ab96) - remove unused build instruction *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2a96010`](https://github.com/klikli-dev/modonomicon/commit/2a96010473dd34ef1f335c149a03a6f8fddc0f14) - move most resources to common *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e8f5149`](https://github.com/klikli-dev/modonomicon/commit/e8f5149fd79816c317d921d7ae2030f40f7c71c4) - set gradle project name to mc version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4d0ccd9`](https://github.com/klikli-dev/modonomicon/commit/4d0ccd97ddb75b5bf0fa199e5d44690b2dba46e7) - enable parchment *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`54e2b8b`](https://github.com/klikli-dev/modonomicon/commit/54e2b8bb800cabe5087d4d3903055fbeb8247ca6) - update to latest fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6659794`](https://github.com/klikli-dev/modonomicon/commit/66597948f1131982b97029a3c66eaab547c4ffbf) - set mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`131554b`](https://github.com/klikli-dev/modonomicon/commit/131554b39e1893f61ab454125377245cf8e890c9) - remove modloader from dependencies, is handled via loader config *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7dd4d96`](https://github.com/klikli-dev/modonomicon/commit/7dd4d96ab905348167a31d001e624c331ad8a7e3) - change item link default color *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6e2fb80`](https://github.com/klikli-dev/modonomicon/commit/6e2fb80381f95d208af20b3f9544135b7347ef77) - update publish action *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`140465f`](https://github.com/klikli-dev/modonomicon/commit/140465f8950670197b7884fcf2e04eeaed7f70a3) - update classnames to reflect they are associated with Neo, not Forge *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3d03604`](https://github.com/klikli-dev/modonomicon/commit/3d03604d1bc9f4528a4b9c2635079bbe5d55bf34) - update to latest neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`96e7246`](https://github.com/klikli-dev/modonomicon/commit/96e724695649f0e09af1155e7b3ef1a4302828ce) - prepare recommended replacement for runtimeOnly *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e1fef95`](https://github.com/klikli-dev/modonomicon/commit/e1fef951de574c6e38e2a24c9c4770ebce410173) - prepare for forge 1.20.6 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`283d6ad`](https://github.com/klikli-dev/modonomicon/commit/283d6adba262efc48cc84f8f9e453312e2988ff2) - more preparations for forge 1.20.6 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f3b21df`](https://github.com/klikli-dev/modonomicon/commit/f3b21dfc16f03d47fbaad2eebb18fa66d178fa2e) - re-establish reuse compliance *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ccfc2ad`](https://github.com/klikli-dev/modonomicon/commit/ccfc2ad1eec954e0a3f59a55437c8b80b6307923) - more forge 1.20.6 preparations *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b69e669`](https://github.com/klikli-dev/modonomicon/commit/b69e66924b04ce910a4da699a29617dab0bcff58) - more forge prep *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0e8bfeb`](https://github.com/klikli-dev/modonomicon/commit/0e8bfeb30be2c4c34f6a0381249a98b91de3565b) - small forge prep *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f12b39f`](https://github.com/klikli-dev/modonomicon/commit/f12b39f539dd484ea9ef18d63eeb1b31b7ac8b77) - remove unused test data *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3d2689b`](https://github.com/klikli-dev/modonomicon/commit/3d2689b6196b6329f256082bb0a7fa659b482ce4) - remove test content from game-ready jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`aeb84aa`](https://github.com/klikli-dev/modonomicon/commit/aeb84aaa24ad8dedbc7abd60c84478144cf05f40) - forge experiments *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4f156b2`](https://github.com/klikli-dev/modonomicon/commit/4f156b2781a54365e3b8f85ed2cc3214df7fec76) - setup github action for forge *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`06166b2`](https://github.com/klikli-dev/modonomicon/commit/06166b25bf56d5ef02fc35661aeeb3e46fa7bac0) - update neo version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5166752`](https://github.com/klikli-dev/modonomicon/commit/51667527d76f598195d47aef95eebbb3453775c3) - remove fulfilled todo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0513f08`](https://github.com/klikli-dev/modonomicon/commit/0513f084d8dda187610303978d316a4afbf5eec5) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b500ca0`](https://github.com/klikli-dev/modonomicon/commit/b500ca04afd8c29e5341e345e1c269ec3e27efec) - increase min compat level for mixin to match MC 1.21 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`85e2f0c`](https://github.com/klikli-dev/modonomicon/commit/85e2f0c3248584f2bd0afae22fc1c4ec2920fc9c) - update github actions *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`95c76a2`](https://github.com/klikli-dev/modonomicon/commit/95c76a2152fd36225afd26c6882265731376bd13) - code cleanup *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2311cb9`](https://github.com/klikli-dev/modonomicon/commit/2311cb9f1d66c9094d2f46cf354b54f9dd3c9249) - increase neo version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`712c7b9`](https://github.com/klikli-dev/modonomicon/commit/712c7b9b62d14f1fb44c3663dc68eb06b3a169da) - stop using java 21 preview features *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a226eff`](https://github.com/klikli-dev/modonomicon/commit/a226eff22696a2862d5553f5d481a802a2370035) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1dfe022`](https://github.com/klikli-dev/modonomicon/commit/1dfe022fcbdfcf29675fa0ae9f9b856a3adfc46d) - restructure datagen calls *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f296dc1`](https://github.com/klikli-dev/modonomicon/commit/f296dc1e97d31439f449c83b885107b4765cc367) - expand access to category provider id *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`53f970a`](https://github.com/klikli-dev/modonomicon/commit/53f970a96339f4d89974f5f67cd6f7d781b33197) - allow modifying entrymap in category provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`861befc`](https://github.com/klikli-dev/modonomicon/commit/861befcd682caf72391760ceee0cac9833592a90) - bump mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1efea3d`](https://github.com/klikli-dev/modonomicon/commit/1efea3d93bd2ae216a111b88f8ab299f64b6631c) - refactor entry click handling *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`814567b`](https://github.com/klikli-dev/modonomicon/commit/814567b4eeb9a093fd7cb06817f40b250340a0c7) - move static render helpers into helper class *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d1d75c1`](https://github.com/klikli-dev/modonomicon/commit/d1d75c18072933ca079f5b971332481dee2e74f8) - move non-static render helpers into interface *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2825110`](https://github.com/klikli-dev/modonomicon/commit/28251102ca70e9455bde95c45fe04dc67eba200d) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4970d79`](https://github.com/klikli-dev/modonomicon/commit/4970d79494aec134870456d4336c15002530df32) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`235bef9`](https://github.com/klikli-dev/modonomicon/commit/235bef92738d97188bde4c4463f9b8292ee9da2a) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0c9a759`](https://github.com/klikli-dev/modonomicon/commit/0c9a759e4595b134099749e2ef1383b13d0f5200) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`737c90e`](https://github.com/klikli-dev/modonomicon/commit/737c90e4d5f1727a2db9435ab93cf86fc4b92be0) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`775cb4c`](https://github.com/klikli-dev/modonomicon/commit/775cb4c17a9363df993e075c17077ef85fb767bf) - update parchment *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3e16c5a`](https://github.com/klikli-dev/modonomicon/commit/3e16c5a1a78eff2dcdccb03172e76e3881b90e12) - remove unused neo pr maven *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3efb0d4`](https://github.com/klikli-dev/modonomicon/commit/3efb0d40a237965f42d0df46661934a19d85968b) - update to latest neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`49fc10a`](https://github.com/klikli-dev/modonomicon/commit/49fc10adccb138712222f5eb37035bebe7b4bedf) - extend spotlight entry to test scaling *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`93c79be`](https://github.com/klikli-dev/modonomicon/commit/93c79be0d80dfae05ee41a9cadc7ef4248509467) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f115646`](https://github.com/klikli-dev/modonomicon/commit/f1156467fa5aa63ebbdf3499c158431304e1e1d9) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`725d451`](https://github.com/klikli-dev/modonomicon/commit/725d451ae99e9e1607e2f7dfe7c74feab6bb507e) - simplify creative tab registration in neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b6a15f6`](https://github.com/klikli-dev/modonomicon/commit/b6a15f668d3da15b39b5d01e8301484021eec9bb) - set min required neo version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d536684`](https://github.com/klikli-dev/modonomicon/commit/d5366840ccc489e738388f7754911affb9cf344b) - add demo multiblock with rotated skeleton skulls *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d3eac28`](https://github.com/klikli-dev/modonomicon/commit/d3eac28bdd11a1e961c0e57d5ca805655a702a1b) - provide higher res logo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`79d7e22`](https://github.com/klikli-dev/modonomicon/commit/79d7e224416fc9d6dd23b402d3db908eede29d03) - add example recipe for demo book *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b4704c3`](https://github.com/klikli-dev/modonomicon/commit/b4704c3ec97aeebec255c612653fc45b7217150a) - remove datagen cache from release jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`de71f79`](https://github.com/klikli-dev/modonomicon/commit/de71f79dba62814a1bb6916248562efe8583d010) - update neogradle and neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`24b8c88`](https://github.com/klikli-dev/modonomicon/commit/24b8c88eaba35b7ed4617f2ac803c047fc451d1c) - update to latest jei *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c6e69cb`](https://github.com/klikli-dev/modonomicon/commit/c6e69cbc91d7b60356ef7075a2809092dfaf5d9b) - replace deprecated neogradle call *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f11adfd`](https://github.com/klikli-dev/modonomicon/commit/f11adfdc31084ae665c0cb423087a1ae3c0da9cd) - ensure mod_version in resource files is not cached *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d39aa8e`](https://github.com/klikli-dev/modonomicon/commit/d39aa8ea87c411c6c4e93841dfd8e52c9b1c2c82) - update mod version until automated build system is fixed *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f761941`](https://github.com/klikli-dev/modonomicon/commit/f7619417c868adb3fc9f576bf5d90b56414156ec) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c449310`](https://github.com/klikli-dev/modonomicon/commit/c449310c9b9dec6fb441e0b8f8b62094cb5b9af6) - drop dual version support *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7a7ee0b`](https://github.com/klikli-dev/modonomicon/commit/7a7ee0bead88c2d270843524674d966fb5257397) - add a demo for a newline after an unordered list *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`add2661`](https://github.com/klikli-dev/modonomicon/commit/add26614ea8e9c03bbeb9fda6888a09b010a614d) - remove the demo recipe from release and maven jars (this time for realsies maybe hopefully) *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`76202cf`](https://github.com/klikli-dev/modonomicon/commit/76202cfe16155155881f7e660604e035dfca138c) - make demo book only use generated demo multiblocks *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1ccfb5f`](https://github.com/klikli-dev/modonomicon/commit/1ccfb5fea9dae19487fbd4d413377d49f0365766) - improve readability *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1aa3544`](https://github.com/klikli-dev/modonomicon/commit/1aa3544996b83cfabcc375a9adcd66f78893f640) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`79dfc05`](https://github.com/klikli-dev/modonomicon/commit/79dfc05b6f6a5da474e40a1fd8449f4c0107d28d) - make demo book (this time for real) only use datagenned multiblocks *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a10d509`](https://github.com/klikli-dev/modonomicon/commit/a10d509ce0e679b5b043c7d5d3aa8285c77bf5f3) - improve handling of resource location fields that can omit namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.108.1] - 2024-10-05
### :bug: Bug Fixes
- [`8411bf0`](https://github.com/klikli-dev/modonomicon/commit/8411bf035bf03324a1d0d63c809d853f12cfe8fa) - add books to modonomicon tab by default on forge and fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.108.0] - 2024-10-04
### :sparkles: New Features
- [`544671c`](https://github.com/klikli-dev/modonomicon/commit/544671cf6ea5f39981192e56790da1f48621ec19) - allow text on recipe pages with 2 recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.107.1] - 2024-09-30
### :bug: Bug Fixes
- [`b851f69`](https://github.com/klikli-dev/modonomicon/commit/b851f69708cb5e1a3a109362c9a710a6f1ca454b) - be blockstate validity check differs across modloaders *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.106.2] - 2024-09-29
### :bug: Bug Fixes
- [`08a111b`](https://github.com/klikli-dev/modonomicon/commit/08a111bae328f31708386d459f459a22d8a3b3bd) - back navigation not working consistently *(PR [#254](https://github.com/klikli-dev/modonomicon/pull/254) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.106.1] - 2024-09-27
### :bug: Bug Fixes
- [`1141abe`](https://github.com/klikli-dev/modonomicon/commit/1141abe5fe76ae54c576591427378be6f5856906) - remove creative tab order instructions for neoforge *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.106.0] - 2024-09-12
### :sparkles: New Features
- [`1463e45`](https://github.com/klikli-dev/modonomicon/commit/1463e454502d719d86b4459a1161d159726b51bd) - expose current previewed multiblock to API *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.105.0] - 2024-09-11
### :sparkles: New Features
- [`bd1019a`](https://github.com/klikli-dev/modonomicon/commit/bd1019a1023c542aeddc4b4951f0fe6078e37952) - allow entry category field to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`68e5375`](https://github.com/klikli-dev/modonomicon/commit/68e537546f66839ac9f977701d57dcf4bb6a9b86) - allow entry parents to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b1be07b`](https://github.com/klikli-dev/modonomicon/commit/b1be07b29a35f35d29dd7771bd1fc45aebdb83f2) - allow multiblock id in pages to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3d52866`](https://github.com/klikli-dev/modonomicon/commit/3d52866d06b60ee10d62072c2cae2bb596f085d8) - allow category and entry ids in conditions to be without rpefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f50cc7f`](https://github.com/klikli-dev/modonomicon/commit/f50cc7fdc877bc822f2e1285cecf4d87bf3f1a26) - allow category and entry links to use target ids without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b55d89f`](https://github.com/klikli-dev/modonomicon/commit/b55d89f24ef68ec275218b50f5d66c6435ec66f0) - allow entries to use command ids without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`53aed77`](https://github.com/klikli-dev/modonomicon/commit/53aed77deb2d15e1a5d06e23290a3ad8b7a1efb8) - book page loading for content entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`79dfc05`](https://github.com/klikli-dev/modonomicon/commit/79dfc05b6f6a5da474e40a1fd8449f4c0107d28d) - make demo book (this time for real) only use datagenned multiblocks *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a10d509`](https://github.com/klikli-dev/modonomicon/commit/a10d509ce0e679b5b043c7d5d3aa8285c77bf5f3) - improve handling of resource location fields that can omit namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.104.0] - 2024-09-11
### :sparkles: New Features
- [`2a5920c`](https://github.com/klikli-dev/modonomicon/commit/2a5920c6459acc104b306a8267a431b01b0e7fcc) - allow leaflet entries to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`399ab1c`](https://github.com/klikli-dev/modonomicon/commit/399ab1c9a35e463674b12afc5b96f269ff936c7f) - allow EntryToOpen in categories to be without prefixed namespace *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`1ccfb5f`](https://github.com/klikli-dev/modonomicon/commit/1ccfb5fea9dae19487fbd4d413377d49f0365766) - improve readability *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1aa3544`](https://github.com/klikli-dev/modonomicon/commit/1aa3544996b83cfabcc375a9adcd66f78893f640) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.103.6] - 2024-09-10
### :bug: Bug Fixes
- [`0406e29`](https://github.com/klikli-dev/modonomicon/commit/0406e298faac73567f77d09073e50b311158d995) - registry access null on forge and fabric during data loading *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.103.5] - 2024-09-10
### :wrench: Chores
- [`76202cf`](https://github.com/klikli-dev/modonomicon/commit/76202cfe16155155881f7e660604e035dfca138c) - make demo book only use generated demo multiblocks *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.103.4] - 2024-09-09
### :wrench: Chores
- [`add2661`](https://github.com/klikli-dev/modonomicon/commit/add26614ea8e9c03bbeb9fda6888a09b010a614d) - remove the demo recipe from release and maven jars (this time for realsies maybe hopefully) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.103.3] - 2024-09-08
### :bug: Bug Fixes
- [`4dd1de0`](https://github.com/klikli-dev/modonomicon/commit/4dd1de03016e4db30f5af3ca4d437bcd3bad9253) - crash when clicking title in book with missing data *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.103.2] - 2024-09-01
### :bug: Bug Fixes
- [`0b873dc`](https://github.com/klikli-dev/modonomicon/commit/0b873dc49da258c442d46eba05256626930451da) - books and leaflets stack *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c42a797`](https://github.com/klikli-dev/modonomicon/commit/c42a797f8b38768e5564fa2ef2754a642c9315f8) - remove test recipe *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.103.1] - 2024-09-01
### :bug: Bug Fixes
- [`9c55805`](https://github.com/klikli-dev/modonomicon/commit/9c5580585f4ce2112e347a1a747a16f8cd30f68a) - take text offsets into account on all text based pages when detecting click/hover style *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`c449310`](https://github.com/klikli-dev/modonomicon/commit/c449310c9b9dec6fb441e0b8f8b62094cb5b9af6) - drop dual version support *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7a7ee0b`](https://github.com/klikli-dev/modonomicon/commit/7a7ee0bead88c2d270843524674d966fb5257397) - add a demo for a newline after an unordered list *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.103.0] - 2024-08-31
### :sparkles: New Features
- [`da3dfeb`](https://github.com/klikli-dev/modonomicon/commit/da3dfeb9361c492316168c6eaba24ce12e186c87) - add .registries() to modonomicon book, category and entry providers *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4603696`](https://github.com/klikli-dev/modonomicon/commit/46036960fa297a0301bf98f2a5a2cf3d46757ebe) - add allowOpenBooksWithInvalidLinks *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`fb1cf98`](https://github.com/klikli-dev/modonomicon/commit/fb1cf98af11b58398c7c33079e9aa07cfaccc9d7) - lectern interaction *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.102.1] - 2024-08-30
### :bug: Bug Fixes
- [`dd23aa8`](https://github.com/klikli-dev/modonomicon/commit/dd23aa8ffecc67042fbd76875e0ea6dc130c41c5) - github tag version not used in jar versioning *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.102.0] - 2024-08-30
### :sparkles: New Features
- [`3c2bb48`](https://github.com/klikli-dev/modonomicon/commit/3c2bb4844b1f99294c03000f826e7caaebd955d1) - support itemstacks as spotlights (unlike ingredients they support components) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.101.0] - 2024-08-29
### :sparkles: New Features
- [`d9294d1`](https://github.com/klikli-dev/modonomicon/commit/d9294d1d8d6aed586cb0bafab409dd21123afde7) - Various improvements around entry unlocks ([#245](https://github.com/klikli-dev/modonomicon/pull/245)) - thanks @DaFuqs *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a69c8fd`](https://github.com/klikli-dev/modonomicon/commit/a69c8fd8bb54baa9f4c3259c70ab1241ffd7e296) - allow book icons to use components *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`844ad77`](https://github.com/klikli-dev/modonomicon/commit/844ad77651bbe1a429f5fc7de5296fe27513a1de) - mouse snaps to center when opening entries in certain cases *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9c47dfa`](https://github.com/klikli-dev/modonomicon/commit/9c47dfa30b397319466508470f44367fa0d03696) - book icons with texture ignore tint *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.100.5] - 2024-08-29
### :wrench: Chores
- [`f761941`](https://github.com/klikli-dev/modonomicon/commit/f7619417c868adb3fc9f576bf5d90b56414156ec) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.100.4] - 2024-08-29
### :wrench: Chores
- [`d39aa8e`](https://github.com/klikli-dev/modonomicon/commit/d39aa8ea87c411c6c4e93841dfd8e52c9b1c2c82) - update mod version until automated build system is fixed *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.100.3] - 2024-08-29
### :bug: Bug Fixes
- [`34af98b`](https://github.com/klikli-dev/modonomicon/commit/34af98b2427347f4bf55282024ff91eb4aa8f783) - rare crash during entity join *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.100.2] - 2024-08-21
### :bug: Bug Fixes
- [`dafd1cf`](https://github.com/klikli-dev/modonomicon/commit/dafd1cf94c93182da7be795541c6ec879040c14d) - crashes when previewing multiblocks with multiple block entities in the world *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`f11adfd`](https://github.com/klikli-dev/modonomicon/commit/f11adfdc31084ae665c0cb423087a1ae3c0da9cd) - ensure mod_version in resource files is not cached *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.100.1] - 2024-08-20
### :bug: Bug Fixes
- [`be1470f`](https://github.com/klikli-dev/modonomicon/commit/be1470fab6c07cab8e987367a942d62d5a27aa50) - jei integration file excluded from sources *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.99.1] - 2024-08-16
### :wrench: Chores
- [`24b8c88`](https://github.com/klikli-dev/modonomicon/commit/24b8c88eaba35b7ed4617f2ac803c047fc451d1c) - update to latest jei *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c6e69cb`](https://github.com/klikli-dev/modonomicon/commit/c6e69cbc91d7b60356ef7075a2809092dfaf5d9b) - replace deprecated neogradle call *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.99.0] - 2024-08-15
### :sparkles: New Features
- [`20c64c2`](https://github.com/klikli-dev/modonomicon/commit/20c64c21b18846132fae587845e34b70e5a4bad7) - update release stuff to 1.21.1 while keeping 1.21 backward compat *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.98.1] - 2024-08-12
### :wrench: Chores
- [`de71f79`](https://github.com/klikli-dev/modonomicon/commit/de71f79dba62814a1bb6916248562efe8583d010) - update neogradle and neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.98.0] - 2024-08-04
### :sparkles: New Features
- [`cedc7b0`](https://github.com/klikli-dev/modonomicon/commit/cedc7b07207d8dbd38e8b26e81914f9b0fe4d060) - improve EntryClickedEvent and enable it on index mode categories *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`62d952f`](https://github.com/klikli-dev/modonomicon/commit/62d952f71921275d5ccb97fb4c16d7b0e405e3ca) - add EntryFirstReadEvent *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`b4704c3`](https://github.com/klikli-dev/modonomicon/commit/b4704c3ec97aeebec255c612653fc45b7217150a) - remove datagen cache from release jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.97.0] - 2024-07-31
### :sparkles: New Features
- [`42fb37d`](https://github.com/klikli-dev/modonomicon/commit/42fb37d996f78395910f7a8461d655070739cae4) - improve unlock state sync backlog handling - thanks @Xaikii *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.96.1] - 2024-07-23
### :bug: Bug Fixes
- [`269c492`](https://github.com/klikli-dev/modonomicon/commit/269c49281e879a31ef7548e4069f1ee419d10000) - actually fix neo config screen crash *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.96.0] - 2024-07-23
### :sparkles: New Features
- [`db5d19f`](https://github.com/klikli-dev/modonomicon/commit/db5d19fe7beb7a1acd940a4e51ee4803a512e5dd) - add config screen for neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`ac28b0c`](https://github.com/klikli-dev/modonomicon/commit/ac28b0c818aff6f0c31aef13b96867aa6fc6717c) - potential resource leak in updateAndSyncFor *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`350d635`](https://github.com/klikli-dev/modonomicon/commit/350d6352c9583656b5cdc895641e4f88c1bd9831) - set correct (new) modonomicon logo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f83a503`](https://github.com/klikli-dev/modonomicon/commit/f83a503f6d04aa7c8d2b7e2896a0348bb16c05ac) - allow one multiblock preview to replace the next, instead of closing it *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`887e4d9`](https://github.com/klikli-dev/modonomicon/commit/887e4d99fdff734ce7a465f3de07d54b1baaa399) - server crash due to neo config screen registered on both sides *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`d536684`](https://github.com/klikli-dev/modonomicon/commit/d5366840ccc489e738388f7754911affb9cf344b) - add demo multiblock with rotated skeleton skulls *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d3eac28`](https://github.com/klikli-dev/modonomicon/commit/d3eac28bdd11a1e961c0e57d5ca805655a702a1b) - provide higher res logo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`79d7e22`](https://github.com/klikli-dev/modonomicon/commit/79d7e224416fc9d6dd23b402d3db908eede29d03) - add example recipe for demo book *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.95.3] - 2024-07-10
### :bug: Bug Fixes
- [`803df6a`](https://github.com/klikli-dev/modonomicon/commit/803df6a46d88e99e5ca3fc550357e94eb5fe776d) - forge jarinjar leads to duplicate module on classpath for dependants *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.95.2] - 2024-07-08
### :wrench: Chores
- [`b6a15f6`](https://github.com/klikli-dev/modonomicon/commit/b6a15f668d3da15b39b5d01e8301484021eec9bb) - set min required neo version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.95.1] - 2024-07-08
### :wrench: Chores
- [`725d451`](https://github.com/klikli-dev/modonomicon/commit/725d451ae99e9e1607e2f7dfe7c74feab6bb507e) - simplify creative tab registration in neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.95.0] - 2024-07-08
### :sparkles: New Features
- [`87ee999`](https://github.com/klikli-dev/modonomicon/commit/87ee99950f385fa365fa1de5d958941176256f1c) - update past neo breaking changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`f115646`](https://github.com/klikli-dev/modonomicon/commit/f1156467fa5aa63ebbdf3499c158431304e1e1d9) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.94.0] - 2024-07-06
### :sparkles: New Features
- [`7240b04`](https://github.com/klikli-dev/modonomicon/commit/7240b043e649f6a1e7884294150a77b11a26d912) - Allow more than 13 categories per book by adding scroll buttons *(PR [#233](https://github.com/klikli-dev/modonomicon/pull/233) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#159](https://github.com/klikli-dev/modonomicon/issues/159) opened by [@DaFuqs](https://github.com/DaFuqs)*


## [release/v1.21-1.93.0] - 2024-07-05
### :sparkles: New Features
- [`a5f5847`](https://github.com/klikli-dev/modonomicon/commit/a5f584700e67421a9189b1df54dc79960c55516e) - add configurable max scroll for categories *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`da04457`](https://github.com/klikli-dev/modonomicon/commit/da0445719e1d9d076f85fa577173b1b7506f5431) - add additional offset to entry map to shift entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`5596ec7`](https://github.com/klikli-dev/modonomicon/commit/5596ec7cdc26a057af0dfade1e2661332c9935e4) - crash due to handing resource location to translation component *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9352eae`](https://github.com/klikli-dev/modonomicon/commit/9352eaee3484e527a4cb8fd1b625f0577a9d496b) - book font setting is not used for list enumerator characters *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`00ca5b2`](https://github.com/klikli-dev/modonomicon/commit/00ca5b2d517fdd55ab214904c7df394d101920ee) - component hover/click detection scaling *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`3efb0d4`](https://github.com/klikli-dev/modonomicon/commit/3efb0d40a237965f42d0df46661934a19d85968b) - update to latest neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`49fc10a`](https://github.com/klikli-dev/modonomicon/commit/49fc10adccb138712222f5eb37035bebe7b4bedf) - extend spotlight entry to test scaling *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`93c79be`](https://github.com/klikli-dev/modonomicon/commit/93c79be0d80dfae05ee41a9cadc7ef4248509467) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.92.2] - 2024-07-01
### :sparkles: New Features
- [`c854d91`](https://github.com/klikli-dev/modonomicon/commit/c854d913529a0286543899b3dd10901416360806) - always display modonomicons in the modonomicon creative tab *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`3e16c5a`](https://github.com/klikli-dev/modonomicon/commit/3e16c5a1a78eff2dcdccb03172e76e3881b90e12) - remove unused neo pr maven *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.92.1] - 2024-06-28
### :bug: Bug Fixes
- [`835b9da`](https://github.com/klikli-dev/modonomicon/commit/835b9da18f89057002572af7aadc4b4d9e269179) - endless loop when checking clicked component style on recipe pages with 2 recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.92.0] - 2024-06-27
### :sparkles: New Features
- [`1e9221d`](https://github.com/klikli-dev/modonomicon/commit/1e9221d1fee9d43f1060427c348bf4a1faedba2c) - add EntryType.ENTRY_LINK ([#227](https://github.com/klikli-dev/modonomicon/pull/227)) - thanks @DaFuqs *(commit by [@DaFuqs](https://github.com/DaFuqs))*
- [`9b352b3`](https://github.com/klikli-dev/modonomicon/commit/9b352b3c7104663e7b0d47d529305eeb7dd553f6) - add datamodel for entry link entry type *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.91.0] - 2024-06-27
### :sparkles: New Features
- [`e9df55f`](https://github.com/klikli-dev/modonomicon/commit/e9df55f63a9c8d12ee66f1d8abbba4aa7cab300a) - make inactive category buttons slightly darker to highlight the active one better *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.90.5] - 2024-06-27
### :bug: Bug Fixes
- [`f2ee1f4`](https://github.com/klikli-dev/modonomicon/commit/f2ee1f43ec908fae8859880f9b5ea2cb5049d002) - unify pause behaviour for all book screens *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`775cb4c`](https://github.com/klikli-dev/modonomicon/commit/775cb4c17a9363df993e075c17077ef85fb767bf) - update parchment *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.90.4] - 2024-06-26
### :bug: Bug Fixes
- [`0cf925d`](https://github.com/klikli-dev/modonomicon/commit/0cf925d5b71ead74537393646f27b12c50e1c84d) - npe in legacy book provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`737c90e`](https://github.com/klikli-dev/modonomicon/commit/737c90e4d5f1727a2db9435ab93cf86fc4b92be0) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.90.3] - 2024-06-26
### :bug: Bug Fixes
- [`9325cf7`](https://github.com/klikli-dev/modonomicon/commit/9325cf7ca2dc3b3b3122eb7356a596d5d4f8fa50) - re-add pack.mcmeta, unlike other loaders forge needs it *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f4c48c3`](https://github.com/klikli-dev/modonomicon/commit/f4c48c34ad36f5fbc4a42a18f38597d3702d2146) - prevent error if no book save data is found on level load *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.90.2] - 2024-06-24
### :bug: Bug Fixes
- [`f3d71d9`](https://github.com/klikli-dev/modonomicon/commit/f3d71d94b85ab392424376e3d5c4650c73f58cb5) - scale category index entries if they are too long *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.90.1] - 2024-06-23
### :bug: Bug Fixes
- [`3db0f38`](https://github.com/klikli-dev/modonomicon/commit/3db0f38bbadd0062748fd8104bc638d4d691e327) - re-add categoryId() to categoryproviderbase *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.90.0] - 2024-06-23
### :sparkles: New Features
- [`e2d735d`](https://github.com/klikli-dev/modonomicon/commit/e2d735d76ec12b30558b8fe8874abf83e257a4a6) - add page scaling if text is longer than fits on default text size *(PR [#224](https://github.com/klikli-dev/modonomicon/pull/224) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.89.0] - 2024-06-23
### :sparkles: New Features
- [`93c85ad`](https://github.com/klikli-dev/modonomicon/commit/93c85ad274070eeda1d9b6434c43f1ba821bd833) - allow image pages to use either legacy rendering (200x200px out of 256) by using .withLegacyRendering(true) or render the full imageor *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`d2e4a4c`](https://github.com/klikli-dev/modonomicon/commit/d2e4a4c44ed7e17855d94050f1024224f4a43ed8) - scale book and category titles in index mode if too long *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.88.0] - 2024-06-22
### :sparkles: New Features
- [`ee6c0d7`](https://github.com/klikli-dev/modonomicon/commit/ee6c0d79f6ee58d247a896b50e83a66ba3aa9957) - add lectern compatibility for modonomicon books *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.87.0] - 2024-06-22
### :sparkles: New Features
- [`34f17b2`](https://github.com/klikli-dev/modonomicon/commit/34f17b23cfe1c5b48eeea127736e678c0d7bddc4) - scale down too-long entries in index screens *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`9073223`](https://github.com/klikli-dev/modonomicon/commit/90732231fcb7791f1a5200014233c383beca943b) - book tooltip does not show *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6166590`](https://github.com/klikli-dev/modonomicon/commit/6166590100550a58cb1dfb3aee7e1fcb59029322) - search button shows extra bar *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`4970d79`](https://github.com/klikli-dev/modonomicon/commit/4970d79494aec134870456d4336c15002530df32) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`235bef9`](https://github.com/klikli-dev/modonomicon/commit/235bef92738d97188bde4c4463f9b8292ee9da2a) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0c9a759`](https://github.com/klikli-dev/modonomicon/commit/0c9a759e4595b134099749e2ef1383b13d0f5200) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.86.0] - 2024-06-22
### :sparkles: New Features
- [`b96a3b6`](https://github.com/klikli-dev/modonomicon/commit/b96a3b647faa9d3424d77963e9e471b4d73b5ebf) - add index mode entry provider as convenient parent *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4494a04`](https://github.com/klikli-dev/modonomicon/commit/4494a04a18468d97ca3144624096d6b7ff6819cd) - rework lang datagen to accept a biconsumer<string,string> *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.85.0] - 2024-06-22
### :sparkles: New Features
- [`9d2699e`](https://github.com/klikli-dev/modonomicon/commit/9d2699e6e06f40ae0b33600deb1e8f83d3cd9363) - add index mode category provider as convenient parent *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`2825110`](https://github.com/klikli-dev/modonomicon/commit/28251102ca70e9455bde95c45fe04dc67eba200d) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.84.0] - 2024-06-22
### :sparkles: New Features
- [`0d17337`](https://github.com/klikli-dev/modonomicon/commit/0d173379fcb792d2c1a276872c4d059e0dbc8bbd) - streamline datagen api for language *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`1efea3d`](https://github.com/klikli-dev/modonomicon/commit/1efea3d93bd2ae216a111b88f8ab299f64b6631c) - refactor entry click handling *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`814567b`](https://github.com/klikli-dev/modonomicon/commit/814567b4eeb9a093fd7cb06817f40b250340a0c7) - move static render helpers into helper class *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d1d75c1`](https://github.com/klikli-dev/modonomicon/commit/d1d75c18072933ca079f5b971332481dee2e74f8) - move non-static render helpers into interface *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.83.0] - 2024-06-17
### :sparkles: New Features
- [`bf81ada`](https://github.com/klikli-dev/modonomicon/commit/bf81ada10631f5465494cf802f41fcc644783f72) - enable JEI integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.82.0] - 2024-06-17
### :sparkles: New Features
- [`872da1c`](https://github.com/klikli-dev/modonomicon/commit/872da1c0fd4eed05bac688618a66cfaa86b533aa) - Bookmarks *(PR [#219](https://github.com/klikli-dev/modonomicon/pull/219) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#218](https://github.com/klikli-dev/modonomicon/issues/218) opened by [@klikli-dev](https://github.com/klikli-dev)*


## [release/v1.21-1.81.0] - 2024-06-17
### :sparkles: New Features
- [`726e81f`](https://github.com/klikli-dev/modonomicon/commit/726e81fe214f0c7aee6ff755ef0a129d272417ae) - add common base for category providers *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.80.0] - 2024-06-17
### :sparkles: New Features
- [`f9d9134`](https://github.com/klikli-dev/modonomicon/commit/f9d9134121e13f8097d6a94a9f7386e52364dc3d) - switch to Fastutil synchronized maps *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`861befc`](https://github.com/klikli-dev/modonomicon/commit/861befcd682caf72391760ceee0cac9833592a90) - bump mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.79.0] - 2024-06-17
### :sparkles: New Features
- [`2ee5907`](https://github.com/klikli-dev/modonomicon/commit/2ee590713c5faa6254c98252dcf0ce1d07a61b42) - add legacy datagen providers for easier migration and per-modloader sub provider registration helpers *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.78.3] - 2024-06-16
### :bug: Bug Fixes
- [`1393c09`](https://github.com/klikli-dev/modonomicon/commit/1393c0912958627aebcfb8b631408602da11f951) - entry provider does not use parent macros *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.78.2] - 2024-06-16
### :bug: Bug Fixes
- [`7460798`](https://github.com/klikli-dev/modonomicon/commit/74607980fcb1798dac9d5ee95599e0e8f3814548) - parent macros are not being used *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.78.1] - 2024-06-16
### :wrench: Chores
- [`f296dc1`](https://github.com/klikli-dev/modonomicon/commit/f296dc1e97d31439f449c83b885107b4765cc367) - expand access to category provider id *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`53f970a`](https://github.com/klikli-dev/modonomicon/commit/53f970a96339f4d89974f5f67cd6f7d781b33197) - allow modifying entrymap in category provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.78.0] - 2024-06-16
### :sparkles: New Features
- [`c04ceca`](https://github.com/klikli-dev/modonomicon/commit/c04cecadf8dca3f79be0beab0343e14c9a0ec7cb) - add modonomicon to chiseled bookshelf tag *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.77.0] - 2024-06-15
### :sparkles: New Features
- [`85ebabf`](https://github.com/klikli-dev/modonomicon/commit/85ebabfcbcad67ab2aa548cafbdc5927d9edc357) - single page view *(PR [#217](https://github.com/klikli-dev/modonomicon/pull/217) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.76.0] - 2024-06-15
### :sparkles: New Features
- [`3e18a8c`](https://github.com/klikli-dev/modonomicon/commit/3e18a8ced34aeaeeaa56069fa558b6d70c0966e4) - Leaflets *(PR [#216](https://github.com/klikli-dev/modonomicon/pull/216) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#210](https://github.com/klikli-dev/modonomicon/issues/210) opened by [@klikli-dev](https://github.com/klikli-dev)*

### :wrench: Chores
- [`1dfe022`](https://github.com/klikli-dev/modonomicon/commit/1dfe022fcbdfcf29675fa0ae9f9b856a3adfc46d) - restructure datagen calls *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.75.0] - 2024-06-15
### :sparkles: New Features
- [`2a661e7`](https://github.com/klikli-dev/modonomicon/commit/2a661e7369cdb3278b8b945c06e9cf38653ef753) - improve datagen providers and update demo book to latest formats *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e5ce811`](https://github.com/klikli-dev/modonomicon/commit/e5ce81159ac554ce73952b2224ed78878c020734) - update datagen to use the provider + subprovider pattern vanilla favours *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`abfa77c`](https://github.com/klikli-dev/modonomicon/commit/abfa77c26408ea0bbfb66a32512d6b5cf9c69f27) - datagen minor issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5ccffc5`](https://github.com/klikli-dev/modonomicon/commit/5ccffc593ce5120501bd5afc37756dc9a6a27baa) - book data issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`95c76a2`](https://github.com/klikli-dev/modonomicon/commit/95c76a2152fd36225afd26c6882265731376bd13) - code cleanup *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2311cb9`](https://github.com/klikli-dev/modonomicon/commit/2311cb9f1d66c9094d2f46cf354b54f9dd3c9249) - increase neo version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`712c7b9`](https://github.com/klikli-dev/modonomicon/commit/712c7b9b62d14f1fb44c3663dc68eb06b3a169da) - stop using java 21 preview features *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a226eff`](https://github.com/klikli-dev/modonomicon/commit/a226eff22696a2862d5553f5d481a802a2370035) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.74.5] - 2024-06-14
### :sparkles: New Features
- [`d8c77cd`](https://github.com/klikli-dev/modonomicon/commit/d8c77cd275ed701707069984839571b440d7072c) - add forge support *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.74.4] - 2024-06-14
### :bug: Bug Fixes
- [`e6ebd32`](https://github.com/klikli-dev/modonomicon/commit/e6ebd32608ee3b55b8b35fc23c3dd9d2bab22e85) - github actions invalid field *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`85e2f0c`](https://github.com/klikli-dev/modonomicon/commit/85e2f0c3248584f2bd0afae22fc1c4ec2920fc9c) - update github actions *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.74.3] - 2024-06-14
### :bug: Bug Fixes
- [`3b7fa50`](https://github.com/klikli-dev/modonomicon/commit/3b7fa50023159b99f7be223f71cd8327e7bdd4e7) - attempted fix for yet another github action issue *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.74.0] - 2024-06-13
### :sparkles: New Features
- [`e245bde`](https://github.com/klikli-dev/modonomicon/commit/e245bde9bf2b39972c19e92cc0dff6f245789496) - allow books or individual categories to use "index" mode (patchouli style books) *(PR [#214](https://github.com/klikli-dev/modonomicon/pull/214) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#209](undefined) opened by [@klikli-dev](https://github.com/klikli-dev)*
- [`24b0e7a`](https://github.com/klikli-dev/modonomicon/commit/24b0e7a7b2d6cf19c86835e4a53f3d84323000be) - add support for neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.73.3] - 2024-06-13
### :sparkles: New Features
- [`49ba482`](https://github.com/klikli-dev/modonomicon/commit/49ba482866eb317a1496d7c66853144dc12c3618) - update neo to 1.21 *(PR [#208](https://github.com/klikli-dev/modonomicon/pull/208) by [@klikli-dev](https://github.com/klikli-dev))*
- [`9202a66`](https://github.com/klikli-dev/modonomicon/commit/9202a668355d909eda4ad26069db1b4d9e2ea965) - update neo to 1.21-rc1 and add fabric support *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`876edd8`](https://github.com/klikli-dev/modonomicon/commit/876edd8df9097b5ba46204250ceb215b3311676e) - add auto-open entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0311384`](https://github.com/klikli-dev/modonomicon/commit/03113845b197b9915e7c3fb2fc1a1324091b8fe0) - release-ready for fabric 1.21 *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`340bccb`](https://github.com/klikli-dev/modonomicon/commit/340bccb0659d5dae14e7aab0364840a850a024db) - default zoom multiplier wrong by a factor 512 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`679d4d7`](https://github.com/klikli-dev/modonomicon/commit/679d4d78377e7408e97b73a6bcf63f5030c6f887) - store open entry in category properly *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a24fb60`](https://github.com/klikli-dev/modonomicon/commit/a24fb601887c59790e620f262c8a291d33605261) - redirect entry in history prevents opening category *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`88cca46`](https://github.com/klikli-dev/modonomicon/commit/88cca463f815442f4351ffa096266cd2c2da4713) - Clicking a category opens up an entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`0513f08`](https://github.com/klikli-dev/modonomicon/commit/0513f084d8dda187610303978d316a4afbf5eec5) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b500ca0`](https://github.com/klikli-dev/modonomicon/commit/b500ca04afd8c29e5341e345e1c269ec3e27efec) - increase min compat level for mixin to match MC 1.21 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.73.3] - 2024-06-10
### :bug: Bug Fixes
- [`5765bc5`](https://github.com/klikli-dev/modonomicon/commit/5765bc5967724f4c942d18e2fb6da7b96e3083bb) - creative tab crash related to search tab *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.73.2] - 2024-06-10
### :bug: Bug Fixes
- [`323a0ff`](https://github.com/klikli-dev/modonomicon/commit/323a0ff86800f8273d0d8e968ae5ab4e68b06ed2) - add custom anti-duplication handling for creative tabs *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`5166752`](https://github.com/klikli-dev/modonomicon/commit/51667527d76f598195d47aef95eebbb3453775c3) - remove fulfilled todo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.73.1] - 2024-06-08
### :bug: Bug Fixes
- [`54a626b`](https://github.com/klikli-dev/modonomicon/commit/54a626bca7c0ab32034fb199279b9ec78fee2bca) - book closes entirely in some cases instead of closing the open entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`06166b2`](https://github.com/klikli-dev/modonomicon/commit/06166b25bf56d5ef02fc35661aeeb3e46fa7bac0) - update neo version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.73.0] - 2024-06-07
### :sparkles: New Features
- [`09572c7`](https://github.com/klikli-dev/modonomicon/commit/09572c7ed1ace995a7832c0458ff87be0c940ce0) - enable forge support *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`aeb84aa`](https://github.com/klikli-dev/modonomicon/commit/aeb84aaa24ad8dedbc7abd60c84478144cf05f40) - forge experiments *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4f156b2`](https://github.com/klikli-dev/modonomicon/commit/4f156b2781a54365e3b8f85ed2cc3214df7fec76) - setup github action for forge *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.72.2] - 2024-06-05
### :wrench: Chores
- [`f12b39f`](https://github.com/klikli-dev/modonomicon/commit/f12b39f539dd484ea9ef18d63eeb1b31b7ac8b77) - remove unused test data *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3d2689b`](https://github.com/klikli-dev/modonomicon/commit/3d2689b6196b6329f256082bb0a7fa659b482ce4) - remove test content from game-ready jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.72.1] - 2024-05-29
### :bug: Bug Fixes
- [`b5c0225`](https://github.com/klikli-dev/modonomicon/commit/b5c0225a2e9e0d4d4e90a52327d280a602ad9bbb) - creative mode tab double registration *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`0e8bfeb`](https://github.com/klikli-dev/modonomicon/commit/0e8bfeb30be2c4c34f6a0381249a98b91de3565b) - small forge prep *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.72.0] - 2024-05-18
### :sparkles: New Features
- [`5bf0291`](https://github.com/klikli-dev/modonomicon/commit/5bf02914e0755eb25a241e01d424dcd804cb9993) - Use FastUtil instead of regular Java collections *(PR [#206](https://github.com/klikli-dev/modonomicon/pull/206) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`ccfc2ad`](https://github.com/klikli-dev/modonomicon/commit/ccfc2ad1eec954e0a3f59a55437c8b80b6307923) - more forge 1.20.6 preparations *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b69e669`](https://github.com/klikli-dev/modonomicon/commit/b69e66924b04ce910a4da699a29617dab0bcff58) - more forge prep *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.71.1] - 2024-05-04
### :sparkles: New Features
- [`695adda`](https://github.com/klikli-dev/modonomicon/commit/695adda40c7628a1646c6306ab87a18b5f374b56) - Catch errors on entry rendering sooner ([#205](https://github.com/klikli-dev/modonomicon/pull/205)) - thanks @DaFuqs *(commit by [@DaFuqs](https://github.com/DaFuqs))*

### :bug: Bug Fixes
- [`a049c8f`](https://github.com/klikli-dev/modonomicon/commit/a049c8f74c1b2aa305143bc585ad4bdf12c67e83) - use of StreamCodec.unit requires singeltons *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.70.1] - 2024-05-03
### :bug: Bug Fixes
- [`4eb2c70`](https://github.com/klikli-dev/modonomicon/commit/4eb2c70617d5712e7b5e4ca1f85fa730e347c6b2) - workaround for use of internal commonmark modules in extensions *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`248f556`](https://github.com/klikli-dev/modonomicon/commit/248f556977594bb1ca313780d151ce48948e5009) - copy remaining internal commonmark classes to modonomicon *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e1fef95`](https://github.com/klikli-dev/modonomicon/commit/e1fef951de574c6e38e2a24c9c4770ebce410173) - prepare for forge 1.20.6 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`283d6ad`](https://github.com/klikli-dev/modonomicon/commit/283d6adba262efc48cc84f8f9e453312e2988ff2) - more preparations for forge 1.20.6 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f3b21df`](https://github.com/klikli-dev/modonomicon/commit/f3b21dfc16f03d47fbaad2eebb18fa66d178fa2e) - re-establish reuse compliance *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.70.0] - 2024-05-01
### :sparkles: New Features
- [`6a472c3`](https://github.com/klikli-dev/modonomicon/commit/6a472c318aed9c4047db10fbd61a6ce882f0382e) - Dynamic BookEntries *(PR [#202](https://github.com/klikli-dev/modonomicon/pull/202) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`96e7246`](https://github.com/klikli-dev/modonomicon/commit/96e724695649f0e09af1155e7b3ef1a4302828ce) - prepare recommended replacement for runtimeOnly *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.69.3] - 2024-04-30
### :sparkles: New Features
- [`37b0a81`](https://github.com/klikli-dev/modonomicon/commit/37b0a81c6895745db38443c41141667c7f506f23) - update to 1.20.6 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.5-1.69.2] - 2024-04-26
### :sparkles: New Features
- [`cb83152`](https://github.com/klikli-dev/modonomicon/commit/cb83152f762691f8af2656df691c073e0fa1aaa3) - upgrade to 1.20.5 *(PR [#204](https://github.com/klikli-dev/modonomicon/pull/204) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`fcb5ac1`](https://github.com/klikli-dev/modonomicon/commit/fcb5ac1b5c1d2ee8b007f4701590a8f718098379) - github action *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`339ebad`](https://github.com/klikli-dev/modonomicon/commit/339ebadc3dbc1380ed9d0a7a7db0c8355e0ed8c3) - github action java version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.69.1] - 2024-04-21
### :sparkles: New Features
- [`29e124e`](https://github.com/klikli-dev/modonomicon/commit/29e124ed866d60f9f46bd0c9513069400e9681a4) - forge support for 1.20.4 *(PR [#203](https://github.com/klikli-dev/modonomicon/pull/203) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.69.0] - 2024-04-16
### :sparkles: New Features
- [`67fd16a`](https://github.com/klikli-dev/modonomicon/commit/67fd16afecacfbf60098bdfae42d8d5404df4ca5) - make modonomicon content registrations threadsafe *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.68.0] - 2024-04-14
### :sparkles: New Features
- [`cb316c2`](https://github.com/klikli-dev/modonomicon/commit/cb316c226fb35b5e434b5c9c178164b805efeb5d) - The Navigationing ([#197](https://github.com/klikli-dev/modonomicon/pull/197)) - thanks @DaFuqs *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.67.1] - 2024-04-12
### :bug: Bug Fixes
- [`2d2f984`](https://github.com/klikli-dev/modonomicon/commit/2d2f984e0ebe8b6b81b72be633f653963b24f007) - crash when clicking redirect entry in search screen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.67.0] - 2024-04-11
### :sparkles: New Features
- [`1b21d71`](https://github.com/klikli-dev/modonomicon/commit/1b21d713e70273b2530fce86eaa8e7a48e854371) - Added BookCategoryHasEntriesCondition ([#194](https://github.com/klikli-dev/modonomicon/pull/194)) - thanks @DaFuqs *(commit by [@DaFuqs](https://github.com/DaFuqs))*


## [release/v1.20.4-1.66.5] - 2024-03-31
### :bug: Bug Fixes
- [`a69fba0`](https://github.com/klikli-dev/modonomicon/commit/a69fba01cdbd49883f0b1ab07fc5d8b5901ade20) - Added missing lang for condition.mod_loaded ([#193](https://github.com/klikli-dev/modonomicon/pull/193))  - thanks @DaFuqs *(commit by [@DaFuqs](https://github.com/DaFuqs))*


## [release/v1.20.4-1.66.3] - 2024-03-31
### :bug: Bug Fixes
- [`384d68e`](https://github.com/klikli-dev/modonomicon/commit/384d68e0b8e4b5c20ced6f8d9c86ff28b5ceb00d) - small curves reversed rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.66.2] - 2024-03-31
### :bug: Bug Fixes
- [`5c92322`](https://github.com/klikli-dev/modonomicon/commit/5c9232287a20dc659ed5e6b6597dd6f065fa5909) - book link target text fetching *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.66.0] - 2024-03-31
### :sparkles: New Features
- [`546cdbf`](https://github.com/klikli-dev/modonomicon/commit/546cdbf8ec04781f22f4c6e0e42aecec1cdaef79) - better advancement condition tooltip handling *(PR [#192](https://github.com/klikli-dev/modonomicon/pull/192) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.65.0] - 2024-03-30
### :bug: Bug Fixes
- [`2308b4f`](https://github.com/klikli-dev/modonomicon/commit/2308b4ffce9a6c2c51794b1f19c45c2f2afb1bf3) - fixed typo in recipe error message + Fixed book not loading when an entry has an invalid parent *(PR [#190](https://github.com/klikli-dev/modonomicon/pull/190) by [@DaFuqs](https://github.com/DaFuqs))*


## [release/v1.20.4-1.64.0] - 2024-03-28
### :sparkles: New Features
- [`214ad8d`](https://github.com/klikli-dev/modonomicon/commit/214ad8d0990c6cfc6fab9085221dd55ed958b5d8) - update to latest commonmark *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.63.0] - 2024-03-27
### :bug: Bug Fixes
- [`eb626b0`](https://github.com/klikli-dev/modonomicon/commit/eb626b08be8171a81b704075ff9199c41e514368) - switch to nbt codec instead of json for book state network sync *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.62.0] - 2024-03-04
### :sparkles: New Features
- [`524d535`](https://github.com/klikli-dev/modonomicon/commit/524d53580d3e179f531a8f415a883b0744559bca) - change getPath on BookProvider.java to protected *(PR [#182](https://github.com/klikli-dev/modonomicon/pull/182) by [@GaeaKat](https://github.com/GaeaKat))*


## [release/v1.20.4-1.61.1] - 2024-03-02
### :bug: Bug Fixes
- [`b8ee85b`](https://github.com/klikli-dev/modonomicon/commit/b8ee85b72f804cac753e49bade9065c8986c6a23) - fontFallbackLocales not used on language change *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.61.0] - 2024-03-01
### :sparkles: New Features
- [`189eab2`](https://github.com/klikli-dev/modonomicon/commit/189eab21fc58b1a3ff893d8c8ebaa43a91a49307) - allow conditions to prevent loading of content entirely *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.60.0] - 2024-02-27
### :sparkles: New Features
- [`3f117ba`](https://github.com/klikli-dev/modonomicon/commit/3f117baa18e9b1b2afc77f55c2ed8ed83f8596d6) - Add conditions to individual pages - Port to 1.20.4 ([#176](https://github.com/klikli-dev/modonomicon/pull/176)) - thanks @Electro593 *(commit by [@Electro593](https://github.com/Electro593))*


## [release/v1.20.4-1.59.0] - 2024-02-16
### :bug: Bug Fixes
- [`2a06735`](https://github.com/klikli-dev/modonomicon/commit/2a067357bacaf3e15a5f490520a4af64807fe83e) - convert entry unlocked condition handling into generic multipass handling *(PR [#174](https://github.com/klikli-dev/modonomicon/pull/174) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#173](undefined) opened by [@Cmdpro](https://github.com/Cmdpro)*


## [release/v1.20.4-1.58.0] - 2024-02-05
### :sparkles: New Features
- [`b09637b`](https://github.com/klikli-dev/modonomicon/commit/b09637b8d280b8bd0869228c6f17a3b985033d08) - make condition children available *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.57.0] - 2024-01-25
### :bug: Bug Fixes
- [`36e047d`](https://github.com/klikli-dev/modonomicon/commit/36e047d552040148deebbba69c5cb821228068bc) - CJK character render issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`3d03604`](https://github.com/klikli-dev/modonomicon/commit/3d03604d1bc9f4528a4b9c2635079bbe5d55bf34) - update to latest neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.56.1] - 2024-01-21
### :bug: Bug Fixes
- [`ce694be`](https://github.com/klikli-dev/modonomicon/commit/ce694bea88cc84aada83e496fd5eeb8a2a491fa2) - add error handling for unexpected booktextholder render issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.56.0] - 2024-01-21
### :sparkles: New Features
- [`966d497`](https://github.com/klikli-dev/modonomicon/commit/966d49710d668762be7e355bffb21d0ebae9e74a) - refactor builder pattern for remaining model classes *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.55.1] - 2024-01-20
### :sparkles: New Features
- [`0668799`](https://github.com/klikli-dev/modonomicon/commit/0668799c0190bdf6692c45c324cc4c6e3891c548) - enable jei integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.55.0] - 2024-01-19
### :sparkles: New Features
- [`c282c9a`](https://github.com/klikli-dev/modonomicon/commit/c282c9a55cfa21ef83582ec9b2cc69a61f40e66b) - add a configurable zoom factor to category backgrounds *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.54.5] - 2024-01-19
### :sparkles: New Features
- [`c9c83d4`](https://github.com/klikli-dev/modonomicon/commit/c9c83d4e9c69ab0d9ac7c3e74f5390726647c7e3) - update past neo breaking changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`ccb2410`](https://github.com/klikli-dev/modonomicon/commit/ccb2410e54af66e5564cc43db5104af980033232) - missing builder methods for frame textures on the book model *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`6e2fb80`](https://github.com/klikli-dev/modonomicon/commit/6e2fb80381f95d208af20b3f9544135b7347ef77) - update publish action *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`140465f`](https://github.com/klikli-dev/modonomicon/commit/140465f8950670197b7884fcf2e04eeaed7f70a3) - update classnames to reflect they are associated with Neo, not Forge *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.54.4] - 2024-01-14
### :wrench: Chores
- [`7dd4d96`](https://github.com/klikli-dev/modonomicon/commit/7dd4d96ab905348167a31d001e624c331ad8a7e3) - change item link default color *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.54.3] - 2024-01-14
### :bug: Bug Fixes
- [`e6b2265`](https://github.com/klikli-dev/modonomicon/commit/e6b2265573d535759424eea0dab3ad0c43428c7d) - line_reversed for parents *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`131554b`](https://github.com/klikli-dev/modonomicon/commit/131554b39e1893f61ab454125377245cf8e890c9) - remove modloader from dependencies, is handled via loader config *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.54.2] - 2024-01-13
### :bug: Bug Fixes
- [`8d8f890`](https://github.com/klikli-dev/modonomicon/commit/8d8f89000a865a1530373188b5ccba5f059df3b2) - crash due to missing instanceof check *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.54.1] - 2024-01-13
### :bug: Bug Fixes
- [`3d3f520`](https://github.com/klikli-dev/modonomicon/commit/3d3f52019c2fb3cfead10b2bc0ea7869323524a7) - in SP multiblocks and books get cleared on simulated network sync *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.54.0] - 2024-01-13
### :sparkles: New Features
- [`e0e92d0`](https://github.com/klikli-dev/modonomicon/commit/e0e92d0f74d9f1568fcb435f3e8287e74a5a41a9) - add backspace as hotkey for "back" *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`1141dce`](https://github.com/klikli-dev/modonomicon/commit/1141dceb2fef5c505d39b221e26827e2a2f5d227) - switching between book entries sometimes creates two content screens on top of each other *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a73e4cc`](https://github.com/klikli-dev/modonomicon/commit/a73e4cc64a733cd4e359b4efaa896c7a13b3912e) - method signature changed in 1.20.4 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.52.1] - 2024-01-12
### :bug: Bug Fixes
- [`54a4407`](https://github.com/klikli-dev/modonomicon/commit/54a4407faef0f5e61869ee82ecd0795288d3bc68) - Spotlight page shows tooltip twice if on the right side *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.52.0] - 2024-01-11
### :sparkles: New Features
- [`96efa61`](https://github.com/klikli-dev/modonomicon/commit/96efa61c880c27279190ff7c7a6358f9e242c2f1) - add showWhenAnyParentUnlocked to entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.51.1] - 2024-01-10
### :bug: Bug Fixes
- [`067a5e1`](https://github.com/klikli-dev/modonomicon/commit/067a5e171b403023b2b0dffe79fb6c1da2b00976) - add workaround for client not receiving book save state *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.51.0] - 2024-01-10
### :sparkles: New Features
- [`853b8e1`](https://github.com/klikli-dev/modonomicon/commit/853b8e1964e4a13454fb4c80d8a422da61ccecfb) - re-establish reuse compliance *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`513a6da`](https://github.com/klikli-dev/modonomicon/commit/513a6dafaca6b2d120b919798defce3deab3e715) - add category hint to links to locked entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.50.0] - 2024-01-09
### :sparkles: New Features
- [`fd38e97`](https://github.com/klikli-dev/modonomicon/commit/fd38e97f42820fa84d3de472bd228e14cf7d2aa8) - better default font and allow changing font per book *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`6659794`](https://github.com/klikli-dev/modonomicon/commit/66597948f1131982b97029a3c66eaab547c4ffbf) - set mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.49.1] - 2024-01-09
### :bug: Bug Fixes
- [`8acd6d3`](https://github.com/klikli-dev/modonomicon/commit/8acd6d3e3b2b0da56b8d039aa8ddb20a362fd9a5) - force book update and sync after reload command *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.49.0] - 2024-01-09
### :sparkles: New Features
- [`1bf0591`](https://github.com/klikli-dev/modonomicon/commit/1bf059187d1f657fc029f7b97448c70b3c00e007) - add command to reload resource+ datapacks *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.48.1] - 2024-01-08
### :bug: Bug Fixes
- [`795e471`](https://github.com/klikli-dev/modonomicon/commit/795e4710cb2ceeef69fc41a3ab2a50b325e6376d) - connection arrow sometimes renders in front of entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.48.0] - 2024-01-08
### :sparkles: New Features
- [`e7ac009`](https://github.com/klikli-dev/modonomicon/commit/e7ac009123946ae2f86c5f92014db2162ba4face) - add text helper to entry provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.47.0] - 2024-01-08
### :sparkles: New Features
- [`0021dce`](https://github.com/klikli-dev/modonomicon/commit/0021dce2f047be86a26d1bae92131675071c48f7) - add entry provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.46.0] - 2024-01-01
### :sparkles: New Features
- [`c527e26`](https://github.com/klikli-dev/modonomicon/commit/c527e26bdd4b1cf6fb5fdb3f61e011185ea3812a) - add helper for constructing entry pages more conveniently *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`54e2b8b`](https://github.com/klikli-dev/modonomicon/commit/54e2b8bb800cabe5087d4d3903055fbeb8247ca6) - update to latest fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.45.0] - 2024-01-01
### :boom: BREAKING CHANGES
- due to [`8207870`](https://github.com/klikli-dev/modonomicon/commit/82078708496a96bfcd88779009e860dd29b6c603) - update to the new neo network system *(commit by [@klikli-dev](https://github.com/klikli-dev))*:

  update to the new neo network system


### :sparkles: New Features
- [`8207870`](https://github.com/klikli-dev/modonomicon/commit/82078708496a96bfcd88779009e860dd29b6c603) - update to the new neo network system *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`4d0ccd9`](https://github.com/klikli-dev/modonomicon/commit/4d0ccd97ddb75b5bf0fa199e5d44690b2dba46e7) - enable parchment *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.44.0] - 2023-12-27
### :sparkles: New Features
- [`6ae19a8`](https://github.com/klikli-dev/modonomicon/commit/6ae19a8cbcd4cbb443184941001e88f4d846aae4) - add fluid rendering to multiblocks *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.43.3] - 2023-12-26
### :bug: Bug Fixes
- [`a9eca6f`](https://github.com/klikli-dev/modonomicon/commit/a9eca6f3b67dbd2988966358b40e264282b49ee5) - make book preprender abort if build failed to allow smoother error handling when opening book *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.43.2] - 2023-12-23
### :bug: Bug Fixes
- [`eeb900e`](https://github.com/klikli-dev/modonomicon/commit/eeb900e68809ee04c2870f3387b08b757af0469b) - modonomicons not showing in creative tab until reload *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4c3c669`](https://github.com/klikli-dev/modonomicon/commit/4c3c66992fa2af2fd29ebba2861b12721062ab0a) - creative tabs for fabric *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5cd7dc8`](https://github.com/klikli-dev/modonomicon/commit/5cd7dc81eb480a64ff9d5e978f4a7885aba3ec9e) - neo creative tab registry access *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.43.0] - 2023-12-23
### :sparkles: New Features
- [`ef40091`](https://github.com/klikli-dev/modonomicon/commit/ef40091d91139d75d88b7b7c554ec18138e41d14) - allow predicate state matchers to not count towards block total count of multiblock *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.42.1] - 2023-12-22
### :bug: Bug Fixes
- [`0a35282`](https://github.com/klikli-dev/modonomicon/commit/0a3528244c759fe2b00d2ab62e3fcf3b4f4b3562) - ground layer padding extra rows too short *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e8f5149`](https://github.com/klikli-dev/modonomicon/commit/e8f5149fd79816c317d921d7ae2030f40f7c71c4) - set gradle project name to mc version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.42.0] - 2023-12-21
### :sparkles: New Features
- [`61fb319`](https://github.com/klikli-dev/modonomicon/commit/61fb319be1e09d3aa9a5b5826172a2698dfe4d02) - upgrade to 1.20.4 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.2-1.42.0] - 2023-12-19
### :sparkles: New Features
- [`ffad9b2`](https://github.com/klikli-dev/modonomicon/commit/ffad9b263ce510eaba44b594e4807252bab14605) - allow custom texture size for book icons *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`dd7469b`](https://github.com/klikli-dev/modonomicon/commit/dd7469b2bca1ae72533f433036327c95c6b33f89) - duplicate strategy for neo sources jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`d240404`](https://github.com/klikli-dev/modonomicon/commit/d240404e37fafc9baa3cf7b15a7c0977a516ab96) - remove unused build instruction *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2a96010`](https://github.com/klikli-dev/modonomicon/commit/2a96010473dd34ef1f335c149a03a6f8fddc0f14) - move most resources to common *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.2-1.41.2] - 2023-12-04
### :sparkles: New Features
- [`a98bb85`](https://github.com/klikli-dev/modonomicon/commit/a98bb858191f3d148664ef53bc00f5fe3caaad25) - proper mc classpath setup *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`38bc0fb`](https://github.com/klikli-dev/modonomicon/commit/38bc0fbf5b8aa9cef6667efae0a23a7050b00d65) - tooltip says eye icon is left but it is right *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.2-1.41.1] - 2023-12-01
### :bug: Bug Fixes
- [`486c785`](https://github.com/klikli-dev/modonomicon/commit/486c785fb56309d26a00f4c25dc3534a833e2243) - advancement condition tooltip bug *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`31aa78f`](https://github.com/klikli-dev/modonomicon/commit/31aa78ff1522d080d5edb4843d3a4a1590df80e4) - update workflow *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.40.0] - 2023-10-12
### :sparkles: New Features
- [`fa874b9`](https://github.com/klikli-dev/modonomicon/commit/fa874b9ae044e2a2f2028b1913cdd767ea29e2fd) - add on entry clicked event *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e4cacf4`](https://github.com/klikli-dev/modonomicon/commit/e4cacf42697c5b9cb4f0dba12404db1e809a7631) - update dependencies *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.39.1] - 2023-10-09
### :bug: Bug Fixes
- [`a546cfa`](https://github.com/klikli-dev/modonomicon/commit/a546cfadfa7b7deffa00b12758066313747b9fab) - advancement title translation in advancement condition *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.39.0] - 2023-08-01
### :sparkles: New Features
- [`70609c9`](https://github.com/klikli-dev/modonomicon/commit/70609c99323b605f79e3dd5ffe45cad96ea05046) - add neoforge to mod platform list *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`fdab288`](https://github.com/klikli-dev/modonomicon/commit/fdab2889cb07f9d34dbb27f5c9958e934ed76c1a) - make tag matcher log error instead of throwing exception if tag unavailable *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.38.6] - 2023-07-24
### :bug: Bug Fixes
- [`37bb030`](https://github.com/klikli-dev/modonomicon/commit/37bb0303e583d021beb83270a6ed92e872233e75) - book state not saved in SP *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b242bbf`](https://github.com/klikli-dev/modonomicon/commit/b242bbfeb04f55c6a766e3d889adea3031617790) - cleanup book state on world unload *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`7704287`](https://github.com/klikli-dev/modonomicon/commit/7704287a21b334ba06f667bbdc372478621f209e) - cleanup github action *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.38.5] - 2023-07-22
### :sparkles: New Features
- [`ced72fa`](https://github.com/klikli-dev/modonomicon/commit/ced72fa5b4e5d34fe84a13d92bcf07611803107a) - switch to cloudsmith maven *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e00f662`](https://github.com/klikli-dev/modonomicon/commit/e00f662c73d44268b1a91a0f62e93319eb042687) - simplify reobf *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.38.4] - 2023-07-21
### :bug: Bug Fixes
- [`6e7214a`](https://github.com/klikli-dev/modonomicon/commit/6e7214a716854c93a8dd3d6c6608f0142d7c0022) - **ci/cd**: publish creates non-obfed jarjar *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`d7e4c94`](https://github.com/klikli-dev/modonomicon/commit/d7e4c94b85f6fc3b84eb5a2ba63025b5d42e9191) - **ci/cd**: enable cache cleanup *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.38.3] - 2023-07-21
### :bug: Bug Fixes
- [`6d912af`](https://github.com/klikli-dev/modonomicon/commit/6d912af8aa2a74e19c73ddbf674115bcfb60d65a) - **ci/cd**: artefact upload to github release *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.38.2] - 2023-07-21
### :sparkles: New Features
- [`31411ec`](https://github.com/klikli-dev/modonomicon/commit/31411ec6834e3d34bcc4fa15a19ee4c047349986) - update licensing links for maven *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`4c78b5e`](https://github.com/klikli-dev/modonomicon/commit/4c78b5e29ab02a551e97459e91d6cf86e4ca6f79) - artefact upload to github release *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`90f13f4`](https://github.com/klikli-dev/modonomicon/commit/90f13f43f23a401526fbe2c9fa09d98e82b651bd) - **fabric**: book not showing up in the right creative tab *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.38.1] - 2023-07-20
### :bug: Bug Fixes
- [`356aa0b`](https://github.com/klikli-dev/modonomicon/commit/356aa0b1a2025ffda63a60f391ae2258efd7352f) - fabric version file name *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`364154d`](https://github.com/klikli-dev/modonomicon/commit/364154df0f8c40efc4961e28e3203c10efb4b2e3) - crash on startup *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.38.0] - 2023-07-19
### :sparkles: New Features
- [`0aec62f`](https://github.com/klikli-dev/modonomicon/commit/0aec62f15439d635d12d06b42bc52eb5c1060694) - Multiloader setup (= Forge + Fabric Version available) *(PR [#138](https://github.com/klikli-dev/modonomicon/pull/138) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#127](undefined) opened by [@klikli-dev](https://github.com/klikli-dev)*


## [release/v1.20.1-1.37.0] - 2023-06-30
### :sparkles: New Features
- [`e668701`](https://github.com/klikli-dev/modonomicon/commit/e668701ed88316776fe365e31a963603cdf2b5aa) - simplify api, improve category provider helpers *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.36.4] - 2023-06-30
### :sparkles: New Features
- [`25bb7d7`](https://github.com/klikli-dev/modonomicon/commit/25bb7d709a5a974f9b4d850da54a58aa910acf34) - add some more helper shortcuts to category provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`cb5ebd3`](https://github.com/klikli-dev/modonomicon/commit/cb5ebd33e2cd549fef97e24e62829293831687e1) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.36.3] - 2023-06-28
### :sparkles: New Features
- [`bea5360`](https://github.com/klikli-dev/modonomicon/commit/bea5360317b65db9bfcf09c48b98fdbec59f23a4) - add category link helper *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`bd17f77`](https://github.com/klikli-dev/modonomicon/commit/bd17f7701e80b56f373a2bd7fbf94e1e1c4c0fbd) - update mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6dc0282`](https://github.com/klikli-dev/modonomicon/commit/6dc028236c29a38ad5ebc2d36b33f78e4e07a282) - update to 1.20.1 parchment mappings *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.36.2] - 2023-06-25
### :bug: Bug Fixes
- [`87f83a2`](https://github.com/klikli-dev/modonomicon/commit/87f83a20f4934c20b78dff0f6b3939df6fd6ae6c) - make advancement condition take resource location as id *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.36.1] - 2023-06-25
### :bug: Bug Fixes
- [`7123c9c`](https://github.com/klikli-dev/modonomicon/commit/7123c9cee7396128191cd904fd9ef01fe2263cad) - multi-item ingredient not supported, only tag *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.36.0] - 2023-06-16
### :sparkles: New Features
- [`df63b9a`](https://github.com/klikli-dev/modonomicon/commit/df63b9a5a310b7c4d61911d778dafd6507f82b1c) - improve new provider API *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.35.0] - 2023-06-15
### :sparkles: New Features
- [`466a257`](https://github.com/klikli-dev/modonomicon/commit/466a257e16a76f8166e956d6653d32f60ed39bf2) - add category provider with helper functionality *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e3f9645`](https://github.com/klikli-dev/modonomicon/commit/e3f964545f0c8d797e59ed712264d64327b9aa2c) - switch to new publish plugin that supports modrinth *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8973962`](https://github.com/klikli-dev/modonomicon/commit/89739629e1348ce0e6af8b8b289c0582079d77bd) - fix new publish plugin file selection *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.34.0] - 2023-06-14
### :sparkles: New Features
- [`836e0cf`](https://github.com/klikli-dev/modonomicon/commit/836e0cf09a16717bbe7c113b63ecdb13182d59cf) - add support for in-book translations *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`c465e1d`](https://github.com/klikli-dev/modonomicon/commit/c465e1da42938bf294c8ff060883cb326fadf9e4) - fix cf metadata *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.33.1] - 2023-06-14
### :sparkles: New Features
- [`56cedce`](https://github.com/klikli-dev/modonomicon/commit/56cedce502697cab9bd5268e7655068d11e838cf) - update to 1.20.1 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.33.1] - 2023-06-12
### :bug: Bug Fixes
- [`c1c0ab3`](https://github.com/klikli-dev/modonomicon/commit/c1c0ab3e2c7e6feae12ab1d657a7b9d918fa38ad) - discrepancy in command data model *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.33.0] - 2023-06-12
### :sparkles: New Features
- [`ef94f76`](https://github.com/klikli-dev/modonomicon/commit/ef94f76d50ca7e10a879867af41bcfa5c2750d30) - add command support for links and for entry read *(PR [#125](https://github.com/klikli-dev/modonomicon/pull/125) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.32.5] - 2023-06-12
### :bug: Bug Fixes
- [`6d58c9a`](https://github.com/klikli-dev/modonomicon/commit/6d58c9a32f728804b56b213c6a4534369ba5b633) - texture (= non item) entry icons rendering behind entry background *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`251d63c`](https://github.com/klikli-dev/modonomicon/commit/251d63ce878b67a5c38f487481673ad6728cf414) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.32.4] - 2023-06-09
### :bug: Bug Fixes
- [`34c2fee`](https://github.com/klikli-dev/modonomicon/commit/34c2feea349f28056e9eab7223bc8831bda13abd) - allow all patchouli versions *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`dc2df38`](https://github.com/klikli-dev/modonomicon/commit/dc2df387d43aac602125688cc2cfb385ffc50bcf) - re-establish reuse compliance *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.32.3] - 2023-06-09
### :wrench: Chores
- [`86f9c2a`](https://github.com/klikli-dev/modonomicon/commit/86f9c2a35034177ba5f0d8a04960bb9576810101) - enable jei *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.32.2] - 2023-06-08
### :sparkles: New Features
- [`9aa294d`](https://github.com/klikli-dev/modonomicon/commit/9aa294d30ff00e6b14e5c670e19689b2322ed279) - upgrade to 1.20.0 *(PR [#121](https://github.com/klikli-dev/modonomicon/pull/121) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`dc68e98`](https://github.com/klikli-dev/modonomicon/commit/dc68e98829dec4d384bdd2b37faa59ed78ce0c9d) - gradle build *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.32.2] - 2023-05-31
### :sparkles: New Features
- [`7c45a56`](https://github.com/klikli-dev/modonomicon/commit/7c45a56ddac8860a531f000cc969f8020ec608cd) - create zh_cn.json *(PR [#120](https://github.com/klikli-dev/modonomicon/pull/120) by [@Zoshsgahdnkc](https://github.com/Zoshsgahdnkc))*


## [release/v1.19.4-1.32.1] - 2023-05-07
### :bug: Bug Fixes
- [`ccd83d8`](https://github.com/klikli-dev/modonomicon/commit/ccd83d8cbf57529a74495cb245422e66f768989e) - itemstacks are not valid set unique identifiers *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.32.0] - 2023-05-07
### :sparkles: New Features
- [`be4d677`](https://github.com/klikli-dev/modonomicon/commit/be4d677cebb05474039a5760cbaeb0ae6ff95d51) - add render filtering for item/fluid stacks in the book *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.31.6] - 2023-05-03
### :sparkles: New Features
- [`abd2776`](https://github.com/klikli-dev/modonomicon/commit/abd277666221a3cf5d082e098804a76a53ea4661) - Update ru_ru.json *(PR [#117](https://github.com/klikli-dev/modonomicon/pull/117) by [@Heimdallr-1](https://github.com/Heimdallr-1))*

### :wrench: Chores
- [`5c7586d`](https://github.com/klikli-dev/modonomicon/commit/5c7586d43b77b6b7a2751c46f311d61d001952be) - update to latest jei *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.31.5] - 2023-04-30
### :bug: Bug Fixes
- [`2bab28f`](https://github.com/klikli-dev/modonomicon/commit/2bab28f6666259eee7bd0c3dd89190bac700bd68) - reset render color after fluid rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.31.4] - 2023-04-30
### :wrench: Chores
- [`ce4a361`](https://github.com/klikli-dev/modonomicon/commit/ce4a361c65476658a54ec15acd82ecb1d432e62c) - improve fluid stack rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.31.3] - 2023-04-30
### :wrench: Chores
- [`10e1040`](https://github.com/klikli-dev/modonomicon/commit/10e1040fadbf576490855d96ff1e41d4d4e1bf3e) - remove number formatting for fluid tooltips *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.31.2] - 2023-04-30
### :bug: Bug Fixes
- [`40c2510`](https://github.com/klikli-dev/modonomicon/commit/40c2510e6e5e7fd3a9817a188739c5315694b428) - tooltip not resetting *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`525fcd7`](https://github.com/klikli-dev/modonomicon/commit/525fcd73496dc16119263886103467c4a65a10d9) - fluid tooltip lang key -> translation missing *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.31.1] - 2023-04-30
### :bug: Bug Fixes
- [`d1a4641`](https://github.com/klikli-dev/modonomicon/commit/d1a46417c7b2bf70e7c4b233cee72e00066f2077) - recursion *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.31.0] - 2023-04-30
### :sparkles: New Features
- [`11f031f`](https://github.com/klikli-dev/modonomicon/commit/11f031f6facda764e947dbf207f86d71100da408) - add fluid stack rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`76389de`](https://github.com/klikli-dev/modonomicon/commit/76389de367b41e67beaefb51de57f60b4b85cfb1) - add missing licenses and statements for REUSE compliance *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.30.3] - 2023-04-26
### :bug: Bug Fixes
- [`cc6a563`](https://github.com/klikli-dev/modonomicon/commit/cc6a563e3c7d1863ebf60e9fc1dc1aececf247e9) - tooltip rendering behind images *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.30.2] - 2023-04-03
### :sparkles: New Features
- [`1cf2618`](https://github.com/klikli-dev/modonomicon/commit/1cf26180051846af046d0c0b3bc55587388e8857) - enable jei integration now that jei is updated *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`adb9000`](https://github.com/klikli-dev/modonomicon/commit/adb9000f8e463e50a38fb925d7f7ea4ca5e47908) - render issues with block items *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.30.1] - 2023-04-01
### :sparkles: New Features
- [`17ebb72`](https://github.com/klikli-dev/modonomicon/commit/17ebb72ce5d75391371e1d05e50d63abe387b8e3) - Create ru_ru.json *(PR [#113](https://github.com/klikli-dev/modonomicon/pull/113) by [@Heimdallr-1](https://github.com/Heimdallr-1))*

### :bug: Bug Fixes
- [`923bdac`](https://github.com/klikli-dev/modonomicon/commit/923bdac637722b01d778566d33dae7e614130373) - render issues if ftb chunks or chunk pregenerator are present *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.30.0] - 2023-03-24
### :sparkles: New Features
- [`46ea912`](https://github.com/klikli-dev/modonomicon/commit/46ea912a219fbbe9fbedd179518fd20d5df00dda) - update to 1.19.4 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9b9cf5d`](https://github.com/klikli-dev/modonomicon/commit/9b9cf5dce7144ff9863bb12aaab6a23d8b80955d) - render improvements *(PR [#111](https://github.com/klikli-dev/modonomicon/pull/111) by [@klikli-dev](https://github.com/klikli-dev))*
- [`dc9907f`](https://github.com/klikli-dev/modonomicon/commit/dc9907f8bb24a733d081430b4ae877996c2706d2) - new smithing recipe rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`816a0f4`](https://github.com/klikli-dev/modonomicon/commit/816a0f4c39f2c01c2a0ebb66b6f0f282ace42001) - scissor rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7325e6d`](https://github.com/klikli-dev/modonomicon/commit/7325e6d3e76628ce0caaa2fe5744fa43e77d6706) - entry tooltips rendering behind frame *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3611de2`](https://github.com/klikli-dev/modonomicon/commit/3611de217b0cc5c4b1ec04ddddcf06f09cd6a435) - button tooltips "stuck" after click *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`062e56f`](https://github.com/klikli-dev/modonomicon/commit/062e56f6198b958031c98d325614e0f95b7fe9b4) - update scissor usage to use MC helper *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5b761c9`](https://github.com/klikli-dev/modonomicon/commit/5b761c96658ae270e85db1d2b47c67d76c5c0a93) - set correct branch for changelogs *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.29.0] - 2023-03-15
### :sparkles: New Features
- [`d25945d`](https://github.com/klikli-dev/modonomicon/commit/d25945d12c1ec735b88fb48767fb04246c1acc97) - update book model to require proper 1.19.3 creative tab *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`be901d5`](https://github.com/klikli-dev/modonomicon/commit/be901d5276b6b312329a2c50bf3b15465e395ee3) - cleanup paths in book provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.28.0] - 2023-03-14
### :sparkles: New Features
- [`86d938a`](https://github.com/klikli-dev/modonomicon/commit/86d938a528c06675c86d81f50828344a3613ae70) - add multiblock datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.27.0] - 2023-03-10
### :sparkles: New Features
- [`f84d8a3`](https://github.com/klikli-dev/modonomicon/commit/f84d8a3948e5aa46f048994c338f02541c2177c2) - add withEntryBackground overload that takes a pair *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`2b611e8`](https://github.com/klikli-dev/modonomicon/commit/2b611e8ba92706de24f0b03ff7298316ac9c0fe1) - update mod version to 1.27.0 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.25.0] - 2023-02-18
### :sparkles: New Features
- [`a754d7c`](https://github.com/klikli-dev/modonomicon/commit/a754d7c7e3eca3e3987a2435b86440663cf00def) - add offset getters to multiblock *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`d627b87`](https://github.com/klikli-dev/modonomicon/commit/d627b8734b39018335c7b567e83bc8b4af9dcf7d) - outdated references to patchouli *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.24.0] - 2023-02-12
### :sparkles: New Features
- [`d798c93`](https://github.com/klikli-dev/modonomicon/commit/d798c93675d3d2fb095aeb87a23850dd342b588a) - add text margin config to book *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`3b52872`](https://github.com/klikli-dev/modonomicon/commit/3b52872f8797525e61c2ddbd4e5b881dc9570414) - use constant mod id *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.23.2] - 2023-01-01
### :bug: Bug Fixes
- [`5c8cad7`](https://github.com/klikli-dev/modonomicon/commit/5c8cad718437707e3308a16c91bf4aeb66c0f775) - network replicated type of mod loaded condition was advancement condition *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.23.1] - 2022-12-30
### :bug: Bug Fixes
- [`963ea27`](https://github.com/klikli-dev/modonomicon/commit/963ea27af7f95617cedf34e1f759e60078c3ffa5) - add missing model for book mod loaded condition *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.23.0] - 2022-12-30
### :sparkles: New Features
- [`7d813a1`](https://github.com/klikli-dev/modonomicon/commit/7d813a16cf7771f66124f0ef697966ac0e78c2bf) - add mod loaded unlock condition *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.22.1] - 2022-12-29
### :bug: Bug Fixes
- [`e96784f`](https://github.com/klikli-dev/modonomicon/commit/e96784fa4433f46eed59714ad73be42d065e1b30) - switch to concurrent maps where necessary *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.22.0] - 2022-12-27
### :sparkles: New Features
- [`2f26c11`](https://github.com/klikli-dev/modonomicon/commit/2f26c11c14c7a97fa48f2533f8bfb5c050694b25) - add better error reporting to book condition checks *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`de4125c`](https://github.com/klikli-dev/modonomicon/commit/de4125ce85cf42f7f19c6e2da39450ac08879861) - handle edge case where capability is updated before books are built *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e478e03`](https://github.com/klikli-dev/modonomicon/commit/e478e03dc18a92e4f205859f40435a0d7ea7de1d) - reformat *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.21.1] - 2022-12-22
### :sparkles: New Features
- [`c619c12`](https://github.com/klikli-dev/modonomicon/commit/c619c12b6fc110ab9508669825db9dbdec9fc3bd) - add shortcut for cat/entry icons from item and add docs *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`8cb33a3`](https://github.com/klikli-dev/modonomicon/commit/8cb33a35d33539caf3f328aede6f1c707149782d) - update mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.21.0] - 2022-12-21
### :boom: BREAKING CHANGES
- due to [`c0a4abd`](https://github.com/klikli-dev/modonomicon/commit/c0a4abde333d161b2105ab6ff60edc9012aed6cd) - change folder for modonomicon data. *(commit by [@klikli-dev](https://github.com/klikli-dev))*:

  /data/<modid>/modonomicons is now /data/<modid>/modonomicon/books and /data/<modid>/modonomicon_multiblocks is now /data/<modid>/modonomicon/multiblocks


### :sparkles: New Features
- [`c0a4abd`](https://github.com/klikli-dev/modonomicon/commit/c0a4abde333d161b2105ab6ff60edc9012aed6cd) - change folder for modonomicon data. *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`874af30`](https://github.com/klikli-dev/modonomicon/commit/874af309ab30799bc71bfccb5609e013733ca022) - refactor source sets *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.20.0] - 2022-12-21
### :sparkles: New Features
- [`1475f92`](https://github.com/klikli-dev/modonomicon/commit/1475f923b8a5ad4f3695c0f54a4e340e583e2e31) - add shortcut for withParent from BookEntryModel *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b5cfcd1`](https://github.com/klikli-dev/modonomicon/commit/b5cfcd14d8a06de6471a81a93fad0c2c2ecd35cc) - add shortcut for withParent from BookEntryModel.Builder *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`5b7611a`](https://github.com/klikli-dev/modonomicon/commit/5b7611a1445ddad42fb10d1b8cb665f152609c8c) - entry icon hover issues near book border *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c22ea02`](https://github.com/klikli-dev/modonomicon/commit/c22ea0214611d1c9393cd2f1a9f8b3f3aae2c0b9) - add api sources to sources jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2c523ea`](https://github.com/klikli-dev/modonomicon/commit/2c523eaa79db577e0f2c4ffe270cea5907164efc) - reobfuscate sources jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`55583d1`](https://github.com/klikli-dev/modonomicon/commit/55583d1316292e46a624fbe454f5600c193bd92a) - set correct from type for sources jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`cbd7d55`](https://github.com/klikli-dev/modonomicon/commit/cbd7d55d4a5d37454bb6a6851287614080837bdb) - update workflow to match renamed branch *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d99096b`](https://github.com/klikli-dev/modonomicon/commit/d99096b404b8592c7cfd82da9d0819799d539f6e) - update forge and mappings *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`39a6b02`](https://github.com/klikli-dev/modonomicon/commit/39a6b0283e3f188f49d738a4781f9ca35451f805) - disable changelog for test builds *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ded8735`](https://github.com/klikli-dev/modonomicon/commit/ded8735dca174a626deb86bd13badbb1f76d09c1) - add docs to BookEntryModel *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`44f7d6d`](https://github.com/klikli-dev/modonomicon/commit/44f7d6dcf6f0214da78d86dea8b4fb2e201b4659) - add maven artifact id for consistent artifact output *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d7bef0c`](https://github.com/klikli-dev/modonomicon/commit/d7bef0c1ce7aa129803a7d2dbe997d210ded6bb6) - set mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.19.0] - 2022-12-20
### :bug: Bug Fixes
- [`f436a68`](https://github.com/klikli-dev/modonomicon/commit/f436a68780ef244dea36cf51f4f7fa2836a20355) - entry icon hover issues near book border *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [beta/v1.19.3-1.18.1] - 2022-12-20
### :sparkles: New Features
- [`877b13f`](https://github.com/klikli-dev/modonomicon/commit/877b13f77f3c5f45b36b39df1e87b3c6431869c7) - update to latest forge datagen changes for 44.0.37 *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`82920fe`](https://github.com/klikli-dev/modonomicon/commit/82920fe1a5c4adbd94b72a1f18ebbf852bba8e18) - update to latest 1.19.3 mappings *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e18e1f8`](https://github.com/klikli-dev/modonomicon/commit/e18e1f8b0e2cb76e7200cdb7d63c8a3b2fba6a11) - disable changelog for test builds *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [beta/v1.19.3-1.18.0] - 2022-12-11
### :sparkles: New Features
- [`de4cea6`](https://github.com/klikli-dev/modonomicon/commit/de4cea65c1e7949199b2683e17150deec965ff36) - update to forge 44.0.6 breaking changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`d62fc1f`](https://github.com/klikli-dev/modonomicon/commit/d62fc1f45f394018e73153f0c79cf021d10d2c6e) - fix pack.mcmeta format *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`baea47d`](https://github.com/klikli-dev/modonomicon/commit/baea47d9c701222a89e0dfdb524a8b944dc1f1b3) - set minimum required forge version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [beta/v1.19.3-1.17.0] - 2022-12-10
### :sparkles: New Features
- [`75ca997`](https://github.com/klikli-dev/modonomicon/commit/75ca997f416c29e22c1c32064838815efccae599) - update to 1.19.3 *(PR [#107](https://github.com/klikli-dev/modonomicon/pull/107) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`1a3e45b`](https://github.com/klikli-dev/modonomicon/commit/1a3e45b7a96fa0a22eb0a568881c895f3ab9952f) - update release workflow to 1.19.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


[beta/v1.19.3-1.17.0]: https://github.com/klikli-dev/modonomicon/compare/dummy/v1.19.3-0.0.0...beta/v1.19.3-1.17.0
[beta/v1.19.3-1.18.0]: https://github.com/klikli-dev/modonomicon/compare/beta/v1.19.3-1.17.0...beta/v1.19.3-1.18.0
[beta/v1.19.3-1.18.1]: https://github.com/klikli-dev/modonomicon/compare/beta/v1.19.3-1.18.0...beta/v1.19.3-1.18.1
[release/v1.19.3-1.19.0]: https://github.com/klikli-dev/modonomicon/compare/beta/v1.19.3-1.18.1...release/v1.19.3-1.19.0
[release/v1.19.3-1.20.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.19.0...release/v1.19.3-1.20.0
[release/v1.19.3-1.21.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.20.0...release/v1.19.3-1.21.0
[release/v1.19.3-1.21.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.21.0...release/v1.19.3-1.21.1
[release/v1.19.3-1.22.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.21.1...release/v1.19.3-1.22.0
[release/v1.19.3-1.22.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.22.0...release/v1.19.3-1.22.1
[release/v1.19.3-1.23.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.22.1...release/v1.19.3-1.23.0
[release/v1.19.3-1.23.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.23.0...release/v1.19.3-1.23.1
[release/v1.19.3-1.23.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.23.1...release/v1.19.3-1.23.2
[release/v1.19.3-1.24.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.23.2...release/v1.19.3-1.24.0
[release/v1.19.3-1.25.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.24.0...release/v1.19.3-1.25.0
[release/v1.19.3-1.27.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.25.0...release/v1.19.3-1.27.0
[release/v1.19.3-1.28.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.27.0...release/v1.19.3-1.28.0
[release/v1.19.3-1.29.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.3-1.28.0...release/v1.19.3-1.29.0
[release/v1.19.4-1.30.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-0.0.0...release/v1.19.4-1.30.0
[release/v1.19.4-1.30.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.30.0...release/v1.19.4-1.30.1
[release/v1.19.4-1.30.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.30.1...release/v1.19.4-1.30.2
[release/v1.19.4-1.30.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.30.2...release/v1.19.4-1.30.3
[release/v1.19.4-1.31.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.30.3...release/v1.19.4-1.31.0
[release/v1.19.4-1.31.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.31.0...release/v1.19.4-1.31.1
[release/v1.19.4-1.31.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.31.1...release/v1.19.4-1.31.2
[release/v1.19.4-1.31.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.31.2...release/v1.19.4-1.31.3
[release/v1.19.4-1.31.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.31.3...release/v1.19.4-1.31.4
[release/v1.19.4-1.31.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.31.4...release/v1.19.4-1.31.5
[release/v1.19.4-1.31.6]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.31.5...release/v1.19.4-1.31.6
[release/v1.19.4-1.32.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.31.6...release/v1.19.4-1.32.0
[release/v1.19.4-1.32.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.32.0...release/v1.19.4-1.32.1
[release/v1.19.4-1.32.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.19.4-1.32.1...release/v1.19.4-1.32.2
[release/v1.20-1.32.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20-0.0.0...release/v1.20-1.32.2
[release/v1.20-1.32.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20-1.32.2...release/v1.20-1.32.3
[release/v1.20-1.32.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20-1.32.3...release/v1.20-1.32.4
[release/v1.20-1.32.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20-1.32.4...release/v1.20-1.32.5
[release/v1.20-1.33.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20-1.32.5...release/v1.20-1.33.0
[release/v1.20-1.33.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20-1.33.0...release/v1.20-1.33.1
[release/v1.20.1-1.33.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-0.0.0...release/v1.20.1-1.33.1
[release/v1.20.1-1.34.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.33.1...release/v1.20.1-1.34.0
[release/v1.20.1-1.35.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.34.0...release/v1.20.1-1.35.0
[release/v1.20.1-1.36.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.35.0...release/v1.20.1-1.36.0
[release/v1.20.1-1.36.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.36.0...release/v1.20.1-1.36.1
[release/v1.20.1-1.36.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.36.1...release/v1.20.1-1.36.2
[release/v1.20.1-1.36.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.36.2...release/v1.20.1-1.36.3
[release/v1.20.1-1.36.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.36.3...release/v1.20.1-1.36.4
[release/v1.20.1-1.37.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.36.4...release/v1.20.1-1.37.0
[release/v1.20.1-1.38.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.37.0...release/v1.20.1-1.38.0
[release/v1.20.1-1.38.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.38.0...release/v1.20.1-1.38.1
[release/v1.20.1-1.38.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.38.1...release/v1.20.1-1.38.2
[release/v1.20.1-1.38.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.38.2...release/v1.20.1-1.38.3
[release/v1.20.1-1.38.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.38.3...release/v1.20.1-1.38.4
[release/v1.20.1-1.38.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.38.4...release/v1.20.1-1.38.5
[release/v1.20.1-1.38.6]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.38.5...release/v1.20.1-1.38.6
[release/v1.20.1-1.39.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.38.6...release/v1.20.1-1.39.0
[release/v1.20.1-1.39.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.39.0...release/v1.20.1-1.39.1
[release/v1.20.1-1.40.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.39.1...release/v1.20.1-1.40.0
[release/v1.20.2-1.41.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.2-1.41.0...release/v1.20.2-1.41.1
[release/v1.20.2-1.41.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.2-1.41.1...release/v1.20.2-1.41.2
[release/v1.20.2-1.42.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.2-1.41.2...release/v1.20.2-1.42.0
[release/v1.20.4-1.42.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4.0.0.0...release/v1.20.4-1.42.0
[release/v1.20.4-1.42.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.42.0...release/v1.20.4-1.42.1
[release/v1.20.4-1.43.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.42.1...release/v1.20.4-1.43.0
[release/v1.20.4-1.43.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.43.0...release/v1.20.4-1.43.2
[release/v1.20.4-1.43.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.43.2...release/v1.20.4-1.43.3
[release/v1.20.4-1.44.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.43.3...release/v1.20.4-1.44.0
[release/v1.20.4-1.45.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.44.0...release/v1.20.4-1.45.0
[release/v1.20.4-1.46.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.45.0...release/v1.20.4-1.46.0
[release/v1.20.4-1.47.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.46.0...release/v1.20.4-1.47.0
[release/v1.20.4-1.48.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.47.0...release/v1.20.4-1.48.0
[release/v1.20.4-1.48.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.48.0...release/v1.20.4-1.48.1
[release/v1.20.4-1.49.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.48.1...release/v1.20.4-1.49.0
[release/v1.20.4-1.49.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.49.0...release/v1.20.4-1.49.1
[release/v1.20.4-1.50.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.49.1...release/v1.20.4-1.50.0
[release/v1.20.4-1.51.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.50.0...release/v1.20.4-1.51.0
[release/v1.20.4-1.51.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.51.0...release/v1.20.4-1.51.1
[release/v1.20.4-1.52.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.51.1...release/v1.20.4-1.52.0
[release/v1.20.4-1.52.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.52.0...release/v1.20.4-1.52.1
[release/v1.20.4-1.54.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.53.0...release/v1.20.4-1.54.0
[release/v1.20.4-1.54.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.54.0...release/v1.20.4-1.54.1
[release/v1.20.4-1.54.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.54.1...release/v1.20.4-1.54.2
[release/v1.20.4-1.54.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.54.2...release/v1.20.4-1.54.3
[release/v1.20.4-1.54.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.54.3...release/v1.20.4-1.54.4
[release/v1.20.4-1.54.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.54.4...release/v1.20.4-1.54.5
[release/v1.20.4-1.55.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.54.5...release/v1.20.4-1.55.0
[release/v1.20.4-1.55.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.55.0...release/v1.20.4-1.55.1
[release/v1.20.4-1.56.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.55.1...release/v1.20.4-1.56.0
[release/v1.20.4-1.56.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.56.0...release/v1.20.4-1.56.1
[release/v1.20.4-1.57.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.56.1...release/v1.20.4-1.57.0
[release/v1.20.4-1.58.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.57.0...release/v1.20.4-1.58.0
[release/v1.20.4-1.59.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.58.0...release/v1.20.4-1.59.0
[release/v1.20.4-1.60.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.59.0...release/v1.20.4-1.60.0
[release/v1.20.4-1.61.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.60.0...release/v1.20.4-1.61.0
[release/v1.20.4-1.61.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.61.0...release/v1.20.4-1.61.1
[release/v1.20.4-1.62.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.61.1...release/v1.20.4-1.62.0
[release/v1.20.4-1.63.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.62.0...release/v1.20.4-1.63.0
[release/v1.20.4-1.64.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.63.0...release/v1.20.4-1.64.0
[release/v1.20.4-1.65.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.64.0...release/v1.20.4-1.65.0
[release/v1.20.4-1.66.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.65.0...release/v1.20.4-1.66.0
[release/v1.20.4-1.66.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.66.0...release/v1.20.4-1.66.2
[release/v1.20.4-1.66.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.66.2...release/v1.20.4-1.66.3
[release/v1.20.4-1.66.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.66.3...release/v1.20.4-1.66.5
[release/v1.20.4-1.67.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.66.5...release/v1.20.4-1.67.0
[release/v1.20.4-1.67.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.67.0...release/v1.20.4-1.67.1
[release/v1.20.4-1.68.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.67.1...release/v1.20.4-1.68.0
[release/v1.20.4-1.69.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.68.0...release/v1.20.4-1.69.0
[release/v1.20.4-1.69.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.4-1.69.0...release/v1.20.4-1.69.1
[release/v1.20.5-1.69.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.5-0.0.0...release/v1.20.5-1.69.2
[release/v1.20.6-1.69.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-0.0.0...release/v1.20.6-1.69.3
[release/v1.20.6-1.70.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.69.3...release/v1.20.6-1.70.0
[release/v1.20.6-1.70.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.70.0...release/v1.20.6-1.70.1
[release/v1.20.6-1.71.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.70.1...release/v1.20.6-1.71.1
[release/v1.20.6-1.72.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.71.1...release/v1.20.6-1.72.0
[release/v1.20.6-1.72.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.72.0...release/v1.20.6-1.72.1
[release/v1.20.6-1.72.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.72.1...release/v1.20.6-1.72.2
[release/v1.20.6-1.73.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.72.2...release/v1.20.6-1.73.0
[release/v1.20.6-1.73.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.73.0...release/v1.20.6-1.73.1
[release/v1.20.6-1.73.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.73.1...release/v1.20.6-1.73.2
[release/v1.20.6-1.73.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.6-1.73.2...release/v1.20.6-1.73.3
[release/v1.21-1.73.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-0.0.0...release/v1.21-1.73.3
[release/v1.21-1.74.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.73.3...release/v1.21-1.74.0
[release/v1.21-1.74.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.74.2...release/v1.21-1.74.3
[release/v1.21-1.74.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.74.3...release/v1.21-1.74.4
[release/v1.21-1.74.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.74.4...release/v1.21-1.74.5
[release/v1.21-1.75.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.74.5...release/v1.21-1.75.0
[release/v1.21-1.76.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.75.0...release/v1.21-1.76.0
[release/v1.21-1.77.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.76.0...release/v1.21-1.77.0
[release/v1.21-1.78.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.77.0...release/v1.21-1.78.0
[release/v1.21-1.78.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.78.0...release/v1.21-1.78.1
[release/v1.21-1.78.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.78.1...release/v1.21-1.78.2
[release/v1.21-1.78.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.78.2...release/v1.21-1.78.3
[release/v1.21-1.79.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.78.3...release/v1.21-1.79.0
[release/v1.21-1.80.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.79.0...release/v1.21-1.80.0
[release/v1.21-1.81.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.80.0...release/v1.21-1.81.0
[release/v1.21-1.82.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.81.0...release/v1.21-1.82.0
[release/v1.21-1.83.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.82.0...release/v1.21-1.83.0
[release/v1.21-1.84.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.83.0...release/v1.21-1.84.0
[release/v1.21-1.85.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.84.0...release/v1.21-1.85.0
[release/v1.21-1.86.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.85.0...release/v1.21-1.86.0
[release/v1.21-1.87.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.86.0...release/v1.21-1.87.0
[release/v1.21-1.88.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.87.0...release/v1.21-1.88.0
[release/v1.21-1.89.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.88.0...release/v1.21-1.89.0
[release/v1.21-1.90.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.89.0...release/v1.21-1.90.0
[release/v1.21-1.90.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.90.0...release/v1.21-1.90.1
[release/v1.21-1.90.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.90.1...release/v1.21-1.90.2
[release/v1.21-1.90.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.90.2...release/v1.21-1.90.3
[release/v1.21-1.90.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.90.3...release/v1.21-1.90.4
[release/v1.21-1.90.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.90.4...release/v1.21-1.90.5
[release/v1.21-1.91.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.90.5...release/v1.21-1.91.0
[release/v1.21-1.92.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.91.0...release/v1.21-1.92.0
[release/v1.21-1.92.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.92.0...release/v1.21-1.92.1
[release/v1.21-1.92.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.92.1...release/v1.21-1.92.2
[release/v1.21-1.93.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.92.2...release/v1.21-1.93.0
[release/v1.21-1.94.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.93.0...release/v1.21-1.94.0
[release/v1.21-1.95.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.94.0...release/v1.21-1.95.0
[release/v1.21-1.95.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.95.0...release/v1.21-1.95.1
[release/v1.21-1.95.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.95.1...release/v1.21-1.95.2
[release/v1.21-1.95.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.95.2...release/v1.21-1.95.3
[release/v1.21-1.96.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.95.3...release/v1.21-1.96.0
[release/v1.21-1.96.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.96.0...release/v1.21-1.96.1
[release/v1.21-1.97.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.96.1...release/v1.21-1.97.0
[release/v1.21-1.98.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21-1.97.0...release/v1.21-1.98.0
[release/v1.21.1-1.98.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-0.0.0...release/v1.21.1-1.98.1
[release/v1.21.1-1.99.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.98.1...release/v1.21.1-1.99.0
[release/v1.21.1-1.99.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.99.0...release/v1.21.1-1.99.1
[release/v1.21.1-1.100.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.100.0...release/v1.21.1-1.100.1
[release/v1.21.1-1.100.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.100.1...release/v1.21.1-1.100.2
[release/v1.21.1-1.100.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.100.2...release/v1.21.1-1.100.3
[release/v1.21.1-1.100.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.100.3...release/v1.21.1-1.100.4
[release/v1.21.1-1.100.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.100.4...release/v1.21.1-1.100.5
[release/v1.21.1-1.101.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.100.5...release/v1.21.1-1.101.0
[release/v1.21.1-1.102.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.101.0...release/v1.21.1-1.102.0
[release/v1.21.1-1.102.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.102.0...release/v1.21.1-1.102.1
[release/v1.21.1-1.103.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.102.1...release/v1.21.1-1.103.0
[release/v1.21.1-1.103.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.103.0...release/v1.21.1-1.103.1
[release/v1.21.1-1.103.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.103.1...release/v1.21.1-1.103.2
[release/v1.21.1-1.103.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.103.2...release/v1.21.1-1.103.3
[release/v1.21.1-1.103.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.103.3...release/v1.21.1-1.103.4
[release/v1.21.1-1.103.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.103.4...release/v1.21.1-1.103.5
[release/v1.21.1-1.103.6]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.103.5...release/v1.21.1-1.103.6
[release/v1.21.1-1.104.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.103.6...release/v1.21.1-1.104.0
[release/v1.21.1-1.105.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.104.0...release/v1.21.1-1.105.0
[release/v1.21.1-1.106.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.105.0...release/v1.21.1-1.106.0
[release/v1.21.1-1.106.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.106.0...release/v1.21.1-1.106.1
[release/v1.21.1-1.106.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.106.1...release/v1.21.1-1.106.2
[release/v1.21.1-1.107.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.107.0...release/v1.21.1-1.107.1
[release/v1.21.1-1.108.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.107.1...release/v1.21.1-1.108.0
[release/v1.21.1-1.108.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.108.0...release/v1.21.1-1.108.1
[release/v1.20.1-1.77.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.20.1-1.77.3...release/v1.20.1-1.77.4
[release/v1.21.1-1.108.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.108.1...release/v1.21.1-1.108.2
[release/v1.21.1-1.108.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.108.2...release/v1.21.1-1.108.3
[release/v1.21.1-1.108.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.108.3...release/v1.21.1-1.108.4
[release/v1.21.1-1.108.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.108.4...release/v1.21.1-1.108.5
[release/v1.21.1-1.109.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.108.5...release/v1.21.1-1.109.0
[release/v1.21.1-1.110.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.109.0...release/v1.21.1-1.110.0
[release/v1.21.1-1.110.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.110.0...release/v1.21.1-1.110.1
[release/v1.21.1-1.111.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.110.1...release/v1.21.1-1.111.0
[release/v1.21.1-1.111.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.111.0...release/v1.21.1-1.111.1
[release/v1.21.1-1.111.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.111.1...release/v1.21.1-1.111.2
[release/v1.21.1-1.112]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.111.2...release/v1.21.1-1.112
[release/v1.21.1-1.112.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.112...release/v1.21.1-1.112.1
[release/v1.21.1-1.112.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.112.1...release/v1.21.1-1.112.2
[release/v1.21.1-1.113.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.112.2...release/v1.21.1-1.113.0
[release/v1.21.1-1.114.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.113.0...release/v1.21.1-1.114.0
[release/v1.21.1-1.114.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.114.0...release/v1.21.1-1.114.1
[release/v1.21.1-1.108.4]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.108.3...release/v1.21.1-1.108.4
[release/v1.21.1-1.108.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.108.4...release/v1.21.1-1.108.5
[release/v1.21.1-1.109.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.108.5...release/v1.21.1-1.109.0
[release/v1.21.1-1.110.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.109.0...release/v1.21.1-1.110.0
[release/v1.21.1-1.110.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.110.0...release/v1.21.1-1.110.1
[release/v1.21.1-1.111.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.110.1...release/v1.21.1-1.111.0
[release/v1.21.1-1.111.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.111.0...release/v1.21.1-1.111.1
[release/v1.21.1-1.111.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.111.1...release/v1.21.1-1.111.2
[release/v1.21.1-1.112]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.111.2...release/v1.21.1-1.112
[release/v1.21.1-1.112.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.112...release/v1.21.1-1.112.1
[release/v1.21.1-1.112.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.112.1...release/v1.21.1-1.112.2
[release/v1.21.1-1.113.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.112.2...release/v1.21.1-1.113.0
[release/v1.21.1-1.114.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.113.0...release/v1.21.1-1.114.0
[release/v1.21.1-1.114.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.1-1.114.0...release/v1.21.1-1.114.1
[release/v1.21.4-1.115.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.4-0.0.0...release/v1.21.4-1.115.0
[release/v1.21.4-1.116.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.4-1.115.0...release/v1.21.4-1.116.0
[release/v1.21.5-1.117.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.5-0.0.0...release/v1.21.5-1.117.0
[release/v1.21.5-1.117.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.5-1.117.0...release/v1.21.5-1.117.1
[release/v1.21.5-1.117.2]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.5-1.117.1...release/v1.21.5-1.117.2
[release/v1.21.5-1.117.3]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.5-1.117.2...release/v1.21.5-1.117.3
[release/v1.21.5-1.117.5]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.5-1.117.3...release/v1.21.5-1.117.5
[release/v1.21.5-1.117.6]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.5-1.117.5...release/v1.21.5-1.117.6
[release/v1.21.8-1.116.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.8-0.0.0...release/v1.21.8-1.116.0
[release/v1.21.8-1.118.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.8-1.117.1...release/v1.21.8-1.118.0
[release/v1.21.10-1.118.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.10-0.0.0...release/v1.21.10-1.118.0
[release/v1.21.10-1.119.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.10-1.118.0...release/v1.21.10-1.119.0
[release/v1.21.10-1.119.1]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.10-1.119.0...release/v1.21.10-1.119.1
[release/v1.21.11-1.120.0]: https://github.com/klikli-dev/modonomicon/compare/release/v1.21.11-0.0.0...release/v1.21.11-1.120.0
[release/v26.1-1.121.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-0.0.0...release/v26.1-1.121.0
[release/v26.1-1.121.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.121.0...release/v26.1-1.121.1
[release/v26.1-1.121.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.121.1...release/v26.1-1.121.2
[release/v26.1-1.122.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.121.2...release/v26.1-1.122.0
[release/v26.1-1.122.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.122.0...release/v26.1-1.122.1
[release/v26.1-1.123.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.122.1...release/v26.1-1.123.0
[release/v26.1-1.124.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.123.0...release/v26.1-1.124.0
[release/v26.1-1.124.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.124.0...release/v26.1-1.124.1
[release/v26.1-1.124.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.124.1...release/v26.1-1.124.2
[release/v26.1-1.125.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.124.2...release/v26.1-1.125.0
[release/v26.1-1.126.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.125.0...release/v26.1-1.126.0
[release/v26.1-1.127.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.126.0...release/v26.1-1.127.0
[release/v26.1-1.128.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.127.0...release/v26.1-1.128.0
[release/v26.1-1.129.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.128.0...release/v26.1-1.129.0
[release/v26.1-1.130.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1-1.129.0...release/v26.1-1.130.0
[release/v26.2-1.133.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.2-0.0.0...release/v26.2-1.133.0
[release/v26.2-1.133.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.2-1.133.0...release/v26.2-1.133.1
[release/v26.1.1-1.131.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.1-0.0.0...release/v26.1.1-1.131.0
[release/v26.1.1-1.132.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.1-1.131.0...release/v26.1.1-1.132.0
[release/v26.1.1-1.132.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.1-1.132.0...release/v26.1.1-1.132.1
[release/v26.1.1-1.132.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.1-1.132.1...release/v26.1.1-1.132.2
[release/v26.1.1-1.132.3]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.1-1.132.2...release/v26.1.1-1.132.3
[release/v26.1.2-1.134.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.134.0...release/v26.1.2-1.134.1
[release/v26.1.2-1.134.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.134.1...release/v26.1.2-1.134.2
[release/v26.1.2-1.134.3]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.134.2...release/v26.1.2-1.134.3
[release/v26.1.2-1.135.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.134.3...release/v26.1.2-1.135.0
[release/v26.1.2-1.136.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.135.0...release/v26.1.2-1.136.0
[release/v26.1.2-1.137.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.136.0...release/v26.1.2-1.137.0
[release/v26.1.2-1.138.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.137.0...release/v26.1.2-1.138.0
[release/v26.1.2-1.138.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.138.0...release/v26.1.2-1.138.1
[release/v26.1.2-1.139.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.138.1...release/v26.1.2-1.139.0
[release/v26.1.2-1.139.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.139.0...release/v26.1.2-1.139.1
[release/v26.1.2-1.140.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.139.1...release/v26.1.2-1.140.0
[release/v26.1.2-1.140.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.140.0...release/v26.1.2-1.140.1
[release/v26.1.2-1.141.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.140.1...release/v26.1.2-1.141.0
[release/v26.1.2-1.142.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.141.0...release/v26.1.2-1.142.0
[release/v26.1.2-1.143.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.142.0...release/v26.1.2-1.143.0
[release/v26.1.2-1.144.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.143.0...release/v26.1.2-1.144.0
[release/v26.1.2-1.145.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.144.0...release/v26.1.2-1.145.0
[release/v26.1.2-1.145.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.145.0...release/v26.1.2-1.145.1
[release/v26.1.2-1.145.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.145.1...release/v26.1.2-1.145.2
[release/v26.1.2-1.145.3]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.145.2...release/v26.1.2-1.145.3
[release/v26.1.2-1.146.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.145.3...release/v26.1.2-1.146.0
[release/v26.1.2-1.147.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.146.0...release/v26.1.2-1.147.0
[release/v26.1.2-1.147.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.147.0...release/v26.1.2-1.147.1
[release/v26.1.2-1.148.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.147.1...release/v26.1.2-1.148.0
[release/v26.1.2-1.148.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.148.0...release/v26.1.2-1.148.1
[release/v26.1.2-2.0.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-1.148.1...release/v26.1.2-2.0.0
[release/v26.1.2-2.1.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-2.0.0...release/v26.1.2-2.1.0
[release/v26.1.2-2.1.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.1.2-2.1.0...release/v26.1.2-2.1.1
[release/v26.2-2.2.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.2-1.133.1...release/v26.2-2.2.0
[release/v26.2-2.3.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.2-2.2.0...release/v26.2-2.3.0
[release/v26.2-2.4.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.2-2.3.0...release/v26.2-2.4.0
[release/v26.2-2.4.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.2-2.4.0...release/v26.2-2.4.1
[release/v26.2-2.5.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.2-2.4.1...release/v26.2-2.5.0
[release/v26.3-2.5.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-0.0.0...release/v26.3-2.5.0
[release/v26.3-2.5.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.5.0...release/v26.3-2.5.1
[release/v26.3-2.5.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.5.1...release/v26.3-2.5.2
[release/v26.3-2.6.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.5.2...release/v26.3-2.6.0
[release/v26.3-2.7.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.6.0...release/v26.3-2.7.0
[release/v26.3-2.8.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.7.0...release/v26.3-2.8.0
[release/v26.3-2.9.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.9.0...release/v26.3-2.9.1
[release/v26.3-2.10.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.9.1...release/v26.3-2.10.0
[release/v26.3-2.11.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.10.0...release/v26.3-2.11.0
[release/v26.3-2.12.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.11.0...release/v26.3-2.12.0
[release/v26.3-2.13.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.12.0...release/v26.3-2.13.0
[release/v26.3-2.14.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.13.0...release/v26.3-2.14.0
[release/v26.3-2.14.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.14.0...release/v26.3-2.14.1
[release/v26.3-2.14.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.14.1...release/v26.3-2.14.2
[release/v26.3-2.15.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.14.2...release/v26.3-2.15.0
[release/v26.3-2.16.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.15.0...release/v26.3-2.16.0
[release/v26.3-2.17.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.16.0...release/v26.3-2.17.0
[release/v26.3-2.17.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.17.0...release/v26.3-2.17.1
[release/v26.3-2.17.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.17.1...release/v26.3-2.17.2
[release/v26.3-2.17.3]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.17.2...release/v26.3-2.17.3
[release/v26.3-2.19.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.17.3...release/v26.3-2.19.0
[release/v26.3-2.20.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.19.0...release/v26.3-2.20.0
[release/v26.3-2.20.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.20.0...release/v26.3-2.20.1
[release/v26.3-2.20.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.20.1...release/v26.3-2.20.2
[release/v26.3-2.21.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.20.2...release/v26.3-2.21.0
[release/v26.3-2.23.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.21.0...release/v26.3-2.23.0
[release/v26.3-2.23.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.23.0...release/v26.3-2.23.1
[release/v26.3-2.23.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.23.1...release/v26.3-2.23.2
[release/v26.3-2.24.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.23.2...release/v26.3-2.24.0
[release/v26.3-2.24.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.24.0...release/v26.3-2.24.1
[release/v26.3-2.25.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.24.1...release/v26.3-2.25.0
[release/v26.3-2.26.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.3-2.25.0...release/v26.3-2.26.0
[release/v26.4-2.26.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.4-0.0.0...release/v26.4-2.26.0
[release/v26.4-2.28.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.4-2.27.0...release/v26.4-2.28.0
[release/v26.4-2.28.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.4-2.28.0...release/v26.4-2.28.1
[release/v26.4-2.28.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.4-2.28.1...release/v26.4-2.28.2
[release/v26.4-2.28.3]: https://github.com/klikli-dev/modonomicon/compare/release/v26.4-2.28.2...release/v26.4-2.28.3
[release/v26.4-2.29.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.4-2.28.3...release/v26.4-2.29.0
[release/v26.4-2.30.0]: https://github.com/klikli-dev/modonomicon/compare/release/v26.4-2.29.0...release/v26.4-2.30.0
[release/v26.4-2.30.1]: https://github.com/klikli-dev/modonomicon/compare/release/v26.4-2.30.0...release/v26.4-2.30.1
[release/v26.4-2.30.2]: https://github.com/klikli-dev/modonomicon/compare/release/v26.4-2.30.1...release/v26.4-2.30.2
