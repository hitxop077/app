package osy4tr7p;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI extends JmXmcSi {
    public final long aXYSYCVY;
    public final H8UuVVi dUI84;
    public final U080F eLbhX59K;
    public final long eszJ2B0a;
    public final String ivfTYNl;
    public final List osx7Pl0E;
    public final Integer zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JmXmcSi.MY3jR {
        public Long aXYSYCVY;
        public H8UuVVi dUI84;
        public U080F eLbhX59K;
        public Long eszJ2B0a;
        public String ivfTYNl;
        public List osx7Pl0E;
        public Integer zDWsfFRp;

        @Override // osy4tr7p.JmXmcSi.MY3jR
        public JmXmcSi.MY3jR aXYSYCVY(U080F u080f) {
            this.eLbhX59K = u080f;
            return this;
        }

        @Override // osy4tr7p.JmXmcSi.MY3jR
        public JmXmcSi.MY3jR dUI84(long j10) {
            this.eszJ2B0a = Long.valueOf(j10);
            return this;
        }

        @Override // osy4tr7p.JmXmcSi.MY3jR
        public JmXmcSi.MY3jR eLbhX59K(List list) {
            this.osx7Pl0E = list;
            return this;
        }

        @Override // osy4tr7p.JmXmcSi.MY3jR
        public JmXmcSi eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " requestTimeMs";
            }
            if (this.aXYSYCVY == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new Lx1jI(this.eszJ2B0a.longValue(), this.aXYSYCVY.longValue(), this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // osy4tr7p.JmXmcSi.MY3jR
        public JmXmcSi.MY3jR ivfTYNl(String str) {
            this.ivfTYNl = str;
            return this;
        }

        @Override // osy4tr7p.JmXmcSi.MY3jR
        public JmXmcSi.MY3jR oZ7qYn(long j10) {
            this.aXYSYCVY = Long.valueOf(j10);
            return this;
        }

        @Override // osy4tr7p.JmXmcSi.MY3jR
        public JmXmcSi.MY3jR osx7Pl0E(H8UuVVi h8UuVVi) {
            this.dUI84 = h8UuVVi;
            return this;
        }

        @Override // osy4tr7p.JmXmcSi.MY3jR
        public JmXmcSi.MY3jR zDWsfFRp(Integer num) {
            this.zDWsfFRp = num;
            return this;
        }
    }

    @Override // osy4tr7p.JmXmcSi
    public U080F aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // osy4tr7p.JmXmcSi
    public long dUI84() {
        return this.eszJ2B0a;
    }

    @Override // osy4tr7p.JmXmcSi
    public List eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        U080F u080f;
        Integer num;
        String str;
        List list;
        H8UuVVi h8UuVVi;
        if (obj == this) {
            return true;
        }
        if (obj instanceof JmXmcSi) {
            JmXmcSi jmXmcSi = (JmXmcSi) obj;
            if (this.eszJ2B0a == jmXmcSi.dUI84() && this.aXYSYCVY == jmXmcSi.oZ7qYn() && ((u080f = this.eLbhX59K) != null ? u080f.equals(jmXmcSi.aXYSYCVY()) : jmXmcSi.aXYSYCVY() == null) && ((num = this.zDWsfFRp) != null ? num.equals(jmXmcSi.zDWsfFRp()) : jmXmcSi.zDWsfFRp() == null) && ((str = this.ivfTYNl) != null ? str.equals(jmXmcSi.ivfTYNl()) : jmXmcSi.ivfTYNl() == null) && ((list = this.osx7Pl0E) != null ? list.equals(jmXmcSi.eLbhX59K()) : jmXmcSi.eLbhX59K() == null) && ((h8UuVVi = this.dUI84) != null ? h8UuVVi.equals(jmXmcSi.osx7Pl0E()) : jmXmcSi.osx7Pl0E() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.eszJ2B0a;
        long j11 = this.aXYSYCVY;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        U080F u080f = this.eLbhX59K;
        int iHashCode = (i10 ^ (u080f == null ? 0 : u080f.hashCode())) * 1000003;
        Integer num = this.zDWsfFRp;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.osx7Pl0E;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        H8UuVVi h8UuVVi = this.dUI84;
        return iHashCode4 ^ (h8UuVVi != null ? h8UuVVi.hashCode() : 0);
    }

    @Override // osy4tr7p.JmXmcSi
    public String ivfTYNl() {
        return this.ivfTYNl;
    }

    @Override // osy4tr7p.JmXmcSi
    public long oZ7qYn() {
        return this.aXYSYCVY;
    }

    @Override // osy4tr7p.JmXmcSi
    public H8UuVVi osx7Pl0E() {
        return this.dUI84;
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.eszJ2B0a + ", requestUptimeMs=" + this.aXYSYCVY + ", clientInfo=" + this.eLbhX59K + ", logSource=" + this.zDWsfFRp + ", logSourceName=" + this.ivfTYNl + ", logEvents=" + this.osx7Pl0E + ", qosTier=" + this.dUI84 + "}";
    }

    @Override // osy4tr7p.JmXmcSi
    public Integer zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public Lx1jI(long j10, long j11, U080F u080f, Integer num, String str, List list, H8UuVVi h8UuVVi) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = u080f;
        this.zDWsfFRp = num;
        this.ivfTYNl = str;
        this.osx7Pl0E = list;
        this.dUI84 = h8UuVVi;
    }
}
