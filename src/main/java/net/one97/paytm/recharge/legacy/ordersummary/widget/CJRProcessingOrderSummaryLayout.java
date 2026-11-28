package net.one97.paytm.recharge.legacy.ordersummary.widget;

import Ul.MY3jR;
import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.transition.Scene;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import k09j3zn.VI3TfJlk;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import p237hm.I1KGSb0S;
import p298jm.Bv3FS;
import p298jm.Gyx10a;
import p298jm.Lx1jI;
import p360lm.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "Needs to be migrated to P2")
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b$\b\u0017\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015BI\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010$J\u001f\u0010&\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001dH\u0004¢\u0006\u0004\b(\u0010)J#\u0010+\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010'0*2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020'¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020'¢\u0006\u0004\b0\u0010/R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u000f\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010 ¨\u0006N"}, d2 = {"Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "rootLayout", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "cart", "Ljm/Lx1jI;", "onSummaryRequired", "Landroid/view/View$OnClickListener;", "clickListener", "Ljm/Gyx10a;", "rechargeOrderSummaryInteractionListener", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Lnet/one97/paytm/common/entity/CJRRechargeCart;Ljm/Lx1jI;Landroid/view/View$OnClickListener;Ljm/Gyx10a;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/view/ViewGroup;Lnet/one97/paytm/common/entity/CJRRechargeCart;Ljm/Lx1jI;Landroid/view/View$OnClickListener;Ljm/Gyx10a;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "getLayoutResId", "()I", "", "uTIfLNK0", "()V", "uYRSwDm", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "mTWLV", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "Lhm/I1KGSb0S$MY3jR;", "listener", "yxejkub", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;Lhm/I1KGSb0S$MY3jR;)V", "rJCQt16", "q1ORKN", "", "qLLw0g", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)Ljava/lang/String;", "", "zPJpxWz", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)Ljava/util/Map;", "action", "rtsRj", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;Ljava/lang/String;)V", "jAM6dcNA", "njNibPNp", "Landroid/view/ViewGroup;", "getRootLayout", "()Landroid/view/ViewGroup;", "vo5p9AUA", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "getCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "gmzPK", "Ljm/Lx1jI;", "getOnSummaryRequired", "()Ljm/Lx1jI;", "zYD7SXW6", "Landroid/view/View$OnClickListener;", "getClickListener", "()Landroid/view/View$OnClickListener;", "xINpNt2d", "Ljm/Gyx10a;", "getRechargeOrderSummaryInteractionListener", "()Ljm/Gyx10a;", "fdmP9GD", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "vskcqLTQ", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "getOrderSummary", "()Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "setOrderSummary", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRProcessingOrderSummaryLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lx1jI onSummaryRequired;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final ViewGroup rootLayout;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final CJRRechargeCart cart;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CJROrderSummary orderSummary;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Gyx10a rechargeOrderSummaryInteractionListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final View.OnClickListener clickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRProcessingOrderSummaryLayout(Context context, ViewGroup rootLayout, CJRRechargeCart cJRRechargeCart, Lx1jI lx1jI, View.OnClickListener onClickListener, Gyx10a gyx10a, CJROrderSummaryViewModel viewModel, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.rootLayout = rootLayout;
        this.cart = cJRRechargeCart;
        this.onSummaryRequired = lx1jI;
        this.clickListener = onClickListener;
        this.rechargeOrderSummaryInteractionListener = gyx10a;
        this.viewModel = viewModel;
        setBackgroundColor(RFQ3AA8.eLbhX59K(context, R.color.white));
        LayoutInflater.from(context).inflate(getLayoutResId(), (ViewGroup) this, true);
        androidx.transition.RFQ3AA8.osx7Pl0E(new VI3TfJlk(rootLayout, this));
        uYRSwDm();
    }

    public final CJRRechargeCart getCart() {
        return this.cart;
    }

    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    public int getLayoutResId() {
        return SFMiYa.recharge_order_summary_processing;
    }

    public final Lx1jI getOnSummaryRequired() {
        return this.onSummaryRequired;
    }

    public final CJROrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    public final Gyx10a getRechargeOrderSummaryInteractionListener() {
        return this.rechargeOrderSummaryInteractionListener;
    }

    public final ViewGroup getRootLayout() {
        return this.rootLayout;
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }

    public final void jAM6dcNA(CJROrderSummary orderSummary, String action) {
        String operatorName;
        String str;
        String circleLabel;
        String aggregateItemPrice;
        CJRAttributes attributes;
        Map<String, String> rechargeConfiguration;
        CJRAttributes attributes2;
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            HashMap map = new HashMap();
            ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
            CJROrderedCart cJROrderedCart = orderedCartList != null ? orderedCartList.get(0) : null;
            CJROrderSummaryProductDetail productDetail = cJROrderedCart != null ? cJROrderedCart.getProductDetail() : null;
            if ((productDetail != null ? productDetail.getCategoryId() : 0L) == 17) {
                String str2 = "";
                if (productDetail == null || (attributes2 = productDetail.getAttributes()) == null || (operatorName = attributes2.getOperatorName()) == null) {
                    operatorName = "";
                }
                map.put("event_label", operatorName);
                if (cJROrderedCart == null || (rechargeConfiguration = cJROrderedCart.getRechargeConfiguration()) == null || (str = rechargeConfiguration.get("recharge_number")) == null) {
                    str = "";
                }
                map.put("event_label2", str);
                if (productDetail == null || (attributes = productDetail.getAttributes()) == null || (circleLabel = attributes.getCircleLabel()) == null) {
                    circleLabel = "";
                }
                map.put("event_label3", circleLabel);
                GU39Hcg.MY3jR mY3jR = GU39Hcg.xINpNt2d;
                map.put(mY3jR.mK94T(), cJROrderedCart != null ? Long.valueOf(cJROrderedCart.getProductId()) : "");
                String strETQUrp = mY3jR.eTQUrp();
                if (cJROrderedCart != null && (aggregateItemPrice = cJROrderedCart.getAggregateItemPrice()) != null) {
                    str2 = aggregateItemPrice;
                }
                map.put(strETQUrp, str2);
                this.viewModel.sVizei(action, map);
            }
        } catch (Throwable unused) {
        }
    }

    public void mTWLV(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        rtsRj(orderSummary, GU39Hcg.xINpNt2d.uTIfLNK0());
        View viewFindViewById = this.rootLayout.findViewById(VVpVRy.child_container);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String strIQJlO = cJROrderSummaryViewModel.iQJlO(context2);
        if (strIQJlO == null) {
            strIQJlO = "";
        }
        String string = getContext().getString(net.one97.paytm.recharge.Gyx10a.of_amount, p497q7.Lx1jI.wtGiK9b(orderSummary.getOrderedCartList().get(0).getSubTotal()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TransitionManager.go(new Scene(viewGroup, (View) new CJRProcessingOrderSummaryChildLayout(context, strIQJlO, string, qLLw0g(orderSummary))), new MY3jR(3, 5));
        View viewFindViewById2 = this.rootLayout.findViewById(VVpVRy.message);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.viewModel;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ((TextView) viewFindViewById2).setText(cJROrderSummaryViewModel2.ixFdeR(context3));
    }

    public void q1ORKN(CJROrderSummary orderSummary, I1KGSb0S.MY3jR listener) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.eszJ2B0a();
        if (2 != orderSummary.getOrderStatus()) {
            rtsRj(orderSummary, GU39Hcg.xINpNt2d.uYRSwDm());
        } else {
            Bv3FS.MY3jR.eszJ2B0a(this.viewModel, GU39Hcg.xINpNt2d.rjljd6i(), null, null, null, 14, null);
        }
    }

    public final String qLLw0g(CJROrderSummary orderSummary) {
        String imageUrl;
        CJROrderSummaryProductDetail productDetail;
        String thumbnail;
        CJROrderSummaryProductDetail productDetail2;
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        CJROrderedCart cJROrderedCart = orderSummary.getOrderedCartList().get(0);
        if (cJROrderedCart == null || (productDetail2 = cJROrderedCart.getProductDetail()) == null || (imageUrl = productDetail2.getImageUrl()) == null) {
            imageUrl = "";
        }
        if (!TextUtils.isEmpty(imageUrl)) {
            return imageUrl;
        }
        CJROrderedCart cJROrderedCart2 = orderSummary.getOrderedCartList().get(0);
        return (cJROrderedCart2 == null || (productDetail = cJROrderedCart2.getProductDetail()) == null || (thumbnail = productDetail.getThumbnail()) == null) ? "" : thumbnail;
    }

    public void rJCQt16(CJROrderSummary orderSummary, I1KGSb0S.MY3jR listener) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.eszJ2B0a();
        Bv3FS.MY3jR.eszJ2B0a(this.viewModel, GU39Hcg.xINpNt2d.oZ7qYn(), null, null, null, 14, null);
    }

    public final void rtsRj(CJROrderSummary orderSummary, String action) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(action, "action");
        Map mapZPJpxWz = zPJpxWz(orderSummary);
        this.viewModel.qCP0O(action, (String) mapZPJpxWz.get("event_label"), (String) mapZPJpxWz.get("event_label2"), (String) mapZPJpxWz.get("event_label3"));
    }

    public final void setOrderSummary(CJROrderSummary cJROrderSummary) {
        this.orderSummary = cJROrderSummary;
    }

    public void uTIfLNK0() {
        View viewFindViewById = this.rootLayout.findViewById(VVpVRy.operator);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ((TextView) viewFindViewById).setText(cJROrderSummaryViewModel.zgyCN88q(context));
    }

    public void uYRSwDm() {
        CJRCart cart;
        uTIfLNK0();
        View viewFindViewById = this.rootLayout.findViewById(VVpVRy.message);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ((TextView) viewFindViewById).setText(cJROrderSummaryViewModel.osx7Pl0E(context));
        View viewFindViewById2 = this.rootLayout.findViewById(VVpVRy.child_container);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Context context3 = getContext();
        int i10 = net.one97.paytm.recharge.Gyx10a.processing_amount;
        CJRRechargeCart cJRRechargeCart = this.cart;
        String string = context3.getString(i10, p497q7.Lx1jI.gA0EO((cJRRechargeCart == null || (cart = cJRRechargeCart.getCart()) == null) ? null : cart.getFinalPrice()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getContext().getString(net.one97.paytm.recharge.Gyx10a.from_your_bank_wallet);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        androidx.transition.RFQ3AA8.osx7Pl0E(new VI3TfJlk(viewGroup, new CJRProcessingOrderSummaryChildLayout(context2, string, string2, "")));
    }

    public void yxejkub(CJROrderSummary orderSummary, I1KGSb0S.MY3jR listener) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.eszJ2B0a();
        if (2 != orderSummary.getOrderStatus()) {
            rtsRj(orderSummary, GU39Hcg.xINpNt2d.q1ORKN());
        } else {
            Bv3FS.MY3jR.eszJ2B0a(this.viewModel, GU39Hcg.xINpNt2d.dUI84(), null, null, null, 14, null);
        }
    }

    public final Map zPJpxWz(CJROrderSummary orderSummary) {
        String ticketType;
        CJRAttributes attributes;
        String lowerCase;
        CJROrderedCart cJROrderedCart;
        CJRAttributes attributes2;
        CJROrderedCart cJROrderedCart2;
        CJRAttributes attributes3;
        CJRAttributes attributes4;
        CJROrderedCart cJROrderedCart3;
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
        Double dValueOf = null;
        CJROrderSummaryProductDetail productDetail = (orderedCartList == null || (cJROrderedCart3 = orderedCartList.get(0)) == null) ? null : cJROrderedCart3.getProductDetail();
        if (StringsKt.equals((productDetail == null || (attributes4 = productDetail.getAttributes()) == null) ? null : attributes4.getService(), p497q7.SFMiYa.URL_TYPE_METRO, true)) {
            linkedHashMap.put("event_label", "operator_name = " + ((productDetail == null || (attributes3 = productDetail.getAttributes()) == null) ? null : attributes3.getOperatorName()));
            ArrayList<CJROrderedCart> orderedCartList2 = orderSummary.getOrderedCartList();
            Object metaDataResponse = (orderedCartList2 == null || (cJROrderedCart2 = orderedCartList2.get(0)) == null) ? null : cJROrderedCart2.getMetaDataResponse();
            Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
            if (productDetail == null || (attributes2 = productDetail.getAttributes()) == null || (ticketType = attributes2.getConfigTicketType()) == null) {
                ticketType = (productDetail == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getTicketType();
                if (ticketType == null) {
                    ticketType = "";
                }
            }
            if (!StringsKt.equals(ticketType, "Store Value Pass", true) && !StringsKt.equals(ticketType, "Smart Card Recharge", true)) {
                linkedHashMap.put("event_label2", "from_station = " + (map != null ? (String) map.get("source") : null) + "\nto_station = " + (map != null ? (String) map.get("destination") : null));
            }
            String paymentStatus = orderSummary.getPaymentStatus();
            if (paymentStatus != null) {
                lowerCase = paymentStatus.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String str = "payment_status = " + lowerCase;
            if (!StringsKt.equals(ticketType, "Metro QR Ticket", true)) {
                ArrayList<CJROrderedCart> orderedCartList3 = orderSummary.getOrderedCartList();
                if (orderedCartList3 != null && (cJROrderedCart = orderedCartList3.get(0)) != null) {
                    dValueOf = Double.valueOf(cJROrderedCart.getTotalPrice());
                }
                str = str + "\nrecharge_amount = " + dValueOf;
            }
            linkedHashMap.put("event_label3", str);
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CJRProcessingOrderSummaryLayout(Context context, ViewGroup rootLayout, CJRRechargeCart cJRRechargeCart, Lx1jI lx1jI, View.OnClickListener onClickListener, Gyx10a gyx10a, CJROrderSummaryViewModel viewModel) {
        this(context, rootLayout, cJRRechargeCart, lx1jI, onClickListener, gyx10a, viewModel, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }
}
