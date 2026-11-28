package p237hm;

import B7.LNd998w;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.RkdvoZ;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.paytm.recharge.widgets.widget.CJRRechargeLottieAnimationView;
import net.one97.storefront.utils.SFConstants;
import p298jm.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u001b\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0004R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lhm/NUIvmoc;", "Lnet/one97/paytm/recharge/ordersummary/fragment/FJRMobileOrderDetailsFragment;", "Ljm/SFMiYa;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "y2LsG", "(Landroid/view/View;Landroid/os/Bundle;)V", "aIDER", "kNsovV", "", "", "getSharedElementMap", "()Ljava/util/Map;", "r3XKhbvb", "Landroid/widget/TextView;", "tEbMphw", "Landroid/widget/TextView;", "operatorType", "vzUOf", "ticket_details_title", "Landroidx/constraintlayout/widget/Group;", "tsE7SX", "Landroidx/constraintlayout/widget/Group;", "group_ticket_details", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NUIvmoc extends FJRMobileOrderDetailsFragment implements SFMiYa {

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public TextView operatorType;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public Group group_ticket_details;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public TextView ticket_details_title;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Yl.AAnYcst.MY3jR {
        public AAnYcst() {
        }

        @Override // Yl.AAnYcst.MY3jR
        public void eszJ2B0a(List tickets) {
            TextView textView;
            Intrinsics.checkNotNullParameter(tickets, "tickets");
            Context context = NUIvmoc.this.getContext();
            if (context != null) {
                NUIvmoc nUIvmoc = NUIvmoc.this;
                String string = nUIvmoc.getString(Gyx10a.v8_os_qr_ticket_details_with_journey_type_title, nUIvmoc.xdu68().dSqtT(context, tickets));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                View view = nUIvmoc.getView();
                if (view == null || (textView = (TextView) view.findViewById(VVpVRy.ticket_details_title)) == null) {
                    return;
                }
                textView.setText(string);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            Fragment parentFragment = NUIvmoc.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Fragment parentFragment = NUIvmoc.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AnimatorListenerAdapter {
        public RFQ3AA8() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            TextView rechargeOrderId = NUIvmoc.this.getRechargeOrderId();
            if (rechargeOrderId != null) {
                rechargeOrderId.setVisibility(0);
            }
            Group group = NUIvmoc.this.group_ticket_details;
            if (group != null) {
                group.setVisibility(0);
            }
            TextView textView = NUIvmoc.this.ticket_details_title;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void aIDER() {
        TextView rechargeOrderId = getRechargeOrderId();
        if (rechargeOrderId != null) {
            rechargeOrderId.setVisibility(0);
        }
        Group group = this.group_ticket_details;
        if (group != null) {
            group.setVisibility(0);
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment, p298jm.SFMiYa
    public Map getSharedElementMap() {
        HashMap map = new HashMap(1);
        if (getOperatorLogoView() != null) {
            ImageView operatorLogoView = getOperatorLogoView();
            Intrinsics.checkNotNull(operatorLogoView);
            String strCeTXybVl = B7egvu.ceTXybVl(operatorLogoView);
            if (strCeTXybVl != null) {
                ImageView operatorLogoView2 = getOperatorLogoView();
                Intrinsics.checkNotNull(operatorLogoView2);
                map.put(strCeTXybVl, operatorLogoView2);
            }
        }
        if (getOperatorName() != null) {
            TextView operatorName = getOperatorName();
            Intrinsics.checkNotNull(operatorName);
            String strCeTXybVl2 = B7egvu.ceTXybVl(operatorName);
            if (strCeTXybVl2 != null) {
                TextView operatorName2 = getOperatorName();
                Intrinsics.checkNotNull(operatorName2);
                map.put(strCeTXybVl2, operatorName2);
            }
        }
        TextView textView = this.operatorType;
        if (textView != null) {
            Intrinsics.checkNotNull(textView);
            String strCeTXybVl3 = B7egvu.ceTXybVl(textView);
            if (strCeTXybVl3 != null) {
                TextView textView2 = this.operatorType;
                Intrinsics.checkNotNull(textView2);
                map.put(strCeTXybVl3, textView2);
            }
        }
        if (getRechargeOrderId() != null) {
            TextView rechargeOrderId = getRechargeOrderId();
            Intrinsics.checkNotNull(rechargeOrderId);
            String strCeTXybVl4 = B7egvu.ceTXybVl(rechargeOrderId);
            if (strCeTXybVl4 != null) {
                TextView rechargeOrderId2 = getRechargeOrderId();
                Intrinsics.checkNotNull(rechargeOrderId2);
                map.put(strCeTXybVl4, rechargeOrderId2);
            }
        }
        if (getRechargeOrderTime() != null) {
            TextView rechargeOrderTime = getRechargeOrderTime();
            Intrinsics.checkNotNull(rechargeOrderTime);
            String strCeTXybVl5 = B7egvu.ceTXybVl(rechargeOrderTime);
            if (strCeTXybVl5 != null) {
                TextView rechargeOrderTime2 = getRechargeOrderTime();
                Intrinsics.checkNotNull(rechargeOrderTime2);
                map.put(strCeTXybVl5, rechargeOrderTime2);
            }
        }
        if (getBg_operator_logo() != null) {
            View bg_operator_logo = getBg_operator_logo();
            Intrinsics.checkNotNull(bg_operator_logo);
            String strCeTXybVl6 = B7egvu.ceTXybVl(bg_operator_logo);
            if (strCeTXybVl6 != null) {
                View bg_operator_logo2 = getBg_operator_logo();
                Intrinsics.checkNotNull(bg_operator_logo2);
                map.put(strCeTXybVl6, bg_operator_logo2);
            }
        }
        TextView textView3 = this.ticket_details_title;
        if (textView3 != null) {
            Intrinsics.checkNotNull(textView3);
            String strCeTXybVl7 = B7egvu.ceTXybVl(textView3);
            if (strCeTXybVl7 != null) {
                TextView textView4 = this.ticket_details_title;
                Intrinsics.checkNotNull(textView4);
                map.put(strCeTXybVl7, textView4);
            }
        }
        if (getItemActionsView() != null) {
            CJRRechargeItemActionsListView itemActionsView = getItemActionsView();
            Intrinsics.checkNotNull(itemActionsView);
            map.putAll(itemActionsView.getSharedElementMap());
        }
        return map;
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void kNsovV() {
        TextView rechargeOrderId = getRechargeOrderId();
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(rechargeOrderId, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(getDivider_order_id(), PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(getRechargeOrderTime(), PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder3, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(this.ticket_details_title, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder4, "ofPropertyValuesHolder(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(375L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new RFQ3AA8());
        animatorSet.playTogether(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder3, objectAnimatorOfPropertyValuesHolder2, objectAnimatorOfPropertyValuesHolder4);
        animatorSet.start();
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_order_details_metro_qr, container, false);
    }

    public final void r3XKhbvb() {
        Bundle bundle = new Bundle();
        CJROrderSummary orderSummary = xdu68().getOrderSummary();
        String id2 = orderSummary != null ? orderSummary.getId() : null;
        CJROrderedCart cJROrderedCartZnIff = xdu68().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (id2 != null) {
            bundle.putString("order_id", id2);
        }
        bundle.putSerializable(p497q7.SFMiYa.CART_ITEM, cJROrderedCartZnIff);
        if (getContext() != null) {
            Fragment fragmentInstantiate = Fragment.instantiate(requireContext(), Yl.AAnYcst.class.getName(), bundle);
            Intrinsics.checkNotNullExpressionValue(fragmentInstantiate, "instantiate(...)");
            View view = getView();
            FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(VVpVRy.container_frame) : null;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            String name = Yl.AAnYcst.class.getName();
            if (getChildFragmentManager().iQPti(name) == null) {
                getChildFragmentManager().rtsRj().n84TFkA9(VVpVRy.container_frame, fragmentInstantiate, name).qLLw0g();
            }
            Yl.AAnYcst aAnYcst = fragmentInstantiate instanceof Yl.AAnYcst ? (Yl.AAnYcst) fragmentInstantiate : null;
            if (aAnYcst != null) {
                aAnYcst.zQo6G(new AAnYcst());
            }
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void y2LsG(View view, Bundle savedInstanceState) {
        FrameLayout lyt_actions;
        CJRAttributes attributes;
        String payTypeDisplayLabel;
        Intrinsics.checkNotNullParameter(view, "view");
        CJROrderedCart cJROrderedCartZnIff = xdu68().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (xdu68().getIsFromPostPaymentScreen() && xdu68().cSo0B()) {
            cHqesYC();
        }
        zHXKq7((ImageView) view.findViewById(VVpVRy.operator_logo));
        iQdQxA((TextView) view.findViewById(VVpVRy.operator_name));
        ujRx4Hw0((TextView) view.findViewById(VVpVRy.recharge_number));
        wfoNLtWI((TextView) view.findViewById(VVpVRy.operator_message));
        this.operatorType = (TextView) view.findViewById(VVpVRy.operator_type);
        this.ticket_details_title = (TextView) view.findViewById(VVpVRy.ticket_details_title);
        bbm3Ae8Q((TextView) view.findViewById(VVpVRy.smart_card_title));
        egPsQi((TextView) view.findViewById(VVpVRy.recharge_order_id));
        eLTtT((TextView) view.findViewById(VVpVRy.recharge_order_time));
        k5jtefQd((ImageView) view.findViewById(VVpVRy.divider_order_id));
        oTNo2((Group) view.findViewById(VVpVRy.group_operator_message));
        this.group_ticket_details = (Group) view.findViewById(VVpVRy.group_ticket_details);
        dtqdTx((FrameLayout) view.findViewById(VVpVRy.lyt_actions));
        aDAs2Wj((TextView) view.findViewById(VVpVRy.next));
        b2Rm3GCi((CJRRechargeLottieAnimationView) view.findViewById(VVpVRy.recharging_avm_anim));
        rVUZ0kT(view.findViewById(VVpVRy.bg_operator_logo));
        TextView operatorName = getOperatorName();
        if (operatorName != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu68 = xdu68();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            operatorName.setText(cJROrderSummaryViewModelXdu68.sxIF4R1(contextRequireContext));
        }
        CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
        if (productDetail == null || (attributes = productDetail.getAttributes()) == null || (payTypeDisplayLabel = attributes.getPayTypeDisplayLabel()) == null) {
            TextView textView = this.operatorType;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = this.operatorType;
            if (textView2 != null) {
                textView2.setText(payTypeDisplayLabel);
            }
        }
        TextView rechargeOrderId = getRechargeOrderId();
        if (rechargeOrderId != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu69 = xdu68();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            rechargeOrderId.setText(cJROrderSummaryViewModelXdu69.oZ7qYn(contextRequireContext2));
        }
        ImageView divider_order_id = getDivider_order_id();
        if (divider_order_id != null) {
            ExtensionsKt.eszJ2B0a(divider_order_id);
        }
        TextView rechargeOrderTime = getRechargeOrderTime();
        if (rechargeOrderTime != null) {
            ExtensionsKt.eszJ2B0a(rechargeOrderTime);
        }
        if (getParentFragment() != null && (getParentFragment() instanceof p298jm.RFQ3AA8)) {
            CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu610 = xdu68();
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            l67YuttP(CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext3, 2, 3, cJROrderedCartZnIff, cJROrderSummaryViewModelXdu610, (p298jm.RFQ3AA8) parentFragment, false, false, 192, null));
            if (getItemActionsView() != null && (lyt_actions = getLyt_actions()) != null) {
                lyt_actions.addView(getItemActionsView());
            }
        }
        r3XKhbvb();
        nixfT0(true);
        aIDER();
        String strYxejkub = xdu68().yxejkub(cJROrderedCartZnIff);
        if (TextUtils.isEmpty(strYxejkub)) {
            Fragment parentFragment2 = getParentFragment();
            if (parentFragment2 != null) {
                parentFragment2.startPostponedEnterTransition();
                return;
            }
            return;
        }
        try {
            ImageView operatorLogoView = getOperatorLogoView();
            if (operatorLogoView != null) {
                ExtensionsKt.dUI84(operatorLogoView, strYxejkub, JQAVH.color_909090, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL, new MY3jR());
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            Fragment parentFragment3 = getParentFragment();
            if (parentFragment3 != null) {
                parentFragment3.startPostponedEnterTransition();
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }
}
