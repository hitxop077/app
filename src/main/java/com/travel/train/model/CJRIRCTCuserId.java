package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRIRCTCuserId extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("can_proceed")
    private boolean canProceed = true;

    @SerializedName("errorMessage")
    private String errorMessage;

    @SerializedName("forgot_password")
    private String forgotPassword;

    @SerializedName("isChecked")
    private boolean isChecked;

    @SerializedName("default")
    private boolean isDefault;

    @SerializedName("display_time")
    private String mDisplayTime;

    @SerializedName("user_id")
    private String mUserId;

    @SerializedName("monthly_booking_text")
    private CJRMonthlyBookingText monthlyBookingText;

    @SerializedName("monthly_count")
    private CJRMonthlyCount monthlyCount;

    public boolean getCanProceed() {
        return this.canProceed;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getForgotPassword() {
        return this.forgotPassword;
    }

    public CJRMonthlyBookingText getMonthlyBookingText() {
        return this.monthlyBookingText;
    }

    public CJRMonthlyCount getMonthlyCount() {
        return this.monthlyCount;
    }

    public String getmDisplayTime() {
        return this.mDisplayTime;
    }

    public String getmUserId() {
        return this.mUserId;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public boolean isDefault() {
        return this.isDefault;
    }

    public void setChecked(boolean z10) {
        this.isChecked = z10;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }
}
