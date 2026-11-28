package net.one97.paytm.moneytransfer.eas.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VVpVRy {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final boolean ivfTYNl;
    public final String oZ7qYn;
    public final boolean osx7Pl0E;
    public final String q1ORKN;
    public final String qLLw0g;
    public final String rjljd6i;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public boolean ivfTYNl;
        public boolean zDWsfFRp;
        public String osx7Pl0E = "";
        public String dUI84 = "";
        public String oZ7qYn = "";
        public String rjljd6i = "";
        public String zPJpxWz = "";
        public String qLLw0g = "";

        public MY3jR(String str, String str2, String str3) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = str3;
        }

        public final VVpVRy aXYSYCVY() {
            return new VVpVRy(this);
        }

        public final String dUI84() {
            return this.rjljd6i;
        }

        public final MY3jR eLbhX59K(String str) {
            this.dUI84 = str;
            return this;
        }

        public final MY3jR eszJ2B0a(String str) {
            this.osx7Pl0E = str;
            return this;
        }

        public final String ivfTYNl() {
            return this.dUI84;
        }

        public final MY3jR jAM6dcNA(String str) {
            this.qLLw0g = str;
            return this;
        }

        public final MY3jR mTWLV(boolean z10) {
            this.ivfTYNl = z10;
            return this;
        }

        public final String oZ7qYn() {
            return this.eszJ2B0a;
        }

        public final String osx7Pl0E() {
            return this.oZ7qYn;
        }

        public final String q1ORKN() {
            return this.eLbhX59K;
        }

        public final String qLLw0g() {
            return this.zPJpxWz;
        }

        public final boolean rJCQt16() {
            return this.ivfTYNl;
        }

        public final String rjljd6i() {
            return this.qLLw0g;
        }

        public final MY3jR rtsRj(String str) {
            this.zPJpxWz = str;
            return this;
        }

        public final MY3jR uTIfLNK0(String str) {
            this.oZ7qYn = str;
            return this;
        }

        public final MY3jR uYRSwDm(boolean z10) {
            this.zDWsfFRp = z10;
            return this;
        }

        public final boolean yxejkub() {
            return this.zDWsfFRp;
        }

        public final String zDWsfFRp() {
            return this.osx7Pl0E;
        }

        public final String zPJpxWz() {
            return this.aXYSYCVY;
        }
    }

    public VVpVRy(MY3jR builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.eszJ2B0a = builder;
        this.aXYSYCVY = builder.oZ7qYn();
        this.eLbhX59K = builder.zPJpxWz();
        this.zDWsfFRp = builder.q1ORKN();
        this.ivfTYNl = builder.yxejkub();
        this.osx7Pl0E = builder.rJCQt16();
        this.dUI84 = builder.zDWsfFRp();
        this.oZ7qYn = builder.ivfTYNl();
        this.rjljd6i = builder.osx7Pl0E();
        this.zPJpxWz = builder.dUI84();
        this.qLLw0g = builder.qLLw0g();
        this.q1ORKN = builder.rjljd6i();
    }

    public final String aXYSYCVY() {
        return this.oZ7qYn;
    }

    public final String dUI84() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.rjljd6i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VVpVRy) && Intrinsics.areEqual(this.eszJ2B0a, ((VVpVRy) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.dUI84;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String oZ7qYn() {
        return this.qLLw0g;
    }

    public final String osx7Pl0E() {
        return this.q1ORKN;
    }

    public final boolean qLLw0g() {
        return this.osx7Pl0E;
    }

    public final String rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "PayDeeplink(builder=" + this.eszJ2B0a + ")";
    }

    public final String zDWsfFRp() {
        return this.zPJpxWz;
    }

    public final boolean zPJpxWz() {
        return this.ivfTYNl;
    }
}
