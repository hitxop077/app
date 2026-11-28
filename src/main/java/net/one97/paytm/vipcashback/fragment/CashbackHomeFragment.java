package net.one97.paytm.vipcashback.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0005H\u0002¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0005H\u0002¢\u0006\u0004\b1\u0010\u0004R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\"\u0010:\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010.R\u0016\u0010=\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00103R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00106R\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/CashbackHomeFragment;", "Lsd/HicDZW;", "Lnet/one97/paytm/common/entity/home/ITabFragment;", "<init>", "()V", "", "fNlKEW8", "", "lF33E", "()I", "zECWbFJ", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "", "getStorefrontUIType", "()Ljava/lang/String;", "url", "onDeeplink", "(Ljava/lang/String;)V", "", "isCurrentFragment", "onForeGround", "(Z)V", "onHomeSettle", "onTabReSelected", "onDestroyView", "onTabSelected", "onResume", "Landroidx/recyclerview/widget/RecyclerView;", "onRVScroll", "()Landroidx/recyclerview/widget/RecyclerView;", "root", "dxmdhl6", "(Landroid/view/View;)V", "oXxpXY", "oBgel", "wPmIc", "njNibPNp", "I", "refreshState", "vo5p9AUA", "Landroid/view/View;", "mEx3H", "()Landroid/view/View;", "zQo6G", "rootView", "gmzPK", "Ljava/lang/String;", "LOG_TAG", "zYD7SXW6", "statusBarHeight", "Landroid/content/BroadcastReceiver;", "xINpNt2d", "Landroid/content/BroadcastReceiver;", "loginStateReceiver", "fdmP9GD", "scratchCardHomeFragmentView", "Lnet/one97/paytm/vipcashback/fragment/FJRCashbackFragmentV2;", "vskcqLTQ", "Lnet/one97/paytm/vipcashback/fragment/FJRCashbackFragmentV2;", "k1LND7E1", "()Lnet/one97/paytm/vipcashback/fragment/FJRCashbackFragmentV2;", "tGEOvI2", "(Lnet/one97/paytm/vipcashback/fragment/FJRCashbackFragmentV2;)V", "fragment", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashbackHomeFragment extends p562sd.HicDZW implements ITabFragment {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public View scratchCardHomeFragmentView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public FJRCashbackFragmentV2 fragment;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int statusBarHeight;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int refreshState = -1;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String LOG_TAG = "CASHBACKTAB";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final BroadcastReceiver loginStateReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.vipcashback.fragment.CashbackHomeFragment$loginStateReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (intent.getAction() != null) {
                if (StringsKt.equals(intent.getAction(), "action_update_login_status", true) || StringsKt.equals(intent.getAction(), "af_login_time_out_broadcast_event", true)) {
                    this.eszJ2B0a.refreshState = 1;
                }
            }
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ LayoutInflater $mInflater;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LayoutInflater layoutInflater, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$mInflater = layoutInflater;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CashbackHomeFragment.this.new MY3jR(this.$mInflater, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CashbackHomeFragment.this.scratchCardHomeFragmentView = this.$mInflater.inflate(Mp.GU39Hcg.fragment_scratchcard_home, (ViewGroup) null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void fNlKEW8() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_update_login_status");
        intentFilter.addAction("af_login_time_out_broadcast_event");
        aedbszp.MY3jR.aXYSYCVY(requireContext()).eLbhX59K(this.loginStateReceiver, intentFilter);
    }

    private final int lF33E() {
        int i10 = this.statusBarHeight;
        if (i10 != 0) {
            return i10;
        }
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? getResources().getDimensionPixelSize(identifier) : (int) Math.ceil(25 * getResources().getDisplayMetrics().density);
        this.statusBarHeight = dimensionPixelSize;
        return dimensionPixelSize;
    }

    private final void zECWbFJ() {
        aedbszp.MY3jR.aXYSYCVY(requireContext()).osx7Pl0E(this.loginStateReceiver);
    }

    public final void dxmdhl6(View root) {
        int iELbhX59K;
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                hicDZWELbhX59K.isDarkModeEnabled();
            }
        } catch (Exception unused) {
        }
        try {
            iELbhX59K = Yc.XbU7b.eszJ2B0a.eLbhX59K(root, Mp.RFQ3AA8.surface4);
        } catch (Exception unused2) {
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(root.getContext(), Mp.LNd998w.color_101010);
        }
        root.setBackgroundColor(iELbhX59K);
        View viewFindViewById = root.findViewById(Mp.W7Cnq5.cashbackHomeStatusBarBackground);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(iELbhX59K);
        }
        View viewFindViewById2 = root.findViewById(Mp.W7Cnq5.cashbackHomeContainer);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(iELbhX59K);
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public String getStorefrontUIType() {
        return "v1";
    }

    public final FJRCashbackFragmentV2 k1LND7E1() {
        FJRCashbackFragmentV2 fJRCashbackFragmentV2 = this.fragment;
        if (fJRCashbackFragmentV2 != null) {
            return fJRCashbackFragmentV2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final View mEx3H() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final void oBgel() {
        if (this.fragment != null) {
            k1LND7E1().yhZm6();
        } else {
            wPmIc();
        }
        CommonUtility.eszJ2B0a.pv6OM(false);
    }

    public final void oXxpXY() {
        Context context = getContext();
        if (context != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new MY3jR(layoutInflaterFrom, null), 2, null);
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public boolean onBackPressed() {
        return ITabFragment.DefaultImpls.onBackPressed(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        zQo6G(inflater.inflate(Mp.GU39Hcg.fragment_cashback_home, (ViewGroup) null));
        dxmdhl6(mEx3H());
        return mEx3H();
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onDeeplink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        zECWbFJ();
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onHomeSettle() {
        oXxpXY();
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public RecyclerView onRVScroll() {
        View view = this.scratchCardHomeFragmentView;
        if (view != null) {
            return (RecyclerView) view.findViewById(Mp.W7Cnq5.storefrontList);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.refreshState == 1) {
            oBgel();
            this.refreshState = 0;
            return;
        }
        if (isAdded() && isVisible() && isResumed()) {
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            if (!commonUtility.oqgjooY() || this.fragment == null || this.refreshState == 1) {
                return;
            }
            commonUtility.pv6OM(false);
            oBgel();
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabReSelected() {
        if (this.fragment != null) {
            k1LND7E1().eKMa02P();
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabSelected() {
        FJRCashbackFragmentV2 fJRCashbackFragmentV2;
        int i10 = this.refreshState;
        if (i10 == -1 || (fJRCashbackFragmentV2 = this.fragment) == null) {
            this.refreshState = 0;
            wPmIc();
        } else if (i10 == 1) {
            this.refreshState = 0;
            oBgel();
        } else {
            if (fJRCashbackFragmentV2 == null || CommonUtility.eszJ2B0a.oqgjooY()) {
                return;
            }
            k1LND7E1().ncaY0ovd();
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabUnselected() {
        ITabFragment.DefaultImpls.onTabUnselected(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        fNlKEW8();
        mEx3H().findViewById(Mp.W7Cnq5.cashbackHomeStatusBarBackground).getLayoutParams().height = lF33E();
    }

    public final void tGEOvI2(FJRCashbackFragmentV2 fJRCashbackFragmentV2) {
        Intrinsics.checkNotNullParameter(fJRCashbackFragmentV2, "<set-?>");
        this.fragment = fJRCashbackFragmentV2;
    }

    public final void wPmIc() {
        FragmentManager supportFragmentManager;
        androidx.fragment.app.UvR31Td uvR31TdRtsRj;
        androidx.fragment.app.UvR31Td uvR31TdN84TFkA9;
        tGEOvI2(FJRCashbackFragmentV2.INSTANCE.eszJ2B0a(true, "cashback", this.scratchCardHomeFragmentView));
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCashbackFromTabKey", true);
        k1LND7E1().setArguments(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (uvR31TdRtsRj = supportFragmentManager.rtsRj()) == null || (uvR31TdN84TFkA9 = uvR31TdRtsRj.n84TFkA9(Mp.W7Cnq5.cashbackHomeContainer, k1LND7E1(), "cashback_home")) == null) {
            return;
        }
        uvR31TdN84TFkA9.qLLw0g();
    }

    public final void zQo6G(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.rootView = view;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public Fragment getFragment() {
        return this;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onForeGround(boolean isCurrentFragment) {
    }
}
