package net.one97.storefront.modal.sfcommon;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import java.util.TreeMap;
import net.one97.storefront.BR;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.internal.SFVerticalDataFormatter;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.extension.StringExtensionKt;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.ProgrammaticAdsItemHydrator;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.SmartArrayList;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.utils.ValidateViewResponse;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class View extends androidx.databinding.MY3jR implements Serializable {
    public static final String KEY_ALL_SEOURL = "see_all_url";
    public static final String KEY_ALL_SEO_SEOURL = "see_all_seourl";
    public static final String KEY_ID = "id";
    public static final String KEY_IMAGE_URL = "image_url";
    public static final String KEY_ITEMS = "items";
    public static final String KEY_LANDING_PAGE_META_FLAG = "landing_page_meta_flag";
    public static final String KEY_MANAGE_BY_ENGAGE = "manage_by_engage";
    public static final String KEY_MAX_ITEMS = "no_of_rows";
    public static final String KEY_RATING_REVIEW = "review_rating";
    public static final String KEY_SEARCH_TERM = "search_term";
    public static final String KEY_SEOURL = "seourl";
    public static final String KEY_SHOW_MORE_TEXT = "viewall_label";
    public static final String KEY_START_TIME = "start_time";
    public static final String KEY_STORE_INFO = "store_info";
    public static final String KEY_SUBTITLE = "subtitle";
    public static final String KEY_TITLE = "title";
    public static final String KEY_TYPE = "type";
    public static final String KEY_URL_TYPE = "url_type";
    private static final Map<String, Integer> MIN_ITEM_SIZE;

    @SerializedName("acsblty")
    private Accessibility accessibility;
    private String adRequestId;

    @SerializedName("auto_scroll")
    private Object autoScroll;

    @SerializedName(Item.KEY_CLASS)
    private String className;
    private List<Item> collapsedList;

    @SerializedName("container_size")
    private String containerSize;
    private Object customModel;

    @SerializedName("datasources")
    private List<ViewDataSource> dataSources;

    @SerializedName("display_type")
    private String displayType;

    @SerializedName("dwell_time")
    private float dwellTime;

    @SerializedName("end_time")
    private String endTime;
    private List<Item> expandedList;

    @SerializedName("footer")
    private Footer footer;
    private String funnelSource;

    @SerializedName("ga_data")
    private Map<String, Object> gaData;
    private String gaKey;

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
    private Header header;

    @SerializedName("is_bg_active")
    private Object isBGActive;
    private boolean isCacheResponse;

    @SerializedName("is_followed_feed_on")
    private Object isFollowedFeedOn;

    @SerializedName("is_ga_added")
    private Object isGaAdded;

    @SerializedName("is_smart_header_v2")
    private Object isSmartHeaderV2;

    @SerializedName("is_tooltip_shown")
    private boolean isTooltipShown;
    private boolean isViewAlreadyExpanded;

    @SerializedName("is_view_expanded")
    private Object isViewExpanded;
    private boolean isWidgetExpanded;

    @SerializedName("layout")
    private ViewLayoutDetails layout;

    @SerializedName("config")
    private Object mExternalConfig;
    private transient ExternalProcessingState mExternalState;

    @SerializedName("id")
    private Long mId;

    @SerializedName("image_url")
    private String mImageUrl;

    @SerializedName("items")
    public List<Item> mItems;

    @SerializedName(KEY_LANDING_PAGE_META_FLAG)
    private Long mLandingPageMetaFlag;

    @SerializedName(KEY_MANAGE_BY_ENGAGE)
    private Long mManageByEngage;

    @SerializedName("meta_layout")
    private MetaLayout mMetaLayout;

    @SerializedName("search_term")
    private String mSearchTerm;

    @SerializedName(KEY_ALL_SEO_SEOURL)
    private String mSeeAllSeoUrl;

    @SerializedName(KEY_ALL_SEOURL)
    private String mSeeAllUrl;
    private String mSegmentationSource;

    @SerializedName("seourl")
    private String mSeourl;

    @SerializedName("start_time")
    private String mStartTime;

    @SerializedName("subtitle")
    private String mSubtitle;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("type")
    private String mType;
    private View mView;

    @SerializedName("viewItems")
    private List<Item> mViewItems;

    @SerializedName("view_tag")
    private String mViewTag;

    @SerializedName(KEY_MAX_ITEMS)
    private int maxRowShown;

    @SerializedName("meta")
    private SFJsonObject meta;
    private transient MetaDetails metaDetails;
    private String offerTag;
    private SFUtils.BannerOrientation orientation;
    String pageBgColor;
    private SFJsonObject pageExp;
    private SFJsonObject pageMeta;
    private String parentId;
    private String parentPos;
    private transient Properties properties;

    @SerializedName("properties")
    private SFJsonObject propertiesMap;

    @SerializedName(KEY_RATING_REVIEW)
    private CJRRatingReview ratingReview;

    @SerializedName(Item.KEY_TAG)
    private String refreshTag;
    private ArrayList<String> refreshTags;
    private boolean requireExternalItems;
    private String sanitizeTime;
    private String serverTime;

    @SerializedName(KEY_SHOW_MORE_TEXT)
    private String showMoreLabel;
    private transient CharSequence spannableTitle;
    private transient HashMap<Object, Object> stateMap;

    @SerializedName(KEY_STORE_INFO)
    private CJRStoreInfo storeInfo;
    private String storefrontId;

    @SerializedName("storefront_ui_type")
    private String storefrontUiType;

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_VIEWS)
    private ArrayList<View> subViews;

    @SerializedName("tag_required")
    private int tagRequired;

    @SerializedName("tip_uid")
    private String tipUid;

    @SerializedName("tip_view_id")
    private String tipViewId;

    @SerializedName("tips")
    private List<Item> tips;

    @SerializedName("tooltip_map")
    private HashMap<String, ArrayList<Item>> tooltipMap;

    @SerializedName("url_type")
    private String urlType;
    private SFJsonObject userContext;
    private String verticalName;

    @SerializedName("experiment")
    private SFJsonObject viewExp;

    @SerializedName("viewItems_view_id")
    private Long viewItemViewId;

    @SerializedName("viewItems_type")
    private String viewItemsType;

    @SerializedName("item_layout")
    private SFJsonObject viewLayout;

    @SerializedName("view_tab")
    private ViewTab viewTab;
    public CJRCommonNetworkCall.VerticalId verticalId = null;
    protected SortedMap<Integer, List<Item>> mWalletStripMap = new TreeMap();
    private int lastItemPosition = -1;

    @SerializedName("show_product_price")
    private Object showProductPrice = Boolean.TRUE;

    /* JADX INFO: compiled from: Obfuscated */
    public enum ExternalProcessingState {
        NONE,
        STARTED,
        PROCESSED
    }

    static {
        HashMap map = new HashMap();
        map.put(ViewHolderFactory.TYPE_BANNER_2XN, 1);
        map.put(ViewHolderFactory.TYPE_BANNER_3XN, 2);
        MIN_ITEM_SIZE = Collections.unmodifiableMap(map);
    }

    public View() {
        Boolean bool = Boolean.FALSE;
        this.isFollowedFeedOn = bool;
        this.propertiesMap = new SFJsonObject();
        this.meta = new SFJsonObject();
        this.isViewExpanded = bool;
        this.isViewAlreadyExpanded = false;
        this.verticalName = "";
        this.mExternalState = ExternalProcessingState.NONE;
        this.orientation = SFUtils.BannerOrientation.HORIZONTAL;
        this.isWidgetExpanded = false;
        this.pageBgColor = null;
    }

    private void copyViewLevelLayoutToItemLayout(Item item) {
        if (getViewLayout() != null) {
            if (item.getLayout() == null) {
                item.setLayout(new Item.LayoutData());
            }
            item.getLayout().copyPropertiesFromJson(getViewLayout());
        }
    }

    private String getAppendedViewId(boolean z10, String str, Long l10, boolean z11) {
        if (!StringUtils.isEmpty(str)) {
            if (str.equals(String.valueOf(l10))) {
                return str;
            }
            return str + "_" + l10;
        }
        if (z11) {
            return l10 + "_" + getTipViewId();
        }
        if (!z10) {
            return String.valueOf(l10);
        }
        return l10 + "_" + getViewItemViewId();
    }

    public static String getKeyId() {
        return "id";
    }

    private HashMap<String, HashMap<String, ArrayList<Item>>> getTooltipMapFromList(List<Item> list) {
        ArrayList<Item> orDefault;
        HashMap<String, HashMap<String, ArrayList<Item>>> map = new HashMap<>();
        if (list != null && !list.isEmpty()) {
            for (Item item : list) {
                if (StringUtils.isEmpty(item.getTipUid()) || !isValidToolTipType(item.getItemType())) {
                    item.getItemType();
                    item.getTipUid();
                    item.setTipUid(null);
                } else if (this.mExternalConfig == null || !item.getItemType().equalsIgnoreCase("walkthrough")) {
                    HashMap<String, ArrayList<Item>> orDefault2 = map.getOrDefault(item.getTipUid(), new HashMap<>());
                    if (orDefault2 != null && (orDefault = orDefault2.getOrDefault(item.getItemType(), new ArrayList<>())) != null) {
                        orDefault.add(item);
                        orDefault2.put(item.getItemType(), orDefault);
                    }
                    map.put(item.getTipUid(), orDefault2);
                } else {
                    getType();
                }
            }
        }
        map.toString();
        return map;
    }

    private boolean isItemTooltipType(Item item) {
        return "auto".equals(item.getItemType()) || "walkthrough".equals(item.getItemType()) || "highlight".equals(item.getItemType());
    }

    private boolean isValidToolTipType(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(str, "walkthrough") || TextUtils.equals(str, "auto") || TextUtils.equals(str, "highlight");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$traverseChildItems$0(List list) {
        logDeletedItems(list, this);
    }

    private void logDeletedItems(List<Item> list, View view) {
        Iterator<Item> it2 = list.iterator();
        while (it2.hasNext()) {
            SFArtifact.getInstance().getCommunicationListener().logErrorResponse(102, new HashMap<String, String>(it2.next(), view) { // from class: net.one97.storefront.modal.sfcommon.View.4
                final /* synthetic */ Item val$item;
                final /* synthetic */ View val$view;

                {
                    this.val$item = item;
                    this.val$view = view;
                    put("response_type", item.getmId());
                    put("product_id", String.valueOf(view.getId()));
                    put("mid", item.getCtCampaignId());
                    put(SFConstants.RESPONSE_SIZE, item.getmGaCategory());
                    put(SFConstants.KIBANA_LOG_TYPE, SFConstants.LOG_EVENT_WITHOUT_ITEM_TYPE);
                }
            });
        }
    }

    private void setViewData(View view, boolean z10) {
        view.setPageParams(this.storefrontId, this.adRequestId, this.serverTime, this.sanitizeTime, this.verticalName, this.funnelSource, this.metaDetails);
        view.setGaKey(this.gaKey);
        view.setStorefrontUiType(this.storefrontUiType);
        view.setItemData(z10);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v45 */
    /* JADX WARN: Type inference failed for: r15v46 */
    /* JADX WARN: Type inference failed for: r15v47 */
    /* JADX WARN: Type inference failed for: r15v48 */
    /* JADX WARN: Type inference failed for: r15v49 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r26v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void traverseChildItems(List<Item> list, boolean z10, boolean z11, HashMap<String, HashMap<String, ArrayList<Item>>> map, List<TooltipItemAddressModel> list2) {
        ?? r10;
        ?? r15;
        ?? r11;
        ?? r16;
        ?? r17;
        String str;
        ArrayList arrayList;
        int i10;
        int i11;
        String str2 = "auto";
        String type = getType();
        String className = getClassName();
        String imageUrl = getImageUrl();
        String title = getTitle();
        String str3 = getmSearchTerm();
        String str4 = getmSegmentationSource();
        try {
            ListIterator<Item> listIterator = list.listIterator();
            ArrayList arrayList2 = new ArrayList();
            Object obj = "Unexpected exception";
            try {
                HashSet hashSet = new HashSet();
                ?? r18 = "View";
                int i12 = 0;
                ?? r19 = obj;
                while (listIterator.hasNext()) {
                    try {
                        Item next = listIterator.next();
                        try {
                            if (next != null) {
                                SFVerticalDataFormatter.Companion companion = SFVerticalDataFormatter.INSTANCE;
                                ArrayList arrayList3 = arrayList2;
                                boolean zCheckVisibility = companion.checkVisibility(next.getCustomProperties());
                                r17 = zCheckVisibility;
                                if (zCheckVisibility) {
                                    if (z11 == 0) {
                                        boolean zIsValidItem = WidgetLayoutType.INSTANCE.isValidItem(this, next, z10);
                                        r17 = zIsValidItem;
                                        if (zIsValidItem) {
                                        }
                                        str = type;
                                        i10 = i12;
                                        arrayList = arrayList3;
                                        arrayList.add(next);
                                        listIterator.remove();
                                    }
                                    companion.formatData(next);
                                    Item expIds = SFUtils.INSTANCE.setExpIds(next, this);
                                    expIds.setParentType(type);
                                    String str5 = this.gaKey;
                                    if (str5 != null) {
                                        expIds.setScreenName(str5);
                                    }
                                    expIds.setNetworkVerticalName(this.verticalId);
                                    expIds.setVerticalName(this.verticalName);
                                    expIds.setmClassName(className);
                                    expIds.setParentImageUrl(imageUrl);
                                    expIds.setParentTitle(title);
                                    if (z11 != 0) {
                                        expIds.setParentViewItemViewType(getViewItemsType());
                                    }
                                    List<ViewDataSource> list3 = this.dataSources;
                                    if (list3 != null && list3.size() > 0) {
                                        if (this.dataSources.get(0) != null) {
                                            expIds.setContainerinstatnceid(this.dataSources.get(0).getContainerInstanceId());
                                        }
                                    }
                                    str = type;
                                    expIds.setParentId(getAppendedViewId(z11, getParentId(), getId(), isItemTooltipType(expIds)), getId());
                                    expIds.setStorefrontId(this.storefrontId);
                                    expIds.setAdRequestId(this.adRequestId);
                                    expIds.setContainerSize(this.containerSize);
                                    expIds.serverTime = this.serverTime;
                                    expIds.sanitizeTime = this.sanitizeTime;
                                    expIds.setItemListSize(list.size());
                                    expIds.setViewTag(getmViewTag());
                                    expIds.setmSearchTerm(str3);
                                    expIds.setSegmentationSource(str4);
                                    expIds.setParentProperty(SFConstants.VIEW_PROPERTIES, getProperties());
                                    expIds.setParentProperty(SFConstants.VIEW_PROPERTIES_MAP, getPropertiesMap());
                                    expIds.setCacheData(z10);
                                    expIds.setGAComplianceEnabled(getIsGaComplianceEnabled());
                                    expIds.setStorefrontUiType(this.storefrontUiType);
                                    expIds.setFunnelSource(this.funnelSource);
                                    expIds.getStateMap().put(SFConstants.SF_META_DETAILS, this.metaDetails);
                                    expIds.getStateMap().put(SFConstants.IS_CONFIG_PRESENT, Boolean.valueOf(this.mExternalConfig != null));
                                    if (expIds.getFetchProgrammatic() && Boolean.TRUE.equals(expIds.getStateMap().get(SFConstants.IS_CONFIG_PRESENT)) && !"success".equals(expIds.getStateMap().get(SFConstants.CONFIG_STATUS))) {
                                        expIds.setAdType(null);
                                    }
                                    ProgrammaticAdsItemHydrator.INSTANCE.hydrateIfNeeded(expIds);
                                    if (z11 == 0) {
                                        if (this.tagRequired == 1 || ViewHolderFactory.TYPE_SMART_ICON_LIST.equalsIgnoreCase(getType())) {
                                            Item.LayoutData layoutData = expIds.mLayout;
                                            if (layoutData == null || StringUtils.isEmpty(layoutData.mLabel)) {
                                                i11 = 1;
                                                i10 = i12;
                                            } else {
                                                i11 = 1;
                                                if (ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN.equalsIgnoreCase(getType()) || ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN_V2.equalsIgnoreCase(getType()) || ViewHolderFactory.TYPE_SMART_ICON_LIST.equalsIgnoreCase(getType())) {
                                                    i10 = i12;
                                                    hashSet.add(1);
                                                } else {
                                                    i10 = i12;
                                                    hashSet.add(Integer.valueOf(i10 / ValidateViewResponse.getColumnMultiplier(expIds)));
                                                }
                                            }
                                        } else {
                                            i11 = 1;
                                            i10 = i12;
                                        }
                                        expIds.setListPosition(i10);
                                        if (ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL.equalsIgnoreCase(getType()) && !TextUtils.isEmpty(expIds.getmName()) && !TextUtils.isEmpty(expIds.getmTitle())) {
                                            hashSet.add(Integer.valueOf(i11));
                                        }
                                        expIds.setLabelHelperSet(hashSet);
                                    } else {
                                        i10 = i12;
                                    }
                                    if (z10 == 0 && !isItemTooltipType(expIds)) {
                                        HashMap<String, ArrayList<Item>> orDefault = map.getOrDefault(expIds.getTipUid(), new HashMap<>());
                                        if (orDefault != null && !orDefault.isEmpty()) {
                                            expIds.setTooltipMap(orDefault);
                                        }
                                        expIds.getParentType();
                                        expIds.getmId();
                                        Objects.toString(orDefault);
                                        Objects.toString(expIds.getTooltipMap());
                                        if (expIds.getTooltipMap() != null && expIds.getTooltipMap().get("walkthrough") != null && !expIds.getTooltipMap().get("walkthrough").isEmpty()) {
                                            list2.add(new TooltipItemAddressModel(z11 != 0 ? TooltipItemAddressModel.TYPE_VIEW_ITEM : TooltipItemAddressModel.TYPE_ITEM, i10));
                                        } else if (expIds.getTooltipMap() != null && expIds.getTooltipMap().get(str2) != null && !expIds.getTooltipMap().get(str2).isEmpty()) {
                                            getStateMap().put(SFConstants.IS_AUTO_TOOLTIP_PRESENT, Boolean.TRUE);
                                            expIds.getParentType();
                                            expIds.getmId();
                                        }
                                    }
                                    if (z11 == 0) {
                                        copyViewLevelLayoutToItemLayout(expIds);
                                    }
                                    arrayList = arrayList3;
                                } else {
                                    str = type;
                                    i10 = i12;
                                    arrayList = arrayList3;
                                    arrayList.add(next);
                                    try {
                                        listIterator.remove();
                                    } catch (Exception e10) {
                                        ?? r12 = r19;
                                        ?? r110 = r18;
                                        LogUtils.e(r110, r12, e10);
                                        SFArtifact.getInstance().getCommunicationListener().logErrorResponse(102, new HashMap<String, String>(next) { // from class: net.one97.storefront.modal.sfcommon.View.2
                                            final /* synthetic */ Item val$finalItem;

                                            {
                                                this.val$finalItem = next;
                                                put(SFConstants.ITEM_SIZE, next.getItemListSize() + "");
                                                put("name", next.getmName());
                                                put(SFConstants.WIDGET_TYPE, next.getItemType());
                                                put("parent_item_type", next.getParentViewItemViewType() + "");
                                                put("response_type", next.getmId());
                                                put("parent_item_type", next.getAdRequestId());
                                                put("mid", next.getCtCampaignId());
                                                put(SFConstants.RESPONSE_SIZE, next.getmGaCategory());
                                                put(SFConstants.KIBANA_LOG_TYPE, SFConstants.CONCURRENT_MODIFICATION_TYPE);
                                            }
                                        });
                                        z11 = r12;
                                        r17 = r110;
                                    }
                                }
                                i12 = i10 + 1;
                                r18 = r17;
                                str2 = str2;
                                type = str;
                                arrayList2 = arrayList;
                                r19 = z11;
                            } else {
                                str = type;
                                arrayList = arrayList2;
                                i10 = i12;
                            }
                            i12 = i10 + 1;
                            r18 = r17;
                            str2 = str2;
                            type = str;
                            arrayList2 = arrayList;
                            r19 = z11;
                        } catch (ConcurrentModificationException e11) {
                            e = e11;
                            r11 = z11;
                            r16 = r17;
                            LogUtils.e(r16, r11, e);
                            SFUtils.sendCustomEventForCrash(new HashMap<String, Object>() { // from class: net.one97.storefront.modal.sfcommon.View.3
                                {
                                    put("event_label", SFConstants.CONCURRENT_MODIFICATION_TYPE);
                                }
                            });
                            LogUtils.printStackTrace(e);
                            return;
                        } catch (Exception e12) {
                            e = e12;
                            r10 = z11;
                            r15 = r17;
                            LogUtils.e(r15, r10, e);
                            LogUtils.printStackTrace(e);
                            return;
                        }
                        z11 = r19;
                        r17 = r18;
                    } catch (ConcurrentModificationException e13) {
                        e = e13;
                        r11 = r19;
                        r16 = r18;
                    } catch (Exception e14) {
                        e = e14;
                        r10 = r19;
                        r15 = r18;
                    }
                }
                final ArrayList arrayList4 = arrayList2;
                z11 = r19;
                r17 = r18;
                if (arrayList4.isEmpty()) {
                    return;
                }
                Utils.runBGTask(new Runnable() { // from class: net.one97.storefront.modal.sfcommon.U080F
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.lambda$traverseChildItems$0(arrayList4);
                    }
                });
            } catch (ConcurrentModificationException e15) {
                e = e15;
                r16 = "View";
                r11 = obj;
            } catch (Exception e16) {
                e = e16;
                r15 = "View";
                r10 = obj;
            }
        } catch (ConcurrentModificationException e17) {
            e = e17;
            r11 = "Unexpected exception";
            r16 = "View";
        } catch (Exception e18) {
            e = e18;
            r10 = "Unexpected exception";
            r15 = "View";
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof View) {
            View view = (View) obj;
            if (view.getType() != null && view.getId() != null && !isSmartHeaderV2()) {
                return getType().equals(view.getType()) && getId().equals(view.getId());
            }
            if (getmView() != null && !TextUtils.isEmpty(getmView().getType()) && getmView().getType().equals(view.getType()) && getmView().getId().equals(view.getId())) {
                return true;
            }
        }
        return false;
    }

    public Object fetchUserContextInfoFromSource() {
        try {
            return StringExtensionKt.fetchFromJsonPath((String) ((LinkedTreeMap) getExternalConfig()).get("source_field"), new JSONObject(this.userContext.toString()));
        } catch (Exception e10) {
            LogUtils.e("View", "Unexpected exception", e10);
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    public void generateProperties() {
        setProperties(this.propertiesMap);
        getType();
        Properties properties = this.properties;
        Objects.toString(properties != null ? properties.getExperiments() : "NULL");
    }

    public Accessibility getAccessibility() {
        return this.accessibility;
    }

    public String getAdRequestId() {
        return this.adRequestId;
    }

    public boolean getAutoScroll() {
        return SFUtils.INSTANCE.parseObject(this.autoScroll);
    }

    public String getClassName() {
        return this.className;
    }

    public List<Item> getCollapsedList() {
        return this.collapsedList;
    }

    public long getComputedHash() {
        return Objects.hash(this.mItems, this.mViewItems, this.mImageUrl, this.viewItemsType, this.mMetaLayout, this.mSeourl, this.mStartTime, this.mSubtitle, this.mTitle, Integer.valueOf(this.maxRowShown), getProperties(), getPropertiesMap(), getMeta(), Long.valueOf(ExtensionUtils.INSTANCE.getComputedHash(this.subViews)), this.mExternalConfig, this.viewLayout, Boolean.valueOf(this.requireExternalItems), Float.valueOf(this.dwellTime), this.autoScroll, this.viewTab, this.tips, this.customModel);
    }

    public String getContainerSize() {
        return this.containerSize;
    }

    public Object getCustomModel() {
        return this.customModel;
    }

    public List<ViewDataSource> getDataSources() {
        return this.dataSources;
    }

    public String getDisplayType() {
        return this.displayType;
    }

    public float getDwellTime() {
        return this.dwellTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public List<Item> getExpandedList() {
        return this.expandedList;
    }

    public Object getExternalConfig() {
        return this.mExternalConfig;
    }

    public ExternalProcessingState getExternalState() {
        return this.mExternalState;
    }

    public Footer getFooter() {
        return this.footer;
    }

    public Map<String, Object> getGaData() {
        return this.gaData;
    }

    public String getGaKey() {
        return this.gaKey;
    }

    public Header getHeader() {
        return this.header;
    }

    public Long getId() {
        return this.mId;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public boolean getIsGaComplianceEnabled() {
        return SFUtils.INSTANCE.parseObject(Boolean.valueOf(getProperties() != null && getProperties().isGaComplianceEnabled()));
    }

    public List<Item> getItems() {
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        }
        return this.mItems;
    }

    public Long getLandingPageMetaFlag() {
        return this.mLandingPageMetaFlag;
    }

    public int getLastItemPosition() {
        return this.lastItemPosition;
    }

    public ViewLayoutDetails getLayout() {
        return this.layout;
    }

    public Long getManageByEngage() {
        return this.mManageByEngage;
    }

    public int getMaxItemsShown() {
        return this.maxRowShown;
    }

    public SFJsonObject getMeta() {
        return this.meta;
    }

    public int getMinItemSize(String str) {
        Map<String, Integer> map = MIN_ITEM_SIZE;
        if (map == null || !map.containsKey(str)) {
            return 0;
        }
        return map.get(str).intValue();
    }

    public String getOfferTag() {
        return this.offerTag;
    }

    public SFUtils.BannerOrientation getOrientation() {
        return this.orientation;
    }

    public String getPageBgColor() {
        return this.pageBgColor;
    }

    public SFJsonObject getPageExp() {
        return this.pageExp;
    }

    public SFJsonObject getPageMeta() {
        return this.pageMeta;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getParentPos() {
        return this.parentPos;
    }

    @Deprecated(since = "Please start using view.propertiesMap() which has support for free json")
    public Properties getProperties() {
        if (this.properties == null && !this.propertiesMap.isEmpty()) {
            setProperties(this.propertiesMap);
        }
        return this.properties;
    }

    public SFJsonObject getPropertiesMap() {
        return this.propertiesMap;
    }

    public CJRRatingReview getRatingReview() {
        return this.ratingReview;
    }

    public String getRefreshTag() {
        return this.refreshTag;
    }

    public ArrayList<String> getRefreshTags() {
        if (this.refreshTags == null) {
            this.refreshTags = new ArrayList<>();
            String refreshTag = getRefreshTag();
            if (!StringUtils.isEmpty(refreshTag)) {
                this.refreshTags.addAll(Arrays.asList(refreshTag.split(",")));
            }
        }
        return this.refreshTags;
    }

    public String getSeourl() {
        return this.mSeourl;
    }

    public String getShowMoreLabel() {
        return this.showMoreLabel;
    }

    public SortedMap<Integer, List<Item>> getSmartItems() {
        return this.mWalletStripMap;
    }

    public CharSequence getSpannableTitle() {
        return this.spannableTitle;
    }

    public String getStartTime() {
        return this.mStartTime;
    }

    public HashMap<Object, Object> getStateMap() {
        if (this.stateMap == null) {
            this.stateMap = new HashMap<Object, Object>() { // from class: net.one97.storefront.modal.sfcommon.View.1
                {
                    put(SFConstants.SHOW_SHIMMER, Boolean.valueOf(View.this.getExternalConfig() != null));
                }
            };
        }
        return this.stateMap;
    }

    public CJRStoreInfo getStoreInfo() {
        return this.storeInfo;
    }

    public String getStorefrontId() {
        return this.storefrontId;
    }

    public String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public ArrayList<View> getSubViews() {
        return this.subViews;
    }

    public String getSubtitle() {
        return this.mSubtitle;
    }

    public String getTipUid() {
        String str = this.tipUid;
        return str != null ? str.toLowerCase() : str;
    }

    public String getTipViewId() {
        return this.tipViewId;
    }

    public List<Item> getTips() {
        return this.tips;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public Map<String, ArrayList<Item>> getTooltipMap() {
        return this.tooltipMap;
    }

    public String getType() {
        return this.mType;
    }

    public String getUrlType() {
        return this.urlType;
    }

    public SFJsonObject getUserContext() {
        return this.userContext;
    }

    public CJRCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    public String getVerticalName() {
        return this.verticalName;
    }

    public SFJsonObject getViewExp() {
        return this.viewExp;
    }

    public Long getViewItemViewId() {
        return this.viewItemViewId;
    }

    public String getViewItemsType() {
        return this.viewItemsType;
    }

    public SFJsonObject getViewLayout() {
        return this.viewLayout;
    }

    public ViewTab getViewTab() {
        return this.viewTab;
    }

    public MetaLayout getmMetaLayout() {
        return this.mMetaLayout;
    }

    public String getmSearchTerm() {
        return this.mSearchTerm;
    }

    public String getmSeeAllSeoUrl() {
        return this.mSeeAllSeoUrl;
    }

    public String getmSeeAllUrl() {
        return this.mSeeAllUrl;
    }

    public String getmSegmentationSource() {
        return this.mSegmentationSource;
    }

    public View getmView() {
        return this.mView;
    }

    public List<Item> getmViewItems() {
        return this.mViewItems;
    }

    public String getmViewTag() {
        return this.mViewTag;
    }

    public int hashCode() {
        return Objects.hash(getType(), getId());
    }

    public boolean isBGActive() {
        return SFUtils.INSTANCE.parseObject(this.isBGActive);
    }

    public boolean isCacheResponse() {
        return this.isCacheResponse;
    }

    public boolean isFollowedFeedOn() {
        return SFUtils.INSTANCE.parseObject(this.isFollowedFeedOn);
    }

    public boolean isGaAdded() {
        return SFUtils.INSTANCE.parseObject(this.isGaAdded);
    }

    public boolean isRequireExternalItems() {
        return this.requireExternalItems;
    }

    public boolean isScrollReminderShowCrossEnabled() {
        SFJsonObject sFJsonObject = this.propertiesMap;
        if (sFJsonObject == null || sFJsonObject.isEmpty()) {
            return false;
        }
        return SFUtils.INSTANCE.parseObject(this.propertiesMap.get("show_cross"));
    }

    public boolean isShowOnlyViewAllData() {
        return (getViewTab() == null || TextUtils.isEmpty(getViewTab().getLabel())) ? false : true;
    }

    public boolean isShowProductPrice() {
        return SFUtils.INSTANCE.parseObject(this.showProductPrice);
    }

    public boolean isSmartHeaderV2() {
        return SFUtils.INSTANCE.parseObject(this.isSmartHeaderV2);
    }

    public boolean isTooltipShown() {
        return this.isTooltipShown;
    }

    public boolean isValidVewAllData() {
        return (getViewTab() == null || TextUtils.isEmpty(getViewTab().getUrl()) || TextUtils.isEmpty(getViewTab().getLabel())) ? false : true;
    }

    public boolean isViewAlreadyExpanded() {
        return this.isViewAlreadyExpanded;
    }

    public boolean isViewExpanded() {
        return SFUtils.INSTANCE.parseObject(this.isViewExpanded);
    }

    public boolean isWidgetExpanded() {
        return this.isWidgetExpanded;
    }

    public void resetmExternalConfig() {
        this.mExternalConfig = null;
    }

    public void setAccessibility(Accessibility accessibility) {
        this.accessibility = accessibility;
    }

    public void setAdRequestId(String str) {
        this.adRequestId = str;
    }

    public void setAutoScroll(String str) {
        this.autoScroll = str;
    }

    public void setBGActive(Object obj) {
        this.isBGActive = obj;
    }

    public void setClassName(String str) {
        this.className = str;
    }

    public void setCollapsedList(List<Item> list) {
        this.collapsedList = list;
    }

    public void setContainerSize(String str) {
        this.containerSize = str;
    }

    public void setCustomModel(Object obj) {
        this.customModel = obj;
    }

    public void setDataSources(List<ViewDataSource> list) {
        this.dataSources = list;
    }

    public void setDisplayType(String str) {
        this.displayType = str;
    }

    public void setDwellTime(float f10) {
        this.dwellTime = f10;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public void setExpanded(boolean z10) {
        this.isViewExpanded = Boolean.valueOf(z10);
    }

    public void setExpandedList(List<Item> list) {
        this.expandedList = list;
    }

    public void setExternalState(ExternalProcessingState externalProcessingState) {
        this.mExternalState = externalProcessingState;
    }

    public void setFollowedFeedOn(boolean z10) {
        this.isFollowedFeedOn = Boolean.valueOf(z10);
    }

    public void setFooter(Footer footer) {
        this.footer = footer;
    }

    public void setGaAdded(boolean z10) {
        this.isGaAdded = Boolean.valueOf(z10);
    }

    public void setGaData(Map<String, Object> map) {
        this.gaData = map;
    }

    public void setGaKey(String str) {
        this.gaKey = str;
    }

    public void setHeader(Header header) {
        this.header = header;
    }

    public void setId(Long l10) {
        this.mId = l10;
    }

    public void setImageUrl(String str) {
        this.mImageUrl = str;
    }

    public void setIsCacheResponse(boolean z10) {
        this.isCacheResponse = z10;
    }

    public void setItemData(boolean z10) {
        View view;
        boolean z11;
        HashMap<String, ArrayList<Item>> orDefault;
        SFVerticalDataFormatter.INSTANCE.formatData(this);
        HashMap<String, HashMap<String, ArrayList<Item>>> map = new HashMap<>();
        if (!z10 && (orDefault = (map = getTooltipMapFromList(getTips())).getOrDefault(getTipUid(), new HashMap<>())) != null && !orDefault.isEmpty()) {
            setTooltipMap(orDefault);
        }
        HashMap<String, HashMap<String, ArrayList<Item>>> map2 = map;
        map2.toString();
        SmartArrayList smartArrayList = new SmartArrayList();
        List<Item> list = this.mItems;
        if (list != null) {
            view = this;
            z11 = z10;
            view.traverseChildItems(list, z11, false, map2, smartArrayList);
            if (ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN.equalsIgnoreCase(getType())) {
                ValidateViewResponse.getList(SFArtifact.getInstance().getContext(), this);
            }
        } else {
            view = this;
            z11 = z10;
        }
        List<Item> list2 = view.mViewItems;
        if (list2 != null) {
            view.traverseChildItems(list2, z11, true, map2, smartArrayList);
        }
        List<Item> list3 = view.tips;
        if (list3 != null) {
            view.traverseChildItems(list3, z11, true, map2, smartArrayList);
        }
        View view2 = view.mView;
        if (view2 != null) {
            setViewData(view2, z11);
        }
        try {
            HashMap<Object, Object> map3 = view.stateMap;
            boolean objectToBoolean = map3 != null ? SFUtils.INSTANCE.parseObjectToBoolean(map3.getOrDefault(SFConstants.SKIP_SUBVIEW_VALIDATION, Boolean.FALSE)) : false;
            ArrayList<View> arrayList = view.subViews;
            if (arrayList != null && arrayList.size() > 0 && !objectToBoolean) {
                if (SFUtils.isReccoPresent(view.subViews.get(0))) {
                    view.subViews.get(0).setItems(new RecoUtils().getFilteredItemList((ArrayList) view.subViews.get(0).getItems(), false));
                }
                Iterator<View> it2 = view.subViews.iterator();
                while (it2.hasNext()) {
                    View next = it2.next();
                    if (next == null || !SFUtils.INSTANCE.validSubView(this, next)) {
                        it2.remove();
                    } else {
                        next.setParentId(String.valueOf(getId()));
                        setViewData(next, z11);
                    }
                }
            }
        } catch (Exception e10) {
            LogUtils.e("View", "Unexpected exception", e10);
            LogUtils.printStackTrace(e10);
        }
        getStateMap().put(SFConstants.VIEW_WALKTHROUGH_INDEX_LIST, smartArrayList);
        getId();
        smartArrayList.toString();
    }

    public void setItems(List<Item> list) {
        this.mItems = list;
        setItemData(false);
    }

    public void setLandingPageMetaFlag(Long l10) {
        this.mLandingPageMetaFlag = l10;
    }

    public void setLastItemPosition(int i10) {
        this.lastItemPosition = i10;
    }

    public void setLayout(ViewLayoutDetails viewLayoutDetails) {
        this.layout = viewLayoutDetails;
    }

    public void setManageByEngage(Long l10) {
        this.mManageByEngage = l10;
    }

    public void setMaxItemsShown(int i10) {
        this.maxRowShown = i10;
    }

    public void setMeta(SFJsonObject sFJsonObject) {
        this.meta = sFJsonObject;
    }

    public void setMetaLayout(MetaLayout metaLayout) {
        this.mMetaLayout = metaLayout;
    }

    public void setOfferTag(String str) {
        this.offerTag = str;
    }

    public void setOrientation(SFUtils.BannerOrientation bannerOrientation) {
        this.orientation = bannerOrientation;
    }

    public void setPageBgColor(String str) {
        this.pageBgColor = str;
    }

    public void setPageExp(SFJsonObject sFJsonObject) {
        this.pageExp = sFJsonObject;
    }

    public void setPageMeta(SFJsonObject sFJsonObject) {
        this.pageMeta = sFJsonObject;
    }

    public void setPageParams(String str, String str2, String str3, String str4, String str5, String str6, MetaDetails metaDetails) {
        this.storefrontId = str;
        this.adRequestId = str2;
        this.serverTime = str3;
        this.sanitizeTime = str4;
        this.verticalName = str5;
        this.funnelSource = str6;
        this.metaDetails = metaDetails;
    }

    public void setParentId(String str) {
        this.parentId = str;
    }

    public void setParentPos(String str) {
        this.parentPos = str;
    }

    public void setProperties(Properties properties) {
        this.properties = properties;
    }

    public void setRatingReview(CJRRatingReview cJRRatingReview) {
        this.ratingReview = cJRRatingReview;
    }

    public void setRefreshTag(String str) {
        this.refreshTag = str;
    }

    public void setRefreshTags(ArrayList<String> arrayList) {
        this.refreshTags = arrayList;
    }

    public void setRequireExternalItems(boolean z10) {
        this.requireExternalItems = z10;
    }

    public void setSeourl(String str) {
        this.mSeourl = str;
    }

    public void setShowMoreLabel(String str) {
        this.showMoreLabel = str;
    }

    public void setShowProductPrice(boolean z10) {
        this.showProductPrice = Boolean.valueOf(z10);
    }

    public void setSmartHeaderV2(boolean z10) {
        this.isSmartHeaderV2 = Boolean.valueOf(z10);
    }

    public void setSmartItems(SortedMap<Integer, List<Item>> sortedMap) {
        this.mWalletStripMap = sortedMap;
    }

    public void setSpannableTitle(CharSequence charSequence) {
        this.spannableTitle = charSequence;
        try {
            notifyPropertyChanged(BR.spannableTitle);
        } catch (Error e10) {
            LogUtils.e("View", "Error in notifyPropertyChanged for spannableTitle", e10);
        }
    }

    public void setStartTime(String str) {
        this.mStartTime = str;
    }

    public void setStoreInfo(CJRStoreInfo cJRStoreInfo) {
        this.storeInfo = cJRStoreInfo;
    }

    public void setStorefrontId(String str) {
        this.storefrontId = str;
    }

    public void setStorefrontUiType(String str) {
        this.storefrontUiType = str;
    }

    public void setSubViews(ArrayList<View> arrayList) {
        this.subViews = arrayList;
    }

    public void setSubtitle(String str) {
        this.mSubtitle = str;
    }

    public void setTipUid(String str) {
        this.tipUid = str;
    }

    public void setTips(List<Item> list) {
        this.tips = list;
    }

    public void setTitle(String str) {
        this.mTitle = str;
        try {
            notifyPropertyChanged(BR.title);
        } catch (Error e10) {
            LogUtils.e("View", "Error in notifyPropertyChanged for title", e10);
        }
    }

    public void setTooltipMap(HashMap<String, ArrayList<Item>> map) {
        this.tooltipMap = map;
    }

    public void setTooltipShown(boolean z10) {
        this.isTooltipShown = z10;
    }

    public void setType(String str) {
        this.mType = str;
        notifyChange();
    }

    public void setUrlType(String str) {
        this.urlType = str;
    }

    public void setUserContext(SFJsonObject sFJsonObject) {
        this.userContext = sFJsonObject;
    }

    public void setVerticalName(String str) {
        this.verticalName = str;
    }

    public void setViewAlreadyExpanded(boolean z10) {
        this.isViewAlreadyExpanded = z10;
    }

    public void setViewExp(SFJsonObject sFJsonObject) {
        this.viewExp = sFJsonObject;
    }

    public void setViewItemViewId(Long l10) {
        this.viewItemViewId = l10;
    }

    public void setViewItemsType(String str) {
        this.viewItemsType = str;
    }

    public void setViewLayout(SFJsonObject sFJsonObject) {
        this.viewLayout = sFJsonObject;
    }

    public void setViewTab(ViewTab viewTab) {
        this.viewTab = viewTab;
    }

    public void setWidgetExpanded(boolean z10) {
        this.isWidgetExpanded = z10;
    }

    public void setmExternalConfig(JSONObject jSONObject) {
        this.mExternalConfig = jSONObject;
    }

    public void setmSearchTerm(String str) {
        this.mSearchTerm = str;
    }

    public void setmSeeAllSeoUrl(String str) {
        this.mSeeAllSeoUrl = str;
    }

    public void setmSeeAllUrl(String str) {
        this.mSeeAllUrl = str;
    }

    public void setmSegmentationSource(String str) {
        this.mSegmentationSource = str;
    }

    public void setmView(View view) {
        this.mView = view;
    }

    public void setmViewItems(List<Item> list) {
        this.mViewItems = list;
    }

    public void setmViewTag(String str) {
        this.mViewTag = str;
    }

    public boolean shouldShowRecent() {
        return ((TextUtils.isEmpty(getTitle()) && TextUtils.isEmpty(getSubtitle())) || getProperties() == null || !getProperties().shouldShowRecent()) ? false : true;
    }

    public boolean shouldShowRightImage() {
        Properties properties = this.properties;
        return (properties == null || TextUtils.isEmpty(properties.getImageUrl())) ? false : true;
    }

    public boolean shouldShowUPIId() {
        return ((TextUtils.isEmpty(getTitle()) && TextUtils.isEmpty(getSubtitle())) || getProperties() == null || !getProperties().shouldShowUPIId()) ? false : true;
    }

    public boolean shouldShowViewTabImage() {
        return ((TextUtils.isEmpty(getTitle()) && TextUtils.isEmpty(getSubtitle())) || getViewTab() == null || getViewTab().getImageUrl() == null) ? false : true;
    }

    private void setProperties(SFJsonObject sFJsonObject) {
        setProperties(new Properties(sFJsonObject));
    }

    public View(String str) {
        Boolean bool = Boolean.FALSE;
        this.isFollowedFeedOn = bool;
        this.propertiesMap = new SFJsonObject();
        this.meta = new SFJsonObject();
        this.isViewExpanded = bool;
        this.isViewAlreadyExpanded = false;
        this.verticalName = "";
        this.mExternalState = ExternalProcessingState.NONE;
        this.orientation = SFUtils.BannerOrientation.HORIZONTAL;
        this.isWidgetExpanded = false;
        this.pageBgColor = null;
        this.mType = str;
    }
}
