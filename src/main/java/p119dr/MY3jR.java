package p119dr;

import java.io.EOFException;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import p090cr.AAnYcst;
import p090cr.AL02fFI;
import p090cr.GU39Hcg;
import p090cr.N1vNRFSd;
import p090cr.RNKsLmd;
import p090cr.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static final byte[] eszJ2B0a = AL02fFI.eszJ2B0a("0123456789abcdef");
    public static final long[] aXYSYCVY = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, LongCompanionObject.MAX_VALUE};

    public static final long aXYSYCVY(N1vNRFSd n1vNRFSd, GU39Hcg bytes, long j10, long j11, int i10, int i11) {
        YcaGN ycaGN;
        int i12;
        long j12 = j10;
        long size = j11;
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        long j13 = i11;
        AAnYcst.aXYSYCVY(bytes.size(), i10, j13);
        if (i11 <= 0) {
            throw new IllegalArgumentException("byteCount == 0");
        }
        long size2 = 0;
        if (j12 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j12).toString());
        }
        if (j12 > size) {
            throw new IllegalArgumentException(("fromIndex > toIndex: " + j12 + " > " + size).toString());
        }
        if (size > n1vNRFSd.size()) {
            size = n1vNRFSd.size();
        }
        long j14 = -1;
        if (j12 == size || (ycaGN = n1vNRFSd.njNibPNp) == null) {
            return -1L;
        }
        if (n1vNRFSd.size() - j12 >= j12) {
            while (true) {
                long j15 = ((long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY)) + size2;
                if (j15 > j12) {
                    break;
                }
                ycaGN = ycaGN.osx7Pl0E;
                Intrinsics.checkNotNull(ycaGN);
                size2 = j15;
            }
            byte[] bArrInternalArray$okio = bytes.internalArray$okio();
            byte b10 = bArrInternalArray$okio[i10];
            long jMin = Math.min(size, (n1vNRFSd.size() - j13) + 1);
            while (size2 < jMin) {
                byte[] bArr = ycaGN.eszJ2B0a;
                int iMin = (int) Math.min(ycaGN.eLbhX59K, (((long) ycaGN.aXYSYCVY) + jMin) - size2);
                i12 = (int) ((((long) ycaGN.aXYSYCVY) + j12) - size2);
                while (i12 < iMin) {
                    if (bArr[i12] != b10 || !dUI84(ycaGN, i12 + 1, bArrInternalArray$okio, i10 + 1, i11)) {
                        i12++;
                    }
                }
                size2 += (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
                ycaGN = ycaGN.osx7Pl0E;
                Intrinsics.checkNotNull(ycaGN);
                j12 = size2;
            }
            return -1L;
        }
        size2 = n1vNRFSd.size();
        while (size2 > j12) {
            ycaGN = ycaGN.dUI84;
            Intrinsics.checkNotNull(ycaGN);
            size2 -= (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            j14 = j14;
        }
        long j16 = j14;
        byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
        byte b11 = bArrInternalArray$okio2[i10];
        long jMin2 = Math.min(size, (n1vNRFSd.size() - j13) + 1);
        while (size2 < jMin2) {
            byte[] bArr2 = ycaGN.eszJ2B0a;
            int iMin2 = (int) Math.min(ycaGN.eLbhX59K, (((long) ycaGN.aXYSYCVY) + jMin2) - size2);
            i12 = (int) ((((long) ycaGN.aXYSYCVY) + j12) - size2);
            while (i12 < iMin2) {
                if (bArr2[i12] != b11 || !dUI84(ycaGN, i12 + 1, bArrInternalArray$okio2, i10 + 1, i11)) {
                    i12++;
                }
            }
            size2 += (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
            ycaGN = ycaGN.osx7Pl0E;
            Intrinsics.checkNotNull(ycaGN);
            j12 = size2;
        }
        return j16;
        return ((long) (i12 - ycaGN.aXYSYCVY)) + size2;
    }

    public static final boolean dUI84(YcaGN segment, int i10, byte[] bytes, int i11, int i12) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i13 = segment.eLbhX59K;
        byte[] bArr = segment.eszJ2B0a;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.osx7Pl0E;
                Intrinsics.checkNotNull(segment);
                byte[] bArr2 = segment.eszJ2B0a;
                bArr = bArr2;
                i10 = segment.aXYSYCVY;
                i13 = segment.eLbhX59K;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static /* synthetic */ long eLbhX59K(N1vNRFSd n1vNRFSd, GU39Hcg gU39Hcg, long j10, long j11, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j11 = LongCompanionObject.MAX_VALUE;
        }
        return aXYSYCVY(n1vNRFSd, gU39Hcg, j10, j11, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? gU39Hcg.size() : i11);
    }

    public static final int ivfTYNl(long j10) {
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j10)) * 10) >>> 5;
        return iNumberOfLeadingZeros + (j10 > aXYSYCVY[iNumberOfLeadingZeros] ? 1 : 0);
    }

    public static final String oZ7qYn(N1vNRFSd n1vNRFSd, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (n1vNRFSd.uYRSwDm(j11) == 13) {
                String strSgCXktTD = n1vNRFSd.sgCXktTD(j11);
                n1vNRFSd.skip(2L);
                return strSgCXktTD;
            }
        }
        String strSgCXktTD2 = n1vNRFSd.sgCXktTD(j10);
        n1vNRFSd.skip(1L);
        return strSgCXktTD2;
    }

    public static final byte[] osx7Pl0E() {
        return eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a6 A[LOOP:0: B:8:0x0027->B:46:0x00a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5 A[SYNTHETIC] */
    public static final int rjljd6i(N1vNRFSd n1vNRFSd, RNKsLmd options, boolean z10) {
        int i10;
        int i11;
        YcaGN ycaGN;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        YcaGN ycaGN2 = n1vNRFSd.njNibPNp;
        if (ycaGN2 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = ycaGN2.eszJ2B0a;
        int i14 = ycaGN2.aXYSYCVY;
        int i15 = ycaGN2.eLbhX59K;
        int[] iArrQ1ORKN = options.q1ORKN();
        YcaGN ycaGN3 = ycaGN2;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrQ1ORKN[i17];
            int i20 = i17 + 2;
            int i21 = iArrQ1ORKN[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (ycaGN3 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & UByte.MAX_VALUE;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrQ1ORKN[i20]) {
                        i11 = iArrQ1ORKN[i20 + i19];
                        if (i10 == i15) {
                            ycaGN3 = ycaGN3.osx7Pl0E;
                            Intrinsics.checkNotNull(ycaGN3);
                            i10 = ycaGN3.aXYSYCVY;
                            bArr = ycaGN3.eszJ2B0a;
                            i15 = ycaGN3.eLbhX59K;
                            if (ycaGN3 == ycaGN2) {
                                ycaGN3 = null;
                            }
                        }
                        if (i11 >= 0) {
                            return i11;
                        }
                        i17 = -i11;
                        i14 = i10;
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & UByte.MAX_VALUE) == iArrQ1ORKN[i20]) {
                    boolean z11 = i26 == i24;
                    if (i25 == i15) {
                        Intrinsics.checkNotNull(ycaGN3);
                        YcaGN ycaGN4 = ycaGN3.osx7Pl0E;
                        Intrinsics.checkNotNull(ycaGN4);
                        i13 = ycaGN4.aXYSYCVY;
                        byte[] bArr2 = ycaGN4.eszJ2B0a;
                        i12 = ycaGN4.eLbhX59K;
                        if (ycaGN4 != ycaGN2) {
                            ycaGN = ycaGN4;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            ycaGN = null;
                        }
                    } else {
                        ycaGN = ycaGN3;
                        i12 = i15;
                        i13 = i25;
                    }
                    if (z11) {
                        i11 = iArrQ1ORKN[i26];
                        i10 = i13;
                        i15 = i12;
                        ycaGN3 = ycaGN;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    ycaGN3 = ycaGN;
                    i20 = i26;
                }
                return i16;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    public static final N1vNRFSd.MY3jR zDWsfFRp(N1vNRFSd n1vNRFSd, N1vNRFSd.MY3jR unsafeCursor) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        N1vNRFSd.MY3jR mY3jRDUI84 = AAnYcst.dUI84(unsafeCursor);
        if (mY3jRDUI84.njNibPNp != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        mY3jRDUI84.njNibPNp = n1vNRFSd;
        mY3jRDUI84.vo5p9AUA = true;
        return mY3jRDUI84;
    }

    public static /* synthetic */ int zPJpxWz(N1vNRFSd n1vNRFSd, RNKsLmd rNKsLmd, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return rjljd6i(n1vNRFSd, rNKsLmd, z10);
    }
}
