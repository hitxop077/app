package St;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Jg4Z0Io9 {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public Jg4Z0Io9(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
    }

    public String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Jg4Z0Io9) {
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
            if (this.eszJ2B0a.equals(jg4Z0Io9.eszJ2B0a()) && this.aXYSYCVY.equals(jg4Z0Io9.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "UserProperty [key=" + this.eszJ2B0a + ", value=" + this.aXYSYCVY + "]";
    }
}
