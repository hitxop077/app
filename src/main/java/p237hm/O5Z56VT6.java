package p237hm;

import Yl.AAnYcst;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.storefront.utils.SFConstants;
import p298jm.RFQ3AA8;
import p298jm.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\r0\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lhm/O5Z56VT6;", "Lhm/Jg4Z0Io9;", "Ljm/SFMiYa;", "<init>", "()V", "", "wPmIc", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "fNlKEW8", "(Landroid/view/View;)V", "", "", "getSharedElementMap", "()Ljava/util/Map;", "Landroid/widget/ImageView;", "i2VlO", "Landroid/widget/ImageView;", "operatorLogoView", "Landroid/widget/TextView;", "zigsCJW", "Landroid/widget/TextView;", "operatorName", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class O5Z56VT6 extends Jg4Z0Io9 implements SFMiYa {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ImageView operatorLogoView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView operatorName;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst.MY3jR {
        public MY3jR() {
        }

        @Override // Yl.AAnYcst.MY3jR
        public void eszJ2B0a(List tickets) {
            TextView textView;
            Intrinsics.checkNotNullParameter(tickets, "tickets");
            Context context = O5Z56VT6.this.getContext();
            if (context != null) {
                O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
                String strDSqtT = o5z56vt6.catQJwg().dSqtT(context, tickets);
                View view = o5z56vt6.getView();
                if (view == null || (textView = (TextView) view.findViewById(VVpVRy.journey_type)) == null) {
                    return;
                }
                textView.setText(strDSqtT);
            }
        }
    }

    private final void wPmIc() {
        Bundle bundle = new Bundle();
        CJROrderSummary orderSummary = catQJwg().getOrderSummary();
        String id2 = orderSummary != null ? orderSummary.getId() : null;
        CJROrderedCart cJROrderedCartZnIff = catQJwg().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (id2 != null) {
            bundle.putString("order_id", id2);
        }
        bundle.putSerializable(p497q7.SFMiYa.CART_ITEM, cJROrderedCartZnIff);
        if (getContext() != null) {
            Fragment fragmentInstantiate = Fragment.instantiate(requireContext(), AAnYcst.class.getName(), bundle);
            Intrinsics.checkNotNullExpressionValue(fragmentInstantiate, "instantiate(...)");
            View view = getView();
            FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(VVpVRy.container_frame) : null;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            String name = AAnYcst.class.getName();
            if (getChildFragmentManager().iQPti(name) == null) {
                getChildFragmentManager().rtsRj().n84TFkA9(VVpVRy.container_frame, fragmentInstantiate, name).qLLw0g();
            }
            AAnYcst aAnYcst = fragmentInstantiate instanceof AAnYcst ? (AAnYcst) fragmentInstantiate : null;
            if (aAnYcst != null) {
                aAnYcst.zQo6G(new MY3jR());
            }
        }
    }

    @Override // p237hm.Jg4Z0Io9
    public void fNlKEW8(View view) {
        ArrayList arrayList;
        CJROSActionResponseV2 itemLevelActions;
        List<CJROSActionItemV2> actions;
        Intrinsics.checkNotNullParameter(view, "view");
        this.operatorLogoView = (ImageView) view.findViewById(VVpVRy.operator_logo);
        TextView textView = (TextView) view.findViewById(VVpVRy.operator_name);
        this.operatorName = textView;
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg = catQJwg();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(cJROrderSummaryViewModelCatQJwg.zlPyDfl(contextRequireContext));
        }
        CJROrderedCart cJROrderedCartZnIff = catQJwg().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) catQJwg().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff.getId()));
        if (getParentFragment() != null && (getParentFragment() instanceof RFQ3AA8)) {
            if (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null || (actions = itemLevelActions.getActions()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj : actions) {
                    CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) obj;
                    if (cJROSActionItemV2.getVisibility() == 1 || cJROSActionItemV2.getVisibility() == 3) {
                        if (StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_VIEW_DETAILS(), cJROSActionItemV2.getmType(), true)) {
                            arrayList.add(obj);
                        }
                    }
                }
            }
            if (arrayList != null && arrayList.size() == 1) {
                view.findViewById(VVpVRy.action_divider).setVisibility(0);
                view.findViewById(VVpVRy.action_next).setVisibility(0);
                TextView textView2 = (TextView) view.findViewById(VVpVRy.action_view);
                textView2.setVisibility(0);
                textView2.setText(((CJROSActionItemV2) arrayList.get(0)).getLabel());
            }
        }
        String strYxejkub = catQJwg().yxejkub(cJROrderedCartZnIff);
        if (!TextUtils.isEmpty(strYxejkub)) {
            try {
                ImageView imageView = this.operatorLogoView;
                if (imageView != null) {
                    ExtensionsKt.osx7Pl0E(imageView, strYxejkub, JQAVH.color_ffffff, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL);
                }
            } catch (Exception unused) {
            }
        }
        wPmIc();
    }

    @Override // p237hm.Jg4Z0Io9, p298jm.SFMiYa
    public Map getSharedElementMap() {
        String strCeTXybVl;
        String strCeTXybVl2;
        HashMap map = new HashMap(1);
        ImageView imageView = this.operatorLogoView;
        if (imageView != null) {
            if (imageView != null) {
                Intrinsics.checkNotNull(imageView);
                String strCeTXybVl3 = B7egvu.ceTXybVl(imageView);
                if (strCeTXybVl3 != null) {
                    ImageView imageView2 = this.operatorLogoView;
                    Intrinsics.checkNotNull(imageView2);
                    map.put(strCeTXybVl3, imageView2);
                }
            }
            View view = getView();
            View viewFindViewById = view != null ? view.findViewById(VVpVRy.bg_operator_logo) : null;
            if (viewFindViewById != null && (strCeTXybVl2 = B7egvu.ceTXybVl(viewFindViewById)) != null) {
                map.put(strCeTXybVl2, viewFindViewById);
            }
            TextView textView = this.operatorName;
            if (textView != null) {
                Intrinsics.checkNotNull(textView);
                String strCeTXybVl4 = B7egvu.ceTXybVl(textView);
                if (strCeTXybVl4 != null) {
                    TextView textView2 = this.operatorName;
                    Intrinsics.checkNotNull(textView2);
                    map.put(strCeTXybVl4, textView2);
                }
            }
            View view2 = getView();
            View viewFindViewById2 = view2 != null ? view2.findViewById(VVpVRy.journey_type) : null;
            if (viewFindViewById2 != null && (strCeTXybVl = B7egvu.ceTXybVl(viewFindViewById2)) != null) {
                map.put(strCeTXybVl, viewFindViewById2);
            }
            if (getItemActionsView() != null) {
                CJRRechargeItemActionsListView itemActionsView = getItemActionsView();
                Intrinsics.checkNotNull(itemActionsView);
                map.putAll(itemActionsView.getSharedElementMap());
            }
        }
        return map;
    }

    @Override // p237hm.Jg4Z0Io9, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_storefront_metro_qr, container, false);
    }
}
