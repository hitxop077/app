package p269io.netty.util.internal.logging;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd {
    public static volatile N1vNRFSd eszJ2B0a;

    public static LNd998w aXYSYCVY(Class cls) {
        return eLbhX59K(cls.getName());
    }

    public static N1vNRFSd dUI84(String str) {
        try {
            N1vNRFSd n1vNRFSd = HicDZW.aXYSYCVY;
            n1vNRFSd.ivfTYNl(str).debug("Using Log4J2 as the default logging framework");
            return n1vNRFSd;
        } catch (Exception | LinkageError unused) {
            return null;
        }
    }

    public static LNd998w eLbhX59K(String str) {
        return eszJ2B0a().ivfTYNl(str);
    }

    public static N1vNRFSd eszJ2B0a() {
        if (eszJ2B0a == null) {
            eszJ2B0a = zDWsfFRp(N1vNRFSd.class.getName());
        }
        return eszJ2B0a;
    }

    public static N1vNRFSd oZ7qYn(String str) {
        try {
            N1vNRFSd n1vNRFSd = Lx1jI.aXYSYCVY;
            n1vNRFSd.ivfTYNl(str).debug("Using Log4J as the default logging framework");
            return n1vNRFSd;
        } catch (Exception | LinkageError unused) {
            return null;
        }
    }

    public static N1vNRFSd osx7Pl0E(String str) {
        N1vNRFSd n1vNRFSd = W7Cnq5.aXYSYCVY;
        n1vNRFSd.ivfTYNl(str).debug("Using java.util.logging as the default logging framework");
        return n1vNRFSd;
    }

    public static N1vNRFSd rjljd6i(String str) {
        try {
            N1vNRFSd n1vNRFSdZPJpxWz = SFMiYa.zPJpxWz();
            n1vNRFSdZPJpxWz.ivfTYNl(str).debug("Using SLF4J as the default logging framework");
            return n1vNRFSdZPJpxWz;
        } catch (Exception | LinkageError unused) {
            return null;
        }
    }

    public static N1vNRFSd zDWsfFRp(String str) {
        N1vNRFSd n1vNRFSdRjljd6i = rjljd6i(str);
        if (n1vNRFSdRjljd6i != null) {
            return n1vNRFSdRjljd6i;
        }
        N1vNRFSd n1vNRFSdDUI84 = dUI84(str);
        if (n1vNRFSdDUI84 != null) {
            return n1vNRFSdDUI84;
        }
        N1vNRFSd n1vNRFSdOZ7qYn = oZ7qYn(str);
        return n1vNRFSdOZ7qYn != null ? n1vNRFSdOZ7qYn : osx7Pl0E(str);
    }

    public abstract LNd998w ivfTYNl(String str);
}
