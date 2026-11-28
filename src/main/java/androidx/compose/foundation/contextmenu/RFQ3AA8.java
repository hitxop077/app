package androidx.compose.foundation.contextmenu;

import androidx.compose.foundation.gestures.LksRT6;
import androidx.compose.ui.input.pointer.BgOcqi;
import androidx.compose.ui.input.pointer.RNKsLmd;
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
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ HicDZW $state;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ HicDZW $state;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(HicDZW hicDZW) {
                super(1);
                this.$state = hicDZW;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m64invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m64invokek4lQ0M(long j10) {
                this.$state.aXYSYCVY(new HicDZW.MY3jR.AAnYcst(j10, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(HicDZW hicDZW, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$state = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$state, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                RNKsLmd rNKsLmd = (RNKsLmd) this.L$0;
                MY3jR mY3jR = new MY3jR(this.$state);
                this.label = 1;
                if (RFQ3AA8.zDWsfFRp(rNKsLmd, mY3jR, this) == coroutine_suspended) {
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
            return RFQ3AA8.aXYSYCVY(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.contextmenu.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0331RFQ3AA8 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onDown;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0331RFQ3AA8(Function1<? super fu36n3.W7Cnq5, Unit> function1, Continuation<? super C0331RFQ3AA8> continuation) {
            super(2, continuation);
            this.$onDown = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0331RFQ3AA8 c0331rfq3aa8 = new C0331RFQ3AA8(this.$onDown, continuation);
            c0331rfq3aa8.L$0 = obj;
            return c0331rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((C0331RFQ3AA8) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (r8 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r8)
                goto L53
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                java.lang.Object r1 = r7.L$0
                androidx.compose.ui.input.pointer.AAnYcst r1 = (androidx.compose.ui.input.pointer.AAnYcst) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L35
            L22:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                androidx.compose.ui.input.pointer.AAnYcst r1 = (androidx.compose.ui.input.pointer.AAnYcst) r1
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r8 = androidx.compose.foundation.contextmenu.RFQ3AA8.eszJ2B0a(r1, r7)
                if (r8 != r0) goto L35
                goto L52
            L35:
                androidx.compose.ui.input.pointer.IMpOqqn r8 = (androidx.compose.ui.input.pointer.IMpOqqn) r8
                r8.eszJ2B0a()
                kotlin.jvm.functions.Function1<fu36n3.W7Cnq5, kotlin.Unit> r4 = r7.$onDown
                long r5 = r8.oZ7qYn()
                fu36n3.W7Cnq5 r8 = fu36n3.W7Cnq5.zDWsfFRp(r5)
                r4.invoke(r8)
                r8 = 0
                r7.L$0 = r8
                r7.label = r2
                java.lang.Object r8 = androidx.compose.foundation.gestures.YcaGN.q1ORKN(r1, r8, r7, r3, r8)
                if (r8 != r0) goto L53
            L52:
                return r0
            L53:
                androidx.compose.ui.input.pointer.IMpOqqn r8 = (androidx.compose.ui.input.pointer.IMpOqqn) r8
                if (r8 == 0) goto L5a
                r8.eszJ2B0a()
            L5a:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.contextmenu.RFQ3AA8.C0331RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[LOOP:0: B:21:0x005a->B:25:0x0069, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object aXYSYCVY(androidx.compose.ui.input.pointer.AAnYcst r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.contextmenu.RFQ3AA8.MY3jR
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.contextmenu.RFQ3AA8$MY3jR r0 = (androidx.compose.foundation.contextmenu.RFQ3AA8.MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.contextmenu.RFQ3AA8$MY3jR r0 = new androidx.compose.foundation.contextmenu.RFQ3AA8$MY3jR
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.L$0
            androidx.compose.ui.input.pointer.AAnYcst r8 = (androidx.compose.ui.input.pointer.AAnYcst) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
        L38:
            r0.L$0 = r8
            r0.label = r3
            r9 = 0
            java.lang.Object r9 = androidx.compose.ui.input.pointer.AAnYcst.m7KrVcu(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            androidx.compose.ui.input.pointer.U080F r9 = (androidx.compose.ui.input.pointer.U080F) r9
            int r2 = r9.aXYSYCVY()
            boolean r2 = androidx.compose.ui.input.pointer.AXWzg4r.eLbhX59K(r2)
            if (r2 == 0) goto L38
            java.util.List r2 = r9.eLbhX59K()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5a:
            if (r6 >= r4) goto L6c
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.IMpOqqn r7 = (androidx.compose.ui.input.pointer.IMpOqqn) r7
            boolean r7 = androidx.compose.ui.input.pointer.VI3TfJlk.eszJ2B0a(r7)
            if (r7 != 0) goto L69
            goto L38
        L69:
            int r6 = r6 + 1
            goto L5a
        L6c:
            java.util.List r8 = r9.eLbhX59K()
            java.lang.Object r8 = r8.get(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.contextmenu.RFQ3AA8.aXYSYCVY(androidx.compose.ui.input.pointer.AAnYcst, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, HicDZW hicDZW) {
        return BgOcqi.zDWsfFRp(jqavh, LNd998w.eszJ2B0a, new AAnYcst(hicDZW, null));
    }

    public static final Object zDWsfFRp(RNKsLmd rNKsLmd, Function1 function1, Continuation continuation) {
        Object objZDWsfFRp = LksRT6.zDWsfFRp(rNKsLmd, new C0331RFQ3AA8(function1, null), continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }
}
