package p756z;

import p579t.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I extends EY5bX.MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final XbU7b osx7Pl0E;
    public final String zDWsfFRp;

    public AliKj1I(String str, String str2, String str3, String str4, int i10, XbU7b xbU7b) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.eszJ2B0a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.aXYSYCVY = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.eLbhX59K = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.zDWsfFRp = str4;
        this.ivfTYNl = i10;
        if (xbU7b == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.osx7Pl0E = xbU7b;
    }

    @Override // z.EY5bX.MY3jR
    public String dUI84() {
        return this.eLbhX59K;
    }

    @Override // z.EY5bX.MY3jR
    public int eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EY5bX.MY3jR) {
            EY5bX.MY3jR mY3jR = (EY5bX.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.eszJ2B0a()) && this.aXYSYCVY.equals(mY3jR.osx7Pl0E()) && this.eLbhX59K.equals(mY3jR.dUI84()) && this.zDWsfFRp.equals(mY3jR.ivfTYNl()) && this.ivfTYNl == mY3jR.eLbhX59K() && this.osx7Pl0E.equals(mY3jR.zDWsfFRp())) {
                return true;
            }
        }
        return false;
    }

    @Override // z.EY5bX.MY3jR
    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((((((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl) * 1000003) ^ this.osx7Pl0E.hashCode();
    }

    @Override // z.EY5bX.MY3jR
    public String ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // z.EY5bX.MY3jR
    public String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.eszJ2B0a + ", versionCode=" + this.aXYSYCVY + ", versionName=" + this.eLbhX59K + ", installUuid=" + this.zDWsfFRp + ", deliveryMechanism=" + this.ivfTYNl + ", developmentPlatformProvider=" + this.osx7Pl0E + "}";
    }

    @Override // z.EY5bX.MY3jR
    public XbU7b zDWsfFRp() {
        return this.osx7Pl0E;
    }
}
