package net.one97.paytm.recharge.model.metro;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRMetroQRFrequentOrderList extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("orders")
    private List<CJRMetroQRFrequentOrder> mOrderList = new ArrayList();

    public List<CJRMetroQRFrequentOrder> getmOrderList() {
        return this.mOrderList;
    }

    public void setmOrderList(List<CJRMetroQRFrequentOrder> list) {
        this.mOrderList = list;
    }
}
