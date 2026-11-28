package Gr;

import java.util.Enumeration;
import java.util.Hashtable;
import kotlin.UByte;
import net.one97.storefront.customviews.PriceRangeSeekBar;

/* JADX INFO: loaded from: classes5.dex */
public class Jg4Z0Io9 implements org.bouncycastle.crypto.N1vNRFSd {
    public boolean aXYSYCVY;
    public static byte[] zDWsfFRp = {4, 10, 9, 2, 13, 8, 0, 14, 6, 11, 1, 12, 7, 15, 5, 3, 14, 11, 4, 12, 6, 13, 15, 10, 2, 3, 8, 1, 0, 7, 5, 9, 5, 8, 1, 13, 10, 3, 4, 2, 14, 15, 12, 7, 6, 0, 9, 11, 7, 13, 10, 1, 0, 8, 9, 15, 14, 4, 6, 12, 11, 2, 5, 3, 6, 12, 7, 1, 5, 15, 13, 8, 4, 10, 9, 14, 0, 3, 11, 2, 4, 11, 10, 0, 7, 2, 1, 13, 3, 6, 8, 5, 9, 12, 15, 14, 13, 11, 4, 1, 3, 15, 5, 9, 0, 10, 14, 7, 6, 8, 2, 12, 1, 15, 13, 0, 5, 7, 10, 4, 9, 2, 3, 14, 6, 11, 8, 12};
    public static byte[] ivfTYNl = {4, 2, 15, 5, 9, 1, 0, 8, 14, 3, 11, 12, 13, 7, 10, 6, 12, 9, 15, 14, 8, 1, 3, 10, 2, 7, 4, 13, 6, 0, 11, 5, 13, 8, 14, 12, 7, 3, 9, 10, 1, 5, 2, 4, 6, 15, 0, 11, 14, 9, 11, 2, 5, 15, 7, 1, 0, 13, 12, 6, 10, 4, 3, 8, 3, 14, 5, 9, 6, 8, 0, 13, 10, 11, 7, 12, 2, 1, 15, 4, 8, 15, 6, 11, 1, 9, 12, 5, 13, 3, 7, 10, 0, 14, 2, 4, 9, 11, 12, 0, 3, 6, 7, 5, 4, 8, 14, 15, 1, 10, 2, 13, 12, 6, 5, 2, 11, 0, 9, 13, 3, 14, 7, 10, 15, 4, 1, 8};
    public static byte[] osx7Pl0E = {9, 6, 3, 2, 8, 11, 1, 7, 10, 4, 14, 15, 12, 0, 13, 5, 3, 7, 14, 9, 8, 10, 15, 0, 5, 2, 6, 12, 11, 4, 13, 1, 14, 4, 6, 2, 11, 3, 13, 8, 12, 15, 5, 10, 0, 7, 1, 9, 14, 7, 10, 12, 13, 1, 3, 9, 0, 2, 11, 4, 15, 8, 5, 6, 11, 5, 1, 9, 8, 13, 15, 0, 14, 4, 2, 3, 12, 7, 10, 6, 3, 10, 13, 12, 1, 2, 0, 11, 7, 5, 9, 4, 8, 15, 14, 6, 1, 13, 2, 9, 7, 10, 6, 0, 8, 12, 4, 5, 15, 3, 11, 14, 11, 10, 15, 5, 0, 12, 14, 8, 6, 2, 3, 9, 1, 7, 13, 4};
    public static byte[] dUI84 = {8, 4, 11, 1, 3, 5, 0, 9, 2, 14, 10, 12, 13, 6, 7, 15, 0, 1, 2, 10, 4, 13, 5, 12, 9, 7, 3, 15, 11, 8, 6, 14, 14, 12, 0, 10, 9, 2, 13, 11, 7, 5, 8, 15, 3, 6, 1, 4, 7, 5, 0, 13, 11, 6, 1, 2, 3, 10, 12, 15, 4, 14, 9, 8, 2, 7, 12, 15, 9, 5, 10, 11, 1, 4, 0, 13, 6, 8, 14, 3, 8, 3, 2, 6, 4, 13, 14, 11, 12, 1, 7, 15, 10, 0, 9, 5, 5, 2, 10, 11, 9, 1, 12, 3, 7, 4, 13, 0, 6, 15, 8, 14, 0, 4, 11, 14, 8, 3, 7, 1, 10, 2, 9, 6, 15, 13, 5, 12};
    public static byte[] oZ7qYn = {1, 11, 12, 2, 9, 13, 0, 15, 4, 5, 8, 14, 10, 7, 6, 3, 0, 1, 7, 13, 11, 4, 5, 2, 8, 14, 15, 12, 9, 10, 6, 3, 8, 2, 5, 0, 4, 9, 15, 10, 3, 7, 12, 13, 6, 14, 1, 11, 3, 6, 0, 1, 5, 13, 10, 8, 11, 2, 9, 7, 14, 15, 12, 4, 8, 13, 11, 0, 4, 5, 1, 2, 9, 3, 12, 14, 6, 15, 10, 7, 12, 9, 11, 1, 8, 14, 2, 4, 7, 3, 6, 5, 10, 0, 15, 13, 10, 9, 6, 8, 13, 14, 2, 0, 15, 3, 5, 11, 4, 1, 12, 7, 7, 4, 0, 5, 10, 2, 15, 14, 12, 6, 1, 11, 13, 9, 3, 8};
    public static byte[] rjljd6i = {15, 12, 2, 10, 6, 4, 5, 0, 7, 9, 14, 13, 1, 11, 8, 3, 11, 6, 3, 4, 12, 15, 14, 2, 7, 13, 8, 0, 5, 10, 9, 1, 1, 12, 11, 0, 15, 14, 6, 5, 10, 13, 4, 8, 9, 3, 7, 2, 1, 5, 14, 12, 10, 7, 0, 13, 6, 2, 11, 4, 9, 3, 15, 8, 0, 12, 8, 9, 13, 2, 10, 11, 7, 3, 6, 5, 4, 14, 15, 1, 8, 0, 15, 3, 2, 5, 14, 11, 1, 10, 4, 7, 12, 9, 13, 6, 3, 0, 6, 15, 1, 14, 9, 2, 13, 8, 12, 4, 11, 10, 5, 7, 1, 10, 6, 8, 15, 11, 0, 4, 12, 3, 5, 9, 7, 13, 2, 14};
    public static byte[] zPJpxWz = {12, 4, 6, 2, 10, 5, 11, 9, 14, 8, 13, 7, 0, 3, 15, 1, 6, 8, 2, 3, 9, 10, 5, 12, 1, 14, 4, 7, 11, 13, 0, 15, 11, 3, 5, 8, 2, 15, 10, 13, 14, 1, 7, 4, 12, 9, 6, 0, 12, 8, 2, 1, 13, 4, 15, 6, 7, 0, 10, 5, 3, 14, 9, 11, 7, 15, 5, 10, 8, 1, 6, 13, 0, 9, 3, 14, 11, 4, 2, 12, 5, 13, 15, 6, 9, 2, 12, 10, 11, 7, 8, 1, 4, 3, 14, 0, 8, 14, 2, 5, 6, 9, 1, 12, 15, 4, 11, 0, 13, 10, 3, 7, 1, 7, 14, 13, 0, 5, 8, 3, 4, 15, 10, 6, 9, 12, 11, 2};
    public static byte[] qLLw0g = {4, 10, 9, 2, 13, 8, 0, 14, 6, 11, 1, 12, 7, 15, 5, 3, 14, 11, 4, 12, 6, 13, 15, 10, 2, 3, 8, 1, 0, 7, 5, 9, 5, 8, 1, 13, 10, 3, 4, 2, 14, 15, 12, 7, 6, 0, 9, 11, 7, 13, 10, 1, 0, 8, 9, 15, 14, 4, 6, 12, 11, 2, 5, 3, 6, 12, 7, 1, 5, 15, 13, 8, 4, 10, 9, 14, 0, 3, 11, 2, 4, 11, 10, 0, 7, 2, 1, 13, 3, 6, 8, 5, 9, 12, 15, 14, 13, 11, 4, 1, 3, 15, 5, 9, 0, 10, 14, 7, 6, 8, 2, 12, 1, 15, 13, 0, 5, 7, 10, 4, 9, 2, 3, 14, 6, 11, 8, 12};
    public static byte[] q1ORKN = {10, 4, 5, 6, 8, 1, 3, 7, 13, 12, 14, 0, 9, 2, 11, 15, 5, 15, 4, 0, 2, 13, 11, 9, 1, 7, 6, 3, 12, 14, 10, 8, 7, 15, 12, 14, 9, 4, 1, 0, 3, 11, 5, 2, 6, 10, 8, 13, 4, 10, 7, 12, 0, 15, 2, 8, 14, 1, 6, 5, 13, 11, 9, 3, 7, 6, 4, 11, 9, 12, 2, 10, 1, 8, 0, 14, 15, 13, 3, 5, 7, 6, 2, 4, 13, 9, 15, 0, 10, 1, 5, 11, 8, 14, 12, 3, 13, 14, 4, 1, 7, 0, 5, 10, 3, 12, 8, 15, 6, 2, 9, 11, 1, 3, 10, 9, 5, 11, 4, 15, 8, 6, 7, 14, 13, 0, 2, 12};
    public static Hashtable uTIfLNK0 = new Hashtable();
    public int[] eszJ2B0a = null;
    public byte[] eLbhX59K = zDWsfFRp;

    static {
        dUI84("Default", zDWsfFRp);
        dUI84("E-TEST", ivfTYNl);
        dUI84("E-A", osx7Pl0E);
        dUI84("E-B", dUI84);
        dUI84("E-C", oZ7qYn);
        dUI84("E-D", rjljd6i);
        dUI84("Param-Z", zPJpxWz);
        dUI84("D-TEST", qLLw0g);
        dUI84("D-A", q1ORKN);
    }

    public Jg4Z0Io9() {
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 178));
    }

    public static void dUI84(String str, byte[] bArr) {
        uTIfLNK0.put(wt.AXWzg4r.q1ORKN(str), bArr);
    }

    private int oZ7qYn(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] << 24) & p497q7.SFMiYa.QR_KEY_BLACK) + ((bArr[i10 + 2] << 16) & 16711680) + ((bArr[i10 + 1] << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK) + (bArr[i10] & UByte.MAX_VALUE);
    }

    private void q1ORKN(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >>> 24);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11] = (byte) i10;
    }

    public static String qLLw0g(byte[] bArr) {
        Enumeration enumerationKeys = uTIfLNK0.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            if (wt.MY3jR.eLbhX59K((byte[]) uTIfLNK0.get(str), bArr)) {
                return str;
            }
        }
        throw new IllegalArgumentException("SBOX provided did not map to a known one");
    }

    private int[] rjljd6i(boolean z10, byte[] bArr) {
        this.aXYSYCVY = z10;
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
        }
        int[] iArr = new int[8];
        for (int i10 = 0; i10 != 8; i10++) {
            iArr[i10] = oZ7qYn(bArr, i10 * 4);
        }
        return iArr;
    }

    public static byte[] zPJpxWz(String str) {
        byte[] bArr = (byte[]) uTIfLNK0.get(wt.AXWzg4r.q1ORKN(str));
        if (bArr != null) {
            return wt.MY3jR.oZ7qYn(bArr);
        }
        throw new IllegalArgumentException("Unknown S-Box - possible types: \"Default\", \"E-Test\", \"E-A\", \"E-B\", \"E-C\", \"E-D\", \"Param-Z\", \"D-Test\", \"D-A\".");
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = this.eszJ2B0a;
        if (iArr == null) {
            throw new IllegalStateException("GOST28147 engine not initialised");
        }
        if (i10 + 8 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 8 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        ivfTYNl(iArr, bArr, i10, bArr2, i11);
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "GOST28147";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (jqavh instanceof Or.Q5YIo) {
            Or.Q5YIo q5YIo = (Or.Q5YIo) jqavh;
            byte[] bArrAXYSYCVY = q5YIo.aXYSYCVY();
            if (bArrAXYSYCVY.length != zDWsfFRp.length) {
                throw new IllegalArgumentException("invalid S-box passed to GOST28147 init");
            }
            this.eLbhX59K = wt.MY3jR.oZ7qYn(bArrAXYSYCVY);
            if (q5YIo.eszJ2B0a() != null) {
                this.eszJ2B0a = rjljd6i(z10, ((Or.VX4rr) q5YIo.eszJ2B0a()).aXYSYCVY());
            }
        } else if (jqavh instanceof Or.VX4rr) {
            this.eszJ2B0a = rjljd6i(z10, ((Or.VX4rr) jqavh).aXYSYCVY());
        } else if (jqavh != null) {
            throw new IllegalArgumentException("invalid parameter passed to GOST28147 init - " + jqavh.getClass().getName());
        }
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 178, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    public final void ivfTYNl(int[] iArr, byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13;
        int iOZ7qYn = oZ7qYn(bArr, i10);
        int iOZ7qYn2 = oZ7qYn(bArr, i10 + 4);
        int i14 = 7;
        if (this.aXYSYCVY) {
            for (int i15 = 0; i15 < 3; i15++) {
                int i16 = 0;
                while (i16 < 8) {
                    int iOsx7Pl0E = iOZ7qYn2 ^ osx7Pl0E(iOZ7qYn, iArr[i16]);
                    i16++;
                    int i17 = iOZ7qYn;
                    iOZ7qYn = iOsx7Pl0E;
                    iOZ7qYn2 = i17;
                }
            }
            i12 = iOZ7qYn2;
            i13 = iOZ7qYn;
            while (i14 > 0) {
                int iOsx7Pl0E2 = i12 ^ osx7Pl0E(i13, iArr[i14]);
                i14--;
                i12 = i13;
                i13 = iOsx7Pl0E2;
            }
        } else {
            int i18 = 0;
            while (i18 < 8) {
                int iOsx7Pl0E3 = iOZ7qYn2 ^ osx7Pl0E(iOZ7qYn, iArr[i18]);
                i18++;
                int i19 = iOZ7qYn;
                iOZ7qYn = iOsx7Pl0E3;
                iOZ7qYn2 = i19;
            }
            i12 = iOZ7qYn2;
            i13 = iOZ7qYn;
            for (int i20 = 0; i20 < 3; i20++) {
                int i21 = 7;
                while (i21 >= 0 && (i20 != 2 || i21 != 0)) {
                    int iOsx7Pl0E4 = i12 ^ osx7Pl0E(i13, iArr[i21]);
                    i21--;
                    i12 = i13;
                    i13 = iOsx7Pl0E4;
                }
            }
        }
        int iOsx7Pl0E5 = osx7Pl0E(i13, iArr[0]) ^ i12;
        q1ORKN(i13, bArr2, i11);
        q1ORKN(iOsx7Pl0E5, bArr2, i11 + 4);
    }

    public final int osx7Pl0E(int i10, int i11) {
        int i12 = i11 + i10;
        byte[] bArr = this.eLbhX59K;
        int i13 = bArr[i12 & 15] + (bArr[((i12 >> 4) & 15) + 16] << 4) + (bArr[((i12 >> 8) & 15) + 32] << 8) + (bArr[((i12 >> 12) & 15) + 48] << 12) + (bArr[((i12 >> 16) & 15) + 64] << 16) + (bArr[((i12 >> 20) & 15) + 80] << 20) + (bArr[((i12 >> 24) & 15) + 96] << 24) + (bArr[((i12 >> 28) & 15) + 112] << 28);
        return (i13 << 11) | (i13 >>> 21);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
