package net.one97.paytm.common.entity.movies.foodbeverage;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFoodBeverageSetResponse extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("mFoodBevResponse")
    private String mFoodBevResponse;

    public String getmFoodBevResponse() {
        return this.mFoodBevResponse;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        CJRFoodBeverageSetResponse cJRFoodBeverageSetResponse = new CJRFoodBeverageSetResponse();
        cJRFoodBeverageSetResponse.setmFoodBevResponse(str);
        return cJRFoodBeverageSetResponse;
    }

    public void setmFoodBevResponse(String str) {
        this.mFoodBevResponse = str;
    }
}
