package net.one97.paytm.common.entity.recharge;

import Ac.RFQ3AA8;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRRechargeProductList extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("mJsonPostpaidString")
    private String mJsonPostpaidString;

    @SerializedName("mJsonPrepaidString")
    private String mJsonPrepaidString;

    @SerializedName("mPostpaidUrlType")
    private String mPostpaidUrlType;

    @SerializedName("mPrepaidUrlType")
    private String mPrepaidUrlType;

    @SerializedName("mProductsBasedonCategory")
    Map<String, ArrayList<CJRRechargeProduct>> mProductsBasedonCategory;

    @SerializedName("operators")
    private ArrayList<CJRRechargeProduct> mRechargeProduct;

    @SerializedName("mServerResponseTime")
    private Long mServerResponseTime;

    @SerializedName("mUrlType")
    private String mUrlType;

    public void filterCircleList() {
        if (this.mRechargeProduct == null) {
            this.mRechargeProduct = new ArrayList<>();
        }
        int size = this.mRechargeProduct.size();
        for (int i10 = 0; i10 < size; i10++) {
            CJRRechargeProduct cJRRechargeProduct = this.mRechargeProduct.get(i10);
            ArrayList<CJRRechargeProduct> productList = cJRRechargeProduct.getConfiguration().getProductList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = productList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                CJRRechargeProduct cJRRechargeProduct2 = productList.get(i11);
                if (cJRRechargeProduct2.getCircle() == null) {
                    cJRRechargeProduct2.setCircle("all");
                }
                ArrayList arrayList = (ArrayList) linkedHashMap.get(cJRRechargeProduct2.getCircle());
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(cJRRechargeProduct2);
                    linkedHashMap.put(cJRRechargeProduct2.getCircle(), arrayList2);
                } else {
                    arrayList.add(cJRRechargeProduct2);
                    linkedHashMap.put(cJRRechargeProduct2.getCircle(), arrayList);
                }
            }
            ArrayList<CJRCircle> arrayList3 = new ArrayList<>();
            for (String str : linkedHashMap.keySet()) {
                CJRCircle cJRCircle = new CJRCircle();
                cJRCircle.setName(str);
                cJRCircle.setCongigList((ArrayList) linkedHashMap.get(str));
                arrayList3.add(cJRCircle);
            }
            cJRRechargeProduct.setCircles(arrayList3);
        }
    }

    public void filterOperatorList() {
        if (this.mRechargeProduct == null) {
            this.mRechargeProduct = new ArrayList<>();
        }
        int size = this.mRechargeProduct.size();
        this.mProductsBasedonCategory = new LinkedHashMap();
        for (int i10 = 0; i10 < size; i10++) {
            CJRRechargeProduct cJRRechargeProduct = this.mRechargeProduct.get(i10);
            String productType = cJRRechargeProduct.getProductType();
            if (!TextUtils.isEmpty(productType)) {
                String strTrim = productType.split(RFQ3AA8.GTM_CONSTANTS_SEPERATER)[0];
                if (strTrim != null) {
                    strTrim = strTrim.toLowerCase().trim();
                }
                ArrayList<CJRRechargeProduct> arrayList = this.mProductsBasedonCategory.get(strTrim);
                if (arrayList == null) {
                    ArrayList<CJRRechargeProduct> arrayList2 = new ArrayList<>();
                    arrayList2.add(cJRRechargeProduct);
                    this.mProductsBasedonCategory.put(strTrim, arrayList2);
                } else {
                    arrayList.add(cJRRechargeProduct);
                    this.mProductsBasedonCategory.put(strTrim, arrayList);
                }
            }
        }
    }

    public String getJsonPostpaidString() {
        return this.mJsonPostpaidString;
    }

    public String getJsonPrepaidString() {
        return this.mJsonPrepaidString;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public ArrayList<CJRRechargeProduct> getRechargeProduct() {
        if (this.mRechargeProduct == null) {
            this.mRechargeProduct = new ArrayList<>();
        }
        return this.mRechargeProduct;
    }

    public Long getServerResponseTime() {
        return this.mServerResponseTime;
    }

    public String getUrlType() {
        return this.mUrlType;
    }

    public String getmPrepaidUrlType() {
        return this.mPrepaidUrlType;
    }

    public void setJsonPostpaidString(String str) {
        this.mJsonPostpaidString = str;
    }

    public void setJsonPrepaidString(String str) {
        this.mJsonPrepaidString = str;
    }

    public void setRechargeProduct(ArrayList<CJRRechargeProduct> arrayList) {
        this.mRechargeProduct = arrayList;
    }

    public void setServerResponseTime(Long l10) {
        this.mServerResponseTime = l10;
    }

    public void setUrlType(String str) {
        this.mUrlType = str;
    }

    public void setmPostpaidUrlType(String str) {
        this.mPostpaidUrlType = str;
    }

    public void setmPrepaidUrlType(String str) {
        this.mPrepaidUrlType = str;
    }
}
