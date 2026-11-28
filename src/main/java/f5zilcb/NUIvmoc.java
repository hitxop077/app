package f5zilcb;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NUIvmoc implements com.google.android.gms.common.api.MY3jR.LNd998w {
    public static final NUIvmoc vo5p9AUA = eszJ2B0a().eszJ2B0a();
    public final String njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public String eszJ2B0a;

        public /* synthetic */ MY3jR(JmXmcSi jmXmcSi) {
        }

        public MY3jR aXYSYCVY(String str) {
            this.eszJ2B0a = str;
            return this;
        }

        public NUIvmoc eszJ2B0a() {
            return new NUIvmoc(this.eszJ2B0a, null);
        }
    }

    public /* synthetic */ NUIvmoc(String str, Jg4Z0Io9 jg4Z0Io9) {
        this.njNibPNp = str;
    }

    public static MY3jR eszJ2B0a() {
        return new MY3jR(null);
    }

    public final Bundle aXYSYCVY() {
        Bundle bundle = new Bundle();
        String str = this.njNibPNp;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NUIvmoc) {
            return Lx1jI.eszJ2B0a(this.njNibPNp, ((NUIvmoc) obj).njNibPNp);
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp);
    }
}
