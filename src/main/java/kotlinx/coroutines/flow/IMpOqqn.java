package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class IMpOqqn {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;
        public final /* synthetic */ Function2 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ JQAVH njNibPNp;
            public final /* synthetic */ Function2 vo5p9AUA;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.IMpOqqn$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1510MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1510MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(JQAVH jqavh, Function2 function2) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
            
                if (r6.emit(r2, r0) == r1) goto L22;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof kotlinx.coroutines.flow.IMpOqqn.AAnYcst.MY3jR.C1510MY3jR
                    if (r0 == 0) goto L13
                    r0 = r7
                    kotlinx.coroutines.flow.IMpOqqn$AAnYcst$MY3jR$MY3jR r0 = (kotlinx.coroutines.flow.IMpOqqn.AAnYcst.MY3jR.C1510MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    kotlinx.coroutines.flow.IMpOqqn$AAnYcst$MY3jR$MY3jR r0 = new kotlinx.coroutines.flow.IMpOqqn$AAnYcst$MY3jR$MY3jR
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L6a
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.L$1
                    kotlinx.coroutines.flow.JQAVH r6 = (kotlinx.coroutines.flow.JQAVH) r6
                    java.lang.Object r2 = r0.L$0
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L5c
                L3e:
                    kotlin.ResultKt.throwOnFailure(r7)
                    kotlinx.coroutines.flow.JQAVH r7 = r5.njNibPNp
                    kotlin.jvm.functions.Function2 r2 = r5.vo5p9AUA
                    r0.L$0 = r6
                    r0.L$1 = r7
                    r0.label = r4
                    r4 = 6
                    kotlin.jvm.internal.InlineMarker.mark(r4)
                    java.lang.Object r2 = r2.invoke(r6, r0)
                    r4 = 7
                    kotlin.jvm.internal.InlineMarker.mark(r4)
                    if (r2 != r1) goto L5a
                    goto L69
                L5a:
                    r2 = r6
                    r6 = r7
                L5c:
                    r7 = 0
                    r0.L$0 = r7
                    r0.L$1 = r7
                    r0.label = r3
                    java.lang.Object r6 = r6.emit(r2, r0)
                    if (r6 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.IMpOqqn.AAnYcst.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AAnYcst(HicDZW hicDZW, Function2 function2) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = function2;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ JQAVH njNibPNp;
        public final /* synthetic */ Ref.IntRef vo5p9AUA;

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
                return LNd998w.this.emit(null, this);
            }
        }

        public LNd998w(JQAVH jqavh, Ref.IntRef intRef) {
            this.njNibPNp = jqavh;
            this.vo5p9AUA = intRef;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.JQAVH
        public final Object emit(Object obj, Continuation continuation) {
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
            Object obj2 = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj2);
                JQAVH jqavh = this.njNibPNp;
                Ref.IntRef intRef = this.vo5p9AUA;
                int i12 = intRef.element;
                intRef.element = i12 + 1;
                if (i12 < 0) {
                    throw new ArithmeticException("Index overflow has happened");
                }
                IndexedValue indexedValue = new IndexedValue(i12, obj);
                mY3jR.label = 1;
                if (jqavh.emit(indexedValue, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.IMpOqqn$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class C1511MY3jR implements JQAVH {
            public final /* synthetic */ JQAVH njNibPNp;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.IMpOqqn$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1512MY3jR extends ContinuationImpl {
                int label;
                /* synthetic */ Object result;

                public C1512MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1511MY3jR.this.emit(null, this);
                }
            }

            public C1511MY3jR(JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1512MY3jR c1512MY3jR;
                if (continuation instanceof C1512MY3jR) {
                    c1512MY3jR = (C1512MY3jR) continuation;
                    int i10 = c1512MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1512MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1512MY3jR = new C1512MY3jR(continuation);
                    }
                } else {
                    c1512MY3jR = new C1512MY3jR(continuation);
                }
                Object obj2 = c1512MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1512MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    JQAVH jqavh = this.njNibPNp;
                    if (obj != null) {
                        c1512MY3jR.label = 1;
                        if (jqavh.emit(obj, c1512MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C1511MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;

        public RFQ3AA8(HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new LNd998w(jqavh, new Ref.IntRef()), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public static final HicDZW aXYSYCVY(HicDZW hicDZW, Function2 function2) {
        return new AAnYcst(hicDZW, function2);
    }

    public static final HicDZW eLbhX59K(HicDZW hicDZW) {
        return new RFQ3AA8(hicDZW);
    }

    public static final HicDZW eszJ2B0a(HicDZW hicDZW) {
        return new MY3jR(hicDZW);
    }
}
