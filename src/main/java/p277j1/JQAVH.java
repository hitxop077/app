package p277j1;

import com.google.zxing.XbU7b;
import easypay.manager.Constants;
import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH {
    public static String aXYSYCVY(String str, Bv3FS bv3FS, XbU7b xbU7b, XbU7b xbU7b2) {
        int iIvfTYNl = 0;
        W7Cnq5[] w7Cnq5Arr = {new MY3jR(), new RFQ3AA8(), new VVpVRy(), new SFMiYa(), new XbU7b(), new AAnYcst()};
        GU39Hcg gU39Hcg = new GU39Hcg(str);
        gU39Hcg.uYRSwDm(bv3FS);
        gU39Hcg.q1ORKN(xbU7b, xbU7b2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            gU39Hcg.jAM6dcNA((char) 236);
            gU39Hcg.uTIfLNK0(2);
            gU39Hcg.zDWsfFRp += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            gU39Hcg.jAM6dcNA((char) 237);
            gU39Hcg.uTIfLNK0(2);
            gU39Hcg.zDWsfFRp += 7;
        }
        while (gU39Hcg.rjljd6i()) {
            w7Cnq5Arr[iIvfTYNl].eszJ2B0a(gU39Hcg);
            if (gU39Hcg.ivfTYNl() >= 0) {
                iIvfTYNl = gU39Hcg.ivfTYNl();
                gU39Hcg.zPJpxWz();
            }
        }
        int iEszJ2B0a = gU39Hcg.eszJ2B0a();
        gU39Hcg.mTWLV();
        int iEszJ2B0a2 = gU39Hcg.dUI84().eszJ2B0a();
        if (iEszJ2B0a < iEszJ2B0a2 && iIvfTYNl != 0 && iIvfTYNl != 5 && iIvfTYNl != 4) {
            gU39Hcg.jAM6dcNA((char) 254);
        }
        StringBuilder sbAXYSYCVY = gU39Hcg.aXYSYCVY();
        if (sbAXYSYCVY.length() < iEszJ2B0a2) {
            sbAXYSYCVY.append((char) 129);
        }
        while (sbAXYSYCVY.length() < iEszJ2B0a2) {
            sbAXYSYCVY.append(yxejkub((char) 129, sbAXYSYCVY.length() + 1));
        }
        return gU39Hcg.aXYSYCVY().toString();
    }

    public static boolean dUI84(char c10) {
        return c10 >= 128 && c10 <= 255;
    }

    public static int eLbhX59K(float[] fArr, int[] iArr, int i10, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i11 = 0; i11 < 6; i11++) {
            int iCeil = (int) Math.ceil(fArr[i11]);
            iArr[i11] = iCeil;
            if (i10 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i10 = iCeil;
            }
            if (i10 == iCeil) {
                bArr[i11] = (byte) (bArr[i11] + 1);
            }
        }
        return i10;
    }

    public static int eszJ2B0a(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        if (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            while (osx7Pl0E(cCharAt) && i10 < length) {
                i11++;
                i10++;
                if (i10 < length) {
                    cCharAt = charSequence.charAt(i10);
                }
            }
        }
        return i11;
    }

    public static void ivfTYNl(char c10) {
        String hexString = Integer.toHexString(c10);
        throw new IllegalArgumentException("Illegal character: " + c10 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static boolean oZ7qYn(char c10) {
        if (c10 == ' ') {
            return true;
        }
        if (c10 < '0' || c10 > '9') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    public static boolean osx7Pl0E(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    public static boolean q1ORKN(char c10) {
        return false;
    }

    public static boolean qLLw0g(char c10) {
        if (uTIfLNK0(c10) || c10 == ' ') {
            return true;
        }
        if (c10 < '0' || c10 > '9') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    public static boolean rjljd6i(char c10) {
        return c10 >= ' ' && c10 <= '^';
    }

    public static boolean uTIfLNK0(char c10) {
        return c10 == '\r' || c10 == '*' || c10 == '>';
    }

    public static int uYRSwDm(CharSequence charSequence, int i10, int i11) {
        float[] fArr;
        float f10;
        if (i10 >= charSequence.length()) {
            return i11;
        }
        float f11 = 2.0f;
        float f12 = 1.0f;
        int i12 = 5;
        if (i11 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i11] = 0.0f;
        }
        int i13 = 0;
        while (true) {
            int i14 = i10 + i13;
            if (i14 == charSequence.length()) {
                byte[] bArr = new byte[6];
                int[] iArr = new int[6];
                int iELbhX59K = eLbhX59K(fArr, iArr, IntCompanionObject.MAX_VALUE, bArr);
                int iZDWsfFRp = zDWsfFRp(bArr);
                if (iArr[0] == iELbhX59K) {
                    return 0;
                }
                if (iZDWsfFRp == 1 && bArr[i12] > 0) {
                    return i12;
                }
                if (iZDWsfFRp == 1 && bArr[4] > 0) {
                    return 4;
                }
                if (iZDWsfFRp != 1 || bArr[2] <= 0) {
                    return (iZDWsfFRp != 1 || bArr[3] <= 0) ? 1 : 3;
                }
                return 2;
            }
            char cCharAt = charSequence.charAt(i14);
            i13++;
            if (osx7Pl0E(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
                f10 = f12;
            } else if (dUI84(cCharAt)) {
                f10 = f12;
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f11;
            } else {
                f10 = f12;
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + f10;
            }
            if (oZ7qYn(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (dUI84(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (zPJpxWz(cCharAt)) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (dUI84(cCharAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (qLLw0g(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (dUI84(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (rjljd6i(cCharAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (dUI84(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (q1ORKN(cCharAt)) {
                fArr[i12] = fArr[i12] + 4.0f;
            } else {
                fArr[i12] = fArr[i12] + f10;
            }
            if (i13 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                eLbhX59K(fArr, iArr2, IntCompanionObject.MAX_VALUE, bArr2);
                int iZDWsfFRp2 = zDWsfFRp(bArr2);
                int i15 = iArr2[0];
                int i16 = iArr2[i12];
                if (i15 < i16 && i15 < iArr2[1] && i15 < iArr2[2] && i15 < iArr2[3] && i15 < iArr2[4]) {
                    return 0;
                }
                if (i16 >= i15) {
                    byte b10 = bArr2[1];
                    byte b11 = bArr2[2];
                    byte b12 = bArr2[3];
                    byte b13 = bArr2[4];
                    if (b10 + b11 + b12 + b13 != 0) {
                        if (iZDWsfFRp2 == 1 && b13 > 0) {
                            return 4;
                        }
                        if (iZDWsfFRp2 == 1 && b11 > 0) {
                            return 2;
                        }
                        if (iZDWsfFRp2 == 1 && b12 > 0) {
                            return 3;
                        }
                        int i17 = iArr2[1];
                        if (i17 + 1 < i15 && i17 + 1 < i16 && i17 + 1 < iArr2[4] && i17 + 1 < iArr2[2]) {
                            int i18 = iArr2[3];
                            if (i17 < i18) {
                                return 1;
                            }
                            if (i17 == i18) {
                                for (int i19 = i10 + i13 + 1; i19 < charSequence.length(); i19++) {
                                    char cCharAt2 = charSequence.charAt(i19);
                                    if (uTIfLNK0(cCharAt2)) {
                                        return 3;
                                    }
                                    if (!qLLw0g(cCharAt2)) {
                                        break;
                                    }
                                }
                                return 1;
                            }
                        }
                    }
                }
                return i12;
            }
            f12 = f10;
            i12 = i12;
            f11 = 2.0f;
        }
    }

    public static char yxejkub(char c10, int i10) {
        int i11 = c10 + ((i10 * Constants.ACTION_CAPTCHA_VIEWER) % 253) + 1;
        if (i11 > 254) {
            i11 -= 254;
        }
        return (char) i11;
    }

    public static int zDWsfFRp(byte[] bArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            i10 += bArr[i11];
        }
        return i10;
    }

    public static boolean zPJpxWz(char c10) {
        if (c10 == ' ') {
            return true;
        }
        if (c10 < '0' || c10 > '9') {
            return c10 >= 'a' && c10 <= 'z';
        }
        return true;
    }
}
