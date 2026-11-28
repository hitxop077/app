package Eg;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class MY3jR implements IJRDataModel {

    @SerializedName("bgcolor")
    private String bgcolor;

    @SerializedName("color")
    private String color;

    @SerializedName("imagerURL")
    private String imagerURL;

    @SerializedName("jsonData")
    private String jsonData;

    @SerializedName("lastUpdatedAt")
    private String lastUpdatedAt;

    @SerializedName("message")
    private String message;

    @SerializedName("themeId")
    private String themeId;

    @SerializedName("themeName")
    private String themeName;

    @SerializedName("whiteNavText")
    private String whiteNavText;

    public String getBgcolor() {
        return this.bgcolor;
    }

    public String getColor() {
        return this.color;
    }

    public String getImagerURL() {
        return this.imagerURL;
    }

    public String getJsonData() {
        return this.jsonData;
    }

    public String getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public String getMessage() {
        return this.message;
    }

    public String getThemeId() {
        return this.themeId;
    }

    public String getThemeName() {
        return this.themeName;
    }

    public String getWhiteNavText() {
        return this.whiteNavText;
    }

    public void setBgcolor(String str) {
        this.bgcolor = str;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public void setImagerURL(String str) {
        this.imagerURL = str;
    }

    public void setJsonData(String str) {
        this.jsonData = str;
    }

    public void setLastUpdatedAt(String str) {
        this.lastUpdatedAt = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setThemeId(String str) {
        this.themeId = str;
    }

    public void setThemeName(String str) {
        this.themeName = str;
    }

    public void setWhiteNavText(String str) {
        this.whiteNavText = str;
    }
}
