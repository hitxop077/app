package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends XbU7b {
    public final int aXYSYCVY;
    public final int dUI84;
    public final Size eLbhX59K;
    public final S9Hj6Bxi eszJ2B0a;
    public final List ivfTYNl;
    public final Range oZ7qYn;
    public final D4KLUvX osx7Pl0E;
    public final boolean rjljd6i;
    public final nuw20tz.AfGFIA zDWsfFRp;

    public W7Cnq5(S9Hj6Bxi s9Hj6Bxi, int i10, Size size, nuw20tz.AfGFIA afGFIA, List list, D4KLUvX d4KLUvX, int i11, Range range, boolean z10) {
        if (s9Hj6Bxi == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.eszJ2B0a = s9Hj6Bxi;
        this.aXYSYCVY = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.eLbhX59K = size;
        if (afGFIA == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.zDWsfFRp = afGFIA;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.ivfTYNl = list;
        this.osx7Pl0E = d4KLUvX;
        this.dUI84 = i11;
        if (range == null) {
            throw new NullPointerException("Null targetFrameRate");
        }
        this.oZ7qYn = range;
        this.rjljd6i = z10;
    }

    @Override // androidx.camera.core.impl.XbU7b
    public List aXYSYCVY() {
        return this.ivfTYNl;
    }

    @Override // androidx.camera.core.impl.XbU7b
    public Size dUI84() {
        return this.eLbhX59K;
    }

    @Override // androidx.camera.core.impl.XbU7b
    public nuw20tz.AfGFIA eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        D4KLUvX d4KLUvX;
        if (obj == this) {
            return true;
        }
        if (obj instanceof XbU7b) {
            XbU7b xbU7b = (XbU7b) obj;
            if (this.eszJ2B0a.equals(xbU7b.oZ7qYn()) && this.aXYSYCVY == xbU7b.zDWsfFRp() && this.eLbhX59K.equals(xbU7b.dUI84()) && this.zDWsfFRp.equals(xbU7b.eLbhX59K()) && this.ivfTYNl.equals(xbU7b.aXYSYCVY()) && ((d4KLUvX = this.osx7Pl0E) != null ? d4KLUvX.equals(xbU7b.ivfTYNl()) : xbU7b.ivfTYNl() == null) && this.dUI84 == xbU7b.osx7Pl0E() && this.oZ7qYn.equals(xbU7b.rjljd6i()) && this.rjljd6i == xbU7b.zPJpxWz()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003;
        D4KLUvX d4KLUvX = this.osx7Pl0E;
        return ((((((iHashCode ^ (d4KLUvX == null ? 0 : d4KLUvX.hashCode())) * 1000003) ^ this.dUI84) * 1000003) ^ this.oZ7qYn.hashCode()) * 1000003) ^ (this.rjljd6i ? 1231 : 1237);
    }

    @Override // androidx.camera.core.impl.XbU7b
    public D4KLUvX ivfTYNl() {
        return this.osx7Pl0E;
    }

    @Override // androidx.camera.core.impl.XbU7b
    public S9Hj6Bxi oZ7qYn() {
        return this.eszJ2B0a;
    }

    @Override // androidx.camera.core.impl.XbU7b
    public int osx7Pl0E() {
        return this.dUI84;
    }

    @Override // androidx.camera.core.impl.XbU7b
    public Range rjljd6i() {
        return this.oZ7qYn;
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.eszJ2B0a + ", imageFormat=" + this.aXYSYCVY + ", size=" + this.eLbhX59K + ", dynamicRange=" + this.zDWsfFRp + ", captureTypes=" + this.ivfTYNl + ", implementationOptions=" + this.osx7Pl0E + ", sessionType=" + this.dUI84 + ", targetFrameRate=" + this.oZ7qYn + ", strictFrameRateRequired=" + this.rjljd6i + "}";
    }

    @Override // androidx.camera.core.impl.XbU7b
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.XbU7b
    public boolean zPJpxWz() {
        return this.rjljd6i;
    }
}
