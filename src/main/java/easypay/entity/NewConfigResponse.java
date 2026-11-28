package easypay.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class NewConfigResponse implements Serializable {

    @SerializedName("assistBaseSRO")
    private AssistDetailsResponse assistBaseSRO;

    @SerializedName("assistFeatureEvents")
    private AssistFeatureEvents assistFeatureEvents;

    @SerializedName("responseCode")
    private Integer responseCode;

    @SerializedName("responseMessage")
    private String responseMessage;

    /* JADX INFO: compiled from: Obfuscated */
    public class AssistFeatureEvents implements Serializable {

        @SerializedName("AutoSubmitTimer")
        private int autoSubmitTimer;

        @SerializedName("isNewUIEnabled")
        private boolean isNewUIEnabled;

        public AssistFeatureEvents() {
        }

        public int getAutoSubmitTimer() {
            return this.autoSubmitTimer;
        }

        public boolean isNewUIEnabled() {
            return this.isNewUIEnabled;
        }

        public void setAutoSubmitTimer(int i10) {
            this.autoSubmitTimer = i10;
        }

        public void setNewUIEnabled(boolean z10) {
            this.isNewUIEnabled = z10;
        }
    }

    public AssistDetailsResponse getAssistBaseSRO() {
        return this.assistBaseSRO;
    }

    public AssistFeatureEvents getAssistFeatureEvents() {
        return this.assistFeatureEvents;
    }

    public Integer getResponseCode() {
        return this.responseCode;
    }

    public String getResponseMessage() {
        return this.responseMessage;
    }

    public void setAssistBaseSRO(AssistDetailsResponse assistDetailsResponse) {
        this.assistBaseSRO = assistDetailsResponse;
    }

    public void setAssistFeatureEvents(AssistFeatureEvents assistFeatureEvents) {
        this.assistFeatureEvents = assistFeatureEvents;
    }

    public void setResponseCode(Integer num) {
        this.responseCode = num;
    }

    public void setResponseMessage(String str) {
        this.responseMessage = str;
    }
}
