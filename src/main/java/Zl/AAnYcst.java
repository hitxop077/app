package Zl;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AAnYcst extends Jg4Z0Io9 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(View itemView, Jg4Z0Io9.AAnYcst aAnYcst) {
        super(itemView, aAnYcst);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static final void fk0tr(AAnYcst aAnYcst, CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List list, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = aAnYcst.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            Intrinsics.checkNotNull(cJROrderSummaryProductDetail);
            aAnYcstC1pvtY.pCNha(cJROrderSummaryProductDetail, list, false);
        }
    }

    @Override // Zl.Jg4Z0Io9
    public void bsO5Vo(final CJROrderSummaryProductDetail cJROrderSummaryProductDetail, final List tickets) {
        String string;
        String value;
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        List list = tickets;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((CJRActiveMetroTicketModel) it2.next()).getType());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            String type = ((CJRActiveMetroTicketModel) obj).getType();
            CJRMetroUtils.RFQ3AA8 rfq3aa8 = CJRMetroUtils.RFQ3AA8.OUTWARD;
            if (arrayList.contains(rfq3aa8.getValue())) {
                value = rfq3aa8.getValue();
            } else {
                CJRMetroUtils.RFQ3AA8 rfq3aa9 = CJRMetroUtils.RFQ3AA8.RETURN;
                if (arrayList.contains(rfq3aa9.getValue())) {
                    value = rfq3aa9.getValue();
                } else {
                    CJRMetroUtils.RFQ3AA8 rfq3aa10 = CJRMetroUtils.RFQ3AA8.PENALTY;
                    value = arrayList.contains(rfq3aa10.getValue()) ? rfq3aa10.getValue() : CJRMetroUtils.RFQ3AA8.NONE.getValue();
                }
            }
            if (StringsKt.equals(type, value, true)) {
                arrayList2.add(obj);
            }
        }
        CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) tickets.get(0);
        if (!arrayList2.isEmpty()) {
            cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) arrayList2.get(0);
        }
        TextView textViewMK94T = mK94T();
        if (textViewMK94T != null) {
            CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textViewMK94T.setText(companion.qLLw0g(context, CJRMetroUtils.RFQ3AA8.OUTWARD.getValue(), cJRActiveMetroTicketModel.getSource(), cJRActiveMetroTicketModel.getDestination(), "", false));
        }
        String valid = cJRActiveMetroTicketModel.getValid();
        try {
            valid = cJRActiveMetroTicketModel.getQrCodes().get(0).getExpiry();
        } catch (Exception unused) {
        }
        TextView textViewNyeBEo = nyeBEo();
        if (textViewNyeBEo != null) {
            textViewNyeBEo.setText(valid);
        }
        TextView textViewEImdmIyv = eImdmIyv();
        if (textViewEImdmIyv != null) {
            textViewEImdmIyv.setVisibility(StringsKt.equals("PENALTY", cJRActiveMetroTicketModel.getType(), true) ? 0 : 8);
        }
        String string2 = arrayList.contains(CJRMetroUtils.RFQ3AA8.RETURN.getValue()) ? this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_ticket_type_rjt) : this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_ticket_type_sjt);
        Intrinsics.checkNotNull(string2);
        List<CJRActiveMetroTicketQRItemModel> qrCodes = cJRActiveMetroTicketModel.getQrCodes();
        int size = qrCodes != null ? qrCodes.size() : 0;
        TextView textViewETQUrp = eTQUrp();
        if (textViewETQUrp != null) {
            if (size > 1) {
                String string3 = this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_count_journey_tickets, size != 0 ? String.valueOf(size) : "", string2);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                string = StringsKt.trim((CharSequence) string3).toString();
            } else {
                String string4 = this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_count_journey_ticket, size != 0 ? String.valueOf(size) : "", string2);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                string = StringsKt.trim((CharSequence) string4).toString();
            }
            textViewETQUrp.setText(string);
        }
        TextView textViewWtGiK9b = wtGiK9b();
        if (textViewWtGiK9b != null) {
            textViewWtGiK9b.setText(tickets.size() > 1 ? this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_view_all_tickets) : this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_view_tickets));
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Zl.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.fk0tr(this.njNibPNp, cJROrderSummaryProductDetail, tickets, view);
            }
        });
    }
}
