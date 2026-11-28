package net.one97.paytm.common.entity.shopping;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRDataModelItem;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHomePage extends CJRDataModelItem {
    public static final String LAYOUT_HOME_PAGE_TABS = "tabs";
    private static final long serialVersionUID = 1;

    @SerializedName(Item.KEY_ALT_IMAGE_URL)
    private String alt_image_url;

    @SerializedName("name")
    private String banner_name;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName("entity_associated_with")
    private String entityAssociatedWith;

    @SerializedName("image_url")
    private String image_url;

    @SerializedName("isOrderDetailsExpanded")
    public boolean isOrderDetailsExpanded;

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

    @SerializedName(Item.KEY_URL_KEY)
    private String urlKey;

    @SerializedName(SFMiYa.FILE_HOME_DATA)
    public ArrayList<CJRHomePageLayout> mHomePageLayoutList = new ArrayList<>();

    @SerializedName("mobile_layout")
    public ArrayList<CJRHomePageLayout> mMobileLayout = new ArrayList<>();

    @SerializedName("id")
    private String mID = "";

    /* JADX INFO: renamed from: net.one97.paytm.common.entity.shopping.CJRHomePage$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType;

        static {
            int[] iArr = new int[LayoutType.values().length];
            $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType = iArr;
            try {
                iArr[LayoutType.LAYOUT_PRODUCT_ROW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PRODUCT_GRID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL_1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL_2.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SMART_LIST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_VIDEO_COROUSEL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PHOTO_COROUSEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SNIPPET_2.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SNIPPET_1.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_TEXT_LINKS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_HORIZONTAL_TEXT_LIST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_VIEW_PAGER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_WALLET_OPTIONS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FOOTER_SOCIAL_ICONS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CATEGORY_COROUSEL.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FOOTER_SELL_PARTNER_CONTACT_ICONS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SUCCESS_CARD.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PENDING_CARD.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_AUTO_CARD.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FAILURE_CARD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FOOTER_CARD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PAYMENT_CARD.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_IGNORE_TYPE.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
        }
    }

    public String getAlt_image_url() {
        return this.alt_image_url;
    }

    public String getBannerName() {
        return this.banner_name;
    }

    public String getDescription() {
        return this.description;
    }

    public String getEntityAssociatedWith() {
        return this.entityAssociatedWith;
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

    public ArrayList<CJRHomePageLayout> getHomePageLayoutList() {
        return this.mHomePageLayoutList;
    }

    public String getID() {
        return this.mID;
    }

    public String getImage_url() {
        return this.image_url;
    }

    public ArrayList<CJRHomePageItem> getItemsForLayout(String str) {
        for (CJRHomePageLayout cJRHomePageLayout : this.mHomePageLayoutList) {
            if (cJRHomePageLayout.getLayout().equalsIgnoreCase(str)) {
                return cJRHomePageLayout.getHomePageItemList();
            }
        }
        return null;
    }

    public ArrayList<CJRHomePageItem> getItemsForProduct(String str) {
        for (CJRHomePageLayout cJRHomePageLayout : this.mHomePageLayoutList) {
            if (cJRHomePageLayout.getName().equalsIgnoreCase(str)) {
                return cJRHomePageLayout.getHomePageItemList();
            }
        }
        return null;
    }

    public CJRHomePageLayout getLayoutFromItem(CJRHomePageItem cJRHomePageItem) {
        CJRHomePageItem cJRHomePageItem2;
        try {
            for (CJRHomePageLayout cJRHomePageLayout : this.mHomePageLayoutList) {
                ArrayList<CJRHomePageItem> homePageItemList = cJRHomePageLayout.getHomePageItemList();
                if (homePageItemList != null && cJRHomePageItem != null && homePageItemList.contains(cJRHomePageItem) && (cJRHomePageItem2 = homePageItemList.get(homePageItemList.indexOf(cJRHomePageItem))) != null && cJRHomePageItem2.getURLType() != null && cJRHomePageItem.getURLType() != null && cJRHomePageItem2.getURLType().equalsIgnoreCase(cJRHomePageItem.getURLType())) {
                    return cJRHomePageLayout;
                }
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public ArrayList<CJRHomePageLayout> getMobileLayoutList() {
        return this.mMobileLayout;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public String getOldCategoryId() {
        return this.mOldCategoryId;
    }

    public ArrayList<CJRHomePageItem> getParentListForItem(String str, CJRHomePageItem cJRHomePageItem) {
        CJRHomePageItem cJRHomePageItem2;
        for (CJRHomePageLayout cJRHomePageLayout : this.mHomePageLayoutList) {
            ArrayList<CJRHomePageItem> homePageItemList = cJRHomePageLayout.getHomePageItemList();
            if (homePageItemList.contains(cJRHomePageItem) && (cJRHomePageItem2 = homePageItemList.get(homePageItemList.indexOf(cJRHomePageItem))) != null && cJRHomePageItem2.getParentItem() != null && cJRHomePageItem.getParentItem() != null && cJRHomePageItem2.getParentItem().equalsIgnoreCase(cJRHomePageItem.getParentItem())) {
                return cJRHomePageLayout.getHomePageItemList();
            }
        }
        return null;
    }

    public String getPlaceHolderImageUrl() {
        return this.mPlaceHolderImageUrl;
    }

    public ArrayList<CJRHomePageLayout> getPromotionImpression() {
        ArrayList<CJRHomePageLayout> arrayList = new ArrayList<>();
        for (CJRHomePageLayout cJRHomePageLayout : this.mHomePageLayoutList) {
            int i10 = AnonymousClass1.$SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.fromName(cJRHomePageLayout.getLayout()).ordinal()];
            if (i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 12) {
                if (cJRHomePageLayout.getHomePageItemList().size() > 0) {
                    arrayList.add(cJRHomePageLayout);
                }
            }
        }
        return arrayList;
    }

    public String getUrlKey() {
        return this.urlKey;
    }

    public boolean isOrderDetailsExpanded() {
        return this.isOrderDetailsExpanded;
    }

    public ArrayList<CJRHomePageLayout> pageRowItems(boolean z10) {
        ArrayList<CJRHomePageLayout> arrayList = new ArrayList<>();
        if (z10) {
            for (CJRHomePageLayout cJRHomePageLayout : this.mMobileLayout) {
                if (cJRHomePageLayout.getLayout().equalsIgnoreCase("tabs") && cJRHomePageLayout.getHomePageItemList().size() > 0) {
                    arrayList.add(cJRHomePageLayout);
                }
            }
        }
        for (CJRHomePageLayout cJRHomePageLayout2 : this.mHomePageLayoutList) {
            if (cJRHomePageLayout2.getLayout() != null) {
                switch (AnonymousClass1.$SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.fromName(cJRHomePageLayout2.getLayout()).ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        if (cJRHomePageLayout2.getHomePageItemList().size() > 0) {
                            arrayList.add(cJRHomePageLayout2);
                        }
                        break;
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        arrayList.add(cJRHomePageLayout2);
                        break;
                }
            }
        }
        return arrayList;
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

    public void setHomePageLayoutList(ArrayList<CJRHomePageLayout> arrayList) {
        this.mHomePageLayoutList = arrayList;
    }

    public void setIsOrderDetailsExpanded(boolean z10) {
        this.isOrderDetailsExpanded = z10;
    }

    public void setmHomePageLayoutList(CJRHomePageLayout cJRHomePageLayout) {
        this.mHomePageLayoutList.add(cJRHomePageLayout);
    }

    public void setmHomePageLayoutList(ArrayList<CJRHomePageLayout> arrayList) {
        this.mHomePageLayoutList = arrayList;
    }
}
