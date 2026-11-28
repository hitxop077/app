package com.paytm.android.pd.scanner.usecase;

import com.paytm.android.chat.managers.connectivity.EK.lLImZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final float dUI84;
        public final long eLbhX59K;
        public final long eszJ2B0a;
        public final float ivfTYNl;
        public final float oZ7qYn;
        public final float osx7Pl0E;
        public final float rjljd6i;
        public final float zDWsfFRp;

        public MY3jR(long j10, int i10, long j11, float f10, float f11, float f12, float f13, float f14, float f15) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = i10;
            this.eLbhX59K = j11;
            this.zDWsfFRp = f10;
            this.ivfTYNl = f11;
            this.osx7Pl0E = f12;
            this.dUI84 = f13;
            this.oZ7qYn = f14;
            this.rjljd6i = f15;
        }

        public final float aXYSYCVY() {
            return this.osx7Pl0E;
        }

        public final int eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K && Float.compare(this.zDWsfFRp, mY3jR.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, mY3jR.ivfTYNl) == 0 && Float.compare(this.osx7Pl0E, mY3jR.osx7Pl0E) == 0 && Float.compare(this.dUI84, mY3jR.dUI84) == 0 && Float.compare(this.oZ7qYn, mY3jR.oZ7qYn) == 0 && Float.compare(this.rjljd6i, mY3jR.rjljd6i) == 0;
        }

        public final float eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            return (((((((((((((((Long.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E)) * 31) + Float.hashCode(this.dUI84)) * 31) + Float.hashCode(this.oZ7qYn)) * 31) + Float.hashCode(this.rjljd6i);
        }

        public final long zDWsfFRp() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "FrameTimeAnalysisResult(startTimeMs=" + this.eszJ2B0a + ", totalFramesRendered=" + this.aXYSYCVY + ", totalTimeMs=" + this.eLbhX59K + ", fps60ExpectedFrames=" + this.zDWsfFRp + ", fps60DroppedFrames=" + this.ivfTYNl + ", fps60JankPer=" + this.osx7Pl0E + ", fps30ExpectedFrames=" + this.dUI84 + ", fps30DroppedFrames=" + this.oZ7qYn + lLImZ.zNxrdkkDSaZv + this.rjljd6i + ")";
        }
    }

    void aXYSYCVY();

    MY3jR eszJ2B0a();
}
