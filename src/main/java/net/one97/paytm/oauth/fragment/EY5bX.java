package net.one97.paytm.oauth.fragment;

import android.R;
import android.app.Application;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.widgets.CirclePageIndicator;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.viewmodel.SignUpBottomViewModel;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u0019\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR&\u0010%\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lnet/one97/paytm/oauth/fragment/EY5bX;", "Lnet/one97/paytm/oauth/fragment/BaseBottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initViews", "setListeners", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onDestroy", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "onDestroyView", "Lnet/one97/paytm/oauth/viewmodel/SignUpBottomViewModel;", "njNibPNp", "Lnet/one97/paytm/oauth/viewmodel/SignUpBottomViewModel;", "signUpViewModel", "Ljava/util/ArrayList;", "Lnet/one97/paytm/oauth/fragment/Qq2TyU2J;", "Lkotlin/collections/ArrayList;", "vo5p9AUA", "Ljava/util/ArrayList;", "dataList", "Llg/AAnYcst;", "gmzPK", "Llg/AAnYcst;", "pagerAdapter", "", "zYD7SXW6", "Z", "isUserAction$oauth_release", "()Z", "oBgel", "(Z)V", "isUserAction", "Lmg/GU39Hcg;", "xINpNt2d", "Lmg/GU39Hcg;", "binding", "", "fdmP9GD", "Ljava/lang/String;", RkpDetection.RKP_TAG, "vskcqLTQ", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EY5bX extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public p354lg.AAnYcst pagerAdapter;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public SignUpBottomViewModel signUpViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public p385mg.GU39Hcg binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isUserAction;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int pz7TsV = 8;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList dataList = new ArrayList();

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String TAG = "SignUpBottomDialogFragment";

    /* JADX INFO: renamed from: net.one97.paytm.oauth.fragment.EY5bX$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EY5bX eszJ2B0a() {
            return new EY5bX();
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void dxmdhl6(EY5bX eY5bX, p261ig.JmXmcSi jmXmcSi) {
        CirclePageIndicator circlePageIndicator;
        CirclePageIndicator circlePageIndicator2;
        if (jmXmcSi == null || jmXmcSi.eszJ2B0a != 101) {
            return;
        }
        T t10 = jmXmcSi.aXYSYCVY;
        Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type com.paytm.network.model.IJRPaytmDataModel");
        try {
            ArrayList<CJRHomePageItem> homePageItemList = ((CJRHomePageV2) ((IJRPaytmDataModel) t10)).mPage.get(0).mHomePageLayoutList.get(0).getHomePageItemList();
            if (homePageItemList == null || homePageItemList.size() <= 0) {
                return;
            }
            int size = homePageItemList.size();
            for (int i10 = 0; i10 < size; i10++) {
                CJRHomePageItem cJRHomePageItem = homePageItemList.get(i10);
                ArrayList arrayList = eY5bX.dataList;
                String imageUrl = cJRHomePageItem.getImageUrl();
                Intrinsics.checkNotNullExpressionValue(imageUrl, "getImageUrl(...)");
                String url = cJRHomePageItem.getURL();
                Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
                arrayList.add(new Qq2TyU2J(imageUrl, url, 0));
            }
            p354lg.AAnYcst aAnYcst = eY5bX.pagerAdapter;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                aAnYcst = null;
            }
            aAnYcst.notifyDataSetChanged();
            if (eY5bX.dataList.size() > 1) {
                p385mg.GU39Hcg gU39Hcg = eY5bX.binding;
                if (gU39Hcg == null || (circlePageIndicator2 = gU39Hcg.fdmP9GD) == null) {
                    return;
                }
                circlePageIndicator2.setVisibility(0);
                return;
            }
            p385mg.GU39Hcg gU39Hcg2 = eY5bX.binding;
            if (gU39Hcg2 == null || (circlePageIndicator = gU39Hcg2.fdmP9GD) == null) {
                return;
            }
            circlePageIndicator.setVisibility(4);
        } catch (Exception e10) {
            String str = eY5bX.TAG;
            if (e10.getMessage() == null) {
                e10.toString();
            }
        }
    }

    private final void initViews() {
        ViewPager viewPager;
        CirclePageIndicator circlePageIndicator;
        CirclePageIndicator circlePageIndicator2;
        ViewPager viewPager2;
        p354lg.AAnYcst aAnYcst = new p354lg.AAnYcst(this, this.dataList);
        this.pagerAdapter = aAnYcst;
        p385mg.GU39Hcg gU39Hcg = this.binding;
        if (gU39Hcg != null && (viewPager2 = gU39Hcg.xINpNt2d) != null) {
            viewPager2.setAdapter(aAnYcst);
        }
        p385mg.GU39Hcg gU39Hcg2 = this.binding;
        if (gU39Hcg2 != null && (circlePageIndicator2 = gU39Hcg2.fdmP9GD) != null) {
            circlePageIndicator2.setViewPager(gU39Hcg2 != null ? gU39Hcg2.xINpNt2d : null);
        }
        p385mg.GU39Hcg gU39Hcg3 = this.binding;
        if (gU39Hcg3 != null && (circlePageIndicator = gU39Hcg3.fdmP9GD) != null) {
            circlePageIndicator.setVisibility(4);
        }
        p385mg.GU39Hcg gU39Hcg4 = this.binding;
        if (gU39Hcg4 == null || (viewPager = gU39Hcg4.xINpNt2d) == null) {
            return;
        }
        viewPager.addOnPageChangeListener(new AAnYcst());
    }

    public static final void oXxpXY(DialogInterface dialogInterface) {
        View viewFindViewById;
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        Window window = bottomSheetDialog.getWindow();
        if (window != null && (viewFindViewById = window.findViewById(g13xi.W7Cnq5.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
        View viewFindViewById2 = bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById2);
        BottomSheetBehavior.from(viewFindViewById2).setState(3);
    }

    private final void setListeners() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        p385mg.GU39Hcg gU39Hcg = this.binding;
        if (gU39Hcg != null && (appCompatTextView2 = gU39Hcg.vo5p9AUA) != null) {
            appCompatTextView2.setOnClickListener(this);
        }
        p385mg.GU39Hcg gU39Hcg2 = this.binding;
        if (gU39Hcg2 == null || (appCompatTextView = gU39Hcg2.zYD7SXW6) == null) {
            return;
        }
        appCompatTextView.setOnClickListener(this);
    }

    public final void oBgel(boolean z10) {
        this.isUserAction = z10;
    }

    @Override // net.one97.paytm.oauth.fragment.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initViews();
        setListeners();
        FragmentActivity activity = getActivity();
        SignUpBottomViewModel signUpBottomViewModel = null;
        Application application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application);
        SignUpBottomViewModel signUpBottomViewModel2 = (SignUpBottomViewModel) new KpPYc30(this, new Bg.MY3jR(application, new String[0])).eszJ2B0a(SignUpBottomViewModel.class);
        this.signUpViewModel = signUpBottomViewModel2;
        if (signUpBottomViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signUpViewModel");
        } else {
            signUpBottomViewModel = signUpBottomViewModel2;
        }
        signUpBottomViewModel.hdY4U1I().observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.oauth.fragment.GMtmhHQ
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                EY5bX.dxmdhl6(this.njNibPNp, (p261ig.JmXmcSi) obj);
            }
        });
        BaseBottomSheetDialogFragment.sendGAEvent$default(this, "/signup_prompt", "signup_prompt", "signup_popup_loaded", null, null, 24, null);
        sendOpenScreenEvent("/signup_prompt");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.isUserAction = true;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = p261ig.VI3TfJlk.btnCreateAccount;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            BaseBottomSheetDialogFragment.sendGAEvent$default(this, "/signup_prompt", "signup_prompt", "create_account_clicked", null, null, 24, null);
            Bundle bundle = new Bundle();
            dismissAllowingStateLoss();
            OauthModule.uTIfLNK0().launchAJRAuthActivity(getContext(), bundle);
            return;
        }
        int i11 = p261ig.VI3TfJlk.txtDoItLater;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            BaseBottomSheetDialogFragment.sendGAEvent$default(this, "/signup_prompt", "signup_prompt", "do_it_later_clicked", null, null, 24, null);
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.oauth.fragment.ZKBAd
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    EY5bX.oXxpXY(dialogInterface);
                }
            });
        }
        p385mg.GU39Hcg gU39HcgELbhX59K = p385mg.GU39Hcg.eLbhX59K(getLayoutInflater(), container, false);
        this.binding = gU39HcgELbhX59K;
        if (gU39HcgELbhX59K != null) {
            return gU39HcgELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        M7.U080F.eszJ2B0a.n84TFkA9();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
            if (!this.isUserAction) {
                BaseBottomSheetDialogFragment.sendGAEvent$default(this, "/signup_prompt", "signup_prompt", "popup_discarded", null, null, 24, null);
            }
        } catch (Exception e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        }
        super.onDismiss(dialog);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ViewPager.HicDZW {
        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
