package Zl;

import android.view.View;
import android.widget.ImageView;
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
public class LNd998w extends Jg4Z0Io9 {
    public final TextView bBHqyf;
    public final TextView ca3iT;
    public final TextView dNE3s;
    public final TextView i2VlO;
    public final ImageView pz7TsV;
    public final View xnFvJEz;
    public final TextView zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(View itemView, Jg4Z0Io9.AAnYcst aAnYcst) {
        super(itemView, aAnYcst);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.pz7TsV = (ImageView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.journey_icons);
        this.dNE3s = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.source_stop);
        this.i2VlO = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.end_stop);
        this.zigsCJW = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.valid_until_tv);
        this.ca3iT = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.qr_tickets_count);
        this.bBHqyf = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.qr_tickets_label);
        this.xnFvJEz = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.view_ticket_qr_bg_view);
    }

    public static final void fk0tr(LNd998w lNd998w, CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List list, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = lNd998w.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            Intrinsics.checkNotNull(cJROrderSummaryProductDetail);
            aAnYcstC1pvtY.pCNha(cJROrderSummaryProductDetail, list, false);
        }
    }

    @Override // Zl.Jg4Z0Io9
    public void bsO5Vo(final CJROrderSummaryProductDetail cJROrderSummaryProductDetail, final List ticketAndPass) {
        String value;
        Intrinsics.checkNotNullParameter(ticketAndPass, "ticketAndPass");
        List list = ticketAndPass;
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
        CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) ticketAndPass.get(0);
        if (!arrayList2.isEmpty()) {
            cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) arrayList2.get(0);
        }
        TextView textView = this.dNE3s;
        if (textView != null) {
            textView.setText(cJRActiveMetroTicketModel.getSource());
        }
        TextView textView2 = this.i2VlO;
        if (textView2 != null) {
            textView2.setText(cJRActiveMetroTicketModel.getDestination());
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
        if (arrayList.contains(CJRMetroUtils.RFQ3AA8.RETURN.getValue())) {
            ImageView imageView = this.pz7TsV;
            if (imageView != null) {
                imageView.setImageResource(net.one97.paytm.recharge.Bv3FS.metro_qr_return_journey_icons);
            }
        } else {
            ImageView imageView2 = this.pz7TsV;
            if (imageView2 != null) {
                imageView2.setImageResource(net.one97.paytm.recharge.Bv3FS.metro_qr_single_journey_icons);
            }
        }
        List<CJRActiveMetroTicketQRItemModel> qrCodes = cJRActiveMetroTicketModel.getQrCodes();
        int size = qrCodes != null ? qrCodes.size() : 0;
        TextView textView3 = this.ca3iT;
        if (textView3 != null) {
            textView3.setText(String.valueOf(size));
        }
        TextView textView4 = this.bBHqyf;
        if (textView4 != null) {
            textView4.setText(size > 1 ? this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_qr_ticket_count_label_tickets) : this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_qr_ticket_count_label_ticket));
        }
        View view = this.xnFvJEz;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: Zl.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LNd998w.fk0tr(this.njNibPNp, cJROrderSummaryProductDetail, ticketAndPass, view2);
                }
            });
        }
    }

    @Override // Zl.Jg4Z0Io9
    public TextView nyeBEo() {
        return this.zigsCJW;
    }
}
