package p090cr;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static final N1vNRFSd.MY3jR eszJ2B0a = new N1vNRFSd.MY3jR();
    public static final int aXYSYCVY = -1234567890;

    public static final void aXYSYCVY(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
        }
    }

    public static final N1vNRFSd.MY3jR dUI84(N1vNRFSd.MY3jR unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return unsafeCursor == eszJ2B0a ? new N1vNRFSd.MY3jR() : unsafeCursor;
    }

    public static final int eLbhX59K() {
        return aXYSYCVY;
    }

    public static final boolean eszJ2B0a(byte[] a10, int i10, byte[] b10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a10[i13 + i10] != b10[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static final int ivfTYNl(GU39Hcg gU39Hcg, int i10) {
        Intrinsics.checkNotNullParameter(gU39Hcg, "<this>");
        return i10 == aXYSYCVY ? gU39Hcg.size() : i10;
    }

    public static final int oZ7qYn(int i10) {
        return ((i10 & 255) << 24) | (((-16777216) & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    public static final int osx7Pl0E(byte[] bArr, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return i10 == aXYSYCVY ? bArr.length : i10;
    }

    public static final String q1ORKN(int i10) {
        int i11 = 0;
        if (i10 == 0) {
            return "0";
        }
        char[] cArr = {p119dr.AAnYcst.zDWsfFRp()[(i10 >> 28) & 15], p119dr.AAnYcst.zDWsfFRp()[(i10 >> 24) & 15], p119dr.AAnYcst.zDWsfFRp()[(i10 >> 20) & 15], p119dr.AAnYcst.zDWsfFRp()[(i10 >> 16) & 15], p119dr.AAnYcst.zDWsfFRp()[(i10 >> 12) & 15], p119dr.AAnYcst.zDWsfFRp()[(i10 >> 8) & 15], p119dr.AAnYcst.zDWsfFRp()[(i10 >> 4) & 15], p119dr.AAnYcst.zDWsfFRp()[i10 & 15]};
        while (i11 < 8 && cArr[i11] == '0') {
            i11++;
        }
        return StringsKt.concatToString(cArr, i11, 8);
    }

    public static final String qLLw0g(byte b10) {
        return StringsKt.concatToString(new char[]{p119dr.AAnYcst.zDWsfFRp()[(b10 >> 4) & 15], p119dr.AAnYcst.zDWsfFRp()[b10 & 15]});
    }

    public static final long rjljd6i(long j10) {
        return ((j10 & 255) << 56) | (((-72057594037927936L) & j10) >>> 56) | ((71776119061217280L & j10) >>> 40) | ((280375465082880L & j10) >>> 24) | ((1095216660480L & j10) >>> 8) | ((4278190080L & j10) << 8) | ((16711680 & j10) << 24) | ((65280 & j10) << 40);
    }

    public static final N1vNRFSd.MY3jR zDWsfFRp() {
        return eszJ2B0a;
    }

    public static final short zPJpxWz(short s10) {
        return (short) (((s10 & 255) << 8) | ((65280 & s10) >>> 8));
    }
}
