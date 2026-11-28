package androidx.paging;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TPlO3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Q5YIo, Continuation<? super Unit>, Object> $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.paging.TPlO3$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0661MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.flow.JQAVH $$this$flow;
            final /* synthetic */ Function2<Q5YIo, Continuation<? super Unit>, Object> $block;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX INFO: renamed from: androidx.paging.TPlO3$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0662MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Function2<Q5YIo, Continuation<? super Unit>, Object> $block;
                final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $channel;
                int label;

                /* JADX INFO: renamed from: androidx.paging.TPlO3$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0663MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ Function2<Q5YIo, Continuation<? super Unit>, Object> $block;
                    final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $channel;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0663MY3jR(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, Function2<? super Q5YIo, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0663MY3jR> continuation) {
                        super(2, continuation);
                        this.$channel = w7Cnq5;
                        this.$block = function2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0663MY3jR c0663MY3jR = new C0663MY3jR(this.$channel, this.$block, continuation);
                        c0663MY3jR.L$0 = obj;
                        return c0663MY3jR;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            CuakH3s9 cuakH3s9 = new CuakH3s9((kotlinx.coroutines.QLaNltKD) this.L$0, this.$channel);
                            Function2<Q5YIo, Continuation<? super Unit>, Object> function2 = this.$block;
                            this.label = 1;
                            if (function2.invoke(cuakH3s9, this) == coroutine_suspended) {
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
                        return ((C0663MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0662MY3jR(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, Function2<? super Q5YIo, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0662MY3jR> continuation) {
                    super(2, continuation);
                    this.$channel = w7Cnq5;
                    this.$block = function2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0662MY3jR(this.$channel, this.$block, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    try {
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            C0663MY3jR c0663MY3jR = new C0663MY3jR(this.$channel, this.$block, null);
                            this.label = 1;
                            if (kotlinx.coroutines.YcaGN.dUI84(c0663MY3jR, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(this.$channel, null, 1, null);
                    } catch (Throwable th2) {
                        this.$channel.c1pvtY(th2);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0662MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0661MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Function2<? super Q5YIo, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0661MY3jR> continuation) {
                super(2, continuation);
                this.$$this$flow = jqavh;
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0661MY3jR c0661MY3jR = new C0661MY3jR(this.$$this$flow, this.$block, continuation);
                c0661MY3jR.L$0 = obj;
                return c0661MY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x005f  */
            /* JADX WARN: Code duplicated, block: B:18:0x006b  */
            /* JADX WARN: Code duplicated, block: B:21:0x007e  */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x007b, code lost:
            
                if (r6.emit(r13, r12) == r0) goto L20;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x007b -> B:7:0x001a). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    r12 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r12.label
                    r2 = 2
                    r3 = 1
                    r4 = 0
                    if (r1 == 0) goto L31
                    if (r1 == r3) goto L25
                    if (r1 != r2) goto L1d
                    java.lang.Object r1 = r12.L$1
                    kotlinx.coroutines.channels.HicDZW r1 = (kotlinx.coroutines.channels.HicDZW) r1
                    java.lang.Object r5 = r12.L$0
                    kotlinx.coroutines.IDClkQ0 r5 = (kotlinx.coroutines.IDClkQ0) r5
                    kotlin.ResultKt.throwOnFailure(r13)
                L1a:
                    r13 = r1
                    r1 = r5
                    goto L52
                L1d:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r0)
                    throw r13
                L25:
                    java.lang.Object r1 = r12.L$1
                    kotlinx.coroutines.channels.HicDZW r1 = (kotlinx.coroutines.channels.HicDZW) r1
                    java.lang.Object r5 = r12.L$0
                    kotlinx.coroutines.IDClkQ0 r5 = (kotlinx.coroutines.IDClkQ0) r5
                    kotlin.ResultKt.throwOnFailure(r13)
                    goto L63
                L31:
                    kotlin.ResultKt.throwOnFailure(r13)
                    java.lang.Object r13 = r12.L$0
                    r5 = r13
                    kotlinx.coroutines.QLaNltKD r5 = (kotlinx.coroutines.QLaNltKD) r5
                    r13 = 0
                    r1 = 6
                    kotlinx.coroutines.channels.W7Cnq5 r13 = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(r13, r4, r4, r1, r4)
                    androidx.paging.TPlO3$MY3jR$MY3jR$MY3jR r8 = new androidx.paging.TPlO3$MY3jR$MY3jR$MY3jR
                    kotlin.jvm.functions.Function2<androidx.paging.Q5YIo, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r12.$block
                    r8.<init>(r13, r1, r4)
                    r9 = 3
                    r10 = 0
                    r6 = 0
                    r7 = 0
                    kotlinx.coroutines.IDClkQ0 r1 = kotlinx.coroutines.HicDZW.zDWsfFRp(r5, r6, r7, r8, r9, r10)
                    kotlinx.coroutines.channels.HicDZW r13 = r13.iterator()
                L52:
                    r12.L$0 = r1
                    r12.L$1 = r13
                    r12.label = r3
                    java.lang.Object r5 = r13.eszJ2B0a(r12)
                    if (r5 != r0) goto L5f
                    goto L7d
                L5f:
                    r11 = r1
                    r1 = r13
                    r13 = r5
                    r5 = r11
                L63:
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r13 = r13.booleanValue()
                    if (r13 == 0) goto L7e
                    java.lang.Object r13 = r1.next()
                    kotlinx.coroutines.flow.JQAVH r6 = r12.$$this$flow
                    r12.L$0 = r5
                    r12.L$1 = r1
                    r12.label = r2
                    java.lang.Object r13 = r6.emit(r13, r12)
                    if (r13 != r0) goto L1a
                L7d:
                    return r0
                L7e:
                    kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(r5, r4, r3, r4)
                    kotlin.Unit r13 = kotlin.Unit.INSTANCE
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.TPlO3.MY3jR.C0661MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0661MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super Q5YIo, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$block, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                C0661MY3jR c0661MY3jR = new C0661MY3jR((kotlinx.coroutines.flow.JQAVH) this.L$0, this.$block, null);
                this.label = 1;
                if (kotlinx.coroutines.YcaGN.dUI84(c0661MY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final kotlinx.coroutines.flow.HicDZW eszJ2B0a(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return kotlinx.coroutines.flow.U080F.aXYSYCVY(kotlinx.coroutines.flow.Lx1jI.egsKh(new MY3jR(block, null)), -2, null, 2, null);
    }
}
