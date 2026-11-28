package net.one97.paytm.common.entity.SellerRating;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummarySellarRating extends IJRPaytmDataModel {

    @SerializedName("items")
    private ArrayList<CJROrderSummaryRatingModel> mSellarRatingModel;

    public ArrayList<CJROrderSummaryRatingModel> getSellarRatingModel() {
        return this.mSellarRatingModel;
    }

    public void setSellarRatingModel(ArrayList<CJROrderSummaryRatingModel> arrayList) {
        this.mSellarRatingModel = arrayList;
    }
}
