package com.paytm.network.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class CJRStatusError implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("code")
    private int mCode;

    @SerializedName("message")
    private CJRError mMessage;

    @SerializedName("result")
    private String mResult;

    public int getmCode() {
        return this.mCode;
    }

    public CJRError getmMessage() {
        return this.mMessage;
    }

    public String getmResult() {
        return this.mResult;
    }
}
