package com.paytm.android.chat.usecase.moneytransfer;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a implements VI3TfJlk {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final R2.N1vNRFSd aXYSYCVY;
    public final com.paytm.android.chat.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatUserType.values().length];
            try {
                iArr[ChatUserType.MERCHANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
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
    public static final class RFQ3AA8 implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ ChatUserType gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ ChatUserType gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ String zYD7SXW6;

            /* JADX INFO: renamed from: com.paytm.android.chat.usecase.moneytransfer.Gyx10a$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1027MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1027MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, String str, ChatUserType chatUserType, String str2) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = str;
                this.gmzPK = chatUserType;
                this.zYD7SXW6 = str2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0017  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1027MY3jR c1027MY3jR;
                if (continuation instanceof C1027MY3jR) {
                    c1027MY3jR = (C1027MY3jR) continuation;
                    int i10 = c1027MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1027MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1027MY3jR = new C1027MY3jR(continuation);
                    }
                } else {
                    c1027MY3jR = new C1027MY3jR(continuation);
                }
                Object obj2 = c1027MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1027MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    Object mY3jR = (Y2.Gyx10a) obj;
                    if (mY3jR instanceof Y2.Gyx10a.AAnYcst) {
                        Y2.Gyx10a.AAnYcst aAnYcst = (Y2.Gyx10a.AAnYcst) mY3jR;
                        mY3jR = new Y2.Gyx10a.AAnYcst(aAnYcst.qLLw0g(), aAnYcst.dUI84(), this.vo5p9AUA, null, this.gmzPK, this.zYD7SXW6, true, aAnYcst.ivfTYNl(), null, 264, null);
                    } else if (mY3jR instanceof Y2.Gyx10a.RFQ3AA8) {
                        mY3jR = new Y2.Gyx10a.RFQ3AA8(this.vo5p9AUA, true);
                    } else if (mY3jR instanceof Y2.Gyx10a.MY3jR) {
                        Y2.Gyx10a.MY3jR mY3jR2 = (Y2.Gyx10a.MY3jR) mY3jR;
                        mY3jR = new Y2.Gyx10a.MY3jR(this.vo5p9AUA, mY3jR2.eszJ2B0a(), true, mY3jR2.aXYSYCVY());
                    }
                    c1027MY3jR.label = 1;
                    if (jqavh.emit(mY3jR, c1027MY3jR) == coroutine_suspended) {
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

        public RFQ3AA8(kotlinx.coroutines.flow.HicDZW hicDZW, String str, ChatUserType chatUserType, String str2) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = str;
            this.gmzPK = chatUserType;
            this.zYD7SXW6 = str2;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public Gyx10a(com.paytm.android.chat.AAnYcst chatCommunicator, R2.N1vNRFSd analyticsManager) {
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        this.eszJ2B0a = chatCommunicator;
        this.aXYSYCVY = analyticsManager;
    }

    public final void aXYSYCVY(MTSDKReceiverDetail mTSDKReceiverDetail, ChatUserType chatUserType) {
        MTSDKTransferDetail transferDetail = mTSDKReceiverDetail.getTransferDetail();
        String strELbhX59K = eLbhX59K(transferDetail, chatUserType);
        String customerId = transferDetail.getCustomerId();
        String str = customerId == null ? "" : customerId;
        String vpa = transferDetail.getVpa();
        String str2 = vpa == null ? "" : vpa;
        String accRefId = transferDetail.getAccRefId();
        String str3 = accRefId == null ? "" : accRefId;
        String merchantId = transferDetail.getMerchantId();
        R2.N1vNRFSd.qLLw0g(this.aXYSYCVY, "main-chat-screen", R2.W7Cnq5.EAS_DATA_PARSING, "/mt_main_chat_screen", strELbhX59K, str, str2, str3, merchantId == null ? "" : merchantId, zDWsfFRp(mTSDKReceiverDetail), null, null, 1536, null);
    }

    public final String eLbhX59K(MTSDKTransferDetail mTSDKTransferDetail, ChatUserType chatUserType) {
        switch (mTSDKTransferDetail.getTransferMode()) {
            case 1:
            case 6:
                return ChannelCustomType.Types.P2P.USER;
            case 2:
                return ChannelCustomType.Types.P2BK.BANK;
            case 3:
                return AAnYcst.eszJ2B0a[chatUserType.ordinal()] == 1 ? ChannelCustomType.Types.P2P.MERCHANT : ChannelCustomType.Types.P2P.USER;
            case 4:
                return ChannelCustomType.Types.P2C.VPA;
            case 5:
                return ChannelCustomType.Types.P2P.MERCHANT;
            default:
                return SDKConstants.UNKNOWN;
        }
    }

    @Override // com.paytm.android.chat.usecase.moneytransfer.VI3TfJlk
    public Object eszJ2B0a(Activity activity, QLaNltKD qLaNltKD, String str, MTSDKReceiverDetail mTSDKReceiverDetail, Triple triple, MPCChatSourceTracker mPCChatSourceTracker, Continuation continuation) {
        String str2 = (String) triple.component1();
        ChatUserType chatUserType = (ChatUserType) triple.component2();
        String str3 = (String) triple.component3();
        aXYSYCVY(mTSDKReceiverDetail, chatUserType);
        return new RFQ3AA8(this.eszJ2B0a.sVizei(activity, qLaNltKD, str, mTSDKReceiverDetail, str2, mPCChatSourceTracker), str, chatUserType, str3);
    }

    public final String zDWsfFRp(MTSDKReceiverDetail mTSDKReceiverDetail) {
        String contactBookName = mTSDKReceiverDetail.getContactBookName();
        if (contactBookName != null && !StringsKt.isBlank(contactBookName)) {
            return "contact_book";
        }
        String bankingName = mTSDKReceiverDetail.getBankingName();
        if (bankingName == null || StringsKt.isBlank(bankingName)) {
            return !StringsKt.isBlank(mTSDKReceiverDetail.getDisplayName()) ? "chat_display_name" : SDKConstants.UNKNOWN;
        }
        return "banking_name";
    }
}
