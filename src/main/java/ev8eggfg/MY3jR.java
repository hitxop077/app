package ev8eggfg;

import androidx.camera.core.impl.OhhnIqrf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends W7Cnq5 {
    public final int aXYSYCVY;
    public final OhhnIqrf.RFQ3AA8 eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends W7Cnq5.MY3jR {
        public Integer aXYSYCVY;
        public OhhnIqrf.RFQ3AA8 eLbhX59K;
        public String eszJ2B0a;

        @Override // ev8eggfg.W7Cnq5.MY3jR
        public W7Cnq5 aXYSYCVY() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " mimeType";
            }
            if (this.aXYSYCVY == null) {
                str = str + " profile";
            }
            if (str.isEmpty()) {
                return new MY3jR(this.eszJ2B0a, this.aXYSYCVY.intValue(), this.eLbhX59K);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ev8eggfg.W7Cnq5.MY3jR
        public W7Cnq5.MY3jR eLbhX59K(OhhnIqrf.RFQ3AA8 rfq3aa8) {
            this.eLbhX59K = rfq3aa8;
            return this;
        }

        @Override // ev8eggfg.RFQ3AA8.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public W7Cnq5.MY3jR eszJ2B0a(int i10) {
            this.aXYSYCVY = Integer.valueOf(i10);
            return this;
        }

        public W7Cnq5.MY3jR zDWsfFRp(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.eszJ2B0a = str;
            return this;
        }
    }

    @Override // ev8eggfg.RFQ3AA8
    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        OhhnIqrf.RFQ3AA8 rfq3aa8;
        if (obj == this) {
            return true;
        }
        if (obj instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            if (this.eszJ2B0a.equals(w7Cnq5.eszJ2B0a()) && this.aXYSYCVY == w7Cnq5.aXYSYCVY() && ((rfq3aa8 = this.eLbhX59K) != null ? rfq3aa8.equals(w7Cnq5.zDWsfFRp()) : w7Cnq5.zDWsfFRp() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // ev8eggfg.RFQ3AA8
    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = (((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003;
        OhhnIqrf.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        return iHashCode ^ (rfq3aa8 == null ? 0 : rfq3aa8.hashCode());
    }

    public String toString() {
        return "VideoMimeInfo{mimeType=" + this.eszJ2B0a + ", profile=" + this.aXYSYCVY + ", compatibleVideoProfile=" + this.eLbhX59K + "}";
    }

    @Override // ev8eggfg.W7Cnq5
    public OhhnIqrf.RFQ3AA8 zDWsfFRp() {
        return this.eLbhX59K;
    }

    public MY3jR(String str, int i10, OhhnIqrf.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = rfq3aa8;
    }
}
