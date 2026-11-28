package net.one97.paytm.common.entity.prime.verifyprime.primepromocode;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PrimePromoCode extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("codes")
    private ArrayList<Codes> codes;

    public ArrayList<Codes> getCodes() {
        return this.codes;
    }
}
