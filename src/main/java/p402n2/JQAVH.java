package p402n2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\r\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b#\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b$\u0010\u0017¨\u0006%"}, d2 = {"Ln2/JQAVH;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "messageId", "", "title", "content", "localContent", "url", "userId", "", "type", "", "isForward", "senderReplyText", "receiverReplyText", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Long;", "getMessageId", "()Ljava/lang/Long;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getContent", "getLocalContent", "setLocalContent", "(Ljava/lang/String;)V", "getUrl", "getUserId", "Ljava/lang/Integer;", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getSenderReplyText", "getReceiverReplyText", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JQAVH implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("content")
    private final String content;

    @SerializedName("isForward")
    private final Boolean isForward;

    @SerializedName("content_templatized")
    private String localContent;

    @SerializedName("messageId")
    private final Long messageId;

    @SerializedName("receiver_reply_text")
    private final String receiverReplyText;

    @SerializedName("sender_reply_text")
    private final String senderReplyText;

    @SerializedName("title")
    private final String title;

    @SerializedName("type")
    private final Integer type;

    @SerializedName("url")
    private final String url;

    @SerializedName("userId")
    private final String userId;

    public JQAVH() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getLocalContent() {
        return this.localContent;
    }

    public final Long getMessageId() {
        return this.messageId;
    }

    public final String getReceiverReplyText() {
        return this.receiverReplyText;
    }

    public final String getSenderReplyText() {
        return this.senderReplyText;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: isForward, reason: from getter */
    public final Boolean getIsForward() {
        return this.isForward;
    }

    public final void setLocalContent(String str) {
        this.localContent = str;
    }

    public JQAVH(Long l10, String str, String str2, String str3, String str4, String str5, Integer num, Boolean bool, String str6, String str7) {
        this.messageId = l10;
        this.title = str;
        this.content = str2;
        this.localContent = str3;
        this.url = str4;
        this.userId = str5;
        this.type = num;
        this.isForward = bool;
        this.senderReplyText = str6;
        this.receiverReplyText = str7;
    }

    public /* synthetic */ JQAVH(Long l10, String str, String str2, String str3, String str4, String str5, Integer num, Boolean bool, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : l10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? 0 : num, (i10 & 128) != 0 ? Boolean.FALSE : bool, (i10 & 256) != 0 ? null : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7);
    }
}
