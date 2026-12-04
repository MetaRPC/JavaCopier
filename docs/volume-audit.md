# Audit copier volume with Java BigDecimal

Before interpreting a demo copier result, compare the requested sizing with the
observed follower volume. The standalone `examples/VolumeAudit.java` worksheet
uses decimal strings and `BigDecimal`, without SDK dependencies, credentials,
network calls or order placement. It runs with JDK 11+ on Windows, macOS and Linux.

```bash
java examples/VolumeAudit.java
java examples/VolumeAudit.java --self-test
java examples/VolumeAudit.java --check 0.01 3 0.01 0.01 100 0.0300
```

The six values after `--check` are master lots, multiplier, follower step, minimum,
maximum and observed follower lots. Obtain actual symbol constraints and results
from your broker/account; the default fixtures are synthetic, not recommended sizes.
The self-test checks 23 offline cases. `--check` exits 0 for `BASE_MATCH` and 2 for
all review/error categories. Output contains no account identifiers or credentials.

## Interpret the result narrowly

| Result | Meaning |
| --- | --- |
| `BASE_MATCH` | Observed lots equal the unadjusted LotMultiplier base and pass the supplied worksheet constraints. |
| `BASE_MISMATCH` | Both values fit the worksheet constraints but differ. Inspect the actual settings and execution. |
| `REVIEW_BASE_LIMITS` | Base lots are outside the supplied minimum/maximum. No clamping is performed. |
| `REVIEW_BASE_STEP` | Base lots are not an exact multiple of the supplied step. No rounding is performed. |
| `NO_FOLLOWER_VOLUME` | Observed volume is zero. This does not distinguish a rejection, pending execution or missing data. |
| `REVIEW_OBSERVED_LIMITS` / `REVIEW_OBSERVED_STEP` | The observed input conflicts with the supplied worksheet constraints. Verify both inputs. |
| `INVALID_INPUT` | Input is missing, invalid, too long, nonpositive where positivity is required, or limits are reversed. |

The worksheet assumes **LotMultiplier without contract-size adjustment** and
checks a zero-based multiple-of-step rule. It is not a broker or copier emulator.
Balance/equity sizing, contract alignment, currencies, normalization settings,
partial fills, margin and broker-specific acceptance require separate inspection.
If the base is 0.015 with a 0.01 step, silently rounding to 0.02 would change the
size. The worksheet instead asks for review. Do not enable force-minimum-lot to
make a test pass.

Use `new BigDecimal("0.01")`, not `new BigDecimal(0.01)`: the latter imports a
binary floating-point approximation. Compare numeric values with `compareTo`,
since `equals` also compares scale (`0.03` versus `0.0300`). The worksheet accepts
plain decimal strings only; it deliberately rejects commas, exponent notation,
whitespace, negative values and nonfinite numbers.

## Connect this check to demo evidence

A match does not prove copying succeeded or equal monetary risk. Keep the master
and follower tickets, symbol specifications and actual logs in your own private
test record. Check one demo opening and closing, requested/observed sizes,
pause/resume and a rejected or uncertain request. Never blindly repeat a trade
after a timeout. This worksheet performs none of those network operations.

See [position sizing](sizing.md), [trade logs](logs.md) and
[the demo checklist](testing.md). The [interactive sizing worksheet](https://mrpc.pro/tools/copier-sizing?lang=en&utm_source=github&utm_medium=referral&utm_campaign=java_volume_audit_dec03&utm_content=worksheet)
and [copier setup guide](https://mrpc.pro/start/copier?lang=en&utm_source=github&utm_medium=referral&utm_campaign=java_volume_audit_dec03&utm_content=setup)
provide the next steps. Hosted terminal usage and running copiers are billed
separately, including with broker demo accounts.
