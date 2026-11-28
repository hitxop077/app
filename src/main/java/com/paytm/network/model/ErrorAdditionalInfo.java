package com.paytm.network.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class ErrorAdditionalInfo implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("confimation")
    private String confirmation;

    @SerializedName("confimation_flag")
    private String mConfirmationFlag;

    public String getConfirmation() {
        return this.confirmation;
    }

    public String getConfirmationFlag() {
        return this.mConfirmationFlag;
    }

    public void setConfirmation(String str) {
        this.confirmation = str;
    }

    public void setConfirmationFlag(String str) {
        this.mConfirmationFlag = str;
    }
}
