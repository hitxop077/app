package com.paytm.android.chat.usecase.eventflux;

import V2.ChatChannelData;
import V2.LastMessage;
import V2.Sender;
import android.content.Context;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.Jg4Z0Io9;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.eventflux.model.chat.ChatEnrichedData;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.eventflux.model.chat.ChatEventType;
import net.one97.paytm.eventflux.model.chat.ChatPaymentEventEnrichData;
import net.one97.paytm.eventflux.model.chat.ChatPaymentStatus;
import net.one97.paytm.eventflux.model.chat.MessageSenderType;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p248i2.EventFluxFilterItem;
import p248i2.EventFluxVersionConfigItem;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class NewPublishEventUseCaseImpl implements com.paytm.android.chat.usecase.eventflux.MY3jR {
    public final com.paytm.android.chat.AAnYcst aXYSYCVY;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 dUI84;
    public final com.paytm.android.chat.data.MY3jR eLbhX59K;
    public final R2.N1vNRFSd eszJ2B0a;
    public final p097d3.MY3jR ivfTYNl;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR oZ7qYn;
    public final UjGBKKw osx7Pl0E;
    public final Context zDWsfFRp;
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final int zPJpxWz = 8;
    public static final String qLLw0g = "EventFlux_Chat_Exception";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends Exception {
        public static final int $stable = 8;
        private final p097d3.MY3jR.C1313MY3jR error;
        private final Boolean shouldEnrichData;
        private final String uid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Boolean bool, p097d3.MY3jR.C1313MY3jR error) {
            super(error.aXYSYCVY());
            Intrinsics.checkNotNullParameter(error, "error");
            this.uid = str;
            this.shouldEnrichData = bool;
            this.error = error;
        }

        public final p097d3.MY3jR.C1313MY3jR getError() {
            return this.error;
        }

        public final Boolean getShouldEnrichData() {
            return this.shouldEnrichData;
        }

        public final String getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Bv3FS extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NewPublishEventUseCaseImpl.this.eImdmIyv(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NewPublishEventUseCaseImpl.this.eszJ2B0a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPublishEventUseCaseImpl.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Long collectExpiryTTL;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EventFluxFilterItem eventFluxFilterItemAsrpyB = NewPublishEventUseCaseImpl.this.eLbhX59K.asrpyB();
            return Boxing.boxLong((eventFluxFilterItemAsrpyB == null || (collectExpiryTTL = eventFluxFilterItemAsrpyB.getCollectExpiryTTL()) == null) ? 900000L : collectExpiryTTL.longValue());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Long> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPublishEventUseCaseImpl.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return NewPublishEventUseCaseImpl.this.eLbhX59K.baBvqf();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super EventFluxVersionConfigItem> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NewPublishEventUseCaseImpl.this.zPJpxWz(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPublishEventUseCaseImpl.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EventFluxFilterItem eventFluxFilterItemAsrpyB = NewPublishEventUseCaseImpl.this.eLbhX59K.asrpyB();
            return Boxing.boxLong(eventFluxFilterItemAsrpyB != null ? eventFluxFilterItemAsrpyB.getExpiryTTL() : BonusExtensionDefaults.MILLIS_PER_DAY);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Long> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NewPublishEventUseCaseImpl.this.qLLw0g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends Exception {
        public static final int $stable = 8;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String errorMessage) {
            super(errorMessage);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VVpVRy extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NewPublishEventUseCaseImpl.this.mK94T(false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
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
            return NewPublishEventUseCaseImpl.this.uYRSwDm(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NewPublishEventUseCaseImpl.this.uTIfLNK0(null, null, null, null, this);
        }
    }

    public NewPublishEventUseCaseImpl(R2.N1vNRFSd analyticsManager, com.paytm.android.chat.AAnYcst chatCommunicator, com.paytm.android.chat.data.MY3jR configStore, Context context, p097d3.MY3jR eventFluxLogger, UjGBKKw ioDispatcher, com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs) {
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventFluxLogger, "eventFluxLogger");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        this.eszJ2B0a = analyticsManager;
        this.aXYSYCVY = chatCommunicator;
        this.eLbhX59K = configStore;
        this.zDWsfFRp = context;
        this.ivfTYNl = eventFluxLogger;
        this.osx7Pl0E = ioDispatcher;
        this.dUI84 = repository;
        this.oZ7qYn = sharedPrefs;
    }

    public static final HashMap yxejkub(p433o2.MY3jR mY3jR) {
        return (HashMap) AppUtilKt.sMxPLer().fromJson(mY3jR.getInstrument(), new TypeToken<HashMap<String, String>>() { // from class: com.paytm.android.chat.usecase.eventflux.NewPublishEventUseCaseImpl$createEnrichedData$2$type$1
        }.getType());
    }

    public final Object bsO5Vo(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.osx7Pl0E, new JQAVH(null), continuation);
    }

    public final MessageSenderType c1pvtY(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return MessageSenderType.NA;
        }
        return Intrinsics.areEqual(str, this.oZ7qYn.getUserId()) ? MessageSenderType.CURRENT_USER_SENDER : MessageSenderType.OTHER_USER_SENDER;
    }

    public final Object eTQUrp(F2.MY3jR mY3jR, String str, Continuation continuation) throws Exception {
        if (mY3jR instanceof F2.MY3jR.LNd998w) {
            return q1ORKN((F2.MY3jR.LNd998w) mY3jR, str);
        }
        if (mY3jR instanceof F2.MY3jR.AAnYcst) {
            return zPJpxWz((F2.MY3jR.AAnYcst) mY3jR, str, continuation);
        }
        if (mY3jR instanceof F2.MY3jR.RFQ3AA8) {
            if (this.aXYSYCVY.aXYSYCVY("cUpiCollectEmqxEnbl")) {
                return qLLw0g((F2.MY3jR.RFQ3AA8) mY3jR, str, continuation);
            }
            throw new RFQ3AA8("UPI Collect Event Flux via EMQX is not enabled");
        }
        throw new Exception("Unsupported event type: " + mY3jR.getClass().getName());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.usecase.eventflux.MY3jR
    public Object eszJ2B0a(F2.MY3jR mY3jR, String str, Continuation continuation) {
        GU39Hcg gU39Hcg;
        Object objM429constructorimpl;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object obj = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                EventFluxFilterItem eventFluxFilterItemAsrpyB = this.eLbhX59K.asrpyB();
                if (eventFluxFilterItemAsrpyB == null) {
                    return Unit.INSTANCE;
                }
                eventFluxFilterItemAsrpyB.toString();
                if (!eventFluxFilterItemAsrpyB.getAndroidStatus() || !Jg4Z0Io9.eszJ2B0a.eszJ2B0a(Boxing.boxInt(eventFluxFilterItemAsrpyB.getAndroidRollout()), this.oZ7qYn.eImdmIyv())) {
                    return Unit.INSTANCE;
                }
                String strEszJ2B0a = mY3jR.eszJ2B0a();
                if (strEszJ2B0a != null && !StringsKt.isBlank(strEszJ2B0a)) {
                    String strEszJ2B0a2 = mY3jR.eszJ2B0a();
                    if (strEszJ2B0a2 != null) {
                        jAM6dcNA(strEszJ2B0a2, str);
                    }
                    gU39Hcg.label = 1;
                    if (eImdmIyv(mY3jR, str, gU39Hcg) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.ivfTYNl.eszJ2B0a(mY3jR.aXYSYCVY(), Boxing.boxBoolean(false), str, "6", "BCK not found for event received");
                return Unit.INSTANCE;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        return Unit.INSTANCE;
    }

    public final void jAM6dcNA(String str, String str2) {
        this.eszJ2B0a.rjljd6i("event-flux", R2.W7Cnq5.CHAT_EVENT_RECEIVED, str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object mK94T(boolean z10, String str, Continuation continuation) {
        VVpVRy vVpVRy;
        if (continuation instanceof VVpVRy) {
            vVpVRy = (VVpVRy) continuation;
            int i10 = vVpVRy.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVpVRy.label = i10 - Integer.MIN_VALUE;
            } else {
                vVpVRy = new VVpVRy(continuation);
            }
        } else {
            vVpVRy = new VVpVRy(continuation);
        }
        Object objBsO5Vo = vVpVRy.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vVpVRy.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objBsO5Vo);
            vVpVRy.L$0 = str;
            vVpVRy.Z$0 = z10;
            vVpVRy.label = 1;
            objBsO5Vo = bsO5Vo(vVpVRy);
            if (objBsO5Vo == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = vVpVRy.Z$0;
            str = (String) vVpVRy.L$0;
            ResultKt.throwOnFailure(objBsO5Vo);
        }
        EventFluxVersionConfigItem eventFluxVersionConfigItem = (EventFluxVersionConfigItem) objBsO5Vo;
        Objects.toString(eventFluxVersionConfigItem);
        if (eventFluxVersionConfigItem == null) {
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean((z10 ? eventFluxVersionConfigItem.getWhitelistConfig().getSenderEvents() : eventFluxVersionConfigItem.getWhitelistConfig().getReceiverEvents()).contains(str));
    }

    public final ChatEventModel mTWLV(String str, String str2, String str3, String str4, String str5, ChatEnrichedData chatEnrichedData, String str6) {
        return new ChatEventModel(str, str2, chatEnrichedData, c1pvtY(str3), str4 == null ? "NA" : str4, str5 == null ? "NA" : str5, str6);
    }

    public final Object oyaOvpOs(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.osx7Pl0E, new HicDZW(null), continuation);
    }

    public final ChatEventModel q1ORKN(F2.MY3jR.LNd998w lNd998w, String str) {
        String strEszJ2B0a = lNd998w.eszJ2B0a();
        if (strEszJ2B0a != null) {
            return rJCQt16(strEszJ2B0a, lNd998w.eLbhX59K(), com.paytm.android.chat.Bv3FS.fk0tr(lNd998w.zDWsfFRp(), "sendId"), com.paytm.android.chat.Bv3FS.fk0tr(lNd998w.zDWsfFRp(), "customType"), lNd998w.aXYSYCVY(), str);
        }
        throw new IllegalStateException("BCK was checked before but still is null");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x014f  */
    /* JADX WARN: Code duplicated, block: B:43:0x019c  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x014f, please report this as an issue */
    public final Object qLLw0g(F2.MY3jR.RFQ3AA8 rfq3aa8, String str, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        String strEszJ2B0a;
        F2.MY3jR.RFQ3AA8 rfq3aa9;
        Object obj;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Boolean bool;
        F2.MY3jR.RFQ3AA8 rfq3aa10;
        p097d3.MY3jR mY3jR;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        F2.MY3jR.RFQ3AA8 rfq3aa11;
        NewPublishEventUseCaseImpl newPublishEventUseCaseImpl;
        Object objM429constructorimpl;
        String str19;
        String str20;
        F2.MY3jR.RFQ3AA8 rfq3aa12;
        String str21;
        Object obj2;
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
            strEszJ2B0a = rfq3aa8.eszJ2B0a();
            if (strEszJ2B0a == null) {
                throw new IllegalStateException("BCK was checked before but still is null");
            }
            String strELbhX59K = rfq3aa8.eLbhX59K();
            n1vNRFSd.L$0 = rfq3aa8;
            n1vNRFSd.L$1 = str;
            n1vNRFSd.L$2 = rfq3aa8;
            n1vNRFSd.L$3 = strEszJ2B0a;
            n1vNRFSd.L$4 = strELbhX59K;
            n1vNRFSd.label = 1;
            Object objMK94T = mK94T(false, strEszJ2B0a, n1vNRFSd);
            if (objMK94T != coroutine_suspended) {
                rfq3aa9 = rfq3aa8;
                obj = objMK94T;
                str2 = str;
                str3 = strELbhX59K;
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str11 = (String) n1vNRFSd.L$10;
                str6 = (String) n1vNRFSd.L$9;
                String str22 = (String) n1vNRFSd.L$8;
                String str23 = (String) n1vNRFSd.L$7;
                Boolean bool2 = (Boolean) n1vNRFSd.L$6;
                String str24 = (String) n1vNRFSd.L$5;
                p097d3.MY3jR mY3jR2 = (p097d3.MY3jR) n1vNRFSd.L$4;
                String str25 = (String) n1vNRFSd.L$3;
                String str26 = (String) n1vNRFSd.L$2;
                F2.MY3jR.RFQ3AA8 rfq3aa13 = (F2.MY3jR.RFQ3AA8) n1vNRFSd.L$1;
                String str27 = (String) n1vNRFSd.L$0;
                ResultKt.throwOnFailure(obj3);
                str5 = str27;
                str10 = str25;
                bool = bool2;
                rfq3aa10 = rfq3aa13;
                str4 = str22;
                str9 = str26;
                str8 = str23;
                str7 = str24;
                mY3jR = mY3jR2;
                mY3jR.eszJ2B0a(str7, bool, str8, str4, "Cannot enrich message data for channel: " + str6 + ", bck: " + str11 + ", isSender: false, is versionConfig null: " + (obj3 == null));
                return rJCQt16(str9, str10, "dummy_other", null, rfq3aa10.aXYSYCVY(), str5);
            }
            str14 = (String) n1vNRFSd.L$8;
            str13 = (String) n1vNRFSd.L$7;
            str12 = (String) n1vNRFSd.L$6;
            str16 = (String) n1vNRFSd.L$5;
            str17 = (String) n1vNRFSd.L$4;
            newPublishEventUseCaseImpl = (NewPublishEventUseCaseImpl) n1vNRFSd.L$3;
            str18 = (String) n1vNRFSd.L$2;
            rfq3aa11 = (F2.MY3jR.RFQ3AA8) n1vNRFSd.L$1;
            str15 = (String) n1vNRFSd.L$0;
            try {
                ResultKt.throwOnFailure(obj3);
                objM429constructorimpl = Result.m429constructorimpl((ChatEnrichedData) obj3);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
            }
            str19 = str15;
            NewPublishEventUseCaseImpl newPublishEventUseCaseImpl2 = newPublishEventUseCaseImpl;
            str20 = str18;
            rfq3aa12 = rfq3aa11;
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                com.paytm.android.chat.AAnYcst.MY3jR.eszJ2B0a(this.aXYSYCVY, this.zDWsfFRp, qLLw0g, "event-flux", str19, null, null, null, null, null, null, 992, null);
                this.ivfTYNl.eszJ2B0a(rfq3aa12.aXYSYCVY(), Boxing.boxBoolean(true), str19, "5", "Cannot enrich message data for event: " + rfq3aa12.aXYSYCVY() + ", bck: " + str20);
                str21 = str19;
                Unit unit = Unit.INSTANCE;
            } else {
                str21 = str19;
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                obj2 = null;
            } else {
                obj2 = objM429constructorimpl;
            }
            return newPublishEventUseCaseImpl2.mTWLV(str17, str16, str12, str13, str14, (ChatEnrichedData) obj2, str21);
        }
        String str28 = (String) n1vNRFSd.L$4;
        String str29 = (String) n1vNRFSd.L$3;
        rfq3aa9 = (F2.MY3jR.RFQ3AA8) n1vNRFSd.L$2;
        str2 = (String) n1vNRFSd.L$1;
        ResultKt.throwOnFailure(obj3);
        str3 = str28;
        obj = obj3;
        strEszJ2B0a = str29;
        if (((Boolean) obj).booleanValue()) {
            str12 = "dummy_other";
            str13 = "NA";
            String strAXYSYCVY = rfq3aa9.aXYSYCVY();
            try {
                Result.Companion companion2 = Result.INSTANCE;
                n1vNRFSd.L$0 = str2;
                n1vNRFSd.L$1 = rfq3aa9;
                n1vNRFSd.L$2 = strEszJ2B0a;
                n1vNRFSd.L$3 = this;
                n1vNRFSd.L$4 = strEszJ2B0a;
                n1vNRFSd.L$5 = str3;
                n1vNRFSd.L$6 = "dummy_other";
                n1vNRFSd.L$7 = "NA";
                n1vNRFSd.L$8 = strAXYSYCVY;
                n1vNRFSd.label = 2;
                Object objUYRSwDm = uYRSwDm(rfq3aa9, strEszJ2B0a, n1vNRFSd);
                if (objUYRSwDm != coroutine_suspended) {
                    str14 = strAXYSYCVY;
                    str15 = str2;
                    str16 = str3;
                    str17 = strEszJ2B0a;
                    str18 = str17;
                    rfq3aa11 = rfq3aa9;
                    obj3 = objUYRSwDm;
                    newPublishEventUseCaseImpl = this;
                    objM429constructorimpl = Result.m429constructorimpl((ChatEnrichedData) obj3);
                    str19 = str15;
                    NewPublishEventUseCaseImpl newPublishEventUseCaseImpl3 = newPublishEventUseCaseImpl;
                    str20 = str18;
                    rfq3aa12 = rfq3aa11;
                    if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                        com.paytm.android.chat.AAnYcst.MY3jR.eszJ2B0a(this.aXYSYCVY, this.zDWsfFRp, qLLw0g, "event-flux", str19, null, null, null, null, null, null, 992, null);
                        this.ivfTYNl.eszJ2B0a(rfq3aa12.aXYSYCVY(), Boxing.boxBoolean(true), str19, "5", "Cannot enrich message data for event: " + rfq3aa12.aXYSYCVY() + ", bck: " + str20);
                        str21 = str19;
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        str21 = str19;
                    }
                    if (Result.m435isFailureimpl(objM429constructorimpl)) {
                        obj2 = null;
                    } else {
                        obj2 = objM429constructorimpl;
                    }
                    return newPublishEventUseCaseImpl3.mTWLV(str17, str16, str12, str13, str14, (ChatEnrichedData) obj2, str21);
                }
            } catch (Throwable th3) {
                th = th3;
                str14 = strAXYSYCVY;
                str15 = str2;
                str16 = str3;
                str17 = strEszJ2B0a;
                str18 = str17;
                rfq3aa11 = rfq3aa9;
                newPublishEventUseCaseImpl = this;
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            p097d3.MY3jR mY3jR3 = this.ivfTYNl;
            String strAXYSYCVY2 = rfq3aa9.aXYSYCVY();
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            String strAXYSYCVY3 = rfq3aa9.aXYSYCVY();
            n1vNRFSd.L$0 = str2;
            n1vNRFSd.L$1 = rfq3aa9;
            n1vNRFSd.L$2 = strEszJ2B0a;
            n1vNRFSd.L$3 = str3;
            n1vNRFSd.L$4 = mY3jR3;
            n1vNRFSd.L$5 = strAXYSYCVY2;
            n1vNRFSd.L$6 = boolBoxBoolean;
            n1vNRFSd.L$7 = str2;
            str4 = "4";
            n1vNRFSd.L$8 = "4";
            n1vNRFSd.L$9 = strAXYSYCVY3;
            n1vNRFSd.L$10 = strEszJ2B0a;
            n1vNRFSd.label = 3;
            Object objBsO5Vo = bsO5Vo(n1vNRFSd);
            if (objBsO5Vo != coroutine_suspended) {
                str5 = str2;
                str6 = strAXYSYCVY3;
                str7 = strAXYSYCVY2;
                str8 = str5;
                str9 = strEszJ2B0a;
                obj3 = objBsO5Vo;
                str10 = str3;
                bool = boolBoxBoolean;
                rfq3aa10 = rfq3aa9;
                mY3jR = mY3jR3;
                str11 = str9;
                if (obj3 == null) {
                }
                mY3jR.eszJ2B0a(str7, bool, str8, str4, "Cannot enrich message data for channel: " + str6 + ", bck: " + str11 + ", isSender: false, is versionConfig null: " + (obj3 == null));
                return rJCQt16(str9, str10, "dummy_other", null, rfq3aa10.aXYSYCVY(), str5);
            }
        }
        return coroutine_suspended;
    }

    public final ChatEventModel rJCQt16(String str, String str2, String str3, String str4, String str5, String str6) {
        return new ChatEventModel(str, str2, null, c1pvtY(str3), str4 == null ? "NA" : str4, str5 == null ? "NA" : str5, str6);
    }

    public final String rtsRj(p433o2.MY3jR mY3jR, boolean z10) {
        if (mY3jR == null) {
            return null;
        }
        String bcReceiverDeepLink = mY3jR.getBcReceiverDeepLink();
        if (bcReceiverDeepLink != null && !StringsKt.isBlank(bcReceiverDeepLink) && !z10) {
            return mY3jR.getBcReceiverDeepLink();
        }
        String bcSenderDeepLink = mY3jR.getBcSenderDeepLink();
        if (bcSenderDeepLink != null && !StringsKt.isBlank(bcSenderDeepLink) && z10) {
            return mY3jR.getBcSenderDeepLink();
        }
        String bcDeepLink = mY3jR.getBcDeepLink();
        if (bcDeepLink == null || StringsKt.isBlank(bcDeepLink)) {
            return null;
        }
        return mY3jR.getBcDeepLink();
    }

    public final Object sMxPLer(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.osx7Pl0E, new Lx1jI(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0264  */
    /* JADX WARN: Code duplicated, block: B:102:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x0100  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x0137  */
    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:51:0x015f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0171  */
    /* JADX WARN: Code duplicated, block: B:57:0x017c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0184  */
    /* JADX WARN: Code duplicated, block: B:63:0x0191  */
    /* JADX WARN: Code duplicated, block: B:66:0x0199  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:85:0x0207  */
    /* JADX WARN: Code duplicated, block: B:88:0x020f  */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0226  */
    /* JADX WARN: Code duplicated, block: B:93:0x0231  */
    /* JADX WARN: Code duplicated, block: B:96:0x0239  */
    /* JADX WARN: Code duplicated, block: B:97:0x0245  */
    public final Object uTIfLNK0(F2.MY3jR.AAnYcst aAnYcst, String str, String str2, String str3, Continuation continuation) throws AAnYcst {
        XbU7b xbU7b;
        ChatChannelData chatChannelDataZDWsfFRp;
        String str4;
        String str5;
        F2.MY3jR.AAnYcst aAnYcst2;
        String str6;
        U080F u080fEszJ2B0a;
        ChatChannelData chatChannelData;
        U080F u080f;
        LastMessage lastMessage;
        Map<String, Object> data;
        Object objM429constructorimpl;
        final p433o2.MY3jR mY3jR;
        boolean zAreEqual;
        Object objSMxPLer;
        U080F u080f2;
        boolean z10;
        String str7;
        p433o2.MY3jR mY3jR2;
        ChatChannelData chatChannelData2;
        String str8;
        String str9;
        int value;
        LastMessage lastMessage2;
        long jLongValue;
        LastMessage lastMessage3;
        long jLongValue2;
        LastMessage lastMessage4;
        long jLongValue3;
        String str10;
        String channelId;
        String str11;
        Long ptt;
        long jLongValue4;
        HashMap<String, String> instrumentData;
        String str12;
        HashMap<String, String> instrumentData2;
        String str13;
        HashMap<String, String> instrumentData3;
        String str14;
        HashMap<String, String> instrumentData4;
        String str15;
        Long updatedAt;
        Long createdAt;
        Long createdAt2;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objR5PETn = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 != 0) {
            if (i11 == 1) {
                chatChannelDataZDWsfFRp = (ChatChannelData) xbU7b.L$4;
                String str16 = (String) xbU7b.L$3;
                str6 = (String) xbU7b.L$2;
                str4 = (String) xbU7b.L$1;
                aAnYcst2 = (F2.MY3jR.AAnYcst) xbU7b.L$0;
                ResultKt.throwOnFailure(objR5PETn);
                str5 = str16;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = xbU7b.Z$0;
                mY3jR2 = (p433o2.MY3jR) xbU7b.L$4;
                u080f2 = (U080F) xbU7b.L$3;
                ChatChannelData chatChannelData3 = (ChatChannelData) xbU7b.L$2;
                String str17 = (String) xbU7b.L$1;
                String str18 = (String) xbU7b.L$0;
                ResultKt.throwOnFailure(objR5PETn);
                str8 = str18;
                chatChannelData2 = chatChannelData3;
                str7 = str17;
            }
            long jLongValue5 = ((Number) objR5PETn).longValue();
            str9 = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) str8, new String[]{"_"}, false, 0, 6, (Object) null), 1);
            if (str9 != null) {
                value = Integer.parseInt(str9);
            } else {
                value = ChatEventType.GENERIC.getValue();
            }
            ChatEventType chatEventTypeEszJ2B0a = ChatEventType.INSTANCE.eszJ2B0a(value);
            lastMessage2 = chatChannelData2.getLastMessage();
            if (lastMessage2 != null || (createdAt2 = lastMessage2.getCreatedAt()) == null) {
                jLongValue = 0;
            } else {
                jLongValue = createdAt2.longValue();
            }
            lastMessage3 = chatChannelData2.getLastMessage();
            if (lastMessage3 != null || (createdAt = lastMessage3.getCreatedAt()) == null) {
                jLongValue2 = 0;
            } else {
                jLongValue2 = createdAt.longValue();
            }
            lastMessage4 = chatChannelData2.getLastMessage();
            if (lastMessage4 != null || (updatedAt = lastMessage4.getUpdatedAt()) == null) {
                jLongValue3 = 0;
            } else {
                jLongValue3 = updatedAt.longValue();
            }
            long jMax = Math.max(jLongValue2, jLongValue3) + jLongValue5;
            if (str7 == null) {
                str10 = "";
            } else {
                str10 = str7;
            }
            channelId = chatChannelData2.getChannelId();
            if (channelId == null) {
                str11 = "";
            } else {
                str11 = channelId;
            }
            String strAB0u11 = u080f2.aB0u11();
            String strE13FQ6 = u080f2.e13FQ6();
            ChatPaymentStatus chatPaymentStatusEszJ2B0a = ChatPaymentStatus.INSTANCE.eszJ2B0a(mY3jR2.getStatus());
            String txnId = mY3jR2.getTxnId();
            String amount = mY3jR2.getAmount();
            String senderNote = mY3jR2.getSenderNote();
            String receiverNote = mY3jR2.getReceiverNote();
            ptt = mY3jR2.getPtt();
            if (ptt != null) {
                jLongValue4 = ptt.longValue();
            } else {
                jLongValue4 = 0;
            }
            String rawStatus = mY3jR2.getRawStatus();
            instrumentData = mY3jR2.getInstrumentData();
            if (instrumentData != null) {
                str12 = instrumentData.get("sndr_url");
            } else {
                str12 = null;
            }
            instrumentData2 = mY3jR2.getInstrumentData();
            if (instrumentData2 != null) {
                str13 = instrumentData2.get("rec_url");
            } else {
                str13 = null;
            }
            String rrn = mY3jR2.getRrn();
            instrumentData3 = mY3jR2.getInstrumentData();
            if (instrumentData3 != null) {
                str14 = instrumentData3.get("sndr_inst_label");
            } else {
                str14 = null;
            }
            instrumentData4 = mY3jR2.getInstrumentData();
            if (instrumentData4 != null) {
                str15 = instrumentData4.get("rec_inst_label");
            } else {
                str15 = null;
            }
            ChatEnrichedData chatEnrichedData = new ChatEnrichedData(chatEventTypeEszJ2B0a, jLongValue, jMax, str11, str10, strAB0u11, strE13FQ6, z10, new ChatPaymentEventEnrichData(chatPaymentStatusEszJ2B0a, Boxing.boxLong(jLongValue4), txnId, amount, receiverNote, senderNote, rawStatus, str12, str13, rrn, str14, str15), rtsRj(mY3jR2, z10));
            T2.MY3jR.eszJ2B0a.m7KrVcu();
            return chatEnrichedData;
        }
        ResultKt.throwOnFailure(objR5PETn);
        T2.MY3jR.eszJ2B0a.uTIfLNK0();
        chatChannelDataZDWsfFRp = aAnYcst.zDWsfFRp();
        if (chatChannelDataZDWsfFRp.getChannelId() != null) {
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.dUI84;
            String channelId2 = chatChannelDataZDWsfFRp.getChannelId();
            xbU7b.L$0 = aAnYcst;
            str4 = str;
            xbU7b.L$1 = str4;
            xbU7b.L$2 = str2;
            str5 = str3;
            xbU7b.L$3 = str5;
            xbU7b.L$4 = chatChannelDataZDWsfFRp;
            xbU7b.label = 1;
            objR5PETn = rfq3aa8.r5PETn(channelId2, xbU7b);
            if (objR5PETn != coroutine_suspended) {
                aAnYcst2 = aAnYcst;
                str6 = str2;
            }
        } else {
            str4 = str;
            str5 = str3;
            aAnYcst2 = aAnYcst;
            str6 = str2;
            u080fEszJ2B0a = U080F.pXVfQS.eszJ2B0a(chatChannelDataZDWsfFRp);
            chatChannelData = chatChannelDataZDWsfFRp;
            u080f = u080fEszJ2B0a;
            lastMessage = chatChannelData.getLastMessage();
            if (lastMessage != null) {
                data = lastMessage.getData();
            } else {
                data = null;
            }
            if (data != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(AppUtilKt.sMxPLer().fromJson(AppUtilKt.sMxPLer().toJson(data), new TypeToken<p433o2.MY3jR>() { // from class: com.paytm.android.chat.usecase.eventflux.NewPublishEventUseCaseImpl$createEnrichedData$$inlined$toObjectOrDefault$1
                    }.getType()));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = null;
                }
                if (objM429constructorimpl == null) {
                    objM429constructorimpl = null;
                }
            } else {
                objM429constructorimpl = null;
            }
            mY3jR = (p433o2.MY3jR) objM429constructorimpl;
            if (mY3jR != null) {
                T2.MY3jR.eszJ2B0a.m7KrVcu();
                throw new AAnYcst(aAnYcst2.aXYSYCVY(), Boxing.boxBoolean(true), new p097d3.MY3jR.C1313MY3jR("Message data is NULL for Transaction Message", "6"));
            }
            mY3jR.setInstrumentData((HashMap) AppUtilKt.kOOHmYh("Parsing Instrument Data", new Function0() { // from class: com.paytm.android.chat.usecase.eventflux.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NewPublishEventUseCaseImpl.yxejkub(mY3jR);
                }
            }));
            zAreEqual = Intrinsics.areEqual(str6, this.oZ7qYn.getUserId());
            xbU7b.L$0 = str4;
            xbU7b.L$1 = str5;
            xbU7b.L$2 = chatChannelData;
            xbU7b.L$3 = u080f;
            xbU7b.L$4 = mY3jR;
            xbU7b.Z$0 = zAreEqual;
            xbU7b.label = 2;
            objSMxPLer = sMxPLer(xbU7b);
            if (objSMxPLer != coroutine_suspended) {
                u080f2 = u080f;
                z10 = zAreEqual;
                str7 = str5;
                mY3jR2 = mY3jR;
                objR5PETn = objSMxPLer;
                chatChannelData2 = chatChannelData;
                str8 = str4;
                long jLongValue6 = ((Number) objR5PETn).longValue();
                str9 = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) str8, new String[]{"_"}, false, 0, 6, (Object) null), 1);
                if (str9 != null) {
                    value = Integer.parseInt(str9);
                } else {
                    value = ChatEventType.GENERIC.getValue();
                }
                ChatEventType chatEventTypeEszJ2B0a2 = ChatEventType.INSTANCE.eszJ2B0a(value);
                lastMessage2 = chatChannelData2.getLastMessage();
                if (lastMessage2 != null) {
                    jLongValue = 0;
                } else {
                    jLongValue = 0;
                }
                lastMessage3 = chatChannelData2.getLastMessage();
                if (lastMessage3 != null) {
                    jLongValue2 = 0;
                } else {
                    jLongValue2 = 0;
                }
                lastMessage4 = chatChannelData2.getLastMessage();
                if (lastMessage4 != null) {
                    jLongValue3 = 0;
                } else {
                    jLongValue3 = 0;
                }
                long jMax2 = Math.max(jLongValue2, jLongValue3) + jLongValue6;
                if (str7 == null) {
                    str10 = "";
                } else {
                    str10 = str7;
                }
                channelId = chatChannelData2.getChannelId();
                if (channelId == null) {
                    str11 = "";
                } else {
                    str11 = channelId;
                }
                String strAB0u12 = u080f2.aB0u11();
                String strE13FQ7 = u080f2.e13FQ6();
                ChatPaymentStatus chatPaymentStatusEszJ2B0a2 = ChatPaymentStatus.INSTANCE.eszJ2B0a(mY3jR2.getStatus());
                String txnId2 = mY3jR2.getTxnId();
                String amount2 = mY3jR2.getAmount();
                String senderNote2 = mY3jR2.getSenderNote();
                String receiverNote2 = mY3jR2.getReceiverNote();
                ptt = mY3jR2.getPtt();
                if (ptt != null) {
                    jLongValue4 = ptt.longValue();
                } else {
                    jLongValue4 = 0;
                }
                String rawStatus2 = mY3jR2.getRawStatus();
                instrumentData = mY3jR2.getInstrumentData();
                if (instrumentData != null) {
                    str12 = instrumentData.get("sndr_url");
                } else {
                    str12 = null;
                }
                instrumentData2 = mY3jR2.getInstrumentData();
                if (instrumentData2 != null) {
                    str13 = instrumentData2.get("rec_url");
                } else {
                    str13 = null;
                }
                String rrn2 = mY3jR2.getRrn();
                instrumentData3 = mY3jR2.getInstrumentData();
                if (instrumentData3 != null) {
                    str14 = instrumentData3.get("sndr_inst_label");
                } else {
                    str14 = null;
                }
                instrumentData4 = mY3jR2.getInstrumentData();
                if (instrumentData4 != null) {
                    str15 = instrumentData4.get("rec_inst_label");
                } else {
                    str15 = null;
                }
                ChatEnrichedData chatEnrichedData2 = new ChatEnrichedData(chatEventTypeEszJ2B0a2, jLongValue, jMax2, str11, str10, strAB0u12, strE13FQ7, z10, new ChatPaymentEventEnrichData(chatPaymentStatusEszJ2B0a2, Boxing.boxLong(jLongValue4), txnId2, amount2, receiverNote2, senderNote2, rawStatus2, str12, str13, rrn2, str14, str15), rtsRj(mY3jR2, z10));
                T2.MY3jR.eszJ2B0a.m7KrVcu();
                return chatEnrichedData2;
            }
        }
        return coroutine_suspended;
        u080fEszJ2B0a = (U080F) objR5PETn;
        if (u080fEszJ2B0a == null) {
            u080fEszJ2B0a = U080F.pXVfQS.eszJ2B0a(chatChannelDataZDWsfFRp);
        }
        chatChannelData = chatChannelDataZDWsfFRp;
        u080f = u080fEszJ2B0a;
        lastMessage = chatChannelData.getLastMessage();
        if (lastMessage != null) {
            data = lastMessage.getData();
        } else {
            data = null;
        }
        if (data != null) {
            Result.Companion companion3 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(AppUtilKt.sMxPLer().fromJson(AppUtilKt.sMxPLer().toJson(data), new TypeToken<p433o2.MY3jR>() { // from class: com.paytm.android.chat.usecase.eventflux.NewPublishEventUseCaseImpl$createEnrichedData$$inlined$toObjectOrDefault$1
            }.getType()));
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            if (objM429constructorimpl == null) {
                objM429constructorimpl = null;
            }
        } else {
            objM429constructorimpl = null;
        }
        mY3jR = (p433o2.MY3jR) objM429constructorimpl;
        if (mY3jR != null) {
            T2.MY3jR.eszJ2B0a.m7KrVcu();
            throw new AAnYcst(aAnYcst2.aXYSYCVY(), Boxing.boxBoolean(true), new p097d3.MY3jR.C1313MY3jR("Message data is NULL for Transaction Message", "6"));
        }
        mY3jR.setInstrumentData((HashMap) AppUtilKt.kOOHmYh("Parsing Instrument Data", new Function0() { // from class: com.paytm.android.chat.usecase.eventflux.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NewPublishEventUseCaseImpl.yxejkub(mY3jR);
            }
        }));
        zAreEqual = Intrinsics.areEqual(str6, this.oZ7qYn.getUserId());
        xbU7b.L$0 = str4;
        xbU7b.L$1 = str5;
        xbU7b.L$2 = chatChannelData;
        xbU7b.L$3 = u080f;
        xbU7b.L$4 = mY3jR;
        xbU7b.Z$0 = zAreEqual;
        xbU7b.label = 2;
        objSMxPLer = sMxPLer(xbU7b);
        if (objSMxPLer != coroutine_suspended) {
            u080f2 = u080f;
            z10 = zAreEqual;
            str7 = str5;
            mY3jR2 = mY3jR;
            objR5PETn = objSMxPLer;
            chatChannelData2 = chatChannelData;
            str8 = str4;
            long jLongValue7 = ((Number) objR5PETn).longValue();
            str9 = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) str8, new String[]{"_"}, false, 0, 6, (Object) null), 1);
            if (str9 != null) {
                value = Integer.parseInt(str9);
            } else {
                value = ChatEventType.GENERIC.getValue();
            }
            ChatEventType chatEventTypeEszJ2B0a3 = ChatEventType.INSTANCE.eszJ2B0a(value);
            lastMessage2 = chatChannelData2.getLastMessage();
            if (lastMessage2 != null) {
                jLongValue = 0;
            } else {
                jLongValue = 0;
            }
            lastMessage3 = chatChannelData2.getLastMessage();
            if (lastMessage3 != null) {
                jLongValue2 = 0;
            } else {
                jLongValue2 = 0;
            }
            lastMessage4 = chatChannelData2.getLastMessage();
            if (lastMessage4 != null) {
                jLongValue3 = 0;
            } else {
                jLongValue3 = 0;
            }
            long jMax3 = Math.max(jLongValue2, jLongValue3) + jLongValue7;
            if (str7 == null) {
                str10 = "";
            } else {
                str10 = str7;
            }
            channelId = chatChannelData2.getChannelId();
            if (channelId == null) {
                str11 = "";
            } else {
                str11 = channelId;
            }
            String strAB0u13 = u080f2.aB0u11();
            String strE13FQ8 = u080f2.e13FQ6();
            ChatPaymentStatus chatPaymentStatusEszJ2B0a3 = ChatPaymentStatus.INSTANCE.eszJ2B0a(mY3jR2.getStatus());
            String txnId3 = mY3jR2.getTxnId();
            String amount3 = mY3jR2.getAmount();
            String senderNote3 = mY3jR2.getSenderNote();
            String receiverNote3 = mY3jR2.getReceiverNote();
            ptt = mY3jR2.getPtt();
            if (ptt != null) {
                jLongValue4 = ptt.longValue();
            } else {
                jLongValue4 = 0;
            }
            String rawStatus3 = mY3jR2.getRawStatus();
            instrumentData = mY3jR2.getInstrumentData();
            if (instrumentData != null) {
                str12 = instrumentData.get("sndr_url");
            } else {
                str12 = null;
            }
            instrumentData2 = mY3jR2.getInstrumentData();
            if (instrumentData2 != null) {
                str13 = instrumentData2.get("rec_url");
            } else {
                str13 = null;
            }
            String rrn3 = mY3jR2.getRrn();
            instrumentData3 = mY3jR2.getInstrumentData();
            if (instrumentData3 != null) {
                str14 = instrumentData3.get("sndr_inst_label");
            } else {
                str14 = null;
            }
            instrumentData4 = mY3jR2.getInstrumentData();
            if (instrumentData4 != null) {
                str15 = instrumentData4.get("rec_inst_label");
            } else {
                str15 = null;
            }
            ChatEnrichedData chatEnrichedData3 = new ChatEnrichedData(chatEventTypeEszJ2B0a3, jLongValue, jMax3, str11, str10, strAB0u13, strE13FQ8, z10, new ChatPaymentEventEnrichData(chatPaymentStatusEszJ2B0a3, Boxing.boxLong(jLongValue4), txnId3, amount3, receiverNote3, senderNote3, rawStatus3, str12, str13, rrn3, str14, str15), rtsRj(mY3jR2, z10));
            T2.MY3jR.eszJ2B0a.m7KrVcu();
            return chatEnrichedData3;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object uYRSwDm(F2.MY3jR.RFQ3AA8 rfq3aa8, String str, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        F2.MY3jR.RFQ3AA8 rfq3aa9;
        Object objOyaOvpOs;
        String str2;
        long jLongValue;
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
        Object obj = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            T2.MY3jR.eszJ2B0a.uTIfLNK0();
            rfq3aa9 = rfq3aa8;
            w7Cnq5.L$0 = rfq3aa9;
            w7Cnq5.L$1 = str;
            w7Cnq5.label = 1;
            objOyaOvpOs = oyaOvpOs(w7Cnq5);
            if (objOyaOvpOs == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) w7Cnq5.L$1;
            F2.MY3jR.RFQ3AA8 rfq3aa10 = (F2.MY3jR.RFQ3AA8) w7Cnq5.L$0;
            ResultKt.throwOnFailure(obj);
            objOyaOvpOs = obj;
            rfq3aa9 = rfq3aa10;
            str2 = str3;
        }
        long jLongValue2 = ((Number) objOyaOvpOs).longValue();
        String str4 = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) str2, new String[]{"_"}, false, 0, 6, (Object) null), 1);
        ChatEventType chatEventTypeEszJ2B0a = ChatEventType.INSTANCE.eszJ2B0a(str4 != null ? Integer.parseInt(str4) : ChatEventType.GENERIC.getValue());
        Long lJAM6dcNA = com.paytm.android.chat.Bv3FS.jAM6dcNA(rfq3aa9.zDWsfFRp(), PayUtility.CREATED_AT);
        long jLongValue3 = lJAM6dcNA != null ? lJAM6dcNA.longValue() : 0L;
        Long lJAM6dcNA2 = com.paytm.android.chat.Bv3FS.jAM6dcNA(rfq3aa9.zDWsfFRp(), "expireOn");
        if (lJAM6dcNA2 != null) {
            jLongValue = lJAM6dcNA2.longValue();
        } else {
            Long lJAM6dcNA3 = com.paytm.android.chat.Bv3FS.jAM6dcNA(rfq3aa9.zDWsfFRp(), PayUtility.CREATED_AT);
            jLongValue = jLongValue2 + (lJAM6dcNA3 != null ? lJAM6dcNA3.longValue() : 0L);
        }
        String strAXYSYCVY = rfq3aa9.aXYSYCVY();
        String str5 = strAXYSYCVY == null ? "" : strAXYSYCVY;
        String strAXYSYCVY2 = rfq3aa9.aXYSYCVY();
        String str6 = strAXYSYCVY2 == null ? "" : strAXYSYCVY2;
        String strFk0tr = com.paytm.android.chat.Bv3FS.fk0tr(rfq3aa9.zDWsfFRp(), "name");
        ChatEnrichedData chatEnrichedData = new ChatEnrichedData(chatEventTypeEszJ2B0a, jLongValue3, jLongValue, str6, str5, strFk0tr == null ? "" : strFk0tr, com.paytm.android.chat.Bv3FS.fk0tr(rfq3aa9.zDWsfFRp(), "logo"), false, new ChatPaymentEventEnrichData(n84TFkA9(com.paytm.android.chat.Bv3FS.fk0tr(rfq3aa9.zDWsfFRp(), "r_sts")), null, com.paytm.android.chat.Bv3FS.fk0tr(rfq3aa9.zDWsfFRp(), "txnId"), com.paytm.android.chat.Bv3FS.fk0tr(rfq3aa9.zDWsfFRp(), "amount"), com.paytm.android.chat.Bv3FS.fk0tr(rfq3aa9.zDWsfFRp(), "rtsn"), null, com.paytm.android.chat.Bv3FS.fk0tr(rfq3aa9.zDWsfFRp(), "r_sts"), null, null, com.paytm.android.chat.Bv3FS.fk0tr(rfq3aa9.zDWsfFRp(), "rrn"), null, null), null);
        T2.MY3jR.eszJ2B0a.m7KrVcu();
        return chatEnrichedData;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0205  */
    /* JADX WARN: Code duplicated, block: B:68:0x0239  */
    /* JADX WARN: Code duplicated, block: B:69:0x023b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0290  */
    /* JADX WARN: Code duplicated, block: B:78:0x0293  */
    /* JADX WARN: Code duplicated, block: B:81:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:82:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0205, please report this as an issue */
    public final Object zPJpxWz(F2.MY3jR.AAnYcst aAnYcst, String str, Continuation continuation) {
        LNd998w lNd998w;
        boolean z10;
        F2.MY3jR.AAnYcst aAnYcst2;
        boolean z11;
        String str2;
        Object obj;
        String str3;
        String str4;
        String str5;
        Sender sender;
        String str6;
        boolean z12;
        p097d3.MY3jR mY3jR;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        F2.MY3jR.AAnYcst aAnYcst3;
        String str13;
        Boolean bool;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        NewPublishEventUseCaseImpl newPublishEventUseCaseImpl;
        F2.MY3jR.AAnYcst aAnYcst4;
        Object objM429constructorimpl;
        String str22;
        Throwable thM432exceptionOrNullimpl;
        Object obj2;
        boolean z13;
        LastMessage lastMessage;
        String customType;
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
        LNd998w lNd998w2 = lNd998w;
        Object obj3 = lNd998w2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w2.label;
        if (i11 == 0) {
            z10 = false;
            ResultKt.throwOnFailure(obj3);
            String strEszJ2B0a = aAnYcst.eszJ2B0a();
            if (strEszJ2B0a == null) {
                throw new IllegalStateException("BCK was checked before but still is null");
            }
            String strELbhX59K = aAnYcst.eLbhX59K();
            LastMessage lastMessage2 = aAnYcst.zDWsfFRp().getLastMessage();
            String userId = (lastMessage2 == null || (sender = lastMessage2.getSender()) == null) ? null : sender.getUserId();
            boolean zAreEqual = Intrinsics.areEqual(userId, this.oZ7qYn.getUserId());
            lNd998w2.L$0 = aAnYcst;
            lNd998w2.L$1 = str;
            lNd998w2.L$2 = aAnYcst;
            lNd998w2.L$3 = strEszJ2B0a;
            lNd998w2.L$4 = strELbhX59K;
            lNd998w2.L$5 = userId;
            lNd998w2.Z$0 = zAreEqual;
            lNd998w2.label = 1;
            Object objMK94T = mK94T(zAreEqual, strEszJ2B0a, lNd998w2);
            if (objMK94T != coroutine_suspended) {
                aAnYcst2 = aAnYcst;
                z11 = zAreEqual;
                str2 = userId;
                obj = objMK94T;
                str3 = str;
                str4 = strEszJ2B0a;
                str5 = strELbhX59K;
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                str21 = (String) lNd998w2.L$8;
                str20 = (String) lNd998w2.L$7;
                str17 = (String) lNd998w2.L$6;
                str18 = (String) lNd998w2.L$5;
                str15 = (String) lNd998w2.L$4;
                newPublishEventUseCaseImpl = (NewPublishEventUseCaseImpl) lNd998w2.L$3;
                str16 = (String) lNd998w2.L$2;
                aAnYcst4 = (F2.MY3jR.AAnYcst) lNd998w2.L$1;
                str19 = (String) lNd998w2.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    objM429constructorimpl = Result.m429constructorimpl((ChatEnrichedData) obj3);
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                }
                String str23 = str21;
                String str24 = str20;
                String str25 = str17;
                str22 = str19;
                String str26 = str18;
                String str27 = str15;
                NewPublishEventUseCaseImpl newPublishEventUseCaseImpl2 = newPublishEventUseCaseImpl;
                thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                if (thM432exceptionOrNullimpl != null) {
                    com.paytm.android.chat.AAnYcst.MY3jR.eszJ2B0a(this.aXYSYCVY, this.zDWsfFRp, qLLw0g, "event-flux", str22, null, null, null, null, null, null, 992, null);
                    if (thM432exceptionOrNullimpl instanceof AAnYcst) {
                        AAnYcst aAnYcst5 = (AAnYcst) thM432exceptionOrNullimpl;
                        this.ivfTYNl.eszJ2B0a(aAnYcst5.getUid(), aAnYcst5.getShouldEnrichData(), str22, aAnYcst5.getError().eszJ2B0a(), aAnYcst5.getError().aXYSYCVY());
                    } else {
                        this.ivfTYNl.eszJ2B0a(aAnYcst4.aXYSYCVY(), Boxing.boxBoolean(true), str22, "5", "Cannot enrich message data for event: " + aAnYcst4.aXYSYCVY() + ", bck: " + str16);
                    }
                    Unit unit = Unit.INSTANCE;
                }
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    obj2 = null;
                } else {
                    obj2 = objM429constructorimpl;
                }
                return newPublishEventUseCaseImpl2.mTWLV(str27, str26, str25, str24, str23, (ChatEnrichedData) obj2, str22);
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z11 = lNd998w2.Z$0;
            str6 = (String) lNd998w2.L$11;
            str13 = (String) lNd998w2.L$10;
            String str28 = (String) lNd998w2.L$9;
            String str29 = (String) lNd998w2.L$8;
            Boolean bool2 = (Boolean) lNd998w2.L$7;
            String str30 = (String) lNd998w2.L$6;
            mY3jR = (p097d3.MY3jR) lNd998w2.L$5;
            String str31 = (String) lNd998w2.L$4;
            z10 = false;
            str9 = (String) lNd998w2.L$3;
            String str32 = (String) lNd998w2.L$2;
            F2.MY3jR.AAnYcst aAnYcst6 = (F2.MY3jR.AAnYcst) lNd998w2.L$1;
            String str33 = (String) lNd998w2.L$0;
            ResultKt.throwOnFailure(obj3);
            str10 = str33;
            str7 = str32;
            str11 = str30;
            str12 = str28;
            str8 = str31;
            z12 = true;
            aAnYcst3 = aAnYcst6;
            bool = bool2;
            str3 = str29;
            p097d3.MY3jR mY3jR2 = mY3jR;
            if (obj3 == null) {
                z13 = z12;
            } else {
                z13 = z10;
            }
            mY3jR2.eszJ2B0a(str11, bool, str3, str12, "Cannot enrich message data for channel: " + str13 + ", bck: " + str6 + ", isSender: " + z11 + ", is versionConfig null: " + z13);
            lastMessage = aAnYcst3.zDWsfFRp().getLastMessage();
            if (lastMessage != null) {
                customType = lastMessage.getCustomType();
            } else {
                customType = null;
            }
            return rJCQt16(str7, str9, str8, customType, aAnYcst3.ivfTYNl(), str10);
        }
        z10 = false;
        z11 = lNd998w2.Z$0;
        String str34 = (String) lNd998w2.L$5;
        String str35 = (String) lNd998w2.L$4;
        String str36 = (String) lNd998w2.L$3;
        F2.MY3jR.AAnYcst aAnYcst7 = (F2.MY3jR.AAnYcst) lNd998w2.L$2;
        str3 = (String) lNd998w2.L$1;
        ResultKt.throwOnFailure(obj3);
        obj = obj3;
        aAnYcst2 = aAnYcst7;
        str4 = str36;
        str5 = str35;
        str2 = str34;
        if (((Boolean) obj).booleanValue()) {
            LastMessage lastMessage3 = aAnYcst2.zDWsfFRp().getLastMessage();
            String customType2 = lastMessage3 != null ? lastMessage3.getCustomType() : null;
            String strIvfTYNl = aAnYcst2.ivfTYNl();
            if (strIvfTYNl == null) {
                strIvfTYNl = "NA";
            }
            String str37 = strIvfTYNl;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                String strAXYSYCVY = aAnYcst2.aXYSYCVY();
                lNd998w2.L$0 = str3;
                lNd998w2.L$1 = aAnYcst2;
                lNd998w2.L$2 = str4;
                lNd998w2.L$3 = this;
                lNd998w2.L$4 = str4;
                lNd998w2.L$5 = str5;
                lNd998w2.L$6 = str2;
                lNd998w2.L$7 = customType2;
                lNd998w2.L$8 = str37;
                lNd998w2.label = 2;
                str14 = str4;
                try {
                    Object objUTIfLNK0 = uTIfLNK0(aAnYcst2, str14, str2, strAXYSYCVY, lNd998w2);
                    if (objUTIfLNK0 != coroutine_suspended) {
                        str15 = str14;
                        str16 = str15;
                        str17 = str2;
                        str18 = str5;
                        str19 = str3;
                        str20 = customType2;
                        str21 = str37;
                        newPublishEventUseCaseImpl = this;
                        aAnYcst4 = aAnYcst2;
                        obj3 = objUTIfLNK0;
                        objM429constructorimpl = Result.m429constructorimpl((ChatEnrichedData) obj3);
                        String str210 = str21;
                        String str211 = str20;
                        String str212 = str17;
                        str22 = str19;
                        String str213 = str18;
                        String str214 = str15;
                        NewPublishEventUseCaseImpl newPublishEventUseCaseImpl3 = newPublishEventUseCaseImpl;
                        thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                        if (thM432exceptionOrNullimpl != null) {
                            com.paytm.android.chat.AAnYcst.MY3jR.eszJ2B0a(this.aXYSYCVY, this.zDWsfFRp, qLLw0g, "event-flux", str22, null, null, null, null, null, null, 992, null);
                            if (thM432exceptionOrNullimpl instanceof AAnYcst) {
                                AAnYcst aAnYcst8 = (AAnYcst) thM432exceptionOrNullimpl;
                                this.ivfTYNl.eszJ2B0a(aAnYcst8.getUid(), aAnYcst8.getShouldEnrichData(), str22, aAnYcst8.getError().eszJ2B0a(), aAnYcst8.getError().aXYSYCVY());
                            } else {
                                this.ivfTYNl.eszJ2B0a(aAnYcst4.aXYSYCVY(), Boxing.boxBoolean(true), str22, "5", "Cannot enrich message data for event: " + aAnYcst4.aXYSYCVY() + ", bck: " + str16);
                            }
                            Unit unit2 = Unit.INSTANCE;
                        }
                        if (Result.m435isFailureimpl(objM429constructorimpl)) {
                            obj2 = null;
                        } else {
                            obj2 = objM429constructorimpl;
                        }
                        return newPublishEventUseCaseImpl3.mTWLV(str214, str213, str212, str211, str210, (ChatEnrichedData) obj2, str22);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str15 = str14;
                    str16 = str15;
                    str17 = str2;
                    str18 = str5;
                    str19 = str3;
                    str20 = customType2;
                    str21 = str37;
                    newPublishEventUseCaseImpl = this;
                    aAnYcst4 = aAnYcst2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
                str14 = str4;
            }
        } else {
            str6 = str4;
            z12 = true;
            mY3jR = this.ivfTYNl;
            String strAXYSYCVY2 = aAnYcst2.aXYSYCVY();
            Boolean boolBoxBoolean = Boxing.boxBoolean(z10);
            String channelId = aAnYcst2.zDWsfFRp().getChannelId();
            lNd998w2.L$0 = str3;
            lNd998w2.L$1 = aAnYcst2;
            lNd998w2.L$2 = str6;
            lNd998w2.L$3 = str5;
            lNd998w2.L$4 = str2;
            lNd998w2.L$5 = mY3jR;
            lNd998w2.L$6 = strAXYSYCVY2;
            lNd998w2.L$7 = boolBoxBoolean;
            lNd998w2.L$8 = str3;
            lNd998w2.L$9 = "4";
            lNd998w2.L$10 = channelId;
            lNd998w2.L$11 = str6;
            lNd998w2.Z$0 = z11;
            lNd998w2.label = 3;
            Object objBsO5Vo = bsO5Vo(lNd998w2);
            if (objBsO5Vo != coroutine_suspended) {
                str7 = str6;
                str8 = str2;
                str9 = str5;
                str10 = str3;
                str11 = strAXYSYCVY2;
                str12 = "4";
                aAnYcst3 = aAnYcst2;
                obj3 = objBsO5Vo;
                str13 = channelId;
                bool = boolBoxBoolean;
                p097d3.MY3jR mY3jR3 = mY3jR;
                if (obj3 == null) {
                    z13 = z12;
                } else {
                    z13 = z10;
                }
                mY3jR3.eszJ2B0a(str11, bool, str3, str12, "Cannot enrich message data for channel: " + str13 + ", bck: " + str6 + ", isSender: " + z11 + ", is versionConfig null: " + z13);
                lastMessage = aAnYcst3.zDWsfFRp().getLastMessage();
                if (lastMessage != null) {
                    customType = lastMessage.getCustomType();
                } else {
                    customType = null;
                }
                return rJCQt16(str7, str9, str8, customType, aAnYcst3.ivfTYNl(), str10);
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eImdmIyv(F2.MY3jR mY3jR, String str, Continuation continuation) {
        Bv3FS bv3FS;
        Exception exc;
        String str2;
        AAnYcst aAnYcst;
        String str3;
        if (continuation instanceof Bv3FS) {
            bv3FS = (Bv3FS) continuation;
            int i10 = bv3FS.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bv3FS.label = i10 - Integer.MIN_VALUE;
            } else {
                bv3FS = new Bv3FS(continuation);
            }
        } else {
            bv3FS = new Bv3FS(continuation);
        }
        Object objETQUrp = bv3FS.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = bv3FS.label;
        boolean z10 = true;
        try {
            try {
                if (i11 == 0) {
                    ResultKt.throwOnFailure(objETQUrp);
                    bv3FS.L$0 = mY3jR;
                    bv3FS.L$1 = str;
                    bv3FS.label = 1;
                    objETQUrp = eTQUrp(mY3jR, str, bv3FS);
                    if (objETQUrp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) bv3FS.L$1;
                    mY3jR = (F2.MY3jR) bv3FS.L$0;
                    ResultKt.throwOnFailure(objETQUrp);
                }
                String str4 = str;
                try {
                    ChatEventModel chatEventModel = (ChatEventModel) objETQUrp;
                    Objects.toString(chatEventModel);
                    p097d3.MY3jR mY3jR2 = this.ivfTYNl;
                    String strAXYSYCVY = mY3jR.aXYSYCVY();
                    if (chatEventModel.getEnrichedData() == null) {
                        z10 = false;
                    }
                    mY3jR2.eszJ2B0a(strAXYSYCVY, Boxing.boxBoolean(z10), str4, fsCaRAQgJwKsm.xrhixVaw, "sending event to MT");
                    this.aXYSYCVY.gOqrBax(chatEventModel);
                } catch (AAnYcst e10) {
                    aAnYcst = e10;
                    str3 = str4;
                    this.ivfTYNl.eszJ2B0a(aAnYcst.getUid(), aAnYcst.getShouldEnrichData(), str3, aAnYcst.getError().eszJ2B0a(), aAnYcst.getError().aXYSYCVY());
                } catch (Exception e11) {
                    exc = e11;
                    str2 = str4;
                    this.ivfTYNl.eszJ2B0a(mY3jR.aXYSYCVY(), null, str2, "5", "Exception in processing event for eventflux: " + exc.getMessage());
                }
            } catch (AAnYcst e12) {
                aAnYcst = e12;
                str3 = str;
            } catch (Exception e13) {
                exc = e13;
                str2 = str;
            }
        } catch (RFQ3AA8 unused) {
        }
        return Unit.INSTANCE;
    }

    public final ChatPaymentStatus n84TFkA9(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -814438578:
                if (str.equals("REQUESTED")) {
                    return ChatPaymentStatus.SUCCESS;
                }
                return null;
            case -591252731:
                if (str.equals("EXPIRED")) {
                    return ChatPaymentStatus.EXPIRE;
                }
                return null;
            case -368591510:
                if (str.equals("FAILURE")) {
                    return ChatPaymentStatus.FAILURE;
                }
                return null;
            case 1350822958:
                if (str.equals(lOwuPvixBgDWa.auRmJANgKlhMoO)) {
                    return ChatPaymentStatus.DECLINE;
                }
                return null;
            case 1545304004:
                if (str.equals(TxNotifyData.UPI_STATUS_MARK_AS_SPAM)) {
                    return ChatPaymentStatus.MARK_AS_SPAM;
                }
                return null;
            default:
                return null;
        }
    }
}
