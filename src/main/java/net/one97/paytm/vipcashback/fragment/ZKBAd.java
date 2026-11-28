package net.one97.paytm.vipcashback.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.paytm.utility.RoboTextView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.viewmodel.VoucherDealPagerViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010!R\u0016\u00105\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010*R\u0018\u00108\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R*\u0010@\u001a\u0016\u0012\u0004\u0012\u00020<\u0018\u00010;j\n\u0012\u0004\u0012\u00020<\u0018\u0001`=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR>\u0010I\u001a*\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020F\u0018\u00010;j\n\u0012\u0004\u0012\u00020F\u0018\u0001`=\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010P¨\u0006^"}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/ZKBAd;", "Lsd/HicDZW;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onBackPressed", "verQq", "(Landroid/view/View;)V", "xdu68", "eKMa02P", "", "tab", "parent", "iQdQxA", "(ILandroid/view/ViewGroup;)V", "ii763sXT", "nZA6mbkU", "", "njNibPNp", "Z", "isFromDrawer", "vo5p9AUA", "loadOnCreate", "", "gmzPK", "Ljava/lang/String;", "offerTagVal", "zYD7SXW6", "I", "vouchersTabIdx", "xINpNt2d", "offersTabIdx", "Lnet/one97/paytm/vipcashback/adapter/Bv3FS;", "fdmP9GD", "Lnet/one97/paytm/vipcashback/adapter/Bv3FS;", "pagerAdapter", "vskcqLTQ", "isHeaderTabVisible", "pz7TsV", "tabSelected", "dNE3s", "Landroid/view/ViewGroup;", "tabHeader", "i2VlO", "tabLayout", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/Facets;", "Lkotlin/collections/ArrayList;", "zigsCJW", "Ljava/util/ArrayList;", "facts", "Lnet/one97/paytm/vipcashback/viewmodel/VoucherDealPagerViewModel;", "ca3iT", "Lnet/one97/paytm/vipcashback/viewmodel/VoucherDealPagerViewModel;", "merchantVoucherViewModel", "Lkotlin/Function2;", "Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", "bBHqyf", "Lkotlin/jvm/functions/Function2;", "mVoucherFilterListener", "Landroidx/constraintlayout/widget/ConstraintLayout;", "xnFvJEz", "Landroidx/constraintlayout/widget/ConstraintLayout;", "pointsView", "Landroid/widget/ImageView;", "cOkM2", "Landroid/widget/ImageView;", "backArrow", "Landroidx/viewpager/widget/ViewPager;", "sRtu3PUY", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "Lcom/google/android/material/appbar/AppBarLayout;", "ytgMq", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "lw3QOa", "headerImage", "qLTwSRg", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZKBAd extends p562sd.HicDZW {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Function2 mVoucherFilterListener;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public ImageView backArrow;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public VoucherDealPagerViewModel merchantVoucherViewModel;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ViewGroup tabHeader;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public net.one97.paytm.vipcashback.adapter.Bv3FS pagerAdapter;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String offerTagVal;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ViewGroup tabLayout;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ImageView headerImage;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isFromDrawer;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int tabSelected;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public ViewPager viewPager;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean loadOnCreate;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isHeaderTabVisible;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final int offersTabIdx;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ConstraintLayout pointsView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public AppBarLayout appBarLayout;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int vouchersTabIdx = 1;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public ArrayList facts;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int kEFka3 = 8;

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.ZKBAd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZKBAd eszJ2B0a(boolean z10, boolean z11, int i10, String str) {
            ZKBAd zKBAd = new ZKBAd();
            Bundle bundle = new Bundle();
            bundle.putBoolean("KEY_IS_FROM_DRAWER", z10);
            bundle.putBoolean("LOAD_ON_CREATE_DATA", z11);
            bundle.putString("OFFER_TAG", str);
            bundle.putInt("fregment_index", i10);
            zKBAd.setArguments(bundle);
            return zKBAd;
        }

        public Companion() {
        }
    }

    public static final void aDAs2Wj(ZKBAd zKBAd, net.one97.paytm.vipcashback.helper.XbU7b t10) {
        final FragmentActivity activity;
        Intrinsics.checkNotNullParameter(t10, "t");
        if (t10 instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
            final FragmentActivity activity2 = zKBAd.getActivity();
            if (activity2 != null) {
                CommonMethods.eszJ2B0a.h50zL1N(activity2, new Function0() { // from class: net.one97.paytm.vipcashback.fragment.JmXmcSi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZKBAd.zHXKq7(activity2);
                    }
                });
                return;
            }
            return;
        }
        if (!(t10 instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) || (activity = zKBAd.getActivity()) == null) {
            return;
        }
        CommonMethods.eszJ2B0a.h50zL1N(activity, new Function0() { // from class: net.one97.paytm.vipcashback.fragment.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZKBAd.wfoNLtWI(activity);
            }
        });
    }

    public static final void awwDYus(ZKBAd zKBAd, View view) {
        zKBAd.nZA6mbkU();
    }

    public static final void bPMWP(ZKBAd zKBAd, View view, View view2) {
        zKBAd.eKMa02P(view);
    }

    public static final void cHqesYC(ZKBAd zKBAd, View view) {
        int i10 = zKBAd.vouchersTabIdx;
        ViewGroup viewGroup = zKBAd.tabHeader;
        Intrinsics.checkNotNull(viewGroup);
        zKBAd.iQdQxA(i10, viewGroup);
    }

    public static final void dtqdTx(ZKBAd zKBAd, ArrayList arrayList) {
        zKBAd.facts = arrayList;
    }

    public static final void eYV4OT(ZKBAd zKBAd, View view) {
        zKBAd.onBackPressed();
    }

    public static final void k5jtefQd(ZKBAd zKBAd, View view) {
        AppBarLayout appBarLayout = zKBAd.appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.setExpanded(true);
        int i10 = zKBAd.offersTabIdx;
        ViewGroup viewGroup = zKBAd.tabLayout;
        Intrinsics.checkNotNull(viewGroup);
        zKBAd.iQdQxA(i10, viewGroup);
    }

    public static final Unit l67YuttP(ZKBAd zKBAd, ArrayList arrayList, int i10) {
        ArrayList arrayListIvfTYNl;
        net.one97.paytm.vipcashback.adapter.Bv3FS bv3FS = zKBAd.pagerAdapter;
        if (((bv3FS == null || (arrayListIvfTYNl = bv3FS.ivfTYNl()) == null) ? 0 : arrayListIvfTYNl.size()) > 0) {
            net.one97.paytm.vipcashback.adapter.Bv3FS bv3FS2 = zKBAd.pagerAdapter;
            ArrayList arrayListIvfTYNl2 = bv3FS2 != null ? bv3FS2.ivfTYNl() : null;
            Intrinsics.checkNotNull(arrayListIvfTYNl2);
            Iterator it2 = arrayListIvfTYNl2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Fragment fragment = (Fragment) next;
                if (fragment instanceof net.one97.paytm.v2.features.cashbackoffers.ui.Qq2TyU2J) {
                    ((net.one97.paytm.v2.features.cashbackoffers.ui.Qq2TyU2J) fragment).aDOYv(arrayList, i10);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final void oTNo2(ZKBAd zKBAd, View view, View view2) {
        zKBAd.eKMa02P(view);
    }

    public static final void rVUZ0kT(ZKBAd zKBAd, View view) {
        AppBarLayout appBarLayout = zKBAd.appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.setExpanded(true);
        int i10 = zKBAd.vouchersTabIdx;
        ViewGroup viewGroup = zKBAd.tabLayout;
        Intrinsics.checkNotNull(viewGroup);
        zKBAd.iQdQxA(i10, viewGroup);
    }

    public static final void sxFvHXY(ZKBAd zKBAd, View view, AppBarLayout appBarLayout, int i10) {
        int iAbs = Math.abs(i10) - appBarLayout.getTotalScrollRange();
        ImageView imageView = null;
        if (iAbs == 0) {
            if (zKBAd.isHeaderTabVisible) {
                return;
            }
            ImageView imageView2 = zKBAd.headerImage;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImage");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(4);
            ViewGroup viewGroup = zKBAd.tabHeader;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            zKBAd.isHeaderTabVisible = true;
            zKBAd.ii763sXT(view);
            return;
        }
        if (zKBAd.isHeaderTabVisible) {
            ImageView imageView3 = zKBAd.headerImage;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImage");
            } else {
                imageView = imageView3;
            }
            imageView.setVisibility(0);
            ViewGroup viewGroup2 = zKBAd.tabHeader;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            zKBAd.isHeaderTabVisible = false;
            zKBAd.ii763sXT(view);
        }
    }

    public static final Unit wfoNLtWI(FragmentActivity fragmentActivity) {
        fragmentActivity.finish();
        return Unit.INSTANCE;
    }

    public static final void y2LsG(ZKBAd zKBAd, View view) {
        int i10 = zKBAd.offersTabIdx;
        ViewGroup viewGroup = zKBAd.tabHeader;
        Intrinsics.checkNotNull(viewGroup);
        zKBAd.iQdQxA(i10, viewGroup);
    }

    public static final Unit zHXKq7(FragmentActivity fragmentActivity) {
        fragmentActivity.finish();
        return Unit.INSTANCE;
    }

    public final void eKMa02P(View view) {
        androidx.lifecycle.ZKBAd zKBAdQ621agW;
        ArrayList arrayListIvfTYNl;
        CommonMethods.eszJ2B0a.jdF33N(view);
        net.one97.paytm.vipcashback.adapter.Bv3FS bv3FS = this.pagerAdapter;
        if (((bv3FS == null || (arrayListIvfTYNl = bv3FS.ivfTYNl()) == null) ? 0 : arrayListIvfTYNl.size()) > 0) {
            net.one97.paytm.vipcashback.adapter.Bv3FS bv3FS2 = this.pagerAdapter;
            ArrayList arrayListIvfTYNl2 = bv3FS2 != null ? bv3FS2.ivfTYNl() : null;
            Intrinsics.checkNotNull(arrayListIvfTYNl2);
            Iterator it2 = arrayListIvfTYNl2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Fragment fragment = (Fragment) next;
                if ((fragment instanceof net.one97.paytm.v2.features.cashbackoffers.ui.Qq2TyU2J) && this.facts != null && this.mVoucherFilterListener != null) {
                    net.one97.paytm.v2.features.cashbackoffers.ui.Qq2TyU2J qq2TyU2J = (net.one97.paytm.v2.features.cashbackoffers.ui.Qq2TyU2J) fragment;
                    VoucherDealPagerViewModel voucherDealPagerViewModel = this.merchantVoucherViewModel;
                    ArrayList arrayList = (voucherDealPagerViewModel == null || (zKBAdQ621agW = voucherDealPagerViewModel.q621agW()) == null) ? null : (ArrayList) zKBAdQ621agW.getValue();
                    Intrinsics.checkNotNull(arrayList);
                    Function2 function2 = this.mVoucherFilterListener;
                    Intrinsics.checkNotNull(function2);
                    qq2TyU2J.gQPRgpV(arrayList, function2);
                }
            }
        }
    }

    public final void iQdQxA(int tab, ViewGroup parent) {
        ViewGroup viewGroup;
        RoboTextView roboTextView;
        RoboTextView roboTextView2;
        RoboTextView roboTextView3;
        RoboTextView roboTextView4;
        ViewGroup viewGroup2;
        RoboTextView roboTextView5;
        RoboTextView roboTextView6;
        RoboTextView roboTextView7;
        RoboTextView roboTextView8;
        ViewPager viewPager = null;
        if (tab == this.offersTabIdx) {
            this.tabSelected = 0;
            Context context = getContext();
            if (context != null) {
                if (parent != null && (roboTextView8 = (RoboTextView) parent.findViewById(Mp.W7Cnq5.vouchersTab)) != null) {
                    roboTextView8.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.color_00b9f5));
                }
                if (parent != null && (roboTextView7 = (RoboTextView) parent.findViewById(Mp.W7Cnq5.vouchersTab)) != null) {
                    roboTextView7.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context, Mp.XbU7b.cashback_blue_border_right_round_bg));
                }
                if (parent != null && (roboTextView6 = (RoboTextView) parent.findViewById(Mp.W7Cnq5.offersTab)) != null) {
                    roboTextView6.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.white));
                }
                if (parent != null && (roboTextView5 = (RoboTextView) parent.findViewById(Mp.W7Cnq5.offersTab)) != null) {
                    roboTextView5.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context, Mp.XbU7b.cashback_filled_blue_left_round_bg));
                }
            }
            ViewPager viewPager2 = this.viewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            viewPager2.setCurrentItem(tab);
            if (parent != null && (viewGroup2 = (ViewGroup) parent.findViewById(Mp.W7Cnq5.filterLayout)) != null) {
                viewGroup2.setVisibility(8);
            }
            ViewPager viewPager3 = this.viewPager;
            if (viewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager = viewPager3;
            }
            viewPager.arrowScroll(17);
            return;
        }
        if (tab == this.vouchersTabIdx) {
            this.tabSelected = 1;
            Context context2 = getContext();
            if (context2 != null) {
                if (parent != null && (roboTextView4 = (RoboTextView) parent.findViewById(Mp.W7Cnq5.offersTab)) != null) {
                    roboTextView4.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, Kc.RFQ3AA8.color_00b9f5));
                }
                if (parent != null && (roboTextView3 = (RoboTextView) parent.findViewById(Mp.W7Cnq5.offersTab)) != null) {
                    roboTextView3.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context2, Mp.XbU7b.cashback_blue_border_left_round_bg));
                }
                if (parent != null && (roboTextView2 = (RoboTextView) parent.findViewById(Mp.W7Cnq5.vouchersTab)) != null) {
                    roboTextView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, Kc.RFQ3AA8.white));
                }
                if (parent != null && (roboTextView = (RoboTextView) parent.findViewById(Mp.W7Cnq5.vouchersTab)) != null) {
                    roboTextView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context2, Mp.XbU7b.cashback_filled_blue_right_round_bg));
                }
            }
            ViewPager viewPager4 = this.viewPager;
            if (viewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager4 = null;
            }
            viewPager4.setCurrentItem(tab);
            if (parent != null && (viewGroup = (ViewGroup) parent.findViewById(Mp.W7Cnq5.filterLayout)) != null) {
                viewGroup.setVisibility(0);
            }
            ViewPager viewPager5 = this.viewPager;
            if (viewPager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager = viewPager5;
            }
            viewPager.arrowScroll(66);
        }
    }

    public final void ii763sXT(View view) {
        ViewGroup viewGroup;
        if (this.isHeaderTabVisible && (viewGroup = this.tabHeader) != null) {
            int i10 = this.tabSelected;
            Intrinsics.checkNotNull(viewGroup);
            iQdQxA(i10, viewGroup);
        } else {
            ViewGroup viewGroup2 = this.tabLayout;
            if (viewGroup2 != null) {
                int i11 = this.tabSelected;
                Intrinsics.checkNotNull(viewGroup2);
                iQdQxA(i11, viewGroup2);
            }
        }
    }

    public final void nZA6mbkU() {
        Tp.N1vNRFSd n1vNRFSd;
        String strRD35B;
        if (getActivity() == null || (strRD35B = (n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a).rD35B()) == null || strRD35B.length() == 0) {
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(getActivity(), n1vNRFSd.rD35B());
    }

    public final void onBackPressed() {
        FragmentActivity activity;
        if (!(getActivity() instanceof AJRVIPCashBackActivity) || (activity = getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.isFromDrawer = arguments != null ? arguments.getBoolean("KEY_IS_FROM_DRAWER") : false;
        Bundle arguments2 = getArguments();
        this.loadOnCreate = arguments2 != null ? arguments2.getBoolean("LOAD_ON_CREATE_DATA") : false;
        Bundle arguments3 = getArguments();
        this.offerTagVal = arguments3 != null ? arguments3.getString("OFFER_TAG") : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(Mp.GU39Hcg.fragment_merchant_landing, (ViewGroup) null, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        ViewGroup viewGroup;
        ImageView imageView;
        ImageView imageView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.tabLayout = (ViewGroup) view.findViewById(Mp.W7Cnq5.tabLayoutMerchant);
        this.tabHeader = (ViewGroup) view.findViewById(Mp.W7Cnq5.tabLayoutHeader);
        this.pointsView = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.pointsView);
        ImageView imageView3 = (ImageView) view.findViewById(Mp.W7Cnq5.backArrow);
        this.backArrow = imageView3;
        net.one97.paytm.vipcashback.utils.RNKsLmd rNKsLmd = net.one97.paytm.vipcashback.utils.RNKsLmd.eszJ2B0a;
        ImageView imageView4 = null;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            imageView3 = null;
        }
        net.one97.paytm.vipcashback.utils.RNKsLmd.eLbhX59K(rNKsLmd, imageView3, 0, 2, null);
        this.viewPager = (ViewPager) view.findViewById(Mp.W7Cnq5.viewPager);
        this.appBarLayout = (AppBarLayout) view.findViewById(Mp.W7Cnq5.appBarLayout);
        this.headerImage = (ImageView) view.findViewById(Mp.W7Cnq5.headerImage);
        verQq(view);
        xdu68(view);
        ViewGroup viewGroup2 = this.tabLayout;
        if (viewGroup2 != null && (imageView2 = (ImageView) viewGroup2.findViewById(Mp.W7Cnq5.filter_image)) != null) {
            imageView2.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.color_1d2f54));
        }
        ViewGroup viewGroup3 = this.tabHeader;
        if (viewGroup3 != null && (imageView = (ImageView) viewGroup3.findViewById(Mp.W7Cnq5.filter_image)) != null) {
            imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.color_1d2f54));
        }
        ConstraintLayout constraintLayout = this.pointsView;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pointsView");
            constraintLayout = null;
        }
        ((ImageView) constraintLayout.findViewById(Mp.W7Cnq5.imageView)).setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.cashback_voucher_grey_color));
        ImageView imageView5 = this.backArrow;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            imageView5 = null;
        }
        ImageView imageView6 = this.backArrow;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            imageView6 = null;
        }
        imageView5.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageView6.getContext(), Mp.LNd998w.color_1d252d));
        ViewPager viewPager = this.viewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        Bundle arguments = getArguments();
        viewPager.setCurrentItem(arguments != null ? arguments.getInt("fregment_index", 0) : 0);
        Bundle arguments2 = getArguments();
        if ((arguments2 != null ? arguments2.getInt("fregment_index", 0) : 0) == 1 && (viewGroup = this.tabHeader) != null) {
            Intrinsics.checkNotNull(viewGroup);
            iQdQxA(1, viewGroup);
            ViewGroup viewGroup4 = (ViewGroup) view.findViewById(Mp.W7Cnq5.filterLayout);
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(0);
            }
        }
        if (Tp.N1vNRFSd.eszJ2B0a.pe41HzYS()) {
            ConstraintLayout constraintLayout2 = this.pointsView;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pointsView");
                constraintLayout2 = null;
            }
            constraintLayout2.setVisibility(8);
        } else {
            ConstraintLayout constraintLayout3 = this.pointsView;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pointsView");
                constraintLayout3 = null;
            }
            constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ZKBAd.awwDYus(this.njNibPNp, view2);
                }
            });
        }
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.zDWsfFRp(new AppBarLayout.N1vNRFSd() { // from class: net.one97.paytm.vipcashback.fragment.XR9Xco
            @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i10) {
                ZKBAd.sxFvHXY(this.njNibPNp, view, appBarLayout2, i10);
            }
        });
        ImageView imageView7 = this.backArrow;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            imageView7 = null;
        }
        imageView7.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ZKBAd.eYV4OT(this.njNibPNp, view2);
            }
        });
        if (this.headerImage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerImage");
        }
        p587t7.MY3jR mY3jR = p587t7.MY3jR.eszJ2B0a;
        ImageView imageView8 = this.headerImage;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerImage");
        } else {
            imageView4 = imageView8;
        }
        mY3jR.eLbhX59K("cashback_logo.webp", imageView4, Integer.valueOf(Mp.XbU7b.cashback_placeholder));
    }

    public final void verQq(View view) {
        androidx.lifecycle.ZKBAd zKBAdQ621agW;
        androidx.lifecycle.ZKBAd zKBAdPCNha;
        VoucherDealPagerViewModel voucherDealPagerViewModel;
        Context contextRequireContext = requireContext();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.pagerAdapter = new net.one97.paytm.vipcashback.adapter.Bv3FS(contextRequireContext, childFragmentManager, this.isFromDrawer, this.loadOnCreate, this.offerTagVal);
        ViewPager viewPager = this.viewPager;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setOffscreenPageLimit(1);
        ViewPager viewPager3 = this.viewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        viewPager3.setAdapter(this.pagerAdapter);
        ViewPager viewPager4 = this.viewPager;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager2 = viewPager4;
        }
        viewPager2.addOnPageChangeListener(new AAnYcst(view));
        this.merchantVoucherViewModel = (VoucherDealPagerViewModel) androidx.lifecycle.FtRxP0tp.eLbhX59K(requireActivity()).eszJ2B0a(VoucherDealPagerViewModel.class);
        FragmentActivity activity = getActivity();
        if (activity != null && (voucherDealPagerViewModel = this.merchantVoucherViewModel) != null) {
            voucherDealPagerViewModel.pRC4y(new net.one97.paytm.v2.features.cashbackoffers.repo.RFQ3AA8(activity));
        }
        VoucherDealPagerViewModel voucherDealPagerViewModel2 = this.merchantVoucherViewModel;
        if (voucherDealPagerViewModel2 != null) {
            voucherDealPagerViewModel2.wsnPLH();
        }
        VoucherDealPagerViewModel voucherDealPagerViewModel3 = this.merchantVoucherViewModel;
        if (voucherDealPagerViewModel3 != null && (zKBAdPCNha = voucherDealPagerViewModel3.pCNha()) != null) {
            zKBAdPCNha.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.fragment.GMtmhHQ
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    ZKBAd.aDAs2Wj(this.njNibPNp, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
                }
            });
        }
        this.mVoucherFilterListener = new Function2() { // from class: net.one97.paytm.vipcashback.fragment.O5Z56VT6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ZKBAd.l67YuttP(this.njNibPNp, (ArrayList) obj, ((Integer) obj2).intValue());
            }
        };
        VoucherDealPagerViewModel voucherDealPagerViewModel4 = this.merchantVoucherViewModel;
        if (voucherDealPagerViewModel4 == null || (zKBAdQ621agW = voucherDealPagerViewModel4.q621agW()) == null) {
            return;
        }
        zKBAdQ621agW.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.fragment.AXWzg4r
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ZKBAd.dtqdTx(this.njNibPNp, (ArrayList) obj);
            }
        });
    }

    public final void xdu68(final View view) {
        ViewGroup viewGroup = this.tabHeader;
        if (viewGroup != null) {
            RoboTextView roboTextView = (RoboTextView) viewGroup.findViewById(Mp.W7Cnq5.vouchersTab);
            if (roboTextView != null) {
                roboTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.LksRT6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ZKBAd.cHqesYC(this.njNibPNp, view2);
                    }
                });
            }
            RoboTextView roboTextView2 = (RoboTextView) viewGroup.findViewById(Mp.W7Cnq5.offersTab);
            if (roboTextView2 != null) {
                roboTextView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.RkdvoZ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ZKBAd.y2LsG(this.njNibPNp, view2);
                    }
                });
            }
            int i10 = Mp.W7Cnq5.filterLayout;
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(i10);
            if (viewGroup2 != null) {
                viewGroup2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.IMpOqqn
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ZKBAd.bPMWP(this.njNibPNp, view, view2);
                    }
                });
            }
            ViewGroup viewGroup3 = (ViewGroup) viewGroup.findViewById(i10);
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
        }
        ViewGroup viewGroup4 = this.tabLayout;
        if (viewGroup4 != null) {
            RoboTextView roboTextView3 = (RoboTextView) viewGroup4.findViewById(Mp.W7Cnq5.vouchersTab);
            if (roboTextView3 != null) {
                roboTextView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.PGzD6265
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ZKBAd.rVUZ0kT(this.njNibPNp, view2);
                    }
                });
            }
            RoboTextView roboTextView4 = (RoboTextView) viewGroup4.findViewById(Mp.W7Cnq5.offersTab);
            if (roboTextView4 != null) {
                roboTextView4.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.AliKj1I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ZKBAd.k5jtefQd(this.njNibPNp, view2);
                    }
                });
            }
            int i11 = Mp.W7Cnq5.filterLayout;
            ViewGroup viewGroup5 = (ViewGroup) viewGroup4.findViewById(i11);
            if (viewGroup5 != null) {
                viewGroup5.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.ItX6BnZf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ZKBAd.oTNo2(this.njNibPNp, view, view2);
                    }
                });
            }
            ViewGroup viewGroup6 = (ViewGroup) viewGroup4.findViewById(i11);
            if (viewGroup6 != null) {
                viewGroup6.setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ViewPager.HicDZW {
        public final /* synthetic */ View vo5p9AUA;

        public AAnYcst(View view) {
            this.vo5p9AUA = view;
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(int i10) {
            if (ZKBAd.this.isHeaderTabVisible) {
                ZKBAd zKBAd = ZKBAd.this;
                View viewFindViewById = this.vo5p9AUA.findViewById(Mp.W7Cnq5.tabLayoutHeader);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                zKBAd.iQdQxA(i10, (ViewGroup) viewFindViewById);
                return;
            }
            ZKBAd zKBAd2 = ZKBAd.this;
            View viewFindViewById2 = this.vo5p9AUA.findViewById(Mp.W7Cnq5.tabLayoutMerchant);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            zKBAd2.iQdQxA(i10, (ViewGroup) viewFindViewById2);
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
