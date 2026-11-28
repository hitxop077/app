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
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RkdvoZ;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.storefront.utils.SFConstants;
import p298jm.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010*R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0018\u0010@\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010;¨\u0006A"}, d2 = {"Lhm/Jg4Z0Io9;", "Landroidx/fragment/app/Fragment;", "Ljm/SFMiYa;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", SFConstants.VIEW, "fNlKEW8", "(Landroid/view/View;)V", "", "", "getSharedElementMap", "()Ljava/util/Map;", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "njNibPNp", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "catQJwg", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "lF33E", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "viewModel", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "vo5p9AUA", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "getOrderSummary", "()Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "mEx3H", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "orderSummary", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView;", "gmzPK", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView;", "ekiPo", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView;", "k1LND7E1", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView;)V", "itemActionsView", "zYD7SXW6", "verticalItemActionsView", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "operatorLogoView", "fdmP9GD", "Landroid/view/View;", "bg_operator_logo", "Landroid/widget/TextView;", "vskcqLTQ", "Landroid/widget/TextView;", "operatorName", "pz7TsV", SFMiYa.FAV_RECHARGE_NUMBER, "dNE3s", "operatorMessage", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Jg4Z0Io9 extends Fragment implements p298jm.SFMiYa {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView operatorMessage;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public View bg_operator_logo;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CJRRechargeItemActionsListView itemActionsView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView rechargeNumber;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CJROrderSummary orderSummary;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView operatorName;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView operatorLogoView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public CJRRechargeItemActionsListView verticalItemActionsView;

    public final CJROrderSummaryViewModel catQJwg() {
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        if (cJROrderSummaryViewModel != null) {
            return cJROrderSummaryViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    /* JADX INFO: renamed from: ekiPo, reason: from getter */
    public final CJRRechargeItemActionsListView getItemActionsView() {
        return this.itemActionsView;
    }

    public void fNlKEW8(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.operatorLogoView = (ImageView) view.findViewById(VVpVRy.operator_logo);
        this.operatorName = (TextView) view.findViewById(VVpVRy.operator_name);
        this.rechargeNumber = (TextView) view.findViewById(VVpVRy.recharge_number);
        this.operatorMessage = (TextView) view.findViewById(VVpVRy.operator_message);
        this.bg_operator_logo = view.findViewById(VVpVRy.bg_operator_logo);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(VVpVRy.lyt_actions);
        FrameLayout frameLayout2 = (FrameLayout) view.findViewById(VVpVRy.lyt_vertical_actions);
        TextView textView = this.operatorName;
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg = catQJwg();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(cJROrderSummaryViewModelCatQJwg.zlPyDfl(contextRequireContext));
        }
        TextView textView2 = this.rechargeNumber;
        if (textView2 != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg2 = catQJwg();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setText(cJROrderSummaryViewModelCatQJwg2.oZuW0(contextRequireContext2));
        }
        CJROrderedCart cJROrderedCartZnIff = catQJwg().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) catQJwg().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff.getId()));
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg3 = catQJwg();
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        SpannableString spannableStringD3penA = cJROrderSummaryViewModelCatQJwg3.d3penA(contextRequireContext3, cJROSActionResponseV2);
        if (!TextUtils.isEmpty(spannableStringD3penA)) {
            TextView textView3 = this.operatorMessage;
            if (textView3 != null) {
                textView3.setText(spannableStringD3penA);
            }
            TextView textView4 = this.operatorMessage;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        }
        if (getParentFragment() != null && (getParentFragment() instanceof RFQ3AA8)) {
            CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg4 = catQJwg();
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext4, 1, 1, cJROrderedCartZnIff, cJROrderSummaryViewModelCatQJwg4, (RFQ3AA8) parentFragment, false, false, 192, null);
            this.itemActionsView = cJRRechargeItemActionsListViewZDWsfFRp;
            if (cJRRechargeItemActionsListViewZDWsfFRp != null && frameLayout != null) {
                frameLayout.addView(cJRRechargeItemActionsListViewZDWsfFRp);
            }
            Context contextRequireContext5 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg5 = catQJwg();
            RkdvoZ parentFragment2 = getParentFragment();
            Intrinsics.checkNotNull(parentFragment2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp2 = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext5, 1, 1, cJROrderedCartZnIff, cJROrderSummaryViewModelCatQJwg5, (RFQ3AA8) parentFragment2, false, true, 64, null);
            this.verticalItemActionsView = cJRRechargeItemActionsListViewZDWsfFRp2;
            if (cJRRechargeItemActionsListViewZDWsfFRp2 != null) {
                if (frameLayout2 != null) {
                    ExtensionsKt.qLLw0g(frameLayout2);
                }
                if (frameLayout2 != null) {
                    frameLayout2.addView(this.verticalItemActionsView);
                }
            }
        }
        String strYxejkub = catQJwg().yxejkub(cJROrderedCartZnIff);
        if (TextUtils.isEmpty(strYxejkub)) {
            return;
        }
        try {
            ImageView imageView = this.operatorLogoView;
            if (imageView != null) {
                ExtensionsKt.osx7Pl0E(imageView, strYxejkub, JQAVH.color_ffffff, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL);
            }
        } catch (Exception unused) {
        }
    }

    @Override // p298jm.SFMiYa
    public Map getSharedElementMap() {
        HashMap map = new HashMap(1);
        ImageView imageView = this.operatorLogoView;
        if (imageView != null && this.operatorName != null && this.rechargeNumber != null && this.operatorMessage != null && this.bg_operator_logo != null) {
            try {
                Intrinsics.checkNotNull(imageView);
                String strCeTXybVl = B7egvu.ceTXybVl(imageView);
                Intrinsics.checkNotNull(strCeTXybVl);
                ImageView imageView2 = this.operatorLogoView;
                Intrinsics.checkNotNull(imageView2);
                map.put(strCeTXybVl, imageView2);
                TextView textView = this.operatorName;
                Intrinsics.checkNotNull(textView);
                String strCeTXybVl2 = B7egvu.ceTXybVl(textView);
                Intrinsics.checkNotNull(strCeTXybVl2);
                TextView textView2 = this.operatorName;
                Intrinsics.checkNotNull(textView2);
                map.put(strCeTXybVl2, textView2);
                TextView textView3 = this.rechargeNumber;
                Intrinsics.checkNotNull(textView3);
                String strCeTXybVl3 = B7egvu.ceTXybVl(textView3);
                Intrinsics.checkNotNull(strCeTXybVl3);
                TextView textView4 = this.rechargeNumber;
                Intrinsics.checkNotNull(textView4);
                map.put(strCeTXybVl3, textView4);
                TextView textView5 = this.operatorMessage;
                Intrinsics.checkNotNull(textView5);
                String strCeTXybVl4 = B7egvu.ceTXybVl(textView5);
                Intrinsics.checkNotNull(strCeTXybVl4);
                TextView textView6 = this.operatorMessage;
                Intrinsics.checkNotNull(textView6);
                map.put(strCeTXybVl4, textView6);
                View view = this.bg_operator_logo;
                Intrinsics.checkNotNull(view);
                String strCeTXybVl5 = B7egvu.ceTXybVl(view);
                Intrinsics.checkNotNull(strCeTXybVl5);
                View view2 = this.bg_operator_logo;
                Intrinsics.checkNotNull(view2);
                map.put(strCeTXybVl5, view2);
            } catch (Exception unused) {
            }
            CJRRechargeItemActionsListView cJRRechargeItemActionsListView = this.itemActionsView;
            if (cJRRechargeItemActionsListView != null) {
                Intrinsics.checkNotNull(cJRRechargeItemActionsListView);
                map.putAll(cJRRechargeItemActionsListView.getSharedElementMap());
            }
            CJRRechargeItemActionsListView cJRRechargeItemActionsListView2 = this.verticalItemActionsView;
            if (cJRRechargeItemActionsListView2 != null) {
                Intrinsics.checkNotNull(cJRRechargeItemActionsListView2);
                map.putAll(cJRRechargeItemActionsListView2.getSharedElementMap());
            }
        }
        return map;
    }

    public final void k1LND7E1(CJRRechargeItemActionsListView cJRRechargeItemActionsListView) {
        this.itemActionsView = cJRRechargeItemActionsListView;
    }

    public final void lF33E(CJROrderSummaryViewModel cJROrderSummaryViewModel) {
        Intrinsics.checkNotNullParameter(cJROrderSummaryViewModel, "<set-?>");
        this.viewModel = cJROrderSummaryViewModel;
    }

    public final void mEx3H(CJROrderSummary cJROrderSummary) {
        Intrinsics.checkNotNullParameter(cJROrderSummary, "<set-?>");
        this.orderSummary = cJROrderSummary;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (!(getActivity() instanceof AJRechargeOrderSummaryActivity)) {
            CJRRechargeUtilities.INSTANCE.debugLog("mobile-storefront no implementation to get viewModel: Default returning to home");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        CJRRechargeUtilities.INSTANCE.debugLog("mobile-storefront get viewModel from Activity");
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
        lF33E(((AJRechargeOrderSummaryActivity) activity2).baBvqf());
        CJROrderSummary orderSummary = catQJwg().getOrderSummary();
        Intrinsics.checkNotNull(orderSummary);
        mEx3H(orderSummary);
        if (getView() != null) {
            View viewRequireView = requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            fNlKEW8(viewRequireView);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_storefront_mobile, container, false);
    }
}
