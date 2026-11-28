package p338l0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends XbU7b {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public MY3jR(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.eszJ2B0a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.aXYSYCVY = str2;
    }

    @Override // p338l0.XbU7b
    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // p338l0.XbU7b
    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof XbU7b) {
            XbU7b xbU7b = (XbU7b) obj;
            if (this.eszJ2B0a.equals(xbU7b.aXYSYCVY()) && this.aXYSYCVY.equals(xbU7b.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.eszJ2B0a + ", version=" + this.aXYSYCVY + "}";
    }
}
