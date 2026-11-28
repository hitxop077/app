package p237hm;

import Ml.RFQ3AA8;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.storefront.utils.SFConstants;
import p115dm.MY3jR;
import p267im.GU39Hcg;
import p298jm.SFMiYa;
import p481pm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\r0$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010\u0006RN\u00102\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0*\u0018\u00010)j\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0*\u0018\u0001`+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, d2 = {"Lhm/W7Cnq5;", "Lhm/Jg4Z0Io9;", "Ljm/SFMiYa;", "LMl/RFQ3AA8;", "Lim/GU39Hcg;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "fNlKEW8", "(Landroid/view/View;)V", "parent", "", "viewType", "dxmdhl6", "(Landroid/view/ViewGroup;I)Lim/GU39Hcg;", "holder", "position", "wPmIc", "(Lim/GU39Hcg;I)V", "getItemCount", "()I", "", "getItemId", "(I)J", "getItemViewType", "(I)I", "", "", "getSharedElementMap", "()Ljava/util/Map;", "onStart", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", "i2VlO", "Ljava/util/ArrayList;", "getMeterCodes", "()Ljava/util/ArrayList;", "setMeterCodes", "(Ljava/util/ArrayList;)V", "meterCodes", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class W7Cnq5 extends Jg4Z0Io9 implements SFMiYa, RFQ3AA8 {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ArrayList meterCodes;

    @Override // Ml.RFQ3AA8
    /* JADX INFO: renamed from: dxmdhl6, reason: merged with bridge method [inline-methods] */
    public GU39Hcg kbvYIwF(ViewGroup parent, int viewType) {
        p298jm.RFQ3AA8 rfq3aa8;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (getParentFragment() instanceof p298jm.RFQ3AA8) {
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            rfq3aa8 = (p298jm.RFQ3AA8) parentFragment;
        } else {
            rfq3aa8 = null;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.voucher_code_recycler_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new GU39Hcg(viewInflate, rfq3aa8);
    }

    @Override // p237hm.Jg4Z0Io9
    public void fNlKEW8(View view) {
        SpannableString spannableStringD3penA;
        int i10;
        CJROrderedCart cJROrderedCart;
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) view.findViewById(VVpVRy.operator_logo);
        TextView textView = (TextView) view.findViewById(VVpVRy.operator_name);
        TextView textView2 = (TextView) view.findViewById(VVpVRy.recharge_number);
        TextView textView3 = (TextView) view.findViewById(VVpVRy.operator_message);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(VVpVRy.voucher_code_recycler_view);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(VVpVRy.lyt_actions);
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg = catQJwg();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(cJROrderSummaryViewModelCatQJwg.zlPyDfl(contextRequireContext));
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg2 = catQJwg();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String strOZuW0 = cJROrderSummaryViewModelCatQJwg2.oZuW0(contextRequireContext2);
        if (TextUtils.isEmpty(strOZuW0)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(strOZuW0);
        }
        CJROrderedCart cJROrderedCartZnIff = catQJwg().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) catQJwg().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff.getId()));
        if (catQJwg().kHUok5hr().size() > 1) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg3 = catQJwg();
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            spannableStringD3penA = cJROrderSummaryViewModelCatQJwg3.oyaOvpOs(contextRequireContext3, cJROSActionResponseV2);
        } else {
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg4 = catQJwg();
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            spannableStringD3penA = cJROrderSummaryViewModelCatQJwg4.d3penA(contextRequireContext4, cJROSActionResponseV2);
        }
        if (!TextUtils.isEmpty(spannableStringD3penA)) {
            textView3.setText(spannableStringD3penA);
            textView3.setVisibility(0);
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg5 = catQJwg();
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        ArrayList arrayListUTIfLNK0 = cJROrderSummaryViewModelCatQJwg5.uTIfLNK0(contextRequireContext5);
        this.meterCodes = arrayListUTIfLNK0;
        if (arrayListUTIfLNK0 != null && (!arrayListUTIfLNK0.isEmpty())) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(new MY3jR(this));
            recyclerView.setVisibility(0);
            if (catQJwg().kHUok5hr().size() > 1) {
                textView3.setVisibility(8);
            }
        }
        if (getParentFragment() == null || !(getParentFragment() instanceof p298jm.RFQ3AA8)) {
            i10 = 0;
            cJROrderedCart = cJROrderedCartZnIff;
        } else {
            CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
            i10 = 0;
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg6 = catQJwg();
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            p298jm.RFQ3AA8 rfq3aa8 = (p298jm.RFQ3AA8) parentFragment;
            cJROrderedCart = cJROrderedCartZnIff;
            k1LND7E1(CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext6, 1, 1, cJROrderedCartZnIff, cJROrderSummaryViewModelCatQJwg6, rfq3aa8, catQJwg().kHUok5hr().size() > 1, false, 128, null));
            if (getItemActionsView() != null && frameLayout != null) {
                frameLayout.addView(getItemActionsView());
            }
        }
        String strYxejkub = catQJwg().yxejkub(cJROrderedCart);
        if (lm.W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS != catQJwg().getLayoutRespository().jdF33N()) {
            if (TextUtils.isEmpty(strYxejkub) || imageView == null) {
                return;
            }
            try {
                ExtensionsKt.osx7Pl0E(imageView, strYxejkub, JQAVH.color_ffffff, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        CharSequence text = textView.getText();
        if (text == null) {
            text = "";
        }
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), JQAVH.color_000000)), i10, spannableString.length(), 33);
        textView.setTextSize(2, 16.0f);
        textView.setText(spannableString);
        CharSequence text2 = textView2.getText();
        if (text2 == null) {
            text2 = "";
        }
        SpannableString spannableString2 = new SpannableString(text2);
        spannableString2.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), JQAVH.color_506d85)), i10, spannableString2.length(), 33);
        textView2.setTypeface(Typeface.create("sans-serif", i10));
        textView2.setTextSize(2, 12.0f);
        textView2.setText(spannableString2);
        CharSequence text3 = textView3.getText();
        SpannableString spannableString3 = new SpannableString(text3 != null ? text3 : "");
        spannableString3.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), JQAVH.color_1d2f54)), i10, spannableString3.length(), 33);
        textView3.setTypeface(Typeface.create("sans-serif", i10));
        textView3.setTextSize(2, 12.0f);
        textView3.setText(spannableString3);
        TextView textView4 = (TextView) view.findViewById(VVpVRy.txt_name_initials);
        View viewFindViewById = view.findViewById(VVpVRy.layer_bg_name_initials);
        if (TextUtils.isEmpty(strYxejkub)) {
            textView4.setBackgroundResource(Bv3FS.v3_default_logo_contact);
            imageView.setVisibility(4);
            textView4.setVisibility(i10);
        } else {
            textView4.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), JQAVH.rc_os_my_payment_name_initial));
            textView4.setText(AAnYcst.eszJ2B0a.jAM6dcNA(strYxejkub));
            imageView.setVisibility(4);
            textView4.setVisibility(i10);
            viewFindViewById.setVisibility(i10);
        }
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

    @Override // p237hm.Jg4Z0Io9, p298jm.SFMiYa
    public Map getSharedElementMap() {
        String strCeTXybVl;
        String strCeTXybVl2;
        String strCeTXybVl3;
        String strCeTXybVl4;
        String strCeTXybVl5;
        HashMap map = new HashMap(1);
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(VVpVRy.operator_logo) : null;
        View view2 = getView();
        View viewFindViewById2 = view2 != null ? view2.findViewById(VVpVRy.operator_name) : null;
        View view3 = getView();
        View viewFindViewById3 = view3 != null ? view3.findViewById(VVpVRy.recharge_number) : null;
        View view4 = getView();
        View viewFindViewById4 = view4 != null ? view4.findViewById(VVpVRy.operator_message) : null;
        View view5 = getView();
        View viewFindViewById5 = view5 != null ? view5.findViewById(VVpVRy.bg_operator_logo) : null;
        View view6 = getView();
        View viewFindViewById6 = view6 != null ? view6.findViewById(VVpVRy.voucher_code_recycler_view) : null;
        if (viewFindViewById != null) {
            String strCeTXybVl6 = B7egvu.ceTXybVl(viewFindViewById);
            if (strCeTXybVl6 != null) {
                map.put(strCeTXybVl6, viewFindViewById);
            }
            if (viewFindViewById2 != null && (strCeTXybVl5 = B7egvu.ceTXybVl(viewFindViewById2)) != null) {
                map.put(strCeTXybVl5, viewFindViewById2);
            }
            if (viewFindViewById3 != null && (strCeTXybVl4 = B7egvu.ceTXybVl(viewFindViewById3)) != null) {
                map.put(strCeTXybVl4, viewFindViewById3);
            }
            if (viewFindViewById4 != null && (strCeTXybVl3 = B7egvu.ceTXybVl(viewFindViewById4)) != null) {
                map.put(strCeTXybVl3, viewFindViewById4);
            }
            if (viewFindViewById5 != null && (strCeTXybVl2 = B7egvu.ceTXybVl(viewFindViewById5)) != null) {
                map.put(strCeTXybVl2, viewFindViewById5);
            }
            if (viewFindViewById6 != null && (strCeTXybVl = B7egvu.ceTXybVl(viewFindViewById6)) != null) {
                map.put(strCeTXybVl, viewFindViewById6);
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
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_storefront_electricity, container, false);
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
    /* JADX INFO: renamed from: wPmIc, reason: merged with bridge method [inline-methods] */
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
    public int getItemViewType(int position) {
        return position;
    }
}
