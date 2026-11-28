package com.paytm.android.chat.data.repository;

import G2.VI3TfJlk;
import I2.UserInfoByIdsData;
import androidx.paging.ECK8f;
import com.paytm.android.chat.bean.BehaviourType;
import com.paytm.android.chat.bean.UserMetaData;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.bean.jsonbean.PinnedChannelRequest;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.data.db.room.ChannelUserPrimaryKeyPhoneHash;
import com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState;
import com.paytm.android.chat.data.models.messages.ChatMessageDataModel;
import com.paytm.android.chat.data.models.messages.Jg4Z0Io9;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.eventflux.model.RefreshSuggestionModel;
import p340l2.UpdateSplitRequest;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements com.paytm.android.chat.data.repository.RFQ3AA8 {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public final com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd aXYSYCVY;
    public com.paytm.android.chat.utils.coroutine.MY3jR dUI84;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8 eszJ2B0a;
    public final com.paytm.android.chat.usecase.messaging.MY3jR ivfTYNl;
    public final Set osx7Pl0E;
    public final com.paytm.android.chat.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.oG3PNj(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.zlPyDfl(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.pGHyP(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ List<VI3TfJlk> $users;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(List<VI3TfJlk> list, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$users = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new JQAVH(this.$users, continuation);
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
            LNd998w lNd998w = LNd998w.this;
            List<VI3TfJlk> list = this.$users;
            this.label = 1;
            Object objXAepMXB = lNd998w.xAepMXB(list, this);
            return objXAepMXB == coroutine_suspended ? coroutine_suspended : objXAepMXB;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C0949LNd998w implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.LNd998w$LNd998w$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.LNd998w$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0950MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C0950MY3jR(Continuation continuation) {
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
                C0950MY3jR c0950MY3jR;
                if (continuation instanceof C0950MY3jR) {
                    c0950MY3jR = (C0950MY3jR) continuation;
                    int i10 = c0950MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0950MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0950MY3jR = new C0950MY3jR(continuation);
                    }
                } else {
                    c0950MY3jR = new C0950MY3jR(continuation);
                }
                Object obj2 = c0950MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0950MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    if (obj instanceof Jg4Z0Io9) {
                        c0950MY3jR.label = 1;
                        if (jqavh.emit(obj, c0950MY3jR) == coroutine_suspended) {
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

        public C0949LNd998w(kotlinx.coroutines.flow.HicDZW hicDZW) {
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
    public static final class Lx1jI extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.xAepMXB(null, this);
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
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ LNd998w vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.LNd998w$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0951MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0951MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, LNd998w lNd998w) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = lNd998w;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0951MY3jR c0951MY3jR;
                if (continuation instanceof C0951MY3jR) {
                    c0951MY3jR = (C0951MY3jR) continuation;
                    int i10 = c0951MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0951MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0951MY3jR = new C0951MY3jR(continuation);
                    }
                } else {
                    c0951MY3jR = new C0951MY3jR(continuation);
                }
                Object obj2 = c0951MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0951MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    ChatMessageDataModel chatMessageDataModelConstructFromDatabaseEntry = ChatMessageDataModel.constructFromDatabaseEntry((p552s2.MY3jR) obj, Boxing.boxBoolean(false), this.vo5p9AUA.eLbhX59K.getUserId());
                    c0951MY3jR.label = 1;
                    if (jqavh.emit(chatMessageDataModelConstructFromDatabaseEntry, c0951MY3jR) == coroutine_suspended) {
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

        public N1vNRFSd(kotlinx.coroutines.flow.HicDZW hicDZW, LNd998w lNd998w) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = lNd998w;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.yRhi0ouT(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.jdF33N(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.rE2D9ww(null, this);
        }
    }

    public LNd998w(com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8 remoteDS, com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd localDS, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefUtil, com.paytm.android.chat.AAnYcst communicator, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase) {
        Intrinsics.checkNotNullParameter(remoteDS, "remoteDS");
        Intrinsics.checkNotNullParameter(localDS, "localDS");
        Intrinsics.checkNotNullParameter(sharedPrefUtil, "sharedPrefUtil");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        this.eszJ2B0a = remoteDS;
        this.aXYSYCVY = localDS;
        this.eLbhX59K = sharedPrefUtil;
        this.zDWsfFRp = communicator;
        this.ivfTYNl = daakRolloutUseCase;
        this.osx7Pl0E = new LinkedHashSet();
        this.dUI84 = new com.paytm.android.chat.utils.coroutine.MY3jR();
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object aB0u11(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, String str3, String str4, Continuation continuation) {
        return this.eszJ2B0a.zDWsfFRp(str, userFacing, str2, str3, str4, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW aNB31q() {
        return this.aXYSYCVY.aNB31q();
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object aXYSYCVY(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return this.eszJ2B0a.aXYSYCVY(str, userFacing, str2, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object ajI4U(String str, Continuation continuation) {
        return this.eszJ2B0a.eszJ2B0a(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.AAnYcst
    public Object akPTh9t(Continuation continuation) {
        Object objAkPTh9t = this.aXYSYCVY.akPTh9t(continuation);
        return objAkPTh9t == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAkPTh9t : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.MY3jR
    public Object asrpyB(Continuation continuation) {
        return this.aXYSYCVY.aB0u11(BehaviourType.GROUP, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object ax4dV(TxNotifyData txNotifyData, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.jAM6dcNA(null, txNotifyData, userFacing, str, null, null, null, false, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object bJd1xA(List list, Continuation continuation) {
        Object objPIeOLUO0 = this.aXYSYCVY.pIeOLUO0(list, MarkAsReadUpdateState.LOCAL, continuation);
        return objPIeOLUO0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPIeOLUO0 : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW baBvqf(U080F channel, String str) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this.aXYSYCVY.oFBLnx7(channel, str);
    }

    @Override // com.paytm.android.chat.data.repository.AAnYcst
    public Object bsO5Vo(Continuation continuation) {
        return this.aXYSYCVY.bsO5Vo(continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW bzHsCEa(String query, List channelCustomTypes, int i10, int i11, boolean z10, boolean z11, long j10, boolean z12, boolean z13, Map customTypeWithWeights, boolean z14) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(channelCustomTypes, "channelCustomTypes");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        return this.aXYSYCVY.bzHsCEa(query, channelCustomTypes, i10, i11, z10, z11, j10, z12, z13, customTypeWithWeights, z14);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object c1pvtY(String str, Continuation continuation) {
        return this.aXYSYCVY.c1pvtY(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW cNOKsX(List customTypes) {
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        return this.aXYSYCVY.yRhi0ouT(customTypes);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object cSo0B(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Map map, U080F u080f, Boolean bool, Continuation continuation) {
        return this.aXYSYCVY.pXVfQS(chatPayeeUser, chatPayeeUser2, u080f, map, bool, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object ceTXybVl(long j10, int i10, Continuation continuation) {
        Object objCeTXybVl = this.aXYSYCVY.ceTXybVl(j10, i10, continuation);
        return objCeTXybVl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCeTXybVl : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object cn2fu(List list, Continuation continuation) {
        Object objAsrpyB = this.aXYSYCVY.asrpyB(list, continuation);
        return objAsrpyB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAsrpyB : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object d3penA(long j10, boolean z10, Continuation continuation) {
        Object objD3penA = this.aXYSYCVY.d3penA(j10, z10, continuation);
        return objD3penA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD3penA : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object dUI84(PinnedChannelRequest pinnedChannelRequest, String str, Continuation continuation) {
        return this.eszJ2B0a.dUI84(pinnedChannelRequest, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object dhljW(long j10, boolean z10, Continuation continuation) {
        Object objDhljW = this.aXYSYCVY.dhljW(j10, z10, continuation);
        return objDhljW == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDhljW : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public ECK8f e13FQ6(String channelUrl, String dhash) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(dhash, "dhash");
        return this.aXYSYCVY.gbFHS2(channelUrl, dhash);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object eImdmIyv(String str, Continuation continuation) {
        return this.aXYSYCVY.eImdmIyv(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object eLbhX59K(String str, Continuation continuation) {
        return this.aXYSYCVY.eLbhX59K(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.AAnYcst
    public Object eTQUrp(String str, String str2, String str3, long j10, Continuation continuation) {
        Object objETQUrp = this.aXYSYCVY.eTQUrp(str, str2, str3, j10, continuation);
        return objETQUrp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objETQUrp : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object egsKh(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation) {
        return this.aXYSYCVY.egsKh(chatPayeeUser, chatPayeeUser2, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object eszJ2B0a(List list, Continuation continuation) {
        return this.aXYSYCVY.eszJ2B0a(list, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object f4bPf(int i10, long j10, Continuation continuation) {
        Object objF4bPf = this.aXYSYCVY.f4bPf(i10, j10, continuation);
        return objF4bPf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF4bPf : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW fIz14cTt() {
        return this.aXYSYCVY.fIz14cTt();
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object fk0tr(long j10, Continuation continuation) {
        Object objFk0tr = this.aXYSYCVY.fk0tr(j10, continuation);
        return objFk0tr == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFk0tr : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object gA0EO(Long l10, Continuation continuation) {
        return this.eszJ2B0a.gA0EO(l10, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.XbU7b
    public kotlinx.coroutines.flow.HicDZW gGesuy64(String messageUid) {
        Intrinsics.checkNotNullParameter(messageUid, "messageUid");
        return new C0949LNd998w(new N1vNRFSd(this.aXYSYCVY.ajI4U(messageUid), this));
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object gOqrBax(long j10, boolean z10, Continuation continuation) {
        Object objGOqrBax = this.aXYSYCVY.gOqrBax(j10, z10, continuation);
        return objGOqrBax == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objGOqrBax : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object gbFHS2(List list, Continuation continuation) {
        return this.dUI84.ivfTYNl(new JQAVH(list, null), continuation);
    }

    public Object h50zL1N(ChatPayeeUser chatPayeeUser, TxNotifyData txNotifyData, CJRCommonNetworkCall.UserFacing userFacing, String str, String str2, String str3, String str4, boolean z10, Continuation continuation) {
        return this.eszJ2B0a.jAM6dcNA(chatPayeeUser, txNotifyData, userFacing, str, str2, str3, str4, z10, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object hOK23P5(List list, Long l10, int i10, Continuation continuation) {
        Object objHOK23P5 = this.aXYSYCVY.hOK23P5(list, l10, i10, continuation);
        return objHOK23P5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHOK23P5 : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object htsFy(List list, Continuation continuation) {
        return this.aXYSYCVY.htsFy(list, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object iQPti(boolean z10, Continuation continuation) {
        this.osx7Pl0E.clear();
        return Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object ivfTYNl(String str, Continuation continuation) {
        return this.eszJ2B0a.ivfTYNl(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object jAM6dcNA(Continuation continuation) {
        Object objJAM6dcNA = this.aXYSYCVY.jAM6dcNA(continuation);
        return objJAM6dcNA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJAM6dcNA : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW jNLC3lHE() {
        return this.aXYSYCVY.jNLC3lHE();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object jdF33N(Continuation continuation) {
        W7Cnq5 w7Cnq5;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object objJdF33N = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objJdF33N);
            com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
            w7Cnq5.label = 1;
            objJdF33N = n1vNRFSd.jdF33N(w7Cnq5);
            if (objJdF33N == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJdF33N);
        }
        Iterable iterable = (Iterable) objJdF33N;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList.add(U080F.pXVfQS.aXYSYCVY((p613u2.MY3jR) it2.next()));
        }
        return arrayList;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object jwHWK(List list, Continuation continuation) {
        Object objBaBvqf = this.aXYSYCVY.baBvqf(list, continuation);
        return objBaBvqf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBaBvqf : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object k1RnCK1W(List list, Continuation continuation) {
        return this.aXYSYCVY.zlPyDfl(list, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public ECK8f kOOHmYh(List channelCustomTypes, int i10, int i11, boolean z10, boolean z11, long j10, boolean z12, boolean z13, boolean z14) {
        Intrinsics.checkNotNullParameter(channelCustomTypes, "channelCustomTypes");
        return this.aXYSYCVY.kOOHmYh(channelCustomTypes, i10, i11, z10, z11, j10, z12, z13, z14);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object m7KrVcu(long j10, Continuation continuation) {
        return this.aXYSYCVY.m7KrVcu(j10, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object mK94T(List list, Continuation continuation) {
        Object objMK94T = this.aXYSYCVY.mK94T(list, continuation);
        return objMK94T == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMK94T : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object mTWLV(List list, Long l10, List list2, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.mTWLV(list, l10, list2, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object myMyVU(List list, Continuation continuation) {
        Object objMyMyVU = this.aXYSYCVY.myMyVU(list, continuation);
        return objMyMyVU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMyMyVU : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object n84TFkA9(Continuation continuation) {
        return this.aXYSYCVY.n84TFkA9(continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object nZaGFW(Map map, boolean z10, Continuation continuation) {
        Object objRCZ0V = this.aXYSYCVY.rCZ0V(map, z10, continuation);
        return objRCZ0V == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRCZ0V : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object nyeBEo(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return this.eszJ2B0a.rtsRj(str, aAnYcst, userFacing, str2, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object o2Yc6s8(U080F u080f, long j10, Continuation continuation) {
        return null;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW oFBLnx7(String channelUrl) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        return this.aXYSYCVY.iQPti(channelUrl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object oG3PNj(List list, Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
            aAnYcst.label = 1;
            if (n1vNRFSd.k1RnCK1W(list, aAnYcst) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.zDWsfFRp.gOqrBax(new RefreshSuggestionModel(p289jd.Lx1jI.DELETE_CHAT));
        return Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object oZ7qYn(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return this.eszJ2B0a.oZ7qYn(str, aAnYcst, userFacing, str2, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object oZuW0(U080F u080f, Continuation continuation) {
        return this.aXYSYCVY.pGHyP(this.eLbhX59K.getUserId(), u080f, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object oqgjooY(List list, Continuation continuation) {
        Object objOqgjooY = this.aXYSYCVY.oqgjooY(list, continuation);
        return objOqgjooY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOqgjooY : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object osx7Pl0E(ChatBankBeneficiary chatBankBeneficiary, String str, Continuation continuation) {
        return this.eszJ2B0a.osx7Pl0E(chatBankBeneficiary, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object oyaOvpOs(long j10, Continuation continuation) {
        return this.aXYSYCVY.oyaOvpOs(j10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc A[Catch: all -> 0x004b, TryCatch #6 {all -> 0x004b, blocks: (B:16:0x0045, B:26:0x007b, B:39:0x00d6, B:41:0x00dc, B:43:0x00e4), top: B:115:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x010f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0113  */
    /* JADX WARN: Code duplicated, block: B:51:0x011e A[Catch: all -> 0x015c, TRY_LEAVE, TryCatch #7 {all -> 0x015c, blocks: (B:49:0x0118, B:51:0x011e), top: B:116:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0150  */
    /* JADX WARN: Code duplicated, block: B:61:0x0160 A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0168 A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0183 A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0195 A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x019b A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b2 A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b8 A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d9 A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e1 A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e5 A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01ed A[Catch: all -> 0x01fa, TryCatch #5 {all -> 0x01fa, blocks: (B:87:0x01d5, B:58:0x0151, B:61:0x0160, B:64:0x0168, B:65:0x017d, B:67:0x0183, B:69:0x0195, B:71:0x019b, B:73:0x01a1, B:76:0x01a8, B:77:0x01ac, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:84:0x01c1, B:88:0x01d9, B:89:0x01e0, B:90:0x01e1, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:96:0x01f4, B:45:0x0109), top: B:114:0x0109 }] */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01d2, code lost:
    
        if (tV9jQB5(r5, r9) == r10) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.paytm.android.chat.data.repository.LNd998w] */
    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object pGHyP(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r19, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r20, net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse r21, kotlin.jvm.functions.Function1 r22, kotlin.jvm.functions.Function0 r23, java.lang.String r24, java.lang.String r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.LNd998w.pGHyP(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object pIeOLUO0(U080F u080f, Continuation continuation) {
        Object objE13FQ6 = this.aXYSYCVY.e13FQ6(u080f, continuation);
        return objE13FQ6 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE13FQ6 : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object pXVfQS(Continuation continuation) {
        return this.aXYSYCVY.cNOKsX(continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW pfHToxF(String uniqueIdentifier) {
        Intrinsics.checkNotNullParameter(uniqueIdentifier, "uniqueIdentifier");
        return this.aXYSYCVY.u4hrVG5i(uniqueIdentifier);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object pv6OM(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Map map, U080F u080f, U080F u080f2, Continuation continuation) {
        return this.aXYSYCVY.zgyCN88q(chatPayeeUser, chatPayeeUser2, map, u080f, u080f2, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object q1ORKN(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.q1ORKN(mY3jR, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object qCP0O(U080F u080f, p552s2.MY3jR mY3jR, Continuation continuation) {
        return new com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst(Boxing.boxInt(0));
    }

    @Override // com.paytm.android.chat.data.repository.MY3jR
    public Object qLLw0g(p309k2.RFQ3AA8 rfq3aa8, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.qLLw0g(rfq3aa8, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object r5PETn(String str, Continuation continuation) {
        return this.aXYSYCVY.cn2fu(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW rCZ0V(String channelUrl, int i10) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        return this.aXYSYCVY.supclA(channelUrl, i10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r7 == r1) goto L28;
     */
    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object rE2D9ww(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.paytm.android.chat.data.repository.LNd998w.XbU7b
            if (r0 == 0) goto L13
            r0 = r7
            com.paytm.android.chat.data.repository.LNd998w$XbU7b r0 = (com.paytm.android.chat.data.repository.LNd998w.XbU7b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.repository.LNd998w$XbU7b r0 = new com.paytm.android.chat.data.repository.LNd998w$XbU7b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2c
            goto L64
        L2c:
            r6 = move-exception
            goto L6c
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4c
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.r5PETn(r6, r0)
            if (r7 != r1) goto L4c
            goto L63
        L4c:
            w2.U080F r7 = (p672w2.U080F) r7
            if (r7 == 0) goto L56
            com.paytm.android.chat.connectivity.RFQ3AA8$AAnYcst r6 = new com.paytm.android.chat.connectivity.RFQ3AA8$AAnYcst
            r6.<init>(r7)
            return r6
        L56:
            com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8 r7 = r5.eszJ2B0a     // Catch: java.lang.Throwable -> L2c
            r2 = 0
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L2c
            r0.label = r3     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r7 = r7.ivfTYNl(r6, r0)     // Catch: java.lang.Throwable -> L2c
            if (r7 != r1) goto L64
        L63:
            return r1
        L64:
            w2.U080F r7 = (p672w2.U080F) r7     // Catch: java.lang.Throwable -> L2c
            com.paytm.android.chat.connectivity.RFQ3AA8$AAnYcst r6 = new com.paytm.android.chat.connectivity.RFQ3AA8$AAnYcst     // Catch: java.lang.Throwable -> L2c
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L2c
            return r6
        L6c:
            com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR r7 = new com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR
            r7.<init>(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.LNd998w.rE2D9ww(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.android.chat.data.repository.MY3jR
    public Object rJCQt16(p309k2.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.rJCQt16(mY3jR, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.XbU7b
    public Object rjljd6i(p340l2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.rjljd6i(aAnYcst, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object rrOpSI(Map map, U080F u080f, Continuation continuation) {
        return this.aXYSYCVY.rrOpSI(map, u080f, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public List rtsRj(List customTypes) {
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        return this.aXYSYCVY.rtsRj(customTypes);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object sMxPLer(Continuation continuation) {
        return this.aXYSYCVY.sMxPLer(continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object sVizei(long j10, Long l10, Continuation continuation) {
        Object objSVizei = this.aXYSYCVY.sVizei(j10, l10, continuation);
        return objSVizei == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSVizei : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object sgCXktTD(CJRCommonNetworkCall.UserFacing userFacing, String str, boolean z10, Continuation continuation) {
        return this.eszJ2B0a.eLbhX59K(userFacing, str, z10, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW sgXstV(CJRCommonNetworkCall.VerticalId verticalId, String query, List channelCustomTypes, int i10, boolean z10, long j10, boolean z11, boolean z12, Map customTypeWithWeights, boolean z13, boolean z14) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(channelCustomTypes, "channelCustomTypes");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        return this.aXYSYCVY.sgXstV(verticalId, query, channelCustomTypes, i10, z10, j10, z11, z12, customTypeWithWeights, z13, z14);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object supclA(ChatPayeeUser chatPayeeUser, CJRCommonNetworkCall.UserFacing userFacing, String str, String str2, String str3, String str4, boolean z10, Continuation continuation) {
        return this.eszJ2B0a.jAM6dcNA(chatPayeeUser, null, userFacing, str, str2, str3, str4, z10, continuation);
    }

    public Object tV9jQB5(List list, Continuation continuation) {
        Object objPv6OM = this.aXYSYCVY.pv6OM(list, continuation);
        return objPv6OM == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPv6OM : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.MY3jR
    public Object u4hrVG5i(U080F u080f, Map map, Continuation continuation) {
        return this.aXYSYCVY.rrOpSI(map, u080f, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object uTIfLNK0(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.uTIfLNK0(mY3jR, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object uYRSwDm(String str, String str2, String str3, CJRCommonNetworkCall.UserFacing userFacing, String str4, Continuation continuation) {
        return this.eszJ2B0a.uYRSwDm(str, str2, str3, userFacing, str4, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object wZvYQ(Continuation continuation) {
        Object objWZvYQ = this.aXYSYCVY.wZvYQ(continuation);
        return objWZvYQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWZvYQ : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object wtGiK9b(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation) {
        return this.aXYSYCVY.wtGiK9b(chatPayeeUser, chatPayeeUser2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:152:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:158:0x0307  */
    /* JADX WARN: Code duplicated, block: B:160:0x030a  */
    /* JADX WARN: Code duplicated, block: B:161:0x030c  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a6 A[Catch: all -> 0x003e, TryCatch #6 {all -> 0x003e, blocks: (B:15:0x0037, B:67:0x019b, B:70:0x01a2, B:72:0x01a6, B:75:0x01ae, B:78:0x01b6, B:82:0x01c8, B:83:0x01cf, B:86:0x01da, B:87:0x01e6, B:89:0x01ec, B:91:0x0200, B:66:0x0191, B:28:0x007c, B:49:0x010a, B:50:0x0127, B:52:0x012d, B:31:0x0089, B:32:0x009c, B:34:0x00a2, B:36:0x00ae, B:38:0x00b6, B:40:0x00be, B:42:0x00c7, B:43:0x00cb, B:45:0x00ed), top: B:176:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ae A[Catch: all -> 0x003e, TryCatch #6 {all -> 0x003e, blocks: (B:15:0x0037, B:67:0x019b, B:70:0x01a2, B:72:0x01a6, B:75:0x01ae, B:78:0x01b6, B:82:0x01c8, B:83:0x01cf, B:86:0x01da, B:87:0x01e6, B:89:0x01ec, B:91:0x0200, B:66:0x0191, B:28:0x007c, B:49:0x010a, B:50:0x0127, B:52:0x012d, B:31:0x0089, B:32:0x009c, B:34:0x00a2, B:36:0x00ae, B:38:0x00b6, B:40:0x00be, B:42:0x00c7, B:43:0x00cb, B:45:0x00ed), top: B:176:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b6 A[Catch: all -> 0x003e, TryCatch #6 {all -> 0x003e, blocks: (B:15:0x0037, B:67:0x019b, B:70:0x01a2, B:72:0x01a6, B:75:0x01ae, B:78:0x01b6, B:82:0x01c8, B:83:0x01cf, B:86:0x01da, B:87:0x01e6, B:89:0x01ec, B:91:0x0200, B:66:0x0191, B:28:0x007c, B:49:0x010a, B:50:0x0127, B:52:0x012d, B:31:0x0089, B:32:0x009c, B:34:0x00a2, B:36:0x00ae, B:38:0x00b6, B:40:0x00be, B:42:0x00c7, B:43:0x00cb, B:45:0x00ed), top: B:176:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object xAepMXB(List list, Continuation continuation) {
        Lx1jI lx1jI;
        boolean z10;
        Object obj;
        Object objM429constructorimpl;
        boolean z11;
        Object objSgCXktTD;
        Set set;
        List list2;
        List list3;
        LNd998w lNd998w;
        LinkedHashMap linkedHashMap;
        LNd998w lNd998w2;
        Set set2;
        LinkedHashMap linkedHashMap2;
        List<VI3TfJlk> list4;
        LNd998w lNd998w3;
        List list5;
        Set set3;
        Map map;
        List listEmptyList;
        List list6;
        CJRCommonNetworkCall.UserFacing userFacing;
        Object objM429constructorimpl2;
        I2.MY3jR mY3jR;
        UserInfoByIdsData data;
        Map<String, com.paytm.android.chat.bean.jsonbean.U080F> userDTOMap;
        boolean zAreEqual;
        List list7;
        boolean zXAepMXB;
        Long l10;
        UserType userType;
        if (continuation instanceof Lx1jI) {
            lx1jI = (Lx1jI) continuation;
            int i10 = lx1jI.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lx1jI.label = i10 - Integer.MIN_VALUE;
            } else {
                lx1jI = new Lx1jI(continuation);
            }
        } else {
            lx1jI = new Lx1jI(continuation);
        }
        Lx1jI lx1jI2 = lx1jI;
        Object obj2 = lx1jI2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lx1jI2.label;
        boolean z12 = true;
        try {
            try {
                try {
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        Result.Companion companion = Result.INSTANCE;
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            VI3TfJlk vI3TfJlk = (VI3TfJlk) it2.next();
                            String strAXYSYCVY = vI3TfJlk.aXYSYCVY();
                            if (strAXYSYCVY != null && !this.osx7Pl0E.contains(strAXYSYCVY) && vI3TfJlk.sxIF4R1() == VI3TfJlk.AAnYcst.NOT_AVAILABLE) {
                                linkedHashSet.add(strAXYSYCVY);
                                Long lK1RnCK1W = vI3TfJlk.k1RnCK1W();
                                if (lK1RnCK1W != null) {
                                    arrayList.add(lK1RnCK1W);
                                }
                            }
                        }
                        AppUtilKt.zDWsfFRp("unSyncedUserIds " + linkedHashSet.size());
                        if (!linkedHashSet.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList();
                            com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
                            lx1jI2.L$0 = list;
                            lx1jI2.L$1 = this;
                            lx1jI2.L$2 = linkedHashSet;
                            lx1jI2.L$3 = arrayList2;
                            lx1jI2.label = 1;
                            objSgCXktTD = n1vNRFSd.sgCXktTD(arrayList, lx1jI2);
                            if (objSgCXktTD != coroutine_suspended) {
                                set = linkedHashSet;
                                list2 = arrayList2;
                                list3 = list;
                                lNd998w = this;
                            }
                            return coroutine_suspended;
                        }
                        z10 = true;
                        obj = null;
                        objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                        Result.m432exceptionOrNullimpl(objM429constructorimpl);
                        if (Result.m435isFailureimpl(objM429constructorimpl)) {
                            objM429constructorimpl = obj;
                        }
                        if (objM429constructorimpl != null) {
                            z11 = z10;
                        } else {
                            z11 = false;
                        }
                        return Boxing.boxBoolean(z11);
                    }
                    if (i11 == 1) {
                        List list8 = (List) lx1jI2.L$3;
                        Set set4 = (Set) lx1jI2.L$2;
                        lNd998w = (LNd998w) lx1jI2.L$1;
                        List list9 = (List) lx1jI2.L$0;
                        ResultKt.throwOnFailure(obj2);
                        objSgCXktTD = obj2;
                        list3 = list9;
                        set = set4;
                        list2 = list8;
                    } else {
                        if (i11 == 2) {
                            map = (Map) lx1jI2.L$4;
                            list5 = (List) lx1jI2.L$3;
                            set3 = (Set) lx1jI2.L$2;
                            lNd998w3 = (LNd998w) lx1jI2.L$1;
                            list4 = (List) lx1jI2.L$0;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                objM429constructorimpl2 = Result.m429constructorimpl((I2.MY3jR) obj2);
                            } catch (Throwable th2) {
                                th = th2;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                                objM429constructorimpl2 = null;
                            }
                            mY3jR = (I2.MY3jR) objM429constructorimpl2;
                            if (mY3jR != null) {
                                data = mY3jR.getData();
                            } else {
                                data = null;
                            }
                            if (data != null) {
                                userDTOMap = data.getUserDTOMap();
                            } else {
                                userDTOMap = null;
                            }
                            if (mY3jR != null) {
                                zAreEqual = Intrinsics.areEqual(mY3jR.getMSuccess(), Boxing.boxBoolean(true));
                            } else {
                                zAreEqual = false;
                            }
                            if (zAreEqual && list4 != null) {
                                Boxing.boxInt(list4.size());
                            }
                            if (!list4.isEmpty() || userDTOMap == null) {
                                z10 = true;
                            } else {
                                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                for (VI3TfJlk vI3TfJlk2 : list4) {
                                    com.paytm.android.chat.bean.jsonbean.U080F u080f = userDTOMap.get(vI3TfJlk2.aXYSYCVY());
                                    if (u080f != null) {
                                        boolean z13 = z12;
                                        try {
                                            if (Intrinsics.areEqual(u080f.getUpdateNotRequired(), Boxing.boxBoolean(z13))) {
                                                String strZDWsfFRp = vI3TfJlk2.zDWsfFRp();
                                                if (strZDWsfFRp == null) {
                                                    UserMetaData userMetaDataAsrpyB = vI3TfJlk2.asrpyB();
                                                    strZDWsfFRp = (userMetaDataAsrpyB == null || (userType = userMetaDataAsrpyB.getUserType()) == null) ? null : userType.name();
                                                    if (strZDWsfFRp == null) {
                                                        strZDWsfFRp = "";
                                                    }
                                                }
                                                z10 = z13;
                                                try {
                                                    if (StringsKt.equals("STORE", strZDWsfFRp, z10)) {
                                                        strZDWsfFRp = "STORE_MERCHANT";
                                                    } else if (StringsKt.equals("STOCKS", strZDWsfFRp, z10)) {
                                                        strZDWsfFRp = "STOCK";
                                                    }
                                                    Map<String, Long> ttlConfig = data.getTtlConfig();
                                                    zXAepMXB = vI3TfJlk2.xAepMXB((ttlConfig == null || (l10 = ttlConfig.get(strZDWsfFRp)) == null) ? 7200L : l10.longValue());
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    obj = null;
                                                    Result.Companion companion3 = Result.INSTANCE;
                                                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                                                    Result.m432exceptionOrNullimpl(objM429constructorimpl);
                                                    if (Result.m435isFailureimpl(objM429constructorimpl)) {
                                                        objM429constructorimpl = obj;
                                                    }
                                                    if (objM429constructorimpl != null) {
                                                        z11 = z10;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    return Boxing.boxBoolean(z11);
                                                }
                                            } else {
                                                z10 = z13;
                                                ChannelUserPrimaryKeyPhoneHash channelUserPrimaryKeyPhoneHash = (ChannelUserPrimaryKeyPhoneHash) map.get(vI3TfJlk2.k1RnCK1W());
                                                vI3TfJlk2.jdF33N(u080f, channelUserPrimaryKeyPhoneHash != null ? channelUserPrimaryKeyPhoneHash.getPhoneHash() : null);
                                                zXAepMXB = z10;
                                            }
                                            booleanRef.element = zXAepMXB;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            z10 = z13;
                                            obj = null;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                                            Result.m432exceptionOrNullimpl(objM429constructorimpl);
                                            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                                                objM429constructorimpl = obj;
                                            }
                                            if (objM429constructorimpl != null) {
                                                z11 = z10;
                                            } else {
                                                z11 = false;
                                            }
                                            return Boxing.boxBoolean(z11);
                                        }
                                    } else {
                                        z10 = z12;
                                    }
                                    if (vI3TfJlk2.sgXstV() == ChatUserType.BANK) {
                                        Integer numEgsKh = vI3TfJlk2.egsKh();
                                        ChannelUserPrimaryKeyPhoneHash channelUserPrimaryKeyPhoneHash2 = (ChannelUserPrimaryKeyPhoneHash) map.get(vI3TfJlk2.k1RnCK1W());
                                        String channelUrl = channelUserPrimaryKeyPhoneHash2 != null ? channelUserPrimaryKeyPhoneHash2.getChannelUrl() : null;
                                        if (channelUrl != null) {
                                            list5.add(new Pair(channelUrl, numEgsKh));
                                        }
                                    }
                                    z12 = z10;
                                }
                                z10 = z12;
                                lNd998w3.osx7Pl0E.addAll(CollectionsKt.intersect(set3, CollectionsKt.toSet(userDTOMap.keySet())));
                                if (booleanRef.element) {
                                    com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd n1vNRFSd2 = lNd998w3.aXYSYCVY;
                                    lx1jI2.L$0 = list4;
                                    obj = null;
                                    try {
                                        lx1jI2.L$1 = null;
                                        lx1jI2.L$2 = null;
                                        lx1jI2.L$3 = null;
                                        lx1jI2.L$4 = null;
                                        lx1jI2.label = 3;
                                        if (n1vNRFSd2.ax4dV(list4, list5, lx1jI2) != coroutine_suspended) {
                                            list7 = list4;
                                        }
                                        return coroutine_suspended;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        Result.Companion companion5 = Result.INSTANCE;
                                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                            }
                            obj = null;
                            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                            Result.m432exceptionOrNullimpl(objM429constructorimpl);
                            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                                objM429constructorimpl = obj;
                            }
                            if (objM429constructorimpl != null) {
                                z11 = z10;
                            } else {
                                z11 = false;
                            }
                            return Boxing.boxBoolean(z11);
                        }
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list7 = (List) lx1jI2.L$0;
                        ResultKt.throwOnFailure(obj2);
                        z10 = true;
                        obj = null;
                    }
                    list7.size();
                    objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                    Result.m432exceptionOrNullimpl(objM429constructorimpl);
                    if (Result.m435isFailureimpl(objM429constructorimpl)) {
                        objM429constructorimpl = obj;
                    }
                    if (objM429constructorimpl != null) {
                        z11 = z10;
                    } else {
                        z11 = false;
                    }
                    return Boxing.boxBoolean(z11);
                    Object objMTWLV = lNd998w2.mTWLV(listEmptyList, null, list6, userFacing, "ChatBackground", lx1jI2);
                    if (objMTWLV != coroutine_suspended) {
                        list4 = list3;
                        lNd998w3 = lNd998w2;
                        list5 = list2;
                        set3 = set2;
                        map = linkedHashMap2;
                        obj2 = objMTWLV;
                        objM429constructorimpl2 = Result.m429constructorimpl((I2.MY3jR) obj2);
                        if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                            objM429constructorimpl2 = null;
                        }
                        mY3jR = (I2.MY3jR) objM429constructorimpl2;
                        if (mY3jR != null) {
                            data = mY3jR.getData();
                        } else {
                            data = null;
                        }
                        if (data != null) {
                            userDTOMap = data.getUserDTOMap();
                        } else {
                            userDTOMap = null;
                        }
                        if (mY3jR != null) {
                            zAreEqual = Intrinsics.areEqual(mY3jR.getMSuccess(), Boxing.boxBoolean(true));
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            Boxing.boxInt(list4.size());
                        }
                        if (list4.isEmpty()) {
                            z10 = true;
                            obj = null;
                            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                        } else {
                            z10 = true;
                            obj = null;
                            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                        }
                        Result.m432exceptionOrNullimpl(objM429constructorimpl);
                        if (Result.m435isFailureimpl(objM429constructorimpl)) {
                            objM429constructorimpl = obj;
                        }
                        if (objM429constructorimpl != null) {
                            z11 = z10;
                        } else {
                            z11 = false;
                        }
                        return Boxing.boxBoolean(z11);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    list4 = list3;
                    lNd998w3 = lNd998w2;
                    list5 = list2;
                    set3 = set2;
                    map = linkedHashMap2;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th));
                }
                Result.Companion companion7 = Result.INSTANCE;
                listEmptyList = CollectionsKt.emptyList();
                list6 = CollectionsKt.toList(set);
                userFacing = CJRCommonNetworkCall.UserFacing.SILENT;
                lx1jI2.L$0 = list3;
                lx1jI2.L$1 = lNd998w;
                lx1jI2.L$2 = set;
                lx1jI2.L$3 = list2;
                lx1jI2.L$4 = linkedHashMap;
                lx1jI2.label = 2;
                lNd998w2 = lNd998w;
                linkedHashMap2 = linkedHashMap;
                set2 = set;
            } catch (Throwable th7) {
                th = th7;
                lNd998w2 = lNd998w;
                set2 = set;
                linkedHashMap2 = linkedHashMap;
            }
            List list10 = (List) objSgCXktTD;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list10, 10)), 16));
            for (Object obj3 : list10) {
                linkedHashMap.put(Boxing.boxLong(((ChannelUserPrimaryKeyPhoneHash) obj3).getUserPrimaryKey()), obj3);
            }
            return coroutine_suspended;
        } catch (Throwable th8) {
            th = th8;
            z10 = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00be, code lost:
    
        if (r15 == r0) goto L44;
     */
    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object yRhi0ouT(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r13, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.paytm.android.chat.data.repository.LNd998w.RFQ3AA8
            if (r0 == 0) goto L14
            r0 = r15
            com.paytm.android.chat.data.repository.LNd998w$RFQ3AA8 r0 = (com.paytm.android.chat.data.repository.LNd998w.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.paytm.android.chat.data.repository.LNd998w$RFQ3AA8 r0 = new com.paytm.android.chat.data.repository.LNd998w$RFQ3AA8
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r10 = 3
            r2 = 2
            r3 = 1
            r11 = 0
            if (r1 == 0) goto L5b
            if (r1 == r3) goto L4e
            if (r1 == r2) goto L3b
            if (r1 != r10) goto L33
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lc1
        L33:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3b:
            java.lang.Object r13 = r7.L$2
            w2.U080F r13 = (p672w2.U080F) r13
            java.lang.Object r14 = r7.L$1
            net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r14 = (net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser) r14
            java.lang.Object r1 = r7.L$0
            net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r1 = (net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser) r1
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L4c
            r9 = r7
            goto L8e
        L4c:
            r9 = r7
            goto L9b
        L4e:
            java.lang.Object r13 = r7.L$1
            r14 = r13
            net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r14 = (net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser) r14
            java.lang.Object r13 = r7.L$0
            net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r13 = (net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser) r13
            kotlin.ResultKt.throwOnFailure(r15)
            goto L6c
        L5b:
            kotlin.ResultKt.throwOnFailure(r15)
            r7.L$0 = r13
            r7.L$1 = r14
            r7.label = r3
            java.lang.Object r15 = r12.egsKh(r13, r14, r7)
            if (r15 != r0) goto L6c
            goto Lc0
        L6c:
            w2.U080F r15 = (p672w2.U080F) r15
            if (r15 != 0) goto Lc5
            com.paytm.network.CJRCommonNetworkCall$UserFacing r3 = com.paytm.network.CJRCommonNetworkCall.UserFacing.SILENT     // Catch: java.lang.Throwable -> L97
            java.lang.String r4 = "ChatBackground"
            r7.L$0 = r13     // Catch: java.lang.Throwable -> L97
            r7.L$1 = r14     // Catch: java.lang.Throwable -> L97
            r7.L$2 = r15     // Catch: java.lang.Throwable -> L97
            r7.label = r2     // Catch: java.lang.Throwable -> L97
            r5 = 0
            r6 = 0
            r9 = r7
            r7 = 0
            r8 = 0
            r1 = r12
            r2 = r14
            java.lang.Object r14 = r1.supclA(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L93
            if (r14 != r0) goto L8a
            goto Lc0
        L8a:
            r1 = r13
            r13 = r15
            r15 = r14
            r14 = r2
        L8e:
            V2.AAnYcst r15 = (V2.AAnYcst) r15     // Catch: java.lang.Throwable -> L9b
        L90:
            r3 = r14
            r2 = r1
            goto L9d
        L93:
            r1 = r13
            r13 = r15
            r14 = r2
            goto L9b
        L97:
            r2 = r14
            r9 = r7
            r1 = r13
            r13 = r15
        L9b:
            r15 = r11
            goto L90
        L9d:
            if (r15 == 0) goto La4
            V2.AAnYcst$AAnYcst r14 = r15.eszJ2B0a()
            goto La5
        La4:
            r14 = r11
        La5:
            if (r14 == 0) goto Lc4
            java.util.Map r4 = r14.zDWsfFRp()
            w2.U080F r5 = r14.eLbhX59K()
            r9.L$0 = r11
            r9.L$1 = r11
            r9.L$2 = r11
            r9.label = r10
            r6 = 0
            r1 = r12
            r7 = r9
            java.lang.Object r15 = r1.cSo0B(r2, r3, r4, r5, r6, r7)
            if (r15 != r0) goto Lc1
        Lc0:
            return r0
        Lc1:
            r13 = r15
            w2.U080F r13 = (p672w2.U080F) r13
        Lc4:
            return r13
        Lc5:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.LNd998w.yRhi0ouT(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW ydGaB1bU() {
        return this.eszJ2B0a.ydGaB1bU();
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object yiLiUsMh(long j10, String str, Continuation continuation) {
        Object objYiLiUsMh = this.aXYSYCVY.yiLiUsMh(j10, str, continuation);
        return objYiLiUsMh == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYiLiUsMh : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object yxejkub(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, HashMap map, Continuation continuation) {
        return this.eszJ2B0a.yxejkub(str, userFacing, str2, map, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object z3luKc(String str, Continuation continuation) {
        return this.aXYSYCVY.z3luKc(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object zDWsfFRp(String str, Continuation continuation) {
        return this.aXYSYCVY.zDWsfFRp(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.XbU7b
    public Object zPJpxWz(String str, UpdateSplitRequest updateSplitRequest, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return this.eszJ2B0a.zPJpxWz(str, updateSplitRequest, userFacing, str2, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    public Object zgyCN88q(U080F u080f, Continuation continuation) {
        return new com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst(Boxing.boxInt(0));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[PHI: r9
  0x0080: PHI (r9v4 s2.MY3jR) = (r9v0 s2.MY3jR), (r9v1 s2.MY3jR), (r9v1 s2.MY3jR), (r9v10 s2.MY3jR) binds: [B:19:0x004e, B:24:0x005f, B:30:0x007d, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        if (r10.nZaGFW(r9, r0) == r1) goto L34;
     */
    @Override // com.paytm.android.chat.data.repository.RFQ3AA8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object zlPyDfl(p552s2.MY3jR r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.paytm.android.chat.data.repository.LNd998w.GU39Hcg
            if (r0 == 0) goto L13
            r0 = r10
            com.paytm.android.chat.data.repository.LNd998w$GU39Hcg r0 = (com.paytm.android.chat.data.repository.LNd998w.GU39Hcg) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.repository.LNd998w$GU39Hcg r0 = new com.paytm.android.chat.data.repository.LNd998w$GU39Hcg
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8e
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            java.lang.Object r9 = r0.L$0
            s2.MY3jR r9 = (p552s2.MY3jR) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L80
        L3f:
            java.lang.Object r9 = r0.L$0
            s2.MY3jR r9 = (p552s2.MY3jR) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5d
        L47:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = r9.getUniqueIdentifier()
            if (r10 == 0) goto L80
            com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd r2 = r8.aXYSYCVY
            r0.L$0 = r9
            r0.label = r5
            java.lang.Object r10 = r2.c1pvtY(r10, r0)
            if (r10 != r1) goto L5d
            goto L8d
        L5d:
            s2.MY3jR r10 = (p552s2.MY3jR) r10
            if (r10 == 0) goto L80
            com.paytm.android.chat.data.models.sync.base.CPCSyncState r2 = r10.getSyncState()
            com.paytm.android.chat.data.models.sync.base.CPCSyncState r6 = com.paytm.android.chat.data.models.sync.base.CPCSyncState.SYNCED
            if (r2 != r6) goto L6f
            r9 = 0
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            return r9
        L6f:
            com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd r2 = r8.aXYSYCVY
            long r6 = r10.getMessageId()
            r0.L$0 = r9
            r0.label = r4
            java.lang.Object r10 = r2.fk0tr(r6, r0)
            if (r10 != r1) goto L80
            goto L8d
        L80:
            com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd r10 = r8.aXYSYCVY
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r9 = r10.nZaGFW(r9, r0)
            if (r9 != r1) goto L8e
        L8d:
            return r1
        L8e:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.LNd998w.zlPyDfl(s2.MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
