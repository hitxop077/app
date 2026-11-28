package r11p5ikb;

import fu36n3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements AAnYcst {
    public final float eszJ2B0a;

    public XbU7b(float f10) {
        this.eszJ2B0a = f10;
        if (f10 < 0.0f || f10 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XbU7b) && Float.compare(this.eszJ2B0a, ((XbU7b) obj).eszJ2B0a) == 0;
    }

    @Override // r11p5ikb.AAnYcst
    public float eszJ2B0a(long j10, fxz8mb.LNd998w lNd998w) {
        return VVpVRy.oZ7qYn(j10) * (this.eszJ2B0a / 100.0f);
    }

    public int hashCode() {
        return Float.hashCode(this.eszJ2B0a);
    }

    public String toString() {
        return "CornerSize(size = " + this.eszJ2B0a + "%)";
    }
}
