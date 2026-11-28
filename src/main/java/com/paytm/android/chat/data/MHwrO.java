package com.paytm.android.chat.data;

import com.paytm.android.chat.bean.ChannelPayFilter;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.ChatQueryResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MHwrO implements com.paytm.android.chat.RFQ3AA8, com.paytm.android.chat.LNd998w {
    public static final MY3jR uTIfLNK0 = new MY3jR(null);
    public static final int uYRSwDm = 8;
    public final com.paytm.android.chat.managers.connectivity.HicDZW aXYSYCVY;
    public final com.paytm.android.chat.usecase.channel.Gyx10a dUI84;
    public final com.paytm.android.chat.usecase.channel.UvR31Td eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final com.paytm.android.chat.data.MY3jR ivfTYNl;
    public final com.paytm.android.chat.usecase.messaging.MY3jR oZ7qYn;
    public final com.paytm.android.chat.managers.syncing.MY3jR osx7Pl0E;
    public final kotlinx.coroutines.flow.HicDZW q1ORKN;
    public final kotlinx.coroutines.flow.ItX6BnZf qLLw0g;
    public final kotlinx.coroutines.UjGBKKw rjljd6i;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR zDWsfFRp;
    public final AtomicBoolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public enum AAnYcst {
        SYNCING,
        SYNCED,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final boolean isCompleted() {
            return CollectionsKt.listOf((Object[]) new AAnYcst[]{SYNCED, FAILED}).contains(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ MHwrO this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(MHwrO mHwrO, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = mHwrO;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MHwrO mHwrO = this.this$0;
                    this.label = 1;
                    obj = mHwrO.yxejkub(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                com.paytm.android.chat.usecase.channel.QChIE25g qChIE25g = (com.paytm.android.chat.usecase.channel.QChIE25g) obj;
                boolean zELbhX59K = qChIE25g.eLbhX59K();
                this.this$0.zPJpxWz.set(zELbhX59K);
                this.this$0.qLLw0g.setValue(qChIE25g.dUI84() ? AAnYcst.FAILED : AAnYcst.SYNCED);
                if (zELbhX59K) {
                    this.this$0.osx7Pl0E.eImdmIyv();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AXWzg4r(Continuation<? super AXWzg4r> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MHwrO.this.new AXWzg4r(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!MHwrO.this.mTWLV() && !MHwrO.this.zPJpxWz.get()) {
                    MHwrO.this.qLLw0g.setValue(AAnYcst.SYNCING);
                    kotlinx.coroutines.F2eIDhA8 f2eIDhA8 = kotlinx.coroutines.F2eIDhA8.njNibPNp;
                    MY3jR mY3jR = new MY3jR(MHwrO.this, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(f2eIDhA8, mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
            return ((AXWzg4r) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.LongRef $startTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Ref.LongRef longRef, Continuation continuation) {
            super(2, continuation);
            this.$startTime = longRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Bv3FS(this.$startTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$startTime.element = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatChannelQuery $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$verticalId = verticalId;
            this.$query = chatChannelQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MHwrO.this.new GU39Hcg(this.$verticalId, this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MHwrO.this.rJCQt16(this.$verticalId, this.$query, "Started Querying | Flow |");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatChannelQuery $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;
        final /* synthetic */ MHwrO this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery, MHwrO mHwrO, Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
            this.$verticalId = verticalId;
            this.$query = chatChannelQuery;
            this.this$0 = mHwrO;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Gyx10a(this.$verticalId, this.$query, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            T2.MY3jR.eszJ2B0a.oZ7qYn(this.$verticalId, this.$query.getLimit(), this.$query.getSearchQuery().length(), this.this$0.jAM6dcNA(this.$query.getCustomTypes()).size());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends SuspendLambda implements Function3 {
        final /* synthetic */ ChatChannelQuery $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery, Continuation<? super HicDZW> continuation) {
            super(3, continuation);
            this.$verticalId = verticalId;
            this.$query = chatChannelQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MHwrO.this.rJCQt16(this.$verticalId, this.$query, "Unsubscribed | Flow |");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return MHwrO.this.new HicDZW(this.$verticalId, this.$query, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatChannelQuery $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$verticalId = verticalId;
            this.$query = chatChannelQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = MHwrO.this.new JQAVH(this.$verticalId, this.$query, continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChatQueryResult chatQueryResult = (ChatQueryResult) this.L$0;
            MHwrO.this.rJCQt16(this.$verticalId, this.$query, "getChannelsAsResult State -> " + Reflection.getOrCreateKotlinClass(chatQueryResult.getClass()).getSimpleName());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ChatQueryResult chatQueryResult, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(chatQueryResult, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        int label;

        public JmXmcSi(Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MHwrO.this.new JmXmcSi(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (MHwrO.this.zPJpxWz.get()) {
                MHwrO.this.osx7Pl0E.eImdmIyv();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((JmXmcSi) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.MHwrO$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0937MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C0937MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0937MY3jR c0937MY3jR;
                if (continuation instanceof C0937MY3jR) {
                    c0937MY3jR = (C0937MY3jR) continuation;
                    int i10 = c0937MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0937MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0937MY3jR = new C0937MY3jR(continuation);
                    }
                } else {
                    c0937MY3jR = new C0937MY3jR(continuation);
                }
                Object obj2 = c0937MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0937MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    com.paytm.android.chat.usecase.channel.QChIE25g qChIE25g = (com.paytm.android.chat.usecase.channel.QChIE25g) obj;
                    if (qChIE25g.eLbhX59K() || qChIE25g.dUI84()) {
                        c0937MY3jR.label = 1;
                        if (jqavh.emit(obj, c0937MY3jR) == coroutine_suspended) {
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

        public LNd998w(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ MHwrO vo5p9AUA;
        public final /* synthetic */ ChatChannelQuery zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ CJRCommonNetworkCall.VerticalId gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ MHwrO vo5p9AUA;
            public final /* synthetic */ ChatChannelQuery zYD7SXW6;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.MHwrO$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0938MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0938MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, MHwrO mHwrO, CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = mHwrO;
                this.gmzPK = verticalId;
                this.zYD7SXW6 = chatChannelQuery;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0938MY3jR c0938MY3jR;
                if (continuation instanceof C0938MY3jR) {
                    c0938MY3jR = (C0938MY3jR) continuation;
                    int i10 = c0938MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0938MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0938MY3jR = new C0938MY3jR(continuation);
                    }
                } else {
                    c0938MY3jR = new C0938MY3jR(continuation);
                }
                Object obj2 = c0938MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0938MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    List list = (List) obj;
                    this.vo5p9AUA.rJCQt16(this.gmzPK, this.zYD7SXW6, "Total Retrieved Channels: " + list.size());
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(com.paytm.android.chat.data.models.channels.converter.AAnYcst.osx7Pl0E((p672w2.U080F) it2.next(), this.zYD7SXW6.getShouldFetchLastMessage(), this.zYD7SXW6.getShouldShowIndianCountryCode(), this.vo5p9AUA.oZ7qYn.eLbhX59K()));
                    }
                    ChatQueryResult.ChatChannels chatChannels = new ChatQueryResult.ChatChannels(arrayList);
                    T2.MY3jR.eszJ2B0a.aNB31q(list.size());
                    c0938MY3jR.label = 1;
                    if (jqavh.emit(chatChannels, c0938MY3jR) == coroutine_suspended) {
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

        public Lx1jI(kotlinx.coroutines.flow.HicDZW hicDZW, MHwrO mHwrO, CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = mHwrO;
            this.gmzPK = verticalId;
            this.zYD7SXW6 = chatChannelQuery;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AAnYcst aAnYcst;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                AAnYcst aAnYcst2 = (AAnYcst) this.L$1;
                this.L$0 = aAnYcst2;
                this.label = 1;
                if (jqavh.emit(aAnYcst2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aAnYcst = aAnYcst2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aAnYcst = (AAnYcst) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(!aAnYcst.isCompleted());
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, AAnYcst aAnYcst, Continuation<? super Boolean> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(continuation);
            n1vNRFSd.L$0 = jqavh;
            n1vNRFSd.L$1 = aAnYcst;
            return n1vNRFSd.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatChannelQuery $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MHwrO this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(ChatChannelQuery chatChannelQuery, MHwrO mHwrO, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
            this.$query = chatChannelQuery;
            this.this$0 = mHwrO;
            this.$verticalId = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            NUIvmoc nUIvmoc = new NUIvmoc(this.$query, this.this$0, this.$verticalId, continuation);
            nUIvmoc.L$0 = obj;
            return nUIvmoc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MPCChatChannel mPCChatChannelOsx7Pl0E = com.paytm.android.chat.data.models.channels.converter.AAnYcst.osx7Pl0E((p672w2.U080F) this.L$0, this.$query.getShouldFetchLastMessage(), this.$query.getShouldShowIndianCountryCode(), this.this$0.oZ7qYn.eLbhX59K());
            this.this$0.rJCQt16(this.$verticalId, this.$query, "Paging Channel Retrieved: " + mPCChatChannelOsx7Pl0E);
            return mPCChatChannelOsx7Pl0E;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p672w2.U080F u080f, Continuation<? super MPCChatChannel> continuation) {
            return ((NUIvmoc) create(u080f, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class O5Z56VT6 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public O5Z56VT6(Continuation<? super O5Z56VT6> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw ((Throwable) this.L$0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            O5Z56VT6 o5z56vt6 = new O5Z56VT6(continuation);
            o5z56vt6.L$0 = th2;
            return o5z56vt6.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MHwrO.this.yxejkub(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class SFMiYa extends SuspendLambda implements Function4 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[AAnYcst.values().length];
                try {
                    iArr[AAnYcst.SYNCING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AAnYcst.SYNCED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AAnYcst.FAILED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, ChatQueryResult.ChatChannels chatChannels, AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            SFMiYa sFMiYa = MHwrO.this.new SFMiYa(continuation);
            sFMiYa.L$0 = jqavh;
            sFMiYa.L$1 = chatChannels;
            sFMiYa.L$2 = aAnYcst;
            return sFMiYa.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        
            if (r11.emit(r1, r10) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
        
            if (r11.emit(r1, r10) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
        
            if (r11.emit(r1, r10) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x009b, code lost:
        
            if (r11.emit(r1, r10) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
        
            if (r11.emit(r1, r10) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00aa, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L26
                if (r1 == r6) goto L21
                if (r1 == r5) goto L21
                if (r1 == r4) goto L21
                if (r1 == r3) goto L21
                if (r1 != r2) goto L18
                goto L21
            L18:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                r0 = 0
                java.lang.String r0 = hby71.NwCF.cGjUweLtXwkulA.QCskEumdzxbSuez
                r11.<init>(r0)
                throw r11
            L21:
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lab
            L26:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlinx.coroutines.flow.JQAVH r11 = (kotlinx.coroutines.flow.JQAVH) r11
                java.lang.Object r1 = r10.L$1
                net.one97.paytm.common.entity.chat.content.model.ChatQueryResult$ChatChannels r1 = (net.one97.paytm.common.entity.chat.content.model.ChatQueryResult.ChatChannels) r1
                java.lang.Object r7 = r10.L$2
                com.paytm.android.chat.data.MHwrO$AAnYcst r7 = (com.paytm.android.chat.data.MHwrO.AAnYcst) r7
                java.util.List<net.one97.paytm.common.entity.chat.content.model.MPCChatChannel> r8 = r1.channels
                java.util.Collection r8 = (java.util.Collection) r8
                boolean r8 = r8.isEmpty()
                r9 = 0
                if (r8 != 0) goto L4d
                r10.L$0 = r9
                r10.L$1 = r9
                r10.label = r6
                java.lang.Object r11 = r11.emit(r1, r10)
                if (r11 != r0) goto Lab
                goto Laa
            L4d:
                com.paytm.android.chat.data.MHwrO r8 = com.paytm.android.chat.data.MHwrO.this
                boolean r8 = com.paytm.android.chat.data.MHwrO.uYRSwDm(r8)
                if (r8 == 0) goto L9e
                int[] r2 = com.paytm.android.chat.data.MHwrO.SFMiYa.MY3jR.eszJ2B0a
                int r7 = r7.ordinal()
                r2 = r2[r7]
                if (r2 == r6) goto L8f
                if (r2 == r5) goto L82
                if (r2 != r4) goto L7c
                net.one97.paytm.common.entity.chat.content.model.ChatQueryResult$Failure r1 = new net.one97.paytm.common.entity.chat.content.model.ChatQueryResult$Failure
                java.lang.Exception r2 = new java.lang.Exception
                java.lang.String r4 = "Failed to sync chat channels"
                r2.<init>(r4)
                r1.<init>(r2)
                r10.L$0 = r9
                r10.L$1 = r9
                r10.label = r3
                java.lang.Object r11 = r11.emit(r1, r10)
                if (r11 != r0) goto Lab
                goto Laa
            L7c:
                kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
                r11.<init>()
                throw r11
            L82:
                r10.L$0 = r9
                r10.L$1 = r9
                r10.label = r4
                java.lang.Object r11 = r11.emit(r1, r10)
                if (r11 != r0) goto Lab
                goto Laa
            L8f:
                net.one97.paytm.common.entity.chat.content.model.ChatQueryResult$Syncing r1 = net.one97.paytm.common.entity.chat.content.model.ChatQueryResult.Syncing.INSTANCE
                r10.L$0 = r9
                r10.L$1 = r9
                r10.label = r5
                java.lang.Object r11 = r11.emit(r1, r10)
                if (r11 != r0) goto Lab
                goto Laa
            L9e:
                r10.L$0 = r9
                r10.L$1 = r9
                r10.label = r2
                java.lang.Object r11 = r11.emit(r1, r10)
                if (r11 != r0) goto Lab
            Laa:
                return r0
            Lab:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.MHwrO.SFMiYa.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class U080F extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public U080F(Continuation<? super U080F> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                ChatQueryResult.Failure failure = new ChatQueryResult.Failure((Throwable) this.L$1);
                this.L$0 = null;
                this.label = 1;
                if (jqavh.emit(failure, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            U080F u080f = new U080F(continuation);
            u080f.L$0 = jqavh;
            u080f.L$1 = th2;
            return u080f.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VI3TfJlk implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ MHwrO gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ ChatChannelQuery vo5p9AUA;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ MHwrO gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ ChatChannelQuery vo5p9AUA;
            public final /* synthetic */ CJRCommonNetworkCall.VerticalId zYD7SXW6;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.MHwrO$VI3TfJlk$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0939MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0939MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, ChatChannelQuery chatChannelQuery, MHwrO mHwrO, CJRCommonNetworkCall.VerticalId verticalId) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = chatChannelQuery;
                this.gmzPK = mHwrO;
                this.zYD7SXW6 = verticalId;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0939MY3jR c0939MY3jR;
                if (continuation instanceof C0939MY3jR) {
                    c0939MY3jR = (C0939MY3jR) continuation;
                    int i10 = c0939MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0939MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0939MY3jR = new C0939MY3jR(continuation);
                    }
                } else {
                    c0939MY3jR = new C0939MY3jR(continuation);
                }
                Object obj2 = c0939MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0939MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    T2.MY3jR.eszJ2B0a.sgXstV();
                    androidx.paging.CWlPQz9u cWlPQz9uZDWsfFRp = androidx.paging.Kuh1mAB7.zDWsfFRp((androidx.paging.CWlPQz9u) obj, new NUIvmoc(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, null));
                    c0939MY3jR.label = 1;
                    if (jqavh.emit(cWlPQz9uZDWsfFRp, c0939MY3jR) == coroutine_suspended) {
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

        public VI3TfJlk(kotlinx.coroutines.flow.HicDZW hicDZW, ChatChannelQuery chatChannelQuery, MHwrO mHwrO, CJRCommonNetworkCall.VerticalId verticalId) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = chatChannelQuery;
            this.gmzPK = mHwrO;
            this.zYD7SXW6 = verticalId;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.BooleanRef $firstEmission;
        final /* synthetic */ Ref.LongRef $startTime;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(Ref.BooleanRef booleanRef, Ref.LongRef longRef, Continuation continuation) {
            super(2, continuation);
            this.$firstEmission = booleanRef;
            this.$startTime = longRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            VVpVRy vVpVRy = new VVpVRy(this.$firstEmission, this.$startTime, continuation);
            vVpVRy.L$0 = obj;
            return vVpVRy;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((ChatQueryResult) obj, (Continuation<? super Unit>) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            Ref.BooleanRef booleanRef = this.$firstEmission;
            if (booleanRef.element) {
                booleanRef.element = false;
                com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
                long j10 = this.$startTime.element;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(ChatQueryResult chatQueryResult, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(chatQueryResult, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function3 {
        final /* synthetic */ ChatChannelQuery $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery, Continuation<? super W7Cnq5> continuation) {
            super(3, continuation);
            this.$verticalId = verticalId;
            this.$query = chatChannelQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MHwrO.this.rJCQt16(this.$verticalId, this.$query, "Unsubscribed | Paging |");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return MHwrO.this.new W7Cnq5(this.$verticalId, this.$query, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatChannelQuery $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$verticalId = verticalId;
            this.$query = chatChannelQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MHwrO.this.new XbU7b(this.$verticalId, this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MHwrO.this.rJCQt16(this.$verticalId, this.$query, "Started Querying | Paging |");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MHwrO(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.managers.connectivity.HicDZW nexusManager, com.paytm.android.chat.usecase.channel.UvR31Td refreshChannels, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefUtil, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.managers.syncing.MY3jR syncManager, com.paytm.android.chat.usecase.channel.Gyx10a pinUnPinUseCase, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, kotlinx.coroutines.UjGBKKw defaultDispatcher) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(refreshChannels, "refreshChannels");
        Intrinsics.checkNotNullParameter(sharedPrefUtil, "sharedPrefUtil");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(syncManager, "syncManager");
        Intrinsics.checkNotNullParameter(pinUnPinUseCase, "pinUnPinUseCase");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = nexusManager;
        this.eLbhX59K = refreshChannels;
        this.zDWsfFRp = sharedPrefUtil;
        this.ivfTYNl = configStore;
        this.osx7Pl0E = syncManager;
        this.dUI84 = pinUnPinUseCase;
        this.oZ7qYn = daakRolloutUseCase;
        this.rjljd6i = defaultDispatcher;
        this.zPJpxWz = new AtomicBoolean(false);
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(null);
        this.qLLw0g = itX6BnZfEszJ2B0a;
        this.q1ORKN = kotlinx.coroutines.flow.Lx1jI.pXVfQS(kotlinx.coroutines.flow.Lx1jI.eImdmIyv(itX6BnZfEszJ2B0a), new N1vNRFSd(null));
    }

    @Override // com.paytm.android.chat.RFQ3AA8
    public Object aXYSYCVY(List list, PinUnpinOperation pinUnpinOperation, CJRCommonNetworkCall.VerticalId verticalId, String str, String str2, Continuation continuation) {
        return this.dUI84.eLbhX59K(list, pinUnpinOperation, verticalId, str, str2, continuation);
    }

    public final boolean bsO5Vo() {
        return StringsKt.isBlank(this.zDWsfFRp.getString("LAST_CHANNEL_CHANGE_LOG_TOKEN", ""));
    }

    public final kotlinx.coroutines.flow.HicDZW c1pvtY() {
        return kotlinx.coroutines.flow.Lx1jI.egsKh(new AXWzg4r(null));
    }

    @Override // com.paytm.android.chat.LNd998w
    public void clear() {
        this.zPJpxWz.set(false);
    }

    public final kotlinx.coroutines.flow.HicDZW eImdmIyv() {
        return kotlinx.coroutines.flow.Lx1jI.egsKh(new JmXmcSi(null));
    }

    @Override // com.paytm.android.chat.RFQ3AA8
    public com.paytm.android.chat.W7Cnq5 eLbhX59K(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery query) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(query, "query");
        return new ArqY6z(verticalId, query, this);
    }

    @Override // com.paytm.android.chat.RFQ3AA8
    public Object eszJ2B0a(List list, Continuation continuation) {
        return this.eszJ2B0a.eszJ2B0a(list, continuation);
    }

    @Override // com.paytm.android.chat.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW ivfTYNl(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery query) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(query, "query");
        return kotlinx.coroutines.flow.Lx1jI.m7KrVcu(kotlinx.coroutines.flow.Lx1jI.hOK23P5(kotlinx.coroutines.flow.Lx1jI.sVizei(oyaOvpOs(verticalId, query), c1pvtY(), eImdmIyv()), new XbU7b(verticalId, query, null)), new W7Cnq5(verticalId, query, null));
    }

    public final List jAM6dcNA(Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((ChannelCustomType) it2.next()).getTypes());
        }
        return CollectionsKt.distinct(arrayList);
    }

    public final boolean mTWLV() {
        return this.qLLw0g.getValue() == AAnYcst.SYNCING;
    }

    public final boolean n84TFkA9(boolean z10) {
        return z10 ? CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ChannelPayFilter.ANYWHERE.getValue()), Integer.valueOf(ChannelPayFilter.CHAT.getValue())}).contains(Integer.valueOf(this.ivfTYNl.r5PETn().getApplyFilter())) : CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ChannelPayFilter.ANYWHERE.getValue()), Integer.valueOf(ChannelPayFilter.MT.getValue())}).contains(Integer.valueOf(this.ivfTYNl.r5PETn().getApplyFilter()));
    }

    public final kotlinx.coroutines.flow.HicDZW oyaOvpOs(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery) {
        return kotlinx.coroutines.flow.Lx1jI.dUI84(kotlinx.coroutines.flow.Lx1jI.sgXstV(new VI3TfJlk(kotlinx.coroutines.flow.Lx1jI.hOK23P5(this.eszJ2B0a.bzHsCEa(chatChannelQuery.getSearchQuery(), jAM6dcNA(chatChannelQuery.getCustomTypes()), chatChannelQuery.getLimit(), chatChannelQuery.getPageSize(), chatChannelQuery.getEnablePlaceholder(), n84TFkA9(chatChannelQuery.getIsFromChat()), chatChannelQuery.getFromTimestamp(), true, sMxPLer(chatChannelQuery), chatChannelQuery.getCustomTypeWithWeights(), chatChannelQuery.getShowPinnedChatsOnTop()), new Gyx10a(verticalId, chatChannelQuery, this, null)), chatChannelQuery, this, verticalId), this.rjljd6i), new O5Z56VT6(null));
    }

    public final void rJCQt16(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery, String str) {
        Objects.toString(verticalId);
        Objects.toString(chatChannelQuery);
    }

    public final kotlinx.coroutines.flow.HicDZW rtsRj(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery) {
        kotlinx.coroutines.flow.HicDZW hicDZWD3penA = kotlinx.coroutines.flow.Lx1jI.d3penA(new Lx1jI(this.eszJ2B0a.sgXstV(verticalId, chatChannelQuery.getSearchQuery(), jAM6dcNA(chatChannelQuery.getCustomTypes()), chatChannelQuery.getLimit(), n84TFkA9(chatChannelQuery.getIsFromChat()), chatChannelQuery.getFromTimestamp(), true, sMxPLer(chatChannelQuery), chatChannelQuery.getCustomTypeWithWeights(), chatChannelQuery.getGetPinnedChannelsOnly(), chatChannelQuery.getShowPinnedChatsOnTop()), this, verticalId, chatChannelQuery), this.q1ORKN, new SFMiYa(null));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Ref.LongRef longRef = new Ref.LongRef();
        return kotlinx.coroutines.flow.Lx1jI.dUI84(kotlinx.coroutines.flow.Lx1jI.sgXstV(kotlinx.coroutines.flow.Lx1jI.rJCQt16(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.hOK23P5(hicDZWD3penA, new Bv3FS(longRef, null)), new VVpVRy(booleanRef, longRef, null))), this.rjljd6i), new U080F(null));
    }

    public final boolean sMxPLer(ChatChannelQuery chatChannelQuery) {
        List<String> searchableKeywordsList;
        if (chatChannelQuery.getCustomTypes().contains(ChannelCustomType.INSTANCE.custom("p2c::self_transfer")) && (searchableKeywordsList = this.ivfTYNl.rjljd6i().getSearchableKeywordsList()) != null) {
            List<String> list = searchableKeywordsList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.equals((String) it2.next(), chatChannelQuery.getSearchQuery(), true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r11 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object yxejkub(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.paytm.android.chat.data.MHwrO.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r11
            com.paytm.android.chat.data.MHwrO$RFQ3AA8 r0 = (com.paytm.android.chat.data.MHwrO.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.MHwrO$RFQ3AA8 r0 = new com.paytm.android.chat.data.MHwrO$RFQ3AA8
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L2c
            goto L71
        L2c:
            r0 = move-exception
            r11 = r0
            goto L80
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L37:
            java.lang.Object r2 = r0.L$0
            com.paytm.android.chat.data.MHwrO r2 = (com.paytm.android.chat.data.MHwrO) r2
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L2c
            goto L54
        L3f:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2c
            com.paytm.android.chat.managers.connectivity.HicDZW r11 = r10.aXYSYCVY     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = "Chat Content Provider"
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L2c
            r0.label = r4     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r11 = r11.eLbhX59K(r2, r0)     // Catch: java.lang.Throwable -> L2c
            if (r11 != r1) goto L53
            goto L70
        L53:
            r2 = r10
        L54:
            com.paytm.android.chat.managers.connectivity.W7Cnq5 r11 = (com.paytm.android.chat.managers.connectivity.W7Cnq5) r11     // Catch: java.lang.Throwable -> L2c
            boolean r11 = r11 instanceof com.paytm.android.chat.managers.connectivity.W7Cnq5.AAnYcst     // Catch: java.lang.Throwable -> L2c
            if (r11 != 0) goto L78
            com.paytm.android.chat.usecase.channel.UvR31Td r11 = r2.eLbhX59K     // Catch: java.lang.Throwable -> L2c
            kotlinx.coroutines.flow.CWlPQz9u r11 = r11.aXYSYCVY()     // Catch: java.lang.Throwable -> L2c
            com.paytm.android.chat.data.MHwrO$LNd998w r2 = new com.paytm.android.chat.data.MHwrO$LNd998w     // Catch: java.lang.Throwable -> L2c
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L2c
            r11 = 0
            r0.L$0 = r11     // Catch: java.lang.Throwable -> L2c
            r0.label = r3     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r11 = kotlinx.coroutines.flow.Lx1jI.mK94T(r2, r0)     // Catch: java.lang.Throwable -> L2c
            if (r11 != r1) goto L71
        L70:
            return r1
        L71:
            com.paytm.android.chat.usecase.channel.QChIE25g r11 = (com.paytm.android.chat.usecase.channel.QChIE25g) r11     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r11 = kotlin.Result.m429constructorimpl(r11)     // Catch: java.lang.Throwable -> L2c
            goto L8a
        L78:
            java.lang.Exception r11 = new java.lang.Exception     // Catch: java.lang.Throwable -> L2c
            java.lang.String r0 = "Failed to connect"
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L2c
            throw r11     // Catch: java.lang.Throwable -> L2c
        L80:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
            java.lang.Object r11 = kotlin.Result.m429constructorimpl(r11)
        L8a:
            java.lang.Throwable r0 = kotlin.Result.m432exceptionOrNullimpl(r11)
            if (r0 != 0) goto L91
            goto La5
        L91:
            com.paytm.android.chat.usecase.channel.QChIE25g$MY3jR r11 = com.paytm.android.chat.usecase.channel.QChIE25g.oZ7qYn
            com.paytm.android.chat.usecase.channel.QChIE25g r0 = r11.eszJ2B0a()
            r8 = 110(0x6e, float:1.54E-43)
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 1
            r6 = 0
            r7 = 0
            com.paytm.android.chat.usecase.channel.QChIE25g r11 = com.paytm.android.chat.usecase.channel.QChIE25g.aXYSYCVY(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        La5:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.MHwrO.yxejkub(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.android.chat.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW zDWsfFRp(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery query) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(query, "query");
        return kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.m7KrVcu(kotlinx.coroutines.flow.Lx1jI.hOK23P5(kotlinx.coroutines.flow.Lx1jI.sVizei(rtsRj(verticalId, query), c1pvtY(), eImdmIyv()), new GU39Hcg(verticalId, query, null)), new HicDZW(verticalId, query, null)), new JQAVH(verticalId, query, null));
    }
}
