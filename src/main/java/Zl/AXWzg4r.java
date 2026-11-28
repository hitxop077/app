package Zl;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AXWzg4r extends Jg4Z0Io9 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(View itemView, Jg4Z0Io9.AAnYcst aAnYcst) {
        super(itemView, aAnYcst);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static final void ceTXybVl(AXWzg4r aXWzg4r, CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List list, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = aXWzg4r.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            Intrinsics.checkNotNull(cJROrderSummaryProductDetail);
            aAnYcstC1pvtY.pCNha(cJROrderSummaryProductDetail, list, true);
        }
    }

    public static final void d3penA(AXWzg4r aXWzg4r, CJROrderSummaryProductDetail cJROrderSummaryProductDetail, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = aXWzg4r.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            Intrinsics.checkNotNull(cJROrderSummaryProductDetail);
            aAnYcstC1pvtY.rIHX3(cJROrderSummaryProductDetail, cJRActiveMetroTicketModel);
        }
    }

    public static final void egsKh(AXWzg4r aXWzg4r, CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List list, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = aXWzg4r.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            Intrinsics.checkNotNull(cJROrderSummaryProductDetail);
            aAnYcstC1pvtY.pCNha(cJROrderSummaryProductDetail, list, true);
        }
    }

    @Override // Zl.Jg4Z0Io9
    public void bsO5Vo(final CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List ticketAndPass) {
        Intrinsics.checkNotNullParameter(ticketAndPass, "ticketAndPass");
        List list = ticketAndPass;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((CJRActiveMetroTicketModel) obj).isPass()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((CJRActiveMetroTicketModel) obj2).isPass()) {
                arrayList2.add(obj2);
            }
        }
        final CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) arrayList2.get(0);
        TextView textViewMK94T = mK94T();
        if (textViewMK94T != null) {
            CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textViewMK94T.setText(companion.qLLw0g(context, cJRActiveMetroTicketModel.getProductType(), cJRActiveMetroTicketModel.getSource(), cJRActiveMetroTicketModel.getDestination(), cJRActiveMetroTicketModel.getBalanceAmount(), false));
        }
        TextView textViewNyeBEo = nyeBEo();
        if (textViewNyeBEo != null) {
            textViewNyeBEo.setText(cJRActiveMetroTicketModel.getExpiryTime());
        }
        TextView textViewETQUrp = eTQUrp();
        if (textViewETQUrp != null) {
            textViewETQUrp.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_count_journey_trip, Integer.valueOf(cJRActiveMetroTicketModel.getBalanceTrip_2())));
        }
        final ArrayList<CJRActiveMetroTicketModel> arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((CJRActiveMetroTicketModel) obj3).getQrCodes() != null) {
                arrayList3.add(obj3);
            }
        }
        boolean zEquals = false;
        for (CJRActiveMetroTicketModel cJRActiveMetroTicketModel2 : arrayList3) {
            cJRActiveMetroTicketModel2.setBalanceTrip_2(cJRActiveMetroTicketModel.getBalanceTrip_2());
            cJRActiveMetroTicketModel2.setProductType(cJRActiveMetroTicketModel.getProductType());
            List<CJRActiveMetroTicketQRItemModel> qrCodes = cJRActiveMetroTicketModel2.getQrCodes();
            if (qrCodes != null) {
                qrCodes.size();
            }
            List<CJRActiveMetroTicketQRItemModel> qrCodes2 = cJRActiveMetroTicketModel2.getQrCodes();
            if (qrCodes2 != null) {
                for (CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel : qrCodes2) {
                    if (!zEquals) {
                        zEquals = "ACTIVE".equals(cJRActiveMetroTicketQRItemModel.getStatus());
                    }
                }
            }
        }
        if (zEquals) {
            TextView textViewWtGiK9b = wtGiK9b();
            if (textViewWtGiK9b != null) {
                textViewWtGiK9b.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_view_tickets));
            }
            TextView textViewWtGiK9b2 = wtGiK9b();
            if (textViewWtGiK9b2 != null) {
                textViewWtGiK9b2.setOnClickListener(new View.OnClickListener() { // from class: Zl.Gyx10a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AXWzg4r.egsKh(this.njNibPNp, cJROrderSummaryProductDetail, arrayList3, view);
                    }
                });
            }
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Zl.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.ceTXybVl(this.njNibPNp, cJROrderSummaryProductDetail, arrayList3, view);
                }
            });
            return;
        }
        this.itemView.setClickable(false);
        this.itemView.setEnabled(false);
        if (cJRActiveMetroTicketModel.getBalanceTrip_2() != 0) {
            CJRMetroUtils.Companion companion2 = CJRMetroUtils.eszJ2B0a;
            String expiryDate = cJRActiveMetroTicketModel.getExpiryDate();
            Intrinsics.checkNotNullExpressionValue(expiryDate, "getExpiryDate(...)");
            if (!companion2.wtGiK9b(expiryDate)) {
                if (cJRActiveMetroTicketModel.getBalanceTrip_2() < 0) {
                    TextView textViewWtGiK9b3 = wtGiK9b();
                    if (textViewWtGiK9b3 != null) {
                        textViewWtGiK9b3.setVisibility(8);
                        return;
                    }
                    return;
                }
                TextView textViewWtGiK9b4 = wtGiK9b();
                if (textViewWtGiK9b4 != null) {
                    textViewWtGiK9b4.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_generate_tickets));
                }
                TextView textViewWtGiK9b5 = wtGiK9b();
                if (textViewWtGiK9b5 != null) {
                    textViewWtGiK9b5.setOnClickListener(new View.OnClickListener() { // from class: Zl.O5Z56VT6
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AXWzg4r.d3penA(this.njNibPNp, cJROrderSummaryProductDetail, cJRActiveMetroTicketModel, view);
                        }
                    });
                    return;
                }
                return;
            }
        }
        TextView textViewWtGiK9b6 = wtGiK9b();
        if (textViewWtGiK9b6 != null) {
            textViewWtGiK9b6.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_pass_expired_text));
        }
        TextView textViewWtGiK9b7 = wtGiK9b();
        if (textViewWtGiK9b7 != null) {
            textViewWtGiK9b7.setTextColor(this.itemView.getContext().getColor(net.one97.paytm.recharge.JQAVH.color_bmtc_ff4b55));
        }
    }
}
