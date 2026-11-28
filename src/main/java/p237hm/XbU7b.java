package p237hm;

import B7.LNd998w;
import Ml.RFQ3AA8;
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
import androidx.constraintlayout.widget.Group;
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.widget.CJRAmountView;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.paytm.recharge.widgets.widget.CJRRechargeLottieAnimationView;
import net.one97.storefront.utils.SFConstants;
import p267im.GU39Hcg;
import p298jm.SFMiYa;
import p360lm.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0011H\u0014¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0011H\u0014¢\u0006\u0004\b%\u0010\u0006J\u001b\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\r0&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010\u0006R\"\u00102\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109RN\u0010D\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0<\u0018\u00010;j\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0<\u0018\u0001`=8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lhm/XbU7b;", "Lnet/one97/paytm/recharge/ordersummary/fragment/FJRMobileOrderDetailsFragment;", "Ljm/SFMiYa;", "LMl/RFQ3AA8;", "Lim/GU39Hcg;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "y2LsG", "(Landroid/view/View;Landroid/os/Bundle;)V", "parent", "", "viewType", "r3XKhbvb", "(Landroid/view/ViewGroup;I)Lim/GU39Hcg;", "holder", "position", "eeNMl", "(Lim/GU39Hcg;I)V", "getItemCount", "()I", "", "getItemId", "(I)J", "getItemViewType", "(I)I", "aIDER", "kNsovV", "", "", "getSharedElementMap", "()Ljava/util/Map;", "onStart", "", "tEbMphw", "Z", "getShowOnlyItemDetails", "()Z", "setShowOnlyItemDetails", "(Z)V", "showOnlyItemDetails", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "vzUOf", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "yuVF0a", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "hKDYFgjB", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "orderedItem", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", "tsE7SX", "Ljava/util/ArrayList;", "getMeterCodes", "()Ljava/util/ArrayList;", "setMeterCodes", "(Ljava/util/ArrayList;)V", "meterCodes", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XbU7b extends FJRMobileOrderDetailsFragment implements SFMiYa, RFQ3AA8 {

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean showOnlyItemDetails;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public ArrayList meterCodes;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public CJROrderedCart orderedItem;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            TextView rechargeOrderId = XbU7b.this.getRechargeOrderId();
            if (rechargeOrderId != null) {
                rechargeOrderId.setVisibility(0);
            }
            TextView rechargeOrderTime = XbU7b.this.getRechargeOrderTime();
            if (rechargeOrderTime != null) {
                rechargeOrderTime.setVisibility(0);
            }
            ImageView divider_order_id = XbU7b.this.getDivider_order_id();
            if (divider_order_id != null) {
                divider_order_id.setVisibility(0);
            }
            if (XbU7b.this.getHasPostActionMsg()) {
                View recharge_divider = XbU7b.this.getRecharge_divider();
                if (recharge_divider != null) {
                    recharge_divider.setVisibility(0);
                }
                TextView operatorMessage = XbU7b.this.getOperatorMessage();
                if (operatorMessage != null) {
                    operatorMessage.setVisibility(0);
                }
                Group group_operator_message = XbU7b.this.getGroup_operator_message();
                if (group_operator_message != null) {
                    group_operator_message.setVisibility(0);
                }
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
            Fragment parentFragment = XbU7b.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Fragment parentFragment = XbU7b.this.getParentFragment();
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
        TextView rechargeOrderTime = getRechargeOrderTime();
        if (rechargeOrderTime != null) {
            rechargeOrderTime.setVisibility(0);
        }
        ImageView divider_order_id = getDivider_order_id();
        if (divider_order_id != null) {
            divider_order_id.setVisibility(0);
        }
        if (getHasPostActionMsg()) {
            View recharge_divider = getRecharge_divider();
            if (recharge_divider != null) {
                recharge_divider.setVisibility(0);
            }
            TextView operatorMessage = getOperatorMessage();
            if (operatorMessage != null) {
                operatorMessage.setVisibility(0);
            }
            Group group_operator_message = getGroup_operator_message();
            if (group_operator_message != null) {
                group_operator_message.setVisibility(0);
            }
        }
    }

    @Override // Ml.RFQ3AA8
    /* JADX INFO: renamed from: eeNMl, reason: merged with bridge method [inline-methods] */
    public void aYNvW(GU39Hcg holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z10 = position == getItemCount() - 1;
        ArrayList arrayList = this.meterCodes;
        Intrinsics.checkNotNull(arrayList);
        String str = (String) ((Pair) arrayList.get(position)).getSecond();
        ArrayList arrayList2 = this.meterCodes;
        Intrinsics.checkNotNull(arrayList2);
        holder.n84TFkA9(str, (String) ((Pair) arrayList2.get(position)).getFirst(), z10);
    }

    @Override // Ml.RFQ3AA8
    public int getItemCount() {
        ArrayList arrayList = this.meterCodes;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // Ml.RFQ3AA8
    public long getItemId(int position) {
        return position;
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment, p298jm.SFMiYa
    public Map getSharedElementMap() {
        String strCeTXybVl;
        String strCeTXybVl2;
        String strCeTXybVl3;
        String strCeTXybVl4;
        String strCeTXybVl5;
        String strCeTXybVl6;
        String strCeTXybVl7;
        String strCeTXybVl8;
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(VVpVRy.operator_logo) : null;
        View view2 = getView();
        View viewFindViewById2 = view2 != null ? view2.findViewById(VVpVRy.operator_name) : null;
        View view3 = getView();
        View viewFindViewById3 = view3 != null ? view3.findViewById(VVpVRy.recharge_number) : null;
        View view4 = getView();
        View viewFindViewById4 = view4 != null ? view4.findViewById(VVpVRy.operator_message) : null;
        View view5 = getView();
        View viewFindViewById5 = view5 != null ? view5.findViewById(VVpVRy.recharge_order_id) : null;
        View view6 = getView();
        View viewFindViewById6 = view6 != null ? view6.findViewById(VVpVRy.recharge_order_time) : null;
        View view7 = getView();
        View viewFindViewById7 = view7 != null ? view7.findViewById(VVpVRy.bg_operator_logo) : null;
        View view8 = getView();
        View viewFindViewById8 = view8 != null ? view8.findViewById(VVpVRy.voucher_code_recycler_view) : null;
        HashMap map = new HashMap(1);
        if (viewFindViewById != null && (strCeTXybVl8 = B7egvu.ceTXybVl(viewFindViewById)) != null) {
            map.put(strCeTXybVl8, viewFindViewById);
        }
        if (viewFindViewById2 != null && (strCeTXybVl7 = B7egvu.ceTXybVl(viewFindViewById2)) != null) {
            map.put(strCeTXybVl7, viewFindViewById2);
        }
        if (viewFindViewById3 != null && (strCeTXybVl6 = B7egvu.ceTXybVl(viewFindViewById3)) != null) {
            map.put(strCeTXybVl6, viewFindViewById3);
        }
        if (viewFindViewById5 != null && (strCeTXybVl5 = B7egvu.ceTXybVl(viewFindViewById5)) != null) {
            map.put(strCeTXybVl5, viewFindViewById5);
        }
        if (viewFindViewById6 != null && (strCeTXybVl4 = B7egvu.ceTXybVl(viewFindViewById6)) != null) {
            map.put(strCeTXybVl4, viewFindViewById6);
        }
        if (viewFindViewById4 != null && (strCeTXybVl3 = B7egvu.ceTXybVl(viewFindViewById4)) != null) {
            map.put(strCeTXybVl3, viewFindViewById4);
        }
        if (viewFindViewById7 != null && (strCeTXybVl2 = B7egvu.ceTXybVl(viewFindViewById7)) != null) {
            map.put(strCeTXybVl2, viewFindViewById7);
        }
        if (viewFindViewById8 != null && (strCeTXybVl = B7egvu.ceTXybVl(viewFindViewById8)) != null) {
            map.put(strCeTXybVl, viewFindViewById8);
        }
        if (getItemActionsView() != null) {
            CJRRechargeItemActionsListView itemActionsView = getItemActionsView();
            Intrinsics.checkNotNull(itemActionsView);
            map.putAll(itemActionsView.getSharedElementMap());
        }
        return map;
    }

    public final void hKDYFgjB(CJROrderedCart cJROrderedCart) {
        Intrinsics.checkNotNullParameter(cJROrderedCart, "<set-?>");
        this.orderedItem = cJROrderedCart;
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
        ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(getRecharge_divider(), PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder4, "ofPropertyValuesHolder(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(375L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new AAnYcst());
        animatorSet.playTogether(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder3, objectAnimatorOfPropertyValuesHolder2, objectAnimatorOfPropertyValuesHolder4);
        animatorSet.start();
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_order_details_electricity, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        CJRRechargeItemActionsListView itemActionsView;
        p269io.reactivex.rxjava3.subjects.RFQ3AA8 disableActionObservable;
        super.onStart();
        ArrayList arrayList = this.meterCodes;
        if ((arrayList != null && (arrayList == null || !arrayList.isEmpty())) || (itemActionsView = getItemActionsView()) == null || (disableActionObservable = itemActionsView.getDisableActionObservable()) == null) {
            return;
        }
        disableActionObservable.onNext(CJROSActionItemV2.INSTANCE.getACTION_TYPE_SHARE_VOUCHER_CODE());
    }

    @Override // Ml.RFQ3AA8
    /* JADX INFO: renamed from: r3XKhbvb, reason: merged with bridge method [inline-methods] */
    public GU39Hcg kbvYIwF(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.voucher_code_recycler_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new GU39Hcg(viewInflate, null);
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void y2LsG(View view, Bundle savedInstanceState) {
        SpannableString spannableStringD3penA;
        FrameLayout lyt_actions;
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        this.showOnlyItemDetails = arguments != null ? arguments.getBoolean("recharge.show.item.details") : false;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || !arguments2.containsKey(p497q7.SFMiYa.EXTRA_INTENT_RECHARGE_ITEM)) {
            CJROrderedCart cJROrderedCartZnIff = xdu68().znIff();
            Intrinsics.checkNotNull(cJROrderedCartZnIff);
            hKDYFgjB(cJROrderedCartZnIff);
        } else {
            Bundle arguments3 = getArguments();
            Serializable serializable = arguments3 != null ? arguments3.getSerializable(p497q7.SFMiYa.EXTRA_INTENT_RECHARGE_ITEM) : null;
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.common.entity.shopping.CJROrderedCart");
            hKDYFgjB((CJROrderedCart) serializable);
        }
        if (!this.showOnlyItemDetails && xdu68().getIsFromPostPaymentScreen() && xdu68().cSo0B()) {
            cHqesYC();
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(VVpVRy.voucher_code_recycler_view);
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
        bPMWP((CJRAmountView) view.findViewById(VVpVRy.amount_paid));
        aDAs2Wj((TextView) view.findViewById(VVpVRy.next));
        b2Rm3GCi((CJRRechargeLottieAnimationView) view.findViewById(VVpVRy.recharging_avm_anim));
        rVUZ0kT(view.findViewById(VVpVRy.bg_operator_logo));
        xUx1Ru(view.findViewById(VVpVRy.recharge_divider));
        if (this.showOnlyItemDetails) {
            TextView operatorName = getOperatorName();
            if (operatorName != null) {
                CJROrderSummaryViewModel cJROrderSummaryViewModelXdu68 = xdu68();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                operatorName.setText(cJROrderSummaryViewModelXdu68.n84TFkA9(contextRequireContext, yuVF0a()));
            }
            TextView rechargeNumber = getRechargeNumber();
            if (rechargeNumber != null) {
                rechargeNumber.setVisibility(8);
            }
            View bg_operator_logo = getBg_operator_logo();
            if (bg_operator_logo != null) {
                bg_operator_logo.setVisibility(8);
            }
            ImageView operatorLogoView = getOperatorLogoView();
            if (operatorLogoView != null) {
                operatorLogoView.setVisibility(8);
            }
            CJRAmountView amountPaid = getAmountPaid();
            if (amountPaid != null) {
                CJROrderSummaryViewModel cJROrderSummaryViewModelXdu69 = xdu68();
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                amountPaid.setText((CharSequence) cJROrderSummaryViewModelXdu69.zPJpxWz(contextRequireContext2, yuVF0a()));
            }
            CJRAmountView amountPaid2 = getAmountPaid();
            if (amountPaid2 != null) {
                amountPaid2.setVisibility(0);
            }
        } else {
            TextView operatorName2 = getOperatorName();
            if (operatorName2 != null) {
                CJROrderSummaryViewModel cJROrderSummaryViewModelXdu610 = xdu68();
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                operatorName2.setText(cJROrderSummaryViewModelXdu610.sxIF4R1(contextRequireContext3));
            }
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu611 = xdu68();
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            String strOZuW0 = cJROrderSummaryViewModelXdu611.oZuW0(contextRequireContext4);
            if (TextUtils.isEmpty(strOZuW0)) {
                TextView rechargeNumber2 = getRechargeNumber();
                if (rechargeNumber2 != null) {
                    rechargeNumber2.setVisibility(8);
                }
            } else {
                TextView rechargeNumber3 = getRechargeNumber();
                if (rechargeNumber3 != null) {
                    rechargeNumber3.setText(strOZuW0);
                }
            }
        }
        TextView rechargeOrderId = getRechargeOrderId();
        if (rechargeOrderId != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu612 = xdu68();
            Context contextRequireContext5 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
            rechargeOrderId.setText(cJROrderSummaryViewModelXdu612.oZ7qYn(contextRequireContext5));
        }
        TextView rechargeOrderTime = getRechargeOrderTime();
        if (rechargeOrderTime != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu613 = xdu68();
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            rechargeOrderTime.setText(cJROrderSummaryViewModelXdu613.hFmLjv(contextRequireContext6));
        }
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) xdu68().getRechargeItemTapActionResMap().get(Long.valueOf(yuVF0a().getId()));
        if (this.showOnlyItemDetails || xdu68().kHUok5hr().size() <= 1) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu614 = xdu68();
            Context contextRequireContext7 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
            spannableStringD3penA = cJROrderSummaryViewModelXdu614.d3penA(contextRequireContext7, cJROSActionResponseV2);
        } else {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu615 = xdu68();
            Context contextRequireContext8 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
            spannableStringD3penA = cJROrderSummaryViewModelXdu615.oyaOvpOs(contextRequireContext8, cJROSActionResponseV2);
        }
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
        }
        if (this.showOnlyItemDetails) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu616 = xdu68();
            Context contextRequireContext9 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext9, "requireContext(...)");
            Pair pairKOOHmYh = cJROrderSummaryViewModelXdu616.kOOHmYh(contextRequireContext9, yuVF0a());
            if (!TextUtils.isEmpty((CharSequence) pairKOOHmYh.getFirst())) {
                ArrayList arrayList = new ArrayList();
                this.meterCodes = arrayList;
                Intrinsics.checkNotNull(arrayList);
                arrayList.add(pairKOOHmYh);
            }
        } else {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu617 = xdu68();
            Context contextRequireContext10 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext10, "requireContext(...)");
            this.meterCodes = cJROrderSummaryViewModelXdu617.uTIfLNK0(contextRequireContext10);
        }
        ArrayList arrayList2 = this.meterCodes;
        if (arrayList2 != null && (!arrayList2.isEmpty())) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(new p115dm.MY3jR(this));
            recyclerView.setVisibility(0);
            if (!this.showOnlyItemDetails && xdu68().kHUok5hr().size() > 1) {
                TextView operatorMessage3 = getOperatorMessage();
                if (operatorMessage3 != null) {
                    operatorMessage3.setVisibility(8);
                }
                verQq(false);
            }
        }
        if (getParentFragment() != null && (getParentFragment() instanceof p298jm.RFQ3AA8)) {
            CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
            Context contextRequireContext11 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext11, "requireContext(...)");
            int i10 = !this.showOnlyItemDetails ? 2 : 1;
            CJROrderedCart cJROrderedCartYuVF0a = yuVF0a();
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu618 = xdu68();
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            l67YuttP(CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext11, i10, 3, cJROrderedCartYuVF0a, cJROrderSummaryViewModelXdu618, (p298jm.RFQ3AA8) parentFragment, !this.showOnlyItemDetails && xdu68().kHUok5hr().size() > 1, false, 128, null));
            if (getItemActionsView() != null && (lyt_actions = getLyt_actions()) != null) {
                lyt_actions.addView(getItemActionsView());
            }
        }
        nixfT0(true);
        aIDER();
        String strYxejkub = xdu68().yxejkub(yuVF0a());
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == xdu68().getLayoutRespository().jdF33N()) {
            ImageView operatorLogoView2 = getOperatorLogoView();
            if (operatorLogoView2 != null) {
                operatorLogoView2.setVisibility(4);
            }
            View bg_operator_logo2 = getBg_operator_logo();
            if (bg_operator_logo2 != null) {
                bg_operator_logo2.setVisibility(4);
            }
            Fragment parentFragment2 = getParentFragment();
            if (parentFragment2 != null) {
                parentFragment2.startPostponedEnterTransition();
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(strYxejkub)) {
            Fragment parentFragment3 = getParentFragment();
            if (parentFragment3 != null) {
                parentFragment3.startPostponedEnterTransition();
                return;
            }
            return;
        }
        try {
            ImageView operatorLogoView3 = getOperatorLogoView();
            if (operatorLogoView3 != null) {
                ExtensionsKt.dUI84(operatorLogoView3, strYxejkub, JQAVH.color_909090, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL, new MY3jR());
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            Fragment parentFragment4 = getParentFragment();
            if (parentFragment4 != null) {
                parentFragment4.startPostponedEnterTransition();
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public final CJROrderedCart yuVF0a() {
        CJROrderedCart cJROrderedCart = this.orderedItem;
        if (cJROrderedCart != null) {
            return cJROrderedCart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orderedItem");
        return null;
    }

    @Override // Ml.RFQ3AA8
    public int getItemViewType(int position) {
        return position;
    }
}
