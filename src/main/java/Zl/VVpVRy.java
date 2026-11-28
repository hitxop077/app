package Zl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class VVpVRy extends Jg4Z0Io9 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(View itemView, Jg4Z0Io9.AAnYcst aAnYcst) {
        super(itemView, aAnYcst);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static final void d3penA(VVpVRy vVpVRy, CJROrderSummaryProductDetail cJROrderSummaryProductDetail, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, final View view) {
        view.setEnabled(false);
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = vVpVRy.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            aAnYcstC1pvtY.xAtQNfA(cJROrderSummaryProductDetail, cJRActiveMetroTicketModel);
        }
        view.postDelayed(new Runnable() { // from class: Zl.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                VVpVRy.f4bPf(view);
            }
        }, 500L);
    }

    public static final void f4bPf(View view) {
        view.setEnabled(true);
    }

    public static final void myMyVU(VVpVRy vVpVRy, CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List list, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = vVpVRy.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            Intrinsics.checkNotNull(cJROrderSummaryProductDetail);
            aAnYcstC1pvtY.pCNha(cJROrderSummaryProductDetail, list, true);
        }
    }

    public static final void sgXstV(VVpVRy vVpVRy, CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List list, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = vVpVRy.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            Intrinsics.checkNotNull(cJROrderSummaryProductDetail);
            aAnYcstC1pvtY.pCNha(cJROrderSummaryProductDetail, list, true);
        }
    }

    public static final void ydGaB1bU(VVpVRy vVpVRy, CJROrderSummaryProductDetail cJROrderSummaryProductDetail, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, View view) {
        Jg4Z0Io9.AAnYcst aAnYcstC1pvtY = vVpVRy.c1pvtY();
        if (aAnYcstC1pvtY != null) {
            Intrinsics.checkNotNull(cJROrderSummaryProductDetail);
            aAnYcstC1pvtY.rIHX3(cJROrderSummaryProductDetail, cJRActiveMetroTicketModel);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x013f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0145  */
    /* JADX WARN: Code duplicated, block: B:62:0x014e  */
    @Override // Zl.Jg4Z0Io9
    public void bsO5Vo(final CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List ticketAndPass) {
        TextView textViewETQUrp;
        TextView textViewETQUrp2;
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
        final CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) arrayList.get(0);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((CJRActiveMetroTicketModel) obj2).getQrCodes() != null) {
                arrayList2.add(obj2);
            }
        }
        final ArrayList<CJRActiveMetroTicketModel> arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((CJRActiveMetroTicketModel) obj3).getQrCodes() != null) {
                arrayList3.add(obj3);
            }
        }
        boolean zEquals = false;
        for (CJRActiveMetroTicketModel cJRActiveMetroTicketModel2 : arrayList3) {
            cJRActiveMetroTicketModel2.setBalanceAmount(cJRActiveMetroTicketModel.getBalanceAmount());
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
        TextView textViewMK94T = mK94T();
        if (textViewMK94T != null) {
            CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textViewMK94T.setText(companion.qLLw0g(context, cJRActiveMetroTicketModel.getProductType(), "", "", cJRActiveMetroTicketModel.getBalanceAmount(), false));
        }
        TextView textViewNyeBEo = nyeBEo();
        if (textViewNyeBEo != null) {
            textViewNyeBEo.setText(cJRActiveMetroTicketModel.getExpiryTime());
        }
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        String strPGHyP = TextUtils.isEmpty(gTMLoader.pGHyP()) ? p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL : gTMLoader.pGHyP();
        if (cJROrderSummaryProductDetail != null) {
            TextView textViewETQUrp3 = eTQUrp();
            if (textViewETQUrp3 != null) {
                textViewETQUrp3.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_recharge));
            }
            if (arrayList2.isEmpty() || !zEquals) {
                String balanceAmount = cJRActiveMetroTicketModel.getBalanceAmount();
                Intrinsics.checkNotNullExpressionValue(balanceAmount, "getBalanceAmount(...)");
                int i10 = Integer.parseInt(balanceAmount);
                Intrinsics.checkNotNull(strPGHyP);
                if (i10 > Integer.parseInt(strPGHyP)) {
                    textViewETQUrp = eTQUrp();
                    if (textViewETQUrp != null) {
                        textViewETQUrp.setEnabled(false);
                    }
                    textViewETQUrp2 = eTQUrp();
                    if (textViewETQUrp2 != null) {
                        textViewETQUrp2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), net.one97.paytm.recharge.JQAVH.gray_color));
                    }
                } else {
                    TextView textViewETQUrp4 = eTQUrp();
                    if (textViewETQUrp4 != null) {
                        textViewETQUrp4.setEnabled(true);
                    }
                    TextView textViewETQUrp5 = eTQUrp();
                    if (textViewETQUrp5 != null) {
                        textViewETQUrp5.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), net.one97.paytm.recharge.JQAVH.color_00b9f5));
                    }
                }
            } else {
                textViewETQUrp = eTQUrp();
                if (textViewETQUrp != null) {
                    textViewETQUrp.setEnabled(false);
                }
                textViewETQUrp2 = eTQUrp();
                if (textViewETQUrp2 != null) {
                    textViewETQUrp2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), net.one97.paytm.recharge.JQAVH.gray_color));
                }
            }
            TextView textViewETQUrp6 = eTQUrp();
            if (textViewETQUrp6 != null) {
                textViewETQUrp6.setOnClickListener(new View.OnClickListener() { // from class: Zl.GU39Hcg
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VVpVRy.d3penA(this.njNibPNp, cJROrderSummaryProductDetail, cJRActiveMetroTicketModel, view);
                    }
                });
            }
        } else {
            TextView textViewETQUrp7 = eTQUrp();
            if (textViewETQUrp7 != null) {
                textViewETQUrp7.setText("");
            }
        }
        if (zEquals) {
            TextView textViewWtGiK9b = wtGiK9b();
            if (textViewWtGiK9b != null) {
                textViewWtGiK9b.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_view_tickets));
            }
            TextView textViewWtGiK9b2 = wtGiK9b();
            if (textViewWtGiK9b2 != null) {
                textViewWtGiK9b2.setOnClickListener(new View.OnClickListener() { // from class: Zl.HicDZW
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VVpVRy.myMyVU(this.njNibPNp, cJROrderSummaryProductDetail, arrayList3, view);
                    }
                });
            }
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Zl.JQAVH
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VVpVRy.sgXstV(this.njNibPNp, cJROrderSummaryProductDetail, arrayList3, view);
                }
            });
            return;
        }
        this.itemView.setClickable(false);
        this.itemView.setEnabled(false);
        CJRMetroUtils.Companion companion2 = CJRMetroUtils.eszJ2B0a;
        String expiryDate = cJRActiveMetroTicketModel.getExpiryDate();
        Intrinsics.checkNotNullExpressionValue(expiryDate, "getExpiryDate(...)");
        if (companion2.wtGiK9b(expiryDate)) {
            TextView textViewWtGiK9b3 = wtGiK9b();
            if (textViewWtGiK9b3 != null) {
                textViewWtGiK9b3.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_pass_expired_text));
            }
            TextView textViewWtGiK9b4 = wtGiK9b();
            if (textViewWtGiK9b4 != null) {
                textViewWtGiK9b4.setTextColor(this.itemView.getContext().getColor(net.one97.paytm.recharge.JQAVH.color_bmtc_ff4b55));
                return;
            }
            return;
        }
        String balanceAmount2 = cJRActiveMetroTicketModel.getBalanceAmount();
        Intrinsics.checkNotNullExpressionValue(balanceAmount2, "getBalanceAmount(...)");
        double d10 = Double.parseDouble(balanceAmount2);
        Double dValueOf = strPGHyP != null ? Double.valueOf(Double.parseDouble(strPGHyP)) : null;
        Intrinsics.checkNotNull(dValueOf);
        if (d10 < dValueOf.doubleValue()) {
            TextView textViewWtGiK9b5 = wtGiK9b();
            if (textViewWtGiK9b5 != null) {
                textViewWtGiK9b5.setVisibility(8);
                return;
            }
            return;
        }
        TextView textViewWtGiK9b6 = wtGiK9b();
        if (textViewWtGiK9b6 != null) {
            textViewWtGiK9b6.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_generate_tickets));
        }
        TextView textViewWtGiK9b7 = wtGiK9b();
        if (textViewWtGiK9b7 != null) {
            textViewWtGiK9b7.setOnClickListener(new View.OnClickListener() { // from class: Zl.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VVpVRy.ydGaB1bU(this.njNibPNp, cJROrderSummaryProductDetail, cJRActiveMetroTicketModel, view);
                }
            });
        }
    }
}
