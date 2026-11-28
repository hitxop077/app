package p237hm;

import android.content.Context;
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
import androidx.lifecycle.RkdvoZ;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import p298jm.RFQ3AA8;
import p298jm.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhm/LksRT6;", "Lhm/W7Cnq5;", "Ljm/SFMiYa;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "fNlKEW8", "(Landroid/view/View;)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LksRT6 extends W7Cnq5 implements SFMiYa {
    @Override // p237hm.W7Cnq5, p237hm.Jg4Z0Io9
    public void fNlKEW8(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) view.findViewById(VVpVRy.operator_logo);
        TextView textView = (TextView) view.findViewById(VVpVRy.operator_name);
        TextView textView2 = (TextView) view.findViewById(VVpVRy.recharge_number);
        TextView textView3 = (TextView) view.findViewById(VVpVRy.operator_message);
        TextView textView4 = (TextView) view.findViewById(VVpVRy.plan_name);
        TextView textView5 = (TextView) view.findViewById(VVpVRy.text_due_date);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(VVpVRy.lyt_subscription);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(VVpVRy.lyt_actions);
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg = catQJwg();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        textView.setText(cJROrderSummaryViewModelCatQJwg.zlPyDfl(context));
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg2 = catQJwg();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        String strOZuW0 = cJROrderSummaryViewModelCatQJwg2.oZuW0(context2);
        if (TextUtils.isEmpty(strOZuW0)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(strOZuW0);
        }
        CJROrderedCart cJROrderedCartZnIff = catQJwg().znIff();
        Object metaDataResponse = cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getMetaDataResponse() : null;
        Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
        if (map != null) {
            if (map.containsKey(p497q7.SFMiYa.KEY_PLAN_NAME)) {
                String str = (String) map.get(p497q7.SFMiYa.KEY_PLAN_NAME);
                boolean zIsEmpty = TextUtils.isEmpty(str);
                if (zIsEmpty) {
                    if (textView4 != null) {
                        ExtensionsKt.eszJ2B0a(textView4);
                    }
                } else {
                    if (zIsEmpty) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (textView4 != null) {
                        textView4.setText(str);
                    }
                    if (textView4 != null) {
                        ExtensionsKt.qLLw0g(textView4);
                    }
                }
            } else if (textView4 != null) {
                ExtensionsKt.eszJ2B0a(textView4);
            }
            if (map.containsKey("is_subscription")) {
                if (Intrinsics.areEqual((String) map.get("is_subscription"), "1")) {
                    if (constraintLayout != null) {
                        ExtensionsKt.qLLw0g(constraintLayout);
                    }
                    if (map.containsKey("due_date")) {
                        boolean zIsEmpty2 = TextUtils.isEmpty((CharSequence) map.get("due_date"));
                        if (!zIsEmpty2) {
                            if (textView5 != null) {
                                textView5.setText(getString(Gyx10a.payment_due, map.get("due_date")));
                            }
                            if (textView5 != null) {
                                ExtensionsKt.qLLw0g(textView5);
                            }
                        } else {
                            if (!zIsEmpty2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (textView5 != null) {
                                ExtensionsKt.eszJ2B0a(textView5);
                            }
                        }
                    } else if (textView5 != null) {
                        ExtensionsKt.eszJ2B0a(textView5);
                    }
                } else if (constraintLayout != null) {
                    ExtensionsKt.eszJ2B0a(constraintLayout);
                }
            } else if (constraintLayout != null) {
                ExtensionsKt.eszJ2B0a(constraintLayout);
            }
        }
        CJROrderedCart cJROrderedCartZnIff2 = catQJwg().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff2);
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) catQJwg().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff2.getId()));
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg3 = catQJwg();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        SpannableString spannableStringD3penA = cJROrderSummaryViewModelCatQJwg3.d3penA(contextRequireContext, cJROSActionResponseV2);
        if (!TextUtils.isEmpty(spannableStringD3penA)) {
            textView3.setText(spannableStringD3penA);
            textView3.setVisibility(0);
        }
        if (getParentFragment() != null && (getParentFragment() instanceof RFQ3AA8)) {
            CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg4 = catQJwg();
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            k1LND7E1(CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext2, 1, 1, cJROrderedCartZnIff2, cJROrderSummaryViewModelCatQJwg4, (RFQ3AA8) parentFragment, false, false, 192, null));
            if (getItemActionsView() != null && frameLayout != null) {
                frameLayout.addView(getItemActionsView());
            }
        }
        String strYxejkub = catQJwg().yxejkub(cJROrderedCartZnIff2);
        if (TextUtils.isEmpty(strYxejkub) || imageView == null) {
            return;
        }
        try {
            ExtensionsKt.osx7Pl0E(imageView, strYxejkub, JQAVH.color_ffffff, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL);
        } catch (Exception unused) {
        }
    }

    @Override // p237hm.W7Cnq5, p237hm.Jg4Z0Io9, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_ott_storefront, container, false);
    }
}
