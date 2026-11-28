package net.one97.paytm.common.entity;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFilterValue implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("isToggleChecked")
    private boolean isToggleChecked;

    @SerializedName("max")
    private double mAbsoluteMax;

    @SerializedName("min")
    private double mAbsoluteMin;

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

    @SerializedName("mSelectedMax")
    private int mSelectedMax;

    @SerializedName("mSelectedMin")
    private int mSelectedMin;

    @SerializedName("url")
    private String mUrl;

    @SerializedName("product_id")
    private String productId;

    public boolean equals(Object obj) {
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

    public boolean isApplied() {
        return this.mIsApplied;
    }

    public boolean isChecked() {
        return this.mIsApplied;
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

    public void setLabel(String str) {
        this.mLabel = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setSelectedMax(int i10) {
        this.mSelectedMax = i10;
    }

    public void setSelectedMin(int i10) {
        this.mSelectedMin = i10;
    }
}
