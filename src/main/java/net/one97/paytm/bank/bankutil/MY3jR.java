package net.one97.paytm.bank.bankutil;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("errorMessage")
    private String errorMessage;

    @SerializedName("ica")
    private C1590MY3jR ica;

    @SerializedName("isa")
    private AAnYcst isa;

    @SerializedName("pdc")
    private RFQ3AA8 pdc;

    @SerializedName(AddMoneyConstants.EXTRA_SLFD_STATUS)
    private LNd998w slfdIblCifStatus;

    @SerializedName("vdc")
    private N1vNRFSd vdc;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends IJRPaytmDataModel implements IJRDataModel {

        @SerializedName("accountNumber")
        String accountNumber;

        @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
        String accountStatus;

        @SerializedName("freezeDescriptionList")
        public List<Object> freezeDescriptionList = null;

        @SerializedName("ifscCode")
        String ifscCode;

        @SerializedName("productType")
        String productType;

        @SerializedName("status")
        String status;

        @SerializedName("txnActivityStatus")
        public String txnActivityStatus;

        public AAnYcst() {
        }

        public List<Object> getFreezeDescriptionList() {
            return this.freezeDescriptionList;
        }

        public void setFreezeDescriptionList(List<Object> list) {
            this.freezeDescriptionList = list;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends IJRPaytmDataModel implements IJRDataModel {

        @SerializedName("iblCifId")
        String iblCifId;

        @SerializedName("processId")
        String processId;

        @SerializedName("productType")
        String productType;

        @SerializedName("slfdStatus")
        String slfdStatus;

        @SerializedName("status")
        String status;

        public LNd998w() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.bank.bankutil.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1590MY3jR implements IJRDataModel {

        @SerializedName("accountNumber")
        private String accountNumber;

        @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
        private String accountStatus;

        @SerializedName("caId")
        private String caId;

        @SerializedName("ifscCode")
        private String ifscCode;

        @SerializedName("nominees")
        private List<Object> nominees;

        @SerializedName("productType")
        private String productType;

        @SerializedName("status")
        String status;

        @SerializedName("updatedAt")
        private String updatedAt;

        @SerializedName("updatedBy")
        private String updatedBy;

        public C1590MY3jR() {
        }

        public String getAccountNumber() {
            return this.accountNumber;
        }

        public String getAccountStatus() {
            return this.accountStatus;
        }

        public String getCaId() {
            return this.caId;
        }

        public String getIfscCode() {
            return this.ifscCode;
        }

        public List<Object> getNominees() {
            return this.nominees;
        }

        public String getProductType() {
            return this.productType;
        }

        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public String getUpdatedBy() {
            return this.updatedBy;
        }

        public void setAccountNumber(String str) {
            this.accountNumber = str;
        }

        public void setAccountStatus(String str) {
            this.accountStatus = str;
        }

        public void setCaId(String str) {
            this.caId = str;
        }

        public void setIfscCode(String str) {
            this.ifscCode = str;
        }

        public void setNominees(List<Object> list) {
            this.nominees = list;
        }

        public void setProductType(String str) {
            this.productType = str;
        }

        public void setUpdatedAt(String str) {
            this.updatedAt = str;
        }

        public void setUpdatedBy(String str) {
            this.updatedBy = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends IJRPaytmDataModel implements IJRDataModel {

        @SerializedName("cardAlias")
        String cardAlias;

        @SerializedName("cardStatus")
        String cardStatus;

        @SerializedName("cardType")
        String cardType;

        @SerializedName("maskedCardNumber")
        String maskedCardNumber;

        @SerializedName("status")
        String status;

        public N1vNRFSd() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends N1vNRFSd implements IJRDataModel {

        @SerializedName("imageId")
        String imageId;

        @SerializedName("orderId")
        String orderId;

        @SerializedName("walletQRCode")
        String walletQRCode;

        public RFQ3AA8() {
            super();
        }
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public C1590MY3jR getIca() {
        return this.ica;
    }

    public String getIcaStatus() {
        C1590MY3jR c1590MY3jR = this.ica;
        if (c1590MY3jR != null) {
            return c1590MY3jR.status;
        }
        return null;
    }

    public AAnYcst getIsa() {
        return this.isa;
    }

    public String getIsaAccNum() {
        AAnYcst aAnYcst = this.isa;
        if (aAnYcst != null) {
            return aAnYcst.accountNumber;
        }
        return null;
    }

    public String getIsaAccountStatus() {
        AAnYcst aAnYcst = this.isa;
        if (aAnYcst != null) {
            return aAnYcst.accountStatus;
        }
        return null;
    }

    public String getIsaIfsc() {
        AAnYcst aAnYcst = this.isa;
        if (aAnYcst != null) {
            return aAnYcst.ifscCode;
        }
        return null;
    }

    public String getIsaProductType() {
        AAnYcst aAnYcst = this.isa;
        return aAnYcst != null ? aAnYcst.productType : "";
    }

    public String getIsaStatus() {
        AAnYcst aAnYcst = this.isa;
        if (aAnYcst != null) {
            return aAnYcst.status;
        }
        return null;
    }

    public String getPDCOrderId() {
        RFQ3AA8 rfq3aa8 = this.pdc;
        if (rfq3aa8 != null) {
            return rfq3aa8.orderId;
        }
        return null;
    }

    public RFQ3AA8 getPdc() {
        return this.pdc;
    }

    public String getPdcCardAlias() {
        RFQ3AA8 rfq3aa8 = this.pdc;
        if (rfq3aa8 != null) {
            return rfq3aa8.cardAlias;
        }
        return null;
    }

    public String getPdcCardStatus() {
        RFQ3AA8 rfq3aa8 = this.pdc;
        if (rfq3aa8 != null) {
            return rfq3aa8.cardStatus;
        }
        return null;
    }

    public String getPdcImageId() {
        RFQ3AA8 rfq3aa8 = this.pdc;
        if (rfq3aa8 != null) {
            return rfq3aa8.imageId;
        }
        return null;
    }

    public String getPdcMaskedCardNum() {
        RFQ3AA8 rfq3aa8 = this.pdc;
        if (rfq3aa8 != null) {
            return rfq3aa8.maskedCardNumber;
        }
        return null;
    }

    public String getPdcStatus() {
        RFQ3AA8 rfq3aa8 = this.pdc;
        if (rfq3aa8 != null) {
            return rfq3aa8.status;
        }
        return null;
    }

    public String getPdcWalletQr() {
        RFQ3AA8 rfq3aa8 = this.pdc;
        if (rfq3aa8 != null) {
            return rfq3aa8.walletQRCode;
        }
        return null;
    }

    public String getSlfdActiveStatus() {
        LNd998w lNd998w = this.slfdIblCifStatus;
        if (lNd998w != null) {
            return lNd998w.slfdStatus;
        }
        return null;
    }

    public String getSlfdIblCifId() {
        LNd998w lNd998w = this.slfdIblCifStatus;
        if (lNd998w != null) {
            return lNd998w.iblCifId;
        }
        return null;
    }

    public LNd998w getSlfdIblCifStatus() {
        return this.slfdIblCifStatus;
    }

    public String getSlfdProductType() {
        LNd998w lNd998w = this.slfdIblCifStatus;
        if (lNd998w != null) {
            return lNd998w.productType;
        }
        return null;
    }

    public String getSlfdStatus() {
        LNd998w lNd998w = this.slfdIblCifStatus;
        if (lNd998w != null) {
            return lNd998w.status;
        }
        return null;
    }

    public N1vNRFSd getVdc() {
        return this.vdc;
    }

    public String getVdcCardAlias() {
        N1vNRFSd n1vNRFSd = this.vdc;
        if (n1vNRFSd != null) {
            return n1vNRFSd.cardAlias;
        }
        return null;
    }

    public String getVdcCardStatus() {
        N1vNRFSd n1vNRFSd = this.vdc;
        if (n1vNRFSd != null) {
            return n1vNRFSd.cardStatus;
        }
        return null;
    }

    public String getVdcCardType() {
        N1vNRFSd n1vNRFSd = this.vdc;
        if (n1vNRFSd != null) {
            return n1vNRFSd.cardType;
        }
        return null;
    }

    public String getVdcMaskedCardNum() {
        N1vNRFSd n1vNRFSd = this.vdc;
        if (n1vNRFSd != null) {
            return n1vNRFSd.maskedCardNumber;
        }
        return null;
    }

    public String getVdcStatus() {
        N1vNRFSd n1vNRFSd = this.vdc;
        if (n1vNRFSd != null) {
            return n1vNRFSd.status;
        }
        return null;
    }

    public boolean isLimitApplicable() {
        AAnYcst aAnYcst = this.isa;
        if (aAnYcst != null) {
            return "SAINF".equals(aAnYcst.productType);
        }
        return true;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("response")) {
            jSONObject = (JSONObject) jSONObject.remove("response");
        }
        return super.parseResponse(jSONObject.toString(), gson);
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public void setIca(C1590MY3jR c1590MY3jR) {
        this.ica = c1590MY3jR;
    }

    public void setIsa(AAnYcst aAnYcst) {
        this.isa = aAnYcst;
    }

    public void setIsaStatus(String str) {
        this.isa.status = str;
    }

    public void setPdc(RFQ3AA8 rfq3aa8) {
        this.pdc = rfq3aa8;
    }

    public void setSlfdIblCifStatus(LNd998w lNd998w) {
        this.slfdIblCifStatus = lNd998w;
    }

    public void setVdc(N1vNRFSd n1vNRFSd) {
        this.vdc = n1vNRFSd;
    }
}
