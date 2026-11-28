package net.one97.paytm.design.utils.compose;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.IGmZk;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.GU39Hcg;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.focus.ItX6BnZf;
import androidx.compose.ui.focus.VVpVRy;
import androidx.compose.ui.focus.XbU7b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CuakH3s9;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: net.one97.paytm.design.utils.compose.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1617AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ View $view;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1617AAnYcst(View view, Continuation<? super C1617AAnYcst> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(IGmZk iGmZk, View view) {
            iGmZk.setValue(Boolean.valueOf(AAnYcst.aXYSYCVY(view)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C1617AAnYcst c1617AAnYcst = new C1617AAnYcst(this.$view, continuation);
            c1617AAnYcst.L$0 = obj;
            return c1617AAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IGmZk iGmZk, Continuation<? super Unit> continuation) {
            return ((C1617AAnYcst) create(iGmZk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final IGmZk iGmZk = (IGmZk) this.L$0;
                final ViewTreeObserver viewTreeObserver = this.$view.getViewTreeObserver();
                final View view = this.$view;
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.paytm.design.utils.compose.RFQ3AA8
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        AAnYcst.C1617AAnYcst.invokeSuspend$lambda$0(iGmZk, view);
                    }
                };
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
                Function0 function0 = new Function0() { // from class: net.one97.paytm.design.utils.compose.LNd998w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AAnYcst.C1617AAnYcst.invokeSuspend$lambda$1(viewTreeObserver, onGlobalLayoutListener);
                    }
                };
                this.label = 1;
                if (iGmZk.mOqPmzTu(function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public static final MY3jR njNibPNp = new MY3jR();

        /* JADX INFO: renamed from: net.one97.paytm.design.utils.compose.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1618MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ VVpVRy $focusManager;
            final /* synthetic */ QwG7ExJ $isKeyboardOpen$delegate;
            final /* synthetic */ FjjWA4N $keyboardAppearedSinceLastFocused$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1618MY3jR(VVpVRy vVpVRy, QwG7ExJ qwG7ExJ, FjjWA4N fjjWA4N, Continuation<? super C1618MY3jR> continuation) {
                super(2, continuation);
                this.$focusManager = vVpVRy;
                this.$isKeyboardOpen$delegate = qwG7ExJ;
                this.$keyboardAppearedSinceLastFocused$delegate = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1618MY3jR(this.$focusManager, this.$isKeyboardOpen$delegate, this.$keyboardAppearedSinceLastFocused$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (MY3jR.zPJpxWz(this.$isKeyboardOpen$delegate)) {
                    MY3jR.rjljd6i(this.$keyboardAppearedSinceLastFocused$delegate, true);
                } else if (MY3jR.oZ7qYn(this.$keyboardAppearedSinceLastFocused$delegate)) {
                    VVpVRy.osx7Pl0E(this.$focusManager, false, 1, null);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1618MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        private static final void dUI84(FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean oZ7qYn(FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        private static final boolean osx7Pl0E(FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit qLLw0g(FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, ItX6BnZf it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (osx7Pl0E(fjjWA4N) != it2.isFocused()) {
                dUI84(fjjWA4N, it2.isFocused());
                if (osx7Pl0E(fjjWA4N)) {
                    rjljd6i(fjjWA4N2, false);
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void rjljd6i(FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean zPJpxWz(QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return ivfTYNl((JQAVH) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final JQAVH ivfTYNl(JQAVH composed, SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            sFMiYa.rJCQt16(-892746228);
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-892746228, i10, -1, "net.one97.paytm.design.utils.compose.clearFocusOnKeyboardDismiss.<anonymous> (KeyboardExt.kt:24)");
            }
            sFMiYa.rJCQt16(1119490777);
            Object objSgXstV = sFMiYa.sgXstV();
            SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(1119493433);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYa.z3luKc(objSgXstV2);
            }
            final FjjWA4N fjjWA4N2 = (FjjWA4N) objSgXstV2;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(1119495234);
            if (osx7Pl0E(fjjWA4N)) {
                QwG7ExJ qwG7ExJELbhX59K = AAnYcst.eLbhX59K(sFMiYa, 0);
                VVpVRy vVpVRy = (VVpVRy) sFMiYa.gA0EO(CuakH3s9.osx7Pl0E());
                Boolean boolValueOf = Boolean.valueOf(zPJpxWz(qwG7ExJELbhX59K));
                sFMiYa.rJCQt16(1119500711);
                boolean zMTWLV = sFMiYa.mTWLV(qwG7ExJELbhX59K) | sFMiYa.aNB31q(vVpVRy);
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new C1618MY3jR(vVpVRy, qwG7ExJELbhX59K, fjjWA4N2, null);
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV3, sFMiYa, 0);
            }
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(1119509398);
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.design.utils.compose.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AAnYcst.MY3jR.qLLw0g(fjjWA4N, fjjWA4N2, (ItX6BnZf) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV4);
            }
            sFMiYa.uYRSwDm();
            JQAVH jqavhEszJ2B0a = XbU7b.eszJ2B0a(composed, (Function1) objSgXstV4);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhEszJ2B0a;
        }
    }

    public static final boolean aXYSYCVY(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int height = view.getRootView().getHeight();
        return ((double) (height - rect.bottom)) > ((double) height) * 0.15d;
    }

    public static final QwG7ExJ eLbhX59K(SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1562748574);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1562748574, i10, -1, "net.one97.paytm.design.utils.compose.rememberIsKeyboardOpen (KeyboardExt.kt:53)");
        }
        View view = (View) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
        Boolean boolValueOf = Boolean.valueOf(aXYSYCVY(view));
        sFMiYa.rJCQt16(-897057835);
        boolean zANB31q = sFMiYa.aNB31q(view);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new C1617AAnYcst(view, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        QwG7ExJ qwG7ExJYxejkub = SvaBAkIt.yxejkub(boolValueOf, (Function2) objSgXstV, sFMiYa, 0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return qwG7ExJYxejkub;
    }

    public static final JQAVH eszJ2B0a(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<this>");
        return GU39Hcg.eLbhX59K(jqavh, null, MY3jR.njNibPNp, 1, null);
    }
}
