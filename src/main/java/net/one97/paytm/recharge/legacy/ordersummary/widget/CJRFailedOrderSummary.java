package net.one97.paytm.recharge.legacy.ordersummary.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.EY5bX;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRFailedOrderSummary;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import p298jm.Bv3FS;
import p298jm.GU39Hcg;
import p298jm.Gyx10a;
import p298jm.U080F;
import p360lm.RFQ3AA8;
import p481pm.AAnYcst;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BY\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J+\u0010+\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u0010\u001aJ\u000f\u00100\u001a\u00020\u0018H\u0016¢\u0006\u0004\b0\u0010\u001aR\u001a\u0010\r\u001a\u00020\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R$\u0010B\u001a\u0004\u0018\u00010;8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRFailedOrderSummary;", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseFailedPendingOrderSummary;", "Ljm/U080F;", "Ljm/GU39Hcg;", "Llm/RFQ3AA8$MY3jR;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "rootLayout", "", "layoutResId", "iconId", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "actionResponse", "Ljm/Gyx10a;", "rechargeOrderSummaryInteractionListener", "Landroid/view/View$OnClickListener;", "clickListener", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;IILnet/one97/paytm/common/entity/shopping/CJROrderSummary;Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;Ljm/Gyx10a;Landroid/view/View$OnClickListener;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "", "rJCQt16", "()V", "oyaOvpOs", "", "getRefundDetails", "()Ljava/lang/String;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "", "jeZdGEk", "(Lcom/paytm/network/model/IJRPaytmDataModel;)Z", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", Item.KEY_TAG, "", "hawkEyeModel", "sisiEl", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Object;)V", "jac3rpKK", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "o8XBpFs", "i2VlO", "fdmP9GD", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "getOrderSummary", "()Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "vskcqLTQ", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "pz7TsV", "Ljm/Gyx10a;", "getRechargeOrderSummaryInteractionListener", "()Ljm/Gyx10a;", "Landroid/widget/TextView;", "dNE3s", "Landroid/widget/TextView;", "getDescription", "()Landroid/widget/TextView;", "setDescription", "(Landroid/widget/TextView;)V", SFMiYa.UTILITY_KEY_DESCRIPTION, "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRFailedOrderSummary extends CJRBaseFailedPendingOrderSummary implements U080F, GU39Hcg, RFQ3AA8.MY3jR {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView description;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final CJROrderSummary orderSummary;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Gyx10a rechargeOrderSummaryInteractionListener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final CJROSActionResponseV2 actionResponse;

    public static final void jAM6dcNA(View view) {
        view.setEnabled(true);
    }

    public static final void rtsRj(View view) {
        view.setEnabled(true);
    }

    public final TextView getDescription() {
        return this.description;
    }

    public final CJROrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    public final Gyx10a getRechargeOrderSummaryInteractionListener() {
        return this.rechargeOrderSummaryInteractionListener;
    }

    public String getRefundDetails() {
        CJROrderSummaryViewModel viewModel = getViewModel();
        CJROrderSummary cJROrderSummary = this.orderSummary;
        CJROrderedCart cJROrderedCartZnIff = getViewModel().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (viewModel.nZaGFW(cJROrderSummary, cJROrderedCartZnIff)) {
            CJROrderSummaryViewModel viewModel2 = getViewModel();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strYeAakhkZ = viewModel2.yeAakhkZ(context);
            return !TextUtils.isEmpty(strYeAakhkZ) ? strYeAakhkZ : "";
        }
        if (!getViewModel().getIsFromPostPaymentScreen()) {
            return "";
        }
        try {
            EY5bX.zDWsfFRp("fetch_order_detail", getContext(), "Order_summary", this.orderSummary.getId(), this, this, this, new Handler(Looper.getMainLooper()), 1, AAnYcst.eszJ2B0a.rtsRj());
            return "";
        } catch (IllegalStateException e10) {
            e10.getMessage();
            return "";
        } catch (NullPointerException e11) {
            e11.getMessage();
            return "";
        }
    }

    @Override // lm.RFQ3AA8.MY3jR
    public void i2VlO() {
        final View viewFindViewById = findViewById(VVpVRy.failed_action_button);
        if (viewFindViewById != null) {
            viewFindViewById.postDelayed(new Runnable() { // from class: Vl.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    CJRFailedOrderSummary.jAM6dcNA(viewFindViewById);
                }
            }, 200L);
        }
    }

    @Override // p298jm.GU39Hcg
    public void jac3rpKK(IJRPaytmDataModel response) {
        boolean z10 = response instanceof CJROrderSummary;
    }

    @Override // p298jm.U080F
    public boolean jeZdGEk(IJRPaytmDataModel response) {
        CJROrderSummaryViewModel viewModel = getViewModel();
        CJROrderedCart cJROrderedCartZnIff = getViewModel().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        return viewModel.nZaGFW(response, cJROrderedCartZnIff);
    }

    @Override // lm.RFQ3AA8.MY3jR
    public void o8XBpFs() {
        final View viewFindViewById = findViewById(VVpVRy.failed_action_button);
        if (viewFindViewById != null) {
            viewFindViewById.postDelayed(new Runnable() { // from class: Vl.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    CJRFailedOrderSummary.rtsRj(viewFindViewById);
                }
            }, 200L);
        }
        Context context = getContext();
        CJRBaseOrderSummaryActivity cJRBaseOrderSummaryActivity = context instanceof CJRBaseOrderSummaryActivity ? (CJRBaseOrderSummaryActivity) context : null;
        if (cJRBaseOrderSummaryActivity != null) {
            cJRBaseOrderSummaryActivity.dUMDR3(null, true);
        }
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseFailedPendingOrderSummary, android.view.View.OnClickListener
    public void onClick(View v10) {
        Map<String, String> rechargeConfiguration;
        super.onClick(v10);
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.failed_action_button;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            v10.setEnabled(false);
            CJROrderedCart cJROrderedCartZnIff = getViewModel().znIff();
            Intrinsics.checkNotNull(cJROrderedCartZnIff);
            if (getViewModel().bsO5Vo(cJROrderedCartZnIff) || getViewModel().bYzRfh(cJROrderedCartZnIff)) {
                Bv3FS.MY3jR.eszJ2B0a(getViewModel(), "try_again_clicked", null, null, null, 14, null);
            }
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            RFQ3AA8 mRepeatRetryOrderHandler = ((AJRechargeOrderSummaryActivity) context).getMRepeatRetryOrderHandler();
            if (mRepeatRetryOrderHandler != null) {
                mRepeatRetryOrderHandler.qLLw0g(this);
            }
            CJROrderedCart cJROrderedCart = this.orderSummary.getOrderedCartList().get(0);
            if (cJROrderedCart != null && (rechargeConfiguration = cJROrderedCart.getRechargeConfiguration()) != null) {
                rechargeConfiguration.put("is_for_order_history", "TRUE");
            }
            if (mRepeatRetryOrderHandler != null) {
                CJROrderedCart cJROrderedCart2 = this.orderSummary.getOrderedCartList().get(0);
                Intrinsics.checkNotNullExpressionValue(cJROrderedCart2, "get(...)");
                RFQ3AA8.ivfTYNl(mRepeatRetryOrderHandler, cJROrderedCart2, true, true, false, 8, null);
            }
        }
    }

    public void oyaOvpOs() {
        String refundDetails = getRefundDetails();
        if (TextUtils.isEmpty(refundDetails)) {
            return;
        }
        ((LinearLayout) findViewById(VVpVRy.message_layout)).setVisibility(0);
        ((TextView) findViewById(VVpVRy.message)).setText(refundDetails);
    }

    public void rJCQt16() {
        String strAB0u11;
        if (4 == this.orderSummary.getOrderStatus() || 8 == this.orderSummary.getOrderStatus()) {
            getTitle().setText(getViewModel().hykDcAq());
            TextView textView = this.description;
            if (textView != null) {
                textView.setText(getViewModel().fIz14cTt());
                return;
            }
            return;
        }
        TextView title = getTitle();
        CJROrderSummaryViewModel viewModel = getViewModel();
        CJROrderedCart cJROrderedCart = this.orderSummary.getOrderedCartList().get(0);
        Intrinsics.checkNotNullExpressionValue(cJROrderedCart, "get(...)");
        if (viewModel.bYzRfh(cJROrderedCart)) {
            CJROrderSummaryViewModel viewModel2 = getViewModel();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            strAB0u11 = viewModel2.iQPti(context);
        } else {
            CJROrderSummaryViewModel viewModel3 = getViewModel();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            strAB0u11 = viewModel3.aB0u11(context2);
        }
        title.setText(strAB0u11);
        TextView textView2 = this.description;
        if (textView2 != null) {
            textView2.setText(getViewModel().ax4dV(this.actionResponse));
        }
        oyaOvpOs();
    }

    public final void setDescription(TextView textView) {
        this.description = textView;
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseFailedPendingOrderSummary, Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel response, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.sisiEl(tag, response, hawkEyeModel);
        if (response instanceof CJROrderSummary) {
            synchronized (getViewModel()) {
                getViewModel().uYRSwDm((CJROrderSummary) response);
                Unit unit = Unit.INSTANCE;
            }
            oyaOvpOs();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRFailedOrderSummary(Context context, ViewGroup viewGroup, int i10, int i11, CJROrderSummary orderSummary, CJROSActionResponseV2 cJROSActionResponseV2, Gyx10a gyx10a, View.OnClickListener onClickListener, CJROrderSummaryViewModel viewModel) {
        super(context, viewGroup, i10, i11, gyx10a, onClickListener, viewModel);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, aOrlEQzSQza.mUplngLz);
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.orderSummary = orderSummary;
        this.actionResponse = cJROSActionResponseV2;
        this.rechargeOrderSummaryInteractionListener = gyx10a;
        TextView textView = (TextView) findViewById(VVpVRy.failed_action_button);
        textView.setVisibility(0);
        TextView textView2 = (TextView) findViewById(VVpVRy.failed_description);
        this.description = textView2;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        rJCQt16();
        textView.setOnClickListener(this);
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = context instanceof AJRechargeOrderSummaryActivity ? (AJRechargeOrderSummaryActivity) context : null;
        if (aJRechargeOrderSummaryActivity != null) {
            aJRechargeOrderSummaryActivity.pnM8H(0);
        }
    }
}
