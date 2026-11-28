package com.paytm.android.chat.data;

import com.paytm.network.CJRCommonNetworkCall;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChatQueryResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ArqY6z implements com.paytm.android.chat.W7Cnq5 {
    public final com.paytm.android.chat.RFQ3AA8 aXYSYCVY;
    public long dUI84;
    public final kotlinx.coroutines.flow.AliKj1I eLbhX59K;
    public final CJRCommonNetworkCall.VerticalId eszJ2B0a;
    public final kotlinx.coroutines.flow.ItX6BnZf ivfTYNl;
    public final kotlinx.coroutines.flow.HicDZW oZ7qYn;
    public final kotlinx.coroutines.flow.ItX6BnZf osx7Pl0E;
    public final kotlinx.coroutines.flow.HicDZW rjljd6i;
    public final kotlinx.coroutines.flow.AliKj1I zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi $$this$channelFlow;
            int label;
            final /* synthetic */ ArqY6z this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.ArqY6z$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0933MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi njNibPNp;

                public C0933MY3jR(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
                    this.njNibPNp = jmXmcSi;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(androidx.paging.CWlPQz9u cWlPQz9u, Continuation continuation) {
                    Object objNyeBEo = this.njNibPNp.nyeBEo(cWlPQz9u, continuation);
                    return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ArqY6z arqY6z, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = arqY6z;
                this.$$this$channelFlow = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$$this$channelFlow, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0.eLbhX59K;
                    C0933MY3jR c0933MY3jR = new C0933MY3jR(this.$$this$channelFlow);
                    this.label = 1;
                    if (aliKj1I.collect(c0933MY3jR, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = ArqY6z.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(jmXmcSi, null, null, new MY3jR(ArqY6z.this, jmXmcSi, null), 3, null);
                ArqY6z arqY6z = ArqY6z.this;
                this.label = 1;
                if (arqY6z.uTIfLNK0(this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ ArqY6z njNibPNp;

            public MY3jR(ArqY6z arqY6z) {
                this.njNibPNp = arqY6z;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(ChatQueryResult chatQueryResult, Continuation continuation) {
                Object objEmit = this.njNibPNp.zDWsfFRp.emit(chatQueryResult, continuation);
                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = ArqY6z.this.new LNd998w(continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWZDWsfFRp = ArqY6z.this.aXYSYCVY.zDWsfFRp(ArqY6z.this.eszJ2B0a, (ChatChannelQuery) this.L$0);
                MY3jR mY3jR = new MY3jR(ArqY6z.this);
                this.label = 1;
                if (hicDZWZDWsfFRp.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(ChatChannelQuery chatChannelQuery, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(chatChannelQuery, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.data.ArqY6z$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0934MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi $$this$channelFlow;
            int label;
            final /* synthetic */ ArqY6z this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.ArqY6z$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0935MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi njNibPNp;

                public C0935MY3jR(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
                    this.njNibPNp = jmXmcSi;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(ChatQueryResult chatQueryResult, Continuation continuation) {
                    Object objNyeBEo = this.njNibPNp.nyeBEo(chatQueryResult, continuation);
                    return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0934MY3jR(ArqY6z arqY6z, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super C0934MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = arqY6z;
                this.$$this$channelFlow = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0934MY3jR(this.this$0, this.$$this$channelFlow, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0.zDWsfFRp;
                    C0935MY3jR c0935MY3jR = new C0935MY3jR(this.$$this$channelFlow);
                    this.label = 1;
                    if (aliKj1I.collect(c0935MY3jR, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0934MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = ArqY6z.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(jmXmcSi, null, null, new C0934MY3jR(ArqY6z.this, jmXmcSi, null), 3, null);
                ArqY6z arqY6z = ArqY6z.this;
                this.label = 1;
                if (arqY6z.uYRSwDm(this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ArqY6z this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.ArqY6z$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0936MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ ArqY6z njNibPNp;

                public C0936MY3jR(ArqY6z arqY6z) {
                    this.njNibPNp = arqY6z;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(androidx.paging.CWlPQz9u cWlPQz9u, Continuation continuation) {
                    Object objEmit = this.njNibPNp.eLbhX59K.emit(cWlPQz9u, continuation);
                    return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ArqY6z arqY6z, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = arqY6z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZWIvfTYNl = this.this$0.aXYSYCVY.ivfTYNl(this.this$0.eszJ2B0a, (ChatChannelQuery) this.L$0);
                    C0936MY3jR c0936MY3jR = new C0936MY3jR(this.this$0);
                    this.label = 1;
                    if (hicDZWIvfTYNl.collect(c0936MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(ChatChannelQuery chatChannelQuery, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(chatChannelQuery, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArqY6z.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = ArqY6z.this.osx7Pl0E;
                MY3jR mY3jR = new MY3jR(ArqY6z.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(itX6BnZf, mY3jR, this) == coroutine_suspended) {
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

    public ArqY6z(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery query, com.paytm.android.chat.RFQ3AA8 contentProvider) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(contentProvider, "contentProvider");
        this.eszJ2B0a = verticalId;
        this.aXYSYCVY = contentProvider;
        kotlinx.coroutines.channels.MY3jR mY3jR = kotlinx.coroutines.channels.MY3jR.DROP_OLDEST;
        this.eLbhX59K = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(1, 0, mY3jR, 2, null);
        this.zDWsfFRp = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(1, 0, mY3jR, 2, null);
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(query);
        this.ivfTYNl = itX6BnZfEszJ2B0a;
        this.osx7Pl0E = itX6BnZfEszJ2B0a;
        this.dUI84 = 300L;
        this.oZ7qYn = q1ORKN();
        this.rjljd6i = qLLw0g();
    }

    @Override // com.paytm.android.chat.W7Cnq5
    public kotlinx.coroutines.flow.HicDZW aXYSYCVY() {
        return this.rjljd6i;
    }

    @Override // com.paytm.android.chat.W7Cnq5
    public kotlinx.coroutines.flow.HicDZW eLbhX59K() {
        return this.oZ7qYn;
    }

    @Override // com.paytm.android.chat.W7Cnq5
    public void eszJ2B0a(long j10, Function1 block) {
        Object value;
        Intrinsics.checkNotNullParameter(block, "block");
        this.dUI84 = j10;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.ivfTYNl;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, ((ChatChannelQuery) value).updateAndGet(block)));
    }

    public final kotlinx.coroutines.flow.HicDZW q1ORKN() {
        return kotlinx.coroutines.flow.Lx1jI.rjljd6i(new AAnYcst(null));
    }

    public final kotlinx.coroutines.flow.HicDZW qLLw0g() {
        return kotlinx.coroutines.flow.Lx1jI.rjljd6i(new MY3jR(null));
    }

    public final Object uTIfLNK0(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new RFQ3AA8(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final Object uYRSwDm(Continuation continuation) {
        Object objQLLw0g = kotlinx.coroutines.flow.Lx1jI.qLLw0g(this.osx7Pl0E, new LNd998w(null), continuation);
        return objQLLw0g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQLLw0g : Unit.INSTANCE;
    }
}
