package androidx.compose.material3;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.AbstractComposeView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O0DWnU extends AbstractComposeView {
    public final androidx.compose.runtime.FjjWA4N fdmP9GD;
    public final Function0 gmzPK;
    public final Window njNibPNp;
    public boolean pz7TsV;
    public final boolean vo5p9AUA;
    public Object vskcqLTQ;
    public final kotlinx.coroutines.QLaNltKD xINpNt2d;
    public final androidx.compose.animation.core.MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements OnBackAnimationCallback {
            public final /* synthetic */ androidx.compose.animation.core.MY3jR aXYSYCVY;
            public final /* synthetic */ Function0 eLbhX59K;
            public final /* synthetic */ kotlinx.coroutines.QLaNltKD eszJ2B0a;

            /* JADX INFO: renamed from: androidx.compose.material3.O0DWnU$AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0471AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ BackEvent $backEvent;
                final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0471AAnYcst(androidx.compose.animation.core.MY3jR mY3jR, BackEvent backEvent, Continuation<? super C0471AAnYcst> continuation) {
                    super(2, continuation);
                    this.$predictiveBackProgress = mY3jR;
                    this.$backEvent = backEvent;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0471AAnYcst(this.$predictiveBackProgress, this.$backEvent, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.animation.core.MY3jR mY3jR = this.$predictiveBackProgress;
                        Float fBoxFloat = Boxing.boxFloat(androidx.compose.material3.internal.Gyx10a.eszJ2B0a.eszJ2B0a(this.$backEvent.getProgress()));
                        this.label = 1;
                        if (mY3jR.n84TFkA9(fBoxFloat, this) == coroutine_suspended) {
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
                    return ((C0471AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material3.O0DWnU$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0472MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0472MY3jR(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super C0472MY3jR> continuation) {
                    super(2, continuation);
                    this.$predictiveBackProgress = mY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0472MY3jR(this.$predictiveBackProgress, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.animation.core.MY3jR mY3jR = this.$predictiveBackProgress;
                        Float fBoxFloat = Boxing.boxFloat(0.0f);
                        this.label = 1;
                        if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, null, null, null, this, 14, null) == coroutine_suspended) {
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
                    return ((C0472MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
                final /* synthetic */ BackEvent $backEvent;
                final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RFQ3AA8(androidx.compose.animation.core.MY3jR mY3jR, BackEvent backEvent, Continuation<? super RFQ3AA8> continuation) {
                    super(2, continuation);
                    this.$predictiveBackProgress = mY3jR;
                    this.$backEvent = backEvent;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new RFQ3AA8(this.$predictiveBackProgress, this.$backEvent, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.animation.core.MY3jR mY3jR = this.$predictiveBackProgress;
                        Float fBoxFloat = Boxing.boxFloat(androidx.compose.material3.internal.Gyx10a.eszJ2B0a.eszJ2B0a(this.$backEvent.getProgress()));
                        this.label = 1;
                        if (mY3jR.n84TFkA9(fBoxFloat, this) == coroutine_suspended) {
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
                    return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.animation.core.MY3jR mY3jR, Function0 function0) {
                this.eszJ2B0a = qLaNltKD;
                this.aXYSYCVY = mY3jR;
                this.eLbhX59K = function0;
            }

            public void onBackCancelled() {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new C0472MY3jR(this.aXYSYCVY, null), 3, null);
            }

            public void onBackInvoked() {
                this.eLbhX59K.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new C0471AAnYcst(this.aXYSYCVY, backEvent, null), 3, null);
            }

            public void onBackStarted(BackEvent backEvent) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new RFQ3AA8(this.aXYSYCVY, backEvent, null), 3, null);
            }
        }

        @JvmStatic
        public static final OnBackAnimationCallback eszJ2B0a(Function0<Unit> function0, androidx.compose.animation.core.MY3jR mY3jR, kotlinx.coroutines.QLaNltKD qLaNltKD) {
            return new MY3jR(qLaNltKD, mY3jR, function0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();

        @JvmStatic
        public static final OnBackInvokedCallback aXYSYCVY(final Function0<Unit> function0) {
            return new OnBackInvokedCallback() { // from class: androidx.compose.material3.UvR31Td
                public final void onBackInvoked() {
                    O0DWnU.MY3jR.eLbhX59K(function0);
                }
            };
        }

        public static final void eLbhX59K(Function0 function0) {
            function0.invoke();
        }

        @JvmStatic
        public static final void ivfTYNl(View view, Object obj) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj);
        }

        @JvmStatic
        public static final void zDWsfFRp(View view, Object obj) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, (OnBackInvokedCallback) obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(int i10) {
            super(2);
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            O0DWnU.this.Content(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public O0DWnU(Context context, Window window, boolean z10, Function0 function0, androidx.compose.animation.core.MY3jR mY3jR, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        super(context, null, 0, 6, null);
        this.njNibPNp = window;
        this.vo5p9AUA = z10;
        this.gmzPK = function0;
        this.zYD7SXW6 = mY3jR;
        this.xINpNt2d = qLaNltKD;
        this.fdmP9GD = AWBQ0Hz.ivfTYNl(Jg4Z0Io9.eszJ2B0a.eszJ2B0a(), null, 2, null);
    }

    private final void dUI84() {
        if (Build.VERSION.SDK_INT >= 33) {
            MY3jR.ivfTYNl(this, this.vskcqLTQ);
        }
        this.vskcqLTQ = null;
    }

    private final void osx7Pl0E() {
        int i10;
        if (!this.vo5p9AUA || (i10 = Build.VERSION.SDK_INT) < 33) {
            return;
        }
        if (this.vskcqLTQ == null) {
            this.vskcqLTQ = i10 >= 34 ? androidx.appcompat.app.HicDZW.eszJ2B0a(AAnYcst.eszJ2B0a(this.gmzPK, this.zYD7SXW6, this.xINpNt2d)) : MY3jR.aXYSYCVY(this.gmzPK);
        }
        MY3jR.zDWsfFRp(this, this.vskcqLTQ);
    }

    private final void setContent(Function2 function2) {
        this.fdmP9GD.setValue(function2);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void Content(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(576708319);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(576708319, i11, -1, "androidx.compose.material3.ModalBottomSheetDialogLayout.Content (ModalBottomSheet.android.kt:352)");
            }
            getContent().invoke(sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(i10));
        }
    }

    public final Function2 getContent() {
        return (Function2) this.fdmP9GD.getValue();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.pz7TsV;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        osx7Pl0E();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dUI84();
    }

    public final void setContent(androidx.compose.runtime.O5Z56VT6 o5z56vt6, Function2 function2) {
        setParentCompositionContext(o5z56vt6);
        setContent(function2);
        this.pz7TsV = true;
        createComposition();
    }
}
