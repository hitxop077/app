package Es;

import java.io.IOException;
import java.io.OutputStream;
import p754yr.EY5bX;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class VI3TfJlk {
    public static byte[] aXYSYCVY(VVpVRy vVpVRy, int i10, EY5bX eY5bX, char[] cArr) {
        return eszJ2B0a(vVpVRy.get(eY5bX != null ? eY5bX.aXYSYCVY() : 1), i10, eY5bX, cArr);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00de A[Catch: IOException -> 0x00ec, TryCatch #0 {IOException -> 0x00ec, blocks: (B:23:0x005c, B:24:0x0062, B:29:0x0071, B:30:0x007e, B:33:0x0086, B:35:0x008c, B:36:0x0091, B:38:0x009d, B:39:0x00a3, B:46:0x00d2, B:48:0x00de, B:50:0x00e6, B:49:0x00e2, B:40:0x00a8, B:41:0x00c2, B:42:0x00c3, B:45:0x00cf, B:44:0x00c9), top: B:62:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2 A[Catch: IOException -> 0x00ec, TryCatch #0 {IOException -> 0x00ec, blocks: (B:23:0x005c, B:24:0x0062, B:29:0x0071, B:30:0x007e, B:33:0x0086, B:35:0x008c, B:36:0x0091, B:38:0x009d, B:39:0x00a3, B:46:0x00d2, B:48:0x00de, B:50:0x00e6, B:49:0x00e2, B:40:0x00a8, B:41:0x00c2, B:42:0x00c3, B:45:0x00cf, B:44:0x00c9), top: B:62:0x005c }] */
    public static byte[] eszJ2B0a(Bv3FS bv3FS, int i10, EY5bX eY5bX, char[] cArr) throws org.bouncycastle.openpgp.XbU7b {
        byte[] bArrAXYSYCVY;
        int i11;
        int i12 = 192;
        switch (i10) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 7:
            case 11:
                i12 = 128;
                break;
            case 2:
            case 8:
            case 12:
                break;
            case 6:
                i12 = 64;
                break;
            case 9:
            case 10:
            case 13:
                i12 = 256;
                break;
            default:
                throw new org.bouncycastle.openpgp.XbU7b("unknown symmetric algorithm: " + i10);
        }
        byte[] bArrQLLw0g = AXWzg4r.qLLw0g(cArr);
        int i13 = (i12 + 7) / 8;
        byte[] bArr = new byte[i13];
        if (eY5bX != null) {
            if (eY5bX.aXYSYCVY() != bv3FS.getAlgorithm()) {
                throw new org.bouncycastle.openpgp.XbU7b("s2k/digestCalculator mismatch");
            }
        } else if (bv3FS.getAlgorithm() != 1) {
            throw new org.bouncycastle.openpgp.XbU7b("digestCalculator not for MD5");
        }
        OutputStream outputStreamEszJ2B0a = bv3FS.eszJ2B0a();
        int length = 0;
        int i14 = 0;
        while (length < i13) {
            int i15 = 0;
            if (eY5bX != null) {
                while (i15 != i14) {
                    try {
                        outputStreamEszJ2B0a.write(0);
                        i15++;
                    } catch (IOException e10) {
                        throw new org.bouncycastle.openpgp.XbU7b("exception calculating digest: " + e10.getMessage(), e10);
                    }
                }
                byte[] bArrELbhX59K = eY5bX.eLbhX59K();
                int iOsx7Pl0E = eY5bX.osx7Pl0E();
                if (iOsx7Pl0E != 0) {
                    if (iOsx7Pl0E == 1) {
                        outputStreamEszJ2B0a.write(bArrELbhX59K);
                    } else {
                        if (iOsx7Pl0E != 3) {
                            throw new org.bouncycastle.openpgp.XbU7b("unknown S2K type: " + eY5bX.osx7Pl0E());
                        }
                        long jZDWsfFRp = eY5bX.zDWsfFRp();
                        outputStreamEszJ2B0a.write(bArrELbhX59K);
                        outputStreamEszJ2B0a.write(bArrQLLw0g);
                        int length2 = bArrELbhX59K.length + bArrQLLw0g.length;
                        while (true) {
                            long j10 = jZDWsfFRp - ((long) length2);
                            while (true) {
                                if (j10 > 0) {
                                    if (j10 < bArrELbhX59K.length) {
                                        outputStreamEszJ2B0a.write(bArrELbhX59K, 0, (int) j10);
                                    } else {
                                        outputStreamEszJ2B0a.write(bArrELbhX59K);
                                        jZDWsfFRp = j10 - ((long) bArrELbhX59K.length);
                                        if (jZDWsfFRp < bArrQLLw0g.length) {
                                            outputStreamEszJ2B0a.write(bArrQLLw0g, 0, (int) jZDWsfFRp);
                                            j10 = 0;
                                        } else {
                                            outputStreamEszJ2B0a.write(bArrQLLw0g);
                                            length2 = bArrQLLw0g.length;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                outputStreamEszJ2B0a.close();
                bArrAXYSYCVY = bv3FS.aXYSYCVY();
                i11 = i13 - length;
                if (bArrAXYSYCVY.length > i11) {
                    System.arraycopy(bArrAXYSYCVY, 0, bArr, length, i11);
                } else {
                    System.arraycopy(bArrAXYSYCVY, 0, bArr, length, bArrAXYSYCVY.length);
                }
                length += bArrAXYSYCVY.length;
                i14++;
            } else {
                while (i15 != i14) {
                    outputStreamEszJ2B0a.write(0);
                    i15++;
                }
            }
            outputStreamEszJ2B0a.write(bArrQLLw0g);
            outputStreamEszJ2B0a.close();
            bArrAXYSYCVY = bv3FS.aXYSYCVY();
            i11 = i13 - length;
            if (bArrAXYSYCVY.length > i11) {
                System.arraycopy(bArrAXYSYCVY, 0, bArr, length, i11);
            } else {
                System.arraycopy(bArrAXYSYCVY, 0, bArr, length, bArrAXYSYCVY.length);
            }
            length += bArrAXYSYCVY.length;
            i14++;
        }
        for (int i16 = 0; i16 != bArrQLLw0g.length; i16++) {
            bArrQLLw0g[i16] = 0;
        }
        return bArr;
    }
}
