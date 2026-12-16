---
hide:
  - toc
---
<div class="hero"><span class="eyebrow">METARPC / DEVELOPER GUIDES</span><h1>Trade copying.<br>Built with Java.</h1><p>From your first authenticated request to a monitored master–follower workflow. Clear examples, explicit sizing and practical recovery.</p><a class="md-button md-button--primary" href="quickstart/">Start building →</a> <a class="md-button" href="reference/">Explore the API</a><div class="hero-meta">TLS transport · Owner authentication · Demo-first validation</div></div>

<div class="grid cards" markdown>

- **01 · Connect with confidence**

    Understand keys, account IDs and transport before sending a request.

    [Authentication →](authentication.md)

- **02 · Control the lifecycle**

    Start once, inspect state, pause and clean up your test.

    [Copier lifecycle →](lifecycle.md)

- **03 · Make sizing explicit**

    Choose lot, balance or equity sizing and account for broker constraints.

    [Sizing and settings →](sizing.md)

- **04 · Diagnose the result**

    Separate network success from management success and broker execution.

    [Troubleshooting →](troubleshooting.md)

</div>

## Your first successful request

Requires JDK 11+ and Maven 3.8+. Install dependencies and run the read-only List example. Keep your key in `MRPC_API_KEY`.

```java
import pro.mrpc.copier.CopierService;
import pro.mrpc.copier.Models;
public class ListCopiers {
    public static void main(String[] args) {
        try (CopierService service = new CopierService("https://copy.mrpc.pro", System.getenv("MRPC_API_KEY"))) {
            Models.ListReply result = service.list();
            if (!result.ok) throw new IllegalStateException(result.error);
            for (Models.CopierSummary item : result.copiers) System.out.println(item.id + ": paused=" + item.paused);
        }
    }
}
```

[Full setup](quickstart.md) · [Testing guide](testing.md) · [All SDKs](sdks.md)

## Plan an MT4 or MT5 copier integration

[List your copiers with Java](https://mrpc.pro/sdks/java?lang=en&utm_source=github&utm_medium=referral&utm_campaign=sdk_docs_code&utm_content=javacopier_en#copier) to check API access before creating a copy relationship. The example only reads existing configurations.

<details>
<summary>Read-only example in 16 languages</summary>
<p>
<a lang="en" dir="auto" href="https://mrpc.pro/sdks/java?lang=en&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_en#copier">English</a> ·
<a lang="es" dir="auto" href="https://mrpc.pro/sdks/java?lang=es&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_es#copier">Español</a> ·
<a lang="pt" dir="auto" href="https://mrpc.pro/sdks/java?lang=pt&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_pt#copier">Português</a> ·
<a lang="fr" dir="auto" href="https://mrpc.pro/sdks/java?lang=fr&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_fr#copier">Français</a> ·
<a lang="ru" dir="auto" href="https://mrpc.pro/sdks/java?lang=ru&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_ru#copier">Русский</a> ·
<a lang="zh" dir="auto" href="https://mrpc.pro/sdks/java?lang=zh&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_zh#copier">中文</a> ·
<a lang="ja" dir="auto" href="https://mrpc.pro/sdks/java?lang=ja&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_ja#copier">日本語</a> ·
<a lang="ko" dir="auto" href="https://mrpc.pro/sdks/java?lang=ko&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_ko#copier">한국어</a> ·
<a lang="vi" dir="auto" href="https://mrpc.pro/sdks/java?lang=vi&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_vi#copier">Tiếng Việt</a> ·
<a lang="id" dir="auto" href="https://mrpc.pro/sdks/java?lang=id&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_id#copier">Bahasa Indonesia</a> ·
<a lang="th" dir="auto" href="https://mrpc.pro/sdks/java?lang=th&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_th#copier">ไทย</a> ·
<a lang="tr" dir="auto" href="https://mrpc.pro/sdks/java?lang=tr&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_tr#copier">Türkçe</a> ·
<a lang="ar" dir="auto" href="https://mrpc.pro/sdks/java?lang=ar&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_ar#copier">العربية</a> ·
<a lang="hi" dir="auto" href="https://mrpc.pro/sdks/java?lang=hi&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_hi#copier">हिन्दी</a> ·
<a lang="bn" dir="auto" href="https://mrpc.pro/sdks/java?lang=bn&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_bn#copier">বাংলা</a> ·
<a lang="ur" dir="auto" href="https://mrpc.pro/sdks/java?lang=ur&amp;utm_source=github&amp;utm_medium=referral&amp;utm_campaign=sdk_docs_code&amp;utm_content=javacopier_ur#copier">اردو</a>
</p>
</details>

Use these free resources before connecting disposable demo accounts:

- [Choose your setup and review service costs](https://mrpc.pro/start/copier?lang=en&utm_source=github&utm_medium=referral&utm_campaign=copier_sdk_setup_nov17&utm_content=javacopier_docs_setup) — compare the control-panel workflow with SDK integration. Hosted terminals and running copiers are billed separately, including on broker demo accounts.
- [Check follower lot sizing](https://mrpc.pro/tools/copier-sizing?lang=en&utm_source=github&utm_medium=referral&utm_campaign=copier_sdk_setup_nov17&utm_content=javacopier_docs_sizing) — preview requested volume and broker minimum/maximum/step conflicts. This is a worksheet, not a broker quote or a guarantee of equal financial risk.
- [Review symbol mapping](https://mrpc.pro/tools/symbol-mapping?lang=en&utm_source=github&utm_medium=referral&utm_campaign=copier_sdk_setup_nov17&utm_content=javacopier_docs_symbols) — compare symbol names, then verify the actual contract specifications with each broker before copying.
- [Work through the migration checklist](https://mrpc.pro/guides/copier-migration?lang=en&utm_source=github&utm_medium=referral&utm_campaign=copier_sdk_setup_nov17&utm_content=javacopier_docs_migration) — validate sizing, one demo opening and closing, pause/resume and rejection logs before moving an integration.

These tools do not place trades or connect your accounts. MetaRPC provides developer APIs and hosted software; we do not manage or invest customer funds. Use this SDK's quickstart and recipes for the actual API calls.

## Watch a real demo failure and recovery

[Copier troubleshooting video](https://mrpc.pro/tutorials/console/copier-troubleshooting?lang=en&utm_source=github&utm_medium=referral&utm_campaign=sdk_docs_video&utm_content=javacopier_en) follows an oversized follower request from its broker rejection through a corrected demo opening and closing. It demonstrates the control-panel workflow; the [lifecycle recipes](recipes.md), [sizing guide](sizing.md) and [error guide](troubleshooting.md) explain how to apply the checks in this SDK.

Use disposable demo accounts first. Hosted service usage is paid; consult [current pricing](https://mrpc.pro/?lang=en&utm_source=github&utm_medium=referral&utm_campaign=sdk_docs_pricing&utm_content=javacopier_en#pricing). A successful management response does not prove that a broker executed the copied trade.
