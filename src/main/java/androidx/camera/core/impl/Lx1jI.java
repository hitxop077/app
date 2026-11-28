package androidx.camera.core.impl;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends OhhnIqrf.AAnYcst {
    public final int aXYSYCVY;
    public final List eLbhX59K;
    public final int eszJ2B0a;
    public final List zDWsfFRp;

    public Lx1jI(int i10, int i11, List list, List list2) {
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
        if (obj == this) {
            return true;
        }
        if (obj instanceof OhhnIqrf.AAnYcst) {
            OhhnIqrf.AAnYcst aAnYcst = (OhhnIqrf.AAnYcst) obj;
            if (this.eszJ2B0a == aAnYcst.zDWsfFRp() && this.aXYSYCVY == aAnYcst.aXYSYCVY() && this.eLbhX59K.equals(aAnYcst.eLbhX59K()) && this.zDWsfFRp.equals(aAnYcst.ivfTYNl())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode();
    }

    @Override // androidx.camera.core.impl.OhhnIqrf
    public List ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "ImmutableEncoderProfilesProxy{defaultDurationSeconds=" + this.eszJ2B0a + ", recommendedFileFormat=" + this.aXYSYCVY + ", audioProfiles=" + this.eLbhX59K + ", videoProfiles=" + this.zDWsfFRp + "}";
    }

    @Override // androidx.camera.core.impl.OhhnIqrf
    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
