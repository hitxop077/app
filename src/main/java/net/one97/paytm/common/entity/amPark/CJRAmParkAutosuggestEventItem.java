package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAmParkAutosuggestEventItem implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("category")
    private String category;

    @SerializedName("city")
    private String city;

    @SerializedName("id")
    private String parkId;

    @SerializedName("name")
    private String parkName;

    @SerializedName("provider_id")
    private String providerId;

    @SerializedName("type")
    private int type = 1;

    public String getCategory() {
        return this.category;
    }

    public String getCity() {
        return this.city;
    }

    public String getParkId() {
        return this.parkId;
    }

    public String getParkName() {
        return this.parkName;
    }

    public String getProviderId() {
        return this.providerId;
    }

    public int getType() {
        return this.type;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setParkId(String str) {
        this.parkId = str;
    }

    public void setParkName(String str) {
        this.parkName = str;
    }

    public void setProviderId(String str) {
        this.providerId = str;
    }

    public void setType(int i10) {
        this.type = i10;
    }
}
