package net.one97.paytm.common.entity.movies.booking;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPrevalidate extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("cartBody")
    private String cartBody;

    public String getCartBody() {
        return this.cartBody;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        CJRPrevalidate cJRPrevalidate = new CJRPrevalidate();
        cJRPrevalidate.setCartBody(str);
        return cJRPrevalidate;
    }

    public void setCartBody(String str) {
        this.cartBody = str;
    }
}
