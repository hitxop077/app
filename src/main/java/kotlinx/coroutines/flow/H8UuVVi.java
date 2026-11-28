package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class H8UuVVi {
    public static final int eszJ2B0a = p257ib.Qq2TyU2J.aXYSYCVY("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, IntCompanionObject.MAX_VALUE);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;

        public AAnYcst(HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new RFQ3AA8(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function3 {
        final /* synthetic */ Function2<Object, Continuation<Object>, Object> $transform;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function2<Object, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super LNd998w> continuation) {
            super(3, continuation);
            this.$transform = function2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L39
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                java.lang.Object r6 = r5.L$1
                kotlin.jvm.functions.Function2<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r4 = r5.$transform
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r5.L$0 = r3
                r5.label = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.H8UuVVi.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(JQAVH jqavh, Object obj, Continuation<? super Unit> continuation) {
            LNd998w lNd998w = new LNd998w(this.$transform, continuation);
            lNd998w.L$0 = jqavh;
            lNd998w.L$1 = obj;
            return lNd998w.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;
        public final /* synthetic */ Function2 vo5p9AUA;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.H8UuVVi$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1508MY3jR implements JQAVH {
            public final /* synthetic */ JQAVH njNibPNp;
            public final /* synthetic */ Function2 vo5p9AUA;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.H8UuVVi$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1509MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1509MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1508MY3jR.this.emit(null, this);
                }
            }

            public C1508MY3jR(JQAVH jqavh, Function2 function2) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof kotlinx.coroutines.flow.H8UuVVi.MY3jR.C1508MY3jR.C1509MY3jR
                    if (r0 == 0) goto L13
                    r0 = r8
                    kotlinx.coroutines.flow.H8UuVVi$MY3jR$MY3jR$MY3jR r0 = (kotlinx.coroutines.flow.H8UuVVi.MY3jR.C1508MY3jR.C1509MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    kotlinx.coroutines.flow.H8UuVVi$MY3jR$MY3jR$MY3jR r0 = new kotlinx.coroutines.flow.H8UuVVi$MY3jR$MY3jR$MY3jR
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L5d
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.JQAVH r7 = (kotlinx.coroutines.flow.JQAVH) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L51
                L3c:
                    kotlin.ResultKt.throwOnFailure(r8)
                    kotlinx.coroutines.flow.JQAVH r8 = r6.njNibPNp
                    kotlin.jvm.functions.Function2 r2 = r6.vo5p9AUA
                    r0.L$0 = r8
                    r0.label = r4
                    java.lang.Object r7 = r2.invoke(r7, r0)
                    if (r7 != r1) goto L4e
                    goto L5c
                L4e:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L51:
                    r2 = 0
                    r0.L$0 = r2
                    r0.label = r3
                    java.lang.Object r7 = r7.emit(r8, r0)
                    if (r7 != r1) goto L5d
                L5c:
                    return r1
                L5d:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.H8UuVVi.MY3jR.C1508MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public MY3jR(HicDZW hicDZW, Function2 function2) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = function2;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C1508MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ JQAVH njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ContinuationImpl {
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return RFQ3AA8.this.emit(null, this);
            }
        }

        public RFQ3AA8(JQAVH jqavh) {
            this.njNibPNp = jqavh;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(HicDZW hicDZW, Continuation continuation) {
            MY3jR mY3jR;
            if (continuation instanceof MY3jR) {
                mY3jR = (MY3jR) continuation;
                int i10 = mY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    mY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    mY3jR = new MY3jR(continuation);
                }
            } else {
                mY3jR = new MY3jR(continuation);
            }
            Object obj = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavh = this.njNibPNp;
                mY3jR.label = 1;
                if (Lx1jI.bsO5Vo(jqavh, hicDZW, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ HicDZW aXYSYCVY(HicDZW hicDZW, int i10, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = eszJ2B0a;
        }
        return Lx1jI.jdF33N(hicDZW, i10, function2);
    }

    public static final HicDZW dUI84(HicDZW... hicDZWArr) {
        return Lx1jI.fIz14cTt(ArraysKt.asIterable(hicDZWArr));
    }

    public static final HicDZW eLbhX59K(HicDZW hicDZW) {
        return new AAnYcst(hicDZW);
    }

    public static final HicDZW eszJ2B0a(HicDZW hicDZW, int i10, Function2 function2) {
        return Lx1jI.z3luKc(new MY3jR(hicDZW, function2), i10);
    }

    public static final HicDZW ivfTYNl(HicDZW hicDZW, Function2 function2) {
        return Lx1jI.dhljW(hicDZW, new LNd998w(function2, null));
    }

    public static final HicDZW oZ7qYn(HicDZW hicDZW, Function3 function3) {
        return new kotlinx.coroutines.flow.internal.JQAVH(function3, hicDZW, null, 0, null, 28, null);
    }

    public static final HicDZW osx7Pl0E(Iterable iterable) {
        return new kotlinx.coroutines.flow.internal.Lx1jI(iterable, null, 0, null, 14, null);
    }

    public static final HicDZW zDWsfFRp(HicDZW hicDZW, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Expected positive concurrency level, but had " + i10).toString());
        }
        if (i10 == 1) {
            return Lx1jI.fk0tr(hicDZW);
        }
        return new kotlinx.coroutines.flow.internal.W7Cnq5(hicDZW, i10, null, 0, null, 28, null);
    }
}
