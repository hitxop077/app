package net.one97.storefront.ga;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.Promotion;
import net.one97.storefront.modal.grid.CJRAncestor;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAImpression;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class GaBuilder {
    private static final String GA_KEY_DELIMITER = "/";

    private GaBuilder() {
    }

    public static String appendDataIntoKey(String str, String str2) {
        String str3 = str + "/";
        if (TextUtils.isEmpty(str2)) {
            return str3;
        }
        return str3 + str2;
    }

    private static void appendDimension79(GAImpression gAImpression, List<CJRGridProduct.PromoData> list) {
        gAImpression.setmDimension79(getDimesion79(GAUtil.isFlashSale(list)));
    }

    private static void appendImpressionType(Item item) {
        String pulseImpressionType = item.getPulseImpressionType();
        if (StringUtils.isEmpty(pulseImpressionType)) {
            return;
        }
        if (item.getViewExp() == null) {
            item.setViewExp(new SFJsonObject());
        }
        item.getViewExp().put(SFConstants.IMPRESSION_TYPE, pulseImpressionType);
    }

    private static String appendSlotAndTabInfo(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str + "/" + str2;
    }

    public static GAImpression buildImpression(Page page, int i10) {
        View view = page.getViews().get(0);
        GAImpression gAImpression = new GAImpression();
        gAImpression.setmDimension40("");
        gAImpression.setmId(String.valueOf(page.getId()));
        gAImpression.setmDimesion38(String.valueOf(view.getId()));
        gAImpression.setmDimension67(view.getType());
        gAImpression.setmPosition(String.valueOf(i10));
        gAImpression.setmDimesion24(GAUtil.getGakey() + view.getTitle());
        gAImpression.setmList(GAUtil.getGakey() + view.getTitle());
        return gAImpression;
    }

    public static Promotion buildPromotion(Item item, int i10, int i11) {
        Promotion promotion = new Promotion();
        if (item.getMdisplaymetadata() != null && item.getMdisplaymetadata().getString("metadata") != null) {
            promotion.setType(SFConstants.ADS_SF);
        }
        if (ViewHolderFactory.TYPE_ITEM_TABBED.equals(item.getParentType()) && item.getmEffectivePrice() == 1) {
            promotion.setProductId(item.getmId());
        }
        promotion.setTitle(item.getParentTitle());
        String str = item.getmId();
        if ("auto".equals(item.getItemType()) || "walkthrough".equals(item.getItemType()) || "highlight".equals(item.getItemType())) {
            str = item.getmClassName() + "_" + str;
        }
        promotion.setId(str);
        promotion.setName(getPromotionName(item));
        promotion.setPosition(getSlotPostion(item, i10, i11));
        promotion.setItemPos(String.valueOf(i10 + 1));
        promotion.setViewPos(getParentPostion(item, item.getGaData(), i11));
        promotion.setItemCount(String.valueOf(item.getItemListSize()));
        promotion.setViewTag(item.getViewTag());
        promotion.setDimension40(item.getContainerinstatnceid());
        promotion.setCreative(TextUtils.isEmpty(item.getmGaCategory()) ? item.getmName() : appendDataIntoKey(item.getmGaCategory(), item.getmName()));
        promotion.setVariantInstanceID(item.getVariantInstanceId());
        promotion.setViewId(item.getParentId());
        promotion.setStorefrontId(item.getStorefrontId());
        promotion.setRequestId(item.getAdRequestId());
        promotion.setServerTime(item.getServerTime());
        promotion.setSanitizeTime(item.getSanitizeTime());
        promotion.setImpressionTime();
        promotion.setCtCampaignId(item.getCtCampaignId());
        promotion.setCtVariantId(item.getCtVariantId());
        appendImpressionType(item);
        if (item.getmPriority() != null) {
            promotion.setPriority(String.valueOf(item.getmPriority()));
        }
        if (!TextUtils.isEmpty(item.getDataType())) {
            promotion.setEventLabel3(item.getDataType());
        }
        if (item.getViewExp() != null) {
            promotion.setViewExp(item.getViewExp());
        }
        if (item.getPageExp() != null) {
            promotion.setPageExp(item.getPageExp());
        }
        if (item.getItemExp() != null) {
            promotion.setItemExp(item.getItemExp());
        }
        if (item.getSponsored()) {
            promotion.setDimension52(item.getPlaTrackingId());
        }
        if (item.getEventLabelGA() != null) {
            promotion.setEventLabelOverride(item.getEventLabelGA());
        }
        if (item.getEventLabel2GA() != null) {
            promotion.setEventLabel2Override(item.getEventLabel2GA());
        }
        if (!StringUtils.isEmpty(item.getItemType())) {
            promotion.setItemType(item.getItemType());
        }
        if (!StringUtils.isEmpty(item.getmSearchTerm())) {
            promotion.setSearchTerm(item.getmSearchTerm());
        }
        if (!StringUtils.isEmpty(item.getmReason())) {
            promotion.setReason(item.getmReason());
        }
        if (!StringUtils.isEmpty(item.getmSource())) {
            promotion.setSource(item.getmSource());
        }
        if (!StringUtils.isEmpty(item.getGparentPos())) {
            promotion.setParentViewPos(item.getGparentPos());
        }
        if (!StringUtils.isEmpty(item.getmGaCategory())) {
            promotion.setGaCategory(item.getmGaCategory());
        }
        if (!StringUtils.isEmpty(item.getSegmentationSource())) {
            promotion.setSegmentationSource(item.getSegmentationSource());
        }
        if (!StringUtils.isEmpty(item.getParentViewItemViewType())) {
            promotion.setViewItemType(item.getParentViewItemViewType());
        }
        if (!StringUtils.isEmpty(item.getBidRequestCpm())) {
            promotion.setBidRequestCpm(item.getBidRequestCpm());
        }
        if (!StringUtils.isEmpty(item.getBidResponseCpm())) {
            promotion.setBidResponseCpm(item.getBidResponseCpm());
        }
        if (!StringUtils.isEmpty(item.getPaytmCampaignLost())) {
            promotion.setPaytmCampaignLost(item.getPaytmCampaignLost());
        }
        if (!StringUtils.isEmpty(item.getAdsSelectionId())) {
            promotion.setAdsSelectionId(item.getAdsSelectionId());
        }
        if (!StringUtils.isEmpty(item.getCost())) {
            promotion.setCost(item.getCost());
        }
        if (!StringUtils.isEmpty(item.getCampaignServed())) {
            promotion.setCampaignServed(item.getCampaignServed());
        }
        if (item.isLabelTagVisible() && item.getLayout() != null && !TextUtils.isEmpty(item.getLayout().getmLabel())) {
            promotion.setEventLabel2Override(item.getLayout().getmLabel());
        }
        if (item.getEventLabel5GA() != null) {
            promotion.setEventLabel5(item.getEventLabel5GA());
        }
        promotion.setStorefrontUiType(!StringUtils.isEmpty(item.getStorefrontUiType()) ? item.getStorefrontUiType() : SFUtils.INSTANCE.getDefaultStorefrontUiType());
        promotion.setIsDark(SFUtils.INSTANCE.isDarkModeEnabled(item));
        return promotion;
    }

    public static Promotion buildPromotionForItemCreated(Item item, int i10, int i11) {
        Promotion promotion = new Promotion();
        if (item.getMdisplaymetadata() != null && item.getMdisplaymetadata().getString("metadata") != null) {
            promotion.setType("ads");
        }
        promotion.setViewId(item.getParentId());
        if (!StringUtils.isEmpty(item.getmReason())) {
            promotion.setReason(item.getmReason());
        }
        if (!StringUtils.isEmpty(item.getmSource())) {
            promotion.setSource(item.getmSource());
        }
        promotion.setCtVariantId(item.getCtVariantId());
        promotion.setTitle(item.getParentTitle());
        promotion.setCreative(TextUtils.isEmpty(item.getmGaCategory()) ? item.getmName() : appendDataIntoKey(item.getmGaCategory(), item.getmName()));
        promotion.setStorefrontId(item.getStorefrontId());
        promotion.setCtCampaignId(item.getCtCampaignId());
        promotion.setId(item.getmId());
        promotion.setName(getPromotionName(item));
        promotion.setItemPos(String.valueOf(i10 + 1));
        promotion.setRequestId(item.getAdRequestId());
        promotion.setStorefrontUiType(!StringUtils.isEmpty(item.getStorefrontUiType()) ? item.getStorefrontUiType() : SFUtils.INSTANCE.getDefaultStorefrontUiType());
        promotion.setIsDark(SFUtils.INSTANCE.isDarkModeEnabled(item));
        return promotion;
    }

    private static String getAncestorsIds(ArrayList<CJRAncestor> arrayList) {
        StringBuilder sb2 = new StringBuilder();
        if (arrayList != null) {
            Iterator<CJRAncestor> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = it2.next().getmAncestorID();
                if (sb2.toString().isEmpty()) {
                    sb2.append(str);
                } else {
                    sb2.append("/");
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    private static String getAncestorsNames(ArrayList<CJRAncestor> arrayList) {
        StringBuilder sb2 = new StringBuilder();
        if (arrayList != null) {
            Iterator<CJRAncestor> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = it2.next().getmAncestorName();
                if (sb2.toString().isEmpty()) {
                    sb2.append(str);
                } else {
                    sb2.append("/");
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public static String getContainerId(View view) {
        try {
            return view.getDataSources().get(0).getContainerInstanceId();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    private static String getDimension24ForFlashSale(String str, Map<String, Object> map) {
        return appendSlotAndTabInfo(appendSlotAndTabInfo(str, GAUtil.getTimeSlot()), getValueFromGAData(map, GAUtil.KEY_CATEGORY_TAB_NAME));
    }

    public static String getDimension24ForInfiniteGrid(Map<String, Object> map) {
        if (map == null) {
            return "";
        }
        String gAKey = getGAKey(map);
        if (!TextUtils.isEmpty(GAUtil.getTimeSlot())) {
            return getDimension24ForFlashSale(gAKey, map);
        }
        return appendSlotAndTabInfo(appendDataIntoKey(appendDataIntoKey(appendDataIntoKey(gAKey, SFMiYa.CST_WIDGET + getValueFromGAData(map, GAUtil.KEY_PREV_WIDGET_POSITION)), getValueFromGAData(map, GAUtil.KEY_PREV_WIDGET_TYPE)), getValueFromGAData(map, GAUtil.KEY_PREV_WIDGET_NAME)), getValueFromGAData(map, GAUtil.KEY_CATEGORY_TAB_NAME));
    }

    public static GAImpression.Dimension79 getDimesion79(boolean z10) {
        GAImpression.Dimension79 dimension79 = new GAImpression.Dimension79();
        dimension79.setmFlashSale(z10);
        if (z10) {
            dimension79.setTimeslot(GAUtil.getTimeSlot());
        }
        return dimension79;
    }

    public static String getGAKey(Map<String, Object> map) {
        return map == null ? "" : getValueFromGAData(map, GAUtil.KEY_PREV_SCREEN_NAME);
    }

    private static String getParentPostion(Item item, Map<String, Object> map, int i10) {
        try {
            if (item.getStateMap().containsKey(SFConstants.COMBO_SUBVIEW_INDEX)) {
                return String.valueOf(Integer.parseInt(item.getStateMap().get(SFConstants.COMBO_SUBVIEW_INDEX).toString()) + 1);
            }
        } catch (NumberFormatException e10) {
            LogUtils.e("GaBuilder", "Error parsing combo subview index from stateMap", e10);
        }
        return (map == null || !map.containsKey(GAUtil.KEY_PREV_WIDGET_POSITION)) ? String.valueOf(i10 + 1) : String.valueOf(map.get(GAUtil.KEY_PREV_WIDGET_POSITION));
    }

    public static String getPromotionName(Map<String, Object> map) {
        return getDimension24ForInfiniteGrid(map);
    }

    public static String getSlotPostion(Item item, int i10, int i11) {
        return (item.getmIsFollowing().booleanValue() ? "fixed-slot_" : "slot_") + (i10 + 1) + "_" + getParentPostion(item, item.getGaData(), i11) + "_" + item.getItemListSize();
    }

    private static String getValueFromGAData(Map<String, Object> map, String str) {
        Object obj;
        return (map == null || (obj = map.get(str)) == null) ? "" : String.valueOf(obj);
    }

    public static String getPromotionName(Item item) {
        return "/-" + item.getParentType();
    }

    public static GAImpression buildImpression(Item item, int i10) {
        GAImpression gAImpression = new GAImpression();
        gAImpression.setmId(item.getmId());
        gAImpression.setmName(item.getmName());
        String dimension24ForInfiniteGrid = getDimension24ForInfiniteGrid(item.getGaData());
        gAImpression.setmList(dimension24ForInfiniteGrid);
        gAImpression.setMbrand(item.getmBrand());
        gAImpression.setmPrice(item.getOfferPrice());
        gAImpression.setmDimesion24(dimension24ForInfiniteGrid);
        String strValueOf = String.valueOf(i10 + 1);
        gAImpression.setmPosition(strValueOf);
        gAImpression.setmDimension25(strValueOf);
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        if (communicationListener != null) {
            gAImpression.setmDimesion39(communicationListener.getSiteId());
        }
        gAImpression.setmDimesion70(strValueOf);
        gAImpression.setmDimesion41(item.getmMerchantName());
        appendDimension79(gAImpression, item.getPromoData());
        if (item.getSponsored()) {
            gAImpression.setDimension52(item.getPlaTrackingId());
        }
        return gAImpression;
    }

    public static GAImpression buildImpression(CJRGridProduct cJRGridProduct, int i10) {
        GAImpression gAImpression = new GAImpression();
        if (cJRGridProduct != null) {
            gAImpression.setmName(cJRGridProduct.getName());
            gAImpression.setmId(cJRGridProduct.getProductID());
            gAImpression.setMbrand(cJRGridProduct.getBrand());
            gAImpression.setmPrice(cJRGridProduct.getDiscountedPrice());
            String dimension24ForInfiniteGrid = getDimension24ForInfiniteGrid(cJRGridProduct.getGaData());
            gAImpression.setmDimesion24(dimension24ForInfiniteGrid);
            String strValueOf = String.valueOf(i10 + 1);
            gAImpression.setmPosition(strValueOf);
            gAImpression.setmDimension25(strValueOf);
            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
            if (communicationListener != null) {
                gAImpression.setmDimesion39(communicationListener.getSiteId());
            }
            gAImpression.setmDimesion70(strValueOf);
            gAImpression.setmList(dimension24ForInfiniteGrid);
            gAImpression.setmDimesion41(cJRGridProduct.getMerchantName());
            gAImpression.setCategory(getAncestorsNames((ArrayList) cJRGridProduct.getAncestors()));
            gAImpression.setDimension43(getAncestorsIds((ArrayList) cJRGridProduct.getAncestors()));
            appendDimension79(gAImpression, cJRGridProduct.getPromoData());
            if (cJRGridProduct.isSponsored()) {
                gAImpression.setDimension52(cJRGridProduct.getPlaTrackingId());
            }
        }
        return gAImpression;
    }

    public static Promotion buildPromotion(View view, int i10) {
        String promotionName = getPromotionName(view.getGaData());
        Promotion promotion = new Promotion();
        promotion.setId(String.valueOf(view.getId()));
        promotion.setName(promotionName);
        promotion.setPosition(String.valueOf(i10 + 1));
        promotion.setDimension40(getContainerId(view));
        promotion.setCreative(view.getTitle());
        return promotion;
    }
}
