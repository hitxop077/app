package kotlin.internal;

import V4.U080F;
import kotlin.AAnYcst;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0006\u001a'\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"differenceModulo", "Lkotlin/UInt;", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "b", "c", "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", "start", "end", "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UProgressionUtilKt {
    /* JADX INFO: renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    private static final int m1634differenceModuloWZ9TVnA(int i10, int i11, int i12) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(i10, i12);
        int iEszJ2B0a2 = AAnYcst.eszJ2B0a(i11, i12);
        int iCompare = Integer.compare(iEszJ2B0a ^ Integer.MIN_VALUE, iEszJ2B0a2 ^ Integer.MIN_VALUE);
        int iM524constructorimpl = UInt.m524constructorimpl(iEszJ2B0a - iEszJ2B0a2);
        return iCompare >= 0 ? iM524constructorimpl : UInt.m524constructorimpl(iM524constructorimpl + i12);
    }

    /* JADX INFO: renamed from: differenceModulo-sambcqE, reason: not valid java name */
    private static final long m1635differenceModulosambcqE(long j10, long j11, long j12) {
        long jEszJ2B0a = U080F.eszJ2B0a(j10, j12);
        long jEszJ2B0a2 = U080F.eszJ2B0a(j11, j12);
        int iCompare = Long.compare(jEszJ2B0a ^ Long.MIN_VALUE, jEszJ2B0a2 ^ Long.MIN_VALUE);
        long jM603constructorimpl = ULong.m603constructorimpl(jEszJ2B0a - jEszJ2B0a2);
        return iCompare >= 0 ? jM603constructorimpl : ULong.m603constructorimpl(jM603constructorimpl + j12);
    }

    /* JADX INFO: renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m1636getProgressionLastElement7ftBX0g(long j10, long j11, long j12) {
        if (j12 > 0) {
            return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) >= 0 ? j11 : ULong.m603constructorimpl(j11 - m1635differenceModulosambcqE(j11, j10, ULong.m603constructorimpl(j12)));
        }
        if (j12 < 0) {
            return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) <= 0 ? j11 : ULong.m603constructorimpl(j11 + m1635differenceModulosambcqE(j10, j11, ULong.m603constructorimpl(-j12)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* JADX INFO: renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m1637getProgressionLastElementNkh28Cs(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) < 0) {
                return UInt.m524constructorimpl(i11 - m1634differenceModuloWZ9TVnA(i11, i10, UInt.m524constructorimpl(i12)));
            }
        } else {
            if (i12 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) > 0) {
                return UInt.m524constructorimpl(i11 + m1634differenceModuloWZ9TVnA(i10, i11, UInt.m524constructorimpl(-i12)));
            }
        }
        return i11;
    }
}
