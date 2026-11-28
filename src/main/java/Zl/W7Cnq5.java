package Zl;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 extends VVpVRy {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(View itemView, Jg4Z0Io9.AAnYcst aAnYcst) {
        super(itemView, aAnYcst);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static final void m7KrVcu(W7Cnq5 w7Cnq5, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = w7Cnq5.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            View itemView = w7Cnq5.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            aAnYcstC1pvtY.ymaVJO(itemView, w7Cnq5.getAdapterPosition());
        }
    }

    public static final void sVizei(W7Cnq5 w7Cnq5, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = w7Cnq5.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            View itemView = w7Cnq5.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            aAnYcstC1pvtY.ymaVJO(itemView, w7Cnq5.getAdapterPosition());
        }
    }

    @Override // Zl.VVpVRy, Zl.Jg4Z0Io9
    public void bsO5Vo(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List ticketAndPass) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(ticketAndPass, "ticketAndPass");
        List listELbhX59K = CJRMetroUtils.eszJ2B0a.eLbhX59K();
        if (listELbhX59K != null) {
            arrayList = new ArrayList();
            for (Object obj : listELbhX59K) {
                if (Long.valueOf(((CJRActiveMetroTicketModel) ticketAndPass.get(0)).getProductId()).equals(Long.valueOf(((CJRActiveMetroTicketModel) obj).getProductId()))) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || !(!arrayList.isEmpty()) || arrayList.size() < 2) {
            return;
        }
        super.bsO5Vo(cJROrderSummaryProductDetail, arrayList);
        TextView textViewWtGiK9b = wtGiK9b();
        if (textViewWtGiK9b != null) {
            textViewWtGiK9b.setOnClickListener(new View.OnClickListener() { // from class: Zl.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    W7Cnq5.sVizei(this.njNibPNp, view);
                }
            });
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Zl.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.m7KrVcu(this.njNibPNp, view);
            }
        });
    }
}
