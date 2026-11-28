package p237hm;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.RkdvoZ;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.storefront.utils.SFConstants;
import p298jm.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhm/H8UuVVi;", "Lhm/XbU7b;", "Ljm/SFMiYa;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "y2LsG", "(Landroid/view/View;Landroid/os/Bundle;)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class H8UuVVi extends XbU7b implements SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public MY3jR() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            Fragment parentFragment = H8UuVVi.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Fragment parentFragment = H8UuVVi.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }
    }

    @Override // p237hm.XbU7b, net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_ott_order_details, container, false);
    }

    @Override // p237hm.XbU7b, net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void y2LsG(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        CJROrderedCart cJROrderedCartZnIff = xdu68().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (xdu68().getIsFromPostPaymentScreen() && xdu68().cSo0B()) {
            cHqesYC();
        }
        ImageView imageView = (ImageView) view.findViewById(VVpVRy.operator_logo);
        TextView textView = (TextView) view.findViewById(VVpVRy.operator_name);
        TextView textView2 = (TextView) view.findViewById(VVpVRy.recharge_number);
        TextView textView3 = (TextView) view.findViewById(VVpVRy.operator_message);
        TextView textView4 = (TextView) view.findViewById(VVpVRy.recharge_order_id);
        TextView textView5 = (TextView) view.findViewById(VVpVRy.recharge_order_time);
        TextView textView6 = (TextView) view.findViewById(VVpVRy.plan_name);
        TextView textView7 = (TextView) view.findViewById(VVpVRy.text_due_date);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(VVpVRy.lyt_subscription);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(VVpVRy.lyt_actions);
        CJROrderSummaryViewModel cJROrderSummaryViewModelXdu68 = xdu68();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(cJROrderSummaryViewModelXdu68.sxIF4R1(contextRequireContext));
        CJROrderSummaryViewModel cJROrderSummaryViewModelXdu69 = xdu68();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String strOZuW0 = cJROrderSummaryViewModelXdu69.oZuW0(contextRequireContext2);
        if (TextUtils.isEmpty(strOZuW0)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(strOZuW0);
        }
        CJROrderedCart cJROrderedCartZnIff2 = xdu68().znIff();
        Object metaDataResponse = cJROrderedCartZnIff2 != null ? cJROrderedCartZnIff2.getMetaDataResponse() : null;
        Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
        if (map != null) {
            if (map.containsKey(p497q7.SFMiYa.KEY_PLAN_NAME)) {
                String str = (String) map.get(p497q7.SFMiYa.KEY_PLAN_NAME);
                boolean zIsEmpty = TextUtils.isEmpty(str);
                if (zIsEmpty) {
                    if (textView6 != null) {
                        ExtensionsKt.eszJ2B0a(textView6);
                    }
                } else {
                    if (zIsEmpty) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (textView6 != null) {
                        textView6.setText(str);
                    }
                    if (textView6 != null) {
                        ExtensionsKt.qLLw0g(textView6);
                    }
                }
            } else if (textView6 != null) {
                ExtensionsKt.eszJ2B0a(textView6);
            }
            if (map.containsKey("is_subscription")) {
                if (Intrinsics.areEqual((String) map.get("is_subscription"), "1")) {
                    if (constraintLayout != null) {
                        ExtensionsKt.qLLw0g(constraintLayout);
                    }
                    if (map.containsKey("due_date")) {
                        boolean zIsEmpty2 = TextUtils.isEmpty((CharSequence) map.get("due_date"));
                        if (!zIsEmpty2) {
                            if (textView7 != null) {
                                textView7.setText(getString(Gyx10a.payment_due, map.get("due_date")));
                            }
                            if (textView7 != null) {
                                ExtensionsKt.qLLw0g(textView7);
                            }
                        } else {
                            if (!zIsEmpty2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (textView7 != null) {
                                ExtensionsKt.eszJ2B0a(textView7);
                            }
                        }
                    } else if (textView7 != null) {
                        ExtensionsKt.eszJ2B0a(textView7);
                    }
                } else if (constraintLayout != null) {
                    ExtensionsKt.eszJ2B0a(constraintLayout);
                }
            } else if (constraintLayout != null) {
                ExtensionsKt.eszJ2B0a(constraintLayout);
            }
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelXdu610 = xdu68();
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        textView4.setText(cJROrderSummaryViewModelXdu610.oZ7qYn(contextRequireContext3));
        CJROrderSummaryViewModel cJROrderSummaryViewModelXdu611 = xdu68();
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        textView5.setText(cJROrderSummaryViewModelXdu611.hFmLjv(contextRequireContext4));
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) xdu68().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff.getId()));
        CJROrderSummaryViewModel cJROrderSummaryViewModelXdu612 = xdu68();
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        SpannableString spannableStringD3penA = cJROrderSummaryViewModelXdu612.d3penA(contextRequireContext5, cJROSActionResponseV2);
        if (!TextUtils.isEmpty(spannableStringD3penA)) {
            verQq(true);
            textView3.setText(spannableStringD3penA);
            textView3.setVisibility(0);
        }
        if (getParentFragment() != null && (getParentFragment() instanceof p298jm.RFQ3AA8)) {
            CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu613 = xdu68();
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            l67YuttP(CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext6, 2, 3, cJROrderedCartZnIff, cJROrderSummaryViewModelXdu613, (p298jm.RFQ3AA8) parentFragment, false, false, 192, null));
            if (getItemActionsView() != null && frameLayout != null) {
                frameLayout.addView(getItemActionsView());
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
        if (imageView != null) {
            try {
                ExtensionsKt.dUI84(imageView, strYxejkub, JQAVH.color_909090, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL, new MY3jR());
                Unit unit = Unit.INSTANCE;
            } catch (Exception unused) {
                Fragment parentFragment3 = getParentFragment();
                if (parentFragment3 != null) {
                    parentFragment3.startPostponedEnterTransition();
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }
}
