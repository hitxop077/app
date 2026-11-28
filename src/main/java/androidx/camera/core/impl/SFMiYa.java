package androidx.camera.core.impl;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa extends EzDLb.XbU7b {
    public final List aXYSYCVY;
    public final String eLbhX59K;
    public final BcXKTU eszJ2B0a;
    public final int ivfTYNl;
    public final nuw20tz.AfGFIA osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends EzDLb.XbU7b.MY3jR {
        public List aXYSYCVY;
        public String eLbhX59K;
        public BcXKTU eszJ2B0a;
        public Integer ivfTYNl;
        public nuw20tz.AfGFIA osx7Pl0E;
        public Integer zDWsfFRp;

        @Override // androidx.camera.core.impl.EzDLb.XbU7b.MY3jR
        public EzDLb.XbU7b.MY3jR aXYSYCVY(nuw20tz.AfGFIA afGFIA) {
            if (afGFIA == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.osx7Pl0E = afGFIA;
            return this;
        }

        public EzDLb.XbU7b.MY3jR dUI84(BcXKTU bcXKTU) {
            if (bcXKTU == null) {
                throw new NullPointerException("Null surface");
            }
            this.eszJ2B0a = bcXKTU;
            return this;
        }

        @Override // androidx.camera.core.impl.EzDLb.XbU7b.MY3jR
        public EzDLb.XbU7b.MY3jR eLbhX59K(int i10) {
            this.zDWsfFRp = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.EzDLb.XbU7b.MY3jR
        public EzDLb.XbU7b eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " surface";
            }
            if (this.aXYSYCVY == null) {
                str = str + " sharedSurfaces";
            }
            if (this.zDWsfFRp == null) {
                str = str + " mirrorMode";
            }
            if (this.ivfTYNl == null) {
                str = str + " surfaceGroupId";
            }
            if (this.osx7Pl0E == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new SFMiYa(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp.intValue(), this.ivfTYNl.intValue(), this.osx7Pl0E);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.EzDLb.XbU7b.MY3jR
        public EzDLb.XbU7b.MY3jR ivfTYNl(List list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.aXYSYCVY = list;
            return this;
        }

        @Override // androidx.camera.core.impl.EzDLb.XbU7b.MY3jR
        public EzDLb.XbU7b.MY3jR osx7Pl0E(int i10) {
            this.ivfTYNl = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.EzDLb.XbU7b.MY3jR
        public EzDLb.XbU7b.MY3jR zDWsfFRp(String str) {
            this.eLbhX59K = str;
            return this;
        }
    }

    @Override // androidx.camera.core.impl.EzDLb.XbU7b
    public nuw20tz.AfGFIA aXYSYCVY() {
        return this.osx7Pl0E;
    }

    @Override // androidx.camera.core.impl.EzDLb.XbU7b
    public int dUI84() {
        return this.ivfTYNl;
    }

    @Override // androidx.camera.core.impl.EzDLb.XbU7b
    public int eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof EzDLb.XbU7b) {
            EzDLb.XbU7b xbU7b = (EzDLb.XbU7b) obj;
            if (this.eszJ2B0a.equals(xbU7b.osx7Pl0E()) && this.aXYSYCVY.equals(xbU7b.ivfTYNl()) && ((str = this.eLbhX59K) != null ? str.equals(xbU7b.zDWsfFRp()) : xbU7b.zDWsfFRp() == null) && this.zDWsfFRp == xbU7b.eLbhX59K() && this.ivfTYNl == xbU7b.dUI84() && this.osx7Pl0E.equals(xbU7b.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003;
        String str = this.eLbhX59K;
        return ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.zDWsfFRp) * 1000003) ^ this.ivfTYNl) * 1000003) ^ this.osx7Pl0E.hashCode();
    }

    @Override // androidx.camera.core.impl.EzDLb.XbU7b
    public List ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.EzDLb.XbU7b
    public BcXKTU osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "OutputConfig{surface=" + this.eszJ2B0a + ", sharedSurfaces=" + this.aXYSYCVY + ", physicalCameraId=" + this.eLbhX59K + ", mirrorMode=" + this.zDWsfFRp + ", surfaceGroupId=" + this.ivfTYNl + ", dynamicRange=" + this.osx7Pl0E + "}";
    }

    @Override // androidx.camera.core.impl.EzDLb.XbU7b
    public String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public SFMiYa(BcXKTU bcXKTU, List list, String str, int i10, int i11, nuw20tz.AfGFIA afGFIA) {
        this.eszJ2B0a = bcXKTU;
        this.aXYSYCVY = list;
        this.eLbhX59K = str;
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
        this.osx7Pl0E = afGFIA;
    }
}
