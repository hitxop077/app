package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRNewErrorStatus implements Serializable {

    @SerializedName("message")
    private CJRNewMessageFormat message;

    @SerializedName("result")
    private String result;

    public CJRNewMessageFormat getMessage() {
        return this.message;
    }

    public String getResult() {
        return this.result;
    }
}
