package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.graphics.EcP69;
import androidx.compose.ui.platform.C7hy1o;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends AjKBk {
    public IDClkQ0 aXYSYCVY;
    public ZIAa4n eLbhX59K;
    public kotlinx.coroutines.flow.AliKj1I zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<ZIAa4n, Unit> $initializeRequest;
        final /* synthetic */ AjKBk.MY3jR $node;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0411MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ C7hy1o $$this$launchTextInputSession;
            final /* synthetic */ Function1<ZIAa4n, Unit> $initializeRequest;
            final /* synthetic */ AjKBk.MY3jR $node;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.MY3jR$AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C0412AAnYcst extends FunctionReferenceImpl implements Function1 {
                final /* synthetic */ AjKBk.MY3jR $node;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0412AAnYcst(AjKBk.MY3jR mY3jR) {
                    super(1, Intrinsics.Kotlin.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                    this.$node = mY3jR;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m119invoke58bKbWc(((EcP69) obj).jAM6dcNA());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
                public final void m119invoke58bKbWc(float[] fArr) {
                    MY3jR.jAM6dcNA(this.$node, fArr);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0413MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ FtRxP0tp $inputMethodManager;
                int label;
                final /* synthetic */ MY3jR this$0;

                /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.MY3jR$AAnYcst$MY3jR$MY3jR$AAnYcst, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0414AAnYcst implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ FtRxP0tp njNibPNp;

                    public C0414AAnYcst(FtRxP0tp ftRxP0tp) {
                        this.njNibPNp = ftRxP0tp;
                    }

                    @Override // kotlinx.coroutines.flow.JQAVH
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(Unit unit, Continuation continuation) {
                        this.njNibPNp.ivfTYNl();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.MY3jR$AAnYcst$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0415MY3jR extends Lambda implements Function1 {
                    public static final C0415MY3jR INSTANCE = new C0415MY3jR();

                    public C0415MY3jR() {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).longValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(long j10) {
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0413MY3jR(MY3jR mY3jR, FtRxP0tp ftRxP0tp, Continuation<? super C0413MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = mY3jR;
                    this.$inputMethodManager = ftRxP0tp;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0413MY3jR(this.this$0, this.$inputMethodManager, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
                
                    if (r5.collect(r1, r4) == r0) goto L17;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    /*
                        r4 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r4.label
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 == r2) goto L16
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L16:
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L44
                    L1a:
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L2c
                    L1e:
                        kotlin.ResultKt.throwOnFailure(r5)
                        androidx.compose.foundation.text.input.internal.MY3jR$AAnYcst$MY3jR$MY3jR$MY3jR r5 = androidx.compose.foundation.text.input.internal.MY3jR.AAnYcst.C0411MY3jR.C0413MY3jR.C0415MY3jR.INSTANCE
                        r4.label = r3
                        java.lang.Object r5 = androidx.compose.runtime.FtRxP0tp.aXYSYCVY(r5, r4)
                        if (r5 != r0) goto L2c
                        goto L43
                    L2c:
                        androidx.compose.foundation.text.input.internal.MY3jR r5 = r4.this$0
                        kotlinx.coroutines.flow.AliKj1I r5 = androidx.compose.foundation.text.input.internal.MY3jR.uTIfLNK0(r5)
                        if (r5 == 0) goto L4a
                        androidx.compose.foundation.text.input.internal.MY3jR$AAnYcst$MY3jR$MY3jR$AAnYcst r1 = new androidx.compose.foundation.text.input.internal.MY3jR$AAnYcst$MY3jR$MY3jR$AAnYcst
                        androidx.compose.foundation.text.input.internal.FtRxP0tp r3 = r4.$inputMethodManager
                        r1.<init>(r3)
                        r4.label = r2
                        java.lang.Object r5 = r5.collect(r1, r4)
                        if (r5 != r0) goto L44
                    L43:
                        return r0
                    L44:
                        kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                        r5.<init>()
                        throw r5
                    L4a:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.MY3jR.AAnYcst.C0411MY3jR.C0413MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0413MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0411MY3jR(C7hy1o c7hy1o, Function1<? super ZIAa4n, Unit> function1, MY3jR mY3jR, AjKBk.MY3jR mY3jR2, Continuation<? super C0411MY3jR> continuation) {
                super(2, continuation);
                this.$$this$launchTextInputSession = c7hy1o;
                this.$initializeRequest = function1;
                this.this$0 = mY3jR;
                this.$node = mY3jR2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0411MY3jR c0411MY3jR = new C0411MY3jR(this.$$this$launchTextInputSession, this.$initializeRequest, this.this$0, this.$node, continuation);
                c0411MY3jR.L$0 = obj;
                return c0411MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                        FtRxP0tp ftRxP0tp = (FtRxP0tp) Wg91SLQ.eLbhX59K().invoke(this.$$this$launchTextInputSession.getView());
                        ZIAa4n zIAa4n = new ZIAa4n(this.$$this$launchTextInputSession.getView(), new C0412AAnYcst(this.$node), ftRxP0tp);
                        if (androidx.compose.foundation.text.handwriting.LNd998w.eszJ2B0a()) {
                            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C0413MY3jR(this.this$0, ftRxP0tp, null), 3, null);
                        }
                        Function1<ZIAa4n, Unit> function1 = this.$initializeRequest;
                        if (function1 != null) {
                            function1.invoke(zIAa4n);
                        }
                        this.this$0.eLbhX59K = zIAa4n;
                        C7hy1o c7hy1o = this.$$this$launchTextInputSession;
                        this.label = 1;
                        if (c7hy1o.eszJ2B0a(zIAa4n, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                } catch (Throwable th2) {
                    this.this$0.eLbhX59K = null;
                    throw th2;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<?> continuation) {
                return ((C0411MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super ZIAa4n, Unit> function1, MY3jR mY3jR, AjKBk.MY3jR mY3jR2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$initializeRequest = function1;
            this.this$0 = mY3jR;
            this.$node = mY3jR2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$initializeRequest, this.this$0, this.$node, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C7hy1o c7hy1o, Continuation<?> continuation) {
            return ((AAnYcst) create(c7hy1o, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                C0411MY3jR c0411MY3jR = new C0411MY3jR((C7hy1o) this.L$0, this.$initializeRequest, this.this$0, this.$node, null);
                this.label = 1;
                if (kotlinx.coroutines.YcaGN.dUI84(c0411MY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0416MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.text.input.O5Z56VT6 $imeOptions;
        final /* synthetic */ Function1<List<? extends androidx.compose.ui.text.input.HicDZW>, Unit> $onEditCommand;
        final /* synthetic */ Function1<androidx.compose.ui.text.input.NUIvmoc, Unit> $onImeActionPerformed;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0416MY3jR(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, MY3jR mY3jR, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, Function1<? super List<? extends androidx.compose.ui.text.input.HicDZW>, Unit> function1, Function1<? super androidx.compose.ui.text.input.NUIvmoc, Unit> function2) {
            super(1);
            this.$value = cWlPQz9u;
            this.this$0 = mY3jR;
            this.$imeOptions = o5z56vt6;
            this.$onEditCommand = function1;
            this.$onImeActionPerformed = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ZIAa4n) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ZIAa4n zIAa4n) {
            zIAa4n.q1ORKN(this.$value, this.this$0.rjljd6i(), this.$imeOptions, this.$onEditCommand, this.$onImeActionPerformed);
        }
    }

    public static final void jAM6dcNA(AjKBk.MY3jR mY3jR, float[] fArr) {
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9AkPTh9t = mY3jR.akPTh9t();
        if (jg4Z0Io9AkPTh9t != null) {
            if (!jg4Z0Io9AkPTh9t.oyaOvpOs()) {
                jg4Z0Io9AkPTh9t = null;
            }
            if (jg4Z0Io9AkPTh9t == null) {
                return;
            }
            jg4Z0Io9AkPTh9t.rCZ0V(fArr);
        }
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void aXYSYCVY(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u2) {
        ZIAa4n zIAa4n = this.eLbhX59K;
        if (zIAa4n != null) {
            zIAa4n.uTIfLNK0(cWlPQz9u, cWlPQz9u2);
        }
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void dUI84(fu36n3.HicDZW hicDZW) {
        ZIAa4n zIAa4n = this.eLbhX59K;
        if (zIAa4n != null) {
            zIAa4n.zPJpxWz(hicDZW);
        }
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void eLbhX59K() {
        rJCQt16(null);
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void eszJ2B0a() {
        IDClkQ0 iDClkQ0 = this.aXYSYCVY;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.aXYSYCVY = null;
        kotlinx.coroutines.flow.AliKj1I aliKj1IMTWLV = mTWLV();
        if (aliKj1IMTWLV != null) {
            aliKj1IMTWLV.aXYSYCVY();
        }
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void ivfTYNl(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, Function1 function1, fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
        ZIAa4n zIAa4n = this.eLbhX59K;
        if (zIAa4n != null) {
            zIAa4n.uYRSwDm(cWlPQz9u, afGFIA, qLaNltKD, hicDZW, hicDZW2);
        }
    }

    public final kotlinx.coroutines.flow.AliKj1I mTWLV() {
        kotlinx.coroutines.flow.AliKj1I aliKj1I = this.zDWsfFRp;
        if (aliKj1I != null) {
            return aliKj1I;
        }
        if (!androidx.compose.foundation.text.handwriting.LNd998w.eszJ2B0a()) {
            return null;
        }
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(1, 0, kotlinx.coroutines.channels.MY3jR.DROP_LATEST, 2, null);
        this.zDWsfFRp = aliKj1IAXYSYCVY;
        return aliKj1IAXYSYCVY;
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void oZ7qYn(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, Function1 function1, Function1 function2) {
        rJCQt16(new C0416MY3jR(cWlPQz9u, this, o5z56vt6, function1, function2));
    }

    @Override // androidx.compose.foundation.text.input.internal.AjKBk
    public void qLLw0g() {
        kotlinx.coroutines.flow.AliKj1I aliKj1IMTWLV = mTWLV();
        if (aliKj1IMTWLV != null) {
            aliKj1IMTWLV.eLbhX59K(Unit.INSTANCE);
        }
    }

    public final void rJCQt16(Function1 function1) {
        AjKBk.MY3jR mY3jRRjljd6i = rjljd6i();
        if (mY3jRRjljd6i == null) {
            return;
        }
        this.aXYSYCVY = mY3jRRjljd6i.eS7gMnr(new AAnYcst(function1, this, mY3jRRjljd6i, null));
    }
}
