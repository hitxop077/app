package net.one97.paytm.common.entity.recharge;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRInputFields implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("hide")
    private String hide;

    @SerializedName("isAlphanumeric")
    private String mAlphaNumeric;

    @SerializedName("config_key")
    private String mConfigKey;

    @SerializedName(SFMiYa.DATE_FORMAT)
    private String mDateFormat;

    @SerializedName(SFMiYa.DISPLAY_TITLE)
    private String mDisplayTitle;

    @SerializedName("mandatory")
    private boolean mIsMandatory;

    @SerializedName(SFMiYa.MAX_DATE)
    private String mMaxDate;

    @SerializedName(SFMiYa.MIN_DATE)
    private String mMinDate;

    @SerializedName("regex")
    private String mRegex;

    @SerializedName("show_phonebook")
    private String mShowContactPicker;

    @SerializedName("sub_title")
    private String mSubTitle;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("type")
    private String mType;

    public String getAlphaNumeric() {
        return this.mAlphaNumeric;
    }

    public String getConfigKey() {
        return this.mConfigKey;
    }

    public String getDateFormat() {
        return this.mDateFormat;
    }

    public String getDisplayTitle() {
        return this.mDisplayTitle;
    }

    public boolean getHidden() {
        return !TextUtils.isEmpty(this.hide) && this.hide.equalsIgnoreCase("TRUE");
    }

    public String getMaxDate() {
        return this.mMaxDate;
    }

    public String getMinDate() {
        return this.mMinDate;
    }

    public String getRegex() {
        return this.mRegex;
    }

    public String getSubTitle() {
        return this.mSubTitle;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getType() {
        return this.mType;
    }

    public boolean isIsMandatory() {
        return this.mIsMandatory;
    }

    public boolean isShowContactPicker() {
        try {
            return !TextUtils.isEmpty(this.mShowContactPicker) && this.mShowContactPicker.equalsIgnoreCase("1");
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
            return false;
        }
    }

    public boolean ismIsMandatory() {
        return this.mIsMandatory;
    }

    public void setHide(String str) {
        this.hide = str;
    }
}
