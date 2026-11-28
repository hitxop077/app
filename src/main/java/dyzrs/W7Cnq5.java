package dyzrs;

import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends AfGFIA {
    public final AfGFIA.MY3jR ivfTYNl;
    public final Wl27nX2.GU39Hcg osx7Pl0E;
    public final int zDWsfFRp;

    public W7Cnq5(int i10, AfGFIA.MY3jR mY3jR, Wl27nX2.GU39Hcg gU39Hcg) {
        this.zDWsfFRp = i10;
        if (mY3jR == null) {
            throw new NullPointerException("Null streamState");
        }
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = gU39Hcg;
    }

    @Override // dyzrs.AfGFIA
    public Wl27nX2.GU39Hcg aXYSYCVY() {
        return this.osx7Pl0E;
    }

    @Override // dyzrs.AfGFIA
    public AfGFIA.MY3jR eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        Wl27nX2.GU39Hcg gU39Hcg;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AfGFIA) {
            AfGFIA afGFIA = (AfGFIA) obj;
            if (this.zDWsfFRp == afGFIA.eszJ2B0a() && this.ivfTYNl.equals(afGFIA.eLbhX59K()) && ((gU39Hcg = this.osx7Pl0E) != null ? gU39Hcg.equals(afGFIA.aXYSYCVY()) : afGFIA.aXYSYCVY() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // dyzrs.AfGFIA
    public int eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        int iHashCode = (((this.zDWsfFRp ^ 1000003) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003;
        Wl27nX2.GU39Hcg gU39Hcg = this.osx7Pl0E;
        return iHashCode ^ (gU39Hcg == null ? 0 : gU39Hcg.hashCode());
    }

    public String toString() {
        return "StreamInfo{id=" + this.zDWsfFRp + ", streamState=" + this.ivfTYNl + ", inProgressTransformationInfo=" + this.osx7Pl0E + "}";
    }
}
