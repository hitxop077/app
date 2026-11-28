package p269io.netty.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collection;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Gyx10a {
    public static final Inet6Address aXYSYCVY;
    public static final boolean dUI84;
    public static final InetAddress eLbhX59K;
    public static final Inet4Address eszJ2B0a;
    public static final Collection ivfTYNl;
    public static final boolean oZ7qYn;
    public static final int osx7Pl0E;
    public static final LNd998w rjljd6i;
    public static final NetworkInterface zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PrivilegedAction {
        public AAnYcst() {
        }

        /* JADX WARN: Code duplicated, block: B:57:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Integer run() throws Throwable {
            int iIntValue;
            BufferedReader bufferedReader;
            Exception e10;
            Integer numSMxPLer;
            if (U080F.pXVfQS()) {
                iIntValue = 200;
            } else {
                iIntValue = U080F.akPTh9t() ? 128 : 4096;
            }
            File file = new File("/proc/sys/net/core/somaxconn");
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    if (file.exists()) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new p269io.netty.util.internal.MY3jR(new FileInputStream(file))));
                        try {
                            try {
                                iIntValue = Integer.parseInt(bufferedReader.readLine());
                                if (Gyx10a.rjljd6i.isDebugEnabled()) {
                                    Gyx10a.rjljd6i.debug("{}: {}", file, Integer.valueOf(iIntValue));
                                }
                                bufferedReader2 = bufferedReader;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader2 = bufferedReader;
                                if (bufferedReader2 != null) {
                                    try {
                                        bufferedReader2.close();
                                    } catch (Exception unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e11) {
                            e10 = e11;
                            if (Gyx10a.rjljd6i.isDebugEnabled()) {
                                Gyx10a.rjljd6i.debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue), e10);
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return Integer.valueOf(iIntValue);
                        }
                    } else {
                        if (LksRT6.zDWsfFRp("io.netty.net.somaxconn.trySysctl", false)) {
                            numSMxPLer = Gyx10a.sMxPLer("kern.ipc.somaxconn");
                            if (numSMxPLer == null) {
                                numSMxPLer = Gyx10a.sMxPLer("kern.ipc.soacceptqueue");
                                if (numSMxPLer != null) {
                                    iIntValue = numSMxPLer.intValue();
                                }
                            } else {
                                iIntValue = numSMxPLer.intValue();
                            }
                        } else {
                            numSMxPLer = null;
                        }
                        if (numSMxPLer == null) {
                            Gyx10a.rjljd6i.debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue));
                        }
                    }
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                } catch (Exception e12) {
                    bufferedReader = null;
                    e10 = e12;
                } catch (Throwable th3) {
                    th = th3;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
            }
            return Integer.valueOf(iIntValue);
        }
    }

    static {
        boolean zZDWsfFRp = LksRT6.zDWsfFRp("java.net.preferIPv4Stack", false);
        dUI84 = zZDWsfFRp;
        LNd998w lNd998wAXYSYCVY = N1vNRFSd.aXYSYCVY(Gyx10a.class);
        rjljd6i = lNd998wAXYSYCVY;
        String strELbhX59K = LksRT6.eLbhX59K("java.net.preferIPv6Addresses", SDKConstants.FALSE);
        if ("true".equalsIgnoreCase(strELbhX59K.trim())) {
            oZ7qYn = true;
        } else {
            oZ7qYn = false;
        }
        lNd998wAXYSYCVY.debug("-Djava.net.preferIPv4Stack: {}", Boolean.valueOf(zZDWsfFRp));
        lNd998wAXYSYCVY.debug("-Djava.net.preferIPv6Addresses: {}", strELbhX59K);
        Collection collectionZDWsfFRp = NUIvmoc.zDWsfFRp();
        ivfTYNl = collectionZDWsfFRp;
        Inet4Address inet4AddressEszJ2B0a = NUIvmoc.eszJ2B0a();
        eszJ2B0a = inet4AddressEszJ2B0a;
        Inet6Address inet6AddressAXYSYCVY = NUIvmoc.aXYSYCVY();
        aXYSYCVY = inet6AddressAXYSYCVY;
        NUIvmoc.MY3jR mY3jRELbhX59K = NUIvmoc.eLbhX59K(collectionZDWsfFRp, inet4AddressEszJ2B0a, inet6AddressAXYSYCVY);
        zDWsfFRp = mY3jRELbhX59K.aXYSYCVY();
        eLbhX59K = mY3jRELbhX59K.eszJ2B0a();
        osx7Pl0E = ((Integer) AccessController.doPrivileged(new AAnYcst())).intValue();
    }

    public static boolean bsO5Vo(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    public static byte[] c1pvtY(String str) {
        int iIndexOf = str.indexOf(46, 1);
        byte bDUI84 = dUI84(str, 0, iIndexOf);
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(46, iIndexOf + 2);
        byte bDUI85 = dUI84(str, i10, iIndexOf2);
        int iIndexOf3 = str.indexOf(46, iIndexOf2 + 2);
        return new byte[]{bDUI84, bDUI85, dUI84(str, iIndexOf2 + 1, iIndexOf3), dUI84(str, iIndexOf3 + 1, str.length())};
    }

    public static byte dUI84(String str, int i10, int i11) {
        int iIvfTYNl = ivfTYNl(str, i10);
        int i12 = i10 + 1;
        if (i12 == i11) {
            return (byte) iIvfTYNl;
        }
        int iIvfTYNl2 = (iIvfTYNl * 10) + ivfTYNl(str, i12);
        int i13 = i10 + 2;
        return i13 == i11 ? (byte) iIvfTYNl2 : (byte) ((iIvfTYNl2 * 10) + ivfTYNl(str, i13));
    }

    public static byte[] eLbhX59K(String str) {
        if (mTWLV(str)) {
            return c1pvtY(str);
        }
        if (!n84TFkA9(str)) {
            return null;
        }
        if (str.charAt(0) == '[') {
            str = str.substring(1, str.length() - 1);
        }
        int iIndexOf = str.indexOf(37);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return osx7Pl0E(str, true);
    }

    public static int ivfTYNl(String str, int i10) {
        return str.charAt(i10) - '0';
    }

    public static boolean jAM6dcNA(CharSequence charSequence, int i10, int i11) {
        int iRtsRj;
        int iRtsRj2;
        int iRtsRj3;
        int i12 = i11 - i10;
        return i12 <= 15 && i12 >= 7 && (iRtsRj = RFQ3AA8.rtsRj(charSequence, '.', i10 + 1)) > 0 && rtsRj(charSequence, i10, iRtsRj) && (iRtsRj2 = RFQ3AA8.rtsRj(charSequence, '.', iRtsRj + 2)) > 0 && rtsRj(charSequence, iRtsRj + 1, iRtsRj2) && (iRtsRj3 = RFQ3AA8.rtsRj(charSequence, '.', iRtsRj2 + 2)) > 0 && rtsRj(charSequence, iRtsRj2 + 1, iRtsRj3) && rtsRj(charSequence, iRtsRj3 + 1, i11);
    }

    public static boolean mTWLV(String str) {
        return rJCQt16(str, 0, str.length());
    }

    public static boolean n84TFkA9(String str) {
        return oyaOvpOs(str);
    }

    public static boolean oZ7qYn() {
        return dUI84;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0181  */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x018f, code lost:
    
        if (r7 > 2) goto L120;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] osx7Pl0E(java.lang.CharSequence r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.netty.util.Gyx10a.osx7Pl0E(java.lang.CharSequence, boolean):byte[]");
    }

    public static boolean oyaOvpOs(CharSequence charSequence) {
        int i10;
        int i11;
        int length = charSequence.length();
        int i12 = 2;
        if (length < 2) {
            return false;
        }
        char cCharAt = charSequence.charAt(0);
        if (cCharAt == '[') {
            length--;
            if (charSequence.charAt(length) != ']') {
                return false;
            }
            cCharAt = charSequence.charAt(1);
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (cCharAt != ':') {
            i11 = -1;
            i12 = 0;
        } else {
            if (charSequence.charAt(i10 + 1) != ':') {
                return false;
            }
            int i13 = i10;
            i10 += 2;
            i11 = i13;
        }
        int i14 = 0;
        for (int i15 = i10; i15 < length; i15++) {
            char cCharAt2 = charSequence.charAt(i15);
            if (!zPJpxWz(cCharAt2)) {
                if (cCharAt2 == '%') {
                    length = i15;
                    break;
                }
                if (cCharAt2 == '.') {
                    if ((i11 < 0 && i12 != 6) || ((i12 == 7 && i11 >= i10) || i12 > 7)) {
                        return false;
                    }
                    int i16 = i15 - i14;
                    int i17 = i16 - 2;
                    if (q1ORKN(charSequence.charAt(i17))) {
                        if (!q1ORKN(charSequence.charAt(i16 - 3)) || !q1ORKN(charSequence.charAt(i16 - 4)) || !q1ORKN(charSequence.charAt(i16 - 5))) {
                            return false;
                        }
                        i17 = i16 - 7;
                    }
                    while (i17 >= i10) {
                        char cCharAt3 = charSequence.charAt(i17);
                        if (cCharAt3 != '0' && cCharAt3 != ':') {
                            return false;
                        }
                        i17--;
                    }
                    int iRtsRj = RFQ3AA8.rtsRj(charSequence, '%', i16 + 7);
                    if (iRtsRj >= 0) {
                        length = iRtsRj;
                    }
                    return yxejkub(charSequence, i16, length);
                }
                if (cCharAt2 != ':' || i12 > 7) {
                    return false;
                }
                int i18 = i15 - 1;
                if (charSequence.charAt(i18) != ':') {
                    i14 = 0;
                } else {
                    if (i11 >= 0) {
                        return false;
                    }
                    i11 = i18;
                }
                i12++;
            } else {
                if (i14 >= 4) {
                    return false;
                }
                i14++;
            }
        }
        if (i11 < 0) {
            return i12 == 7 && i14 > 0;
        }
        return i11 + 2 == length || (i14 > 0 && (i12 < 8 || i11 <= i10));
    }

    public static boolean q1ORKN(char c10) {
        return c10 == 'f' || c10 == 'F';
    }

    public static boolean qLLw0g(byte[] bArr, int i10, int i11, int i12) {
        boolean z10 = i12 + i11 >= 14;
        return i10 <= 12 && i10 >= 2 && (!z10 || i11 < 12) && uTIfLNK0(bArr[i10 + (-1)], bArr[i10 + (-2)], z10) && U080F.zlPyDfl(bArr, 0, i10 + (-3));
    }

    public static boolean rJCQt16(String str, int i10, int i11) {
        int iIndexOf;
        int iIndexOf2;
        int iIndexOf3;
        int i12 = i11 - i10;
        return i12 <= 15 && i12 >= 7 && (iIndexOf = str.indexOf(46, i10 + 1)) > 0 && rtsRj(str, i10, iIndexOf) && (iIndexOf2 = str.indexOf(46, iIndexOf + 2)) > 0 && rtsRj(str, iIndexOf + 1, iIndexOf2) && (iIndexOf3 = str.indexOf(46, iIndexOf2 + 2)) > 0 && rtsRj(str, iIndexOf2 + 1, iIndexOf3) && rtsRj(str, iIndexOf3 + 1, i11);
    }

    public static boolean rjljd6i() {
        return oZ7qYn;
    }

    public static boolean rtsRj(CharSequence charSequence, int i10, int i11) {
        char cCharAt;
        char cCharAt2;
        int i12 = i11 - i10;
        if (i12 >= 1 && i12 <= 3 && (cCharAt = charSequence.charAt(i10)) >= '0') {
            if (i12 == 3) {
                char cCharAt3 = charSequence.charAt(i10 + 1);
                return cCharAt3 >= '0' && (cCharAt2 = charSequence.charAt(i10 + 2)) >= '0' && ((cCharAt <= '1' && cCharAt3 <= '9' && cCharAt2 <= '9') || (cCharAt == '2' && cCharAt3 <= '5' && (cCharAt2 <= '5' || (cCharAt3 < '5' && cCharAt2 <= '9'))));
            }
            if (cCharAt <= '9' && (i12 == 1 || bsO5Vo(charSequence.charAt(i10 + 1)))) {
                return true;
            }
        }
        return false;
    }

    public static Integer sMxPLer(String str) throws IOException {
        Process processStart = new ProcessBuilder("sysctl", str).start();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new p269io.netty.util.internal.MY3jR(processStart.getInputStream())));
            try {
                String line = bufferedReader.readLine();
                if (line != null && line.startsWith(str)) {
                    int length = line.length();
                    while (true) {
                        length--;
                        if (length <= str.length()) {
                            break;
                        }
                        if (!Character.isDigit(line.charAt(length))) {
                            Integer numValueOf = Integer.valueOf(line.substring(length + 1));
                            bufferedReader.close();
                            processStart.destroy();
                            return numValueOf;
                        }
                    }
                }
                bufferedReader.close();
                processStart.destroy();
                return null;
            } catch (Throwable th2) {
                bufferedReader.close();
                throw th2;
            }
        } catch (Throwable th3) {
            processStart.destroy();
            throw th3;
        }
    }

    public static boolean uTIfLNK0(byte b10, byte b11, boolean z10) {
        if (b10 != b11) {
            return false;
        }
        if (b10 != 0) {
            return !z10 && b11 == -1;
        }
        return true;
    }

    public static boolean uYRSwDm(RFQ3AA8 rfq3aa8, int i10, int i11) {
        int iJAM6dcNA;
        int iJAM6dcNA2;
        int iJAM6dcNA3;
        int i12 = i11 - i10;
        return i12 <= 15 && i12 >= 7 && (iJAM6dcNA = rfq3aa8.jAM6dcNA('.', i10 + 1)) > 0 && rtsRj(rfq3aa8, i10, iJAM6dcNA) && (iJAM6dcNA2 = rfq3aa8.jAM6dcNA('.', iJAM6dcNA + 2)) > 0 && rtsRj(rfq3aa8, iJAM6dcNA + 1, iJAM6dcNA2) && (iJAM6dcNA3 = rfq3aa8.jAM6dcNA('.', iJAM6dcNA2 + 2)) > 0 && rtsRj(rfq3aa8, iJAM6dcNA2 + 1, iJAM6dcNA3) && rtsRj(rfq3aa8, iJAM6dcNA3 + 1, i11);
    }

    public static boolean yxejkub(CharSequence charSequence, int i10, int i11) {
        if (charSequence instanceof String) {
            return rJCQt16((String) charSequence, i10, i11);
        }
        return charSequence instanceof RFQ3AA8 ? uYRSwDm((RFQ3AA8) charSequence, i10, i11) : jAM6dcNA(charSequence, i10, i11);
    }

    public static InetAddress zDWsfFRp(String str) {
        if (mTWLV(str)) {
            try {
                return InetAddress.getByAddress(c1pvtY(str));
            } catch (UnknownHostException e10) {
                throw new IllegalStateException(e10);
            }
        }
        if (!n84TFkA9(str)) {
            return null;
        }
        if (str.charAt(0) == '[') {
            str = str.substring(1, str.length() - 1);
        }
        int iIndexOf = str.indexOf(37);
        if (iIndexOf < 0) {
            byte[] bArrOsx7Pl0E = osx7Pl0E(str, true);
            if (bArrOsx7Pl0E == null) {
                return null;
            }
            try {
                return InetAddress.getByAddress(bArrOsx7Pl0E);
            } catch (UnknownHostException e11) {
                throw new IllegalStateException(e11);
            }
        }
        try {
            int i10 = Integer.parseInt(str.substring(iIndexOf + 1));
            byte[] bArrOsx7Pl0E2 = osx7Pl0E(str.substring(0, iIndexOf), true);
            if (bArrOsx7Pl0E2 == null) {
                return null;
            }
            try {
                return Inet6Address.getByAddress((String) null, bArrOsx7Pl0E2, i10);
            } catch (UnknownHostException e12) {
                throw new IllegalStateException(e12);
            }
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static boolean zPJpxWz(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return true;
        }
        if (c10 < 'A' || c10 > 'F') {
            return c10 >= 'a' && c10 <= 'f';
        }
        return true;
    }
}
