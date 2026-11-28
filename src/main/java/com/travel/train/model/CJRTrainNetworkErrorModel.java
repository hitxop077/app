package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainNetworkErrorModel {

    @SerializedName("mCustomError")
    private NetworkCustomError mCustomError;

    @SerializedName("mDataModel")
    private IJRPaytmDataModel mDataModel;

    @SerializedName("mErrorMessage")
    private String mErrorMessage;

    @SerializedName("mErrorTitle")
    private String mErrorTitle;

    @SerializedName("mStatusCode")
    private int mStatusCode;

    public NetworkCustomError getmCustomError() {
        return this.mCustomError;
    }

    public IJRPaytmDataModel getmDataModel() {
        return this.mDataModel;
    }

    public String getmErrorMessage() {
        return this.mErrorMessage;
    }

    public String getmErrorTitle() {
        return this.mErrorTitle;
    }

    public int getmStatusCode() {
        return this.mStatusCode;
    }

    public void setmCustomError(NetworkCustomError networkCustomError) {
        this.mCustomError = networkCustomError;
    }

    public void setmDataModel(IJRPaytmDataModel iJRPaytmDataModel) {
        this.mDataModel = iJRPaytmDataModel;
    }

    public void setmErrorMessage(String str) {
        this.mErrorMessage = str;
    }

    public void setmErrorTitle(String str) {
        this.mErrorTitle = str;
    }

    public void setmStatusCode(int i10) {
        this.mStatusCode = i10;
    }
}
