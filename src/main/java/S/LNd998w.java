package S;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static LNd998w eszJ2B0a = eszJ2B0a().eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public abstract MY3jR aXYSYCVY(String str);

        public abstract MY3jR dUI84(RFQ3AA8.MY3jR mY3jR);

        public abstract MY3jR eLbhX59K(long j10);

        public abstract LNd998w eszJ2B0a();

        public abstract MY3jR ivfTYNl(String str);

        public abstract MY3jR oZ7qYn(long j10);

        public abstract MY3jR osx7Pl0E(String str);

        public abstract MY3jR zDWsfFRp(String str);
    }

    public static MY3jR eszJ2B0a() {
        return new S.MY3jR.AAnYcst().oZ7qYn(0L).dUI84(RFQ3AA8.MY3jR.ATTEMPT_MIGRATION).eLbhX59K(0L);
    }

    public abstract String aXYSYCVY();

    public abstract RFQ3AA8.MY3jR dUI84();

    public abstract long eLbhX59K();

    public abstract String ivfTYNl();

    public LNd998w jAM6dcNA() {
        return uYRSwDm().dUI84(RFQ3AA8.MY3jR.NOT_GENERATED).eszJ2B0a();
    }

    public LNd998w mTWLV() {
        return uYRSwDm().aXYSYCVY(null).eszJ2B0a();
    }

    public abstract long oZ7qYn();

    public abstract String osx7Pl0E();

    public LNd998w oyaOvpOs(String str) {
        return uYRSwDm().zDWsfFRp(str).dUI84(RFQ3AA8.MY3jR.UNREGISTERED).eszJ2B0a();
    }

    public boolean q1ORKN() {
        return dUI84() == RFQ3AA8.MY3jR.UNREGISTERED;
    }

    public boolean qLLw0g() {
        return dUI84() == RFQ3AA8.MY3jR.REGISTERED;
    }

    public LNd998w rJCQt16(String str) {
        return uYRSwDm().ivfTYNl(str).dUI84(RFQ3AA8.MY3jR.REGISTER_ERROR).eszJ2B0a();
    }

    public boolean rjljd6i() {
        return dUI84() == RFQ3AA8.MY3jR.REGISTER_ERROR;
    }

    public LNd998w rtsRj(String str, String str2, long j10, String str3, long j11) {
        return uYRSwDm().zDWsfFRp(str).dUI84(RFQ3AA8.MY3jR.REGISTERED).aXYSYCVY(str3).osx7Pl0E(str2).eLbhX59K(j11).oZ7qYn(j10).eszJ2B0a();
    }

    public boolean uTIfLNK0() {
        return dUI84() == RFQ3AA8.MY3jR.ATTEMPT_MIGRATION;
    }

    public abstract MY3jR uYRSwDm();

    public LNd998w yxejkub(String str, long j10, long j11) {
        return uYRSwDm().aXYSYCVY(str).eLbhX59K(j10).oZ7qYn(j11).eszJ2B0a();
    }

    public abstract String zDWsfFRp();

    public boolean zPJpxWz() {
        return dUI84() == RFQ3AA8.MY3jR.NOT_GENERATED || dUI84() == RFQ3AA8.MY3jR.ATTEMPT_MIGRATION;
    }
}
