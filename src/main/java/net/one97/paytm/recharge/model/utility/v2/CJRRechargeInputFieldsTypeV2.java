package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRechargeInputFieldsTypeV2 implements IJRDataModel {

    @SerializedName(SFMiYa.WEEX_HANSEL_CONFIG_KEY)
    private String configKey;

    @SerializedName("mandatory")
    private boolean mandatory;

    @SerializedName("max")
    private String max;

    @SerializedName("message")
    private String message;

    @SerializedName("min")
    private String min;

    @SerializedName("regex")
    private String regex;

    @SerializedName("title")
    private String title;

    @SerializedName("type")
    private String type;

    public String getConfigKey() {
        return this.configKey;
    }

    public String getMax() {
        return this.max;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMin() {
        return this.min;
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

    public void setConfigKey(String str) {
        this.configKey = str;
    }

    public void setMandatory(boolean z10) {
        this.mandatory = z10;
    }

    public void setMax(String str) {
        this.max = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMin(String str) {
        this.min = str;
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
