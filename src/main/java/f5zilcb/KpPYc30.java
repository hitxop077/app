package f5zilcb;

import android.content.ComponentName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class KpPYc30 {
    public final String aXYSYCVY;
    public final ComponentName eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final int zDWsfFRp;

    public KpPYc30(String str, String str2, int i10, boolean z10) {
        VVpVRy.dUI84(str);
        this.eszJ2B0a = str;
        VVpVRy.dUI84(str2);
        this.aXYSYCVY = str2;
        this.eLbhX59K = null;
        this.zDWsfFRp = 4225;
        this.ivfTYNl = z10;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final ComponentName eLbhX59K() {
        return this.eLbhX59K;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KpPYc30)) {
            return false;
        }
        KpPYc30 kpPYc30 = (KpPYc30) obj;
        return Lx1jI.eszJ2B0a(this.eszJ2B0a, kpPYc30.eszJ2B0a) && Lx1jI.eszJ2B0a(this.aXYSYCVY, kpPYc30.aXYSYCVY) && Lx1jI.eszJ2B0a(this.eLbhX59K, kpPYc30.eLbhX59K) && this.ivfTYNl == kpPYc30.ivfTYNl;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, 4225, Boolean.valueOf(this.ivfTYNl));
    }

    public final String toString() {
        String str = this.eszJ2B0a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.eLbhX59K;
        VVpVRy.uTIfLNK0(componentName);
        return componentName.flattenToString();
    }

    public final boolean zDWsfFRp() {
        return this.ivfTYNl;
    }
}
