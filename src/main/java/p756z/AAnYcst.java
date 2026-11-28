package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends ZKBAd {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final ZKBAd.LNd998w q1ORKN;
    public final ZKBAd.N1vNRFSd qLLw0g;
    public final String rjljd6i;
    public final ZKBAd.MY3jR uTIfLNK0;
    public final int zDWsfFRp;
    public final String zPJpxWz;

    /* JADX INFO: renamed from: z.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2370AAnYcst extends ZKBAd.AAnYcst {
        public String aXYSYCVY;
        public String dUI84;
        public int eLbhX59K;
        public String eszJ2B0a;
        public String ivfTYNl;
        public String oZ7qYn;
        public String osx7Pl0E;
        public ZKBAd.MY3jR q1ORKN;
        public ZKBAd.LNd998w qLLw0g;
        public String rjljd6i;
        public byte uTIfLNK0;
        public String zDWsfFRp;
        public ZKBAd.N1vNRFSd zPJpxWz;

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst aXYSYCVY(ZKBAd.MY3jR mY3jR) {
            this.q1ORKN = mY3jR;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst dUI84(String str) {
            this.ivfTYNl = str;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst eLbhX59K(String str) {
            this.dUI84 = str;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd eszJ2B0a() {
            if (this.uTIfLNK0 == 1 && this.eszJ2B0a != null && this.aXYSYCVY != null && this.zDWsfFRp != null && this.oZ7qYn != null && this.rjljd6i != null) {
                return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" sdkVersion");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" gmpAppId");
            }
            if ((1 & this.uTIfLNK0) == 0) {
                sb2.append(" platform");
            }
            if (this.zDWsfFRp == null) {
                sb2.append(" installationUuid");
            }
            if (this.oZ7qYn == null) {
                sb2.append(" buildVersion");
            }
            if (this.rjljd6i == null) {
                sb2.append(" displayVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst ivfTYNl(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.rjljd6i = str;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst oZ7qYn(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst osx7Pl0E(String str) {
            this.osx7Pl0E = str;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst q1ORKN(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst qLLw0g(int i10) {
            this.eLbhX59K = i10;
            this.uTIfLNK0 = (byte) (this.uTIfLNK0 | 1);
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst rjljd6i(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.zDWsfFRp = str;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst uTIfLNK0(ZKBAd.N1vNRFSd n1vNRFSd) {
            this.zPJpxWz = n1vNRFSd;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst zDWsfFRp(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.oZ7qYn = str;
            return this;
        }

        @Override // z.ZKBAd.AAnYcst
        public ZKBAd.AAnYcst zPJpxWz(ZKBAd.LNd998w lNd998w) {
            this.qLLw0g = lNd998w;
            return this;
        }

        public C2370AAnYcst() {
        }

        public C2370AAnYcst(ZKBAd zKBAd) {
            this.eszJ2B0a = zKBAd.uTIfLNK0();
            this.aXYSYCVY = zKBAd.rjljd6i();
            this.eLbhX59K = zKBAd.q1ORKN();
            this.zDWsfFRp = zKBAd.zPJpxWz();
            this.ivfTYNl = zKBAd.oZ7qYn();
            this.osx7Pl0E = zKBAd.dUI84();
            this.dUI84 = zKBAd.zDWsfFRp();
            this.oZ7qYn = zKBAd.ivfTYNl();
            this.rjljd6i = zKBAd.osx7Pl0E();
            this.zPJpxWz = zKBAd.uYRSwDm();
            this.qLLw0g = zKBAd.qLLw0g();
            this.q1ORKN = zKBAd.eLbhX59K();
            this.uTIfLNK0 = (byte) 1;
        }
    }

    @Override // p756z.ZKBAd
    public String dUI84() {
        return this.dUI84;
    }

    @Override // p756z.ZKBAd
    public ZKBAd.MY3jR eLbhX59K() {
        return this.uTIfLNK0;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        ZKBAd.N1vNRFSd n1vNRFSd;
        ZKBAd.LNd998w lNd998w;
        ZKBAd.MY3jR mY3jR;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd) {
            ZKBAd zKBAd = (ZKBAd) obj;
            if (this.aXYSYCVY.equals(zKBAd.uTIfLNK0()) && this.eLbhX59K.equals(zKBAd.rjljd6i()) && this.zDWsfFRp == zKBAd.q1ORKN() && this.ivfTYNl.equals(zKBAd.zPJpxWz()) && ((str = this.osx7Pl0E) != null ? str.equals(zKBAd.oZ7qYn()) : zKBAd.oZ7qYn() == null) && ((str2 = this.dUI84) != null ? str2.equals(zKBAd.dUI84()) : zKBAd.dUI84() == null) && ((str3 = this.oZ7qYn) != null ? str3.equals(zKBAd.zDWsfFRp()) : zKBAd.zDWsfFRp() == null) && this.rjljd6i.equals(zKBAd.ivfTYNl()) && this.zPJpxWz.equals(zKBAd.osx7Pl0E()) && ((n1vNRFSd = this.qLLw0g) != null ? n1vNRFSd.equals(zKBAd.uYRSwDm()) : zKBAd.uYRSwDm() == null) && ((lNd998w = this.q1ORKN) != null ? lNd998w.equals(zKBAd.qLLw0g()) : zKBAd.qLLw0g() == null) && ((mY3jR = this.uTIfLNK0) != null ? mY3jR.equals(zKBAd.eLbhX59K()) : zKBAd.eLbhX59K() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.aXYSYCVY.hashCode() ^ 1000003) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003;
        String str = this.osx7Pl0E;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.dUI84;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.oZ7qYn;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.rjljd6i.hashCode()) * 1000003) ^ this.zPJpxWz.hashCode()) * 1000003;
        ZKBAd.N1vNRFSd n1vNRFSd = this.qLLw0g;
        int iHashCode5 = (iHashCode4 ^ (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 1000003;
        ZKBAd.LNd998w lNd998w = this.q1ORKN;
        int iHashCode6 = (iHashCode5 ^ (lNd998w == null ? 0 : lNd998w.hashCode())) * 1000003;
        ZKBAd.MY3jR mY3jR = this.uTIfLNK0;
        return iHashCode6 ^ (mY3jR != null ? mY3jR.hashCode() : 0);
    }

    @Override // p756z.ZKBAd
    public String ivfTYNl() {
        return this.rjljd6i;
    }

    @Override // p756z.ZKBAd
    public String oZ7qYn() {
        return this.osx7Pl0E;
    }

    @Override // p756z.ZKBAd
    public String osx7Pl0E() {
        return this.zPJpxWz;
    }

    @Override // p756z.ZKBAd
    public int q1ORKN() {
        return this.zDWsfFRp;
    }

    @Override // p756z.ZKBAd
    public ZKBAd.LNd998w qLLw0g() {
        return this.q1ORKN;
    }

    @Override // p756z.ZKBAd
    public String rjljd6i() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.aXYSYCVY + ", gmpAppId=" + this.eLbhX59K + ", platform=" + this.zDWsfFRp + ", installationUuid=" + this.ivfTYNl + ", firebaseInstallationId=" + this.osx7Pl0E + ", firebaseAuthenticationToken=" + this.dUI84 + ", appQualitySessionId=" + this.oZ7qYn + ", buildVersion=" + this.rjljd6i + ", displayVersion=" + this.zPJpxWz + ", session=" + this.qLLw0g + ", ndkPayload=" + this.q1ORKN + ", appExitInfo=" + this.uTIfLNK0 + "}";
    }

    @Override // p756z.ZKBAd
    public String uTIfLNK0() {
        return this.aXYSYCVY;
    }

    @Override // p756z.ZKBAd
    public ZKBAd.N1vNRFSd uYRSwDm() {
        return this.qLLw0g;
    }

    @Override // p756z.ZKBAd
    public ZKBAd.AAnYcst yxejkub() {
        return new C2370AAnYcst(this);
    }

    @Override // p756z.ZKBAd
    public String zDWsfFRp() {
        return this.oZ7qYn;
    }

    @Override // p756z.ZKBAd
    public String zPJpxWz() {
        return this.ivfTYNl;
    }

    public AAnYcst(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, ZKBAd.N1vNRFSd n1vNRFSd, ZKBAd.LNd998w lNd998w, ZKBAd.MY3jR mY3jR) {
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = i10;
        this.ivfTYNl = str3;
        this.osx7Pl0E = str4;
        this.dUI84 = str5;
        this.oZ7qYn = str6;
        this.rjljd6i = str7;
        this.zPJpxWz = str8;
        this.qLLw0g = n1vNRFSd;
        this.q1ORKN = lNd998w;
        this.uTIfLNK0 = mY3jR;
    }
}
