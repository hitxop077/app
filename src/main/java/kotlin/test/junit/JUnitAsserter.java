package kotlin.test.junit;

import gu.MY3jR;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.test.Asserter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\r\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\u000f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\u0010\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0017¨\u0006\u0014"}, d2 = {"Lkotlin/test/junit/JUnitAsserter;", "Lkotlin/test/Asserter;", "()V", "assertEquals", "", "message", "", "expected", "", "actual", "assertNotEquals", "illegal", "assertNotNull", "assertNotSame", "assertNull", "assertSame", "fail", "", "cause", "", "kotlin-test-junit"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class JUnitAsserter implements Asserter {
    public static final JUnitAsserter INSTANCE = new JUnitAsserter();

    private JUnitAsserter() {
    }

    @Override // kotlin.test.Asserter
    public void assertEquals(String message, Object expected, Object actual) {
        MY3jR.eszJ2B0a(message, expected, actual);
    }

    @Override // kotlin.test.Asserter
    public void assertNotEquals(String message, Object illegal, Object actual) {
        MY3jR.aXYSYCVY(message, illegal, actual);
    }

    @Override // kotlin.test.Asserter
    public void assertNotNull(String message, Object actual) {
        if (message == null) {
            message = "actual value is null";
        }
        MY3jR.eLbhX59K(message, actual);
    }

    @Override // kotlin.test.Asserter
    public void assertNotSame(String message, Object illegal, Object actual) {
        MY3jR.zDWsfFRp(message, illegal, actual);
    }

    @Override // kotlin.test.Asserter
    public void assertNull(String message, Object actual) {
        if (message == null) {
            message = "actual value is not null";
        }
        MY3jR.ivfTYNl(message, actual);
    }

    @Override // kotlin.test.Asserter
    public void assertSame(String message, Object expected, Object actual) {
        MY3jR.osx7Pl0E(message, expected, actual);
    }

    @Override // kotlin.test.Asserter
    public void assertTrue(String str, boolean z10) {
        Asserter.DefaultImpls.assertTrue(this, str, z10);
    }

    @Override // kotlin.test.Asserter
    public Void fail(String message) {
        MY3jR.rjljd6i(message);
        throw new AssertionError(message);
    }

    @Override // kotlin.test.Asserter
    public void assertTrue(Function0<String> function0, boolean z10) {
        Asserter.DefaultImpls.assertTrue(this, function0, z10);
    }

    @Override // kotlin.test.Asserter
    public Void fail(String message, Throwable cause) throws Throwable {
        try {
            MY3jR.rjljd6i(message);
            Throwable thInitCause = new AssertionError(message).initCause(cause);
            Intrinsics.checkNotNullExpressionValue(thInitCause, "AssertionError(message).initCause(cause)");
            throw thInitCause;
        } catch (AssertionError e10) {
            e10.initCause(cause);
            throw e10;
        }
    }
}
