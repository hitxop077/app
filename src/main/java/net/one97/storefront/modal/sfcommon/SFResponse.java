package net.one97.storefront.modal.sfcommon;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SFResponse extends SFNetworkResponse {

    @SerializedName("entity_identifier")
    private String entityIdentifier;

    @SerializedName("funnel_source")
    private String funnelSource;

    @SerializedName(GAUtil.ITEM_COUNT)
    int itemCount;

    @SerializedName(Item.KEY_ALT_IMAGE_URL)
    private Object mAltImageUrl;

    @SerializedName("api_version")
    private Long mApiVersion;

    @SerializedName("canonical_url")
    private String mCanonicalUrl;

    @SerializedName("contextParams")
    private HashMap<String, String> mContextParams;

    @SerializedName("entity_associated_with")
    private Long mEntityAssociatedWith;

    @SerializedName("entity_type")
    private String mEntityType;

    @SerializedName("footer_image_url")
    private String mFooterImageUrl;

    @SerializedName("ga_category")
    private String mGaCategory;

    @SerializedName(Ac.RFQ3AA8.GTM_KEY_GA_KEY)
    private String mGaKey;

    @SerializedName("has_more")
    private boolean mHasMore;

    @SerializedName("image_url")
    private Object mImageUrl;

    @SerializedName("layout")
    private Layout mLayout;

    @SerializedName("long_rich_desc")
    private String mLongRichDesc;

    @SerializedName("meta_description")
    private String mMetaDescription;

    @SerializedName("meta_keyword")
    private String mMetaKeyword;

    @SerializedName("meta_title")
    private String mMetaTitle;

    @SerializedName("no_follow")
    private Boolean mNoFollow;

    @SerializedName("no_index")
    private Boolean mNoIndex;

    @SerializedName(Ac.RFQ3AA8.GTM_KEY_PAGE)
    private List<Page> mPage;

    @SerializedName("page_id")
    private Long mPageId;

    @SerializedName("page_name")
    private String mPageName;

    @SerializedName("placeholder_image_url")
    private String mPlaceholderImageUrl;

    @SerializedName("redirect")
    private Object mRedirect;

    @SerializedName("redirect_url")
    private String mRedirectUrl;

    @SerializedName("sub_api")
    private List<SubApi> mSubApi;

    @SerializedName("totalViewCount")
    private Long mTotalViewCount;

    @SerializedName("storefront_ui_type")
    private String storefrontUiType;

    @SerializedName("vertical_name")
    private String verticalName;

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        Gson mGson = SFGsonUtils.INSTANCE.getMGson();
        return mGson.toJson(this).equals(mGson.toJson(obj));
    }

    public Object getAltImageUrl() {
        return this.mAltImageUrl;
    }

    public Long getApiVersion() {
        return this.mApiVersion;
    }

    public String getCanonicalUrl() {
        return this.mCanonicalUrl;
    }

    public HashMap<String, String> getContextParams() {
        return this.mContextParams;
    }

    public Long getEntityAssociatedWith() {
        return this.mEntityAssociatedWith;
    }

    public String getEntityIdentifier() {
        return this.entityIdentifier;
    }

    public String getEntityType() {
        return this.mEntityType;
    }

    public String getFooterImageUrl() {
        return this.mFooterImageUrl;
    }

    public String getFunnelSource() {
        return this.funnelSource;
    }

    public String getGaCategory() {
        return this.mGaCategory;
    }

    public String getGaKey() {
        return this.mGaKey;
    }

    public boolean getHasMore() {
        return this.mHasMore;
    }

    public Object getImageUrl() {
        return this.mImageUrl;
    }

    public int getItemCount() {
        return this.itemCount;
    }

    public Layout getLayout() {
        return this.mLayout;
    }

    public String getLongRichDesc() {
        return this.mLongRichDesc;
    }

    public String getMetaDescription() {
        return this.mMetaDescription;
    }

    public String getMetaKeyword() {
        return this.mMetaKeyword;
    }

    public String getMetaTitle() {
        return this.mMetaTitle;
    }

    public Boolean getNoFollow() {
        return this.mNoFollow;
    }

    public Boolean getNoIndex() {
        return this.mNoIndex;
    }

    public List<Page> getPage() {
        return this.mPage;
    }

    public Long getPageId() {
        return this.mPageId;
    }

    public String getPageName() {
        return this.mPageName;
    }

    public String getPlaceholderImageUrl() {
        return this.mPlaceholderImageUrl;
    }

    public Boolean getRedirect() {
        return Boolean.valueOf(SFUtils.INSTANCE.parseObject(this.mRedirect));
    }

    public String getRedirectUrl() {
        return this.mRedirectUrl;
    }

    public String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public List<SubApi> getSubApi() {
        return this.mSubApi;
    }

    public Long getTotalViewCount() {
        return this.mTotalViewCount;
    }

    public String getVerticalName() {
        return TextUtils.isEmpty(this.verticalName) ? this.mPageName : this.verticalName;
    }

    public int hashCode() {
        return Objects.hash(this.mAltImageUrl, this.mApiVersion, this.mCanonicalUrl, this.mContextParams, this.mEntityAssociatedWith, this.mEntityType, this.mFooterImageUrl, this.mGaCategory, this.mGaKey, Boolean.valueOf(this.mHasMore), this.mImageUrl, this.mLayout, this.mLongRichDesc, this.mMetaDescription, this.mMetaKeyword, this.mMetaTitle, this.mNoFollow, this.mNoIndex, this.mPage, this.mPageId, this.mPageName, this.mPlaceholderImageUrl, this.mRedirect, this.mRedirectUrl, this.mSubApi, this.mTotalViewCount, this.entityIdentifier);
    }

    public void setAltImageUrl(Object obj) {
        this.mAltImageUrl = obj;
    }

    public void setApiVersion(Long l10) {
        this.mApiVersion = l10;
    }

    public void setCanonicalUrl(String str) {
        this.mCanonicalUrl = str;
    }

    public void setContextParams(HashMap<String, String> map) {
        this.mContextParams = map;
    }

    public void setEntityAssociatedWith(Long l10) {
        this.mEntityAssociatedWith = l10;
    }

    public void setEntityIdentifier(String str) {
        this.entityIdentifier = str;
    }

    public void setEntityType(String str) {
        this.mEntityType = str;
    }

    public void setFooterImageUrl(String str) {
        this.mFooterImageUrl = str;
    }

    public void setGaCategory(String str) {
        this.mGaCategory = str;
    }

    public void setGaKey(String str) {
        this.mGaKey = str;
    }

    public void setHasMore(boolean z10) {
        this.mHasMore = z10;
    }

    public void setImageUrl(Object obj) {
        this.mImageUrl = obj;
    }

    public void setItemCount(int i10) {
        this.itemCount = i10;
    }

    public void setLayout(Layout layout) {
        this.mLayout = layout;
    }

    public void setLongRichDesc(String str) {
        this.mLongRichDesc = str;
    }

    public void setMetaDescription(String str) {
        this.mMetaDescription = str;
    }

    public void setMetaKeyword(String str) {
        this.mMetaKeyword = str;
    }

    public void setMetaTitle(String str) {
        this.mMetaTitle = str;
    }

    public void setNoFollow(Boolean bool) {
        this.mNoFollow = bool;
    }

    public void setNoIndex(Boolean bool) {
        this.mNoIndex = bool;
    }

    public void setPage(List<Page> list) {
        this.mPage = list;
    }

    public void setPageId(Long l10) {
        this.mPageId = l10;
    }

    public void setPageName(String str) {
        this.mPageName = str;
    }

    public void setPlaceholderImageUrl(String str) {
        this.mPlaceholderImageUrl = str;
    }

    public void setRedirect(Boolean bool) {
        this.mRedirect = bool;
    }

    public void setRedirectUrl(String str) {
        this.mRedirectUrl = str;
    }

    public void setStorefrontUiType(String str) {
        this.storefrontUiType = str;
    }

    public void setSubApi(List<SubApi> list) {
        this.mSubApi = list;
    }

    public void setTotalViewCount(Long l10) {
        this.mTotalViewCount = l10;
    }

    public void setVerticalName(String str) {
        this.verticalName = str;
    }
}
