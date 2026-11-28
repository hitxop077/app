package androidx.camera.core.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH extends OhhnIqrf.MY3jR {
    public final String aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    public JQAVH(int i10, String str, int i11, int i12, int i13, int i14) {
        this.eszJ2B0a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.aXYSYCVY = str;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = i13;
        this.osx7Pl0E = i14;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.MY3jR
    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.MY3jR
    public int dUI84() {
        return this.zDWsfFRp;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.MY3jR
    public int eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof OhhnIqrf.MY3jR) {
            OhhnIqrf.MY3jR mY3jR = (OhhnIqrf.MY3jR) obj;
            if (this.eszJ2B0a == mY3jR.zDWsfFRp() && this.aXYSYCVY.equals(mY3jR.ivfTYNl()) && this.eLbhX59K == mY3jR.aXYSYCVY() && this.zDWsfFRp == mY3jR.dUI84() && this.ivfTYNl == mY3jR.eLbhX59K() && this.osx7Pl0E == mY3jR.osx7Pl0E()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K) * 1000003) ^ this.zDWsfFRp) * 1000003) ^ this.ivfTYNl) * 1000003) ^ this.osx7Pl0E;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.MY3jR
    public String ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.MY3jR
    public int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "AudioProfileProxy{codec=" + this.eszJ2B0a + ", mediaType=" + this.aXYSYCVY + ", bitrate=" + this.eLbhX59K + ", sampleRate=" + this.zDWsfFRp + ", channels=" + this.ivfTYNl + ", profile=" + this.osx7Pl0E + "}";
    }

    @Override // androidx.camera.core.impl.OhhnIqrf.MY3jR
    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
