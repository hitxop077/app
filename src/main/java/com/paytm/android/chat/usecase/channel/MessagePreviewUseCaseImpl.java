package com.paytm.android.chat.usecase.channel;

import V2.LastMessage;
import V2.Sender;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.data.models.messages.MPCPreviewDrawable;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MessagePreviewUseCaseImpl implements HicDZW {
    public final p126e3.LNd998w aXYSYCVY;
    public final Lazy eLbhX59K;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public MessagePreviewUseCaseImpl(com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, p126e3.LNd998w utilityUseCase) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(utilityUseCase, "utilityUseCase");
        this.eszJ2B0a = prefs;
        this.aXYSYCVY = utilityUseCase;
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.usecase.channel.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MessagePreviewUseCaseImpl.rjljd6i(this.njNibPNp);
            }
        });
    }

    public static final String rjljd6i(MessagePreviewUseCaseImpl messagePreviewUseCaseImpl) {
        return messagePreviewUseCaseImpl.eszJ2B0a.getUserId();
    }

    public final MPCMessagePreview dUI84(LastMessage lastMessage) {
        String messageId = lastMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        String str = messageId;
        String customType = lastMessage.getCustomType();
        if (customType == null) {
            customType = "UNKNOWN";
        }
        String str2 = customType;
        Sender sender = lastMessage.getSender();
        String userId = sender != null ? sender.getUserId() : null;
        ChatMessageState chatMessageState = ChatMessageState.UNKNOWN;
        MPCPreviewDrawable mPCPreviewDrawable = MPCPreviewDrawable.NONE;
        Long createdAt = lastMessage.getCreatedAt();
        long jLongValue = createdAt != null ? createdAt.longValue() : -1L;
        Long updatedAt = lastMessage.getUpdatedAt();
        MPCMessagePreview mPCMessagePreview = new MPCMessagePreview(0L, str, str2, userId, chatMessageState, "", mPCPreviewDrawable, jLongValue, Long.valueOf(updatedAt != null ? updatedAt.longValue() : -1L), null, Boolean.FALSE, 1, null);
        mPCMessagePreview.setReplyIconResourceId(null);
        mPCMessagePreview.setSenderReplyText("");
        mPCMessagePreview.setReceiverReplyText("");
        mPCMessagePreview.setReplyContent("");
        return mPCMessagePreview;
    }

    public final MPCMessagePreview eLbhX59K(LastMessage lastMessage, String str) {
        MPCMessagePreview mPCMessagePreviewDUI84 = dUI84(lastMessage);
        mPCMessagePreviewDUI84.setAmount(null);
        mPCMessagePreviewDUI84.setPreviewText(this.aXYSYCVY.mTWLV(str));
        mPCMessagePreviewDUI84.setPreviewDrawable(MPCPreviewDrawable.NONE);
        return mPCMessagePreviewDUI84;
    }

    @Override // com.paytm.android.chat.usecase.channel.HicDZW
    public MPCMessagePreview eszJ2B0a(LastMessage lastMessage, String str) {
        if (lastMessage == null) {
            return null;
        }
        Sender sender = lastMessage.getSender();
        boolean zAreEqual = Intrinsics.areEqual(sender != null ? sender.getUserId() : null, oZ7qYn());
        String customType = lastMessage.getCustomType();
        if (customType != null) {
            int iHashCode = customType.hashCode();
            if (iHashCode != -1330289992) {
                if (iHashCode != 1131420402) {
                    if (iHashCode == 2063509483 && customType.equals("TRANSFER")) {
                        return ivfTYNl(lastMessage, zAreEqual);
                    }
                } else if (customType.equals("TRANSFER_FAIL")) {
                    return zDWsfFRp(lastMessage, zAreEqual);
                }
            } else if (customType.equals("dk_txt")) {
                return eLbhX59K(lastMessage, str);
            }
        }
        return dUI84(lastMessage);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final MPCMessagePreview ivfTYNl(LastMessage lastMessage, boolean z10) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Map<String, Object> data = lastMessage.getData();
        String str = null;
        if (data != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(AppUtilKt.sMxPLer().fromJson(AppUtilKt.sMxPLer().toJson(data), new TypeToken<p433o2.MY3jR>() { // from class: com.paytm.android.chat.usecase.channel.MessagePreviewUseCaseImpl$buildTransferPreview$$inlined$toObjectOrDefault$1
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
        p433o2.MY3jR mY3jR = (p433o2.MY3jR) objM429constructorimpl;
        if (mY3jR == null) {
            return osx7Pl0E(lastMessage);
        }
        if (com.paytm.android.chat.utils.W7Cnq5.eszJ2B0a(mY3jR.getHideForArrayList())) {
            return osx7Pl0E(lastMessage);
        }
        String cardVisibleStatus = mY3jR.getCardVisibleStatus();
        String customType = lastMessage.getCustomType();
        String strQ1ORKN = "";
        if (customType == null) {
            customType = "";
        }
        if (!AppUtilKt.aNB31q(z10, cardVisibleStatus, customType) && mY3jR.getStatus() == 2) {
            return dUI84(lastMessage);
        }
        String displayAmount = mY3jR.getDisplayAmount();
        if (displayAmount != null) {
            str = displayAmount;
        } else if (mY3jR.getAmount() != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(AppUtilKt.oZ7qYn(mY3jR.getAmount()));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            str = (String) (Result.m435isFailureimpl(objM429constructorimpl2) ? null : objM429constructorimpl2);
        }
        boolean z11 = str != null;
        TintedDrawable tintedDrawable = new TintedDrawable(Kc.N1vNRFSd.ic_rupee, null, null, 6, null);
        if (mY3jR.getStatus() == 2 && z10) {
            mY3jR.getSender_preview_text();
            lastMessage.getMessageId();
            if (z11) {
                strQ1ORKN = this.aXYSYCVY.getString(com.paytm.android.chat.LksRT6.chat_pendind_preview_text_sender);
            } else {
                String sender_preview_text = mY3jR.getSender_preview_text();
                if (sender_preview_text != null) {
                    strQ1ORKN = sender_preview_text;
                }
            }
            MPCMessagePreview mPCMessagePreviewDUI84 = dUI84(lastMessage);
            mPCMessagePreviewDUI84.setMessagePayStatus(mY3jR.getMps());
            mPCMessagePreviewDUI84.setAmount(str);
            mPCMessagePreviewDUI84.setTxnStatus(mY3jR.getStatus());
            mPCMessagePreviewDUI84.setPreviewDrawable(MPCPreviewDrawable.PENDING);
            mPCMessagePreviewDUI84.setPreviewText(strQ1ORKN);
            mPCMessagePreviewDUI84.setSenderReplyText(strQ1ORKN);
            mPCMessagePreviewDUI84.setReceiverReplyText(mY3jR.getReceiver_preview_text());
            mPCMessagePreviewDUI84.setReplyContent(strQ1ORKN);
            return mPCMessagePreviewDUI84;
        }
        if (mY3jR.getStatus() == 2 && !z10) {
            MPCMessagePreview mPCMessagePreviewDUI85 = dUI84(lastMessage);
            mPCMessagePreviewDUI85.setAmount(str);
            mPCMessagePreviewDUI85.setTxnStatus(mY3jR.getStatus());
            mPCMessagePreviewDUI85.setMessagePayStatus(mY3jR.getMps());
            mPCMessagePreviewDUI85.setPreviewDrawable(MPCPreviewDrawable.PENDING);
            mPCMessagePreviewDUI85.setPreviewText(mY3jR.getReceiver_preview_text());
            mPCMessagePreviewDUI85.setSenderReplyText(mY3jR.getSender_preview_text());
            mPCMessagePreviewDUI85.setReceiverReplyText(mY3jR.getReceiver_preview_text());
            mPCMessagePreviewDUI85.setReplyContent(mY3jR.getReceiver_preview_text());
            return mPCMessagePreviewDUI85;
        }
        if (z10) {
            mY3jR.getSender_preview_text();
            lastMessage.getMessageId();
            if (z11) {
                strQ1ORKN = this.aXYSYCVY.q1ORKN(com.paytm.android.chat.LksRT6.chat_you_paid_x_rupees_v2, str);
            } else {
                String sender_preview_text2 = mY3jR.getSender_preview_text();
                if (sender_preview_text2 != null) {
                    strQ1ORKN = sender_preview_text2;
                }
            }
            MPCMessagePreview mPCMessagePreviewDUI86 = dUI84(lastMessage);
            mPCMessagePreviewDUI86.setMessagePayStatus(mY3jR.getMps());
            mPCMessagePreviewDUI86.setAmount(str);
            mPCMessagePreviewDUI86.setTxnStatus(mY3jR.getStatus());
            mPCMessagePreviewDUI86.setReplyIconResourceId(tintedDrawable);
            mPCMessagePreviewDUI86.setPreviewDrawable(MPCPreviewDrawable.RUPEE);
            mPCMessagePreviewDUI86.setPreviewText(strQ1ORKN);
            mPCMessagePreviewDUI86.setSenderReplyText(strQ1ORKN);
            mPCMessagePreviewDUI86.setReceiverReplyText(mY3jR.getReceiver_preview_text());
            mPCMessagePreviewDUI86.setReplyContent(strQ1ORKN);
            return mPCMessagePreviewDUI86;
        }
        mY3jR.getReceiver_preview_text();
        lastMessage.getMessageId();
        if (z11) {
            strQ1ORKN = this.aXYSYCVY.q1ORKN(com.paytm.android.chat.LksRT6.chat_you_received_x_rupees_v2, str);
        } else {
            String receiver_preview_text = mY3jR.getReceiver_preview_text();
            if (receiver_preview_text != null) {
                strQ1ORKN = receiver_preview_text;
            }
        }
        MPCMessagePreview mPCMessagePreviewDUI87 = dUI84(lastMessage);
        mPCMessagePreviewDUI87.setAmount(str);
        mPCMessagePreviewDUI87.setMessagePayStatus(mY3jR.getMps());
        mPCMessagePreviewDUI87.setTxnStatus(mY3jR.getStatus());
        mPCMessagePreviewDUI87.setReplyIconResourceId(tintedDrawable);
        mPCMessagePreviewDUI87.setPreviewDrawable(MPCPreviewDrawable.RUPEE);
        mPCMessagePreviewDUI87.setPreviewText(strQ1ORKN);
        mPCMessagePreviewDUI87.setSenderReplyText(mY3jR.getSender_preview_text());
        mPCMessagePreviewDUI87.setReceiverReplyText(strQ1ORKN);
        mPCMessagePreviewDUI87.setReplyContent(mY3jR.getReceiver_preview_text());
        return mPCMessagePreviewDUI87;
    }

    public final String oZ7qYn() {
        return (String) this.eLbhX59K.getValue();
    }

    public final MPCMessagePreview osx7Pl0E(LastMessage lastMessage) {
        String messageId = lastMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        String str = messageId;
        String customType = lastMessage.getCustomType();
        if (customType == null) {
            customType = "UNKNOWN";
        }
        String str2 = customType;
        Sender sender = lastMessage.getSender();
        String userId = sender != null ? sender.getUserId() : null;
        ChatMessageState chatMessageState = ChatMessageState.UNKNOWN;
        MPCPreviewDrawable mPCPreviewDrawable = MPCPreviewDrawable.NONE;
        Long createdAt = lastMessage.getCreatedAt();
        long jLongValue = createdAt != null ? createdAt.longValue() : -1L;
        Long updatedAt = lastMessage.getUpdatedAt();
        MPCMessagePreview mPCMessagePreview = new MPCMessagePreview(0L, str, str2, userId, chatMessageState, "", mPCPreviewDrawable, jLongValue, Long.valueOf(updatedAt != null ? updatedAt.longValue() : -1L), null, Boolean.TRUE, 1, null);
        mPCMessagePreview.setReplyIconResourceId(null);
        mPCMessagePreview.setSenderReplyText("");
        mPCMessagePreview.setReceiverReplyText("");
        mPCMessagePreview.setReplyContent("");
        return mPCMessagePreview;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final MPCMessagePreview zDWsfFRp(LastMessage lastMessage, boolean z10) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Map<String, Object> data = lastMessage.getData();
        String str = null;
        if (data != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(AppUtilKt.sMxPLer().fromJson(AppUtilKt.sMxPLer().toJson(data), new TypeToken<p433o2.MY3jR>() { // from class: com.paytm.android.chat.usecase.channel.MessagePreviewUseCaseImpl$buildTransferFailPreview$$inlined$toObjectOrDefault$1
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
        p433o2.MY3jR mY3jR = (p433o2.MY3jR) objM429constructorimpl;
        if (mY3jR == null) {
            return osx7Pl0E(lastMessage);
        }
        if (com.paytm.android.chat.utils.W7Cnq5.eszJ2B0a(mY3jR.getHideForArrayList())) {
            return osx7Pl0E(lastMessage);
        }
        String cardVisibleStatus = mY3jR.getCardVisibleStatus();
        String customType = lastMessage.getCustomType();
        String strQ1ORKN = "";
        if (customType == null) {
            customType = "";
        }
        if (!AppUtilKt.aNB31q(z10, cardVisibleStatus, customType)) {
            return dUI84(lastMessage);
        }
        String displayAmount = mY3jR.getDisplayAmount();
        if (displayAmount != null) {
            str = displayAmount;
        } else if (mY3jR.getAmount() != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(AppUtilKt.oZ7qYn(mY3jR.getAmount()));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            str = (String) (Result.m435isFailureimpl(objM429constructorimpl2) ? null : objM429constructorimpl2);
        }
        boolean z11 = str != null;
        TintedDrawable tintedDrawable = new TintedDrawable(Kc.N1vNRFSd.failed_themed_v3, null, null, 6, null);
        if (!z10) {
            mY3jR.getReceiver_preview_text();
            lastMessage.getMessageId();
            if (z11) {
                strQ1ORKN = this.aXYSYCVY.q1ORKN(com.paytm.android.chat.LksRT6.chat_sender_preview_text_failed_txn, str);
            } else {
                String receiver_preview_text = mY3jR.getReceiver_preview_text();
                if (receiver_preview_text != null) {
                    strQ1ORKN = receiver_preview_text;
                }
            }
            MPCMessagePreview mPCMessagePreviewDUI84 = dUI84(lastMessage);
            mPCMessagePreviewDUI84.setMessagePayStatus(mY3jR.getMps());
            mPCMessagePreviewDUI84.setAmount(str);
            mPCMessagePreviewDUI84.setTxnStatus(mY3jR.getStatus());
            mPCMessagePreviewDUI84.setPreviewDrawable(MPCPreviewDrawable.FAIL);
            mPCMessagePreviewDUI84.setPreviewText(strQ1ORKN);
            mPCMessagePreviewDUI84.setReplyContent(mY3jR.getReceiver_preview_text());
            mPCMessagePreviewDUI84.setSenderReplyText(mY3jR.getSender_preview_text());
            mPCMessagePreviewDUI84.setReceiverReplyText(strQ1ORKN);
            return mPCMessagePreviewDUI84;
        }
        mY3jR.getSender_preview_text();
        lastMessage.getMessageId();
        if (z11) {
            strQ1ORKN = this.aXYSYCVY.q1ORKN(com.paytm.android.chat.LksRT6.chat_sender_preview_text_failed_txn, str);
        } else {
            String sender_preview_text = mY3jR.getSender_preview_text();
            if (sender_preview_text != null) {
                strQ1ORKN = sender_preview_text;
            }
        }
        MPCMessagePreview mPCMessagePreviewDUI85 = dUI84(lastMessage);
        mPCMessagePreviewDUI85.setMessagePayStatus(mY3jR.getMps());
        mPCMessagePreviewDUI85.setAmount(str);
        mPCMessagePreviewDUI85.setTxnStatus(mY3jR.getStatus());
        mPCMessagePreviewDUI85.setReplyIconResourceId(tintedDrawable);
        mPCMessagePreviewDUI85.setPreviewDrawable(MPCPreviewDrawable.FAIL);
        mPCMessagePreviewDUI85.setPreviewText(strQ1ORKN);
        mPCMessagePreviewDUI85.setReplyContent(mY3jR.getSender_preview_text());
        mPCMessagePreviewDUI85.setSenderReplyText(strQ1ORKN);
        mPCMessagePreviewDUI85.setReceiverReplyText(mY3jR.getReceiver_preview_text());
        return mPCMessagePreviewDUI85;
    }
}
