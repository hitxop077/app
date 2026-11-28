package jcwfs78;

import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class I1KGSb0S extends CWlPQz9u {
    public final /* synthetic */ BgOcqi gmzPK;
    public final Map vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I1KGSb0S(BgOcqi bgOcqi, Map map) {
        super(bgOcqi, null);
        this.gmzPK = bgOcqi;
        this.vo5p9AUA = map;
    }

    @Override // jcwfs78.CWlPQz9u
    public final void eszJ2B0a() {
        f5zilcb.GMtmhHQ gMtmhHQ = new f5zilcb.GMtmhHQ(this.gmzPK.zDWsfFRp);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.google.android.gms.common.api.MY3jR.XbU7b xbU7b : this.vo5p9AUA.keySet()) {
            if (!xbU7b.jAM6dcNA() || ((Qq2TyU2J) this.vo5p9AUA.get(xbU7b)).eLbhX59K) {
                arrayList2.add(xbU7b);
            } else {
                arrayList.add(xbU7b);
            }
        }
        int i10 = 0;
        int iAXYSYCVY = -1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i10 < size) {
                iAXYSYCVY = gMtmhHQ.aXYSYCVY(this.gmzPK.eLbhX59K, (com.google.android.gms.common.api.MY3jR.XbU7b) arrayList.get(i10));
                i10++;
                if (iAXYSYCVY != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i10 < size2) {
                iAXYSYCVY = gMtmhHQ.aXYSYCVY(this.gmzPK.eLbhX59K, (com.google.android.gms.common.api.MY3jR.XbU7b) arrayList2.get(i10));
                i10++;
                if (iAXYSYCVY == 0) {
                    break;
                }
            }
        }
        if (iAXYSYCVY != 0) {
            ConnectionResult connectionResult = new ConnectionResult(iAXYSYCVY, null);
            BgOcqi bgOcqi = this.gmzPK;
            bgOcqi.eszJ2B0a.yxejkub(new AfGFIA(this, bgOcqi, connectionResult));
            return;
        }
        BgOcqi bgOcqi2 = this.gmzPK;
        if (bgOcqi2.uTIfLNK0 && bgOcqi2.qLLw0g != null) {
            bgOcqi2.qLLw0g.oZ7qYn();
        }
        for (com.google.android.gms.common.api.MY3jR.XbU7b xbU7b2 : this.vo5p9AUA.keySet()) {
            f5zilcb.RFQ3AA8.InterfaceC1364RFQ3AA8 interfaceC1364RFQ3AA8 = (f5zilcb.RFQ3AA8.InterfaceC1364RFQ3AA8) this.vo5p9AUA.get(xbU7b2);
            if (!xbU7b2.jAM6dcNA() || gMtmhHQ.aXYSYCVY(this.gmzPK.eLbhX59K, xbU7b2) == 0) {
                xbU7b2.oyaOvpOs(interfaceC1364RFQ3AA8);
            } else {
                BgOcqi bgOcqi3 = this.gmzPK;
                bgOcqi3.eszJ2B0a.yxejkub(new RNKsLmd(this, bgOcqi3, interfaceC1364RFQ3AA8));
            }
        }
    }
}
