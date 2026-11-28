package wjevkne;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import wjvz9nzo.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst implements wtq3v5k.XbU7b {
    public final RFQ3AA8 aXYSYCVY;
    public volatile byte[] dUI84;
    public final URL eLbhX59K;
    public String ivfTYNl;
    public int oZ7qYn;
    public URL osx7Pl0E;
    public final String zDWsfFRp;

    public AAnYcst(URL url) {
        this(url, RFQ3AA8.aXYSYCVY);
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        messageDigest.update(zDWsfFRp());
    }

    public final URL dUI84() {
        if (this.osx7Pl0E == null) {
            this.osx7Pl0E = new URL(osx7Pl0E());
        }
        return this.osx7Pl0E;
    }

    public String eLbhX59K() {
        String str = this.zDWsfFRp;
        return str != null ? str : ((URL) Lx1jI.zDWsfFRp(this.eLbhX59K)).toString();
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        if (obj instanceof AAnYcst) {
            AAnYcst aAnYcst = (AAnYcst) obj;
            if (eLbhX59K().equals(aAnYcst.eLbhX59K()) && this.aXYSYCVY.equals(aAnYcst.aXYSYCVY)) {
                return true;
            }
        }
        return false;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        if (this.oZ7qYn == 0) {
            int iHashCode = eLbhX59K().hashCode();
            this.oZ7qYn = iHashCode;
            this.oZ7qYn = (iHashCode * 31) + this.aXYSYCVY.hashCode();
        }
        return this.oZ7qYn;
    }

    public Map ivfTYNl() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    public String oZ7qYn() {
        return osx7Pl0E();
    }

    public final String osx7Pl0E() {
        if (TextUtils.isEmpty(this.ivfTYNl)) {
            String string = this.zDWsfFRp;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) Lx1jI.zDWsfFRp(this.eLbhX59K)).toString();
            }
            this.ivfTYNl = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.ivfTYNl;
    }

    public URL rjljd6i() {
        return dUI84();
    }

    public String toString() {
        return eLbhX59K();
    }

    public final byte[] zDWsfFRp() {
        if (this.dUI84 == null) {
            this.dUI84 = eLbhX59K().getBytes(wtq3v5k.XbU7b.eszJ2B0a);
        }
        return this.dUI84;
    }

    public AAnYcst(String str) {
        this(str, RFQ3AA8.aXYSYCVY);
    }

    public AAnYcst(URL url, RFQ3AA8 rfq3aa8) {
        this.eLbhX59K = (URL) Lx1jI.zDWsfFRp(url);
        this.zDWsfFRp = null;
        this.aXYSYCVY = (RFQ3AA8) Lx1jI.zDWsfFRp(rfq3aa8);
    }

    public AAnYcst(String str, RFQ3AA8 rfq3aa8) {
        this.eLbhX59K = null;
        this.zDWsfFRp = Lx1jI.aXYSYCVY(str);
        this.aXYSYCVY = (RFQ3AA8) Lx1jI.zDWsfFRp(rfq3aa8);
    }
}
