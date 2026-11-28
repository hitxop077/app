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
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import androidx.transition.Transition;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.JQAVH;
import net.one97.paytm.recharge.common.widget.CJRAmountView;
import net.one97.paytm.recharge.common.widget.CJROperatorContactDetailsWidget;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.storefront.utils.SFConstants;
import p206gm.Lx1jI;
import p298jm.Bv3FS;
import p298jm.SFMiYa;
import p360lm.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010#R\u0018\u0010/\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lhm/N1vNRFSd;", "Lnet/one97/paytm/recharge/ordersummary/fragment/FJRMobileOrderDetailsFragment;", "Ljm/SFMiYa;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "y2LsG", "(Landroid/view/View;Landroid/os/Bundle;)V", "cHqesYC", "aIDER", "kNsovV", "", "", "getSharedElementMap", "()Ljava/util/Map;", "v", "onClick", "(Landroid/view/View;)V", "", "tEbMphw", "Z", "hasHelpPaymentNotShowing", "Landroid/widget/TextView;", "vzUOf", "Landroid/widget/TextView;", "helpPaymentNotShowing", "tsE7SX", "turnAroundTimeMessage", "Lnet/one97/paytm/recharge/common/widget/CJROperatorContactDetailsWidget;", "rNBr2J6", "Lnet/one97/paytm/recharge/common/widget/CJROperatorContactDetailsWidget;", "operatorDetails", "gWHlGdCk", "title_amount_paid", "mmRtg", "Landroid/view/View;", "divider", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class N1vNRFSd extends FJRMobileOrderDetailsFragment implements SFMiYa, View.OnClickListener {

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public TextView title_amount_paid;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public View divider;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public CJROperatorContactDetailsWidget operatorDetails;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean hasHelpPaymentNotShowing;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public TextView turnAroundTimeMessage;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public TextView helpPaymentNotShowing;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            Fragment parentFragment = N1vNRFSd.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Fragment parentFragment = N1vNRFSd.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.transition.AAnYcst {
        public MY3jR() {
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            CJRRechargeUtilities.INSTANCE.debugLog("onTransitionStart startPostInflate " + N1vNRFSd.class.getName());
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            CJRRechargeUtilities.INSTANCE.debugLog("onTransitionEnd " + N1vNRFSd.class.getName());
            N1vNRFSd.this.nixfT0(true);
            if (N1vNRFSd.this.getRechargeOrderId() != null) {
                N1vNRFSd.this.kNsovV();
            } else {
                N1vNRFSd.this.aIDER();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AnimatorListenerAdapter {
        public RFQ3AA8() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            TextView textView;
            Intrinsics.checkNotNullParameter(animation, "animation");
            TextView rechargeOrderId = N1vNRFSd.this.getRechargeOrderId();
            if (rechargeOrderId != null) {
                rechargeOrderId.setVisibility(0);
            }
            TextView rechargeOrderTime = N1vNRFSd.this.getRechargeOrderTime();
            if (rechargeOrderTime != null) {
                rechargeOrderTime.setVisibility(0);
            }
            TextView textView2 = N1vNRFSd.this.title_amount_paid;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            ImageView divider_order_id = N1vNRFSd.this.getDivider_order_id();
            if (divider_order_id != null) {
                divider_order_id.setVisibility(0);
            }
            CJRAmountView amountPaid = N1vNRFSd.this.getAmountPaid();
            if (amountPaid != null) {
                amountPaid.setVisibility(0);
            }
            View view = N1vNRFSd.this.divider;
            if (view != null) {
                view.setVisibility(0);
            }
            if (!N1vNRFSd.this.hasHelpPaymentNotShowing || (textView = N1vNRFSd.this.helpPaymentNotShowing) == null) {
                return;
            }
            textView.setVisibility(0);
        }
    }

    public static final Unit l9JoL(N1vNRFSd n1vNRFSd) {
        Bv3FS.MY3jR.eszJ2B0a(n1vNRFSd.xdu68(), GU39Hcg.xINpNt2d.eszJ2B0a(), null, null, null, 14, null);
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void aIDER() {
        TextView textView;
        TextView rechargeOrderId = getRechargeOrderId();
        if (rechargeOrderId != null) {
            rechargeOrderId.setVisibility(0);
        }
        TextView rechargeOrderTime = getRechargeOrderTime();
        if (rechargeOrderTime != null) {
            rechargeOrderTime.setVisibility(0);
        }
        TextView textView2 = this.title_amount_paid;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        ImageView divider_order_id = getDivider_order_id();
        if (divider_order_id != null) {
            divider_order_id.setVisibility(0);
        }
        CJRAmountView amountPaid = getAmountPaid();
        if (amountPaid != null) {
            amountPaid.setVisibility(0);
        }
        View view = this.divider;
        if (view != null) {
            view.setVisibility(0);
        }
        if (!this.hasHelpPaymentNotShowing || (textView = this.helpPaymentNotShowing) == null) {
            return;
        }
        textView.setVisibility(0);
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void cHqesYC() {
        Fragment parentFragment = getParentFragment();
        Object sharedElementEnterTransition = parentFragment != null ? parentFragment.getSharedElementEnterTransition() : null;
        Transition transition = sharedElementEnterTransition instanceof Transition ? (Transition) sharedElementEnterTransition : null;
        if (transition != null) {
            transition.eLbhX59K(new MY3jR());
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
        if (getQ7.SFMiYa.FAV_RECHARGE_NUMBER java.lang.String() != null) {
            TextView textView = getQ7.SFMiYa.FAV_RECHARGE_NUMBER java.lang.String();
            Intrinsics.checkNotNull(textView);
            String strCeTXybVl3 = B7egvu.ceTXybVl(textView);
            if (strCeTXybVl3 != null) {
                TextView textView2 = getQ7.SFMiYa.FAV_RECHARGE_NUMBER java.lang.String();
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
        if (getOperatorMessage() != null) {
            TextView operatorMessage = getOperatorMessage();
            Intrinsics.checkNotNull(operatorMessage);
            String strCeTXybVl6 = B7egvu.ceTXybVl(operatorMessage);
            if (strCeTXybVl6 != null) {
                TextView operatorMessage2 = getOperatorMessage();
                Intrinsics.checkNotNull(operatorMessage2);
                map.put(strCeTXybVl6, operatorMessage2);
            }
        }
        if (getBg_operator_logo() != null) {
            View bg_operator_logo = getBg_operator_logo();
            Intrinsics.checkNotNull(bg_operator_logo);
            String strCeTXybVl7 = B7egvu.ceTXybVl(bg_operator_logo);
            if (strCeTXybVl7 != null) {
                View bg_operator_logo2 = getBg_operator_logo();
                Intrinsics.checkNotNull(bg_operator_logo2);
                map.put(strCeTXybVl7, bg_operator_logo2);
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
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(getRechargeOrderTime(), PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(this.title_amount_paid, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder3, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(getAmountPaid(), PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder4, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder5 = ObjectAnimator.ofPropertyValuesHolder(this.helpPaymentNotShowing, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder5, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder6 = ObjectAnimator.ofPropertyValuesHolder(getDivider_order_id(), PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder6, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder7 = ObjectAnimator.ofPropertyValuesHolder(this.divider, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder7, "ofPropertyValuesHolder(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(375L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new RFQ3AA8());
        animatorSet.playTogether(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2, objectAnimatorOfPropertyValuesHolder3, objectAnimatorOfPropertyValuesHolder4, objectAnimatorOfPropertyValuesHolder5, objectAnimatorOfPropertyValuesHolder7, objectAnimatorOfPropertyValuesHolder6);
        animatorSet.start();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Object tag = v10 != null ? v10.getTag() : null;
        if (tag instanceof Pair) {
            Pair pair = (Pair) tag;
            if (Intrinsics.areEqual(pair.getFirst(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_PAYMENT_NOT_SHOWING())) {
                CJROrderSummaryViewModel cJROrderSummaryViewModelXdu68 = xdu68();
                GU39Hcg.MY3jR mY3jR = GU39Hcg.xINpNt2d;
                Bv3FS.MY3jR.eszJ2B0a(cJROrderSummaryViewModelXdu68, mY3jR.zPJpxWz(), null, null, null, 14, null);
                Object second = pair.getSecond();
                Intrinsics.checkNotNull(second, "null cannot be cast to non-null type net.one97.paytm.recharge.model.CJROSActionItemV2");
                Lx1jI.Companion companion = Lx1jI.INSTANCE;
                String string = getString(Gyx10a.v8_os_help_cc_payment_not_showing);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                companion.eszJ2B0a(string, getString(Gyx10a.okay_got_it), null, CollectionsKt.listOf((Object[]) new String[]{getString(Gyx10a.v8_os_help_cc_payment_not_showing_msg_1), getString(Gyx10a.v8_os_help_cc_payment_not_showing_msg_2)})).oBgel(mY3jR.qLLw0g()).tGEOvI2(xdu68()).show(getChildFragmentManager(), p206gm.GU39Hcg.class.getSimpleName());
            }
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_order_details_credit_card, container, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void y2LsG(View view, Bundle savedInstanceState) {
        FrameLayout lyt_actions;
        CJROSActionResponseV2 itemLevelActions;
        List<CJROSActionItemV2> actions;
        CJROSActionResponseV2 itemLevelActions2;
        CJROSActionResponseV2 itemLevelActions3;
        Intrinsics.checkNotNullParameter(view, "view");
        CJROrderedCart cJROrderedCartZnIff = xdu68().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (xdu68().getIsFromPostPaymentScreen() && xdu68().cSo0B()) {
            cHqesYC();
        }
        bPMWP((CJRAmountView) view.findViewById(VVpVRy.amount_paid));
        zHXKq7((ImageView) view.findViewById(VVpVRy.operator_logo));
        iQdQxA((TextView) view.findViewById(VVpVRy.operator_name));
        ujRx4Hw0((TextView) view.findViewById(VVpVRy.recharge_number));
        wfoNLtWI((TextView) view.findViewById(VVpVRy.operator_message));
        egPsQi((TextView) view.findViewById(VVpVRy.recharge_order_id));
        eLTtT((TextView) view.findViewById(VVpVRy.recharge_order_time));
        this.helpPaymentNotShowing = (TextView) view.findViewById(VVpVRy.help_payment_not_showing);
        this.turnAroundTimeMessage = (TextView) view.findViewById(VVpVRy.turnaround_time);
        this.operatorDetails = (CJROperatorContactDetailsWidget) view.findViewById(VVpVRy.operator_helpline_details);
        this.title_amount_paid = (TextView) view.findViewById(VVpVRy.title_amount_paid);
        this.divider = view.findViewById(VVpVRy.divider);
        CJRAmountView amountPaid = getAmountPaid();
        if (amountPaid != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu68 = xdu68();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            amountPaid.setText((CharSequence) cJROrderSummaryViewModelXdu68.zPJpxWz(contextRequireContext, cJROrderedCartZnIff));
        }
        TextView operatorName = getOperatorName();
        if (operatorName != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu69 = xdu68();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            operatorName.setText(cJROrderSummaryViewModelXdu69.sxIF4R1(contextRequireContext2));
        }
        TextView textView = getQ7.SFMiYa.FAV_RECHARGE_NUMBER java.lang.String();
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu610 = xdu68();
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            textView.setText(cJROrderSummaryViewModelXdu610.oZuW0(contextRequireContext3));
        }
        TextView rechargeOrderId = getRechargeOrderId();
        if (rechargeOrderId != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu611 = xdu68();
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            rechargeOrderId.setText(cJROrderSummaryViewModelXdu611.oZ7qYn(contextRequireContext4));
        }
        TextView rechargeOrderTime = getRechargeOrderTime();
        if (rechargeOrderTime != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu612 = xdu68();
            Context contextRequireContext5 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
            rechargeOrderTime.setText(cJROrderSummaryViewModelXdu612.hFmLjv(contextRequireContext5));
        }
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) xdu68().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff.getId()));
        CJROrderSummaryViewModel cJROrderSummaryViewModelXdu613 = xdu68();
        Context contextRequireContext6 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
        SpannableString spannableStringD3penA = cJROrderSummaryViewModelXdu613.d3penA(contextRequireContext6, cJROSActionResponseV2);
        if (!TextUtils.isEmpty(spannableStringD3penA)) {
            TextView operatorMessage = getOperatorMessage();
            if (operatorMessage != null) {
                operatorMessage.setText(spannableStringD3penA);
            }
            TextView operatorMessage2 = getOperatorMessage();
            if (operatorMessage2 != null) {
                operatorMessage2.setVisibility(0);
            }
        }
        CJROSActionItemV2 cJROSActionItemV2 = null;
        Object obj = null;
        cJROSActionItemV2 = null;
        cJROSActionItemV2 = null;
        String turnAroundTimeMessage = (cJROSActionResponseV2 == null || (itemLevelActions3 = cJROSActionResponseV2.getItemLevelActions()) == null) ? null : itemLevelActions3.getTurnAroundTimeMessage();
        if (!TextUtils.isEmpty(turnAroundTimeMessage)) {
            TextView textView2 = this.turnAroundTimeMessage;
            if (textView2 != null) {
                textView2.setText(turnAroundTimeMessage);
            }
            TextView textView3 = this.turnAroundTimeMessage;
            if (textView3 != null) {
                ExtensionsKt.qLLw0g(textView3);
            }
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu614 = xdu68();
            GU39Hcg.MY3jR mY3jR = GU39Hcg.xINpNt2d;
            Bv3FS.MY3jR.eszJ2B0a(cJROrderSummaryViewModelXdu614, mY3jR.rJCQt16(), mY3jR.eImdmIyv(), null, null, 12, null);
        }
        String operatorContactMessage = (cJROSActionResponseV2 == null || (itemLevelActions2 = cJROSActionResponseV2.getItemLevelActions()) == null) ? null : itemLevelActions2.getOperatorContactMessage();
        if (JQAVH.aXYSYCVY(operatorContactMessage)) {
            CJROperatorContactDetailsWidget cJROperatorContactDetailsWidget = this.operatorDetails;
            if (cJROperatorContactDetailsWidget != null) {
                cJROperatorContactDetailsWidget.setOperatorContactDetailsMessage(operatorContactMessage);
            }
            CJROperatorContactDetailsWidget cJROperatorContactDetailsWidget2 = this.operatorDetails;
            if (cJROperatorContactDetailsWidget2 != null) {
                cJROperatorContactDetailsWidget2.setLinkClickListener(new Function0() { // from class: hm.LNd998w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return N1vNRFSd.l9JoL(this.njNibPNp);
                    }
                });
            }
            CJROperatorContactDetailsWidget cJROperatorContactDetailsWidget3 = this.operatorDetails;
            if (cJROperatorContactDetailsWidget3 != null) {
                ExtensionsKt.qLLw0g(cJROperatorContactDetailsWidget3);
            }
        }
        if (cJROSActionResponseV2 != null && (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) != null && (actions = itemLevelActions.getActions()) != null) {
            for (Object obj2 : actions) {
                CJROSActionItemV2 cJROSActionItemV3 = (CJROSActionItemV2) obj2;
                if (StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_PAYMENT_NOT_SHOWING(), cJROSActionItemV3.getmType(), true) && (cJROSActionItemV3.getVisibility() == 2 || cJROSActionItemV3.getVisibility() == 3)) {
                    obj = obj2;
                    break;
                }
            }
            cJROSActionItemV2 = (CJROSActionItemV2) obj;
        }
        if (cJROSActionItemV2 != null) {
            TextView textView4 = this.helpPaymentNotShowing;
            if (textView4 != null) {
                textView4.setTag(new Pair(cJROSActionItemV2.getmType(), cJROSActionItemV2));
            }
            TextView textView5 = this.helpPaymentNotShowing;
            if (textView5 != null) {
                textView5.setOnClickListener(this);
            }
            TextView textView6 = this.helpPaymentNotShowing;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            this.hasHelpPaymentNotShowing = true;
        }
        if (getParentFragment() != null && (getParentFragment() instanceof p298jm.RFQ3AA8)) {
            CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
            Context contextRequireContext7 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu615 = xdu68();
            Fragment parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            l67YuttP(CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext7, 2, 3, cJROrderedCartZnIff, cJROrderSummaryViewModelXdu615, (p298jm.RFQ3AA8) parentFragment, false, false, 192, null));
            if (getItemActionsView() != null && (lyt_actions = getLyt_actions()) != null) {
                lyt_actions.addView(getItemActionsView());
            }
        }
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
                ExtensionsKt.dUI84(operatorLogoView, strYxejkub, net.one97.paytm.recharge.JQAVH.color_909090, (int) getResources().getDimension(net.one97.paytm.recharge.Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL, new AAnYcst());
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
