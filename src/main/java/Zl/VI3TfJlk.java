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
public final class VI3TfJlk extends AXWzg4r {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(View itemView, Jg4Z0Io9.AAnYcst aAnYcst) {
        super(itemView, aAnYcst);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static final void sgXstV(VI3TfJlk vI3TfJlk, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = vI3TfJlk.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            View itemView = vI3TfJlk.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            aAnYcstC1pvtY.ymaVJO(itemView, vI3TfJlk.getAdapterPosition());
        }
    }

    public static final void ydGaB1bU(VI3TfJlk vI3TfJlk, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = vI3TfJlk.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            View itemView = vI3TfJlk.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            aAnYcstC1pvtY.ymaVJO(itemView, vI3TfJlk.getAdapterPosition());
        }
    }

    @Override // Zl.AXWzg4r, Zl.Jg4Z0Io9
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
            textViewWtGiK9b.setOnClickListener(new View.OnClickListener() { // from class: Zl.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VI3TfJlk.sgXstV(this.njNibPNp, view);
                }
            });
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Zl.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VI3TfJlk.ydGaB1bU(this.njNibPNp, view);
            }
        });
    }
}
