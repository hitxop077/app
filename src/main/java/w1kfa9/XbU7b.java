package w1kfa9;

import android.util.Range;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends JYfojWs.LNd998w {
    public final boolean aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final Range rjljd6i;
    public final boolean zDWsfFRp;
    public final boolean zPJpxWz;

    public XbU7b(int i10, boolean z10, int i11, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range range, boolean z16) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
        this.osx7Pl0E = z13;
        this.dUI84 = z14;
        this.oZ7qYn = z15;
        if (range == null) {
            throw new NullPointerException("Null getTargetFpsRange");
        }
        this.rjljd6i = range;
        this.zPJpxWz = z16;
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public boolean dUI84() {
        return this.zDWsfFRp;
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public Range eLbhX59K() {
        return this.rjljd6i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JYfojWs.LNd998w) {
            JYfojWs.LNd998w lNd998w = (JYfojWs.LNd998w) obj;
            if (this.eszJ2B0a == lNd998w.eszJ2B0a() && this.aXYSYCVY == lNd998w.zDWsfFRp() && this.eLbhX59K == lNd998w.aXYSYCVY() && this.zDWsfFRp == lNd998w.dUI84() && this.ivfTYNl == lNd998w.rjljd6i() && this.osx7Pl0E == lNd998w.osx7Pl0E() && this.dUI84 == lNd998w.ivfTYNl() && this.oZ7qYn == lNd998w.qLLw0g() && this.rjljd6i.equals(lNd998w.eLbhX59K()) && this.zPJpxWz == lNd998w.oZ7qYn()) {
                return true;
            }
        }
        return false;
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((((((((((((((((((this.eszJ2B0a ^ 1000003) * 1000003) ^ (this.aXYSYCVY ? 1231 : 1237)) * 1000003) ^ this.eLbhX59K) * 1000003) ^ (this.zDWsfFRp ? 1231 : 1237)) * 1000003) ^ (this.ivfTYNl ? 1231 : 1237)) * 1000003) ^ (this.osx7Pl0E ? 1231 : 1237)) * 1000003) ^ (this.dUI84 ? 1231 : 1237)) * 1000003) ^ (this.oZ7qYn ? 1231 : 1237)) * 1000003) ^ this.rjljd6i.hashCode()) * 1000003) ^ (this.zPJpxWz ? 1231 : 1237);
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public boolean ivfTYNl() {
        return this.dUI84;
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public boolean oZ7qYn() {
        return this.zPJpxWz;
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public boolean qLLw0g() {
        return this.oZ7qYn;
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public boolean rjljd6i() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "FeatureSettings{getCameraMode=" + this.eszJ2B0a + ", hasVideoCapture=" + this.aXYSYCVY + ", getRequiredMaxBitDepth=" + this.eLbhX59K + ", isPreviewStabilizationOn=" + this.zDWsfFRp + ", isUltraHdrOn=" + this.ivfTYNl + ", isHighSpeedOn=" + this.osx7Pl0E + ", isFeatureComboInvocation=" + this.dUI84 + ", requiresFeatureComboQuery=" + this.oZ7qYn + ", getTargetFpsRange=" + this.rjljd6i + ", isStrictFpsRequired=" + this.zPJpxWz + "}";
    }

    @Override // w1kfa9.JYfojWs.LNd998w
    public boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
