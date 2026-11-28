package com.paytm.android.chat.base;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.android.chat.base.JQAVH;
import com.paytm.android.chat.base.VPCBaseViewModel;
import com.paytm.android.chat.utils.AliKj1I;
import com.paytm.android.chat.utils.AppUtilKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.F2eIDhA8;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.utils.SFConstants;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00020\u0003*\b\b\u0002\u0010\u0006*\u00020\u00052\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\tJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH$¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H$¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00028\u0002H$¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\n2\u0006\u0010$\u001a\u00020!H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\tJ\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010\u0010J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010\tJ\r\u0010-\u001a\u00020\n¢\u0006\u0004\b-\u0010\tJ\r\u0010.\u001a\u00020\n¢\u0006\u0004\b.\u0010\tJ\u000f\u0010/\u001a\u00020\nH\u0014¢\u0006\u0004\b/\u0010\tJ\u000f\u00100\u001a\u00020\nH\u0014¢\u0006\u0004\b0\u0010\tJ\u000f\u00101\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u0010\tJ\u0017\u00102\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b2\u0010\u001cR$\u00108\u001a\u0004\u0018\u00018\u00028\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010\u0018R$\u0010=\u001a\u0002092\u0006\u0010:\u001a\u0002098\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010Q\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010X\u001a\u00028\u00018$X¤\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010Z\u001a\u0002098$X¤\u0004¢\u0006\u0006\u001a\u0004\bY\u0010>R\u0014\u0010^\u001a\u00020[8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u001c\u0010d\u001a\u00020_8 @ X \u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001c\u0010j\u001a\u00020e8 @ X \u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010i¨\u0006k"}, d2 = {"Lcom/paytm/android/chat/base/XbU7b;", "Lqxqs40/MY3jR;", "VB", "Lcom/paytm/android/chat/base/VPCBaseViewModel;", "ViewModel", "Lcom/paytm/android/chat/base/JQAVH;", "State", "Lsd/HicDZW;", "<init>", "()V", "", "fNlKEW8", "tGEOvI2", "Landroid/content/Context;", "context", "oBgel", "(Landroid/content/Context;)V", "initView", "Landroid/app/Application;", "application", "zECWbFJ", "(Landroid/app/Application;)V", "state", "kizXFy", "(Lcom/paytm/android/chat/base/JQAVH;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ncaY0ovd", "(Landroid/view/View;)V", "onDestroyView", "baseContext", "onAttach", "onDetach", "onResume", "onPause", "yhZm6", "zQo6G", "catQJwg", "eKMa02P", "njNibPNp", "Lcom/paytm/android/chat/base/JQAVH;", "getCurrentState", "()Lcom/paytm/android/chat/base/JQAVH;", "nZA6mbkU", "currentState", "", "value", "vo5p9AUA", "Z", "isVisibleToUser", "()Z", "gmzPK", "Landroid/view/View;", "rootView", "Lcom/paytm/android/chat/AAnYcst;", "zYD7SXW6", "Lcom/paytm/android/chat/AAnYcst;", "k1LND7E1", "()Lcom/paytm/android/chat/AAnYcst;", "setChatCommunicator$imsdk_release", "(Lcom/paytm/android/chat/AAnYcst;)V", "chatCommunicator", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "xINpNt2d", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "oXxpXY", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "setViewModelFactory", "(Landroidx/lifecycle/KpPYc30$RFQ3AA8;)V", "viewModelFactory", "LRa/RFQ3AA8;", "fdmP9GD", "LRa/RFQ3AA8;", "disposable", "dxmdhl6", "()Lcom/paytm/android/chat/base/VPCBaseViewModel;", "viewModel", "lF33E", "shouldRetainInstance", "", "getLayoutId", "()I", "layoutId", "Lcom/paytm/android/chat/contact/GU39Hcg;", "mEx3H", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "wPmIc", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class XbU7b<VB extends qxqs40.MY3jR, ViewModel extends VPCBaseViewModel<State>, State extends JQAVH> extends p562sd.HicDZW {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Ra.RFQ3AA8 disposable;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public JQAVH currentState;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isVisibleToUser;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public KpPYc30.RFQ3AA8 viewModelFactory;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public com.paytm.android.chat.AAnYcst chatCommunicator;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ta.LNd998w {
        public static final AAnYcst njNibPNp = new AAnYcst();

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ XbU7b<VB, ViewModel, State> this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ XbU7b<VB, ViewModel, State> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(XbU7b<VB, ViewModel, State> xbU7b, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = xbU7b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.Bv3FS.zDWsfFRp(this.this$0.disposable);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(XbU7b<VB, ViewModel, State> xbU7b, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.this$0 = xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                F2eIDhA8 f2eIDhA8 = F2eIDhA8.njNibPNp;
                MY3jR mY3jR = new MY3jR(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(f2eIDhA8, mY3jR, this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ta.LNd998w {
        public MY3jR() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(JQAVH nextState) {
            Intrinsics.checkNotNullParameter(nextState, "nextState");
            XbU7b.this.kizXFy(nextState);
            XbU7b.this.nZA6mbkU(nextState);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ XbU7b<VB, ViewModel, State> this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ XbU7b<VB, ViewModel, State> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(XbU7b<VB, ViewModel, State> xbU7b, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = xbU7b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Long l10, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(l10, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Long l10 = (Long) this.L$0;
                Long lOsx7Pl0E = this.this$0.mEx3H().osx7Pl0E();
                long jLongValue = lOsx7Pl0E != null ? lOsx7Pl0E.longValue() : 0L;
                if (l10 != null && l10.longValue() > jLongValue) {
                    this.this$0.mEx3H().rjljd6i(l10);
                    this.this$0.mEx3H().onLogout();
                }
                this.this$0.wPmIc().c1pvtY();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(XbU7b<VB, ViewModel, State> xbU7b, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.this$0 = xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWD3penA = this.this$0.k1LND7E1().d3penA();
                VI3TfJlk lifecycle = this.this$0.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                kotlinx.coroutines.flow.HicDZW hicDZWSgXstV = kotlinx.coroutines.flow.Lx1jI.sgXstV(AliKj1I.aXYSYCVY(hicDZWD3penA, lifecycle, null, 2, null), p310k3.MY3jR.eszJ2B0a());
                MY3jR mY3jR = new MY3jR(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWSgXstV, mY3jR, this) == coroutine_suspended) {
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
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void fNlKEW8() {
        this.disposable = dxmdhl6().getStates().n84TFkA9(Qa.MY3jR.BUFFER).osx7Pl0E(p310k3.AAnYcst.eszJ2B0a()).q1ORKN(new MY3jR(), AAnYcst.njNibPNp);
    }

    private final void oBgel(Context context) {
        try {
            AppUtilKt.hOK23P5(context);
        } catch (Exception unused) {
        }
    }

    private final void tGEOvI2() {
        IMpOqqn.eszJ2B0a(this).zDWsfFRp(new RFQ3AA8(this, null));
    }

    public abstract VPCBaseViewModel dxmdhl6();

    public void eKMa02P(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
    }

    public abstract int getLayoutId();

    public abstract void initView();

    public final com.paytm.android.chat.AAnYcst k1LND7E1() {
        com.paytm.android.chat.AAnYcst aAnYcst = this.chatCommunicator;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chatCommunicator");
        return null;
    }

    public abstract void kizXFy(JQAVH state);

    /* JADX INFO: renamed from: lF33E */
    public abstract boolean getShouldRetainInstance();

    public abstract com.paytm.android.chat.contact.GU39Hcg mEx3H();

    public void nZA6mbkU(JQAVH jqavh) {
        this.currentState = jqavh;
    }

    public void ncaY0ovd(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final KpPYc30.RFQ3AA8 oXxpXY() {
        KpPYc30.RFQ3AA8 rfq3aa8 = this.viewModelFactory;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context baseContext) {
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        try {
            baseContext = N2.MY3jR.eszJ2B0a().eTQUrp().zPJpxWz(baseContext);
        } catch (Exception unused) {
        }
        super.onAttach(baseContext);
        oBgel(baseContext);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            zECWbFJ(application);
            fNlKEW8();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        T2.MY3jR.eszJ2B0a.osx7Pl0E();
        super.onCreate(savedInstanceState);
        com.paytm.android.chat.MY3jR.C0909MY3jR c0909MY3jR = com.paytm.android.chat.MY3jR.zDWsfFRp;
        if (!c0909MY3jR.eLbhX59K()) {
            oBgel(getContext());
        }
        Context context = getContext();
        if (!c0909MY3jR.eLbhX59K() && context != null) {
            oBgel(context);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AppUtilKt.htsFy(activity, null, 2, null);
        }
        if (getShouldRetainInstance()) {
            setRetainInstance(true);
        }
        tGEOvI2();
        catQJwg();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        View viewInflate = inflater.inflate(getLayoutId(), container, false);
        this.rootView = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.rootView = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), Q5YIo.eszJ2B0a(), null, new LNd998w(this, null), 2, null);
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.isVisibleToUser = false;
        zQo6G();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (isVisible()) {
            this.isVisibleToUser = true;
        }
        yhZm6();
        wPmIc().c1pvtY();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        if (savedInstanceState != null) {
            eKMa02P(savedInstanceState);
        }
        ncaY0ovd(view);
    }

    public abstract com.paytm.android.chat.managers.syncing.MY3jR wPmIc();

    public abstract void zECWbFJ(Application application);

    public void catQJwg() {
    }

    public void yhZm6() {
    }

    public void zQo6G() {
    }
}
