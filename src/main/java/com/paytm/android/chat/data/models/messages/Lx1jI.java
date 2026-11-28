package com.paytm.android.chat.data.models.messages;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b%\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR*\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R$\u0010+\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\b\"\u0004\b-\u0010\nR$\u0010.\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0006\u001a\u0004\b/\u0010\b\"\u0004\b0\u0010\nR$\u00101\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\b\"\u0004\b3\u0010\nR$\u00104\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\b\"\u0004\b6\u0010\nR$\u00107\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\b\"\u0004\b9\u0010\nR$\u0010:\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\b\"\u0004\b<\u0010\nR$\u0010=\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\b\"\u0004\b?\u0010\nR$\u0010@\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\b\"\u0004\bB\u0010\nR$\u0010C\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\b\"\u0004\bE\u0010\nR$\u0010F\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0006\u001a\u0004\bG\u0010\b\"\u0004\bH\u0010\nR$\u0010I\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0006\u001a\u0004\bJ\u0010\b\"\u0004\bK\u0010\nR$\u0010M\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010S\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010\u0006\u001a\u0004\bT\u0010\b\"\u0004\bU\u0010\nR$\u0010V\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010\u0006\u001a\u0004\bW\u0010\b\"\u0004\bX\u0010\nR$\u0010Y\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010\u0006\u001a\u0004\bZ\u0010\b\"\u0004\b[\u0010\nR$\u0010\\\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010\u0006\u001a\u0004\b]\u0010\b\"\u0004\b^\u0010\nR*\u0010_\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010#\u001a\u0004\b`\u0010%\"\u0004\ba\u0010'R*\u0010b\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010#\u001a\u0004\bc\u0010%\"\u0004\bd\u0010'R$\u0010e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010\u0006\u001a\u0004\bf\u0010\b\"\u0004\bg\u0010\nR$\u0010h\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bh\u0010\u0006\u001a\u0004\bi\u0010\b\"\u0004\bj\u0010\nR$\u0010k\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010\u0006\u001a\u0004\bl\u0010\b\"\u0004\bm\u0010\nR*\u0010n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010#\u001a\u0004\bo\u0010%\"\u0004\bp\u0010'¨\u0006q"}, d2 = {"Lcom/paytm/android/chat/data/models/messages/Lx1jI;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "receiverState", "Ljava/lang/String;", "getReceiverState", "()Ljava/lang/String;", "setReceiverState", "(Ljava/lang/String;)V", "senderState", "getSenderState", "setSenderState", "amount", "getAmount", "setAmount", "displayAmount", "getDisplayAmount", "setDisplayAmount", "txnId", "getTxnId", "setTxnId", "receiverVpa", "getReceiverVpa", "setReceiverVpa", "senderVpa", "getSenderVpa", "setSenderVpa", "receiver", "getReceiver", "setReceiver", "", "Lcom/paytm/android/chat/bean/MY3jR;", "senderCtas", "Ljava/util/List;", "getSenderCtas", "()Ljava/util/List;", "setSenderCtas", "(Ljava/util/List;)V", "receiverCtas", "getReceiverCtas", "setReceiverCtas", "expireOn", "getExpireOn", "setExpireOn", "senderDesc", "getSenderDesc", "setSenderDesc", "receiverDesc", "getReceiverDesc", "setReceiverDesc", "note", "getNote", "setNote", "msgStatus", "getMsgStatus", "setMsgStatus", "payerName", "getPayerName", "setPayerName", SDKConstants.PAYER_VPA, "getPayerVpa", "setPayerVpa", "payeeName", "getPayeeName", "setPayeeName", SDKConstants.PAYEE_VPA, "getPayeeVpa", "setPayeeVpa", "deeplinkUrl", "getDeeplinkUrl", "setDeeplinkUrl", "paymentMode", "getPaymentMode", "setPaymentMode", "Lcom/paytm/android/chat/bean/jsonbean/SFMiYa;", "reply", "Lcom/paytm/android/chat/bean/jsonbean/SFMiYa;", "getReply", "()Lcom/paytm/android/chat/bean/jsonbean/SFMiYa;", "setReply", "(Lcom/paytm/android/chat/bean/jsonbean/SFMiYa;)V", "senderPreviewText", "getSenderPreviewText", "setSenderPreviewText", "receiverPreviewText", "getReceiverPreviewText", "setReceiverPreviewText", "cardTappableStatus", "getCardTappableStatus", "setCardTappableStatus", "cardVisibleStatus", "getCardVisibleStatus", "setCardVisibleStatus", "senderCTAArray", "getSenderCTAArray", "setSenderCTAArray", "receiverCTAArray", "getReceiverCTAArray", "setReceiverCTAArray", "senderNote", "getSenderNote", "setSenderNote", "receiverNote", "getReceiverNote", "setReceiverNote", "rrn", "getRrn", "setRrn", "hideForArrayList", "getHideForArrayList", "setHideForArrayList", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Lx1jI implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("amount")
    private String amount;

    @SerializedName("ict")
    private String cardTappableStatus;

    @SerializedName("icv")
    private String cardVisibleStatus;

    @SerializedName("deeplinkUrl")
    private String deeplinkUrl;

    @SerializedName("displayAmount")
    private String displayAmount;

    @SerializedName("expireOn")
    private String expireOn;

    @SerializedName("hf")
    private List<String> hideForArrayList;

    @SerializedName("msgStatus")
    private String msgStatus;

    @SerializedName("note")
    private String note;

    @SerializedName("payeeName")
    private String payeeName;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private String payeeVpa;

    @SerializedName("payerName")
    private String payerName;

    @SerializedName(SDKConstants.PAYER_VPA)
    private String payerVpa;

    @SerializedName("paymentMode")
    private String paymentMode;

    @SerializedName("receiver")
    private String receiver;

    @SerializedName("rc")
    private List<com.paytm.android.chat.bean.MY3jR> receiverCTAArray;

    @SerializedName("receiver_ctas")
    private List<com.paytm.android.chat.bean.MY3jR> receiverCtas;

    @SerializedName("receiver_desc")
    private String receiverDesc;

    @SerializedName("rtsn")
    private String receiverNote;

    @SerializedName("receiver_preview_text")
    private String receiverPreviewText;

    @SerializedName("receiver_state")
    private String receiverState;

    @SerializedName("receiver_vpa")
    private String receiverVpa;

    @SerializedName("reply")
    private com.paytm.android.chat.bean.jsonbean.SFMiYa reply;

    @SerializedName("rrn")
    private String rrn;

    @SerializedName("sc")
    private List<com.paytm.android.chat.bean.MY3jR> senderCTAArray;

    @SerializedName("sender_ctas")
    private List<com.paytm.android.chat.bean.MY3jR> senderCtas;

    @SerializedName("sender_desc")
    private String senderDesc;

    @SerializedName("stsn")
    private String senderNote;

    @SerializedName("sender_preview_text")
    private String senderPreviewText;

    @SerializedName("sender_state")
    private String senderState;

    @SerializedName("sender_vpa")
    private String senderVpa;

    @SerializedName("txnId")
    private String txnId;

    public final String getAmount() {
        return this.amount;
    }

    public final String getCardTappableStatus() {
        return this.cardTappableStatus;
    }

    public final String getCardVisibleStatus() {
        return this.cardVisibleStatus;
    }

    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public final String getDisplayAmount() {
        return this.displayAmount;
    }

    public final String getExpireOn() {
        return this.expireOn;
    }

    public final List<String> getHideForArrayList() {
        return this.hideForArrayList;
    }

    public final String getMsgStatus() {
        return this.msgStatus;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final String getPayerName() {
        return this.payerName;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getReceiver() {
        return this.receiver;
    }

    public final List<com.paytm.android.chat.bean.MY3jR> getReceiverCTAArray() {
        return this.receiverCTAArray;
    }

    public final List<com.paytm.android.chat.bean.MY3jR> getReceiverCtas() {
        return this.receiverCtas;
    }

    public final String getReceiverDesc() {
        return this.receiverDesc;
    }

    public final String getReceiverNote() {
        return this.receiverNote;
    }

    public final String getReceiverPreviewText() {
        return this.receiverPreviewText;
    }

    public final String getReceiverState() {
        return this.receiverState;
    }

    public final String getReceiverVpa() {
        return this.receiverVpa;
    }

    public final com.paytm.android.chat.bean.jsonbean.SFMiYa getReply() {
        return this.reply;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final List<com.paytm.android.chat.bean.MY3jR> getSenderCTAArray() {
        return this.senderCTAArray;
    }

    public final List<com.paytm.android.chat.bean.MY3jR> getSenderCtas() {
        return this.senderCtas;
    }

    public final String getSenderDesc() {
        return this.senderDesc;
    }

    public final String getSenderNote() {
        return this.senderNote;
    }

    public final String getSenderPreviewText() {
        return this.senderPreviewText;
    }

    public final String getSenderState() {
        return this.senderState;
    }

    public final String getSenderVpa() {
        return this.senderVpa;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setCardTappableStatus(String str) {
        this.cardTappableStatus = str;
    }

    public final void setCardVisibleStatus(String str) {
        this.cardVisibleStatus = str;
    }

    public final void setDeeplinkUrl(String str) {
        this.deeplinkUrl = str;
    }

    public final void setDisplayAmount(String str) {
        this.displayAmount = str;
    }

    public final void setExpireOn(String str) {
        this.expireOn = str;
    }

    public final void setHideForArrayList(List<String> list) {
        this.hideForArrayList = list;
    }

    public final void setMsgStatus(String str) {
        this.msgStatus = str;
    }

    public final void setNote(String str) {
        this.note = str;
    }

    public final void setPayeeName(String str) {
        this.payeeName = str;
    }

    public final void setPayeeVpa(String str) {
        this.payeeVpa = str;
    }

    public final void setPayerName(String str) {
        this.payerName = str;
    }

    public final void setPayerVpa(String str) {
        this.payerVpa = str;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public final void setReceiver(String str) {
        this.receiver = str;
    }

    public final void setReceiverCTAArray(List<com.paytm.android.chat.bean.MY3jR> list) {
        this.receiverCTAArray = list;
    }

    public final void setReceiverCtas(List<com.paytm.android.chat.bean.MY3jR> list) {
        this.receiverCtas = list;
    }

    public final void setReceiverDesc(String str) {
        this.receiverDesc = str;
    }

    public final void setReceiverNote(String str) {
        this.receiverNote = str;
    }

    public final void setReceiverPreviewText(String str) {
        this.receiverPreviewText = str;
    }

    public final void setReceiverState(String str) {
        this.receiverState = str;
    }

    public final void setReceiverVpa(String str) {
        this.receiverVpa = str;
    }

    public final void setReply(com.paytm.android.chat.bean.jsonbean.SFMiYa sFMiYa) {
        this.reply = sFMiYa;
    }

    public final void setRrn(String str) {
        this.rrn = str;
    }

    public final void setSenderCTAArray(List<com.paytm.android.chat.bean.MY3jR> list) {
        this.senderCTAArray = list;
    }

    public final void setSenderCtas(List<com.paytm.android.chat.bean.MY3jR> list) {
        this.senderCtas = list;
    }

    public final void setSenderDesc(String str) {
        this.senderDesc = str;
    }

    public final void setSenderNote(String str) {
        this.senderNote = str;
    }

    public final void setSenderPreviewText(String str) {
        this.senderPreviewText = str;
    }

    public final void setSenderState(String str) {
        this.senderState = str;
    }

    public final void setSenderVpa(String str) {
        this.senderVpa = str;
    }

    public final void setTxnId(String str) {
        this.txnId = str;
    }
}
