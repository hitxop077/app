package net.one97.paytm.dynamic.module.mall.communicator.entity;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.shopping.CJRDataSource;
import net.one97.storefront.modal.sfcommon.View;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHomePageLayoutV2 extends CJRItem {
    private static final long serialVersionUID = 1;

    @SerializedName(SFMiYa.AFFILIATE_ID)
    private String affiliateID;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("gaKey")
    private String gaKey;

    @SerializedName("isAnotherMidPresent")
    @Expose
    private boolean isAnotherMidPresent;

    @SerializedName("isBlue")
    private boolean isBlue;

    @SerializedName("isLast")
    private boolean isLast;

    @SerializedName("isSellerStoreImpressionSent")
    private boolean isSellerStoreImpressionSent;

    @SerializedName("mFooterImageURL")
    private String mFooterImageURL;

    @SerializedName("mGDREventSent")
    private boolean mGDREventSent;

    @SerializedName("header_imageurl")
    private String mHeaderImageData;

    @SerializedName("html")
    private String mHtml;

    @SerializedName("id")
    private String mID;

    @SerializedName("image_url")
    private String mImageUrl;

    @SerializedName("mIsRecommended")
    private boolean mIsRecommended;

    @SerializedName("mIsViewExpanded")
    private boolean mIsViewExpanded;

    @SerializedName("type")
    private String mLayout;

    @SerializedName("layout_type")
    private String mLayoutType;

    @SerializedName("name")
    private String mListTitleName;

    @SerializedName("title")
    private String mName;

    @SerializedName(View.KEY_ALL_SEOURL)
    private String mSeeAllUrl;

    @SerializedName("seourl")
    private String mSeoUrl;

    @SerializedName("subtitle")
    private String mSubtitle;

    @SerializedName("mWidgetPosition")
    private int mWidgetPosition;

    @SerializedName("qrCode")
    private String qrCode;

    @SerializedName("timeStamp")
    private String timeStamp;

    @SerializedName("datasources")
    private ArrayList<CJRDataSource> datasources = new ArrayList<>();

    @SerializedName("items")
    private ArrayList<CJRHomePageItem> mHomePageItemList = new ArrayList<>();

    @SerializedName("display_fields")
    private ArrayList<String> displayParams = new ArrayList<>();

    @SerializedName("mListId")
    private String mListId = "";

    @SerializedName("isBorderVisible")
    private boolean isBorderVisible = true;

    public String getAffiliateID() {
        return this.affiliateID;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getBrand() {
        return null;
    }

    public String getCardState() {
        return "";
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getCategoryId() {
        return null;
    }

    public ArrayList<CJRDataSource> getDatasources() {
        return this.datasources;
    }

    public String getDeeplink() {
        return this.deeplink;
    }

    public ArrayList<String> getDisplayParams() {
        return this.displayParams;
    }

    public String getFooterImageURL() {
        return this.mFooterImageURL;
    }

    public String getGaKey() {
        return this.gaKey;
    }

    public String getHeaderImage() {
        return this.mHeaderImageData;
    }

    public ArrayList<CJRHomePageItem> getHomePageItemList() {
        for (int i10 = 0; i10 < this.mHomePageItemList.size(); i10++) {
            this.mHomePageItemList.get(i10).setListId(getmID());
        }
        return this.mHomePageItemList;
    }

    public String getHtml() {
        return this.mHtml;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getItemID() {
        return null;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getLabel() {
        return null;
    }

    public String getLayout() {
        return getmLayoutType() != null ? getmLayoutType() : this.mLayout;
    }

    public String getListId() {
        return this.mListId;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem, net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(this.mName)) {
            String str = this.mListTitleName;
            if (str == null) {
                str = "";
            }
            sb2.append(str);
        } else {
            sb2.append(this.mName);
        }
        return sb2.toString();
    }

    public String getPrice() {
        return "";
    }

    public String getPromoCode() {
        return "";
    }

    public String getPromoText() {
        return "";
    }

    public String getQrCode() {
        return this.qrCode;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSearchCategory() {
        return null;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSearchResultType() {
        return null;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSearchTerm() {
        return null;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSearchType() {
        return null;
    }

    public String getSeeAllUrl() {
        return this.mSeeAllUrl;
    }

    public String getSeoUrl() {
        return this.mSeoUrl;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSource() {
        return null;
    }

    public String getStatusSubText() {
        return "";
    }

    public String getStatusText() {
        return "";
    }

    public String getThumbnailUrl() {
        return "";
    }

    public String getTimeStamp() {
        return this.timeStamp;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getURL() {
        return this.mSeeAllUrl;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getURLType() {
        return null;
    }

    public int getWidgetPosition() {
        return this.mWidgetPosition;
    }

    public String getmID() {
        return this.mID;
    }

    public String getmLayoutType() {
        return this.mLayoutType;
    }

    public String getmListTitleName() {
        return this.mListTitleName;
    }

    public String getmSubtitle() {
        return this.mSubtitle;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getrootID() {
        return "";
    }

    public boolean isAnotherMidPresent() {
        return this.isAnotherMidPresent;
    }

    public boolean isBlue() {
        return this.isBlue;
    }

    public boolean isBorderVisible() {
        return this.isBorderVisible;
    }

    public boolean isExpanded() {
        return false;
    }

    public boolean isGDREventSent() {
        return this.mGDREventSent;
    }

    public boolean isKeepTryingEnabled() {
        return false;
    }

    public boolean isLast() {
        return this.isLast;
    }

    public boolean isPendingCancelEnabled() {
        return false;
    }

    public boolean isRetryEnabled() {
        return false;
    }

    public boolean isSellerStoreImpressionSent() {
        return this.isSellerStoreImpressionSent;
    }

    public boolean isViewExpanded() {
        return this.mIsViewExpanded;
    }

    public boolean ismIsRecommended() {
        return this.mIsRecommended;
    }

    public void setAffiliateID(String str) {
        this.affiliateID = str;
    }

    public void setAnotherMidPresent(boolean z10) {
        this.isAnotherMidPresent = z10;
    }

    public void setBlue(boolean z10) {
        this.isBlue = z10;
    }

    public void setBorderVisible(boolean z10) {
        this.isBorderVisible = z10;
    }

    public void setDatasources(ArrayList<CJRDataSource> arrayList) {
        this.datasources = arrayList;
    }

    public void setDeeplink(String str) {
        this.deeplink = str;
    }

    public void setFooterImageURL(String str) {
        this.mFooterImageURL = str;
    }

    public void setGDREventSent() {
        this.mGDREventSent = true;
    }

    public void setGaKey(String str) {
        this.gaKey = str;
    }

    public void setIsRecommended(boolean z10) {
        this.mIsRecommended = z10;
    }

    public void setLast(boolean z10) {
        this.isLast = z10;
    }

    public void setLayout(String str) {
        this.mLayout = str;
    }

    public void setListId(String str) {
        this.mListId = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setQrCode(String str) {
        this.qrCode = str;
    }

    public void setSellerStoreImpressionSent(boolean z10) {
        this.isSellerStoreImpressionSent = z10;
    }

    public void setTimeStamp(String str) {
        this.timeStamp = str;
    }

    public void setUrlType(String str) {
        this.mLayout = str;
    }

    public void setViewExpanded(boolean z10) {
        this.mIsViewExpanded = z10;
    }

    public void setWidgetPosition(int i10) {
        this.mWidgetPosition = i10;
    }

    public void setmHomePageItemList(ArrayList<CJRHomePageItem> arrayList) {
        this.mHomePageItemList = arrayList;
    }

    public void setmID(String str) {
        this.mID = str;
    }

    public void setmLayoutType(String str) {
        this.mLayoutType = str;
    }

    public void setmListTitleName(String str) {
        this.mListTitleName = str;
    }
}
