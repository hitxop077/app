package com.paytmbank.erroranalytics.models;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytmbank.commontools.appmanager.BankAppManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p254i8.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBHawkEyeConfigErrorSdk {
    private String appFlavour;
    private String authToken;
    private String bankServerEndPoint;
    private List<String> bankVerticals;
    private int batchSize;
    private String buildFlavour;
    private String channel;
    private String clientName;
    private String customerId;
    private String deviceId;
    private boolean enabledBankUploads;
    private int eventUploadSchedulingTime;
    private boolean isLocationEnable;
    private boolean isShowLogs;
    private String serverEndPoints;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Builder {
        private String appFlavour;
        private String authToken;
        private String bankServerEndPoint;
        private List<String> bankVerticals;
        private long batchSize;
        private String buildFlavour;
        private String channel;
        private String clientName;
        private String customerId;
        private String deviceId;
        public boolean enabledBankUploads;
        private int eventUploadSchedulingTime;
        private boolean isLocationEnable;
        private boolean isShowLogs;
        private String serverEndPoints;

        public PBHawkEyeConfigErrorSdk build() {
            return new PBHawkEyeConfigErrorSdk(this);
        }

        public Builder enabledBankUploads(boolean z10) {
            this.enabledBankUploads = z10;
            return this;
        }

        public Builder loadFromAppManager() {
            BankAppManager.Companion mY3jR = BankAppManager.INSTANCE;
            this.bankServerEndPoint = mY3jR.aXYSYCVY().getString("bankErrorSdkCompleteUrl", "https://eagle.paytmbank.com/v1/oclandroidapp/appdebuganalytics/triggers/save");
            this.serverEndPoints = mY3jR.aXYSYCVY().getString("bankErrorSdkCompleteUrl", "https://eagle.paytmbank.com/v1/oclandroidapp/appdebuganalytics/triggers/save");
            this.batchSize = mY3jR.aXYSYCVY().getInteger("bankErrorSdkBatchSize", 10);
            this.eventUploadSchedulingTime = mY3jR.aXYSYCVY().getInteger("bankErrorSdkEventUploadSchedulingTime", 300);
            this.bankVerticals = JQAVH.eszJ2B0a();
            this.isShowLogs = mY3jR.aXYSYCVY().getBoolean("bankErrorSdkShowLogs", false);
            return this;
        }

        public Builder setAppFlavour(String str) {
            this.appFlavour = str;
            return this;
        }

        public Builder setAuthToken(String str) {
            this.authToken = str;
            return this;
        }

        public Builder setBankServerEndPoint(String str) {
            this.bankServerEndPoint = str;
            return this;
        }

        public Builder setBankVerticals(String str) {
            this.bankVerticals = PBHawkEyeConfigErrorSdk.getBankSignalVerticalNameList(str);
            return this;
        }

        public Builder setBatchSize(long j10) {
            this.batchSize = j10;
            return this;
        }

        public Builder setBuildFlavour(String str) {
            this.buildFlavour = str;
            return this;
        }

        public Builder setChannel(String str) {
            this.channel = str;
            return this;
        }

        public Builder setClientName(String str) {
            this.clientName = str;
            return this;
        }

        public Builder setCustomerId(String str) {
            this.customerId = str;
            return this;
        }

        public Builder setDeviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder setEventUploadSchedulingTime(int i10) {
            this.eventUploadSchedulingTime = i10;
            return this;
        }

        public Builder setLocationEnable(boolean z10) {
            this.isLocationEnable = z10;
            return this;
        }

        public Builder setServerEndPoints(String str) {
            this.serverEndPoints = str;
            return this;
        }

        public Builder setShowLogs(boolean z10) {
            this.isShowLogs = z10;
            return this;
        }
    }

    public static List<String> getBankSignalVerticalNameList(String str) {
        try {
            return TextUtils.isEmpty(str.toLowerCase()) ? new ArrayList(0) : Arrays.asList((String[]) new Gson().fromJson(str, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public String getAppFlavour() {
        return this.appFlavour;
    }

    public String getAuthToken() {
        return this.authToken;
    }

    public String getBankServerEndPoint() {
        return this.bankServerEndPoint;
    }

    public List<String> getBankVerticals() {
        return this.bankVerticals;
    }

    public int getBatchSize() {
        return Math.max(this.batchSize, 10);
    }

    public String getBuildFlavour() {
        return this.buildFlavour;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getClientName() {
        return this.clientName;
    }

    public String getCustomerId() {
        return this.customerId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getEventUploadSchedulingTime() {
        return this.eventUploadSchedulingTime;
    }

    public String getServerEndPoints() {
        return this.serverEndPoints;
    }

    public boolean isEnabledBankUploads() {
        return this.enabledBankUploads;
    }

    public boolean isLocationEnable() {
        return this.isLocationEnable;
    }

    public boolean isShowLogs() {
        return this.isShowLogs;
    }

    private PBHawkEyeConfigErrorSdk(Builder builder) {
        this.deviceId = builder.deviceId;
        this.customerId = builder.customerId;
        this.authToken = builder.authToken;
        this.isLocationEnable = builder.isLocationEnable;
        this.serverEndPoints = builder.serverEndPoints;
        this.bankServerEndPoint = builder.bankServerEndPoint;
        this.bankVerticals = builder.bankVerticals;
        this.enabledBankUploads = builder.enabledBankUploads;
        this.buildFlavour = builder.buildFlavour;
        this.appFlavour = builder.appFlavour;
        this.clientName = builder.clientName;
        this.eventUploadSchedulingTime = builder.eventUploadSchedulingTime;
        this.isShowLogs = builder.isShowLogs;
        this.batchSize = (int) builder.batchSize;
        this.channel = builder.channel;
    }
}
