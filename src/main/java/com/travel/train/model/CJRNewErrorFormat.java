package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRNewErrorFormat implements Serializable {

    @SerializedName("code")
    private Integer code;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String error;

    @SerializedName("internal_code")
    private Integer internalCode;

    @SerializedName("requestid")
    private String requestid;

    @SerializedName("status")
    private CJRNewErrorStatus status;

    public Integer getCode() {
        return this.code;
    }

    public String getError() {
        return this.error;
    }

    public Integer getInternalCode() {
        return this.internalCode;
    }

    public String getRequestid() {
        return this.requestid;
    }

    public CJRNewErrorStatus getStatus() {
        return this.status;
    }
}
