package p399n;

import android.os.Bundle;
import com.google.firebase.appindexing.internal.zzb;
import com.google.firebase.appindexing.internal.zzc;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: n.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1569MY3jR {
        public final String aXYSYCVY;
        public String dUI84;
        public String eLbhX59K;
        public final Bundle eszJ2B0a = new Bundle();
        public String ivfTYNl;
        public zzb osx7Pl0E;
        public String zDWsfFRp;

        public C1569MY3jR(String str) {
            this.aXYSYCVY = str;
        }

        public C1569MY3jR aXYSYCVY(String str, String str2) {
            VVpVRy.uTIfLNK0(str);
            VVpVRy.uTIfLNK0(str2);
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
            return this;
        }

        public MY3jR eszJ2B0a() {
            VVpVRy.uYRSwDm(this.eLbhX59K, "setObject is required before calling build().");
            VVpVRy.uYRSwDm(this.zDWsfFRp, "setObject is required before calling build().");
            String str = this.aXYSYCVY;
            String str2 = this.eLbhX59K;
            String str3 = this.zDWsfFRp;
            String str4 = this.ivfTYNl;
            zzb zzbVarEszJ2B0a = this.osx7Pl0E;
            if (zzbVarEszJ2B0a == null) {
                zzbVarEszJ2B0a = new AAnYcst().eszJ2B0a();
            }
            return new zzc(str, str2, str3, str4, zzbVarEszJ2B0a, this.dUI84, this.eszJ2B0a);
        }
    }
}
