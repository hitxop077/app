package androidx.compose.foundation.text;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GMtmhHQ {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ UvR31Td $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(UvR31Td uvR31Td) {
            super(1);
            this.$observer = uvR31Td;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m100invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m100invokek4lQ0M(long j10) {
            this.$observer.eLbhX59K(j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ UvR31Td $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(UvR31Td uvR31Td) {
            super(0);
            this.$observer = uvR31Td;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m101invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m101invoke() {
            this.$observer.onCancel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ UvR31Td $observer;
        final /* synthetic */ androidx.compose.ui.input.pointer.RNKsLmd $this_detectDownAndDragGesturesWithObserver;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ UvR31Td $observer;
            final /* synthetic */ androidx.compose.ui.input.pointer.RNKsLmd $this_detectDownAndDragGesturesWithObserver;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, UvR31Td uvR31Td, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$this_detectDownAndDragGesturesWithObserver = rNKsLmd;
                this.$observer = uvR31Td;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = this.$this_detectDownAndDragGesturesWithObserver;
                    UvR31Td uvR31Td = this.$observer;
                    this.label = 1;
                    if (GMtmhHQ.zDWsfFRp(rNKsLmd, uvR31Td, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: androidx.compose.foundation.text.GMtmhHQ$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0384MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ UvR31Td $observer;
            final /* synthetic */ androidx.compose.ui.input.pointer.RNKsLmd $this_detectDownAndDragGesturesWithObserver;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0384MY3jR(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, UvR31Td uvR31Td, Continuation<? super C0384MY3jR> continuation) {
                super(2, continuation);
                this.$this_detectDownAndDragGesturesWithObserver = rNKsLmd;
                this.$observer = uvR31Td;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0384MY3jR(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = this.$this_detectDownAndDragGesturesWithObserver;
                    UvR31Td uvR31Td = this.$observer;
                    this.label = 1;
                    if (GMtmhHQ.ivfTYNl(rNKsLmd, uvR31Td, this) == coroutine_suspended) {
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
                return ((C0384MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, UvR31Td uvR31Td, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_detectDownAndDragGesturesWithObserver = rNKsLmd;
            this.$observer = uvR31Td;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            kotlinx.coroutines.CWlPQz9u cWlPQz9u = kotlinx.coroutines.CWlPQz9u.UNDISPATCHED;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, cWlPQz9u, new C0384MY3jR(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, null), 1, null);
            return kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, cWlPQz9u, new AAnYcst(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, null), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super IDClkQ0> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ UvR31Td $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(UvR31Td uvR31Td) {
            super(2);
            this.$observer = uvR31Td;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m102invokeUv8p0NA((androidx.compose.ui.input.pointer.IMpOqqn) obj, ((fu36n3.W7Cnq5) obj2).bsO5Vo());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final void m102invokeUv8p0NA(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, long j10) {
            this.$observer.aXYSYCVY(j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ UvR31Td $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(UvR31Td uvR31Td) {
            super(0);
            this.$observer = uvR31Td;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m103invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m103invoke() {
            this.$observer.onStop();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ UvR31Td $observer;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(UvR31Td uvR31Td, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$observer = uvR31Td;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = new XbU7b(this.$observer, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r14 == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005d -> B:18:0x0060). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2c
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r13.L$1
                androidx.compose.ui.input.pointer.IMpOqqn r1 = (androidx.compose.ui.input.pointer.IMpOqqn) r1
                java.lang.Object r4 = r13.L$0
                androidx.compose.ui.input.pointer.AAnYcst r4 = (androidx.compose.ui.input.pointer.AAnYcst) r4
                kotlin.ResultKt.throwOnFailure(r14)
                r7 = r13
                goto L60
            L1b:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L23:
                java.lang.Object r1 = r13.L$0
                androidx.compose.ui.input.pointer.AAnYcst r1 = (androidx.compose.ui.input.pointer.AAnYcst) r1
                kotlin.ResultKt.throwOnFailure(r14)
                r7 = r13
                goto L45
            L2c:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r14 = r13.L$0
                r4 = r14
                androidx.compose.ui.input.pointer.AAnYcst r4 = (androidx.compose.ui.input.pointer.AAnYcst) r4
                r13.L$0 = r4
                r13.label = r3
                r5 = 0
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r13
                java.lang.Object r14 = androidx.compose.foundation.gestures.YcaGN.ivfTYNl(r4, r5, r6, r7, r8, r9)
                if (r14 != r0) goto L44
                goto L5f
            L44:
                r1 = r4
            L45:
                androidx.compose.ui.input.pointer.IMpOqqn r14 = (androidx.compose.ui.input.pointer.IMpOqqn) r14
                androidx.compose.foundation.text.UvR31Td r4 = r7.$observer
                long r5 = r14.oZ7qYn()
                r4.eszJ2B0a(r5)
                r4 = r1
                r1 = r14
            L52:
                r7.L$0 = r4
                r7.L$1 = r1
                r7.label = r2
                r14 = 0
                java.lang.Object r14 = androidx.compose.ui.input.pointer.AAnYcst.m7KrVcu(r4, r14, r13, r3, r14)
                if (r14 != r0) goto L60
            L5f:
                return r0
            L60:
                androidx.compose.ui.input.pointer.U080F r14 = (androidx.compose.ui.input.pointer.U080F) r14
                java.util.List r14 = r14.eLbhX59K()
                int r5 = r14.size()
                r6 = 0
            L6b:
                if (r6 >= r5) goto L8b
                java.lang.Object r8 = r14.get(r6)
                androidx.compose.ui.input.pointer.IMpOqqn r8 = (androidx.compose.ui.input.pointer.IMpOqqn) r8
                long r9 = r8.osx7Pl0E()
                long r11 = r1.osx7Pl0E()
                boolean r9 = androidx.compose.ui.input.pointer.RkdvoZ.zDWsfFRp(r9, r11)
                if (r9 == 0) goto L88
                boolean r8 = r8.rjljd6i()
                if (r8 == 0) goto L88
                goto L52
            L88:
                int r6 = r6 + 1
                goto L6b
            L8b:
                androidx.compose.foundation.text.UvR31Td r14 = r7.$observer
                r14.zDWsfFRp()
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.GMtmhHQ.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object eLbhX59K(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, UvR31Td uvR31Td, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new MY3jR(rNKsLmd, uvR31Td, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public static final Object ivfTYNl(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, UvR31Td uvR31Td, Continuation continuation) {
        Object objZDWsfFRp = androidx.compose.foundation.gestures.LksRT6.zDWsfFRp(rNKsLmd, new XbU7b(uvR31Td, null), continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public static final Object zDWsfFRp(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, UvR31Td uvR31Td, Continuation continuation) {
        Object objZDWsfFRp = androidx.compose.foundation.gestures.VI3TfJlk.zDWsfFRp(rNKsLmd, new AAnYcst(uvR31Td), new RFQ3AA8(uvR31Td), new LNd998w(uvR31Td), new N1vNRFSd(uvR31Td), continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }
}
