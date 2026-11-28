package jcwfs78;

import com.google.android.gms.common.ConnectionResult;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ROakya implements f5zilcb.RFQ3AA8.InterfaceC1364RFQ3AA8, FtzTzIH2 {
    public final AAnYcst aXYSYCVY;
    public final com.google.android.gms.common.api.MY3jR.XbU7b eszJ2B0a;
    public final /* synthetic */ XbU7b osx7Pl0E;
    public com.google.android.gms.common.internal.AAnYcst eLbhX59K = null;
    public Set zDWsfFRp = null;
    public boolean ivfTYNl = false;

    public ROakya(XbU7b xbU7b, com.google.android.gms.common.api.MY3jR.XbU7b xbU7b2, AAnYcst aAnYcst) {
        this.osx7Pl0E = xbU7b;
        this.eszJ2B0a = xbU7b2;
        this.aXYSYCVY = aAnYcst;
    }

    @Override // jcwfs78.FtzTzIH2
    public final void aXYSYCVY(com.google.android.gms.common.internal.AAnYcst aAnYcst, Set set) {
        if (aAnYcst == null || set == null) {
            new Exception();
            zDWsfFRp(new ConnectionResult(4));
        } else {
            this.eLbhX59K = aAnYcst;
            this.zDWsfFRp = set;
            rjljd6i();
        }
    }

    @Override // jcwfs78.FtzTzIH2
    public final void eLbhX59K(int i10) {
        KpPYc30 kpPYc30 = (KpPYc30) this.osx7Pl0E.i2VlO.get(this.aXYSYCVY);
        if (kpPYc30 != null) {
            if (kpPYc30.dNE3s) {
                kpPYc30.fk0tr(new ConnectionResult(17));
            } else {
                kpPYc30.onConnectionSuspended(i10);
            }
        }
    }

    @Override // f5zilcb.RFQ3AA8.InterfaceC1364RFQ3AA8
    public final void eszJ2B0a(ConnectionResult connectionResult) {
        this.osx7Pl0E.xnFvJEz.post(new VaiTyLF(this, connectionResult));
    }

    public final void rjljd6i() {
        com.google.android.gms.common.internal.AAnYcst aAnYcst;
        if (!this.ivfTYNl || (aAnYcst = this.eLbhX59K) == null) {
            return;
        }
        this.eszJ2B0a.zPJpxWz(aAnYcst, this.zDWsfFRp);
    }

    @Override // jcwfs78.FtzTzIH2
    public final void zDWsfFRp(ConnectionResult connectionResult) {
        KpPYc30 kpPYc30 = (KpPYc30) this.osx7Pl0E.i2VlO.get(this.aXYSYCVY);
        if (kpPYc30 != null) {
            kpPYc30.fk0tr(connectionResult);
        }
    }
}
