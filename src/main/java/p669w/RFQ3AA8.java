package p669w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends UjGBKKw.MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public RFQ3AA8(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
    }

    @Override // w.UjGBKKw.MY3jR
    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof UjGBKKw.MY3jR) {
            UjGBKKw.MY3jR mY3jR = (UjGBKKw.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.eLbhX59K()) && ((str = this.aXYSYCVY) != null ? str.equals(mY3jR.ivfTYNl()) : mY3jR.ivfTYNl() == null) && ((str2 = this.eLbhX59K) != null ? str2.equals(mY3jR.zDWsfFRp()) : mY3jR.zDWsfFRp() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.eLbhX59K;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // w.UjGBKKw.MY3jR
    public String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.eszJ2B0a + ", firebaseInstallationId=" + this.aXYSYCVY + ", firebaseAuthenticationToken=" + this.eLbhX59K + "}";
    }

    @Override // w.UjGBKKw.MY3jR
    public String zDWsfFRp() {
        return this.eLbhX59K;
    }
}
