package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ZnYtB8l {
    public final float[] eszJ2B0a = new float[20];
    public final long[] aXYSYCVY = new long[20];
    public float eLbhX59K = 0.0f;
    public int zDWsfFRp = 0;
    public int ivfTYNl = 0;

    public static float osx7Pl0E(float f10) {
        return (f10 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f10) * 2.0f));
    }

    public final void aXYSYCVY() {
        this.zDWsfFRp = 0;
        this.eLbhX59K = 0.0f;
    }

    public void eLbhX59K(int i10, float f10) {
        float fIvfTYNl = ivfTYNl() * i10;
        this.eLbhX59K = fIvfTYNl;
        if (fIvfTYNl < (-Math.abs(f10))) {
            this.eLbhX59K = -Math.abs(f10);
        } else if (this.eLbhX59K > Math.abs(f10)) {
            this.eLbhX59K = Math.abs(f10);
        }
    }

    public void eszJ2B0a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.zDWsfFRp != 0 && eventTime - this.aXYSYCVY[this.ivfTYNl] > 40) {
            aXYSYCVY();
        }
        int i10 = (this.ivfTYNl + 1) % 20;
        this.ivfTYNl = i10;
        int i11 = this.zDWsfFRp;
        if (i11 != 20) {
            this.zDWsfFRp = i11 + 1;
        }
        this.eszJ2B0a[i10] = motionEvent.getAxisValue(26);
        this.aXYSYCVY[this.ivfTYNl] = eventTime;
    }

    public final float ivfTYNl() {
        long[] jArr;
        long j10;
        int i10 = this.zDWsfFRp;
        if (i10 < 2) {
            return 0.0f;
        }
        int i11 = this.ivfTYNl;
        int i12 = ((i11 + 20) - (i10 - 1)) % 20;
        long j11 = this.aXYSYCVY[i11];
        while (true) {
            jArr = this.aXYSYCVY;
            j10 = jArr[i12];
            if (j11 - j10 <= 100) {
                break;
            }
            this.zDWsfFRp--;
            i12 = (i12 + 1) % 20;
        }
        int i13 = this.zDWsfFRp;
        if (i13 < 2) {
            return 0.0f;
        }
        if (i13 == 2) {
            int i14 = (i12 + 1) % 20;
            long j12 = jArr[i14];
            if (j10 == j12) {
                return 0.0f;
            }
            return this.eszJ2B0a[i14] / (j12 - j10);
        }
        float fAbs = 0.0f;
        int i15 = 0;
        for (int i16 = 0; i16 < this.zDWsfFRp - 1; i16++) {
            int i17 = i16 + i12;
            long[] jArr2 = this.aXYSYCVY;
            long j13 = jArr2[i17 % 20];
            int i18 = (i17 + 1) % 20;
            if (jArr2[i18] != j13) {
                i15++;
                float fOsx7Pl0E = osx7Pl0E(fAbs);
                float f10 = this.eszJ2B0a[i18] / (this.aXYSYCVY[i18] - j13);
                fAbs += (f10 - fOsx7Pl0E) * Math.abs(f10);
                if (i15 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return osx7Pl0E(fAbs);
    }

    public float zDWsfFRp(int i10) {
        if (i10 != 26) {
            return 0.0f;
        }
        return this.eLbhX59K;
    }
}
