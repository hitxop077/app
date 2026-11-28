package net.one97.storefront.modal.sfcommon;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import net.one97.storefront.BR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CJRStoreInfo extends androidx.databinding.MY3jR implements Serializable {

    @SerializedName("about")
    String about;

    @SerializedName("address")
    String address;

    @SerializedName("city")
    String city;

    @SerializedName(p497q7.SFMiYa.CONTACT_MSG)
    String contact;

    @SerializedName("coverPic")
    String coverPic;

    @SerializedName("distance")
    String distance;

    @SerializedName("district")
    String district;

    @SerializedName("isFollowing")
    boolean isFollowing;

    @SerializedName("logo")
    String logo;

    @SerializedName("logoUrl")
    String logoUrl;

    @SerializedName("name")
    String name;

    @SerializedName("numberOfFollowers")
    Integer numberOfFollowers;

    @SerializedName("openingTime")
    String openingTime;

    @SerializedName("see_all_stores")
    String seeAllStores;

    @SerializedName("state")
    String state;

    @SerializedName("type")
    String type;

    @SerializedName("wkdayCloseTime")
    String wkdayCloseTime;

    @SerializedName("wkdayOpenTime")
    String wkdayOpenTime;

    @SerializedName("wkendOpenTime")
    String wkendOpenTime;

    @SerializedName("wkendcloseTime")
    String wkendcloseTime;

    public String getAbout() {
        return this.about;
    }

    public String getAddress() {
        return this.address;
    }

    public String getCity() {
        return this.city;
    }

    public String getContact() {
        return this.contact;
    }

    public String getCoverPic() {
        return this.coverPic;
    }

    public String getDistance() {
        return this.distance;
    }

    public String getDistrict() {
        return this.district;
    }

    public String getLogoUrl() {
        return TextUtils.isEmpty(this.logoUrl) ? this.logo : this.logoUrl;
    }

    public String getName() {
        return this.name;
    }

    public Integer getNumberOfFollowers() {
        return this.numberOfFollowers;
    }

    public String getOpeningTime() {
        return this.openingTime;
    }

    public String getSeeAllStores() {
        return this.seeAllStores;
    }

    public String getState() {
        return this.state;
    }

    public String getType() {
        return this.type;
    }

    public String getWkdayCloseTime() {
        return this.wkdayCloseTime;
    }

    public String getWkdayOpenTime() {
        return this.wkdayOpenTime;
    }

    public String getWkendOpenTime() {
        return this.wkendOpenTime;
    }

    public String getWkendcloseTime() {
        return this.wkendcloseTime;
    }

    public boolean isFollowing() {
        return this.isFollowing;
    }

    public void setAbout(String str) {
        this.about = str;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setContact(String str) {
        this.contact = str;
    }

    public void setCoverPic(String str) {
        this.coverPic = str;
    }

    public void setDistance(String str) {
        this.distance = str;
    }

    public void setDistrict(String str) {
        this.district = str;
    }

    public void setFollowing(boolean z10) {
        this.isFollowing = z10;
        notifyPropertyChanged(BR.following);
    }

    public void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNumberOfFollowers(Integer num) {
        this.numberOfFollowers = num;
    }

    public void setOpeningTime(String str) {
        this.openingTime = str;
    }

    public void setSeeAllStores(String str) {
        this.seeAllStores = str;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWkdayCloseTime(String str) {
        this.wkdayCloseTime = str;
    }

    public void setWkdayOpenTime(String str) {
        this.wkdayOpenTime = str;
    }

    public void setWkendOpenTime(String str) {
        this.wkendOpenTime = str;
    }

    public void setWkendcloseTime(String str) {
        this.wkendcloseTime = str;
    }
}
