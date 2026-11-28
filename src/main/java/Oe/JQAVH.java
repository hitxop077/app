package Oe;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.NUIvmoc;
import net.one97.paytm.moneytransfer.VI3TfJlk;
import net.one97.paytm.moneytransfer.databinding.XR9Xco;
import net.one97.paytm.pluginupi.common.model.transaction.MandateDetails;
import net.one97.paytm.pluginupi.common.model.transaction.YcaGN;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class JQAVH extends RecyclerView.GU39Hcg {
    public ArrayList njNibPNp;
    public Le.AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final XR9Xco njNibPNp;
        public final /* synthetic */ JQAVH vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final JQAVH jqavh, XR9Xco binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = jqavh;
            this.njNibPNp = binding;
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Oe.HicDZW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JQAVH.MY3jR.bsO5Vo(this.njNibPNp, jqavh, view);
                }
            });
        }

        public static final void bsO5Vo(MY3jR mY3jR, JQAVH jqavh, View view) {
            if (mY3jR.getLayoutPosition() == -1 || mY3jR.getLayoutPosition() >= jqavh.qLLw0g().size()) {
                return;
            }
            Le.AAnYcst aAnYcstZPJpxWz = jqavh.zPJpxWz();
            Object obj = jqavh.qLLw0g().get(mY3jR.getLayoutPosition());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            aAnYcstZPJpxWz.b1ka9((YcaGN) obj);
        }

        public final void c1pvtY(MandateDetails mandateDetails) {
            if (mandateDetails != null) {
                nyeBEo();
                String mandateState = mandateDetails.getMandateState();
                if (StringsKt.equals(Hj.N1vNRFSd.PENDING_CANCELLATION.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.PENDING_DECLINE.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.PENDING_CREATE.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.PENDING_UPDATE.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.ACTIVE.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.SUCCESS_UPDATE_ACTIVE.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.FAILED_UPDATE_ACTIVE.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.FAILED_EXECUTION_ACTIVE.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.FAILED_REVOKE_ACTIVE.getStatus(), mandateState, true)) {
                    z3luKc();
                    return;
                }
                if (StringsKt.equals(Hj.N1vNRFSd.PENDING_EXECUTE.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.DEEMED.getStatus(), mandateState, true)) {
                    egsKh();
                    return;
                }
                if (StringsKt.equals(Hj.N1vNRFSd.EXPIRED.getStatus(), mandateState, true) || StringsKt.equals(Hj.N1vNRFSd.FAILED_EXECUTION_EXPIRED.getStatus(), mandateState, true)) {
                    fk0tr();
                    return;
                }
                if (StringsKt.equals(Hj.N1vNRFSd.CANCELLED.getStatus(), mandateState, true)) {
                    wtGiK9b();
                } else if (StringsKt.equals(Hj.N1vNRFSd.DECLINED.getStatus(), mandateState, true)) {
                    jdF33N();
                } else {
                    sMxPLer();
                }
            }
        }

        public final void ceTXybVl(YcaGN ycaGN) {
            f4bPf(ycaGN.getTxnType(), ycaGN.getStatus(), ycaGN.getNarration() + " " + ycaGN.getNarrationDirection() + " " + ycaGN.getPayer().getmName());
            if (TextUtils.isEmpty(ycaGN.getLogoUrl())) {
                eTQUrp(ycaGN.getTxnType(), ycaGN.getCategory());
                return;
            }
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = this.njNibPNp.zYD7SXW6.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).bJd1xA("TPAP_UPI", "/mt_upi_payment_requests_page"), ycaGN.getLogoUrl(), null, 2, null);
            int i10 = NUIvmoc.upi_merchant_icon;
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oZ7qYn(), this.njNibPNp.zYD7SXW6, null, 2, null);
        }

        public final void d3penA(String state) {
            Intrinsics.checkNotNullParameter(state, "state");
            XR9Xco xR9Xco = this.njNibPNp;
            ImageView recurringStatusIcon = xR9Xco.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(recurringStatusIcon, "recurringStatusIcon");
            ZKBAd.osx7Pl0E(recurringStatusIcon);
            TextView recurringStatus = xR9Xco.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(recurringStatus, "recurringStatus");
            ZKBAd.osx7Pl0E(recurringStatus);
            xR9Xco.xINpNt2d.setText(xR9Xco.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.upi_recurring));
            xR9Xco.xINpNt2d.setTextColor(Color.parseColor("#FFAD00"));
            xR9Xco.fdmP9GD.setImageResource(NUIvmoc.upi_ic_recurring);
            ImageView ivStatusIcon = xR9Xco.gmzPK;
            Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
            ZKBAd.osx7Pl0E(ivStatusIcon);
            TextView tvStatus = xR9Xco.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(tvStatus, "tvStatus");
            ZKBAd.osx7Pl0E(tvStatus);
            if (StringsKt.equals(state, "SUCCESS", true)) {
                TextView tvStatus2 = xR9Xco.zigsCJW;
                Intrinsics.checkNotNullExpressionValue(tvStatus2, "tvStatus");
                ZKBAd.eszJ2B0a(tvStatus2);
                ImageView ivStatusIcon2 = xR9Xco.gmzPK;
                Intrinsics.checkNotNullExpressionValue(ivStatusIcon2, "ivStatusIcon");
                ZKBAd.eszJ2B0a(ivStatusIcon2);
                xR9Xco.dNE3s.setTypeface(Typeface.SANS_SERIF, 0);
                return;
            }
            if (StringsKt.equals(state, "PENDING", true)) {
                xR9Xco.gmzPK.setImageResource(NUIvmoc.ic_upi_status_pending);
                xR9Xco.zigsCJW.setText(xR9Xco.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.pending));
                TextView textView = xR9Xco.zigsCJW;
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), VI3TfJlk.color_ffa400));
                xR9Xco.dNE3s.setTypeface(Typeface.SANS_SERIF, 0);
                return;
            }
            if (StringsKt.equals(state, "FAILURE", true)) {
                xR9Xco.zigsCJW.setText(xR9Xco.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.failed));
                TextView textView2 = xR9Xco.zigsCJW;
                textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView2.getContext(), VI3TfJlk.color_ff4b55));
                xR9Xco.gmzPK.setImageResource(NUIvmoc.ic_status_failed);
                xR9Xco.dNE3s.setTypeface(Typeface.create("sans-serif-light", 0), 0);
            }
        }

        public final void eImdmIyv(String str) {
            d3penA(str);
        }

        public final void eTQUrp(String str, String str2) {
            if (StringsKt.equals("P2P", str2, true) && StringsKt.equals(SFMiYa.DEBIT_UPI, str, true)) {
                XR9Xco xR9Xco = this.njNibPNp;
                xR9Xco.zYD7SXW6.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(xR9Xco.getRoot().getContext(), NUIvmoc.ic_money_sent));
                return;
            }
            if (StringsKt.equals("P2P", str2, true) && StringsKt.equals("CREDIT", str, true)) {
                XR9Xco xR9Xco2 = this.njNibPNp;
                xR9Xco2.zYD7SXW6.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(xR9Xco2.getRoot().getContext(), NUIvmoc.ic_money_recived));
            } else if (StringsKt.equals("CASHBACK", str2, true)) {
                XR9Xco xR9Xco3 = this.njNibPNp;
                xR9Xco3.zYD7SXW6.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(xR9Xco3.getRoot().getContext(), NUIvmoc.ic_cash_back));
            } else if (StringsKt.equals("REFUND", str2, true)) {
                XR9Xco xR9Xco4 = this.njNibPNp;
                xR9Xco4.zYD7SXW6.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(xR9Xco4.getRoot().getContext(), NUIvmoc.ic_refund));
            }
        }

        public final void egsKh() {
            XR9Xco xR9Xco = this.njNibPNp;
            TextView textView = xR9Xco.zigsCJW;
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), VI3TfJlk.color_ffa400));
            xR9Xco.zigsCJW.setText(xR9Xco.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.upi_money_transfer_pending_status));
            Gyx10a gyx10a = Gyx10a.eszJ2B0a;
            Context context = xR9Xco.zigsCJW.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iRjljd6i = gyx10a.rjljd6i(8.0f, context);
            Context context2 = xR9Xco.zigsCJW.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iRjljd6i2 = gyx10a.rjljd6i(4.0f, context2);
            xR9Xco.zigsCJW.setPadding(iRjljd6i, iRjljd6i2, iRjljd6i, iRjljd6i2);
            xR9Xco.gmzPK.setImageResource(NUIvmoc.ic_upi_status_pending);
            ImageView ivStatusIcon = xR9Xco.gmzPK;
            Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
            ZKBAd.osx7Pl0E(ivStatusIcon);
            TextView tvStatus = xR9Xco.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(tvStatus, "tvStatus");
            ZKBAd.osx7Pl0E(tvStatus);
        }

        public final void f4bPf(String str, String str2, String str3) {
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                this.njNibPNp.bBHqyf.setText(str3);
                return;
            }
            TextView textView = this.njNibPNp.i2VlO;
            Context context = this.itemView.getContext();
            int i10 = VI3TfJlk.color_222222;
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
            this.njNibPNp.dNE3s.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), i10));
            if (StringsKt.equals("CREDIT", str, true)) {
                if (!StringsKt.equals("SUCCESS", str2, true)) {
                    this.njNibPNp.bBHqyf.setText(str3);
                    return;
                }
                this.njNibPNp.bBHqyf.setText(str3);
                TextView textView2 = this.njNibPNp.i2VlO;
                Context context2 = this.itemView.getContext();
                int i11 = VI3TfJlk.color_21c17a;
                textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, i11));
                this.njNibPNp.dNE3s.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), i11));
                return;
            }
            if (StringsKt.equals("SUCCESS", str2, true)) {
                this.njNibPNp.bBHqyf.setText(str3);
                return;
            }
            if (!StringsKt.equals("REJECT", str2, true)) {
                this.njNibPNp.bBHqyf.setText(str3);
                return;
            }
            this.njNibPNp.bBHqyf.setText(str3);
            TextView textView3 = this.njNibPNp.i2VlO;
            Context context3 = this.itemView.getContext();
            int i12 = VI3TfJlk.color_fd5c5c;
            textView3.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context3, i12));
            this.njNibPNp.dNE3s.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), i12));
        }

        public final void fk0tr() {
            XR9Xco xR9Xco = this.njNibPNp;
            TextView textView = xR9Xco.zigsCJW;
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), VI3TfJlk.color_ff4b55));
            xR9Xco.zigsCJW.setText(xR9Xco.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.expired));
            xR9Xco.gmzPK.setVisibility(0);
            xR9Xco.gmzPK.setImageResource(NUIvmoc.ic_status_failed);
            xR9Xco.zigsCJW.setPadding(0, 0, 0, 0);
            xR9Xco.zigsCJW.setBackground(null);
            xR9Xco.zigsCJW.setVisibility(0);
        }

        public final void jdF33N() {
            XR9Xco xR9Xco = this.njNibPNp;
            int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(xR9Xco.zigsCJW.getContext(), VI3TfJlk.color_b8c2cb);
            xR9Xco.zigsCJW.setTextColor(iELbhX59K);
            xR9Xco.dNE3s.setTextColor(iELbhX59K);
            xR9Xco.i2VlO.setTextColor(iELbhX59K);
            xR9Xco.zigsCJW.setText(xR9Xco.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.declined));
            xR9Xco.zigsCJW.setPadding(0, 0, 0, 0);
            xR9Xco.zigsCJW.setBackground(null);
            ImageView ivStatusIcon = xR9Xco.gmzPK;
            Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
            ZKBAd.eszJ2B0a(ivStatusIcon);
            TextView tvStatus = xR9Xco.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(tvStatus, "tvStatus");
            ZKBAd.osx7Pl0E(tvStatus);
        }

        public final void mK94T(YcaGN transaction, int i10) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            this.njNibPNp.dNE3s.setText(this.itemView.getContext().getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.rupee_string, transaction.getAmount()));
            sMxPLer();
            if (StringsKt.equals("CREDIT", transaction.getTxnType(), true)) {
                this.njNibPNp.i2VlO.setText(ku.XbU7b.ANY_NON_NULL_MARKER);
                ceTXybVl(transaction);
            } else {
                this.njNibPNp.i2VlO.setText("");
                ceTXybVl(transaction);
            }
            if (StringsKt.equals("MANDATE", transaction.getBusinessType(), true)) {
                MandateDetails mandateDetails = transaction.getMandateDetails();
                if (mandateDetails == null || !StringsKt.equals("ONETIME", mandateDetails.getType(), true)) {
                    String status = transaction.getStatus();
                    Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
                    eImdmIyv(status);
                } else {
                    c1pvtY(mandateDetails);
                }
            } else {
                sMxPLer();
            }
            this.njNibPNp.ca3iT.setText(ZTkvew3.zPJpxWz(transaction.getDate()));
        }

        public final void nyeBEo() {
            XR9Xco xR9Xco = this.njNibPNp;
            xR9Xco.fdmP9GD.setVisibility(0);
            xR9Xco.xINpNt2d.setVisibility(0);
            xR9Xco.xINpNt2d.setText(xR9Xco.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.upi_recurring));
            xR9Xco.xINpNt2d.setTextColor(Color.parseColor("#FFAD00"));
            xR9Xco.fdmP9GD.setImageResource(NUIvmoc.upi_ic_recurring);
        }

        public final void sMxPLer() {
            XR9Xco xR9Xco = this.njNibPNp;
            xR9Xco.zigsCJW.setVisibility(8);
            xR9Xco.gmzPK.setVisibility(8);
            xR9Xco.fdmP9GD.setVisibility(8);
            xR9Xco.xINpNt2d.setVisibility(8);
        }

        public final void wtGiK9b() {
            XR9Xco xR9Xco = this.njNibPNp;
            int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(xR9Xco.zigsCJW.getContext(), VI3TfJlk.color_b8c2cb);
            xR9Xco.zigsCJW.setTextColor(iELbhX59K);
            xR9Xco.dNE3s.setTextColor(iELbhX59K);
            xR9Xco.i2VlO.setTextColor(iELbhX59K);
            xR9Xco.zigsCJW.setText(xR9Xco.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.cancelled));
            xR9Xco.zigsCJW.setPadding(0, 0, 0, 0);
            xR9Xco.zigsCJW.setBackground(null);
            ImageView ivStatusIcon = xR9Xco.gmzPK;
            Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
            ZKBAd.eszJ2B0a(ivStatusIcon);
            TextView tvStatus = xR9Xco.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(tvStatus, "tvStatus");
            ZKBAd.osx7Pl0E(tvStatus);
        }

        public final void z3luKc() {
            XR9Xco xR9Xco = this.njNibPNp;
            int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(xR9Xco.zigsCJW.getContext(), VI3TfJlk.color_b8c2cb);
            xR9Xco.zigsCJW.setTextColor(iELbhX59K);
            xR9Xco.dNE3s.setTextColor(iELbhX59K);
            xR9Xco.i2VlO.setTextColor(iELbhX59K);
            xR9Xco.zigsCJW.setText(xR9Xco.getRoot().getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.upi_money_on_hold));
            xR9Xco.gmzPK.setImageResource(NUIvmoc.ic_money_on_hold);
            ImageView ivStatusIcon = xR9Xco.gmzPK;
            Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
            ZKBAd.osx7Pl0E(ivStatusIcon);
            TextView tvStatus = xR9Xco.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(tvStatus, "tvStatus");
            ZKBAd.osx7Pl0E(tvStatus);
        }
    }

    public JQAVH(ArrayList transactionList, Le.AAnYcst paymentRequestCommonListeners) {
        Intrinsics.checkNotNullParameter(transactionList, "transactionList");
        Intrinsics.checkNotNullParameter(paymentRequestCommonListeners, "paymentRequestCommonListeners");
        this.njNibPNp = transactionList;
        this.vo5p9AUA = paymentRequestCommonListeners;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof MY3jR) {
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((MY3jR) holder).mK94T((YcaGN) obj, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        XR9Xco xR9XcoELbhX59K = XR9Xco.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(xR9XcoELbhX59K, "inflate(...)");
        return new MY3jR(this, xR9XcoELbhX59K);
    }

    public final void q1ORKN(ArrayList pendingRequests) {
        Intrinsics.checkNotNullParameter(pendingRequests, "pendingRequests");
        int size = this.njNibPNp.size();
        this.njNibPNp.clear();
        if (size != 0) {
            notifyItemRangeRemoved(0, size);
        }
        this.njNibPNp.addAll(pendingRequests);
        notifyItemRangeInserted(0, pendingRequests.size());
    }

    public final ArrayList qLLw0g() {
        return this.njNibPNp;
    }

    public final void rjljd6i(ArrayList pendingRequests) {
        Intrinsics.checkNotNullParameter(pendingRequests, "pendingRequests");
        int size = this.njNibPNp.size();
        this.njNibPNp.addAll(pendingRequests);
        notifyItemRangeInserted(size, this.njNibPNp.size());
    }

    public final Le.AAnYcst zPJpxWz() {
        return this.vo5p9AUA;
    }
}
