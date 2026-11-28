package p521r1;

import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg extends JQAVH {
    public GU39Hcg(MY3jR mY3jR) {
        super(mY3jR);
    }

    public static void ivfTYNl(StringBuilder sb2, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < 13; i12++) {
            int iCharAt = sb2.charAt(i12 + i10) - '0';
            if ((i12 & 1) == 0) {
                iCharAt *= 3;
            }
            i11 += iCharAt;
        }
        int i13 = 10 - (i11 % 10);
        sb2.append(i13 != 10 ? i13 : 0);
    }

    public final void dUI84(StringBuilder sb2, int i10, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            int iOsx7Pl0E = aXYSYCVY().osx7Pl0E((i12 * 10) + i10, 10);
            if (iOsx7Pl0E / 100 == 0) {
                sb2.append('0');
            }
            if (iOsx7Pl0E / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(iOsx7Pl0E);
        }
        ivfTYNl(sb2, i11);
    }

    public final void osx7Pl0E(StringBuilder sb2, int i10) {
        sb2.append("(01)");
        int length = sb2.length();
        sb2.append('9');
        dUI84(sb2, i10, length);
    }
}
