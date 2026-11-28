package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRMonthlyBookingText extends IJRPaytmDataModel {

    @SerializedName("color")
    private String color;

    @SerializedName("text")
    private String text;

    public String getColor() {
        return this.color;
    }

    public String getText() {
        return this.text;
    }
}
