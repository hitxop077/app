package p237hm;

import B7.LNd998w;
import B7.RFQ3AA8;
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
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.BgOcqi;
import com.airbnb.lottie.HicDZW;
import com.airbnb.lottie.YcaGN;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.CJROSMetroSmartCard;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.paytm.recharge.widgets.widget.CJRRechargeLottieAnimationView;
import net.one97.storefront.utils.SFConstants;
import p298jm.SFMiYa;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001c\u0010\u0007J\u000f\u0010\u001d\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001d\u0010\u0007J\u001b\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010\u0007R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0018\u0010+\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lhm/AXWzg4r;", "Lnet/one97/paytm/recharge/ordersummary/fragment/FJRMobileOrderDetailsFragment;", "Ljm/SFMiYa;", "Lcom/airbnb/lottie/YcaGN;", "", "Lcom/airbnb/lottie/BgOcqi;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "y2LsG", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/airbnb/lottie/HicDZW;", "composition", "nuVNgEgU", "(Lcom/airbnb/lottie/HicDZW;)V", "result", "eeNMl", "(Ljava/lang/Throwable;)V", "aIDER", "kNsovV", "", "", "getSharedElementMap", "()Ljava/util/Map;", "r3XKhbvb", "", "tEbMphw", "Z", "shouldShowAVM", "vzUOf", "lottieAnimError", "tsE7SX", "Ljava/lang/String;", "lottieAnimUrl", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AXWzg4r extends FJRMobileOrderDetailsFragment implements SFMiYa, YcaGN, BgOcqi {

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean shouldShowAVM;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String lottieAnimUrl;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public boolean lottieAnimError;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            TextView rechargeOrderId = AXWzg4r.this.getRechargeOrderId();
            if (rechargeOrderId != null) {
                rechargeOrderId.setVisibility(0);
            }
            if (AXWzg4r.this.getHasPostActionMsg()) {
                Group group_operator_message = AXWzg4r.this.getGroup_operator_message();
                if (group_operator_message != null) {
                    group_operator_message.setVisibility(0);
                }
                TextView smart_card_title = AXWzg4r.this.getSmart_card_title();
                if (smart_card_title != null) {
                    smart_card_title.setVisibility(0);
                }
                AXWzg4r.this.r3XKhbvb();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public MY3jR() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            Fragment parentFragment = AXWzg4r.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Fragment parentFragment = AXWzg4r.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void aIDER() {
        TextView rechargeOrderId = getRechargeOrderId();
        if (rechargeOrderId != null) {
            rechargeOrderId.setVisibility(0);
        }
        if (getHasPostActionMsg()) {
            Group group_operator_message = getGroup_operator_message();
            if (group_operator_message != null) {
                group_operator_message.setVisibility(0);
            }
            r3XKhbvb();
        }
    }

    @Override // com.airbnb.lottie.YcaGN
    /* JADX INFO: renamed from: eeNMl, reason: merged with bridge method [inline-methods] */
    public void onResult(Throwable result) {
        this.shouldShowAVM = false;
        this.lottieAnimError = true;
        r3XKhbvb();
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
        if (this.shouldShowAVM) {
            if (getNext() != null) {
                TextView next = getNext();
                Intrinsics.checkNotNull(next);
                String strCeTXybVl8 = B7egvu.ceTXybVl(next);
                if (strCeTXybVl8 != null) {
                    TextView next2 = getNext();
                    Intrinsics.checkNotNull(next2);
                    map.put(strCeTXybVl8, next2);
                }
            }
            if (getRecharging_avm_anim() != null) {
                CJRRechargeLottieAnimationView recharging_avm_anim = getRecharging_avm_anim();
                Intrinsics.checkNotNull(recharging_avm_anim);
                String strCeTXybVl9 = B7egvu.ceTXybVl(recharging_avm_anim);
                if (strCeTXybVl9 != null) {
                    CJRRechargeLottieAnimationView recharging_avm_anim2 = getRecharging_avm_anim();
                    Intrinsics.checkNotNull(recharging_avm_anim2);
                    map.put(strCeTXybVl9, recharging_avm_anim2);
                }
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
        CJRRechargeLottieAnimationView recharging_avm_anim = getRecharging_avm_anim();
        if (recharging_avm_anim != null) {
            recharging_avm_anim.cancelAnimation();
        }
        TextView rechargeOrderId = getRechargeOrderId();
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(rechargeOrderId, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(getDivider_order_id(), PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(getRechargeOrderTime(), PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder3, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(getSmart_card_title(), PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder4, "ofPropertyValuesHolder(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(375L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new AAnYcst());
        animatorSet.playTogether(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder3, objectAnimatorOfPropertyValuesHolder2, objectAnimatorOfPropertyValuesHolder4);
        animatorSet.start();
    }

    @Override // com.airbnb.lottie.BgOcqi
    public void nuVNgEgU(HicDZW composition) {
        View viewFindViewById;
        View viewFindViewById2;
        this.shouldShowAVM = true;
        View view = getView();
        Group group = view != null ? (Group) view.findViewById(VVpVRy.group_operator_message) : null;
        if (group != null) {
            group.setReferencedIds(new int[]{VVpVRy.smart_card_title, VVpVRy.operator_message, VVpVRy.next, VVpVRy.recharging_avm_anim});
        }
        View view2 = getView();
        if (view2 != null && (viewFindViewById2 = view2.findViewById(VVpVRy.next)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        View view3 = getView();
        if (view3 != null && (viewFindViewById = view3.findViewById(VVpVRy.recharging_avm_anim)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (getView() instanceof ConstraintLayout) {
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
            View view4 = getView();
            Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            rfq3aa8.mTWLV((ConstraintLayout) view4);
            int i10 = VVpVRy.operator_message;
            rfq3aa8.akPTh9t(i10, 3, Lx1jI.bsO5Vo(8));
            rfq3aa8.rtsRj(i10, 2, VVpVRy.recharging_avm_anim, 1);
            View view5 = getView();
            Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            rfq3aa8.rjljd6i((ConstraintLayout) view5);
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_order_details_metro_smart_card, container, false);
    }

    public final void r3XKhbvb() {
        View viewFindViewById;
        View viewFindViewById2;
        if (!this.shouldShowAVM) {
            View view = getView();
            Group group = view != null ? (Group) view.findViewById(VVpVRy.group_operator_message) : null;
            if (group != null) {
                group.setReferencedIds(new int[]{VVpVRy.smart_card_title, VVpVRy.operator_message});
            }
            View view2 = getView();
            if (view2 != null && (viewFindViewById2 = view2.findViewById(VVpVRy.next)) != null) {
                viewFindViewById2.setVisibility(8);
            }
            View view3 = getView();
            if (view3 != null && (viewFindViewById = view3.findViewById(VVpVRy.recharging_avm_anim)) != null) {
                viewFindViewById.setVisibility(8);
            }
            if (getView() instanceof ConstraintLayout) {
                androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
                View view4 = getView();
                Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                rfq3aa8.mTWLV((ConstraintLayout) view4);
                int i10 = VVpVRy.operator_message;
                rfq3aa8.akPTh9t(i10, 3, Lx1jI.bsO5Vo(16));
                rfq3aa8.rtsRj(i10, 2, 0, 2);
                View view5 = getView();
                Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                rfq3aa8.rjljd6i((ConstraintLayout) view5);
            }
        }
        CJRRechargeLottieAnimationView recharging_avm_anim = getRecharging_avm_anim();
        if (recharging_avm_anim != null) {
            recharging_avm_anim.cancelAnimation();
        }
        if (this.lottieAnimError || TextUtils.isEmpty(this.lottieAnimUrl)) {
            return;
        }
        CJRRechargeLottieAnimationView recharging_avm_anim2 = getRecharging_avm_anim();
        if (recharging_avm_anim2 != null) {
            recharging_avm_anim2.addLottieOnCompositionLoadedListener(this);
        }
        CJRRechargeLottieAnimationView recharging_avm_anim3 = getRecharging_avm_anim();
        if (recharging_avm_anim3 != null) {
            recharging_avm_anim3.setFailureListener(this);
        }
        CJRRechargeLottieAnimationView recharging_avm_anim4 = getRecharging_avm_anim();
        if (recharging_avm_anim4 != null) {
            recharging_avm_anim4.setAnimationFromUrl(this.lottieAnimUrl);
        }
        CJRRechargeLottieAnimationView recharging_avm_anim5 = getRecharging_avm_anim();
        if (recharging_avm_anim5 != null) {
            recharging_avm_anim5.playAnimation();
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void y2LsG(View view, Bundle savedInstanceState) {
        CJROSActionResponseV2 itemLevelActions;
        FrameLayout lyt_actions;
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
        bbm3Ae8Q((TextView) view.findViewById(VVpVRy.smart_card_title));
        egPsQi((TextView) view.findViewById(VVpVRy.recharge_order_id));
        eLTtT((TextView) view.findViewById(VVpVRy.recharge_order_time));
        k5jtefQd((ImageView) view.findViewById(VVpVRy.divider_order_id));
        oTNo2((Group) view.findViewById(VVpVRy.group_operator_message));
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
        String string = getString(Gyx10a.v8_os_smart_card_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (TextUtils.isEmpty(string)) {
            TextView textView = getQ7.SFMiYa.FAV_RECHARGE_NUMBER java.lang.String();
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = getQ7.SFMiYa.FAV_RECHARGE_NUMBER java.lang.String();
            if (textView2 != null) {
                textView2.setText(string);
            }
        }
        TextView rechargeOrderId = getRechargeOrderId();
        if (rechargeOrderId != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu69 = xdu68();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            rechargeOrderId.setText(cJROrderSummaryViewModelXdu69.oZ7qYn(contextRequireContext2));
        }
        TextView rechargeOrderTime = getRechargeOrderTime();
        if (rechargeOrderTime != null) {
            ExtensionsKt.eszJ2B0a(rechargeOrderTime);
        }
        ImageView divider_order_id = getDivider_order_id();
        if (divider_order_id != null) {
            ExtensionsKt.eszJ2B0a(divider_order_id);
        }
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) xdu68().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff.getId()));
        CJROrderSummaryViewModel cJROrderSummaryViewModelXdu610 = xdu68();
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        SpannableString spannableStringD3penA = cJROrderSummaryViewModelXdu610.d3penA(contextRequireContext3, cJROSActionResponseV2);
        if (!TextUtils.isEmpty(spannableStringD3penA)) {
            verQq(true);
            TextView operatorMessage = getOperatorMessage();
            if (operatorMessage != null) {
                operatorMessage.setText(spannableStringD3penA);
            }
            TextView operatorMessage2 = getOperatorMessage();
            if (operatorMessage2 != null) {
                operatorMessage2.setVisibility(0);
            }
            Group group_operator_message = getGroup_operator_message();
            if (group_operator_message != null) {
                group_operator_message.setVisibility(0);
            }
        }
        if (getParentFragment() != null && (getParentFragment() instanceof p298jm.RFQ3AA8)) {
            CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu611 = xdu68();
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            l67YuttP(CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext4, 2, 3, cJROrderedCartZnIff, cJROrderSummaryViewModelXdu611, (p298jm.RFQ3AA8) parentFragment, false, false, 192, null));
            if (getItemActionsView() != null && (lyt_actions = getLyt_actions()) != null) {
                lyt_actions.addView(getItemActionsView());
            }
        }
        CJROSMetroSmartCard metroSmartCard = (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null) ? null : itemLevelActions.getMetroSmartCard();
        if (metroSmartCard != null && URLUtil.isValidUrl(metroSmartCard.getAvmUrl()) && (metroSmartCard.getVisibility() == 2 || metroSmartCard.getVisibility() == 3)) {
            this.lottieAnimUrl = metroSmartCard.getAvmUrl();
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
                ExtensionsKt.dUI84(operatorLogoView, strYxejkub, JQAVH.color_909090, (int) getResources().getDimension(net.one97.paytm.recharge.Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL, new MY3jR());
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
