package net.one97.storefront.modal.grid;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRSortingKeys implements Serializable {
    private static final long serialVersionUID = 1;
    private boolean isSelected;

    @SerializedName("default")
    private String mDefault;

    @SerializedName("name")
    private String mName;

    @SerializedName("urlParams")
    private String mUrlParams;

    public String getDefault() {
        return this.mDefault;
    }

    public String getName() {
        return this.mName;
    }

    public String getUrlParams() {
        return this.mUrlParams;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setDefault(String str) {
        this.mDefault = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setUrlParams(String str) {
        this.mUrlParams = str;
    }
}
