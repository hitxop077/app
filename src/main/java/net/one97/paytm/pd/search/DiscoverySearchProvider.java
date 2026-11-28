package net.one97.paytm.pd.search;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.data.models.messages.MPCPreviewDrawable;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.android.pd.tomobile.entity.VVpVRy;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.SprintConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.PxxW8Q1;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.ZTkvew3;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.ChatQueryResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pd.PDCommunicatorImpl;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DiscoverySearchProvider {
    public static final MY3jR mTWLV = new MY3jR(null);
    public static final int rJCQt16 = 8;
    public final MPCChatSourceTracker aXYSYCVY;
    public final net.one97.paytm.pd.search.W7Cnq5 dUI84;
    public final net.one97.paytm.pd.search.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final ChatDeepLinkHandler ivfTYNl;
    public final com.paytm.android.pd.common.usecases.MY3jR oZ7qYn;
    public final com.paytm.android.chat.RFQ3AA8 osx7Pl0E;
    public final UjGBKKw q1ORKN;
    public final com.paytm.android.pd.common.usecases.GU39Hcg qLLw0g;
    public final p311k4.MY3jR rjljd6i;
    public final Lazy uTIfLNK0;
    public final Lazy uYRSwDm;
    public final Lazy yxejkub;
    public final PDCommunicatorImpl zDWsfFRp;
    public final com.paytm.android.pd.common.usecases.LNd998w zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        PHONE_NUMBER,
        NUMERIC,
        VPA,
        ALPHA_NUMERIC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ int $limit;
        final /* synthetic */ String $query;
        final /* synthetic */ List<String> $recentCustomTypes;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.pd.search.DiscoverySearchProvider$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1812MY3jR implements JQAVH {
                public final /* synthetic */ JQAVH njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.pd.search.DiscoverySearchProvider$GU39Hcg$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1813MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1813MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C1812MY3jR.this.emit(null, this);
                    }
                }

                public C1812MY3jR(JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1813MY3jR c1813MY3jR;
                    if (continuation instanceof C1813MY3jR) {
                        c1813MY3jR = (C1813MY3jR) continuation;
                        int i10 = c1813MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1813MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1813MY3jR = new C1813MY3jR(continuation);
                        }
                    } else {
                        c1813MY3jR = new C1813MY3jR(continuation);
                    }
                    Object obj2 = c1813MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1813MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        JQAVH jqavh = this.njNibPNp;
                        if (obj instanceof ChatQueryResult.ChatChannels) {
                            c1813MY3jR.label = 1;
                            if (jqavh.emit(obj, c1813MY3jR) == coroutine_suspended) {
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

            public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new C1812MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(List<String> list, String str, int i10, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$recentCustomTypes = list;
            this.$query = str;
            this.$limit = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiscoverySearchProvider.this.new GU39Hcg(this.$recentCustomTypes, this.$query, this.$limit, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<MPCChatChannel> list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.RFQ3AA8 rfq3aa8 = DiscoverySearchProvider.this.osx7Pl0E;
                CJRCommonNetworkCall.VerticalId verticalID = DiscoverySearchProvider.this.aXYSYCVY.getVerticalID();
                List<String> listFk0tr = this.$recentCustomTypes;
                DiscoverySearchProvider discoverySearchProvider = DiscoverySearchProvider.this;
                String str = this.$query;
                int i11 = this.$limit;
                ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
                if (listFk0tr == null) {
                    listFk0tr = discoverySearchProvider.fk0tr();
                }
                Intrinsics.checkNotNull(listFk0tr);
                List<String> list2 = listFk0tr;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
                }
                builder.customTypes = CollectionsKt.toSet(arrayList);
                builder.searchQuery = str;
                builder.limit = i11;
                builder.shouldFetchLastMessage = true;
                Unit unit = Unit.INSTANCE;
                MY3jR mY3jR = new MY3jR(rfq3aa8.zDWsfFRp(verticalID, builder.build()));
                this.label = 1;
                obj = Lx1jI.nyeBEo(mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ChatQueryResult.ChatChannels chatChannels = (ChatQueryResult.ChatChannels) obj;
            return (chatChannels == null || (list = chatChannels.channels) == null) ? new ArrayList() : list;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<MPCChatChannel>> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(String str, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = DiscoverySearchProvider.this.new HicDZW(this.$query, continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DiscoverySearchProvider discoverySearchProvider = DiscoverySearchProvider.this;
                    String str = this.$query;
                    Result.Companion companion = Result.INSTANCE;
                    com.paytm.android.pd.common.usecases.LNd998w lNd998w = discoverySearchProvider.zPJpxWz;
                    String name = discoverySearchProvider.aXYSYCVY.getName();
                    if (name == null) {
                        name = "DiscoverySearchProvider";
                    }
                    this.label = 1;
                    obj = lNd998w.eszJ2B0a(str, name, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM429constructorimpl = Result.m429constructorimpl((p250i4.AAnYcst) obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                return null;
            }
            return objM429constructorimpl;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p250i4.AAnYcst> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DiscoverySearchProvider.this.ceTXybVl(null, this);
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
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DiscoverySearchProvider.this.f4bPf(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ReceiverUserState.values().length];
            try {
                iArr[ReceiverUserState.WALLET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReceiverUserState.DORMANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReceiverUserState.INVITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $contactLimit;
        final /* synthetic */ long $localResultTimeout;
        final /* synthetic */ String $query;
        final /* synthetic */ List<String> $recentCustomTypes;
        final /* synthetic */ int $recentLimit;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ DiscoverySearchProvider this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ AAnYcst $queryType;
            final /* synthetic */ String $sanitizedQuery;
            int label;
            final /* synthetic */ DiscoverySearchProvider this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[AAnYcst.values().length];
                    try {
                        iArr[AAnYcst.PHONE_NUMBER.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AAnYcst.VPA.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(AAnYcst aAnYcst, DiscoverySearchProvider discoverySearchProvider, String str, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$queryType = aAnYcst;
                this.this$0 = discoverySearchProvider;
                this.$sanitizedQuery = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$queryType, this.this$0, this.$sanitizedQuery, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
            
                if (r5 == r0) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
            
                if (r5 == r0) goto L22;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r4.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L4b
                L12:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L1a:
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L64
                L1e:
                    kotlin.ResultKt.throwOnFailure(r5)
                    net.one97.paytm.pd.search.DiscoverySearchProvider$AAnYcst r5 = r4.$queryType
                    int[] r1 = net.one97.paytm.pd.search.DiscoverySearchProvider.W7Cnq5.AAnYcst.MY3jR.eszJ2B0a
                    int r5 = r5.ordinal()
                    r5 = r1[r5]
                    if (r5 == r3) goto L4e
                    if (r5 == r2) goto L35
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    return r5
                L35:
                    net.one97.paytm.pd.search.DiscoverySearchProvider r5 = r4.this$0
                    net.one97.paytm.pd.search.MY3jR r5 = net.one97.paytm.pd.search.DiscoverySearchProvider.ivfTYNl(r5)
                    r5.eszJ2B0a()
                    net.one97.paytm.pd.search.DiscoverySearchProvider r5 = r4.this$0
                    java.lang.String r1 = r4.$sanitizedQuery
                    r4.label = r2
                    java.lang.Object r5 = net.one97.paytm.pd.search.DiscoverySearchProvider.mTWLV(r5, r1, r4)
                    if (r5 != r0) goto L4b
                    goto L63
                L4b:
                    java.util.List r5 = (java.util.List) r5
                    return r5
                L4e:
                    net.one97.paytm.pd.search.DiscoverySearchProvider r5 = r4.this$0
                    net.one97.paytm.pd.search.MY3jR r5 = net.one97.paytm.pd.search.DiscoverySearchProvider.ivfTYNl(r5)
                    r5.eszJ2B0a()
                    net.one97.paytm.pd.search.DiscoverySearchProvider r5 = r4.this$0
                    java.lang.String r1 = r4.$sanitizedQuery
                    r4.label = r3
                    java.lang.Object r5 = net.one97.paytm.pd.search.DiscoverySearchProvider.yxejkub(r5, r1, r4)
                    if (r5 != r0) goto L64
                L63:
                    return r0
                L64:
                    java.util.List r5 = (java.util.List) r5
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.pd.search.DiscoverySearchProvider.W7Cnq5.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<? extends Item>> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function2 {
            final /* synthetic */ List<String> $recentCustomTypes;
            final /* synthetic */ int $recentLimit;
            final /* synthetic */ String $sanitizedQuery;
            int label;
            final /* synthetic */ DiscoverySearchProvider this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(DiscoverySearchProvider discoverySearchProvider, String str, List<String> list, int i10, Continuation<? super LNd998w> continuation) {
                super(2, continuation);
                this.this$0 = discoverySearchProvider;
                this.$sanitizedQuery = str;
                this.$recentCustomTypes = list;
                this.$recentLimit = i10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new LNd998w(this.this$0, this.$sanitizedQuery, this.$recentCustomTypes, this.$recentLimit, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DiscoverySearchProvider discoverySearchProvider = this.this$0;
                    String str = this.$sanitizedQuery;
                    List<String> list = this.$recentCustomTypes;
                    int i11 = this.$recentLimit;
                    this.label = 1;
                    obj = discoverySearchProvider.hOK23P5(str, list, i11, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Iterable iterable = (Iterable) obj;
                DiscoverySearchProvider discoverySearchProvider2 = this.this$0;
                String str2 = this.$sanitizedQuery;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    arrayList.add(discoverySearchProvider2.jNLC3lHE((MPCChatChannel) it2.next(), str2));
                }
                return arrayList;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<? extends Item>> continuation) {
                return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ int $contactLimit;
            final /* synthetic */ String $sanitizedQuery;
            int label;
            final /* synthetic */ DiscoverySearchProvider this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(DiscoverySearchProvider discoverySearchProvider, String str, int i10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = discoverySearchProvider;
                this.$sanitizedQuery = str;
                this.$contactLimit = i10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$sanitizedQuery, this.$contactLimit, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DiscoverySearchProvider discoverySearchProvider = this.this$0;
                    String str = this.$sanitizedQuery;
                    int i11 = this.$contactLimit;
                    this.label = 1;
                    obj = discoverySearchProvider.rrOpSI(str, i11, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                DiscoverySearchProvider discoverySearchProvider2 = this.this$0;
                ArrayList arrayList = new ArrayList();
                Iterator it2 = ((Iterable) obj).iterator();
                while (it2.hasNext()) {
                    Item itemGOqrBax = discoverySearchProvider2.gOqrBax((ContactModel) it2.next());
                    if (itemGOqrBax != null) {
                        arrayList.add(itemGOqrBax);
                    }
                }
                return arrayList;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<? extends Item>> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ ZTkvew3 $contactList;
            final /* synthetic */ ZTkvew3 $recentList;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(ZTkvew3 zTkvew3, ZTkvew3 zTkvew4, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$recentList = zTkvew3;
                this.$contactList = zTkvew4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.$recentList, this.$contactList, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ZTkvew3 zTkvew3 = this.$recentList;
                    this.label = 1;
                    obj = zTkvew3.rjljd6i(this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return new Pair(obj2, obj);
                ZTkvew3 zTkvew4 = this.$contactList;
                this.L$0 = obj;
                this.label = 2;
                Object objRjljd6i = zTkvew4.rjljd6i(this);
                if (objRjljd6i != coroutine_suspended) {
                    obj2 = obj;
                    obj = objRjljd6i;
                    return new Pair(obj2, obj);
                }
                return coroutine_suspended;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Pair<? extends List<? extends Item>, ? extends List<? extends Item>>> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, DiscoverySearchProvider discoverySearchProvider, long j10, List<String> list, int i10, int i11, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$query = str;
            this.this$0 = discoverySearchProvider;
            this.$localResultTimeout = j10;
            this.$recentCustomTypes = list;
            this.$recentLimit = i10;
            this.$contactLimit = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = new W7Cnq5(this.$query, this.this$0, this.$localResultTimeout, this.$recentCustomTypes, this.$recentLimit, this.$contactLimit, continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        /* JADX WARN: Code duplicated, block: B:61:0x0143 A[Catch: Exception -> 0x002e, TryCatch #1 {Exception -> 0x002e, blocks: (B:7:0x0026, B:59:0x013f, B:61:0x0143, B:63:0x014a, B:65:0x0154, B:67:0x015d, B:69:0x0163, B:70:0x016a, B:14:0x0043), top: B:104:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0154 A[Catch: Exception -> 0x002e, TryCatch #1 {Exception -> 0x002e, blocks: (B:7:0x0026, B:59:0x013f, B:61:0x0143, B:63:0x014a, B:65:0x0154, B:67:0x015d, B:69:0x0163, B:70:0x016a, B:14:0x0043), top: B:104:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:67:0x015d A[Catch: Exception -> 0x002e, TryCatch #1 {Exception -> 0x002e, blocks: (B:7:0x0026, B:59:0x013f, B:61:0x0143, B:63:0x014a, B:65:0x0154, B:67:0x015d, B:69:0x0163, B:70:0x016a, B:14:0x0043), top: B:104:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:74:0x017c A[Catch: Exception -> 0x018e, TryCatch #0 {Exception -> 0x018e, blocks: (B:72:0x0170, B:74:0x017c, B:78:0x0193, B:82:0x019a), top: B:102:0x0170 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x0191  */
        /* JADX WARN: Code duplicated, block: B:80:0x0197  */
        /* JADX WARN: Code duplicated, block: B:81:0x0199  */
        /* JADX WARN: Code duplicated, block: B:90:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:92:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:97:0x01da  */
        /* JADX WARN: Code duplicated, block: B:99:0x01ed  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            AAnYcst aAnYcst;
            ArrayList arrayList;
            AAnYcst aAnYcstSgXstV;
            String str2;
            Object objIvfTYNl;
            int i10;
            List listEmptyList;
            Object objIvfTYNl2;
            List list;
            int i11;
            List arrayList2;
            List listEszJ2B0a;
            AAnYcst aAnYcst2;
            List list2;
            List list3;
            boolean zELbhX59K;
            List mutableList;
            boolean z10;
            List arrayList3;
            DiscoverySearchProvider discoverySearchProvider;
            List arrayList4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i12 = this.label;
            try {
                try {
                    try {
                        if (i12 != 0) {
                            if (i12 == 1) {
                                AAnYcst aAnYcst3 = (AAnYcst) this.L$1;
                                str = (String) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                aAnYcstSgXstV = aAnYcst3;
                                objIvfTYNl = obj;
                            } else {
                                if (i12 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i11 = this.I$0;
                                list = (List) this.L$3;
                                List list4 = (List) this.L$2;
                                aAnYcst = (AAnYcst) this.L$1;
                                str = (String) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                listEmptyList = list4;
                                objIvfTYNl2 = obj;
                            }
                            arrayList4 = (List) objIvfTYNl2;
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            i10 = i11;
                            arrayList2 = arrayList4;
                            arrayList3 = arrayList2;
                            discoverySearchProvider = this.this$0;
                            if (arrayList3.isEmpty()) {
                                arrayList3 = new ArrayList();
                                if (aAnYcst == AAnYcst.NUMERIC && str.length() < 10) {
                                    arrayList3.add(discoverySearchProvider.eTQUrp());
                                }
                            }
                            listEszJ2B0a = arrayList3;
                            list2 = list;
                            aAnYcst2 = aAnYcst;
                            list3 = listEszJ2B0a;
                            List list5 = listEmptyList;
                            zELbhX59K = VX4rr.eLbhX59K(this.this$0.eszJ2B0a);
                            if (zELbhX59K) {
                                mutableList = list3;
                            } else {
                                mutableList = CollectionsKt.toMutableList((Collection) list3);
                                mutableList.add(this.this$0.gA0EO());
                            }
                            DiscoverySearchProvider discoverySearchProvider2 = this.this$0;
                            if (i10 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            this.this$0.eLbhX59K.aXYSYCVY(mutableList, discoverySearchProvider2.sVizei(aAnYcst2, zELbhX59K, z10, list2, list5, list3));
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                        QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                        String strELbhX59K = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a.eLbhX59K(this.$query);
                        aAnYcstSgXstV = this.this$0.sgXstV(strELbhX59K);
                        try {
                            str2 = strELbhX59K;
                            try {
                                ZTkvew3 zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new LNd998w(this.this$0, strELbhX59K, this.$recentCustomTypes, this.$recentLimit, null), 3, null);
                                ZTkvew3 zTkvew3AXYSYCVY2 = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(this.this$0, str2, this.$contactLimit, null), 3, null);
                                long j10 = this.$localResultTimeout;
                                RFQ3AA8 rfq3aa8 = new RFQ3AA8(zTkvew3AXYSYCVY, zTkvew3AXYSYCVY2, null);
                                this.L$0 = str2;
                                this.L$1 = aAnYcstSgXstV;
                                this.label = 1;
                                objIvfTYNl = PxxW8Q1.ivfTYNl(j10, rfq3aa8, this);
                                if (objIvfTYNl != coroutine_suspended) {
                                    str = str2;
                                }
                                return coroutine_suspended;
                            } catch (Exception e10) {
                                e = e10;
                                aAnYcst = aAnYcstSgXstV;
                                str = str2;
                                if (e instanceof CancellationException) {
                                    e.toString();
                                } else {
                                    e.toString();
                                    arrayList = new ArrayList();
                                    if (aAnYcst == AAnYcst.NUMERIC) {
                                        arrayList.add(this.this$0.eTQUrp());
                                    }
                                    if (!VX4rr.eLbhX59K(this.this$0.eszJ2B0a)) {
                                        arrayList.add(this.this$0.gA0EO());
                                    }
                                    this.this$0.eLbhX59K.aXYSYCVY(arrayList, null);
                                }
                                return Unit.INSTANCE;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            str2 = strELbhX59K;
                        }
                        zELbhX59K = VX4rr.eLbhX59K(this.this$0.eszJ2B0a);
                        if (zELbhX59K) {
                            mutableList = CollectionsKt.toMutableList((Collection) list3);
                            mutableList.add(this.this$0.gA0EO());
                        } else {
                            mutableList = list3;
                        }
                        DiscoverySearchProvider discoverySearchProvider3 = this.this$0;
                        if (i10 != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.this$0.eLbhX59K.aXYSYCVY(mutableList, discoverySearchProvider3.sVizei(aAnYcst2, zELbhX59K, z10, list2, list5, list3));
                    } catch (Exception e12) {
                        e = e12;
                        aAnYcst = aAnYcst2;
                        if (e instanceof CancellationException) {
                            e.toString();
                            arrayList = new ArrayList();
                            if (aAnYcst == AAnYcst.NUMERIC && str.length() < 10) {
                                arrayList.add(this.this$0.eTQUrp());
                            }
                            if (!VX4rr.eLbhX59K(this.this$0.eszJ2B0a)) {
                                arrayList.add(this.this$0.gA0EO());
                            }
                            this.this$0.eLbhX59K.aXYSYCVY(arrayList, null);
                        } else {
                            e.toString();
                        }
                    }
                    Pair pair = (Pair) objIvfTYNl;
                    i10 = pair == null ? 1 : 0;
                    listEmptyList = pair != null ? (List) pair.getFirst() : null;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List listEmptyList2 = pair != null ? (List) pair.getSecond() : null;
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    Object n1vNRFSd = i10 != 0 ? net.one97.paytm.pd.search.XbU7b.eszJ2B0a : new net.one97.paytm.pd.search.N1vNRFSd(CollectionsKt.plus((Collection) listEmptyList, (Iterable) listEmptyList2));
                    if ((n1vNRFSd instanceof net.one97.paytm.pd.search.N1vNRFSd) && !((net.one97.paytm.pd.search.N1vNRFSd) n1vNRFSd).eszJ2B0a().isEmpty()) {
                        listEszJ2B0a = ((net.one97.paytm.pd.search.N1vNRFSd) n1vNRFSd).eszJ2B0a();
                        aAnYcst2 = aAnYcstSgXstV;
                        list2 = listEmptyList2;
                    } else {
                        if (!(n1vNRFSd instanceof net.one97.paytm.pd.search.XbU7b) && this.this$0.z3luKc()) {
                            long jMK94T = this.this$0.mK94T();
                            AAnYcst aAnYcst4 = new AAnYcst(aAnYcstSgXstV, this.this$0, str, null);
                            this.L$0 = str;
                            this.L$1 = aAnYcstSgXstV;
                            this.L$2 = listEmptyList;
                            this.L$3 = listEmptyList2;
                            this.I$0 = i10;
                            this.label = 2;
                            objIvfTYNl2 = PxxW8Q1.ivfTYNl(jMK94T, aAnYcst4, this);
                            if (objIvfTYNl2 != coroutine_suspended) {
                                List list6 = listEmptyList2;
                                aAnYcst = aAnYcstSgXstV;
                                list = list6;
                                i11 = i10;
                                arrayList4 = (List) objIvfTYNl2;
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                i10 = i11;
                                arrayList2 = arrayList4;
                                arrayList3 = arrayList2;
                                discoverySearchProvider = this.this$0;
                                if (arrayList3.isEmpty()) {
                                    arrayList3 = new ArrayList();
                                    if (aAnYcst == AAnYcst.NUMERIC) {
                                        arrayList3.add(discoverySearchProvider.eTQUrp());
                                    }
                                }
                                listEszJ2B0a = arrayList3;
                                list2 = list;
                                aAnYcst2 = aAnYcst;
                            }
                            return coroutine_suspended;
                        }
                        arrayList2 = new ArrayList();
                        List list7 = listEmptyList2;
                        aAnYcst = aAnYcstSgXstV;
                        list = list7;
                        arrayList3 = arrayList2;
                        discoverySearchProvider = this.this$0;
                        if (arrayList3.isEmpty()) {
                            arrayList3 = new ArrayList();
                            if (aAnYcst == AAnYcst.NUMERIC) {
                                arrayList3.add(discoverySearchProvider.eTQUrp());
                            }
                        }
                        listEszJ2B0a = arrayList3;
                        list2 = list;
                        aAnYcst2 = aAnYcst;
                    }
                    list3 = listEszJ2B0a;
                    List list8 = listEmptyList;
                } catch (Exception e13) {
                    e = e13;
                    aAnYcst = aAnYcstSgXstV;
                    if (e instanceof CancellationException) {
                        e.toString();
                        arrayList = new ArrayList();
                        if (aAnYcst == AAnYcst.NUMERIC) {
                            arrayList.add(this.this$0.eTQUrp());
                        }
                        if (!VX4rr.eLbhX59K(this.this$0.eszJ2B0a)) {
                            arrayList.add(this.this$0.gA0EO());
                        }
                        this.this$0.eLbhX59K.aXYSYCVY(arrayList, null);
                    } else {
                        e.toString();
                    }
                    return Unit.INSTANCE;
                }
            } catch (Exception e14) {
                e = e14;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = DiscoverySearchProvider.this.new XbU7b(this.$query, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DiscoverySearchProvider discoverySearchProvider = DiscoverySearchProvider.this;
                    String str = this.$query;
                    Result.Companion companion = Result.INSTANCE;
                    com.paytm.android.pd.common.usecases.MY3jR mY3jR = discoverySearchProvider.oZ7qYn;
                    String name = discoverySearchProvider.aXYSYCVY.getName();
                    if (name == null) {
                        name = "DiscoverySearchProvider";
                    }
                    this.label = 1;
                    obj = mY3jR.eszJ2B0a(str, name, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM429constructorimpl = Result.m429constructorimpl((com.paytm.android.pd.common.usecases.W7Cnq5) obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                return null;
            }
            return objM429constructorimpl;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.common.usecases.W7Cnq5> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public DiscoverySearchProvider(Context context, MPCChatSourceTracker sourceTracker, net.one97.paytm.pd.search.MY3jR callBack, PDCommunicatorImpl communicator, ChatDeepLinkHandler chatDeeplinkHandler, com.paytm.android.chat.RFQ3AA8 chatContentProvider, net.one97.paytm.pd.search.W7Cnq5 helper, com.paytm.android.pd.common.usecases.MY3jR fetchMapperUseCase, p311k4.MY3jR mapperDataUseCase, com.paytm.android.pd.common.usecases.LNd998w fetchVpaUseCase, com.paytm.android.pd.common.usecases.GU39Hcg previewTextUseCase, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(chatDeeplinkHandler, "chatDeeplinkHandler");
        Intrinsics.checkNotNullParameter(chatContentProvider, "chatContentProvider");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(fetchMapperUseCase, "fetchMapperUseCase");
        Intrinsics.checkNotNullParameter(mapperDataUseCase, "mapperDataUseCase");
        Intrinsics.checkNotNullParameter(fetchVpaUseCase, "fetchVpaUseCase");
        Intrinsics.checkNotNullParameter(previewTextUseCase, "previewTextUseCase");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = context;
        this.aXYSYCVY = sourceTracker;
        this.eLbhX59K = callBack;
        this.zDWsfFRp = communicator;
        this.ivfTYNl = chatDeeplinkHandler;
        this.osx7Pl0E = chatContentProvider;
        this.dUI84 = helper;
        this.oZ7qYn = fetchMapperUseCase;
        this.rjljd6i = mapperDataUseCase;
        this.zPJpxWz = fetchVpaUseCase;
        this.qLLw0g = previewTextUseCase;
        this.q1ORKN = ioDispatcher;
        this.uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pd.search.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(DiscoverySearchProvider.sMxPLer(this.njNibPNp));
            }
        });
        this.uYRSwDm = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pd.search.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DiscoverySearchProvider.egsKh(this.njNibPNp));
            }
        });
        this.yxejkub = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pd.search.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DiscoverySearchProvider.ydGaB1bU(this.njNibPNp);
            }
        });
    }

    public static final boolean egsKh(DiscoverySearchProvider discoverySearchProvider) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(discoverySearchProvider.zDWsfFRp.rrOpSI("dsApiEnabled", true)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        Boolean bool = (Boolean) objM429constructorimpl;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public static final long sMxPLer(DiscoverySearchProvider discoverySearchProvider) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Long.valueOf(discoverySearchProvider.zDWsfFRp.ydGaB1bU("dsApiTimeout", SprintConfig.DEFAULT_CACHE_TIMEOUT)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        Long l10 = (Long) objM429constructorimpl;
        return l10 != null ? l10.longValue() : SprintConfig.DEFAULT_CACHE_TIMEOUT;
    }

    public static final List ydGaB1bU(DiscoverySearchProvider discoverySearchProvider) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strHtsFy = discoverySearchProvider.zDWsfFRp.htsFy("dsCustomType", null);
            if (strHtsFy == null || StringsKt.isBlank(strHtsFy)) {
                throw new Exception("No custom types found");
            }
            objM429constructorimpl = Result.m429constructorimpl((List) new Gson().fromJson(strHtsFy, new TypeToken<List<? extends String>>() { // from class: net.one97.paytm.pd.search.DiscoverySearchProvider$recentCustomTypesConfig$2$1$listType$1
            }.getType()));
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{ChannelCustomType.Types.P2P.USER, ChannelCustomType.Types.P2P.MERCHANT, ChannelCustomType.Types.P2C.STORE, ChannelCustomType.Types.P2C.VPA, ChannelCustomType.Types.P2C.VPAM, ChannelCustomType.Types.P2BK.BANK, "p2c::self_transfer"});
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = listListOf;
            }
            return (List) objM429constructorimpl;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final String aNB31q(LastMessage lastMessage) {
        if (lastMessage instanceof LastMessage.PaymentMessage) {
            return nyeBEo(((LastMessage.PaymentMessage) lastMessage).getPrefixIcon());
        }
        if (!(lastMessage instanceof LastMessage.OtherMessage)) {
            throw new NoWhenBranchMatchedException();
        }
        LastMessage.OtherMessage otherMessage = (LastMessage.OtherMessage) lastMessage;
        if (StringsKt.equals(otherMessage.getMessageType(), "text", true)) {
            return p497q7.LNd998w.e13FQ6().booleanValue() ? "https://assetscdn1.paytm.com/images/wap/production/20241115/1731674602561.png" : "https://assetscdn1.paytm.com/images/catalog/view_item/2946542/1731656336133.png";
        }
        return nyeBEo(otherMessage.getPrefixIcon());
    }

    public final Item bzHsCEa(p250i4.RFQ3AA8 rfq3aa8, String str) {
        String strEszJ2B0a;
        Item item = new Item();
        item.setmId("88883103");
        item.setmName(rfq3aa8.getTitle());
        item.setmTitle(rfq3aa8.getSubText());
        String title = rfq3aa8.getTitle();
        if (title == null || (strEszJ2B0a = Yc.W7Cnq5.eszJ2B0a(title)) == null) {
            strEszJ2B0a = "#56CCDE";
        }
        item.setImageBgColor(strEszJ2B0a);
        item.setNameIntial(p497q7.Lx1jI.yeAakhkZ(rfq3aa8.getTitle()));
        String string = this.eszJ2B0a.getString(R.string.ds_pay);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        item.setCta(c1pvtY(string));
        String vpa = rfq3aa8.getVpa();
        String name = this.aXYSYCVY.getName();
        if (name == null) {
            name = "DiscoverySearchProvider";
        }
        item.setUrl("paytmmp://chat?featuretype=start_chat&userType=VPA&vpa=" + vpa + "&txnCategory=VPA2VPA&source=" + name + "&profileRefID=" + str);
        return item;
    }

    public final ItemCTA c1pvtY(String str) {
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        boolean zBooleanValue = boolAkPTh9t.booleanValue();
        return new ItemCTA(str, null, null, zBooleanValue ? "#313B45" : "#D8E7F7", zBooleanValue ? "#383C40" : "#ECF2F8", null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ceTXybVl(String str, Continuation continuation) {
        LNd998w lNd998w;
        DiscoverySearchProvider discoverySearchProvider;
        List<ContactDetail> listEszJ2B0a;
        Item itemYiLiUsMh;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objMyMyVU = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objMyMyVU);
            lNd998w.L$0 = this;
            lNd998w.L$1 = str;
            lNd998w.label = 1;
            objMyMyVU = myMyVU(str, lNd998w);
            if (objMyMyVU == coroutine_suspended) {
                return coroutine_suspended;
            }
            discoverySearchProvider = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) lNd998w.L$1;
            discoverySearchProvider = (DiscoverySearchProvider) lNd998w.L$0;
            ResultKt.throwOnFailure(objMyMyVU);
        }
        com.paytm.android.pd.common.usecases.W7Cnq5 w7Cnq5 = (com.paytm.android.pd.common.usecases.W7Cnq5) objMyMyVU;
        if (!(w7Cnq5 instanceof com.paytm.android.pd.common.usecases.W7Cnq5.AAnYcst)) {
            return w7Cnq5 instanceof com.paytm.android.pd.common.usecases.W7Cnq5.MY3jR ? discoverySearchProvider.d3penA(str, ReceiverUserState.INVITE) : discoverySearchProvider.d3penA(str, null);
        }
        com.paytm.android.pd.tomobile.entity.GU39Hcg gU39HcgEszJ2B0a = discoverySearchProvider.rjljd6i.eszJ2B0a(str, ((com.paytm.android.pd.common.usecases.W7Cnq5.AAnYcst) w7Cnq5).eszJ2B0a());
        if (gU39HcgEszJ2B0a == null || (listEszJ2B0a = gU39HcgEszJ2B0a.eszJ2B0a()) == null) {
            return discoverySearchProvider.d3penA(str, null);
        }
        ArrayList arrayList = new ArrayList();
        for (ContactDetail contactDetail : listEszJ2B0a) {
            if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{p219h4.RFQ3AA8.TYPE_PERSON, "MERCHANT"}), contactDetail.getReceiverType())) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ChatDeepLinkHandler.ivfTYNl(string, discoverySearchProvider.wtGiK9b(str, contactDetail));
                itemYiLiUsMh = discoverySearchProvider.yiLiUsMh(contactDetail, string);
            } else {
                itemYiLiUsMh = null;
            }
            if (itemYiLiUsMh != null) {
                arrayList.add(itemYiLiUsMh);
            }
        }
        return arrayList;
    }

    public final List d3penA(String str, ReceiverUserState receiverUserState) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, str, 0, null, null, null, null, 4031, null);
        contactDetail.setEnteredMobileNo(Boolean.TRUE);
        contactDetail.setReceiverUserState(receiverUserState);
        contactDetail.setInputStringCheck(str);
        ChatDeepLinkHandler.ivfTYNl(string, wtGiK9b(str, contactDetail));
        return CollectionsKt.arrayListOf(jdF33N(str, string));
    }

    public final String eImdmIyv(MPCChatChannel mPCChatChannel, String str) throws IOException {
        String string;
        String string2 = StringsKt.trim((CharSequence) str).toString();
        if (string2.length() < 8) {
            return null;
        }
        ChatPayeeUser chatPayeeUser = mPCChatChannel.userPaymentInfo;
        VpaChatPayeeUser vpaChatPayeeUser = chatPayeeUser instanceof VpaChatPayeeUser ? (VpaChatPayeeUser) chatPayeeUser : null;
        String vpa = vpaChatPayeeUser != null ? vpaChatPayeeUser.getVpa() : null;
        if (vpa != null && !StringsKt.isBlank(vpa) && StringsKt.equals(string2, vpa, true)) {
            return vpa;
        }
        String str2 = mPCChatChannel.phoneNumber;
        if (str2 != null) {
            StringBuilder sb2 = new StringBuilder();
            int length = str2.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str2.charAt(i10);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            string = sb2.toString();
        } else {
            string = null;
        }
        StringBuilder sb3 = new StringBuilder();
        int length2 = string2.length();
        for (int i11 = 0; i11 < length2; i11++) {
            char cCharAt2 = string2.charAt(i11);
            if (Character.isDigit(cCharAt2)) {
                sb3.append(cCharAt2);
            }
        }
        String string3 = sb3.toString();
        if (string == null || StringsKt.isBlank(string) || string.length() < 10 || !Intrinsics.areEqual(string3, string)) {
            return null;
        }
        return mPCChatChannel.phoneNumber;
    }

    public final Item eTQUrp() {
        Item item = new Item();
        item.setmId("3212");
        item.setmName(this.eszJ2B0a.getString(R.string.ds_mapper_nudge_title));
        item.setmTitle(this.eszJ2B0a.getString(R.string.ds_mapper_nudge_desc));
        if (p497q7.LNd998w.e13FQ6().booleanValue()) {
            item.setmImageUrl("https://assetscdn1.paytm.com/images/catalog/view_item/2946542/1731674128832.png");
            return item;
        }
        item.setmImageUrl("https://assetscdn1.paytm.com/images/catalog/view_item/2914740/1730097782743.png");
        return item;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f4bPf(String str, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        DiscoverySearchProvider discoverySearchProvider;
        String strEszJ2B0a;
        String str2 = str;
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
        Object objKOOHmYh = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objKOOHmYh);
            n1vNRFSd.L$0 = this;
            n1vNRFSd.L$1 = str2;
            n1vNRFSd.label = 1;
            objKOOHmYh = kOOHmYh(str2, n1vNRFSd);
            if (objKOOHmYh == coroutine_suspended) {
                return coroutine_suspended;
            }
            discoverySearchProvider = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) n1vNRFSd.L$1;
            discoverySearchProvider = (DiscoverySearchProvider) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(objKOOHmYh);
        }
        p250i4.AAnYcst aAnYcst = (p250i4.AAnYcst) objKOOHmYh;
        if (aAnYcst == null) {
            return new ArrayList();
        }
        List<p250i4.RFQ3AA8> receiverVpaResponse = aAnYcst.getReceiverVpaResponse();
        if (receiverVpaResponse == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (p250i4.RFQ3AA8 rfq3aa8 : receiverVpaResponse) {
            Item itemBzHsCEa = null;
            strGA0EO = null;
            String strGA0EO = null;
            if (rfq3aa8 != null) {
                ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
                contactDetail.setVpa(rfq3aa8.getVpa());
                contactDetail.setIfsc(rfq3aa8.getIfsc());
                contactDetail.setDisplayName(rfq3aa8.getTitle());
                String ifsc = rfq3aa8.getIfsc();
                if (ifsc != null && !StringsKt.isBlank(ifsc)) {
                    PDCommunicatorImpl pDCommunicatorImpl = discoverySearchProvider.zDWsfFRp;
                    String ifsc2 = rfq3aa8.getIfsc();
                    if (ifsc2 == null) {
                        ifsc2 = "";
                    }
                    strGA0EO = Bv3FS.gA0EO(pDCommunicatorImpl.ixFdeR(ifsc2));
                }
                contactDetail.setInstrumentImageUrl(strGA0EO);
                String title = rfq3aa8.getTitle();
                if (title == null || (strEszJ2B0a = Yc.W7Cnq5.eszJ2B0a(title)) == null) {
                    strEszJ2B0a = "#56CCDE";
                }
                contactDetail.setDisplayProfileHex(strEszJ2B0a);
                contactDetail.setSubText2(rfq3aa8.getSubText());
                contactDetail.setCustomerId(rfq3aa8.getCustId());
                contactDetail.setInputStringCheck(str2);
                contactDetail.setReceiverItem(Boxing.boxBoolean(true));
                Unit unit = Unit.INSTANCE;
                net.one97.paytm.pd.search.GU39Hcg gU39HcgWtGiK9b = discoverySearchProvider.wtGiK9b(str2, contactDetail);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ChatDeepLinkHandler.ivfTYNl(string, gU39HcgWtGiK9b);
                itemBzHsCEa = discoverySearchProvider.bzHsCEa(rfq3aa8, string);
            }
            if (itemBzHsCEa != null) {
                arrayList.add(itemBzHsCEa);
            }
        }
        return arrayList;
    }

    public final String fIz14cTt(LastMessage lastMessage) {
        return (String) this.qLLw0g.eszJ2B0a(lastMessage, true).getFirst();
    }

    public final List fk0tr() {
        return (List) this.yxejkub.getValue();
    }

    public final Item gA0EO() {
        Item item = new Item();
        item.setmId("3211");
        item.setmName(this.eszJ2B0a.getString(R.string.ds_no_contact_permission_title));
        item.setmTitle(this.eszJ2B0a.getString(R.string.ds_no_contact_permission_desc));
        item.setmImageUrl("https://assetscdn1.paytm.com/images/catalog/view_item/2914740/1730097782742.png");
        String string = this.eszJ2B0a.getString(R.string.ds_no_contact_permission_allow);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        item.setCta(c1pvtY(string));
        item.setUrl("paytmmp://invoke?func=requestPermissions&permissions=android.permission.READ_CONTACTS&consent=&vertical=Search&screen=Search%20Screen&eventCategory=home_search_screen");
        return item;
    }

    public final Item gOqrBax(ContactModel contactModel) {
        String sanitisedNumber = contactModel.getSanitisedNumber();
        if (sanitisedNumber == null || StringsKt.isBlank(sanitisedNumber)) {
            return null;
        }
        Item item = new Item();
        item.setmSource("coms");
        item.setmId(sanitisedNumber);
        item.setImageBgColor(contactModel.getNameBgColor());
        item.setmImageUrl(contactModel.getPhotoUri());
        item.setmName(contactModel.getName());
        item.setmTitle(contactModel.getPhone());
        item.setNameIntial(contactModel.getInitials());
        item.setItemSubtitle(this.eszJ2B0a.getString(R.string.ds_in_your_contact));
        item.setmAltImageUrl("https://assetscdn1.paytm.com/images/catalog/view_item/2914740/1730097889079.png");
        item.setUrl(ChatDeepLinkHandler.mTWLV(ChatDeepLinkHandler.eszJ2B0a, contactModel.getName(), sanitisedNumber, this.aXYSYCVY, null, 8, null));
        String string = this.eszJ2B0a.getString(R.string.ds_pay);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        item.setCta(c1pvtY(string));
        return item;
    }

    public final Object hOK23P5(String str, List list, int i10, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.q1ORKN, new GU39Hcg(list, str, i10, null), continuation);
    }

    public final Item jNLC3lHE(MPCChatChannel mPCChatChannel, String str) throws IOException {
        String str2;
        Pair pairELbhX59K = Yc.W7Cnq5.eLbhX59K(mPCChatChannel.channelName);
        String strEImdmIyv = eImdmIyv(mPCChatChannel, str);
        if (strEImdmIyv == null || (str2 = mPCChatChannel.subtitle) == null || !StringsKt.contains$default((CharSequence) str2, '*', false, 2, (Object) null)) {
            strEImdmIyv = null;
        } else {
            String str3 = mPCChatChannel.subtitle;
            if (str3 == null) {
                str3 = "";
            }
            if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str3).toString(), "+91", false, 2, (Object) null)) {
                strEImdmIyv = "+91 " + strEImdmIyv;
            }
        }
        Item item = new Item();
        item.setmSource("chat");
        item.setmId(String.valueOf(mPCChatChannel.uniqueId));
        item.setImageBgColor((String) pairELbhX59K.getFirst());
        item.setmImageUrl(mPCChatChannel.channelImageUrl);
        item.setmName(mPCChatChannel.channelName);
        if (strEImdmIyv == null) {
            strEImdmIyv = mPCChatChannel.subtitle;
        }
        item.setmTitle(strEImdmIyv);
        item.setNameIntial(mPCChatChannel.getInitials());
        item.setUrl(ChatDeepLinkHandler.eszJ2B0a.uYRSwDm(mPCChatChannel.channelUrl, this.aXYSYCVY));
        LastMessage lastMessage = mPCChatChannel.lastMessage;
        if (lastMessage != null) {
            item.setItemSubtitle(fIz14cTt(lastMessage));
            item.setmAltImageUrl(aNB31q(lastMessage));
        }
        String string = this.eszJ2B0a.getString(R.string.ds_pay);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        item.setCta(c1pvtY(string));
        return item;
    }

    public final Item jdF33N(String str, String str2) {
        Item item = new Item();
        item.setmId("88883104");
        item.setmName(str);
        item.setmImageUrl("https://assetscdn1.paytm.com/images/catalog/view_item/2937131/1731054754235.png");
        item.setUrl(ChatDeepLinkHandler.eszJ2B0a.yxejkub(null, str, this.aXYSYCVY, str2));
        String string = this.eszJ2B0a.getString(R.string.ds_pay);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        item.setCta(c1pvtY(string));
        return item;
    }

    public final Object kOOHmYh(String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.q1ORKN, new HicDZW(str, null), continuation);
    }

    public final Object m7KrVcu(String str, List list, int i10, int i11, long j10, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.q1ORKN, new W7Cnq5(str, this, j10, list, i10, i11, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final long mK94T() {
        return ((Number) this.uTIfLNK0.getValue()).longValue();
    }

    public final Object myMyVU(String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.q1ORKN, new XbU7b(str, null), continuation);
    }

    public final String nyeBEo(int i10) {
        if (i10 == MPCPreviewDrawable.RUPEE.ordinal()) {
            return "https://assetscdn1.paytm.com/images/catalog/view_item/2914740/1730097844591.png";
        }
        if (i10 == MPCPreviewDrawable.FAIL.ordinal()) {
            return "https://assetscdn1.paytm.com/images/catalog/view_item/2915218/1730181145788.png";
        }
        if (i10 == MPCPreviewDrawable.CONTACT.ordinal()) {
            return "https://assetscdn1.paytm.com/images/catalog/view_item/2914740/1730097889079.png";
        }
        if (i10 == MPCPreviewDrawable.PENDING.ordinal()) {
            return "https://assetscdn1.paytm.com/images/catalog/view_item/2915218/1730181145789.png";
        }
        if (i10 == MPCPreviewDrawable.UPI_REQUESTED.ordinal()) {
            return "https://assetscdn1.paytm.com/images/catalog/view_item/2937131/1731050793724.png";
        }
        if (i10 == MPCPreviewDrawable.PHOTO.ordinal()) {
            return p497q7.LNd998w.e13FQ6().booleanValue() ? "https://assetscdn1.paytm.com/images/wap/production/20241115/1731674599642.png" : "https://assetscdn1.paytm.com/images/catalog/view_item/2937131/1731050833866.png";
        }
        if (i10 == MPCPreviewDrawable.AUDIO.ordinal()) {
            return p497q7.LNd998w.e13FQ6().booleanValue() ? "https://assetscdn1.paytm.com/images/wap/production/20241115/1731674601332.png" : "https://assetscdn1.paytm.com/images/catalog/view_item/2937131/1731050867515.png";
        }
        if (i10 == MPCPreviewDrawable.FILE.ordinal()) {
            return p497q7.LNd998w.e13FQ6().booleanValue() ? "https://assetscdn1.paytm.com/images/wap/production/20241115/1731674599642.png" : "https://assetscdn1.paytm.com/images/catalog/view_item/2937131/1731050833865.png";
        }
        if (i10 == MPCPreviewDrawable.LOCAL.ordinal()) {
            return p497q7.LNd998w.e13FQ6().booleanValue() ? "https://assetscdn1.paytm.com/images/wap/production/20241115/1731674601802.png" : "https://assetscdn1.paytm.com/images/catalog/view_item/2937131/1731050867516.png";
        }
        return null;
    }

    public final Object rrOpSI(String str, int i10, Continuation continuation) {
        return this.dUI84.eszJ2B0a(str, i10, this.aXYSYCVY, continuation);
    }

    public final net.one97.paytm.searchv2.model.AAnYcst sVizei(AAnYcst aAnYcst, boolean z10, boolean z11, List list, List list2, List list3) {
        if (aAnYcst != AAnYcst.PHONE_NUMBER || !z10 || z11) {
            return null;
        }
        if (!list.isEmpty()) {
            return net.one97.paytm.searchv2.model.AAnYcst.InYourContactList;
        }
        if (list2.isEmpty() && !list3.isEmpty()) {
            List list4 = list3;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    String str = ((Item) it2.next()).getmId();
                    if (Intrinsics.areEqual(str, "88883104") || Intrinsics.areEqual(str, "88883101") || Intrinsics.areEqual(str, "88883102")) {
                        return net.one97.paytm.searchv2.model.AAnYcst.NotInYourContactList;
                    }
                }
            }
        }
        return null;
    }

    public final AAnYcst sgXstV(String str) {
        com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
        if (hicDZW.uYRSwDm(str)) {
            return AAnYcst.PHONE_NUMBER;
        }
        if (hicDZW.uTIfLNK0(str)) {
            return AAnYcst.NUMERIC;
        }
        return hicDZW.yxejkub(str) ? AAnYcst.VPA : AAnYcst.ALPHA_NUMERIC;
    }

    public final net.one97.paytm.pd.search.GU39Hcg wtGiK9b(String str, ContactDetail contactDetail) {
        VVpVRy vVpVRy;
        net.one97.paytm.moneytransfer.eas.model.ContactDetail contactDetailK85yoboL = this.zDWsfFRp.k85yoboL(contactDetail);
        String customerId = contactDetail.getCustomerId();
        if (customerId == null || StringsKt.isBlank(customerId) || !StringsKt.equals(p219h4.RFQ3AA8.TYPE_PERSON, contactDetail.getReceiverType(), true)) {
            String merchantId = contactDetail.getMerchantId();
            if (merchantId == null || StringsKt.isBlank(merchantId) || !StringsKt.equals("MERCHANT", contactDetail.getReceiverType(), true)) {
                String vpa = contactDetail.getVpa();
                if (vpa == null || StringsKt.isBlank(vpa)) {
                    String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
                    vVpVRy = (primaryPhoneNumber == null || StringsKt.isBlank(primaryPhoneNumber)) ? null : VVpVRy.MOBILE_NUMBER;
                } else {
                    vVpVRy = VVpVRy.VPA;
                }
            } else {
                vVpVRy = VVpVRy.MID;
            }
        } else {
            vVpVRy = VVpVRy.CUSTOMER_ID;
        }
        return new net.one97.paytm.pd.search.GU39Hcg(contactDetailK85yoboL, vVpVRy, vVpVRy == VVpVRy.VPA, com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a.uYRSwDm(str) ? Boolean.TRUE : null, this.aXYSYCVY, false);
    }

    public final Item yiLiUsMh(ContactDetail contactDetail, String str) {
        Item item = new Item();
        item.setmName(contactDetail.getDisplayName());
        item.setmTitle(contactDetail.getContactDisplayDetail());
        item.setItemSubtitle(contactDetail.getSubText2());
        item.setImageBgColor(contactDetail.getDisplayProfileHex());
        item.setNameIntial(p497q7.Lx1jI.yeAakhkZ(contactDetail.getDisplayName()));
        ReceiverUserState receiverUserState = contactDetail.getReceiverUserState();
        int i10 = receiverUserState == null ? -1 : RFQ3AA8.eszJ2B0a[receiverUserState.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            item.setmAltImageUrl(null);
        } else {
            String subText2 = contactDetail.getSubText2();
            if (subText2 != null && !StringsKt.isBlank(subText2)) {
                item.setmAltImageUrl("https://assetscdn1.paytm.com/images/catalog/view_item/2914740/1730097844590.png");
            }
        }
        String displayImageUrl = contactDetail.getDisplayImageUrl();
        if ((displayImageUrl == null || StringsKt.isBlank(displayImageUrl)) && !Qf.MY3jR.zDWsfFRp(contactDetail.getDisplayName())) {
            item.setmImageUrl("https://assetscdn1.paytm.com/images/catalog/view_item/2937131/1731054754235.png");
        } else {
            item.setmImageUrl(contactDetail.getDisplayImageUrl());
        }
        String string = this.eszJ2B0a.getString(R.string.ds_pay);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        item.setCta(c1pvtY(string));
        if (!StringsKt.equals(p219h4.RFQ3AA8.TYPE_PERSON, contactDetail.getReceiverType(), true)) {
            if (StringsKt.equals("MERCHANT", contactDetail.getReceiverType(), true)) {
                item.setmId("88883102");
                String merchantId = contactDetail.getMerchantId();
                String displayName = contactDetail.getDisplayName();
                String name = this.aXYSYCVY.getName();
                item.setUrl("paytmmp://chat?featuretype=start_chat&userType=MERCHANT&mid=" + merchantId + "&name=" + displayName + "&source=" + (name != null ? name : "DiscoverySearchProvider") + "&profileRefID=" + str);
            }
            return item;
        }
        item.setmId("88883101");
        String customerId = contactDetail.getCustomerId();
        String displayName2 = contactDetail.getDisplayName();
        String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
        String name2 = this.aXYSYCVY.getName();
        item.setUrl("paytmmp://chat?featuretype=start_chat&userType=CUSTOMER&custId=" + customerId + "&custName=" + displayName2 + "&custPhone=" + primaryPhoneNumber + "&source=" + (name2 != null ? name2 : "DiscoverySearchProvider") + "&profileRefID=" + str);
        return item;
    }

    public final boolean z3luKc() {
        return ((Boolean) this.uYRSwDm.getValue()).booleanValue();
    }

    public /* synthetic */ DiscoverySearchProvider(Context context, MPCChatSourceTracker mPCChatSourceTracker, net.one97.paytm.pd.search.MY3jR mY3jR, PDCommunicatorImpl pDCommunicatorImpl, ChatDeepLinkHandler chatDeepLinkHandler, com.paytm.android.chat.RFQ3AA8 rfq3aa8, net.one97.paytm.pd.search.W7Cnq5 w7Cnq5, com.paytm.android.pd.common.usecases.MY3jR mY3jR2, p311k4.MY3jR mY3jR3, com.paytm.android.pd.common.usecases.LNd998w lNd998w, com.paytm.android.pd.common.usecases.GU39Hcg gU39Hcg, UjGBKKw ujGBKKw, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mPCChatSourceTracker, mY3jR, pDCommunicatorImpl, chatDeepLinkHandler, rfq3aa8, w7Cnq5, mY3jR2, mY3jR3, lNd998w, gU39Hcg, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? Q5YIo.aXYSYCVY() : ujGBKKw);
    }
}
