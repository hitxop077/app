package net.one97.paytm.recharge.model.rechargeutility;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRBrowsePlanProductList extends IJRPaytmDataModel implements Serializable {

    @SerializedName("addon_benefit")
    private ArrayList<String> addOnsList;

    @SerializedName("addon_benefit_v2")
    private ArrayList<AddOnBenefit> addOnsListV2;

    @SerializedName("amount_plan_desc")
    private String amountPlanDescription;

    @SerializedName("catalogProductId")
    private long catalogProductId;

    @SerializedName("category_name")
    private String categoryName;

    @SerializedName(SFMiYa.KEY_CIRCLE)
    private String circle;

    @SerializedName("data")
    private String data;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName("disclaimer")
    private String disclaimer;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("isFromPlanResponse")
    private boolean isFromPlanResponse = true;

    @SerializedName("marchentId")
    private long marchentId;

    @SerializedName("name")
    private String name;

    @SerializedName("operator")
    private String operator;

    @SerializedName(SFMiYa.PAYTYPE_KEY_INSURANCE)
    private String paytype;

    @SerializedName("planCategoryDisplayName")
    private String planCategoryDisplayName;

    @SerializedName("categoryId")
    private long planCategoryId;

    @SerializedName("plan_tag")
    private String planTag;

    @SerializedName("planValidationError")
    private String planValidationError;

    @SerializedName("price")
    private Double price;

    @SerializedName(SFMiYa.FAV_PRODUCT_ID)
    private long productId;

    @SerializedName("producttype")
    private String producttype;

    @SerializedName("service")
    private String service;

    @SerializedName("sms")
    private String sms;

    @SerializedName("subCategoryMap")
    private HashMap<String, String> subCategoryMap;

    @SerializedName("talktime")
    private String talktime;

    @SerializedName("title")
    private String title;

    @SerializedName("validity")
    private String validity;

    /* JADX INFO: compiled from: Obfuscated */
    public class AddOnBenefit extends IJRPaytmDataModel {

        @SerializedName("desc")
        private String description;

        @SerializedName(SDKConstants.ICON_URL)
        private String icon;

        @SerializedName("title")
        private String title;

        public AddOnBenefit(String str, String str2, String str3) {
            this.title = str;
            this.description = str2;
            this.icon = str3;
        }

        public String getDescription() {
            return this.description;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getTitle() {
            return this.title;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String toString() {
            return "AddOnBenefit{icon=" + this.icon + ", title=" + this.title + ", description=" + this.description + '}';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ExtnAttrs {

        @SerializedName("conv_fee")
        private Integer convFee;

        public ExtnAttrs() {
        }

        public Integer getConvFee() {
            return this.convFee;
        }

        public void setConvFee(Integer num) {
            this.convFee = num;
        }
    }

    public ArrayList<String> getAddOnsList() {
        return this.addOnsList;
    }

    public ArrayList<AddOnBenefit> getAddOnsListV2() {
        return this.addOnsListV2;
    }

    public String getAmountPlanDescription() {
        return this.amountPlanDescription;
    }

    public long getCatalogProductId() {
        return this.catalogProductId;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public String getCircle() {
        return this.circle;
    }

    public String getData() {
        return this.data;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDisclaimer() {
        return this.disclaimer;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public long getMarchentId() {
        return this.marchentId;
    }

    public String getName() {
        return this.name;
    }

    public String getOperator() {
        return this.operator;
    }

    public String getParsedDataValue() {
        return (TextUtils.isEmpty(this.data) || this.data.trim().equalsIgnoreCase("NA")) ? "" : this.data;
    }

    public String getParsedDescription() {
        return (TextUtils.isEmpty(this.description) || this.description.trim().equalsIgnoreCase("NA")) ? "" : this.description;
    }

    public String getParsedSms() {
        return (TextUtils.isEmpty(this.sms) || this.sms.trim().equalsIgnoreCase("NA")) ? "" : this.sms;
    }

    public String getParsedTalktime() {
        return (TextUtils.isEmpty(this.talktime) || this.talktime.trim().equalsIgnoreCase("0") || this.talktime.trim().equalsIgnoreCase("NA")) ? "" : this.talktime;
    }

    public String getParsedValidity() {
        return (TextUtils.isEmpty(this.validity) || this.validity.trim().equalsIgnoreCase("NA")) ? "" : this.validity;
    }

    public String getPaytype() {
        return this.paytype;
    }

    public String getPlanCategoryDisplayName() {
        return this.planCategoryDisplayName;
    }

    public long getPlanCategoryId() {
        return this.planCategoryId;
    }

    public String getPlanTag() {
        return this.planTag;
    }

    public String getPlanValidationError() {
        return this.planValidationError;
    }

    public Double getPrice() {
        return this.price;
    }

    public long getProductId() {
        return this.productId;
    }

    public String getProductType() {
        return this.producttype;
    }

    public String getService() {
        return this.service;
    }

    public String getSms() {
        return this.sms;
    }

    public HashMap<String, String> getSubCategoryMap() {
        return this.subCategoryMap;
    }

    public String getTalktime() {
        return this.talktime;
    }

    public String getTitle() {
        return this.title;
    }

    public String getValidity() {
        return this.validity;
    }

    public boolean isFromPlanResponse() {
        return this.isFromPlanResponse;
    }

    public void setAddOnsList(ArrayList<String> arrayList) {
        this.addOnsList = arrayList;
    }

    public void setAddOnsListV2(ArrayList<AddOnBenefit> arrayList) {
        this.addOnsListV2 = arrayList;
    }

    public void setAmountPlanDescription(String str) {
        this.amountPlanDescription = str;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public void setCircle(String str) {
        this.circle = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDisclaimer(String str) {
        this.disclaimer = str;
    }

    public void setFromPlanResponse(boolean z10) {
        this.isFromPlanResponse = z10;
    }

    public void setOperator(String str) {
        this.operator = str;
    }

    public void setPlanCategoryDisplayName(String str) {
        this.planCategoryDisplayName = str;
    }

    public void setPlanTag(String str) {
        this.planTag = str;
    }

    public void setPlanValidationError(String str) {
        this.planValidationError = str;
    }

    public void setPrice(Double d10) {
        this.price = d10;
    }

    public void setProductId(long j10) {
        this.productId = j10;
    }

    public void setProductType(String str) {
        this.producttype = str;
    }

    public void setSms(String str) {
        this.sms = str;
    }

    public void setSubCategoryMap(HashMap<String, String> map) {
        this.subCategoryMap = map;
    }

    public void setTalktime(String str) {
        this.talktime = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setValidity(String str) {
        this.validity = str;
    }
}
