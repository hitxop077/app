package net.one97.paytm.common.entity.giftcards;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRGiftCardUserInputField implements IJRDataModel {
    public static final String FIELD_TYPE_CALENDAR = "date";
    public static final String FIELD_TYPE_CHECKBOX = "checkbox";
    public static final String FIELD_TYPE_DROPDOWN = "select";
    public static final String FIELD_TYPE_RADIO = "radio";
    public static final String FIELD_TYPE_TEXTBOX = "text";
    public static final String FIELD_TYPE_TEXT_AREA = "textarea";
    private static final long serialVersionUID = 1;

    @SerializedName("appliedData")
    private String appliedData;

    @SerializedName("config_key")
    private String configKey;

    @SerializedName("mandatory")
    private boolean mandatory;

    @SerializedName("regex")
    private String regex;

    @SerializedName("title")
    private String title;

    @SerializedName("type")
    private String type;

    public String getAppliedData() {
        return this.appliedData;
    }

    public String getConfigKey() {
        return this.configKey;
    }

    public String getRegex() {
        return this.regex;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public boolean isMandatory() {
        return this.mandatory;
    }

    public void setAppliedData(String str) {
        this.appliedData = str;
    }

    public void setConfigKey(String str) {
        this.configKey = str;
    }

    public void setMandatory(boolean z10) {
        this.mandatory = z10;
    }

    public void setRegex(String str) {
        this.regex = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
