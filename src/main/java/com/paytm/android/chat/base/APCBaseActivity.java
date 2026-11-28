package com.paytm.android.chat.base;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.lifecycle.IMpOqqn;
import com.paytm.android.chat.base.JQAVH;
import com.paytm.android.chat.base.VPCBaseViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.F2eIDhA8;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.RkdvoZ;
import net.one97.paytm.utils.XaeRKn;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 9*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00020\u0003*\b\b\u0002\u0010\u0006*\u00020\u00052\b\u0012\u0004\u0012\u00028\u00010\u0007:\u0001:B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH$¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00028\u0002H$¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\tJ\u000f\u0010\u0015\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0015\u0010\tJ\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\tJ\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\tJ\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\tR$\u0010\u001e\u001a\u0004\u0018\u00018\u00028\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0012R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u00028\u00008$X¤\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/paytm/android/chat/base/APCBaseActivity;", "Lqxqs40/MY3jR;", "VB", "Lcom/paytm/android/chat/base/VPCBaseViewModel;", "ViewModel", "Lcom/paytm/android/chat/base/JQAVH;", "State", "Lcom/paytm/android/chat/base/ChatBaseActivity;", "<init>", "()V", "", "jjhZYMmG", "dUMDR3", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "state", "utI2b6", "(Lcom/paytm/android/chat/base/JQAVH;)V", "c7YX1WU9", "z4RQA", "onDestroy", "pLwVUFgf", "qfNLGfG", "iKLSkMU1", "xINpNt2d", "Lcom/paytm/android/chat/base/JQAVH;", "getCurrentState", "()Lcom/paytm/android/chat/base/JQAVH;", "rVVCuD", "currentState", "LRa/RFQ3AA8;", "fdmP9GD", "LRa/RFQ3AA8;", "disposable", "Landroid/widget/LinearLayout;", "vskcqLTQ", "Landroid/widget/LinearLayout;", "progressLayout", "Lkotlinx/coroutines/H8UuVVi;", "", "pz7TsV", "Lkotlinx/coroutines/H8UuVVi;", "isProgressBarInflated", "Lkotlinx/coroutines/IDClkQ0;", "dNE3s", "Lkotlinx/coroutines/IDClkQ0;", "showProgressJob", "i2VlO", "hideProgressJob", "Lkotlinx/coroutines/QChIE25g;", "zigsCJW", "Lkotlinx/coroutines/QChIE25g;", "exceptionHandler", "xDFeab8G", "()Lqxqs40/MY3jR;", "binding", "ca3iT", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class APCBaseActivity<VB extends qxqs40.MY3jR, ViewModel extends VPCBaseViewModel<State>, State extends JQAVH> extends ChatBaseActivity<ViewModel> {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public IDClkQ0 showProgressJob;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Ra.RFQ3AA8 disposable;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public IDClkQ0 hideProgressJob;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LinearLayout progressLayout;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public JQAVH currentState;
    public static final int bBHqyf = 8;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final H8UuVVi isProgressBarInflated = RkdvoZ.aXYSYCVY(null, 1, null);

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final QChIE25g exceptionHandler = new GU39Hcg(QChIE25g.mK94T, this);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ta.LNd998w {
        public AAnYcst() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(JQAVH nextState) {
            Intrinsics.checkNotNullParameter(nextState, "nextState");
            APCBaseActivity.this.utI2b6(nextState);
            APCBaseActivity.this.rVVCuD(nextState);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends AbstractCoroutineContextElement implements QChIE25g {
        public final /* synthetic */ APCBaseActivity njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(QChIE25g.MY3jR mY3jR, APCBaseActivity aPCBaseActivity) {
            super(mY3jR);
            this.njNibPNp = aPCBaseActivity;
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Ac.HicDZW.zDWsfFRp(th2);
            this.njNibPNp.isProgressBarInflated.uYRSwDm(Boolean.FALSE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ APCBaseActivity<VB, ViewModel, State> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(APCBaseActivity<VB, ViewModel, State> aPCBaseActivity, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.this$0 = aPCBaseActivity;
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
                if (!this.this$0.isProgressBarInflated.yxejkub()) {
                    H8UuVVi h8UuVVi = this.this$0.isProgressBarInflated;
                    this.label = 1;
                    if (h8UuVVi.rjljd6i(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LinearLayout linearLayout = this.this$0.progressLayout;
            if (linearLayout != null) {
                com.paytm.android.chat.Bv3FS.qLLw0g(linearLayout);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ APCBaseActivity<VB, ViewModel, State> this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ ViewGroup $parentLayout;
            int label;
            final /* synthetic */ APCBaseActivity<VB, ViewModel, State> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(ViewGroup viewGroup, APCBaseActivity<VB, ViewModel, State> aPCBaseActivity, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$parentLayout = viewGroup;
                this.this$0 = aPCBaseActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$parentLayout, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ViewGroup viewGroup = this.$parentLayout;
                if (viewGroup != null) {
                    LinearLayout linearLayout = this.this$0.progressLayout;
                    ViewGroup.LayoutParams layoutParams = this.$parentLayout.getLayoutParams();
                    layoutParams.height = -1;
                    layoutParams.width = -1;
                    Unit unit = Unit.INSTANCE;
                    viewGroup.addView(linearLayout, -1, layoutParams);
                }
                if (!this.this$0.isProgressBarInflated.yxejkub()) {
                    this.this$0.isProgressBarInflated.uYRSwDm(Boxing.boxBoolean(true));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ ProgressBar $progressBar;
            final /* synthetic */ LinearLayout $this_apply;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LinearLayout linearLayout, ProgressBar progressBar, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$this_apply = linearLayout;
                this.$progressBar = progressBar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$this_apply, this.$progressBar, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.Bv3FS.qLLw0g(this.$this_apply);
                this.$this_apply.addView(this.$progressBar);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(APCBaseActivity<VB, ViewModel, State> aPCBaseActivity, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.this$0 = aPCBaseActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x00cd, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r10, r1, r9) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 211
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.base.APCBaseActivity.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2$lambda$1(View view) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ta.LNd998w {
        public static final RFQ3AA8 njNibPNp = new RFQ3AA8();

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ APCBaseActivity<VB, ViewModel, State> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(APCBaseActivity<VB, ViewModel, State> aPCBaseActivity, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.this$0 = aPCBaseActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LinearLayout linearLayout;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                H8UuVVi h8UuVVi = this.this$0.isProgressBarInflated;
                this.label = 1;
                obj = h8UuVVi.rjljd6i(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue() && (linearLayout = this.this$0.progressLayout) != null) {
                com.paytm.android.chat.Bv3FS.nyeBEo(linearLayout);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ APCBaseActivity<VB, ViewModel, State> this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ APCBaseActivity<VB, ViewModel, State> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(APCBaseActivity<VB, ViewModel, State> aPCBaseActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aPCBaseActivity;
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
        public XbU7b(APCBaseActivity<VB, ViewModel, State> aPCBaseActivity, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.this$0 = aPCBaseActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.this$0, continuation);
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void jjhZYMmG() {
        this.disposable = ((VPCBaseViewModel) xINpNt2d()).getStates().n84TFkA9(Qa.MY3jR.BUFFER).osx7Pl0E(p310k3.AAnYcst.eszJ2B0a()).q1ORKN(new AAnYcst(), RFQ3AA8.njNibPNp);
    }

    public static final HTDmd rIHX3(View view, HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int iAXYSYCVY = HTDmd.VI3TfJlk.aXYSYCVY() | HTDmd.VI3TfJlk.oZ7qYn();
        view.setPadding(view.getPaddingLeft(), insets.osx7Pl0E(iAXYSYCVY).aXYSYCVY, view.getPaddingRight(), insets.osx7Pl0E(iAXYSYCVY).zDWsfFRp);
        return insets;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public final void c7YX1WU9() {
        setContentView(xDFeab8G().getRoot());
        B7egvu.oG3PNj(xDFeab8G().getRoot(), new RNKsLmd() { // from class: com.paytm.android.chat.base.MY3jR
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return APCBaseActivity.rIHX3(view, hTDmd);
            }
        });
        iKLSkMU1();
        jjhZYMmG();
        dUMDR3();
    }

    public abstract void dUMDR3();

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    public final void iKLSkMU1() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), p310k3.MY3jR.eszJ2B0a().plus(this.exceptionHandler), null, new N1vNRFSd(this, null), 2, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), Q5YIo.eszJ2B0a(), null, new XbU7b(this, null), 2, null);
        super.onDestroy();
    }

    public final void pLwVUFgf() {
        IDClkQ0 iDClkQ0 = this.showProgressJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.showProgressJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), p310k3.MY3jR.eLbhX59K().plus(this.exceptionHandler), null, new W7Cnq5(this, null), 2, null);
    }

    public final void qfNLGfG() {
        IDClkQ0 iDClkQ0 = this.hideProgressJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.hideProgressJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), p310k3.MY3jR.eLbhX59K().plus(this.exceptionHandler), null, new LNd998w(this, null), 2, null);
    }

    public void rVVCuD(JQAVH jqavh) {
        this.currentState = jqavh;
    }

    public abstract void utI2b6(JQAVH state);

    public abstract qxqs40.MY3jR xDFeab8G();

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void z4RQA() {
        super.z4RQA();
        Uc.AAnYcst.rjljd6i(this, false);
    }
}
