package net.one97.paytm.common.entity.shopping;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.common.entity.CJRDataModelItem;
import net.one97.paytm.common.entity.CJRFilterItem;
import net.one97.paytm.common.entity.CJRFrontEndFilter;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRGrid extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("contextParams")
    private HashMap<String, String> contextParam;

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

    @SerializedName("footer_html")
    private String mFooterHtml;

    @SerializedName("footer_image_url")
    private String mFooterImageUrl;

    @SerializedName(RFQ3AA8.GTM_KEY_GA_KEY)
    private String mGAKey;

    @SerializedName("mGATitle")
    private String mGATitle;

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
    private ArrayList<CJRSearchSuggestion> mSearchSuggestionList;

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

    @SerializedName("searchCookie")
    private String searchCookie;

    @SerializedName("grid_layout")
    private ArrayList<CJRGridProduct> mGridLayout = new ArrayList<>();

    @SerializedName("sorting_keys")
    private ArrayList<CJRSortingKeys> mSortKeys = new ArrayList<>();

    @SerializedName("filters")
    private ArrayList<CJRFilterItem> mFilterList = new ArrayList<>();

    @SerializedName("ancestors")
    private ArrayList<CJRAncestor> mAncestors = new ArrayList<>();

    @SerializedName("frontend_filters")
    private ArrayList<CJRFrontEndFilter> mFrontEndFilterList = new ArrayList<>();

    @SerializedName("datasources")
    private ArrayList<CJRDataSource> mDataSourceList = new ArrayList<>();

    public int getAddToCart() {
        return this.mAddToCart;
    }

    public String getAncestorID() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<CJRAncestor> arrayList = this.mAncestors;
        if (arrayList != null && arrayList.size() > 0) {
            int size = this.mAncestors.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append(this.mAncestors.get(i10).getAncestorID());
                if (size > 1 && i10 < size - 1) {
                    sb2.append("/");
                }
            }
        }
        return sb2.toString();
    }

    public ArrayList<CJRAncestor> getAncestors() {
        return this.mAncestors;
    }

    public String getAppUrl() {
        return this.mAppUrl;
    }

    public String getCategoryMapPath() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<CJRAncestor> arrayList = this.mAncestors;
        if (arrayList != null && arrayList.size() > 0) {
            int size = this.mAncestors.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append(this.mAncestors.get(i10).getName());
                if (size > 1 && i10 < size - 1) {
                    sb2.append("/");
                }
            }
        }
        return sb2.toString();
    }

    public HashMap<String, String> getContextParam() {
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

    public ArrayList<CJRFilterItem> getFilterList() {
        return this.mFilterList;
    }

    public String getFooterHtml() {
        return this.mFooterHtml;
    }

    public String getFooterImageUrl() {
        return this.mFooterImageUrl;
    }

    public ArrayList<CJRFrontEndFilter> getFrontEndFilterList() {
        return this.mFrontEndFilterList;
    }

    public String getGAKey() {
        return this.mGAKey;
    }

    public String getGATitle() {
        return this.mGATitle;
    }

    public ArrayList<CJRGridProduct> getGridLayout() {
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

    public String getLastAncestorID() {
        ArrayList<CJRAncestor> arrayList = this.mAncestors;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return this.mAncestors.get(this.mAncestors.size() - 1).getAncestorID();
    }

    public String getLastAncestorName() {
        ArrayList<CJRAncestor> arrayList = this.mAncestors;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return this.mAncestors.get(this.mAncestors.size() - 1).getName();
    }

    public double getLocationScore() {
        return this.locationScore;
    }

    public boolean getLocationTrackingEnable() {
        return this.locationTrackingEnable;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return this.mName;
    }

    public String getOfferText() {
        return this.mOfferText;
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

    public ArrayList<CJRSearchSuggestion> getSearchSuggestionList() {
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

    public ArrayList<CJRSortingKeys> getSortingKeys() {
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

    public ArrayList<CJRDataSource> getmDataSourceList() {
        return this.mDataSourceList;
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

    public void setGATitle(String str) {
        this.mGATitle = str;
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
