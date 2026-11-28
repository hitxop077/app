package net.one97.paytm.common.entity.cst.cstWidget;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTSendFeedBackModel implements IJRDataModel {

    @SerializedName("client")
    private String client;

    @SerializedName("comment")
    private String comment;

    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String custId;

    @SerializedName(SFMiYa.INTENT_EXTRA_CST_ISSUEID)
    private String issueId;

    @SerializedName("itemId")
    private String itemId;

    @SerializedName("l1IssueId")
    private String l1IssueId;

    @SerializedName("l2IssueId")
    private String l2IssueId;

    @SerializedName("likeFlag")
    private Boolean likeFlag;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName(SFMiYa.CST_PARENT_ISSUE_ID)
    private String parentIssueId;

    @SerializedName("source")
    private String source;

    public String getClient() {
        return this.client;
    }

    public String getComment() {
        return this.comment;
    }

    public String getCustId() {
        return this.custId;
    }

    public String getIssueId() {
        return this.issueId;
    }

    public String getItemId() {
        return this.itemId;
    }

    public String getL1IssueId() {
        return this.l1IssueId;
    }

    public String getL2IssueId() {
        return this.l2IssueId;
    }

    public Boolean getLikeFlag() {
        return this.likeFlag;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getParentIssueId() {
        return this.parentIssueId;
    }

    public String getSource() {
        return this.source;
    }

    public void setClient(String str) {
        this.client = str;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setCustId(String str) {
        this.custId = str;
    }

    public void setIssueId(String str) {
        this.issueId = str;
    }

    public void setItemId(String str) {
        this.itemId = str;
    }

    public void setL1IssueId(String str) {
        this.l1IssueId = str;
    }

    public void setL2IssueId(String str) {
        this.l2IssueId = str;
    }

    public void setLikeFlag(Boolean bool) {
        this.likeFlag = bool;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setParentIssueId(String str) {
        this.parentIssueId = str;
    }

    public void setSource(String str) {
        this.source = str;
    }
}
