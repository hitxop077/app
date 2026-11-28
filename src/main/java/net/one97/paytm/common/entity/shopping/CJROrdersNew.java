package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.CJRStatusError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrdersNew extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private CJRError mError;

    @SerializedName("next")
    private String mNextUrl;

    @SerializedName("orders")
    private ArrayList<CJROrderList> mOrders;

    @SerializedName("status")
    private CJRStatusError mStatus;

    public void addNewItems(ArrayList<CJROrderList> arrayList) {
        ArrayList<CJROrderList> arrayList2 = this.mOrders;
        if (arrayList2 == null) {
            this.mOrders = arrayList;
            return;
        }
        try {
            if (arrayList2.size() > 0) {
                ArrayList<CJROrderList> arrayList3 = this.mOrders;
                if (arrayList3.get(arrayList3.size() - 1).isFooter()) {
                    ArrayList<CJROrderList> arrayList4 = this.mOrders;
                    arrayList4.remove(arrayList4.size() - 1);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        this.mOrders.addAll(arrayList);
    }

    public CJRError getError() {
        return this.mError;
    }

    public String getNextUrl() {
        return this.mNextUrl;
    }

    public ArrayList<CJROrderList> getOrders() {
        return this.mOrders;
    }

    public CJRStatusError getStatus() {
        return this.mStatus;
    }

    public void setNextUrl(String str) {
        this.mNextUrl = str;
    }
}
