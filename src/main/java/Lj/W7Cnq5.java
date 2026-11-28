package Lj;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class W7Cnq5 extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("code")
    private String code;

    @SerializedName("encryptedBase64String")
    private String encryptedBase64String;

    /* JADX INFO: renamed from: ki, reason: collision with root package name */
    @SerializedName("ki")
    private String f237ki;

    public String getCode() {
        return this.code;
    }

    public String getEncryptedBase64String() {
        return this.encryptedBase64String;
    }

    public String getKi() {
        return this.f237ki;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setEncryptedBase64String(String str) {
        this.encryptedBase64String = str;
    }

    public void setKi(String str) {
        this.f237ki = str;
    }
}
