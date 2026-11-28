package net.one97.storefront.modal.grid;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Objects;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRFilterValue implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("image")
    private String image;
    private boolean isToggleChecked;

    @SerializedName("max")
    private double mAbsoluteMax = -1.0d;

    @SerializedName("min")
    private double mAbsoluteMin = -1.0d;

    @SerializedName("color_code")
    public String mColorCode;

    @SerializedName("count")
    private String mCount;

    @SerializedName("filter_value_prefix")
    private String mFilterValuePrefix;

    @SerializedName("filter_value_suffix")
    private String mFilterValueSufix;

    @SerializedName("id")
    private String mID;

    @SerializedName(RFQ3AA8.GTM_KEY_PDP_OFFER_APPLIED)
    private boolean mIsApplied;

    @SerializedName("exist")
    private boolean mIsExist;

    @SerializedName("label")
    private String mLabel;

    @SerializedName("name")
    private String mName;
    private int mSelectedMax;
    private int mSelectedMin;

    @SerializedName("url")
    private String mUrl;

    @SerializedName(SFMiYa.TAB_POPULAR)
    private boolean popular;

    @SerializedName("product_id")
    private String productId;

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        try {
            return this.mName.equalsIgnoreCase(((CJRFilterValue) obj).mName);
        } catch (Exception unused) {
            return false;
        }
    }

    public int getAbsoluteMax() {
        return (int) this.mAbsoluteMax;
    }

    public int getAbsoluteMin() {
        return (int) this.mAbsoluteMin;
    }

    public String getCount() {
        return this.mCount;
    }

    public String getFilterValuePrefix() {
        return this.mFilterValuePrefix;
    }

    public String getFilterValueSufix() {
        return this.mFilterValueSufix;
    }

    public String getID() {
        return this.mID;
    }

    public String getImage() {
        return this.image;
    }

    public boolean getIsExist() {
        return this.mIsExist;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public String getName() {
        return this.mName;
    }

    public String getProductId() {
        return this.productId;
    }

    public int getSelectedMax() {
        return this.mSelectedMax;
    }

    public int getSelectedMin() {
        return this.mSelectedMin;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public String getmColorCode() {
        return this.mColorCode;
    }

    public int hashCode() {
        return Objects.hash(this.mName, this.mID, this.mCount, Double.valueOf(this.mAbsoluteMax), Double.valueOf(this.mAbsoluteMin), this.mFilterValuePrefix, this.mFilterValueSufix, this.productId, Boolean.valueOf(this.mIsExist), Boolean.valueOf(this.mIsApplied), this.mUrl, this.mLabel, this.mColorCode, Boolean.valueOf(this.popular), Integer.valueOf(this.mSelectedMin), Integer.valueOf(this.mSelectedMax), Boolean.valueOf(this.isToggleChecked));
    }

    public boolean isChecked() {
        return this.mIsApplied;
    }

    public boolean isPopular() {
        return this.popular;
    }

    public void setAbsoluteMax(int i10) {
        this.mAbsoluteMax = i10;
    }

    public void setAbsoluteMin(int i10) {
        this.mAbsoluteMin = i10;
    }

    public void setChecked(boolean z10) {
        this.mIsApplied = z10;
    }

    public void setID(String str) {
        this.mID = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setLabel(String str) {
        this.mLabel = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setPopular(boolean z10) {
        this.popular = z10;
    }

    public void setSelectedMax(int i10) {
        this.mSelectedMax = i10;
    }

    public void setSelectedMin(int i10) {
        this.mSelectedMin = i10;
    }

    public void setmColorCode(String str) {
        this.mColorCode = str;
    }
}
