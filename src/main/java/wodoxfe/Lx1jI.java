package wodoxfe;

import java.io.PrintWriter;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final Object eszJ2B0a = new Object();
    public static char[] aXYSYCVY = new char[24];

    public static void aXYSYCVY(long j10, long j11, PrintWriter printWriter) {
        if (j10 == 0) {
            printWriter.print("--");
        } else {
            zDWsfFRp(j10 - j11, printWriter, 0);
        }
    }

    public static void eLbhX59K(long j10, PrintWriter printWriter) {
        zDWsfFRp(j10, printWriter, 0);
    }

    public static int eszJ2B0a(int i10, int i11, boolean z10, int i12) {
        if (i10 > 99 || (z10 && i12 >= 3)) {
            return i11 + 3;
        }
        if (i10 > 9 || (z10 && i12 >= 2)) {
            return i11 + 2;
        }
        if (z10 || i10 > 0) {
            return i11 + 1;
        }
        return 0;
    }

    public static int ivfTYNl(long j10, int i10) {
        char c10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j11 = j10;
        if (aXYSYCVY.length < i10) {
            aXYSYCVY = new char[i10];
        }
        char[] cArr = aXYSYCVY;
        if (j11 == 0) {
            int i15 = i10 - 1;
            while (i15 > 0) {
                cArr[0] = ' ';
            }
            cArr[0] = '0';
            return 1;
        }
        if (j11 > 0) {
            c10 = '+';
        } else {
            j11 = -j11;
            c10 = '-';
        }
        int i16 = (int) (j11 % 1000);
        int iFloor = (int) Math.floor(j11 / 1000);
        if (iFloor > 86400) {
            i11 = iFloor / SFMiYa.SMS_UPLOAD_FREQUENCY;
            iFloor -= SFMiYa.SMS_UPLOAD_FREQUENCY * i11;
        } else {
            i11 = 0;
        }
        if (iFloor > 3600) {
            i12 = iFloor / 3600;
            iFloor -= i12 * 3600;
        } else {
            i12 = 0;
        }
        if (iFloor > 60) {
            int i17 = iFloor / 60;
            iFloor -= i17 * 60;
            i13 = i17;
        } else {
            i13 = 0;
        }
        if (i10 != 0) {
            int iEszJ2B0a = eszJ2B0a(i11, 1, false, 0);
            int iEszJ2B0a2 = iEszJ2B0a + eszJ2B0a(i12, 1, iEszJ2B0a > 0, 2);
            int iEszJ2B0a3 = iEszJ2B0a2 + eszJ2B0a(i13, 1, iEszJ2B0a2 > 0, 2);
            int iEszJ2B0a4 = iEszJ2B0a3 + eszJ2B0a(iFloor, 1, iEszJ2B0a3 > 0, 2);
            i14 = 0;
            for (int iEszJ2B0a5 = iEszJ2B0a4 + eszJ2B0a(i16, 2, true, iEszJ2B0a4 > 0 ? 3 : 0) + 1; iEszJ2B0a5 < i10; iEszJ2B0a5++) {
                cArr[i14] = ' ';
                i14++;
            }
        } else {
            i14 = 0;
        }
        cArr[i14] = c10;
        int i18 = i14 + 1;
        boolean z10 = i10 != 0;
        int iOsx7Pl0E = osx7Pl0E(cArr, i11, 'd', i18, false, 0);
        int iOsx7Pl0E2 = osx7Pl0E(cArr, i12, 'h', iOsx7Pl0E, iOsx7Pl0E != i18, z10 ? 2 : 0);
        int iOsx7Pl0E3 = osx7Pl0E(cArr, i13, 'm', iOsx7Pl0E2, iOsx7Pl0E2 != i18, z10 ? 2 : 0);
        int iOsx7Pl0E4 = osx7Pl0E(cArr, iFloor, 's', iOsx7Pl0E3, iOsx7Pl0E3 != i18, z10 ? 2 : 0);
        int iOsx7Pl0E5 = osx7Pl0E(cArr, i16, 'm', iOsx7Pl0E4, true, (!z10 || iOsx7Pl0E4 == i18) ? 0 : 3);
        cArr[iOsx7Pl0E5] = 's';
        return iOsx7Pl0E5 + 1;
    }

    public static int osx7Pl0E(char[] cArr, int i10, char c10, int i11, boolean z10, int i12) {
        int i13;
        if (!z10 && i10 <= 0) {
            return i11;
        }
        if ((!z10 || i12 < 3) && i10 <= 99) {
            i13 = i11;
        } else {
            int i14 = i10 / 100;
            cArr[i11] = (char) (i14 + 48);
            i13 = i11 + 1;
            i10 -= i14 * 100;
        }
        if ((z10 && i12 >= 2) || i10 > 9 || i11 != i13) {
            int i15 = i10 / 10;
            cArr[i13] = (char) (i15 + 48);
            i13++;
            i10 -= i15 * 10;
        }
        cArr[i13] = (char) (i10 + 48);
        cArr[i13 + 1] = c10;
        return i13 + 2;
    }

    public static void zDWsfFRp(long j10, PrintWriter printWriter, int i10) {
        synchronized (eszJ2B0a) {
            printWriter.print(new String(aXYSYCVY, 0, ivfTYNl(j10, i10)));
        }
    }
}
