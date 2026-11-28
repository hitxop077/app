package X2;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RFQ3AA8 implements IJRDataModel {

    @SerializedName("channel_type")
    @Expose
    private String channelType;

    @SerializedName("channel_url")
    @Expose
    private String channelUrl;

    @SerializedName("created_at")
    @Expose
    private Long createdAt;

    @SerializedName("custom_type")
    @Expose
    private String customType;

    @SerializedName("data")
    @Expose
    private String data;

    @SerializedName("is_removed")
    @Expose
    private Boolean isRemoved;

    @SerializedName("mention_type")
    @Expose
    private String mentionType;

    @SerializedName("mentioned_users")
    @Expose
    private List<Object> mentionedUsers = null;

    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("message_id")
    @Expose
    private Long messageId;

    @SerializedName(Ac.RFQ3AA8.GTM_KEY_PDP_OFFER_REMOVED)
    @Expose
    private Boolean removed;

    @SerializedName("silent")
    @Expose
    private Boolean silent;

    @SerializedName("type")
    @Expose
    private String type;

    @SerializedName("updated_at")
    @Expose
    private Long updatedAt;

    @SerializedName(PaytmDbTables$ContactLogColumns.USER)
    @Expose
    private N1vNRFSd user;

    public String getChannelType() {
        return this.channelType;
    }

    public String getChannelUrl() {
        return this.channelUrl;
    }

    public Long getCreatedAt() {
        return this.createdAt;
    }

    public String getCustomType() {
        return this.customType;
    }

    public String getData() {
        return this.data;
    }

    public Boolean getIsRemoved() {
        return this.isRemoved;
    }

    public String getMentionType() {
        return this.mentionType;
    }

    public List<Object> getMentionedUsers() {
        return this.mentionedUsers;
    }

    public String getMessage() {
        return this.message;
    }

    public Long getMessageId() {
        return this.messageId;
    }

    public Boolean getRemoved() {
        return this.removed;
    }

    public Boolean getSilent() {
        return this.silent;
    }

    public String getType() {
        return this.type;
    }

    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public N1vNRFSd getUser() {
        return this.user;
    }

    public void setChannelType(String str) {
        this.channelType = str;
    }

    public void setChannelUrl(String str) {
        this.channelUrl = str;
    }

    public void setCreatedAt(Long l10) {
        this.createdAt = l10;
    }

    public void setCustomType(String str) {
        this.customType = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setIsRemoved(Boolean bool) {
        this.isRemoved = bool;
    }

    public void setMentionType(String str) {
        this.mentionType = str;
    }

    public void setMentionedUsers(List<Object> list) {
        this.mentionedUsers = list;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMessageId(Long l10) {
        this.messageId = l10;
    }

    public void setRemoved(Boolean bool) {
        this.removed = bool;
    }

    public void setSilent(Boolean bool) {
        this.silent = bool;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUpdatedAt(Long l10) {
        this.updatedAt = l10;
    }

    public void setUser(N1vNRFSd n1vNRFSd) {
        this.user = n1vNRFSd;
    }
}
