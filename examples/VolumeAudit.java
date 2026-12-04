import java.math.BigDecimal;

/** Offline worksheet only. Does not connect, configure a copier, or place trades. */
public final class VolumeAudit {
    enum Result {
        BASE_MATCH, BASE_MISMATCH, REVIEW_BASE_LIMITS, REVIEW_BASE_STEP,
        NO_FOLLOWER_VOLUME, REVIEW_OBSERVED_LIMITS, REVIEW_OBSERVED_STEP, INVALID_INPUT
    }

    private static BigDecimal decimal(String value) {
        if (value == null || !value.matches("[0-9]{1,18}(?:\\.[0-9]{1,18})?")) {
            throw new IllegalArgumentException("Use a plain nonnegative decimal string");
        }
        return new BigDecimal(value);
    }

    // This checks the unadjusted LotMultiplier base. Contract alignment, balance/
    // equity modes, normalization, partial fills and actual broker rules are outside scope.
    static Result audit(String master, String multiplier, String step,
                        String minimum, String maximum, String observed) {
        try {
            BigDecimal source = decimal(master), factor = decimal(multiplier);
            BigDecimal increment = decimal(step), low = decimal(minimum), high = decimal(maximum);
            BigDecimal actual = decimal(observed);
            if (source.signum() <= 0 || factor.signum() <= 0 || increment.signum() <= 0
                    || low.signum() <= 0 || high.compareTo(low) < 0) {
                return Result.INVALID_INPUT;
            }
            BigDecimal base = source.multiply(factor);
            if (base.compareTo(low) < 0 || base.compareTo(high) > 0) {
                return Result.REVIEW_BASE_LIMITS;
            }
            // A zero-based multiple-of-step worksheet, not an emulator of every broker.
            if (base.remainder(increment).signum() != 0) return Result.REVIEW_BASE_STEP;
            if (actual.signum() == 0) return Result.NO_FOLLOWER_VOLUME;
            if (actual.compareTo(low) < 0 || actual.compareTo(high) > 0) {
                return Result.REVIEW_OBSERVED_LIMITS;
            }
            if (actual.remainder(increment).signum() != 0) return Result.REVIEW_OBSERVED_STEP;
            return base.compareTo(actual) == 0 ? Result.BASE_MATCH : Result.BASE_MISMATCH;
        } catch (IllegalArgumentException ex) {
            return Result.INVALID_INPUT;
        }
    }

    private static void expect(Result expected, String... inputs) {
        Result result = audit(inputs[0], inputs[1], inputs[2], inputs[3], inputs[4], inputs[5]);
        if (result != expected) throw new AssertionError("Expected " + expected + ", got " + result);
    }

    private static void selfTest() {
        expect(Result.BASE_MATCH, "0.01", "3", "0.01", "0.01", "100", "0.0300");
        expect(Result.BASE_MATCH, "0.1", "0.2", "0.01", "0.01", "100", "0.02");
        expect(Result.BASE_MATCH, "100", "1", "0.01", "0.01", "100", "100.00");
        expect(Result.BASE_MISMATCH, "0.01", "3", "0.01", "0.01", "100", "0.04");
        expect(Result.REVIEW_BASE_STEP, "0.01", "1.5", "0.01", "0.01", "100", "0.02");
        expect(Result.REVIEW_BASE_LIMITS, "0.01", "0.5", "0.01", "0.01", "100", "0.01");
        expect(Result.REVIEW_BASE_LIMITS, "100", "2", "0.01", "0.01", "100", "100");
        expect(Result.NO_FOLLOWER_VOLUME, "0.01", "3", "0.01", "0.01", "100", "0");
        expect(Result.REVIEW_OBSERVED_LIMITS, "0.01", "3", "0.01", "0.01", "100", "101");
        expect(Result.REVIEW_OBSERVED_STEP, "0.01", "3", "0.01", "0.01", "100", "0.035");
        expect(Result.INVALID_INPUT, "0.01", "3", "0", "0.01", "100", "0.03");
        expect(Result.INVALID_INPUT, "0.01", "3", "0.01", "100", "0.01", "0.03");
        expect(Result.INVALID_INPUT, "0", "3", "0.01", "0.01", "100", "0.03");
        expect(Result.INVALID_INPUT, "0.01", "0", "0.01", "0.01", "100", "0.03");
        for (String bad : new String[]{"NaN", "Infinity", "-0.01", "1e-2", "0,01", " 0.01", "",
                "1234567890123456789", "0.1234567890123456789"}) {
            expect(Result.INVALID_INPUT, bad, "3", "0.01", "0.01", "100", "0.03");
        }
        System.out.println("23 offline checks passed; no API or broker calls.");
    }

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("--self-test")) {
            selfTest();
        } else if (args.length == 7 && args[0].equals("--check")) {
            Result result = audit(args[1], args[2], args[3], args[4], args[5], args[6]);
            System.out.println(result);
            if (result != Result.BASE_MATCH) System.exit(2);
        } else if (args.length == 0) {
            System.out.println("Exact decimals: " + audit("0.01", "3", "0.01", "0.01", "100", "0.0300"));
            System.out.println("Different volume: " + audit("0.01", "3", "0.01", "0.01", "100", "0.04"));
            System.out.println("Off-step base: " + audit("0.01", "1.5", "0.01", "0.01", "100", "0.02"));
            System.out.println("Below minimum: " + audit("0.01", "0.5", "0.01", "0.01", "100", "0.01"));
            System.out.println("No follower volume: " + audit("0.01", "3", "0.01", "0.01", "100", "0"));
            System.out.println("Offline worksheet only: a match does not prove execution or equal financial risk.");
        } else {
            System.err.println("Usage: java VolumeAudit.java [--self-test | --check master multiplier step min max observed]");
            System.exit(2);
        }
    }
}
