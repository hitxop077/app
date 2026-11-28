package fe6rs;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class B7egvu implements QChIE25g {
    public final /* synthetic */ Intent aXYSYCVY;
    public final /* synthetic */ Context eLbhX59K;
    public final /* synthetic */ N1vNRFSd eszJ2B0a;
    public final /* synthetic */ TPlO3 zDWsfFRp;

    public B7egvu(TPlO3 tPlO3, N1vNRFSd n1vNRFSd, Intent intent, Context context) {
        this.zDWsfFRp = tPlO3;
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = intent;
        this.eLbhX59K = context;
    }

    @Override // fe6rs.QChIE25g
    public final void eszJ2B0a() {
        if (this.aXYSYCVY.getBooleanExtra("triggered_from_app_after_verification", false)) {
            this.zDWsfFRp.eszJ2B0a.aXYSYCVY("Splits copied and verified more than once.", new Object[0]);
        } else {
            this.aXYSYCVY.putExtra("triggered_from_app_after_verification", true);
            this.eLbhX59K.sendBroadcast(this.aXYSYCVY);
        }
    }

    @Override // fe6rs.QChIE25g
    public final void rjljd6i(int i10) {
        TPlO3 tPlO3 = this.zDWsfFRp;
        tPlO3.dUI84.post(new Db8eU7XV(tPlO3, this.eszJ2B0a, 6, i10));
    }

    @Override // fe6rs.QChIE25g
    public final void zza() {
        TPlO3 tPlO3 = this.zDWsfFRp;
        tPlO3.dUI84.post(new Db8eU7XV(tPlO3, this.eszJ2B0a, 5, 0));
    }
}
