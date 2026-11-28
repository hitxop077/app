package p142ej;

import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface AAnYcst {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: renamed from: ej.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1349AAnYcst {
        public static String eszJ2B0a(AAnYcst aAnYcst) {
            return SFMiYa.RETRY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements AAnYcst {
        public final int aXYSYCVY;
        public final boolean dUI84;
        public final String eLbhX59K = "Url Loading Failed";
        public final String zDWsfFRp = "Uh-Oh!";
        public final String ivfTYNl = "We don't support this link at the moment.";
        public final String osx7Pl0E = "blacklistedDomain";
        public final boolean oZ7qYn = true;

        public GU39Hcg(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // p142ej.AAnYcst
        public String aXYSYCVY() {
            return this.osx7Pl0E;
        }

        @Override // p142ej.AAnYcst
        public String dUI84() {
            return C1349AAnYcst.eszJ2B0a(this);
        }

        @Override // p142ej.AAnYcst
        public String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GU39Hcg) && this.aXYSYCVY == ((GU39Hcg) obj).aXYSYCVY;
        }

        @Override // p142ej.AAnYcst
        public int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return Integer.hashCode(this.aXYSYCVY);
        }

        @Override // p142ej.AAnYcst
        public String ivfTYNl() {
            return this.ivfTYNl;
        }

        @Override // p142ej.AAnYcst
        public String oZ7qYn() {
            return this.eLbhX59K;
        }

        @Override // p142ej.AAnYcst
        public boolean osx7Pl0E() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "SorryPopupError(code=" + this.aXYSYCVY + ")";
        }

        @Override // p142ej.AAnYcst
        public boolean zDWsfFRp() {
            return this.dUI84;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements AAnYcst {
        public final int aXYSYCVY;
        public final boolean dUI84;
        public final String eLbhX59K = "Connection Has Timed Out";
        public final String zDWsfFRp = "Connection Has Timed Out";
        public final String ivfTYNl = "The page you are trying to open is taking too long to respond.";
        public final String osx7Pl0E = "timeouth5";
        public final boolean oZ7qYn = true;

        public HicDZW(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // p142ej.AAnYcst
        public String aXYSYCVY() {
            return this.osx7Pl0E;
        }

        @Override // p142ej.AAnYcst
        public String dUI84() {
            return C1349AAnYcst.eszJ2B0a(this);
        }

        @Override // p142ej.AAnYcst
        public String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HicDZW) && this.aXYSYCVY == ((HicDZW) obj).aXYSYCVY;
        }

        @Override // p142ej.AAnYcst
        public int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return Integer.hashCode(this.aXYSYCVY);
        }

        @Override // p142ej.AAnYcst
        public String ivfTYNl() {
            return this.ivfTYNl;
        }

        @Override // p142ej.AAnYcst
        public String oZ7qYn() {
            return this.eLbhX59K;
        }

        @Override // p142ej.AAnYcst
        public boolean osx7Pl0E() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "TimeoutError(code=" + this.aXYSYCVY + ")";
        }

        @Override // p142ej.AAnYcst
        public boolean zDWsfFRp() {
            return this.dUI84;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements AAnYcst {
        public final int aXYSYCVY;
        public final boolean dUI84;
        public final String eLbhX59K = "Incorrect Deeplink/AID does not exist";
        public final String zDWsfFRp = "There's nothing here!";
        public final String ivfTYNl = "The page you are trying to access\ndoes not exist.";
        public final String osx7Pl0E = "pageNotExists";
        public final boolean oZ7qYn = true;

        public LNd998w(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // p142ej.AAnYcst
        public String aXYSYCVY() {
            return this.osx7Pl0E;
        }

        @Override // p142ej.AAnYcst
        public String dUI84() {
            return C1349AAnYcst.eszJ2B0a(this);
        }

        @Override // p142ej.AAnYcst
        public String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && this.aXYSYCVY == ((LNd998w) obj).aXYSYCVY;
        }

        @Override // p142ej.AAnYcst
        public int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return Integer.hashCode(this.aXYSYCVY);
        }

        @Override // p142ej.AAnYcst
        public String ivfTYNl() {
            return this.ivfTYNl;
        }

        @Override // p142ej.AAnYcst
        public String oZ7qYn() {
            return this.eLbhX59K;
        }

        @Override // p142ej.AAnYcst
        public boolean osx7Pl0E() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "NothingHereError(code=" + this.aXYSYCVY + ")";
        }

        @Override // p142ej.AAnYcst
        public boolean zDWsfFRp() {
            return this.dUI84;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final AAnYcst eszJ2B0a(int i10) {
            if (i10 != -11111) {
                if (i10 == -1009) {
                    return new RFQ3AA8(i10);
                }
                if (i10 != -9) {
                    if (i10 == 403) {
                        return new W7Cnq5(i10);
                    }
                    if (i10 == -1002) {
                        return new GU39Hcg(i10);
                    }
                    if (i10 == -1001) {
                        return new XbU7b(i10);
                    }
                    switch (i10) {
                        case 1:
                            return new W7Cnq5(i10);
                        case 2:
                            return new LNd998w(i10);
                        case 3:
                            return new GU39Hcg(i10);
                        case 4:
                            return new N1vNRFSd(i10);
                        case 5:
                            return new RFQ3AA8(i10);
                        case 6:
                            return new XbU7b(i10);
                        case 7:
                            return new HicDZW(i10);
                        case 8:
                            return new N1vNRFSd(i10);
                        default:
                            return new N1vNRFSd(i10);
                    }
                }
            }
            return new LNd998w(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements AAnYcst {
        public final int aXYSYCVY;
        public final String eLbhX59K = "Url Loading Failed";
        public final String zDWsfFRp = "It's not you, it's us!";
        public final String ivfTYNl = "We failed to load the page.";
        public final String osx7Pl0E = "appError";
        public final boolean dUI84 = true;
        public final boolean oZ7qYn = true;

        public N1vNRFSd(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // p142ej.AAnYcst
        public String aXYSYCVY() {
            return this.osx7Pl0E;
        }

        @Override // p142ej.AAnYcst
        public String dUI84() {
            return C1349AAnYcst.eszJ2B0a(this);
        }

        @Override // p142ej.AAnYcst
        public String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && this.aXYSYCVY == ((N1vNRFSd) obj).aXYSYCVY;
        }

        @Override // p142ej.AAnYcst
        public int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return Integer.hashCode(this.aXYSYCVY);
        }

        @Override // p142ej.AAnYcst
        public String ivfTYNl() {
            return this.ivfTYNl;
        }

        @Override // p142ej.AAnYcst
        public String oZ7qYn() {
            return this.eLbhX59K;
        }

        @Override // p142ej.AAnYcst
        public boolean osx7Pl0E() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "PageFailedError(code=" + this.aXYSYCVY + ")";
        }

        @Override // p142ej.AAnYcst
        public boolean zDWsfFRp() {
            return this.dUI84;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AAnYcst {
        public final int aXYSYCVY;
        public final String eLbhX59K = "Network Error";
        public final String zDWsfFRp = "Your network seems to be down!";
        public final String ivfTYNl = "Please check your internet connection.";
        public final String osx7Pl0E = "noNetwork";
        public final boolean dUI84 = true;
        public final boolean oZ7qYn = true;

        public RFQ3AA8(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // p142ej.AAnYcst
        public String aXYSYCVY() {
            return this.osx7Pl0E;
        }

        @Override // p142ej.AAnYcst
        public String dUI84() {
            return C1349AAnYcst.eszJ2B0a(this);
        }

        @Override // p142ej.AAnYcst
        public String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && this.aXYSYCVY == ((RFQ3AA8) obj).aXYSYCVY;
        }

        @Override // p142ej.AAnYcst
        public int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return Integer.hashCode(this.aXYSYCVY);
        }

        @Override // p142ej.AAnYcst
        public String ivfTYNl() {
            return this.ivfTYNl;
        }

        @Override // p142ej.AAnYcst
        public String oZ7qYn() {
            return this.eLbhX59K;
        }

        @Override // p142ej.AAnYcst
        public boolean osx7Pl0E() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "InternetConnectionError(code=" + this.aXYSYCVY + ")";
        }

        @Override // p142ej.AAnYcst
        public boolean zDWsfFRp() {
            return this.dUI84;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements AAnYcst {
        public final int aXYSYCVY;
        public final boolean dUI84;
        public final String eLbhX59K = "Domain Inside the app not whitelisted";
        public final String zDWsfFRp = "You should not be here!";
        public final String ivfTYNl = "You don't have permission to\naccess this page.";
        public final String osx7Pl0E = "noAccess";
        public final boolean oZ7qYn = true;

        public W7Cnq5(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // p142ej.AAnYcst
        public String aXYSYCVY() {
            return this.osx7Pl0E;
        }

        @Override // p142ej.AAnYcst
        public String dUI84() {
            return C1349AAnYcst.eszJ2B0a(this);
        }

        @Override // p142ej.AAnYcst
        public String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof W7Cnq5) && this.aXYSYCVY == ((W7Cnq5) obj).aXYSYCVY;
        }

        @Override // p142ej.AAnYcst
        public int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return Integer.hashCode(this.aXYSYCVY);
        }

        @Override // p142ej.AAnYcst
        public String ivfTYNl() {
            return this.ivfTYNl;
        }

        @Override // p142ej.AAnYcst
        public String oZ7qYn() {
            return this.eLbhX59K;
        }

        @Override // p142ej.AAnYcst
        public boolean osx7Pl0E() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "ShouldNotHereError(code=" + this.aXYSYCVY + ")";
        }

        @Override // p142ej.AAnYcst
        public boolean zDWsfFRp() {
            return this.dUI84;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements AAnYcst {
        public final int aXYSYCVY;
        public final String eLbhX59K = "GetAppDetailsAPI Failed/Server Error";
        public final String zDWsfFRp = "It's not you, it's us!";
        public final String ivfTYNl = "We failed to connect to the server.";
        public final String osx7Pl0E = "serverNotResponding";
        public final boolean dUI84 = true;
        public final boolean oZ7qYn = true;

        public XbU7b(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // p142ej.AAnYcst
        public String aXYSYCVY() {
            return this.osx7Pl0E;
        }

        @Override // p142ej.AAnYcst
        public String dUI84() {
            return "Try Again";
        }

        @Override // p142ej.AAnYcst
        public String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && this.aXYSYCVY == ((XbU7b) obj).aXYSYCVY;
        }

        @Override // p142ej.AAnYcst
        public int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return Integer.hashCode(this.aXYSYCVY);
        }

        @Override // p142ej.AAnYcst
        public String ivfTYNl() {
            return this.ivfTYNl;
        }

        @Override // p142ej.AAnYcst
        public String oZ7qYn() {
            return this.eLbhX59K;
        }

        @Override // p142ej.AAnYcst
        public boolean osx7Pl0E() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "ServerError(code=" + this.aXYSYCVY + ")";
        }

        @Override // p142ej.AAnYcst
        public boolean zDWsfFRp() {
            return this.dUI84;
        }
    }

    String aXYSYCVY();

    String dUI84();

    String eLbhX59K();

    int eszJ2B0a();

    String ivfTYNl();

    String oZ7qYn();

    boolean osx7Pl0E();

    boolean zDWsfFRp();
}
