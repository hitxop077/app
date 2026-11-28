package com.paytm.android.pd.base.fragment;

import B3.MY3jR;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.android.pd.base.viewmodel.VPDBaseLegacyViewModel;
import com.paytm.android.pd.tomobile.fragments.BaseFragment;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.JQAVH;
import net.one97.storefront.utils.SFConstants;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\u000e\b\u0002\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH$¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00028\u0001H$¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00028\u0000H$¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0000H$¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH&¢\u0006\u0004\b#\u0010\tJ\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\tJ\r\u0010%\u001a\u00020\n¢\u0006\u0004\b%\u0010\tJ\u000f\u0010&\u001a\u00020\nH\u0014¢\u0006\u0004\b&\u0010\tJ\u000f\u0010'\u001a\u00020\nH\u0014¢\u0006\u0004\b'\u0010\tJ\u000f\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\tJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b)\u0010\u0018J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010\u0010\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010\u0014\"\u0004\bQ\u0010\u0012R\u0011\u0010U\u001a\u00020R8F¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010X\u001a\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lcom/paytm/android/pd/base/fragment/XbU7b;", "Lqxqs40/MY3jR;", "Binding", "LB3/MY3jR;", "State", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "VM", "Lcom/paytm/android/pd/tomobile/fragments/BaseFragment;", "<init>", "()V", "", "ncaY0ovd", "inject", "state", "k5jtefQd", "(LB3/MY3jR;)V", "binding", "cHqesYC", "(Lqxqs40/MY3jR;)V", "sxFvHXY", "()Lqxqs40/MY3jR;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "yhZm6", "onResume", "onPause", "rVUZ0kT", "bPMWP", "zQo6G", "oTNo2", "Landroid/content/Context;", "baseContext", "onAttach", "(Landroid/content/Context;)V", "LO3/RFQ3AA8;", "fdmP9GD", "LO3/RFQ3AA8;", "awwDYus", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "vskcqLTQ", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "xdu68", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "setViewModelFactory", "(Landroidx/lifecycle/KpPYc30$RFQ3AA8;)V", "viewModelFactory", "LR3/AAnYcst;", "pz7TsV", "LR3/AAnYcst;", "eKMa02P", "()LR3/AAnYcst;", "setAssistedVMFactoryProvider", "(LR3/AAnYcst;)V", "assistedVMFactoryProvider", "LG3/MY3jR;", "dNE3s", "LG3/MY3jR;", "kizXFy", "()LG3/MY3jR;", "setAnalytics", "(LG3/MY3jR;)V", "analytics", "i2VlO", "Lqxqs40/MY3jR;", "nZA6mbkU", "verQq", "", "y2LsG", "()Z", "isVisibleToUser", "eYV4OT", "()Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "viewModel", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class XbU7b<Binding extends qxqs40.MY3jR, State extends B3.MY3jR, VM extends VPDBaseLegacyViewModel<State>> extends BaseFragment {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public G3.MY3jR analytics;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public O3.RFQ3AA8 communicator;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public qxqs40.MY3jR binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public R3.AAnYcst assistedVMFactoryProvider;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public KpPYc30.RFQ3AA8 viewModelFactory;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ XbU7b<Binding, State, VM> this$0;

        /* JADX INFO: renamed from: com.paytm.android.pd.base.fragment.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1080MY3jR implements JQAVH {
            public final /* synthetic */ XbU7b njNibPNp;

            public C1080MY3jR(XbU7b xbU7b) {
                this.njNibPNp = xbU7b;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(B3.MY3jR mY3jR, Continuation continuation) {
                this.njNibPNp.k5jtefQd(mY3jR);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(XbU7b<Binding, State, VM> xbU7b, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.this$0 = xbU7b;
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
                kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = androidx.lifecycle.JQAVH.eszJ2B0a(this.this$0.eYV4OT().getStates(), this.this$0.getViewLifecycleOwner().getLifecycle(), VI3TfJlk.AAnYcst.STARTED);
                C1080MY3jR c1080MY3jR = new C1080MY3jR(this.this$0);
                this.label = 1;
                if (hicDZWEszJ2B0a.collect(c1080MY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void ncaY0ovd() {
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new MY3jR(this, null), 3, null);
    }

    public final O3.RFQ3AA8 awwDYus() {
        O3.RFQ3AA8 rfq3aa8 = this.communicator;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }

    public abstract void cHqesYC(qxqs40.MY3jR binding);

    public final R3.AAnYcst eKMa02P() {
        R3.AAnYcst aAnYcst = this.assistedVMFactoryProvider;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assistedVMFactoryProvider");
        return null;
    }

    public abstract VPDBaseLegacyViewModel eYV4OT();

    public abstract void inject();

    public abstract void k5jtefQd(B3.MY3jR state);

    public final G3.MY3jR kizXFy() {
        G3.MY3jR mY3jR = this.analytics;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final qxqs40.MY3jR nZA6mbkU() {
        qxqs40.MY3jR mY3jR = this.binding;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public void oTNo2(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
    }

    @Override // com.paytm.android.pd.tomobile.fragments.BaseFragment, androidx.fragment.app.Fragment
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

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.paytm.android.pd.tomobile.HicDZW.rtsRj(com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a, activity, null, 2, null);
        }
        zQo6G();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        verQq(sxFvHXY());
        return nZA6mbkU().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        bPMWP();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        rVUZ0kT();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        cHqesYC(nZA6mbkU());
        ncaY0ovd();
        if (savedInstanceState != null) {
            oTNo2(savedInstanceState);
        }
        yhZm6();
    }

    public abstract qxqs40.MY3jR sxFvHXY();

    public final void verQq(qxqs40.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.binding = mY3jR;
    }

    public final KpPYc30.RFQ3AA8 xdu68() {
        KpPYc30.RFQ3AA8 rfq3aa8 = this.viewModelFactory;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final boolean y2LsG() {
        return isVisible();
    }

    public abstract void yhZm6();

    public void bPMWP() {
    }

    public void rVUZ0kT() {
    }

    public void zQo6G() {
    }
}
