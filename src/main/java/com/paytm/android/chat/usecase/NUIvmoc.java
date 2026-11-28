package com.paytm.android.chat.usecase;

import I2.UserInfoByIdsData;
import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.bean.UserMetaData;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.channels.H8UuVVi;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;
import net.one97.paytm.nativesdk.common.model.BankOTPPageRedirection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class NUIvmoc implements Gyx10a {
    public final p126e3.LNd998w aXYSYCVY;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final UjGBKKw zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NUIvmoc.this.rjljd6i(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $amount;
        final /* synthetic */ p672w2.U080F $channel;
        final /* synthetic */ String $custIdVpa;
        final /* synthetic */ boolean $editable;
        final /* synthetic */ Boolean $isCommentEditable;
        final /* synthetic */ boolean $isVpaEntered;
        final /* synthetic */ String $note;
        final /* synthetic */ String $payeeId;
        final /* synthetic */ ChatPayeeUser $payeeUser;
        final /* synthetic */ IJRDataModel $paymentOptions;
        final /* synthetic */ String $source;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, p672w2.U080F u080f, String str2, ChatPayeeUser chatPayeeUser, IJRDataModel iJRDataModel, String str3, boolean z10, String str4, Boolean bool, String str5, boolean z11, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$source = str;
            this.$channel = u080f;
            this.$payeeId = str2;
            this.$payeeUser = chatPayeeUser;
            this.$paymentOptions = iJRDataModel;
            this.$amount = str3;
            this.$editable = z10;
            this.$note = str4;
            this.$isCommentEditable = bool;
            this.$custIdVpa = str5;
            this.$isVpaEntered = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = NUIvmoc.this.new LNd998w(this.$source, this.$channel, this.$payeeId, this.$payeeUser, this.$paymentOptions, this.$amount, this.$editable, this.$note, this.$isCommentEditable, this.$custIdVpa, this.$isVpaEntered, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
            NUIvmoc nUIvmoc = NUIvmoc.this;
            String str = this.$source;
            p672w2.U080F u080f = this.$channel;
            nUIvmoc.q1ORKN(str, u080f, u080f.oG3PNj().eszJ2B0a(this.$payeeId), this.$payeeId, this.$payeeUser, this.$paymentOptions, this.$amount, this.$editable, this.$note, jmXmcSi, this.$isCommentEditable, this.$custIdVpa, this.$isVpaEntered);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatUserType.values().length];
            try {
                iArr[ChatUserType.CUSTOMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatUserType.BANK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatUserType.MOBILE_NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatUserType.VPA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChatUserType.MERCHANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $amount;
        final /* synthetic */ p672w2.U080F $channel;
        final /* synthetic */ String $custIdVpa;
        final /* synthetic */ boolean $editable;
        final /* synthetic */ Boolean $isCommentEditable;
        final /* synthetic */ boolean $isVpaEntered;
        final /* synthetic */ ChatPayeeUser $mtUser;
        final /* synthetic */ String $note;
        final /* synthetic */ G2.VI3TfJlk $otherUser;
        final /* synthetic */ String $payeeId;
        final /* synthetic */ IJRDataModel $paymentOption;
        final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi $producer;
        final /* synthetic */ String $source;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ NUIvmoc this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(G2.VI3TfJlk vI3TfJlk, NUIvmoc nUIvmoc, String str, ChatPayeeUser chatPayeeUser, String str2, p672w2.U080F u080f, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, String str3, String str4, boolean z10, String str5, Boolean bool, IJRDataModel iJRDataModel, boolean z11, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$otherUser = vI3TfJlk;
            this.this$0 = nUIvmoc;
            this.$custIdVpa = str;
            this.$mtUser = chatPayeeUser;
            this.$source = str2;
            this.$channel = u080f;
            this.$producer = jmXmcSi;
            this.$payeeId = str3;
            this.$amount = str4;
            this.$editable = z10;
            this.$note = str5;
            this.$isCommentEditable = bool;
            this.$paymentOption = iJRDataModel;
            this.$isVpaEntered = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$otherUser, this.this$0, this.$custIdVpa, this.$mtUser, this.$source, this.$channel, this.$producer, this.$payeeId, this.$amount, this.$editable, this.$note, this.$isCommentEditable, this.$paymentOption, this.$isVpaEntered, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01a6 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:105:0x01b3 A[PHI: r1
  0x01b3: PHI (r1v58 java.lang.String) = (r1v39 java.lang.String), (r1v41 java.lang.String), (r1v60 java.lang.String) binds: [B:110:0x01bf, B:113:0x01c5, B:103:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:106:0x01b5 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:108:0x01b9 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:109:0x01be  */
        /* JADX WARN: Code duplicated, block: B:111:0x01c1 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:113:0x01c5 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:117:0x01d1 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:119:0x01d9 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:121:0x01dd A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:122:0x01e4 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:124:0x01e8 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:125:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:128:0x01f4 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:131:0x0201  */
        /* JADX WARN: Code duplicated, block: B:70:0x011a A[Catch: all -> 0x0167, TRY_ENTER, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x011e  */
        /* JADX WARN: Code duplicated, block: B:73:0x0120  */
        /* JADX WARN: Code duplicated, block: B:76:0x0137  */
        /* JADX WARN: Code duplicated, block: B:79:0x014e A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x016a A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:85:0x0179 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:87:0x0187 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:89:0x018b A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x0190  */
        /* JADX WARN: Code duplicated, block: B:92:0x0193 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:94:0x0197 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:70:0x011a, B:74:0x0121, B:77:0x0138, B:79:0x014e, B:83:0x016f, B:84:0x0178, B:82:0x016a, B:85:0x0179, B:87:0x0187, B:89:0x018b, B:92:0x0193, B:94:0x0197, B:98:0x01a1, B:100:0x01a6, B:102:0x01ac, B:115:0x01cb, B:117:0x01d1, B:126:0x01f0, B:128:0x01f4, B:130:0x01fa, B:132:0x0203, B:119:0x01d9, B:121:0x01dd, B:122:0x01e4, B:124:0x01e8, B:106:0x01b5, B:108:0x01b9, B:111:0x01c1, B:113:0x01c5), top: B:160:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x019c  */
        /* JADX WARN: Code duplicated, block: B:97:0x019f  */
        /* JADX WARN: Instruction removed from duplicated block: B:79:0x014e, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r10v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            int i10;
            Throwable thEszJ2B0a;
            int i11;
            MTSDKTransferDetail mTSDKTransferDetail;
            Object objRjljd6i;
            int i12;
            MTSDKTransferDetail mTSDKTransferDetailOZ7qYn;
            UserMetaData userMetaDataAsrpyB;
            UserType userType;
            ?? r10;
            String strOZ7qYn;
            G2.VI3TfJlk vI3TfJlk;
            ChatPayeeUser chatPayeeUser;
            String strCeTXybVl;
            G2.VI3TfJlk vI3TfJlk2;
            String str2;
            ChatPayeeUser chatPayeeUser2;
            String str3;
            String name;
            G2.VI3TfJlk vI3TfJlk3;
            String strELbhX59K;
            p643v2.MY3jR mY3jRYdGaB1bU;
            String strFIz14cTt;
            ChatPayeeUser chatPayeeUser3;
            G2.VI3TfJlk vI3TfJlk4;
            StringBuilder sb2;
            boolean z10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i13 = this.label;
            try {
                try {
                    if (i13 == 0) {
                        ResultKt.throwOnFailure(obj);
                        QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                        G2.VI3TfJlk vI3TfJlk5 = this.$otherUser;
                        boolean zNZaGFW = vI3TfJlk5 != null ? vI3TfJlk5.nZaGFW() : false;
                        G2.VI3TfJlk vI3TfJlk6 = this.$otherUser;
                        String strE13FQ6 = vI3TfJlk6 != null ? vI3TfJlk6.e13FQ6() : null;
                        i10 = (strE13FQ6 == null || StringsKt.isBlank(strE13FQ6)) ? 0 : 1;
                        G2.VI3TfJlk vI3TfJlk7 = this.$otherUser;
                        String strName = (vI3TfJlk7 == null || (userMetaDataAsrpyB = vI3TfJlk7.asrpyB()) == null || (userType = userMetaDataAsrpyB.getUserType()) == null) ? null : userType.name();
                        if (!zNZaGFW) {
                            ChatPayeeUser chatPayeeUser4 = this.$mtUser;
                            if (chatPayeeUser4 != null) {
                                mTSDKTransferDetailOZ7qYn = this.this$0.oZ7qYn(chatPayeeUser4, strName, this.$custIdVpa);
                            } else if (i10 != 0) {
                                G2.VI3TfJlk vI3TfJlk8 = this.$otherUser;
                                MTSDKTransferDetail mTSDKTransferDetail2 = new MTSDKTransferDetail(3, null, vI3TfJlk8 != null ? vI3TfJlk8.e13FQ6() : null, null, null, null, null, null, strName, null, 762, null);
                                thEszJ2B0a = null;
                                str = null;
                                i11 = i10;
                                mTSDKTransferDetail = mTSDKTransferDetail2;
                                r10 = zNZaGFW;
                            } else {
                                G2.VI3TfJlk vI3TfJlk9 = this.$otherUser;
                                String strAXYSYCVY = vI3TfJlk9 != null ? vI3TfJlk9.aXYSYCVY() : null;
                                if (strAXYSYCVY != null) {
                                    NUIvmoc nUIvmoc = this.this$0;
                                    String str4 = this.$source;
                                    p672w2.U080F u080f = this.$channel;
                                    kotlinx.coroutines.channels.JmXmcSi jmXmcSi = this.$producer;
                                    this.L$0 = qLaNltKD;
                                    this.I$0 = zNZaGFW ? 1 : 0;
                                    this.I$1 = i10;
                                    this.label = 1;
                                    objRjljd6i = nUIvmoc.rjljd6i(str4, u080f, strAXYSYCVY, jmXmcSi, this);
                                    if (objRjljd6i == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    i12 = zNZaGFW ? 1 : 0;
                                } else {
                                    thEszJ2B0a = null;
                                    str = null;
                                    i11 = i10;
                                    mTSDKTransferDetail = null;
                                    r10 = zNZaGFW;
                                }
                            }
                            if (mTSDKTransferDetail == null) {
                                if (r10 != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                sb2 = new StringBuilder("isPaymentDataAvailable " + z10);
                                sb2.append(", isPaymentPossibleViaMobileNumber " + (i11 != 0));
                                if (thEszJ2B0a != null) {
                                    sb2.append(", Error: " + ExceptionsKt.stackTraceToString(thEszJ2B0a));
                                } else {
                                    sb2.append(", Unable to create transfer data from getUserInfo");
                                }
                                throw new Exception(sb2.toString());
                            }
                            p701x2.LNd998w lNd998wOG3PNj = this.$channel.oG3PNj();
                            strOZ7qYn = lNd998wOG3PNj.oZ7qYn(this.$payeeId);
                            if (strOZ7qYn == null) {
                                chatPayeeUser3 = this.$mtUser;
                                if (chatPayeeUser3 != null) {
                                    strOZ7qYn = chatPayeeUser3.getDisplayName();
                                } else {
                                    strOZ7qYn = null;
                                }
                                if (strOZ7qYn == null) {
                                    vI3TfJlk4 = this.$otherUser;
                                    if (vI3TfJlk4 != null) {
                                        strOZ7qYn = vI3TfJlk4.iQPti();
                                    } else {
                                        strOZ7qYn = null;
                                    }
                                    if (strOZ7qYn == null) {
                                        strOZ7qYn = "";
                                    }
                                }
                            }
                            String str5 = strOZ7qYn;
                            vI3TfJlk = this.$otherUser;
                            if (vI3TfJlk != null || (strFIz14cTt = vI3TfJlk.fIz14cTt()) == null || (strCeTXybVl = com.paytm.android.chat.Bv3FS.gA0EO(strFIz14cTt)) == null) {
                                chatPayeeUser = this.$mtUser;
                                if (chatPayeeUser != null) {
                                    strCeTXybVl = chatPayeeUser.getDisplayPicture();
                                } else {
                                    strCeTXybVl = null;
                                }
                                if (strCeTXybVl != null) {
                                    str2 = strCeTXybVl;
                                } else {
                                    vI3TfJlk2 = this.$otherUser;
                                    if (vI3TfJlk2 != null) {
                                        strCeTXybVl = vI3TfJlk2.ceTXybVl();
                                        str2 = strCeTXybVl;
                                    } else {
                                        str2 = null;
                                    }
                                }
                            } else {
                                str2 = strCeTXybVl;
                            }
                            chatPayeeUser2 = this.$mtUser;
                            if (chatPayeeUser2 instanceof BankChatPayeeUser) {
                                name = ((BankChatPayeeUser) chatPayeeUser2).getName();
                            } else {
                                if (!(chatPayeeUser2 instanceof VpaChatPayeeUser)) {
                                    if (chatPayeeUser2 instanceof CustomerChatPayeeUser) {
                                        name = ((CustomerChatPayeeUser) chatPayeeUser2).getName();
                                    } else {
                                        str3 = null;
                                    }
                                    vI3TfJlk3 = this.$otherUser;
                                    if (vI3TfJlk3 != null || (mY3jRYdGaB1bU = vI3TfJlk3.ydGaB1bU()) == null) {
                                        strELbhX59K = null;
                                    } else {
                                        strELbhX59K = mY3jRYdGaB1bU.eLbhX59K();
                                    }
                                    MTSDKReceiverDetail mTSDKReceiverDetail = new MTSDKReceiverDetail(mTSDKTransferDetail, str3, str5, str2, this.$amount, Boxing.boxBoolean(this.$editable), this.$note, this.$isCommentEditable, this.$paymentOption, strELbhX59K, Boxing.boxBoolean(lNd998wOG3PNj.yxejkub(this.$payeeId)), Boxing.boxBoolean(this.$isVpaEntered));
                                    mTSDKReceiverDetail.toString();
                                    this.$producer.eLbhX59K(new VI3TfJlk.AAnYcst(this.$source, mTSDKReceiverDetail));
                                    H8UuVVi.MY3jR.eszJ2B0a(this.$producer.getChannel(), null, 1, null);
                                    return Unit.INSTANCE;
                                }
                                name = ((VpaChatPayeeUser) chatPayeeUser2).getName();
                            }
                            str3 = name;
                            vI3TfJlk3 = this.$otherUser;
                            if (vI3TfJlk3 != null) {
                                strELbhX59K = null;
                            } else {
                                strELbhX59K = null;
                            }
                            MTSDKReceiverDetail mTSDKReceiverDetail2 = new MTSDKReceiverDetail(mTSDKTransferDetail, str3, str5, str2, this.$amount, Boxing.boxBoolean(this.$editable), this.$note, this.$isCommentEditable, this.$paymentOption, strELbhX59K, Boxing.boxBoolean(lNd998wOG3PNj.yxejkub(this.$payeeId)), Boxing.boxBoolean(this.$isVpaEntered));
                            mTSDKReceiverDetail2.toString();
                            this.$producer.eLbhX59K(new VI3TfJlk.AAnYcst(this.$source, mTSDKReceiverDetail2));
                            H8UuVVi.MY3jR.eszJ2B0a(this.$producer.getChannel(), null, 1, null);
                            return Unit.INSTANCE;
                        }
                        mTSDKTransferDetailOZ7qYn = this.this$0.zPJpxWz(this.$otherUser, this.$custIdVpa);
                        str = null;
                        i11 = i10;
                        mTSDKTransferDetail = mTSDKTransferDetailOZ7qYn;
                        thEszJ2B0a = null;
                        r10 = zNZaGFW;
                        if (mTSDKTransferDetail == null) {
                            if (r10 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            sb2 = new StringBuilder("isPaymentDataAvailable " + z10);
                            if (i11 != 0) {
                            }
                            sb2.append(", isPaymentPossibleViaMobileNumber " + (i11 != 0));
                            if (thEszJ2B0a != null) {
                                sb2.append(", Error: " + ExceptionsKt.stackTraceToString(thEszJ2B0a));
                            } else {
                                sb2.append(", Unable to create transfer data from getUserInfo");
                            }
                            throw new Exception(sb2.toString());
                        }
                        p701x2.LNd998w lNd998wOG3PNj2 = this.$channel.oG3PNj();
                        strOZ7qYn = lNd998wOG3PNj2.oZ7qYn(this.$payeeId);
                        if (strOZ7qYn == null) {
                            chatPayeeUser3 = this.$mtUser;
                            if (chatPayeeUser3 != null) {
                                strOZ7qYn = chatPayeeUser3.getDisplayName();
                            } else {
                                strOZ7qYn = null;
                            }
                            if (strOZ7qYn == null) {
                                vI3TfJlk4 = this.$otherUser;
                                if (vI3TfJlk4 != null) {
                                    strOZ7qYn = vI3TfJlk4.iQPti();
                                } else {
                                    strOZ7qYn = null;
                                }
                                if (strOZ7qYn == null) {
                                    strOZ7qYn = "";
                                }
                            }
                        }
                        String str6 = strOZ7qYn;
                        vI3TfJlk = this.$otherUser;
                        if (vI3TfJlk != null) {
                            chatPayeeUser = this.$mtUser;
                            if (chatPayeeUser != null) {
                                strCeTXybVl = chatPayeeUser.getDisplayPicture();
                            } else {
                                strCeTXybVl = null;
                            }
                            if (strCeTXybVl != null) {
                                str2 = strCeTXybVl;
                            } else {
                                vI3TfJlk2 = this.$otherUser;
                                if (vI3TfJlk2 != null) {
                                    strCeTXybVl = vI3TfJlk2.ceTXybVl();
                                    str2 = strCeTXybVl;
                                } else {
                                    str2 = null;
                                }
                            }
                        } else {
                            chatPayeeUser = this.$mtUser;
                            if (chatPayeeUser != null) {
                                strCeTXybVl = chatPayeeUser.getDisplayPicture();
                            } else {
                                strCeTXybVl = null;
                            }
                            if (strCeTXybVl != null) {
                                str2 = strCeTXybVl;
                            } else {
                                vI3TfJlk2 = this.$otherUser;
                                if (vI3TfJlk2 != null) {
                                    strCeTXybVl = vI3TfJlk2.ceTXybVl();
                                    str2 = strCeTXybVl;
                                } else {
                                    str2 = null;
                                }
                            }
                        }
                        chatPayeeUser2 = this.$mtUser;
                        if (chatPayeeUser2 instanceof BankChatPayeeUser) {
                            name = ((BankChatPayeeUser) chatPayeeUser2).getName();
                        } else {
                            if (!(chatPayeeUser2 instanceof VpaChatPayeeUser)) {
                                if (chatPayeeUser2 instanceof CustomerChatPayeeUser) {
                                    name = ((CustomerChatPayeeUser) chatPayeeUser2).getName();
                                } else {
                                    str3 = null;
                                }
                                vI3TfJlk3 = this.$otherUser;
                                if (vI3TfJlk3 != null) {
                                    strELbhX59K = null;
                                } else {
                                    strELbhX59K = null;
                                }
                                MTSDKReceiverDetail mTSDKReceiverDetail3 = new MTSDKReceiverDetail(mTSDKTransferDetail, str3, str6, str2, this.$amount, Boxing.boxBoolean(this.$editable), this.$note, this.$isCommentEditable, this.$paymentOption, strELbhX59K, Boxing.boxBoolean(lNd998wOG3PNj2.yxejkub(this.$payeeId)), Boxing.boxBoolean(this.$isVpaEntered));
                                mTSDKReceiverDetail3.toString();
                                this.$producer.eLbhX59K(new VI3TfJlk.AAnYcst(this.$source, mTSDKReceiverDetail3));
                                H8UuVVi.MY3jR.eszJ2B0a(this.$producer.getChannel(), null, 1, null);
                                return Unit.INSTANCE;
                            }
                            name = ((VpaChatPayeeUser) chatPayeeUser2).getName();
                        }
                        str3 = name;
                        vI3TfJlk3 = this.$otherUser;
                        if (vI3TfJlk3 != null) {
                            strELbhX59K = null;
                        } else {
                            strELbhX59K = null;
                        }
                        MTSDKReceiverDetail mTSDKReceiverDetail4 = new MTSDKReceiverDetail(mTSDKTransferDetail, str3, str6, str2, this.$amount, Boxing.boxBoolean(this.$editable), this.$note, this.$isCommentEditable, this.$paymentOption, strELbhX59K, Boxing.boxBoolean(lNd998wOG3PNj2.yxejkub(this.$payeeId)), Boxing.boxBoolean(this.$isVpaEntered));
                        mTSDKReceiverDetail4.toString();
                        this.$producer.eLbhX59K(new VI3TfJlk.AAnYcst(this.$source, mTSDKReceiverDetail4));
                        H8UuVVi.MY3jR.eszJ2B0a(this.$producer.getChannel(), null, 1, null);
                        return Unit.INSTANCE;
                    }
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i14 = this.I$1;
                    i12 = this.I$0;
                    ResultKt.throwOnFailure(obj);
                    i10 = i14;
                    objRjljd6i = obj;
                    if (mTSDKTransferDetail == null) {
                        if (r10 != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        sb2 = new StringBuilder("isPaymentDataAvailable " + z10);
                        if (i11 != 0) {
                        }
                        sb2.append(", isPaymentPossibleViaMobileNumber " + (i11 != 0));
                        if (thEszJ2B0a != null) {
                            sb2.append(", Error: " + ExceptionsKt.stackTraceToString(thEszJ2B0a));
                        } else {
                            sb2.append(", Unable to create transfer data from getUserInfo");
                        }
                        throw new Exception(sb2.toString());
                    }
                    p701x2.LNd998w lNd998wOG3PNj3 = this.$channel.oG3PNj();
                    strOZ7qYn = lNd998wOG3PNj3.oZ7qYn(this.$payeeId);
                    if (strOZ7qYn == null) {
                        chatPayeeUser3 = this.$mtUser;
                        if (chatPayeeUser3 != null) {
                            strOZ7qYn = chatPayeeUser3.getDisplayName();
                        } else {
                            strOZ7qYn = null;
                        }
                        if (strOZ7qYn == null) {
                            vI3TfJlk4 = this.$otherUser;
                            if (vI3TfJlk4 != null) {
                                strOZ7qYn = vI3TfJlk4.iQPti();
                            } else {
                                strOZ7qYn = null;
                            }
                            if (strOZ7qYn == null) {
                                strOZ7qYn = "";
                            }
                        }
                    }
                    String str7 = strOZ7qYn;
                    vI3TfJlk = this.$otherUser;
                    if (vI3TfJlk != null) {
                        chatPayeeUser = this.$mtUser;
                        if (chatPayeeUser != null) {
                            strCeTXybVl = chatPayeeUser.getDisplayPicture();
                        } else {
                            strCeTXybVl = null;
                        }
                        if (strCeTXybVl != null) {
                            str2 = strCeTXybVl;
                        } else {
                            vI3TfJlk2 = this.$otherUser;
                            if (vI3TfJlk2 != null) {
                                strCeTXybVl = vI3TfJlk2.ceTXybVl();
                                str2 = strCeTXybVl;
                            } else {
                                str2 = null;
                            }
                        }
                    } else {
                        chatPayeeUser = this.$mtUser;
                        if (chatPayeeUser != null) {
                            strCeTXybVl = chatPayeeUser.getDisplayPicture();
                        } else {
                            strCeTXybVl = null;
                        }
                        if (strCeTXybVl != null) {
                            str2 = strCeTXybVl;
                        } else {
                            vI3TfJlk2 = this.$otherUser;
                            if (vI3TfJlk2 != null) {
                                strCeTXybVl = vI3TfJlk2.ceTXybVl();
                                str2 = strCeTXybVl;
                            } else {
                                str2 = null;
                            }
                        }
                    }
                    chatPayeeUser2 = this.$mtUser;
                    if (chatPayeeUser2 instanceof BankChatPayeeUser) {
                        name = ((BankChatPayeeUser) chatPayeeUser2).getName();
                    } else {
                        if (!(chatPayeeUser2 instanceof VpaChatPayeeUser)) {
                            if (chatPayeeUser2 instanceof CustomerChatPayeeUser) {
                                name = ((CustomerChatPayeeUser) chatPayeeUser2).getName();
                            } else {
                                str3 = null;
                            }
                            vI3TfJlk3 = this.$otherUser;
                            if (vI3TfJlk3 != null) {
                                strELbhX59K = null;
                            } else {
                                strELbhX59K = null;
                            }
                            MTSDKReceiverDetail mTSDKReceiverDetail5 = new MTSDKReceiverDetail(mTSDKTransferDetail, str3, str7, str2, this.$amount, Boxing.boxBoolean(this.$editable), this.$note, this.$isCommentEditable, this.$paymentOption, strELbhX59K, Boxing.boxBoolean(lNd998wOG3PNj3.yxejkub(this.$payeeId)), Boxing.boxBoolean(this.$isVpaEntered));
                            mTSDKReceiverDetail5.toString();
                            this.$producer.eLbhX59K(new VI3TfJlk.AAnYcst(this.$source, mTSDKReceiverDetail5));
                            H8UuVVi.MY3jR.eszJ2B0a(this.$producer.getChannel(), null, 1, null);
                            return Unit.INSTANCE;
                        }
                        name = ((VpaChatPayeeUser) chatPayeeUser2).getName();
                    }
                    str3 = name;
                    vI3TfJlk3 = this.$otherUser;
                    if (vI3TfJlk3 != null) {
                        strELbhX59K = null;
                    } else {
                        strELbhX59K = null;
                    }
                    MTSDKReceiverDetail mTSDKReceiverDetail6 = new MTSDKReceiverDetail(mTSDKTransferDetail, str3, str7, str2, this.$amount, Boxing.boxBoolean(this.$editable), this.$note, this.$isCommentEditable, this.$paymentOption, strELbhX59K, Boxing.boxBoolean(lNd998wOG3PNj3.yxejkub(this.$payeeId)), Boxing.boxBoolean(this.$isVpaEntered));
                    mTSDKReceiverDetail6.toString();
                    this.$producer.eLbhX59K(new VI3TfJlk.AAnYcst(this.$source, mTSDKReceiverDetail6));
                    H8UuVVi.MY3jR.eszJ2B0a(this.$producer.getChannel(), null, 1, null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        U2.MY3jR mY3jRDUI84 = AppUtilKt.dUI84(th);
                        if (mY3jRDUI84 != null) {
                            NUIvmoc nUIvmoc2 = this.this$0;
                            String str8 = this.$source;
                            kotlinx.coroutines.channels.JmXmcSi jmXmcSi2 = this.$producer;
                            Integer numBoxInt = Boxing.boxInt(mY3jRDUI84.getErrorCode());
                            if (str == null) {
                                str = BankOTPPageRedirection.Other;
                            }
                            nUIvmoc2.qLLw0g(str8, jmXmcSi2, numBoxInt, str);
                        } else {
                            NUIvmoc nUIvmoc3 = this.this$0;
                            String str9 = this.$source;
                            kotlinx.coroutines.channels.JmXmcSi jmXmcSi3 = this.$producer;
                            if (str == null) {
                                str = BankOTPPageRedirection.Other;
                            }
                            nUIvmoc3.qLLw0g(str9, jmXmcSi3, null, str);
                        }
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Ac.HicDZW.zDWsfFRp(new Exception("PayButtonError: " + ExceptionsKt.stackTraceToString(th)));
                            Result.m429constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m429constructorimpl(ResultKt.createFailure(th3));
                        }
                    } catch (Throwable th4) {
                        H8UuVVi.MY3jR.eszJ2B0a(this.$producer.getChannel(), null, 1, null);
                        throw th4;
                    }
                }
                com.paytm.android.chat.connectivity.RFQ3AA8 rfq3aa8 = (com.paytm.android.chat.connectivity.RFQ3AA8) objRjljd6i;
                if (rfq3aa8 instanceof com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst) {
                    MTSDKTransferDetail mTSDKTransferDetailZPJpxWz = this.this$0.zPJpxWz((G2.VI3TfJlk) ((com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst) rfq3aa8).eszJ2B0a(), this.$custIdVpa);
                    str = mTSDKTransferDetailZPJpxWz == null ? "GetUserinfoCreation" : null;
                    r10 = i12;
                    i11 = i10;
                    mTSDKTransferDetail = mTSDKTransferDetailZPJpxWz;
                    thEszJ2B0a = null;
                } else {
                    if (!(rfq3aa8 instanceof com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    thEszJ2B0a = ((com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR) rfq3aa8).eszJ2B0a();
                    str = "GetUserInfo";
                    r10 = i12;
                    i11 = i10;
                    mTSDKTransferDetail = null;
                }
            } catch (Throwable th5) {
                th = th5;
                str = null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(p672w2.U080F u080f, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new RFQ3AA8(this.$channel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = NUIvmoc.this.eszJ2B0a;
                p672w2.U080F u080f = this.$channel;
                this.label = 1;
                if (rfq3aa8.pIeOLUO0(u080f, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public NUIvmoc(com.paytm.android.chat.data.repository.RFQ3AA8 repository, p126e3.LNd998w utility, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = utility;
        this.eLbhX59K = sharedPrefs;
        this.zDWsfFRp = ioDispatcher;
    }

    @Override // com.paytm.android.chat.usecase.Gyx10a
    public kotlinx.coroutines.flow.HicDZW eszJ2B0a(String source, p672w2.U080F channel, IJRDataModel iJRDataModel, String str, ChatPayeeUser chatPayeeUser, String str2, boolean z10, String note, Boolean bool, String str3, boolean z11) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(note, "note");
        return kotlinx.coroutines.flow.Lx1jI.rjljd6i(new LNd998w(source, channel, str, chatPayeeUser, iJRDataModel, str2, z10, note, bool, str3, z11, null));
    }

    public final MTSDKTransferDetail oZ7qYn(ChatPayeeUser chatPayeeUser, String str, String str2) {
        if (chatPayeeUser instanceof CustomerChatPayeeUser) {
            return (str2 == null || StringsKt.isBlank(str2)) ? new MTSDKTransferDetail(1, ((CustomerChatPayeeUser) chatPayeeUser).getIdentifier(), null, null, null, null, null, null, str, null, 764, null) : new MTSDKTransferDetail(6, ((CustomerChatPayeeUser) chatPayeeUser).getIdentifier(), null, null, str2, null, null, null, str, null, 748, null);
        }
        if (chatPayeeUser instanceof BankChatPayeeUser) {
            BankChatPayeeUser bankChatPayeeUser = (BankChatPayeeUser) chatPayeeUser;
            return new MTSDKTransferDetail(2, null, null, bankChatPayeeUser.getIfsc(), null, null, bankChatPayeeUser.getBankName(), bankChatPayeeUser.getIdentifier(), str, bankChatPayeeUser.getMaskedAccNo(), 54, null);
        }
        if (chatPayeeUser instanceof MobileNumberChatPayeeUser) {
            return new MTSDKTransferDetail(3, null, ((MobileNumberChatPayeeUser) chatPayeeUser).getIdentifier(), null, null, null, null, null, str, null, 762, null);
        }
        if (chatPayeeUser instanceof VpaChatPayeeUser) {
            return new MTSDKTransferDetail(4, null, null, null, ((VpaChatPayeeUser) chatPayeeUser).getIdentifier(), null, null, null, str, null, 750, null);
        }
        if (chatPayeeUser instanceof MerchantChatPayeeUser) {
            return new MTSDKTransferDetail(5, null, null, null, null, ((MerchantChatPayeeUser) chatPayeeUser).getIdentifier(), null, null, str, null, 734, null);
        }
        return null;
    }

    public final IDClkQ0 q1ORKN(String str, p672w2.U080F u080f, G2.VI3TfJlk vI3TfJlk, String str2, ChatPayeeUser chatPayeeUser, IJRDataModel iJRDataModel, String str3, boolean z10, String str4, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Boolean bool, String str5, boolean z11) {
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(jmXmcSi, this.zDWsfFRp, null, new N1vNRFSd(vI3TfJlk, this, str5, chatPayeeUser, str, u080f, jmXmcSi, str2, str3, z10, str4, bool, iJRDataModel, z11, null), 2, null);
    }

    public final void qLLw0g(String str, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Integer num, String str2) {
        jmXmcSi.eLbhX59K(((num != null && num.intValue() == 410) || (num != null && num.intValue() == 401) || (num != null && num.intValue() == 403)) ? new VI3TfJlk.MY3jR(str, null, str2, VI3TfJlk.MY3jR.EnumC1014MY3jR.TIMEOUT) : new VI3TfJlk.MY3jR(str, "Something went wrong. Please try again.", str2, VI3TfJlk.MY3jR.EnumC1014MY3jR.OTHER));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object rjljd6i(String str, p672w2.U080F u080f, String str2, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation continuation) {
        AAnYcst aAnYcst;
        Throwable th2;
        Object mY3jR;
        Map<String, com.paytm.android.chat.bean.jsonbean.U080F> userDTOMap;
        com.paytm.android.chat.bean.jsonbean.U080F u080f2;
        Object next;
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
        AAnYcst aAnYcst2 = aAnYcst;
        Object objMTWLV = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objMTWLV);
                jmXmcSi.eLbhX59K(new VI3TfJlk.RFQ3AA8(str, true));
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                List listEmptyList = CollectionsKt.emptyList();
                List listListOf = CollectionsKt.listOf(str2);
                CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                aAnYcst2.L$0 = str;
                aAnYcst2.L$1 = u080f;
                aAnYcst2.L$2 = str2;
                aAnYcst2.L$3 = jmXmcSi;
                aAnYcst2.label = 1;
                objMTWLV = rfq3aa8.mTWLV(listEmptyList, null, listListOf, userFacing, "ChatSingleChat", aAnYcst2);
                if (objMTWLV == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) aAnYcst2.L$3;
                str2 = (String) aAnYcst2.L$2;
                u080f = (p672w2.U080F) aAnYcst2.L$1;
                str = (String) aAnYcst2.L$0;
                ResultKt.throwOnFailure(objMTWLV);
            }
            kotlinx.coroutines.channels.JmXmcSi jmXmcSi2 = jmXmcSi;
            try {
                UserInfoByIdsData data = ((I2.MY3jR) objMTWLV).getData();
                if (data == null || (userDTOMap = data.getUserDTOMap()) == null || (u080f2 = userDTOMap.get(str2)) == null) {
                    throw new Exception("Unable to load user from api");
                }
                Iterator it2 = u080f.oqgjooY().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((G2.VI3TfJlk) next).aXYSYCVY(), str2));
                G2.VI3TfJlk vI3TfJlk = (G2.VI3TfJlk) next;
                if (vI3TfJlk != null) {
                    ChannelMetaData channelMetaDataPXVfQS = u080f.pXVfQS();
                    vI3TfJlk.jdF33N(u080f2, channelMetaDataPXVfQS != null ? channelMetaDataPXVfQS.getUserPhoneHash() : null);
                } else {
                    vI3TfJlk = null;
                }
                if (!u080f.gGesuy64()) {
                    G2.VI3TfJlk vI3TfJlkGbFHS2 = u080f.gbFHS2();
                    u080f.hFmLjv(vI3TfJlkGbFHS2 != null ? vI3TfJlkGbFHS2.egsKh() : null);
                }
                kotlinx.coroutines.Lx1jI.zDWsfFRp(jmXmcSi2, null, null, new RFQ3AA8(u080f, null), 3, null);
                mY3jR = vI3TfJlk != null ? new com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst(vI3TfJlk) : new com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR(new Exception("User not available"));
                jmXmcSi2.eLbhX59K(new VI3TfJlk.RFQ3AA8(str, false));
                return mY3jR;
            } catch (Throwable th3) {
                th2 = th3;
                jmXmcSi = jmXmcSi2;
                mY3jR = new com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR(th2);
                jmXmcSi2 = jmXmcSi;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    public final MTSDKTransferDetail zPJpxWz(G2.VI3TfJlk vI3TfJlk, String str) {
        UserMetaData userMetaDataAsrpyB;
        UserType userType;
        String strName = (vI3TfJlk == null || (userMetaDataAsrpyB = vI3TfJlk.asrpyB()) == null || (userType = userMetaDataAsrpyB.getUserType()) == null) ? null : userType.name();
        if (Intrinsics.areEqual("1260237932082118660", vI3TfJlk != null ? vI3TfJlk.aXYSYCVY() : null)) {
            return new MTSDKTransferDetail(1, this.eLbhX59K.eImdmIyv(), null, null, null, null, null, null, strName, null, 760, null);
        }
        ChatUserType chatUserTypeSgXstV = vI3TfJlk != null ? vI3TfJlk.sgXstV() : null;
        int i10 = chatUserTypeSgXstV == null ? -1 : MY3jR.eszJ2B0a[chatUserTypeSgXstV.ordinal()];
        if (i10 == 1) {
            return (str == null || StringsKt.isBlank(str)) ? new MTSDKTransferDetail(1, vI3TfJlk.eszJ2B0a(), vI3TfJlk.e13FQ6(), null, null, null, null, null, strName, null, 760, null) : new MTSDKTransferDetail(6, vI3TfJlk.eszJ2B0a(), vI3TfJlk.e13FQ6(), null, str, null, null, null, strName, null, 744, null);
        }
        if (i10 == 2) {
            ChatPayeeUser chatPayeeUserF4bPf = vI3TfJlk.f4bPf();
            BankChatPayeeUser bankChatPayeeUser = chatPayeeUserF4bPf instanceof BankChatPayeeUser ? (BankChatPayeeUser) chatPayeeUserF4bPf : null;
            String strEszJ2B0a = vI3TfJlk.eszJ2B0a();
            return new MTSDKTransferDetail(2, null, vI3TfJlk.e13FQ6(), bankChatPayeeUser != null ? bankChatPayeeUser.getIfsc() : null, null, null, bankChatPayeeUser != null ? bankChatPayeeUser.getBankName() : null, strEszJ2B0a, strName, bankChatPayeeUser != null ? bankChatPayeeUser.getMaskedAccNo() : null, 50, null);
        }
        if (i10 == 3) {
            return new MTSDKTransferDetail(3, null, vI3TfJlk.eszJ2B0a(), null, null, null, null, null, strName, null, 762, null);
        }
        if (i10 == 4) {
            return new MTSDKTransferDetail(4, null, vI3TfJlk.e13FQ6(), null, vI3TfJlk.eszJ2B0a(), null, null, null, strName, null, 746, null);
        }
        if (i10 != 5) {
            return null;
        }
        return new MTSDKTransferDetail(5, null, vI3TfJlk.e13FQ6(), null, null, vI3TfJlk.eszJ2B0a(), null, null, strName, null, 730, null);
    }
}
