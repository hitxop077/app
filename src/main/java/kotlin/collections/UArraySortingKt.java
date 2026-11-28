package kotlin.collections;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u000b\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0010\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0015\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", SFConstants.LEFT, SFConstants.RIGHT, "partition-4UcCI2c", "([BII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort-Aa5vz7o", "([SII)V", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "quickSort-oBK06Vg", "([III)V", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "quickSort--nroSd4", "([JII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UArraySortingKt {
    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m884partitionnroSd4(long[] jArr, int i10, int i11) {
        long jM663getsVKNKU = ULongArray.m663getsVKNKU(jArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (Long.compare(ULongArray.m663getsVKNKU(jArr, i10) ^ Long.MIN_VALUE, jM663getsVKNKU ^ Long.MIN_VALUE) < 0) {
                i10++;
            }
            while (Long.compare(ULongArray.m663getsVKNKU(jArr, i11) ^ Long.MIN_VALUE, jM663getsVKNKU ^ Long.MIN_VALUE) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                long jM663getsVKNKU2 = ULongArray.m663getsVKNKU(jArr, i10);
                ULongArray.m668setk8EXiF4(jArr, i10, ULongArray.m663getsVKNKU(jArr, i11));
                ULongArray.m668setk8EXiF4(jArr, i11, jM663getsVKNKU2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m885partition4UcCI2c(byte[] bArr, int i10, int i11) {
        int i12;
        byte bM505getw2LRezQ = UByteArray.m505getw2LRezQ(bArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (true) {
                int iM505getw2LRezQ = UByteArray.m505getw2LRezQ(bArr, i10) & UByte.MAX_VALUE;
                i12 = bM505getw2LRezQ & UByte.MAX_VALUE;
                if (Intrinsics.compare(iM505getw2LRezQ, i12) >= 0) {
                    break;
                }
                i10++;
            }
            while (Intrinsics.compare(UByteArray.m505getw2LRezQ(bArr, i11) & UByte.MAX_VALUE, i12) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                byte bM505getw2LRezQ2 = UByteArray.m505getw2LRezQ(bArr, i10);
                UByteArray.m510setVurrAj0(bArr, i10, UByteArray.m505getw2LRezQ(bArr, i11));
                UByteArray.m510setVurrAj0(bArr, i11, bM505getw2LRezQ2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m886partitionAa5vz7o(short[] sArr, int i10, int i11) {
        int i12;
        short sM768getMh2AYeg = UShortArray.m768getMh2AYeg(sArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (true) {
                int iM768getMh2AYeg = UShortArray.m768getMh2AYeg(sArr, i10) & UShort.MAX_VALUE;
                i12 = sM768getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM768getMh2AYeg, i12) >= 0) {
                    break;
                }
                i10++;
            }
            while (Intrinsics.compare(UShortArray.m768getMh2AYeg(sArr, i11) & UShort.MAX_VALUE, i12) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                short sM768getMh2AYeg2 = UShortArray.m768getMh2AYeg(sArr, i10);
                UShortArray.m773set01HTLdE(sArr, i10, UShortArray.m768getMh2AYeg(sArr, i11));
                UShortArray.m773set01HTLdE(sArr, i11, sM768getMh2AYeg2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m887partitionoBK06Vg(int[] iArr, int i10, int i11) {
        int iM584getpVg5ArA = UIntArray.m584getpVg5ArA(iArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (Integer.compare(UIntArray.m584getpVg5ArA(iArr, i10) ^ Integer.MIN_VALUE, iM584getpVg5ArA ^ Integer.MIN_VALUE) < 0) {
                i10++;
            }
            while (Integer.compare(UIntArray.m584getpVg5ArA(iArr, i11) ^ Integer.MIN_VALUE, iM584getpVg5ArA ^ Integer.MIN_VALUE) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                int iM584getpVg5ArA2 = UIntArray.m584getpVg5ArA(iArr, i10);
                UIntArray.m589setVXSXFK8(iArr, i10, UIntArray.m584getpVg5ArA(iArr, i11));
                UIntArray.m589setVXSXFK8(iArr, i11, iM584getpVg5ArA2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m888quickSortnroSd4(long[] jArr, int i10, int i11) {
        int iM884partitionnroSd4 = m884partitionnroSd4(jArr, i10, i11);
        int i12 = iM884partitionnroSd4 - 1;
        if (i10 < i12) {
            m888quickSortnroSd4(jArr, i10, i12);
        }
        if (iM884partitionnroSd4 < i11) {
            m888quickSortnroSd4(jArr, iM884partitionnroSd4, i11);
        }
    }

    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m889quickSort4UcCI2c(byte[] bArr, int i10, int i11) {
        int iM885partition4UcCI2c = m885partition4UcCI2c(bArr, i10, i11);
        int i12 = iM885partition4UcCI2c - 1;
        if (i10 < i12) {
            m889quickSort4UcCI2c(bArr, i10, i12);
        }
        if (iM885partition4UcCI2c < i11) {
            m889quickSort4UcCI2c(bArr, iM885partition4UcCI2c, i11);
        }
    }

    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m890quickSortAa5vz7o(short[] sArr, int i10, int i11) {
        int iM886partitionAa5vz7o = m886partitionAa5vz7o(sArr, i10, i11);
        int i12 = iM886partitionAa5vz7o - 1;
        if (i10 < i12) {
            m890quickSortAa5vz7o(sArr, i10, i12);
        }
        if (iM886partitionAa5vz7o < i11) {
            m890quickSortAa5vz7o(sArr, iM886partitionAa5vz7o, i11);
        }
    }

    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m891quickSortoBK06Vg(int[] iArr, int i10, int i11) {
        int iM887partitionoBK06Vg = m887partitionoBK06Vg(iArr, i10, i11);
        int i12 = iM887partitionoBK06Vg - 1;
        if (i10 < i12) {
            m891quickSortoBK06Vg(iArr, i10, i12);
        }
        if (iM887partitionoBK06Vg < i11) {
            m891quickSortoBK06Vg(iArr, iM887partitionoBK06Vg, i11);
        }
    }

    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m892sortArraynroSd4(long[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        m888quickSortnroSd4(array, i10, i11 - 1);
    }

    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m893sortArray4UcCI2c(byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        m889quickSort4UcCI2c(array, i10, i11 - 1);
    }

    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m894sortArrayAa5vz7o(short[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        m890quickSortAa5vz7o(array, i10, i11 - 1);
    }

    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m895sortArrayoBK06Vg(int[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        m891quickSortoBK06Vg(array, i10, i11 - 1);
    }
}
