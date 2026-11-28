package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ViewTab implements Serializable {

    @SerializedName(Item.KEY_CTA_BG_COLOR)
    private String bgColor;

    @SerializedName(Item.KEY_CTA_BORDER_COLOR)
    private String borderColor;

    @SerializedName("image_url")
    private String imageUrl;

    @SerializedName("label")
    private String label;

    @SerializedName("position")
    private String position;

    @SerializedName("tab_texts")
    private ArrayList<String> tabTexts;

    @SerializedName("text_colour")
    private String textColour;

    @SerializedName("type")
    private String type;

    @SerializedName("url")
    private String url;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ViewTab viewTab = (ViewTab) obj;
            if (Objects.equals(this.label, viewTab.label) && Objects.equals(this.url, viewTab.url) && Objects.equals(this.textColour, viewTab.textColour) && Objects.equals(this.imageUrl, viewTab.imageUrl) && Objects.equals(this.bgColor, viewTab.bgColor) && Objects.equals(this.borderColor, viewTab.borderColor) && Objects.equals(this.type, viewTab.type) && Objects.equals(this.position, viewTab.position)) {
                ArrayList<String> arrayList = this.tabTexts;
                if (arrayList.equals(arrayList)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getBorderColor() {
        return this.borderColor;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getLabel() {
        return this.label;
    }

    public String getPosition() {
        return this.position;
    }

    public ArrayList<String> getTabTexts() {
        return this.tabTexts;
    }

    public String getTextColour() {
        return this.textColour;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(this.label, this.url, this.textColour, this.imageUrl, this.bgColor, this.borderColor, this.type, this.position, this.tabTexts);
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBorderColor(String str) {
        this.borderColor = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setPosition(String str) {
        this.position = str;
    }

    public void setTabTexts(ArrayList<String> arrayList) {
        this.tabTexts = arrayList;
    }

    public void setTextColour(String str) {
        this.textColour = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
