package Zl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class Jg4Z0Io9 extends RecyclerView.GMtmhHQ {
    public static final MY3jR vskcqLTQ = new MY3jR(null);
    public final TextView fdmP9GD;
    public final TextView gmzPK;
    public final AAnYcst njNibPNp;
    public final TextView vo5p9AUA;
    public final TextView xINpNt2d;
    public final TextView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void pCNha(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List list, boolean z10);

        void rIHX3(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, CJRActiveMetroTicketModel cJRActiveMetroTicketModel);

        void xAtQNfA(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, CJRActiveMetroTicketModel cJRActiveMetroTicketModel);

        void ymaVJO(View view, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: Zl.Jg4Z0Io9$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0263MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[CJRMetroUtils.AAnYcst.values().length];
                try {
                    iArr[CJRMetroUtils.AAnYcst.MUMBAI_METRO_QR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CJRMetroUtils.AAnYcst.MUMBAI_METRO_TP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CJRMetroUtils.AAnYcst.MUMBAI_METRO_SVP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CJRMetroUtils.AAnYcst.MUMBAI_METRO_QR_TICKET.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CJRMetroUtils.AAnYcst.MUMBAI_METRO_TP_TICKET.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[CJRMetroUtils.AAnYcst.MUMBAI_METRO_SVP_TICKET.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Jg4Z0Io9 aXYSYCVY(LayoutInflater layoutInflater, ViewGroup parent, AAnYcst aAnYcst, int i10) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (C0263MY3jR.eszJ2B0a[CJRMetroUtils.AAnYcst.Companion.eLbhX59K(i10).ordinal()] == 1) {
                View viewInflate = layoutInflater.inflate(net.one97.paytm.recharge.SFMiYa.active_metro_ticket_item_v8, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                return new LNd998w(viewInflate, aAnYcst);
            }
            View viewInflate2 = layoutInflater.inflate(net.one97.paytm.recharge.SFMiYa.active_metro_ticket_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new Jg4Z0Io9(viewInflate2, aAnYcst);
        }

        public final Jg4Z0Io9 eszJ2B0a(View itemView, AAnYcst aAnYcst, int i10) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            switch (C0263MY3jR.eszJ2B0a[CJRMetroUtils.AAnYcst.Companion.eLbhX59K(i10).ordinal()]) {
                case 1:
                    return new Zl.AAnYcst(itemView, aAnYcst);
                case 2:
                    return new AXWzg4r(itemView, aAnYcst);
                case 3:
                    return new VVpVRy(itemView, aAnYcst);
                case 4:
                    return new Jg4Z0Io9(itemView, aAnYcst);
                case 5:
                    return new VI3TfJlk(itemView, aAnYcst);
                case 6:
                    return new W7Cnq5(itemView, aAnYcst);
                default:
                    return new Jg4Z0Io9(itemView, aAnYcst);
            }
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(View itemView, AAnYcst aAnYcst) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.source_destination);
        this.gmzPK = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.validity);
        this.zYD7SXW6 = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_view_tickets);
        this.xINpNt2d = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_ticket_count);
        this.fdmP9GD = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_new_ticket);
    }

    public static final void sMxPLer(Jg4Z0Io9 jg4Z0Io9, View view) {
        AAnYcst aAnYcst = jg4Z0Io9.njNibPNp;
        if (aAnYcst != null) {
            View itemView = jg4Z0Io9.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            aAnYcst.ymaVJO(itemView, jg4Z0Io9.getAdapterPosition());
        }
    }

    public void bsO5Vo(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, List ticketAndPass) {
        String string;
        Intrinsics.checkNotNullParameter(ticketAndPass, "ticketAndPass");
        CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) ticketAndPass.get(0);
        TextView textView = this.vo5p9AUA;
        if (textView != null) {
            textView.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_mumbai_station, cJRActiveMetroTicketModel.getSource(), cJRActiveMetroTicketModel.getDestination()));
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
        TextView textView2 = this.fdmP9GD;
        if (textView2 != null) {
            textView2.setVisibility(StringsKt.equals("PENALTY", cJRActiveMetroTicketModel.getType(), true) ? 0 : 8);
        }
        String string2 = StringsKt.equals(CJRMetroUtils.RFQ3AA8.RETURN.getValue(), cJRActiveMetroTicketModel.getProductType(), true) ? this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_ticket_type_rjt) : this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_ticket_type_sjt);
        Intrinsics.checkNotNull(string2);
        TextView textViewETQUrp = eTQUrp();
        if (textViewETQUrp != null) {
            Context context = this.itemView.getContext();
            int i10 = net.one97.paytm.recharge.Gyx10a.metro_count_journey_ticket;
            List<CJRActiveMetroTicketQRItemModel> qrCodes = cJRActiveMetroTicketModel.getQrCodes();
            if (qrCodes == null || (string = Integer.valueOf(qrCodes.size()).toString()) == null) {
                string = "";
            }
            String string3 = context.getString(i10, string, string2);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            textViewETQUrp.setText(StringsKt.trim((CharSequence) string3).toString());
        }
        TextView textView3 = this.zYD7SXW6;
        if (textView3 != null) {
            textView3.setText(this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_view_tickets));
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Zl.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Jg4Z0Io9.sMxPLer(this.njNibPNp, view);
            }
        });
    }

    public final AAnYcst c1pvtY() {
        return this.njNibPNp;
    }

    public final TextView eImdmIyv() {
        return this.fdmP9GD;
    }

    public TextView eTQUrp() {
        return this.xINpNt2d;
    }

    public final TextView mK94T() {
        return this.vo5p9AUA;
    }

    public TextView nyeBEo() {
        return this.gmzPK;
    }

    public final TextView wtGiK9b() {
        return this.zYD7SXW6;
    }
}
