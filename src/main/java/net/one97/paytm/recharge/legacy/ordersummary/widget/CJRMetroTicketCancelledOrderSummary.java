package net.one97.paytm.recharge.legacy.ordersummary.widget;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionURLParams;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import p298jm.Gyx10a;
import p360lm.LNd998w;
import p481pm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u001b\u0010\u0017J\r\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u0017J+\u0010#\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRMetroTicketCancelledOrderSummary;", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRFailedOrderSummary;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "rootLayout", "", "layoutResId", "iconId", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "actionResponse", "Ljm/Gyx10a;", "rechargeOrderSummaryInteractionListener", "Landroid/view/View$OnClickListener;", "clickListener", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;IILnet/one97/paytm/common/entity/shopping/CJROrderSummary;Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;Ljm/Gyx10a;Landroid/view/View$OnClickListener;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "", "rJCQt16", "()V", "", "getLateInflatingViewIds", "()[Ljava/lang/Integer;", "oyaOvpOs", "n84TFkA9", "", Item.KEY_TAG, "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "", "hawkEyeModel", "sisiEl", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Object;)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMetroTicketCancelledOrderSummary extends CJRFailedOrderSummary {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRMetroTicketCancelledOrderSummary(Context context, ViewGroup rootLayout, int i10, int i11, CJROrderSummary orderSummary, CJROSActionResponseV2 cJROSActionResponseV2, Gyx10a gyx10a, View.OnClickListener onClickListener, CJROrderSummaryViewModel viewModel) {
        super(context, rootLayout, i10, i11, orderSummary, cJROSActionResponseV2, gyx10a, onClickListener, viewModel);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseFailedPendingOrderSummary
    public Integer[] getLateInflatingViewIds() {
        return !GTMLoader.eszJ2B0a.nCkWf() ? new Integer[]{Integer.valueOf(VVpVRy.order_id)} : new Integer[]{Integer.valueOf(VVpVRy.order_id), Integer.valueOf(VVpVRy.need_help)};
    }

    public final void n84TFkA9() {
        CJROrderSummaryActionURLParams urlParams;
        String url;
        CJROrderedCart cJROrderedCart;
        CJROrderedCart cJROrderedCart2;
        CJROrderSummaryProductDetail productDetail;
        Gyx10a rechargeOrderSummaryInteractionListener = getRechargeOrderSummaryInteractionListener();
        CJROrderSummaryAction tapAction = null;
        Intent intent = rechargeOrderSummaryInteractionListener != null ? rechargeOrderSummaryInteractionListener.getIntent() : null;
        String stringExtra = intent != null ? intent.getStringExtra("reference_id") : null;
        String string = !TextUtils.isEmpty(stringExtra) ? getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_mumbai_ticket_referenceid, stringExtra) : "";
        if (!TextUtils.isEmpty(string)) {
            TextView textView = (TextView) findViewById(VVpVRy.order_id);
            textView.setText(string);
            textView.setVisibility(0);
            return;
        }
        ((TextView) findViewById(VVpVRy.order_id)).setVisibility(8);
        ArrayList<CJROrderedCart> orderedCartList = getOrderSummary().getOrderedCartList();
        Long lValueOf = (orderedCartList == null || (cJROrderedCart2 = orderedCartList.get(0)) == null || (productDetail = cJROrderedCart2.getProductDetail()) == null) ? null : Long.valueOf(productDetail.getId());
        ArrayList<CJROrderedCart> orderedCartList2 = getOrderSummary().getOrderedCartList();
        if (orderedCartList2 != null && (cJROrderedCart = orderedCartList2.get(0)) != null) {
            tapAction = cJROrderedCart.getTapAction();
        }
        if (!CollectionsKt.contains(GTMLoader.eszJ2B0a.bzHsCEa(), lValueOf) || tapAction == null || (urlParams = tapAction.getUrlParams()) == null || (url = urlParams.getUrl()) == null || url.length() == 0) {
            return;
        }
        LNd998w.MY3jR mY3jR = LNd998w.xnFvJEz;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mY3jR.eszJ2B0a(context, getViewModel().getScreenName()).zPJpxWz("tap_action", tapAction, AAnYcst.eszJ2B0a.rtsRj(), this);
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRFailedOrderSummary
    public void oyaOvpOs() {
        TextView description;
        String refundDetails = getRefundDetails();
        if (TextUtils.isEmpty(refundDetails) || (description = getQ7.SFMiYa.UTILITY_KEY_DESCRIPTION java.lang.String()) == null) {
            return;
        }
        description.setText(refundDetails);
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRFailedOrderSummary
    public void rJCQt16() {
        TextView description = getQ7.SFMiYa.UTILITY_KEY_DESCRIPTION java.lang.String();
        if (description != null) {
            CJROrderSummaryViewModel viewModel = getViewModel();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            description.setText(viewModel.yeAakhkZ(context));
        }
        findViewById(VVpVRy.message_layout).setVisibility(8);
        TextView title = getTitle();
        CJROrderSummaryViewModel viewModel2 = getViewModel();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        title.setText(viewModel2.iQPti(context2));
        if (!GTMLoader.eszJ2B0a.nCkWf()) {
            int i10 = VVpVRy.need_help;
            findViewById(i10).setOnClickListener(null);
            findViewById(i10).setVisibility(8);
        }
        oyaOvpOs();
        n84TFkA9();
        Context context3 = getContext();
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = context3 instanceof AJRechargeOrderSummaryActivity ? (AJRechargeOrderSummaryActivity) context3 : null;
        if (aJRechargeOrderSummaryActivity != null) {
            aJRechargeOrderSummaryActivity.pnM8H(0);
        }
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRFailedOrderSummary, net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseFailedPendingOrderSummary, Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel response, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (response instanceof CJROSActionResponseV2) {
            CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) response;
            List listRJCQt16 = CJRMetroUtils.eszJ2B0a.rJCQt16(cJROSActionResponseV2.getTickets(), cJROSActionResponseV2.getPasses());
            if (listRJCQt16 != null && !listRJCQt16.isEmpty()) {
                try {
                    String string = getContext().getString(net.one97.paytm.recharge.Gyx10a.metro_mumbai_ticket_referenceid, ((CJRActiveMetroTicketModel) listRJCQt16.get(0)).getQrCodes() != null ? ((CJRActiveMetroTicketModel) listRJCQt16.get(0)).getQrCodes().get(0).getOperatorRefId() : ((CJRActiveMetroTicketModel) listRJCQt16.get(0)).getPassId());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (!TextUtils.isEmpty(string)) {
                        ((TextView) findViewById(VVpVRy.order_id)).setText(string);
                    }
                } catch (Exception unused) {
                }
            }
        }
        super.sisiEl(tag, response, hawkEyeModel);
    }
}
