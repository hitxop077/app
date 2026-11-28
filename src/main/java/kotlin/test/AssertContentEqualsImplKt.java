package kotlin.test;

import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\b\u001a¤\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\t0\b2\u001f\u0010\n\u001a\u001b\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0002\b\r2\u0019\u0010\u000e\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\r2!\u0010\u000f\u001a\u001d\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\u0002\b\rH\u0000¢\u0006\u0002\u0010\u0011\u001aV\u0010\u0012\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00022\u001b\u0010\u0014\u001a\u0017\u0012\u0004\u0012\u0002H\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\b¢\u0006\u0002\b\rH\u0000¢\u0006\u0002\u0010\u0016\u001ak\u0010\u0017\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00022\u0019\u0010\u000e\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\rH\u0002\u0082\u0002\u0014\n\u0012\b\u0000\u0012\u0002\u0018\u0001\u001a\n\b\u0003\u0010\u00032\u0004\b\u0003\u0010\u0004¢\u0006\u0002\u0010\u0018\u001a,\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\u001d"}, d2 = {"assertArrayContentEquals", "", "T", "message", "", "expected", "actual", "size", "Lkotlin/Function1;", "", CJRConstants.KEY_ACTION_GET, "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "contentToString", "contentEquals", "", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "assertIterableContentEquals", "typeName", "iterator", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "checkReferenceAndNullEquality", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "elementsDifferMessage", "index", "expectedElement", "actualElement", "kotlin-test"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AssertContentEqualsImplKt {

    /* JADX INFO: renamed from: kotlin.test.AssertContentEqualsImplKt$assertIterableContentEquals$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Object, String> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, Intrinsics.Kotlin.class, "toString", "toString(Ljava/lang/Object;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(Object obj) {
            return String.valueOf(obj);
        }
    }

    public static final <T> void assertArrayContentEquals(String str, T t10, T t11, Function1<? super T, Integer> size, Function2<? super T, ? super Integer, ? extends Object> get, Function1<? super T, String> contentToString, Function2<? super T, ? super T, Boolean> contentEquals) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(get, "get");
        Intrinsics.checkNotNullParameter(contentToString, "contentToString");
        Intrinsics.checkNotNullParameter(contentEquals, "contentEquals");
        if (contentEquals.invoke(t10, t11).booleanValue() || checkReferenceAndNullEquality("Array", str, t10, t11, contentToString)) {
            return;
        }
        int iIntValue = size.invoke(t10).intValue();
        int iIntValue2 = size.invoke(t11).intValue();
        if (iIntValue == iIntValue2) {
            for (int i10 = 0; i10 < iIntValue; i10++) {
                Object objInvoke = get.invoke(t10, Integer.valueOf(i10));
                Object objInvoke2 = get.invoke(t11, Integer.valueOf(i10));
                if (!Intrinsics.areEqual(objInvoke, objInvoke2)) {
                    AssertionsKt.fail(UtilsKt.messagePrefix(str) + elementsDifferMessage("Array", i10, objInvoke, objInvoke2) + '\n' + ("Expected <" + contentToString.invoke(t10) + ">, actual <" + contentToString.invoke(t11) + ">."));
                    throw new KotlinNothingValueException();
                }
            }
            return;
        }
        AssertionsKt.fail(UtilsKt.messagePrefix(str) + ("Array sizes differ. Expected size is " + iIntValue + ", actual size is " + iIntValue2 + '.') + '\n' + ("Expected <" + contentToString.invoke(t10) + ">, actual <" + contentToString.invoke(t11) + ">."));
        throw new KotlinNothingValueException();
    }

    public static final <T> void assertIterableContentEquals(String typeName, String str, T t10, T t11, Function1<? super T, ? extends Iterator<?>> iterator) {
        Intrinsics.checkNotNullParameter(typeName, "typeName");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        if (checkReferenceAndNullEquality(typeName, str, t10, t11, AnonymousClass1.INSTANCE)) {
            return;
        }
        Iterator<?> itInvoke = iterator.invoke(t10);
        Iterator<?> itInvoke2 = iterator.invoke(t11);
        int i10 = 0;
        while (itInvoke.hasNext() && itInvoke2.hasNext()) {
            Object next = itInvoke.next();
            Object next2 = itInvoke2.next();
            if (!Intrinsics.areEqual(next, next2)) {
                AssertionsKt.fail(UtilsKt.messagePrefix(str) + elementsDifferMessage(typeName, i10, next, next2));
                throw new KotlinNothingValueException();
            }
            i10++;
        }
        if (itInvoke.hasNext()) {
            if (itInvoke2.hasNext()) {
                throw new IllegalStateException("Check failed.");
            }
            AssertionsKt.fail(UtilsKt.messagePrefix(str) + typeName + " lengths differ. Expected length is bigger than " + i10 + ", actual length is " + i10 + '.');
            throw new KotlinNothingValueException();
        }
        if (itInvoke2.hasNext()) {
            if (itInvoke.hasNext()) {
                throw new IllegalStateException("Check failed.");
            }
            AssertionsKt.fail(UtilsKt.messagePrefix(str) + typeName + " lengths differ. Expected length is " + i10 + ", actual length is bigger than " + i10 + '.');
            throw new KotlinNothingValueException();
        }
    }

    private static final <T> boolean checkReferenceAndNullEquality(String str, String str2, T t10, T t11, Function1<? super T, String> function1) {
        if (t10 == t11) {
            return true;
        }
        if (t10 == null) {
            AssertionsKt.fail(UtilsKt.messagePrefix(str2) + "Expected <null> " + str + ", actual <" + function1.invoke(t11) + ">.");
            throw new KotlinNothingValueException();
        }
        if (t11 != null) {
            return false;
        }
        AssertionsKt.fail(UtilsKt.messagePrefix(str2) + "Expected non-null " + str + " <" + function1.invoke(t10) + ">, actual <null>.");
        throw new KotlinNothingValueException();
    }

    private static final String elementsDifferMessage(String str, int i10, Object obj, Object obj2) {
        return str + " elements differ at index " + i10 + ". Expected element <" + obj + ">, actual element <" + obj2 + ">.";
    }
}
