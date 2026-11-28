package com.aa.perfiossdk.beans;

import com.aa.perfiossdk.PerfiosUtil;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.function.Predicate;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RegisterConsentReq {

    @SerializedName("apk_version")
    private String apkVersion;

    @SerializedName("approval_timestamp")
    @Expose
    private String approvalTimestamp;

    @SerializedName("client_txn_id")
    private String clientTransactionId;

    @SerializedName("consent_details")
    private ConsentDetails consentDetails;

    @SerializedName("data_fiduciary")
    private DataFiduciary dataFiduciary;

    @SerializedName("data_principle_id")
    private String dataPrincipleId;

    @SerializedName("device_name")
    private String deviceName;

    @SerializedName("device_os")
    private String deviceOs;

    @SerializedName(SFMiYa.COUNTLY_KEY_MOBILE_NUMBER)
    private String mobileNumber;

    /* JADX INFO: compiled from: Obfuscated */
    public class ConsentDetails {

        @SerializedName("consent_usage")
        private String consentUsage;

        @SerializedName("consent_validity")
        private Validity consentValidity;

        @SerializedName("data_shared_with")
        private DataEntity[] dataSharedWith;

        @SerializedName("data_storage")
        private Validity dataStorage;

        @SerializedName("data_type")
        private String dataType;

        @SerializedName("purpose")
        private String purpose;

        @SerializedName("text")
        private String text;

        private ConsentDetails() {
        }

        public boolean hasAllMandatoryFields() {
            return (PerfiosUtil.isNullOrEmpty(this.text) || PerfiosUtil.isNullOrEmpty(this.dataType) || PerfiosUtil.isNullOrEmpty(this.purpose) || PerfiosUtil.isNullOrEmpty(this.consentUsage) || !Arrays.stream(this.dataSharedWith).allMatch(new Predicate() { // from class: com.aa.perfiossdk.beans.MY3jR
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((RegisterConsentReq.DataEntity) obj).hasAllMandatoryFields();
                }
            }) || !this.consentValidity.hasAllMandatoryFields() || !this.dataStorage.hasAllMandatoryFields()) ? false : true;
        }

        public String toString() {
            return "ConsentDetails{text='" + this.text + "', dataType='" + this.dataType + "', purpose='" + this.purpose + "', dataSharedWith=" + Arrays.toString(this.dataSharedWith) + ", consentUsage='" + this.consentUsage + "', consentValidity=" + this.consentValidity + ", dataStorage=" + this.dataStorage + '}';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class DataEntity {

        @SerializedName("entity_legal_name")
        private String entityLegalName;

        @SerializedName("entity_trade_name")
        private String entityTradeName;

        @SerializedName("entity_type")
        private String entityType;

        private DataEntity() {
        }

        public boolean hasAllMandatoryFields() {
            return (PerfiosUtil.isNullOrEmpty(this.entityLegalName) || PerfiosUtil.isNullOrEmpty(this.entityTradeName) || PerfiosUtil.isNullOrEmpty(this.entityType)) ? false : true;
        }

        public String toString() {
            return "DataEntity{entityLegalName='" + this.entityLegalName + "', entityTradeName='" + this.entityTradeName + "', entityType='" + this.entityType + "'}";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class DataFiduciary {

        @SerializedName("legal_name")
        private String legalName;

        @SerializedName("trade_name")
        private String tradeName;

        private DataFiduciary() {
        }

        public boolean hasAllMandatoryFields() {
            return (PerfiosUtil.isNullOrEmpty(this.tradeName) || PerfiosUtil.isNullOrEmpty(this.legalName)) ? false : true;
        }

        public String toString() {
            return "DataFiduciary{tradeName='" + this.tradeName + "', legalName='" + this.legalName + "'}";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Validity {

        @SerializedName("end_date")
        private String endDate;

        @SerializedName(SFMiYa.KEY_INSURANCE_START_DATE)
        private String startDate;

        private Validity() {
        }

        public boolean hasAllMandatoryFields() {
            return (PerfiosUtil.isNullOrEmpty(this.startDate) || PerfiosUtil.isNullOrEmpty(this.endDate)) ? false : true;
        }

        public String toString() {
            return "Validity{startDate='" + this.startDate + "', endDate='" + this.endDate + "'}";
        }
    }

    public boolean hasAllMandatoryFields() {
        return (PerfiosUtil.isNullOrEmpty(this.approvalTimestamp) || PerfiosUtil.isNullOrEmpty(this.deviceName) || PerfiosUtil.isNullOrEmpty(this.clientTransactionId) || PerfiosUtil.isNullOrEmpty(this.deviceOs) || PerfiosUtil.isNullOrEmpty(this.apkVersion) || !(PerfiosUtil.isNullOrEmpty(this.dataPrincipleId) ^ true) || !this.dataFiduciary.hasAllMandatoryFields() || !this.consentDetails.hasAllMandatoryFields() || PerfiosUtil.isNullOrEmpty(this.mobileNumber)) ? false : true;
    }

    public String toString() {
        return "RegisterConsentReq{approvalTimestamp='" + this.approvalTimestamp + "', deviceName='" + this.deviceName + "', deviceOs='" + this.deviceOs + "', dataPrincipleId='" + this.dataPrincipleId + "', apkVersion='" + this.apkVersion + "', dataFiduciary=" + this.dataFiduciary + ", consentDetails=" + this.consentDetails + ", mobileNumber='" + this.mobileNumber + "'}";
    }
}
