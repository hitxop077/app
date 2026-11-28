package kotlin.test;

import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ranges.CharRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.OpenEndRange;
import kotlin.ranges.UIntRange;
import kotlin.ranges.ULongRange;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.sequences.Sequence;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"kotlin/test/AssertionsKt__AssertionsImplKt", "kotlin/test/AssertionsKt__AssertionsKt"}, k = 4, mv = {1, 8, 0}, xi = 48)
public final class AssertionsKt {
    public static final AssertionError AssertionErrorWithCause(String str, Throwable th2) {
        return AssertionsKt__AssertionsImplKt.AssertionErrorWithCause(str, th2);
    }

    public static final void assertContains(CharSequence charSequence, char c10, boolean z10, String str) {
        AssertionsKt__AssertionsKt.assertContains(charSequence, c10, z10, str);
    }

    /* JADX INFO: renamed from: assertContains-C3Mhb4g, reason: not valid java name */
    public static final void m1719assertContainsC3Mhb4g(int[] iArr, int i10, String str) {
        AssertionsKt__AssertionsKt.m1739assertContainsC3Mhb4g(iArr, i10, str);
    }

    /* JADX INFO: renamed from: assertContains-LP4NBX0, reason: not valid java name */
    public static final void m1721assertContainsLP4NBX0(long[] jArr, long j10, String str) {
        AssertionsKt__AssertionsKt.m1741assertContainsLP4NBX0(jArr, j10, str);
    }

    /* JADX INFO: renamed from: assertContains-OsBMiQA, reason: not valid java name */
    public static final void m1723assertContainsOsBMiQA(UIntRange uIntRange, int i10, String str) {
        AssertionsKt__AssertionsKt.m1743assertContainsOsBMiQA(uIntRange, i10, str);
    }

    /* JADX INFO: renamed from: assertContains-X9TprxQ, reason: not valid java name */
    public static final void m1725assertContainsX9TprxQ(byte[] bArr, byte b10, String str) {
        AssertionsKt__AssertionsKt.m1745assertContainsX9TprxQ(bArr, b10, str);
    }

    /* JADX INFO: renamed from: assertContains-z13BHRw, reason: not valid java name */
    public static final void m1727assertContainsz13BHRw(ULongRange uLongRange, long j10, String str) {
        AssertionsKt__AssertionsKt.m1747assertContainsz13BHRw(uLongRange, j10, str);
    }

    /* JADX INFO: renamed from: assertContains-zJ3flnk, reason: not valid java name */
    public static final void m1729assertContainszJ3flnk(short[] sArr, short s10, String str) {
        AssertionsKt__AssertionsKt.m1749assertContainszJ3flnk(sArr, s10, str);
    }

    public static final <T> void assertContentEquals(Iterable<? extends T> iterable, Iterable<? extends T> iterable2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(iterable, iterable2, str);
    }

    /* JADX INFO: renamed from: assertContentEquals-Frho9Vo, reason: not valid java name */
    public static final void m1731assertContentEqualsFrho9Vo(short[] sArr, short[] sArr2, String str) {
        AssertionsKt__AssertionsKt.m1751assertContentEqualsFrho9Vo(sArr, sArr2, str);
    }

    /* JADX INFO: renamed from: assertContentEquals-efhGh7E, reason: not valid java name */
    public static final void m1733assertContentEqualsefhGh7E(byte[] bArr, byte[] bArr2, String str) {
        AssertionsKt__AssertionsKt.m1753assertContentEqualsefhGh7E(bArr, bArr2, str);
    }

    /* JADX INFO: renamed from: assertContentEquals-fh2qMnc, reason: not valid java name */
    public static final void m1735assertContentEqualsfh2qMnc(long[] jArr, long[] jArr2, String str) {
        AssertionsKt__AssertionsKt.m1755assertContentEqualsfh2qMnc(jArr, jArr2, str);
    }

    /* JADX INFO: renamed from: assertContentEquals-pzqLdtY, reason: not valid java name */
    public static final void m1737assertContentEqualspzqLdtY(int[] iArr, int[] iArr2, String str) {
        AssertionsKt__AssertionsKt.m1757assertContentEqualspzqLdtY(iArr, iArr2, str);
    }

    public static final void assertEquals(double d10, double d11, double d12, String str) {
        AssertionsKt__AssertionsKt.assertEquals(d10, d11, d12, str);
    }

    public static final void assertIsNotOfType(Object obj, KType kType, boolean z10, String str) {
        AssertionsKt__AssertionsKt.assertIsNotOfType(obj, kType, z10, str);
    }

    public static final void assertIsOfType(Object obj, KType kType, boolean z10, String str) {
        AssertionsKt__AssertionsKt.assertIsOfType(obj, kType, z10, str);
    }

    public static final void assertNotEquals(double d10, double d11, double d12, String str) {
        AssertionsKt__AssertionsKt.assertNotEquals(d10, d11, d12, str);
    }

    public static final <T> T assertNotNull(T t10, String str) {
        return (T) AssertionsKt__AssertionsKt.assertNotNull(t10, str);
    }

    public static final <T> void assertNotSame(T t10, T t11, String str) {
        AssertionsKt__AssertionsKt.assertNotSame(t10, t11, str);
    }

    public static final void assertNull(Object obj, String str) {
        AssertionsKt__AssertionsKt.assertNull(obj, str);
    }

    public static final <T> void assertSame(T t10, T t11, String str) {
        AssertionsKt__AssertionsKt.assertSame(t10, t11, str);
    }

    public static final Throwable checkResultIsFailure(String str, Object obj) {
        return AssertionsKt__AssertionsKt.checkResultIsFailure(str, obj);
    }

    public static final Void fail(String str) {
        return AssertionsKt__AssertionsKt.fail(str);
    }

    public static final Asserter getAsserter() {
        return AssertionsKt__AssertionsKt.getAsserter();
    }

    public static final Asserter get_asserter() {
        return AssertionsKt__AssertionsKt.get_asserter();
    }

    public static final void set_asserter(Asserter asserter) {
        AssertionsKt__AssertionsKt.set_asserter(asserter);
    }

    public static final void assertContains(CharSequence charSequence, CharSequence charSequence2, boolean z10, String str) {
        AssertionsKt__AssertionsKt.assertContains(charSequence, charSequence2, z10, str);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "'assertContentEquals' for Set arguments is ambiguous. Use 'assertEquals' to compare content with the unordered set equality, or cast one of arguments to Iterable to compare the set elements in order of iteration.", replaceWith = @ReplaceWith(expression = "assertContentEquals(expected, actual?.asIterable(), message)", imports = {}))
    public static final <T> void assertContentEquals(Set<? extends T> set, Set<? extends T> set2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals((Set) set, (Set) set2, str);
    }

    public static final void assertEquals(float f10, float f11, float f12, String str) {
        AssertionsKt__AssertionsKt.assertEquals(f10, f11, f12, str);
    }

    public static final void assertFalse(boolean z10, String str) {
        AssertionsKt__AssertionsKt.assertFalse(z10, str);
    }

    public static final void assertNotEquals(float f10, float f11, float f12, String str) {
        AssertionsKt__AssertionsKt.assertNotEquals(f10, f11, f12, str);
    }

    public static final void assertTrue(boolean z10, String str) {
        AssertionsKt__AssertionsKt.assertTrue(z10, str);
    }

    public static final <T extends Throwable> T checkResultIsFailure(KClass<T> kClass, String str, Object obj) {
        return (T) AssertionsKt__AssertionsImplKt.checkResultIsFailure(kClass, str, obj);
    }

    public static final Void fail(String str, Throwable th2) {
        return AssertionsKt__AssertionsKt.fail(str, th2);
    }

    public static final void assertContains(CharSequence charSequence, Regex regex, String str) {
        AssertionsKt__AssertionsKt.assertContains(charSequence, regex, str);
    }

    public static final <T> void assertContentEquals(Sequence<? extends T> sequence, Sequence<? extends T> sequence2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(sequence, sequence2, str);
    }

    public static final <T> void assertEquals(T t10, T t11, String str) {
        AssertionsKt__AssertionsKt.assertEquals(t10, t11, str);
    }

    public static final <T> void assertNotEquals(T t10, T t11, String str) {
        AssertionsKt__AssertionsKt.assertNotEquals(t10, t11, str);
    }

    public static final <T> void assertContains(Iterable<? extends T> iterable, T t10, String str) {
        AssertionsKt__AssertionsKt.assertContains(iterable, t10, str);
    }

    public static final void assertContentEquals(byte[] bArr, byte[] bArr2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(bArr, bArr2, str);
    }

    public static final <K, V> void assertContains(Map<K, ? extends V> map, K k10, String str) {
        AssertionsKt__AssertionsKt.assertContains(map, k10, str);
    }

    public static final void assertContentEquals(char[] cArr, char[] cArr2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(cArr, cArr2, str);
    }

    public static final void assertContains(CharRange charRange, char c10, String str) {
        AssertionsKt__AssertionsKt.assertContains(charRange, c10, str);
    }

    public static final void assertContentEquals(double[] dArr, double[] dArr2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(dArr, dArr2, str);
    }

    public static final <T extends Comparable<? super T>> void assertContains(ClosedRange<T> closedRange, T t10, String str) {
        AssertionsKt__AssertionsKt.assertContains(closedRange, t10, str);
    }

    public static final void assertContentEquals(float[] fArr, float[] fArr2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(fArr, fArr2, str);
    }

    public static final void assertContains(IntRange intRange, int i10, String str) {
        AssertionsKt__AssertionsKt.assertContains(intRange, i10, str);
    }

    public static final void assertContentEquals(int[] iArr, int[] iArr2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(iArr, iArr2, str);
    }

    public static final void assertContains(LongRange longRange, long j10, String str) {
        AssertionsKt__AssertionsKt.assertContains(longRange, j10, str);
    }

    public static final void assertContentEquals(long[] jArr, long[] jArr2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(jArr, jArr2, str);
    }

    public static final <T extends Comparable<? super T>> void assertContains(OpenEndRange<T> openEndRange, T t10, String str) {
        AssertionsKt__AssertionsKt.assertContains(openEndRange, t10, str);
    }

    public static final <T> void assertContentEquals(T[] tArr, T[] tArr2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(tArr, tArr2, str);
    }

    public static final <T> void assertContains(Sequence<? extends T> sequence, T t10, String str) {
        AssertionsKt__AssertionsKt.assertContains(sequence, t10, str);
    }

    public static final void assertContentEquals(short[] sArr, short[] sArr2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(sArr, sArr2, str);
    }

    public static final void assertContains(byte[] bArr, byte b10, String str) {
        AssertionsKt__AssertionsKt.assertContains(bArr, b10, str);
    }

    public static final void assertContentEquals(boolean[] zArr, boolean[] zArr2, String str) {
        AssertionsKt__AssertionsKt.assertContentEquals(zArr, zArr2, str);
    }

    public static final void assertContains(char[] cArr, char c10, String str) {
        AssertionsKt__AssertionsKt.assertContains(cArr, c10, str);
    }

    public static final void assertContains(int[] iArr, int i10, String str) {
        AssertionsKt__AssertionsKt.assertContains(iArr, i10, str);
    }

    public static final void assertContains(long[] jArr, long j10, String str) {
        AssertionsKt__AssertionsKt.assertContains(jArr, j10, str);
    }

    public static final <T> void assertContains(T[] tArr, T t10, String str) {
        AssertionsKt__AssertionsKt.assertContains(tArr, t10, str);
    }

    public static final void assertContains(short[] sArr, short s10, String str) {
        AssertionsKt__AssertionsKt.assertContains(sArr, s10, str);
    }

    public static final void assertContains(boolean[] zArr, boolean z10, String str) {
        AssertionsKt__AssertionsKt.assertContains(zArr, z10, str);
    }
}
