package androidx.compose.ui.platform;

import android.view.View;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XHtY1tQ implements androidx.compose.runtime.NUIvmoc, androidx.lifecycle.XR9Xco {
    public boolean gmzPK;
    public final AndroidComposeView njNibPNp;
    public final androidx.compose.runtime.NUIvmoc vo5p9AUA;
    public Function2 xINpNt2d = Q5YIo.eszJ2B0a.eszJ2B0a();
    public androidx.lifecycle.VI3TfJlk zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.XHtY1tQ$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0535MY3jR extends Lambda implements Function2 {
            final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
            final /* synthetic */ XHtY1tQ this$0;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.XHtY1tQ$MY3jR$MY3jR$AAnYcst */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ XHtY1tQ this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(XHtY1tQ xHtY1tQ, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.this$0 = xHtY1tQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        AndroidComposeView androidComposeViewMK94T = this.this$0.mK94T();
                        this.label = 1;
                        if (androidComposeViewMK94T.baBvqf(this) == coroutine_suspended) {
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
                    return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.XHtY1tQ$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0536MY3jR extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ XHtY1tQ this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0536MY3jR(XHtY1tQ xHtY1tQ, Continuation<? super C0536MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = xHtY1tQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0536MY3jR(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        AndroidComposeView androidComposeViewMK94T = this.this$0.mK94T();
                        this.label = 1;
                        if (androidComposeViewMK94T.pXVfQS(this) == coroutine_suspended) {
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
                    return ((C0536MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.XHtY1tQ$MY3jR$MY3jR$RFQ3AA8 */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends Lambda implements Function2 {
                final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
                final /* synthetic */ XHtY1tQ this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public RFQ3AA8(XHtY1tQ xHtY1tQ, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
                    super(2);
                    this.this$0 = xHtY1tQ;
                    this.$content = function2;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1193460702, i10, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous>.<anonymous> (Wrapper.android.kt:154)");
                    }
                    AndroidCompositionLocals_androidKt.eszJ2B0a(this.this$0.mK94T(), this.$content, sFMiYa, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0535MY3jR(XHtY1tQ xHtY1tQ, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
                super(2);
                this.this$0 = xHtY1tQ;
                this.$content = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2000640158, i10, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:134)");
                }
                AndroidComposeView androidComposeViewMK94T = this.this$0.mK94T();
                int i11 = androidx.compose.ui.SFMiYa.inspection_slot_table_set;
                Object tag = androidComposeViewMK94T.getTag(i11);
                Set set = TypeIntrinsics.isMutableSet(tag) ? (Set) tag : null;
                if (set == null) {
                    Object parent = this.this$0.mK94T().getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    Object tag2 = view != null ? view.getTag(i11) : null;
                    set = TypeIntrinsics.isMutableSet(tag2) ? (Set) tag2 : null;
                }
                if (set != null) {
                    set.add(sFMiYa.ydGaB1bU());
                    sFMiYa.ceTXybVl();
                }
                AndroidComposeView androidComposeViewMK94T2 = this.this$0.mK94T();
                boolean zANB31q = sFMiYa.aNB31q(this.this$0);
                XHtY1tQ xHtY1tQ = this.this$0;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new C0536MY3jR(xHtY1tQ, null);
                    sFMiYa.z3luKc(objSgXstV);
                }
                androidx.compose.runtime.CWlPQz9u.dUI84(androidComposeViewMK94T2, (Function2) objSgXstV, sFMiYa, 0);
                AndroidComposeView androidComposeViewMK94T3 = this.this$0.mK94T();
                boolean zANB31q2 = sFMiYa.aNB31q(this.this$0);
                XHtY1tQ xHtY1tQ2 = this.this$0;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new AAnYcst(xHtY1tQ2, null);
                    sFMiYa.z3luKc(objSgXstV2);
                }
                androidx.compose.runtime.CWlPQz9u.dUI84(androidComposeViewMK94T3, (Function2) objSgXstV2, sFMiYa, 0);
                androidx.compose.runtime.LksRT6.eszJ2B0a(ejcerpj.LNd998w.eszJ2B0a().zDWsfFRp(set), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1193460702, true, new RFQ3AA8(this.this$0, this.$content), sFMiYa, 54), sFMiYa, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(1);
            this.$content = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AndroidComposeView.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(AndroidComposeView.AAnYcst aAnYcst) {
            if (XHtY1tQ.this.gmzPK) {
                return;
            }
            androidx.lifecycle.VI3TfJlk lifecycle = aAnYcst.eszJ2B0a().getLifecycle();
            XHtY1tQ.this.xINpNt2d = this.$content;
            if (XHtY1tQ.this.zYD7SXW6 == null) {
                XHtY1tQ.this.zYD7SXW6 = lifecycle;
                lifecycle.eszJ2B0a(XHtY1tQ.this);
            } else if (lifecycle.aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED)) {
                XHtY1tQ.this.eImdmIyv().aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-2000640158, true, new C0535MY3jR(XHtY1tQ.this, this.$content)));
            }
        }
    }

    public XHtY1tQ(AndroidComposeView androidComposeView, androidx.compose.runtime.NUIvmoc nUIvmoc) {
        this.njNibPNp = androidComposeView;
        this.vo5p9AUA = nUIvmoc;
    }

    @Override // androidx.compose.runtime.NUIvmoc
    public void aXYSYCVY(Function2 function2) {
        this.njNibPNp.setOnViewTreeOwnersAvailable(new MY3jR(function2));
    }

    @Override // androidx.compose.runtime.NUIvmoc
    public void dispose() {
        if (!this.gmzPK) {
            this.gmzPK = true;
            this.njNibPNp.getView().setTag(androidx.compose.ui.SFMiYa.wrapped_composition_tag, null);
            androidx.lifecycle.VI3TfJlk vI3TfJlk = this.zYD7SXW6;
            if (vI3TfJlk != null) {
                vI3TfJlk.zDWsfFRp(this);
            }
        }
        this.vo5p9AUA.dispose();
    }

    public final androidx.compose.runtime.NUIvmoc eImdmIyv() {
        return this.vo5p9AUA;
    }

    public final AndroidComposeView mK94T() {
        return this.njNibPNp;
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
            dispose();
        } else {
            if (mY3jR != androidx.lifecycle.VI3TfJlk.MY3jR.ON_CREATE || this.gmzPK) {
                return;
            }
            aXYSYCVY(this.xINpNt2d);
        }
    }
}
