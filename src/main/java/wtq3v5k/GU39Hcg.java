package wtq3v5k;

import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public static final AAnYcst ivfTYNl = new MY3jR();
    public final AAnYcst aXYSYCVY;
    public final String eLbhX59K;
    public final Object eszJ2B0a;
    public volatile byte[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void eszJ2B0a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    public GU39Hcg(String str, Object obj, AAnYcst aAnYcst) {
        this.eLbhX59K = wjvz9nzo.Lx1jI.aXYSYCVY(str);
        this.eszJ2B0a = obj;
        this.aXYSYCVY = (AAnYcst) wjvz9nzo.Lx1jI.zDWsfFRp(aAnYcst);
    }

    public static AAnYcst aXYSYCVY() {
        return ivfTYNl;
    }

    public static GU39Hcg eszJ2B0a(String str, Object obj, AAnYcst aAnYcst) {
        return new GU39Hcg(str, obj, aAnYcst);
    }

    public static GU39Hcg ivfTYNl(String str) {
        return new GU39Hcg(str, null, aXYSYCVY());
    }

    public static GU39Hcg osx7Pl0E(String str, Object obj) {
        return new GU39Hcg(str, obj, aXYSYCVY());
    }

    public void dUI84(Object obj, MessageDigest messageDigest) {
        this.aXYSYCVY.eszJ2B0a(zDWsfFRp(), obj, messageDigest);
    }

    public Object eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GU39Hcg) {
            return this.eLbhX59K.equals(((GU39Hcg) obj).eLbhX59K);
        }
        return false;
    }

    public int hashCode() {
        return this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.eLbhX59K + "'}";
    }

    public final byte[] zDWsfFRp() {
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = this.eLbhX59K.getBytes(XbU7b.eszJ2B0a);
        }
        return this.zDWsfFRp;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AAnYcst {
        @Override // wtq3v5k.GU39Hcg.AAnYcst
        public void eszJ2B0a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
