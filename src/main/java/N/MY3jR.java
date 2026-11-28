package N;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends NUIvmoc {
    public final List aXYSYCVY;
    public final String eszJ2B0a;

    public MY3jR(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.eszJ2B0a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.aXYSYCVY = list;
    }

    @Override // N.NUIvmoc
    public List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // N.NUIvmoc
    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NUIvmoc) {
            NUIvmoc nUIvmoc = (NUIvmoc) obj;
            if (this.eszJ2B0a.equals(nUIvmoc.eLbhX59K()) && this.aXYSYCVY.equals(nUIvmoc.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.eszJ2B0a + ", usedDates=" + this.aXYSYCVY + "}";
    }
}
