package hd07qwtb;

import android.util.Base64;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public abstract MY3jR aXYSYCVY(String str);

        public abstract MY3jR eLbhX59K(byte[] bArr);

        public abstract VI3TfJlk eszJ2B0a();

        public abstract MY3jR zDWsfFRp(qszy7qz.XbU7b xbU7b);
    }

    public static MY3jR eszJ2B0a() {
        return new LNd998w.AAnYcst().zDWsfFRp(qszy7qz.XbU7b.DEFAULT);
    }

    public abstract String aXYSYCVY();

    public abstract byte[] eLbhX59K();

    public boolean ivfTYNl() {
        return eLbhX59K() != null;
    }

    public VI3TfJlk osx7Pl0E(qszy7qz.XbU7b xbU7b) {
        return eszJ2B0a().aXYSYCVY(aXYSYCVY()).zDWsfFRp(xbU7b).eLbhX59K(eLbhX59K()).eszJ2B0a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", aXYSYCVY(), zDWsfFRp(), eLbhX59K() == null ? "" : Base64.encodeToString(eLbhX59K(), 2));
    }

    public abstract qszy7qz.XbU7b zDWsfFRp();
}
