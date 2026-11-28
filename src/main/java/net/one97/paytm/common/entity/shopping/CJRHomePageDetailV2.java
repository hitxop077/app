package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.brandStoreModels.CJRCategoryTree;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHomePageDetailV2 {

    @SerializedName("badge_image_url")
    private String mBadgeImageUrl;
    private String mFooterImageURL;

    @SerializedName("id")
    private String mId;

    @SerializedName("layout")
    private String mLayout;

    @SerializedName("layout_details")
    private CJRLayoutDetailV2 mLayoutDetails;

    @SerializedName("attributes")
    private CJRLayoutDetailV2 mattribute;

    @SerializedName("category_tree")
    private CJRCategoryTree mcategorytree;

    @SerializedName("mobile_layout")
    public ArrayList<CJRHomePageLayoutV2> mMobileLayout = new ArrayList<>();

    @SerializedName("slots")
    private ArrayList<CJRHomePageSlotItemV2> mHomePageSlotItemList = new ArrayList<>();

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_VIEWS)
    public ArrayList<CJRHomePageLayoutV2> mHomePageLayoutList = new ArrayList<>();

    /* JADX INFO: renamed from: net.one97.paytm.common.entity.shopping.CJRHomePageDetailV2$1, reason: invalid class name */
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
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_BRAND_PRODUCT_ROW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PRODUCT_GRID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL_1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL1.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL_FULL_WIDTH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL_ROW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL_2.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL2.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_VIDEO_COROUSEL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PHOTO_COROUSEL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SNIPPET_1.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SNIPPET_2.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SMART_LIST.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SMART_ICON_HEADER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_TICKER.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_C4_LARGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SMART_ICON_CAROUSEL.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SMART_ICON_VIDEO.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SMART_ICON_GROUP_GRID.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SMART_ICON_BUTTON.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_TEXT_LINKS.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_HORIZONTAL_TEXT_LIST.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_VIEW_PAGER.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_WALLET_OPTIONS.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FOOTER_SOCIAL_ICONS.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CATEGORY_COROUSEL.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FOOTER_SELL_PARTNER_CONTACT_ICONS.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SUCCESS_CARD.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PENDING_CARD.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_AUTO_CARD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FAILURE_CARD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FOOTER_CARD.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PAYMENT_CARD.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_IGNORE_TYPE.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PRODUCT_ROW_3XN.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PRODUCT_ROW_2XN.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PRODUCT_ROW_1XN.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_BANNER_2XN.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_BANNER_3XN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SQUARE_BANNER.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_THIN_BANNER.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_COLLAGE_3X.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_COLLAGE_5X.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_H1_BANNER.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SMART_ICON_GRID.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_BANNER_WITH_ROW.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_STORE_BANNER_ROW.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_STORE_PRODUCT_ROW.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL4.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_STORE_BANNER_WITH_BANNER_ROW.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_INFINITE_GRID.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CIRCULAR_PROGRESS_BAR.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_ACCORDION_VIEW.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
        }
    }

    public String getFooterImageURL() {
        return this.mFooterImageURL;
    }

    public ArrayList<CJRHomePageLayoutV2> getHomePageLayoutList() {
        return this.mHomePageLayoutList;
    }

    public ArrayList<CJRHomePageItem> getItemsForLayout(String str) {
        for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : this.mHomePageLayoutList) {
            if (cJRHomePageLayoutV2.getLayout().equalsIgnoreCase(str)) {
                return cJRHomePageLayoutV2.getHomePageItemList();
            }
        }
        return null;
    }

    public ArrayList<CJRHomePageItem> getItemsForProduct(String str) {
        for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : this.mHomePageLayoutList) {
            if (cJRHomePageLayoutV2.getName().equalsIgnoreCase(str)) {
                return cJRHomePageLayoutV2.getHomePageItemList();
            }
        }
        return null;
    }

    public CJRHomePageLayoutV2 getLayoutFromItem(CJRHomePageItem cJRHomePageItem) {
        CJRHomePageItem cJRHomePageItem2;
        try {
            for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : this.mHomePageLayoutList) {
                ArrayList<CJRHomePageItem> homePageItemList = cJRHomePageLayoutV2.getHomePageItemList();
                if (homePageItemList != null && cJRHomePageItem != null && homePageItemList.contains(cJRHomePageItem) && (cJRHomePageItem2 = homePageItemList.get(homePageItemList.indexOf(cJRHomePageItem))) != null && cJRHomePageItem2.getURLType() != null && cJRHomePageItem.getURLType() != null && cJRHomePageItem2.getURLType().equalsIgnoreCase(cJRHomePageItem.getURLType())) {
                    return cJRHomePageLayoutV2;
                }
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public CJRCategoryTree getMcategorytree() {
        return this.mcategorytree;
    }

    public ArrayList<CJRHomePageLayoutV2> getPromotionImpression() {
        ArrayList<CJRHomePageLayoutV2> arrayList = new ArrayList<>();
        for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : this.mHomePageLayoutList) {
            int i10 = AnonymousClass1.$SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.fromName(cJRHomePageLayoutV2.getLayout()).ordinal()];
            if (i10 != 22) {
                switch (i10) {
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        break;
                    default:
                        continue;
                }
            }
            if (cJRHomePageLayoutV2.getHomePageItemList().size() > 0) {
                arrayList.add(cJRHomePageLayoutV2);
            }
        }
        return arrayList;
    }

    public String getmBadgeImageUrl() {
        return this.mBadgeImageUrl;
    }

    public ArrayList<CJRHomePageSlotItemV2> getmHomePageSlotItemList() {
        return this.mHomePageSlotItemList;
    }

    public String getmId() {
        return this.mId;
    }

    public String getmLayout() {
        return this.mLayout;
    }

    public ArrayList<CJRHomePageLayoutV2> pageRowItems(boolean z10, boolean z11) {
        ArrayList<CJRHomePageLayoutV2> arrayList = new ArrayList<>();
        if (z10) {
            for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : this.mMobileLayout) {
                if (cJRHomePageLayoutV2.getLayout().equalsIgnoreCase("tabs") && cJRHomePageLayoutV2.getHomePageItemList().size() > 0) {
                    arrayList.add(cJRHomePageLayoutV2);
                }
            }
        }
        for (CJRHomePageLayoutV2 cJRHomePageLayoutV3 : this.mHomePageLayoutList) {
            if (cJRHomePageLayoutV3.getLayout() != null) {
                LayoutType layoutTypeFromName = LayoutType.fromName(cJRHomePageLayoutV3.getLayout());
                int[] iArr = AnonymousClass1.$SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType;
                switch (iArr[layoutTypeFromName.ordinal()]) {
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
                        if (cJRHomePageLayoutV3.getHomePageItemList().size() > 0) {
                            arrayList.add(cJRHomePageLayoutV3);
                        }
                        break;
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                        arrayList.add(cJRHomePageLayoutV3);
                        break;
                }
                if (z11) {
                    switch (iArr[layoutTypeFromName.ordinal()]) {
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                            if (cJRHomePageLayoutV3.getHomePageItemList().size() > 0) {
                                arrayList.add(cJRHomePageLayoutV3);
                            }
                            break;
                        case 54:
                            arrayList.add(cJRHomePageLayoutV3);
                            break;
                    }
                }
            }
        }
        return arrayList;
    }

    public void setFooterImageURL(String str) {
        this.mFooterImageURL = str;
    }

    public void setHomePageLayoutList(ArrayList<CJRHomePageLayoutV2> arrayList) {
        this.mHomePageLayoutList = arrayList;
    }

    public void setLayout(String str) {
        this.mLayout = str;
    }

    public void setMcategorytree(CJRCategoryTree cJRCategoryTree) {
        this.mcategorytree = cJRCategoryTree;
    }

    public void setmBadgeImageUrl(String str) {
        this.mBadgeImageUrl = str;
    }

    public void setmHomePageLayoutList(CJRHomePageLayoutV2 cJRHomePageLayoutV2) {
        this.mHomePageLayoutList.add(cJRHomePageLayoutV2);
    }

    public void setmHomePageSlotItemList(ArrayList<CJRHomePageSlotItemV2> arrayList) {
        this.mHomePageSlotItemList = arrayList;
    }

    public void setmId(String str) {
        this.mId = str;
    }

    public void setmLayout(String str) {
        this.mLayout = str;
    }
}
