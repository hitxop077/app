package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.UvR31Td;
import androidx.compose.ui.input.pointer.BgOcqi;
import androidx.compose.ui.input.pointer.O0DWnU;
import androidx.compose.ui.platform.TEyEX;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return O5Z56VT6.oZ7qYn(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Boolean, Unit> $updateTouchMode;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ Function1<Boolean, Unit> $updateTouchMode;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Function1<? super Boolean, Unit> function1, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$updateTouchMode = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$updateTouchMode, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002f
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r4.label
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r4.L$0
                    androidx.compose.ui.input.pointer.AAnYcst r1 = (androidx.compose.ui.input.pointer.AAnYcst) r1
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L30
                L13:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L1b:
                    kotlin.ResultKt.throwOnFailure(r5)
                    java.lang.Object r5 = r4.L$0
                    androidx.compose.ui.input.pointer.AAnYcst r5 = (androidx.compose.ui.input.pointer.AAnYcst) r5
                    r1 = r5
                L23:
                    androidx.compose.ui.input.pointer.Gyx10a r5 = androidx.compose.ui.input.pointer.Gyx10a.Initial
                    r4.L$0 = r1
                    r4.label = r2
                    java.lang.Object r5 = r1.iqeJCB(r5, r4)
                    if (r5 != r0) goto L30
                    return r0
                L30:
                    androidx.compose.ui.input.pointer.U080F r5 = (androidx.compose.ui.input.pointer.U080F) r5
                    kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r3 = r4.$updateTouchMode
                    boolean r5 = androidx.compose.foundation.text.selection.O5Z56VT6.dUI84(r5)
                    r5 = r5 ^ r2
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                    r3.invoke(r5)
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.O5Z56VT6.GU39Hcg.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GU39Hcg(Function1<? super Boolean, Unit> function1, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$updateTouchMode = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = new GU39Hcg(this.$updateTouchMode, continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                MY3jR mY3jR = new MY3jR(this.$updateTouchMode, null);
                this.label = 1;
                if (rNKsLmd.jQ1un5PA(mY3jR, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.text.selection.GU39Hcg $observer;
        final /* synthetic */ Gyx10a $selectionAdjustment;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.compose.foundation.text.selection.GU39Hcg gU39Hcg, Gyx10a gyx10a) {
            super(1);
            this.$observer = gU39Hcg;
            this.$selectionAdjustment = gyx10a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.input.pointer.IMpOqqn) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn) {
            if (this.$observer.eszJ2B0a(iMpOqqn.oZ7qYn(), this.$selectionAdjustment)) {
                iMpOqqn.eszJ2B0a();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return O5Z56VT6.ivfTYNl(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.text.selection.GU39Hcg $mouseSelectionObserver;
        final /* synthetic */ UvR31Td $textDragObserver;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.foundation.text.selection.LNd998w $clicksCounter;
            final /* synthetic */ androidx.compose.foundation.text.selection.GU39Hcg $mouseSelectionObserver;
            final /* synthetic */ UvR31Td $textDragObserver;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.foundation.text.selection.GU39Hcg gU39Hcg, androidx.compose.foundation.text.selection.LNd998w lNd998w, UvR31Td uvR31Td, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$mouseSelectionObserver = gU39Hcg;
                this.$clicksCounter = lNd998w;
                this.$textDragObserver = uvR31Td;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$mouseSelectionObserver, this.$clicksCounter, this.$textDragObserver, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
            
                if (androidx.compose.foundation.text.selection.O5Z56VT6.oZ7qYn(r1, r2, r4, r10, r9) == r0) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
            
                if (androidx.compose.foundation.text.selection.O5Z56VT6.zPJpxWz(r1, r3, r10, r9) == r0) goto L32;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r9.label
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L27
                    if (r1 == r4) goto L1f
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    goto L1a
                L12:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L1a:
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L8a
                L1f:
                    java.lang.Object r1 = r9.L$0
                    androidx.compose.ui.input.pointer.AAnYcst r1 = (androidx.compose.ui.input.pointer.AAnYcst) r1
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L3a
                L27:
                    kotlin.ResultKt.throwOnFailure(r10)
                    java.lang.Object r10 = r9.L$0
                    r1 = r10
                    androidx.compose.ui.input.pointer.AAnYcst r1 = (androidx.compose.ui.input.pointer.AAnYcst) r1
                    r9.L$0 = r1
                    r9.label = r4
                    java.lang.Object r10 = androidx.compose.foundation.text.selection.O5Z56VT6.eszJ2B0a(r1, r9)
                    if (r10 != r0) goto L3a
                    goto L89
                L3a:
                    androidx.compose.ui.input.pointer.U080F r10 = (androidx.compose.ui.input.pointer.U080F) r10
                    boolean r4 = androidx.compose.foundation.text.selection.O5Z56VT6.dUI84(r10)
                    r5 = 0
                    if (r4 == 0) goto L77
                    int r4 = r10.aXYSYCVY()
                    boolean r4 = androidx.compose.ui.input.pointer.AXWzg4r.aXYSYCVY(r4)
                    if (r4 == 0) goto L77
                    java.util.List r4 = r10.eLbhX59K()
                    int r6 = r4.size()
                    r7 = 0
                L56:
                    if (r7 >= r6) goto L68
                    java.lang.Object r8 = r4.get(r7)
                    androidx.compose.ui.input.pointer.IMpOqqn r8 = (androidx.compose.ui.input.pointer.IMpOqqn) r8
                    boolean r8 = r8.mTWLV()
                    if (r8 == 0) goto L65
                    goto L77
                L65:
                    int r7 = r7 + 1
                    goto L56
                L68:
                    androidx.compose.foundation.text.selection.GU39Hcg r2 = r9.$mouseSelectionObserver
                    androidx.compose.foundation.text.selection.LNd998w r4 = r9.$clicksCounter
                    r9.L$0 = r5
                    r9.label = r3
                    java.lang.Object r10 = androidx.compose.foundation.text.selection.O5Z56VT6.eLbhX59K(r1, r2, r4, r10, r9)
                    if (r10 != r0) goto L8a
                    goto L89
                L77:
                    boolean r3 = androidx.compose.foundation.text.selection.O5Z56VT6.dUI84(r10)
                    if (r3 != 0) goto L8a
                    androidx.compose.foundation.text.UvR31Td r3 = r9.$textDragObserver
                    r9.L$0 = r5
                    r9.label = r2
                    java.lang.Object r10 = androidx.compose.foundation.text.selection.O5Z56VT6.zDWsfFRp(r1, r3, r10, r9)
                    if (r10 != r0) goto L8a
                L89:
                    return r0
                L8a:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.O5Z56VT6.N1vNRFSd.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.compose.foundation.text.selection.GU39Hcg gU39Hcg, UvR31Td uvR31Td, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$mouseSelectionObserver = gU39Hcg;
            this.$textDragObserver = uvR31Td;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$mouseSelectionObserver, this.$textDragObserver, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                MY3jR mY3jR = new MY3jR(this.$mouseSelectionObserver, new androidx.compose.foundation.text.selection.LNd998w(rNKsLmd.getViewConfiguration()), this.$textDragObserver, null);
                this.label = 1;
                if (androidx.compose.foundation.gestures.LksRT6.zDWsfFRp(rNKsLmd, mY3jR, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.text.selection.GU39Hcg $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.foundation.text.selection.GU39Hcg gU39Hcg) {
            super(1);
            this.$observer = gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.input.pointer.IMpOqqn) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn) {
            if (this.$observer.eLbhX59K(iMpOqqn.oZ7qYn())) {
                iMpOqqn.eszJ2B0a();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ UvR31Td $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(UvR31Td uvR31Td) {
            super(1);
            this.$observer = uvR31Td;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.input.pointer.IMpOqqn) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn) {
            this.$observer.aXYSYCVY(androidx.compose.ui.input.pointer.VI3TfJlk.dUI84(iMpOqqn));
            iMpOqqn.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return O5Z56VT6.zPJpxWz(null, null, null, this);
        }
    }

    public static final boolean dUI84(androidx.compose.ui.input.pointer.U080F u080f) {
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!O0DWnU.dUI84(((androidx.compose.ui.input.pointer.IMpOqqn) listELbhX59K.get(i10)).uYRSwDm(), O0DWnU.eszJ2B0a.aXYSYCVY())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f A[LOOP:0: B:19:0x0050->B:23:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object ivfTYNl(androidx.compose.ui.input.pointer.AAnYcst r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.text.selection.O5Z56VT6.MY3jR
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.text.selection.O5Z56VT6$MY3jR r0 = (androidx.compose.foundation.text.selection.O5Z56VT6.MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.O5Z56VT6$MY3jR r0 = new androidx.compose.foundation.text.selection.O5Z56VT6$MY3jR
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.input.pointer.AAnYcst r7 = (androidx.compose.ui.input.pointer.AAnYcst) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L45
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
        L38:
            androidx.compose.ui.input.pointer.Gyx10a r8 = androidx.compose.ui.input.pointer.Gyx10a.Main
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = r7.iqeJCB(r8, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            androidx.compose.ui.input.pointer.U080F r8 = (androidx.compose.ui.input.pointer.U080F) r8
            java.util.List r2 = r8.eLbhX59K()
            int r4 = r2.size()
            r5 = 0
        L50:
            if (r5 >= r4) goto L62
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.input.pointer.IMpOqqn r6 = (androidx.compose.ui.input.pointer.IMpOqqn) r6
            boolean r6 = androidx.compose.ui.input.pointer.VI3TfJlk.aXYSYCVY(r6)
            if (r6 != 0) goto L5f
            goto L38
        L5f:
            int r5 = r5 + 1
            goto L50
        L62:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.O5Z56VT6.ivfTYNl(androidx.compose.ui.input.pointer.AAnYcst, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007f, code lost:
    
        if (r11 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e7, code lost:
    
        if (r11 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e9, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object oZ7qYn(androidx.compose.ui.input.pointer.AAnYcst r7, androidx.compose.foundation.text.selection.GU39Hcg r8, androidx.compose.foundation.text.selection.LNd998w r9, androidx.compose.ui.input.pointer.U080F r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.O5Z56VT6.oZ7qYn(androidx.compose.ui.input.pointer.AAnYcst, androidx.compose.foundation.text.selection.GU39Hcg, androidx.compose.foundation.text.selection.LNd998w, androidx.compose.ui.input.pointer.U080F, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean osx7Pl0E(TEyEX tEyEX, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn2) {
        return fu36n3.W7Cnq5.qLLw0g(fu36n3.W7Cnq5.rJCQt16(iMpOqqn.oZ7qYn(), iMpOqqn2.oZ7qYn())) < androidx.compose.foundation.gestures.VI3TfJlk.rjljd6i(tEyEX, iMpOqqn.uYRSwDm());
    }

    public static final androidx.compose.ui.JQAVH qLLw0g(androidx.compose.ui.JQAVH jqavh, Function1 function1) {
        return BgOcqi.zDWsfFRp(jqavh, 8675309, new GU39Hcg(function1, null));
    }

    public static final androidx.compose.ui.JQAVH rjljd6i(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.text.selection.GU39Hcg gU39Hcg, UvR31Td uvR31Td) {
        return BgOcqi.eLbhX59K(jqavh, gU39Hcg, uvR31Td, new N1vNRFSd(gU39Hcg, uvR31Td, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009e, code lost:
    
        if (r11 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object zPJpxWz(androidx.compose.ui.input.pointer.AAnYcst r8, androidx.compose.foundation.text.UvR31Td r9, androidx.compose.ui.input.pointer.U080F r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.O5Z56VT6.zPJpxWz(androidx.compose.ui.input.pointer.AAnYcst, androidx.compose.foundation.text.UvR31Td, androidx.compose.ui.input.pointer.U080F, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
