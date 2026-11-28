package osy4tr7p;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH extends AXWzg4r {
    public final Integer aXYSYCVY;
    public final long dUI84;
    public final VI3TfJlk eLbhX59K;
    public final long eszJ2B0a;
    public final byte[] ivfTYNl;
    public final XR9Xco oZ7qYn;
    public final String osx7Pl0E;
    public final Gyx10a rjljd6i;
    public final long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AXWzg4r.MY3jR {
        public Integer aXYSYCVY;
        public Long dUI84;
        public VI3TfJlk eLbhX59K;
        public Long eszJ2B0a;
        public byte[] ivfTYNl;
        public XR9Xco oZ7qYn;
        public String osx7Pl0E;
        public Gyx10a rjljd6i;
        public Long zDWsfFRp;

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r.MY3jR aXYSYCVY(VI3TfJlk vI3TfJlk) {
            this.eLbhX59K = vI3TfJlk;
            return this;
        }

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r.MY3jR dUI84(XR9Xco xR9Xco) {
            this.oZ7qYn = xR9Xco;
            return this;
        }

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r.MY3jR eLbhX59K(Integer num) {
            this.aXYSYCVY = num;
            return this;
        }

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " eventTimeMs";
            }
            if (this.zDWsfFRp == null) {
                str = str + " eventUptimeMs";
            }
            if (this.dUI84 == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new JQAVH(this.eszJ2B0a.longValue(), this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp.longValue(), this.ivfTYNl, this.osx7Pl0E, this.dUI84.longValue(), this.oZ7qYn, this.rjljd6i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r.MY3jR ivfTYNl(long j10) {
            this.zDWsfFRp = Long.valueOf(j10);
            return this;
        }

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r.MY3jR oZ7qYn(byte[] bArr) {
            this.ivfTYNl = bArr;
            return this;
        }

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r.MY3jR osx7Pl0E(Gyx10a gyx10a) {
            this.rjljd6i = gyx10a;
            return this;
        }

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r.MY3jR rjljd6i(String str) {
            this.osx7Pl0E = str;
            return this;
        }

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r.MY3jR zDWsfFRp(long j10) {
            this.eszJ2B0a = Long.valueOf(j10);
            return this;
        }

        @Override // osy4tr7p.AXWzg4r.MY3jR
        public AXWzg4r.MY3jR zPJpxWz(long j10) {
            this.dUI84 = Long.valueOf(j10);
            return this;
        }
    }

    @Override // osy4tr7p.AXWzg4r
    public VI3TfJlk aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // osy4tr7p.AXWzg4r
    public XR9Xco dUI84() {
        return this.oZ7qYn;
    }

    @Override // osy4tr7p.AXWzg4r
    public Integer eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        Integer num;
        VI3TfJlk vI3TfJlk;
        String str;
        XR9Xco xR9Xco;
        Gyx10a gyx10a;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AXWzg4r) {
            AXWzg4r aXWzg4r = (AXWzg4r) obj;
            if (this.eszJ2B0a == aXWzg4r.zDWsfFRp() && ((num = this.aXYSYCVY) != null ? num.equals(aXWzg4r.eLbhX59K()) : aXWzg4r.eLbhX59K() == null) && ((vI3TfJlk = this.eLbhX59K) != null ? vI3TfJlk.equals(aXWzg4r.aXYSYCVY()) : aXWzg4r.aXYSYCVY() == null) && this.zDWsfFRp == aXWzg4r.ivfTYNl()) {
                if (Arrays.equals(this.ivfTYNl, aXWzg4r instanceof JQAVH ? ((JQAVH) aXWzg4r).ivfTYNl : aXWzg4r.oZ7qYn()) && ((str = this.osx7Pl0E) != null ? str.equals(aXWzg4r.rjljd6i()) : aXWzg4r.rjljd6i() == null) && this.dUI84 == aXWzg4r.zPJpxWz() && ((xR9Xco = this.oZ7qYn) != null ? xR9Xco.equals(aXWzg4r.dUI84()) : aXWzg4r.dUI84() == null) && ((gyx10a = this.rjljd6i) != null ? gyx10a.equals(aXWzg4r.osx7Pl0E()) : aXWzg4r.osx7Pl0E() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.eszJ2B0a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.aXYSYCVY;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        VI3TfJlk vI3TfJlk = this.eLbhX59K;
        int iHashCode2 = vI3TfJlk == null ? 0 : vI3TfJlk.hashCode();
        long j11 = this.zDWsfFRp;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.ivfTYNl)) * 1000003;
        String str = this.osx7Pl0E;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j12 = this.dUI84;
        int i11 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        XR9Xco xR9Xco = this.oZ7qYn;
        int iHashCode5 = (i11 ^ (xR9Xco == null ? 0 : xR9Xco.hashCode())) * 1000003;
        Gyx10a gyx10a = this.rjljd6i;
        return iHashCode5 ^ (gyx10a != null ? gyx10a.hashCode() : 0);
    }

    @Override // osy4tr7p.AXWzg4r
    public long ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // osy4tr7p.AXWzg4r
    public byte[] oZ7qYn() {
        return this.ivfTYNl;
    }

    @Override // osy4tr7p.AXWzg4r
    public Gyx10a osx7Pl0E() {
        return this.rjljd6i;
    }

    @Override // osy4tr7p.AXWzg4r
    public String rjljd6i() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.eszJ2B0a + ", eventCode=" + this.aXYSYCVY + ", complianceData=" + this.eLbhX59K + ", eventUptimeMs=" + this.zDWsfFRp + ", sourceExtension=" + Arrays.toString(this.ivfTYNl) + ", sourceExtensionJsonProto3=" + this.osx7Pl0E + ", timezoneOffsetSeconds=" + this.dUI84 + ", networkConnectionInfo=" + this.oZ7qYn + ", experimentIds=" + this.rjljd6i + "}";
    }

    @Override // osy4tr7p.AXWzg4r
    public long zDWsfFRp() {
        return this.eszJ2B0a;
    }

    @Override // osy4tr7p.AXWzg4r
    public long zPJpxWz() {
        return this.dUI84;
    }

    public JQAVH(long j10, Integer num, VI3TfJlk vI3TfJlk, long j11, byte[] bArr, String str, long j12, XR9Xco xR9Xco, Gyx10a gyx10a) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = num;
        this.eLbhX59K = vI3TfJlk;
        this.zDWsfFRp = j11;
        this.ivfTYNl = bArr;
        this.osx7Pl0E = str;
        this.dUI84 = j12;
        this.oZ7qYn = xR9Xco;
        this.rjljd6i = gyx10a;
    }
}
