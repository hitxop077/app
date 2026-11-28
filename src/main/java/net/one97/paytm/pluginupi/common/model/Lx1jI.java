package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class Lx1jI extends SFMiYa {

    @SerializedName("CredsAllowedDLength")
    private String credsAllowedDLength;

    @SerializedName("CredsAllowedDType")
    private String credsAllowedDType;

    @SerializedName("CredsAllowedSubType")
    private String credsAllowedSubType;

    @SerializedName("CredsAllowedType")
    private String credsAllowedType;

    @SerializedName("dLength")
    private String dLength;

    public String getCredsAllowedDLength() {
        return this.credsAllowedDLength;
    }

    public String getCredsAllowedDType() {
        return "Numeric".equalsIgnoreCase(this.credsAllowedDType) ? "NUM" : "NUM | ALPH";
    }

    public String getCredsAllowedDTypeForLite() {
        return this.credsAllowedDType;
    }

    public String getCredsAllowedSubType() {
        return this.credsAllowedSubType;
    }

    public String getCredsAllowedType() {
        return this.credsAllowedType;
    }

    public String getDLength() {
        return this.dLength;
    }

    public void setCredsAllowedDLength(String str) {
        this.credsAllowedDLength = str;
    }

    public void setCredsAllowedDType(String str) {
        this.credsAllowedDType = str;
    }

    public void setCredsAllowedSubType1(String str) {
        this.credsAllowedSubType = str;
    }

    public void setCredsAllowedType(String str) {
        this.credsAllowedType = str;
    }

    public void setDLength1(String str) {
        this.dLength = str;
    }
}
