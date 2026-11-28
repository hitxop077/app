package net.one97.paytm.common.entity.shopping;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.CJRStatusError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRRechargeOrderList extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private CJRError mError;

    @SerializedName("next")
    private String mNextUrl;

    @SerializedName("orders")
    private ArrayList<CJROrderList> mOrderList;

    @SerializedName("status")
    private CJRStatusError mStatus;

    @SerializedName("pageType")
    private String pageType = "";

    public void addNewItems(ArrayList<CJROrderList> arrayList) {
        ArrayList<CJROrderList> arrayList2 = this.mOrderList;
        if (arrayList2 == null) {
            this.mOrderList = arrayList;
            return;
        }
        try {
            if (arrayList2.size() > 0) {
                ArrayList<CJROrderList> arrayList3 = this.mOrderList;
                if (arrayList3.get(arrayList3.size() - 1).isFooter()) {
                    ArrayList<CJROrderList> arrayList4 = this.mOrderList;
                    arrayList4.remove(arrayList4.size() - 1);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        this.mOrderList.addAll(arrayList);
    }

    public CJRError getError() {
        return this.mError;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public String getNextUrl() {
        return this.mNextUrl;
    }

    public ArrayList<CJROrderList> getOrderList() {
        return this.mOrderList;
    }

    public String getPageType() {
        return this.pageType;
    }

    public CJRStatusError getStatus() {
        return this.mStatus;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        CJRRechargeOrderList cJRRechargeOrderList = (CJRRechargeOrderList) gson.fromJson(str, CJRRechargeOrderList.class);
        cJRRechargeOrderList.pageType = this.pageType;
        return cJRRechargeOrderList;
    }

    public void setNextUrl(String str) {
        this.mNextUrl = str;
    }

    public void setOrderList(ArrayList<CJROrderList> arrayList) {
        this.mOrderList = arrayList;
    }

    public void setPageType(String str) {
        this.pageType = str;
    }
}
