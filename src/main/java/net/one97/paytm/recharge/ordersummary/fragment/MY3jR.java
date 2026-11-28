package net.one97.paytm.recharge.ordersummary.fragment;

import B7.LNd998w;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.Slide;
import androidx.transition.TransitionSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.widget.CJRAmountView;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import p206gm.O5Z56VT6;
import p237hm.VI3TfJlk;
import p360lm.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\b\u0005*\u0001(\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0014¢\u0006\u0004\b \u0010\u0003J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0003R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/fragment/MY3jR;", "Lhm/VI3TfJlk;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "f5ULtAb", "()I", "onActivityCreated", "bdisc7a", "mJ8rD82V", "", "ofGNXQ6U", "()Ljava/lang/String;", "b4SuACK", "vxfwH", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "vtWRdB6", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "b2Rm3GCi", "s6YWl", "", "onBackPressed", "()Z", "rootView", "cAStK", "(Landroid/view/View;)V", "rqdlQdup", "net/one97/paytm/recharge/ordersummary/fragment/MY3jR$MY3jR", "dUMDR3", "Lnet/one97/paytm/recharge/ordersummary/fragment/MY3jR$MY3jR;", "adapter", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MY3jR extends VI3TfJlk {

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public C1960MY3jR adapter = new C1960MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            Fragment parentFragment = MY3jR.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Fragment parentFragment = MY3jR.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.recharge.ordersummary.fragment.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1960MY3jR extends RecyclerView.GU39Hcg {
        public C1960MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            ArrayList<CJRTransactionDetails> transactionDetails;
            W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
            CJRRefund refund = MY3jR.this.pI1P8L2().getRefund();
            Intrinsics.checkNotNullExpressionValue(refund, "getRefund(...)");
            mY3jR.n84TFkA9(refund);
            CJRRefund refund2 = MY3jR.this.pI1P8L2().getRefund();
            if (refund2 == null || (transactionDetails = refund2.getTransactionDetails()) == null) {
                return 0;
            }
            return transactionDetails.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(im.RFQ3AA8.MY3jR holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            CJRTransactionDetails cJRTransactionDetails = MY3jR.this.pI1P8L2().getRefund().getTransactionDetails().get(i10);
            Intrinsics.checkNotNullExpressionValue(cJRTransactionDetails, "get(...)");
            CJRRefund refund = MY3jR.this.pI1P8L2().getRefund();
            Intrinsics.checkNotNullExpressionValue(refund, "getRefund(...)");
            holder.n84TFkA9(holder, cJRTransactionDetails, refund);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public im.RFQ3AA8.MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(MY3jR.this.getContext()).inflate(SFMiYa.content_os_refund_status_list_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new im.RFQ3AA8.MY3jR(viewInflate, MY3jR.this.zHXKq7());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MY3jR mY3jR = MY3jR.this;
            mY3jR.mpAwBV(mY3jR.pI1P8L2());
        }
    }

    public final void b2Rm3GCi() {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.xAepMXB(new Slide(8388613));
        transitionSet.nZaGFW(375L);
        setReturnTransition(transitionSet);
    }

    public void b4SuACK() {
        String strValueOf;
        View view = getView();
        CJRAmountView cJRAmountView = view != null ? (CJRAmountView) view.findViewById(VVpVRy.total_amount) : null;
        if (cJRAmountView != null) {
            CJRRefund refund = pI1P8L2().getRefund();
            if (refund == null || (strValueOf = Double.valueOf(refund.getTotalRefund()).toString()) == null) {
                strValueOf = String.valueOf(pI1P8L2().getRefundAmount());
            }
            cJRAmountView.setText(AL02fFI.c1pvtY(strValueOf, true));
        }
    }

    @Override // p237hm.VI3TfJlk
    public void bdisc7a() {
        View view;
        int i10;
        TextView textView = (TextView) requireView().findViewById(VVpVRy.txt_status_header);
        ImageView imageView = (ImageView) requireView().findViewById(VVpVRy.operator_logo);
        TextView textView2 = (TextView) requireView().findViewById(VVpVRy.recharge_order_id);
        TextView textView3 = (TextView) requireView().findViewById(VVpVRy.recharge_order_time);
        RecyclerView recyclerView = (RecyclerView) requireView().findViewById(VVpVRy.lyt_refund_items);
        TextView textView4 = (TextView) requireView().findViewById(VVpVRy.refund_note);
        ImageView imageView2 = (ImageView) requireView().findViewById(VVpVRy.icon_order_optn);
        TextView textView5 = (TextView) requireView().findViewById(VVpVRy.txt_order_optn);
        ImageView imageView3 = (ImageView) requireView().findViewById(VVpVRy.action_next_order_optn);
        View viewFindViewById = requireView().findViewById(VVpVRy.divider_order_optn);
        View viewFindViewById2 = requireView().findViewById(VVpVRy.divider_order_actions);
        Context context = getContext();
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = context instanceof AJRechargeOrderSummaryActivity ? (AJRechargeOrderSummaryActivity) context : null;
        if (aJRechargeOrderSummaryActivity != null) {
            aJRechargeOrderSummaryActivity.pnM8H(0);
        }
        textView.setText(ofGNXQ6U());
        textView.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), JQAVH.recharge_order_cancelled));
        mJ8rD82V();
        CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView2.setText(cJROrderSummaryViewModelZHXKq7.oZ7qYn(contextRequireContext));
        CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq8 = zHXKq7();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        textView3.setText(cJROrderSummaryViewModelZHXKq8.hFmLjv(contextRequireContext2));
        textView3.setVisibility(8);
        String strYxejkub = zHXKq7().yxejkub(pI1P8L2());
        if (TextUtils.isEmpty(strYxejkub)) {
            view = viewFindViewById2;
            i10 = 0;
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        } else if (imageView != null) {
            view = viewFindViewById2;
            try {
                i10 = 0;
                try {
                    ExtensionsKt.dUI84(imageView, strYxejkub, JQAVH.color_ffffff, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL, new AAnYcst());
                    Unit unit = Unit.INSTANCE;
                } catch (Exception unused) {
                    Fragment parentFragment2 = getParentFragment();
                    if (parentFragment2 != null) {
                        parentFragment2.startPostponedEnterTransition();
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            } catch (Exception unused2) {
                i10 = 0;
            }
        } else {
            view = viewFindViewById2;
            i10 = 0;
        }
        b4SuACK();
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(this.adapter);
        if (pI1P8L2().getRefund() != null) {
            rqdlQdup();
            if (pI1P8L2().getRefund().getTransactionDetails() == null || pI1P8L2().getRefund().getTransactionDetails().size() <= 0) {
                CJRRechargeUtilities.INSTANCE.debugLog("InsuranceDetails : inflateView : has refund description : no trxn detail");
                gYrer6(this);
                recyclerView.setVisibility(8);
            } else {
                recyclerView.setVisibility(i10);
            }
        } else {
            CJRRechargeUtilities.INSTANCE.debugLog("InsuranceDetails : inflateView : has no refund");
            gYrer6(this);
        }
        imageView2.setImageResource(Bv3FS.ic_os_action_24x7_help);
        textView5.setText(getString(Gyx10a.v8_os_order_option_help));
        imageView3.setVisibility(8);
        viewFindViewById.setVisibility(8);
        vxfwH();
        if (textView4.getVisibility() == 0 || recyclerView.getVisibility() == 0) {
            view.setVisibility(i10);
        } else {
            view.setVisibility(8);
        }
    }

    public final void cAStK(View rootView) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = p497q7.Lx1jI.bsO5Vo(16);
        layoutParams.rightMargin = p497q7.Lx1jI.bsO5Vo(16);
        layoutParams.bottomMargin = p497q7.Lx1jI.bsO5Vo(8);
        View viewFindViewById = rootView.findViewById(VVpVRy.status_main);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(SFMiYa.content_os_order_actions_item, (ViewGroup) linearLayout, false);
        viewInflate.setLayoutParams(layoutParams);
        viewInflate.setOnClickListener(new RFQ3AA8());
        linearLayout.addView(viewInflate);
    }

    public int f5ULtAb() {
        return SFMiYa.content_os_insurance_cancelled_v8;
    }

    public void mJ8rD82V() {
        String merchantName;
        TextView textView = (TextView) requireView().findViewById(VVpVRy.operator_name);
        CJROrderSummaryProductDetail productDetail = pI1P8L2().getProductDetail();
        int i10 = Gyx10a.v8_os_order_details_other_insurance_Cancelled;
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        if (productDetail == null || (merchantName = productDetail.getMerchantName()) == null) {
            merchantName = "";
        }
        textView.setText(getString(i10, mY3jR.eszJ2B0a(merchantName)));
    }

    public String ofGNXQ6U() {
        String string;
        HashMap mapBaBvqf = GTMLoader.eszJ2B0a.baBvqf();
        CJROrderSummaryProductDetail productDetail = pI1P8L2().getProductDetail();
        if (productDetail == null || (string = Long.valueOf(productDetail.getVerticalId()).toString()) == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string) || mapBaBvqf == null || !mapBaBvqf.containsKey(string)) {
            String string2 = getString(Gyx10a.v8_os_status_item_cancelled);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String upperCase = string2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        String string3 = getString(Gyx10a.v8_os_header_title_Canceled_1, getString(Gyx10a.v8_os_other_items_insurance_title));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String upperCase2 = string3.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase2;
    }

    @Override // p237hm.VI3TfJlk, p237hm.I1KGSb0S, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Exception {
        removeProgressDialog();
        super.onActivityCreated(savedInstanceState);
    }

    @Override // p237hm.VI3TfJlk, Ml.GU39Hcg
    public boolean onBackPressed() {
        if (Nl.LNd998w.zDWsfFRp(requireContext()) == null) {
            return false;
        }
        Nl.LNd998w.zDWsfFRp(requireContext()).eLbhX59K(requireContext(), "order_detail_request");
        return false;
    }

    @Override // p237hm.VI3TfJlk, p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getShowOnlyItemDetails()) {
            return;
        }
        b2Rm3GCi();
    }

    @Override // p237hm.VI3TfJlk, p237hm.I1KGSb0S, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(SFMiYa.content_base_os_failed_pending_v8, container, false);
        View viewFindViewById = viewInflate.findViewById(VVpVRy.status_recharge_item);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        linearLayout.removeAllViews();
        LayoutInflater.from(viewInflate.getContext()).inflate(f5ULtAb(), (ViewGroup) linearLayout, true);
        Intrinsics.checkNotNull(viewInflate);
        cAStK(viewInflate);
        return viewInflate;
    }

    public final void rqdlQdup() {
        CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strPjLCAo = cJROrderSummaryViewModelZHXKq7.pjLCAo(contextRequireContext, pI1P8L2().getRefund());
        if (TextUtils.isEmpty(strPjLCAo)) {
            return;
        }
        String string = requireContext().getString(Gyx10a.v8_os_info_note);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string + " " + strPjLCAo);
        spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), JQAVH.recharge_506d85)), 0, string.length(), 33);
        spannableString.setSpan(new StyleSpan(1), 0, string.length(), 33);
        View view = getView();
        TextView textView = view != null ? (TextView) view.findViewById(VVpVRy.refund_note) : null;
        if (textView != null) {
            textView.setText(spannableString);
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    @Override // p237hm.VI3TfJlk
    public void s6YWl() {
        O5Z56VT6 mNeedHelpDialog = getMNeedHelpDialog();
        if (mNeedHelpDialog != null) {
            mNeedHelpDialog.zECWbFJ(false);
        }
    }

    @Override // p237hm.VI3TfJlk, p237hm.I1KGSb0S, p298jm.Lx1jI
    public void vtWRdB6(CJROrderSummary orderSummary) {
        Object next;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        if (getActivity() == null || getContext() == null || !isAdded()) {
            return;
        }
        ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
        Intrinsics.checkNotNullExpressionValue(orderedCartList, "getOrderedCartList(...)");
        Iterator<T> it2 = orderedCartList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((CJROrderedCart) next).getId() != pI1P8L2().getId());
        CJROrderedCart cJROrderedCart = (CJROrderedCart) next;
        if (cJROrderedCart == null) {
            super.vtWRdB6(orderSummary);
            return;
        }
        if (!zHXKq7().nZaGFW(pLwVUFgf(), cJROrderedCart)) {
            CJRRechargeUtilities.INSTANCE.debugLog("onOrderSummaryLoaded : has no refund description");
            gYrer6(this);
            return;
        }
        uQYm2Wum(cJROrderedCart);
        rqdlQdup();
        CJRRefund refund = cJROrderedCart.getRefund();
        ArrayList<CJRTransactionDetails> transactionDetails = refund != null ? refund.getTransactionDetails() : null;
        if (transactionDetails == null || transactionDetails.isEmpty()) {
            CJRRechargeUtilities.INSTANCE.debugLog("onOrderSummaryLoaded : has refund description & no trxn detail");
            gYrer6(this);
        } else {
            CJRRechargeUtilities.INSTANCE.debugLog("onOrderSummaryLoaded : has refund description & trxn detail");
            View view = getView();
            if (view != null && (viewFindViewById = view.findViewById(VVpVRy.lyt_refund_items)) != null) {
                viewFindViewById.setVisibility(0);
            }
        }
        this.adapter.notifyDataSetChanged();
    }

    public void vxfwH() {
    }
}
