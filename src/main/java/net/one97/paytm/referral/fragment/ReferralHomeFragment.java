package net.one97.paytm.referral.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.model.NetworkCustomError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u001bH\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010\u0004R\"\u00105\u001a\u00020\u000b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0017\u0010L\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00100¨\u0006O"}, d2 = {"Lnet/one97/paytm/referral/fragment/ReferralHomeFragment;", "Lsd/HicDZW;", "Lnet/one97/paytm/common/entity/home/ITabFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "", "getStorefrontUIType", "()Ljava/lang/String;", "url", "onDeeplink", "(Ljava/lang/String;)V", "", "isCurrentFragment", "onForeGround", "(Z)V", "onDestroyView", "onHomeSettle", "onTabReSelected", "onTabSelected", "onBackPressed", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "onRVScroll", "()Landroidx/recyclerview/widget/RecyclerView;", "", "mEx3H", "()I", "catQJwg", "dxmdhl6", "wPmIc", "lF33E", "njNibPNp", "Landroid/view/View;", "k1LND7E1", "()Landroid/view/View;", "oBgel", "(Landroid/view/View;)V", "rootView", "vo5p9AUA", "Ljava/lang/String;", "LOG_TAG", "Lnet/one97/paytm/referral/fragment/ContactReferralLandingFragment;", "gmzPK", "Lnet/one97/paytm/referral/fragment/ContactReferralLandingFragment;", "fNlKEW8", "()Lnet/one97/paytm/referral/fragment/ContactReferralLandingFragment;", "oXxpXY", "(Lnet/one97/paytm/referral/fragment/ContactReferralLandingFragment;)V", "fragment", "zYD7SXW6", "I", "statusBarHeight", "Landroid/content/BroadcastReceiver;", "xINpNt2d", "Landroid/content/BroadcastReceiver;", "loginStateReceiver", "fdmP9GD", "Landroid/os/Bundle;", "getBundle", "()Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "vskcqLTQ", "contactReferralLandingFragmentView", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralHomeFragment extends p562sd.HicDZW implements ITabFragment {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ContactReferralLandingFragment fragment;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public View contactReferralLandingFragmentView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int statusBarHeight;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String LOG_TAG = "REFERRALTAB";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final BroadcastReceiver loginStateReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.referral.fragment.ReferralHomeFragment$loginStateReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (intent.getAction() != null) {
                if ((StringsKt.equals(intent.getAction(), "action_update_login_status", true) || StringsKt.equals(intent.getAction(), "af_login_time_out_broadcast_event", true) || StringsKt.equals(intent.getAction(), "auth-started", true)) && p497q7.Lx1jI.ywA25jds(this.eszJ2B0a.requireContext())) {
                    ReferralHomeFragment referralHomeFragment = this.eszJ2B0a;
                    if (referralHomeFragment.fragment != null) {
                        referralHomeFragment.fNlKEW8().zDOLcbc();
                    }
                }
            }
        }
    };

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Bundle bundle = new Bundle();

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
            return ReferralHomeFragment.this.new MY3jR(this.$mInflater, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ReferralHomeFragment.this.contactReferralLandingFragmentView = this.$mInflater.inflate(Mp.GU39Hcg.fragment_contact_referal, (ViewGroup) null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void catQJwg() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_update_login_status");
        intentFilter.addAction("af_login_time_out_broadcast_event");
        intentFilter.addAction("auth-started");
        aedbszp.MY3jR.aXYSYCVY(requireActivity()).eLbhX59K(this.loginStateReceiver, intentFilter);
    }

    public final void dxmdhl6() {
        aedbszp.MY3jR.aXYSYCVY(requireActivity()).osx7Pl0E(this.loginStateReceiver);
    }

    public final ContactReferralLandingFragment fNlKEW8() {
        ContactReferralLandingFragment contactReferralLandingFragment = this.fragment;
        if (contactReferralLandingFragment != null) {
            return contactReferralLandingFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public String getStorefrontUIType() {
        return "v1";
    }

    public final View k1LND7E1() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final void lF33E() {
        FragmentManager supportFragmentManager;
        UvR31Td uvR31TdRtsRj;
        UvR31Td uvR31TdN84TFkA9;
        oXxpXY(ContactReferralLandingFragment.INSTANCE.eszJ2B0a());
        fNlKEW8().s8FtmDOZ(this.contactReferralLandingFragmentView);
        fNlKEW8().setArguments(this.bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (uvR31TdRtsRj = supportFragmentManager.rtsRj()) == null || (uvR31TdN84TFkA9 = uvR31TdRtsRj.n84TFkA9(Mp.W7Cnq5.referralHomeContainer, fNlKEW8(), "referral_contact_landing")) == null) {
            return;
        }
        uvR31TdN84TFkA9.qLLw0g();
    }

    public final int mEx3H() {
        int i10 = this.statusBarHeight;
        if (i10 != 0) {
            return i10;
        }
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? getResources().getDimensionPixelSize(identifier) : (int) Math.ceil(25 * getResources().getDisplayMetrics().density);
        this.statusBarHeight = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public final void oBgel(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.rootView = view;
    }

    public final void oXxpXY(ContactReferralLandingFragment contactReferralLandingFragment) {
        Intrinsics.checkNotNullParameter(contactReferralLandingFragment, "<set-?>");
        this.fragment = contactReferralLandingFragment;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public boolean onBackPressed() {
        if (this.fragment != null) {
            return fNlKEW8().onBackPressed();
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        oBgel(inflater.inflate(Mp.GU39Hcg.fragment_referral_home, (ViewGroup) null));
        return k1LND7E1();
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onDeeplink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        dxmdhl6();
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onHomeSettle() {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        Context contextRequireContext = requireContext();
        Bundle arguments = getArguments();
        DeepLinkData deepLinkDataFromUrl = hicDZWELbhX59K.getDeepLinkDataFromUrl(contextRequireContext, arguments != null ? arguments.getString("homeItemUrl") : null, new Bundle());
        if (deepLinkDataFromUrl == null) {
            return;
        }
        Bundle bundle = this.bundle;
        Uri mDeepLinkUri = deepLinkDataFromUrl.getMDeepLinkUri();
        bundle.putBoolean("isMC", mDeepLinkUri != null ? mDeepLinkUri.getBooleanQueryParameter("isMC", false) : false);
        Bundle bundle2 = this.bundle;
        Uri mDeepLinkUri2 = deepLinkDataFromUrl.getMDeepLinkUri();
        String str = "";
        if (mDeepLinkUri2 == null || (queryParameter = mDeepLinkUri2.getQueryParameter("flow")) == null) {
            queryParameter = "";
        }
        bundle2.putString("flow", queryParameter);
        Bundle bundle3 = this.bundle;
        Uri mDeepLinkUri3 = deepLinkDataFromUrl.getMDeepLinkUri();
        bundle3.putBoolean("showHomeOnBack", mDeepLinkUri3 != null ? mDeepLinkUri3.getBooleanQueryParameter("showHomeOnBack", true) : true);
        Bundle bundle4 = this.bundle;
        Uri mDeepLinkUri4 = deepLinkDataFromUrl.getMDeepLinkUri();
        if (mDeepLinkUri4 == null || (queryParameter2 = mDeepLinkUri4.getQueryParameter("sfname")) == null) {
            queryParameter2 = "";
        }
        bundle4.putString("sfname", queryParameter2);
        Bundle bundle5 = this.bundle;
        Uri mDeepLinkUri5 = deepLinkDataFromUrl.getMDeepLinkUri();
        if (mDeepLinkUri5 == null || (queryParameter3 = mDeepLinkUri5.getQueryParameter("group")) == null) {
            queryParameter3 = "";
        }
        bundle5.putString("group", queryParameter3);
        Bundle bundle6 = this.bundle;
        Uri mDeepLinkUri6 = deepLinkDataFromUrl.getMDeepLinkUri();
        if (mDeepLinkUri6 == null || (queryParameter4 = mDeepLinkUri6.getQueryParameter("utm_source")) == null) {
            queryParameter4 = "";
        }
        bundle6.putString("utm_source", queryParameter4);
        Bundle bundle7 = this.bundle;
        Uri mDeepLinkUri7 = deepLinkDataFromUrl.getMDeepLinkUri();
        if (mDeepLinkUri7 == null || (queryParameter5 = mDeepLinkUri7.getQueryParameter(Item.KEY_TAG)) == null) {
            queryParameter5 = "";
        }
        bundle7.putString(Item.KEY_TAG, queryParameter5);
        Bundle bundle8 = this.bundle;
        Uri mDeepLinkUri8 = deepLinkDataFromUrl.getMDeepLinkUri();
        if (mDeepLinkUri8 != null && (queryParameter6 = mDeepLinkUri8.getQueryParameter("source")) != null) {
            str = queryParameter6;
        }
        bundle8.putString("source", str);
        wPmIc();
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public RecyclerView onRVScroll() {
        View view = this.contactReferralLandingFragmentView;
        if (view != null) {
            return (RecyclerView) view.findViewById(Mp.W7Cnq5.rvContact);
        }
        return null;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabReSelected() {
        if (this.fragment != null) {
            fNlKEW8().qYChtxHu();
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabSelected() {
        if (this.fragment == null) {
            lF33E();
        } else {
            if (p497q7.Lx1jI.ywA25jds(requireContext())) {
                return;
            }
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().showSessionTimeOutAlert(requireActivity(), null, this.bundle, new NetworkCustomError(), false, true);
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
        catQJwg();
        View viewK1LND7E1 = k1LND7E1();
        int i10 = Mp.W7Cnq5.referralHomeStatusBarBackground;
        viewK1LND7E1.findViewById(i10).setBackgroundColor(Yc.XbU7b.eszJ2B0a.aXYSYCVY(requireActivity(), Mp.RFQ3AA8.backgroundPrimaryWeak, ""));
        k1LND7E1().findViewById(i10).getLayoutParams().height = mEx3H();
    }

    public final void wPmIc() {
        Context context = getContext();
        if (context != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), Q5YIo.aXYSYCVY(), null, new MY3jR(layoutInflaterFrom, null), 2, null);
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public Fragment getFragment() {
        return this;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onForeGround(boolean isCurrentFragment) {
    }
}
