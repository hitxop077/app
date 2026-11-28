package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.InlineMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract /* synthetic */ class PGzD6265 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ Function3<Object, Object, Continuation<Object>, Object> $transform;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function3<Object, Object, ? super Continuation<Object>, ? extends Object> function3, Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
            this.$transform = function3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4c
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L40
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                java.lang.Object r7 = r6.L$1
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                kotlin.jvm.functions.Function3<java.lang.Object, java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r4 = r6.$transform
                r5 = 0
                r5 = r7[r5]
                r7 = r7[r3]
                r6.L$0 = r1
                r6.label = r3
                java.lang.Object r7 = r4.invoke(r5, r7, r6)
                if (r7 != r0) goto L40
                goto L4b
            L40:
                r3 = 0
                r6.L$0 = r3
                r6.label = r2
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L4c
            L4b:
                return r0
            L4c:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.PGzD6265.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(JQAVH jqavh, Object[] objArr, Continuation<? super Unit> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$transform, continuation);
            aAnYcst.L$0 = jqavh;
            aAnYcst.L$1 = objArr;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function0 {
        public static final LNd998w njNibPNp = new LNd998w();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW {
        public final /* synthetic */ Function3 gmzPK;
        public final /* synthetic */ HicDZW njNibPNp;
        public final /* synthetic */ HicDZW vo5p9AUA;

        public MY3jR(HicDZW hicDZW, HicDZW hicDZW2, Function3 function3) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = hicDZW2;
            this.gmzPK = function3;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objEszJ2B0a = kotlinx.coroutines.flow.internal.VVpVRy.eszJ2B0a(jqavh, new HicDZW[]{this.njNibPNp, this.vo5p9AUA}, PGzD6265.ivfTYNl(), new AAnYcst(this.gmzPK, null), continuation);
            return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ HicDZW[] $flows;
        final /* synthetic */ Function4 $transform$inlined;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            final /* synthetic */ Function4 $transform$inlined;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Continuation continuation, Function4 function4) {
                super(3, continuation);
                this.$transform$inlined = function4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    JQAVH jqavh = (JQAVH) this.L$0;
                    Object[] objArr = (Object[]) this.L$1;
                    Function4 function4 = this.$transform$inlined;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    this.label = 1;
                    InlineMarker.mark(6);
                    Object objInvoke = function4.invoke(jqavh, obj2, obj3, this);
                    InlineMarker.mark(7);
                    if (objInvoke == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(JQAVH jqavh, Object[] objArr, Continuation<? super Unit> continuation) {
                MY3jR mY3jR = new MY3jR(continuation, this.$transform$inlined);
                mY3jR.L$0 = jqavh;
                mY3jR.L$1 = objArr;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(HicDZW[] hicDZWArr, Continuation continuation, Function4 function4) {
            super(2, continuation);
            this.$flows = hicDZWArr;
            this.$transform$inlined = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$flows, continuation, this.$transform$inlined);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavh = (JQAVH) this.L$0;
                HicDZW[] hicDZWArr = this.$flows;
                Function0 function0IvfTYNl = PGzD6265.ivfTYNl();
                MY3jR mY3jR = new MY3jR(null, this.$transform$inlined);
                this.label = 1;
                if (kotlinx.coroutines.flow.internal.VVpVRy.eszJ2B0a(jqavh, hicDZWArr, function0IvfTYNl, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final HicDZW aXYSYCVY(HicDZW hicDZW, HicDZW hicDZW2, Function3 function3) {
        return Lx1jI.ceTXybVl(hicDZW, hicDZW2, function3);
    }

    public static final HicDZW eLbhX59K(HicDZW hicDZW, HicDZW hicDZW2, Function3 function3) {
        return new MY3jR(hicDZW, hicDZW2, function3);
    }

    public static final Function0 ivfTYNl() {
        return LNd998w.njNibPNp;
    }

    public static final HicDZW zDWsfFRp(HicDZW hicDZW, HicDZW hicDZW2, Function4 function4) {
        return Lx1jI.egsKh(new RFQ3AA8(new HicDZW[]{hicDZW, hicDZW2}, null, function4));
    }
}
