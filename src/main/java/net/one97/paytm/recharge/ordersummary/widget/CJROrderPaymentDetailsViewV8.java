package net.one97.paytm.recharge.ordersummary.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.common.view.ChargesInfoDetailBottomSheet;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.widget.CJRAmountView;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeOrderPaymentDetailsView;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0011\u0010\fJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\u00020\r2\n\u0010\u0016\u001a\u00060\u0015R\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u00020\r2\n\u0010\u0016\u001a\u00060\u0015R\u00020\u0001H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010#R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010+R\u0018\u0010:\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010+R\u0018\u0010<\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010/R\u0018\u0010>\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010/R\u0018\u0010@\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010/¨\u0006A"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderPaymentDetailsViewV8;", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeOrderPaymentDetailsView;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "", "getLayoutResId", "()I", "", "osx7Pl0E", "()V", "qLLw0g", "getAdapterLayout", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "getItemDecorator", "()Landroidx/recyclerview/widget/RecyclerView$U080F;", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeOrderPaymentDetailsView$MY3jR;", "holder", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryPayment;", "payMode", "position", "dUI84", "(Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeOrderPaymentDetailsView$MY3jR;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryPayment;I)V", "eszJ2B0a", "(Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeOrderPaymentDetailsView$MY3jR;)V", "", "aXYSYCVY", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryPayment;)Ljava/lang/String;", "Landroidx/recyclerview/widget/RecyclerView;", "i2VlO", "Landroidx/recyclerview/widget/RecyclerView;", "getRvPaymentDetails", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvPaymentDetails", "(Landroidx/recyclerview/widget/RecyclerView;)V", "rvPaymentDetails", "Landroid/widget/TextView;", "zigsCJW", "Landroid/widget/TextView;", Ac.RFQ3AA8.GTM_KEY_BUS_OPERATOR_NAME, "Lnet/one97/paytm/recharge/common/widget/CJRAmountView;", "ca3iT", "Lnet/one97/paytm/recharge/common/widget/CJRAmountView;", "recharge_amount", "bBHqyf", "other_items_recycler", "Landroidx/constraintlayout/widget/ConstraintLayout;", "xnFvJEz", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container_other_items", "cOkM2", "platform_fee_txt", "sRtu3PUY", "convenience_fee_txt", "ytgMq", "platform_fee", "lw3QOa", ChargesInfoDetailBottomSheet.CONVENIENCE_FEE, "qLTwSRg", "total_amount", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJROrderPaymentDetailsViewV8 extends CJRBaseRechargeOrderPaymentDetailsView {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public RecyclerView other_items_recycler;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView platform_fee_txt;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public CJRAmountView recharge_amount;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public RecyclerView rvPaymentDetails;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public CJRAmountView convenience_fee;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public CJRAmountView total_amount;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView convenience_fee_txt;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ConstraintLayout container_other_items;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public CJRAmountView platform_fee;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView operator_name;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GU39Hcg {
        public final /* synthetic */ ArrayList njNibPNp;

        public MY3jR(ArrayList arrayList) {
            this.njNibPNp = arrayList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.njNibPNp.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(CJRFailedPendingOrderDetailsView.RFQ3AA8 holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            holder.n84TFkA9((Pair) obj);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public CJRFailedPendingOrderDetailsView.RFQ3AA8 onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.content_os_order_details_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new CJRFailedPendingOrderDetailsView.RFQ3AA8(viewInflate);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJROrderPaymentDetailsViewV8(Context context, CJROrderSummaryViewModel viewModel, CJROrderedCart orderedCart) {
        super(context, viewModel, orderedCart, true, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeOrderPaymentDetailsView
    public String aXYSYCVY(Context context, CJROrderSummaryPayment payMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        String string = context.getString(net.one97.paytm.recharge.Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(String.valueOf(payMode.getPgAmount()), true));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeOrderPaymentDetailsView
    public void dUI84(CJRBaseRechargeOrderPaymentDetailsView.MY3jR holder, CJROrderSummaryPayment payMode, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        super.dUI84(holder, payMode, position);
        RecyclerView.GU39Hcg adapter = getRvPaymentDetails().getAdapter();
        Intrinsics.checkNotNull(adapter);
        if (position == adapter.getItemCount() - 1) {
            holder.itemView.findViewById(net.one97.paytm.recharge.VVpVRy.divider).setVisibility(4);
        }
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeOrderPaymentDetailsView
    public void eszJ2B0a(CJRBaseRechargeOrderPaymentDetailsView.MY3jR holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeOrderPaymentDetailsView
    public int getAdapterLayout() {
        return net.one97.paytm.recharge.SFMiYa.v8_content_os_payment_details_item;
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeOrderPaymentDetailsView
    public RecyclerView.U080F getItemDecorator() {
        return null;
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeOrderPaymentDetailsView
    public int getLayoutResId() {
        return net.one97.paytm.recharge.SFMiYa.v8_content_os_payment_details;
    }

    public final RecyclerView getRvPaymentDetails() {
        RecyclerView recyclerView = this.rvPaymentDetails;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvPaymentDetails");
        return null;
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeOrderPaymentDetailsView
    public void osx7Pl0E() {
        String str;
        String str2;
        setBackgroundColor(-1);
        setPadding(0, 0, 0, p497q7.Lx1jI.bsO5Vo(17));
        this.operator_name = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.operator_name);
        this.recharge_amount = (CJRAmountView) findViewById(net.one97.paytm.recharge.VVpVRy.recharge_amount);
        this.other_items_recycler = (RecyclerView) findViewById(net.one97.paytm.recharge.VVpVRy.other_items_recycler);
        this.container_other_items = (ConstraintLayout) findViewById(net.one97.paytm.recharge.VVpVRy.container_other_items);
        this.convenience_fee_txt = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.convenience_fee_txt);
        this.platform_fee_txt = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.platform_fee_txt);
        this.convenience_fee = (CJRAmountView) findViewById(net.one97.paytm.recharge.VVpVRy.convenience_fee);
        this.platform_fee = (CJRAmountView) findViewById(net.one97.paytm.recharge.VVpVRy.platform_fee);
        this.total_amount = (CJRAmountView) findViewById(net.one97.paytm.recharge.VVpVRy.total_amount);
        CJROrderSummary orderSummary = getViewModel().getOrderSummary();
        Intrinsics.checkNotNull(orderSummary);
        CJROrderSummaryViewModel viewModel = getViewModel();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strOqgjooY = viewModel.oqgjooY(context);
        TextView textView = this.operator_name;
        if (textView != null) {
            CJROrderSummaryViewModel viewModel2 = getViewModel();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(viewModel2.qTUhfZ(context2, getOrderedCart()));
        }
        CJRAmountView cJRAmountView = this.recharge_amount;
        if (cJRAmountView != null) {
            cJRAmountView.setText((CharSequence) strOqgjooY);
        }
        double dUTIfLNK0 = p481pm.AAnYcst.eszJ2B0a.uTIfLNK0(strOqgjooY);
        CJRFailedPendingOrderDetailsView.Companion companion = CJRFailedPendingOrderDetailsView.INSTANCE;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        Pair pairEszJ2B0a = companion.eszJ2B0a(context3, getViewModel());
        double dDoubleValue = dUTIfLNK0 + ((Number) pairEszJ2B0a.getFirst()).doubleValue();
        ArrayList arrayList = (ArrayList) pairEszJ2B0a.getSecond();
        RecyclerView recyclerView = this.other_items_recycler;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView2 = this.other_items_recycler;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView3 = this.other_items_recycler;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(new MY3jR(arrayList));
        }
        CJROrderSummaryViewModel viewModel3 = getViewModel();
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        Pair pairPfHToxF = viewModel3.pfHToxF(context4);
        double d10 = 0.0d;
        double dDoubleValue2 = pairPfHToxF != null ? ((Number) pairPfHToxF.getSecond()).doubleValue() : 0.0d;
        String str3 = "";
        if (pairPfHToxF == null || (str = (String) pairPfHToxF.getFirst()) == null) {
            str = "";
        }
        CJROrderSummaryViewModel viewModel4 = getViewModel();
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        Pair pairZ3luKc = viewModel4.z3luKc(context5);
        double dDoubleValue3 = pairZ3luKc != null ? ((Number) pairZ3luKc.getSecond()).doubleValue() : 0.0d;
        if (pairZ3luKc != null && (str2 = (String) pairZ3luKc.getFirst()) != null) {
            str3 = str2;
        }
        if (2 == orderSummary.getOrderStatus()) {
            if (!arrayList.isEmpty()) {
                if (dDoubleValue2 > 0.0d) {
                    CJRAmountView cJRAmountView2 = this.platform_fee;
                    if (cJRAmountView2 != null) {
                        cJRAmountView2.setText((CharSequence) getContext().getString(net.one97.paytm.recharge.Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(String.valueOf(dDoubleValue2), true)));
                    }
                    ConstraintLayout constraintLayout = this.container_other_items;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    TextView textView2 = this.platform_fee_txt;
                    if (textView2 != null) {
                        textView2.setText(str);
                    }
                    TextView textView3 = this.platform_fee_txt;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                    CJRAmountView cJRAmountView3 = this.platform_fee;
                    if (cJRAmountView3 != null) {
                        cJRAmountView3.setVisibility(0);
                    }
                    dDoubleValue += dDoubleValue2;
                } else {
                    d10 = 0.0d;
                }
                if (dDoubleValue3 > d10) {
                    CJRAmountView cJRAmountView4 = this.convenience_fee;
                    if (cJRAmountView4 != null) {
                        cJRAmountView4.setText((CharSequence) getContext().getString(net.one97.paytm.recharge.Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(String.valueOf(dDoubleValue3), true)));
                    }
                    ConstraintLayout constraintLayout2 = this.container_other_items;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setVisibility(0);
                    }
                    TextView textView4 = this.convenience_fee_txt;
                    if (textView4 != null) {
                        textView4.setText(str3);
                    }
                    TextView textView5 = this.convenience_fee_txt;
                    if (textView5 != null) {
                        textView5.setVisibility(0);
                    }
                    CJRAmountView cJRAmountView5 = this.convenience_fee;
                    if (cJRAmountView5 != null) {
                        cJRAmountView5.setVisibility(0);
                    }
                    dDoubleValue += dDoubleValue3;
                }
                CJRAmountView cJRAmountView6 = this.total_amount;
                if (cJRAmountView6 != null) {
                    cJRAmountView6.setText((CharSequence) getContext().getString(net.one97.paytm.recharge.Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(String.valueOf(dDoubleValue), true)));
                }
                ConstraintLayout constraintLayout3 = this.container_other_items;
                if (constraintLayout3 != null) {
                    constraintLayout3.setVisibility(0);
                }
            } else if (arrayList.isEmpty() && (dDoubleValue3 > 0.0d || dDoubleValue2 > 0.0d)) {
                if (dDoubleValue2 > 0.0d) {
                    CJRAmountView cJRAmountView7 = this.platform_fee;
                    if (cJRAmountView7 != null) {
                        cJRAmountView7.setText((CharSequence) getContext().getString(net.one97.paytm.recharge.Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(String.valueOf(dDoubleValue2), true)));
                    }
                    ConstraintLayout constraintLayout4 = this.container_other_items;
                    if (constraintLayout4 != null) {
                        constraintLayout4.setVisibility(0);
                    }
                    TextView textView6 = this.platform_fee_txt;
                    if (textView6 != null) {
                        textView6.setText(str);
                    }
                    TextView textView7 = this.platform_fee_txt;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                    }
                    CJRAmountView cJRAmountView8 = this.platform_fee;
                    if (cJRAmountView8 != null) {
                        cJRAmountView8.setVisibility(0);
                    }
                    dDoubleValue += dDoubleValue2;
                }
                if (dDoubleValue3 > 0.0d) {
                    CJRAmountView cJRAmountView9 = this.convenience_fee;
                    if (cJRAmountView9 != null) {
                        cJRAmountView9.setText((CharSequence) getContext().getString(net.one97.paytm.recharge.Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(String.valueOf(dDoubleValue3), true)));
                    }
                    ConstraintLayout constraintLayout5 = this.container_other_items;
                    if (constraintLayout5 != null) {
                        constraintLayout5.setVisibility(0);
                    }
                    TextView textView8 = this.convenience_fee_txt;
                    if (textView8 != null) {
                        textView8.setText(str3);
                    }
                    TextView textView9 = this.convenience_fee_txt;
                    if (textView9 != null) {
                        textView9.setVisibility(0);
                    }
                    CJRAmountView cJRAmountView10 = this.convenience_fee;
                    if (cJRAmountView10 != null) {
                        cJRAmountView10.setVisibility(0);
                    }
                    dDoubleValue += dDoubleValue3;
                }
                TextView textView10 = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.header_other_items);
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
                RecyclerView recyclerView4 = this.other_items_recycler;
                if (recyclerView4 != null) {
                    recyclerView4.setVisibility(8);
                }
                View viewFindViewById = findViewById(net.one97.paytm.recharge.VVpVRy.details_divider_top);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                CJRAmountView cJRAmountView11 = this.total_amount;
                if (cJRAmountView11 != null) {
                    cJRAmountView11.setText((CharSequence) getContext().getString(net.one97.paytm.recharge.Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(String.valueOf(dDoubleValue), true)));
                }
                ConstraintLayout constraintLayout6 = this.container_other_items;
                if (constraintLayout6 != null) {
                    constraintLayout6.setVisibility(0);
                }
            }
        }
        setRvPaymentDetails((RecyclerView) findViewById(net.one97.paytm.recharge.VVpVRy.recycler_view));
    }

    public final void qLLw0g() {
        View viewFindViewById = findViewById(net.one97.paytm.recharge.VVpVRy.header_payment_details);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public final void setRvPaymentDetails(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.rvPaymentDetails = recyclerView;
    }
}
