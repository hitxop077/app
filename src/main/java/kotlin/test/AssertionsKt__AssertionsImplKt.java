package kotlin.test;

import java.util.Objects;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\u001a \u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000\u001a\u001b\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0002\b\u000b\u001a%\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0002\b\u000b\u001a5\u0010\f\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a?\u0010\f\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0012\u001a4\u0010\u0013\u001a\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00140\tH\u0007\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0002\b\u0015\u001aV\u0010\u0016\u001a\u00020\n\"\b\b\u0000\u0010\r*\u00020\u0017\"\u0004\b\u0001\u0010\u00182\b\u0010\u0019\u001a\u0004\u0018\u0001H\r2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u00180\u001aH\u0007\u0082\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a4\u0010\u001d\u001a\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00140\tH\u0007\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0002\b\u001e\u001a@\u0010\u001f\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0!H\u0001ø\u0001\u0000¢\u0006\u0002\u0010\"\u001a4\u0010#\u001a(\u0012\f\u0012\n &*\u0004\u0018\u00010%0% &*\u0014\u0012\u000e\b\u0001\u0012\n &*\u0004\u0018\u00010%0%\u0018\u00010$0$H\u0087\b¢\u0006\u0002\u0010'\u001a8\u0010(\u001a\u00020\n\"\u0004\b\u0000\u0010\r2\u0006\u0010)\u001a\u0002H\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\r0\tH\u0007\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b*\u0010+\u001aB\u0010(\u001a\u00020\n\"\u0004\b\u0000\u0010\r2\u0006\u0010)\u001a\u0002H\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\r0\tH\u0007\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0003 \u0001¢\u0006\u0004\b*\u0010,\u001a\u001a\u0010-\u001a\u00020\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0087\bø\u0001\u0001\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u009920\u0001¨\u0006."}, d2 = {"AssertionErrorWithCause", "Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "message", "", "cause", "", "assertFailsNoInline", "block", "Lkotlin/Function0;", "", "assertFails", "assertFailsWithNoInline", "T", "exceptionClass", "Lkotlin/reflect/KClass;", "assertFailsWith", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)Ljava/lang/Throwable;", "(Lkotlin/reflect/KClass;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Throwable;", "assertFalseNoInline", "", "assertFalse", "assertNotNullNoInline", "", "R", "actual", "Lkotlin/Function1;", "assertNotNull", "(Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "assertTrueNoInline", "assertTrue", "checkResultIsFailure", "blockResult", "Lkotlin/Result;", "(Lkotlin/reflect/KClass;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Throwable;", "currentStackTrace", "", "Ljava/lang/StackTraceElement;", "kotlin.jvm.PlatformType", "()[Ljava/lang/StackTraceElement;", "expectNoInline", "expected", "expect", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "(Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "todo", "kotlin-test"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "kotlin/test/AssertionsKt")
final /* synthetic */ class AssertionsKt__AssertionsImplKt {
    public static final AssertionError AssertionErrorWithCause(String str, Throwable th2) {
        AssertionError assertionError = str == null ? new AssertionError() : new AssertionError(str);
        assertionError.initCause(th2);
        return assertionError;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Provided for binary compatibility")
    public static final /* synthetic */ Throwable assertFails(Function0 block) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(block.invoke());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return AssertionsKt.checkResultIsFailure(null, objM429constructorimpl);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Provided for binary compatibility")
    public static final /* synthetic */ Throwable assertFailsWith(KClass exceptionClass, Function0 block) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(exceptionClass, "exceptionClass");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(block.invoke());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return AssertionsKt.checkResultIsFailure(exceptionClass, null, objM429constructorimpl);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Provided for binary compatibility")
    public static final /* synthetic */ void assertFalse(String str, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AssertionsKt.assertFalse(((Boolean) block.invoke()).booleanValue(), str);
    }

    public static /* synthetic */ void assertFalse$default(String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        assertFalse(str, function0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Provided for binary compatibility")
    public static final /* synthetic */ void assertNotNull(Object obj, String str, Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AssertionsKt.getAsserter().assertNotNull(str, obj);
        if (obj != null) {
            block.invoke(obj);
        }
    }

    public static /* synthetic */ void assertNotNull$default(Object obj, String str, Function1 function1, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        assertNotNull(obj, str, function1);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Provided for binary compatibility")
    public static final /* synthetic */ void assertTrue(String str, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AssertionsKt.assertTrue(((Boolean) block.invoke()).booleanValue(), str);
    }

    public static /* synthetic */ void assertTrue$default(String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        assertTrue(str, function0);
    }

    public static final <T extends Throwable> T checkResultIsFailure(KClass<T> exceptionClass, String str, Object obj) {
        Intrinsics.checkNotNullParameter(exceptionClass, "exceptionClass");
        T t10 = (T) Result.m432exceptionOrNullimpl(obj);
        if (t10 == null) {
            String strMessagePrefix = UtilsKt.messagePrefix(str);
            AssertionsKt.getAsserter().fail(strMessagePrefix + "Expected an exception of " + JvmClassMappingKt.getJavaClass((KClass) exceptionClass) + " to be thrown, but was completed successfully.");
            throw new KotlinNothingValueException();
        }
        if (JvmClassMappingKt.getJavaClass((KClass) exceptionClass).isInstance(t10)) {
            Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type T of kotlin.test.AssertionsKt__AssertionsImplKt.checkResultIsFailure$lambda$1");
            return t10;
        }
        AssertionsKt.getAsserter().fail(UtilsKt.messagePrefix(str) + "Expected an exception of " + JvmClassMappingKt.getJavaClass((KClass) exceptionClass) + " to be thrown, but was " + t10, t10);
        throw new KotlinNothingValueException();
    }

    private static final StackTraceElement[] currentStackTrace() {
        return new Exception().getStackTrace();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Provided for binary compatibility")
    public static final /* synthetic */ void expect(Object obj, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AssertionsKt__AssertionsKt.assertEquals$default(obj, block.invoke(), null, 4, null);
    }

    private static final void todo(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Objects.toString(new Exception().getStackTrace()[0]);
        System.out.getClass();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Provided for binary compatibility")
    public static final /* synthetic */ Throwable assertFails(String str, Function0 block) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(block.invoke());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return AssertionsKt.checkResultIsFailure(str, objM429constructorimpl);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Provided for binary compatibility")
    public static final /* synthetic */ Throwable assertFailsWith(KClass exceptionClass, String str, Function0 block) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(exceptionClass, "exceptionClass");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(block.invoke());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return AssertionsKt.checkResultIsFailure(exceptionClass, str, objM429constructorimpl);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Provided for binary compatibility")
    public static final /* synthetic */ void expect(Object obj, String str, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AssertionsKt.assertEquals(obj, block.invoke(), str);
    }
}
