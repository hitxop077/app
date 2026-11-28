package t113bffj;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import wjvz9nzo.Bv3FS;
import wjvz9nzo.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JQAVH {
    public final wjvz9nzo.GU39Hcg eszJ2B0a = new wjvz9nzo.GU39Hcg(1000);
    public final wodoxfe.XbU7b aXYSYCVY = ujcld.MY3jR.zDWsfFRp(10, new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ujcld.MY3jR.XbU7b {
        public final MessageDigest njNibPNp;
        public final ujcld.RFQ3AA8 vo5p9AUA = ujcld.RFQ3AA8.eszJ2B0a();

        public AAnYcst(MessageDigest messageDigest) {
            this.njNibPNp = messageDigest;
        }

        @Override // ujcld.MY3jR.XbU7b
        public ujcld.RFQ3AA8 osx7Pl0E() {
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ujcld.MY3jR.LNd998w {
        public MY3jR() {
        }

        @Override // ujcld.MY3jR.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public AAnYcst create() {
            try {
                return new AAnYcst(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public String aXYSYCVY(wtq3v5k.XbU7b xbU7b) {
        String strEszJ2B0a;
        synchronized (this.eszJ2B0a) {
            strEszJ2B0a = (String) this.eszJ2B0a.dUI84(xbU7b);
        }
        if (strEszJ2B0a == null) {
            strEszJ2B0a = eszJ2B0a(xbU7b);
        }
        synchronized (this.eszJ2B0a) {
            this.eszJ2B0a.qLLw0g(xbU7b, strEszJ2B0a);
        }
        return strEszJ2B0a;
    }

    public final String eszJ2B0a(wtq3v5k.XbU7b xbU7b) {
        AAnYcst aAnYcst = (AAnYcst) Lx1jI.zDWsfFRp(this.aXYSYCVY.acquire());
        try {
            xbU7b.aXYSYCVY(aAnYcst.njNibPNp);
            return Bv3FS.eImdmIyv(aAnYcst.njNibPNp.digest());
        } finally {
            this.aXYSYCVY.eszJ2B0a(aAnYcst);
        }
    }
}
