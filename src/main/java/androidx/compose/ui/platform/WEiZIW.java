package androidx.compose.ui.platform;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class WEiZIW {
    public static final WEiZIW eszJ2B0a = new WEiZIW();
    public static final AtomicReference aXYSYCVY = new AtomicReference(Uax1Qkb.eszJ2B0a.eLbhX59K());
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.MNBnd $newRecomposer;
        final /* synthetic */ View $rootView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.runtime.MNBnd mNBnd, View view, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$newRecomposer = mNBnd;
            this.$rootView = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$newRecomposer, this.$rootView, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.runtime.MNBnd mNBnd = this.$newRecomposer;
                    this.label = 1;
                    if (mNBnd.cn2fu(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (JmDWKvbs.osx7Pl0E(this.$rootView) == this.$newRecomposer) {
                    JmDWKvbs.rjljd6i(this.$rootView, null);
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                if (JmDWKvbs.osx7Pl0E(this.$rootView) == this.$newRecomposer) {
                    JmDWKvbs.rjljd6i(this.$rootView, null);
                }
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final androidx.compose.runtime.MNBnd eszJ2B0a(View view) {
        androidx.compose.runtime.MNBnd mNBndEszJ2B0a = ((Uax1Qkb) aXYSYCVY.get()).eszJ2B0a(view);
        JmDWKvbs.rjljd6i(view, mNBndEszJ2B0a);
        view.addOnAttachStateChangeListener(new MY3jR(kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, p195gb.W7Cnq5.dUI84(view.getHandler(), "windowRecomposer cleanup").cn2fu(), null, new AAnYcst(mNBndEszJ2B0a, view, null), 2, null)));
        return mNBndEszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnAttachStateChangeListener {
        public final /* synthetic */ kotlinx.coroutines.IDClkQ0 njNibPNp;

        public MY3jR(kotlinx.coroutines.IDClkQ0 iDClkQ0) {
            this.njNibPNp = iDClkQ0;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
