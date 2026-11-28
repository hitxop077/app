package seuo101j;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends N1vNRFSd {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd.MY3jR {
        public String aXYSYCVY;
        public String eLbhX59K;
        public String eszJ2B0a;
        public String zDWsfFRp;

        @Override // seuo101j.N1vNRFSd.MY3jR
        public N1vNRFSd.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglExtensions");
            }
            this.zDWsfFRp = str;
            return this;
        }

        @Override // seuo101j.N1vNRFSd.MY3jR
        public N1vNRFSd.MY3jR eLbhX59K(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // seuo101j.N1vNRFSd.MY3jR
        public N1vNRFSd eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " glVersion";
            }
            if (this.aXYSYCVY == null) {
                str = str + " eglVersion";
            }
            if (this.eLbhX59K == null) {
                str = str + " glExtensions";
            }
            if (this.zDWsfFRp == null) {
                str = str + " eglExtensions";
            }
            if (str.isEmpty()) {
                return new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // seuo101j.N1vNRFSd.MY3jR
        public N1vNRFSd.MY3jR ivfTYNl(String str) {
            if (str == null) {
                throw new NullPointerException("Null glVersion");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // seuo101j.N1vNRFSd.MY3jR
        public N1vNRFSd.MY3jR zDWsfFRp(String str) {
            if (str == null) {
                throw new NullPointerException("Null glExtensions");
            }
            this.eLbhX59K = str;
            return this;
        }
    }

    @Override // seuo101j.N1vNRFSd
    public String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // seuo101j.N1vNRFSd
    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            if (this.eszJ2B0a.equals(n1vNRFSd.ivfTYNl()) && this.aXYSYCVY.equals(n1vNRFSd.eLbhX59K()) && this.eLbhX59K.equals(n1vNRFSd.zDWsfFRp()) && this.zDWsfFRp.equals(n1vNRFSd.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode();
    }

    @Override // seuo101j.N1vNRFSd
    public String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.eszJ2B0a + ", eglVersion=" + this.aXYSYCVY + ", glExtensions=" + this.eLbhX59K + ", eglExtensions=" + this.zDWsfFRp + "}";
    }

    @Override // seuo101j.N1vNRFSd
    public String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public MY3jR(String str, String str2, String str3, String str4) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
    }
}
