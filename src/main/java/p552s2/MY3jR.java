package p552s2;

import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 8;
    private String channelType;
    private Long createdAt;
    private String customType;
    private String dHash;
    private String data;
    private Integer downloadProgress;
    private int errorCode;
    private Long fileDownloadManagerId;
    private String fileName;
    private Integer fileSize;
    private String fileType;
    private String fileUriString;
    private String fileUrl;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private long f4164id;
    private boolean isAdmin;
    private Boolean isFromNotificationReply;
    private Boolean isHidden;
    private boolean isOperatorMessage;
    private boolean isSilent;
    private boolean localPayStatus;
    private String localUUID;
    private String mentionMessageTemplateText;
    private String mentionType;
    private String messageContent;
    private String messageCustomType;
    private long messageId;
    private String messageType;
    private String parentMessageText;
    private Integer paymentStatus;
    private byte[] rawMessage;
    private boolean readEngageEventSent;
    private byte[] sender;
    private String senderId;
    private String senderName;
    private Boolean showAnim;
    private String thumbnail;
    private String type;
    private String uniqueIdentifier;
    private String uniqueKey;
    private Long updatedAt;
    private CPCSyncState syncState = CPCSyncState.UNSYNCED;
    private String requestId = "";
    private String channelUrl = "";
    private int messageState = -1;
    private Long parentMessageId = 0L;

    public MY3jR() {
        Boolean bool = Boolean.FALSE;
        this.isFromNotificationReply = bool;
        this.isHidden = bool;
    }

    public final String getChannelType() {
        return this.channelType;
    }

    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final String getCustomType() {
        return this.customType;
    }

    public final String getDHash() {
        return this.dHash;
    }

    public final String getData() {
        return this.data;
    }

    public final Integer getDownloadProgress() {
        return this.downloadProgress;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final Long getFileDownloadManagerId() {
        return this.fileDownloadManagerId;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final Integer getFileSize() {
        return this.fileSize;
    }

    public final String getFileType() {
        return this.fileType;
    }

    public final String getFileUriString() {
        return this.fileUriString;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final long getId() {
        return this.f4164id;
    }

    public final boolean getLocalPayStatus() {
        return this.localPayStatus;
    }

    public final String getLocalUUID() {
        return this.localUUID;
    }

    public final String getMentionMessageTemplateText() {
        return this.mentionMessageTemplateText;
    }

    public final String getMentionType() {
        return this.mentionType;
    }

    public final String getMessageContent() {
        return this.messageContent;
    }

    public final String getMessageCustomType() {
        return this.messageCustomType;
    }

    public final long getMessageId() {
        return this.messageId;
    }

    public final int getMessageState() {
        return this.messageState;
    }

    public final String getMessageType() {
        return this.messageType;
    }

    public final Long getParentMessageId() {
        return this.parentMessageId;
    }

    public final String getParentMessageText() {
        return this.parentMessageText;
    }

    public final Integer getPaymentStatus() {
        return this.paymentStatus;
    }

    public final byte[] getRawMessage() {
        return this.rawMessage;
    }

    public final boolean getReadEngageEventSent() {
        return this.readEngageEventSent;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final byte[] getSender() {
        return this.sender;
    }

    public final String getSenderId() {
        return this.senderId;
    }

    public final String getSenderName() {
        return this.senderName;
    }

    public final Boolean getShowAnim() {
        return this.showAnim;
    }

    public final CPCSyncState getSyncState() {
        return this.syncState;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public final boolean isAdmin() {
        return this.isAdmin;
    }

    public final Boolean isFromNotificationReply() {
        return this.isFromNotificationReply;
    }

    public final Boolean isHidden() {
        return this.isHidden;
    }

    public final boolean isOperatorMessage() {
        return this.isOperatorMessage;
    }

    public final boolean isSilent() {
        return this.isSilent;
    }

    public final void setAdmin(boolean z10) {
        this.isAdmin = z10;
    }

    public final void setChannelType(String str) {
        this.channelType = str;
    }

    public final void setChannelUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelUrl = str;
    }

    public final void setCreatedAt(Long l10) {
        this.createdAt = l10;
    }

    public final void setCustomType(String str) {
        this.customType = str;
    }

    public final void setDHash(String str) {
        this.dHash = str;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setDownloadProgress(Integer num) {
        this.downloadProgress = num;
    }

    public final void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public final void setFileDownloadManagerId(Long l10) {
        this.fileDownloadManagerId = l10;
    }

    public final void setFileName(String str) {
        this.fileName = str;
    }

    public final void setFileSize(Integer num) {
        this.fileSize = num;
    }

    public final void setFileType(String str) {
        this.fileType = str;
    }

    public final void setFileUriString(String str) {
        this.fileUriString = str;
    }

    public final void setFileUrl(String str) {
        this.fileUrl = str;
    }

    public final void setFromNotificationReply(Boolean bool) {
        this.isFromNotificationReply = bool;
    }

    public final void setHidden(Boolean bool) {
        this.isHidden = bool;
    }

    public final void setId(long j10) {
        this.f4164id = j10;
    }

    public final void setLocalPayStatus(boolean z10) {
        this.localPayStatus = z10;
    }

    public final void setLocalUUID(String str) {
        this.localUUID = str;
    }

    public final void setMentionMessageTemplateText(String str) {
        this.mentionMessageTemplateText = str;
    }

    public final void setMentionType(String str) {
        this.mentionType = str;
    }

    public final void setMessageContent(String str) {
        this.messageContent = str;
    }

    public final void setMessageCustomType(String str) {
        this.messageCustomType = str;
    }

    public final void setMessageId(long j10) {
        this.messageId = j10;
    }

    public final void setMessageState(int i10) {
        this.messageState = i10;
    }

    public final void setMessageType(String str) {
        this.messageType = str;
    }

    public final void setOperatorMessage(boolean z10) {
        this.isOperatorMessage = z10;
    }

    public final void setParentMessageId(Long l10) {
        this.parentMessageId = l10;
    }

    public final void setParentMessageText(String str) {
        this.parentMessageText = str;
    }

    public final void setPaymentStatus(Integer num) {
        this.paymentStatus = num;
    }

    public final void setRawMessage(byte[] bArr) {
        this.rawMessage = bArr;
    }

    public final void setReadEngageEventSent(boolean z10) {
        this.readEngageEventSent = z10;
    }

    public final void setRequestId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestId = str;
    }

    public final void setSender(byte[] bArr) {
        this.sender = bArr;
    }

    public final void setSenderId(String str) {
        this.senderId = str;
    }

    public final void setSenderName(String str) {
        this.senderName = str;
    }

    public final void setShowAnim(Boolean bool) {
        this.showAnim = bool;
    }

    public final void setSilent(boolean z10) {
        this.isSilent = z10;
    }

    public final void setSyncState(CPCSyncState cPCSyncState) {
        Intrinsics.checkNotNullParameter(cPCSyncState, "<set-?>");
        this.syncState = cPCSyncState;
    }

    public final void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUniqueIdentifier(String str) {
        this.uniqueIdentifier = str;
    }

    public final void setUniqueKey(String str) {
        this.uniqueKey = str;
    }

    public final void setUpdatedAt(Long l10) {
        this.updatedAt = l10;
    }
}
