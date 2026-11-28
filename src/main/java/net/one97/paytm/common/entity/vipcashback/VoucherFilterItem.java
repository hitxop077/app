package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class VoucherFilterItem {

    @SerializedName("count")
    private String count;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("fieldValue")
    private String fieldValue;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3927id;
    private boolean isSelected;

    public String getCount() {
        return this.count;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getFieldValue() {
        return this.fieldValue;
    }

    public String getId() {
        return this.f3927id;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setCount(String str) {
        this.count = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setFieldValue(String str) {
        this.fieldValue = str;
    }

    public void setId(String str) {
        this.f3927id = str;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }
}
