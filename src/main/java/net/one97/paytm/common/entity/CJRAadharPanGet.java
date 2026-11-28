package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import net.one97.paytm.common.entity.upgradeKyc.CersaiDetails;
import net.one97.paytm.common.entity.upgradeKyc.KYCForm60;
import net.one97.paytm.common.entity.upgradeKyc.ProfileData;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAadharPanGet extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("cersaiInfo")
    private CersaiDetails cersaiInfo;

    @SerializedName("dob")
    private String dob;

    @SerializedName("documents")
    private List<CJRAadharPanDocList> documents;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    public Error error;

    @SerializedName(SFMiYa.KEY_FLIGHT_FIRST_NAME)
    private String firstname;

    @SerializedName("form60Data")
    private KYCForm60 form60Data;

    @SerializedName("gender")
    private String gender;

    @SerializedName("isKycDone")
    private boolean isKycDone;

    @SerializedName(SFMiYa.KEY_FLIGHT_LAST_NAME)
    private String lastname;

    @SerializedName("message")
    private String message;

    @SerializedName("name")
    private String name;

    @SerializedName("profileData")
    private ProfileData profileData;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("status")
    private String status;

    /* JADX INFO: compiled from: Obfuscated */
    public class Error {
        private String errorCode;
        private String errorMsg;

        public Error() {
        }

        public String getErrorCode() {
            return this.errorCode;
        }

        public String getErrorMsg() {
            return this.errorMsg;
        }
    }

    public CersaiDetails getCersaiInfo() {
        return this.cersaiInfo;
    }

    public String getDob() {
        return this.dob;
    }

    public List<CJRAadharPanDocList> getDocuments() {
        return this.documents;
    }

    public Error getError() {
        return this.error;
    }

    public String getFirstname() {
        return this.firstname;
    }

    public KYCForm60 getForm60Data() {
        return this.form60Data;
    }

    public String getGender() {
        return this.gender;
    }

    public String getLastname() {
        return this.lastname;
    }

    public String getMessage() {
        return this.message;
    }

    public String getName() {
        return this.name;
    }

    public ProfileData getProfileData() {
        return this.profileData;
    }

    public String getResponseCode() {
        return this.responseCode;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isKycDone() {
        return this.isKycDone;
    }

    public void setCersaiInfo(CersaiDetails cersaiDetails) {
        this.cersaiInfo = cersaiDetails;
    }

    public void setDob(String str) {
        this.dob = str;
    }

    public void setDocuments(List<CJRAadharPanDocList> list) {
        this.documents = list;
    }

    public void setFirstname(String str) {
        this.firstname = str;
    }

    public void setForm60Data(KYCForm60 kYCForm60) {
        this.form60Data = kYCForm60;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public void setKycDone(boolean z10) {
        this.isKycDone = z10;
    }

    public void setLastname(String str) {
        this.lastname = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setProfileData(ProfileData profileData) {
        this.profileData = profileData;
    }
}
