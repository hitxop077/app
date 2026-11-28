package com.paytm.android.pd.tomobilenew.fragments;

import B3.MY3jR;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.paytm.android.pd.base.viewmodel.VPDBaseLegacyViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFBaseFragment;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\u000e\b\u0002\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH$¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00028\u0001H$¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00028\u0000H$¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0000H$¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH&¢\u0006\u0004\b#\u0010\tJ\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\tJ\r\u0010%\u001a\u00020\n¢\u0006\u0004\b%\u0010\tJ\u000f\u0010&\u001a\u00020\nH\u0014¢\u0006\u0004\b&\u0010\tJ\u000f\u0010'\u001a\u00020\nH\u0014¢\u0006\u0004\b'\u0010\tJ\u000f\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\tJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b)\u0010\u0018J\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\tJ\u000f\u0010+\u001a\u00020\nH\u0014¢\u0006\u0004\b+\u0010\tJ\u000f\u0010,\u001a\u00020\nH\u0014¢\u0006\u0004\b,\u0010\tJ\u000f\u0010-\u001a\u00020\nH\u0014¢\u0006\u0004\b-\u0010\tJ\u000f\u0010.\u001a\u00020\nH\u0014¢\u0006\u0004\b.\u0010\tJ\u000f\u0010/\u001a\u00020\nH\u0014¢\u0006\u0004\b/\u0010\tJ\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u000200H\u0014¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u000200H\u0014¢\u0006\u0004\b4\u00102J\u000f\u00105\u001a\u000200H\u0014¢\u0006\u0004\b5\u00102J\u0017\u00108\u001a\u00020\n2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010Q\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010\u0010\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010\u0014\"\u0004\bY\u0010\u0012R\u0014\u0010\\\u001a\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/fragments/SiyNFU;", "Lqxqs40/MY3jR;", "Binding", "LB3/MY3jR;", "State", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "ViewModel", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "<init>", "()V", "", "mEx3H", "inject", "state", "ncaY0ovd", "(LB3/MY3jR;)V", "binding", "tGEOvI2", "(Lqxqs40/MY3jR;)V", "oBgel", "()Lqxqs40/MY3jR;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "k1LND7E1", "onResume", "onPause", "yhZm6", "zQo6G", "fNlKEW8", "kizXFy", "onDestroyView", "showErrorLayout", "showLoader", "showNoNetwork", "hideLoader", "hideNoNetwork", "", "isHeaderSFSupported", "()Z", "isLoaderVisible", "isCacheEnabled", "isCacheDelayEnabled", "Landroid/content/Context;", "baseContext", "onAttach", "(Landroid/content/Context;)V", "LO3/RFQ3AA8;", "njNibPNp", "LO3/RFQ3AA8;", "oXxpXY", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "LG3/MY3jR;", "vo5p9AUA", "LG3/MY3jR;", "lF33E", "()LG3/MY3jR;", "setAnalyticsManager", "(LG3/MY3jR;)V", "analyticsManager", "LR3/AAnYcst;", "gmzPK", "LR3/AAnYcst;", "wPmIc", "()LR3/AAnYcst;", "setAssistedVMFactoryProvider", "(LR3/AAnYcst;)V", "assistedVMFactoryProvider", "Lkotlinx/coroutines/IDClkQ0;", "zYD7SXW6", "Lkotlinx/coroutines/IDClkQ0;", "job", "xINpNt2d", "Lqxqs40/MY3jR;", "dxmdhl6", "eKMa02P", "zECWbFJ", "()Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "viewModel", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SiyNFU<Binding extends qxqs40.MY3jR, State extends B3.MY3jR, ViewModel extends VPDBaseLegacyViewModel<State>> extends SFBaseFragment {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public R3.AAnYcst assistedVMFactoryProvider;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public O3.RFQ3AA8 communicator;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public G3.MY3jR analyticsManager;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public qxqs40.MY3jR binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 job;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ SiyNFU<Binding, State, ViewModel> this$0;

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.SiyNFU$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1121MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ SiyNFU njNibPNp;

            public C1121MY3jR(SiyNFU siyNFU) {
                this.njNibPNp = siyNFU;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(B3.MY3jR mY3jR, Continuation continuation) {
                this.njNibPNp.ncaY0ovd(mY3jR);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(SiyNFU<Binding, State, ViewModel> siyNFU, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.this$0 = siyNFU;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = androidx.lifecycle.JQAVH.eszJ2B0a(this.this$0.zECWbFJ().getStates(), this.this$0.getViewLifecycleOwner().getLifecycle(), androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED);
                C1121MY3jR c1121MY3jR = new C1121MY3jR(this.this$0);
                this.label = 1;
                if (hicDZWEszJ2B0a.collect(c1121MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void mEx3H() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.job = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new MY3jR(this, null), 3, null);
    }

    public final qxqs40.MY3jR dxmdhl6() {
        qxqs40.MY3jR mY3jR = this.binding;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void eKMa02P(qxqs40.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.binding = mY3jR;
    }

    public abstract void inject();

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheDelayEnabled() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheEnabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isHeaderSFSupported() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isLoaderVisible() {
        return false;
    }

    public abstract void k1LND7E1();

    public void kizXFy(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
    }

    public final G3.MY3jR lF33E() {
        G3.MY3jR mY3jR = this.analyticsManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public abstract void ncaY0ovd(B3.MY3jR state);

    public abstract qxqs40.MY3jR oBgel();

    public final O3.RFQ3AA8 oXxpXY() {
        O3.RFQ3AA8 rfq3aa8 = this.communicator;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context baseContext) {
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        try {
            baseContext = p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs().zPJpxWz(baseContext);
        } catch (Exception unused) {
        }
        super.onAttach(baseContext);
        p760z3.AAnYcst.zDWsfFRp.eLbhX59K(baseContext);
        inject();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fNlKEW8();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        qxqs40.MY3jR mY3jROBgel = oBgel();
        tGEOvI2(mY3jROBgel);
        eKMa02P(mY3jROBgel);
        return dxmdhl6().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        zQo6G();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        yhZm6();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        mEx3H();
        if (savedInstanceState != null) {
            kizXFy(savedInstanceState);
        }
        k1LND7E1();
    }

    public abstract void tGEOvI2(qxqs40.MY3jR binding);

    public final R3.AAnYcst wPmIc() {
        R3.AAnYcst aAnYcst = this.assistedVMFactoryProvider;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assistedVMFactoryProvider");
        return null;
    }

    public abstract VPDBaseLegacyViewModel zECWbFJ();

    public void fNlKEW8() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideNoNetwork() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showErrorLayout() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showNoNetwork() {
    }

    public void yhZm6() {
    }

    public void zQo6G() {
    }
}
