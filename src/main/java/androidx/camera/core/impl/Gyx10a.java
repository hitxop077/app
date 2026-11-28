package androidx.camera.core.impl;

import android.util.Size;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Gyx10a extends KeEzd6Yp {
    public final Map aXYSYCVY;
    public final Map dUI84;
    public final Size eLbhX59K;
    public final Size eszJ2B0a;
    public final Size ivfTYNl;
    public final Map oZ7qYn;
    public final Map osx7Pl0E;
    public final Map rjljd6i;
    public final Map zDWsfFRp;

    public Gyx10a(Size size, Map map, Size size2, Map map2, Size size3, Map map3, Map map4, Map map5, Map map6) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.eszJ2B0a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.aXYSYCVY = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.eLbhX59K = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.zDWsfFRp = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.ivfTYNl = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.osx7Pl0E = map3;
        if (map4 == null) {
            throw new NullPointerException("Null maximum4x3SizeMap");
        }
        this.dUI84 = map4;
        if (map5 == null) {
            throw new NullPointerException("Null maximum16x9SizeMap");
        }
        this.oZ7qYn = map5;
        if (map6 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.rjljd6i = map6;
    }

    @Override // androidx.camera.core.impl.KeEzd6Yp
    public Size aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof KeEzd6Yp) {
            KeEzd6Yp keEzd6Yp = (KeEzd6Yp) obj;
            if (this.eszJ2B0a.equals(keEzd6Yp.aXYSYCVY()) && this.aXYSYCVY.equals(keEzd6Yp.uYRSwDm()) && this.eLbhX59K.equals(keEzd6Yp.rjljd6i()) && this.zDWsfFRp.equals(keEzd6Yp.q1ORKN()) && this.ivfTYNl.equals(keEzd6Yp.zPJpxWz()) && this.osx7Pl0E.equals(keEzd6Yp.oZ7qYn()) && this.dUI84.equals(keEzd6Yp.osx7Pl0E()) && this.oZ7qYn.equals(keEzd6Yp.zDWsfFRp()) && this.rjljd6i.equals(keEzd6Yp.mTWLV())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003) ^ this.osx7Pl0E.hashCode()) * 1000003) ^ this.dUI84.hashCode()) * 1000003) ^ this.oZ7qYn.hashCode()) * 1000003) ^ this.rjljd6i.hashCode();
    }

    @Override // androidx.camera.core.impl.KeEzd6Yp
    public Map mTWLV() {
        return this.rjljd6i;
    }

    @Override // androidx.camera.core.impl.KeEzd6Yp
    public Map oZ7qYn() {
        return this.osx7Pl0E;
    }

    @Override // androidx.camera.core.impl.KeEzd6Yp
    public Map osx7Pl0E() {
        return this.dUI84;
    }

    @Override // androidx.camera.core.impl.KeEzd6Yp
    public Map q1ORKN() {
        return this.zDWsfFRp;
    }

    @Override // androidx.camera.core.impl.KeEzd6Yp
    public Size rjljd6i() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.eszJ2B0a + ", s720pSizeMap=" + this.aXYSYCVY + ", previewSize=" + this.eLbhX59K + ", s1440pSizeMap=" + this.zDWsfFRp + ", recordSize=" + this.ivfTYNl + ", maximumSizeMap=" + this.osx7Pl0E + ", maximum4x3SizeMap=" + this.dUI84 + ", maximum16x9SizeMap=" + this.oZ7qYn + ", ultraMaximumSizeMap=" + this.rjljd6i + "}";
    }

    @Override // androidx.camera.core.impl.KeEzd6Yp
    public Map uYRSwDm() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.KeEzd6Yp
    public Map zDWsfFRp() {
        return this.oZ7qYn;
    }

    @Override // androidx.camera.core.impl.KeEzd6Yp
    public Size zPJpxWz() {
        return this.ivfTYNl;
    }
}
