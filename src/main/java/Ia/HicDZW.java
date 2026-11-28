package Ia;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW {
    public int aXYSYCVY = 2;
    public JmXmcSi[] eszJ2B0a;

    public HicDZW(JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2) {
        this.eszJ2B0a = new JmXmcSi[]{jmXmcSi, jmXmcSi2};
    }

    public JmXmcSi[] aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public void eLbhX59K(JmXmcSi jmXmcSi) {
        JmXmcSi[] jmXmcSiArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        for (int i11 = 0; i11 < i10; i11++) {
            if (jmXmcSiArr[i11] == jmXmcSi) {
                int i12 = (i10 - i11) - 1;
                if (i12 > 0) {
                    System.arraycopy(jmXmcSiArr, i11 + 1, jmXmcSiArr, i11, i12);
                }
                int i13 = i10 - 1;
                jmXmcSiArr[i13] = null;
                this.aXYSYCVY = i13;
                return;
            }
        }
    }

    public void eszJ2B0a(JmXmcSi jmXmcSi) {
        JmXmcSi[] jmXmcSiArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        if (i10 == jmXmcSiArr.length) {
            jmXmcSiArr = (JmXmcSi[]) Arrays.copyOf(jmXmcSiArr, i10 << 1);
            this.eszJ2B0a = jmXmcSiArr;
        }
        jmXmcSiArr[i10] = jmXmcSi;
        this.aXYSYCVY = i10 + 1;
    }

    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
