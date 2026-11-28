package s0nd2hm0;

import android.os.Bundle;
import f5zilcb.Lx1jI;
import t1e0723.U080F;
import vdo29.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final com.google.android.gms.common.api.MY3jR aXYSYCVY;
    public static final com.google.android.gms.common.api.MY3jR.W7Cnq5 dUI84;
    public static final com.google.android.gms.common.api.MY3jR eLbhX59K;
    public static final com.google.android.gms.common.api.MY3jR eszJ2B0a;
    public static final y43rtgh.AAnYcst ivfTYNl;
    public static final com.google.android.gms.common.api.MY3jR.W7Cnq5 oZ7qYn;
    public static final sfw1o.MY3jR osx7Pl0E;
    public static final com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR rjljd6i;
    public static final m75fde.MY3jR zDWsfFRp;
    public static final com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR zPJpxWz;

    /* JADX INFO: renamed from: s0nd2hm0.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2228MY3jR implements com.google.android.gms.common.api.MY3jR.LNd998w {
        public static final C2228MY3jR zYD7SXW6 = new C2228MY3jR(new C2229MY3jR());
        public final String gmzPK;
        public final String njNibPNp = null;
        public final boolean vo5p9AUA;

        /* JADX INFO: renamed from: s0nd2hm0.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2229MY3jR {
            public String aXYSYCVY;
            public Boolean eszJ2B0a;

            public C2229MY3jR() {
                this.eszJ2B0a = Boolean.FALSE;
            }

            public final C2229MY3jR eszJ2B0a(String str) {
                this.aXYSYCVY = str;
                return this;
            }

            public C2229MY3jR(C2228MY3jR c2228MY3jR) {
                this.eszJ2B0a = Boolean.FALSE;
                C2228MY3jR.aXYSYCVY(c2228MY3jR);
                this.eszJ2B0a = Boolean.valueOf(c2228MY3jR.vo5p9AUA);
                this.aXYSYCVY = c2228MY3jR.gmzPK;
            }
        }

        public C2228MY3jR(C2229MY3jR c2229MY3jR) {
            this.vo5p9AUA = c2229MY3jR.eszJ2B0a.booleanValue();
            this.gmzPK = c2229MY3jR.aXYSYCVY;
        }

        public static /* bridge */ /* synthetic */ String aXYSYCVY(C2228MY3jR c2228MY3jR) {
            String str = c2228MY3jR.njNibPNp;
            return null;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C2228MY3jR)) {
                return false;
            }
            C2228MY3jR c2228MY3jR = (C2228MY3jR) obj;
            String str = c2228MY3jR.njNibPNp;
            return Lx1jI.eszJ2B0a(null, null) && this.vo5p9AUA == c2228MY3jR.vo5p9AUA && Lx1jI.eszJ2B0a(this.gmzPK, c2228MY3jR.gmzPK);
        }

        public final Bundle eszJ2B0a() {
            Bundle bundle = new Bundle();
            bundle.putString("consumer_package", null);
            bundle.putBoolean("force_save_dialog", this.vo5p9AUA);
            bundle.putString("log_session_id", this.gmzPK);
            return bundle;
        }

        public int hashCode() {
            return Lx1jI.aXYSYCVY(null, Boolean.valueOf(this.vo5p9AUA), this.gmzPK);
        }

        public final String zDWsfFRp() {
            return this.gmzPK;
        }
    }

    static {
        com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = new com.google.android.gms.common.api.MY3jR.W7Cnq5();
        dUI84 = w7Cnq5;
        com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq6 = new com.google.android.gms.common.api.MY3jR.W7Cnq5();
        oZ7qYn = w7Cnq6;
        LNd998w lNd998w = new LNd998w();
        rjljd6i = lNd998w;
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        zPJpxWz = n1vNRFSd;
        eszJ2B0a = AAnYcst.eszJ2B0a;
        aXYSYCVY = new com.google.android.gms.common.api.MY3jR("Auth.CREDENTIALS_API", lNd998w, w7Cnq5);
        eLbhX59K = new com.google.android.gms.common.api.MY3jR("Auth.GOOGLE_SIGN_IN_API", n1vNRFSd, w7Cnq6);
        zDWsfFRp = AAnYcst.aXYSYCVY;
        ivfTYNl = new U080F();
        osx7Pl0E = new W7Cnq5();
    }
}
