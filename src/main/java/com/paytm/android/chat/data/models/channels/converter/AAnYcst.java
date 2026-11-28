package com.paytm.android.chat.data.models.channels.converter;

import G2.VI3TfJlk;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.data.models.messages.MPCPreviewDrawable;
import com.paytm.android.chat.data.repository.RFQ3AA8;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.android.chat.utils.GU39Hcg;
import com.paytm.android.chat.utils.SFMiYa;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JQAVH;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import p249i3.N1vNRFSd;
import p672w2.U080F;
import p701x2.LNd998w;
import p701x2.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: com.paytm.android.chat.data.models.channels.converter.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0943AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sbId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0943AAnYcst(String str, Continuation<? super C0943AAnYcst> continuation) {
            super(2, continuation);
            this.$sbId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0943AAnYcst(this.$sbId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                RFQ3AA8 rfq3aa8NyeBEo = N2.MY3jR.eszJ2B0a().nyeBEo();
                String str = this.$sbId;
                this.label = 1;
                obj = rfq3aa8NyeBEo.eLbhX59K(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p552s2.RFQ3AA8 rfq3aa8 = (p552s2.RFQ3AA8) obj;
            if (rfq3aa8 != null) {
                return rfq3aa8.aXYSYCVY();
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((C0943AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N1vNRFSd.values().length];
            try {
                iArr[N1vNRFSd.MASKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N1vNRFSd.SHOW_PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N1vNRFSd.SHOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[N1vNRFSd.SHOW_VPA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0253  */
    /* JADX WARN: Code duplicated, block: B:96:0x0259  */
    /* JADX WARN: Code duplicated, block: B:99:0x0278  */
    public static final LastMessage aXYSYCVY(U080F u080f, boolean z10, String str, boolean z11) {
        String str2;
        MPCPreviewDrawable previewDrawable;
        int iOrdinal;
        Boolean boolIsMessageHidden;
        boolean zBooleanValue;
        String amount;
        com.paytm.android.chat.data.MY3jR mY3jREImdmIyv = N2.MY3jR.eszJ2B0a().eImdmIyv();
        if (z10) {
            Long lD3penA = u080f.d3penA();
            MPCMessagePreview mPCMessagePreviewYiLiUsMh = u080f.yiLiUsMh();
            if (mPCMessagePreviewYiLiUsMh == null) {
                mPCMessagePreviewYiLiUsMh = (!mY3jREImdmIyv.egsKh() || lD3penA == null || lD3penA.longValue() <= 0) ? null : new MPCMessagePreview(0L, "0", "", "", ChatMessageState.UNKNOWN, N2.MY3jR.eszJ2B0a().uTIfLNK0().mTWLV(u080f.fIz14cTt()), MPCPreviewDrawable.NONE, lD3penA.longValue(), null, null, null, 1, null);
            }
            if (mPCMessagePreviewYiLiUsMh != null) {
                String strOZ7qYn = AppUtilKt.oZ7qYn(mPCMessagePreviewYiLiUsMh.getAmount());
                String strCNOKsX = "";
                String str3 = strOZ7qYn == null ? "" : strOZ7qYn;
                if (Intrinsics.areEqual(mPCMessagePreviewYiLiUsMh.getCustomType(), "TRANSFER") && (amount = mPCMessagePreviewYiLiUsMh.getAmount()) != null && !StringsKt.isBlank(amount)) {
                    if (AppUtilKt.baBvqf(mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp(), Integer.valueOf(mPCMessagePreviewYiLiUsMh.getTxnStatus()))) {
                        long msgPreviewTimeStamp = mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp();
                        boolean zAreEqual = Intrinsics.areEqual(str, mPCMessagePreviewYiLiUsMh.getSenderId());
                        int value = mPCMessagePreviewYiLiUsMh.getStatus().getValue();
                        int iOrdinal2 = MPCPreviewDrawable.FAIL.ordinal();
                        Boolean boolIsMessageHidden2 = mPCMessagePreviewYiLiUsMh.isMessageHidden();
                        return new LastMessage.PaymentMessage(str3, msgPreviewTimeStamp, zAreEqual, 1, value, "TRANSFER_FAIL", iOrdinal2, boolIsMessageHidden2 != null ? boolIsMessageHidden2.booleanValue() : false);
                    }
                    long msgPreviewTimeStamp2 = mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp();
                    boolean zAreEqual2 = Intrinsics.areEqual(str, mPCMessagePreviewYiLiUsMh.getSenderId());
                    int txnStatus = mPCMessagePreviewYiLiUsMh.getTxnStatus();
                    int value2 = mPCMessagePreviewYiLiUsMh.getStatus().getValue();
                    String customType = mPCMessagePreviewYiLiUsMh.getCustomType();
                    MPCPreviewDrawable previewDrawable2 = mPCMessagePreviewYiLiUsMh.getPreviewDrawable();
                    int iOrdinal3 = previewDrawable2 != null ? previewDrawable2.ordinal() : -1;
                    Boolean boolIsMessageHidden3 = mPCMessagePreviewYiLiUsMh.isMessageHidden();
                    return new LastMessage.PaymentMessage(str3, msgPreviewTimeStamp2, zAreEqual2, txnStatus, value2, customType, iOrdinal3, boolIsMessageHidden3 != null ? boolIsMessageHidden3.booleanValue() : false);
                }
                if (z11 && !Intrinsics.areEqual(mPCMessagePreviewYiLiUsMh.getCustomType(), "TRANSFER_FAIL")) {
                    String strMTWLV = N2.MY3jR.eszJ2B0a().uTIfLNK0().mTWLV(u080f.fIz14cTt());
                    int iOrdinal4 = MPCPreviewDrawable.NONE.ordinal();
                    String customType2 = mPCMessagePreviewYiLiUsMh.getCustomType();
                    int iOrdinal5 = ChatMessageState.UNKNOWN.ordinal();
                    boolean zAreEqual3 = Intrinsics.areEqual(str, mPCMessagePreviewYiLiUsMh.getSenderId());
                    long msgPreviewTimeStamp3 = mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp();
                    Boolean boolIsMessageHidden4 = mPCMessagePreviewYiLiUsMh.isMessageHidden();
                    return new LastMessage.OtherMessage(strMTWLV, iOrdinal4, customType2, iOrdinal5, zAreEqual3, msgPreviewTimeStamp3, boolIsMessageHidden4 != null ? boolIsMessageHidden4.booleanValue() : false);
                }
                if (Intrinsics.areEqual(mPCMessagePreviewYiLiUsMh.getCustomType(), "dk_txt")) {
                    String strMTWLV2 = N2.MY3jR.eszJ2B0a().uTIfLNK0().mTWLV(u080f.fIz14cTt());
                    int iOrdinal6 = MPCPreviewDrawable.NONE.ordinal();
                    String customType3 = mPCMessagePreviewYiLiUsMh.getCustomType();
                    int iOrdinal7 = ChatMessageState.UNKNOWN.ordinal();
                    boolean zAreEqual4 = Intrinsics.areEqual(str, mPCMessagePreviewYiLiUsMh.getSenderId());
                    long msgPreviewTimeStamp4 = mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp();
                    Boolean boolIsMessageHidden5 = mPCMessagePreviewYiLiUsMh.isMessageHidden();
                    return new LastMessage.OtherMessage(strMTWLV2, iOrdinal6, customType3, iOrdinal7, zAreEqual4, msgPreviewTimeStamp4, boolIsMessageHidden5 != null ? boolIsMessageHidden5.booleanValue() : false);
                }
                if (!u080f.gGesuy64()) {
                    String previewText = mPCMessagePreviewYiLiUsMh.getPreviewText();
                    if (previewText != null) {
                        str2 = previewText;
                    }
                    previewDrawable = mPCMessagePreviewYiLiUsMh.getPreviewDrawable();
                    if (previewDrawable != null) {
                        iOrdinal = previewDrawable.ordinal();
                    } else {
                        iOrdinal = -1;
                    }
                    String customType4 = mPCMessagePreviewYiLiUsMh.getCustomType();
                    int value3 = mPCMessagePreviewYiLiUsMh.getStatus().getValue();
                    boolean zAreEqual5 = Intrinsics.areEqual(str, mPCMessagePreviewYiLiUsMh.getSenderId());
                    long msgPreviewTimeStamp5 = mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp();
                    boolIsMessageHidden = mPCMessagePreviewYiLiUsMh.isMessageHidden();
                    if (boolIsMessageHidden != null) {
                        zBooleanValue = boolIsMessageHidden.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    return new LastMessage.OtherMessage(str2, iOrdinal, customType4, value3, zAreEqual5, msgPreviewTimeStamp5, zBooleanValue);
                }
                if ("GROUP_ADMM".equals(mPCMessagePreviewYiLiUsMh.getCustomType())) {
                    String previewText2 = mPCMessagePreviewYiLiUsMh.getPreviewText();
                    strCNOKsX = u080f.cNOKsX(previewText2 != null ? previewText2 : "");
                } else {
                    String senderId = mPCMessagePreviewYiLiUsMh.getSenderId();
                    if (senderId == null || senderId.length() == 0 || Intrinsics.areEqual(str, senderId)) {
                        mPCMessagePreviewYiLiUsMh.setSenderName("You : ");
                    } else {
                        GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                        String strGA0EO = Bv3FS.gA0EO(u080f.oG3PNj().oZ7qYn(senderId));
                        if (strGA0EO == null) {
                            strGA0EO = "Member";
                        }
                        mPCMessagePreviewYiLiUsMh.setSenderName(gU39Hcg.dUI84(strGA0EO) + " : ");
                    }
                    String senderName = mPCMessagePreviewYiLiUsMh.getSenderName();
                    String previewText3 = mPCMessagePreviewYiLiUsMh.getPreviewText();
                    strCNOKsX = senderName + ((Object) U080F.zgyCN88q(u080f, previewText3 == null ? "" : previewText3, mY3jREImdmIyv.htsFy(), new Function1() { // from class: com.paytm.android.chat.data.models.channels.converter.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AAnYcst.eLbhX59K((String) obj);
                        }
                    }, null, null, 8, null));
                }
                str2 = strCNOKsX;
                previewDrawable = mPCMessagePreviewYiLiUsMh.getPreviewDrawable();
                if (previewDrawable != null) {
                    iOrdinal = previewDrawable.ordinal();
                } else {
                    iOrdinal = -1;
                }
                String customType5 = mPCMessagePreviewYiLiUsMh.getCustomType();
                int value4 = mPCMessagePreviewYiLiUsMh.getStatus().getValue();
                boolean zAreEqual6 = Intrinsics.areEqual(str, mPCMessagePreviewYiLiUsMh.getSenderId());
                long msgPreviewTimeStamp6 = mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp();
                boolIsMessageHidden = mPCMessagePreviewYiLiUsMh.isMessageHidden();
                if (boolIsMessageHidden != null) {
                    zBooleanValue = boolIsMessageHidden.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return new LastMessage.OtherMessage(str2, iOrdinal, customType5, value4, zAreEqual6, msgPreviewTimeStamp6, zBooleanValue);
            }
        }
        return null;
    }

    public static final String eLbhX59K(String sbId) {
        Intrinsics.checkNotNullParameter(sbId, "sbId");
        return (String) JQAVH.aXYSYCVY(null, new C0943AAnYcst(sbId, null), 1, null);
    }

    public static final String ivfTYNl(U080F u080f, boolean z10) {
        String strD3penA;
        ChatPayeeUser chatPayeeUserEszJ2B0a = XbU7b.MY3jR.eszJ2B0a(u080f.oG3PNj(), null, 1, null);
        LNd998w lNd998wOG3PNj = u080f.oG3PNj();
        String strZDWsfFRp = zDWsfFRp(x2.AAnYcst.MY3jR.aXYSYCVY(lNd998wOG3PNj, null, 1, null), z10);
        if (chatPayeeUserEszJ2B0a instanceof BankChatPayeeUser) {
            VI3TfJlk vI3TfJlkZDWsfFRp = x2.N1vNRFSd.MY3jR.zDWsfFRp(lNd998wOG3PNj, null, 1, null);
            return (vI3TfJlkZDWsfFRp == null || (strD3penA = vI3TfJlkZDWsfFRp.d3penA()) == null) ? ((BankChatPayeeUser) chatPayeeUserEszJ2B0a).getBankName() : strD3penA;
        }
        if (chatPayeeUserEszJ2B0a instanceof VpaChatPayeeUser) {
            int i10 = MY3jR.eszJ2B0a[p249i3.AAnYcst.eLbhX59K(u080f, x2.N1vNRFSd.MY3jR.ivfTYNl(lNd998wOG3PNj, null, 1, null), null, 4, null).ordinal()];
            if (i10 == 1) {
                return p249i3.AAnYcst.dUI84(((VpaChatPayeeUser) chatPayeeUserEszJ2B0a).getIdentifier());
            }
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    return ((VpaChatPayeeUser) chatPayeeUserEszJ2B0a).getIdentifier();
                }
                throw new NoWhenBranchMatchedException();
            }
            if (strZDWsfFRp == null) {
                return ((VpaChatPayeeUser) chatPayeeUserEszJ2B0a).getIdentifier();
            }
        }
        return strZDWsfFRp;
    }

    public static final MPCChatChannel osx7Pl0E(U080F u080f, boolean z10, boolean z11, boolean z12) {
        VI3TfJlk vI3TfJlkGbFHS2;
        String strAXYSYCVY;
        Long longOrNull;
        p643v2.MY3jR mY3jRYdGaB1bU;
        Intrinsics.checkNotNullParameter(u080f, "<this>");
        LNd998w lNd998wOG3PNj = u080f.oG3PNj();
        LastMessage lastMessageAXYSYCVY = aXYSYCVY(u080f, z10, N2.MY3jR.eszJ2B0a().mK94T().getUserId(), z12);
        VI3TfJlk vI3TfJlkGbFHS3 = u080f.gbFHS2();
        String strIvfTYNl = (vI3TfJlkGbFHS3 == null || (mY3jRYdGaB1bU = vI3TfJlkGbFHS3.ydGaB1bU()) == null) ? null : mY3jRYdGaB1bU.ivfTYNl();
        boolean zGGesuy64 = u080f.gGesuy64();
        String strMyMyVU = u080f.myMyVU();
        String strAB0u11 = u080f.aB0u11();
        String strE13FQ6 = u080f.e13FQ6();
        String strFIz14cTt = u080f.fIz14cTt();
        if (strFIz14cTt == null) {
            strFIz14cTt = "";
        }
        int iRE2D9ww = u080f.rE2D9ww();
        String strIvfTYNl2 = x2.AAnYcst.MY3jR.ivfTYNl(lNd998wOG3PNj, null, 1, null);
        if (!Intrinsics.areEqual(u080f.e13FQ6(), strIvfTYNl)) {
            strIvfTYNl = null;
        }
        String strEszJ2B0a = x2.N1vNRFSd.MY3jR.eszJ2B0a(lNd998wOG3PNj, null, 1, null);
        String strIvfTYNl3 = !u080f.gGesuy64() ? ivfTYNl(u080f, z11) : null;
        ChatPayeeUser chatPayeeUserEszJ2B0a = XbU7b.MY3jR.eszJ2B0a(lNd998wOG3PNj, null, 1, null);
        Long lYdGaB1bU = u080f.ydGaB1bU();
        long jLongValue = lYdGaB1bU != null ? lYdGaB1bU.longValue() : SFMiYa.eszJ2B0a();
        if (!u080f.gGesuy64() && (vI3TfJlkGbFHS2 = u080f.gbFHS2()) != null && (strAXYSYCVY = vI3TfJlkGbFHS2.aXYSYCVY()) != null && (longOrNull = StringsKt.toLongOrNull(strAXYSYCVY)) != null) {
            jLongValue = longOrNull.longValue();
        }
        boolean zJwHWK = u080f.jwHWK();
        boolean z13 = !u080f.r5PETn();
        String str = strIvfTYNl;
        String strOZ7qYn = x2.N1vNRFSd.MY3jR.osx7Pl0E(lNd998wOG3PNj, null, 1, null) != UserType.BANK ? x2.AAnYcst.MY3jR.oZ7qYn(lNd998wOG3PNj, null, 1, null) : null;
        Long lRrOpSI = u080f.rrOpSI();
        Long lYdGaB1bU2 = u080f.ydGaB1bU();
        return new MPCChatChannel(strMyMyVU, strAB0u11, strE13FQ6, strFIz14cTt, iRE2D9ww, strIvfTYNl2, str, strEszJ2B0a, strIvfTYNl3, chatPayeeUserEszJ2B0a, lastMessageAXYSYCVY, jLongValue, zJwHWK, z13, strOZ7qYn, zGGesuy64, lRrOpSI, lYdGaB1bU2 != null ? lYdGaB1bU2.longValue() : -1L);
    }

    public static final String zDWsfFRp(String str, boolean z10) {
        boolean z11 = str != null && StringsKt.startsWith$default(str, ku.XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null);
        boolean z12 = str != null && StringsKt.startsWith$default(str, "+91", false, 2, (Object) null);
        if (!z11 && z10) {
            if (str == null) {
                return null;
            }
            return "+91 " + str;
        }
        if (!z12 || z10) {
            return str;
        }
        if (str != null) {
            String strSubstring = str.substring(3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring != null) {
                return StringsKt.trim((CharSequence) strSubstring).toString();
            }
        }
        return null;
    }
}
