package net.one97.paytm.common.entity.prime.verifyprime.digitalcataloge;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PrimeDigitalCataloge extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(SFMiYa.UTILITY_KEY_PRODUCTS)
    private ArrayList<Products> products;

    public ArrayList<Products> getProducts() {
        return this.products;
    }
}
