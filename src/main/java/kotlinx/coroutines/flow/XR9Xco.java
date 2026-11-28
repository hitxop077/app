package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.FtzTzIH2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class XR9Xco {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ kotlinx.coroutines.flow.JQAVH gmzPK;
        public final /* synthetic */ Ref.IntRef njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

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
                return AAnYcst.this.emit(null, this);
            }
        }

        public AAnYcst(Ref.IntRef intRef, int i10, kotlinx.coroutines.flow.JQAVH jqavh) {
            this.njNibPNp = intRef;
            this.vo5p9AUA = i10;
            this.gmzPK = jqavh;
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
                Ref.IntRef intRef = this.njNibPNp;
                int i12 = intRef.element;
                if (i12 < this.vo5p9AUA) {
                    intRef.element = i12 + 1;
                    return Unit.INSTANCE;
                }
                kotlinx.coroutines.flow.JQAVH jqavh = this.gmzPK;
                mY3jR.label = 1;
                if (jqavh.emit(obj, mY3jR) == coroutine_suspended) {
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
    public static final class GU39Hcg implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ Function2 vo5p9AUA;

        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return GU39Hcg.this.collect(null, this);
            }
        }

        public GU39Hcg(kotlinx.coroutines.flow.HicDZW hicDZW, Function2 function2) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            MY3jR mY3jR;
            HicDZW hicDZW;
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
                kotlinx.coroutines.flow.HicDZW hicDZW2 = this.njNibPNp;
                HicDZW hicDZW3 = new HicDZW(this.vo5p9AUA, jqavh);
                try {
                    mY3jR.L$0 = hicDZW3;
                    mY3jR.label = 1;
                    if (hicDZW2.collect(hicDZW3, mY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (kotlinx.coroutines.flow.internal.MY3jR e10) {
                    e = e10;
                    hicDZW = hicDZW3;
                    kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e, hicDZW);
                    FtzTzIH2.uTIfLNK0(mY3jR.get$context());
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hicDZW = (HicDZW) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (kotlinx.coroutines.flow.internal.MY3jR e11) {
                    e = e11;
                    kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e, hicDZW);
                    FtzTzIH2.uTIfLNK0(mY3jR.get$context());
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ Function2 njNibPNp;
        public final /* synthetic */ kotlinx.coroutines.flow.JQAVH vo5p9AUA;

        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return HicDZW.this.emit(null, this);
            }
        }

        public HicDZW(Function2 function2, kotlinx.coroutines.flow.JQAVH jqavh) {
            this.njNibPNp = function2;
            this.vo5p9AUA = jqavh;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.emit(r9, r0) == r1) goto L24;
         */
        @Override // kotlinx.coroutines.flow.JQAVH
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof kotlinx.coroutines.flow.XR9Xco.HicDZW.MY3jR
                if (r0 == 0) goto L13
                r0 = r9
                kotlinx.coroutines.flow.XR9Xco$HicDZW$MY3jR r0 = (kotlinx.coroutines.flow.XR9Xco.HicDZW.MY3jR) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.XR9Xco$HicDZW$MY3jR r0 = new kotlinx.coroutines.flow.XR9Xco$HicDZW$MY3jR
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.L$0
                kotlinx.coroutines.flow.XR9Xco$HicDZW r8 = (kotlinx.coroutines.flow.XR9Xco.HicDZW) r8
                kotlin.ResultKt.throwOnFailure(r9)
                goto L7c
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.L$1
                java.lang.Object r2 = r0.L$0
                kotlinx.coroutines.flow.XR9Xco$HicDZW r2 = (kotlinx.coroutines.flow.XR9Xco.HicDZW) r2
                kotlin.ResultKt.throwOnFailure(r9)
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                goto L63
            L46:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlin.jvm.functions.Function2 r9 = r7.njNibPNp
                r0.L$0 = r7
                r0.L$1 = r8
                r0.label = r4
                r2 = 6
                kotlin.jvm.internal.InlineMarker.mark(r2)
                java.lang.Object r9 = r9.invoke(r8, r0)
                r2 = 7
                kotlin.jvm.internal.InlineMarker.mark(r2)
                if (r9 != r1) goto L60
                goto L7a
            L60:
                r2 = r9
                r9 = r8
                r8 = r7
            L63:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L7b
                kotlinx.coroutines.flow.JQAVH r2 = r8.vo5p9AUA
                r0.L$0 = r8
                r5 = 0
                r0.L$1 = r5
                r0.label = r3
                java.lang.Object r9 = r2.emit(r9, r0)
                if (r9 != r1) goto L7c
            L7a:
                return r1
            L7b:
                r4 = 0
            L7c:
                if (r4 == 0) goto L81
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L81:
                kotlinx.coroutines.flow.internal.MY3jR r9 = new kotlinx.coroutines.flow.internal.MY3jR
                r9.<init>(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.XR9Xco.HicDZW.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_transformWhile;
        final /* synthetic */ Function3<kotlinx.coroutines.flow.JQAVH, Object, Continuation<? super Boolean>, Object> $transform;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Function3 njNibPNp;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH vo5p9AUA;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.XR9Xco$JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1521MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1521MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(Function3 function3, kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = function3;
                this.vo5p9AUA = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public Object emit(Object obj, Continuation continuation) {
                C1521MY3jR c1521MY3jR;
                MY3jR mY3jR;
                if (continuation instanceof C1521MY3jR) {
                    c1521MY3jR = (C1521MY3jR) continuation;
                    int i10 = c1521MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1521MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1521MY3jR = new C1521MY3jR(continuation);
                    }
                } else {
                    c1521MY3jR = new C1521MY3jR(continuation);
                }
                Object objInvoke = c1521MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1521MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(objInvoke);
                    Function3 function3 = this.njNibPNp;
                    kotlinx.coroutines.flow.JQAVH jqavh = this.vo5p9AUA;
                    c1521MY3jR.L$0 = this;
                    c1521MY3jR.label = 1;
                    InlineMarker.mark(6);
                    objInvoke = function3.invoke(jqavh, obj, c1521MY3jR);
                    InlineMarker.mark(7);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mY3jR = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mY3jR = (MY3jR) c1521MY3jR.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                }
                if (((Boolean) objInvoke).booleanValue()) {
                    return Unit.INSTANCE;
                }
                throw new kotlinx.coroutines.flow.internal.MY3jR(mY3jR);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JQAVH(kotlinx.coroutines.flow.HicDZW hicDZW, Function3<? super kotlinx.coroutines.flow.JQAVH, Object, ? super Continuation<? super Boolean>, ? extends Object> function3, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$this_transformWhile = hicDZW;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = new JQAVH(this.$this_transformWhile, this.$transform, continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MY3jR mY3jR;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZW = this.$this_transformWhile;
                MY3jR mY3jR2 = new MY3jR(this.$transform, jqavh);
                try {
                    this.L$0 = mY3jR2;
                    this.label = 1;
                    if (hicDZW.collect(mY3jR2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (kotlinx.coroutines.flow.internal.MY3jR e10) {
                    e = e10;
                    mY3jR = mY3jR2;
                    kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e, mY3jR);
                    FtzTzIH2.uTIfLNK0(get$context());
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR = (MY3jR) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (kotlinx.coroutines.flow.internal.MY3jR e11) {
                    e = e11;
                    kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e, mY3jR);
                    FtzTzIH2.uTIfLNK0(get$context());
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ Function2 gmzPK;
        public final /* synthetic */ Ref.BooleanRef njNibPNp;
        public final /* synthetic */ kotlinx.coroutines.flow.JQAVH vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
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

        public LNd998w(Ref.BooleanRef booleanRef, kotlinx.coroutines.flow.JQAVH jqavh, Function2 function2) {
            this.njNibPNp = booleanRef;
            this.vo5p9AUA = jqavh;
            this.gmzPK = function2;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        @Override // kotlinx.coroutines.flow.JQAVH
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof kotlinx.coroutines.flow.XR9Xco.LNd998w.MY3jR
                if (r0 == 0) goto L13
                r0 = r8
                kotlinx.coroutines.flow.XR9Xco$LNd998w$MY3jR r0 = (kotlinx.coroutines.flow.XR9Xco.LNd998w.MY3jR) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.XR9Xco$LNd998w$MY3jR r0 = new kotlinx.coroutines.flow.XR9Xco$LNd998w$MY3jR
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                kotlin.ResultKt.throwOnFailure(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.L$1
                java.lang.Object r2 = r0.L$0
                kotlinx.coroutines.flow.XR9Xco$LNd998w r2 = (kotlinx.coroutines.flow.XR9Xco.LNd998w) r2
                kotlin.ResultKt.throwOnFailure(r8)
                goto L6c
            L41:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L59
            L45:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlin.jvm.internal.Ref$BooleanRef r8 = r6.njNibPNp
                boolean r8 = r8.element
                if (r8 == 0) goto L5c
                kotlinx.coroutines.flow.JQAVH r8 = r6.vo5p9AUA
                r0.label = r5
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L5c:
                kotlin.jvm.functions.Function2 r8 = r6.gmzPK
                r0.L$0 = r6
                r0.L$1 = r7
                r0.label = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                kotlin.jvm.internal.Ref$BooleanRef r8 = r2.njNibPNp
                r8.element = r5
                kotlinx.coroutines.flow.JQAVH r8 = r2.vo5p9AUA
                r2 = 0
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r3
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L8b:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.XR9Xco.LNd998w.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, int i10) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = i10;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new AAnYcst(new Ref.IntRef(), this.vo5p9AUA, jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XR9Xco.zDWsfFRp(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ Function2 vo5p9AUA;

        public RFQ3AA8(kotlinx.coroutines.flow.HicDZW hicDZW, Function2 function2) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = function2;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new LNd998w(new Ref.BooleanRef(), jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ kotlinx.coroutines.flow.JQAVH gmzPK;
        public final /* synthetic */ Ref.IntRef njNibPNp;
        public final /* synthetic */ int vo5p9AUA;
        public final /* synthetic */ Object zYD7SXW6;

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
                return W7Cnq5.this.emit(null, this);
            }
        }

        public W7Cnq5(Ref.IntRef intRef, int i10, kotlinx.coroutines.flow.JQAVH jqavh, Object obj) {
            this.njNibPNp = intRef;
            this.vo5p9AUA = i10;
            this.gmzPK = jqavh;
            this.zYD7SXW6 = obj;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            if (r7.emit(r6, r0) == r1) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        
            if (kotlinx.coroutines.flow.XR9Xco.zDWsfFRp(r7, r6, r2, r0) == r1) goto L25;
         */
        @Override // kotlinx.coroutines.flow.JQAVH
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof kotlinx.coroutines.flow.XR9Xco.W7Cnq5.MY3jR
                if (r0 == 0) goto L13
                r0 = r7
                kotlinx.coroutines.flow.XR9Xco$W7Cnq5$MY3jR r0 = (kotlinx.coroutines.flow.XR9Xco.W7Cnq5.MY3jR) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.XR9Xco$W7Cnq5$MY3jR r0 = new kotlinx.coroutines.flow.XR9Xco$W7Cnq5$MY3jR
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.throwOnFailure(r7)
                goto L61
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L51
            L38:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.internal.Ref$IntRef r7 = r5.njNibPNp
                int r2 = r7.element
                int r2 = r2 + r4
                r7.element = r2
                int r7 = r5.vo5p9AUA
                if (r2 >= r7) goto L54
                kotlinx.coroutines.flow.JQAVH r7 = r5.gmzPK
                r0.label = r4
                java.lang.Object r6 = r7.emit(r6, r0)
                if (r6 != r1) goto L51
                goto L60
            L51:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L54:
                kotlinx.coroutines.flow.JQAVH r7 = r5.gmzPK
                java.lang.Object r2 = r5.zYD7SXW6
                r0.label = r3
                java.lang.Object r6 = kotlinx.coroutines.flow.XR9Xco.eszJ2B0a(r7, r6, r2, r0)
                if (r6 != r1) goto L61
            L60:
                return r1
            L61:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.XR9Xco.W7Cnq5.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return XbU7b.this.collect(null, this);
            }
        }

        public XbU7b(kotlinx.coroutines.flow.HicDZW hicDZW, int i10) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = i10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            MY3jR mY3jR;
            kotlinx.coroutines.flow.internal.MY3jR e10;
            Object obj;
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
                Object obj3 = new Object();
                Ref.IntRef intRef = new Ref.IntRef();
                try {
                    kotlinx.coroutines.flow.HicDZW hicDZW = this.njNibPNp;
                    W7Cnq5 w7Cnq5 = new W7Cnq5(intRef, this.vo5p9AUA, jqavh, obj3);
                    mY3jR.L$0 = obj3;
                    mY3jR.label = 1;
                    if (hicDZW.collect(w7Cnq5, mY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (kotlinx.coroutines.flow.internal.MY3jR e11) {
                    e10 = e11;
                    obj = obj3;
                    kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, obj);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                } catch (kotlinx.coroutines.flow.internal.MY3jR e12) {
                    e10 = e12;
                    kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, obj);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final kotlinx.coroutines.flow.HicDZW aXYSYCVY(kotlinx.coroutines.flow.HicDZW hicDZW, int i10) {
        if (i10 >= 0) {
            return new MY3jR(hicDZW, i10);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i10).toString());
    }

    public static final kotlinx.coroutines.flow.HicDZW dUI84(kotlinx.coroutines.flow.HicDZW hicDZW, Function3 function3) {
        return Lx1jI.egsKh(new JQAVH(hicDZW, function3, null));
    }

    public static final kotlinx.coroutines.flow.HicDZW eLbhX59K(kotlinx.coroutines.flow.HicDZW hicDZW, Function2 function2) {
        return new RFQ3AA8(hicDZW, function2);
    }

    public static final kotlinx.coroutines.flow.HicDZW ivfTYNl(kotlinx.coroutines.flow.HicDZW hicDZW, int i10) {
        if (i10 > 0) {
            return new XbU7b(hicDZW, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " should be positive").toString());
    }

    public static final kotlinx.coroutines.flow.HicDZW osx7Pl0E(kotlinx.coroutines.flow.HicDZW hicDZW, Function2 function2) {
        return new GU39Hcg(hicDZW, function2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object zDWsfFRp(kotlinx.coroutines.flow.JQAVH jqavh, Object obj, Object obj2, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object obj3 = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj3);
            n1vNRFSd.L$0 = obj2;
            n1vNRFSd.label = 1;
            if (jqavh.emit(obj, n1vNRFSd) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = n1vNRFSd.L$0;
            ResultKt.throwOnFailure(obj3);
        }
        throw new kotlinx.coroutines.flow.internal.MY3jR(obj2);
    }
}
