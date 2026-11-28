package net.one97.storefront.modal.grid;

import Ac.RFQ3AA8;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRGrid implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("contextParams")
    private Map<String, String> contextParam;

    @SerializedName("custom_link_content")
    private String customLinkContent;

    @SerializedName("custom_link_enabled")
    private int customLinkEnabled;

    @SerializedName("location_score")
    private double locationScore;

    @SerializedName("location_racking_enabled")
    private boolean locationTrackingEnable;

    @SerializedName("add_to_cart")
    private int mAddToCart;

    @SerializedName("app_object")
    private String mAppObject;

    @SerializedName("app_url")
    private String mAppUrl;

    @SerializedName("default_sorting_param")
    private String mDeafultSortParam;

    @SerializedName("experiment")
    private String mExperiment;

    @SerializedName("footer_html")
    private String mFooterHtml;

    @SerializedName("footer_image_url")
    private String mFooterImageUrl;

    @SerializedName(RFQ3AA8.GTM_KEY_GA_KEY)
    private String mGAKey;
    private String mGATitle;

    @SerializedName("grid_header")
    private CJRGridHeader mGridHeader;

    @SerializedName("meta")
    private CJRGridMeta mGridMeta;

    @SerializedName("has_more")
    private boolean mHasMore;

    @SerializedName("id")
    private String mID;

    @SerializedName("name")
    private String mName;

    @SerializedName("offer_text")
    private String mOfferText;

    @SerializedName("pincode")
    private String mPincode;

    @SerializedName("query_type")
    private String mQueryType;

    @SerializedName("result_type")
    private String mResultType;

    @SerializedName("total_count")
    private String mSearchCount;

    @SerializedName(SFMiYa.INTENT_EXTRA_SEARCH_ID)
    private String mSearchId;

    @SerializedName("search_suggestion")
    private List<CJRSearchSuggestion> mSearchSuggestionList;

    @SerializedName("totalCount")
    private String mSearchTotalCount;

    @SerializedName("search_user_id")
    private String mSearchUserId;

    @SerializedName(SFMiYa.INTENT_EXTRA_SHOW_OFFERS)
    private int mShowOffers;

    @SerializedName("terms_conditions")
    private CJRTermsAndConditions mTermsConditions;

    @SerializedName("view_type")
    private String mViewType;

    @SerializedName(SFConstants.RENDER_URL)
    private String renderUrl;
    private String searchCookie;

    @SerializedName("grid_layout")
    private List<CJRGridProduct> mGridLayout = new ArrayList();

    @SerializedName("sorting_keys")
    private List<CJRSortingKeys> mSortKeys = new ArrayList();

    @SerializedName("filters")
    private List<CJRFilterItem> mFilterList = new ArrayList();

    @SerializedName("ancestors")
    private List<CJRAncestor> mAncestors = new ArrayList();

    @SerializedName("frontend_filters")
    private List<CJRFrontEndFilter> mFrontEndFilterList = new ArrayList();

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        Gson gson = new Gson();
        return gson.toJson(this).equals(gson.toJson(obj));
    }

    public int getAddToCart() {
        return this.mAddToCart;
    }

    public List<CJRAncestor> getAncestors() {
        return this.mAncestors;
    }

    public String getAppUrl() {
        return this.mAppUrl;
    }

    public Map<String, String> getContextParam() {
        return this.contextParam;
    }

    public String getCustomLinkContent() {
        return this.customLinkContent;
    }

    public int getCustomLinkEnabled() {
        return this.customLinkEnabled;
    }

    public String getDefaultSortParam() {
        return this.mDeafultSortParam;
    }

    public String getExperiment() {
        return this.mExperiment;
    }

    public List<CJRFilterItem> getFilterList() {
        return this.mFilterList;
    }

    public String getFooterHtml() {
        return this.mFooterHtml;
    }

    public String getFooterImageUrl() {
        return this.mFooterImageUrl;
    }

    public List<CJRFrontEndFilter> getFrontEndFilterList() {
        return this.mFrontEndFilterList;
    }

    public String getGAKey() {
        return this.mGAKey;
    }

    public String getGATitle() {
        return this.mGATitle;
    }

    public CJRGridHeader getGridHeader() {
        return this.mGridHeader;
    }

    public List<CJRGridProduct> getGridLayout() {
        for (int i10 = 0; i10 < this.mGridLayout.size(); i10++) {
            this.mGridLayout.get(i10).setListId(getmID());
        }
        return this.mGridLayout;
    }

    public CJRGridMeta getGridMeta() {
        return this.mGridMeta;
    }

    public boolean getHasMore() {
        return this.mHasMore;
    }

    public double getLocationScore() {
        return this.locationScore;
    }

    public boolean getLocationTrackingEnable() {
        return this.locationTrackingEnable;
    }

    public String getName() {
        return this.mName;
    }

    public String getOfferText() {
        return this.mOfferText;
    }

    public String getRenderUrl() {
        return this.renderUrl;
    }

    public String getResultType() {
        return this.mResultType;
    }

    public String getSearchCookie() {
        return this.searchCookie;
    }

    public String getSearchCount() {
        return this.mSearchCount;
    }

    public String getSearchId() {
        return this.mSearchId;
    }

    public List<CJRSearchSuggestion> getSearchSuggestionList() {
        return this.mSearchSuggestionList;
    }

    public String getSearchTotalCount() {
        return this.mSearchTotalCount;
    }

    public String getSearchUserId() {
        return this.mSearchUserId;
    }

    public int getShowOffers() {
        return this.mShowOffers;
    }

    public List<CJRSortingKeys> getSortingKeys() {
        return this.mSortKeys;
    }

    public CJRTermsAndConditions getTermsConditions() {
        return this.mTermsConditions;
    }

    public String getViewType() {
        return this.mViewType;
    }

    public String getmAppObject() {
        return this.mAppObject;
    }

    public String getmID() {
        return this.mID;
    }

    public String getmPincode() {
        return this.mPincode;
    }

    public String getmQueryType() {
        return this.mQueryType;
    }

    public int hashCode() {
        return Objects.hash(this.mID, this.mDeafultSortParam, this.mFooterHtml, this.mSearchCount, this.mSearchTotalCount, this.mGridLayout, this.mSortKeys, Boolean.valueOf(this.mHasMore), this.mFooterImageUrl, this.mGridHeader, this.mExperiment, this.mFilterList, this.mOfferText, this.mTermsConditions, this.mSearchSuggestionList, this.mResultType, this.mAppUrl, this.mSearchUserId, this.mQueryType, this.mName, this.mPincode, Boolean.valueOf(this.locationTrackingEnable), this.mViewType, Integer.valueOf(this.mAddToCart), Integer.valueOf(this.mShowOffers), Double.valueOf(this.locationScore), this.mAncestors, this.mFrontEndFilterList, this.mGridMeta, this.mAppObject, this.contextParam, Integer.valueOf(this.customLinkEnabled), this.customLinkContent, this.mSearchId, this.mGATitle, this.mGAKey, this.searchCookie, this.renderUrl);
    }

    public void setExperiment(String str) {
        this.mExperiment = str;
    }

    public void setRenderUrl(String str) {
        this.renderUrl = str;
    }

    public void setSearchCookie(String str) {
        this.searchCookie = str;
    }

    public void setSearchId(String str) {
        this.mSearchId = str;
    }

    public void setViewType(String str) {
        this.mViewType = str;
    }
}
