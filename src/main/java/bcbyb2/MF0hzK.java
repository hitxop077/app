package bcbyb2;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MF0hzK {
    public boolean aXYSYCVY;
    public String eLbhX59K;
    public final String eszJ2B0a;
    public final /* synthetic */ JWMyM zDWsfFRp;

    public MF0hzK(JWMyM jWMyM, String str, String str2) {
        this.zDWsfFRp = jWMyM;
        f5zilcb.VVpVRy.dUI84(str);
        this.eszJ2B0a = str;
    }

    public final void aXYSYCVY(String str) {
        SharedPreferences.Editor editorEdit = this.zDWsfFRp.egsKh().edit();
        editorEdit.putString(this.eszJ2B0a, str);
        editorEdit.apply();
        this.eLbhX59K = str;
    }

    public final String eszJ2B0a() {
        if (!this.aXYSYCVY) {
            this.aXYSYCVY = true;
            this.eLbhX59K = this.zDWsfFRp.egsKh().getString(this.eszJ2B0a, null);
        }
        return this.eLbhX59K;
    }
}
