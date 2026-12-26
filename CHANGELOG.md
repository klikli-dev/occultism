# Changelog
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [release/v26.4-1.272.3] - 2026-12-26
### :bug: Bug Fixes
- [`4ca5cb1`](https://github.com/klikli-dev/occultism/commit/4ca5cb18b209f86e485376c44107a5bf5cf5b42a) - update magic particles lib to 1.11.3 to fix black screen on startup *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.4-1.272.2] - 2026-12-25
### :bug: Bug Fixes
- [`9c4840c`](https://github.com/klikli-dev/occultism/commit/9c4840c6ac9643a01f9c5c5d86eb1f3e060974b8) - lumberjack sapling loss, tree soils, and single-trunk replanting *(PR [#1764](https://github.com/klikli-dev/occultism/pull/1764) by [@Baughn](https://github.com/Baughn))*

### :white_check_mark: Tests
- [`8687147`](https://github.com/klikli-dev/occultism/commit/86871473bb60cdb8f4e7d8d23800d51e3fedf5f3) - assert lumberjacks consume exactly one sapling per planted stump *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.4-1.272.1] - 2026-12-14
### :sparkles: New Features
- [`bedcaeb`](https://github.com/klikli-dev/occultism/commit/bedcaebb13f3e78c399e5cebc3d9940c8b7fe480) - update to Minecraft 26.4 *(PR [#1763](https://github.com/klikli-dev/occultism/pull/1763) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.272.1] - 2026-12-14
### :bug: Bug Fixes
- [`810a721`](https://github.com/klikli-dev/occultism/commit/810a72152d6aa5794a29bfc498f16dc00cdc4b57) - prevent crash in debug world when glyph color cycle overflows *(PR [#1759](https://github.com/klikli-dev/occultism/pull/1759) by [@klikli-dev](https://github.com/klikli-dev))*
- [`c314d82`](https://github.com/klikli-dev/occultism/commit/c314d82c5144fdc989688cc9e800aa3a6a9813ea) - unbreakable ritual no longer removes max damage component *(PR [#1760](https://github.com/klikli-dev/occultism/pull/1760) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.272.0] - 2026-12-07
### :sparkles: New Features
- [`25b19a2`](https://github.com/klikli-dev/occultism/commit/25b19a22b03fa366b04cc849806124a72072a9c5) - allow elytra to be repaired with the repair armor ritual *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.271.1] - 2026-12-06
### :bug: Bug Fixes
- [`73b440c`](https://github.com/klikli-dev/occultism/commit/73b440cc33a745f291c3c867c428edfa6988d665) - followup fix on default branch merge of blacksmith behaviour *(PR [#1758](https://github.com/klikli-dev/occultism/pull/1758) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.271.0] - 2026-12-06
### :sparkles: New Features
- [`da1735b`](https://github.com/klikli-dev/occultism/commit/da1735b47f37e62dbc01aefb8d61d80898daa767) - consistent random and blacksmith using stone conservatively *(PR [#1757](https://github.com/klikli-dev/occultism/pull/1757) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.270.5] - 2026-12-01
### :bug: Bug Fixes
- [`3059bdf`](https://github.com/klikli-dev/occultism/commit/3059bdf6e89c8fb0a471928d9a42e796a90b0567) - freeze during world generation preparation when JEI is not installed *(PR [#1755](https://github.com/klikli-dev/occultism/pull/1755) by [@Geometror](https://github.com/Geometror))*


## [release/v26.3-1.270.4] - 2026-11-29
### :bug: Bug Fixes
- [`09f7399`](https://github.com/klikli-dev/occultism/commit/09f73998f7605ab30abb181809c309280cbcb7a1) - populate copied inventory handler when syncing sacrificial bowls *(PR [#1754](https://github.com/klikli-dev/occultism/pull/1754) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.270.3] - 2026-11-23
### :bug: Bug Fixes
- [`552fa13`](https://github.com/klikli-dev/occultism/commit/552fa1313fb55c6906b568e02ea8dc6ec411efbf) - only sync network data in networked block entity update tag *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.270.2] - 2026-11-21
### :bug: Bug Fixes
- [`3f5ba5f`](https://github.com/klikli-dev/occultism/commit/3f5ba5f0a1714b31c33071e6495109337d400e4e) - apply default JEI spirit name to ritual inputs that inherit spirit names *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b25447b`](https://github.com/klikli-dev/occultism/commit/b25447b456dc0d5ec63a91d6951e9e867677b7d9) - **jei**: skip exploration map loot functions in battlefield display *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9de94ba`](https://github.com/klikli-dev/occultism/commit/9de94ba80d8abaf4f5ebbc13423d6b8721de364a) - **jei**: only rebuild battlefield recipe cache on datapack reload *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`647e8cc`](https://github.com/klikli-dev/occultism/commit/647e8ccf8616dfca8d3243d38ccaaf0cb8a6f4bf) - **jei**: adapt battlefield loot handling to 26.3 loot entry API *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`b3a29e4`](https://github.com/klikli-dev/occultism/commit/b3a29e495c90842d3633bad32306a96925f1884c) - **deps**: bump jei to 31.18.0.118 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.270.0] - 2026-11-19
### :sparkles: New Features
- [`21aea82`](https://github.com/klikli-dev/occultism/commit/21aea827c0f7d68b1bfbc10c997ba8541d20a3ee) - default spirit name for JEI ritual recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :white_check_mark: Tests
- [`b01b668`](https://github.com/klikli-dev/occultism/commit/b01b668320a38f8c33000fa3c2a1dbbf7dcd5e18) - convert unit tests to gametests *(PR [#1746](https://github.com/klikli-dev/occultism/pull/1746) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.269.0] - 2026-11-16
### :sparkles: New Features
- [`9c8a096`](https://github.com/klikli-dev/occultism/commit/9c8a096eb177c9903491519268d86de8b862b06d) - support dragging JEI ghost ingredients into filters *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.268.1] - 2026-11-16
### :bug: Bug Fixes
- [`b8059a0`](https://github.com/klikli-dev/occultism/commit/b8059a03561ec223781faedbe931e638761efebd) - use OIT-capable render type for geckolib glow layer *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0a37e9e`](https://github.com/klikli-dev/occultism/commit/0a37e9eb2d482fd7610bcfeb287a7b5eb9f91f00) - add OIT pipelines to overlay frame render type *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.268.0] - 2026-11-16
### :sparkles: New Features
- [`af62a7a`](https://github.com/klikli-dev/occultism/commit/af62a7a71a5712b535c12ddd37826936af999576) - Update Ukrainian localization *(PR [#1744](https://github.com/klikli-dev/occultism/pull/1744) by [@klikli-dev](https://github.com/klikli-dev))*

### :zap: Performance Improvements
- [`ad1fa2e`](https://github.com/klikli-dev/occultism/commit/ad1fa2ee91148ff6a8b17e64df08d0687f3fb894) - reuse cave water checks across neighbouring chunks *(PR [#1743](https://github.com/klikli-dev/occultism/pull/1743) by [@voidsipp](https://github.com/voidsipp))*


## [release/v26.3-1.267.1] - 2026-11-12
### :bug: Bug Fixes
- [`6a6e01e`](https://github.com/klikli-dev/occultism/commit/6a6e01e3bb1c1f626ca0cc850911b9257a9c14a4) - update magic particles lib to 1.9.1 to fix crash with Fabulous graphics *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.267.0] - 2026-11-11
### :sparkles: New Features
- [`3356ddd`](https://github.com/klikli-dev/occultism/commit/3356ddd033a04b4ffc0076d28aaa3924c960bdd2) - PT_BR Localizations *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`4ccd18f`](https://github.com/klikli-dev/occultism/commit/4ccd18fa3e20554ae733c597c45c849df29d0b12) - allow silver grate to be waterlogged *(PR [#1738](https://github.com/klikli-dev/occultism/pull/1738) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`1e445d2`](https://github.com/klikli-dev/occultism/commit/1e445d2c719a0048522cef62d2b7f774208b99b5) - update readme *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.266.1] - 2026-11-05
### :bug: Bug Fixes
- [`308e8cc`](https://github.com/klikli-dev/occultism/commit/308e8cca822776ca845f3c6c35d83883f2caf767) - remove tool parameter not allowed in entity loot param set in dimensional battlefield *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.266.0] - 2026-11-04
### :sparkles: New Features
- [`80091ea`](https://github.com/klikli-dev/occultism/commit/80091ea8b2105ea7bc56cbd02ce3f789206c17c6) - add server config toggles for each worldgen feature *(PR [#1723](https://github.com/klikli-dev/occultism/pull/1723) by [@JoelCranston](https://github.com/JoelCranston))*


## [release/v26.3-1.265.0] - 2026-11-03
### :sparkles: New Features
- [`92a9b74`](https://github.com/klikli-dev/occultism/commit/92a9b746c5a9361de3972cb39d7f6280cecbc2ae) - Use the stack's hover name as the satchel menu title *(PR [#1734](https://github.com/klikli-dev/occultism/pull/1734) by [@GnomoMuitoLoco](https://github.com/GnomoMuitoLoco))*
  - :arrow_lower_right: *addresses issue [#1733](https://github.com/klikli-dev/occultism/issues/1733) opened by [@GnomoMuitoLoco](https://github.com/GnomoMuitoLoco)*

### :bug: Bug Fixes
- [`b829670`](https://github.com/klikli-dev/occultism/commit/b829670d7b6b183b8ebd70a8bc86442f0fe52616) - update comparator output when miner durability changes *(PR [#1735](https://github.com/klikli-dev/occultism/pull/1735) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.264.1] - 2026-11-02
### :bug: Bug Fixes
- [`ddb0444`](https://github.com/klikli-dev/occultism/commit/ddb04440b3d7ba05eeaf6e854ee3a683843e681a) - use slot-addressed storage extraction and canonicalize ItemResource keys *(PR [#1632](https://github.com/klikli-dev/occultism/pull/1632) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.264.0] - 2026-11-02
### :boom: BREAKING CHANGES
- due to [`8cb940d`](https://github.com/klikli-dev/occultism/commit/8cb940d21e4d4180c7d44952d6fb8c35893a3de4) - rename polished otherstone/otherrock ids to smooth *(commit by [@klikli-dev](https://github.com/klikli-dev))*:

  rename polished otherstone/otherrock ids to smooth


### :recycle: Refactors
- [`8743c27`](https://github.com/klikli-dev/occultism/commit/8743c278f962c1706a393e5a121e0132e661a699) - rename English Polished Otherstone/Otherrock to Smooth *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8cb940d`](https://github.com/klikli-dev/occultism/commit/8cb940d21e4d4180c7d44952d6fb8c35893a3de4) - rename polished otherstone/otherrock ids to smooth *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.263.2] - 2026-11-02
### :bug: Bug Fixes
- [`ebe88b2`](https://github.com/klikli-dev/occultism/commit/ebe88b2f01c630c4463fa602386283a57365161d) - prevent underground groves from generating below water *(PR [#1022](https://github.com/klikli-dev/occultism/pull/1022) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.263.1] - 2026-11-02
### :bug: Bug Fixes
- [`c73ff1e`](https://github.com/klikli-dev/occultism/commit/c73ff1e7c7ccbfe55481a0c1c4c42a6f2f2457c0) - marid uv *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.263.0] - 2026-11-02
### :sparkles: New Features
- [`96afe21`](https://github.com/klikli-dev/occultism/commit/96afe21a808b4a8c0bbc62c85794691fd66f0992) - allow ritual satchels to hold and place sacrificial bowls *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e32124a`](https://github.com/klikli-dev/occultism/commit/e32124a01008015ef4073e0266c4808ff9717fda) - ritual satchel places rainbow and void chalk in preview colors *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`250c092`](https://github.com/klikli-dev/occultism/commit/250c09272bd90539e49ea5a98d3398442e062169) - stop third eye otherworld blocks flipping state every tick *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`95a669d`](https://github.com/klikli-dev/occultism/commit/95a669d7395afa450d098bc60764a3462008cbf9) - prevent claiming familiars of offline owners *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`51450a8`](https://github.com/klikli-dev/occultism/commit/51450a8de366f1e773e545c237706402eda1636f) - cap lumberjack tree felling and clear break progress *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`31b3925`](https://github.com/klikli-dev/occultism/commit/31b392537287bdbd421ff8b951f9064f626a8a64) - insert flame of automation into only one ritual catcher *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`853a532`](https://github.com/klikli-dev/occultism/commit/853a5323720071bdf58a4c860b06e4cb428b75f9) - validate storage menus before handling storage packets *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5c04d1c`](https://github.com/klikli-dev/occultism/commit/5c04d1c999d56295dabdd8ad1518437d6772d016) - prevent dimensional mineshaft/battlefield item duplication *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d76f726`](https://github.com/klikli-dev/occultism/commit/d76f726b841159bbbe0a9f5439f4bf5da045e86b) - sync battlefield JEI recipes to remote clients *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`87c1fce`](https://github.com/klikli-dev/occultism/commit/87c1fcec646c3036609a8a2401ccf805300cac85) - correct dimensional battlefield fuel cost and JEI fuel amounts *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f2e46ea`](https://github.com/klikli-dev/occultism/commit/f2e46ea3fe26d71452bc02b589263c18ab0d3758) - place satchel-selected chalk color for rainbow and void glyphs *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`209f0b5`](https://github.com/klikli-dev/occultism/commit/209f0b550e20712a74808bbb7543607164218057) - include starting stump when collecting lumberjack replant positions *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c650c4b`](https://github.com/klikli-dev/occultism/commit/c650c4b32529cfab0d4123d3278e11b0da80534c) - bound battlefield recipe sync count when decoding *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`afd7efa`](https://github.com/klikli-dev/occultism/commit/afd7efa6e4d1c2e1fe0e5f7ca8ae8b27217bf33e) - ignore datagen cache and mark generated files as auto-generated *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a339a9f`](https://github.com/klikli-dev/occultism/commit/a339a9f1851036f900e3b8afc802cd74c811061d) - **ci**: update GitHub Actions to latest versions *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a15f91b`](https://github.com/klikli-dev/occultism/commit/a15f91b1654b7f615fa7854bfb01ead51228ef6d) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.262.0] - 2026-10-29
### :sparkles: New Features
- [`efa11e8`](https://github.com/klikli-dev/occultism/commit/efa11e86f3ac41536f2b7623d5edf1c223183dfd) - modonomicon load conditions *(PR [#1722](https://github.com/klikli-dev/occultism/pull/1722) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.261.1] - 2026-10-28
### :bug: Bug Fixes
- [`df0f7f7`](https://github.com/klikli-dev/occultism/commit/df0f7f79e373fa93359bb5d9bf732db22d6e5536) - prevent tablet duplication when the tablet stack is moved *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a756b15`](https://github.com/klikli-dev/occultism/commit/a756b15c15cda0d30c21c867ffe61d5f557ff612) - keep storage remotes and satchels usable without curios *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d830f78`](https://github.com/klikli-dev/occultism/commit/d830f78fb1591a9cf3ab23045b825a94de00e555) - show caught items on ritual catchers again *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.261.0] - 2026-10-28
### :sparkles: New Features
- [`b9732d9`](https://github.com/klikli-dev/occultism/commit/b9732d93c08e118635fb99625e971e6557499b4e) - 26.3 omnibus fixes and improvements *(PR [#1721](https://github.com/klikli-dev/occultism/pull/1721) by [@klikli-dev](https://github.com/klikli-dev))*
- [`36fdfe6`](https://github.com/klikli-dev/occultism/commit/36fdfe6122d8fb26354544ff61fd91d4c2aef7c4) - I'M ALWAYS COME BACK \\ Russian translation *(PR [#1714](https://github.com/klikli-dev/occultism/pull/1714) by [@AlgorithmLX](https://github.com/AlgorithmLX))*


## [release/v26.3-1.260.2] - 2026-10-28
### :bug: Bug Fixes
- [`110873e`](https://github.com/klikli-dev/occultism/commit/110873e49a87551b68a732d80a93a28be8d36bdc) - improve teleport tablet compass selection *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.260.1] - 2026-10-27
### :bug: Bug Fixes
- [`5e236bc`](https://github.com/klikli-dev/occultism/commit/5e236bcd04237701f9660c110f8d58c136e70984) - entity wormhole pulling / teleporting spectators *(PR [#1719](https://github.com/klikli-dev/occultism/pull/1719) by [@klikli-dev](https://github.com/klikli-dev))*
- [`6790ffb`](https://github.com/klikli-dev/occultism/commit/6790ffb4befdbdf203f4937175760691ba030e9d) - janitor picks up everything when filter is empty *(PR [#1720](https://github.com/klikli-dev/occultism/pull/1720) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.260.0] - 2026-10-27
### :sparkles: New Features
- [`75058ba`](https://github.com/klikli-dev/occultism/commit/75058ba4bc0f467903352c1632a8e31076fce7c2) - Updated PT_BR localization *(commit by [@PrincessStellar](https://github.com/PrincessStellar))*

### :bug: Bug Fixes
- [`a419dc0`](https://github.com/klikli-dev/occultism/commit/a419dc0436f6d41d6ac047e377f480fd65f473e7) - satchel dupe when the satchel stack is moved while its menu is open *(PR [#1718](https://github.com/klikli-dev/occultism/pull/1718) by [@GnomoMuitoLoco](https://github.com/GnomoMuitoLoco))*
  - :arrow_lower_right: *fixes issue [#1717](https://github.com/klikli-dev/occultism/issues/1717) opened by [@GnomoMuitoLoco](https://github.com/GnomoMuitoLoco)*


## [release/v26.3-1.259.1] - 2026-10-11
### :bug: Bug Fixes
- [`73c8225`](https://github.com/klikli-dev/occultism/commit/73c8225556b85a12b3ddb116dfb066770672e2ce) - invalid default value for keys *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.259.0] - 2026-10-11
### :sparkles: New Features
- [`6758444`](https://github.com/klikli-dev/occultism/commit/6758444aa1146844438afa865b382415f2a3e664) - update to stable neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.258.1] - 2026-10-11
### :bug: Bug Fixes
- [`c38e822`](https://github.com/klikli-dev/occultism/commit/c38e822d9ca3978782ae5bd50985a1a7fcfe7df4) - enchanted golden dragon's dream fruit book entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`944310c`](https://github.com/klikli-dev/occultism/commit/944310c23ca15d61d59aefb205f449a4e30faf51) - missing tags on 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`81e5477`](https://github.com/klikli-dev/occultism/commit/81e5477a6b38c49451ca553f8413ea93a51c1c1f) - update deprecated APIs *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.258.0] - 2026-10-06
### :sparkles: New Features
- [`30a4da2`](https://github.com/klikli-dev/occultism/commit/30a4da2f314ce713e6cd5d76b54a27b999b729bb) - add Hephaestus Forge compat for occultism *(PR [#1707](https://github.com/klikli-dev/occultism/pull/1707) by [@titammodswa](https://github.com/titammodswa))*
- [`0ce87f5`](https://github.com/klikli-dev/occultism/commit/0ce87f5cc2af046edae3ec80f2c7262f13d81520) - update to NeoForge 26.3.0.51-beta, re-enable curios integration and migrate config type to SYNCED *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`316e43b`](https://github.com/klikli-dev/occultism/commit/316e43be9812a3a7a5516d11dec18012b17c3aff) - temporarily disable curios integration until a neo-compatible build is available *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.257.1] - 2026-10-01
### :bug: Bug Fixes
- [`b575956`](https://github.com/klikli-dev/occultism/commit/b575956e6039d2d8d104c0b1276d141c5a690e9f) - typo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.257.0] - 2026-09-28
### :bug: Bug Fixes
- [`5e666a7`](https://github.com/klikli-dev/occultism/commit/5e666a7e33d2449de0a65db4c592c3261bc6b83f) - give the Otherplanks wall signs their own loot table and name ([#1704](https://github.com/klikli-dev/occultism/pull/1704)) *(PR [#1705](https://github.com/klikli-dev/occultism/pull/1705) by [@Klaas058](https://github.com/Klaas058))*
  - :arrow_lower_right: *fixes issue [#1704](https://github.com/klikli-dev/occultism/issues/1704) opened by [@Klaas058](https://github.com/Klaas058)*
- [`ff6d9ae`](https://github.com/klikli-dev/occultism/commit/ff6d9aeaca6bce74d6d5b3af3df63a87f739fbe2) - preserve mob armor and hand items when capturing entities *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.3-1.256.0] - 2026-09-21
### :sparkles: New Features
- [`2d5f5f7`](https://github.com/klikli-dev/occultism/commit/2d5f5f768360f7e6047befb27bc9cf683f324307) - add curios integration with impl/dummy split *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`fbd0cdc`](https://github.com/klikli-dev/occultism/commit/fbd0cdcb665c357f719d775a600b966b5eea3bfe) - adapt input and render pipeline APIs for 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`45669e7`](https://github.com/klikli-dev/occultism/commit/45669e70392eb6b3226682b51a01d6d5d43cdf14) - adapt entity swing API for 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`aa47b39`](https://github.com/klikli-dev/occultism/commit/aa47b39b6c1448b3c7a10a78302e4b9402c45056) - adapt tool items, advancements triggers, and invulnerability checks for 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2c44057`](https://github.com/klikli-dev/occultism/commit/2c44057a4277e59bcac9f02d66eae43e1c628765) - adapt playerDestroy signatures for 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7045518`](https://github.com/klikli-dev/occultism/commit/70455185743cca2ad7d9c055794c44c70a2d2b14) - adapt blocks for removed codec, stripping, and leaves APIs *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`285e642`](https://github.com/klikli-dev/occultism/commit/285e64210547f68fa84f6014812672b8be1eb06d) - continue 26.3 entity and block API port *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8f7c50f`](https://github.com/klikli-dev/occultism/commit/8f7c50fb857bc0e5f7234dde54d03cb251a0717f) - port loot datagen and loot modifiers to 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f8cbaa1`](https://github.com/klikli-dev/occultism/commit/f8cbaa1a7c83023ac04bfeb117f6460d4bfc46d9) - port worldgen features to 26.3 feature interface *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`450f06d`](https://github.com/klikli-dev/occultism/commit/450f06dbe924439dc99e39989601171511c4fcd3) - port items, blocks, events, JEI and advancements to 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`86e83e5`](https://github.com/klikli-dev/occultism/commit/86e83e5c2d626fec1574818cada9d351b4f92531) - port recipe datagen to 26.3 bootstrap contexts *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`07eebc5`](https://github.com/klikli-dev/occultism/commit/07eebc53a025cf2a6a80690cd432f295f642075b) - stop dereferencing loot predicate holders during block datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1cdd22c`](https://github.com/klikli-dev/occultism/commit/1cdd22c7fe7e8028e634a71734667f1d06513efe) - repair 26.3 datagen registry wiring and lookups *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`880ea3d`](https://github.com/klikli-dev/occultism/commit/880ea3d60ac2585e4a74bf34357c1f9b441acba9) - port feature type registration, trim palettes and curios metadata to 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5f4a6c7`](https://github.com/klikli-dev/occultism/commit/5f4a6c7784924a5a6b7f054e4841d632eb7141f1) - restore tag providers dropped in port and static repair recipe override *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ce67b64`](https://github.com/klikli-dev/occultism/commit/ce67b64fcde69c6871d8eeacf277590758f410f4) - lenient recipe display tags and 26.3 trim palette layout *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c819740`](https://github.com/klikli-dev/occultism/commit/c819740fd6dab8d76345034acc2ff8c6c41f96cd) - decouple familiar items from hard curios references for curios-less runtime *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6794782`](https://github.com/klikli-dev/occultism/commit/6794782c3ce405eda337765421de3841c583be24) - skip JEI ritual drop slots leniently when tags are missing *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3fe2c57`](https://github.com/klikli-dev/occultism/commit/3fe2c57a6815c7a2d7e59aa2c50d14da462709b1) - restore axe stripping via data map, grove sub-features and config parity *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3fa551c`](https://github.com/klikli-dev/occultism/commit/3fa551c5d568d06b0fefc13607eb566deb0f7b1d) - migrate furnace fuels and compostables from data maps to 26.3 components *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`631457c`](https://github.com/klikli-dev/occultism/commit/631457c6a4a76523998ad419b7e550bd4ab7a143) - use published theurgy 1.118.0 instead of unpublished local 1.118.1 *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :recycle: Refactors
- [`387cbc5`](https://github.com/klikli-dev/occultism/commit/387cbc54abf2cf99e2ce39ad9635c3abce863b17) - route all curios access through curios integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`fce5b84`](https://github.com/klikli-dev/occultism/commit/fce5b844b1e88bfa053caf342fdf3908478b0f33) - update dependencies to 26.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5fe12a3`](https://github.com/klikli-dev/occultism/commit/5fe12a389815488364f2532a4a2c088f824da229) - exclude curios impl from source set until 26.3 build ships *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6f6ecfb`](https://github.com/klikli-dev/occultism/commit/6f6ecfb5f5ae9b661752450b44d65902981caaa4) - refresh generated data for 26.3 formats and loot predicates *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5a79c03`](https://github.com/klikli-dev/occultism/commit/5a79c03de2d7a19e242e22deff690850c6021fab) - regenerate restored friends, deny list and common tags *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d41ae3f`](https://github.com/klikli-dev/occultism/commit/d41ae3f0415e1fbbdabd7a81c0e99a45119c8e34) - refresh grove flower chance after config fix *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-1.255.0] - 2026-09-15
### :sparkles: New Features
- [`f5ccf51`](https://github.com/klikli-dev/occultism/commit/f5ccf513d8252bd0bbf70575181db21d87375c98) - port Familiar Improvements and Balance ([#1700](https://github.com/klikli-dev/occultism/pull/1700)) to 26.2 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-1.254.0] - 2026-09-12
### :zap: Performance Improvements
- [`98fef5b`](https://github.com/klikli-dev/occultism/commit/98fef5b3971f24fd3ec79b5450fd72929127b113) - use an undo journal instead of full snapshots in MapItemResourceHandler *(PR [#1699](https://github.com/klikli-dev/occultism/pull/1699) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#1698](https://github.com/klikli-dev/occultism/issues/1698) opened by [@indygwyn](https://github.com/indygwyn)*


## [release/v26.2-1.253.1] - 2026-09-10
### :bug: Bug Fixes
- [`f7c0a56`](https://github.com/klikli-dev/occultism/commit/f7c0a56d2d07e3660e898bf600f473e04809bc82) - Three fixes *(PR [#1697](https://github.com/klikli-dev/occultism/pull/1697) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v26.2-1.253.0] - 2026-09-10
### :sparkles: New Features
- [`f337a26`](https://github.com/klikli-dev/occultism/commit/f337a2607a1d842982d809233402cfe439a0566c) - Update Ukrainian (uk_ua.json) *(PR [#1696](https://github.com/klikli-dev/occultism/pull/1696) by [@Tenwoc](https://github.com/Tenwoc))*


## [release/v26.2-1.252.0] - 2026-09-03
### :sparkles: New Features
- [`11d1c25`](https://github.com/klikli-dev/occultism/commit/11d1c2505a51e72c0179d0df974325ac8ada559e) - Infused Tools & Iesnium Familiars (Forward-Port [#1690](https://github.com/klikli-dev/occultism/pull/1690)) *(PR [#1694](https://github.com/klikli-dev/occultism/pull/1694) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-1.251.1] - 2026-08-21
### :bug: Bug Fixes
- [`733a292`](https://github.com/klikli-dev/occultism/commit/733a2925b2684abd998184caa27ccb71a468052d) - [#1677](https://github.com/klikli-dev/occultism/pull/1677) *(commit by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v26.2-1.251.0] - 2026-08-10
### :sparkles: New Features
- [`4712b95`](https://github.com/klikli-dev/occultism/commit/4712b9552a5d30ab566286c50aca0205fbafe6af) - Update zh_cn.json *(PR [#1683](https://github.com/klikli-dev/occultism/pull/1683) by [@ZHAY10086](https://github.com/ZHAY10086))*

### :bug: Bug Fixes
- [`0b53796`](https://github.com/klikli-dev/occultism/commit/0b53796d8015c49c7957291956f29ecf7ab19d36) - prevent flickering golden sacrificial bowl sacrifice preview *(PR [#1685](https://github.com/klikli-dev/occultism/pull/1685) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-1.250.0] - 2026-08-10
### :bug: Bug Fixes
- [`d893305`](https://github.com/klikli-dev/occultism/commit/d893305ad9bdb6f196d03fea1fa26c844bd1a4f3) - assign entity ids to golden sacrificial bowl sacrifice previews *(PR [#1684](https://github.com/klikli-dev/occultism/pull/1684) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-1.249.0] - 2026-08-08
### :wrench: Chores
- [`ac7b79e`](https://github.com/klikli-dev/occultism/commit/ac7b79eb04967804e613cb4c05148944cdef9633) - update code defined gui and magic particles lib versions *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-1.248.0] - 2026-08-08
### :wrench: Chores
- [`1513227`](https://github.com/klikli-dev/occultism/commit/1513227ff5c2928c13d69185e9b823aa73ef5e20) - update to latest neo mod info system *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.2-1.247.1] - 2026-08-02
### :sparkles: New Features
- [`6e289d4`](https://github.com/klikli-dev/occultism/commit/6e289d4fee04798a65ffb7330f26c552996fdf57) - update to 26.2 *(PR [#1676](https://github.com/klikli-dev/occultism/pull/1676) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.247.1] - 2026-07-31
### :bug: Bug Fixes
- [`f868a1d`](https://github.com/klikli-dev/occultism/commit/f868a1d3c924aa2e34146b120694132997b29e70) - prevent ClientLevel memory leak on dimension change/disconnect *(PR [#1674](https://github.com/klikli-dev/occultism/pull/1674) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1670](https://github.com/klikli-dev/occultism/issues/1670) opened by [@PressXFor](https://github.com/PressXFor)*


## [release/v26.1.2-1.247.0] - 2026-07-21
### :sparkles: New Features
- [`3b0d57f`](https://github.com/klikli-dev/occultism/commit/3b0d57f8a20466ccc0cffcbd61471c2c711ad68f) - Create Ukrainian (uk_ua) localization for 26.1 (1.245.0) *(PR [#1671](https://github.com/klikli-dev/occultism/pull/1671) by [@Tenwoc](https://github.com/Tenwoc))*


## [release/v26.1.2-1.246.1] - 2026-07-19
### :wrench: Chores
- [`e8a703a`](https://github.com/klikli-dev/occultism/commit/e8a703a87c470240215dcdf608b30c657555887c) - update to latest cdg *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.245.0] - 2026-07-06
### :sparkles: New Features
- [`745f2e4`](https://github.com/klikli-dev/occultism/commit/745f2e4ab3125ab39c0998783d628b2515182cf2) - Otherplanks Boats and Shelf *(PR [#1668](https://github.com/klikli-dev/occultism/pull/1668) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v26.1.2-1.244.1] - 2026-06-24
### :bug: Bug Fixes
- [`f623f12`](https://github.com/klikli-dev/occultism/commit/f623f126873987b22e416374ec2133987434c24a) - prevent crash when inserting air into sacrificial bowl *(PR [#1663](https://github.com/klikli-dev/occultism/pull/1663) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.244.0] - 2026-06-21
### :sparkles: New Features
- [`0812fae`](https://github.com/klikli-dev/occultism/commit/0812fae0bbf19cce95e04fd43848fa64a3df2fc4) - update to modonomicon 2.0.0 and update conditions to research conditions *(PR [#1657](https://github.com/klikli-dev/occultism/pull/1657) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.243.0] - 2026-06-20
### :sparkles: New Features
- [`24f642d`](https://github.com/klikli-dev/occultism/commit/24f642db618784c03bf3e8221e6a15b0c4d9bf46) - add lectern tag *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.242.0] - 2026-06-19
### :sparkles: New Features
- [`108eb3a`](https://github.com/klikli-dev/occultism/commit/108eb3a35e2243fa42477f1c392bb9e2116c939b) - Dimensional Battlefield uses in JEI *(PR [#1648](https://github.com/klikli-dev/occultism/pull/1648) by [@Eqis-Edu](https://github.com/Eqis-Edu))*

### :bug: Bug Fixes
- [`9d941ff`](https://github.com/klikli-dev/occultism/commit/9d941fff9d58c6836edea07a7945d2722723c0ca) - empty filter behaviour for transporter foliot *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.241.0] - 2026-06-15
### :sparkles: New Features
- [`251ba4f`](https://github.com/klikli-dev/occultism/commit/251ba4f278f25921d7122b10f96c65a53a5d8646) - Update ja_jp.json *(PR [#1643](https://github.com/klikli-dev/occultism/pull/1643) by [@Abbage230](https://github.com/Abbage230))*

### :bug: Bug Fixes
- [`6d0494e`](https://github.com/klikli-dev/occultism/commit/6d0494e34878b3f8d1fd8adac7559a15baf3fa61) - fixes variable overshadowing in the iesnium anvil menu causing issues with the AnvilUpdateEvent *(PR [#1645](https://github.com/klikli-dev/occultism/pull/1645) by [@Satherov](https://github.com/Satherov))*


## [release/v26.1.2-1.240.1] - 2026-06-12
### :bug: Bug Fixes
- [`28b8444`](https://github.com/klikli-dev/occultism/commit/28b844422252e0a455af1ae72c230da235a951c1) - ritual data saving/loading *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.240.0] - 2026-06-12
### :sparkles: New Features
- [`156377f`](https://github.com/klikli-dev/occultism/commit/156377f8fcbcb76e68090bcfc0a76651c24a40a9) - Silver update + Unbreakable ritual recipe *(PR [#1641](https://github.com/klikli-dev/occultism/pull/1641) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *addresses issue [#1640](https://github.com/klikli-dev/occultism/issues/1640) opened by [@spamtek](https://github.com/spamtek)*


## [release/v26.1.2-1.239.1] - 2026-06-11
### :bug: Bug Fixes
- [`74397e2`](https://github.com/klikli-dev/occultism/commit/74397e2cb813cb48287d0bfb902aa96d264abbdf) - NPE on ritual condition check *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.239.0] - 2026-06-09
### :sparkles: New Features
- [`0d9366d`](https://github.com/klikli-dev/occultism/commit/0d9366d26328897beb51d521f4ec3023998b3353) - Update ja_jp.json for 26.1 *(PR [#1638](https://github.com/klikli-dev/occultism/pull/1638) by [@Abbage230](https://github.com/Abbage230))*


## [release/v26.1.2-1.238.0] - 2026-06-09
### :sparkles: New Features
- [`8c5c990`](https://github.com/klikli-dev/occultism/commit/8c5c99027fdd5329e5a8f77c19205e784acc159b) - allow chalk item pick block on items with damage *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`d9af1b1`](https://github.com/klikli-dev/occultism/commit/d9af1b1a99109b754851acab3473e9f979cdfcf5) - invalid page id *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.237.1] - 2026-06-09
### :bug: Bug Fixes
- [`5d26dcd`](https://github.com/klikli-dev/occultism/commit/5d26dcd3fa4157c4440ab677689abcb841b98ca1) - vertically center all gui header text *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.237.0] - 2026-06-02
### :sparkles: New Features
- [`06d125b`](https://github.com/klikli-dev/occultism/commit/06d125b2aede8c3ca8b620c8b69cf71189fb9f2d) - forward port the fix to [#1630](https://github.com/klikli-dev/occultism/pull/1630) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.235.0] - 2026-05-28
### :sparkles: New Features
- [`19f807b`](https://github.com/klikli-dev/occultism/commit/19f807b67d5d00b91697081cc74bd7ae076d495f) - update to latest theurgy *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`94f88c7`](https://github.com/klikli-dev/occultism/commit/94f88c7e12a909dc42223925ced035d76af29426) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.234.0] - 2026-05-27
### :sparkles: New Features
- [`24038a6`](https://github.com/klikli-dev/occultism/commit/24038a6b8884707dd824f9031179af759d8d76e9) - add missing book entries *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ed0e0b2`](https://github.com/klikli-dev/occultism/commit/ed0e0b261b74c385ca1c28385798b19f64006db0) - restore theurgy references in book *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`73ad686`](https://github.com/klikli-dev/occultism/commit/73ad6866ac44ac43506867a710079f3a79336ae4) - correct book link anchors for weather_magic entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`4390d09`](https://github.com/klikli-dev/occultism/commit/4390d095f52a72d762a2e98a4862f9518060cbfa) - bump modo version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`fb6c080`](https://github.com/klikli-dev/occultism/commit/fb6c0807e695eb406210cf5b955744d02a76bd8c) - bump versions *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.233.0] - 2026-05-26
### :sparkles: New Features
- [`e49dce2`](https://github.com/klikli-dev/occultism/commit/e49dce211c9ed7046931b70bc8d8941ceb9db261) - migrate to modonomicon layouts api *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.232.0] - 2026-05-26
### :sparkles: New Features
- [`a95e1bc`](https://github.com/klikli-dev/occultism/commit/a95e1bc21567861e2dfb26f9447d74aca87a332e) - update datagen to modern modonomicon api *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.231.0] - 2026-05-25
### :sparkles: New Features
- [`a32e7e0`](https://github.com/klikli-dev/occultism/commit/a32e7e0c693e1e21cdcb5243ed162974a34b449c) - use proper entry provider model for all modonomicon datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.230.1] - 2026-05-25
### :bug: Bug Fixes
- [`06e269b`](https://github.com/klikli-dev/occultism/commit/06e269ba72582389d490e31c3653989c5389347d) - book links *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.230.0] - 2026-05-24
### :sparkles: New Features
- [`8597e8e`](https://github.com/klikli-dev/occultism/commit/8597e8e3e94ad7c414c5d0cacd14ead5c1e336e6) - update to modo codecs *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`1978056`](https://github.com/klikli-dev/occultism/commit/19780561df93f8b1d5537f5e9a0303a71288a520) - runData *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e165613`](https://github.com/klikli-dev/occultism/commit/e16561300902a281c710639be1e5f0cefef10c79) - update to latest modo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.229.3] - 2026-05-21
### :bug: Bug Fixes
- [`e54b21a`](https://github.com/klikli-dev/occultism/commit/e54b21ac4f8febfee4f2d7783b76f4c7652cf99d) - infinite loop miner with one durability *(PR [#1616](https://github.com/klikli-dev/occultism/pull/1616) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v26.1.2-1.229.2] - 2026-05-20
### :bug: Bug Fixes
- [`72b91d5`](https://github.com/klikli-dev/occultism/commit/72b91d5e54a882cef93f994860f99be6323441b5) - access ritual dummy directly in golden bowl HUD *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.229.1] - 2026-05-20
### :bug: Bug Fixes
- [`dbaaab3`](https://github.com/klikli-dev/occultism/commit/dbaaab309fd4fc12f7f466b4092926aa7eb50cea) - 1613, entity item stack render, yellow glyph id *(PR [#1614](https://github.com/klikli-dev/occultism/pull/1614) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *fixes issue [#1613](https://github.com/klikli-dev/occultism/issues/1613) opened by [@FutureLin-JM](https://github.com/FutureLin-JM)*


## [release/v26.1.2-1.229.0] - 2026-05-19
### :wrench: Chores
- [`b6b5666`](https://github.com/klikli-dev/occultism/commit/b6b5666f431e86e7369b492adce9028697b4f7ec) - bump MPL to latest *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.228.0] - 2026-05-18
### :sparkles: New Features
- [`4d6c75b`](https://github.com/klikli-dev/occultism/commit/4d6c75b2888b6a537088776dbf84f8ef1c007846) - Omnibus may-26 *(PR [#1610](https://github.com/klikli-dev/occultism/pull/1610) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
- [`c4905f4`](https://github.com/klikli-dev/occultism/commit/c4905f48d82bedc268a19ccd5bc37e68d0ecacd4) - make divination rod show a particle trail instead of highlighting the target *(PR [#1611](https://github.com/klikli-dev/occultism/pull/1611) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.227.1] - 2026-05-14
### :wrench: Chores
- [`0af4880`](https://github.com/klikli-dev/occultism/commit/0af4880e1e7f8e0bffc3d28a8a671b40b9c6d3e2) - reduce curios min version requirement *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.227.0] - 2026-05-10
### :sparkles: New Features
- [`949045b`](https://github.com/klikli-dev/occultism/commit/949045bc17742dc3b51b301809c0951d60448822) - update to latest modonomicon *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0df75de`](https://github.com/klikli-dev/occultism/commit/0df75defafb0c4110c30ddac6b7707a9c626f9b6) - include cdg via jarinjar *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.226.0] - 2026-05-09
### :sparkles: New Features
- [`255c9dd`](https://github.com/klikli-dev/occultism/commit/255c9ddeae759edeb5097fec189ead54301a8be3) - update to latest dependecy versions *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.225.0] - 2026-05-09
### :sparkles: New Features
- [`68ba0c4`](https://github.com/klikli-dev/occultism/commit/68ba0c4c90ba04eea48dde276141dcb324728c41) - Changes & balances 26.1.2 *(PR [#1605](https://github.com/klikli-dev/occultism/pull/1605) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
- [`e486e1e`](https://github.com/klikli-dev/occultism/commit/e486e1eb99b4b73eb002d9ae8b15159596cbf703) - Add new GUI style and create-style filter items *(PR [#1606](https://github.com/klikli-dev/occultism/pull/1606) by [@klikli-dev](https://github.com/klikli-dev))*
- [`4752c91`](https://github.com/klikli-dev/occultism/commit/4752c9178c31d3765ed7d7a02341c47e7f1ddb11) - Implement Clearable interface to some blocks to made it work with Sable *(PR [#1604](https://github.com/klikli-dev/occultism/pull/1604) by [@Daudeuf](https://github.com/Daudeuf))*
- [`81b1fa8`](https://github.com/klikli-dev/occultism/commit/81b1fa83fc3fa5adbdc4ccc6d26d123a364f7baf) - Updated PT_BR localization *(commit by [@PrincessStellar](https://github.com/PrincessStellar))*

### :bug: Bug Fixes
- [`e8f8e0c`](https://github.com/klikli-dev/occultism/commit/e8f8e0c69580ba39187e0f49a2649b21760e33d6) - normalize spirit arm bone names *(PR [#1608](https://github.com/klikli-dev/occultism/pull/1608) by [@klikli-dev](https://github.com/klikli-dev))*
- [`bf06b09`](https://github.com/klikli-dev/occultism/commit/bf06b095d31a680c086cea5f36994be7e00344ec) - adapt clearable port to transfer handlers *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :recycle: Refactors
- [`c5dca8c`](https://github.com/klikli-dev/occultism/commit/c5dca8c5715d3bc5cc592d79199fc33645b1c142) - use resource handlers directly in dimensional block entities *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`b0dbf0a`](https://github.com/klikli-dev/occultism/commit/b0dbf0a3a16c1d139da09a00afe929c48e092aef) - remove crowdin integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.224.0] - 2026-05-02
### :sparkles: New Features
- [`74f58d9`](https://github.com/klikli-dev/occultism/commit/74f58d97503fa175603030c5f3c453afa90dc196) - New Crowdin updates *(PR [#1602](https://github.com/klikli-dev/occultism/pull/1602) by [@klikli-dev](https://github.com/klikli-dev))*
- [`7f85fb8`](https://github.com/klikli-dev/occultism/commit/7f85fb833324d5d5e81c1033d6e07585db591432) - simplify guide book *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`8353df5`](https://github.com/klikli-dev/occultism/commit/8353df5745cc6394ac07fe815e9441ee388aa19f) - find safe entity wormhole exit positions *(PR [#1601](https://github.com/klikli-dev/occultism/pull/1601) by [@klikli-dev](https://github.com/klikli-dev))*
- [`9db0251`](https://github.com/klikli-dev/occultism/commit/9db0251df0dd160c675e285bf8f43eab9ae79a01) - port shub niggurath spawn submit renderer *(PR [#1603](https://github.com/klikli-dev/occultism/pull/1603) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.223.0] - 2026-05-02
### :bug: Bug Fixes
- [`d71db07`](https://github.com/klikli-dev/occultism/commit/d71db0762205022e6b1c97006751ddfc07c338b7) - omnibus render fixes *(PR [#1599](https://github.com/klikli-dev/occultism/pull/1599) by [@klikli-dev](https://github.com/klikli-dev))*

### :recycle: Refactors
- [`3444ff2`](https://github.com/klikli-dev/occultism/commit/3444ff295537d6ff4c69850e860468126d31fd27) - move chalks and otherglass loot into datagen *(PR [#1600](https://github.com/klikli-dev/occultism/pull/1600) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#1598](https://github.com/klikli-dev/occultism/issues/1598) opened by [@klikli-dev](https://github.com/klikli-dev)*


## [release/v26.1.2-1.222.1] - 2026-05-01
### :bug: Bug Fixes
- [`babe98c`](https://github.com/klikli-dev/occultism/commit/babe98c3c6b7a62f8113200f517e5fbda7317b89) - paste repair *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.222.0] - 2026-04-29
### :sparkles: New Features
- [`18c917a`](https://github.com/klikli-dev/occultism/commit/18c917af6c20292c4ef62ef7e6a6984043457ff8) - update to new modonomicon *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.221.1] - 2026-04-25
### :bug: Bug Fixes
- [`d75c920`](https://github.com/klikli-dev/occultism/commit/d75c92097b62fb1b140eaef3170020bacbe0f97e) - restore issue [#1574](https://github.com/klikli-dev/occultism/pull/1574) regressions for 26.1.2 *(PR [#1591](https://github.com/klikli-dev/occultism/pull/1591) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.221.0] - 2026-04-24
### :sparkles: New Features
- [`342c830`](https://github.com/klikli-dev/occultism/commit/342c830e702cc85ecfb76494d6959f9643b2dcd0) - update agents.md *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`f9c71ca`](https://github.com/klikli-dev/occultism/commit/f9c71ca84cc8837b7bf37d347f47abe1938327ff) - restore familiar ring effects *(PR [#1590](https://github.com/klikli-dev/occultism/pull/1590) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1589](https://github.com/klikli-dev/occultism/issues/1589) opened by [@supdogpsi](https://github.com/supdogpsi)*


## [release/v26.1.2-1.220.0] - 2026-04-21
### :bug: Bug Fixes
- [`86e622b`](https://github.com/klikli-dev/occultism/commit/86e622bf18e2304305da1b49806faa45e7c1d17b) - update loot modifier codec and familiar item handlers *(PR [#1586](https://github.com/klikli-dev/occultism/pull/1586) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1585](https://github.com/klikli-dev/occultism/issues/1585) opened by [@2el222](https://github.com/2el222)*


## [release/v26.1.2-1.218.4] - 2026-04-21
### :bug: Bug Fixes
- [`7692b12`](https://github.com/klikli-dev/occultism/commit/7692b123d9119574fcf83dd06ac910c9d6d0412f) - preserve spirit stack counts with resource handlers *(PR [#1584](https://github.com/klikli-dev/occultism/pull/1584) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1570](https://github.com/klikli-dev/occultism/issues/1570) opened by [@supdogpsi](https://github.com/supdogpsi)*


## [release/v26.1.2-1.218.3] - 2026-04-21
### :bug: Bug Fixes
- [`ade7d04`](https://github.com/klikli-dev/occultism/commit/ade7d0471e8edc7c8d8ad103f0cabdc22f202a84) - consume golden bowl activation item on ritual completion *(PR [#1583](https://github.com/klikli-dev/occultism/pull/1583) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1572](https://github.com/klikli-dev/occultism/issues/1572) opened by [@supdogpsi](https://github.com/supdogpsi)*


## [release/v26.1.2-1.218.2] - 2026-04-20
### :bug: Bug Fixes
- [`feaaba8`](https://github.com/klikli-dev/occultism/commit/feaaba8550029a3ad08d61592e7bbbf9b3346fc1) - render otherworld goggles as head equipment *(PR [#1581](https://github.com/klikli-dev/occultism/pull/1581) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1580](https://github.com/klikli-dev/occultism/issues/1580) opened by [@klikli-dev](https://github.com/klikli-dev)*


## [release/v26.1.2-1.218.1] - 2026-04-20
### :bug: Bug Fixes
- [`2d93bb9`](https://github.com/klikli-dev/occultism/commit/2d93bb9feb5e498e7da851b2badd5b407cbbff75) - address remaining PR 1578 follow-up issues *(PR [#1579](https://github.com/klikli-dev/occultism/pull/1579) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.218.0] - 2026-04-20
### :sparkles: New Features
- [`a14c4d8`](https://github.com/klikli-dev/occultism/commit/a14c4d89434624405ab27c8b6c0af0a44de283f7) - New Crowdin updates *(PR [#1577](https://github.com/klikli-dev/occultism/pull/1577) by [@klikli-dev](https://github.com/klikli-dev))*
- [`9a41633`](https://github.com/klikli-dev/occultism/commit/9a41633de76b97f159f6ab8f24c96c834b25108f) - 26.1 omnibus port todos *(PR [#1578](https://github.com/klikli-dev/occultism/pull/1578) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.217.0] - 2026-04-20
### :bug: Bug Fixes
- [`6263f74`](https://github.com/klikli-dev/occultism/commit/6263f746ae0fb90880ff58a6a6b4964db653058f) - Some fixes *(PR [#1576](https://github.com/klikli-dev/occultism/pull/1576) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *fixes issue [#1571](https://github.com/klikli-dev/occultism/issues/1571) opened by [@supdogpsi](https://github.com/supdogpsi)*


## [release/v26.1.2-1.216.1] - 2026-04-19
### :bug: Bug Fixes
- [`0d188a0`](https://github.com/klikli-dev/occultism/commit/0d188a0f9123ae5d5ab76d089a292b22e6934fb2) - wandering trader ritual render crash *(PR [#1569](https://github.com/klikli-dev/occultism/pull/1569) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.216.0] - 2026-04-18
### :sparkles: New Features
- [`ea4a900`](https://github.com/klikli-dev/occultism/commit/ea4a900118173c1b953e6b1f180d92f7c35a733e) - New translations en_us.json (Chinese Simplified) *(PR [#1567](https://github.com/klikli-dev/occultism/pull/1567) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`1b98621`](https://github.com/klikli-dev/occultism/commit/1b986210d087b939b2a80985c25544abe7b95a56) - prevent dimensional mineshaft client crash *(PR [#1565](https://github.com/klikli-dev/occultism/pull/1565) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#14](https://github.com/AllTheMods/ATM-11/issues/14) opened by [@Angell4k](https://github.com/Angell4k)*


## [release/v26.1.2-1.215.0] - 2026-04-17
### :sparkles: New Features
- [`f894d50`](https://github.com/klikli-dev/occultism/commit/f894d502a91e80cbee93fd0d9e567e6196925f27) - Restore third eye overlay and add 26.1.2 follow-up fixes *(PR [#1562](https://github.com/klikli-dev/occultism/pull/1562) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`c2a525a`](https://github.com/klikli-dev/occultism/commit/c2a525a9c6dfaf30efca25bea514ea7aba952937) - restore missing item model properties *(PR [#1561](https://github.com/klikli-dev/occultism/pull/1561) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.214.1] - 2026-04-17
### :bug: Bug Fixes
- [`7779e7a`](https://github.com/klikli-dev/occultism/commit/7779e7a821c6cc936d226c17893e1e598ef9bb6f) - prevent NPE in SoulShardItem tooltip when entity type is null *(PR [#1560](https://github.com/klikli-dev/occultism/pull/1560) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.214.0] - 2026-04-17
### :bug: Bug Fixes
- [`73f9177`](https://github.com/klikli-dev/occultism/commit/73f9177bbf099219879929b3e4d286cf83bfcc3f) - restore sacrificial bowl item rendering to match 1.21.1 defaults *(PR [#1559](https://github.com/klikli-dev/occultism/pull/1559) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1558](https://github.com/klikli-dev/occultism/issues/1558) opened by [@supdogpsi](https://github.com/supdogpsi)*
- [`61147f1`](https://github.com/klikli-dev/occultism/commit/61147f143caa50aa7216c6eb76436208baa57423) - crushers not crushing *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`8255c9f`](https://github.com/klikli-dev/occultism/commit/8255c9f6d7ca148c57a0f306eb2d1d647ff51436) - remove third eye shader *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.213.0] - 2026-04-16
### :sparkles: New Features
- [`9e6757e`](https://github.com/klikli-dev/occultism/commit/9e6757e791ba949c9e5d346705be1909909dfaea) - restore food effects and fix otherworld block items and effect icons *(PR [#1556](https://github.com/klikli-dev/occultism/pull/1556) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#1555](https://github.com/klikli-dev/occultism/issues/1555) opened by [@DinnerBeef](https://github.com/DinnerBeef)*
- [`6ba5a7b`](https://github.com/klikli-dev/occultism/commit/6ba5a7b986ebd5991524878444dac6cc216d2a61) - New Crowdin updates *(PR [#1554](https://github.com/klikli-dev/occultism/pull/1554) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.212.0] - 2026-04-16
### :sparkles: New Features
- [`92ddd0c`](https://github.com/klikli-dev/occultism/commit/92ddd0c0947104b9b9368b3c06c6318eca38541c) - New Crowdin updates *(PR [#1548](https://github.com/klikli-dev/occultism/pull/1548) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`5b10007`](https://github.com/klikli-dev/occultism/commit/5b100071e69c4ec964971a13623a12f21b0356a2) - datagen omnibus: translation keys & global loot modifiers *(PR [#1553](https://github.com/klikli-dev/occultism/pull/1553) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1552](https://github.com/klikli-dev/occultism/issues/1552) opened by [@supdogpsi](https://github.com/supdogpsi)*
- [`1b0087f`](https://github.com/klikli-dev/occultism/commit/1b0087fc86f72ffb1a5385e2bf1c49f587957b7f) - use deepslate iron ore as template for deepslate silver ore *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.211.4] - 2026-04-13
### :bug: Bug Fixes
- [`ca4d7e3`](https://github.com/klikli-dev/occultism/commit/ca4d7e35a4843a1615e8bb4c2cbea3a88ec866b6) - restore GUI slot rendering across container screens *(PR [#1542](https://github.com/klikli-dev/occultism/pull/1542) by [@klikli-dev](https://github.com/klikli-dev))*
- [`6264380`](https://github.com/klikli-dev/occultism/commit/6264380b7b24e4290bc6321b0dc00edf189e4744) - clarify greedy familiar slot state *(PR [#1543](https://github.com/klikli-dev/occultism/pull/1543) by [@klikli-dev](https://github.com/klikli-dev))*
- [`fa8fe97`](https://github.com/klikli-dev/occultism/commit/fa8fe9794a179a47de163ec1814e361b93b6a1d1) - restrict mob head loot modifiers to matching entities ([#1539](https://github.com/klikli-dev/occultism/pull/1539)) *(PR [#1544](https://github.com/klikli-dev/occultism/pull/1544) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1539](https://github.com/klikli-dev/occultism/issues/1539) opened by [@supdogpsi](https://github.com/supdogpsi)*
- [`8fd97ab`](https://github.com/klikli-dev/occultism/commit/8fd97ab4672b2c064ee1a03c4ffc81515acf2bb1) - handle JEI spirit fire recipe preview without input *(PR [#1545](https://github.com/klikli-dev/occultism/pull/1545) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.211.3] - 2026-04-11
### :bug: Bug Fixes
- [`db6b2fd`](https://github.com/klikli-dev/occultism/commit/db6b2fdd10cb32cbb635abd9b9b101851c299c03) - stop syncing oversized storage controller items *(PR [#1536](https://github.com/klikli-dev/occultism/pull/1536) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1495](https://github.com/klikli-dev/occultism/issues/1495) opened by [@asif-a16](https://github.com/asif-a16)*


## [release/v26.1.2-1.211.2] - 2026-04-10
### :bug: Bug Fixes
- [`59c5753`](https://github.com/klikli-dev/occultism/commit/59c575398098049203cde38528521a9fae932621) - restore storage controller GUI widgets *(PR [#1535](https://github.com/klikli-dev/occultism/pull/1535) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1.2-1.211.0] - 2026-04-10
### :sparkles: New Features
- [`d9d3ce7`](https://github.com/klikli-dev/occultism/commit/d9d3ce736066aef551bb93feffbdb0316140f703) - update to26.1.2 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.210.5] - 2026-04-09
### :bug: Bug Fixes
- [`faa4f32`](https://github.com/klikli-dev/occultism/commit/faa4f32d6ccc0e286952c6e5c14722376ee8b14e) - make transfer extraction transactional *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.210.4] - 2026-04-09
### :bug: Bug Fixes
- [`ce96704`](https://github.com/klikli-dev/occultism/commit/ce96704f9163d1e63ecdaf861f1be84847443bfc) - preserve exact-stack EMI autofill items ([#1521](https://github.com/klikli-dev/occultism/pull/1521)) *(PR [#1525](https://github.com/klikli-dev/occultism/pull/1525) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1521](https://github.com/klikli-dev/occultism/issues/1521) opened by [@chixiguaya](https://github.com/chixiguaya)*


## [release/v26.1-1.210.3] - 2026-04-09
### :bug: Bug Fixes
- [`ac9aab6`](https://github.com/klikli-dev/occultism/commit/ac9aab6e0c23a65f6c1458bcad8b0aabbbd4d992) - preserve autofill stacks for EMI actuator transfer *(PR [#1520](https://github.com/klikli-dev/occultism/pull/1520) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1518](https://github.com/klikli-dev/occultism/issues/1518) opened by [@chixiguaya](https://github.com/chixiguaya)*


## [release/v26.1-1.210.2] - 2026-04-07
### :bug: Bug Fixes
- [`2128b4e`](https://github.com/klikli-dev/occultism/commit/2128b4eff18394ba3de555de86e94eceb13460c8) - re-register machine operators after storage upgrades *(PR [#1516](https://github.com/klikli-dev/occultism/pull/1516) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1441](https://github.com/klikli-dev/occultism/issues/1441) opened by [@Revv1e](https://github.com/Revv1e)*


## [release/v26.1-1.210.1] - 2026-04-07
### :bug: Bug Fixes
- [`09df27e`](https://github.com/klikli-dev/occultism/commit/09df27e8954d1a8f7bc95fc2f5e678b85832998e) - exclude blacksmith iron from soul shard data *(PR [#1513](https://github.com/klikli-dev/occultism/pull/1513) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1488](https://github.com/klikli-dev/occultism/issues/1488) opened by [@Pinkhai](https://github.com/Pinkhai)*
- [`4feaf84`](https://github.com/klikli-dev/occultism/commit/4feaf84abd5f4696ef27389e00b748d631f2c8e6) - handle newlines in tooltips where MC doesn't do it. *(PR [#1514](https://github.com/klikli-dev/occultism/pull/1514) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1493](https://github.com/klikli-dev/occultism/issues/1493) opened by [@uhloin](https://github.com/uhloin)*


## [release/v26.1-1.210.0] - 2026-04-07
### :sparkles: New Features
- [`f132398`](https://github.com/klikli-dev/occultism/commit/f1323987df4982b0f61491c8cc7e601079abb19b) - re-enable familiar ring curio *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :recycle: Refactors
- [`8c1575b`](https://github.com/klikli-dev/occultism/commit/8c1575bbff2331a7f992f8677c317bc2721df5cb) - remove deprecated item-handler migration leftovers *(PR [#1512](https://github.com/klikli-dev/occultism/pull/1512) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.209.0] - 2026-04-06
### :recycle: Refactors
- [`99875d8`](https://github.com/klikli-dev/occultism/commit/99875d8892e0ccc8908646e96be123a6639809a7) - migrate deprecated item handlers to resource handlers *(PR [#1511](https://github.com/klikli-dev/occultism/pull/1511) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.208.2] - 2026-04-06
### :sparkles: New Features
- [`619b656`](https://github.com/klikli-dev/occultism/commit/619b656169117929bfa382035ec967f7891498a0) - New Crowdin updates *(PR [#1506](https://github.com/klikli-dev/occultism/pull/1506) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`9859a0a`](https://github.com/klikli-dev/occultism/commit/9859a0a1f2f2670fcff5e0d60d26d8490751783a) - use vanilla 1.21.1 spawn egg template *(PR [#1508](https://github.com/klikli-dev/occultism/pull/1508) by [@klikli-dev](https://github.com/klikli-dev))*
- [`c9e2319`](https://github.com/klikli-dev/occultism/commit/c9e2319b2f744ad4bf67fbb17586a6b3720af1de) - stop EMI shift transfer from hanging *(PR [#1509](https://github.com/klikli-dev/occultism/pull/1509) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.208.1] - 2026-04-06
### :bug: Bug Fixes
- [`5fe0ebc`](https://github.com/klikli-dev/occultism/commit/5fe0ebcc430b405f3438b0edd78f358b0deca031) - preserve durability when repairing paste items *(PR [#1505](https://github.com/klikli-dev/occultism/pull/1505) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *fixes issue [#1496](https://github.com/klikli-dev/occultism/issues/1496) opened by [@lizwiz13](https://github.com/lizwiz13)*

### :wrench: Chores
- [`a2b7d28`](https://github.com/klikli-dev/occultism/commit/a2b7d28e42c21be2502ad945eceb9cf32e591491) - cleanup *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a866f1c`](https://github.com/klikli-dev/occultism/commit/a866f1cf3fb305dbed4e763be800a22af0fe119a) - update agent branching policy *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v26.1-1.208.0] - 2026-04-06
### :sparkles: New Features
- [`e50fa34`](https://github.com/klikli-dev/occultism/commit/e50fa345086f03e235b92a3e47df0a1106054b29) - update to 26.1 (May still have [lots] of issues) *(PR [#1504](https://github.com/klikli-dev/occultism/pull/1504) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.206.0] - 2026-03-10
### :sparkles: New Features
- [`4fd210c`](https://github.com/klikli-dev/occultism/commit/4fd210c2c332b773a30c5db2d34704d043e510e9) - New Crowdin updates *(PR [#1484](https://github.com/klikli-dev/occultism/pull/1484) by [@klikli-dev](https://github.com/klikli-dev))*
- [`bb251f1`](https://github.com/klikli-dev/occultism/commit/bb251f1c4758464f38df9e489169fd42c9999f3d) - Dimensional Battlefield and Extractor, Spirit Grindstone and more *(PR [#1491](https://github.com/klikli-dev/occultism/pull/1491) by [@Eqis-Edu](https://github.com/Eqis-Edu))*

### :bug: Bug Fixes
- [`da223b1`](https://github.com/klikli-dev/occultism/commit/da223b19dd553f409a7ae76e5b0288c9caa3c3b6) - Update MessageSetDivinationResult.java *(PR [#1486](https://github.com/klikli-dev/occultism/pull/1486) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *fixes issue [#1485](https://github.com/klikli-dev/occultism/issues/1485) opened by [@AaronPena1](https://github.com/AaronPena1)*

### :recycle: Refactors
- [`8fe9f43`](https://github.com/klikli-dev/occultism/commit/8fe9f432367e7fe52f1c7e3804df2df4022ce336) - made jobs code more consistent, added ItemProcessingJobEvent for external usage *(PR [#1490](https://github.com/klikli-dev/occultism/pull/1490) by [@antessial](https://github.com/antessial))*


## [release/v1.21.1-1.205.0] - 2026-01-31
### :sparkles: New Features
- [`4633cf3`](https://github.com/klikli-dev/occultism/commit/4633cf36091873b0dc8b82a7e359e2ac68123117) - optimisation patches *(PR [#1483](https://github.com/klikli-dev/occultism/pull/1483) by [@AlmanaX-21](https://github.com/AlmanaX-21))*
- [`063afc5`](https://github.com/klikli-dev/occultism/commit/063afc506d9d9de5a88c93f0ff6e1b3b05b07574) - New Crowdin updates *(PR [#1482](https://github.com/klikli-dev/occultism/pull/1482) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.204.0] - 2026-01-30
### :sparkles: New Features
- [`fbbd236`](https://github.com/klikli-dev/occultism/commit/fbbd23699eaf24543692331d085b8d80b8975927) - New translations en_us.json (Chinese Simplified) *(PR [#1481](https://github.com/klikli-dev/occultism/pull/1481) by [@klikli-dev](https://github.com/klikli-dev))*
- [`5cc8051`](https://github.com/klikli-dev/occultism/commit/5cc8051af492a186bc03738f0a59da924f426ee3) - Update EntityUtil.java *(PR [#1478](https://github.com/klikli-dev/occultism/pull/1478) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *addresses issue [#1477](https://github.com/klikli-dev/occultism/issues/1477) opened by [@MuteTiefling](https://github.com/MuteTiefling)*


## [release/v1.21.1-1.203.0] - 2026-01-13
### :sparkles: New Features
- [`297ca2e`](https://github.com/klikli-dev/occultism/commit/297ca2e6ea63d68186833d80683d94437cd41588) - New Crowdin updates *(PR [#1470](https://github.com/klikli-dev/occultism/pull/1470) by [@klikli-dev](https://github.com/klikli-dev))*
- [`19b8f7a`](https://github.com/klikli-dev/occultism/commit/19b8f7a80d547eb053e178e0b486526c8ac53751) - Fixes and QoL *(PR [#1472](https://github.com/klikli-dev/occultism/pull/1472) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
- [`f067614`](https://github.com/klikli-dev/occultism/commit/f0676140fff943897a9e75ebb090a61f21f16788) - New Crowdin updates *(PR [#1474](https://github.com/klikli-dev/occultism/pull/1474) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.202.0] - 2026-01-07
### :sparkles: New Features
- [`699f9e8`](https://github.com/klikli-dev/occultism/commit/699f9e875b10cc0c33080154c209b8cba84476d6) - New translations en_us.json (Japanese) *(PR [#1469](https://github.com/klikli-dev/occultism/pull/1469) by [@klikli-dev](https://github.com/klikli-dev))*
- [`7b52a77`](https://github.com/klikli-dev/occultism/commit/7b52a776ddc196adb01470b91c4bb5c3c43933ae) - Trader Update + book refactoring and fixes *(PR [#1465](https://github.com/klikli-dev/occultism/pull/1465) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.21.1-1.201.0] - 2026-01-03
### :sparkles: New Features
- [`92f2ace`](https://github.com/klikli-dev/occultism/commit/92f2aceb1f61ab5ced3d414615f4450d31356864) - New translations en_us.json (Portuguese, Brazilian) *(PR [#1462](https://github.com/klikli-dev/occultism/pull/1462) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.200.0] - 2025-12-23
### :sparkles: New Features
- [`77262ad`](https://github.com/klikli-dev/occultism/commit/77262adee0a5c6e7eb7b59b49cdbaddb6b79275f) - Update GoldenSacrificialBowlBlockEntity.java *(PR [#1460](https://github.com/klikli-dev/occultism/pull/1460) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *addresses issue [#1448](https://github.com/klikli-dev/occultism/issues/1448) opened by [@she3pd0g](https://github.com/she3pd0g)*


## [release/v1.21.1-1.199.0] - 2025-12-16
### :sparkles: New Features
- [`ab1bdfd`](https://github.com/klikli-dev/occultism/commit/ab1bdfd4b5fd526995ae3d1f63c2e5f013bd10e1) - New Crowdin updates *(PR [#1457](https://github.com/klikli-dev/occultism/pull/1457) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.198.0] - 2025-12-15
### :sparkles: New Features
- [`d3d7841`](https://github.com/klikli-dev/occultism/commit/d3d78417b3934275a2d8a37a3d46a9143d202437) - New Crowdin updates *(PR [#1447](https://github.com/klikli-dev/occultism/pull/1447) by [@klikli-dev](https://github.com/klikli-dev))*
- [`b8024e7`](https://github.com/klikli-dev/occultism/commit/b8024e766223d19c2322cdf42bc3e1fb18ee9757) - New Crowdin updates *(PR [#1449](https://github.com/klikli-dev/occultism/pull/1449) by [@klikli-dev](https://github.com/klikli-dev))*
- [`42a2ac9`](https://github.com/klikli-dev/occultism/commit/42a2ac90444997d554c447775113d79a691bcb8f) - Storage Update + December omnibus *(PR [#1455](https://github.com/klikli-dev/occultism/pull/1455) by [@Eqis-Edu](https://github.com/Eqis-Edu))*

### :wrench: Chores
- [`4dbf6c3`](https://github.com/klikli-dev/occultism/commit/4dbf6c357d6a552345c4c35cf9fdf0578582c77b) - [ImgBot] Optimize images *(PR [#1446](https://github.com/klikli-dev/occultism/pull/1446) by [@imgbot[bot]](https://github.com/apps/imgbot))*


## [release/v1.21.1-1.197.0] - 2025-11-04
### :sparkles: New Features
- [`6ceffa5`](https://github.com/klikli-dev/occultism/commit/6ceffa521c704cf5689738d48c45a9473b373d42) - **omnibus**: Farmer Spirit and fixes *(PR [#1445](https://github.com/klikli-dev/occultism/pull/1445) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.21.1-1.196.0] - 2025-11-03
### :sparkles: New Features
- [`ed06844`](https://github.com/klikli-dev/occultism/commit/ed06844c6aca6b0488ebf6bb02edfe99bcad668d) - add remaining new item and block textures *(PR [#1443](https://github.com/klikli-dev/occultism/pull/1443) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.195.0] - 2025-11-01
### :sparkles: New Features
- [`7abd717`](https://github.com/klikli-dev/occultism/commit/7abd71720b1f78343ad0c9f44e46abc4720c3357) - New Crowdin updates *(PR [#1442](https://github.com/klikli-dev/occultism/pull/1442) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.194.0] - 2025-10-19
### :sparkles: New Features
- [`df19e8b`](https://github.com/klikli-dev/occultism/commit/df19e8baefea97ebddf12fdf4bb1b84c8cf9f23b) - New translations en_us.json (Chinese Simplified) *(PR [#1439](https://github.com/klikli-dev/occultism/pull/1439) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.193.0] - 2025-10-16
### :sparkles: New Features
- [`47ef06d`](https://github.com/klikli-dev/occultism/commit/47ef06d3f1113a30d097af560dfb05801ac50846) - IE and Create sawing recipes *(PR [#1438](https://github.com/klikli-dev/occultism/pull/1438) by [@ThePixelatedCat](https://github.com/ThePixelatedCat))*


## [release/v1.21.1-1.192.2] - 2025-10-05
### :bug: Bug Fixes
- [`2c2f205`](https://github.com/klikli-dev/occultism/commit/2c2f205a6ccc250c164c3774ce19b45ca4f5a3a9) - Update NaturePasteItem.java *(PR [#1435](https://github.com/klikli-dev/occultism/pull/1435) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *fixes issue [#1434](https://github.com/klikli-dev/occultism/issues/1434) opened by [@Flippercargo](https://github.com/Flippercargo)*


## [release/v1.21.1-1.192.1] - 2025-10-04
### :bug: Bug Fixes
- [`7619b51`](https://github.com/klikli-dev/occultism/commit/7619b519376d7d901a4c5b4e9bf27a4e95eacb72) - removing client only from compass wobble, fixes [#1432](https://github.com/klikli-dev/occultism/pull/1432) *(PR [#1433](https://github.com/klikli-dev/occultism/pull/1433) by [@GaeaKat](https://github.com/GaeaKat))*


## [release/v1.21.1-1.192.0] - 2025-10-04
### :sparkles: New Features
- [`694bc28`](https://github.com/klikli-dev/occultism/commit/694bc28992f33c05820caab530fff7dd30178ec6) - Knowledge Tablet and feedbacks *(PR [#1418](https://github.com/klikli-dev/occultism/pull/1418) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *addresses issue [#1420](https://github.com/klikli-dev/occultism/issues/1420) opened by [@Seegras](https://github.com/Seegras)*
- [`7dfe1c6`](https://github.com/klikli-dev/occultism/commit/7dfe1c61ed2c90301530543c76be323e06aa511a) - add ability for EMI to see inside storage , fixing [#1422](https://github.com/klikli-dev/occultism/pull/1422) *(PR [#1426](https://github.com/klikli-dev/occultism/pull/1426) by [@GaeaKat](https://github.com/GaeaKat))*
- [`699e73c`](https://github.com/klikli-dev/occultism/commit/699e73c659c7ff571bffbb7ee0b74056a3027317) - New Crowdin updates *(PR [#1430](https://github.com/klikli-dev/occultism/pull/1430) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`c195454`](https://github.com/klikli-dev/occultism/commit/c195454fa75dab8f9793c3747123406d0b471474) - [#1429](https://github.com/klikli-dev/occultism/pull/1429) *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`25b2024`](https://github.com/klikli-dev/occultism/commit/25b20243c72b1e7094019d535636a700d873cb22) - [#1394](https://github.com/klikli-dev/occultism/pull/1394) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.191.0] - 2025-08-29
### :sparkles: New Features
- [`fe70963`](https://github.com/klikli-dev/occultism/commit/fe7096331af7f7f32075c007e4af01dc3fb57b4b) - New Crowdin updates *(PR [#1412](https://github.com/klikli-dev/occultism/pull/1412) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.190.1] - 2025-08-28
### :bug: Bug Fixes
- [`fb8782b`](https://github.com/klikli-dev/occultism/commit/fb8782ba47c172962c6b95fbf190949be9fc2ed2) - Fix 1409 and 1411, Akashic/Eccentric Tome compatibility, Otherrock and Flame of Automation *(PR [#1410](https://github.com/klikli-dev/occultism/pull/1410) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.21.1-1.190.0] - 2025-08-23
### :sparkles: New Features
- [`4c08a2b`](https://github.com/klikli-dev/occultism/commit/4c08a2b4ef041ea128c6f53067fd6b274fe65df0) - More items to new style + ways to get prismarine and corals *(PR [#1399](https://github.com/klikli-dev/occultism/pull/1399) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *addresses issue [#1398](https://github.com/klikli-dev/occultism/issues/1398) opened by [@Lightcx](https://github.com/Lightcx)*
  - :arrow_lower_right: *addresses issue [#1402](https://github.com/klikli-dev/occultism/issues/1402) opened by [@ZHAY10086](https://github.com/ZHAY10086)*
- [`a987842`](https://github.com/klikli-dev/occultism/commit/a9878421c7ec21a7bc098c9df817c0fa6f6bd66d) - Chinese localization update *(PR [#1403](https://github.com/klikli-dev/occultism/pull/1403) by [@ZHAY10086](https://github.com/ZHAY10086))*
- [`53dd5b2`](https://github.com/klikli-dev/occultism/commit/53dd5b20e67e97143b278c254c302340f8f79965) - New Crowdin updates *(PR [#1406](https://github.com/klikli-dev/occultism/pull/1406) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.189.0] - 2025-08-05
### :sparkles: New Features
- [`663b8c0`](https://github.com/klikli-dev/occultism/commit/663b8c03f8ebc051f584497e471c5f84272c8660) - switch to mdg from neogradle *(PR [#1395](https://github.com/klikli-dev/occultism/pull/1395) by [@dphaldes](https://github.com/dphaldes))*
- [`cbecc91`](https://github.com/klikli-dev/occultism/commit/cbecc91bd8decb65eee33f646672d7a559645e34) - new item and block textures by Aldahel *(PR [#1397](https://github.com/klikli-dev/occultism/pull/1397) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`99c4b53`](https://github.com/klikli-dev/occultism/commit/99c4b537926e0740dc75ac4c4dc864b555f7e644) - 3d divination rod model search animation not working *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.188.0] - 2025-08-04
### :sparkles: New Features
- [`708ab5c`](https://github.com/klikli-dev/occultism/commit/708ab5ca13caa48a037d08cda47196a6777dc00b) - add new models for foliots by ratz_borkopf *(PR [#1366](https://github.com/klikli-dev/occultism/pull/1366) by [@dphaldes](https://github.com/dphaldes))*


## [release/v1.21.1-1.187.0] - 2025-08-01
### :sparkles: New Features
- [`c5a20be`](https://github.com/klikli-dev/occultism/commit/c5a20be8bcda7575442a7fab64332d205631e793) - New translations en_us.json (Portuguese, Brazilian) *(PR [#1393](https://github.com/klikli-dev/occultism/pull/1393) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.186.0] - 2025-07-30
### :sparkles: New Features
- [`3d9eacc`](https://github.com/klikli-dev/occultism/commit/3d9eacc492dc43df8d92be254ae5746fe980e7d1) - New Crowdin updates *(PR [#1390](https://github.com/klikli-dev/occultism/pull/1390) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`30df5d0`](https://github.com/klikli-dev/occultism/commit/30df5d05800b265183bdb5b334aed89018f88f08) - temp rename for case change *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`dff7f06`](https://github.com/klikli-dev/occultism/commit/dff7f06c57df4ed29c786a60d9fa13c02a2f2957) - rename to lowercase *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3b578b6`](https://github.com/klikli-dev/occultism/commit/3b578b64a3166b7e6c4bb59b37d0d4536114a338) - temp rename for case change *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`662bb80`](https://github.com/klikli-dev/occultism/commit/662bb809da53b678d762d30079796cfc552340d9) - rename to lowercase *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.185.0] - 2025-07-30
### :sparkles: New Features
- [`a3ab6a1`](https://github.com/klikli-dev/occultism/commit/a3ab6a1898b38927d1ccd5f2500d4936af384885) - New Crowdin updates *(PR [#1386](https://github.com/klikli-dev/occultism/pull/1386) by [@klikli-dev](https://github.com/klikli-dev))*
- [`6639c8e`](https://github.com/klikli-dev/occultism/commit/6639c8e8363fc20473c30426b18d2bfbf15433e5) - New Crowdin updates *(PR [#1387](https://github.com/klikli-dev/occultism/pull/1387) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.184.0] - 2025-07-29
### :sparkles: New Features
- [`5df9175`](https://github.com/klikli-dev/occultism/commit/5df91754ebc2aab97f4efd7ca9cbe2f20675fe27) - New Crowdin updates *(PR [#1378](https://github.com/klikli-dev/occultism/pull/1378) by [@klikli-dev](https://github.com/klikli-dev))*
- [`a1c4022`](https://github.com/klikli-dev/occultism/commit/a1c4022ad5d8675b251033e307d0c89163133f67) - New Crowdin updates *(PR [#1381](https://github.com/klikli-dev/occultism/pull/1381) by [@klikli-dev](https://github.com/klikli-dev))*
- [`93e81a7`](https://github.com/klikli-dev/occultism/commit/93e81a7dc2585989700ddf9618b2f5ab3304bfc0) - New translations en_us.json (Portuguese, Brazilian) *(PR [#1382](https://github.com/klikli-dev/occultism/pull/1382) by [@klikli-dev](https://github.com/klikli-dev))*
- [`6a9eed9`](https://github.com/klikli-dev/occultism/commit/6a9eed9e8bda51aba3dad18ed67ee0e8028fa201) - New Crowdin updates *(PR [#1383](https://github.com/klikli-dev/occultism/pull/1383) by [@klikli-dev](https://github.com/klikli-dev))*
- [`e257932`](https://github.com/klikli-dev/occultism/commit/e257932563a2def75ed485f75d633b5200b2e945) - New Crowdin updates *(PR [#1385](https://github.com/klikli-dev/occultism/pull/1385) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`1164f1c`](https://github.com/klikli-dev/occultism/commit/1164f1c0d432cc28d952008f1a951d59ec39a51d) - remove ru_ru from crowdin (currently still handled via datagen) *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`33032ec`](https://github.com/klikli-dev/occultism/commit/33032ec530fd6e4653542b27ccd5da6f5ea0991a) - clean up issue with upper/lower case file duplicates *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`033a457`](https://github.com/klikli-dev/occultism/commit/033a457bdaaa6ca3b2881da7cbc8ba29ef669cf0) - move ruru to crowdin *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.183.0] - 2025-07-29
### :sparkles: New Features
- [`77ebbee`](https://github.com/klikli-dev/occultism/commit/77ebbee4740c07dc62a19385edf4064778d0794a) - Friends and foes compatibility and a fix *(PR [#1370](https://github.com/klikli-dev/occultism/pull/1370) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
- [`c6ee949`](https://github.com/klikli-dev/occultism/commit/c6ee94949230fa237e069588dc0d36c0971de3b2) - Russian language Update *(PR [#1376](https://github.com/klikli-dev/occultism/pull/1376) by [@Heimdallr-1](https://github.com/Heimdallr-1))*

### :bug: Bug Fixes
- [`82e8efb`](https://github.com/klikli-dev/occultism/commit/82e8efb8e4ec3cd2e27ad8d631f0a5960a0277dc) - fix a translation error *(PR [#1374](https://github.com/klikli-dev/occultism/pull/1374) by [@yanxiatao](https://github.com/yanxiatao))*
- [`52df14f`](https://github.com/klikli-dev/occultism/commit/52df14f206983bb375e478129b5de4e652cce6ca) - typo in ruru provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`8edff58`](https://github.com/klikli-dev/occultism/commit/8edff5809577e728aeb60ef3fd8bac27d77c0aa8) - duplicate pt_pt into pt_br *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`afe8e74`](https://github.com/klikli-dev/occultism/commit/afe8e7477497df79005acfbc5b3f99adeeaf2ce5) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.182.0] - 2025-07-25
### :sparkles: New Features
- [`bbd9b4e`](https://github.com/klikli-dev/occultism/commit/bbd9b4ebb8e7f13104bc03de73fbe5c6ce7842b2) - update russian translation *(PR [#1365](https://github.com/klikli-dev/occultism/pull/1365) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#1361](https://github.com/klikli-dev/occultism/issues/1361) opened by [@ReallSteel](https://github.com/ReallSteel)*

### :bug: Bug Fixes
- [`98d893e`](https://github.com/klikli-dev/occultism/commit/98d893e03a35deb62e770602d4352622c71334c0) - ruruprovider typos *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`3813bb6`](https://github.com/klikli-dev/occultism/commit/3813bb6e2bd5a6251c395fc986c277514f3dc01b) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.181.0] - 2025-06-27
### :sparkles: New Features
- [`36db055`](https://github.com/klikli-dev/occultism/commit/36db05522636acd9422a02de531ca42a09d747aa) - Feedbacks, seven fix, extra drops and Crystallizer *(PR [#1346](https://github.com/klikli-dev/occultism/pull/1346) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.21.1-1.180.1] - 2025-06-27
### :sparkles: New Features
- [`5ee54d1`](https://github.com/klikli-dev/occultism/commit/5ee54d1c4b1e3f40b45776b138a7e067c400d73e) - A Russian update *(PR [#1353](https://github.com/klikli-dev/occultism/pull/1353) by [@Heimdallr-1](https://github.com/Heimdallr-1))*

### :bug: Bug Fixes
- [`c86b0e0`](https://github.com/klikli-dev/occultism/commit/c86b0e0c2a3a16789f2cf59148a47a611af7df3f) - Storage chapter unlocks from binding or getting started, resolves [#1354](https://github.com/klikli-dev/occultism/pull/1354) *(PR [#1355](https://github.com/klikli-dev/occultism/pull/1355) by [@ThePixelatedCat](https://github.com/ThePixelatedCat))*

### :wrench: Chores
- [`d71d667`](https://github.com/klikli-dev/occultism/commit/d71d667b1b058c2a643c101e37e9237731d29047) - Revert "feat: A Russian update ([#1353](https://github.com/klikli-dev/occultism/pull/1353))" *(PR [#1364](https://github.com/klikli-dev/occultism/pull/1364) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.180.0] - 2025-05-18
### :sparkles: New Features
- [`f3b4bbc`](https://github.com/klikli-dev/occultism/commit/f3b4bbcca4faec7b1e5a6f1b893c4e8069a7af81) - True Sight Staff and more balancing *(PR [#1341](https://github.com/klikli-dev/occultism/pull/1341) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *addresses issue [#1342](https://github.com/klikli-dev/occultism/issues/1342) opened by [@GBember01](https://github.com/GBember01)*
- [`4fb6d9a`](https://github.com/klikli-dev/occultism/commit/4fb6d9af4ed53673150f630ac6168b51aa697913) - Update ru_ru *(PR [#1326](https://github.com/klikli-dev/occultism/pull/1326) by [@klikli-dev](https://github.com/klikli-dev))*
- [`8f3edc6`](https://github.com/klikli-dev/occultism/commit/8f3edc608df35b07e801d906668a6e4093b78f00) - Update ru_ru *(PR [#1326](https://github.com/klikli-dev/occultism/pull/1326) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`a274bc2`](https://github.com/klikli-dev/occultism/commit/a274bc2599917a6e0ee72d37eece69b1b59022c5) - duplicate call to .add() *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7d94b41`](https://github.com/klikli-dev/occultism/commit/7d94b412642f53d916837d584635356d3a068f29) - allow calls to lang("ru_ru").addTooltip *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9d0d9cf`](https://github.com/klikli-dev/occultism/commit/9d0d9cfa141600a3aad1a20df9ac0a87fcc3df86) - Add missing localization and fix typos for zh_cn *(PR [#1337](https://github.com/klikli-dev/occultism/pull/1337) by [@zeng-github01](https://github.com/zeng-github01))*
- [`1747a93`](https://github.com/klikli-dev/occultism/commit/1747a934f9cebe34a34ebab9a482b73a1b935a99) - some time/weather spirits die before casting *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f64fdf0`](https://github.com/klikli-dev/occultism/commit/f64fdf0614d65d546acbfb3c0718087d0d69adc1) - hard limit possessed bee reinforcement spawning *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.179.3] - 2025-03-27
### :bug: Bug Fixes
- [`09e8d41`](https://github.com/klikli-dev/occultism/commit/09e8d417ceb1028fb8d93a5ca4ececa8c2817a0b) - transport foliots cannot use tag filter on storage actuator *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.179.2] - 2025-03-25
### :bug: Bug Fixes
- [`51c219a`](https://github.com/klikli-dev/occultism/commit/51c219acc3c0c5b47839d51ba2b6bf00ad9f53a9) - improve error messages for ritual satchels *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ae0afb4`](https://github.com/klikli-dev/occultism/commit/ae0afb4e89facfe3fc70e0fd1a285d1885a7c31e) - typo in dictionary of spirits *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.179.1] - 2025-03-25
### :bug: Bug Fixes
- [`c651025`](https://github.com/klikli-dev/occultism/commit/c651025a26503b6d4bd9a7bf9c599a6d5c6a8399) - remove duplicate ruru lang *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.177.1] - 2025-03-05
### :bug: Bug Fixes
- [`6c24233`](https://github.com/klikli-dev/occultism/commit/6c24233cfebf27b40b4e5e1d99dfd03e57e83599) - wrong ingredients and text for apprentice ritual satchel *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.176.0] - 2025-02-26
### :sparkles: New Features
- [`e0efcd7`](https://github.com/klikli-dev/occultism/commit/e0efcd7b0a4a5e6aec1415a6801a839d5f85d644) - update ritual ingredients *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.175.2] - 2025-02-25
### :bug: Bug Fixes
- [`97ee8f1`](https://github.com/klikli-dev/occultism/commit/97ee8f10e063d724a2e7815c97ee1a7ed7328470) - ensure beholder can deal damage even if owner player cannot be retrieved *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.175.1] - 2025-02-25
### :bug: Bug Fixes
- [`fa3704e`](https://github.com/klikli-dev/occultism/commit/fa3704edc6951cdd281d33456a39a7d3409ffee9) - let bat familiar show it's buff icons *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.175.0] - 2025-02-25
### :sparkles: New Features
- [`501fe08`](https://github.com/klikli-dev/occultism/commit/501fe080d65902f31ef30937a371400a2b2cfb47) - Added tooltip for otherglass *(PR [#1303](https://github.com/klikli-dev/occultism/pull/1303) by [@ThePixelatedCat](https://github.com/ThePixelatedCat))*
  - :arrow_lower_right: *addresses issue [#1285](https://github.com/klikli-dev/occultism/issues/1285) opened by [@MuteTiefling](https://github.com/MuteTiefling)*

### :bug: Bug Fixes
- [`ac0c23b`](https://github.com/klikli-dev/occultism/commit/ac0c23b51cc969b03af15e6c4629813eaf358145) - shift-rightclick with book of calling no longer works as of [#1087365](https://github.com/klikli-dev/occultism/pull/1087365) *(PR [#1307](https://github.com/klikli-dev/occultism/pull/1307) by [@ThePixelatedCat](https://github.com/ThePixelatedCat))*


## [release/v1.21.1-1.174.1] - 2025-02-24
### :bug: Bug Fixes
- [`c4445ed`](https://github.com/klikli-dev/occultism/commit/c4445ed883151a615251078354dbec13d0b51099) - prevent possessed hoglins spawning as babies (who don't drop loot) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.174.0] - 2025-02-19
### :sparkles: New Features
- [`1087365`](https://github.com/klikli-dev/occultism/commit/108736506c1df2309f8b86d76749711e3e669ac7) - spirit inventory updates *(PR [#1296](https://github.com/klikli-dev/occultism/pull/1296) by [@ThePixelatedCat](https://github.com/ThePixelatedCat))*
- [`f4f49e9`](https://github.com/klikli-dev/occultism/commit/f4f49e962bcffad92511416f64333368db1dddd3) - Demonic partner cooks whole stacks when shift-clicked *(PR [#1302](https://github.com/klikli-dev/occultism/pull/1302) by [@ThePixelatedCat](https://github.com/ThePixelatedCat))*


## [release/v1.21.1-1.173.4] - 2025-02-12
### :bug: Bug Fixes
- [`013a46c`](https://github.com/klikli-dev/occultism/commit/013a46c8a93fff4d4473594c56a0b2bb409e0526) - mixed up models of sapling and otherstone trader *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.173.3] - 2025-02-12
### :bug: Bug Fixes
- [`b84daaf`](https://github.com/klikli-dev/occultism/commit/b84daaf4ca9579ae97c9c33076a409da656f1f55) - typo'd and incorrect item IDs in JP localisation, causing errors on opening book of spirits. Closes [#1298](https://github.com/klikli-dev/occultism/pull/1298) *(PR [#1299](https://github.com/klikli-dev/occultism/pull/1299) by [@ThePixelatedCat](https://github.com/ThePixelatedCat))*
  - :arrow_lower_right: *fixes issue [#1298](https://github.com/klikli-dev/occultism/issues/1298) opened by [@niedle2914](https://github.com/niedle2914)*


## [release/v1.21.1-1.173.2] - 2025-02-04
### :bug: Bug Fixes
- [`b921288`](https://github.com/klikli-dev/occultism/commit/b921288538d2759efaf23fc4055678dc096d44c9) - update to theurgy particle changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.173.1] - 2025-01-17
### :bug: Bug Fixes
- [`d0082bf`](https://github.com/klikli-dev/occultism/commit/d0082bff8a4c425406a0bda1c04f922a1899af19) - Iesnium Golem fell out world *(PR [#1290](https://github.com/klikli-dev/occultism/pull/1290) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.21.1-1.173.0] - 2025-01-16
### :sparkles: New Features
- [`a9674ae`](https://github.com/klikli-dev/occultism/commit/a9674ae5c02372af98c3d509c0e7852ded22fdf2) - Update zh_cn.json ([#1289](https://github.com/klikli-dev/occultism/pull/1289)) - thank you @Karma-Tress *(commit by [@Karma-Tress](https://github.com/Karma-Tress))*


## [release/v1.21.1-1.172.0] - 2025-01-13
### :sparkles: New Features
- [`54ad4b3`](https://github.com/klikli-dev/occultism/commit/54ad4b30864ae8c4861983e133a4961f5c6fd75f) - Update a russian translation *(PR [#1281](https://github.com/klikli-dev/occultism/pull/1281) by [@Heimdallr-1](https://github.com/Heimdallr-1))*
- [`44d8902`](https://github.com/klikli-dev/occultism/commit/44d89022f02678353149acd803cac8061d9d7f2f) - Smelter upgrade *(PR [#1286](https://github.com/klikli-dev/occultism/pull/1286) by [@Eqis-Edu](https://github.com/Eqis-Edu))*

### :bug: Bug Fixes
- [`1ffa776`](https://github.com/klikli-dev/occultism/commit/1ffa7763883f4da957bab3b010c36f83f8e2d4c3) - ruru syntax errors *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c203e46`](https://github.com/klikli-dev/occultism/commit/c203e46c94c95fbca339ae35d2bfcb50b58d4958) - demonic wife ring on wrong hand *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`384cd56`](https://github.com/klikli-dev/occultism/commit/384cd569c36e93225a8c7c68dc8de11ae7b2ee17) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.171.2] - 2025-01-06
### :bug: Bug Fixes
- [`900cccc`](https://github.com/klikli-dev/occultism/commit/900cccce848dfac6d960c24b87b8ae4662d4784f) - reduce chimera shrinking speed *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.171.1] - 2025-01-01
### :bug: Bug Fixes
- [`6450b97`](https://github.com/klikli-dev/occultism/commit/6450b9711fe0cf4a05be80495846c9f7d10522f0) - three fixes *(PR [#1279](https://github.com/klikli-dev/occultism/pull/1279) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.21.1-1.171.0] - 2024-12-23
### :sparkles: New Features
- [`6726363`](https://github.com/klikli-dev/occultism/commit/6726363dd63b81537287cc113fe7b427d0142293) - add CrusherJobEvent *(PR [#1274](https://github.com/klikli-dev/occultism/pull/1274) by [@dphaldes](https://github.com/dphaldes))*
- [`2c09a08`](https://github.com/klikli-dev/occultism/commit/2c09a08709e79762117b4c8a7a1bcb8865582359) - add SmelterJobEvent *(PR [#1275](https://github.com/klikli-dev/occultism/pull/1275) by [@dphaldes](https://github.com/dphaldes))*

### :bug: Bug Fixes
- [`9b58196`](https://github.com/klikli-dev/occultism/commit/9b58196f27736acf4e96e394b00a97fc90bb6b3e) - wrong file name for japanese translation *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0a4ae7e`](https://github.com/klikli-dev/occultism/commit/0a4ae7e7149ea57f314096257f2ff3f16e4e2e2c) - stream codec for machine references *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`c0a2d0c`](https://github.com/klikli-dev/occultism/commit/c0a2d0cccaa8a3b5bd0dab677d7bf24505d26548) - [ImgBot] Optimize images *(PR [#1273](https://github.com/klikli-dev/occultism/pull/1273) by [@imgbot[bot]](https://github.com/apps/imgbot))*


## [release/v1.21.1-1.170.0] - 2024-12-21
### :sparkles: New Features
- [`ae186be`](https://github.com/klikli-dev/occultism/commit/ae186bed7d93179ebc2ac63bdbbe4d66ac770193) - Speed Up our rituals, iesnium and eldritch upgrades and otherthings ([#1257](https://github.com/klikli-dev/occultism/pull/1257)) - thanks @Eqis-Edu *(commit by [@Eqis-Edu](https://github.com/Eqis-Edu))*
- [`a9ecf49`](https://github.com/klikli-dev/occultism/commit/a9ecf497c494f381a19ddfb1005102b9c51414f8) - Update a Russian language ([#1267](https://github.com/klikli-dev/occultism/pull/1267)) - thanks @Heimdallr-1 *(commit by [@Heimdallr-1](https://github.com/Heimdallr-1))*

### :bug: Bug Fixes
- [`6cbc62b`](https://github.com/klikli-dev/occultism/commit/6cbc62bb8acc879878a1a133348951433ec94c01) - update weather ritual to match natural rain clearing behavior ([#1265](https://github.com/klikli-dev/occultism/pull/1265)) - thanks @xZa-k *(commit by [@xZa-k](https://github.com/xZa-k))*
- [`95bdf0a`](https://github.com/klikli-dev/occultism/commit/95bdf0a1fd59ec6014da1f060da886dd718c1d9f) - minor syntax errors in ruruprovider *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`ffb23b3`](https://github.com/klikli-dev/occultism/commit/ffb23b3e571b0234a2a48b29ef39f7460ed4155f) - update deprecated call *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.169.0] - 2024-12-02
### :sparkles: New Features
- [`de5b0f9`](https://github.com/klikli-dev/occultism/commit/de5b0f9ab6450029ee686afb84fc8913ad8f0e0e) - Updating a Russian language *(PR [#1245](https://github.com/klikli-dev/occultism/pull/1245) by [@Heimdallr-1](https://github.com/Heimdallr-1))*
- [`007f9bc`](https://github.com/klikli-dev/occultism/commit/007f9bc5e17554a689b46b5e5bc7dfbf18f94659) - use "entry read" unlocks instead of "advancement" unlocks until modonomicon offers better usability for advancement unlocks *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`9480b02`](https://github.com/klikli-dev/occultism/commit/9480b02d35eb705563c9dd0d189d8a40332b0ba2) - update to latest modonomicon *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.168.0] - 2024-11-25
### :sparkles: New Features
- [`16524c2`](https://github.com/klikli-dev/occultism/commit/16524c2ec5a003ebcdb33e2ac60b023e4e74e44b) - new demonic husband model - thanks Aldahel, [@Aldael on X](https://x.com/_Aldael_) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.167.0] - 2024-11-19
### :sparkles: New Features
- [`e5819c2`](https://github.com/klikli-dev/occultism/commit/e5819c2f3fda47dc1debee10aa21dba8f7506195) - Random Animals, Smelter Spirit, Familiars checkup, Achievements Optimizer compatibility and other things *(PR [#1246](https://github.com/klikli-dev/occultism/pull/1246) by [@Eqis-Edu](https://github.com/Eqis-Edu))*

### :wrench: Chores
- [`942fb05`](https://github.com/klikli-dev/occultism/commit/942fb0505e796b4ae3e92a13de27dd6782f86421) - update discord invite link *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.166.1] - 2024-11-09
### :bug: Bug Fixes
- [`1131bb2`](https://github.com/klikli-dev/occultism/commit/1131bb2614d243b793a3f600d65318d39171af22) - machine references do not work as item components *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.166.0] - 2024-10-31
### :sparkles: New Features
- [`e1d33ce`](https://github.com/klikli-dev/occultism/commit/e1d33ceb64460103c1158e07b1131d16a81ce68e) - Small update ([#1237](https://github.com/klikli-dev/occultism/pull/1237)) - thanks @Eqis-Edu *(commit by [@Eqis-Edu](https://github.com/Eqis-Edu))*

### :wrench: Chores
- [`ab3b885`](https://github.com/klikli-dev/occultism/commit/ab3b8851742de8a27ddc9b9154b182637725933e) - [ImgBot] Optimize images *(PR [#1244](https://github.com/klikli-dev/occultism/pull/1244) by [@imgbot[bot]](https://github.com/apps/imgbot))*


## [release/v1.21.1-1.165.0] - 2024-10-30
### :sparkles: New Features
- [`0b6ec6c`](https://github.com/klikli-dev/occultism/commit/0b6ec6c4294b4c8cbce9e71a1f817c944d68ac00) - Update a Russian lang *(PR [#1242](https://github.com/klikli-dev/occultism/pull/1242) by [@Heimdallr-1](https://github.com/Heimdallr-1))*

### :bug: Bug Fixes
- [`b54fc79`](https://github.com/klikli-dev/occultism/commit/b54fc7909593ff52530c73bbafccefa0eee62ae9) - Texts *(PR [#1234](https://github.com/klikli-dev/occultism/pull/1234) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
- [`71d253c`](https://github.com/klikli-dev/occultism/commit/71d253c6006ab7e98554ebb258ce7d04a9cc11ae) - RURUProvider compiler issues *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.164.0] - 2024-10-24
### :sparkles: New Features
- [`2282acf`](https://github.com/klikli-dev/occultism/commit/2282acf96bf47d4bdeba75949b31825d074e7d65) - Update A Russian Translation *(PR [#1229](https://github.com/klikli-dev/occultism/pull/1229) by [@Heimdallr-1](https://github.com/Heimdallr-1))*


## [release/v1.21.1-1.163.0] - 2024-10-24
### :sparkles: New Features
- [`51a3ad4`](https://github.com/klikli-dev/occultism/commit/51a3ad41d57c0c0339f9e167cc7146f77423af7a) - Pentacle Rework ([#1215](https://github.com/klikli-dev/occultism/pull/1215)) - thanks @Eqis-Edu! *(commit by [@Eqis-Edu](https://github.com/Eqis-Edu))*

### :wrench: Chores
- [`2d1ec51`](https://github.com/klikli-dev/occultism/commit/2d1ec518a2d0757dbc159273f7ea77225a1f2924) - add comment to config about format *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.162.0] - 2024-10-19
### :sparkles: New Features
- [`ed6db5a`](https://github.com/klikli-dev/occultism/commit/ed6db5a0545638caeba72fb69f854ab63e353803) - add allthemodum alloy dust recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.161.4] - 2024-10-16
### :bug: Bug Fixes
- [`417fab7`](https://github.com/klikli-dev/occultism/commit/417fab7712deb3d4aab79a81ff3ffcf2bad7eca1) - add missing mining tool tag to pickaxes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a5a9ef7`](https://github.com/klikli-dev/occultism/commit/a5a9ef79833666d7dbb71e4b41d25880399b93e5) - cthulhu is even more floaty than he should be *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.161.3] - 2024-10-08
### :bug: Bug Fixes
- [`dd0187b`](https://github.com/klikli-dev/occultism/commit/dd0187bfa497d7f36f581601a96c038a72fe277d) - memory leak *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e871a21`](https://github.com/klikli-dev/occultism/commit/e871a216742ddc9719c16c9d43a8a0cae87771c0) - generics *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.161.2] - 2024-10-07
### :bug: Bug Fixes
- [`12f7783`](https://github.com/klikli-dev/occultism/commit/12f77833c7848b62bc975018f08f162235e50a06) - wild slime hitbox *(PR [#1226](https://github.com/klikli-dev/occultism/pull/1226) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *fixes issue [#1225](https://github.com/klikli-dev/occultism/issues/1225) opened by [@YocyCraft](https://github.com/YocyCraft)*


## [release/v1.21.1-1.161.1] - 2024-10-06
### :bug: Bug Fixes
- [`395ff34`](https://github.com/klikli-dev/occultism/commit/395ff344104e61a00f33ad25f76733c1d4705fd8) - emi transfer handler not working on servers *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`6c18c4a`](https://github.com/klikli-dev/occultism/commit/6c18c4acc8bf0abfddf4566019c1a6b422b5fd95) - update dependencies *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.161.0] - 2024-09-29
### :sparkles: New Features
- [`eca3dd9`](https://github.com/klikli-dev/occultism/commit/eca3dd95b3fb61b7eb32a0be5f27be3445094e37) - use codec merging to switch back to old ritual format while keeping new condition field *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.160.1] - 2024-09-29
### :wrench: Chores
- [`87afbc2`](https://github.com/klikli-dev/occultism/commit/87afbc28b43bbd4de1dffed78dbf116ec8b057eb) - update t2 satchel recipe to new format *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.160.0] - 2024-09-28
### :sparkles: New Features
- [`4920269`](https://github.com/klikli-dev/occultism/commit/492026948477690e327c201a5c564a5ec7e640c4) - flexible ritual conditions *(PR [#1219](https://github.com/klikli-dev/occultism/pull/1219) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#1210](https://github.com/klikli-dev/occultism/issues/1210) opened by [@Drackion](https://github.com/Drackion)*

### :wrench: Chores
- [`4e98f67`](https://github.com/klikli-dev/occultism/commit/4e98f6753d61403d5efcb87368d63bd7c793d2e5) - improve github action to allow manual ref input *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.159.7] - 2024-09-27
### :bug: Bug Fixes
- [`5b7b8c2`](https://github.com/klikli-dev/occultism/commit/5b7b8c2a3aa6a277f207edd2195032af57971099) - change satchel recipe not to consume t1 satchel *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.159.6] - 2024-09-27
### :bug: Bug Fixes
- [`0a43cbf`](https://github.com/klikli-dev/occultism/commit/0a43cbff75cac37cf18cd396f2a399ed7411c6a5) - add missing ritual text *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.159.5] - 2024-09-18
### :wrench: Chores
- [`70f6789`](https://github.com/klikli-dev/occultism/commit/70f6789888ef0b81ff18713731c46a4926b90381) - adjust demonic partner book text *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.159.3] - 2024-09-18
### :bug: Bug Fixes
- [`303be1b`](https://github.com/klikli-dev/occultism/commit/303be1be885ee05ca5a0cfa5087e788b6877a2b1) - item tags for ritual materials *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.159.1] - 2024-09-15
### :bug: Bug Fixes
- [`421ddbb`](https://github.com/klikli-dev/occultism/commit/421ddbb70a11ae614899496aea92a9baea7f1961) - remove accidental reference to theurgy's resource location factory *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.159.0] - 2024-09-15
### :sparkles: New Features
- [`2f5be97`](https://github.com/klikli-dev/occultism/commit/2f5be9734d9ada20ec9dc7942ccc6fd56ccbc12b) - Ritual Satchels - speed up drawing pentacles! *(PR [#1209](https://github.com/klikli-dev/occultism/pull/1209) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#1208](https://github.com/klikli-dev/occultism/issues/1208) opened by [@klikli-dev](https://github.com/klikli-dev)*


## [release/v1.21.1-1.158.0] - 2024-09-14
### :sparkles: New Features
- [`dcecfb1`](https://github.com/klikli-dev/occultism/commit/dcecfb1baaaad15369d00808e14369e23de47536) - move dimensional miner config to startup config *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.157.1] - 2024-09-12
### :bug: Bug Fixes
- [`986741c`](https://github.com/klikli-dev/occultism/commit/986741c37c185f9f7f060cc14f079522fcd18a2c) - tallow not dropping *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.157.0] - 2024-09-11
### :sparkles: New Features
- [`ff9d595`](https://github.com/klikli-dev/occultism/commit/ff9d595c69069b4a51ced6e21b6a3e1b55916889) - update to latest modonomicon *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.156.0] - 2024-09-10
### :sparkles: New Features
- [`6f54f8a`](https://github.com/klikli-dev/occultism/commit/6f54f8a1c1f3620bb91b37c35c0dda3816e2e6bd) - Server config to allow divination rod in survival for `c:ores` and better slab/wall recipe *(PR [#1206](https://github.com/klikli-dev/occultism/pull/1206) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.21.1-1.155.1] - 2024-09-07
### :bug: Bug Fixes
- [`22193ca`](https://github.com/klikli-dev/occultism/commit/22193ca2ac38793887f86af1afd5bedec9be7041) - Stonecutter recipe and fix otherworld log name ([#1204](https://github.com/klikli-dev/occultism/pull/1204)) - thanks @Eqis-Edu *(commit by [@Eqis-Edu](https://github.com/Eqis-Edu))*

### :wrench: Chores
- [`872a4c2`](https://github.com/klikli-dev/occultism/commit/872a4c2b9550d7f38f99ba9142c8ac0ded89dd87) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.155.0] - 2024-09-06
### :sparkles: New Features
- [`fed9138`](https://github.com/klikli-dev/occultism/commit/fed91382792c40d61370e279da865c139112044e) - Deco Update ([#1201](https://github.com/klikli-dev/occultism/pull/1201)) - Thanks @Eqis-Edu *(commit by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.21.1-1.154.1] - 2024-09-02
### :bug: Bug Fixes
- [`fae2f64`](https://github.com/klikli-dev/occultism/commit/fae2f647ea9dc34efb2d5e5c7aabadea6eb7c557) - typo *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`9c60a73`](https://github.com/klikli-dev/occultism/commit/9c60a7313117473f8b5a440a45b6440e6873395c) - drop dual version support *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.154.0] - 2024-08-31
### :sparkles: New Features
- [`c654e07`](https://github.com/klikli-dev/occultism/commit/c654e0785105746771a5e079a2eb7221f5ecf268) - allow broken links in dictionary of spirits (makes translations more flexible) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.153.5] - 2024-08-30
### :bug: Bug Fixes
- [`16f7456`](https://github.com/klikli-dev/occultism/commit/16f74566b88993145381110fa56dded74877efc8) - github tag version not used in jar versioning *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.153.4] - 2024-08-29
### :wrench: Chores
- [`08e1618`](https://github.com/klikli-dev/occultism/commit/08e161854aac68ee090400089e593662fcb738d6) - improve requiresItemUse handling in ritual recipe *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.153.3] - 2024-08-29
### :bug: Bug Fixes
- [`cf2553e`](https://github.com/klikli-dev/occultism/commit/cf2553e991ab547d9fd363ba23e6aeca5eb4cb65) - storage controller does not save any items, if serializing one item errors out *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`64c27a0`](https://github.com/klikli-dev/occultism/commit/64c27a047fa9a20baeddbcc655fe99c7e43b0312) - stable wormhole causes serialization errors *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.153.2] - 2024-08-29
### :wrench: Chores
- [`e69d568`](https://github.com/klikli-dev/occultism/commit/e69d568e4b4eac36b9fc153dfc9e444845afaba4) - singularize occultism knife tag *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.153.1] - 2024-08-22
### :bug: Bug Fixes
- [`bf51900`](https://github.com/klikli-dev/occultism/commit/bf51900d5f03c8f2566ac369c28e4479a04e8929) - pickaxe durabilities *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`c403bf5`](https://github.com/klikli-dev/occultism/commit/c403bf53aecccc6be752d3538eb6ff62b1a3450b) - add maven local repo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`86adf51`](https://github.com/klikli-dev/occultism/commit/86adf517c548db5d8fb37edf6bb500e1c1330617) - ensure mod_version in resource files is not cached *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.153.0] - 2024-08-21
### :sparkles: New Features
- [`09e9713`](https://github.com/klikli-dev/occultism/commit/09e9713db7549818c39fb47e69a153f706f0491b) - support ingredient notation in item recipe results *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`5900e7b`](https://github.com/klikli-dev/occultism/commit/5900e7bfa315925cec068469653e42f86132a564) - remove deprecated calls to serializeNBT *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ab178e5`](https://github.com/klikli-dev/occultism/commit/ab178e5a413e8488e8f5cc0a988eaa852fb12c80) - enable theurgy runtime dep for book datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.152.0] - 2024-08-18
### :sparkles: New Features
- [`98e2ec5`](https://github.com/klikli-dev/occultism/commit/98e2ec59bc9b62b728dd60bf6ac47a3f5a52f211) - add transfer handler for storage actuator for EMI *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`80fe2a6`](https://github.com/klikli-dev/occultism/commit/80fe2a6f60e1ed4de487e6b4bfcac9d35508e8d8) - used item types % display never goes down if items are removed *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`61144dc`](https://github.com/klikli-dev/occultism/commit/61144dcb2366bd25b208780c73d11c462bbee424) - increase mod version *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4c03a6c`](https://github.com/klikli-dev/occultism/commit/4c03a6c6df1ce5bc70cbb85eac4b93d9caa48ae1) - update to newer neogradle, fixes parchment *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.151.3] - 2024-08-17
### :bug: Bug Fixes
- [`0bd9f66`](https://github.com/klikli-dev/occultism/commit/0bd9f66f23833c2a30cafb1c0a20d1ec0b7d1b52) - revert jei deprecation updates *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.151.2] - 2024-08-17
### :bug: Bug Fixes
- [`b0405d3`](https://github.com/klikli-dev/occultism/commit/b0405d3c04e222e99583e17914af07a5bf2c6e75) - new bound book of binding recipes do not show up in recipe viewers *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`73d8d7d`](https://github.com/klikli-dev/occultism/commit/73d8d7d40f4b432f4094cf411f65e04675bf88f3) - update to latest theurgy *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.151.1] - 2024-08-16
### :wrench: Chores
- [`043b4cf`](https://github.com/klikli-dev/occultism/commit/043b4cfb94076e12c4d87bf4c14fd7b42d3f3508) - adjust md enumeration *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3bd350d`](https://github.com/klikli-dev/occultism/commit/3bd350db2cff0f34ac02b857b39578864d3b977b) - update to latest jei and theurgy *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.151.0] - 2024-08-16
### :sparkles: New Features
- [`d446005`](https://github.com/klikli-dev/occultism/commit/d446005444b9a99e2abd300f5a8cf4c7fb50b3a0) - add automation-friendly bound book of binding crafting *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21.1-1.150.0] - 2024-08-16
### :sparkles: New Features
- [`16ae752`](https://github.com/klikli-dev/occultism/commit/16ae752e297f6da955ad1852d189f48ef53dd506) - update to 1.21.1 while keeping backwards compat *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.149.0] - 2024-08-16
### :sparkles: New Features
- [`4a6764c`](https://github.com/klikli-dev/occultism/commit/4a6764c4ccbfab64e23686b5b4bf3fcc3ffb7f55) - make spirits and familiars invulnerable to suffocating in walls *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`ef9eba2`](https://github.com/klikli-dev/occultism/commit/ef9eba26d8b3617166b660c88f89e26f438d2080) - update deprecated method use *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.148.2] - 2024-08-15
### :bug: Bug Fixes
- [`f33da3c`](https://github.com/klikli-dev/occultism/commit/f33da3c98f569d24ed820e854998827c94c9773f) - marid crusher ritual in afrit pentacle [#1189](https://github.com/klikli-dev/occultism/pull/1189) *(PR [#1190](https://github.com/klikli-dev/occultism/pull/1190) by [@Eqis-Edu](https://github.com/Eqis-Edu))*

### :wrench: Chores
- [`8db58a4`](https://github.com/klikli-dev/occultism/commit/8db58a45fc36df8447ef1c27e0472f1d1de3f8e1) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.148.1] - 2024-08-15
### :bug: Bug Fixes
- [`b25f43d`](https://github.com/klikli-dev/occultism/commit/b25f43d2ce514b9e80a58f25c6f6c6101781e2a6) - Fix an incorrect dummy item *(commit by [@blockgoblin31](https://github.com/blockgoblin31))*

### :wrench: Chores
- [`20c1a26`](https://github.com/klikli-dev/occultism/commit/20c1a26d424bf304f5ab4e9314447b22dd245dd8) - update neogradle and neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`abf76b6`](https://github.com/klikli-dev/occultism/commit/abf76b6cfa8d6f5b4de58054cb258bbf66076a89) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.148.0] - 2024-08-11
### :sparkles: New Features
- [`cf295b5`](https://github.com/klikli-dev/occultism/commit/cf295b5335887addcb10208ef379cb1e789cee3e) - add additional mod ore compat *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.147.1] - 2024-08-09
### :bug: Bug Fixes
- [`571e839`](https://github.com/klikli-dev/occultism/commit/571e839cc63e7e51246138b5d9b1c529d80c7e1f) - add hint if beaver is not upgraded *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.147.0] - 2024-08-09
### :sparkles: New Features
- [`9dd51a8`](https://github.com/klikli-dev/occultism/commit/9dd51a84bc92b9689f0f7e3bee4530bb79b48456) - add blacksmith upgrade to beaver familiar *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`45b37cf`](https://github.com/klikli-dev/occultism/commit/45b37cfdbe345a97b5df5c23a981e9be6b9ea3eb) - publish workflow *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`feaa585`](https://github.com/klikli-dev/occultism/commit/feaa585cec658adbf84b07ea6d48a891f4a50b67) - add missing translations *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`dc60150`](https://github.com/klikli-dev/occultism/commit/dc601508e83314221547a22613b63cb7d1b3d12f) - add 1.21.1 compat to published files *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.146.1] - 2024-08-08
### :bug: Bug Fixes
- [`94b6356`](https://github.com/klikli-dev/occultism/commit/94b635627d9247d5b29e3089196c18d2f605e1e8) - correctly use capturing not supported tag *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.146.0] - 2024-08-08
### :sparkles: New Features
- [`f0b397e`](https://github.com/klikli-dev/occultism/commit/f0b397e7fddd1be1d80c454859104b6761fedf87) - allow any summon ritual to specify a tag to randomly summon from *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.145.1] - 2024-08-07
### :bug: Bug Fixes
- [`6b2187f`](https://github.com/klikli-dev/occultism/commit/6b2187fb6626eb0aa7e501f1db8449a01dec876d) - crash when ritual is interrupted by removing ingredients *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.145.0] - 2024-08-06
### :sparkles: New Features
- [`27eec3a`](https://github.com/klikli-dev/occultism/commit/27eec3a41e35b4cb93d03d22305a8a17b423f1c8) - added ritual to summon random animal *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.144.1] - 2024-08-06
### :bug: Bug Fixes
- [`981943b`](https://github.com/klikli-dev/occultism/commit/981943b39a16b3054903e2f0986b0263bc8e1a48) - spirit fire output is doubled if two fires are adjacent *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`3dce9fe`](https://github.com/klikli-dev/occultism/commit/3dce9fee37ae32a9f1611d6c8aba900a279d8573) - increase version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.144.0] - 2024-08-05
### :sparkles: New Features
- [`4e02c8f`](https://github.com/klikli-dev/occultism/commit/4e02c8fb79d8bc703c717239ba8de3dae3dfe799) - improve performance of specific item extraction from storage actuator *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8297ded`](https://github.com/klikli-dev/occultism/commit/8297ded59bd4d5d2c1e866ea222d66804d22b1b8) - add support for extracting items without respecting components *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2f0d284`](https://github.com/klikli-dev/occultism/commit/2f0d284d1bc2b717e8e39506e933a4da225cf8bc) - optimize transporter spirit extraction from storage *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9b8ad05`](https://github.com/klikli-dev/occultism/commit/9b8ad059db008639b990e04107b4976830087462) - explain storage logistics optimizations in dictionary of spirits *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.143.4] - 2024-08-03
### :bug: Bug Fixes
- [`20fe0f0`](https://github.com/klikli-dev/occultism/commit/20fe0f07da5040393b321d7a2fd7f318fc22a536) - headless familiar page specifies pumpkin instead of carved pumpkin *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`a9a0f4e`](https://github.com/klikli-dev/occultism/commit/a9a0f4eb72723cc3945e1e65bd75e14a79c86004) - remove datagen cache from release jar *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.143.3] - 2024-08-03
### :bug: Bug Fixes
- [`e6530a5`](https://github.com/klikli-dev/occultism/commit/e6530a50966c2cc3501bef6ab5947c0ea53481c0) - possible workaround for shift-crafting not calling onCraftedBy *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.143.2] - 2024-08-03
### :bug: Bug Fixes
- [`852ec7c`](https://github.com/klikli-dev/occultism/commit/852ec7cdf76d60dea518fd34b7469e4ef5191391) - Extraneous character in ring.json - thanks@STS15 *(commit by [@STS15](https://github.com/STS15))*


## [release/v1.21-1.143.1] - 2024-08-02
### :bug: Bug Fixes
- [`fde0dfa`](https://github.com/klikli-dev/occultism/commit/fde0dfa0ea909d3e1b2ad80a75f808a036ac11be) - chimera sitting location *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`291e594`](https://github.com/klikli-dev/occultism/commit/291e594c11cfd604024a1522632beddc063d1900) - clean imports *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.143.0] - 2024-08-02
### :sparkles: New Features
- [`b9227e6`](https://github.com/klikli-dev/occultism/commit/b9227e67044a9c2675bafe001bff871c92416e97) - add new AI goals for familiars to use *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c3e654e`](https://github.com/klikli-dev/occultism/commit/c3e654eb6a819c05b1d982072f941be4dcd997ff) - add integration for EMI in storage actuator search *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`a0f1872`](https://github.com/klikli-dev/occultism/commit/a0f18726313a8c49b20a45ce2815a1a0e832e88f) - chimera attack behaviour *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.142.2] - 2024-08-01
### :bug: Bug Fixes
- [`11e429d`](https://github.com/klikli-dev/occultism/commit/11e429d8541c9d3104c29303daba1af040a6d65c) - add missing slabs tag to otherstone slabs *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.142.1] - 2024-08-01
### :bug: Bug Fixes
- [`4a50a12`](https://github.com/klikli-dev/occultism/commit/4a50a12ed45aaf99601d91c2f13d6c417d85d5c8) - missing curios tags *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2530e4a`](https://github.com/klikli-dev/occultism/commit/2530e4a7af60c40bb80bae67ebdbd7bdc8a486bd) - missing ores_in_ground subtags for items *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.142.0] - 2024-08-01
### :sparkles: New Features
- [`45836e8`](https://github.com/klikli-dev/occultism/commit/45836e87b89a51a6f368ac584812005ac5cc7508) - re-enable curios integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.141.0] - 2024-07-29
### :sparkles: New Features
- [`2132601`](https://github.com/klikli-dev/occultism/commit/2132601669f12995ad0490291fe9f129535cf49a) - add AoA Ores to Miner *(PR [#1175](https://github.com/klikli-dev/occultism/pull/1175) by [@klikli-dev](https://github.com/klikli-dev))*
  - :arrow_lower_right: *addresses issue [#1173](https://github.com/klikli-dev/occultism/issues/1173) opened by [@IllustrativeJackal](https://github.com/IllustrativeJackal)*

### :bug: Bug Fixes
- [`4397415`](https://github.com/klikli-dev/occultism/commit/43974153ff8a4201342b93738203973e69ce1bef) - summon djinni pentacle not used (uses afrit instead) *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5095969`](https://github.com/klikli-dev/occultism/commit/5095969e6575b566e690330f2f42ffab60452d84) - wild slime attribute error *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.140.0] - 2024-07-27
### :sparkles: New Features
- [`0b78449`](https://github.com/klikli-dev/occultism/commit/0b78449f4774a9dd8a7a34fa1a44a85d208a119f) - Trials & Possessions ([#1170](https://github.com/klikli-dev/occultism/pull/1170)) - thanks @Eqis-Edu *(commit by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.21-1.139.3] - 2024-07-27
### :bug: Bug Fixes
- [`f8935af`](https://github.com/klikli-dev/occultism/commit/f8935af1bc265bbbe4522cb9f45df53fdecf46fe) - possessed weak shulker loot table *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.139.2] - 2024-07-26
### :bug: Bug Fixes
- [`a6bca30`](https://github.com/klikli-dev/occultism/commit/a6bca30c474d1f1135c4e58c8da63a6ce6542874) - Spirit trade recipe crash *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`9259389`](https://github.com/klikli-dev/occultism/commit/9259389b11f20692974e5929189b2eb2068481fc) - update client extension init to no longer use deprecated methods *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.139.1] - 2024-07-23
### :bug: Bug Fixes
- [`45212a0`](https://github.com/klikli-dev/occultism/commit/45212a0416987c3baa768f3cfd570f8d2cab6d68) - weightedreciperesult polymorphism *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.139.0] - 2024-07-23
### :sparkles: New Features
- [`033936c`](https://github.com/klikli-dev/occultism/commit/033936c55fff9fad96c4e309dc735c0240f252a3) - improve polymorphism on recipe results *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.138.0] - 2024-07-23
### :sparkles: New Features
- [`4fe4ae4`](https://github.com/klikli-dev/occultism/commit/4fe4ae4fce63228d780668bd5d842fa81b105ff4) - switch spirit trade recipes to be single input/output and no longer use shapeless recipes as backend *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.137.4] - 2024-07-23
### :bug: Bug Fixes
- [`46d718e`](https://github.com/klikli-dev/occultism/commit/46d718e19e1d018c1e5e5c1d785ea00be868b89f) - books of calling not dropping from ritual *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.137.3] - 2024-07-23
### :bug: Bug Fixes
- [`f95811d`](https://github.com/klikli-dev/occultism/commit/f95811d4c282408267376544aadaeabd667394a7) - demonic partners cannot be healed with demon's dream *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.137.2] - 2024-07-23
### :bug: Bug Fixes
- [`f9d5c83`](https://github.com/klikli-dev/occultism/commit/f9d5c830811d3500cac53641b3099e5c0f830d60) - server crash due to neo config screen registered on both sides *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.137.1] - 2024-07-22
### :bug: Bug Fixes
- [`4bd5383`](https://github.com/klikli-dev/occultism/commit/4bd538307c94b9f18a436599b1d410cc82d7112a) - chimera sitting location *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.137.0] - 2024-07-22
### :sparkles: New Features
- [`2a0f908`](https://github.com/klikli-dev/occultism/commit/2a0f908b83b09aa46fca82db4c28a14f6b24271c) - add config GUI *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`d44d04d`](https://github.com/klikli-dev/occultism/commit/d44d04d6d2cafd6fe53ea33a885b56fe9bd6dc7d) - storage controller data loading if items are no longer present after mods removed *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e94dd1d`](https://github.com/klikli-dev/occultism/commit/e94dd1df3d71a4ab50a43d7cf9b7b35a32837ca3) - worker spirits try to teleport to owner *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d672c94`](https://github.com/klikli-dev/occultism/commit/d672c949e6a84050011fc2a1d6fc334421c44d8b) - demonic partners are summoned untamed *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`58e50ee`](https://github.com/klikli-dev/occultism/commit/58e50ee34808d6e12a2e2217a0dd7f66d6e2d583) - crash when capabilities try to insert into full storage controller *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`33a991a`](https://github.com/klikli-dev/occultism/commit/33a991ae3ec5170e9b0a69254650df811634c974) - ensure sacrificial bowl inventory changes are saved when chunk is saved *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.136.5] - 2024-07-19
### :bug: Bug Fixes
- [`18b19d3`](https://github.com/klikli-dev/occultism/commit/18b19d3cf149cc2489400c038052c400946f24ee) - sacrifice info for elder guardian *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`566b95c`](https://github.com/klikli-dev/occultism/commit/566b95c268da79b8847df30949522127e0c119c3) - possessed warden minimum loot *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`048a00f`](https://github.com/klikli-dev/occultism/commit/048a00f8a592406493c20bd9bed2780291bebe98) - add otherworld material to fitting vanilla tags *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2dc807e`](https://github.com/klikli-dev/occultism/commit/2dc807e7871ddcdac80e24f9f95ead8123dcad79) - chimera size *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`824e490`](https://github.com/klikli-dev/occultism/commit/824e490e2a4d27cad1aa88539adc5e1c9e27d6f9) - make recipe dyes fit bound book icon color *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.136.4] - 2024-07-15
### :bug: Bug Fixes
- [`f4a17bd`](https://github.com/klikli-dev/occultism/commit/f4a17bd7c8a21818f6399131d43e951c7d685436) - scrolling in storage actuator *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`9f95317`](https://github.com/klikli-dev/occultism/commit/9f95317a30faa99cba47f0d1051004a38a3cec41) - limit emi maven to emi deps *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.136.3] - 2024-07-15
### :bug: Bug Fixes
- [`ee046a1`](https://github.com/klikli-dev/occultism/commit/ee046a1f4c9075c4746676aef903fecaa32df0ec) - add missing possessed hoglin loot *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0eae915`](https://github.com/klikli-dev/occultism/commit/0eae915d704538c8466a9c27626919e8db632f98) - miners are not enchantable *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2b97f56`](https://github.com/klikli-dev/occultism/commit/2b97f563463921ef3f7cb3f7fe550bed27db0ede) - drikwing and parrot familiar summoning not working *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.136.2] - 2024-07-12
### :bug: Bug Fixes
- [`720f599`](https://github.com/klikli-dev/occultism/commit/720f5999bb6e96e4e326b61d8d2fca97f83c5423) - neo capability returned instead of mod capability *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`0e164b1`](https://github.com/klikli-dev/occultism/commit/0e164b10c107909a68291629aa32be756a4b3a29) - increase mod version and neo version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.136.1] - 2024-07-11
### :bug: Bug Fixes
- [`3da1d70`](https://github.com/klikli-dev/occultism/commit/3da1d7013ba23a93ba6c2e78751719739d10249d) - seeds should not be edible *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.136.0] - 2024-07-08
### :sparkles: New Features
- [`efaa29f`](https://github.com/klikli-dev/occultism/commit/efaa29f88cc656aa98daa598a3b776cf1a2beb42) - update past neo breaking changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`a9310e7`](https://github.com/klikli-dev/occultism/commit/a9310e780c55e9127e4f23e5f419113d5f99b230) - set correct neo min version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.135.1] - 2024-07-07
### :bug: Bug Fixes
- [`e7a4e35`](https://github.com/klikli-dev/occultism/commit/e7a4e35affadc59100453af1ad2c18340221002c) - report correct count on getStackInSlot() *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7cfca9a`](https://github.com/klikli-dev/occultism/commit/7cfca9abf6c66da3c706fa3ac552a65e93bcfe34) - nbt ops without registry access *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.135.0] - 2024-07-06
### :sparkles: New Features
- [`91f42c6`](https://github.com/klikli-dev/occultism/commit/91f42c6ced9ddd11f58328bf3e24fb9108f121ba) - show current pentacle when looking at golden bowl *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.134.7] - 2024-07-06
### :bug: Bug Fixes
- [`3cdb612`](https://github.com/klikli-dev/occultism/commit/3cdb61247294c7b17bbe1ca9f9d9f179ccb3b3f5) - itemstack data component hashing *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9690b6f`](https://github.com/klikli-dev/occultism/commit/9690b6f1296d151155826b9432d1af6a4d78bfbc) - render location of storage actuator matrix *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`35376ca`](https://github.com/klikli-dev/occultism/commit/35376cad97ff0da97a24ae0ea1b8bc64504d2c74) - shapless recipes with single input not consuming correctly *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.134.6] - 2024-07-05
### :bug: Bug Fixes
- [`2a5f79a`](https://github.com/klikli-dev/occultism/commit/2a5f79a13fe37069993495eab4a6d12dd894b015) - demon names changing every tick in recipe views *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`ea987a4`](https://github.com/klikli-dev/occultism/commit/ea987a475d8763e074263cdd5a35afa74e148067) - update to latest emi *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.134.5] - 2024-07-05
### :bug: Bug Fixes
- [`eea8490`](https://github.com/klikli-dev/occultism/commit/eea84903563ccedb376ad5f819b48d5e63d82be2) - wrong pentacles required for some rituals *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3afb2d3`](https://github.com/klikli-dev/occultism/commit/3afb2d3596a7ea71c2e2886f836b6c16c044b100) - ritual dummies not registered as output of emi recipe category *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.134.4] - 2024-06-28
### :bug: Bug Fixes
- [`c4da293`](https://github.com/klikli-dev/occultism/commit/c4da293d9ba45d3ed63aa785b22fc04b192d9aa0) - invalid recipe reference in resurrection entry *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`d81e069`](https://github.com/klikli-dev/occultism/commit/d81e069538c062bc36541e710f9485c7b16d672c) - update modonomicon version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.134.3] - 2024-06-28
### :bug: Bug Fixes
- [`fbe2b93`](https://github.com/klikli-dev/occultism/commit/fbe2b93780e7ca823e8163c097e23257b9807d85) - add blaze powder to blaze dusts tag *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.134.2] - 2024-06-27
### :bug: Bug Fixes
- [`7fadfe3`](https://github.com/klikli-dev/occultism/commit/7fadfe36a4a94f02f9a01a9456201115abc332d9) - spawn egg usage in EMI ritual recipe category *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`6c64cf5`](https://github.com/klikli-dev/occultism/commit/6c64cf514715e212d65768b129968acd3e50285e) - update parchment *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.134.1] - 2024-06-24
### :bug: Bug Fixes
- [`50ab54f`](https://github.com/klikli-dev/occultism/commit/50ab54f9be774a511a58546d414d97482cfc47c8) - transporter cannot insert into entities *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f20aceb`](https://github.com/klikli-dev/occultism/commit/f20aceba60002098f2ecc66fc5ae0df325d060f3) - fix additional items having changing spirit names *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`43d0cea`](https://github.com/klikli-dev/occultism/commit/43d0cea5b264594380a70d76c5bd5a314d38e9e8) - fix a jei startup error so we can proceed updating *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.134.0] - 2024-06-24
### :sparkles: New Features
- [`c3bfaba`](https://github.com/klikli-dev/occultism/commit/c3bfaba3c82714a3b5ad14a6219e7d399f468143) - update to breaking neo changes for damage events *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.133.3] - 2024-06-24
### :bug: Bug Fixes
- [`d867858`](https://github.com/klikli-dev/occultism/commit/d867858e5226865f519be1ba59c96b87cf73a294) - various fixes *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.133.2] - 2024-06-22
### :bug: Bug Fixes
- [`2d77994`](https://github.com/klikli-dev/occultism/commit/2d77994e9c6c96d10252b4df0431ea3d48024fbe) - foliot synched data *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`fe632e1`](https://github.com/klikli-dev/occultism/commit/fe632e1e9b48433aaf7b14d26dc1ff135f3f207b) - work area size serialization/deserialization mismatch *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.133.1] - 2024-06-21
### :bug: Bug Fixes
- [`6967b5b`](https://github.com/klikli-dev/occultism/commit/6967b5b9a433399df98ad9114bf325f79293e253) - miner recipe jei crash *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f62fe8d`](https://github.com/klikli-dev/occultism/commit/f62fe8dba595cd0a77c52a9ba5b07dcd3a84fa89) - add missing result tag conditions to miner recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`125f0de`](https://github.com/klikli-dev/occultism/commit/125f0de654a2311019d6a13c918ce179e3f023df) - re-enable emi integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.133.0] - 2024-06-17
### :sparkles: New Features
- [`e4d4fb1`](https://github.com/klikli-dev/occultism/commit/e4d4fb197b73944f4db1043e2cc5f99374243a01) - enable JEI integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.132.3] - 2024-06-16
### :sparkles: New Features
- [`7f2d617`](https://github.com/klikli-dev/occultism/commit/7f2d61747789f132786f3e26e7556551b7b46f70) - move remaining loot tables to datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`153bb7b`](https://github.com/klikli-dev/occultism/commit/153bb7b0491d58be77ed325b523bf1e262237d2b) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.21-1.132.2] - 2024-06-16
### :wrench: Chores
- [`1c7d2a6`](https://github.com/klikli-dev/occultism/commit/1c7d2a6b11880457692dc8ef25e696607142a314) - update github action *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.131.2] - 2024-06-11
### :bug: Bug Fixes
- [`9c576c5`](https://github.com/klikli-dev/occultism/commit/9c576c539e0a592077340465af1d39d1c043c4dc) - ritual interrupts right after stop *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.132.0] - 2024-06-09
### :sparkles: New Features
- [`76b7d73`](https://github.com/klikli-dev/occultism/commit/76b7d736d74f2cf71ddab91df0b9ba897dfa7c0f) - recipe datagen (manually merge [#1101](https://github.com/klikli-dev/occultism/pull/1101)) - thanks @GaeaKat *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b1494d2`](https://github.com/klikli-dev/occultism/commit/b1494d20d9c6adbdf8910426f7e368ab3f0ef0a0) - add remaining miner recipes to datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f0c6779`](https://github.com/klikli-dev/occultism/commit/f0c6779cb4f86a6a0d275275d9a3ff0340c1dc1d) - add remaining ritual recipes to datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.131.1] - 2024-06-09
### :sparkles: New Features
- [`6ec5987`](https://github.com/klikli-dev/occultism/commit/6ec598775e3bddc97e431b79b0a1f520c559384c) - **translations**: New Crowdin updates *(PR [#1115](https://github.com/klikli-dev/occultism/pull/1115) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.131.0] - 2024-06-09
### :sparkles: New Features
- [`c64ae04`](https://github.com/klikli-dev/occultism/commit/c64ae0429556685ebbf317586b2b13430acb3ca6) - add max tier to crushing recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a28d6dc`](https://github.com/klikli-dev/occultism/commit/a28d6dc44a2b8a82d115180d18b3c5bb15f29a0c) - allow golden bowl automation - start ritual on item insert via capability *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`90e69d6`](https://github.com/klikli-dev/occultism/commit/90e69d68125b9b38ec859c7a2cdee0cf1307aa69) - add ritual automation page to dictionary of spirits *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`da095be`](https://github.com/klikli-dev/occultism/commit/da095bef7fa38e6767bfc64d068e16301bd80df7) - add redstone signal to golden bowl *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.130.0] - 2024-06-08
### :sparkles: New Features
- [`f9315b8`](https://github.com/klikli-dev/occultism/commit/f9315b8ba639bf5ddc14628b7609eaf8ab87783f) - improve tag QoL *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.6-1.129.0] - 2024-06-08
### :sparkles: New Features
- [`28a91a6`](https://github.com/klikli-dev/occultism/commit/28a91a604238e1bf7ad595691010b341ba49ea52) - update to 1.20.6 *(PR [#1123](https://github.com/klikli-dev/occultism/pull/1123) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.126.0] - 2024-05-13
### :sparkles: New Features
- [`dc08624`](https://github.com/klikli-dev/occultism/commit/dc08624e3fe1cf6a98ea711ae2cf364bafba49dc) - remove requirement for sponge from elder guardian ritual *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.125.1] - 2024-04-21
### :bug: Bug Fixes
- [`2dae171`](https://github.com/klikli-dev/occultism/commit/2dae171c563f3a091078baa0e646e0a9466e5491) - add crushing recipe catalysts ([#1116](https://github.com/klikli-dev/occultism/pull/1116)) - thanks @GaeaKat *(commit by [@GaeaKat](https://github.com/GaeaKat))*


## [release/v1.20.4-1.125.0] - 2024-04-11
### :sparkles: New Features
- [`4e95537`](https://github.com/klikli-dev/occultism/commit/4e9553774ec588797308555aedc439f994148f2f) - rotatable bowls *(PR [#1111](https://github.com/klikli-dev/occultism/pull/1111) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.124.4] - 2024-04-10
### :bug: Bug Fixes
- [`dde3284`](https://github.com/klikli-dev/occultism/commit/dde32847cfb44ed0f1e3d2dd6b2ed07f50dd7b4b) - re-add djini miner to ores tag, fixes [#1107](https://github.com/klikli-dev/occultism/pull/1107) *(PR [#1108](https://github.com/klikli-dev/occultism/pull/1108) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.124.3] - 2024-03-31
### :bug: Bug Fixes
- [`89797fd`](https://github.com/klikli-dev/occultism/commit/89797fdb192d83f5357432528fb79fc48b847c73) - add books to Books tag *(PR [#1105](https://github.com/klikli-dev/occultism/pull/1105) by [@GaeaKat](https://github.com/GaeaKat))*


## [release/v1.20.4-1.124.2] - 2024-03-31
### :bug: Bug Fixes
- [`faaad40`](https://github.com/klikli-dev/occultism/commit/faaad40976bf6d36ac37d9a422a5eaa0be91b765) - spirit campfire cooking *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.124.1] - 2024-03-31
### :bug: Bug Fixes
- [`9a5adbe`](https://github.com/klikli-dev/occultism/commit/9a5adbef7b6c5a870f35d3a6509f5e820caa15f2) - book of calling sometimes using offhand item *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.124.0] - 2024-03-31
### :bug: Bug Fixes
- [`655c65d`](https://github.com/klikli-dev/occultism/commit/655c65d5c189a4f65a03f82a755b36afa49051cc) - prevent mode from being null in certain edge cases *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.123.1] - 2024-03-30
### :bug: Bug Fixes
- [`eb45ea7`](https://github.com/klikli-dev/occultism/commit/eb45ea77d3c364931744810f6191ca3151c20317) - remove Recipe tree from miner recipes and adds chance to miner recipes *(PR [#1096](https://github.com/klikli-dev/occultism/pull/1096) by [@klikli-dev](https://github.com/klikli-dev))*
- [`a608359`](https://github.com/klikli-dev/occultism/commit/a60835934b42d4c2a2b1a20d73ddac8e5910a9d9) - fix Miner recipe handling in EMI *(PR [#1099](https://github.com/klikli-dev/occultism/pull/1099) by [@GaeaKat](https://github.com/GaeaKat))*
- [`34b7726`](https://github.com/klikli-dev/occultism/commit/34b7726512a491f14419ec060456ebcac25fbf48) - merge error causing regression on conditional recipe loading *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.123.0] - 2024-03-17
### :sparkles: New Features
- [`82f5c8a`](https://github.com/klikli-dev/occultism/commit/82f5c8af0f820cff0dc5d571613668ee35974a59) - add EMI to 1.20.4 ([#1091](https://github.com/klikli-dev/occultism/pull/1091)) - thanks @GaeaKat *(commit by [@GaeaKat](https://github.com/GaeaKat))*
- [`da1ff3d`](https://github.com/klikli-dev/occultism/commit/da1ff3df1a9cb02604fabd190910a7c3a4db96b4) - New Crowdin updates *(PR [#1036](https://github.com/klikli-dev/occultism/pull/1036) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.122.1] - 2024-03-16
### :bug: Bug Fixes
- [`1102c55`](https://github.com/klikli-dev/occultism/commit/1102c55962e16db8480e0cae8d46b93d084c5208) - made candle tag no longer recursive. *(PR [#1089](https://github.com/klikli-dev/occultism/pull/1089) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.122.0] - 2024-03-16
### :sparkles: New Features
- [`8c664dc`](https://github.com/klikli-dev/occultism/commit/8c664dcf6d5f8c5688975f88287e436902cd3099) - move all tags to datagen *(PR [#1086](https://github.com/klikli-dev/occultism/pull/1086) by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`6145594`](https://github.com/klikli-dev/occultism/commit/6145594fecc41885c1614245932f822e0b1c676c) - made book work when right clicking thin air. *(PR [#1087](https://github.com/klikli-dev/occultism/pull/1087) by [@GaeaKat](https://github.com/GaeaKat))*


## [release/v1.20.4-1.121.4] - 2024-03-14
### :sparkles: New Features
- [`021dbe6`](https://github.com/klikli-dev/occultism/commit/021dbe61e820e99023ac0290e6df5cc17f623115) - move Forge Tags to datagen ([#1085](https://github.com/klikli-dev/occultism/pull/1085)) - thanks @GaeaKat *(commit by [@GaeaKat](https://github.com/GaeaKat))*


## [release/v1.20.4-1.121.3] - 2024-03-14
### :bug: Bug Fixes
- [`d372212`](https://github.com/klikli-dev/occultism/commit/d3722122d1a94ee6d621c2c5067c497f74f6d246) - patch out line of sight checks *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.121.2] - 2024-03-14
### :sparkles: New Features
- [`cca0437`](https://github.com/klikli-dev/occultism/commit/cca0437bf3878bd21d5ac3acdcdf453fa29debe7) - move Loot modifiers to datagen and modify to neoforge format *(PR [#1081](https://github.com/klikli-dev/occultism/pull/1081) by [@GaeaKat](https://github.com/GaeaKat))*


## [release/v1.20.4-1.121.1] - 2024-03-11
### :bug: Bug Fixes
- [`1ad71be`](https://github.com/klikli-dev/occultism/commit/1ad71be758208c0afa62d604a810ff232665838c) - fix use of registry to properly iterate over new jobs *(PR [#1077](https://github.com/klikli-dev/occultism/pull/1077) by [@GaeaKat](https://github.com/GaeaKat))*


## [release/v1.20.4-1.121.0] - 2024-03-11
### :sparkles: New Features
- [`28e43f2`](https://github.com/klikli-dev/occultism/commit/28e43f21b05e6aad8adba5dd61fdb45d96279852) - generalize job models for client ([#1074](https://github.com/klikli-dev/occultism/pull/1074)) - thanks @GaeaKat *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.120.1] - 2024-03-11
### :bug: Bug Fixes
- [`0d11adb`](https://github.com/klikli-dev/occultism/commit/0d11adb71d73b1b77bd6eeb027e16bf59037e129) - dictionary of spirits nbt sanitation not working *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.120.0] - 2024-03-07
### :sparkles: New Features
- [`8ab5910`](https://github.com/klikli-dev/occultism/commit/8ab59102b31a065981d13c48d0eca217839bc329) - Move ItemModes from an enum system to classes ([#1071](https://github.com/klikli-dev/occultism/pull/1071)) - thanks @GaeaKat! *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.119.0] - 2024-03-03
### :sparkles: New Features
- [`3a5ca48`](https://github.com/klikli-dev/occultism/commit/3a5ca48932cb2c443d8d7dfd024ad56eb93b7845) - add clientconfig.misc.disableSpiritFireSuccessSound *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.118.0] - 2024-03-03
### :sparkles: New Features
- [`d3ed5ac`](https://github.com/klikli-dev/occultism/commit/d3ed5ace6be419185b12230e78d0b767842238a3) - extend tooltip handler to allow additional namespaces *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`7c88b5e`](https://github.com/klikli-dev/occultism/commit/7c88b5e73debc39547fc21c341ae065274c75a49) - run datagen *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.117.0] - 2024-02-29
### :sparkles: New Features
- [`56de821`](https://github.com/klikli-dev/occultism/commit/56de82167fee1d07f74713d39df041dd1bb4e7a7) - update to work with modonomicon 1.60 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.116.2] - 2024-02-26
### :bug: Bug Fixes
- [`3abf567`](https://github.com/klikli-dev/occultism/commit/3abf567ab76020a8604228697d69e19af6b2bee0) - entirely remove raw_ores tags *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.116.0] - 2024-02-16
### :sparkles: New Features
- [`0d8844d`](https://github.com/klikli-dev/occultism/commit/0d8844d6d565bfca13c66f7c8e21d77b59c937a2) - disable spirit campfire damage *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.115.0] - 2024-02-14
### :sparkles: New Features
- [`bf327aa`](https://github.com/klikli-dev/occultism/commit/bf327aab2977d75ad4b47c2eceab64deaa5acd8c) - buff familiars *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`c7fa14b`](https://github.com/klikli-dev/occultism/commit/c7fa14b1aedcc84e8b95da4655d5a69b1530b418) - familiar rings (needs testing) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.114.1] - 2024-02-06
### :sparkles: New Features
- [`d2cf647`](https://github.com/klikli-dev/occultism/commit/d2cf6478e048415ce6b316d42836ff397733feeb) - Update 00_readme.md *(PR [#1052](https://github.com/klikli-dev/occultism/pull/1052) by [@AiDSl](https://github.com/AiDSl))*
- [`c992d09`](https://github.com/klikli-dev/occultism/commit/c992d096e2b62ed8ff8ce463b13d2483cbf771a2) - enable curios *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.114.0] - 2024-02-05
### :sparkles: New Features
- [`4e23dbd`](https://github.com/klikli-dev/occultism/commit/4e23dbd4d2d4b519cdbfe9e46b6610d9b9fc6e83) - Modify beaver recipe to avoid recipe conflict *(PR [#1051](https://github.com/klikli-dev/occultism/pull/1051) by [@Kevin-Marsh](https://github.com/Kevin-Marsh))*


## [release/v1.20.4-1.113.1] - 2024-01-31
### :sparkles: New Features
- [`6153ebe`](https://github.com/klikli-dev/occultism/commit/6153ebe761968ebb31fd97367d406f1ac79c3471) - switch to new neo compostables system *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`5c24986`](https://github.com/klikli-dev/occultism/commit/5c24986b72e86259a5d7037af781de122c5d4015) - adapt editbox usage to work like in anvilscreen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ceb7acb`](https://github.com/klikli-dev/occultism/commit/ceb7acb717e890339ce484dd39ca77a7c8f9d9b6) - listen to mouse clicked pre event to handle jei vs search bar focus *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e1a2bcb`](https://github.com/klikli-dev/occultism/commit/e1a2bcbcab38a67e5131dcad72c12d24db75bb93) - add cache invalidation *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`d4fe87e`](https://github.com/klikli-dev/occultism/commit/d4fe87e744cddc5f69a695dbb82fdc0c16fb8500) - divergences to 1.20.4 *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`80eb2a8`](https://github.com/klikli-dev/occultism/commit/80eb2a86b8d31fd569858a2f287c4999d6c12105) - reset to neo version where effects did not crash yet *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.113.0] - 2024-01-25
### :sparkles: New Features
- [`f295c7a`](https://github.com/klikli-dev/occultism/commit/f295c7a7a0ba5c7298c51dd8a46e19e62dd16500) - increase foliot size slightly *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`47952c8`](https://github.com/klikli-dev/occultism/commit/47952c87e13c1d849d095115fa4ac2853c2b6d01) - rename fishs.json to fish.json *(PR [#1043](https://github.com/klikli-dev/occultism/pull/1043) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
- [`78b0dde`](https://github.com/klikli-dev/occultism/commit/78b0dde133fe82a68bf4c501b81a20b7593a9268) - add additional storage controller gui cache refresh case *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.112.2] - 2024-01-24
### :bug: Bug Fixes
- [`a900005`](https://github.com/klikli-dev/occultism/commit/a90000566b13877a6d2eadbb38e401d6fde7966f) - janitor gui *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.112.1] - 2024-01-24
### :bug: Bug Fixes
- [`fbdc276`](https://github.com/klikli-dev/occultism/commit/fbdc2766a4a84f65571fadf28becd8994bea716d) - spirit campfire provides light even when off *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.112.0] - 2024-01-23
### :sparkles: New Features
- [`31d42b8`](https://github.com/klikli-dev/occultism/commit/31d42b8b1437cfae2bb78e18664b853c9e336409) - enable category buttons for sub-categories *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`d7f8b03`](https://github.com/klikli-dev/occultism/commit/d7f8b03dfcbf917c19642d7cf784566ad326588c) - crushers do not show the ore they are crushing *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.111.0] - 2024-01-22
### :sparkles: New Features
- [`2673220`](https://github.com/klikli-dev/occultism/commit/26732206a03b5f762a954bbf7468d217ef4d47f6) - add familiar resurrection *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1e6f955`](https://github.com/klikli-dev/occultism/commit/1e6f9557969e1b58d485d937389bd2a658f4c0bd) - optimize textures *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`b9ade3f`](https://github.com/klikli-dev/occultism/commit/b9ade3ffbfe1e8c1004ea7fb054635df3ab318ef) - sheep tallow drop *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.110.0] - 2024-01-22
### :sparkles: New Features
- [`c40e4ca`](https://github.com/klikli-dev/occultism/commit/c40e4cadf0b340f31ae2646f713abd8a3a382f09) - add djinni models  - thank @FeellianSinger *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`965b3fd`](https://github.com/klikli-dev/occultism/commit/965b3fd704c78f8848e08b64e4a925fd73c00034) - add new foliot trader models - thank @FeellianSinger *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`22124cc`](https://github.com/klikli-dev/occultism/commit/22124cc078cc5f44f1c0c62ba75d4ca6d8f937f8) - add new marid model - thank @FeellianSinger *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`891c983`](https://github.com/klikli-dev/occultism/commit/891c983b2da4f5c5a3044ad59d227f5824b580a6) - model rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`e859d33`](https://github.com/klikli-dev/occultism/commit/e859d33eb1b25528da84cd043d7fc338adb16982) - update to latest neo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.109.0] - 2024-01-21
### :sparkles: New Features
- [`c1d2cfb`](https://github.com/klikli-dev/occultism/commit/c1d2cfbc6eb3d1e8211d3e178b7f02b7c0b8c004) - add storage controller page caching - may improve GUI FPS *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.108.1] - 2024-01-21
### :sparkles: New Features
- [`0e8ef2d`](https://github.com/klikli-dev/occultism/commit/0e8ef2d817f6fccd845e5c53f9a73c546f28745e) - new foliot models - thanks @FeellianSinger *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.108.0] - 2024-01-21
### :wrench: Chores
- [`cc9c29e`](https://github.com/klikli-dev/occultism/commit/cc9c29e80d6f2aa916e416f9666a462fb5d69713) - update to latest modonomicon *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.107.0] - 2024-01-21
### :sparkles: New Features
- [`b73195f`](https://github.com/klikli-dev/occultism/commit/b73195f61084fa2c7f3c853af80c94f9df6de0e9) - Warden and Hoglin Posses *(PR [#1037](https://github.com/klikli-dev/occultism/pull/1037) by [@klikli-dev](https://github.com/klikli-dev))*
- [`81b63b4`](https://github.com/klikli-dev/occultism/commit/81b63b42d6742691593495819ad1e0c4ea47e9a8) - let demonic partner set enemies on fire *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`5bbe87f`](https://github.com/klikli-dev/occultism/commit/5bbe87fd836da362b01260242c32689a536c20ae) - ritual start/stop messages for demonic partner *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`4d9cc1e`](https://github.com/klikli-dev/occultism/commit/4d9cc1e06db7cc43d6d1ce78b715dd713b870e46) - mention that a demonic partner is not a familiar *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.105.0] - 2024-01-20
### :sparkles: New Features
- [`5c37e0f`](https://github.com/klikli-dev/occultism/commit/5c37e0f1d3f747644bc3a0e51900af5e991f1dc2) - add demonic partner *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`f3ed14b`](https://github.com/klikli-dev/occultism/commit/f3ed14ba52f95c12dbe954ffaffbe941a76d5f07) - beholder size *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0205c01`](https://github.com/klikli-dev/occultism/commit/0205c01e7f75744791587b6586e31b8046809b85) - crashes due to recipe codec null handling *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.104.1] - 2024-01-20
### :bug: Bug Fixes
- [`a64834c`](https://github.com/klikli-dev/occultism/commit/a64834c8d24ad521618c3f1816899e13fe573841) - jei integratgion *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.4-1.104.0] - 2024-01-19
### :sparkles: New Features
- [`5458cfd`](https://github.com/klikli-dev/occultism/commit/5458cfd4f680f7e1304167256708eadbce4884b1) - update to 1.20.4 *(PR [#1035](https://github.com/klikli-dev/occultism/pull/1035) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.104.1] - 2024-01-16
### :bug: Bug Fixes
- [`56521a1`](https://github.com/klikli-dev/occultism/commit/56521a1894dc11a7863410ecf4c9b11b8f164fc4) - items being able to be transferred into the Golden Sacrificial Bowl ([#1031](https://github.com/klikli-dev/occultism/pull/1031)) - thanks @irishgreencitrus *(commit by [@irishgreencitrus](https://github.com/irishgreencitrus))*

### :wrench: Chores
- [`b1f536a`](https://github.com/klikli-dev/occultism/commit/b1f536a4f13f7f33e0f8fd228938a0baed38c578) - adjust publish action *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.104.0] - 2024-01-14
### :sparkles: New Features
- [`21dc235`](https://github.com/klikli-dev/occultism/commit/21dc235d2472f4756569bbf368aa63a7d30b2fb4) - make beholder float roughly at head level instead of just above ground *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`0557fce`](https://github.com/klikli-dev/occultism/commit/0557fce59fb4c3b8e9ccfa56186df06a3b574691) - remove modloader from dependencies, is handled via loader config *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.103.0] - 2024-01-13
### :sparkles: New Features
- [`a0f3915`](https://github.com/klikli-dev/occultism/commit/a0f39151363a499c1927832fb83e70c6d431845a) - add new afrit model - thanks @feellian *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`4bac8fc`](https://github.com/klikli-dev/occultism/commit/4bac8fcc852b5928ac2362a8b7ea0aaf660fa591) - cleanup for devil familiar *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.102.0] - 2024-01-13
### :sparkles: New Features
- [`6889f61`](https://github.com/klikli-dev/occultism/commit/6889f6118790624ea547dfb102db9d53a2c1a01a) - make devil familiar fire resistant *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e7bc2e4`](https://github.com/klikli-dev/occultism/commit/e7bc2e41a2193a729cb4673fc5dd36430a6c99c9) - make devil familiar set enemies on fire *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`7e73cf3`](https://github.com/klikli-dev/occultism/commit/7e73cf344fdc93cf672308c2df1af616daa6baac) - remove beholder step sound .. he has no legs! *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`9c95186`](https://github.com/klikli-dev/occultism/commit/9c95186d8cfe04ed302f301921ea24c1a2f7a7b2) - further clarify copyright on models *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.101.0] - 2024-01-12
### :sparkles: New Features
- [`67d7ca5`](https://github.com/klikli-dev/occultism/commit/67d7ca579caec688ab658af537ec02cc87183df7) - add new devil familiar model *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`420bc29`](https://github.com/klikli-dev/occultism/commit/420bc29db2874eabb35d6fa3163957a2f850571a) - update to new modonomicon *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c098880`](https://github.com/klikli-dev/occultism/commit/c098880db40f68dc884efdc57a148ede14b2d514) - new icon format *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c00dfa9`](https://github.com/klikli-dev/occultism/commit/c00dfa9cd645d4f11563f93e214d9f5923857863) - remove unneeded dependency *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.100.0] - 2024-01-03
### :sparkles: New Features
- [`895851d`](https://github.com/klikli-dev/occultism/commit/895851d307c370476d79fc345a8e5859974be8a9) - Add config option to unlink wormhole when destroyed *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.99.0] - 2024-01-01
### :sparkles: New Features
- [`088acec`](https://github.com/klikli-dev/occultism/commit/088acecd300e37c3af45d3075bda838672e2dc1a) - make lumberjack use (only) stable otherworld sapling to avoid confusions with recipe *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e03f145`](https://github.com/klikli-dev/occultism/commit/e03f1459853eff1ba133b48c5a31d6f167bdd807) - improve spirit trade documentation *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.98.0] - 2023-12-30
### :sparkles: New Features
- [`9518818`](https://github.com/klikli-dev/occultism/commit/9518818a10c00ba60fb105dd2a7313fbbd1fe492) - cache storage actuator search results for better performance *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.97.0] - 2023-12-26
### :sparkles: New Features
- [`97f438c`](https://github.com/klikli-dev/occultism/commit/97f438cd89d369000125975dadd03e72d3932851) - add divination troubleshooting page *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.96.0] - 2023-12-23
### :sparkles: New Features
- [`058807d`](https://github.com/klikli-dev/occultism/commit/058807df2a97855c9d6817769c5be84b39a3db4b) - make ritual recipe indenpendent of shapeless recipe *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.95.2] - 2023-12-21
### :bug: Bug Fixes
- [`9a2ef81`](https://github.com/klikli-dev/occultism/commit/9a2ef819ffb7842c5bba04f5c41f9a3c78b723df) - No more groves underwater *(PR [#1016](https://github.com/klikli-dev/occultism/pull/1016) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
- [`37741a7`](https://github.com/klikli-dev/occultism/commit/37741a731059111c09c223f57bb805c540a53544) - guard against [#1017](https://github.com/klikli-dev/occultism/pull/1017) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.95.1] - 2023-12-19
### :bug: Bug Fixes
- [`0685703`](https://github.com/klikli-dev/occultism/commit/0685703d354bc3ea22e016a66e86fc074bdc8fb5) - campfire tags *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.95.0] - 2023-12-17
### :sparkles: New Features
- [`b348472`](https://github.com/klikli-dev/occultism/commit/b348472b564e749965fc9ae15a927e6702c708ce) - add more tags to spirit campfire *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.94.1] - 2023-12-16
### :bug: Bug Fixes
- [`52a4cf4`](https://github.com/klikli-dev/occultism/commit/52a4cf4eb0016ef03e47618d429c3ac3aec771f3) - jei recipe transfer handler *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.94.0] - 2023-12-07
### :sparkles: New Features
- [`76d49f4`](https://github.com/klikli-dev/occultism/commit/76d49f49996f078c667e6905d24b6ad15df15172) - Possessed Update *(PR [#1008](https://github.com/klikli-dev/occultism/pull/1008) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.20.1-1.93.0] - 2023-12-07
### :sparkles: New Features
- [`b9de397`](https://github.com/klikli-dev/occultism/commit/b9de397cf27711dea73302a850a692ed97b709fc) - Book of Binding: Empty *(PR [#1005](https://github.com/klikli-dev/occultism/pull/1005) by [@Eqis-Edu](https://github.com/Eqis-Edu))*
  - :arrow_lower_right: *addresses issue [#1004](undefined) opened by [@leafreynolds](https://github.com/leafreynolds)*


## [release/v1.20.1-1.92.0] - 2023-11-28
### :bug: Bug Fixes
- [`38155ef`](https://github.com/klikli-dev/occultism/commit/38155ef3c812884e7f1546bf6065910863fc752a) - apostheosis occultism id typo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.91.0] - 2023-11-27
### :sparkles: New Features
- [`e14f076`](https://github.com/klikli-dev/occultism/commit/e14f0768834216b6bfd4822533b1460f143f3c1a) - The Raw Update *(PR [#1001](https://github.com/klikli-dev/occultism/pull/1001) by [@Eqis-Edu](https://github.com/Eqis-Edu))*


## [release/v1.20.1-1.90.0] - 2023-11-20
### :sparkles: New Features
- [`957bcbc`](https://github.com/klikli-dev/occultism/commit/957bcbc2453826dae9e5983ac21e0b5e4ca3167d) - control which nbt items send to client *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4695974`](https://github.com/klikli-dev/occultism/commit/469597439e20a1fc2dc852282dcf5ae99c19cc3d) - New translations en_us.json (Korean) *(PR [#987](https://github.com/klikli-dev/occultism/pull/987) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.89.1] - 2023-11-03
### :sparkles: New Features
- [`0694bb6`](https://github.com/klikli-dev/occultism/commit/0694bb6e88e018f51b01dd90cd14b97725d08401) - setup lang files for crowdin *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`6478bc0`](https://github.com/klikli-dev/occultism/commit/6478bc0107af80aa12e19ff9efe473055bb2530c) - New Crowdin updates *(PR [#986](https://github.com/klikli-dev/occultism/pull/986) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.89.0] - 2023-10-30
### :sparkles: New Features
- [`cca705e`](https://github.com/klikli-dev/occultism/commit/cca705ed4c3c0766644a6988479d4b9ec7862bb9) - add ores in ground tags *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`53b3eff`](https://github.com/klikli-dev/occultism/commit/53b3eff95be16d4ace23da63071efa320e4bd1d4) - adjust gem crushing balance to be more in line with metals value-wise *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.88.1] - 2023-09-29
### :bug: Bug Fixes
- [`36747a0`](https://github.com/klikli-dev/occultism/commit/36747a08243e57e3219a1001190744bb1c348209) - outdated link in ru_ru book translation *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.88.0] - 2023-09-25
### :sparkles: New Features
- [`5fbb617`](https://github.com/klikli-dev/occultism/commit/5fbb617e2a31c70cc75b57d6c9df574d28d9f75e) - colorblind mode for chalks (see occultism-client.toml) *(PR [#974](https://github.com/klikli-dev/occultism/pull/974) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.87.2] - 2023-09-05
### :bug: Bug Fixes
- [`c07a1b6`](https://github.com/klikli-dev/occultism/commit/c07a1b60e021de68fc41f033a525c78d98fc12c5) - dictionary of spirits wrongly shows that transporters start in blacklist mode *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.87.1] - 2023-09-03
### :bug: Bug Fixes
- [`59391f5`](https://github.com/klikli-dev/occultism/commit/59391f52ffaec0b03e47edb6bfbd01135ef2a7ef) - book not working in chinese due to outdated translation *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`d9a62f7`](https://github.com/klikli-dev/occultism/commit/d9a62f7ea2aa80824d441ca9827d7a56a5bc96ef) - update theurgy *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.87.0] - 2023-08-30
### :sparkles: New Features
- [`f475593`](https://github.com/klikli-dev/occultism/commit/f4755934fe9fdad3bdbb86ca79503f8206351c3b) - make tallow loot use entity tags *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.86.1] - 2023-08-26
### :bug: Bug Fixes
- [`6d49416`](https://github.com/klikli-dev/occultism/commit/6d49416bda2697385613156932f1a56d8eaca0c3) - crash when using divination rod with theurgy present *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.86.0] - 2023-08-21
### :sparkles: New Features
- [`8336322`](https://github.com/klikli-dev/occultism/commit/8336322637628d785b5c1a0df3ed2c7b8db4268b) - add step up and speed buff to deer *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`3cb4140`](https://github.com/klikli-dev/occultism/commit/3cb41404e741b6b924ee8f3025dedc73f520c494) - crushing sound does not fade with distance *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`edc2593`](https://github.com/klikli-dev/occultism/commit/edc2593227dc8652a3728418c6619ec87720b0ac) - delete double empty line *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.85.1] - 2023-08-12
### :bug: Bug Fixes
- [`1ed075a`](https://github.com/klikli-dev/occultism/commit/1ed075ab6245425b2ae30977faa4407fa4b8f7ce) - tag filter text not working for spirits *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f85c4fa`](https://github.com/klikli-dev/occultism/commit/f85c4fab1b128ef61e61b4d1103e94e7350bf1fa) - concurrent access crash for storage controller *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ccb74b1`](https://github.com/klikli-dev/occultism/commit/ccb74b1270c26ea780834c4af253e4495fbf165d) - in some cases players cannot open storage controller despite no one else being in it *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.85.0] - 2023-08-03
### :boom: BREAKING CHANGES
- due to [`5e251a6`](https://github.com/klikli-dev/occultism/commit/5e251a6e9d52349157e0fd9421d219504729d2f8) - add tag to replace config as soul gem entity deny list *(commit by [@klikli-dev](https://github.com/klikli-dev))*:

  add tag to replace config as soul gem entity deny list


### :sparkles: New Features
- [`5e251a6`](https://github.com/klikli-dev/occultism/commit/5e251a6e9d52349157e0fd9421d219504729d2f8) - add tag to replace config as soul gem entity deny list *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.84.0] - 2023-08-01
### :sparkles: New Features
- [`4c7fcc1`](https://github.com/klikli-dev/occultism/commit/4c7fcc1cfb32a986ff8fc8a7d662dac333748cbf) - improve render performane of selected block renderer *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`016e5ed`](https://github.com/klikli-dev/occultism/commit/016e5ed78ac764c7f3a760b1985dd4dc38232031) - allow disabling theurgy for testing *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.83.0] - 2023-07-31
### :bug: Bug Fixes
- [`e4be359`](https://github.com/klikli-dev/occultism/commit/e4be359d40af2733976cfef2578dc512678a6b40) - unsafe cast to worldgenrandom *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.82.0] - 2023-07-27
### :bug: Bug Fixes
- [`ed8fca0`](https://github.com/klikli-dev/occultism/commit/ed8fca0dbdc1d806e86876312adc75ad7937cc52) - lumberjack getting stuck *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.10] - 2023-07-27
### :sparkles: New Features
- [`7d1cb57`](https://github.com/klikli-dev/occultism/commit/7d1cb577799136d787fa57a8524fd0feaea74a57) - **api**: add getter for spirit isInitialized *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.9] - 2023-07-27
### :bug: Bug Fixes
- [`1d1fcab`](https://github.com/klikli-dev/occultism/commit/1d1fcab925492665052e270a1ff3b5228c14ecdb) - api method not public *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.8] - 2023-07-27
### :sparkles: New Features
- [`3910741`](https://github.com/klikli-dev/occultism/commit/3910741131d8db1f07fdc039b9e72b2f16f885b4) - add neoforge to mod platform list *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a221055`](https://github.com/klikli-dev/occultism/commit/a221055a7be67b110ba88f57b0e5c4f56d56108d) - add helpers for spirit item pick up to api *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.7] - 2023-07-26
### :sparkles: New Features
- [`0b8d441`](https://github.com/klikli-dev/occultism/commit/0b8d4410b055526484440729541e567ccfe6b443) - update theurgy and modo maven *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`c332d3a`](https://github.com/klikli-dev/occultism/commit/c332d3a7c7297889873b9961ce14ed1a3c6f20a4) - dictionary of spirits not opening due to theurgy book changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.6] - 2023-07-22
### :sparkles: New Features
- [`9f455fa`](https://github.com/klikli-dev/occultism/commit/9f455faee7b9c2ce0e51ab010d0476d0de0a0601) - simplify property replacing *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`945d1ee`](https://github.com/klikli-dev/occultism/commit/945d1ee354fb7af23a5e5760424b63301dc46c20) - publish sources to modrinth *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.5] - 2023-07-22
### :sparkles: New Features
- [`e8077f4`](https://github.com/klikli-dev/occultism/commit/e8077f4d49dedd3950dd958e545cc1e2d32ae537) - add maven (cloudsmith) publish *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.4] - 2023-07-20
### :sparkles: New Features
- [`98786bb`](https://github.com/klikli-dev/occultism/commit/98786bbed4c8d5a1f720c62238c7869baadce30f) - update to latest (multiloader) modonomicon *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.3] - 2023-07-19
### :bug: Bug Fixes
- [`b3f4833`](https://github.com/klikli-dev/occultism/commit/b3f48334ae259c3c71bb02549695f94de8868b86) - crash on entity super constructor *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4c2b451`](https://github.com/klikli-dev/occultism/commit/4c2b451f837e3592e68c2ebb3c12cfb269219d5e) - iesnium dust should not require tier 4 crusher *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.1] - 2023-07-12
### :bug: Bug Fixes
- [`7680852`](https://github.com/klikli-dev/occultism/commit/7680852f2856688b6e4fa365a0533d4b354f9920) - allow candle preview to rotate through all candles in tag *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.81.0] - 2023-07-08
### :sparkles: New Features
- [`e10ca84`](https://github.com/klikli-dev/occultism/commit/e10ca84fe5029226cfd2e766a23ef3413a12b7eb) - set recipes to return isSpecial -> true to avoid vanilla log warnings *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`f0bc7dc`](https://github.com/klikli-dev/occultism/commit/f0bc7dc997c3add52f113528eae304aad505b6db) - add all crusher tiers as catalyst in jei *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`d1e409f`](https://github.com/klikli-dev/occultism/commit/d1e409f79b898b800a470a3bfc6a8eb52be4d684) - update to 1.20.1 parchment mappings *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`9b7317f`](https://github.com/klikli-dev/occultism/commit/9b7317faec7f888e4af68a131f6def4df90f765e) - increase jei version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.80.12] - 2023-06-24
### :bug: Bug Fixes
- [`61c3b6a`](https://github.com/klikli-dev/occultism/commit/61c3b6a0e4e9a3262ab9b25f29a56f71801264b6) - advancement trigger on familiar summon *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.80.10] - 2023-06-21
### :bug: Bug Fixes
- [`c0621dc`](https://github.com/klikli-dev/occultism/commit/c0621dc889c0a33d9a07588d34d155b9414133ff) - soul gem always disallowing wither inrregardless of config *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`8ce7181`](https://github.com/klikli-dev/occultism/commit/8ce718171337702ac55e08a0e54615d17491df1d) - switch to new publish plugin that supports modrinth *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`03ed338`](https://github.com/klikli-dev/occultism/commit/03ed33815c54e43bec42b7cfffa60bb692997d5e) - update forge version *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.80.9] - 2023-06-16
### :sparkles: New Features
- [`aaedef4`](https://github.com/klikli-dev/occultism/commit/aaedef4ee1f4961d383dc0ac684f7c1a9c587d41) - start move to new modonomicon multilang supporting text gen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`43ec04b`](https://github.com/klikli-dev/occultism/commit/43ec04beeef0513c6bc4e3f8e63b21bfdc96e4af) - update to latest modonomicon lang api features *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.80.8] - 2023-06-14
### :sparkles: New Features
- [`e667526`](https://github.com/klikli-dev/occultism/commit/e6675260c8790c1fe643a627414c234a6ca3fdd4) - reenable AU integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`7139531`](https://github.com/klikli-dev/occultism/commit/713953107ae22e4f5b51ac9ec1b37b27ad70569f) - fix cf metadata *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20.1-1.80.7] - 2023-06-14
### :sparkles: New Features
- [`da77ba5`](https://github.com/klikli-dev/occultism/commit/da77ba53b8b11bbbd1609cc0ebe1cfc46060ca1f) - update to 1.20.1 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.80.6] - 2023-06-13
### :wrench: Chores
- [`34c7b40`](https://github.com/klikli-dev/occultism/commit/34c7b40a8512e154a58997767d29f013d761d1c7) - improve crafting matrix sync [#3](https://github.com/klikli-dev/occultism/pull/3) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.80.4] - 2023-06-13
### :bug: Bug Fixes
- [`1a17eaf`](https://github.com/klikli-dev/occultism/commit/1a17eaf47e81606ae8978d27cf7190ad94968e8e) - kubejs parse errors *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.80.3] - 2023-06-13
### :bug: Bug Fixes
- [`86295f0`](https://github.com/klikli-dev/occultism/commit/86295f02346badff43051130f72f700349182b0a) - chalk marks breaking on neighbor change *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`66aaa1f`](https://github.com/klikli-dev/occultism/commit/66aaa1fbe9632a06e2c76bc73e9fbea218c44d05) - dragon eyes aka floaty bits *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`48f314a`](https://github.com/klikli-dev/occultism/commit/48f314a167fb2618da3ccb01fda700c2c1ce5cdd) - improve crafting matrix sync *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e25e12e`](https://github.com/klikli-dev/occultism/commit/e25e12e7dc98c2a0b380fca2c3e9c3a1d38a327c) - improve crafting matrix sync [#2](https://github.com/klikli-dev/occultism/pull/2) *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.20-1.80.1] - 2023-06-12
### :sparkles: New Features
- [`fda4bbe`](https://github.com/klikli-dev/occultism/commit/fda4bbe9aac29a044e6fefce9f7af4706ddba95e) - upgrade to 1.20 *(PR [#929](https://github.com/klikli-dev/occultism/pull/929) by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`482fe6f`](https://github.com/klikli-dev/occultism/commit/482fe6f2fb85a5a4ccd561aa940dd1d052c75f20) - set CF changelog type to md *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.80.1] - 2023-06-04
### :sparkles: New Features
- [`b653f27`](https://github.com/klikli-dev/occultism/commit/b653f27d578caf77cec2252a3a2137c3ae50597b) - add more jei output context *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.80.0] - 2023-06-03
### :sparkles: New Features
- [`7ce71bd`](https://github.com/klikli-dev/occultism/commit/7ce71bd53c66fa9f0811469772e874155c16a4cd) - allow JEI to find summon ritual by drop *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`22de4f9`](https://github.com/klikli-dev/occultism/commit/22de4f9e4647ff0a68a94f2c88c14e9b3c96c0d3) - jei ritual recipe item to use render x/y position *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.79.0] - 2023-06-01
### :sparkles: New Features
- [`8b923ab`](https://github.com/klikli-dev/occultism/commit/8b923abd5cc66c303c31d25c7a551a93b39390da) - Multiline pentacle name rendering in JEI recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.78.2] - 2023-05-31
### :bug: Bug Fixes
- [`734cb33`](https://github.com/klikli-dev/occultism/commit/734cb33efb340b0188634fde32f0b2a43f2c98f7) - typo *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.78.1] - 2023-05-31
### :sparkles: New Features
- [`f54a7c3`](https://github.com/klikli-dev/occultism/commit/f54a7c3fc640fad640e504b6da28699ce0085f8b) - Update ru_ru.json *(PR [#921](https://github.com/klikli-dev/occultism/pull/921) by [@Heimdallr-1](https://github.com/Heimdallr-1))*
- [`998a2ff`](https://github.com/klikli-dev/occultism/commit/998a2ff29f2e663a3590eb251ab274a83aca6435) - Update zh_cn.json *(PR [#924](https://github.com/klikli-dev/occultism/pull/924) by [@Zoshsgahdnkc](https://github.com/Zoshsgahdnkc))*


## [release/v1.19.4-1.78.0] - 2023-05-04
### :sparkles: New Features
- [`4b80dca`](https://github.com/klikli-dev/occultism/commit/4b80dca80177b14e01f00a7f2f8a874c35d42726) - add calls to Forge's SpecialSpawn event *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`0a5e869`](https://github.com/klikli-dev/occultism/commit/0a5e86944fd27bf9ad586f9510420db3df959601) - update to new particle registration method *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`52e1bdb`](https://github.com/klikli-dev/occultism/commit/52e1bdb3b65cd7193834758acef32e84bea5100f) - stop using deprecated onUsingTick, instead use onUseTick *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.77.5] - 2023-05-03
### :bug: Bug Fixes
- [`eed5897`](https://github.com/klikli-dev/occultism/commit/eed5897ff344076ab7e37aac46b188abc2140f72) - crushing recipes on servers *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`ae34286`](https://github.com/klikli-dev/occultism/commit/ae3428669c4b66749b43b7c4d370bdbe05f40ad1) - update to latest jei *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2dd832a`](https://github.com/klikli-dev/occultism/commit/2dd832a1a0522a5bcdd87196166fe807a2f21444) - update crusher recipes readme to include ignore_crushing_multiplier *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.77.4] - 2023-04-28
### :bug: Bug Fixes
- [`324fbe3`](https://github.com/klikli-dev/occultism/commit/324fbe3c77879aadded184cb10d6c4acf4008ae5) - tag output crusher recipes showing no output (barrier item) *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`c259437`](https://github.com/klikli-dev/occultism/commit/c2594370aba85abbe71da1672ad39d68dccef5b2) - improve readability of familiar types for familiars with dark spawn eggs *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.77.3] - 2023-04-28
### :bug: Bug Fixes
- [`8b57d35`](https://github.com/klikli-dev/occultism/commit/8b57d3572d349156e1ac020e5938d69c74cb38b7) - tag string filtering *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.77.2] - 2023-04-27
### :bug: Bug Fixes
- [`53a5230`](https://github.com/klikli-dev/occultism/commit/53a5230b28ad969fc59c24608a44d73003e8a029) - familiar ring name initialization *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.77] - 2023-04-27
### :sparkles: New Features
- [`2b89655`](https://github.com/klikli-dev/occultism/commit/2b89655a110ab0b4a6a092fbc45c575752f6a4e3) - add default crushing recipes for various modded metals *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.76] - 2023-04-27
### :sparkles: New Features
- [`254dbe9`](https://github.com/klikli-dev/occultism/commit/254dbe97e56dfcb50e6f7ad76c8fc185be02fce6) - add forbidden arcanus ores to miner *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.75.3] - 2023-04-27
### :bug: Bug Fixes
- [`e7f4e3c`](https://github.com/klikli-dev/occultism/commit/e7f4e3c71d873cbf66315c11e0feccdea48366c5) - familiar ring initialization from familiarType nbt *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.75.2] - 2023-04-26
### :bug: Bug Fixes
- [`35e767f`](https://github.com/klikli-dev/occultism/commit/35e767fe65bcae4ada1a2798497cd240f7fb0ec7) - crash on familiar ring with no nbt *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.75.1] - 2023-04-26
### :bug: Bug Fixes
- [`79a8db0`](https://github.com/klikli-dev/occultism/commit/79a8db05d021356147cf9546254c0caaf3ba91a4) - mineshaft enchantement handling *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.75.0] - 2023-04-26
### :sparkles: New Features
- [`ea2252c`](https://github.com/klikli-dev/occultism/commit/ea2252c51c369b72b245658a36c73754bc407690) - update to new DatapackBuiltinEntriesProvider *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5a8657d`](https://github.com/klikli-dev/occultism/commit/5a8657d53d11cd57ea9b41c7188b5a59bd46b1c6) - add sync of familiar settings to client *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`55e03a7`](https://github.com/klikli-dev/occultism/commit/55e03a7ce9501b2712f4e990fc374c0024c45799) - enable showing familiar type in familiar ring tooltip *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8e4e6a8`](https://github.com/klikli-dev/occultism/commit/8e4e6a87438bb1f0df3d7da1461d014629ab20bf) - enable familiar rings to auto-initialize when spawned from nbt *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`051e362`](https://github.com/klikli-dev/occultism/commit/051e3624d3ca10c52e09db08d801022957213241) - handle unusing enchantment from evilcraft in mineshaft *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`e71cf77`](https://github.com/klikli-dev/occultism/commit/e71cf7782c080cc86c39d8342acdfd766279b756) - storage remote slot setup *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`5e61fe2`](https://github.com/klikli-dev/occultism/commit/5e61fe2c0336447adff213bf44ed7c03f411ab88) - setup use of JBR for better hotswap *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.4-1.74.0] - 2023-04-09
### :sparkles: New Features
- [`87a4aa4`](https://github.com/klikli-dev/occultism/commit/87a4aa4b651626e810447ca37aaa8575a5e99709) - enable JEI integration now that jei is updated *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`0d25af5`](https://github.com/klikli-dev/occultism/commit/0d25af5622104f429a26afe2c4a351f8a1d4a9c7) - update to latest modonomicon & update datagen accordingly *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`a2b4ebf`](https://github.com/klikli-dev/occultism/commit/a2b4ebf54aea3990ddb9c0ca8b2c0ab88084db10) - enable remaining dependencies *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1bd67a9`](https://github.com/klikli-dev/occultism/commit/1bd67a9d2520209c092e4889f79770ce7c8ed55d) - update packet splitting logic *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e29c320`](https://github.com/klikli-dev/occultism/commit/e29c320546e83133a5743820c6b8c28843b91de8) - update to 1.19.4 *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`08ae0d5`](https://github.com/klikli-dev/occultism/commit/08ae0d57cb98a6d18a851c0684b1a13b6b3ecaee) - some familiars cannot be healed with demon's dream fruit *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`8f2b124`](https://github.com/klikli-dev/occultism/commit/8f2b12447423bc879c8390ad58602c970ed7cd2d) - crash on insertGlobalPos null *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`eec78f7`](https://github.com/klikli-dev/occultism/commit/eec78f76b25281db235a72a42d11ae24255c6bdf) - update to 1.19.4 *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b6dcb26`](https://github.com/klikli-dev/occultism/commit/b6dcb26c0fa5e083f5f0d2b2764a3f7fe7072389) - update dependency versions *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`bc100be`](https://github.com/klikli-dev/occultism/commit/bc100be13a8824c3d1475eb8f1b4ce89c645bfbe) - disable currently unavailable dependencies *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e45eb03`](https://github.com/klikli-dev/occultism/commit/e45eb03a0bd657b3a5850c828513729be95a611e) - fix book provider *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`e4c23fe`](https://github.com/klikli-dev/occultism/commit/e4c23feb12a2f58c1bcf25be2a82ad14a6a71708) - work through update todos *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.73.0] - 2023-03-13
### :sparkles: New Features
- [`2585752`](https://github.com/klikli-dev/occultism/commit/2585752c02b2c1534b1dd6a48caf04f9ca8e94c9) - buff familiar health *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.72.1] - 2023-03-13
### :bug: Bug Fixes
- [`7065e94`](https://github.com/klikli-dev/occultism/commit/7065e941d35a449e8228939204c5e44032d841df) - time magic text *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.71.2] - 2023-03-12
### :bug: Bug Fixes
- [`06d2bf5`](https://github.com/klikli-dev/occultism/commit/06d2bf5a9221e63db76919ba66f8595febb0dcfd) - handle unbreakable items correctly in crafting *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`74ffa9a`](https://github.com/klikli-dev/occultism/commit/74ffa9aaab8106ef1baa51b97a8584565c8d6e6c) - add (disalbed) Mystical Agriculture dependency *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.71.1] - 2023-02-19
### :wrench: Chores
- [`fe937c2`](https://github.com/klikli-dev/occultism/commit/fe937c2f9333ae7f0511b42818b438f00d1cf962) - replace references to java.awt.Color with custom constants *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.70.0] - 2023-02-17
### :sparkles: New Features
- [`c1279c3`](https://github.com/klikli-dev/occultism/commit/c1279c3f79128de76ea20b68d7bc5be2ed782e50) - rework spirit name generation *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`a06546b`](https://github.com/klikli-dev/occultism/commit/a06546be3bd9a6290dcb90426eeef2f5d822eec3) - use java awt colors instead of raw color codes for better readability *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.69.1] - 2023-02-08
### :bug: Bug Fixes
- [`c55dd0c`](https://github.com/klikli-dev/occultism/commit/c55dd0c93320aa07045430e3273829eae343aa11) - miner recipes not working *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.69.0] - 2023-02-06
### :sparkles: New Features
- [`dc99d39`](https://github.com/klikli-dev/occultism/commit/dc99d395e0b11e5ec54d81c35ea017a67364f1b1) - support tag output in crushing recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`4383c40`](https://github.com/klikli-dev/occultism/commit/4383c40cda40cff5d35eac34f5ba9a44bd40d466) - improve Almost Unified integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`51ca5bf`](https://github.com/klikli-dev/occultism/commit/51ca5bfa70a16e7804beaf145b3521218622008d) - add ore crusher as jei catalyst for easier crushing recipe lookup *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3da9220`](https://github.com/klikli-dev/occultism/commit/3da9220776991aa5b2f3f6d2e89fb4a138cf4093) - add config option to display item tags on hover *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`3429376`](https://github.com/klikli-dev/occultism/commit/34293763565140728947a9ba81039d45b9db1eb3) - add recipe datagen for conditional crushing recipes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`7ebeb8d`](https://github.com/klikli-dev/occultism/commit/7ebeb8dd34dfd1e8b7c0893b9c1f5706b0278098) - enable almost unified integration on 1.19.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`04b4c2b`](https://github.com/klikli-dev/occultism/commit/04b4c2b980d117aa54d37440728840a109146974) - merge errors from upstream merge *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`515f0b6`](https://github.com/klikli-dev/occultism/commit/515f0b689ddcc8bde1ca4e98f55c32630714269d) - switch to new almostunified maven *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.68.0] - 2023-02-01
### :sparkles: New Features
- [`322ed0d`](https://github.com/klikli-dev/occultism/commit/322ed0de31c26f92fb3b8a07584642b739edb4a9) - use AlmostUnified preferred stack for miner recipes, if mod loaded *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.67.4] - 2023-02-01
### :bug: Bug Fixes
- [`05f9c79`](https://github.com/klikli-dev/occultism/commit/05f9c791e83e43e284838857fd6f1e248ba2e16b) - wobbly divination rod result rendering *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.67.3] - 2023-02-01
### :bug: Bug Fixes
- [`c0661e4`](https://github.com/klikli-dev/occultism/commit/c0661e40484c9b2f651a38687e9c37b83865e696) - properly close managed machine gui to ensure saving in all cases *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.67.2] - 2023-01-31
### :bug: Bug Fixes
- [`8bdfc9d`](https://github.com/klikli-dev/occultism/commit/8bdfc9d2a3219a88c302519a169ce71ec6e5f501) - Machine operator not saving extract position *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`1e4cf4a`](https://github.com/klikli-dev/occultism/commit/1e4cf4a391d81dcce1cfa9ca97172de92d2976c5) - fix jei maven comment *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.67.1] - 2023-01-30
### :sparkles: New Features
- [`e2dcd87`](https://github.com/klikli-dev/occultism/commit/e2dcd87c2c9e57667a223067923f3abaa8748eb6) - re-enable jei now that it is available on 1.19.3 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.67.0] - 2023-01-27
### :sparkles: New Features
- [`c0f7ca1`](https://github.com/klikli-dev/occultism/commit/c0f7ca165a3b1ce30c4718ad03954494dd014fcd) - allow crushing recipes to specify min_tier *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.66.2] - 2023-01-25
### :bug: Bug Fixes
- [`5fe8b5a`](https://github.com/klikli-dev/occultism/commit/5fe8b5a4a68532e56299a9ccb96e52f861a85c26) - Demon's Dream Seeds dropping while using Modded Shears *(PR [#882](https://github.com/klikli-dev/occultism/pull/882) by [@Kanzaji](https://github.com/Kanzaji))*


## [release/v1.19.3-1.66.1] - 2023-01-20
### :bug: Bug Fixes
- [`17db8be`](https://github.com/klikli-dev/occultism/commit/17db8be0d11557b408d015e6529a0bde4a2b4a46) - cf dependency settings *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`eaf7834`](https://github.com/klikli-dev/occultism/commit/eaf78348309f2c699c3eed75daafd8bedd69038b) - improve transporter docs regarding whitelist/blacklist *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ae85987`](https://github.com/klikli-dev/occultism/commit/ae85987383e33cbddf776c94c5143456775a78a7) - make machine manager a bit more stable by disabling line of sight check *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`681e953`](https://github.com/klikli-dev/occultism/commit/681e95373f36978db4b9a0ee4bd3be7bf104a40e) - make machine operator forget old extract block when setting new machine  *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.66.0] - 2023-01-14
### :sparkles: New Features
- [`046ecbc`](https://github.com/klikli-dev/occultism/commit/046ecbcb993faff76f9bb6c9845f0d43fa464508) - detect ritual start with no pentacle and send hint in chat *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.65.1] - 2023-01-08
### :bug: Bug Fixes
- [`25dfecd`](https://github.com/klikli-dev/occultism/commit/25dfecdd5ee176e62bcb1c430be50204a95d5efc) - wrong sacrifice in possess ghast ritual description *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.65.0] - 2023-01-05
### :sparkles: New Features
- [`1843b93`](https://github.com/klikli-dev/occultism/commit/1843b933b62a4e85d3793ef068f702602c85bd78) - prevent client side issues if storage controller has lots of nbt *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.64.0] - 2023-01-01
### :sparkles: New Features
- [`73c18c5`](https://github.com/klikli-dev/occultism/commit/73c18c582341576e6bac01e02d1ada3cbd58908e) - add theurgy integration *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`9c6f748`](https://github.com/klikli-dev/occultism/commit/9c6f7481593c7cbb1b1712904737e9c1c2641d71) - update theurgy to fix creative tab incompatibility *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`5c0e157`](https://github.com/klikli-dev/occultism/commit/5c0e157b025a47855ff89361a63d02448c07082f) - update in game docs for new rod behaviour *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.63.0] - 2022-12-29
### :wrench: Chores
- [`24871ba`](https://github.com/klikli-dev/occultism/commit/24871ba441e21eb42d97cd93a5c30b4ad689f4ba) - update to latest smartbrainlib *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.62.1] - 2022-12-28
### :bug: Bug Fixes
- [`ec22f64`](https://github.com/klikli-dev/occultism/commit/ec22f646e86f52e36615f648bca8aa05afb76a83) - invalid links in book translations - big thanks to Sahn[#1606](https://github.com/klikli-dev/occultism/pull/1606) *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`cf7d604`](https://github.com/klikli-dev/occultism/commit/cf7d60400a0402cafe66783da72198e84994d7dc) - remove invalid comment *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.62.0] - 2022-12-28
### :sparkles: New Features
- [`e60f38e`](https://github.com/klikli-dev/occultism/commit/e60f38e2e8bffa482ded0eb7bfbddd6ca33b2398) - make time rituals advance time into the next day, instead of resetting *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`82c5b85`](https://github.com/klikli-dev/occultism/commit/82c5b8534bec9b3882d35be98cf0853366c250b6) - make day/night changes smooth over 5 seconds *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.61.1] - 2022-12-28
### :bug: Bug Fixes
- [`56adaac`](https://github.com/klikli-dev/occultism/commit/56adaac5e77b444a245e1e5d9a3521192dc07fdd) - use correct config values for disabling time/weather rituals *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.61.0] - 2022-12-27
### :sparkles: New Features
- [`0b306d0`](https://github.com/klikli-dev/occultism/commit/0b306d013342b2b662403039b0e210e30440f936) - switch to upstream smartbrainlib *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`0b685df`](https://github.com/klikli-dev/occultism/commit/0b685df5f0120ce9229c93941ecfc5d91dc6bd92) - update workflow dep *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.60.2] - 2022-12-23
### :bug: Bug Fixes
- [`2c6f6dd`](https://github.com/klikli-dev/occultism/commit/2c6f6dd2a3c90a7128159f6240c27e2da1c2ea0b) - crash with Cthulhu head for headless familiar *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.60.1] - 2022-12-21
### :bug: Bug Fixes
- [`66d530d`](https://github.com/klikli-dev/occultism/commit/66d530dcd3cb975b724a1fa79a5270e6b82c41a6) - exclude lighted air from creative tab *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`14f102d`](https://github.com/klikli-dev/occultism/commit/14f102d6cb79671edc3b5388d023e3d125e3c21f) - otherworld trees *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`1d15f61`](https://github.com/klikli-dev/occultism/commit/1d15f61ad5d62b2fe425f0c84a0dc0543739c5e2) - crash after breaking change of geckolib in 4.0.2 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.60.0] - 2022-12-21
### :sparkles: New Features
- [`8d7e368`](https://github.com/klikli-dev/occultism/commit/8d7e368dbc027d0ee879c07b70ef9f8780706b97) - update past breaking changes in modonomicon 1.21.0 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.59.3] - 2022-12-21
### :sparkles: New Features
- [`1297c97`](https://github.com/klikli-dev/occultism/commit/1297c970bbb83469dce1df5531e6b3bd138c09cf) - show checkerboard as dictionary of spirits pentacle ground *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.59.2] - 2022-12-21
### :sparkles: New Features
- [`d9640c6`](https://github.com/klikli-dev/occultism/commit/d9640c6e83cab774e591ac696efbb9632c35d0cc) - add alternative divination rod render method from 1.45 *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.59.1] - 2022-12-20
### :sparkles: New Features
- [`a10c52d`](https://github.com/klikli-dev/occultism/commit/a10c52df6a22537113522fa9b8ece0ea43c18525) - improve lumberjack ingame docs *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.59.0] - 2022-12-20
### :sparkles: New Features
- [`c22aaee`](https://github.com/klikli-dev/occultism/commit/c22aaeec8b0cbf6a44ab303d61f8381482f2493a) - update to latest forge datagen changes for 44.0.37 *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`d6d0ec0`](https://github.com/klikli-dev/occultism/commit/d6d0ec09355357eea6f466ebff67a0eeda3fd920) - switch to using forgebrainlib *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`fe307f3`](https://github.com/klikli-dev/occultism/commit/fe307f33232cef047b6a4b71527a18e82ac8a3c5) - update to FBL with relocated package *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`2efcff7`](https://github.com/klikli-dev/occultism/commit/2efcff75b0f329c54dd61fa21280d3a8aeb2e448) - update forge and mappings *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`df5e3fb`](https://github.com/klikli-dev/occultism/commit/df5e3fb57ba3ba65a86d5a84baf2e5632c211447) - disable changelog for test builds *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.58.0] - 2022-12-19
### :sparkles: New Features
- [`126c3b4`](https://github.com/klikli-dev/occultism/commit/126c3b4d7ec481a115e79ebefd22fd899c80c1f3) - convert lumberjack to brains *(PR [#865](https://github.com/klikli-dev/occultism/pull/865) by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.57.4] - 2022-12-19
### :bug: Bug Fixes
- [`94d0524`](https://github.com/klikli-dev/occultism/commit/94d0524d16c6449bb1b550a6d5bad090b95e639a) - move block outline rendering to AFTER_PARTICLES  *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`9e97e8e`](https://github.com/klikli-dev/occultism/commit/9e97e8e96f696fdbf6fdca0089bd336748acb638) - remove patchouli required dep from cf upload metadata *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.57.3] - 2022-12-16
### :bug: Bug Fixes
- [`38f441a`](https://github.com/klikli-dev/occultism/commit/38f441ab203eb57f680d7f307b47a3771528b7eb) - armor handling for unbound afrit *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.57.2] - 2022-12-15
### :sparkles: New Features
- [`04f9a25`](https://github.com/klikli-dev/occultism/commit/04f9a25cd402bc06045628a64fc78ef8befef1ea) - datagen for worldgen *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`74dc89e`](https://github.com/klikli-dev/occultism/commit/74dc89edcbf862172b96da39c54dee7e048bad54) - add equipment slots to wild afrit *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :bug: Bug Fixes
- [`2d90404`](https://github.com/klikli-dev/occultism/commit/2d90404dc7fa367358c932c479657b15ddfdedca) - datagen compiler issues and biome modifier path *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`74e6844`](https://github.com/klikli-dev/occultism/commit/74e6844eed69d021c9134dd3041d687119af9d51) - remove overrides for no longer existing methods *(commit by [@klikli-dev](https://github.com/klikli-dev))*

### :wrench: Chores
- [`b56315d`](https://github.com/klikli-dev/occultism/commit/b56315d80325088b4b60ea8b529e8d5f00b8ee51) - update to latest forge *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`ec534e2`](https://github.com/klikli-dev/occultism/commit/ec534e2db2d00087f1a7107c1ec75e1d2424d193) - add includeGroups to maven mirrors to improve build speed *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.57.1] - 2022-12-14
### :bug: Bug Fixes
- [`a8551d0`](https://github.com/klikli-dev/occultism/commit/a8551d0418c8f27188a995e9c4888aeafa6dfe5e) - re-enable  NetworkHooks#getEntitySpawningPacket for thrown sword *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.57.0] - 2022-12-11
### :wrench: Chores
- [`8fdf670`](https://github.com/klikli-dev/occultism/commit/8fdf67011c280dbdc703f41b56b571ab9a71ac2e) - update forge and modonomicon version past breaking changes *(commit by [@klikli-dev](https://github.com/klikli-dev))*
- [`b69dedb`](https://github.com/klikli-dev/occultism/commit/b69dedb0bd2f1470f63f9a723fa795e8463ede07) - update minimum required modonomicon and forge  version  *(commit by [@klikli-dev](https://github.com/klikli-dev))*


## [release/v1.19.3-1.56.0] - 2022-12-11
### :sparkles: New Features
- [`06ca21c`](https://github.com/klikli-dev/occultism/commit/06ca21c2c57f116b38e003eeb86130b6b0cfe994) - update to 1.19.3 *(PR [#860](https://github.com/klikli-dev/occultism/pull/860) by [@klikli-dev](https://github.com/klikli-dev))*


[release/v1.19.3-1.56.0]: https://github.com/klikli-dev/occultism/compare/dummy/v1.19.3-0.0.0...release/v1.19.3-1.56.0
[release/v1.19.3-1.57.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.56.0...release/v1.19.3-1.57.0
[release/v1.19.3-1.57.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.57.0...release/v1.19.3-1.57.1
[release/v1.19.3-1.57.2]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.57.1...release/v1.19.3-1.57.2
[release/v1.19.3-1.57.3]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.57.2...release/v1.19.3-1.57.3
[release/v1.19.3-1.57.4]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.57.3...release/v1.19.3-1.57.4
[release/v1.19.3-1.58.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.57.4...release/v1.19.3-1.58.0
[release/v1.19.3-1.59.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.58.0...release/v1.19.3-1.59.0
[release/v1.19.3-1.59.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.59.0...release/v1.19.3-1.59.1
[release/v1.19.3-1.59.2]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.59.1...release/v1.19.3-1.59.2
[release/v1.19.3-1.59.3]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.59.2...release/v1.19.3-1.59.3
[release/v1.19.3-1.60.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.59.3...release/v1.19.3-1.60.0
[release/v1.19.3-1.60.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.60.0...release/v1.19.3-1.60.1
[release/v1.19.3-1.60.2]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.60.1...release/v1.19.3-1.60.2
[release/v1.19.3-1.61.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.60.2...release/v1.19.3-1.61.0
[release/v1.19.3-1.61.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.61.0...release/v1.19.3-1.61.1
[release/v1.19.3-1.62.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.61.1...release/v1.19.3-1.62.0
[release/v1.19.3-1.62.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.62.0...release/v1.19.3-1.62.1
[release/v1.19.3-1.63.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.62.1...release/v1.19.3-1.63.0
[release/v1.19.3-1.64.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.63.0...release/v1.19.3-1.64.0
[release/v1.19.3-1.65.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.64.0...release/v1.19.3-1.65.0
[release/v1.19.3-1.65.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.65.0...release/v1.19.3-1.65.1
[release/v1.19.3-1.66.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.65.1...release/v1.19.3-1.66.0
[release/v1.19.3-1.66.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.66.0...release/v1.19.3-1.66.1
[release/v1.19.3-1.66.2]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.66.1...release/v1.19.3-1.66.2
[release/v1.19.3-1.67.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.66.2...release/v1.19.3-1.67.0
[release/v1.19.3-1.67.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.67.0...release/v1.19.3-1.67.1
[release/v1.19.3-1.67.2]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.67.1...release/v1.19.3-1.67.2
[release/v1.19.3-1.67.3]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.67.2...release/v1.19.3-1.67.3
[release/v1.19.3-1.67.4]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.67.3...release/v1.19.3-1.67.4
[release/v1.19.3-1.68.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.67.4...release/v1.19.3-1.68.0
[release/v1.19.3-1.69.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.68.0...release/v1.19.3-1.69.0
[release/v1.19.3-1.69.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.69.0...release/v1.19.3-1.69.1
[release/v1.19.3-1.70.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.69.1...release/v1.19.3-1.70.0
[release/v1.19.3-1.71.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.71.0...release/v1.19.3-1.71.1
[release/v1.19.3-1.71.2]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.71.1...release/v1.19.3-1.71.2
[release/v1.19.3-1.72.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.72.0...release/v1.19.3-1.72.1
[release/v1.19.3-1.73.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.3-1.72.1...release/v1.19.3-1.73.0
[release/v1.19.4-1.74.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-0.0.0...release/v1.19.4-1.74.0
[release/v1.19.4-1.75.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.74.0...release/v1.19.4-1.75.0
[release/v1.19.4-1.75.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.75.0...release/v1.19.4-1.75.1
[release/v1.19.4-1.75.2]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.75.1...release/v1.19.4-1.75.2
[release/v1.19.4-1.75.3]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.75.2...release/v1.19.4-1.75.3
[release/v1.19.4-1.76]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.75.3...release/v1.19.4-1.76
[release/v1.19.4-1.77]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.76...release/v1.19.4-1.77
[release/v1.19.4-1.77.2]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.77...release/v1.19.4-1.77.2
[release/v1.19.4-1.77.3]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.77.2...release/v1.19.4-1.77.3
[release/v1.19.4-1.77.4]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.77.3...release/v1.19.4-1.77.4
[release/v1.19.4-1.77.5]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.77.4...release/v1.19.4-1.77.5
[release/v1.19.4-1.78.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.77.5...release/v1.19.4-1.78.0
[release/v1.19.4-1.78.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.78.0...release/v1.19.4-1.78.1
[release/v1.19.4-1.78.2]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.78.1...release/v1.19.4-1.78.2
[release/v1.19.4-1.79.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.78.2...release/v1.19.4-1.79.0
[release/v1.19.4-1.80.0]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.79.0...release/v1.19.4-1.80.0
[release/v1.19.4-1.80.1]: https://github.com/klikli-dev/occultism/compare/release/v1.19.4-1.80.0...release/v1.19.4-1.80.1
[release/v1.20-1.80.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20-0.0.0...release/v1.20-1.80.1
[release/v1.20-1.80.3]: https://github.com/klikli-dev/occultism/compare/release/v1.20-1.80.1...release/v1.20-1.80.3
[release/v1.20-1.80.4]: https://github.com/klikli-dev/occultism/compare/release/v1.20-1.80.3...release/v1.20-1.80.4
[release/v1.20-1.80.6]: https://github.com/klikli-dev/occultism/compare/release/v1.20-1.80.4...release/v1.20-1.80.6
[release/v1.20.1-1.80.7]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-0.0.0...release/v1.20.1-1.80.7
[release/v1.20.1-1.80.8]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.80.7...release/v1.20.1-1.80.8
[release/v1.20.1-1.80.9]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.80.8...release/v1.20.1-1.80.9
[release/v1.20.1-1.80.10]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.80.9...release/v1.20.1-1.80.10
[release/v1.20.1-1.80.12]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.80.10...release/v1.20.1-1.80.12
[release/v1.20.1-1.81.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.80.12...release/v1.20.1-1.81.0
[release/v1.20.1-1.81.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.0...release/v1.20.1-1.81.1
[release/v1.20.1-1.81.3]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.1...release/v1.20.1-1.81.3
[release/v1.20.1-1.81.4]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.3...release/v1.20.1-1.81.4
[release/v1.20.1-1.81.5]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.4...release/v1.20.1-1.81.5
[release/v1.20.1-1.81.6]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.5...release/v1.20.1-1.81.6
[release/v1.20.1-1.81.7]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.6...release/v1.20.1-1.81.7
[release/v1.20.1-1.81.8]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.7...release/v1.20.1-1.81.8
[release/v1.20.1-1.81.9]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.8...release/v1.20.1-1.81.9
[release/v1.20.1-1.81.10]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.9...release/v1.20.1-1.81.10
[release/v1.20.1-1.82.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.81.10...release/v1.20.1-1.82.0
[release/v1.20.1-1.83.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.82.0...release/v1.20.1-1.83.0
[release/v1.20.1-1.84.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.83.0...release/v1.20.1-1.84.0
[release/v1.20.1-1.85.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.84.0...release/v1.20.1-1.85.0
[release/v1.20.1-1.85.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.85.0...release/v1.20.1-1.85.1
[release/v1.20.1-1.86.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.85.1...release/v1.20.1-1.86.0
[release/v1.20.1-1.86.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.86.0...release/v1.20.1-1.86.1
[release/v1.20.1-1.87.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.86.1...release/v1.20.1-1.87.0
[release/v1.20.1-1.87.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.87.0...release/v1.20.1-1.87.1
[release/v1.20.1-1.87.2]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.87.1...release/v1.20.1-1.87.2
[release/v1.20.1-1.88.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.87.2...release/v1.20.1-1.88.0
[release/v1.20.1-1.88.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.88.0...release/v1.20.1-1.88.1
[release/v1.20.1-1.89.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.88.1...release/v1.20.1-1.89.0
[release/v1.20.1-1.89.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.89.0...release/v1.20.1-1.89.1
[release/v1.20.1-1.90.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.89.1...release/v1.20.1-1.90.0
[release/v1.20.1-1.91.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.90.0...release/v1.20.1-1.91.0
[release/v1.20.1-1.92.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.91.0...release/v1.20.1-1.92.0
[release/v1.20.1-1.93.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.92.0...release/v1.20.1-1.93.0
[release/v1.20.1-1.94.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.93.0...release/v1.20.1-1.94.0
[release/v1.20.1-1.94.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.94.0...release/v1.20.1-1.94.1
[release/v1.20.1-1.95.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.94.1...release/v1.20.1-1.95.0
[release/v1.20.1-1.95.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.95.0...release/v1.20.1-1.95.1
[release/v1.20.1-1.95.2]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.95.1...release/v1.20.1-1.95.2
[release/v1.20.1-1.96.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.95.2...release/v1.20.1-1.96.0
[release/v1.20.1-1.97.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.96.0...release/v1.20.1-1.97.0
[release/v1.20.1-1.98.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.97.0...release/v1.20.1-1.98.0
[release/v1.20.1-1.99.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.98.0...release/v1.20.1-1.99.0
[release/v1.20.1-1.100.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.99.0...release/v1.20.1-1.100.0
[release/v1.20.1-1.101.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.100.0...release/v1.20.1-1.101.0
[release/v1.20.1-1.102.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.101.0...release/v1.20.1-1.102.0
[release/v1.20.1-1.103.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.102.0...release/v1.20.1-1.103.0
[release/v1.20.1-1.104.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.103.0...release/v1.20.1-1.104.0
[release/v1.20.1-1.104.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.1-1.104.0...release/v1.20.1-1.104.1
[release/v1.20.4-1.104.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-0.0.0...release/v1.20.4-1.104.0
[release/v1.20.4-1.104.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.104.0...release/v1.20.4-1.104.1
[release/v1.20.4-1.105.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.104.1...release/v1.20.4-1.105.0
[release/v1.20.4-1.107.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.105.0...release/v1.20.4-1.107.0
[release/v1.20.4-1.108.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.107.0...release/v1.20.4-1.108.0
[release/v1.20.4-1.108.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.108.0...release/v1.20.4-1.108.1
[release/v1.20.4-1.109.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.108.1...release/v1.20.4-1.109.0
[release/v1.20.4-1.110.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.109.0...release/v1.20.4-1.110.0
[release/v1.20.4-1.111.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.110.0...release/v1.20.4-1.111.0
[release/v1.20.4-1.112.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.111.0...release/v1.20.4-1.112.0
[release/v1.20.4-1.112.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.112.0...release/v1.20.4-1.112.1
[release/v1.20.4-1.112.2]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.112.1...release/v1.20.4-1.112.2
[release/v1.20.4-1.113.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.112.2...release/v1.20.4-1.113.0
[release/v1.20.4-1.113.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.113.0...release/v1.20.4-1.113.1
[release/v1.20.4-1.114.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.113.1...release/v1.20.4-1.114.0
[release/v1.20.4-1.114.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.114.0...release/v1.20.4-1.114.1
[release/v1.20.4-1.115.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.114.1...release/v1.20.4-1.115.0
[release/v1.20.4-1.116.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.115.0...release/v1.20.4-1.116.0
[release/v1.20.4-1.116.2]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.116.0...release/v1.20.4-1.116.2
[release/v1.20.4-1.117.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.116.2...release/v1.20.4-1.117.0
[release/v1.20.4-1.118.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.117.0...release/v1.20.4-1.118.0
[release/v1.20.4-1.119.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.118.0...release/v1.20.4-1.119.0
[release/v1.20.4-1.120.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.119.0...release/v1.20.4-1.120.0
[release/v1.20.4-1.120.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.120.0...release/v1.20.4-1.120.1
[release/v1.20.4-1.121.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.120.1...release/v1.20.4-1.121.0
[release/v1.20.4-1.121.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.121.0...release/v1.20.4-1.121.1
[release/v1.20.4-1.121.2]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.121.1...release/v1.20.4-1.121.2
[release/v1.20.4-1.121.3]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.121.2...release/v1.20.4-1.121.3
[release/v1.20.4-1.121.4]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.121.3...release/v1.20.4-1.121.4
[release/v1.20.4-1.122.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.121.4...release/v1.20.4-1.122.0
[release/v1.20.4-1.122.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.122.0...release/v1.20.4-1.122.1
[release/v1.20.4-1.123.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.122.1...release/v1.20.4-1.123.0
[release/v1.20.4-1.123.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.123.0...release/v1.20.4-1.123.1
[release/v1.20.4-1.124.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.123.1...release/v1.20.4-1.124.0
[release/v1.20.4-1.124.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.124.0...release/v1.20.4-1.124.1
[release/v1.20.4-1.124.2]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.124.1...release/v1.20.4-1.124.2
[release/v1.20.4-1.124.3]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.124.2...release/v1.20.4-1.124.3
[release/v1.20.4-1.124.4]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.124.3...release/v1.20.4-1.124.4
[release/v1.20.4-1.125.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.124.4...release/v1.20.4-1.125.0
[release/v1.20.4-1.125.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.125.0...release/v1.20.4-1.125.1
[release/v1.20.4-1.126.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.4-1.125.1...release/v1.20.4-1.126.0
[release/v1.20.6-1.129.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.6-0.0.0...release/v1.20.6-1.129.0
[release/v1.20.6-1.130.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.6-1.129.0...release/v1.20.6-1.130.0
[release/v1.20.6-1.131.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.6-1.130.0...release/v1.20.6-1.131.0
[release/v1.20.6-1.131.1]: https://github.com/klikli-dev/occultism/compare/release/v1.20.6-1.131.0...release/v1.20.6-1.131.1
[release/v1.20.6-1.132.0]: https://github.com/klikli-dev/occultism/compare/release/v1.20.6-1.131.1...release/v1.20.6-1.132.0
[release/v1.20.6-1.131.2]: https://github.com/klikli-dev/occultism/compare/release/v1.20.6-1.132.0...release/v1.20.6-1.131.2
[release/v1.21-1.132.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.132.1...release/v1.21-1.132.2
[release/v1.21-1.132.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.132.2...release/v1.21-1.132.3
[release/v1.21-1.133.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.132.3...release/v1.21-1.133.0
[release/v1.21-1.133.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.133.0...release/v1.21-1.133.1
[release/v1.21-1.133.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.133.1...release/v1.21-1.133.2
[release/v1.21-1.133.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.133.2...release/v1.21-1.133.3
[release/v1.21-1.134.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.133.3...release/v1.21-1.134.0
[release/v1.21-1.134.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.134.0...release/v1.21-1.134.1
[release/v1.21-1.134.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.134.1...release/v1.21-1.134.2
[release/v1.21-1.134.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.134.2...release/v1.21-1.134.3
[release/v1.21-1.134.4]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.134.3...release/v1.21-1.134.4
[release/v1.21-1.134.5]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.134.4...release/v1.21-1.134.5
[release/v1.21-1.134.6]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.134.5...release/v1.21-1.134.6
[release/v1.21-1.134.7]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.134.6...release/v1.21-1.134.7
[release/v1.21-1.135.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.134.7...release/v1.21-1.135.0
[release/v1.21-1.135.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.135.0...release/v1.21-1.135.1
[release/v1.21-1.136.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.135.1...release/v1.21-1.136.0
[release/v1.21-1.136.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.136.0...release/v1.21-1.136.1
[release/v1.21-1.136.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.136.1...release/v1.21-1.136.2
[release/v1.21-1.136.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.136.2...release/v1.21-1.136.3
[release/v1.21-1.136.4]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.136.3...release/v1.21-1.136.4
[release/v1.21-1.136.5]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.136.4...release/v1.21-1.136.5
[release/v1.21-1.137.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.136.5...release/v1.21-1.137.0
[release/v1.21-1.137.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.137.0...release/v1.21-1.137.1
[release/v1.21-1.137.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.137.1...release/v1.21-1.137.2
[release/v1.21-1.137.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.137.2...release/v1.21-1.137.3
[release/v1.21-1.137.4]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.137.3...release/v1.21-1.137.4
[release/v1.21-1.138.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.137.4...release/v1.21-1.138.0
[release/v1.21-1.139.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.138.0...release/v1.21-1.139.0
[release/v1.21-1.139.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.139.0...release/v1.21-1.139.1
[release/v1.21-1.139.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.139.1...release/v1.21-1.139.2
[release/v1.21-1.139.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.139.2...release/v1.21-1.139.3
[release/v1.21-1.140.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.139.3...release/v1.21-1.140.0
[release/v1.21-1.141.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.140.0...release/v1.21-1.141.0
[release/v1.21-1.142.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.141.0...release/v1.21-1.142.0
[release/v1.21-1.142.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.142.0...release/v1.21-1.142.1
[release/v1.21-1.142.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.142.1...release/v1.21-1.142.2
[release/v1.21-1.143.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.142.2...release/v1.21-1.143.0
[release/v1.21-1.143.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.143.0...release/v1.21-1.143.1
[release/v1.21-1.143.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.143.1...release/v1.21-1.143.2
[release/v1.21-1.143.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.143.2...release/v1.21-1.143.3
[release/v1.21-1.143.4]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.143.3...release/v1.21-1.143.4
[release/v1.21-1.144.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.143.4...release/v1.21-1.144.0
[release/v1.21-1.144.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.144.0...release/v1.21-1.144.1
[release/v1.21-1.145.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.144.1...release/v1.21-1.145.0
[release/v1.21-1.145.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.145.0...release/v1.21-1.145.1
[release/v1.21-1.146.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.145.1...release/v1.21-1.146.0
[release/v1.21-1.146.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.146.0...release/v1.21-1.146.1
[release/v1.21-1.147.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.146.1...release/v1.21-1.147.0
[release/v1.21-1.147.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.147.0...release/v1.21-1.147.1
[release/v1.21-1.148.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.147.1...release/v1.21-1.148.0
[release/v1.21-1.148.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.148.0...release/v1.21-1.148.1
[release/v1.21-1.148.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.148.1...release/v1.21-1.148.2
[release/v1.21-1.149.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21-1.148.2...release/v1.21-1.149.0
[release/v1.21.1-1.150.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-0.0.0...release/v1.21.1-1.150.0
[release/v1.21.1-1.151.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.150.0...release/v1.21.1-1.151.0
[release/v1.21.1-1.151.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.151.0...release/v1.21.1-1.151.1
[release/v1.21.1-1.151.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.151.1...release/v1.21.1-1.151.2
[release/v1.21.1-1.151.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.151.2...release/v1.21.1-1.151.3
[release/v1.21.1-1.152.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.151.3...release/v1.21.1-1.152.0
[release/v1.21.1-1.153.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.152.0...release/v1.21.1-1.153.0
[release/v1.21.1-1.153.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.153.0...release/v1.21.1-1.153.1
[release/v1.21.1-1.153.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.153.1...release/v1.21.1-1.153.2
[release/v1.21.1-1.153.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.153.2...release/v1.21.1-1.153.3
[release/v1.21.1-1.153.4]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.153.3...release/v1.21.1-1.153.4
[release/v1.21.1-1.153.5]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.153.4...release/v1.21.1-1.153.5
[release/v1.21.1-1.154.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.153.6...release/v1.21.1-1.154.0
[release/v1.21.1-1.154.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.154.0...release/v1.21.1-1.154.1
[release/v1.21.1-1.155.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.154.1...release/v1.21.1-1.155.0
[release/v1.21.1-1.155.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.155.0...release/v1.21.1-1.155.1
[release/v1.21.1-1.156.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.155.1...release/v1.21.1-1.156.0
[release/v1.21.1-1.157.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.156.0...release/v1.21.1-1.157.0
[release/v1.21.1-1.157.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.157.0...release/v1.21.1-1.157.1
[release/v1.21.1-1.158.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.157.1...release/v1.21.1-1.158.0
[release/v1.21.1-1.159.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.158.0...release/v1.21.1-1.159.0
[release/v1.21.1-1.159.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.159.0...release/v1.21.1-1.159.1
[release/v1.21.1-1.159.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.159.2...release/v1.21.1-1.159.3
[release/v1.21.1-1.159.5]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.159.3...release/v1.21.1-1.159.5
[release/v1.21.1-1.159.6]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.159.5...release/v1.21.1-1.159.6
[release/v1.21.1-1.159.7]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.159.6...release/v1.21.1-1.159.7
[release/v1.21.1-1.160.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.159.7...release/v1.21.1-1.160.0
[release/v1.21.1-1.160.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.160.0...release/v1.21.1-1.160.1
[release/v1.21.1-1.161.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.160.1...release/v1.21.1-1.161.0
[release/v1.21.1-1.161.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.161.0...release/v1.21.1-1.161.1
[release/v1.21.1-1.161.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.161.1...release/v1.21.1-1.161.2
[release/v1.21.1-1.161.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.161.2...release/v1.21.1-1.161.3
[release/v1.21.1-1.161.4]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.161.3...release/v1.21.1-1.161.4
[release/v1.21.1-1.162.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.161.4...release/v1.21.1-1.162.0
[release/v1.21.1-1.163.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.162.0...release/v1.21.1-1.163.0
[release/v1.21.1-1.164.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.163.0...release/v1.21.1-1.164.0
[release/v1.21.1-1.165.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.164.0...release/v1.21.1-1.165.0
[release/v1.21.1-1.166.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.165.0...release/v1.21.1-1.166.0
[release/v1.21.1-1.166.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.166.0...release/v1.21.1-1.166.1
[release/v1.21.1-1.167.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.166.1...release/v1.21.1-1.167.0
[release/v1.21.1-1.168.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.167.0...release/v1.21.1-1.168.0
[release/v1.21.1-1.169.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.168.0...release/v1.21.1-1.169.0
[release/v1.21.1-1.170.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.169.0...release/v1.21.1-1.170.0
[release/v1.21.1-1.171.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.170.0...release/v1.21.1-1.171.0
[release/v1.21.1-1.171.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.171.0...release/v1.21.1-1.171.1
[release/v1.21.1-1.171.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.171.1...release/v1.21.1-1.171.2
[release/v1.21.1-1.172.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.171.2...release/v1.21.1-1.172.0
[release/v1.21.1-1.173.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.172.0...release/v1.21.1-1.173.0
[release/v1.21.1-1.173.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.173.0...release/v1.21.1-1.173.1
[release/v1.21.1-1.173.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.173.1...release/v1.21.1-1.173.2
[release/v1.21.1-1.173.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.173.2...release/v1.21.1-1.173.3
[release/v1.21.1-1.173.4]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.173.3...release/v1.21.1-1.173.4
[release/v1.21.1-1.174.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.173.4...release/v1.21.1-1.174.0
[release/v1.21.1-1.174.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.174.0...release/v1.21.1-1.174.1
[release/v1.21.1-1.175.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.174.2...release/v1.21.1-1.175.0
[release/v1.21.1-1.175.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.175.0...release/v1.21.1-1.175.1
[release/v1.21.1-1.175.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.175.1...release/v1.21.1-1.175.2
[release/v1.21.1-1.176.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.175.2...release/v1.21.1-1.176.0
[release/v1.21.1-1.177.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.177.0...release/v1.21.1-1.177.1
[release/v1.21.1-1.179.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.179.0...release/v1.21.1-1.179.1
[release/v1.21.1-1.179.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.179.1...release/v1.21.1-1.179.2
[release/v1.21.1-1.179.3]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.179.2...release/v1.21.1-1.179.3
[release/v1.21.1-1.180.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.179.3...release/v1.21.1-1.180.0
[release/v1.21.1-1.180.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.180.0...release/v1.21.1-1.180.1
[release/v1.21.1-1.181.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.180.1...release/v1.21.1-1.181.0
[release/v1.21.1-1.182.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.181.0...release/v1.21.1-1.182.0
[release/v1.21.1-1.183.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.182.0...release/v1.21.1-1.183.0
[release/v1.21.1-1.184.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.183.0...release/v1.21.1-1.184.0
[release/v1.21.1-1.185.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.184.0...release/v1.21.1-1.185.0
[release/v1.21.1-1.186.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.185.0...release/v1.21.1-1.186.0
[release/v1.21.1-1.187.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.186.0...release/v1.21.1-1.187.0
[release/v1.21.1-1.188.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.187.0...release/v1.21.1-1.188.0
[release/v1.21.1-1.189.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.188.0...release/v1.21.1-1.189.0
[release/v1.21.1-1.190.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.189.0...release/v1.21.1-1.190.0
[release/v1.21.1-1.190.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.190.0...release/v1.21.1-1.190.1
[release/v1.21.1-1.191.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.190.1...release/v1.21.1-1.191.0
[release/v1.21.1-1.192.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.191.0...release/v1.21.1-1.192.0
[release/v1.21.1-1.192.1]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.192.0...release/v1.21.1-1.192.1
[release/v1.21.1-1.192.2]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.192.1...release/v1.21.1-1.192.2
[release/v1.21.1-1.193.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.192.2...release/v1.21.1-1.193.0
[release/v1.21.1-1.194.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.193.0...release/v1.21.1-1.194.0
[release/v1.21.1-1.195.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.194.0...release/v1.21.1-1.195.0
[release/v1.21.1-1.196.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.195.0...release/v1.21.1-1.196.0
[release/v1.21.1-1.197.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.196.0...release/v1.21.1-1.197.0
[release/v1.21.1-1.198.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.197.0...release/v1.21.1-1.198.0
[release/v1.21.1-1.199.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.198.0...release/v1.21.1-1.199.0
[release/v1.21.1-1.200.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.199.0...release/v1.21.1-1.200.0
[release/v1.21.1-1.201.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.200.0...release/v1.21.1-1.201.0
[release/v1.21.1-1.202.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.201.0...release/v1.21.1-1.202.0
[release/v1.21.1-1.203.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.202.0...release/v1.21.1-1.203.0
[release/v1.21.1-1.204.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.203.0...release/v1.21.1-1.204.0
[release/v1.21.1-1.205.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.204.0...release/v1.21.1-1.205.0
[release/v1.21.1-1.206.0]: https://github.com/klikli-dev/occultism/compare/release/v1.21.1-1.205.0...release/v1.21.1-1.206.0
[release/v26.1-1.208.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1-0.0.0...release/v26.1-1.208.0
[release/v26.1-1.208.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1-1.208.0...release/v26.1-1.208.1
[release/v26.1-1.208.2]: https://github.com/klikli-dev/occultism/compare/release/v26.1-1.208.1...release/v26.1-1.208.2
[release/v26.1-1.209.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1-1.208.2...release/v26.1-1.209.0
[release/v26.1-1.210.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1-1.209.0...release/v26.1-1.210.0
[release/v26.1-1.210.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1-1.210.0...release/v26.1-1.210.1
[release/v26.1-1.210.2]: https://github.com/klikli-dev/occultism/compare/release/v26.1-1.210.1...release/v26.1-1.210.2
[release/v26.1-1.210.3]: https://github.com/klikli-dev/occultism/compare/release/v26.1-1.210.2...release/v26.1-1.210.3
[release/v26.1-1.210.4]: https://github.com/klikli-dev/occultism/compare/release/v26.1-1.210.3...release/v26.1-1.210.4
[release/v26.1-1.210.5]: https://github.com/klikli-dev/occultism/compare/release/v26.1-1.210.4...release/v26.1-1.210.5
[release/v26.1.2-1.211.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-0.0.0...release/v26.1.2-1.211.0
[release/v26.1.2-1.211.2]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.211.1...release/v26.1.2-1.211.2
[release/v26.1.2-1.211.3]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.211.2...release/v26.1.2-1.211.3
[release/v26.1.2-1.211.4]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.211.3...release/v26.1.2-1.211.4
[release/v26.1.2-1.212.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.211.4...release/v26.1.2-1.212.0
[release/v26.1.2-1.213.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.212.0...release/v26.1.2-1.213.0
[release/v26.1.2-1.214.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.213.0...release/v26.1.2-1.214.0
[release/v26.1.2-1.214.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.214.0...release/v26.1.2-1.214.1
[release/v26.1.2-1.215.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.214.1...release/v26.1.2-1.215.0
[release/v26.1.2-1.216.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.215.0...release/v26.1.2-1.216.0
[release/v26.1.2-1.216.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.216.0...release/v26.1.2-1.216.1
[release/v26.1.2-1.217.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.216.1...release/v26.1.2-1.217.0
[release/v26.1.2-1.218.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.217.0...release/v26.1.2-1.218.0
[release/v26.1.2-1.218.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.218.0...release/v26.1.2-1.218.1
[release/v26.1.2-1.218.2]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.218.1...release/v26.1.2-1.218.2
[release/v26.1.2-1.218.3]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.218.2...release/v26.1.2-1.218.3
[release/v26.1.2-1.218.4]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.218.3...release/v26.1.2-1.218.4
[release/v26.1.2-1.220.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.219.0...release/v26.1.2-1.220.0
[release/v26.1.2-1.221.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.220.0...release/v26.1.2-1.221.0
[release/v26.1.2-1.221.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.221.0...release/v26.1.2-1.221.1
[release/v26.1.2-1.222.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.221.2...release/v26.1.2-1.222.0
[release/v26.1.2-1.222.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.222.0...release/v26.1.2-1.222.1
[release/v26.1.2-1.223.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.222.1...release/v26.1.2-1.223.0
[release/v26.1.2-1.224.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.223.0...release/v26.1.2-1.224.0
[release/v26.1.2-1.225.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.224.0...release/v26.1.2-1.225.0
[release/v26.1.2-1.226.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.225.0...release/v26.1.2-1.226.0
[release/v26.1.2-1.227.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.226.0...release/v26.1.2-1.227.0
[release/v26.1.2-1.227.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.227.0...release/v26.1.2-1.227.1
[release/v26.1.2-1.228.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.227.1...release/v26.1.2-1.228.0
[release/v26.1.2-1.229.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.228.0...release/v26.1.2-1.229.0
[release/v26.1.2-1.229.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.229.0...release/v26.1.2-1.229.1
[release/v26.1.2-1.229.2]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.229.1...release/v26.1.2-1.229.2
[release/v26.1.2-1.229.3]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.229.2...release/v26.1.2-1.229.3
[release/v26.1.2-1.230.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.229.4...release/v26.1.2-1.230.0
[release/v26.1.2-1.230.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.230.0...release/v26.1.2-1.230.1
[release/v26.1.2-1.231.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.230.1...release/v26.1.2-1.231.0
[release/v26.1.2-1.232.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.231.0...release/v26.1.2-1.232.0
[release/v26.1.2-1.233.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.232.0...release/v26.1.2-1.233.0
[release/v26.1.2-1.234.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.233.0...release/v26.1.2-1.234.0
[release/v26.1.2-1.235.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.234.0...release/v26.1.2-1.235.0
[release/v26.1.2-1.237.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.236.0...release/v26.1.2-1.237.0
[release/v26.1.2-1.237.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.237.0...release/v26.1.2-1.237.1
[release/v26.1.2-1.238.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.237.1...release/v26.1.2-1.238.0
[release/v26.1.2-1.239.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.238.0...release/v26.1.2-1.239.0
[release/v26.1.2-1.239.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.239.0...release/v26.1.2-1.239.1
[release/v26.1.2-1.240.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.239.1...release/v26.1.2-1.240.0
[release/v26.1.2-1.240.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.240.0...release/v26.1.2-1.240.1
[release/v26.1.2-1.241.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.240.1...release/v26.1.2-1.241.0
[release/v26.1.2-1.242.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.241.0...release/v26.1.2-1.242.0
[release/v26.1.2-1.243.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.242.0...release/v26.1.2-1.243.0
[release/v26.1.2-1.244.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.243.0...release/v26.1.2-1.244.0
[release/v26.1.2-1.244.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.244.0...release/v26.1.2-1.244.1
[release/v26.1.2-1.245.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.244.1...release/v26.1.2-1.245.0
[release/v26.1.2-1.246.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.246.0...release/v26.1.2-1.246.1
[release/v26.1.2-1.247.0]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.246.1...release/v26.1.2-1.247.0
[release/v26.1.2-1.247.1]: https://github.com/klikli-dev/occultism/compare/release/v26.1.2-1.247.0...release/v26.1.2-1.247.1
[release/v26.2-1.247.1]: https://github.com/klikli-dev/occultism/compare/release/v26.2-0.0.0...release/v26.2-1.247.1
[release/v26.2-1.248.0]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.247.1...release/v26.2-1.248.0
[release/v26.2-1.249.0]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.248.0...release/v26.2-1.249.0
[release/v26.2-1.250.0]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.249.0...release/v26.2-1.250.0
[release/v26.2-1.251.0]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.250.0...release/v26.2-1.251.0
[release/v26.2-1.251.1]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.251.0...release/v26.2-1.251.1
[release/v26.2-1.252.0]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.251.1...release/v26.2-1.252.0
[release/v26.2-1.253.0]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.252.0...release/v26.2-1.253.0
[release/v26.2-1.253.1]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.253.0...release/v26.2-1.253.1
[release/v26.2-1.254.0]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.253.1...release/v26.2-1.254.0
[release/v26.2-1.255.0]: https://github.com/klikli-dev/occultism/compare/release/v26.2-1.254.0...release/v26.2-1.255.0
[release/v26.3-1.256.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-0.0.0...release/v26.3-1.256.0
[release/v26.3-1.257.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.256.0...release/v26.3-1.257.0
[release/v26.3-1.257.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.257.0...release/v26.3-1.257.1
[release/v26.3-1.258.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.257.1...release/v26.3-1.258.0
[release/v26.3-1.258.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.258.0...release/v26.3-1.258.1
[release/v26.3-1.259.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.258.1...release/v26.3-1.259.0
[release/v26.3-1.259.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.259.0...release/v26.3-1.259.1
[release/v26.3-1.260.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.259.1...release/v26.3-1.260.0
[release/v26.3-1.260.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.260.0...release/v26.3-1.260.1
[release/v26.3-1.260.2]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.260.1...release/v26.3-1.260.2
[release/v26.3-1.261.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.260.2...release/v26.3-1.261.0
[release/v26.3-1.261.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.261.0...release/v26.3-1.261.1
[release/v26.3-1.262.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.261.1...release/v26.3-1.262.0
[release/v26.3-1.263.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.262.0...release/v26.3-1.263.0
[release/v26.3-1.263.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.263.0...release/v26.3-1.263.1
[release/v26.3-1.263.2]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.263.1...release/v26.3-1.263.2
[release/v26.3-1.264.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.263.2...release/v26.3-1.264.0
[release/v26.3-1.264.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.264.0...release/v26.3-1.264.1
[release/v26.3-1.265.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.264.1...release/v26.3-1.265.0
[release/v26.3-1.266.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.265.0...release/v26.3-1.266.0
[release/v26.3-1.266.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.266.0...release/v26.3-1.266.1
[release/v26.3-1.267.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.266.1...release/v26.3-1.267.0
[release/v26.3-1.267.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.267.0...release/v26.3-1.267.1
[release/v26.3-1.268.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.267.1...release/v26.3-1.268.0
[release/v26.3-1.268.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.268.0...release/v26.3-1.268.1
[release/v26.3-1.269.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.268.1...release/v26.3-1.269.0
[release/v26.3-1.270.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.269.0...release/v26.3-1.270.0
[release/v26.3-1.270.2]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.270.0...release/v26.3-1.270.2
[release/v26.3-1.270.3]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.270.2...release/v26.3-1.270.3
[release/v26.3-1.270.4]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.270.3...release/v26.3-1.270.4
[release/v26.3-1.270.5]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.270.4...release/v26.3-1.270.5
[release/v26.3-1.271.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.270.5...release/v26.3-1.271.0
[release/v26.3-1.271.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.271.0...release/v26.3-1.271.1
[release/v26.3-1.272.0]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.271.1...release/v26.3-1.272.0
[release/v26.3-1.272.1]: https://github.com/klikli-dev/occultism/compare/release/v26.3-1.272.0...release/v26.3-1.272.1
[release/v26.4-1.272.1]: https://github.com/klikli-dev/occultism/compare/release/v26.4-0.0.0...release/v26.4-1.272.1
[release/v26.4-1.272.2]: https://github.com/klikli-dev/occultism/compare/release/v26.4-1.272.1...release/v26.4-1.272.2
[release/v26.4-1.272.3]: https://github.com/klikli-dev/occultism/compare/release/v26.4-1.272.2...release/v26.4-1.272.3
