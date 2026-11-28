package p033b;

import android.content.Context;
import b9h6jsx2.Bv3FS;
import b9h6jsx2.HicDZW;
import b9h6jsx2.JQAVH;
import b9h6jsx2.Lx1jI;
import b9h6jsx2.W7Cnq5;
import com.google.crypto.tink.shaded.protobuf.PGzD6265;
import java.io.FileNotFoundException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.ProviderException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final String zDWsfFRp = "MY3jR";
    public final b9h6jsx2.MY3jR aXYSYCVY;
    public JQAVH eLbhX59K;
    public final Bv3FS eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public JQAVH oZ7qYn;
        public Lx1jI eszJ2B0a = null;
        public Bv3FS aXYSYCVY = null;
        public String eLbhX59K = null;
        public b9h6jsx2.MY3jR zDWsfFRp = null;
        public boolean ivfTYNl = true;
        public W7Cnq5 osx7Pl0E = null;
        public KeyStore dUI84 = null;

        public final b9h6jsx2.MY3jR dUI84() throws KeyStoreException {
            if (!MY3jR.zDWsfFRp()) {
                String unused = MY3jR.zDWsfFRp;
                return null;
            }
            RFQ3AA8 rfq3aa8EszJ2B0a = this.dUI84 != null ? new RFQ3AA8.AAnYcst().aXYSYCVY(this.dUI84).eszJ2B0a() : new RFQ3AA8();
            boolean zIvfTYNl = rfq3aa8EszJ2B0a.ivfTYNl(this.eLbhX59K);
            if (!zIvfTYNl) {
                try {
                    RFQ3AA8.zDWsfFRp(this.eLbhX59K);
                } catch (GeneralSecurityException | ProviderException unused2) {
                    String unused3 = MY3jR.zDWsfFRp;
                    return null;
                }
            }
            try {
                return rfq3aa8EszJ2B0a.aXYSYCVY(this.eLbhX59K);
            } catch (GeneralSecurityException | ProviderException e10) {
                if (zIvfTYNl) {
                    throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.eLbhX59K), e10);
                }
                String unused4 = MY3jR.zDWsfFRp;
                return null;
            }
        }

        public final JQAVH ivfTYNl() {
            b9h6jsx2.MY3jR mY3jR = this.zDWsfFRp;
            if (mY3jR != null) {
                try {
                    return JQAVH.zPJpxWz(HicDZW.zPJpxWz(this.eszJ2B0a, mY3jR));
                } catch (PGzD6265 | GeneralSecurityException unused) {
                    String unused2 = MY3jR.zDWsfFRp;
                }
            }
            return JQAVH.zPJpxWz(b9h6jsx2.AAnYcst.eszJ2B0a(this.eszJ2B0a));
        }

        public AAnYcst oZ7qYn(W7Cnq5 w7Cnq5) {
            this.osx7Pl0E = w7Cnq5;
            return this;
        }

        public final JQAVH osx7Pl0E() throws GeneralSecurityException {
            try {
                return ivfTYNl();
            } catch (FileNotFoundException unused) {
                String unused2 = MY3jR.zDWsfFRp;
                if (this.osx7Pl0E == null) {
                    throw new GeneralSecurityException("cannot read or generate keyset");
                }
                JQAVH jqavhEszJ2B0a = JQAVH.rjljd6i().eszJ2B0a(this.osx7Pl0E);
                JQAVH jqavhOZ7qYn = jqavhEszJ2B0a.oZ7qYn(jqavhEszJ2B0a.eLbhX59K().dUI84().fIz14cTt(0).fIz14cTt());
                if (this.zDWsfFRp != null) {
                    jqavhOZ7qYn.eLbhX59K().qLLw0g(this.aXYSYCVY, this.zDWsfFRp);
                } else {
                    b9h6jsx2.AAnYcst.aXYSYCVY(jqavhOZ7qYn.eLbhX59K(), this.aXYSYCVY);
                }
                return jqavhOZ7qYn;
            }
        }

        public AAnYcst rjljd6i(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.ivfTYNl) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.eLbhX59K = str;
            return this;
        }

        public synchronized MY3jR zDWsfFRp() {
            try {
                if (this.eLbhX59K != null) {
                    this.zDWsfFRp = dUI84();
                }
                this.oZ7qYn = osx7Pl0E();
            } catch (Throwable th2) {
                throw th2;
            }
            return new MY3jR(this);
        }

        public AAnYcst zPJpxWz(Context context, String str, String str2) {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.eszJ2B0a = new LNd998w(context, str, str2);
            this.aXYSYCVY = new N1vNRFSd(context, str, str2);
            return this;
        }
    }

    public static boolean zDWsfFRp() {
        return true;
    }

    public synchronized HicDZW eLbhX59K() {
        return this.eLbhX59K.eLbhX59K();
    }

    public MY3jR(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst.aXYSYCVY;
        this.aXYSYCVY = aAnYcst.zDWsfFRp;
        this.eLbhX59K = aAnYcst.oZ7qYn;
    }
}
