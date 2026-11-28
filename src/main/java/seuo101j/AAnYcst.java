package seuo101j;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends XbU7b {
    public final int aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final UUID eszJ2B0a;
    public final Size ivfTYNl;
    public final boolean oZ7qYn;
    public final int osx7Pl0E;
    public final Rect zDWsfFRp;

    public AAnYcst(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.eszJ2B0a = uuid;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.zDWsfFRp = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.ivfTYNl = size;
        this.osx7Pl0E = i12;
        this.dUI84 = z10;
        this.oZ7qYn = z11;
    }

    @Override // seuo101j.XbU7b
    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // seuo101j.XbU7b
    public boolean dUI84() {
        return this.dUI84;
    }

    @Override // seuo101j.XbU7b
    public int eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof XbU7b) {
            XbU7b xbU7b = (XbU7b) obj;
            if (this.eszJ2B0a.equals(xbU7b.osx7Pl0E()) && this.aXYSYCVY == xbU7b.ivfTYNl() && this.eLbhX59K == xbU7b.aXYSYCVY() && this.zDWsfFRp.equals(xbU7b.eszJ2B0a()) && this.ivfTYNl.equals(xbU7b.zDWsfFRp()) && this.osx7Pl0E == xbU7b.eLbhX59K() && this.dUI84 == xbU7b.dUI84() && this.oZ7qYn == xbU7b.qLLw0g()) {
                return true;
            }
        }
        return false;
    }

    @Override // seuo101j.XbU7b
    public Rect eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return ((((((((((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003) ^ this.osx7Pl0E) * 1000003) ^ (this.dUI84 ? 1231 : 1237)) * 1000003) ^ (this.oZ7qYn ? 1231 : 1237);
    }

    @Override // seuo101j.XbU7b
    public int ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // seuo101j.XbU7b
    public UUID osx7Pl0E() {
        return this.eszJ2B0a;
    }

    @Override // seuo101j.XbU7b
    public boolean qLLw0g() {
        return this.oZ7qYn;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.eszJ2B0a + ", getTargets=" + this.aXYSYCVY + ", getFormat=" + this.eLbhX59K + ", getCropRect=" + this.zDWsfFRp + ", getSize=" + this.ivfTYNl + ", getRotationDegrees=" + this.osx7Pl0E + ", isMirroring=" + this.dUI84 + ", shouldRespectInputCropRect=" + this.oZ7qYn + "}";
    }

    @Override // seuo101j.XbU7b
    public Size zDWsfFRp() {
        return this.ivfTYNl;
    }
}
