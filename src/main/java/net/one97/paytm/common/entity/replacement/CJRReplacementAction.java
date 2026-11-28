package net.one97.paytm.common.entity.replacement;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRReplacementAction implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("isOverlayEnabled")
    private boolean isOverlayEnabled;

    @SerializedName("isSelected")
    private boolean isSelected;

    @SerializedName("label")
    private String mLabel;

    @SerializedName("name")
    private String mName;

    @SerializedName("redirectPG")
    private boolean mRedirectPG;

    @SerializedName("ui_control")
    private String mUiControl;

    @SerializedName("urlParams")
    private CJRReplacementURLParams mUrlParams;

    public String getActionName() {
        return this.mName;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public String getUiControl() {
        return this.mUiControl;
    }

    public CJRReplacementURLParams getUrlParams() {
        return this.mUrlParams;
    }

    public boolean isOverlayEnabled() {
        return this.isOverlayEnabled;
    }

    public boolean isRedirectPG() {
        return this.mRedirectPG;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setOverlayEnabled(boolean z10) {
        this.isOverlayEnabled = z10;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }
}
