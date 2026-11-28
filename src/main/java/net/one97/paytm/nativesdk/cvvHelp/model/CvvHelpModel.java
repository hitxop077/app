package net.one97.paytm.nativesdk.cvvHelp.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CvvHelpModel extends BaseDataModel {

    @SerializedName("amexCard")
    private Boolean amexCard;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName("title")
    private String title;

    public CvvHelpModel(String str, String str2, Boolean bool) {
        this.title = str;
        this.description = str2;
        this.amexCard = bool;
    }

    public Boolean getAmexCard() {
        return this.amexCard;
    }

    public String getDescription() {
        return this.description;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAmexCard(Boolean bool) {
        this.amexCard = bool;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
