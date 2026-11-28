package p237hm;

import B7.LNd998w;
import B7.RFQ3AA8;
import Ml.JQAVH;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.B7egvu;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.model.CJRContributionData;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJROrderActionsListView;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.storefront.utils.SFConstants;
import p298jm.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u00012\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0004B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u001b\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lhm/PGzD6265;", "Lhm/Jg4Z0Io9;", "Ljm/SFMiYa;", "Landroid/view/View$OnClickListener;", "Landroidx/lifecycle/RNKsLmd;", "Lom/RFQ3AA8;", "<init>", "()V", "", "stopShimmerAnimation", "startShimmerAnimation", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "fNlKEW8", "(Landroid/view/View;)V", "t", "dxmdhl6", "(Lom/RFQ3AA8;)V", "v", "onClick", "", "", "getSharedElementMap", "()Ljava/util/Map;", "Lnet/one97/paytm/recharge/model/CJRContributionData;", "contributionData", "oBgel", "(Lnet/one97/paytm/recharge/model/CJRContributionData;)V", "Landroidx/constraintlayout/widget/Group;", "i2VlO", "Landroidx/constraintlayout/widget/Group;", "groupWithTotalContribution", "zigsCJW", "groupWithoutTotalContribution", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ca3iT", "Landroidx/constraintlayout/widget/ConstraintLayout;", "real_contribution_details", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "bBHqyf", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "shimmer_contribution_details", "hm/PGzD6265$MY3jR", "xnFvJEz", "Lhm/PGzD6265$MY3jR;", "imageUrlGroupCarePicassoCallback", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PGzD6265 extends Jg4Z0Io9 implements SFMiYa, View.OnClickListener, RNKsLmd {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ShimmerFrameLayout shimmer_contribution_details;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ConstraintLayout real_contribution_details;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Group groupWithTotalContribution;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final MY3jR imageUrlGroupCarePicassoCallback = new MY3jR();

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Group groupWithoutTotalContribution;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public MY3jR() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            ImageView imageView;
            ShimmerFrameLayout shimmerFrameLayout;
            ShimmerFrameLayout shimmerFrameLayout2;
            View view = PGzD6265.this.getView();
            if (view != null && (shimmerFrameLayout2 = (ShimmerFrameLayout) view.findViewById(VVpVRy.shimmer_image_group_care)) != null) {
                shimmerFrameLayout2.mTWLV();
            }
            View view2 = PGzD6265.this.getView();
            if (view2 != null && (shimmerFrameLayout = (ShimmerFrameLayout) view2.findViewById(VVpVRy.shimmer_image_group_care)) != null) {
                shimmerFrameLayout.setVisibility(8);
            }
            View view3 = PGzD6265.this.getView();
            if (view3 == null || (imageView = (ImageView) view3.findViewById(VVpVRy.img_action_base)) == null) {
                return;
            }
            imageView.setVisibility(0);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ImageView imageView;
            ShimmerFrameLayout shimmerFrameLayout;
            ShimmerFrameLayout shimmerFrameLayout2;
            View view = PGzD6265.this.getView();
            if (view != null && (shimmerFrameLayout2 = (ShimmerFrameLayout) view.findViewById(VVpVRy.shimmer_image_group_care)) != null) {
                shimmerFrameLayout2.mTWLV();
            }
            View view2 = PGzD6265.this.getView();
            if (view2 != null && (shimmerFrameLayout = (ShimmerFrameLayout) view2.findViewById(VVpVRy.shimmer_image_group_care)) != null) {
                shimmerFrameLayout.setVisibility(8);
            }
            View view3 = PGzD6265.this.getView();
            if (view3 == null || (imageView = (ImageView) view3.findViewById(VVpVRy.img_action_base)) == null) {
                return;
            }
            imageView.setVisibility(8);
        }
    }

    public static final void oXxpXY(ImageView imageView, String str) {
        if (imageView != null) {
            if (str == null) {
                str = "";
            }
            try {
                ExtensionsKt.rjljd6i(imageView, str, new AAnYcst());
            } catch (Exception unused) {
            }
        }
    }

    private final void startShimmerAnimation() {
        ConstraintLayout constraintLayout = this.real_contribution_details;
        if (constraintLayout != null) {
            ExtensionsKt.eszJ2B0a(constraintLayout);
        }
        try {
            ShimmerFrameLayout shimmerFrameLayout = this.shimmer_contribution_details;
            if (shimmerFrameLayout != null) {
                ExtensionsKt.qLLw0g(shimmerFrameLayout);
            }
            ShimmerFrameLayout shimmerFrameLayout2 = this.shimmer_contribution_details;
            if (shimmerFrameLayout2 != null) {
                shimmerFrameLayout2.yxejkub();
            }
        } catch (Exception unused) {
            ShimmerFrameLayout shimmerFrameLayout3 = this.shimmer_contribution_details;
            if (shimmerFrameLayout3 != null) {
                ExtensionsKt.qLLw0g(shimmerFrameLayout3);
            }
        }
    }

    private final void stopShimmerAnimation() {
        Group group;
        ConstraintLayout constraintLayout = this.real_contribution_details;
        if (constraintLayout != null) {
            ExtensionsKt.qLLw0g(constraintLayout);
        }
        try {
            ShimmerFrameLayout shimmerFrameLayout = this.shimmer_contribution_details;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.mTWLV();
            }
            ShimmerFrameLayout shimmerFrameLayout2 = this.shimmer_contribution_details;
            if (shimmerFrameLayout2 != null) {
                ExtensionsKt.eszJ2B0a(shimmerFrameLayout2);
            }
        } catch (Exception unused) {
            ShimmerFrameLayout shimmerFrameLayout3 = this.shimmer_contribution_details;
            if (shimmerFrameLayout3 != null) {
                ExtensionsKt.eszJ2B0a(shimmerFrameLayout3);
            }
        }
        p451om.RFQ3AA8 rfq3aa8 = (p451om.RFQ3AA8) catQJwg().getContributionData().getValue();
        if ((rfq3aa8 != null ? (CJRContributionData) rfq3aa8.eszJ2B0a() : null) != null || (group = this.groupWithoutTotalContribution) == null) {
            return;
        }
        group.setVisibility(0);
    }

    @Override // androidx.lifecycle.RNKsLmd
    /* JADX INFO: renamed from: dxmdhl6, reason: merged with bridge method [inline-methods] */
    public void onChanged(p451om.RFQ3AA8 t10) {
        String strAXYSYCVY = t10 != null ? t10.aXYSYCVY() : null;
        if (!Intrinsics.areEqual(strAXYSYCVY, "fetch_total_contribution")) {
            if (Intrinsics.areEqual(strAXYSYCVY, "tag.contribution.data.request.loader")) {
                startShimmerAnimation();
            }
        } else {
            if (!(t10.eszJ2B0a() instanceof CJRContributionData) || !isAdded() || isDetached() || getContext() == null) {
                stopShimmerAnimation();
                return;
            }
            Object objEszJ2B0a = t10.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.recharge.model.CJRContributionData");
            oBgel((CJRContributionData) objEszJ2B0a);
        }
    }

    @Override // p237hm.Jg4Z0Io9
    public void fNlKEW8(View view) {
        CJROSActionResponseV2 itemLevelActions;
        List<CJROSActionItemV2> actions;
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) view.findViewById(VVpVRy.operator_logo);
        TextView textView = (TextView) view.findViewById(VVpVRy.operator_name);
        TextView textView2 = (TextView) view.findViewById(VVpVRy.tv_contibution_amount);
        TextView textView3 = (TextView) view.findViewById(VVpVRy.tv_contibution_amount_2);
        this.groupWithTotalContribution = (Group) view.findViewById(VVpVRy.group_with_total_contribution);
        this.groupWithoutTotalContribution = (Group) view.findViewById(VVpVRy.group_without_total_contribution);
        CJROrderedCart cJROrderedCartZnIff = catQJwg().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) catQJwg().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff.getId()));
        p451om.RFQ3AA8 rfq3aa8 = (p451om.RFQ3AA8) catQJwg().getContributionData().getValue();
        ArrayList arrayList = null;
        if ((rfq3aa8 != null ? (CJRContributionData) rfq3aa8.eszJ2B0a() : null) != null) {
            Object objEszJ2B0a = rfq3aa8.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a);
            oBgel((CJRContributionData) objEszJ2B0a);
        } else if (getContext() instanceof JQAVH) {
            catQJwg().getContributionData().observe(getViewLifecycleOwner(), this);
            catQJwg().getContributionData().setValue(new p451om.RFQ3AA8("tag.contribution.data.request.loader", null));
            CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg = catQJwg();
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.common.listener.IJRRechargeXVolleyListener");
            cJROrderSummaryViewModelCatQJwg.oG3PNj("fetch_total_contribution", (JQAVH) context, p481pm.AAnYcst.eszJ2B0a.rtsRj());
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg2 = catQJwg();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(cJROrderSummaryViewModelCatQJwg2.zlPyDfl(contextRequireContext));
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg3 = catQJwg();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String strZPJpxWz = cJROrderSummaryViewModelCatQJwg3.zPJpxWz(contextRequireContext2, cJROrderedCartZnIff);
        textView2.setText(strZPJpxWz);
        textView3.setText(strZPJpxWz);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(VVpVRy.content_child_container);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view.findViewById(VVpVRy.shimmer_image_group_care);
        final ImageView imageView2 = (ImageView) view.findViewById(VVpVRy.img_action_base);
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa9 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa9.mTWLV(constraintLayout);
        rfq3aa9.gOqrBax(imageView2.getId(), "343:142");
        rfq3aa9.rjljd6i(constraintLayout);
        if (getParentFragment() != null && (getParentFragment() instanceof p298jm.RFQ3AA8)) {
            if (cJROSActionResponseV2 != null && (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) != null && (actions = itemLevelActions.getActions()) != null) {
                arrayList = new ArrayList();
                for (Object obj : actions) {
                    if (StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_PRO_SHARE(), ((CJROSActionItemV2) obj).getmType(), true)) {
                        arrayList.add(obj);
                    }
                }
            }
            if (arrayList == null || arrayList.size() != 1) {
                shimmerFrameLayout.mTWLV();
                shimmerFrameLayout.setVisibility(8);
                imageView2.setVisibility(8);
            } else {
                String imageUrlGroupCare = ((CJROSActionItemV2) arrayList.get(0)).getImageUrlGroupCare();
                if (TextUtils.isEmpty(imageUrlGroupCare)) {
                    shimmerFrameLayout.mTWLV();
                    shimmerFrameLayout.setVisibility(8);
                    imageView2.setVisibility(8);
                } else {
                    shimmerFrameLayout.yxejkub();
                    if (imageUrlGroupCare == null) {
                        imageUrlGroupCare = "";
                    }
                    try {
                        ExtensionsKt.rjljd6i(imageView2, imageUrlGroupCare, this.imageUrlGroupCarePicassoCallback);
                        Unit unit = Unit.INSTANCE;
                    } catch (Exception unused) {
                        shimmerFrameLayout.mTWLV();
                        shimmerFrameLayout.setVisibility(8);
                        imageView2.setVisibility(8);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                final String imageUrlShare = ((CJROSActionItemV2) arrayList.get(0)).getImageUrlShare();
                if (!TextUtils.isEmpty(imageUrlShare)) {
                    AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: hm.IMpOqqn
                        @Override // java.lang.Runnable
                        public final void run() {
                            PGzD6265.oXxpXY(imageView2, imageUrlShare);
                        }
                    });
                }
                TextView textView4 = (TextView) view.findViewById(VVpVRy.action_btn_base);
                textView4.setTag(new Pair(((CJROSActionItemV2) arrayList.get(0)).getmType(), arrayList.get(0)));
                textView4.setOnClickListener(this);
                textView4.setText(((CJROSActionItemV2) arrayList.get(0)).getLabel());
                textView4.setVisibility(0);
            }
        }
        String strYxejkub = catQJwg().yxejkub(cJROrderedCartZnIff);
        if (TextUtils.isEmpty(strYxejkub) || imageView == null) {
            return;
        }
        try {
            ExtensionsKt.osx7Pl0E(imageView, strYxejkub, net.one97.paytm.recharge.JQAVH.color_ffffff, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL);
        } catch (Exception unused2) {
        }
    }

    @Override // p237hm.Jg4Z0Io9, p298jm.SFMiYa
    public Map getSharedElementMap() {
        String strCeTXybVl;
        String strCeTXybVl2;
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(VVpVRy.operator_logo) : null;
        View view2 = getView();
        View viewFindViewById2 = view2 != null ? view2.findViewById(VVpVRy.operator_name) : null;
        View view3 = getView();
        View viewFindViewById3 = view3 != null ? view3.findViewById(VVpVRy.bg_operator_logo) : null;
        HashMap map = new HashMap(1);
        if (viewFindViewById != null) {
            String strCeTXybVl3 = B7egvu.ceTXybVl(viewFindViewById);
            if (strCeTXybVl3 != null) {
                map.put(strCeTXybVl3, viewFindViewById);
            }
            if (viewFindViewById2 != null && (strCeTXybVl2 = B7egvu.ceTXybVl(viewFindViewById2)) != null) {
                map.put(strCeTXybVl2, viewFindViewById2);
            }
            if (viewFindViewById3 != null && (strCeTXybVl = B7egvu.ceTXybVl(viewFindViewById3)) != null) {
                map.put(strCeTXybVl, viewFindViewById3);
            }
            if (getItemActionsView() != null) {
                CJRRechargeItemActionsListView itemActionsView = getItemActionsView();
                Intrinsics.checkNotNull(itemActionsView);
                map.putAll(itemActionsView.getSharedElementMap());
            }
        }
        return map;
    }

    public final void oBgel(CJRContributionData contributionData) {
        stopShimmerAnimation();
        if (getView() == null) {
            return;
        }
        TextView textView = (TextView) requireView().findViewById(VVpVRy.tv_total_contribution_amount);
        CJROrderedCart cJROrderedCartZnIff = catQJwg().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROrderSummaryViewModel cJROrderSummaryViewModelCatQJwg = catQJwg();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strDUI84 = cJROrderSummaryViewModelCatQJwg.dUI84(contextRequireContext, contributionData, cJROrderedCartZnIff);
        if (TextUtils.isEmpty(strDUI84)) {
            Group group = this.groupWithoutTotalContribution;
            if (group != null) {
                group.setVisibility(0);
                return;
            }
            return;
        }
        textView.setText(strDUI84);
        textView.setVisibility(0);
        ((TextView) requireView().findViewById(VVpVRy.title_total_contribution)).setVisibility(0);
        Group group2 = this.groupWithTotalContribution;
        if (group2 != null) {
            group2.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.action_btn_base;
        if (numValueOf != null && numValueOf.intValue() == i10 && getParentFragment() != null && (getParentFragment() instanceof p298jm.RFQ3AA8)) {
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            CJROrderActionsListView orderActionsView = ((p298jm.RFQ3AA8) parentFragment).getOrderActionsView();
            if (orderActionsView != null) {
                orderActionsView.onClick(v10);
            }
        }
    }

    @Override // p237hm.Jg4Z0Io9, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_storefront_pm_care_fund, container, false);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
        }
    }
}
