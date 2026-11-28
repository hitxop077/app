package p237hm;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.RFQ3AA8;
import androidx.core.view.B7egvu;
import com.airbnb.lottie.BgOcqi;
import com.airbnb.lottie.HicDZW;
import com.airbnb.lottie.YcaGN;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.CJROSMetroSmartCard;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.paytm.recharge.widgets.widget.CJRRechargeLottieAnimationView;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00100\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010)\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00108\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0018\u0010:\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00103R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lhm/JmXmcSi;", "Lhm/Jg4Z0Io9;", "Ljm/SFMiYa;", "Lcom/airbnb/lottie/YcaGN;", "", "Lcom/airbnb/lottie/BgOcqi;", "<init>", "()V", "", "dxmdhl6", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "fNlKEW8", "(Landroid/view/View;)V", "Lcom/airbnb/lottie/HicDZW;", "composition", "nuVNgEgU", "(Lcom/airbnb/lottie/HicDZW;)V", "result", "wPmIc", "(Ljava/lang/Throwable;)V", "", "", "getSharedElementMap", "()Ljava/util/Map;", "", "i2VlO", "Z", "shouldShowAVM", "zigsCJW", "lottieAnimError", "ca3iT", "Ljava/lang/String;", "lottieAnimUrl", "Landroid/widget/ImageView;", "bBHqyf", "Landroid/widget/ImageView;", "operatorLogoView", "xnFvJEz", "Landroid/view/View;", "bg_operator_logo", "Landroid/widget/TextView;", "cOkM2", "Landroid/widget/TextView;", "operatorName", "sRtu3PUY", SFMiYa.FAV_RECHARGE_NUMBER, "ytgMq", "operatorMessage", "lw3QOa", "next", "Lnet/one97/paytm/recharge/widgets/widget/CJRRechargeLottieAnimationView;", "qLTwSRg", "Lnet/one97/paytm/recharge/widgets/widget/CJRRechargeLottieAnimationView;", "recharging_avm_anim", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JmXmcSi extends Jg4Z0Io9 implements p298jm.SFMiYa, YcaGN, BgOcqi {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ImageView operatorLogoView;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView operatorName;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String lottieAnimUrl;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean shouldShowAVM;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView next;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public CJRRechargeLottieAnimationView recharging_avm_anim;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView rechargeNumber;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public View bg_operator_logo;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView operatorMessage;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean lottieAnimError;

    private final void dxmdhl6() {
        View viewFindViewById;
        View viewFindViewById2;
        if (!this.shouldShowAVM) {
            View view = getView();
            if (view != null && (viewFindViewById2 = view.findViewById(VVpVRy.next)) != null) {
                viewFindViewById2.setVisibility(8);
            }
            View view2 = getView();
            if (view2 != null && (viewFindViewById = view2.findViewById(VVpVRy.recharging_avm_anim)) != null) {
                viewFindViewById.setVisibility(8);
            }
            if (getView() instanceof ConstraintLayout) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                View view3 = getView();
                Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                rfq3aa8.mTWLV((ConstraintLayout) view3);
                int i10 = VVpVRy.operator_message;
                rfq3aa8.akPTh9t(i10, 3, Lx1jI.bsO5Vo(16));
                rfq3aa8.rtsRj(i10, 2, 0, 2);
                View view4 = getView();
                Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                rfq3aa8.rjljd6i((ConstraintLayout) view4);
            }
        }
        CJRRechargeLottieAnimationView cJRRechargeLottieAnimationView = this.recharging_avm_anim;
        if (cJRRechargeLottieAnimationView != null) {
            cJRRechargeLottieAnimationView.cancelAnimation();
        }
        if (this.lottieAnimError || TextUtils.isEmpty(this.lottieAnimUrl)) {
            return;
        }
        CJRRechargeLottieAnimationView cJRRechargeLottieAnimationView2 = this.recharging_avm_anim;
        if (cJRRechargeLottieAnimationView2 != null) {
            cJRRechargeLottieAnimationView2.addLottieOnCompositionLoadedListener(this);
        }
        CJRRechargeLottieAnimationView cJRRechargeLottieAnimationView3 = this.recharging_avm_anim;
        if (cJRRechargeLottieAnimationView3 != null) {
            cJRRechargeLottieAnimationView3.setFailureListener(this);
        }
        CJRRechargeLottieAnimationView cJRRechargeLottieAnimationView4 = this.recharging_avm_anim;
        if (cJRRechargeLottieAnimationView4 != null) {
            cJRRechargeLottieAnimationView4.setAnimationFromUrl(this.lottieAnimUrl);
        }
        CJRRechargeLottieAnimationView cJRRechargeLottieAnimationView5 = this.recharging_avm_anim;
        if (cJRRechargeLottieAnimationView5 != null) {
            cJRRechargeLottieAnimationView5.playAnimation();
        }
    }

    @Override // p237hm.Jg4Z0Io9
    public void fNlKEW8(View view) {
        CJROSActionResponseV2 itemLevelActions;
        ArrayList arrayList;
        CJROSActionResponseV2 itemLevelActions2;
        List<CJROSActionItemV2> actions;
        Intrinsics.checkNotNullParameter(view, "view");
        this.operatorLogoView = (ImageView) view.findViewById(VVpVRy.operator_logo);
        this.operatorName = (TextView) view.findViewById(VVpVRy.operator_name);
        this.rechargeNumber = (TextView) view.findViewById(VVpVRy.recharge_number);
        this.operatorMessage = (TextView) view.findViewById(VVpVRy.operator_message);
        this.next = (TextView) view.findViewById(VVpVRy.next);
        this.recharging_avm_anim = (CJRRechargeLottieAnimationView) view.findViewById(VVpVRy.recharging_avm_anim);
        this.bg_operator_logo = view.findViewById(VVpVRy.bg_operator_logo);
        TextView textView = this.operatorName;
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg = catQJwg();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(cJROrderSummaryViewModelCatQJwg.zlPyDfl(contextRequireContext));
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg2 = catQJwg();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String strOZuW0 = cJROrderSummaryViewModelCatQJwg2.oZuW0(contextRequireContext2);
        if (TextUtils.isEmpty(strOZuW0)) {
            TextView textView2 = this.rechargeNumber;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            TextView textView3 = this.rechargeNumber;
            if (textView3 != null) {
                textView3.setText(strOZuW0);
            }
        }
        CJROrderedCart cJROrderedCartZnIff = catQJwg().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) catQJwg().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff.getId()));
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg3 = catQJwg();
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        SpannableString spannableStringD3penA = cJROrderSummaryViewModelCatQJwg3.d3penA(contextRequireContext3, cJROSActionResponseV2);
        if (!TextUtils.isEmpty(spannableStringD3penA)) {
            TextView textView4 = this.operatorMessage;
            if (textView4 != null) {
                textView4.setText(spannableStringD3penA);
            }
            TextView textView5 = this.operatorMessage;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
        }
        CJROSMetroSmartCard metroSmartCard = null;
        if (getParentFragment() != null && (getParentFragment() instanceof p298jm.RFQ3AA8)) {
            if (cJROSActionResponseV2 == null || (itemLevelActions2 = cJROSActionResponseV2.getItemLevelActions()) == null || (actions = itemLevelActions2.getActions()) == null) {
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
                TextView textView6 = (TextView) view.findViewById(VVpVRy.action_view);
                textView6.setVisibility(0);
                textView6.setText(((CJROSActionItemV2) arrayList.get(0)).getLabel());
            }
        }
        String strYxejkub = catQJwg().yxejkub(cJROrderedCartZnIff);
        if (!TextUtils.isEmpty(strYxejkub)) {
            try {
                ImageView imageView = this.operatorLogoView;
                if (imageView != null) {
                    ExtensionsKt.osx7Pl0E(imageView, strYxejkub, JQAVH.color_ffffff, (int) getResources().getDimension(net.one97.paytm.recharge.Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL);
                }
            } catch (Exception unused) {
            }
        }
        if (cJROSActionResponseV2 != null && (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) != null) {
            metroSmartCard = itemLevelActions.getMetroSmartCard();
        }
        if (metroSmartCard != null && URLUtil.isValidUrl(metroSmartCard.getAvmUrl()) && (metroSmartCard.getVisibility() == 1 || metroSmartCard.getVisibility() == 3)) {
            this.lottieAnimUrl = metroSmartCard.getAvmUrl();
        }
        dxmdhl6();
    }

    @Override // p237hm.Jg4Z0Io9, p298jm.SFMiYa
    public Map getSharedElementMap() {
        HashMap map = new HashMap(1);
        ImageView imageView = this.operatorLogoView;
        if (imageView != null) {
            if (imageView != null) {
                Intrinsics.checkNotNull(imageView);
                String strCeTXybVl = B7egvu.ceTXybVl(imageView);
                if (strCeTXybVl != null) {
                    ImageView imageView2 = this.operatorLogoView;
                    Intrinsics.checkNotNull(imageView2);
                    map.put(strCeTXybVl, imageView2);
                }
            }
            TextView textView = this.operatorName;
            if (textView != null) {
                Intrinsics.checkNotNull(textView);
                String strCeTXybVl2 = B7egvu.ceTXybVl(textView);
                if (strCeTXybVl2 != null) {
                    TextView textView2 = this.operatorName;
                    Intrinsics.checkNotNull(textView2);
                    map.put(strCeTXybVl2, textView2);
                }
            }
            TextView textView3 = this.rechargeNumber;
            if (textView3 != null) {
                Intrinsics.checkNotNull(textView3);
                String strCeTXybVl3 = B7egvu.ceTXybVl(textView3);
                if (strCeTXybVl3 != null) {
                    TextView textView4 = this.rechargeNumber;
                    Intrinsics.checkNotNull(textView4);
                    map.put(strCeTXybVl3, textView4);
                }
            }
            View view = this.bg_operator_logo;
            if (view != null) {
                Intrinsics.checkNotNull(view);
                String strCeTXybVl4 = B7egvu.ceTXybVl(view);
                if (strCeTXybVl4 != null) {
                    View view2 = this.bg_operator_logo;
                    Intrinsics.checkNotNull(view2);
                    map.put(strCeTXybVl4, view2);
                }
            }
            TextView textView5 = this.operatorMessage;
            if (textView5 != null) {
                Intrinsics.checkNotNull(textView5);
                String strCeTXybVl5 = B7egvu.ceTXybVl(textView5);
                if (strCeTXybVl5 != null) {
                    TextView textView6 = this.operatorMessage;
                    Intrinsics.checkNotNull(textView6);
                    map.put(strCeTXybVl5, textView6);
                }
            }
            if (this.shouldShowAVM) {
                TextView textView7 = this.next;
                if (textView7 != null) {
                    Intrinsics.checkNotNull(textView7);
                    String strCeTXybVl6 = B7egvu.ceTXybVl(textView7);
                    if (strCeTXybVl6 != null) {
                        TextView textView8 = this.next;
                        Intrinsics.checkNotNull(textView8);
                        map.put(strCeTXybVl6, textView8);
                    }
                }
                CJRRechargeLottieAnimationView cJRRechargeLottieAnimationView = this.recharging_avm_anim;
                if (cJRRechargeLottieAnimationView != null) {
                    Intrinsics.checkNotNull(cJRRechargeLottieAnimationView);
                    String strCeTXybVl7 = B7egvu.ceTXybVl(cJRRechargeLottieAnimationView);
                    if (strCeTXybVl7 != null) {
                        CJRRechargeLottieAnimationView cJRRechargeLottieAnimationView2 = this.recharging_avm_anim;
                        Intrinsics.checkNotNull(cJRRechargeLottieAnimationView2);
                        map.put(strCeTXybVl7, cJRRechargeLottieAnimationView2);
                    }
                }
            }
            if (getItemActionsView() != null) {
                CJRRechargeItemActionsListView itemActionsView = getItemActionsView();
                Intrinsics.checkNotNull(itemActionsView);
                map.putAll(itemActionsView.getSharedElementMap());
            }
        }
        return map;
    }

    @Override // com.airbnb.lottie.BgOcqi
    public void nuVNgEgU(HicDZW composition) {
        View viewFindViewById;
        View viewFindViewById2;
        this.shouldShowAVM = true;
        View view = getView();
        if (view != null && (viewFindViewById2 = view.findViewById(VVpVRy.next)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        View view2 = getView();
        if (view2 != null && (viewFindViewById = view2.findViewById(VVpVRy.recharging_avm_anim)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (getView() instanceof ConstraintLayout) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            View view3 = getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            rfq3aa8.mTWLV((ConstraintLayout) view3);
            int i10 = VVpVRy.operator_message;
            rfq3aa8.akPTh9t(i10, 3, Lx1jI.bsO5Vo(8));
            rfq3aa8.rtsRj(i10, 2, VVpVRy.recharging_avm_anim, 1);
            View view4 = getView();
            Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            rfq3aa8.rjljd6i((ConstraintLayout) view4);
        }
    }

    @Override // p237hm.Jg4Z0Io9, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_storefront_metro_smart_card, container, false);
    }

    @Override // com.airbnb.lottie.YcaGN
    /* JADX INFO: renamed from: wPmIc, reason: merged with bridge method [inline-methods] */
    public void onResult(Throwable result) {
        this.shouldShowAVM = false;
        this.lottieAnimError = true;
        dxmdhl6();
    }
}
