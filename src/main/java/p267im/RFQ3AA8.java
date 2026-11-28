package p267im;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import p360lm.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
    public final RecyclerView dNE3s;
    public final p298jm.RFQ3AA8 fdmP9GD;
    public final CJROSActionResponseV2 gmzPK;
    public final LinearLayout i2VlO;
    public final CJROrderSummaryViewModel njNibPNp;
    public final TextView pz7TsV;
    public final CJROrderedCart vo5p9AUA;
    public final ImageView vskcqLTQ;
    public final p269io.reactivex.rxjava3.subjects.RFQ3AA8 xINpNt2d;
    public final boolean zYD7SXW6;
    public final TextView zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GU39Hcg {
        public final /* synthetic */ CJRRefund vo5p9AUA;

        public AAnYcst(CJRRefund cJRRefund) {
            this.vo5p9AUA = cJRRefund;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
            CJRRefund refund = RFQ3AA8.this.n84TFkA9().getRefund();
            Intrinsics.checkNotNullExpressionValue(refund, "getRefund(...)");
            mY3jR.n84TFkA9(refund);
            ArrayList<CJRTransactionDetails> transactionDetails = this.vo5p9AUA.getTransactionDetails();
            if (transactionDetails != null) {
                return transactionDetails.size();
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(MY3jR holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            CJRTransactionDetails cJRTransactionDetails = this.vo5p9AUA.getTransactionDetails().get(i10);
            Intrinsics.checkNotNullExpressionValue(cJRTransactionDetails, "get(...)");
            holder.n84TFkA9(holder, cJRTransactionDetails, this.vo5p9AUA);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(RFQ3AA8.this.itemView.getContext()).inflate(SFMiYa.content_os_refund_status_list_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new MY3jR(viewInflate, RFQ3AA8.this.bsO5Vo());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GMtmhHQ {
        public final TextView gmzPK;
        public final CJROrderSummaryViewModel njNibPNp;
        public final TextView vo5p9AUA;
        public final TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView, CJROrderSummaryViewModel viewModel) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.njNibPNp = viewModel;
            this.vo5p9AUA = (TextView) itemView.findViewById(VVpVRy.refund_detail_title);
            this.gmzPK = (TextView) itemView.findViewById(VVpVRy.refun_transaction_no);
            this.zYD7SXW6 = (TextView) itemView.findViewById(VVpVRy.refund_timestamp);
        }

        public final void n84TFkA9(MY3jR holder, CJRTransactionDetails transactionDetail, CJRRefund refundDetails) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
            Intrinsics.checkNotNullParameter(refundDetails, "refundDetails");
            TextView textView = holder.vo5p9AUA;
            CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(cJROrderSummaryViewModel.gbFHS2(context, transactionDetail));
            CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strR5PETn = cJROrderSummaryViewModel2.r5PETn(context2, transactionDetail);
            if (!TextUtils.isEmpty(strR5PETn)) {
                TextView textView2 = holder.gmzPK;
                textView2.setText(strR5PETn);
                textView2.setVisibility(0);
            }
            CJROrderSummaryViewModel cJROrderSummaryViewModel3 = this.njNibPNp;
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            String strTLvuDX9 = cJROrderSummaryViewModel3.tLvuDX9(context3, transactionDetail, refundDetails);
            if (TextUtils.isEmpty(strTLvuDX9)) {
                return;
            }
            TextView textView3 = holder.zYD7SXW6;
            textView3.setText(strTLvuDX9);
            textView3.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(View itemView, CJROrderSummaryViewModel viewModel, CJROrderedCart orderedItem, CJROSActionResponseV2 cJROSActionResponseV2, boolean z10, p269io.reactivex.rxjava3.subjects.RFQ3AA8 titleTextObservable, p298jm.RFQ3AA8 actionListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(titleTextObservable, "titleTextObservable");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.njNibPNp = viewModel;
        this.vo5p9AUA = orderedItem;
        this.gmzPK = cJROSActionResponseV2;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = titleTextObservable;
        this.fdmP9GD = actionListener;
        this.vskcqLTQ = (ImageView) itemView.findViewById(VVpVRy.status_logo);
        this.pz7TsV = (TextView) itemView.findViewById(VVpVRy.title);
        this.dNE3s = (RecyclerView) itemView.findViewById(VVpVRy.lyt_refund_items);
        this.i2VlO = (LinearLayout) itemView.findViewById(VVpVRy.lyt_refund_note);
        this.zigsCJW = (TextView) itemView.findViewById(VVpVRy.refund_note);
    }

    public final CJROrderSummaryViewModel bsO5Vo() {
        return this.njNibPNp;
    }

    public final CJROrderedCart n84TFkA9() {
        return this.vo5p9AUA;
    }

    public final void onBind(int i10) {
        this.vskcqLTQ.setImageResource(Bv3FS.ic_os_status_success_type2);
        CJRRefund refund = this.vo5p9AUA.getRefund();
        Intrinsics.checkNotNull(refund);
        TextView textView = this.pz7TsV;
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(cJROrderSummaryViewModel.fk0tr(context, refund.isRefundInitiated()));
        this.dNE3s.setLayoutManager(new LinearLayoutManager(this.itemView.getContext()));
        this.dNE3s.setAdapter(new AAnYcst(refund));
        CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String strPjLCAo = cJROrderSummaryViewModel2.pjLCAo(context2, refund);
        if (!TextUtils.isEmpty(strPjLCAo)) {
            String string = this.itemView.getContext().getString(Gyx10a.v8_os_info_note);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SpannableString spannableString = new SpannableString(string + " " + strPjLCAo);
            spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), JQAVH.recharge_506d85)), 0, string.length(), 33);
            spannableString.setSpan(new StyleSpan(1), 0, string.length(), 33);
            this.zigsCJW.setText(spannableString);
        }
        if (this.zigsCJW.getVisibility() == 8) {
            this.i2VlO.setVisibility(8);
        }
    }
}
