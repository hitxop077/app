package net.one97.paytm.recharge.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class ContactItemModel implements IJRDataModel {

    @SerializedName("mIsHeading")
    private boolean mIsHeading;

    @SerializedName("mName")
    private String mName;

    @SerializedName("mPhnNo")
    private String mPhnNo;

    @SerializedName("mPhotoUri")
    private String mPhotoUri;

    public ContactItemModel(String str, String str2, String str3, boolean z10) {
        this.mName = str;
        this.mPhnNo = str2;
        this.mPhotoUri = str3;
        this.mIsHeading = z10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ContactItemModel)) {
            return false;
        }
        ContactItemModel contactItemModel = (ContactItemModel) obj;
        if (TextUtils.isEmpty(this.mName) || TextUtils.isEmpty(this.mPhnNo)) {
            return !TextUtils.isEmpty(this.mPhnNo) ? this.mPhnNo.equalsIgnoreCase(contactItemModel.mPhnNo) : super.equals(contactItemModel);
        }
        return this.mName.equalsIgnoreCase(contactItemModel.mName) && this.mPhnNo.equalsIgnoreCase(contactItemModel.mPhnNo);
    }

    public String getName() {
        return this.mName;
    }

    public String getPhnNo() {
        return this.mPhnNo;
    }

    public String getPhotoUri() {
        return this.mPhotoUri;
    }

    public int hashCode() {
        return !TextUtils.isEmpty(this.mPhnNo) ? this.mPhnNo.hashCode() : super.hashCode();
    }

    public boolean ismIsHeading() {
        return this.mIsHeading;
    }

    public void setmIsHeading(boolean z10) {
        this.mIsHeading = z10;
    }

    public void setmName(String str) {
        this.mName = str;
    }

    public void setmPhnNo(String str) {
        this.mPhnNo = str;
    }

    public void setmPhotoUri(String str) {
        this.mPhotoUri = str;
    }

    public String toString() {
        String str = this.mName;
        return str != null ? str : "";
    }
}
