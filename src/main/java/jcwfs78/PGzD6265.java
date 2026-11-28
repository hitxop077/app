package jcwfs78;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PGzD6265 extends OTtpwH {
    public final androidx.collection.AAnYcst fdmP9GD;
    public final XbU7b vskcqLTQ;

    public PGzD6265(JQAVH jqavh, XbU7b xbU7b, uchv3v.N1vNRFSd n1vNRFSd) {
        super(jqavh, n1vNRFSd);
        this.fdmP9GD = new androidx.collection.AAnYcst();
        this.vskcqLTQ = xbU7b;
        this.njNibPNp.tsE7SX("ConnectionlessLifecycleHelper", this);
    }

    public static void n84TFkA9(Activity activity, XbU7b xbU7b, AAnYcst aAnYcst) {
        JQAVH jqavhELbhX59K = HicDZW.eLbhX59K(activity);
        PGzD6265 pGzD6265 = (PGzD6265) jqavhELbhX59K.oZuW0("ConnectionlessLifecycleHelper", PGzD6265.class);
        if (pGzD6265 == null) {
            pGzD6265 = new PGzD6265(jqavhELbhX59K, xbU7b, uchv3v.N1vNRFSd.jAM6dcNA());
        }
        f5zilcb.VVpVRy.uYRSwDm(aAnYcst, "ApiKey cannot be null");
        pGzD6265.fdmP9GD.add(aAnYcst);
        xbU7b.aXYSYCVY(pGzD6265);
    }

    public final void bsO5Vo() {
        if (this.fdmP9GD.isEmpty()) {
            return;
        }
        this.vskcqLTQ.aXYSYCVY(this);
    }

    @Override // jcwfs78.HicDZW
    public final void oZ7qYn() {
        super.oZ7qYn();
        bsO5Vo();
    }

    public final androidx.collection.AAnYcst oyaOvpOs() {
        return this.fdmP9GD;
    }

    @Override // jcwfs78.OTtpwH, jcwfs78.HicDZW
    public final void qLLw0g() {
        super.qLLw0g();
        this.vskcqLTQ.eLbhX59K(this);
    }

    @Override // jcwfs78.OTtpwH
    public final void uTIfLNK0(ConnectionResult connectionResult, int i10) {
        this.vskcqLTQ.fk0tr(connectionResult, i10);
    }

    @Override // jcwfs78.OTtpwH
    public final void uYRSwDm() {
        this.vskcqLTQ.z3luKc();
    }

    @Override // jcwfs78.OTtpwH, jcwfs78.HicDZW
    public final void zPJpxWz() {
        super.zPJpxWz();
        bsO5Vo();
    }
}
