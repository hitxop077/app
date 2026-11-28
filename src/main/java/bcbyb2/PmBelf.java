package bcbyb2;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PmBelf {
    public final long aXYSYCVY;
    public boolean eLbhX59K;
    public final String eszJ2B0a;
    public final /* synthetic */ JWMyM ivfTYNl;
    public long zDWsfFRp;

    public PmBelf(JWMyM jWMyM, String str, long j10) {
        this.ivfTYNl = jWMyM;
        f5zilcb.VVpVRy.dUI84(str);
        this.eszJ2B0a = str;
        this.aXYSYCVY = j10;
    }

    public final void aXYSYCVY(long j10) {
        SharedPreferences.Editor editorEdit = this.ivfTYNl.egsKh().edit();
        editorEdit.putLong(this.eszJ2B0a, j10);
        editorEdit.apply();
        this.zDWsfFRp = j10;
    }

    public final long eszJ2B0a() {
        if (!this.eLbhX59K) {
            this.eLbhX59K = true;
            this.zDWsfFRp = this.ivfTYNl.egsKh().getLong(this.eszJ2B0a, this.aXYSYCVY);
        }
        return this.zDWsfFRp;
    }
}
