package fe6rs;

import android.os.RemoteException;
import arfdww15.OhhnIqrf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco extends OhhnIqrf {
    public final /* synthetic */ a4dh7ol.HicDZW gmzPK;
    public final /* synthetic */ int vo5p9AUA;
    public final /* synthetic */ GMtmhHQ zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR9Xco(GMtmhHQ gMtmhHQ, a4dh7ol.HicDZW hicDZW, int i10, a4dh7ol.HicDZW hicDZW2) {
        super(hicDZW);
        this.zYD7SXW6 = gMtmhHQ;
        this.vo5p9AUA = i10;
        this.gmzPK = hicDZW2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, arfdww15.O0DWnU] */
    @Override // arfdww15.OhhnIqrf
    public final void eLbhX59K() {
        try {
            this.zYD7SXW6.aXYSYCVY.ivfTYNl().xAepMXB(this.zYD7SXW6.eszJ2B0a, this.vo5p9AUA, GMtmhHQ.q1ORKN(), new H8UuVVi(this.zYD7SXW6, this.gmzPK));
        } catch (RemoteException e10) {
            GMtmhHQ.eLbhX59K.eLbhX59K(e10, "cancelInstall(%d)", Integer.valueOf(this.vo5p9AUA));
            this.gmzPK.zDWsfFRp(new RuntimeException(e10));
        }
    }
}
