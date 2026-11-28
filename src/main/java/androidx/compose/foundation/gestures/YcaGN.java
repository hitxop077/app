package androidx.compose.foundation.gestures;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class YcaGN {
    public static final Function3 eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YcaGN.zDWsfFRp(null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YcaGN.dUI84(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m82invoked4ec7I((ItX6BnZf) obj, ((fu36n3.W7Cnq5) obj2).bsO5Vo(), (Continuation) obj3);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m82invoked4ec7I(ItX6BnZf itX6BnZf, long j10, Continuation<? super Unit> continuation) {
            return new MY3jR(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> $onPress;
        final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onTap;
        final /* synthetic */ GMtmhHQ $pressScope;
        final /* synthetic */ androidx.compose.ui.input.pointer.RNKsLmd $this_detectTapAndPress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$coroutineScope;
            final /* synthetic */ Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> $onPress;
            final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onTap;
            final /* synthetic */ GMtmhHQ $pressScope;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.compose.ui.input.pointer.IMpOqqn $down;
                final /* synthetic */ Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> $onPress;
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AAnYcst(Function3<? super ItX6BnZf, ? super fu36n3.W7Cnq5, ? super Continuation<? super Unit>, ? extends Object> function3, GMtmhHQ gMtmhHQ, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.$onPress = function3;
                    this.$pressScope = gMtmhHQ;
                    this.$down = iMpOqqn;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.$onPress, this.$pressScope, this.$down, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> function3 = this.$onPress;
                        GMtmhHQ gMtmhHQ = this.$pressScope;
                        fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = fu36n3.W7Cnq5.zDWsfFRp(this.$down.oZ7qYn());
                        this.label = 1;
                        if (function3.invoke(gMtmhHQ, w7Cnq5ZDWsfFRp, this) == coroutine_suspended) {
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

            /* JADX INFO: compiled from: Obfuscated */
            public static final class LNd998w extends SuspendLambda implements Function2 {
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public LNd998w(GMtmhHQ gMtmhHQ, Continuation<? super LNd998w> continuation) {
                    super(2, continuation);
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new LNd998w(this.$pressScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$pressScope.yxejkub();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.YcaGN$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0343MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0343MY3jR(GMtmhHQ gMtmhHQ, Continuation<? super C0343MY3jR> continuation) {
                    super(2, continuation);
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0343MY3jR(this.$pressScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        GMtmhHQ gMtmhHQ = this.$pressScope;
                        this.label = 1;
                        if (gMtmhHQ.jAM6dcNA(this) == coroutine_suspended) {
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
                    return ((C0343MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RFQ3AA8(GMtmhHQ gMtmhHQ, Continuation<? super RFQ3AA8> continuation) {
                    super(2, continuation);
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new RFQ3AA8(this.$pressScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$pressScope.osx7Pl0E();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(kotlinx.coroutines.QLaNltKD qLaNltKD, Function3<? super ItX6BnZf, ? super fu36n3.W7Cnq5, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super fu36n3.W7Cnq5, Unit> function1, GMtmhHQ gMtmhHQ, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$$this$coroutineScope = qLaNltKD;
                this.$onPress = function3;
                this.$onTap = function1;
                this.$pressScope = gMtmhHQ;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$$this$coroutineScope, this.$onPress, this.$onTap, this.$pressScope, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
            
                if (r0 == r6) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r17) {
                /*
                    r16 = this;
                    r3 = r16
                    java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r3.label
                    r7 = 2
                    r8 = 1
                    r9 = 0
                    if (r0 == 0) goto L29
                    if (r0 == r8) goto L1f
                    if (r0 != r7) goto L17
                    kotlin.ResultKt.throwOnFailure(r17)
                    r0 = r17
                    goto L79
                L17:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L1f:
                    java.lang.Object r0 = r3.L$0
                    androidx.compose.ui.input.pointer.AAnYcst r0 = (androidx.compose.ui.input.pointer.AAnYcst) r0
                    kotlin.ResultKt.throwOnFailure(r17)
                    r1 = r17
                    goto L4f
                L29:
                    kotlin.ResultKt.throwOnFailure(r17)
                    java.lang.Object r0 = r3.L$0
                    androidx.compose.ui.input.pointer.AAnYcst r0 = (androidx.compose.ui.input.pointer.AAnYcst) r0
                    kotlinx.coroutines.QLaNltKD r10 = r3.$$this$coroutineScope
                    androidx.compose.foundation.gestures.YcaGN$N1vNRFSd$MY3jR$MY3jR r13 = new androidx.compose.foundation.gestures.YcaGN$N1vNRFSd$MY3jR$MY3jR
                    androidx.compose.foundation.gestures.GMtmhHQ r1 = r3.$pressScope
                    r13.<init>(r1, r9)
                    r14 = 3
                    r15 = 0
                    r11 = 0
                    r12 = 0
                    kotlinx.coroutines.HicDZW.zDWsfFRp(r10, r11, r12, r13, r14, r15)
                    r3.L$0 = r0
                    r3.label = r8
                    r1 = 0
                    r2 = 0
                    r4 = 3
                    r5 = 0
                    java.lang.Object r1 = androidx.compose.foundation.gestures.YcaGN.ivfTYNl(r0, r1, r2, r3, r4, r5)
                    if (r1 != r6) goto L4f
                    goto L78
                L4f:
                    androidx.compose.ui.input.pointer.IMpOqqn r1 = (androidx.compose.ui.input.pointer.IMpOqqn) r1
                    r1.eszJ2B0a()
                    kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.ItX6BnZf, fu36n3.W7Cnq5, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r3.$onPress
                    kotlin.jvm.functions.Function3 r4 = androidx.compose.foundation.gestures.YcaGN.eLbhX59K()
                    if (r2 == r4) goto L6e
                    kotlinx.coroutines.QLaNltKD r10 = r3.$$this$coroutineScope
                    androidx.compose.foundation.gestures.YcaGN$N1vNRFSd$MY3jR$AAnYcst r13 = new androidx.compose.foundation.gestures.YcaGN$N1vNRFSd$MY3jR$AAnYcst
                    kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.ItX6BnZf, fu36n3.W7Cnq5, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r3.$onPress
                    androidx.compose.foundation.gestures.GMtmhHQ r4 = r3.$pressScope
                    r13.<init>(r2, r4, r1, r9)
                    r14 = 3
                    r15 = 0
                    r11 = 0
                    r12 = 0
                    kotlinx.coroutines.HicDZW.zDWsfFRp(r10, r11, r12, r13, r14, r15)
                L6e:
                    r3.L$0 = r9
                    r3.label = r7
                    java.lang.Object r0 = androidx.compose.foundation.gestures.YcaGN.q1ORKN(r0, r9, r3, r8, r9)
                    if (r0 != r6) goto L79
                L78:
                    return r6
                L79:
                    androidx.compose.ui.input.pointer.IMpOqqn r0 = (androidx.compose.ui.input.pointer.IMpOqqn) r0
                    if (r0 != 0) goto L8e
                    kotlinx.coroutines.QLaNltKD r10 = r3.$$this$coroutineScope
                    androidx.compose.foundation.gestures.YcaGN$N1vNRFSd$MY3jR$RFQ3AA8 r13 = new androidx.compose.foundation.gestures.YcaGN$N1vNRFSd$MY3jR$RFQ3AA8
                    androidx.compose.foundation.gestures.GMtmhHQ r0 = r3.$pressScope
                    r13.<init>(r0, r9)
                    r14 = 3
                    r15 = 0
                    r11 = 0
                    r12 = 0
                    kotlinx.coroutines.HicDZW.zDWsfFRp(r10, r11, r12, r13, r14, r15)
                    goto Lb0
                L8e:
                    r0.eszJ2B0a()
                    kotlinx.coroutines.QLaNltKD r4 = r3.$$this$coroutineScope
                    androidx.compose.foundation.gestures.YcaGN$N1vNRFSd$MY3jR$LNd998w r7 = new androidx.compose.foundation.gestures.YcaGN$N1vNRFSd$MY3jR$LNd998w
                    androidx.compose.foundation.gestures.GMtmhHQ r1 = r3.$pressScope
                    r7.<init>(r1, r9)
                    r8 = 3
                    r9 = 0
                    r5 = 0
                    r6 = 0
                    kotlinx.coroutines.HicDZW.zDWsfFRp(r4, r5, r6, r7, r8, r9)
                    kotlin.jvm.functions.Function1<fu36n3.W7Cnq5, kotlin.Unit> r1 = r3.$onTap
                    if (r1 == 0) goto Lb0
                    long r4 = r0.oZ7qYn()
                    fu36n3.W7Cnq5 r0 = fu36n3.W7Cnq5.zDWsfFRp(r4)
                    r1.invoke(r0)
                Lb0:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.YcaGN.N1vNRFSd.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Function3<? super ItX6BnZf, ? super fu36n3.W7Cnq5, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super fu36n3.W7Cnq5, Unit> function1, GMtmhHQ gMtmhHQ, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$this_detectTapAndPress = rNKsLmd;
            this.$onPress = function3;
            this.$onTap = function1;
            this.$pressScope = gMtmhHQ;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$this_detectTapAndPress, this.$onPress, this.$onTap, this.$pressScope, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = this.$this_detectTapAndPress;
                MY3jR mY3jR = new MY3jR(qLaNltKD, this.$onPress, this.$onTap, this.$pressScope, null);
                this.label = 1;
                if (LksRT6.zDWsfFRp(rNKsLmd, mY3jR, this) == coroutine_suspended) {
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
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.input.pointer.IMpOqqn $firstUp;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$firstUp = iMpOqqn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$firstUp, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super androidx.compose.ui.input.pointer.IMpOqqn> continuation) {
            return ((RFQ3AA8) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0046 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0051 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0044 -> B:12:0x0047). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 1
                if (r1 == 0) goto L1e
                if (r1 != r2) goto L16
                long r3 = r11.J$0
                java.lang.Object r1 = r11.L$0
                androidx.compose.ui.input.pointer.AAnYcst r1 = (androidx.compose.ui.input.pointer.AAnYcst) r1
                kotlin.ResultKt.throwOnFailure(r12)
                r5 = r1
                goto L47
            L16:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1e:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                androidx.compose.ui.input.pointer.AAnYcst r12 = (androidx.compose.ui.input.pointer.AAnYcst) r12
                androidx.compose.ui.input.pointer.IMpOqqn r1 = r11.$firstUp
                long r3 = r1.yxejkub()
                androidx.compose.ui.platform.TEyEX r1 = r12.getViewConfiguration()
                long r5 = r1.eszJ2B0a()
                long r3 = r3 + r5
                r5 = r12
            L35:
                r11.L$0 = r5
                r11.J$0 = r3
                r11.label = r2
                r6 = 0
                r7 = 0
                r9 = 3
                r10 = 0
                r8 = r11
                java.lang.Object r12 = androidx.compose.foundation.gestures.YcaGN.ivfTYNl(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L47
                return r0
            L47:
                androidx.compose.ui.input.pointer.IMpOqqn r12 = (androidx.compose.ui.input.pointer.IMpOqqn) r12
                long r6 = r12.yxejkub()
                int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r1 < 0) goto L35
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.YcaGN.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YcaGN.qLLw0g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onDoubleTap;
        final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onLongPress;
        final /* synthetic */ Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> $onPress;
        final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onTap;
        final /* synthetic */ androidx.compose.ui.input.pointer.RNKsLmd $this_detectTapGestures;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$coroutineScope;
            final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onDoubleTap;
            final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onLongPress;
            final /* synthetic */ Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> $onPress;
            final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onTap;
            final /* synthetic */ GMtmhHQ $pressScope;
            long J$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(GMtmhHQ gMtmhHQ, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.$pressScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        GMtmhHQ gMtmhHQ = this.$pressScope;
                        this.label = 1;
                        if (gMtmhHQ.jAM6dcNA(this) == coroutine_suspended) {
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

            /* JADX INFO: compiled from: Obfuscated */
            public static final class GU39Hcg extends SuspendLambda implements Function2 {
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public GU39Hcg(GMtmhHQ gMtmhHQ, Continuation<? super GU39Hcg> continuation) {
                    super(2, continuation);
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new GU39Hcg(this.$pressScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        GMtmhHQ gMtmhHQ = this.$pressScope;
                        this.label = 1;
                        if (gMtmhHQ.jAM6dcNA(this) == coroutine_suspended) {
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
                    return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class HicDZW extends SuspendLambda implements Function2 {
                final /* synthetic */ Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> $onPress;
                final /* synthetic */ GMtmhHQ $pressScope;
                final /* synthetic */ androidx.compose.ui.input.pointer.IMpOqqn $secondDown;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public HicDZW(Function3<? super ItX6BnZf, ? super fu36n3.W7Cnq5, ? super Continuation<? super Unit>, ? extends Object> function3, GMtmhHQ gMtmhHQ, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, Continuation<? super HicDZW> continuation) {
                    super(2, continuation);
                    this.$onPress = function3;
                    this.$pressScope = gMtmhHQ;
                    this.$secondDown = iMpOqqn;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new HicDZW(this.$onPress, this.$pressScope, this.$secondDown, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> function3 = this.$onPress;
                        GMtmhHQ gMtmhHQ = this.$pressScope;
                        fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = fu36n3.W7Cnq5.zDWsfFRp(this.$secondDown.oZ7qYn());
                        this.label = 1;
                        if (function3.invoke(gMtmhHQ, w7Cnq5ZDWsfFRp, this) == coroutine_suspended) {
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
                    return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class JQAVH extends RestrictedSuspendLambda implements Function2 {
                final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$coroutineScope;
                final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onDoubleTap;
                final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onTap;
                final /* synthetic */ GMtmhHQ $pressScope;
                final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.input.pointer.IMpOqqn> $upOrCancel;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: compiled from: Obfuscated */
                public static final class AAnYcst extends SuspendLambda implements Function2 {
                    final /* synthetic */ GMtmhHQ $pressScope;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AAnYcst(GMtmhHQ gMtmhHQ, Continuation<? super AAnYcst> continuation) {
                        super(2, continuation);
                        this.$pressScope = gMtmhHQ;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AAnYcst(this.$pressScope, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.$pressScope.osx7Pl0E();
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.gestures.YcaGN$XbU7b$MY3jR$JQAVH$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0344MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ GMtmhHQ $pressScope;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0344MY3jR(GMtmhHQ gMtmhHQ, Continuation<? super C0344MY3jR> continuation) {
                        super(2, continuation);
                        this.$pressScope = gMtmhHQ;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0344MY3jR(this.$pressScope, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.$pressScope.yxejkub();
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((C0344MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public JQAVH(kotlinx.coroutines.QLaNltKD qLaNltKD, Function1<? super fu36n3.W7Cnq5, Unit> function1, Function1<? super fu36n3.W7Cnq5, Unit> function2, Ref.ObjectRef<androidx.compose.ui.input.pointer.IMpOqqn> objectRef, GMtmhHQ gMtmhHQ, Continuation<? super JQAVH> continuation) {
                    super(2, continuation);
                    this.$$this$coroutineScope = qLaNltKD;
                    this.$onDoubleTap = function1;
                    this.$onTap = function2;
                    this.$upOrCancel = objectRef;
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    JQAVH jqavh = new JQAVH(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, this.$upOrCancel, this.$pressScope, continuation);
                    jqavh.L$0 = obj;
                    return jqavh;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                    return ((JQAVH) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.ui.input.pointer.AAnYcst aAnYcst = (androidx.compose.ui.input.pointer.AAnYcst) this.L$0;
                        this.label = 1;
                        obj = YcaGN.q1ORKN(aAnYcst, null, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn = (androidx.compose.ui.input.pointer.IMpOqqn) obj;
                    if (iMpOqqn != null) {
                        iMpOqqn.eszJ2B0a();
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$$this$coroutineScope, null, null, new C0344MY3jR(this.$pressScope, null), 3, null);
                        this.$onDoubleTap.invoke(fu36n3.W7Cnq5.zDWsfFRp(iMpOqqn.oZ7qYn()));
                        return Unit.INSTANCE;
                    }
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$$this$coroutineScope, null, null, new AAnYcst(this.$pressScope, null), 3, null);
                    Function1<fu36n3.W7Cnq5, Unit> function1 = this.$onTap;
                    if (function1 == null) {
                        return null;
                    }
                    function1.invoke(fu36n3.W7Cnq5.zDWsfFRp(this.$upOrCancel.element.oZ7qYn()));
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class LNd998w extends RestrictedSuspendLambda implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

                public LNd998w(Continuation<? super LNd998w> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    LNd998w lNd998w = new LNd998w(continuation);
                    lNd998w.L$0 = obj;
                    return lNd998w;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super androidx.compose.ui.input.pointer.IMpOqqn> continuation) {
                    return ((LNd998w) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.ui.input.pointer.AAnYcst aAnYcst = (androidx.compose.ui.input.pointer.AAnYcst) this.L$0;
                    this.label = 1;
                    Object objQ1ORKN = YcaGN.q1ORKN(aAnYcst, null, this, 1, null);
                    return objQ1ORKN == coroutine_suspended ? coroutine_suspended : objQ1ORKN;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.YcaGN$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0345MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0345MY3jR(GMtmhHQ gMtmhHQ, Continuation<? super C0345MY3jR> continuation) {
                    super(2, continuation);
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0345MY3jR(this.$pressScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$pressScope.yxejkub();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0345MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class N1vNRFSd extends SuspendLambda implements Function2 {
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public N1vNRFSd(GMtmhHQ gMtmhHQ, Continuation<? super N1vNRFSd> continuation) {
                    super(2, continuation);
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new N1vNRFSd(this.$pressScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$pressScope.osx7Pl0E();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.compose.ui.input.pointer.IMpOqqn $down;
                final /* synthetic */ Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> $onPress;
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public RFQ3AA8(Function3<? super ItX6BnZf, ? super fu36n3.W7Cnq5, ? super Continuation<? super Unit>, ? extends Object> function3, GMtmhHQ gMtmhHQ, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, Continuation<? super RFQ3AA8> continuation) {
                    super(2, continuation);
                    this.$onPress = function3;
                    this.$pressScope = gMtmhHQ;
                    this.$down = iMpOqqn;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new RFQ3AA8(this.$onPress, this.$pressScope, this.$down, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<ItX6BnZf, fu36n3.W7Cnq5, Continuation<? super Unit>, Object> function3 = this.$onPress;
                        GMtmhHQ gMtmhHQ = this.$pressScope;
                        fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = fu36n3.W7Cnq5.zDWsfFRp(this.$down.oZ7qYn());
                        this.label = 1;
                        if (function3.invoke(gMtmhHQ, w7Cnq5ZDWsfFRp, this) == coroutine_suspended) {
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
                    return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class W7Cnq5 extends SuspendLambda implements Function2 {
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public W7Cnq5(GMtmhHQ gMtmhHQ, Continuation<? super W7Cnq5> continuation) {
                    super(2, continuation);
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new W7Cnq5(this.$pressScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$pressScope.yxejkub();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.YcaGN$XbU7b$MY3jR$XbU7b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0346XbU7b extends SuspendLambda implements Function2 {
                final /* synthetic */ GMtmhHQ $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0346XbU7b(GMtmhHQ gMtmhHQ, Continuation<? super C0346XbU7b> continuation) {
                    super(2, continuation);
                    this.$pressScope = gMtmhHQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0346XbU7b(this.$pressScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$pressScope.yxejkub();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0346XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(kotlinx.coroutines.QLaNltKD qLaNltKD, Function3<? super ItX6BnZf, ? super fu36n3.W7Cnq5, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super fu36n3.W7Cnq5, Unit> function1, Function1<? super fu36n3.W7Cnq5, Unit> function2, Function1<? super fu36n3.W7Cnq5, Unit> function4, GMtmhHQ gMtmhHQ, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$$this$coroutineScope = qLaNltKD;
                this.$onPress = function3;
                this.$onLongPress = function1;
                this.$onDoubleTap = function2;
                this.$onTap = function4;
                this.$pressScope = gMtmhHQ;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$$this$coroutineScope, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, this.$pressScope, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:24:0x00ad  */
            /* JADX WARN: Code duplicated, block: B:27:0x00c3  */
            /* JADX WARN: Code duplicated, block: B:28:0x00cc  */
            /* JADX WARN: Code duplicated, block: B:33:0x00f0  */
            /* JADX WARN: Code duplicated, block: B:36:0x00f9 A[Catch: NUIvmoc -> 0x010a, TryCatch #0 {NUIvmoc -> 0x010a, blocks: (B:34:0x00f3, B:36:0x00f9, B:38:0x010e), top: B:84:0x00f3 }] */
            /* JADX WARN: Code duplicated, block: B:38:0x010e A[Catch: NUIvmoc -> 0x010a, TRY_LEAVE, TryCatch #0 {NUIvmoc -> 0x010a, blocks: (B:34:0x00f3, B:36:0x00f9, B:38:0x010e), top: B:84:0x00f3 }] */
            /* JADX WARN: Code duplicated, block: B:42:0x0129  */
            /* JADX WARN: Code duplicated, block: B:49:0x015e  */
            /* JADX WARN: Code duplicated, block: B:51:0x0162  */
            /* JADX WARN: Code duplicated, block: B:53:0x0166  */
            /* JADX WARN: Code duplicated, block: B:54:0x0175  */
            /* JADX WARN: Code duplicated, block: B:57:0x018c  */
            /* JADX WARN: Code duplicated, block: B:60:0x0192  */
            /* JADX WARN: Code duplicated, block: B:62:0x0196  */
            /* JADX WARN: Code duplicated, block: B:63:0x01a7  */
            /* JADX WARN: Code duplicated, block: B:65:0x01c3  */
            /* JADX WARN: Code duplicated, block: B:72:0x01fd  */
            /* JADX WARN: Code duplicated, block: B:75:0x0210  */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0145, code lost:
            
                if (androidx.compose.foundation.gestures.YcaGN.dUI84(r4, r19) == r6) goto L78;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x01f4, code lost:
            
                if (r2.htsFy(r0, r8, r19) == r6) goto L78;
             */
            /* JADX WARN: Code restructure failed: missing block: B:77:0x0228, code lost:
            
                if (androidx.compose.foundation.gestures.YcaGN.dUI84(r2, r19) == r6) goto L78;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                /*
                    Method dump skipped, instruction units count: 592
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.YcaGN.XbU7b.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Function3<? super ItX6BnZf, ? super fu36n3.W7Cnq5, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super fu36n3.W7Cnq5, Unit> function1, Function1<? super fu36n3.W7Cnq5, Unit> function2, Function1<? super fu36n3.W7Cnq5, Unit> function4, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$this_detectTapGestures = rNKsLmd;
            this.$onPress = function3;
            this.$onLongPress = function1;
            this.$onDoubleTap = function2;
            this.$onTap = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = new XbU7b(this.$this_detectTapGestures, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                GMtmhHQ gMtmhHQ = new GMtmhHQ(this.$this_detectTapGestures);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = this.$this_detectTapGestures;
                MY3jR mY3jR = new MY3jR(qLaNltKD, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, gMtmhHQ, null);
                this.label = 1;
                if (LksRT6.zDWsfFRp(rNKsLmd, mY3jR, this) == coroutine_suspended) {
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052 A[LOOP:0: B:19:0x0050->B:20:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075 A[LOOP:1: B:22:0x0066->B:26:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0068
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object dUI84(androidx.compose.ui.input.pointer.AAnYcst r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.YcaGN.LNd998w
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.gestures.YcaGN$LNd998w r0 = (androidx.compose.foundation.gestures.YcaGN.LNd998w) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.YcaGN$LNd998w r0 = new androidx.compose.foundation.gestures.YcaGN$LNd998w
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
            java.util.List r2 = r9.eLbhX59K()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L50:
            if (r6 >= r4) goto L5e
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.IMpOqqn r7 = (androidx.compose.ui.input.pointer.IMpOqqn) r7
            r7.eszJ2B0a()
            int r6 = r6 + 1
            goto L50
        L5e:
            java.util.List r9 = r9.eLbhX59K()
            int r2 = r9.size()
        L66:
            if (r5 >= r2) goto L78
            java.lang.Object r4 = r9.get(r5)
            androidx.compose.ui.input.pointer.IMpOqqn r4 = (androidx.compose.ui.input.pointer.IMpOqqn) r4
            boolean r4 = r4.rjljd6i()
            if (r4 == 0) goto L75
            goto L38
        L75:
            int r5 = r5 + 1
            goto L66
        L78:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.YcaGN.dUI84(androidx.compose.ui.input.pointer.AAnYcst, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object ivfTYNl(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, boolean z10, androidx.compose.ui.input.pointer.Gyx10a gyx10a, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            gyx10a = androidx.compose.ui.input.pointer.Gyx10a.Main;
        }
        return zDWsfFRp(aAnYcst, z10, gyx10a, continuation);
    }

    public static final Object oZ7qYn(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Function3 function3, Function1 function1, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new N1vNRFSd(rNKsLmd, function3, function1, new GMtmhHQ(rNKsLmd), null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public static final Object osx7Pl0E(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, Continuation continuation) {
        return aAnYcst.pjLCAo(aAnYcst.getViewConfiguration().ivfTYNl(), new RFQ3AA8(iMpOqqn, null), continuation);
    }

    public static /* synthetic */ Object q1ORKN(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, androidx.compose.ui.input.pointer.Gyx10a gyx10a, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gyx10a = androidx.compose.ui.input.pointer.Gyx10a.Main;
        }
        return qLLw0g(aAnYcst, gyx10a, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3 A[LOOP:1: B:23:0x007c->B:45:0x00e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c0 -> B:13:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object qLLw0g(androidx.compose.ui.input.pointer.AAnYcst r17, androidx.compose.ui.input.pointer.Gyx10a r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.YcaGN.qLLw0g(androidx.compose.ui.input.pointer.AAnYcst, androidx.compose.ui.input.pointer.Gyx10a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object rjljd6i(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Function1 function1, Function1 function2, Function3 function3, Function1 function4, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new XbU7b(rNKsLmd, function3, function2, function1, function4, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[LOOP:0: B:19:0x005d->B:26:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:18:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object zDWsfFRp(androidx.compose.ui.input.pointer.AAnYcst r9, boolean r10, androidx.compose.ui.input.pointer.Gyx10a r11, kotlin.coroutines.Continuation r12) {
        /*
            boolean r0 = r12 instanceof androidx.compose.foundation.gestures.YcaGN.AAnYcst
            if (r0 == 0) goto L13
            r0 = r12
            androidx.compose.foundation.gestures.YcaGN$AAnYcst r0 = (androidx.compose.foundation.gestures.YcaGN.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.YcaGN$AAnYcst r0 = new androidx.compose.foundation.gestures.YcaGN$AAnYcst
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            boolean r9 = r0.Z$0
            java.lang.Object r10 = r0.L$1
            androidx.compose.ui.input.pointer.Gyx10a r10 = (androidx.compose.ui.input.pointer.Gyx10a) r10
            java.lang.Object r11 = r0.L$0
            androidx.compose.ui.input.pointer.AAnYcst r11 = (androidx.compose.ui.input.pointer.AAnYcst) r11
            kotlin.ResultKt.throwOnFailure(r12)
            r8 = r10
            r10 = r9
            r9 = r11
            r11 = r8
            goto L51
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            kotlin.ResultKt.throwOnFailure(r12)
        L42:
            r0.L$0 = r9
            r0.L$1 = r11
            r0.Z$0 = r10
            r0.label = r3
            java.lang.Object r12 = r9.iqeJCB(r11, r0)
            if (r12 != r1) goto L51
            return r1
        L51:
            androidx.compose.ui.input.pointer.U080F r12 = (androidx.compose.ui.input.pointer.U080F) r12
            java.util.List r2 = r12.eLbhX59K()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5d:
            if (r6 >= r4) goto L77
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.IMpOqqn r7 = (androidx.compose.ui.input.pointer.IMpOqqn) r7
            if (r10 == 0) goto L6c
            boolean r7 = androidx.compose.ui.input.pointer.VI3TfJlk.eszJ2B0a(r7)
            goto L70
        L6c:
            boolean r7 = androidx.compose.ui.input.pointer.VI3TfJlk.aXYSYCVY(r7)
        L70:
            if (r7 != 0) goto L74
            r2 = r5
            goto L78
        L74:
            int r6 = r6 + 1
            goto L5d
        L77:
            r2 = r3
        L78:
            if (r2 == 0) goto L42
            java.util.List r9 = r12.eLbhX59K()
            java.lang.Object r9 = r9.get(r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.YcaGN.zDWsfFRp(androidx.compose.ui.input.pointer.AAnYcst, boolean, androidx.compose.ui.input.pointer.Gyx10a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object zPJpxWz(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Function1 function1, Function1 function2, Function3 function3, Function1 function4, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        if ((i10 & 4) != 0) {
            function3 = eszJ2B0a;
        }
        if ((i10 & 8) != 0) {
            function4 = null;
        }
        return rjljd6i(rNKsLmd, function1, function2, function3, function4, continuation);
    }
}
