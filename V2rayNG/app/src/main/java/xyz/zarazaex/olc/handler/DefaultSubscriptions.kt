package xyz.zarazaex.olc.handler

import xyz.zarazaex.olc.dto.SubscriptionItem

/**
 * Встроенные группы подписок. Группа = одна подписка, у которой в поле url
 * несколько ссылок, разделённых переводом строки. Содержимое всех ссылок
 * объединяется при обновлении (см. AngConfigManager.updateConfigViaSub).
 */
object DefaultSubscriptions {
    const val URL_SEPARATOR = "\n"
    const val WHITELIST_NAME = "Белые списки"
    const val BLACKLIST_NAME = "Черные списки"
    private const val SEED_KEY = "default_sub_groups_hash"

    /** Подписки, в которых закреплён профиль «Автовыбор» (см. AutoSelectManager). */
    val AUTO_SELECT_NAMES: Set<String> = setOf(WHITELIST_NAME, BLACKLIST_NAME)

    /** Ссылки из старой встроенной базы: такие подписки удаляются при первом запуске. */
    private val LEGACY_URL_PREFIXES = listOf(
        "https://raw.githubusercontent.com/whoahaow/rjsxrd/",
        "https://key.zarazaex.xyz/sub",
    )

    private val GROUPS: List<Pair<String, List<String>>> = listOf(
        BLACKLIST_NAME to listOf(
            "https://gitlab.com/igareck/vpn-configs-for-russia/-/raw/main/BLACK_VLESS_RUS_mobile.txt",
            "https://gitlab.com/igareck/vpn-configs-for-russia/-/raw/main/BLACK_VLESS_RUS.txt",
            "https://gitlab.com/igareck/vpn-configs-for-russia/-/raw/main/BLACK_SS%2BAll_RUS.txt",
            "https://gitlab.com/igareck/vpn-configs-for-russia/-/raw/main/WHITE-SNI-RU-all.txt",
            "https://hub.mos.ru/rkp/sub-roskompozor/raw/main/bl",
            "https://hub.mos.ru/kfwl/auto/-/raw/main/fullbl",
            "https://sub.vlessfo.ru/vlessforu/working_configs.txt",
            "https://hub.mos.ru/akelladejavu/bunker/-/raw/main/BLACK_LIST.txt",
            "https://hub.mos.ru/akelladejavu/bunker/-/raw/main/BLACKxBUNKER.txt",
            "https://raw.githack.com/linspisokobhod/linspisokobhod.github.io/refs/heads/main/sub/WIFI.txt",
            "https://translate.yandex.ru/translate?url=https://raw.githubusercontent.com/Maskkost93/kizyak-vpn-4.0/refs/heads/main/kizyakbeta7.txt&lang=de-de",
            "https://p.kfwl.lol/h=e376baae52c1e33f/url/https://gate-v1.aska.not-a-projects.xyz/a-sb/djMsOTMzLDE3OTU4NDA0NTU.hZ1I3ONpTuC_MVzm2x1ELe1Ghfo1tH-xIWfbtNrQn2o",
            "https://ghfast.top/https://raw.githubusercontent.com/ANT1VEN0M/Bunker-Auto-Engine/main/sub/discord_b64.txt",
            "https://ghfast.top/https://raw.githubusercontent.com/ANT1VEN0M/Bunker-Auto-Engine/refs/heads/main/sub/youtube.txt",
            "https://ghfast.top/https://raw.githubusercontent.com/ANT1VEN0M/Bunker-Auto-Engine/refs/heads/main/sub/gold.txt",
            "https://ghfast.top/https://raw.githubusercontent.com/ANT1VEN0M/Bunker-Auto-Engine/refs/heads/main/sub/game.txt",
            "https://ghfast.top/https://raw.githubusercontent.com/ANT1VEN0M/Bunker-Auto-Engine/refs/heads/main/sub/fast.txt",
            "https://gist.githubusercontent.com/Diman331/8c868070c0b5a5ec0c7d94507717b67b/raw/subscription.txt",
            "https://ghfast.top/https://raw.githubusercontent.com/GooseDev72/netherite-parser/refs/heads/main/sub/default",
            "https://p.kfwl.lol/h=b5bd7fe2521508f1/url/https://tunpass.online/sub/internet?key=7640327309_79df3f680520",
            "https://p.kfwl.lol/h=b37796da2f452fd0/https://undead.warriorofblacksun.run/YGNGpjfU0bnU-7KL",
        ),
        WHITELIST_NAME to listOf(
            "https://translate.yandex.ru/translate?url=https://raw.githack.com/igareck/vpn-configs-for-russia/main/Vless-Reality-White-Lists-Rus-Mobile.txt&lang=de-de",
            "https://translate.yandex.ru/translate?url=https://raw.githack.com/igareck/vpn-configs-for-russia/main/WHITE-CIDR-RU-all.txt&lang=de-de",
            "https://translate.yandex.ru/translate?url=https://raw.githubusercontent.com/zieng2/wl/refs/heads/main/vless_lite.txt&lang=de-de",
            "https://translate.yandex.ru/translate?url=https://raw.githubusercontent.com/zieng2/wl/refs/heads/main/vless_universal.txt&lang=de-de",
            "https://hub.mos.ru/kfwl/auto/-/raw/main/wl",
            "https://hub.mos.ru/akelladejavu/bunker/-/raw/main/WHITExBUNKER.txt",
            "https://hub.mos.ru/akelladejavu/bunker/-/raw/main/WHITE_LIST.txt",
            "https://translate.yandex.ru/translate?url=https://raw.githack.com/ANT1VEN0M/Bunker-Auto-Engine/refs/heads/main/sub/bs.txt&lang=de-de",
            "https://translate.yandex.ru/translate?url=https://raw.githack.com/vessel-web/CoolSubs/refs/heads/main/Cool-White.txt&lang=de-de",
            "https://gitverse.ru/api/repos/bikinitw22/apelsintel/raw/branch/main/alive_plain_bs.txt",
            "https://translate.yandex.ru/translate?url=https://raw.githack.com/linspisokobhod/linspisokobhod.github.io/refs/heads/main/sub/LTE.txt&lang=de-de",
            "https://translate.yandex.ru/translate?url=https://raw.githubusercontent.com/ksenkovsolo/HardVPN-bypass-WhiteLists-/refs/heads/main/vpn-lte/WHITELIST-ALL.txt&lang=de-de",
            "https://translate.yandex.ru/translate?url=https://raw.githubusercontent.com/Andrejewild/bypass-whitelist-vpn/refs/heads/main/sub.txt&lang=de-de",
            "https://translate.yandex.ru/translate?url=https://raw.githubusercontent.com/aviamastersgh/vpn-free-russia/refs/heads/main/ru_configs.txt&lang=de-de",
            "https://translate.yandex.ru/translate?url=https://raw.githubusercontent.com/whoahaow/rjsxrd/refs/heads/main/githubmirror/bypass/bypass-all.txt&lang=de-de",
            "https://translate.yandex.ru/translate?url=https://raw.githubusercontent.com/hussaroff/lte-universal-checked/refs/heads/main/whitelist.txt&lang=de-de",
        ),
    )

    /** Пересоздаёт группы, если список ссылок в коде изменился. */
    fun seedIfNeeded() {
        val signature = GROUPS.toString().hashCode().toString()
        if (MmkvManager.decodeSettingsString(SEED_KEY) == signature) return

        val groupNames = GROUPS.map { it.first }.toSet()
        MmkvManager.decodeSubscriptions()
            .filter { sub ->
                sub.subscription.remarks in groupNames ||
                    LEGACY_URL_PREFIXES.any { sub.subscription.url.startsWith(it) }
            }
            .forEach { MmkvManager.removeSubscription(it.guid) }

        GROUPS.forEach { (name, urls) ->
            MmkvManager.encodeSubscription(
                "",
                SubscriptionItem(
                    remarks = name,
                    url = urls.joinToString(URL_SEPARATOR),
                    autoUpdate = true,
                )
            )
        }
        MmkvManager.encodeSettings(SEED_KEY, signature)
    }
}
