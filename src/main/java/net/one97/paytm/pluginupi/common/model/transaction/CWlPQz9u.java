package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CWlPQz9u extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName(p497q7.SFMiYa.KEY_DETAILS)
    private MY3jR mDetails;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends net.one97.paytm.pluginupi.common.model.SFMiYa {

        @SerializedName("status")
        private String apiStatus;

        @SerializedName("arpc")
        private String arpc;

        @SerializedName("blntIdentifier")
        private String blntIdentifier;

        @SerializedName("bottomSheet")
        private C1869MY3jR bottomSheet;

        @SerializedName("bottomSheetList")
        private List<C1869MY3jR> bottomSheetList;

        @SerializedName("ccConvenienceFeeDetails")
        private AAnYcst ccConvenienceFeeDetails;

        @SerializedName("ctaList")
        private List<CTAModelPlugin> ctasList;

        @SerializedName("currencySymbol")
        private String currencySymbol;

        @SerializedName("displayNewScreen")
        private Boolean displayNewScreen;

        @SerializedName("txnHeader")
        private String header;

        @SerializedName("headerLogo")
        public String headerLogo;

        @SerializedName("iconImageURL")
        private String iconImageURL;

        @SerializedName("importantNote")
        private String importantNote;

        @SerializedName("intlTxnDetails")
        private LNd998w intlTxnDetails;

        @SerializedName("isDebitApiFailed")
        private Boolean isDebitApiFailed;

        @SerializedName("isRetryableTxn")
        private Boolean isRetryableTxn;

        @SerializedName("amount")
        private String mAmount;

        @SerializedName("message")
        private String mMessage;

        @SerializedName("rc")
        private String mRc;

        @SerializedName("rrn")
        private String mRrn;

        @SerializedName("txnStatus")
        private String mStatus;

        @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
        private String mandateHeader;

        @SerializedName("mandateInfo")
        public ArrayList<XbU7b> mandateInfo;

        @SerializedName("mandateType")
        private String mandateType;

        @SerializedName("maxDebitAmount")
        private String maxDebitAmount;

        @SerializedName("messageList")
        private List<RNKsLmd> messageList;

        @SerializedName("mid")
        private String mid;

        @SerializedName("orderId")
        private String orderId;

        @SerializedName("payeeDetails")
        private GU39Hcg payeeDetails;

        @SerializedName("payerDetails")
        private GU39Hcg payerDetails;

        @SerializedName("payerLogoUrl")
        private String payerLogoUrl;

        @SerializedName("paymentSummaryCard")
        private Map<String, Object> paymentSummaryCard;

        @SerializedName("powerByLogo")
        private String poweredByLogo;

        @SerializedName("primaryCardNote")
        private String primaryCardNote;

        @SerializedName("profileLogo")
        private String profileLogo;

        @SerializedName("refRrn")
        private String refRrn;

        @SerializedName("timeLineHeaders")
        private JQAVH referenceInfoHeaderDetails;

        @SerializedName("referralFlag")
        private Boolean referralFlag;

        @SerializedName("requestId")
        private String requestId;

        @SerializedName(SDKConstants.SEQUENCE_NUMBER)
        private String seqNo;

        @SerializedName("shareReceipt")
        private Map<String, String> shareReceipt;

        @SerializedName("subHeader")
        public String subHeader;

        @SerializedName("thresholdAmount")
        private String thresholdAmount;

        @SerializedName("timeline")
        private ArrayList<PassbookTimeline> timeline;

        @SerializedName("timestamp")
        private String timestamp;

        @SerializedName("topUpAmount")
        private String topUpAmount;

        @SerializedName("txnId")
        private String txnId;

        @SerializedName("txnMetaInfo")
        private Lx1jI txnMetaInfo;

        @SerializedName("type")
        private int type;

        @SerializedName("umn")
        private String umn;

        @SerializedName("cashback")
        private EY5bX upiGenerateCashbackDataModel;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("amountBreakup")
            private List<RFQ3AA8> convertedDetails;

            @SerializedName(CJRQRScanResultModel.KEY_TOTAL_AMOUNT)
            private List<RFQ3AA8> totalAmountDetails;

            public AAnYcst() {
            }

            public List<RFQ3AA8> getConvertedDetails() {
                return this.convertedDetails;
            }

            public List<RFQ3AA8> getTotalAmountDetails() {
                return this.totalAmountDetails;
            }

            public void setConvertedDetails(List<RFQ3AA8> list) {
                this.convertedDetails = list;
            }

            public void setTotalAmountDetails(List<RFQ3AA8> list) {
                this.totalAmountDetails = list;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class GU39Hcg extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("bankAccount")
            private String bankAccount;

            @SerializedName("bankLogo")
            private String bankLogo;

            @SerializedName(Constants.EVENTS_BANK_NAME)
            private String bankName;

            @SerializedName("ifsc")
            private String ifsc;

            @SerializedName("maskedAccountNo")
            private String maskedAccountNo;

            @SerializedName("mobile")
            private String mobile;

            @SerializedName("name")
            private String name;

            public GU39Hcg() {
            }

            public String getBankAccount() {
                return this.bankAccount;
            }

            public String getBankLogo() {
                return this.bankLogo;
            }

            public String getBankName() {
                return this.bankName;
            }

            public String getIfsc() {
                return this.ifsc;
            }

            public String getMobile() {
                return this.mobile;
            }

            public String getName() {
                return this.name;
            }

            public void setBankAccount(String str) {
                this.bankAccount = str;
            }

            public void setBankLogo(String str) {
                this.bankLogo = str;
            }

            public void setMobile(String str) {
                this.mobile = str;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class HicDZW extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("field")
            private String field = "";

            @SerializedName("value")
            private String value = "";

            public String getField() {
                return this.field;
            }

            public String getValue() {
                return this.value;
            }

            public void setField(String str) {
                this.field = str;
            }

            public void setValue(String str) {
                this.value = str;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class JQAVH extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("title")
            private String title = "";

            public String getTitle() {
                return this.title;
            }

            public void setTitle(String str) {
                this.title = str;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("convertedDetails")
            private List<RFQ3AA8> convertedDetails;

            @SerializedName("foreignAmount")
            private String foreignAmount;

            @SerializedName("foreignCurrency")
            private String foreignCurrency;

            @SerializedName("paymentDetails")
            private List<HicDZW> paymentDetails;

            public LNd998w() {
            }

            public List<RFQ3AA8> getConvertedDetails() {
                return this.convertedDetails;
            }

            public String getForeignAmount() {
                return this.foreignAmount;
            }

            public String getForeignCurrency() {
                return this.foreignCurrency;
            }

            public List<HicDZW> getPaymentDetails() {
                return this.paymentDetails;
            }

            public void setConvertedDetails(List<RFQ3AA8> list) {
                this.convertedDetails = list;
            }

            public void setForeignAmount(String str) {
                this.foreignAmount = str;
            }

            public void setForeignCurrency(String str) {
                this.foreignCurrency = str;
            }

            public void setPaymentDetails(List<HicDZW> list) {
                this.paymentDetails = list;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class Lx1jI extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("is_encrypted")
            private Boolean isEncrypted;

            @SerializedName("isSelfTransfer")
            private Boolean isSelfTransfer;

            @SerializedName("priority")
            private int priority;

            @SerializedName("category")
            private String category = "";

            @SerializedName("txnType")
            private String txnType = "";

            @SerializedName("events")
            private HashMap<String, String> sfEvents = new HashMap<>();

            public String getCategory() {
                return this.category;
            }

            public Boolean getIsEncrypted() {
                return this.isEncrypted;
            }

            public Boolean getIsSelfTransfer() {
                return this.isSelfTransfer;
            }

            public int getPriority() {
                return this.priority;
            }

            public Map<String, String> getSfEvents() {
                return this.sfEvents;
            }

            public String getTxnType() {
                return this.txnType;
            }

            public void setCategory(String str) {
                this.category = str;
            }

            public void setIsEncrypted(Boolean bool) {
                this.isEncrypted = bool;
            }

            public void setIsSelfTransfer(Boolean bool) {
                this.isSelfTransfer = bool;
            }

            public void setPriority(int i10) {
                this.priority = i10;
            }

            public void setSfEvents(HashMap<String, String> map) {
                this.sfEvents = map;
            }

            public void setTxnType(String str) {
                this.txnType = str;
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C1869MY3jR extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("cta")
            private List<CTAModelPlugin> ctasList;

            @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
            private String header;

            @SerializedName("language")
            private N1vNRFSd language;

            @SerializedName("message")
            private W7Cnq5 message;

            @SerializedName("note")
            private String note;

            public List<CTAModelPlugin> getCtasList() {
                return this.ctasList;
            }

            public String getHeader() {
                return this.header;
            }

            public N1vNRFSd getLanguage() {
                return this.language;
            }

            public W7Cnq5 getMessage() {
                return this.message;
            }

            public String getNote() {
                return this.note;
            }

            public void setCtasList(List<CTAModelPlugin> list) {
                this.ctasList = list;
            }

            public void setHeader(String str) {
                this.header = str;
            }

            public void setMessage(W7Cnq5 w7Cnq5) {
                this.message = w7Cnq5;
            }

            public void setMessage(N1vNRFSd n1vNRFSd) {
                this.language = n1vNRFSd;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class N1vNRFSd extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("locale")
            private String locale = "";

            @SerializedName("label")
            private String label = "";

            public N1vNRFSd() {
            }

            public String getLabel() {
                return this.label;
            }

            public String getLocale() {
                return this.locale;
            }

            public void setLabel(String str) {
                this.label = str;
            }

            public void setLocale(String str) {
                this.locale = str;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("field")
            private String field = "";

            @SerializedName("value")
            private String value = "";

            public RFQ3AA8() {
            }

            public String getField() {
                return this.field;
            }

            public String getValue() {
                return this.value;
            }

            public void setField(String str) {
                this.field = str;
            }

            public void setValue(String str) {
                this.value = str;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class W7Cnq5 extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("title")
            private String title = "";

            @SerializedName("subTitle")
            private List<String> subTitle = new ArrayList();

            public List<String> getSubTitle() {
                return this.subTitle;
            }

            public String getTitle() {
                return this.title;
            }

            public void setSubTitle(List<String> list) {
                this.subTitle = list;
            }

            public void setTitle(String str) {
                this.title = str;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class XbU7b extends net.one97.paytm.pluginupi.common.model.SFMiYa {

            @SerializedName("title")
            private String title = "";

            @SerializedName("value")
            private String value = "";

            @SerializedName("subTitle")
            private String subTitle = "";

            @SerializedName("logo")
            private String logo = "";

            @SerializedName("defaultLogo")
            private String defaultLogo = "";

            public String getDefaultLogo() {
                return this.defaultLogo;
            }

            public String getLogo() {
                return this.logo;
            }

            public String getSubTitle() {
                return this.subTitle;
            }

            public String getTitle() {
                return this.title;
            }

            public String getValue() {
                return this.value;
            }

            public void setDefaultLogo(String str) {
                this.defaultLogo = str;
            }

            public void setLogo(String str) {
                this.logo = str;
            }

            public void setSubTitle(String str) {
                this.subTitle = str;
            }

            public void setTitle(String str) {
                this.title = str;
            }

            public void setValue(String str) {
                this.value = str;
            }
        }

        public MY3jR() {
            Boolean bool = Boolean.FALSE;
            this.displayNewScreen = bool;
            this.type = 0;
            this.isRetryableTxn = bool;
            this.isDebitApiFailed = bool;
        }

        public String getAmount() {
            return this.mAmount;
        }

        public String getApiStatus() {
            return this.apiStatus;
        }

        public String getArpc() {
            return this.arpc;
        }

        public String getBlntIdentifier() {
            return this.blntIdentifier;
        }

        public C1869MY3jR getBottomSheet() {
            return this.bottomSheet;
        }

        public List<C1869MY3jR> getBottomSheetList() {
            List<C1869MY3jR> list = this.bottomSheetList;
            if (list != null) {
                return list;
            }
            C1869MY3jR c1869MY3jR = this.bottomSheet;
            if (c1869MY3jR != null) {
                return Collections.singletonList(c1869MY3jR);
            }
            return null;
        }

        public AAnYcst getCcConvenienceFeeDetails() {
            return this.ccConvenienceFeeDetails;
        }

        public List<CTAModelPlugin> getCtasList() {
            return this.ctasList;
        }

        public String getCurrencySymbol() {
            return this.currencySymbol;
        }

        public Boolean getDebitApiFailed() {
            return this.isDebitApiFailed;
        }

        public Boolean getDisplayNewScreen() {
            return this.displayNewScreen;
        }

        public String getHeader() {
            return this.header;
        }

        public String getHeaderLogo() {
            return this.headerLogo;
        }

        public String getIconImageURL() {
            return this.iconImageURL;
        }

        public String getImportantNote() {
            return this.importantNote;
        }

        public LNd998w getIntlTxnDetails() {
            return this.intlTxnDetails;
        }

        public String getMandateHeader() {
            return this.mandateHeader;
        }

        public String getMandateType() {
            return this.mandateType;
        }

        public String getMaxDebitAmount() {
            return this.maxDebitAmount;
        }

        public String getMessage() {
            return this.mMessage;
        }

        public List<RNKsLmd> getMessageList() {
            return this.messageList;
        }

        public String getMid() {
            return this.mid;
        }

        public String getOrderId() {
            return this.orderId;
        }

        public GU39Hcg getPayeeDetails() {
            return this.payeeDetails;
        }

        public GU39Hcg getPayerDetails() {
            return this.payerDetails;
        }

        public String getPayerLogoUrl() {
            return this.payerLogoUrl;
        }

        public Map<String, Object> getPaymentSummaryCard() {
            return this.paymentSummaryCard;
        }

        public String getPoweredByLogo() {
            return this.poweredByLogo;
        }

        public String getPrimaryCardNote() {
            return this.primaryCardNote;
        }

        public String getRc() {
            return this.mRc;
        }

        public String getRefRrn() {
            return this.refRrn;
        }

        public JQAVH getReferenceInfoHeaderDetails() {
            return this.referenceInfoHeaderDetails;
        }

        public Boolean getReferralFlag() {
            return this.referralFlag;
        }

        public String getRequestId() {
            return this.requestId;
        }

        public Boolean getRetryableTxn() {
            return this.isRetryableTxn;
        }

        public String getRrn() {
            return this.mRrn;
        }

        public String getSeqNo() {
            return this.seqNo;
        }

        public Map<String, String> getShareReceipt() {
            return this.shareReceipt;
        }

        public String getStatus() {
            return this.mStatus;
        }

        public String getSubHeader() {
            return this.subHeader;
        }

        public String getThresholdAmount() {
            return this.thresholdAmount;
        }

        public List<PassbookTimeline> getTimeline() {
            return this.timeline;
        }

        public String getTimestamp() {
            return this.timestamp;
        }

        public String getTopUpAmount() {
            return this.topUpAmount;
        }

        public String getTxnId() {
            return this.txnId;
        }

        public Lx1jI getTxnMetaInfo() {
            return this.txnMetaInfo;
        }

        public int getType() {
            return this.type;
        }

        public String getUmn() {
            return this.umn;
        }

        public EY5bX getUpiGenerateCashbackDataModel() {
            return this.upiGenerateCashbackDataModel;
        }

        public String getmRc() {
            return this.mRc;
        }

        public void setApiStatus(String str) {
            this.apiStatus = str;
        }

        public void setArpc(String str) {
            this.arpc = str;
        }

        public void setBlntIdentifier(String str) {
            this.blntIdentifier = str;
        }

        public void setBottomSheet(C1869MY3jR c1869MY3jR) {
            this.bottomSheet = c1869MY3jR;
        }

        public void setBottomSheetList(List<C1869MY3jR> list) {
            this.bottomSheetList = list;
        }

        public void setCcConvenienceFeeDetails(AAnYcst aAnYcst) {
            this.ccConvenienceFeeDetails = aAnYcst;
        }

        public void setCtasList(List<CTAModelPlugin> list) {
            this.ctasList = list;
        }

        public void setCurrencySymbol(String str) {
            this.currencySymbol = str;
        }

        public void setDebitApiFailed(Boolean bool) {
            this.isDebitApiFailed = bool;
        }

        public void setDisplayNewScreen(Boolean bool) {
            this.displayNewScreen = bool;
        }

        public void setHeader(String str) {
            this.header = str;
        }

        public void setHeaderLogo(String str) {
            this.headerLogo = str;
        }

        public void setIconImageURL(String str) {
            this.iconImageURL = str;
        }

        public void setIntlTxnDetails(LNd998w lNd998w) {
            this.intlTxnDetails = lNd998w;
        }

        public void setMandateHeader(String str) {
            this.mandateHeader = str;
        }

        public void setMandateType(String str) {
            this.mandateType = str;
        }

        public void setMaxDebitAmount(String str) {
            this.maxDebitAmount = str;
        }

        public void setMessageList(List<RNKsLmd> list) {
            this.messageList = list;
        }

        public void setMid(String str) {
            this.mid = str;
        }

        public void setOrderId(String str) {
            this.orderId = str;
        }

        public void setPayerLogoUrl(String str) {
            this.payerLogoUrl = str;
        }

        public void setPaymentSummaryCard(Map<String, Object> map) {
            this.paymentSummaryCard = map;
        }

        public void setPoweredByLogo(String str) {
            this.poweredByLogo = str;
        }

        public void setPrimaryCardNote(String str) {
            this.primaryCardNote = str;
        }

        public void setRefRrn(String str) {
            this.refRrn = str;
        }

        public void setReferenceInfoHeaderDetails(JQAVH jqavh) {
            this.referenceInfoHeaderDetails = jqavh;
        }

        public void setReferralFlag(Boolean bool) {
            this.referralFlag = bool;
        }

        public void setRequestId(String str) {
            this.requestId = str;
        }

        public void setRetryableTxn(Boolean bool) {
            this.isRetryableTxn = bool;
        }

        public void setSeqNo(String str) {
            this.seqNo = str;
        }

        public void setShareReceipt(Map<String, String> map) {
            this.shareReceipt = map;
        }

        public void setSubHeader(String str) {
            this.subHeader = str;
        }

        public void setThresholdAmount(String str) {
            this.thresholdAmount = str;
        }

        public void setTimeline(ArrayList<PassbookTimeline> arrayList) {
            this.timeline = arrayList;
        }

        public void setTimestamp(String str) {
            this.timestamp = str;
        }

        public void setTopUpAmount(String str) {
            this.topUpAmount = str;
        }

        public void setTxnId(String str) {
            this.txnId = str;
        }

        public void setTxnMetaInfo(Lx1jI lx1jI) {
            this.txnMetaInfo = lx1jI;
        }

        public void setType(int i10) {
            this.type = i10;
        }

        public void setUmn(String str) {
            this.umn = str;
        }

        public void setmAmount(String str) {
            this.mAmount = str;
        }

        public void setmMessage(String str) {
            this.mMessage = str;
        }

        public void setmRc(String str) {
            this.mRc = str;
        }

        public void setmRrn(String str) {
            this.mRrn = str;
        }

        public void setmStatus(String str) {
            this.mStatus = str;
        }
    }

    public MY3jR getDetails() {
        return this.mDetails;
    }

    public void setmDetails(MY3jR mY3jR) {
        this.mDetails = mY3jR;
    }
}
