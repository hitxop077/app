package bcbyb2;

import com.paytm.network.utils.RedirectTrail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Sg6cNNJ implements Runnable {
    public final /* synthetic */ O4dWSEah fdmP9GD;
    public final /* synthetic */ Object gmzPK;
    public final /* synthetic */ int njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ Object xINpNt2d;
    public final /* synthetic */ Object zYD7SXW6;

    public Sg6cNNJ(O4dWSEah o4dWSEah, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = obj;
        this.zYD7SXW6 = obj2;
        this.xINpNt2d = obj3;
        this.fdmP9GD = o4dWSEah;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JWMyM jWMyMJdF33N = this.fdmP9GD.eszJ2B0a.jdF33N();
        if (!jWMyMJdF33N.rJCQt16()) {
            this.fdmP9GD.sMxPLer(6, "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (this.fdmP9GD.eLbhX59K == 0) {
            if (this.fdmP9GD.eLbhX59K().oyaOvpOs()) {
                this.fdmP9GD.eLbhX59K = 'C';
            } else {
                this.fdmP9GD.eLbhX59K = 'c';
            }
        }
        if (this.fdmP9GD.zDWsfFRp < 0) {
            this.fdmP9GD.zDWsfFRp = 102001L;
        }
        String strSubstring = "2" + "01VDIWEA?".charAt(this.njNibPNp) + this.fdmP9GD.eLbhX59K + this.fdmP9GD.zDWsfFRp + p497q7.SFMiYa.COLON + O4dWSEah.bsO5Vo(true, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
        if (strSubstring.length() > 1024) {
            strSubstring = this.vo5p9AUA.substring(0, RedirectTrail.MAX_SERIALIZED_LEN);
        }
        Ln4GY ln4GY = jWMyMJdF33N.osx7Pl0E;
        if (ln4GY != null) {
            ln4GY.aXYSYCVY(strSubstring, 1L);
        }
    }
}
