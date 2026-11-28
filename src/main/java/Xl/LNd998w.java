package Xl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class LNd998w extends RFQ3AA8 {
    public Map kEFka3 = new HashMap();
    public int lw3QOa;
    public List qLTwSRg;
    public int ytgMq;

    public LNd998w(Context context, List list, String str, boolean z10, String str2, boolean z11, View.OnClickListener onClickListener) {
        this.gmzPK = context;
        this.zYD7SXW6 = str;
        this.fdmP9GD = onClickListener;
        this.zigsCJW = z11;
        this.qLTwSRg = list;
        this.bBHqyf = z10;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            for (CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel : ((CJRActiveMetroTicketModel) it2.next()).getQrCodes()) {
                Map map = this.kEFka3;
                int i10 = this.lw3QOa;
                this.lw3QOa = i10 + 1;
                map.put(Integer.valueOf(i10), Integer.valueOf(this.ytgMq));
            }
            this.ytgMq++;
        }
        this.xINpNt2d = Ac.MY3jR.eszJ2B0a(180, context);
        this.xnFvJEz = str2;
    }

    @Override // Xl.RFQ3AA8, androidx.viewpager.widget.MY3jR
    public int getCount() {
        return this.lw3QOa;
    }

    @Override // Xl.RFQ3AA8, androidx.viewpager.widget.MY3jR
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        wodoxfe.N1vNRFSd n1vNRFSdMTWLV = mTWLV(i10);
        return q1ORKN(viewGroup, i10, (CJRActiveMetroTicketModel) n1vNRFSdMTWLV.eszJ2B0a, (CJRActiveMetroTicketQRItemModel) n1vNRFSdMTWLV.aXYSYCVY);
    }

    public final wodoxfe.N1vNRFSd mTWLV(int i10) {
        int iIntValue = ((Integer) this.kEFka3.get(Integer.valueOf(i10))).intValue();
        CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) this.qLTwSRg.get(iIntValue);
        int size = 0;
        for (int i11 = 0; i11 < iIntValue; i11++) {
            size += ((CJRActiveMetroTicketModel) this.qLTwSRg.get(i11)).getQrCodes().size();
        }
        return new wodoxfe.N1vNRFSd(cJRActiveMetroTicketModel, cJRActiveMetroTicketModel.getQrCodes().get(i10 - size));
    }

    @Override // Xl.RFQ3AA8
    public void qLLw0g(Context context, View view, int i10, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, net.one97.paytm.recharge.metro.utils.AAnYcst.InterfaceC1958AAnYcst interfaceC1958AAnYcst) {
        new net.one97.paytm.recharge.metro.utils.AAnYcst(context, interfaceC1958AAnYcst).zDWsfFRp(view).eLbhX59K(i10).aXYSYCVY(cJRActiveMetroTicketModel);
    }

    public void rJCQt16(List list) {
        this.qLTwSRg = list;
        this.lw3QOa = 0;
        this.ytgMq = 0;
        this.kEFka3 = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            for (CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel : ((CJRActiveMetroTicketModel) it2.next()).getQrCodes()) {
                Map map = this.kEFka3;
                int i10 = this.lw3QOa;
                this.lw3QOa = i10 + 1;
                map.put(Integer.valueOf(i10), Integer.valueOf(this.ytgMq));
            }
            this.ytgMq++;
        }
        notifyDataSetChanged();
    }
}
