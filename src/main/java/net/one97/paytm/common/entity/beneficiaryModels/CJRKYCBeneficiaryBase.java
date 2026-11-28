package net.one97.paytm.common.entity.beneficiaryModels;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRKYCBeneficiaryBase extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 2;

    @SerializedName("data")
    private ArrayList<BeneficiaryEntity> data;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private CJRKYCBeneficiaryError error;

    @SerializedName("totalCount")
    private int totalCount;

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRKYCBeneficiaryError {

        @SerializedName("errorCode")
        private String errorCode;

        @SerializedName("errorMsg")
        private String errorMsg;

        public CJRKYCBeneficiaryError() {
        }

        public String getErrorCode() {
            return this.errorCode;
        }

        public String getErrorMsg() {
            return this.errorMsg;
        }

        public void setErrorCode(String str) {
            this.errorCode = str;
        }

        public void setErrorMsg(String str) {
            this.errorMsg = str;
        }
    }

    public ArrayList<BeneficiaryEntity> getBeneficiariesList() {
        return this.data;
    }

    public CJRKYCBeneficiaryError getError() {
        return this.error;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setBeneficiariesList(ArrayList<BeneficiaryEntity> arrayList) {
        this.data = arrayList;
    }

    public void setError(CJRKYCBeneficiaryError cJRKYCBeneficiaryError) {
        this.error = cJRKYCBeneficiaryError;
    }

    public void setTotalCount(int i10) {
        this.totalCount = i10;
    }
}
