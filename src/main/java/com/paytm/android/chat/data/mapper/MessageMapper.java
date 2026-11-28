package com.paytm.android.chat.data.mapper;

import G2.VI3TfJlk;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ItX6BnZf;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.ZKBAd;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.AXWzg4r;
import com.paytm.android.chat.Gyx10a;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.messages.H8UuVVi;
import com.paytm.android.chat.data.models.messages.IMpOqqn;
import com.paytm.android.chat.data.models.messages.SplitStatus;
import com.paytm.android.chat.data.models.messages.XR9Xco;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.android.chat.utils.GMtmhHQ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import p217h2.RNKsLmd;
import p217h2.TaggingSendbirdConfig;
import p217h2.TransferCardsConfiguration;
import p402n2.PaymentStatusData;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MessageMapper {
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR aXYSYCVY;
    public final S2.MY3jR dUI84;
    public final p126e3.LNd998w eLbhX59K;
    public final Gson eszJ2B0a;
    public final com.paytm.android.chat.AAnYcst ivfTYNl;
    public final List mTWLV;
    public final U080F oZ7qYn;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 osx7Pl0E;
    public final Lazy q1ORKN;
    public final Lazy qLLw0g;
    public final Lazy rjljd6i;
    public final Map uTIfLNK0;
    public final HashMap uYRSwDm;
    public ReceiverUserState yxejkub;
    public final com.paytm.android.chat.data.MY3jR zDWsfFRp;
    public final Lazy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[SplitStatus.values().length];
            try {
                iArr[SplitStatus.PAID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[XR9Xco.values().length];
            try {
                iArr2[XR9Xco.SPLIT_TYPE_ME.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[XR9Xco.SPLIT_TYPE_OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[XR9Xco.SPLIT_TYPE_ME_NOT_INCLUDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sbId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$sbId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MessageMapper.this.new LNd998w(this.$sbId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = MessageMapper.this.osx7Pl0E;
                String str = this.$sbId;
                this.label = 1;
                obj = rfq3aa8.eLbhX59K(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p552s2.RFQ3AA8 rfq3aa9 = (p552s2.RFQ3AA8) obj;
            if (rfq3aa9 != null) {
                return rfq3aa9.aXYSYCVY();
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        MessageMapper eszJ2B0a(U080F u080f);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sbId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$sbId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MessageMapper.this.new RFQ3AA8(this.$sbId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = MessageMapper.this.osx7Pl0E;
                String str = this.$sbId;
                this.label = 1;
                obj = rfq3aa8.eLbhX59K(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p552s2.RFQ3AA8 rfq3aa9 = (p552s2.RFQ3AA8) obj;
            if (rfq3aa9 != null) {
                return rfq3aa9.aXYSYCVY();
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MessageMapper(Gson gson, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, p126e3.LNd998w utility, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.AAnYcst communicator, com.paytm.android.chat.data.repository.RFQ3AA8 repository, S2.MY3jR sessionManager, U080F channel) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.eszJ2B0a = gson;
        this.aXYSYCVY = prefs;
        this.eLbhX59K = utility;
        this.zDWsfFRp = configStore;
        this.ivfTYNl = communicator;
        this.osx7Pl0E = repository;
        this.dUI84 = sessionManager;
        this.oZ7qYn = channel;
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.mapper.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MessageMapper.aNB31q(this.njNibPNp);
            }
        });
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.mapper.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MessageMapper.sVizei(this.njNibPNp);
            }
        });
        this.qLLw0g = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.mapper.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MessageMapper.ydGaB1bU(this.njNibPNp);
            }
        });
        this.q1ORKN = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.mapper.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MessageMapper.m7KrVcu(this.njNibPNp);
            }
        });
        this.uTIfLNK0 = new LinkedHashMap();
        this.uYRSwDm = new HashMap();
        ReceiverUserState receiverUserState = null;
        if (!channel.gGesuy64()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                LruCache lruCacheIvfTYNl = sessionManager.ivfTYNl();
                VI3TfJlk vI3TfJlkGbFHS2 = channel.gbFHS2();
                objM429constructorimpl = Result.m429constructorimpl((ReceiverUserState) lruCacheIvfTYNl.get(vI3TfJlkGbFHS2 != null ? vI3TfJlkGbFHS2.eszJ2B0a() : null));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            receiverUserState = (ReceiverUserState) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }
        this.yxejkub = receiverUserState;
        wtGiK9b().uYRSwDm(this.yxejkub);
        wtGiK9b().uTIfLNK0(this.oZ7qYn);
        this.mTWLV = CollectionsKt.listOf((Object[]) new ChatMessageState[]{ChatMessageState.UNKNOWN, ChatMessageState.FAILED, ChatMessageState.SENDING, ChatMessageState.CANCELED});
    }

    public static final GMtmhHQ aNB31q(MessageMapper messageMapper) {
        return new GMtmhHQ(messageMapper.zDWsfFRp.o2Yc6s8().canUserSeeSplitOnMessageList(messageMapper.aXYSYCVY.eImdmIyv()), messageMapper.zDWsfFRp.zPJpxWz().contains(messageMapper.aXYSYCVY.eImdmIyv()), messageMapper.zDWsfFRp.nyeBEo(), messageMapper.zDWsfFRp.n84TFkA9(), new Function0() { // from class: com.paytm.android.chat.data.mapper.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(MessageMapper.fIz14cTt());
            }
        });
    }

    public static final String ceTXybVl(MessageMapper messageMapper, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return messageMapper.ivfTYNl.zDWsfFRp(key);
    }

    public static final boolean fIz14cTt() {
        return false;
    }

    public static final TransferCardsConfiguration m7KrVcu(MessageMapper messageMapper) {
        return messageMapper.zDWsfFRp.iQPti();
    }

    public static final String mTWLV(SFMiYa sFMiYa, String key) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap mapELbhX59K = sFMiYa.eLbhX59K();
        return (mapELbhX59K == null || (str = (String) mapELbhX59K.get(key)) == null) ? "" : str;
    }

    public static final String nyeBEo(SFMiYa sFMiYa, String key) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap mapELbhX59K = sFMiYa.eLbhX59K();
        return (mapELbhX59K == null || (str = (String) mapELbhX59K.get(key)) == null) ? "" : str;
    }

    public static final TaggingSendbirdConfig sVizei(MessageMapper messageMapper) {
        return messageMapper.zDWsfFRp.htsFy();
    }

    public static final String uYRSwDm(MessageMapper messageMapper, String sbId) {
        Intrinsics.checkNotNullParameter(sbId, "sbId");
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO((String) messageMapper.uTIfLNK0.get(sbId));
        if (strGA0EO == null && (strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO((String) kotlinx.coroutines.JQAVH.aXYSYCVY(null, messageMapper.new RFQ3AA8(sbId, null), 1, null))) != null) {
            messageMapper.uTIfLNK0.put(sbId, strGA0EO);
        }
        return strGA0EO;
    }

    public static final RNKsLmd ydGaB1bU(MessageMapper messageMapper) {
        return messageMapper.zDWsfFRp.eTQUrp();
    }

    public static final String yxejkub(MessageMapper messageMapper, String sbId) {
        Intrinsics.checkNotNullParameter(sbId, "sbId");
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO((String) messageMapper.uTIfLNK0.get(sbId));
        if (strGA0EO == null && (strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO((String) kotlinx.coroutines.JQAVH.aXYSYCVY(null, messageMapper.new LNd998w(sbId, null), 1, null))) != null) {
            messageMapper.uTIfLNK0.put(sbId, strGA0EO);
        }
        return strGA0EO;
    }

    public final String bsO5Vo(boolean z10, com.paytm.android.chat.data.models.messages.LNd998w.MY3jR mY3jR) {
        if (z10 && !TextUtils.isEmpty(mY3jR.getS_ds())) {
            return mY3jR.getS_ds();
        }
        if (!z10 && !TextUtils.isEmpty(mY3jR.getR_ds())) {
            return mY3jR.getR_ds();
        }
        if (TextUtils.isEmpty(mY3jR.getDesc())) {
            return null;
        }
        return mY3jR.getDesc();
    }

    public final String c1pvtY(boolean z10, String str, String str2, String str3) {
        if (z10 && str != null && !StringsKt.isBlank(str)) {
            return str;
        }
        if (z10 || str2 == null || StringsKt.isBlank(str2)) {
            return (str3 == null || StringsKt.isBlank(str3)) ? "" : str3;
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x008e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    public final C2.GU39Hcg d3penA(p402n2.JQAVH jqavh, p701x2.LNd998w lNd998w) {
        String strGA0EO;
        String str;
        String strOZ7qYn;
        String strGA0EO2;
        String content;
        String str2;
        boolean zAreEqual = Intrinsics.areEqual(this.aXYSYCVY.getUserId(), jqavh.getUserId());
        if (!zAreEqual) {
            strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(lNd998w.oZ7qYn(jqavh.getUserId()));
            if (strGA0EO == null) {
                str = "";
            }
            if (zAreEqual) {
                strOZ7qYn = this.eLbhX59K.oZ7qYn(NUIvmoc.chat_color_4A80ED);
            } else if (this.oZ7qYn.gGesuy64()) {
                strOZ7qYn = this.eLbhX59K.eLbhX59K(str).eszJ2B0a();
            } else {
                strOZ7qYn = this.eLbhX59K.oZ7qYn(NUIvmoc.chat_color_E2743F);
            }
            String str3 = strOZ7qYn;
            TintedDrawable tintedDrawableJdF33N = jdF33N(jqavh.getType());
            if (zAreEqual) {
                strGA0EO2 = null;
            } else {
                strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(lNd998w.jAM6dcNA(jqavh.getUserId()));
            }
            Long messageId = jqavh.getMessageId();
            String string = messageId != null ? messageId.toString() : null;
            String senderReplyText = jqavh.getSenderReplyText();
            String receiverReplyText = jqavh.getReceiverReplyText();
            String localContent = jqavh.getLocalContent();
            content = jqavh.getContent();
            if (content == null) {
                str2 = "";
            } else {
                str2 = content;
            }
            return new C2.GU39Hcg(str, tintedDrawableJdF33N, str3, senderReplyText, receiverReplyText, localContent, str2, string, strGA0EO2, Intrinsics.areEqual(jqavh.getIsForward(), Boolean.TRUE));
        }
        strGA0EO = this.eLbhX59K.getString(LksRT6.chat_you);
        str = strGA0EO;
        if (zAreEqual) {
            strOZ7qYn = this.eLbhX59K.oZ7qYn(NUIvmoc.chat_color_4A80ED);
        } else if (this.oZ7qYn.gGesuy64()) {
            strOZ7qYn = this.eLbhX59K.eLbhX59K(str).eszJ2B0a();
        } else {
            strOZ7qYn = this.eLbhX59K.oZ7qYn(NUIvmoc.chat_color_E2743F);
        }
        String str4 = strOZ7qYn;
        TintedDrawable tintedDrawableJdF33N2 = jdF33N(jqavh.getType());
        if (zAreEqual) {
            strGA0EO2 = null;
        } else {
            strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(lNd998w.jAM6dcNA(jqavh.getUserId()));
        }
        Long messageId2 = jqavh.getMessageId();
        String string2 = messageId2 != null ? messageId2.toString() : null;
        String senderReplyText2 = jqavh.getSenderReplyText();
        String receiverReplyText2 = jqavh.getReceiverReplyText();
        String localContent2 = jqavh.getLocalContent();
        content = jqavh.getContent();
        if (content == null) {
            str2 = "";
        } else {
            str2 = content;
        }
        return new C2.GU39Hcg(str, tintedDrawableJdF33N2, str4, senderReplyText2, receiverReplyText2, localContent2, str2, string2, strGA0EO2, Intrinsics.areEqual(jqavh.getIsForward(), Boolean.TRUE));
    }

    public final ChatMessageState eImdmIyv(int i10) {
        ChatMessageState chatMessageState = ChatMessageState.FAILED;
        if (i10 == chatMessageState.getValue()) {
            return chatMessageState;
        }
        ChatMessageState chatMessageState2 = ChatMessageState.SENT;
        if (i10 == chatMessageState2.getValue()) {
            return chatMessageState2;
        }
        ChatMessageState chatMessageState3 = ChatMessageState.SENDING;
        if (i10 == chatMessageState3.getValue()) {
            return chatMessageState3;
        }
        ChatMessageState chatMessageState4 = ChatMessageState.CANCELED;
        if (i10 == chatMessageState4.getValue()) {
            return chatMessageState4;
        }
        ChatMessageState chatMessageState5 = ChatMessageState.DELIVERED;
        if (i10 == chatMessageState5.getValue()) {
            return chatMessageState5;
        }
        ChatMessageState chatMessageState6 = ChatMessageState.READ;
        return i10 == chatMessageState6.getValue() ? chatMessageState6 : ChatMessageState.UNKNOWN;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:147:0x0331  */
    public final com.paytm.android.chat.data.models.messages.W7Cnq5 eTQUrp(p552s2.MY3jR mY3jR, PaymentStatusData paymentStatusData, boolean z10, p701x2.LNd998w lNd998w, long j10, long j11, String str, String str2, String str3, Long l10, String str4, String str5, boolean z11) {
        Integer status;
        String string;
        HashMap mapELbhX59K;
        String strGA0EO;
        C2.GU39Hcg gU39Hcg;
        boolean z12;
        boolean z13;
        String receiverDeepLink;
        HashMap mapELbhX59K2;
        final SFMiYa sFMiYaEgsKh = egsKh(z10, paymentStatusData);
        Integer status2 = sFMiYaEgsKh.zDWsfFRp().getStatus();
        boolean z14 = ((status2 != null && status2.intValue() == 1) || ((status = sFMiYaEgsKh.zDWsfFRp().getStatus()) != null && status.intValue() == 2)) ? !AppUtilKt.aNB31q(z10, sFMiYaEgsKh.zDWsfFRp().getCardVisibleStatus(), "TRANSFER") : false;
        if (z10 && (mapELbhX59K2 = sFMiYaEgsKh.eLbhX59K()) != null && mapELbhX59K2.containsKey("sndr_txt")) {
            string = (String) sFMiYaEgsKh.eLbhX59K().get("sndr_txt");
            if (string == null) {
                string = this.eLbhX59K.getString(LksRT6.chat_module_paid);
            }
        } else if (z10 || (mapELbhX59K = sFMiYaEgsKh.eLbhX59K()) == null || !mapELbhX59K.containsKey("rec_txt")) {
            Integer status3 = sFMiYaEgsKh.zDWsfFRp().getStatus();
            string = (status3 != null && status3.intValue() == 0) ? this.eLbhX59K.getString(z10 ? LksRT6.chat_module_paid : LksRT6.chat_module_received) : this.eLbhX59K.getString(LksRT6.chat_module_pending);
        } else {
            string = (String) sFMiYaEgsKh.eLbhX59K().get("rec_txt");
            if (string == null) {
                string = this.eLbhX59K.getString(LksRT6.chat_module_received);
            }
        }
        String str6 = string;
        Pair pairRJCQt16 = rJCQt16(str6, new Function1() { // from class: com.paytm.android.chat.data.mapper.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MessageMapper.nyeBEo(sFMiYaEgsKh, (String) obj);
            }
        });
        List list = (List) pairRJCQt16.component1();
        androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = (androidx.compose.ui.text.LNd998w) pairRJCQt16.component2();
        String string2 = CollectionsKt.contains(this.zDWsfFRp.iQPti().getValidSplitPaymentCTACustomTypes(), this.oZ7qYn.fIz14cTt()) ? this.eLbhX59K.getString(LksRT6.chat_split_payment) : this.eLbhX59K.getString(LksRT6.chat_pay_again);
        p402n2.JQAVH reply = sFMiYaEgsKh.zDWsfFRp().getReply();
        boolean zAreEqual = Intrinsics.areEqual(this.aXYSYCVY.getUserId(), reply != null ? reply.getUserId() : null);
        if (zAreEqual) {
            strGA0EO = this.eLbhX59K.getString(LksRT6.chat_you);
        } else {
            strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(lNd998w.oZ7qYn(reply != null ? reply.getUserId() : null));
            if (strGA0EO == null) {
                strGA0EO = "";
            }
        }
        String strOZ7qYn = zAreEqual ? this.eLbhX59K.oZ7qYn(NUIvmoc.chat_color_E2743F) : this.oZ7qYn.gGesuy64() ? this.eLbhX59K.eLbhX59K(strGA0EO).eszJ2B0a() : this.eLbhX59K.oZ7qYn(NUIvmoc.chat_color_4A80ED);
        if (reply != null) {
            String senderReplyText = reply.getSenderReplyText();
            String receiverReplyText = reply.getReceiverReplyText();
            String localContent = reply.getLocalContent();
            String content = reply.getContent();
            Long messageId = reply.getMessageId();
            gU39Hcg = new C2.GU39Hcg(strGA0EO, null, strOZ7qYn, senderReplyText, receiverReplyText, localContent, content, messageId != null ? messageId.toString() : null, this.oZ7qYn.oG3PNj().jAM6dcNA(reply.getUserId()), Intrinsics.areEqual(reply.getIsForward(), Boolean.TRUE));
        } else {
            gU39Hcg = null;
        }
        if (z14) {
            return null;
        }
        boolean zYdGaB1bU = AppUtilKt.ydGaB1bU(z10, paymentStatusData.getCardTappableStatus(), mY3jR.getCustomType());
        Integer status4 = sFMiYaEgsKh.zDWsfFRp().getStatus();
        int iIntValue = status4 != null ? status4.intValue() : -1;
        String strDUI84 = sFMiYaEgsKh.dUI84();
        String strSupclA = (z10 || (receiverDeepLink = paymentStatusData.getReceiverDeepLink()) == null || StringsKt.isBlank(receiverDeepLink)) ? AppUtilKt.supclA(paymentStatusData.getDeeplinkUrl(), mY3jR.getCreatedAt()) : paymentStatusData.getReceiverDeepLink();
        Integer status5 = sFMiYaEgsKh.zDWsfFRp().getStatus();
        boolean zUTIfLNK0 = (status5 != null && status5.intValue() == 0) ? this.ivfTYNl.uTIfLNK0("paymentCardSealOfTrustWatermark_android") : false;
        String messageContent = mY3jR.getMessageContent();
        androidx.compose.ui.text.LNd998w lNd998w2 = new androidx.compose.ui.text.LNd998w(messageContent == null ? "" : messageContent, null, null, 6, null);
        ComposeList.Companion companion = ComposeList.INSTANCE;
        C2.RFQ3AA8 rfq3aa8 = new C2.RFQ3AA8(lNd998w2, companion.eszJ2B0a(CollectionsKt.emptyList()));
        String senderId = mY3jR.getSenderId();
        String str7 = senderId == null ? "" : senderId;
        String displayAmount = sFMiYaEgsKh.zDWsfFRp().getDisplayAmount();
        String str8 = (displayAmount == null && (displayAmount = sFMiYaEgsKh.zDWsfFRp().getAmount()) == null) ? "" : displayAmount;
        String amount = sFMiYaEgsKh.zDWsfFRp().getAmount();
        String str9 = amount == null ? "" : amount;
        Long createdAt = mY3jR.getCreatedAt();
        String strIvfTYNl = com.paytm.android.chat.utils.NUIvmoc.ivfTYNl(createdAt != null ? createdAt.longValue() : 0L);
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "formatTimeWithMarker(...)");
        ChatMessageState chatMessageStateF4bPf = f4bPf(eImdmIyv(mY3jR.getMessageState()), mY3jR.getMessageId(), j10, this.oZ7qYn);
        String displayAmount2 = sFMiYaEgsKh.zDWsfFRp().getDisplayAmount();
        if (displayAmount2 == null && (displayAmount2 = sFMiYaEgsKh.zDWsfFRp().getAmount()) == null) {
            displayAmount2 = "";
        }
        int iJAM6dcNA = jAM6dcNA(displayAmount2);
        Boolean showAnim = mY3jR.getShowAnim();
        boolean zBooleanValue = showAnim != null ? showAnim.booleanValue() : true;
        if (iIntValue == 0) {
            TransferCardsConfiguration transferCardsConfigurationIQPti = this.zDWsfFRp.iQPti();
            String strFIz14cTt = this.oZ7qYn.fIz14cTt();
            if (transferCardsConfigurationIQPti.shouldShowCtaOnLastTransferCard(mY3jR.getCustomType(), strFIz14cTt == null ? "" : strFIz14cTt, wtGiK9b().q1ORKN(), this.aXYSYCVY.eImdmIyv(), this.yxejkub)) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            z12 = false;
        }
        if (iIntValue == 0) {
            TransferCardsConfiguration transferCardsConfigurationIQPti2 = this.zDWsfFRp.iQPti();
            String strFIz14cTt2 = this.oZ7qYn.fIz14cTt();
            if (transferCardsConfigurationIQPti2.shouldShowCtaOnAllTransferCard(mY3jR.getCustomType(), strFIz14cTt2 == null ? "" : strFIz14cTt2, wtGiK9b().q1ORKN(), this.aXYSYCVY.eImdmIyv(), this.yxejkub)) {
                z13 = true;
            } else {
                z13 = false;
            }
        } else {
            z13 = false;
        }
        if (lNd998wRJCQt16 == null) {
            androidx.compose.ui.text.LNd998w.MY3jR mY3jR2 = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            mY3jR2.zPJpxWz(str6);
            lNd998wRJCQt16 = mY3jR2.rJCQt16();
        }
        androidx.compose.ui.text.LNd998w lNd998w3 = lNd998wRJCQt16;
        List<Pair> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Pair pair : list2) {
            arrayList.add(new C2.N1vNRFSd((String) pair.getFirst(), (String) pair.getSecond()));
        }
        ComposeList composeListEszJ2B0a = companion.eszJ2B0a(arrayList);
        Integer status6 = sFMiYaEgsKh.zDWsfFRp().getStatus();
        boolean z15 = status6 != null && status6.intValue() == 0 && this.oZ7qYn.pfHToxF();
        C2.GU39Hcg gU39Hcg2 = gU39Hcg;
        androidx.compose.ui.text.LNd998w lNd998wEszJ2B0a = sFMiYaEgsKh.eszJ2B0a();
        ComposeList.Companion companion2 = ComposeList.INSTANCE;
        List<Pair> listAXYSYCVY = sFMiYaEgsKh.aXYSYCVY();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAXYSYCVY, 10));
        for (Pair pair2 : listAXYSYCVY) {
            arrayList2.add(new C2.MY3jR((String) pair2.getFirst(), (String) pair2.getSecond()));
            chatMessageStateF4bPf = chatMessageStateF4bPf;
        }
        ChatMessageState chatMessageState = chatMessageStateF4bPf;
        ComposeList composeListEszJ2B0a2 = companion2.eszJ2B0a(arrayList2);
        String str10 = str8;
        String strOZ7qYn2 = sFMiYaEgsKh.oZ7qYn();
        String cardVisibleStatus = sFMiYaEgsKh.zDWsfFRp().getCardVisibleStatus();
        String customType = mY3jR.getCustomType();
        return new com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS(String.valueOf(mY3jR.getMessageId()), rfq3aa8, z10, str7, j10, str10, strDUI84, iIntValue, strIvfTYNl, chatMessageState, gU39Hcg2, str9, iJAM6dcNA, zBooleanValue, lNd998w3, composeListEszJ2B0a, z15, lNd998wEszJ2B0a, composeListEszJ2B0a2, false, strOZ7qYn2, null, customType == null ? "TRANSFER" : customType, false, str, str2, str3, l10, str4, this.eLbhX59K.uTIfLNK0(j10), sFMiYaEgsKh.osx7Pl0E(), sFMiYaEgsKh.ivfTYNl(), new C2.W7Cnq5(strSupclA, paymentStatusData.getPaymentMode(), paymentStatusData.getTxnId(), Boolean.valueOf(zYdGaB1bU), Integer.valueOf(iIntValue), strDUI84, j10, mY3jR.getSyncState(), paymentStatusData.getSender_desc()), str5, z11, zYdGaB1bU, string2, z12, z13, j11, cardVisibleStatus, sgXstV(j10), paymentStatusData.getMps(), this.oZ7qYn.cSo0B(), zUTIfLNK0, 11010048, 0, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    public final SFMiYa egsKh(boolean z10, PaymentStatusData paymentStatusData) {
        Object objM429constructorimpl;
        String receiverAdminText;
        String receiverAdminText2;
        String str;
        String recieverNote;
        String recieverNote2;
        String str2;
        String receiver_desc;
        String receiver_desc2;
        String sender_preview_text;
        String str3;
        String receiver_preview_text;
        String str4;
        String sender_desc;
        String senderNote;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl((HashMap) this.eszJ2B0a.fromJson(paymentStatusData.getInst(), new TypeToken<HashMap<String, String>>() { // from class: com.paytm.android.chat.data.mapper.MessageMapper$getTransferMessageCommonParams$instrumentData$1$1
            }.getType()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        HashMap map = (HashMap) objM429constructorimpl;
        if (z10) {
            String senderAdminText = paymentStatusData.getSenderAdminText();
            if ((senderAdminText != null ? com.paytm.android.chat.Bv3FS.gA0EO(senderAdminText) : null) != null) {
                receiverAdminText = paymentStatusData.getSenderAdminText();
            } else if (z10) {
                receiverAdminText = "";
            } else {
                receiverAdminText2 = paymentStatusData.getReceiverAdminText();
                if ((receiverAdminText2 != null ? com.paytm.android.chat.Bv3FS.gA0EO(receiverAdminText2) : null) != null) {
                    receiverAdminText = paymentStatusData.getReceiverAdminText();
                } else {
                    receiverAdminText = "";
                }
            }
        } else if (z10) {
            receiverAdminText = "";
        } else {
            receiverAdminText2 = paymentStatusData.getReceiverAdminText();
            if ((receiverAdminText2 != null ? com.paytm.android.chat.Bv3FS.gA0EO(receiverAdminText2) : null) != null) {
                receiverAdminText = paymentStatusData.getReceiverAdminText();
            } else {
                receiverAdminText = "";
            }
        }
        Pair pairRJCQt16 = rJCQt16(receiverAdminText, new Function1() { // from class: com.paytm.android.chat.data.mapper.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MessageMapper.ceTXybVl(this.njNibPNp, (String) obj);
            }
        });
        List list = (List) pairRJCQt16.component1();
        androidx.compose.ui.text.LNd998w lNd998w = (androidx.compose.ui.text.LNd998w) pairRJCQt16.component2();
        if (!z10 || (senderNote = paymentStatusData.getSenderNote()) == null || StringsKt.isBlank(senderNote)) {
            if (z10 || (recieverNote = paymentStatusData.getRecieverNote()) == null || StringsKt.isBlank(recieverNote)) {
                str = "";
            } else {
                recieverNote2 = paymentStatusData.getRecieverNote();
            }
            if (z10 || (sender_desc = paymentStatusData.getSender_desc()) == null || StringsKt.isBlank(sender_desc)) {
                if (!z10 || (receiver_desc = paymentStatusData.getReceiver_desc()) == null || StringsKt.isBlank(receiver_desc)) {
                    str2 = "";
                } else {
                    receiver_desc2 = paymentStatusData.getReceiver_desc();
                }
                sender_preview_text = paymentStatusData.getSender_preview_text();
                if (sender_preview_text == null) {
                    str3 = "";
                } else {
                    str3 = sender_preview_text;
                }
                receiver_preview_text = paymentStatusData.getReceiver_preview_text();
                if (receiver_preview_text == null) {
                    str4 = "";
                } else {
                    str4 = receiver_preview_text;
                }
                return new SFMiYa(paymentStatusData, map, list, lNd998w, str, str2, str3, str4);
            }
            receiver_desc2 = paymentStatusData.getSender_desc();
            str2 = receiver_desc2;
            sender_preview_text = paymentStatusData.getSender_preview_text();
            if (sender_preview_text == null) {
                str3 = "";
            } else {
                str3 = sender_preview_text;
            }
            receiver_preview_text = paymentStatusData.getReceiver_preview_text();
            if (receiver_preview_text == null) {
                str4 = "";
            } else {
                str4 = receiver_preview_text;
            }
            return new SFMiYa(paymentStatusData, map, list, lNd998w, str, str2, str3, str4);
        }
        recieverNote2 = paymentStatusData.getSenderNote();
        str = recieverNote2;
        if (z10) {
            if (z10) {
            }
            str2 = "";
        } else {
            if (z10) {
            }
            str2 = "";
        }
        sender_preview_text = paymentStatusData.getSender_preview_text();
        if (sender_preview_text == null) {
            str3 = "";
        } else {
            str3 = sender_preview_text;
        }
        receiver_preview_text = paymentStatusData.getReceiver_preview_text();
        if (receiver_preview_text == null) {
            str4 = "";
        } else {
            str4 = receiver_preview_text;
        }
        return new SFMiYa(paymentStatusData, map, list, lNd998w, str, str2, str3, str4);
    }

    public final ChatMessageState f4bPf(ChatMessageState chatMessageState, long j10, long j11, U080F u080f) {
        ChatMessageState chatMessageState2;
        if (this.mTWLV.contains(chatMessageState)) {
            return chatMessageState;
        }
        Long lBzHsCEa = u080f != null ? u080f.bzHsCEa() : null;
        long jLongValue = lBzHsCEa != null ? lBzHsCEa.longValue() : 0L;
        Long lHOK23P5 = u080f != null ? u080f.hOK23P5() : null;
        long jLongValue2 = lHOK23P5 != null ? lHOK23P5.longValue() : 0L;
        if (jLongValue >= j11) {
            chatMessageState2 = ChatMessageState.READ;
        } else if (jLongValue2 >= j11) {
            chatMessageState2 = ChatMessageState.DELIVERED;
        } else {
            chatMessageState2 = (ChatMessageState) this.uYRSwDm.get(Long.valueOf(j10));
            if (chatMessageState2 == null) {
                chatMessageState2 = ChatMessageState.SENT;
            }
        }
        if (j10 > 0 && this.uYRSwDm.get(Long.valueOf(j10)) != chatMessageState2) {
            this.uYRSwDm.put(Long.valueOf(j10), chatMessageState2);
        }
        return chatMessageState2;
    }

    public final String fk0tr(boolean z10, com.paytm.android.chat.data.models.messages.LNd998w.MY3jR mY3jR) {
        if (z10 && !TextUtils.isEmpty(mY3jR.getS_tl())) {
            return mY3jR.getS_tl();
        }
        if (!z10 && !TextUtils.isEmpty(mY3jR.getR_tl())) {
            return mY3jR.getR_tl();
        }
        if (TextUtils.isEmpty(mY3jR.getTitle())) {
            return null;
        }
        return mY3jR.getTitle();
    }

    public final TaggingSendbirdConfig gA0EO() {
        return (TaggingSendbirdConfig) this.zPJpxWz.getValue();
    }

    public final int jAM6dcNA(String str) {
        if (str.length() < 10) {
            return 42;
        }
        return str.length() < 13 ? 32 : 30;
    }

    public final TintedDrawable jdF33N(Integer num) {
        if (num != null && num.intValue() == 3) {
            return new TintedDrawable(AXWzg4r.txn_success_themed, null, null, 6, null);
        }
        if (num != null && num.intValue() == 2) {
            return new TintedDrawable(AXWzg4r.volume_up, null, Integer.valueOf(Kc.AAnYcst.iconNeutralStrong), 2, null);
        }
        if (num != null && num.intValue() == 1) {
            return new TintedDrawable(AXWzg4r.image, null, Integer.valueOf(Gyx10a.vivid07Weak), 2, null);
        }
        if (num != null && num.intValue() == 4) {
            return new TintedDrawable(AXWzg4r.statement, null, Integer.valueOf(Kc.AAnYcst.iconNeutralStrong), 2, null);
        }
        if (num != null && num.intValue() == 5) {
            return new TintedDrawable(AXWzg4r.contacts, null, Integer.valueOf(Kc.AAnYcst.iconNeutralStrong), 2, null);
        }
        return null;
    }

    public final RNKsLmd mK94T() {
        return (RNKsLmd) this.qLLw0g.getValue();
    }

    public final boolean myMyVU(String str) {
        return str == null || StringsKt.isBlank(str) || Long.parseLong(str) <= Long.parseLong(this.ivfTYNl.htsFy());
    }

    public final VI3TfJlk n84TFkA9(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5) {
        Object next;
        Iterator it2 = this.oZ7qYn.oqgjooY().iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (Intrinsics.areEqual(((VI3TfJlk) next).aXYSYCVY(), w7Cnq5.ivfTYNl())) {
                return (VI3TfJlk) next;
            }
        }
        next = null;
        return (VI3TfJlk) next;
    }

    public final List oyaOvpOs(boolean z10, com.paytm.android.chat.data.models.messages.LNd998w.MY3jR mY3jR) {
        List<com.paytm.android.chat.bean.MY3jR> s_cta = mY3jR.getS_cta();
        List<com.paytm.android.chat.bean.MY3jR> r_cta = mY3jR.getR_cta();
        if (z10 && s_cta != null) {
            List<com.paytm.android.chat.bean.MY3jR> list = s_cta;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (com.paytm.android.chat.bean.MY3jR mY3jR2 : list) {
                arrayList.add(new H8UuVVi(mY3jR2.getBtnText(), mY3jR2.getDeeplink(), mY3jR2.getType()));
            }
            return arrayList;
        }
        if (!z10 && r_cta != null) {
            List<com.paytm.android.chat.bean.MY3jR> list2 = r_cta;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (com.paytm.android.chat.bean.MY3jR mY3jR3 : list2) {
                arrayList2.add(new H8UuVVi(mY3jR3.getBtnText(), mY3jR3.getDeeplink(), mY3jR3.getType()));
            }
            return arrayList2;
        }
        List<com.paytm.android.chat.bean.MY3jR> cta = mY3jR.getCta();
        if (cta == null) {
            return null;
        }
        List<com.paytm.android.chat.bean.MY3jR> list3 = cta;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (com.paytm.android.chat.bean.MY3jR mY3jR4 : list3) {
            arrayList3.add(new H8UuVVi(mY3jR4.getBtnText(), mY3jR4.getDeeplink(), mY3jR4.getType()));
        }
        return arrayList3;
    }

    public final IMpOqqn q1ORKN(com.paytm.android.chat.data.models.messages.Lx1jI lx1jI, boolean z10) {
        ComposeList composeListEszJ2B0a;
        ComposeList composeListEszJ2B0a2;
        String amount = lx1jI.getAmount();
        String txnId = lx1jI.getTxnId();
        String note = lx1jI.getNote();
        String expireOn = lx1jI.getExpireOn();
        String payerVpa = lx1jI.getPayerVpa();
        String payeeVpa = lx1jI.getPayeeVpa();
        String payeeName = lx1jI.getPayeeName();
        String msgStatus = lx1jI.getMsgStatus();
        String senderPreviewText = z10 ? lx1jI.getSenderPreviewText() : lx1jI.getReceiverPreviewText();
        List<com.paytm.android.chat.bean.MY3jR> senderCtas = lx1jI.getSenderCtas();
        if (senderCtas != null) {
            List<com.paytm.android.chat.bean.MY3jR> list = senderCtas;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (com.paytm.android.chat.bean.MY3jR mY3jR : list) {
                arrayList.add(new H8UuVVi(mY3jR.getBtnText(), mY3jR.getDeeplink(), mY3jR.getType()));
            }
            composeListEszJ2B0a = ComposeList.INSTANCE.eszJ2B0a(arrayList);
        } else {
            composeListEszJ2B0a = null;
        }
        List<com.paytm.android.chat.bean.MY3jR> receiverCtas = lx1jI.getReceiverCtas();
        if (receiverCtas != null) {
            List<com.paytm.android.chat.bean.MY3jR> list2 = receiverCtas;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (com.paytm.android.chat.bean.MY3jR mY3jR2 : list2) {
                arrayList2.add(new H8UuVVi(mY3jR2.getBtnText(), mY3jR2.getDeeplink(), mY3jR2.getType()));
            }
            composeListEszJ2B0a2 = ComposeList.INSTANCE.eszJ2B0a(arrayList2);
        } else {
            composeListEszJ2B0a2 = null;
        }
        return new IMpOqqn(amount, txnId, note, expireOn, payerVpa, payeeVpa, payeeName, msgStatus, senderPreviewText, composeListEszJ2B0a, composeListEszJ2B0a2);
    }

    public final Pair rJCQt16(String str, Function1 function1) {
        List<String> listOZ7qYn = com.paytm.android.chat.utils.GU39Hcg.oZ7qYn(str, "\\{\\{(.*?)\\}\\}");
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOZ7qYn, 10));
        for (String str2 : listOZ7qYn) {
            arrayList.add(new Pair(StringsKt.replace$default(com.paytm.android.chat.utils.GU39Hcg.rjljd6i(str2), "\\", "", false, 4, (Object) null), (String) function1.invoke(str2)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Pair pair : arrayList) {
            Pair pair2 = TuplesKt.to(pair.getFirst(), pair.getSecond());
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = null;
        if (!StringsKt.isBlank(str)) {
            int i10 = 0;
            androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
            for (Object obj : listSplit$default) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str3 = (String) obj;
                String str4 = (String) linkedHashMap.get(str3);
                if (str4 == null) {
                    mY3jR.zPJpxWz(str3);
                } else if (!StringsKt.isBlank(str4)) {
                    androidx.compose.foundation.text.NUIvmoc.eszJ2B0a(mY3jR, str3, "[logo]");
                }
                if (i10 != CollectionsKt.getLastIndex(listSplit$default)) {
                    mY3jR.zPJpxWz(" ");
                }
                i10 = i11;
            }
            lNd998wRJCQt16 = mY3jR.rJCQt16();
        }
        return new Pair(arrayList, lNd998wRJCQt16);
    }

    public final androidx.compose.ui.text.LNd998w rtsRj(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        int iMTWLV = mY3jR.mTWLV(new EY5bX(0L, fxz8mb.XR9Xco.rjljd6i(16), (ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, androidx.compose.ui.text.style.MY3jR.zDWsfFRp(androidx.compose.ui.text.style.MY3jR.aXYSYCVY.eLbhX59K()), (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65277, (DefaultConstructorMarker) null));
        try {
            mY3jR.zPJpxWz("₹");
            Unit unit = Unit.INSTANCE;
            mY3jR.uTIfLNK0(iMTWLV);
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            mY3jR.zPJpxWz(str.subSequence(i10, length + 1).toString());
            return mY3jR.rJCQt16();
        } catch (Throwable th2) {
            mY3jR.uTIfLNK0(iMTWLV);
            throw th2;
        }
    }

    public final String sMxPLer(boolean z10, com.paytm.android.chat.data.models.messages.LNd998w.MY3jR mY3jR) {
        if (z10 && mY3jR.getS_img() != null) {
            return mY3jR.getS_img();
        }
        if (!z10 && mY3jR.getR_img() != null) {
            return mY3jR.getR_img();
        }
        if (TextUtils.isEmpty(mY3jR.getImageUrl())) {
            return null;
        }
        return mY3jR.getImageUrl();
    }

    public final boolean sgXstV(long j10) {
        Integer duration = mK94T().getDuration();
        return j10 < com.paytm.android.chat.utils.NUIvmoc.qLLw0g(duration != null ? duration.intValue() : 0);
    }

    /* JADX WARN: Not initialized variable reg: 76, insn: 0x0472: MOVE (r7 I:??[OBJECT, ARRAY]) = (r76 I:??[OBJECT, ARRAY]), block:B:164:0x0463 */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst uTIfLNK0(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r83v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public final GMtmhHQ wtGiK9b() {
        return (GMtmhHQ) this.rjljd6i.getValue();
    }

    public final TransferCardsConfiguration z3luKc() {
        return (TransferCardsConfiguration) this.q1ORKN.getValue();
    }

    public final String rrOpSI(String str, int i10) {
        int iIndexOf$default;
        if (str.length() <= i10) {
            return str;
        }
        String strSubstring = str.substring(0, i10);
        String str2 = tqdchUKWAvwgVj.gAfZsWsuaRtkkdc;
        Intrinsics.checkNotNullExpressionValue(strSubstring, str2);
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) strSubstring, "@{", 0, false, 6, (Object) null);
        int iLastIndexOf$default2 = StringsKt.lastIndexOf$default((CharSequence) strSubstring, "}", 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1 && ((iLastIndexOf$default2 == -1 || iLastIndexOf$default2 < iLastIndexOf$default) && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "}", iLastIndexOf$default, false, 4, (Object) null) + 1) != 0)) {
            String strSubstring2 = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, str2);
            return strSubstring2;
        }
        return strSubstring;
    }
}
