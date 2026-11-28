package Tc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final long dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final int rjljd6i;
    public final String zDWsfFRp;
    public String zPJpxWz;
    public static final AAnYcst qLLw0g = new AAnYcst(null);
    public static final int q1ORKN = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0190MY3jR eszJ2B0a(String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new C0190MY3jR(uri);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: Tc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0190MY3jR {
        public String aXYSYCVY;
        public long dUI84;
        public String eLbhX59K;
        public final String eszJ2B0a;
        public int ivfTYNl;
        public int oZ7qYn;
        public int osx7Pl0E;
        public int rjljd6i;
        public String zDWsfFRp;
        public String zPJpxWz;

        public C0190MY3jR(String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.eszJ2B0a = uri;
            this.aXYSYCVY = "";
            this.eLbhX59K = "";
            this.zDWsfFRp = "";
            this.rjljd6i = 200;
            this.zPJpxWz = "DESIGN";
        }

        public final C0190MY3jR aXYSYCVY(String customMessage) {
            Intrinsics.checkNotNullParameter(customMessage, "customMessage");
            this.eLbhX59K = customMessage;
            return this;
        }

        public final C0190MY3jR dUI84(long j10) {
            this.dUI84 = j10;
            return this;
        }

        public final C0190MY3jR eLbhX59K(int i10) {
            this.ivfTYNl = i10;
            return this;
        }

        public final MY3jR eszJ2B0a() {
            return new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, null);
        }

        public final C0190MY3jR ivfTYNl(String flowName) {
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            this.aXYSYCVY = flowName;
            return this;
        }

        public final C0190MY3jR osx7Pl0E(int i10) {
            this.oZ7qYn = i10;
            return this;
        }

        public final C0190MY3jR zDWsfFRp(int i10) {
            this.osx7Pl0E = i10;
            return this;
        }
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, int i10, int i11, long j10, int i12, int i13, String str5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i10, i11, j10, i12, i13, str5);
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final int dUI84() {
        return this.rjljd6i;
    }

    public final int eLbhX59K() {
        return this.ivfTYNl;
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final long oZ7qYn() {
        return this.dUI84;
    }

    public final int osx7Pl0E() {
        return this.oZ7qYn;
    }

    public final String rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "HawkEyeModel(uri='" + this.eszJ2B0a + "', flowName='" + this.aXYSYCVY + "', customMessage='" + this.eLbhX59K + "', customMessage1='" + this.zDWsfFRp + "', customValue=" + this.ivfTYNl + ", customValue1=" + this.osx7Pl0E + ", responseTime=" + this.dUI84 + ", requestSize=" + this.oZ7qYn + ", responseCode=" + this.rjljd6i + ", verticalName='" + this.zPJpxWz + "')";
    }

    public final int zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public final String zPJpxWz() {
        return this.zPJpxWz;
    }

    public MY3jR(String str, String str2, String str3, String str4, int i10, int i11, long j10, int i12, int i13, String str5) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        this.dUI84 = j10;
        this.oZ7qYn = i12;
        this.rjljd6i = i13;
        this.zPJpxWz = str5;
    }
}
