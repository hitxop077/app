package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHomePageSlotItemV2 {

    @SerializedName("id")
    private String mId;

    @SerializedName("layout")
    private String mLayout;

    @SerializedName("layout_details")
    private CJRLayoutDetailV2 mLayoutDetails;

    @SerializedName("link")
    private String mLink;

    @SerializedName("name")
    private String mName;

    @SerializedName("attributes")
    private CJRLayoutDetailV2 mattribute;

    @SerializedName("mobile_layout")
    public ArrayList<CJRHomePageLayoutV2> mMobileLayout = new ArrayList<>();

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_VIEWS)
    public ArrayList<CJRHomePageLayoutV2> mHomePageLayoutList = new ArrayList<>();

    @SerializedName("slots")
    private ArrayList<CJRHomePageSlotItemV2> mHomePageSlotItemList = new ArrayList<>();

    /* JADX INFO: renamed from: net.one97.paytm.common.entity.shopping.CJRHomePageSlotItemV2$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType;

        static {
            int[] iArr = new int[LayoutType.values().length];
            $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType = iArr;
            try {
                iArr[LayoutType.LAYOUT_PRODUCT_GRID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_BRAND_PRODUCT_ROW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PRODUCT_ROW.ordinal()] = 3;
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
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_VIDEO_COROUSEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PHOTO_COROUSEL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SNIPPET_1.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SNIPPET_2.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CAROUSEL2.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SMART_LIST.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_TEXT_LINKS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_HORIZONTAL_TEXT_LIST.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_VIEW_PAGER.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_WALLET_OPTIONS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FOOTER_SOCIAL_ICONS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_CATEGORY_COROUSEL.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FOOTER_SELL_PARTNER_CONTACT_ICONS.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_SUCCESS_CARD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PENDING_CARD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_AUTO_CARD.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FAILURE_CARD.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_FOOTER_CARD.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_PAYMENT_CARD.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.LAYOUT_IGNORE_TYPE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
        }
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

    public CJRLayoutDetailV2 getMattribute() {
        return this.mattribute;
    }

    public ArrayList<CJRHomePageItem> getParentListForItem(String str, CJRHomePageItem cJRHomePageItem) {
        CJRHomePageItem cJRHomePageItem2;
        for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : this.mHomePageLayoutList) {
            ArrayList<CJRHomePageItem> homePageItemList = cJRHomePageLayoutV2.getHomePageItemList();
            if (homePageItemList.contains(cJRHomePageItem) && (cJRHomePageItem2 = homePageItemList.get(homePageItemList.indexOf(cJRHomePageItem))) != null && cJRHomePageItem2.getParentItem() != null && cJRHomePageItem.getParentItem() != null && cJRHomePageItem2.getParentItem().equalsIgnoreCase(cJRHomePageItem.getParentItem())) {
                return cJRHomePageLayoutV2.getHomePageItemList();
            }
        }
        return null;
    }

    public ArrayList<CJRHomePageLayoutV2> getPromotionImpression() {
        ArrayList<CJRHomePageLayoutV2> arrayList = new ArrayList<>();
        for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : this.mHomePageLayoutList) {
            int i10 = AnonymousClass1.$SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.fromName(cJRHomePageLayoutV2.getLayout()).ordinal()];
            if (i10 != 13 && i10 != 15) {
                switch (i10) {
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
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

    public ArrayList<CJRHomePageSlotItemV2> getmHomePageSlotItemList() {
        return this.mHomePageSlotItemList;
    }

    public String getmId() {
        return this.mId;
    }

    public String getmLayout() {
        return this.mLayout;
    }

    public CJRLayoutDetailV2 getmLayoutDetails() {
        return this.mLayoutDetails;
    }

    public String getmLink() {
        return this.mLink;
    }

    public ArrayList<CJRHomePageLayoutV2> getmMobileLayout() {
        return this.mMobileLayout;
    }

    public String getmName() {
        return this.mName;
    }

    public ArrayList<CJRHomePageLayoutV2> pageRowItems(boolean z10) {
        CJRHomePageItem cJRHomePageItem;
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
                switch (AnonymousClass1.$SwitchMap$net$one97$paytm$common$entity$shopping$LayoutType[LayoutType.fromName(cJRHomePageLayoutV3.getLayout()).ordinal()]) {
                    case 1:
                    case 2:
                        if (cJRHomePageLayoutV3.getHomePageItemList().size() > 0 && (cJRHomePageItem = cJRHomePageLayoutV3.getHomePageItemList().get(0)) != null && cJRHomePageItem.getMproducts() != null && cJRHomePageItem.getMproducts().size() > 0) {
                            arrayList.add(cJRHomePageLayoutV3);
                        }
                        break;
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
                        if (cJRHomePageLayoutV3.getHomePageItemList().size() > 0) {
                            arrayList.add(cJRHomePageLayoutV3);
                        }
                        break;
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
                    case 25:
                    case 26:
                    case 27:
                        arrayList.add(cJRHomePageLayoutV3);
                        break;
                }
            }
        }
        return arrayList;
    }

    public void setHomePageLayoutList(ArrayList<CJRHomePageLayoutV2> arrayList) {
        this.mHomePageLayoutList = arrayList;
    }

    public void setMattribute(CJRLayoutDetailV2 cJRLayoutDetailV2) {
        this.mattribute = cJRLayoutDetailV2;
    }

    public void setmHomePageLayoutList(ArrayList<CJRHomePageLayoutV2> arrayList) {
        this.mHomePageLayoutList = arrayList;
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

    public void setmLayoutDetails(CJRLayoutDetailV2 cJRLayoutDetailV2) {
        this.mLayoutDetails = cJRLayoutDetailV2;
    }

    public void setmLink(String str) {
        this.mLink = str;
    }

    public void setmMobileLayout(ArrayList<CJRHomePageLayoutV2> arrayList) {
        this.mMobileLayout = arrayList;
    }

    public void setmName(String str) {
        this.mName = str;
    }

    public void setmHomePageLayoutList(CJRHomePageLayoutV2 cJRHomePageLayoutV2) {
        this.mHomePageLayoutList.add(cJRHomePageLayoutV2);
    }
}
