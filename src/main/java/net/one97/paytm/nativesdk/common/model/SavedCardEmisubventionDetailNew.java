package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedCardEmisubventionDetailNew extends BaseDataModel {

    @SerializedName("emiExist")
    private Boolean emiExist;

    @SerializedName("emiType")
    private String emiType;

    @SerializedName("lowestEmiAvailable")
    private double lowestEmiAvailable;

    @SerializedName("subventionType")
    private String subventionType;

    public Boolean getEmiExist() {
        return this.emiExist;
    }

    public String getEmiType() {
        return this.emiType;
    }

    public double getLowestEmiAvailable() {
        return this.lowestEmiAvailable;
    }

    public String getSubventionType() {
        return this.subventionType;
    }

    public void setEmiExist(Boolean bool) {
        this.emiExist = bool;
    }

    public void setEmiType(String str) {
        this.emiType = str;
    }

    public void setLowestEmiAvailable(double d10) {
        this.lowestEmiAvailable = d10;
    }

    public void setSubventionType(String str) {
        this.subventionType = str;
    }
}
