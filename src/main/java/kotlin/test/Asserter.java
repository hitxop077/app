package kotlin.test;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0016J&\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0016J\u001c\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0016J&\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0016J\u001c\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0016J&\u0010\r\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0016J \u0010\u000e\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00102\u0006\u0010\u0007\u001a\u00020\u0011H\u0016J\u001a\u0010\u000e\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H'¨\u0006\u0016"}, d2 = {"Lkotlin/test/Asserter;", "", "assertEquals", "", "message", "", "expected", "actual", "assertNotEquals", "illegal", "assertNotNull", "assertNotSame", "assertNull", "assertSame", "assertTrue", "lazyMessage", "Lkotlin/Function0;", "", "fail", "", "cause", "", "kotlin-test"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Asserter {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void assertEquals(Asserter asserter, final String str, final Object obj, final Object obj2) {
            asserter.assertTrue(new Function0<String>() { // from class: kotlin.test.Asserter.assertEquals.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return UtilsKt.messagePrefix(str) + "Expected <" + obj + ">, actual <" + obj2 + ">.";
                }
            }, Intrinsics.areEqual(obj2, obj));
        }

        public static void assertNotEquals(Asserter asserter, final String str, Object obj, final Object obj2) {
            asserter.assertTrue(new Function0<String>() { // from class: kotlin.test.Asserter.assertNotEquals.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return UtilsKt.messagePrefix(str) + "Illegal value: <" + obj2 + ">.";
                }
            }, !Intrinsics.areEqual(obj2, obj));
        }

        public static void assertNotNull(Asserter asserter, final String str, Object obj) {
            asserter.assertTrue(new Function0<String>() { // from class: kotlin.test.Asserter.assertNotNull.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return UtilsKt.messagePrefix(str) + "Expected value to be not null.";
                }
            }, obj != null);
        }

        public static void assertNotSame(Asserter asserter, final String str, Object obj, final Object obj2) {
            asserter.assertTrue(new Function0<String>() { // from class: kotlin.test.Asserter.assertNotSame.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return UtilsKt.messagePrefix(str) + "Expected not same as <" + obj2 + ">.";
                }
            }, obj2 != obj);
        }

        public static void assertNull(Asserter asserter, final String str, final Object obj) {
            asserter.assertTrue(new Function0<String>() { // from class: kotlin.test.Asserter.assertNull.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return UtilsKt.messagePrefix(str) + "Expected value to be null, but was: <" + obj + ">.";
                }
            }, obj == null);
        }

        public static void assertSame(Asserter asserter, final String str, final Object obj, final Object obj2) {
            asserter.assertTrue(new Function0<String>() { // from class: kotlin.test.Asserter.assertSame.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return UtilsKt.messagePrefix(str) + "Expected <" + obj + ">, actual <" + obj2 + "> is not same.";
                }
            }, obj2 == obj);
        }

        public static void assertTrue(Asserter asserter, Function0<String> lazyMessage, boolean z10) {
            Intrinsics.checkNotNullParameter(lazyMessage, "lazyMessage");
            if (z10) {
                return;
            }
            asserter.fail(lazyMessage.invoke());
            throw new KotlinNothingValueException();
        }

        public static void assertTrue(Asserter asserter, final String str, boolean z10) {
            asserter.assertTrue(new Function0<String>() { // from class: kotlin.test.Asserter.assertTrue.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return str;
                }
            }, z10);
        }
    }

    void assertEquals(String message, Object expected, Object actual);

    void assertNotEquals(String message, Object illegal, Object actual);

    void assertNotNull(String message, Object actual);

    void assertNotSame(String message, Object illegal, Object actual);

    void assertNull(String message, Object actual);

    void assertSame(String message, Object expected, Object actual);

    void assertTrue(String message, boolean actual);

    void assertTrue(Function0<String> lazyMessage, boolean actual);

    Void fail(String message);

    Void fail(String message, Throwable cause);
}
