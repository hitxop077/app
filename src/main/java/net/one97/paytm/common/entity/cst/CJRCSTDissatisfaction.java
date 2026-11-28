package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTDissatisfaction extends IJRPaytmDataModel {

    @SerializedName("reasons")
    @Expose
    private ArrayList<CJRCSTDissatisfactionReasons> reasons;

    public ArrayList<CJRCSTDissatisfactionReasons> getReasons() {
        return this.reasons;
    }

    public void setReasons(ArrayList<CJRCSTDissatisfactionReasons> arrayList) {
        this.reasons = arrayList;
    }
}
