package p433o2;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.bean.jsonbean.SFMiYa;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class MY3jR implements IJRDataModel {
    public static final int PAYMENT_CARD_NOT_TAPPABLE = 0;
    public static final int PAYMENT_CARD_NOT_VISIBLE = 0;
    public static final int PAYMENT_CARD_RECEIVER_TAPPABLE = 2;
    public static final int PAYMENT_CARD_SENDER_RECEIVER_TAPPABLE = 3;
    public static final int PAYMENT_CARD_SENDER_TAPPABLE = 1;
    public static final int PAYMENT_CARD_VISIBLE_RECEIVER = 2;
    public static final int PAYMENT_CARD_VISIBLE_SENDER = 1;
    public static final int PAYMENT_CARD_VISIBLE_SENDER_RECEIVER = 3;
    public static final int PAY_STATUS_FAILED = 1;
    public static final int PAY_STATUS_PENDING = 2;
    public static final int PAY_STATUS_SUCCESS = 0;
    public static final int PAY_STATUS_UNKNOWN = -1;
    public static final int STATUS_CANCELLED = 5;
    public static final int STATUS_DECLINED = 4;
    public static final int STATUS_EXPIRED = 6;
    public static final int STATUS_MARK_AS_SPAM = 3;
    public static final int STATUS_UPI_REQUESTED = 7;

    @SerializedName("amount")
    private String amount;

    @SerializedName("bc_dl")
    private String bcDeepLink;

    @SerializedName("bc_r_dl")
    private String bcReceiverDeepLink;

    @SerializedName("bc_s_dl")
    private String bcSenderDeepLink;

    @SerializedName("bcK")
    public String bck;

    @SerializedName("bcV")
    public String bcv;

    @SerializedName("ict")
    private String cardTappableStatus;

    @SerializedName("icv")
    private String cardVisibleStatus;

    @SerializedName("channel")
    private String channel;

    @SerializedName("date")
    private long date;

    @SerializedName("deeplinkUrl")
    private String deeplinkUrl;

    @SerializedName("displayAmount")
    private String displayAmount;

    @SerializedName("err")
    private String error;

    @SerializedName("errorMsg")
    private String errorMsg;

    @SerializedName("flowType")
    private String flowType;

    @SerializedName("hf")
    private List<String> hideForArrayList;

    @SerializedName("importantNote")
    private String importantNote;

    @SerializedName("inst")
    private String inst;

    @SerializedName("instrumentData")
    private HashMap<String, String> instrumentData;

    @SerializedName("localised_quick_replies")
    private String localised_quick_replies;

    @SerializedName("mRc")
    private String mRc;

    @SerializedName("message")
    private String message;

    @SerializedName("mps")
    private String mps;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("payeeBankAccountNo")
    private String payeeBankAccountNo;

    @SerializedName("payeeName")
    private String payeeName;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private String payeeVpa;

    @SerializedName("payerBankAccountNo")
    private String payerBankAccountNo;

    @SerializedName(SDKConstants.PAYER_VPA)
    private String payerVpa;

    @SerializedName("paymentMode")
    private String paymentMode;

    @SerializedName("ptt")
    private Long ptt;

    @SerializedName("r_sts")
    private String rawStatus;

    @SerializedName("r_a_t")
    private String receiverAdminText;

    @SerializedName("r_c")
    private List<com.paytm.android.chat.bean.MY3jR> receiverCta;

    @SerializedName("r_deeplink")
    private String receiverDeepLink;

    @SerializedName("receiver_desc")
    private String receiver_desc;

    @SerializedName("receiver_preview_text")
    private String receiver_preview_text;

    @SerializedName("receiver_quick_reply")
    private String receiver_quick_reply;

    @SerializedName("rtsn")
    private String recieverNote;

    @SerializedName("referenceNumber")
    private String referenceNumber;

    @SerializedName("reply")
    private SFMiYa reply;

    @SerializedName("rrn")
    private String rrn;

    @SerializedName("s_a_t")
    private String senderAdminText;

    @SerializedName("s_c")
    private List<com.paytm.android.chat.bean.MY3jR> senderCta;

    @SerializedName("stsn")
    private String senderNote;

    @SerializedName("sender_desc")
    private String sender_desc;

    @SerializedName("sender_preview_text")
    private String sender_preview_text;

    @SerializedName("sender_quick_reply")
    private String sender_quick_reply;

    @SerializedName("status")
    private int status;

    @SerializedName("themeData")
    private Eg.MY3jR themeData;

    @SerializedName("themeId")
    private String themeId;

    @SerializedName("txnDate")
    private String txnDate;

    @SerializedName("txnId")
    private String txnId;

    public String getAmount() {
        return this.amount;
    }

    public String getBcDeepLink() {
        return this.bcDeepLink;
    }

    public String getBcReceiverDeepLink() {
        return this.bcReceiverDeepLink;
    }

    public String getBcSenderDeepLink() {
        return this.bcSenderDeepLink;
    }

    public String getCardTappableStatus() {
        return this.cardTappableStatus;
    }

    public String getCardVisibleStatus() {
        return this.cardVisibleStatus;
    }

    public String getChannel() {
        return this.channel;
    }

    public long getDate() {
        return this.date;
    }

    public String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public String getDisplayAmount() {
        return this.displayAmount;
    }

    public String getError() {
        return this.error;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getFlowType() {
        return this.flowType;
    }

    public List<String> getHideForArrayList() {
        return this.hideForArrayList;
    }

    public String getImportantNote() {
        return this.importantNote;
    }

    public String getInstrument() {
        return this.inst;
    }

    public HashMap<String, String> getInstrumentData() {
        return this.instrumentData;
    }

    public String getLocalisedQuickReplies() {
        return this.localised_quick_replies;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMps() {
        return this.mps;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPayeeBankAccountNo() {
        return this.payeeBankAccountNo;
    }

    public String getPayeeName() {
        return this.payeeName;
    }

    public String getPayeeVpa() {
        return this.payeeVpa;
    }

    public String getPayerBankAccountNo() {
        return this.payerBankAccountNo;
    }

    public String getPayerVpa() {
        return this.payerVpa;
    }

    public String getPaymentMode() {
        return this.paymentMode;
    }

    public Long getPtt() {
        return this.ptt;
    }

    public String getRawStatus() {
        return this.rawStatus;
    }

    public String getReceiverAdminText() {
        return this.receiverAdminText;
    }

    public List<com.paytm.android.chat.bean.MY3jR> getReceiverCta() {
        return this.receiverCta;
    }

    public String getReceiverDeeplinkUrl() {
        return this.receiverDeepLink;
    }

    public String getReceiverNote() {
        return this.recieverNote;
    }

    public String[] getReceiverQuickReply() {
        String[] strArr = new String[0];
        try {
            if (!TextUtils.isEmpty(this.receiver_quick_reply)) {
                return this.receiver_quick_reply.contains(",") ? this.receiver_quick_reply.split(",") : new String[]{this.receiver_quick_reply};
            }
        } catch (Exception unused) {
        }
        return strArr;
    }

    public String getReceiver_desc() {
        return this.receiver_desc;
    }

    public String getReceiver_preview_text() {
        return this.receiver_preview_text;
    }

    public String getReferenceNumber() {
        return this.referenceNumber;
    }

    public SFMiYa getReply() {
        return this.reply;
    }

    public String getRrn() {
        return this.rrn;
    }

    public String getSenderAdminText() {
        return this.senderAdminText;
    }

    public List<com.paytm.android.chat.bean.MY3jR> getSenderCta() {
        return this.senderCta;
    }

    public String getSenderNote() {
        return this.senderNote;
    }

    public String[] getSenderQuickReply() {
        String[] strArr = new String[0];
        try {
            if (!TextUtils.isEmpty(this.sender_quick_reply)) {
                return this.sender_quick_reply.contains(",") ? this.sender_quick_reply.split(",") : new String[]{this.sender_quick_reply};
            }
        } catch (Exception unused) {
        }
        return strArr;
    }

    public String getSender_desc() {
        return this.sender_desc;
    }

    public String getSender_preview_text() {
        return this.sender_preview_text;
    }

    public int getStatus() {
        return this.status;
    }

    public Eg.MY3jR getThemeData() {
        return this.themeData;
    }

    public String getThemeId() {
        return this.themeId;
    }

    public String getTxnDate() {
        return this.txnDate;
    }

    public String getTxnId() {
        return this.txnId;
    }

    public String getmRc() {
        return this.mRc;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setCardTappableStatus(String str) {
        this.cardTappableStatus = str;
    }

    public void setCardVisibleStatus(String str) {
        this.cardVisibleStatus = str;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setDate(long j10) {
        this.date = j10;
    }

    public void setDeeplinkUrl(String str) {
        this.deeplinkUrl = str;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setImportantNote(String str) {
        this.importantNote = str;
    }

    public void setInstrumentData(HashMap<String, String> map) {
        this.instrumentData = map;
    }

    public void setLocalisedQuickReplies(String str) {
        this.localised_quick_replies = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setPayeeName(String str) {
        this.payeeName = str;
    }

    public void setPayeeVpa(String str) {
        this.payeeVpa = str;
    }

    public void setPayerVpa(String str) {
        this.payerVpa = str;
    }

    public void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public void setPtt(Long l10) {
        this.ptt = l10;
    }

    public void setRawStatus(String str) {
        this.rawStatus = str;
    }

    public void setReceiverCta(List<com.paytm.android.chat.bean.MY3jR> list) {
        this.receiverCta = list;
    }

    public void setReceiverNote(String str) {
        this.recieverNote = str;
    }

    public void setSenderCta(List<com.paytm.android.chat.bean.MY3jR> list) {
        this.senderCta = list;
    }

    public void setSenderNote(String str) {
        this.senderNote = str;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }

    public void setTxnDate(String str) {
        this.txnDate = str;
    }

    public void setTxnId(String str) {
        this.txnId = str;
    }

    public void setmRc(String str) {
        this.mRc = str;
    }
}
