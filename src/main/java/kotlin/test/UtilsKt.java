package kotlin.test;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a4\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0000\u001a4\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0000\u001a\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0000\u001a\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¨\u0006\u0011"}, d2 = {"checkAbsoluteTolerance", "", "absoluteTolerance", "", "checkDoublesAreEqual", "expected", "actual", "message", "", "shouldFail", "", "checkFloatsAreEqual", "", "messagePrefix", "overrideAsserter", "Lkotlin/test/Asserter;", "value", "kotlin-test"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class UtilsKt {
    private static final void checkAbsoluteTolerance(double d10) {
        if (d10 < 0.0d) {
            throw new IllegalArgumentException(("Illegal negative absolute tolerance <" + d10 + ">.").toString());
        }
        if (Double.isNaN(d10)) {
            throw new IllegalArgumentException(("Illegal NaN absolute tolerance <" + d10 + ">.").toString());
        }
    }

    public static final void checkDoublesAreEqual(final double d10, final double d11, final double d12, final String str, boolean z10) {
        checkAbsoluteTolerance(d12);
        AssertionsKt.getAsserter().assertTrue(new Function0<String>() { // from class: kotlin.test.UtilsKt.checkDoublesAreEqual.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return UtilsKt.messagePrefix(str) + "Expected <" + d10 + "> with absolute tolerance <" + d12 + ">, actual <" + d11 + ">.";
            }
        }, ((Double.doubleToLongBits(d10) > Double.doubleToLongBits(d11) ? 1 : (Double.doubleToLongBits(d10) == Double.doubleToLongBits(d11) ? 0 : -1)) == 0 || (Math.abs(d10 - d11) > d12 ? 1 : (Math.abs(d10 - d11) == d12 ? 0 : -1)) <= 0) != z10);
    }

    public static final void checkFloatsAreEqual(final float f10, final float f11, final float f12, final String str, boolean z10) {
        checkAbsoluteTolerance(f12);
        AssertionsKt.getAsserter().assertTrue(new Function0<String>() { // from class: kotlin.test.UtilsKt.checkFloatsAreEqual.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return UtilsKt.messagePrefix(str) + "Expected <" + f10 + "> with absolute tolerance <" + f12 + ">, actual <" + f11 + ">.";
            }
        }, (Float.floatToIntBits(f10) == Float.floatToIntBits(f11) || (Math.abs(f10 - f11) > f12 ? 1 : (Math.abs(f10 - f11) == f12 ? 0 : -1)) <= 0) != z10);
    }

    public static /* synthetic */ void checkFloatsAreEqual$default(float f10, float f11, float f12, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        checkFloatsAreEqual(f10, f11, f12, str, z10);
    }

    public static final String messagePrefix(String str) {
        if (str == null) {
            return "";
        }
        return str + ". ";
    }

    public static final Asserter overrideAsserter(Asserter asserter) {
        Asserter asserter2 = AssertionsKt.get_asserter();
        AssertionsKt.set_asserter(asserter);
        return asserter2;
    }
}
