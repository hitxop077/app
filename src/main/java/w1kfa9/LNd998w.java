package w1kfa9;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends Kuh1mAB7.Lx1jI {
    public final Class aXYSYCVY;
    public final List dUI84;
    public final androidx.camera.core.impl.EzDLb eLbhX59K;
    public final String eszJ2B0a;
    public final Size ivfTYNl;
    public final androidx.camera.core.impl.GAJbYy osx7Pl0E;
    public final androidx.camera.core.impl.Ncz6mJ zDWsfFRp;

    public LNd998w(String str, Class cls, androidx.camera.core.impl.EzDLb ezDLb, androidx.camera.core.impl.Ncz6mJ ncz6mJ, Size size, androidx.camera.core.impl.GAJbYy gAJbYy, List list) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.eszJ2B0a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.aXYSYCVY = cls;
        if (ezDLb == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.eLbhX59K = ezDLb;
        if (ncz6mJ == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.zDWsfFRp = ncz6mJ;
        this.ivfTYNl = size;
        this.osx7Pl0E = gAJbYy;
        this.dUI84 = list;
    }

    @Override // w1kfa9.Kuh1mAB7.Lx1jI
    public androidx.camera.core.impl.Ncz6mJ dUI84() {
        return this.zDWsfFRp;
    }

    @Override // w1kfa9.Kuh1mAB7.Lx1jI
    public List eLbhX59K() {
        return this.dUI84;
    }

    public boolean equals(Object obj) {
        Size size;
        androidx.camera.core.impl.GAJbYy gAJbYy;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Kuh1mAB7.Lx1jI) {
            Kuh1mAB7.Lx1jI lx1jI = (Kuh1mAB7.Lx1jI) obj;
            if (this.eszJ2B0a.equals(lx1jI.oZ7qYn()) && this.aXYSYCVY.equals(lx1jI.rjljd6i()) && this.eLbhX59K.equals(lx1jI.zDWsfFRp()) && this.zDWsfFRp.equals(lx1jI.dUI84()) && ((size = this.ivfTYNl) != null ? size.equals(lx1jI.osx7Pl0E()) : lx1jI.osx7Pl0E() == null) && ((gAJbYy = this.osx7Pl0E) != null ? gAJbYy.equals(lx1jI.ivfTYNl()) : lx1jI.ivfTYNl() == null) && ((list = this.dUI84) != null ? list.equals(lx1jI.eLbhX59K()) : lx1jI.eLbhX59K() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003;
        Size size = this.ivfTYNl;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        androidx.camera.core.impl.GAJbYy gAJbYy = this.osx7Pl0E;
        int iHashCode3 = (iHashCode2 ^ (gAJbYy == null ? 0 : gAJbYy.hashCode())) * 1000003;
        List list = this.dUI84;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // w1kfa9.Kuh1mAB7.Lx1jI
    public androidx.camera.core.impl.GAJbYy ivfTYNl() {
        return this.osx7Pl0E;
    }

    @Override // w1kfa9.Kuh1mAB7.Lx1jI
    public String oZ7qYn() {
        return this.eszJ2B0a;
    }

    @Override // w1kfa9.Kuh1mAB7.Lx1jI
    public Size osx7Pl0E() {
        return this.ivfTYNl;
    }

    @Override // w1kfa9.Kuh1mAB7.Lx1jI
    public Class rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.eszJ2B0a + ", useCaseType=" + this.aXYSYCVY + ", sessionConfig=" + this.eLbhX59K + ", useCaseConfig=" + this.zDWsfFRp + ", surfaceResolution=" + this.ivfTYNl + ", streamSpec=" + this.osx7Pl0E + ", captureTypes=" + this.dUI84 + "}";
    }

    @Override // w1kfa9.Kuh1mAB7.Lx1jI
    public androidx.camera.core.impl.EzDLb zDWsfFRp() {
        return this.eLbhX59K;
    }
}
