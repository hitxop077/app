package net.one97.paytm.recharge.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.storefront.utils.ViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRPersonalInsurance extends IJRPaytmDataModel implements IJRDataModel {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    public long f4022id;

    @SerializedName("meta_data")
    public MetaDataInsurance metaDataInsurance;

    @SerializedName("name")
    public String name;

    @SerializedName("product_list")
    public ArrayList<ProductItem> productList;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MetaDataInsurance implements IJRDataModel {

        @SerializedName("amount")
        public String amount;

        @SerializedName("consumerNumber")
        public String consumerNumber;

        @SerializedName("linkedUtility")
        public String linkedUtility;

        @SerializedName("operator")
        public String operator;

        @SerializedName(SFMiYa.FAV_PRODUCT_ID)
        public String productId;

        @SerializedName("recharge_number")
        public String rechargeNumber;

        @SerializedName("request_id")
        public String request_id;

        @SerializedName("service")
        public String service;

        public String getAmount() {
            return this.amount;
        }

        public String getConsumerNumber() {
            return this.consumerNumber;
        }

        public String getLinkedUtility() {
            return this.linkedUtility;
        }

        public String getOperator() {
            return this.operator;
        }

        public String getProductId() {
            return this.productId;
        }

        public String getRechargeNumber() {
            return this.rechargeNumber;
        }

        public String getRequest_id() {
            return this.request_id;
        }

        public String getService() {
            return this.service;
        }

        public void setAmount(String str) {
            this.amount = str;
        }

        public void setLinkedUtility(String str) {
            this.linkedUtility = str;
        }

        public void setRechargeNumber(String str) {
            this.rechargeNumber = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ProductItem implements IJRDataModel {

        @SerializedName("attributes")
        public ProductItemAttributes attributes;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @SerializedName("id")
        public long f4023id;

        @SerializedName(SFMiYa.UTILITY_KEY_INPUT_FIELDS)
        public ArrayList<ProductItemInputFields> inputFields;

        @SerializedName("long_rich_desc")
        public ArrayList<ProductItemLongRichDesc> longRichDescs;

        private ProductItem() {
        }

        public ProductItemAttributes getAttributes() {
            return this.attributes;
        }

        public long getId() {
            return this.f4023id;
        }

        public ArrayList<ProductItemInputFields> getInputFields() {
            return this.inputFields;
        }

        public ArrayList<ProductItemLongRichDesc> getLongRichDescs() {
            return this.longRichDescs;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ProductItemAttributes implements IJRDataModel {

        @SerializedName("price")
        public String price;

        private ProductItemAttributes() {
        }

        public String getPrice() {
            return this.price;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ProductItemInputFields implements IJRDataModel {

        @SerializedName("config_key")
        public String configKey;

        @SerializedName("pre_selected")
        public boolean preSelected;

        @SerializedName("read_only")
        public String readOnly;

        @SerializedName("regex")
        public String regex;

        @SerializedName("subtext")
        public String subTitle;

        @SerializedName("title")
        public String title;

        @SerializedName("type")
        public String type;

        private ProductItemInputFields() {
        }

        public String getConfigKey() {
            return this.configKey;
        }

        public boolean getPreSelected() {
            return this.preSelected;
        }

        public String getReadOnly() {
            return this.readOnly;
        }

        public String getRegex() {
            return this.regex;
        }

        public String getSubTitle() {
            return this.subTitle;
        }

        public String getTitle() {
            return this.title;
        }

        public String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ProductItemLongRichDesc implements IJRDataModel {

        @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
        public String description;

        @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
        public String heading;

        @SerializedName("title")
        public String title;

        private ProductItemLongRichDesc() {
        }

        public String getDescription() {
            return this.description;
        }

        public String getHeading() {
            return this.heading;
        }

        public String getTitle() {
            return this.title;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setHeading(String str) {
            this.heading = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public long getId() {
        return this.f4022id;
    }

    public MetaDataInsurance getMetaDataInsurance() {
        return this.metaDataInsurance;
    }

    public String getName() {
        return this.name;
    }

    public boolean getPreSelected() {
        if (getProductList() == null || getProductList().size() == 0 || getProductList().get(0).getInputFields() == null || getProductList().get(0).getInputFields().size() == 0) {
            return false;
        }
        return getProductList().get(0).getInputFields().get(0).getPreSelected();
    }

    public String getPriceForPersonalInsurance() {
        if (getProductList() == null || getProductList().size() == 0 || getProductList().get(0).getInputFields() == null || getProductList().get(0).getInputFields().size() == 0) {
            return null;
        }
        return AL02fFI.zPJpxWz(getProductList().get(0).getAttributes().getPrice());
    }

    public String getProductID() {
        if (getProductList() == null || getProductList().size() == 0) {
            return null;
        }
        return String.valueOf(getProductList().get(0).getId());
    }

    public ArrayList<ProductItem> getProductList() {
        return this.productList;
    }

    public String getSubTitleForPersonalInsurance() {
        if (getProductList() == null || getProductList().size() == 0 || getProductList().get(0).getInputFields() == null || getProductList().get(0).getInputFields().size() == 0 || TextUtils.isEmpty(getProductList().get(0).getInputFields().get(0).getSubTitle())) {
            return null;
        }
        return getProductList().get(0).getInputFields().get(0).getSubTitle();
    }

    public String getTermsAndConditions() {
        if (getProductList() == null || getProductList().size() == 0 || getProductList().get(0).getLongRichDescs() == null || getProductList().get(0).getLongRichDescs().size() == 0 || TextUtils.isEmpty(getProductList().get(0).getLongRichDescs().get(0).getDescription())) {
            return null;
        }
        return getProductList().get(0).getLongRichDescs().get(0).getDescription();
    }

    public String getTitleForPersonalInsurance() {
        if (getProductList() == null || getProductList().size() == 0 || getProductList().get(0).getInputFields() == null || getProductList().get(0).getInputFields().size() == 0 || TextUtils.isEmpty(getProductList().get(0).getInputFields().get(0).getTitle())) {
            return null;
        }
        return getProductList().get(0).getInputFields().get(0).getTitle();
    }

    public void setMetaDataInsurance(MetaDataInsurance metaDataInsurance) {
        this.metaDataInsurance = metaDataInsurance;
    }
}
