package net.one97.storefront.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.ga.GaBuilder;
import net.one97.storefront.listeners.IClientDataListener;
import net.one97.storefront.modal.Promotion;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.threading.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class GaHandler {
    private static final String CLICK = "click";
    private static final String E_COMMERCE = "ecommerce";
    private static final String MARKETPLACE = "marketplace";
    private static final String NAV_USER_ID = "nav_user_id";
    private static final String NON_SEARCH = "non_search";
    private static final String PRODUCT_GRID_PAGE_TYPE = "product_grid_page_type";
    private static GaHandler sInstance;
    private HashSet<String> mFiredPromotionSet;
    private Handler mHandler;
    private final HandlerThread mHandlerThread = new HandlerThread("GaHandler:Thread");
    private Queue<GAImpression> mProductImpression;
    private Queue<Promotion> mPromoImpression;

    private GaHandler() {
        init();
    }

    private void emptyProductImpression() {
        if (this.mProductImpression.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mProductImpression);
        this.mProductImpression.clear();
        GAProductImpression gAProductImpression = new GAProductImpression();
        gAProductImpression.setImpressionsList(arrayList);
        HashMap<String, Object> map = new HashMap<>();
        setDefaultData(SFArtifact.getInstance().getContext(), map, GAUtil.EVENT_PRODUCT_IMPRESSION, "", "", "marketplace");
        try {
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            map.put(E_COMMERCE, gsonCreate.fromJson(gsonCreate.toJson(gAProductImpression), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.4
            }.getType()));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        } catch (IllegalAccessError e11) {
            LogUtils.printStackTrace(e11);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(GAUtil.EVENT_PRODUCT_IMPRESSION, map, SFArtifact.getInstance().getContext());
    }

    private void emptyPromotionImpression() {
        if (this.mPromoImpression.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mPromoImpression);
        this.mPromoImpression.clear();
        GAPromotionImpression gAPromotionImpression = new GAPromotionImpression();
        GAPromotionImpression.PromoView promoView = new GAPromotionImpression.PromoView();
        promoView.setImpressionsList(arrayList);
        gAPromotionImpression.setPromotion(promoView);
        HashMap<String, Object> map = new HashMap<>();
        setDefaultData(SFArtifact.getInstance().getContext(), map, "promotionImpression", "", GAUtil.getGakey(), "marketplace");
        map.put(E_COMMERCE, new GsonBuilder().disableHtmlEscaping().create().fromJson(gAPromotionImpression.toJson(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.3
        }.getType()));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("promotionImpression", map, SFArtifact.getInstance().getContext());
    }

    private void fireInfiniteProductClick(CJRGridProduct cJRGridProduct, Integer num, Context context, Map<String, Object> map) {
        HashMap<String, Object> map2 = new HashMap<>();
        GAGridProductClick gAGridProductClick = new GAGridProductClick();
        GAGridProductClick.ClickData clickData = new GAGridProductClick.ClickData();
        GAGridProductClick.ActionField actionField = new GAGridProductClick.ActionField();
        String dimension24ForInfiniteGrid = GaBuilder.getDimension24ForInfiniteGrid(map);
        setDefaultData(context, map2, "click", GAUtil.EVENT_PRODUCT_CLICK, GaBuilder.getGAKey(map), "marketplace");
        actionField.setListType(dimension24ForInfiniteGrid);
        clickData.setField(actionField);
        GAImpression gAImpression = new GAImpression();
        gAImpression.setmId(!TextUtils.isEmpty(cJRGridProduct.getItemID()) ? cJRGridProduct.getItemID() : cJRGridProduct.getProductID());
        String str = "/-";
        if (!TextUtils.isEmpty(cJRGridProduct.getName())) {
            str = "/-" + cJRGridProduct.getName();
        }
        gAImpression.setmName(str);
        gAImpression.setMbrand(!TextUtils.isEmpty(cJRGridProduct.getBrand()) ? cJRGridProduct.getBrand() : "");
        gAImpression.setmPrice(!TextUtils.isEmpty(cJRGridProduct.getDiscountedPrice()) ? cJRGridProduct.getDiscountedPrice() : "");
        gAImpression.setCategory(!TextUtils.isEmpty(cJRGridProduct.getItemID()) ? cJRGridProduct.getCategoryId() : "");
        String strValueOf = String.valueOf(num.intValue() + 1);
        gAImpression.setmPosition(strValueOf);
        gAImpression.setmDimension25(strValueOf);
        gAImpression.setDimension31(!TextUtils.isEmpty(cJRGridProduct.getAncestorID()) ? cJRGridProduct.getAncestorID() : "");
        gAImpression.setmDimesion38(TextUtils.isEmpty(cJRGridProduct.getItemID()) ? "" : cJRGridProduct.getItemID());
        gAImpression.setmDimesion39(SFArtifact.getInstance().getCommunicationListener().getSiteId());
        gAImpression.setmDimesion41(String.valueOf(!TextUtils.isEmpty(String.valueOf(cJRGridProduct.getMerchantId())) ? cJRGridProduct.getMerchantId() : 0));
        gAImpression.setmDimesion24(dimension24ForInfiniteGrid);
        gAImpression.setmDimension79(getDimesion79(cJRGridProduct.getPromoData()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gAImpression);
        clickData.setGaImpressions(arrayList);
        gAGridProductClick.setData(clickData);
        map2.put(E_COMMERCE, new GsonBuilder().disableHtmlEscaping().create().fromJson(gAGridProductClick.toJson(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.6
        }.getType()));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(GAUtil.EVENT_PRODUCT_CLICK, map2, context);
    }

    private void fireProductImpression(GAImpression gAImpression, Map<String, Object> map) {
        this.mProductImpression.add(gAImpression);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mProductImpression);
        this.mProductImpression.clear();
        GAProductImpression gAProductImpression = new GAProductImpression();
        gAProductImpression.setImpressionsList(arrayList);
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(GAUtil.EVENT, GAUtil.EVENT_PRODUCT_IMPRESSION);
        map2.put("screenName", GaBuilder.getGAKey(map));
        map2.put(GAUtil.CUSTOMER_ID, SFArtifact.getInstance().getCommunicationListener().getUserId(SFArtifact.getInstance().getContext()));
        map2.put("vertical_name", "marketplace");
        setDefaultData(SFArtifact.getInstance().getContext(), map2, GAUtil.EVENT_PRODUCT_IMPRESSION, "", GaBuilder.getGAKey(map), "marketplace");
        Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
        map2.put(E_COMMERCE, gsonCreate.fromJson(gsonCreate.toJson(gAProductImpression), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.5
        }.getType()));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(GAUtil.EVENT_PRODUCT_IMPRESSION, map2, SFArtifact.getInstance().getContext());
    }

    private void fireProductImpressionGA(final Item item, final int i10) {
        this.mHandler.post(new Runnable() { // from class: net.one97.storefront.utils.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$fireProductImpressionGA$2(item, i10);
            }
        });
    }

    private void firePromotionImpressionGA(final Item item, final int i10) {
        this.mHandler.post(new Runnable() { // from class: net.one97.storefront.utils.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$firePromotionImpressionGA$1(item, i10);
            }
        });
    }

    private static GAImpression.Dimension79 getDimesion79(List<CJRGridProduct.PromoData> list) {
        return GaBuilder.getDimesion79(GAUtil.isFlashSale(list));
    }

    public static synchronized GaHandler getInstance() {
        try {
            if (sInstance == null) {
                sInstance = new GaHandler();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getUserId() {
        return SFArtifact.getInstance().getCommunicationListener().getUserId(SFArtifact.getInstance().getContext());
    }

    private void init() {
        this.mPromoImpression = new LinkedList();
        this.mProductImpression = new LinkedList();
        this.mHandlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper());
        this.mFiredPromotionSet = new HashSet<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$emptyPendingQueue$3() {
        emptyPromotionImpression();
        emptyProductImpression();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fireGroupGrid$4(HashMap map, GaPromotionClick gaPromotionClick) {
        map.put(SFArtifact.getInstance().getContext().getString(R.string.ecommerce), new GsonBuilder().disableHtmlEscaping().create().fromJson(gaPromotionClick.toJson(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.10
        }.getType()));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("promotionClick", map, SFArtifact.getInstance().getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fireImpression$0(View view, int i10) {
        fireImpression(GaBuilder.buildPromotion(view, i10), view.getGaData(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$firePopUpEvent$6(HashMap map, GaPromotionClick gaPromotionClick, String str) {
        map.put(SFArtifact.getInstance().getContext().getString(R.string.ecommerce), new GsonBuilder().disableHtmlEscaping().create().fromJson(gaPromotionClick.toJson(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.11
        }.getType()));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(str, map, SFArtifact.getInstance().getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fireProductImpressionGA$2(Item item, int i10) {
        fireProductImpression(GaBuilder.buildImpression(item, i10), item.getGaData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$firePromotionImpressionGA$1(Item item, int i10) {
        int parentBindPosition = item.getParentBindPosition();
        try {
            parentBindPosition = (item.getGaData() == null || !item.getGaData().containsKey(SFConstants.WIDGET_BIND_POSITION)) ? item.getParentBindPosition() : Integer.parseInt(String.valueOf(item.getGaData().get(SFConstants.WIDGET_BIND_POSITION)));
        } catch (Exception e10) {
            e10.getMessage();
        }
        if (SFUtils.INSTANCE.isHighPriorityItem(item)) {
            HapticFeedbackManager.getInstance().vibrate(SFArtifact.getInstance().getContext());
        }
        fireImpression(GaBuilder.buildPromotion(item, i10, parentBindPosition), item.getGaData(), item.getCmpSrc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendUserStageSentEvent$9(String str, String str2) {
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", new HashMap<String, Object>(str, str2) { // from class: net.one97.storefront.utils.GaHandler.12
            final /* synthetic */ String val$eventAction;
            final /* synthetic */ String val$stage;

            {
                this.val$eventAction = str;
                this.val$stage = str2;
                put("vertical_name", "/");
                put("event_action", str);
                put(GAUtil.CUSTOMER_ID, GaHandler.this.getUserId());
                put("event_label", str2);
                put(GAUtil.EVENT, "custom_event");
            }
        }, SFArtifact.getInstance().getContext());
    }

    public static /* synthetic */ void osx7Pl0E(Item item, String str) {
        if (item == null) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", item.getParentType());
        map.put("event_action", str.equals("collapsed") ? GAUtil.SHOW_MORE : GAUtil.SHOW_LESS);
        map.put("event_label", item.getParentId());
        map.put("event_label2", item.getmId());
        map.put("vertical_name", item.getVerticalName());
        map.put("screenName", item.getScreenName());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    private int resolveParentPositionForPromotion(Item item) {
        int parentBindPosition = item.getParentBindPosition();
        try {
            if (item.getGaData() != null && item.getGaData().containsKey(SFConstants.WIDGET_BIND_POSITION)) {
                return Integer.parseInt(String.valueOf(item.getGaData().get(SFConstants.WIDGET_BIND_POSITION)));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return parentBindPosition;
    }

    private void setDefaultData(Context context, HashMap<String, Object> map, String str, String str2, String str3, String str4) {
        map.put(GAUtil.EVENT, str);
        if (!TextUtils.isEmpty(str2)) {
            map.put("eventName", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("screenName", str3);
        }
        map.put(GAUtil.CUSTOMER_ID, SFArtifact.getInstance().getCommunicationListener().getUserId(context));
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        map.put("vertical_name", str4);
    }

    public static /* synthetic */ void zDWsfFRp(String str, String str2, String str3, String str4) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("screenName", str);
        map.put("event_category", str2);
        map.put("event_action", str3);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(str4, map, SFArtifact.getInstance().getContext());
    }

    public void clearFiredPromoSet() {
        this.mFiredPromotionSet.clear();
    }

    public void emptyPendingQueue() {
        this.mHandler.post(new Runnable() { // from class: net.one97.storefront.utils.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$emptyPendingQueue$3();
            }
        });
    }

    public void fireAddToCartEvent(CJRGridProduct cJRGridProduct) {
        String gAKey = GaBuilder.getGAKey(cJRGridProduct.getGaData());
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", GAUtil.ADD_TO_CART);
        map.put("vertical_name", "marketplace");
        map.put("user_id", SFArtifact.getInstance().getCommunicationListener().getUserId(SFArtifact.getInstance().getContext()));
        map.put("eventName", "add_to_cart_clicked");
        map.put("screenName", gAKey);
        map.put("event_category", "grid");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public void fireClearFilterEvent() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("product_grid_page_type", NON_SEARCH);
        map.put(NAV_USER_ID, TextUtils.isEmpty(getUserId()) ? "" : getUserId());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(Ac.RFQ3AA8.GTM_KEY_MP_RESET_ALL_CLICKED, map, SFArtifact.getInstance().getContext());
    }

    public void fireClickEvent(Item item, int i10) {
        if (item == null) {
            return;
        }
        if (item.isPromotion()) {
            firePromotionClickEvent(item, i10, null);
        } else {
            fireInfiniteProductClick(item, Integer.valueOf(i10), SFArtifact.getInstance().getContext());
        }
    }

    public void fireClickFollowEvent(String str, String str2) {
        SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(SFArtifact.getInstance().getContext(), "merchant_clp", "follow_button_clicked", "{brand_name=" + str + "}", "", str2, "marketplace");
    }

    public void fireClickUnFollowEvent(String str, String str2) {
        SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(SFArtifact.getInstance().getContext(), "merchant_clp", "unfollow_button_clicked", "{brand_name=" + str + "}", "", str2, "marketplace");
    }

    public void fireCrossCLick(Item item) {
        if (item == null) {
            return;
        }
        final HashMap map = new HashMap();
        map.put("event_category", item.getParentType());
        map.put("event_action", GAUtil.WIDGET_CROSS);
        map.put("event_label", item.getParentId());
        map.put("event_label2", item.getmId());
        map.put("vertical_name", item.getVerticalName());
        map.put("screenName", item.getScreenName());
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.storefront.utils.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
            }
        });
    }

    public void fireFilterPriceRangeChanged(String str, String str2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("product_grid_page_type", NON_SEARCH);
        map.put(Ac.RFQ3AA8.GTM_KEY_MP_PRICE_FILTER_VARIABLE, str + "/" + str2);
        map.put(NAV_USER_ID, TextUtils.isEmpty(getUserId()) ? "" : getUserId());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(Ac.RFQ3AA8.GTM_KEY_MP_PRICE_FILTER_TAG, map, SFArtifact.getInstance().getContext());
    }

    public void fireGridFilterAppliedEvent(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("product_grid_page_type", NON_SEARCH);
        map.put(Ac.RFQ3AA8.GTM_KEY_MP_CATEGORY_FILTER_VARIABLE, str);
        map.put(NAV_USER_ID, TextUtils.isEmpty(getUserId()) ? "" : getUserId());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(Ac.RFQ3AA8.GTM_KEY_MP_CATEGORY_FILTER_TAG, map, SFArtifact.getInstance().getContext());
    }

    public void fireGroupGrid(Item item, int i10) {
        if (item == null) {
            return;
        }
        final HashMap<String, Object> map = new HashMap<>();
        setDefaultData(SFArtifact.getInstance().getContext(), map, "click", "promotionClick", GaBuilder.getGAKey(item.getGaData()), "");
        final GaPromotionClick gaPromotionClick = new GaPromotionClick();
        GaPromotionClick.PromoClick promoClick = new GaPromotionClick.PromoClick();
        ArrayList arrayList = new ArrayList();
        Promotion promotion = new Promotion();
        promotion.setId(item.getmId() != null ? item.getmId() : "");
        String str = "/-";
        if (!TextUtils.isEmpty(item.getParentType())) {
            str = "/-" + item.getParentType();
        }
        promotion.setName(str);
        promotion.setCreative(item.getmName());
        promotion.setPosition(String.valueOf(i10));
        promotion.setDimension40(item.getContainerinstatnceid());
        arrayList.add(promotion);
        promoClick.setPromotions(arrayList);
        gaPromotionClick.setPromoClick(promoClick);
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.storefront.utils.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$fireGroupGrid$4(map, gaPromotionClick);
            }
        });
    }

    public void fireImpression(final View view, final int i10) {
        if (view == null || view.isGaAdded()) {
            return;
        }
        view.setGaAdded(true);
        this.mHandler.post(new Runnable() { // from class: net.one97.storefront.utils.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$fireImpression$0(view, i10);
            }
        });
    }

    public void fireInfiniteGridProductImpression(CJRGridProduct cJRGridProduct, int i10) {
        if (cJRGridProduct == null || cJRGridProduct.getIsAdded() || cJRGridProduct.getAddedtoGA().booleanValue()) {
            return;
        }
        cJRGridProduct.setAddedtoGA(Boolean.TRUE);
        fireProductImpression(GaBuilder.buildImpression(cJRGridProduct, i10), cJRGridProduct.getGaData());
    }

    public void firePopUpEvent(Item item, int i10, final String str) {
        if (item == null) {
            return;
        }
        final HashMap<String, Object> map = new HashMap<>();
        setDefaultData(SFArtifact.getInstance().getContext(), map, "click", str, "", "");
        final GaPromotionClick gaPromotionClick = new GaPromotionClick();
        GaPromotionClick.PromoClick promoClick = new GaPromotionClick.PromoClick();
        ArrayList arrayList = new ArrayList();
        Promotion promotion = new Promotion();
        promotion.setId(item.getmId() != null ? item.getmId() : "");
        promotion.setName(SFConstants.GTM_FLASH_POPUP);
        promotion.setCreative(item.getmName());
        promotion.setPosition(String.valueOf(i10));
        promotion.setDimension40(item.getContainerinstatnceid());
        arrayList.add(promotion);
        promoClick.setPromotions(arrayList);
        gaPromotionClick.setPromoClick(promoClick);
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.storefront.utils.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$firePopUpEvent$6(map, gaPromotionClick, str);
            }
        });
    }

    public void firePromotionClickEvent(Item item, int i10, IClientDataListener iClientDataListener) {
        Exception exc;
        if (item == null) {
            return;
        }
        try {
            Item itemResolveItemForPromotion = ProgrammaticIconAdsHelper.resolveItemForPromotion(item);
            itemResolveItemForPromotion.setAddedtoGA(Boolean.TRUE);
            HashMap<String, Object> map = new HashMap<>();
            String gAKey = GaBuilder.getGAKey(itemResolveItemForPromotion.getGaData());
            if (TextUtils.isEmpty(gAKey) && iClientDataListener != null) {
                try {
                    gAKey = iClientDataListener.getScreenName();
                } catch (Exception e10) {
                    exc = e10;
                    LogUtils.printStackTrace(exc);
                }
            }
            String str = gAKey;
            String verticalID = iClientDataListener != null ? iClientDataListener.getVerticalID() : "";
            map.put("vertical_name", verticalID);
            try {
                setDefaultData(SFArtifact.getInstance().getContext(), map, "promotionClick", "promotionClick", str, verticalID);
                GaPromotionClick gaPromotionClick = new GaPromotionClick();
                GaPromotionClick.PromoClick promoClick = new GaPromotionClick.PromoClick();
                ArrayList arrayList = new ArrayList();
                Promotion promotionBuildPromotion = GaBuilder.buildPromotion(itemResolveItemForPromotion, i10, resolveParentPositionForPromotion(item));
                promotionBuildPromotion.setEventLabel4(itemResolveItemForPromotion.getStateMap().getOrDefault(SFConstants.FLAVOUR_KEY, SFConstants.FLAVOUR_TYPE_LEGACY).toString());
                arrayList.add(promotionBuildPromotion);
                promoClick.setPromotions(arrayList);
                gaPromotionClick.setPromoClick(promoClick);
                map.put(E_COMMERCE, new GsonBuilder().disableHtmlEscaping().create().fromJson(gaPromotionClick.toJson(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.8
                }.getType()));
                if (itemResolveItemForPromotion.getCmpSrc() != null) {
                    map.put(GAUtil.KEY_CMP_SRC, itemResolveItemForPromotion.getCmpSrc());
                }
                StoreFrontGAHandler.INSTANCE.log("Submitting Promotion Click Event for " + itemResolveItemForPromotion.getmId());
                SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("promotionClick", map, SFArtifact.getInstance().getContext());
            } catch (Exception e11) {
                e = e11;
                exc = e;
                LogUtils.printStackTrace(exc);
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    public void fireRecoImpression(final Item item, int i10, Map<String, Object> map) {
        if (item == null || this.mFiredPromotionSet.contains(ExtensionUtils.INSTANCE.getUniqueIdentifier(item))) {
            return;
        }
        int parentBindPosition = item.getParentBindPosition();
        try {
            parentBindPosition = (item.getGaData() == null || !item.getGaData().containsKey(SFConstants.WIDGET_BIND_POSITION)) ? item.getParentBindPosition() : Integer.parseInt(String.valueOf(item.getGaData().get(SFConstants.WIDGET_BIND_POSITION)));
        } catch (Exception e10) {
            e10.getMessage();
        }
        Promotion promotionBuildPromotion = GaBuilder.buildPromotion(item, i10, parentBindPosition);
        promotionBuildPromotion.setName(GaBuilder.getPromotionName(item));
        ArrayList arrayList = new ArrayList();
        arrayList.add(promotionBuildPromotion);
        this.mFiredPromotionSet.add(ExtensionUtils.INSTANCE.getUniqueIdentifier(item));
        submitImpressionList(arrayList, map, new IClientDataListener() { // from class: net.one97.storefront.utils.GaHandler.1
            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getScreenName() {
                return item.getScreenName();
            }

            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getVerticalID() {
                return item.getVerticalName();
            }
        }, item.getCmpSrc());
    }

    public void fireRecoState(final Item item, int i10, final String str) {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: net.one97.storefront.utils.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                GaHandler.osx7Pl0E(item, str);
            }
        });
    }

    public void fireSearchEvent() {
        SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(SFArtifact.getInstance().getContext(), Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY, "search_textbox_clicked", "", "", "top nav", "marketplace");
    }

    public void fireSliderEvent(final String str, final String str2, final String str3, final String str4) {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: net.one97.storefront.utils.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                GaHandler.zDWsfFRp(str, str3, str2, str4);
            }
        });
    }

    public void fireSortFilterAppliedEvent(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("product_grid_page_type", NON_SEARCH);
        map.put(Ac.RFQ3AA8.GTM_KEY_GRID_SORT_FILTER_NAME, str);
        map.put(NAV_USER_ID, TextUtils.isEmpty(getUserId()) ? "" : getUserId());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(Ac.RFQ3AA8.GTM_EVENT_GRID_SORT_APPLIED, map, SFArtifact.getInstance().getContext());
    }

    public void fireSortMenuClickEvent() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("product_grid_page_type", NON_SEARCH);
        map.put(NAV_USER_ID, TextUtils.isEmpty(getUserId()) ? "" : getUserId());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(Ac.RFQ3AA8.GTM_EVENT_GRID_SORT_ICON_CLICKED, map, SFArtifact.getInstance().getContext());
    }

    public void sendClickEventForWidgets(String str, String str2, String str3, String str4) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", str);
        map.put("event_category", str2);
        map.put("event_label", str3);
        if (str4 == null) {
            map.put("vertical_name", "/");
        } else {
            map.put("vertical_name", str4);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public void sendCustomEventGA(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        if (context != null) {
            HashMap<String, Object> map = new HashMap<>();
            if (str != null) {
                map.put("event_action", str);
            }
            if (str2 != null) {
                map.put("vertical_name", str2);
            }
            if (str3 != null) {
                map.put("event_label", str3);
            }
            if (str4 != null) {
                map.put("screenName", str4);
            }
            if (str5 != null) {
                map.put("event_category", str5);
            }
            if (str5 != null) {
                map.put("storefront_ui_type", str6);
            }
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
        }
    }

    public void sendRecoPulseEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("vertical_name", str);
        map.put("screenName", str2);
        map.put(GAUtil.EVENT, "custom_event");
        if (str14 != null) {
            map.put("event_label3", str14);
        }
        if (str3 != null) {
            map.put("event_value", str3);
        }
        if (str4 != null) {
            map.put("event_label", str4);
        }
        if (str5 != null) {
            map.put("event_action", str5);
        }
        if (str6 != null) {
            map.put("event_category", str6);
        }
        if (str7 != null) {
            map.put("view_id", str7);
        }
        if (str8 != null) {
            map.put("item_type", str8);
        }
        if (str9 != null) {
            map.put("item_id", str9);
        }
        if (str10 != null) {
            map.put("title", str10);
        }
        if (str12 != null) {
            map.put("ga_category", str12);
        }
        if (str11 != null) {
            map.put(GAUtil.KEY_CT_VARIANT_ID, str11);
        }
        if (!StringUtils.isEmpty(str15)) {
            map.put("event_label2", str15);
        }
        if (SFArtifact.getInstance().getContext() != null && SFArtifact.getInstance().getCommunicationListener() != null) {
            map.put("is_dark", Boolean.valueOf(SFArtifact.getInstance().getCommunicationListener().isDarkThemeEnabled(SFArtifact.getInstance().getContext())));
        }
        map.put("storefront_ui_type", str13 != null ? str13 : SFUtils.INSTANCE.getDefaultStorefrontUiType());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public void sendSearchRelatedServiceCount(int i10, String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("vertical_name", "search");
        map.put("screenName", "search");
        map.put("user_id", SFArtifact.getInstance().getCommunicationListener().getUserId(SFArtifact.getInstance().getContext()));
        map.put("count", Integer.valueOf(i10));
        map.put("search_term", str);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("related_services_count", map, SFArtifact.getInstance().getContext());
    }

    public void sendSfComponentPulseEvent(String str, String str2, String str3, String str4, String str5, String str6) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", str);
        map.put("vertical_name", str5);
        map.put("screenName", str4);
        map.put(GAUtil.EVENT, str6);
        if (!str3.isEmpty()) {
            map.put("event_category", str3);
        }
        if (str2.isEmpty()) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
        } else {
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(str2, map, SFArtifact.getInstance().getContext());
        }
    }

    public void sendUserStageSentEvent(final String str, final String str2) {
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.utils.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$sendUserStageSentEvent$9(str, str2);
            }
        });
    }

    public void sendViewAllCustomEvent(Context context, String str, SFJsonObject sFJsonObject, SFJsonObject sFJsonObject2, SFJsonObject sFJsonObject3, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, String str10, boolean z10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("screenName", str);
        if (sFJsonObject != null) {
            map.put(GAUtil.KEY_VIEW_EXP, sFJsonObject);
        }
        if (sFJsonObject2 != null) {
            map.put(GAUtil.KEY_PAGE_EXP, sFJsonObject2);
        }
        if (sFJsonObject3 != null) {
            map.put(GAUtil.KEY_ITEM_EXP, sFJsonObject3);
        }
        map.put(GAUtil.EVENT, "custom_event");
        if (str2 != null) {
            map.put("event_category", str2);
        }
        map.put("vertical_name", str3);
        if (str4 != null) {
            map.put("event_action", str4);
        }
        String userId = SFArtifact.getInstance().getCommunicationListener().getUserId(SFArtifact.getInstance().getContext());
        if (userId != null) {
            map.put(GAUtil.CUSTOMER_ID, userId);
        }
        if (str5 != null) {
            map.put("event_label", str5);
        }
        if (str6 != null) {
            map.put("event_label2", str6);
        }
        if (str7 != null) {
            map.put(GAUtil.STOREFRONT_ID, str7);
        }
        if (str8 != null) {
            map.put("search_term", str8);
        }
        if (str9 != null) {
            map.put("request_id", str9);
        }
        if (i10 != -1) {
            map.put("view_pos", Integer.valueOf(i10));
        }
        String strOZ7qYn = p497q7.LNd998w.oZ7qYn(context);
        if (strOZ7qYn != null) {
            map.put("Advertising_ID", strOZ7qYn);
        }
        map.put("storefront_ui_type", str10);
        map.put("is_dark", Boolean.valueOf(z10));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public void submitImpressionList(List<Promotion> list, Map<String, Object> map, IClientDataListener iClientDataListener, String str) {
        submitImpressionList(list, map, iClientDataListener, "promotionImpression", str);
    }

    public void submitSFInitEvent(String str, SFJsonObject sFJsonObject, String str2, String str3, int i10, boolean z10) {
        Context context = SFArtifact.getInstance().getContext();
        SFJsonObject sFJsonObject2 = new SFJsonObject();
        sFJsonObject2.put(GAUtil.EVENT, str);
        sFJsonObject2.put("screenName", str2);
        sFJsonObject2.put(GAUtil.CUSTOMER_ID, SFArtifact.getInstance().getCommunicationListener().getUserId(context));
        sFJsonObject2.put("event_action", GAUtil.SFCALL);
        sFJsonObject2.put(GAUtil.VERTICAL_DATA, sFJsonObject);
        if (str3 != null) {
            sFJsonObject2.put(GAUtil.STOREFRONT_ID, str3);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMapWithPriority(context, str, sFJsonObject2, i10, z10);
    }

    public void submitImpressionList(List<Promotion> list, Map<String, Object> map, IClientDataListener iClientDataListener, String str, String str2) {
        GAPromotionImpression gAPromotionImpression = new GAPromotionImpression();
        GAPromotionImpression.PromoView promoView = new GAPromotionImpression.PromoView();
        promoView.setImpressionsList(list);
        gAPromotionImpression.setPromotion(promoView);
        String gAKey = GaBuilder.getGAKey(map);
        if (TextUtils.isEmpty(gAKey) && iClientDataListener != null) {
            gAKey = iClientDataListener.getScreenName();
        }
        String verticalID = iClientDataListener != null ? iClientDataListener.getVerticalID() : "";
        if (map != null && (TextUtils.isEmpty(gAKey) || TextUtils.isEmpty(verticalID))) {
            gAKey = String.valueOf(map.get("screenName"));
            verticalID = String.valueOf(map.get("vertical_name"));
        }
        String str3 = verticalID;
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(GAUtil.EVENT, str);
        map2.put("screenName", gAKey);
        map2.put(GAUtil.CUSTOMER_ID, SFArtifact.getInstance().getCommunicationListener().getUserId(SFArtifact.getInstance().getContext()));
        map2.put("vertical_name", str3);
        if (str2 != null) {
            map2.put(GAUtil.KEY_CMP_SRC, str2);
        }
        setDefaultData(SFArtifact.getInstance().getContext(), map2, str, "", gAKey, str3);
        try {
            map2.put(E_COMMERCE, new GsonBuilder().disableHtmlEscaping().create().fromJson(gAPromotionImpression.toJson(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.2
            }.getType()));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        } catch (IllegalAccessError e11) {
            LogUtils.printStackTrace(e11);
        }
        StoreFrontGAHandler.INSTANCE.log("Submitting Impression List for " + list.get(0).getId());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(str, map2, SFArtifact.getInstance().getContext());
    }

    public void fireClickEvent(View view, int i10) {
        if (view == null) {
            return;
        }
        firePromotionClickEvent(view, i10);
    }

    public void fireImpression(Item item, int i10) {
        if (item.isGaAdded()) {
            return;
        }
        HashSet<String> hashSet = this.mFiredPromotionSet;
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        if (hashSet.contains(companion.getUniqueIdentifier(item))) {
            return;
        }
        this.mFiredPromotionSet.add(companion.getUniqueIdentifier(item));
        if (item.isPromotion()) {
            firePromotionImpressionGA(item, i10);
        } else {
            fireProductImpressionGA(item, i10);
        }
        item.setGaAdded(true);
    }

    public void fireClickEvent(CJRGridProduct cJRGridProduct, int i10, Map<String, Object> map) {
        if (cJRGridProduct == null) {
            return;
        }
        cJRGridProduct.setAddedtoGA(Boolean.TRUE);
        fireInfiniteProductClick(cJRGridProduct, Integer.valueOf(i10), SFArtifact.getInstance().getContext(), map);
    }

    private void fireImpression(Promotion promotion, Map<String, Object> map, String str) {
        this.mPromoImpression.add(promotion);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mPromoImpression);
        this.mPromoImpression.clear();
        submitImpressionList(arrayList, map, null, str);
    }

    private void firePromotionClickEvent(View view, int i10) {
        if (view == null) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        Map<String, Object> gaData = view.getGaData();
        setDefaultData(SFArtifact.getInstance().getContext(), map, "click", "promotionClick", GaBuilder.getGAKey(gaData), "marketplace");
        GaPromotionClick gaPromotionClick = new GaPromotionClick();
        GaPromotionClick.PromoClick promoClick = new GaPromotionClick.PromoClick();
        ArrayList arrayList = new ArrayList();
        Promotion promotion = new Promotion();
        promotion.setId(view.getId() + "");
        promotion.setName(GaBuilder.getPromotionName(gaData));
        promotion.setCreative(TextUtils.isEmpty(view.getTitle()) ? "" : view.getTitle());
        promotion.setPosition(String.valueOf(i10));
        promotion.setDimension40(GaBuilder.getContainerId(view));
        arrayList.add(promotion);
        promoClick.setPromotions(arrayList);
        gaPromotionClick.setPromoClick(promoClick);
        map.put(E_COMMERCE, new GsonBuilder().disableHtmlEscaping().create().fromJson(gaPromotionClick.toJson(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.9
        }.getType()));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("promotionClick", map, SFArtifact.getInstance().getContext());
    }

    private void fireInfiniteProductClick(Item item, Integer num, Context context) {
        String str;
        Map<String, Object> gaData = item.getGaData();
        HashMap<String, Object> map = new HashMap<>();
        GAGridProductClick gAGridProductClick = new GAGridProductClick();
        GAGridProductClick.ClickData clickData = new GAGridProductClick.ClickData();
        GAGridProductClick.ActionField actionField = new GAGridProductClick.ActionField();
        String dimension24ForInfiniteGrid = GaBuilder.getDimension24ForInfiniteGrid(gaData);
        setDefaultData(context, map, "click", GAUtil.EVENT_PRODUCT_CLICK, GaBuilder.getGAKey(gaData), "marketplace");
        actionField.setListType(dimension24ForInfiniteGrid);
        clickData.setField(actionField);
        GAImpression gAImpression = new GAImpression();
        gAImpression.setmId(item.getmId());
        String str2 = "/-";
        if (!TextUtils.isEmpty(item.getmName())) {
            str2 = "/-" + item.getmName();
        }
        gAImpression.setmName(str2);
        String str3 = "";
        gAImpression.setMbrand(!TextUtils.isEmpty(item.getmBrand()) ? item.getmBrand() : "");
        gAImpression.setmPrice(!TextUtils.isEmpty(item.getOfferPrice()) ? item.getOfferPrice() : "");
        if (item.getmItemId() != null) {
            str = item.getmItemId() + "";
        } else {
            str = item.getmGaCategory();
        }
        gAImpression.setCategory(str);
        gAImpression.setmPosition(String.valueOf(num.intValue() + 1));
        if (item.getmItemId() != null) {
            str3 = item.getmItemId() + "";
        }
        gAImpression.setmDimesion38(str3);
        gAImpression.setmDimesion39(SFArtifact.getInstance().getCommunicationListener().getSiteId());
        gAImpression.setmDimesion41(!TextUtils.isEmpty(String.valueOf(item.getMerchandID())) ? String.valueOf(item.getMerchandID()) : String.valueOf(0));
        gAImpression.setmDimesion24(dimension24ForInfiniteGrid);
        gAImpression.setmDimension79(getDimesion79(item.getPromoData()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gAImpression);
        clickData.setGaImpressions(arrayList);
        gAGridProductClick.setData(clickData);
        map.put(E_COMMERCE, new GsonBuilder().disableHtmlEscaping().create().fromJson(gAGridProductClick.toJson(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.storefront.utils.GaHandler.7
        }.getType()));
        if (item.getCmpSrc() != null) {
            map.put(GAUtil.KEY_CMP_SRC, item.getCmpSrc());
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(GAUtil.EVENT_PRODUCT_CLICK, map, context);
    }
}
