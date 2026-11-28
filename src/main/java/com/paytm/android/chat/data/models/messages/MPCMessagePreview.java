package com.paytm.android.chat.data.models.messages;

import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010V\u001a\u00020\tHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010-J\u0088\u0001\u0010]\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010^J\u0013\u0010_\u001a\u00020\u00112\b\u0010`\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010a\u001a\u00020MHÖ\u0001J\t\u0010b\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010'R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010 R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b\u0010\u0010-\"\u0004\b.\u0010/R\u001e\u00101\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010 R \u00104\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0019\"\u0004\b6\u0010 R \u00107\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u0010 R \u0010:\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R \u0010@\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0019\"\u0004\bB\u0010 R \u0010C\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0019\"\u0004\bE\u0010 R\u001c\u0010F\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0019\"\u0004\bH\u0010 R\u001c\u0010I\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0019\"\u0004\bK\u0010 R\u001a\u0010L\u001a\u00020MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006c"}, d2 = {"Lcom/paytm/android/chat/data/models/messages/MPCMessagePreview;", "", "msgId", "", "msgIdStr", "", "customType", "senderId", "status", "Lcom/paytm/android/chat/utils/ChatMessageState;", "previewText", "previewDrawable", "Lcom/paytm/android/chat/data/models/messages/MPCPreviewDrawable;", "msgPreviewTimeStamp", "updatedAt", "messagePayStatus", "isMessageHidden", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/android/chat/utils/ChatMessageState;Ljava/lang/String;Lcom/paytm/android/chat/data/models/messages/MPCPreviewDrawable;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)V", "getMsgId$annotations", "()V", "getMsgId", "()J", "getMsgIdStr", "()Ljava/lang/String;", "getCustomType", "getSenderId", "getStatus", "()Lcom/paytm/android/chat/utils/ChatMessageState;", "getPreviewText", "setPreviewText", "(Ljava/lang/String;)V", "getPreviewDrawable", "()Lcom/paytm/android/chat/data/models/messages/MPCPreviewDrawable;", "setPreviewDrawable", "(Lcom/paytm/android/chat/data/models/messages/MPCPreviewDrawable;)V", "getMsgPreviewTimeStamp", "setMsgPreviewTimeStamp", "(J)V", "getUpdatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMessagePayStatus", "setMessagePayStatus", "()Ljava/lang/Boolean;", "setMessageHidden", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "senderName", "getSenderName", "setSenderName", "replyContent", "getReplyContent", "setReplyContent", "localReplyContent", "getLocalReplyContent", "setLocalReplyContent", "replyIconResourceId", "Lnet/one97/paytm/common/entity/chat/moneytransfer/TintedDrawable;", "getReplyIconResourceId", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/TintedDrawable;", "setReplyIconResourceId", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/TintedDrawable;)V", "senderReplyText", "getSenderReplyText", "setSenderReplyText", "receiverReplyText", "getReceiverReplyText", "setReceiverReplyText", "upiMsgStatus", "getUpiMsgStatus", "setUpiMsgStatus", "amount", "getAmount", "setAmount", "txnStatus", "", "getTxnStatus", "()I", "setTxnStatus", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/android/chat/utils/ChatMessageState;Ljava/lang/String;Lcom/paytm/android/chat/data/models/messages/MPCPreviewDrawable;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/paytm/android/chat/data/models/messages/MPCMessagePreview;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MPCMessagePreview {
    public static final int $stable = 8;
    private String amount;
    private final String customType;
    private Boolean isMessageHidden;
    private String localReplyContent;
    private String messagePayStatus;
    private final long msgId;
    private final String msgIdStr;
    private long msgPreviewTimeStamp;
    private MPCPreviewDrawable previewDrawable;
    private String previewText;
    private String receiverReplyText;
    private String replyContent;
    private TintedDrawable replyIconResourceId;
    private final String senderId;
    private String senderName;
    private String senderReplyText;
    private final ChatMessageState status;
    private int txnStatus;
    private final Long updatedAt;
    private String upiMsgStatus;

    public MPCMessagePreview(long j10, String msgIdStr, String customType, String str, ChatMessageState status, String str2, MPCPreviewDrawable mPCPreviewDrawable, long j11, Long l10, String str3, Boolean bool) {
        Intrinsics.checkNotNullParameter(msgIdStr, "msgIdStr");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(status, "status");
        this.msgId = j10;
        this.msgIdStr = msgIdStr;
        this.customType = customType;
        this.senderId = str;
        this.status = status;
        this.previewText = str2;
        this.previewDrawable = mPCPreviewDrawable;
        this.msgPreviewTimeStamp = j11;
        this.updatedAt = l10;
        this.messagePayStatus = str3;
        this.isMessageHidden = bool;
        this.senderName = "";
        this.txnStatus = -1;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getMsgId() {
        return this.msgId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMessagePayStatus() {
        return this.messagePayStatus;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsMessageHidden() {
        return this.isMessageHidden;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsgIdStr() {
        return this.msgIdStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCustomType() {
        return this.customType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSenderId() {
        return this.senderId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ChatMessageState getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPreviewText() {
        return this.previewText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MPCPreviewDrawable getPreviewDrawable() {
        return this.previewDrawable;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getMsgPreviewTimeStamp() {
        return this.msgPreviewTimeStamp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public final MPCMessagePreview copy(long msgId, String msgIdStr, String customType, String senderId, ChatMessageState status, String previewText, MPCPreviewDrawable previewDrawable, long msgPreviewTimeStamp, Long updatedAt, String messagePayStatus, Boolean isMessageHidden) {
        Intrinsics.checkNotNullParameter(msgIdStr, "msgIdStr");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(status, "status");
        return new MPCMessagePreview(msgId, msgIdStr, customType, senderId, status, previewText, previewDrawable, msgPreviewTimeStamp, updatedAt, messagePayStatus, isMessageHidden);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MPCMessagePreview)) {
            return false;
        }
        MPCMessagePreview mPCMessagePreview = (MPCMessagePreview) other;
        return this.msgId == mPCMessagePreview.msgId && Intrinsics.areEqual(this.msgIdStr, mPCMessagePreview.msgIdStr) && Intrinsics.areEqual(this.customType, mPCMessagePreview.customType) && Intrinsics.areEqual(this.senderId, mPCMessagePreview.senderId) && this.status == mPCMessagePreview.status && Intrinsics.areEqual(this.previewText, mPCMessagePreview.previewText) && this.previewDrawable == mPCMessagePreview.previewDrawable && this.msgPreviewTimeStamp == mPCMessagePreview.msgPreviewTimeStamp && Intrinsics.areEqual(this.updatedAt, mPCMessagePreview.updatedAt) && Intrinsics.areEqual(this.messagePayStatus, mPCMessagePreview.messagePayStatus) && Intrinsics.areEqual(this.isMessageHidden, mPCMessagePreview.isMessageHidden);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getCustomType() {
        return this.customType;
    }

    public final String getLocalReplyContent() {
        return this.localReplyContent;
    }

    public final String getMessagePayStatus() {
        return this.messagePayStatus;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final String getMsgIdStr() {
        return this.msgIdStr;
    }

    public final long getMsgPreviewTimeStamp() {
        return this.msgPreviewTimeStamp;
    }

    public final MPCPreviewDrawable getPreviewDrawable() {
        return this.previewDrawable;
    }

    public final String getPreviewText() {
        return this.previewText;
    }

    public final String getReceiverReplyText() {
        return this.receiverReplyText;
    }

    public final String getReplyContent() {
        return this.replyContent;
    }

    public final TintedDrawable getReplyIconResourceId() {
        return this.replyIconResourceId;
    }

    public final String getSenderId() {
        return this.senderId;
    }

    public final String getSenderName() {
        return this.senderName;
    }

    public final String getSenderReplyText() {
        return this.senderReplyText;
    }

    public final ChatMessageState getStatus() {
        return this.status;
    }

    public final int getTxnStatus() {
        return this.txnStatus;
    }

    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getUpiMsgStatus() {
        return this.upiMsgStatus;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.msgId) * 31) + this.msgIdStr.hashCode()) * 31) + this.customType.hashCode()) * 31;
        String str = this.senderId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.status.hashCode()) * 31;
        String str2 = this.previewText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MPCPreviewDrawable mPCPreviewDrawable = this.previewDrawable;
        int iHashCode4 = (((iHashCode3 + (mPCPreviewDrawable == null ? 0 : mPCPreviewDrawable.hashCode())) * 31) + Long.hashCode(this.msgPreviewTimeStamp)) * 31;
        Long l10 = this.updatedAt;
        int iHashCode5 = (iHashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.messagePayStatus;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isMessageHidden;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isMessageHidden() {
        return this.isMessageHidden;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setLocalReplyContent(String str) {
        this.localReplyContent = str;
    }

    public final void setMessageHidden(Boolean bool) {
        this.isMessageHidden = bool;
    }

    public final void setMessagePayStatus(String str) {
        this.messagePayStatus = str;
    }

    public final void setMsgPreviewTimeStamp(long j10) {
        this.msgPreviewTimeStamp = j10;
    }

    public final void setPreviewDrawable(MPCPreviewDrawable mPCPreviewDrawable) {
        this.previewDrawable = mPCPreviewDrawable;
    }

    public final void setPreviewText(String str) {
        this.previewText = str;
    }

    public final void setReceiverReplyText(String str) {
        this.receiverReplyText = str;
    }

    public final void setReplyContent(String str) {
        this.replyContent = str;
    }

    public final void setReplyIconResourceId(TintedDrawable tintedDrawable) {
        this.replyIconResourceId = tintedDrawable;
    }

    public final void setSenderName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.senderName = str;
    }

    public final void setSenderReplyText(String str) {
        this.senderReplyText = str;
    }

    public final void setTxnStatus(int i10) {
        this.txnStatus = i10;
    }

    public final void setUpiMsgStatus(String str) {
        this.upiMsgStatus = str;
    }

    public String toString() {
        return "MPCMessagePreview(msgId=" + this.msgId + ", msgIdStr=" + this.msgIdStr + ", customType=" + this.customType + ", senderId=" + this.senderId + ", status=" + this.status + ", previewText=" + this.previewText + ", previewDrawable=" + this.previewDrawable + ", msgPreviewTimeStamp=" + this.msgPreviewTimeStamp + ", updatedAt=" + this.updatedAt + ", messagePayStatus=" + this.messagePayStatus + ", isMessageHidden=" + this.isMessageHidden + ")";
    }

    public /* synthetic */ MPCMessagePreview(long j10, String str, String str2, String str3, ChatMessageState chatMessageState, String str4, MPCPreviewDrawable mPCPreviewDrawable, long j11, Long l10, String str5, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, str, str2, str3, chatMessageState, str4, mPCPreviewDrawable, j11, l10, str5, bool);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Kept to satisfy Room Database, it will be set to 0 going forward", replaceWith = @ReplaceWith(expression = "msgIdStr", imports = {}))
    public static /* synthetic */ void getMsgId$annotations() {
    }
}
