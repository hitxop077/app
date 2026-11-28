package Hq;

import java.io.EOFException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class XbU7b {
    public static final Regex eszJ2B0a = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static final byte[] aXYSYCVY(byte[] address) {
        Intrinsics.checkNotNullParameter(address, "address");
        return zPJpxWz(address) ? ArraysKt.sliceArray(address, RangesKt.until(12, 16)) : address;
    }

    public static final String dUI84(String host) throws EOFException {
        Intrinsics.checkNotNullParameter(host, "host");
        p090cr.N1vNRFSd n1vNRFSdP5ixf7A = new p090cr.N1vNRFSd().p5ixf7A(host);
        p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        while (!n1vNRFSdP5ixf7A.d3penA()) {
            if (!Qq.AAnYcst.eszJ2B0a().eLbhX59K(n1vNRFSdP5ixf7A.gA0EO(), n1vNRFSd)) {
                return null;
            }
        }
        n1vNRFSdP5ixf7A.p5ixf7A(W7Cnq5.eszJ2B0a(n1vNRFSd.jdF33N()));
        Qq.LNd998w lNd998w = Qq.LNd998w.eszJ2B0a;
        String strELbhX59K = lNd998w.eLbhX59K(n1vNRFSdP5ixf7A.jdF33N());
        if (strELbhX59K != null && Intrinsics.areEqual(strELbhX59K, W7Cnq5.eszJ2B0a(strELbhX59K))) {
            return lNd998w.ivfTYNl(strELbhX59K);
        }
        return null;
    }

    public static final boolean eLbhX59K(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Intrinsics.compare((int) cCharAt, 31) <= 0 || Intrinsics.compare((int) cCharAt, 127) >= 0 || StringsKt.indexOf$default((CharSequence) " #%/:?@[\\]", cCharAt, 0, false, 6, (Object) null) != -1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean eszJ2B0a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return eszJ2B0a.matches(str);
    }

    public static final boolean ivfTYNl(String input, int i10, int i11, byte[] address, int i12) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(address, "address");
        int i13 = i12;
        while (i10 < i11) {
            if (i13 == address.length) {
                return false;
            }
            if (i13 != i12) {
                if (input.charAt(i10) != '.') {
                    return false;
                }
                i10++;
            }
            int i14 = i10;
            int i15 = 0;
            while (i14 < i11) {
                char cCharAt = input.charAt(i14);
                if (Intrinsics.compare((int) cCharAt, 48) < 0 || Intrinsics.compare((int) cCharAt, 57) > 0) {
                    break;
                }
                if ((i15 == 0 && i10 != i14) || (i15 = ((i15 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i14++;
            }
            if (i14 - i10 == 0) {
                return false;
            }
            address[i13] = (byte) i15;
            i13++;
            i10 = i14;
        }
        return i13 == i12 + 4;
    }

    public static final String oZ7qYn(byte[] address) {
        Intrinsics.checkNotNullParameter(address, "address");
        if (address.length == 4) {
            return new p090cr.N1vNRFSd().cNOKsX(GU39Hcg.aXYSYCVY(address[0], 255)).bJd1xA(46).cNOKsX(GU39Hcg.aXYSYCVY(address[1], 255)).bJd1xA(46).cNOKsX(GU39Hcg.aXYSYCVY(address[2], 255)).bJd1xA(46).cNOKsX(GU39Hcg.aXYSYCVY(address[3], 255)).jdF33N();
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[LOOP:1: B:30:0x0069->B:33:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x007b A[EDGE_INSN: B:53:0x007b->B:34:0x007b BREAK  A[LOOP:1: B:30:0x0069->B:33:0x0075], SYNTHETIC] */
    public static final byte[] osx7Pl0E(String input, int i10, int i11) {
        int i12;
        int i13;
        int iMK94T;
        input = input;
        Intrinsics.checkNotNullParameter(input, "input");
        byte[] bArr = new byte[16];
        int i14 = i10;
        int i15 = 0;
        int i16 = -1;
        int i17 = -1;
        while (i14 < i11) {
            if (i15 == 16) {
                return null;
            }
            int i18 = i14 + 2;
            if (i18 <= i11 && StringsKt.startsWith$default(input, "::", i14, false, 4, (Object) null)) {
                if (i16 != -1) {
                    return null;
                }
                i15 += 2;
                if (i18 == i11) {
                    i16 = i15;
                    break;
                }
                i16 = i15;
                i17 = i18;
                i12 = 0;
                i14 = i17;
                while (i14 < i11) {
                    iMK94T = GU39Hcg.mK94T(input.charAt(i14));
                    if (iMK94T != -1) {
                        break;
                        break;
                    }
                    i12 = (i12 << 4) + iMK94T;
                    i14++;
                }
                i13 = i14 - i17;
                if (i13 != 0) {
                }
                return null;
            }
            if (i15 != 0) {
                if (!StringsKt.startsWith$default(input, SFMiYa.COLON, i14, false, 4, (Object) null)) {
                    if (!StringsKt.startsWith$default(input, ".", i14, false, 4, (Object) null) || !ivfTYNl(input, i17, i11, bArr, i15 - 2)) {
                        return null;
                    }
                    i15 += 2;
                    break;
                }
                i14++;
            }
            i17 = i14;
            i12 = 0;
            i14 = i17;
            while (i14 < i11) {
                iMK94T = GU39Hcg.mK94T(input.charAt(i14));
                if (iMK94T != -1) {
                    break;
                }
                i12 = (i12 << 4) + iMK94T;
                i14++;
            }
            i13 = i14 - i17;
            if (i13 != 0 || i13 > 4) {
                return null;
            }
            int i19 = i15 + 1;
            bArr[i15] = (byte) ((i12 >>> 8) & 255);
            i15 += 2;
            bArr[i19] = (byte) (i12 & 255);
        }
        if (i15 != 16) {
            if (i16 == -1) {
                return null;
            }
            ArraysKt.copyInto(bArr, bArr, 16 - (i15 - i16), i16, i15);
            ArraysKt.fill(bArr, (byte) 0, i16, (16 - i15) + i16);
        }
        return bArr;
    }

    public static final String qLLw0g(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) SFMiYa.COLON, false, 2, (Object) null)) {
            String strDUI84 = dUI84(str);
            if (strDUI84 == null || strDUI84.length() == 0 || eLbhX59K(strDUI84) || zDWsfFRp(strDUI84)) {
                return null;
            }
            return strDUI84;
        }
        byte[] bArrOsx7Pl0E = (StringsKt.startsWith$default(str, "[", false, 2, (Object) null) && StringsKt.endsWith$default(str, "]", false, 2, (Object) null)) ? osx7Pl0E(str, 1, str.length() - 1) : osx7Pl0E(str, 0, str.length());
        if (bArrOsx7Pl0E == null) {
            return null;
        }
        byte[] bArrAXYSYCVY = aXYSYCVY(bArrOsx7Pl0E);
        if (bArrAXYSYCVY.length == 16) {
            return rjljd6i(bArrAXYSYCVY);
        }
        if (bArrAXYSYCVY.length == 4) {
            return oZ7qYn(bArrAXYSYCVY);
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }

    public static final String rjljd6i(byte[] address) {
        Intrinsics.checkNotNullParameter(address, "address");
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < address.length) {
            int i14 = i12;
            while (i14 < 16 && address[i14] == 0 && address[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        while (i11 < address.length) {
            if (i11 == i10) {
                n1vNRFSd.bJd1xA(58);
                i11 += i13;
                if (i11 == 16) {
                    n1vNRFSd.bJd1xA(58);
                }
            } else {
                if (i11 > 0) {
                    n1vNRFSd.bJd1xA(58);
                }
                n1vNRFSd.ixFdeR((GU39Hcg.aXYSYCVY(address[i11], 255) << 8) | GU39Hcg.aXYSYCVY(address[i11 + 1], 255));
                i11 += 2;
            }
        }
        return n1vNRFSd.jdF33N();
    }

    public static final boolean zDWsfFRp(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        if (1 <= length && length < 254) {
            int i10 = 0;
            while (true) {
                String str2 = str;
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, '.', i10, false, 4, (Object) null);
                int length2 = iIndexOf$default == -1 ? str2.length() - i10 : iIndexOf$default - i10;
                if (1 <= length2 && length2 < 64) {
                    if (iIndexOf$default == -1 || iIndexOf$default == str2.length() - 1) {
                        break;
                    }
                    i10 = iIndexOf$default + 1;
                    str = str2;
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean zPJpxWz(byte[] bArr) {
        if (bArr.length != 16) {
            return false;
        }
        for (int i10 = 0; i10 < 10; i10++) {
            if (bArr[i10] != 0) {
                return false;
            }
        }
        return bArr[10] == -1 && bArr[11] == -1;
    }
}
