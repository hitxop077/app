package com.paytmbank.walletnew.coreModel;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.one97.paytm.common.entity.shopping.CJRContext;
import net.one97.paytm.common.entity.shopping.CJRHomePageDetailV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PBHomePageV2 extends PBDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName(Item.KEY_ALT_IMAGE_URL)
    private String alt_image_url;

    @SerializedName("api_version")
    private String apiVersion;

    @SerializedName("name")
    private String banner_name;

    @SerializedName("context")
    public CJRContext cjrContext;

    @SerializedName("contextParams")
    private HashMap<String, String> contextParam;

    @SerializedName("dataFromCache")
    private boolean dataFromCache;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName("entityAssociatedWith")
    private String entityAssociatedWith;

    @SerializedName("has_more")
    private boolean hasMore;

    @SerializedName("image_url")
    private String image_url;

    @SerializedName("isOrderDetailsExpanded")
    public boolean isOrderDetailsExpanded;

    @SerializedName("entity_type")
    private String mEntity;

    @SerializedName("entity_associated_with")
    private long mEntityAssociatedWith;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mErrorMsg;

    @SerializedName("footer_image_url")
    private String mFooterImage;

    @SerializedName(RFQ3AA8.GTM_KEY_GA_KEY)
    public String mGAKey;

    @SerializedName("mGATitle")
    private String mGATitle;

    @SerializedName("old_category_id")
    private String mOldCategoryId;

    @SerializedName("placeholder_image_url")
    public String mPlaceHolderImageUrl;

    @SerializedName("page_name")
    private String pageName;

    @SerializedName("totalViewCount")
    private String totalViewCount;

    @SerializedName(Item.KEY_URL_KEY)
    private String urlKey;

    @SerializedName(RFQ3AA8.GTM_KEY_PAGE)
    public ArrayList<CJRHomePageDetailV2> mPage = new ArrayList<>();

    @SerializedName("pages")
    public ArrayList<CJRHomePageDetailV2> mPages = new ArrayList<>();

    @SerializedName("mobile_layout")
    public ArrayList<CJRHomePageLayoutV2> mMobileLayout = new ArrayList<>();

    @SerializedName("page_id")
    private String mID = "";

    public String getAlt_image_url() {
        return this.alt_image_url;
    }

    public String getBannerName() {
        return this.banner_name;
    }

    public HashMap<String, String> getContextParam() {
        return this.contextParam;
    }

    public boolean getDataFromCache() {
        return this.dataFromCache;
    }

    public String getDescription() {
        return this.description;
    }

    public String getEntity() {
        return this.mEntity;
    }

    public String getEntityAssociatedWith() {
        return this.mID;
    }

    public long getEntityId() {
        return this.mEntityAssociatedWith;
    }

    public String getErrorMsg() {
        return this.mErrorMsg;
    }

    public String getFooterImage() {
        return this.mFooterImage;
    }

    public String getGAKey() {
        return this.mGAKey;
    }

    public String getGATitle() {
        return this.mGATitle;
    }

    public String getID() {
        return this.mID;
    }

    public String getImage_url() {
        return this.image_url;
    }

    public CJRHomePageLayoutV2 getLayoutFromItem(CJRHomePageItem cJRHomePageItem) {
        CJRHomePageItem cJRHomePageItem2;
        try {
            Iterator<CJRHomePageDetailV2> it2 = this.mPage.iterator();
            while (it2.hasNext()) {
                for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : it2.next().getHomePageLayoutList()) {
                    ArrayList<CJRHomePageItem> homePageItemList = cJRHomePageLayoutV2.getHomePageItemList();
                    if (homePageItemList != null && cJRHomePageItem != null && homePageItemList.contains(cJRHomePageItem) && (cJRHomePageItem2 = homePageItemList.get(homePageItemList.indexOf(cJRHomePageItem))) != null && cJRHomePageItem2.getURLType() != null && cJRHomePageItem.getURLType() != null && cJRHomePageItem2.getURLType().equalsIgnoreCase(cJRHomePageItem.getURLType())) {
                        return cJRHomePageLayoutV2;
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public ArrayList<CJRHomePageLayoutV2> getMobileLayoutList() {
        return this.mMobileLayout;
    }

    @Override // com.paytmbank.walletnew.coreModel.PBDataModelItem
    public String getName() {
        return null;
    }

    public String getOldCategoryId() {
        return this.mOldCategoryId;
    }

    public String getPageName() {
        return this.pageName;
    }

    public ArrayList<CJRHomePageItem> getParentListForItem(String str, CJRHomePageItem cJRHomePageItem) {
        CJRHomePageItem cJRHomePageItem2;
        new ArrayList();
        Iterator<CJRHomePageDetailV2> it2 = this.mPage.iterator();
        while (it2.hasNext()) {
            for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : it2.next().getHomePageLayoutList()) {
                ArrayList<CJRHomePageItem> homePageItemList = cJRHomePageLayoutV2.getHomePageItemList();
                if (homePageItemList.contains(cJRHomePageItem) && (cJRHomePageItem2 = homePageItemList.get(homePageItemList.indexOf(cJRHomePageItem))) != null && cJRHomePageItem2.getParentItem() != null && cJRHomePageItem.getParentItem() != null && cJRHomePageItem2.getParentItem().equalsIgnoreCase(cJRHomePageItem.getParentItem())) {
                    return cJRHomePageLayoutV2.getHomePageItemList();
                }
            }
        }
        return null;
    }

    public String getPlaceHolderImageUrl() {
        return this.mPlaceHolderImageUrl;
    }

    public String getTotalViewCount() {
        return this.totalViewCount;
    }

    public String getUrlKey() {
        return this.urlKey;
    }

    public ArrayList<CJRHomePageDetailV2> getmPage() {
        return this.mPage;
    }

    public ArrayList<CJRHomePageDetailV2> getmPages() {
        return this.mPages;
    }

    public boolean hasMore() {
        return this.hasMore;
    }

    public boolean isOrderDetailsExpanded() {
        return this.isOrderDetailsExpanded;
    }

    public void setDataFromCache(boolean z10) {
        this.dataFromCache = z10;
    }

    public void setEntityAssociatedWith(String str) {
        this.entityAssociatedWith = str;
    }

    public void setFooterImageUrl(String str) {
        this.mFooterImage = str;
    }

    public void setGATitle(String str) {
        this.mGATitle = str;
    }

    public void setIsOrderDetailsExpanded(boolean z10) {
        this.isOrderDetailsExpanded = z10;
    }

    public void setmPage(ArrayList<CJRHomePageDetailV2> arrayList) {
        this.mPage = arrayList;
    }

    public void setmPages(ArrayList<CJRHomePageDetailV2> arrayList) {
        this.mPages = arrayList;
    }
}
