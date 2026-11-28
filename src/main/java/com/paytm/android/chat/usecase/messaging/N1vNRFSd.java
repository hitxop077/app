package com.paytm.android.chat.usecase.messaging;

import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.data.models.messages.MPCPreviewDrawable;
import com.paytm.android.chat.utils.ChatMessageState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import p217h2.AfGFIA;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements LNd998w {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final com.paytm.android.chat.data.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.eLbhX59K(null, null, null, this);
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

    public N1vNRFSd(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.data.MY3jR configStore) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = configStore;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object eLbhX59K(U080F u080f, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, String str, Continuation continuation) {
        AAnYcst aAnYcst;
        com.paytm.android.chat.data.models.messages.Bv3FS bv3FSOsx7Pl0E;
        Object objZlPyDfl;
        MPCPreviewDrawable mPCPreviewDrawable;
        MTSDKPostPaymentResponse mTSDKPostPaymentResponse2;
        U080F u080f2 = u080f;
        MTSDKPostPaymentResponse mTSDKPostPaymentResponse3 = mTSDKPostPaymentResponse;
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
            D2.AAnYcst aAnYcst2 = new D2.AAnYcst(mTSDKPostPaymentResponse3, this.aXYSYCVY.uTIfLNK0(), str);
            bv3FSOsx7Pl0E = aAnYcst2.osx7Pl0E(u080f2);
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            p552s2.MY3jR mY3jRIvfTYNl = aAnYcst2.ivfTYNl(bv3FSOsx7Pl0E, u080f2);
            aAnYcst.L$0 = u080f2;
            aAnYcst.L$1 = mTSDKPostPaymentResponse3;
            aAnYcst.L$2 = bv3FSOsx7Pl0E;
            aAnYcst.label = 1;
            objZlPyDfl = rfq3aa8.zlPyDfl(mY3jRIvfTYNl, aAnYcst);
            if (objZlPyDfl != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            com.paytm.android.chat.data.models.messages.Bv3FS bv3FS = (com.paytm.android.chat.data.models.messages.Bv3FS) aAnYcst.L$2;
            mTSDKPostPaymentResponse3 = (MTSDKPostPaymentResponse) aAnYcst.L$1;
            U080F u080f3 = (U080F) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            bv3FSOsx7Pl0E = bv3FS;
            u080f2 = u080f3;
            objZlPyDfl = obj;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mTSDKPostPaymentResponse2 = (MTSDKPostPaymentResponse) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mTSDKPostPaymentResponse2.getAmount();
        mTSDKPostPaymentResponse2.getUniqueKey();
        return Unit.INSTANCE;
        if (((Boolean) objZlPyDfl).booleanValue()) {
            String messageId = bv3FSOsx7Pl0E.messageId;
            Intrinsics.checkNotNullExpressionValue(messageId, "messageId");
            String customType = bv3FSOsx7Pl0E.customType;
            Intrinsics.checkNotNullExpressionValue(customType, "customType");
            String str2 = bv3FSOsx7Pl0E.sendId;
            ChatMessageState chatMessageState = ChatMessageState.UNKNOWN;
            String string = bv3FSOsx7Pl0E.message.toString();
            int status = bv3FSOsx7Pl0E.bean.getStatus();
            if (status == 0) {
                mPCPreviewDrawable = MPCPreviewDrawable.RUPEE;
            } else if (status != 1) {
                mPCPreviewDrawable = status != 2 ? MPCPreviewDrawable.PENDING : MPCPreviewDrawable.PENDING;
            } else {
                mPCPreviewDrawable = MPCPreviewDrawable.FAIL;
            }
            MPCPreviewDrawable mPCPreviewDrawable2 = mPCPreviewDrawable;
            Long createdAt = bv3FSOsx7Pl0E.createdAt;
            Intrinsics.checkNotNullExpressionValue(createdAt, "createdAt");
            MPCMessagePreview mPCMessagePreview = new MPCMessagePreview(0L, messageId, customType, str2, chatMessageState, string, mPCPreviewDrawable2, createdAt.longValue(), bv3FSOsx7Pl0E.updatedAt, null, Boxing.boxBoolean(false), 1, null);
            mPCMessagePreview.setAmount(mTSDKPostPaymentResponse3.getAmount());
            mPCMessagePreview.setTxnStatus(bv3FSOsx7Pl0E.bean.getStatus());
            u080f2.k85yoboL(mPCMessagePreview);
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa9 = this.eszJ2B0a;
            aAnYcst.L$0 = mTSDKPostPaymentResponse3;
            aAnYcst.L$1 = null;
            aAnYcst.L$2 = null;
            aAnYcst.label = 2;
            if (rfq3aa9.pIeOLUO0(u080f2, aAnYcst) != coroutine_suspended) {
                mTSDKPostPaymentResponse2 = mTSDKPostPaymentResponse3;
                mTSDKPostPaymentResponse2.getAmount();
                mTSDKPostPaymentResponse2.getUniqueKey();
            }
            return coroutine_suspended;
        }
        mTSDKPostPaymentResponse3.getAmount();
        mTSDKPostPaymentResponse3.getUniqueKey();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.paytm.android.chat.usecase.messaging.LNd998w
    public Object eszJ2B0a(U080F u080f, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, Continuation continuation) {
        Object objELbhX59K;
        Object objELbhX59K2;
        Object objELbhX59K3;
        if (u080f.gGesuy64()) {
            return Unit.INSTANCE;
        }
        AfGFIA afGFIAKOOHmYh = this.aXYSYCVY.kOOHmYh();
        String strRjljd6i = com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
        switch (strRjljd6i.hashCode()) {
            case -1882253182:
                if (!strRjljd6i.equals(TxNotifyData.PAYMENT_STATUS_TXN_PENDING)) {
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                } else {
                    if (Intrinsics.areEqual(afGFIAKOOHmYh.getEnableOfflinePending(), Boxing.boxBoolean(true))) {
                        objELbhX59K = eLbhX59K(u080f, mTSDKPostPaymentResponse, this.aXYSYCVY.wZvYQ(), continuation);
                        if (objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objELbhX59K;
                        }
                        return Unit.INSTANCE;
                    }
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                }
                return Unit.INSTANCE;
            case -1149187101:
                if (!strRjljd6i.equals("SUCCESS")) {
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                } else {
                    if (Intrinsics.areEqual(afGFIAKOOHmYh.getEnableOfflineSuccess(), Boxing.boxBoolean(true))) {
                        objELbhX59K2 = eLbhX59K(u080f, mTSDKPostPaymentResponse, this.aXYSYCVY.oZ7qYn(), continuation);
                        if (objELbhX59K2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objELbhX59K2;
                        }
                        return Unit.INSTANCE;
                    }
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                }
                return Unit.INSTANCE;
            case -368591510:
                if (!strRjljd6i.equals("FAILURE")) {
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                } else {
                    if (Intrinsics.areEqual(afGFIAKOOHmYh.getEnableOfflineFailure(), Boxing.boxBoolean(true))) {
                        objELbhX59K3 = eLbhX59K(u080f, mTSDKPostPaymentResponse, this.aXYSYCVY.z3luKc(), continuation);
                        if (objELbhX59K3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objELbhX59K3;
                        }
                        return Unit.INSTANCE;
                    }
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                }
                return Unit.INSTANCE;
            case 35394935:
                if (!strRjljd6i.equals("PENDING")) {
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                } else {
                    if (Intrinsics.areEqual(afGFIAKOOHmYh.getEnableOfflinePending(), Boxing.boxBoolean(true))) {
                        objELbhX59K = eLbhX59K(u080f, mTSDKPostPaymentResponse, this.aXYSYCVY.wZvYQ(), continuation);
                        if (objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objELbhX59K;
                        }
                        return Unit.INSTANCE;
                    }
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                }
                return Unit.INSTANCE;
            case 1228132078:
                if (!strRjljd6i.equals("TXN_SUCCESS")) {
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                } else {
                    if (Intrinsics.areEqual(afGFIAKOOHmYh.getEnableOfflineSuccess(), Boxing.boxBoolean(true))) {
                        objELbhX59K2 = eLbhX59K(u080f, mTSDKPostPaymentResponse, this.aXYSYCVY.oZ7qYn(), continuation);
                        if (objELbhX59K2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objELbhX59K2;
                        }
                        return Unit.INSTANCE;
                    }
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                }
                return Unit.INSTANCE;
            case 2008727669:
                if (!strRjljd6i.equals("TXN_FAILURE")) {
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                } else {
                    if (Intrinsics.areEqual(afGFIAKOOHmYh.getEnableOfflineFailure(), Boxing.boxBoolean(true))) {
                        objELbhX59K3 = eLbhX59K(u080f, mTSDKPostPaymentResponse, this.aXYSYCVY.z3luKc(), continuation);
                        if (objELbhX59K3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objELbhX59K3;
                        }
                        return Unit.INSTANCE;
                    }
                    com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                    mTSDKPostPaymentResponse.getAmount();
                    mTSDKPostPaymentResponse.getUniqueKey();
                }
                return Unit.INSTANCE;
            default:
                com.paytm.android.chat.Bv3FS.rjljd6i(mTSDKPostPaymentResponse);
                mTSDKPostPaymentResponse.getAmount();
                mTSDKPostPaymentResponse.getUniqueKey();
                return Unit.INSTANCE;
        }
    }
}
