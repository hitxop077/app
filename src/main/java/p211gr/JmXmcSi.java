package p211gr;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class JmXmcSi extends RkdvoZ {
    public static final UvR31Td gmzPK = new MY3jR(JmXmcSi.class, 6);
    public static final ConcurrentMap zYD7SXW6 = new ConcurrentHashMap();
    public final byte[] njNibPNp;
    public String vo5p9AUA;

    public static class AAnYcst {
        public final byte[] aXYSYCVY;
        public final int eszJ2B0a;

        public AAnYcst(byte[] bArr) {
            this.eszJ2B0a = wt.MY3jR.z3luKc(bArr);
            this.aXYSYCVY = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof AAnYcst) {
                return wt.MY3jR.eLbhX59K(this.aXYSYCVY, ((AAnYcst) obj).aXYSYCVY);
            }
            return false;
        }

        public int hashCode() {
            return this.eszJ2B0a;
        }
    }

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return JmXmcSi.egsKh(bcXKTU.egsKh(), false);
        }
    }

    public JmXmcSi(String str) {
        fk0tr(str);
        byte[] bArrHOK23P5 = hOK23P5(str);
        wtGiK9b(bArrHOK23P5.length);
        this.njNibPNp = bArrHOK23P5;
        this.vo5p9AUA = str;
    }

    public static boolean aNB31q(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2' || !PGzD6265.d3penA(str, 2)) {
            return false;
        }
        if (cCharAt == '2' || str.length() == 3 || str.charAt(3) == '.') {
            return true;
        }
        return (str.length() == 4 || str.charAt(4) == '.') && str.charAt(2) < '4';
    }

    public static JmXmcSi ceTXybVl(byte[] bArr) {
        if (bArr != null) {
            return egsKh(bArr, true);
        }
        throw new NullPointerException("'contents' cannot be null");
    }

    public static JmXmcSi egsKh(byte[] bArr, boolean z10) {
        wtGiK9b(bArr.length);
        JmXmcSi jmXmcSi = (JmXmcSi) zYD7SXW6.get(new AAnYcst(bArr));
        if (jmXmcSi != null) {
            return jmXmcSi;
        }
        if (!PGzD6265.ceTXybVl(bArr)) {
            throw new IllegalArgumentException("invalid OID contents");
        }
        if (z10) {
            bArr = wt.MY3jR.oZ7qYn(bArr);
        }
        return new JmXmcSi(bArr, null);
    }

    public static void fk0tr(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16385) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
        if (aNB31q(str)) {
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid OID");
    }

    private static byte[] hOK23P5(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Wl27nX2 wl27nX2 = new Wl27nX2(str);
        int i10 = Integer.parseInt(wl27nX2.aXYSYCVY()) * 40;
        String strAXYSYCVY = wl27nX2.aXYSYCVY();
        if (strAXYSYCVY.length() <= 18) {
            PGzD6265.ydGaB1bU(byteArrayOutputStream, ((long) i10) + Long.parseLong(strAXYSYCVY));
        } else {
            PGzD6265.aNB31q(byteArrayOutputStream, new BigInteger(strAXYSYCVY).add(BigInteger.valueOf(i10)));
        }
        while (wl27nX2.eszJ2B0a()) {
            String strAXYSYCVY2 = wl27nX2.aXYSYCVY();
            if (strAXYSYCVY2.length() <= 18) {
                PGzD6265.ydGaB1bU(byteArrayOutputStream, Long.parseLong(strAXYSYCVY2));
            } else {
                PGzD6265.aNB31q(byteArrayOutputStream, new BigInteger(strAXYSYCVY2));
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static JmXmcSi myMyVU(AfGFIA afGFIA, boolean z10) {
        if (!z10 && !afGFIA.pXVfQS() && afGFIA.wZvYQ()) {
            RkdvoZ aSN1Primitive = afGFIA.myMyVU().toASN1Primitive();
            if (!(aSN1Primitive instanceof JmXmcSi)) {
                return ceTXybVl(Jg4Z0Io9.fk0tr(aSN1Primitive).egsKh());
            }
        }
        return (JmXmcSi) gmzPK.ivfTYNl(afGFIA, z10);
    }

    private static String sVizei(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        BigInteger bigIntegerShiftLeft = null;
        long j10 = 0;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            byte b10 = bArr[i10];
            if (j10 <= 72057594037927808L) {
                long j11 = j10 + ((long) (b10 & ByteCompanionObject.MAX_VALUE));
                if ((b10 & ByteCompanionObject.MIN_VALUE) == 0) {
                    if (z10) {
                        if (j11 < 40) {
                            sb2.append('0');
                        } else if (j11 < 80) {
                            sb2.append('1');
                            j11 -= 40;
                        } else {
                            sb2.append('2');
                            j11 -= 80;
                        }
                        z10 = false;
                    }
                    sb2.append('.');
                    sb2.append(j11);
                    j10 = 0;
                } else {
                    j10 = j11 << 7;
                }
            } else {
                if (bigIntegerShiftLeft == null) {
                    bigIntegerShiftLeft = BigInteger.valueOf(j10);
                }
                BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b10 & ByteCompanionObject.MAX_VALUE));
                if ((b10 & ByteCompanionObject.MIN_VALUE) == 0) {
                    if (z10) {
                        sb2.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z10 = false;
                    }
                    sb2.append('.');
                    sb2.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j10 = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        return sb2.toString();
    }

    public static JmXmcSi sgXstV(Object obj) {
        if (obj == null || (obj instanceof JmXmcSi)) {
            return (JmXmcSi) obj;
        }
        if (obj instanceof XbU7b) {
            RkdvoZ aSN1Primitive = ((XbU7b) obj).toASN1Primitive();
            if (aSN1Primitive instanceof JmXmcSi) {
                return (JmXmcSi) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (JmXmcSi) gmzPK.aXYSYCVY((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static void wtGiK9b(int i10) {
        if (i10 > 4096) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
    }

    public static JmXmcSi yiLiUsMh(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16385 || !aNB31q(str)) {
            return null;
        }
        byte[] bArrHOK23P5 = hOK23P5(str);
        if (bArrHOK23P5.length <= 4096) {
            return new JmXmcSi(bArrHOK23P5, str);
        }
        return null;
    }

    public synchronized String d3penA() {
        try {
            if (this.vo5p9AUA == null) {
                this.vo5p9AUA = sVizei(this.njNibPNp);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.vo5p9AUA;
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return false;
    }

    public boolean fIz14cTt(JmXmcSi jmXmcSi) {
        byte[] bArr = this.njNibPNp;
        byte[] bArr2 = jmXmcSi.njNibPNp;
        int length = bArr2.length;
        return bArr.length > length && wt.MY3jR.aXYSYCVY(bArr, 0, length, bArr2, 0, length);
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return wt.MY3jR.z3luKc(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 6, this.njNibPNp);
    }

    public JmXmcSi nyeBEo(String str) {
        PGzD6265.wtGiK9b(str);
        byte[] bArrSgXstV = PGzD6265.sgXstV(str);
        wtGiK9b(this.njNibPNp.length + bArrSgXstV.length);
        return new JmXmcSi(wt.MY3jR.mTWLV(this.njNibPNp, bArrSgXstV), d3penA() + "." + str);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    public String toString() {
        return d3penA();
    }

    public JmXmcSi ydGaB1bU() {
        AAnYcst aAnYcst = new AAnYcst(this.njNibPNp);
        ConcurrentMap concurrentMap = zYD7SXW6;
        JmXmcSi jmXmcSi = (JmXmcSi) concurrentMap.get(aAnYcst);
        if (jmXmcSi != null) {
            return jmXmcSi;
        }
        synchronized (concurrentMap) {
            try {
                if (concurrentMap.containsKey(aAnYcst)) {
                    return (JmXmcSi) concurrentMap.get(aAnYcst);
                }
                concurrentMap.put(aAnYcst, this);
                return this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (this == rkdvoZ) {
            return true;
        }
        if (rkdvoZ instanceof JmXmcSi) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((JmXmcSi) rkdvoZ).njNibPNp);
        }
        return false;
    }

    public JmXmcSi(byte[] bArr, String str) {
        this.njNibPNp = bArr;
        this.vo5p9AUA = str;
    }
}
