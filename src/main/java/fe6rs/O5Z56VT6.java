package fe6rs;

import android.os.RemoteException;
import arfdww15.OhhnIqrf;
import arfdww15.ROakya;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 extends OhhnIqrf {
    public final /* synthetic */ GMtmhHQ fdmP9GD;
    public final /* synthetic */ Collection gmzPK;
    public final /* synthetic */ Collection vo5p9AUA;
    public final /* synthetic */ a4dh7ol.HicDZW xINpNt2d;
    public final /* synthetic */ ROakya zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O5Z56VT6(GMtmhHQ gMtmhHQ, a4dh7ol.HicDZW hicDZW, Collection collection, Collection collection2, ROakya rOakya, a4dh7ol.HicDZW hicDZW2) {
        super(hicDZW);
        this.fdmP9GD = gMtmhHQ;
        this.vo5p9AUA = collection;
        this.gmzPK = collection2;
        this.zYD7SXW6 = rOakya;
        this.xINpNt2d = hicDZW2;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [android.os.IInterface, arfdww15.O0DWnU] */
    @Override // arfdww15.OhhnIqrf
    public final void eLbhX59K() {
        ArrayList arrayListQLLw0g = GMtmhHQ.qLLw0g(this.vo5p9AUA);
        arrayListQLLw0g.addAll(GMtmhHQ.zPJpxWz(this.gmzPK));
        try {
            this.zYD7SXW6.aXYSYCVY(2);
            this.fdmP9GD.aXYSYCVY.ivfTYNl().jNLC3lHE(this.fdmP9GD.eszJ2B0a, arrayListQLLw0g, GMtmhHQ.aXYSYCVY(this.zYD7SXW6), new AliKj1I(this.fdmP9GD, this.xINpNt2d));
        } catch (RemoteException e10) {
            GMtmhHQ.eLbhX59K.eLbhX59K(e10, "startInstall(%s,%s)", this.vo5p9AUA, this.gmzPK);
            this.xINpNt2d.zDWsfFRp(new RuntimeException(e10));
        }
    }
}
