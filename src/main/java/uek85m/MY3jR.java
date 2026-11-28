package uek85m;

import androidx.camera.core.impl.OhhnIqrf;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends GU39Hcg {
    public final int aXYSYCVY;
    public final List eLbhX59K;
    public final int eszJ2B0a;
    public final OhhnIqrf.MY3jR ivfTYNl;
    public final OhhnIqrf.RFQ3AA8 osx7Pl0E;
    public final List zDWsfFRp;

    public MY3jR(int i10, int i11, List list, List list2, OhhnIqrf.MY3jR mY3jR, OhhnIqrf.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.eLbhX59K = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.zDWsfFRp = list2;
        this.ivfTYNl = mY3jR;
        if (rfq3aa8 == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.osx7Pl0E = rfq3aa8;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf
    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf
    public List eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        OhhnIqrf.MY3jR mY3jR;
        if (obj == this) {
            return true;
        }
        if (obj instanceof GU39Hcg) {
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            if (this.eszJ2B0a == gU39Hcg.zDWsfFRp() && this.aXYSYCVY == gU39Hcg.aXYSYCVY() && this.eLbhX59K.equals(gU39Hcg.eLbhX59K()) && this.zDWsfFRp.equals(gU39Hcg.ivfTYNl()) && ((mY3jR = this.ivfTYNl) != null ? mY3jR.equals(gU39Hcg.zPJpxWz()) : gU39Hcg.zPJpxWz() == null) && this.osx7Pl0E.equals(gU39Hcg.qLLw0g())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003;
        OhhnIqrf.MY3jR mY3jR = this.ivfTYNl;
        return ((iHashCode ^ (mY3jR == null ? 0 : mY3jR.hashCode())) * 1000003) ^ this.osx7Pl0E.hashCode();
    }

    @Override // androidx.camera.core.impl.OhhnIqrf
    public List ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // uek85m.GU39Hcg
    public OhhnIqrf.RFQ3AA8 qLLw0g() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.eszJ2B0a + ", recommendedFileFormat=" + this.aXYSYCVY + ", audioProfiles=" + this.eLbhX59K + ", videoProfiles=" + this.zDWsfFRp + ", defaultAudioProfile=" + this.ivfTYNl + ", defaultVideoProfile=" + this.osx7Pl0E + "}";
    }

    @Override // androidx.camera.core.impl.OhhnIqrf
    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }

    @Override // uek85m.GU39Hcg
    public OhhnIqrf.MY3jR zPJpxWz() {
        return this.ivfTYNl;
    }
}
