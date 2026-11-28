package pdtz1zs;

import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b {
    public final int aXYSYCVY;
    public final boolean eLbhX59K;
    public final long eszJ2B0a;
    public final JSONObject zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public int aXYSYCVY = 0;
        public boolean eLbhX59K;
        public long eszJ2B0a;
        public JSONObject zDWsfFRp;

        public MY3jR aXYSYCVY(boolean z10) {
            this.eLbhX59K = z10;
            return this;
        }

        public MY3jR eLbhX59K(long j10) {
            this.eszJ2B0a = j10;
            return this;
        }

        public XbU7b eszJ2B0a() {
            return new XbU7b(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, null);
        }
    }

    public /* synthetic */ XbU7b(long j10, int i10, boolean z10, JSONObject jSONObject, EY5bX eY5bX) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = z10;
        this.zDWsfFRp = jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && this.aXYSYCVY == xbU7b.aXYSYCVY && this.eLbhX59K == xbU7b.eLbhX59K && f5zilcb.Lx1jI.eszJ2B0a(this.zDWsfFRp, xbU7b.zDWsfFRp);
    }

    public int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(Long.valueOf(this.eszJ2B0a), Integer.valueOf(this.aXYSYCVY), Boolean.valueOf(this.eLbhX59K), this.zDWsfFRp);
    }
}
