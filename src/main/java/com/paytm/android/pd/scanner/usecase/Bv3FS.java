package com.paytm.android.pd.scanner.usecase;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChatQueryResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Bv3FS implements Lx1jI {
    public final String aXYSYCVY;
    public final O3.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ Bv3FS vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ Bv3FS vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.pd.scanner.usecase.Bv3FS$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1091MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1091MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Bv3FS bv3FS) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = bv3FS;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1091MY3jR c1091MY3jR;
                if (continuation instanceof C1091MY3jR) {
                    c1091MY3jR = (C1091MY3jR) continuation;
                    int i10 = c1091MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1091MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1091MY3jR = new C1091MY3jR(continuation);
                    }
                } else {
                    c1091MY3jR = new C1091MY3jR(continuation);
                }
                Object obj2 = c1091MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1091MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    ChatQueryResult.ChatChannels chatChannels = (ChatQueryResult.ChatChannels) obj;
                    String unused = this.vo5p9AUA.aXYSYCVY;
                    chatChannels.channels.size();
                    List<MPCChatChannel> list = chatChannels.channels;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(this.vo5p9AUA.zDWsfFRp((MPCChatChannel) it2.next()));
                    }
                    c1091MY3jR.label = 1;
                    if (jqavh.emit(arrayList, c1091MY3jR) == coroutine_suspended) {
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

        public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, Bv3FS bv3FS) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = bv3FS;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: com.paytm.android.pd.scanner.usecase.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1092MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.scanner.usecase.Bv3FS$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1093MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1093MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1092MY3jR.this.emit(null, this);
                }
            }

            public C1092MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1093MY3jR c1093MY3jR;
                if (continuation instanceof C1093MY3jR) {
                    c1093MY3jR = (C1093MY3jR) continuation;
                    int i10 = c1093MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1093MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1093MY3jR = new C1093MY3jR(continuation);
                    }
                } else {
                    c1093MY3jR = new C1093MY3jR(continuation);
                }
                Object obj2 = c1093MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1093MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    if (obj instanceof ChatQueryResult.ChatChannels) {
                        c1093MY3jR.label = 1;
                        if (jqavh.emit(obj, c1093MY3jR) == coroutine_suspended) {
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
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C1092MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public Bv3FS(O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = "GetRecentBubblesUseCaseImpl";
    }

    @Override // com.paytm.android.pd.scanner.usecase.Lx1jI
    public kotlinx.coroutines.flow.HicDZW eszJ2B0a(int i10) {
        return new AAnYcst(new MY3jR(ivfTYNl(this.eszJ2B0a, i10).aXYSYCVY()), this);
    }

    public final C3.LNd998w ivfTYNl(O3.RFQ3AA8 rfq3aa8, int i10) {
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
        ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
        builder.limit = i10;
        builder.shouldFetchLastMessage = false;
        builder.isFromChat = false;
        builder.shouldShowIndianCountryCode = false;
        Unit unit = Unit.INSTANCE;
        return rfq3aa8.asrpyB(verticalId, builder.build());
    }

    public final NUIvmoc zDWsfFRp(MPCChatChannel mPCChatChannel) {
        Pair pairELbhX59K = Yc.W7Cnq5.eLbhX59K(mPCChatChannel.channelName);
        return new NUIvmoc(mPCChatChannel.channelImageUrl, mPCChatChannel.getInitials(), (String) pairELbhX59K.getFirst(), (String) pairELbhX59K.getSecond());
    }
}
