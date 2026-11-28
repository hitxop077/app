package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/travel/train/model/CJRTrainTypeConfig;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "textPopUp", "Lcom/travel/train/model/CJRTextPopUp;", "getTextPopUp", "()Lcom/travel/train/model/CJRTextPopUp;", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRTrainTypeConfig extends IJRPaytmDataModel {

    @SerializedName("text_popup")
    private final CJRTextPopUp textPopUp;

    public final CJRTextPopUp getTextPopUp() {
        return this.textPopUp;
    }
}
