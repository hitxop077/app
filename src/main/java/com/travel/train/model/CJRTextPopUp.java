package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/travel/train/model/CJRTextPopUp;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "optionsList", "", "Lcom/travel/train/model/CJROptions;", "getOptionsList", "()Ljava/util/List;", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRTextPopUp extends IJRPaytmDataModel {

    @SerializedName("options")
    private final List<CJROptions> optionsList;

    public final List<CJROptions> getOptionsList() {
        return this.optionsList;
    }
}
