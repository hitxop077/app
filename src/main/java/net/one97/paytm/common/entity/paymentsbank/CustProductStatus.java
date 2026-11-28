package net.one97.paytm.common.entity.paymentsbank;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CustProductStatus extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("errorMessage")
    private String errorMessage;

    @SerializedName("kycDetailsResponse")
    private KycDetailsRequest kycDetailsResponse;

    @SerializedName("prerequisitesMap")
    private PrerequisitesMap prerequisitesMap;

    @SerializedName("product")
    private String product;

    /* JADX INFO: compiled from: Obfuscated */
    public class KycDetailsRequest {

        @SerializedName("aadhaarRec")
        String aadhaarRec;

        @SerializedName("form60Rec")
        String form60Rec;

        @SerializedName("panRec")
        String panRec;

        private KycDetailsRequest() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class PrerequisitesMap {
        String ISA;
        String KYC;
        String NOMINEE;
        String PASSCODE;
        String TNC;
        String VDC;

        private PrerequisitesMap() {
        }
    }

    public String getAadhaarRec() {
        KycDetailsRequest kycDetailsRequest = this.kycDetailsResponse;
        if (kycDetailsRequest != null) {
            return kycDetailsRequest.aadhaarRec;
        }
        return null;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getForm60Rec() {
        KycDetailsRequest kycDetailsRequest = this.kycDetailsResponse;
        if (kycDetailsRequest != null) {
            return kycDetailsRequest.form60Rec;
        }
        return null;
    }

    public String getISA() {
        PrerequisitesMap prerequisitesMap = this.prerequisitesMap;
        if (prerequisitesMap != null) {
            return prerequisitesMap.ISA;
        }
        return null;
    }

    public String getKYC() {
        PrerequisitesMap prerequisitesMap = this.prerequisitesMap;
        if (prerequisitesMap != null) {
            return prerequisitesMap.KYC;
        }
        return null;
    }

    public String getNominee() {
        PrerequisitesMap prerequisitesMap = this.prerequisitesMap;
        if (prerequisitesMap != null) {
            return prerequisitesMap.NOMINEE;
        }
        return null;
    }

    public String getPanRec() {
        KycDetailsRequest kycDetailsRequest = this.kycDetailsResponse;
        if (kycDetailsRequest != null) {
            return kycDetailsRequest.panRec;
        }
        return null;
    }

    public String getPasscode() {
        PrerequisitesMap prerequisitesMap = this.prerequisitesMap;
        if (prerequisitesMap != null) {
            return prerequisitesMap.PASSCODE;
        }
        return null;
    }

    public String getProduct() {
        return this.product;
    }

    public String getTNC() {
        PrerequisitesMap prerequisitesMap = this.prerequisitesMap;
        if (prerequisitesMap != null) {
            return prerequisitesMap.TNC;
        }
        return null;
    }

    public String getVDC() {
        PrerequisitesMap prerequisitesMap = this.prerequisitesMap;
        if (prerequisitesMap != null) {
            return prerequisitesMap.VDC;
        }
        return null;
    }
}
