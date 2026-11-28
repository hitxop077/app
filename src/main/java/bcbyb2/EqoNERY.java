package bcbyb2;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EqoNERY {
    public final boolean aXYSYCVY;
    public boolean eLbhX59K;
    public final String eszJ2B0a;
    public final /* synthetic */ JWMyM ivfTYNl;
    public boolean zDWsfFRp;

    public EqoNERY(JWMyM jWMyM, String str, boolean z10) {
        this.ivfTYNl = jWMyM;
        f5zilcb.VVpVRy.dUI84(str);
        this.eszJ2B0a = str;
        this.aXYSYCVY = z10;
    }

    public final boolean aXYSYCVY() {
        if (!this.eLbhX59K) {
            this.eLbhX59K = true;
            this.zDWsfFRp = this.ivfTYNl.egsKh().getBoolean(this.eszJ2B0a, this.aXYSYCVY);
        }
        return this.zDWsfFRp;
    }

    public final void eszJ2B0a(boolean z10) {
        SharedPreferences.Editor editorEdit = this.ivfTYNl.egsKh().edit();
        editorEdit.putBoolean(this.eszJ2B0a, z10);
        editorEdit.apply();
        this.zDWsfFRp = z10;
    }
}
