package net.one97.paytm.recharge.model.rechargeutility;

import Ac.RFQ3AA8;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRBowsePlanGroupingListV8 extends IJRPaytmDataModel {

    @SerializedName("disclaimer")
    private String disclaimer;

    @SerializedName("fetchDynamic")
    @Expose
    private Integer fetchDynamic;

    @SerializedName(RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE)
    @Expose
    private String filter;

    @SerializedName("tag_highlight")
    @Expose
    private String groupingTag;

    @SerializedName("hasMore")
    @Expose
    private Integer hasMore;

    @SerializedName("image_url")
    @Expose
    private String imageUrl;

    @SerializedName("isOneToOne")
    private boolean isOneToOne;

    @SerializedName("level")
    @Expose
    private Integer level;

    @SerializedName("name")
    @Expose
    private String name;

    @SerializedName("priority")
    @Expose
    private Integer priority;

    @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_PRODUCT_LIST)
    @Expose
    private List<CJRBrowsePlanProductList> productList = null;

    @SerializedName("stopLoading")
    private boolean stopLoading = false;

    @SerializedName("tag_label_color")
    @Expose
    private String tagLabelColor;

    @SerializedName("tag_label_name")
    @Expose
    private String tagLabelName;

    @SerializedName("url_type")
    @Expose
    private Object urlType;

    @SerializedName("visibility")
    @Expose
    private Integer visibility;

    public String getDisclaimer() {
        return this.disclaimer;
    }

    public Integer getFetchDynamic() {
        return this.fetchDynamic;
    }

    public String getFilter() {
        return this.filter;
    }

    public String getGroupingTag() {
        return this.groupingTag;
    }

    public Integer getHasMore() {
        return this.hasMore;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public Integer getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public List<CJRBrowsePlanProductList> getProductList() {
        return this.productList;
    }

    public String getTagLabelColor() {
        return this.tagLabelColor;
    }

    public String getTagLabelName() {
        return this.tagLabelName;
    }

    public Object getUrlType() {
        return this.urlType;
    }

    public Integer getVisibility() {
        return this.visibility;
    }

    public boolean isOneToOne() {
        return this.isOneToOne;
    }

    public boolean isStopLoading() {
        return this.stopLoading;
    }

    public void setDisclaimer(String str) {
        this.disclaimer = str;
    }

    public void setFetchDynamic(Integer num) {
        this.fetchDynamic = num;
    }

    public void setFilter(String str) {
        this.filter = str;
    }

    public void setGroupingTag(String str) {
        this.groupingTag = str;
    }

    public void setHasMore(Integer num) {
        this.hasMore = num;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setIsOneToOne(boolean z10) {
        this.isOneToOne = z10;
    }

    public void setLevel(Integer num) {
        this.level = num;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPriority(Integer num) {
        this.priority = num;
    }

    public void setProductList(List<CJRBrowsePlanProductList> list) {
        this.productList = list;
    }

    public void setStopLoading(boolean z10) {
        this.stopLoading = z10;
    }

    public void setTagLabelColor(String str) {
        this.tagLabelColor = str;
    }

    public void setTagLabelName(String str) {
        this.tagLabelName = str;
    }

    public void setUrlType(Object obj) {
        this.urlType = obj;
    }

    public void setVisibility(Integer num) {
        this.visibility = num;
    }
}
