package fe6rs;

import android.os.RemoteException;
import arfdww15.OhhnIqrf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 extends OhhnIqrf {
    public final /* synthetic */ GMtmhHQ gmzPK;
    public final /* synthetic */ a4dh7ol.HicDZW vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(GMtmhHQ gMtmhHQ, a4dh7ol.HicDZW hicDZW, a4dh7ol.HicDZW hicDZW2) {
        super(hicDZW);
        this.gmzPK = gMtmhHQ;
        this.vo5p9AUA = hicDZW2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, arfdww15.O0DWnU] */
    @Override // arfdww15.OhhnIqrf
    public final void eLbhX59K() {
        try {
            ?? IvfTYNl = this.gmzPK.aXYSYCVY.ivfTYNl();
            GMtmhHQ gMtmhHQ = this.gmzPK;
            IvfTYNl.wzitIAJ8(gMtmhHQ.eszJ2B0a, new IMpOqqn(gMtmhHQ, this.vo5p9AUA));
        } catch (RemoteException e10) {
            GMtmhHQ.eLbhX59K.eLbhX59K(e10, "getSessionStates", new Object[0]);
            this.vo5p9AUA.zDWsfFRp(new RuntimeException(e10));
        }
    }
}
