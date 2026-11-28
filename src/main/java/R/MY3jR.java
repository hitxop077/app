package R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends VVpVRy {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends VVpVRy.MY3jR {
        public Long aXYSYCVY;
        public Long eLbhX59K;
        public String eszJ2B0a;

        @Override // R.VVpVRy.MY3jR
        public VVpVRy.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // R.VVpVRy.MY3jR
        public VVpVRy.MY3jR eLbhX59K(long j10) {
            this.eLbhX59K = Long.valueOf(j10);
            return this;
        }

        @Override // R.VVpVRy.MY3jR
        public VVpVRy eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " token";
            }
            if (this.aXYSYCVY == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.eLbhX59K == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new MY3jR(this.eszJ2B0a, this.aXYSYCVY.longValue(), this.eLbhX59K.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // R.VVpVRy.MY3jR
        public VVpVRy.MY3jR zDWsfFRp(long j10) {
            this.aXYSYCVY = Long.valueOf(j10);
            return this;
        }
    }

    @Override // R.VVpVRy
    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // R.VVpVRy
    public long eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof VVpVRy) {
            VVpVRy vVpVRy = (VVpVRy) obj;
            if (this.eszJ2B0a.equals(vVpVRy.aXYSYCVY()) && this.aXYSYCVY == vVpVRy.zDWsfFRp() && this.eLbhX59K == vVpVRy.eLbhX59K()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.aXYSYCVY;
        long j11 = this.eLbhX59K;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.eszJ2B0a + ", tokenExpirationTimestamp=" + this.aXYSYCVY + ", tokenCreationTimestamp=" + this.eLbhX59K + "}";
    }

    @Override // R.VVpVRy
    public long zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public MY3jR(String str, long j10, long j11) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
    }
}
