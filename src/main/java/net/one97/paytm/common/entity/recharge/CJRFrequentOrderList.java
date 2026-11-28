package net.one97.paytm.common.entity.recharge;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFrequentOrderList extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("orders")
    private List<CJRFrequentOrder> mOrderList = new ArrayList();

    @SerializedName("TAG_PAY_TYPE_PREPAID")
    public final String TAG_PAY_TYPE_PREPAID = "prepaid";

    @SerializedName("TAG_PAY_TYPE_POSTPAID")
    public final String TAG_PAY_TYPE_POSTPAID = "postpaid";

    @SerializedName("TAG_SERVICE_MOBILE")
    public final String TAG_SERVICE_MOBILE = "mobile";

    @SerializedName("TAG_SERVICE_DTH")
    public final String TAG_SERVICE_DTH = "DTH";

    @SerializedName("TAG_SERVICE_DATACARD")
    public final String TAG_SERVICE_DATACARD = "DataCard";

    @SerializedName("TAG_SERVICE_LANDLINE")
    public final String TAG_SERVICE_LANDLINE = SFMiYa.LANDLINE_TYPE;

    @SerializedName("TAG_SERVICE_ELECTRICITY")
    public final String TAG_SERVICE_ELECTRICITY = "Electricity";

    @SerializedName("TAG_SERVICE_GAS")
    public final String TAG_SERVICE_GAS = "Gas";

    @SerializedName("TAG_SERVICE_METRO")
    public final String TAG_SERVICE_METRO = "Metro";

    public void clear() {
        List<CJRFrequentOrder> list = this.mOrderList;
        if (list != null) {
            list.clear();
        }
    }

    public ArrayList<CJRFrequentOrder> getDTHOrders(String str) {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null) {
                String service = cJRFrequentOrder.getService();
                if (!TextUtils.isEmpty(service) && (str.toLowerCase().equalsIgnoreCase(service.toLowerCase()) || str.toLowerCase().contains(service.toLowerCase()))) {
                    arrayList.add(cJRFrequentOrder);
                }
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getDatacardOrdres(String str) {
        if (TextUtils.isEmpty(str)) {
            return getDatacardOrdres();
        }
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null) {
                cJRFrequentOrder.getPayType();
                String service = cJRFrequentOrder.getService();
                if (!TextUtils.isEmpty(service) && (str.toLowerCase().equalsIgnoreCase(service.toLowerCase()) || str.toLowerCase().contains(service.toLowerCase()))) {
                    arrayList.add(cJRFrequentOrder);
                }
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getMobileOrders(String str) {
        if (TextUtils.isEmpty(str)) {
            return getMobileOrdres();
        }
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null) {
                cJRFrequentOrder.getPayType();
                String service = cJRFrequentOrder.getService();
                if (!TextUtils.isEmpty(service) && (str.toLowerCase().equalsIgnoreCase(service.toLowerCase()) || str.toLowerCase().contains(service.toLowerCase()))) {
                    arrayList.add(cJRFrequentOrder);
                }
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getMobileOrdres() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null) {
                String payType = cJRFrequentOrder.getPayType();
                String service = cJRFrequentOrder.getService();
                if (cJRFrequentOrder.getFrequentOrderProduct() != null && (payType.equalsIgnoreCase("prepaid") || payType.equalsIgnoreCase("postpaid"))) {
                    if (service.equalsIgnoreCase("mobile")) {
                        arrayList.add(cJRFrequentOrder);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public List<CJRFrequentOrder> getOrderList() {
        return this.mOrderList;
    }

    public ArrayList<CJRFrequentOrder> getPostpaidDTHOrders() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType() != null && cJRFrequentOrder.getService() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("postpaid") && cJRFrequentOrder.getService().equalsIgnoreCase("DTH")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPostpaidDatacardOrders() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType() != null && cJRFrequentOrder.getService() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("postpaid") && cJRFrequentOrder.getService().equalsIgnoreCase("DataCard")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPostpaidElectricityOrders() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("postpaid") && cJRFrequentOrder.getService().equalsIgnoreCase("Electricity")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPostpaidGasOrders() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("postpaid") && cJRFrequentOrder.getService().equalsIgnoreCase("Gas")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPostpaidLandlineOrders() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("postpaid") && cJRFrequentOrder.getService().equalsIgnoreCase(SFMiYa.LANDLINE_TYPE)) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPostpaidMobileOrders() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType() != null && cJRFrequentOrder.getService() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("postpaid") && cJRFrequentOrder.getService().equalsIgnoreCase("mobile")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPrepaidDTHOrdres() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType() != null && cJRFrequentOrder.getService() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("prepaid") && cJRFrequentOrder.getService().equalsIgnoreCase("DTH")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPrepaidDatacardOrdres() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType() != null && cJRFrequentOrder.getService() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("prepaid") && cJRFrequentOrder.getService().equalsIgnoreCase("DataCard")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPrepaidElectricityOrdres() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("prepaid") && cJRFrequentOrder.getService().equalsIgnoreCase("Electricity")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPrepaidGasOrdres() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("prepaid") && cJRFrequentOrder.getService().equalsIgnoreCase("Gas")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPrepaidLandlineOrdres() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("prepaid") && cJRFrequentOrder.getService().equalsIgnoreCase(SFMiYa.LANDLINE_TYPE)) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPrepaidMetroCardOrders() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("prepaid") && cJRFrequentOrder.getService().equalsIgnoreCase("Metro")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public ArrayList<CJRFrequentOrder> getPrepaidMobileOrdres() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType().equalsIgnoreCase("prepaid") && cJRFrequentOrder.getService().equalsIgnoreCase("mobile")) {
                arrayList.add(cJRFrequentOrder);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        try {
            CJRFrequentOrder[] cJRFrequentOrderArr = (CJRFrequentOrder[]) gson.fromJson(str, CJRFrequentOrder[].class);
            if (cJRFrequentOrderArr != null) {
                setOrderList(new ArrayList(Arrays.asList(cJRFrequentOrderArr)));
                return this;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return super.parseResponse(str, gson);
    }

    public void setOrderList(List<CJRFrequentOrder> list) {
        this.mOrderList = list;
    }

    public ArrayList<CJRFrequentOrder> getDatacardOrdres() {
        ArrayList<CJRFrequentOrder> arrayList = new ArrayList<>();
        for (CJRFrequentOrder cJRFrequentOrder : this.mOrderList) {
            if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getPayType() != null && cJRFrequentOrder.getService() != null) {
                String payType = cJRFrequentOrder.getPayType();
                String service = cJRFrequentOrder.getService();
                if (payType.equalsIgnoreCase("prepaid") || payType.equalsIgnoreCase("postpaid")) {
                    if (service.equalsIgnoreCase("DataCard")) {
                        arrayList.add(cJRFrequentOrder);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }
}
