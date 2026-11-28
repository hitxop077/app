package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.databinding.ItemSmartGrpGridBinding;
import net.one97.storefront.databinding.LytScroll4xnItemBinding;
import net.one97.storefront.ga.GaBuilder;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ITimerListener;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.ImageStateCallback;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFHandler;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.fragment.SFTabbed1Fragment;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.VerticalVHClickListener;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ClickableRVChildViewHolder extends SFBaseViewHolder {
    public static final String TAG = "ClickableRVChildViewHolder";
    private static String verticalName;
    private CustomAction customAction;
    private IGAHandlerListener gaListener;
    private androidx.databinding.VI3TfJlk mChildBinding;
    Set<String> widgetWithTitleHeaderSet;

    public ClickableRVChildViewHolder(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.widgetWithTitleHeaderSet = net.one97.storefront.utils.IGmZk.eszJ2B0a(new String[]{ViewHolderFactory.TYPE_LIST_BIG, ViewHolderFactory.TYPE_LINE_LINK_DISPLAY, ViewHolderFactory.TYPE_PORTRAIT_3XN, "carousel-2", ViewHolderFactory.TYPE_CAROUSEL_TOI, ViewHolderFactory.TYPE_CASHBACK_OFFER_WIDGET, ViewHolderFactory.TYPE_SMART_ICON_LIST, ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL, ViewHolderFactory.TYPE_COMBO_CAROUSEL, ViewHolderFactory.TYPE_CAROUSEL_4, ViewHolderFactory.TYPE_CAROUSEL_TICKER, ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON, ViewHolderFactory.TYPE_PORTRAIT_CARD_CAROUSEL, ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, ViewHolderFactory.TYPE_CAROUSEL_BS1, ViewHolderFactory.TYPE_COMBO_STATIC, ViewHolderFactory.TYPE_COMBO_STATIC_V2, ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN, ViewHolderFactory.TYPE_ITEM_TABBED, ViewHolderFactory.CASHBACK_ACTIVE_OFFER, ViewHolderFactory.TYPE_TRAVEL_WIDGET});
        this.mChildBinding = vI3TfJlk;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    private Item constructItem(String str) {
        Item item = new Item();
        item.setUrlType("embed");
        item.setmUrl(str);
        return item;
    }

    private void defaultDeeplinkHandling(View view) {
        Item item = new Item();
        item.setmUrl(view.getViewTab().getUrl());
        item.setUrlType(view.getUrlType());
        item.setmId(view.getId() + view.getShowMoreLabel());
        item.setParentType(view.getTitle());
        item.setmName("View All");
        item.setMore(true);
        item.setAddedtoGA(Boolean.TRUE);
        item.setGaData(getGAData());
        Item expIds = SFUtils.INSTANCE.setExpIds(item, view);
        expIds.setStorefrontUiType(view.getStorefrontUiType());
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.mChildBinding.getRoot().getContext(), this.customAction), expIds);
        dismissTooltipOnViewAllClick();
    }

    public static /* synthetic */ void eImdmIyv(ImageView imageView, Item item, String str, int i10, boolean z10, Context context) {
        int measuredWidth = imageView.getMeasuredWidth();
        item.setImageWidth(measuredWidth);
        loadImage(str, measuredWidth, i10, imageView, z10, context, item);
    }

    private void fireHeaderFooterGA(Item item, String str, View view, String str2) {
        if (this.gaListener == null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(getContext(), str, str2, view.getId().toString(), null, view.getGaKey() != null ? view.getGaKey() : "/", view.getVerticalName());
        } else {
            item.getStateMap().put(SFConstants.FLAVOUR_KEY, CustomActionHelper.INSTANCE.getFlavour(this.customAction));
            this.gaListener.onItemClick(item, 0, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    public static Drawable getCustomPlaceHolder(Item item, Context context) {
        double dDoubleValue;
        Object obj = item.getParentProperties().get(SFConstants.VIEW_PROPERTIES);
        boolean z10 = obj instanceof Properties;
        String customPlaceHolder = z10 ? ((Properties) obj).getCustomPlaceHolder() : null;
        double d10 = 1.0d;
        if (z10) {
            Properties properties = (Properties) obj;
            if (properties.getPlaceHolderAlpha() != null) {
                dDoubleValue = properties.getPlaceHolderAlpha().doubleValue();
            } else {
                dDoubleValue = 1.0d;
            }
        } else {
            dDoubleValue = 1.0d;
        }
        if (dDoubleValue < 0.0d) {
            dDoubleValue = 0.0d;
        } else if (dDoubleValue > 1.0d) {
            dDoubleValue = 1.0d;
        }
        boolean zIsDarkModeEnabled = SFUtils.INSTANCE.isDarkModeEnabled(item);
        LogUtils.d("getCustomPlaceHolder", "${isDarkModeSupported = }" + zIsDarkModeEnabled + " ");
        if (zIsDarkModeEnabled && customPlaceHolder == null) {
            customPlaceHolder = String.format("#%06x", Integer.valueOf(SFPaletteUtility.resolveColor(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.IMAGE_PLACEHOLDER_BG_COLOR, R.color.transparent, null, null), true) & 16777215));
        } else {
            d10 = dDoubleValue;
        }
        return !TextUtils.isEmpty(customPlaceHolder) ? ImageUtility.getCustomDrawable(context, customPlaceHolder, (int) (d10 * 255.0d), zIsDarkModeEnabled) : fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.picasso_default_placeholder);
    }

    public static HashMap<String, Object> getEventMap(View view, String str, String str2, String str3) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", str);
        map.put("vertical_name", view.getVerticalName());
        map.put("screenName", view.getGaKey());
        map.put("event_category", str2);
        map.put("view_id", view.getId());
        map.put("event_value", 0);
        map.put(GAUtil.EVENT, "custom_event");
        if (str3 != null && !TextUtils.isEmpty(str3)) {
            map.put("event_label", str3);
        }
        return map;
    }

    private static B7.RFQ3AA8 getImageCallback(final Item item, final ImageView imageView, String str) {
        return (!item.isGAComplianceEnabled() || item.getAddedtoGA().booleanValue()) ? new ImageStateCallback<Drawable>(item, str, item.getNetworkVerticalID()) { // from class: net.one97.storefront.view.viewholder.ClickableRVChildViewHolder.2
            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
            public void onError(Exception exc) {
                ImageView imageView2 = imageView;
                if ((imageView2 instanceof SFImageView) && ((SFImageView) imageView2).parentVH != null) {
                    ((SFImageView) imageView2).parentVH.imageLoadedSuccessfully(item, false);
                }
                super.onError(exc);
            }

            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                super.onSuccess(drawable, lNd998w);
                ImageView imageView2 = imageView;
                if (!(imageView2 instanceof SFImageView) || ((SFImageView) imageView2).parentVH == null) {
                    return;
                }
                ((SFImageView) imageView2).parentVH.imageLoadedSuccessfully(item, true);
            }
        } : new ImageStateCallback<Drawable>(item, str, item.getNetworkVerticalID()) { // from class: net.one97.storefront.view.viewholder.ClickableRVChildViewHolder.1
            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
            public void onError(Exception exc) {
                SFUtils.logPulseJourney("Image download failed for item ", item);
                ImageView imageView2 = imageView;
                if ((imageView2 instanceof SFImageView) && ((SFImageView) imageView2).parentVH != null) {
                    ((SFImageView) imageView2).parentVH.imageLoadedSuccessfully(item, false);
                }
                super.onError(exc);
            }

            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                super.onSuccess(drawable, lNd998w);
                SFUtils.logPulseJourney("Image downloaded for item ", item);
                ImageView imageView2 = imageView;
                if (!(imageView2 instanceof SFImageView) || ((SFImageView) imageView2).parentVH == null) {
                    SFUtils.logPulseJourney("Image downloaded but support absent, please extend your imageview with SFImageView ", item);
                    return;
                }
                SFUtils.logPulseJourney("Going to check compliance after ImageDowload callback ", item);
                Item item2 = item;
                SFUtils.handleGAImpression(item2, item2.getViewPortPosition(), ((SFImageView) imageView).parentVH.getIgaHandlerListener(), "ImageDownloadCallback");
                ((SFImageView) imageView).parentVH.imageLoadedSuccessfully(item, true);
            }
        };
    }

    private String getLocationForClickForFolderView(Item item, int i10) {
        android.view.View viewFindViewById;
        String mUrl = item.getMUrl();
        if (item.getStorefrontUiType() != null) {
            mUrl = mUrl + String.format("&%1$s=%2$s", "storefront_ui_type", item.getStorefrontUiType());
        }
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mChildBinding;
        if ((vI3TfJlk instanceof LytScroll4xnItemBinding) || (vI3TfJlk instanceof ItemSmartGrpGridBinding)) {
            if (vI3TfJlk instanceof LytScroll4xnItemBinding) {
                int i11 = i10 % 4;
                if (i11 == 0) {
                    viewFindViewById = ((LytScroll4xnItemBinding) vI3TfJlk).accItem1.getRoot().findViewById(R.id.groupImageView);
                } else if (i11 == 1) {
                    viewFindViewById = ((LytScroll4xnItemBinding) vI3TfJlk).accItem2.getRoot().findViewById(R.id.groupImageView);
                } else if (i11 != 2) {
                    viewFindViewById = i11 != 3 ? null : ((LytScroll4xnItemBinding) vI3TfJlk).accItem4.getRoot().findViewById(R.id.groupImageView);
                } else {
                    viewFindViewById = ((LytScroll4xnItemBinding) vI3TfJlk).accItem3.getRoot().findViewById(R.id.groupImageView);
                }
            } else {
                viewFindViewById = vI3TfJlk.getRoot().findViewById(R.id.groupImageView);
            }
            if (viewFindViewById != null) {
                int[] iArr = new int[2];
                viewFindViewById.getLocationOnScreen(iArr);
                float width = viewFindViewById.getWidth();
                try {
                    if (Uri.parse(mUrl).getQueryParameterNames().contains(SFConstants.SF_X)) {
                        mUrl = item.getmNewurl();
                    } else {
                        item.setmNewurl(mUrl);
                    }
                    return Uri.parse(mUrl).buildUpon().appendQueryParameter(SFConstants.SF_X, String.valueOf(iArr[0] + (width / 2.0f))).appendQueryParameter(SFConstants.SF_Y, String.valueOf(iArr[1])).toString();
                } catch (Exception e10) {
                    e10.getMessage();
                    return mUrl;
                }
            }
        }
        return mUrl;
    }

    private void handleCommonTabVCtaClick(View view) {
        if (view.getPropertiesMap() == null || view.getPropertiesMap().getString(SFConstants.TAB_VCTA) == null || TextUtils.isEmpty(view.getPropertiesMap().getString(SFConstants.TAB_VCTA))) {
            return;
        }
        Item item = new Item();
        item.setmUrl(view.getPropertiesMap().getString(SFConstants.TAB_VCTA));
        item.setUrlType("embed");
        item.setmId(view.getId() + view.getShowMoreLabel());
        item.setParentType(view.getType());
        item.setmName(!TextUtils.isEmpty(view.getShowMoreLabel()) ? view.getShowMoreLabel() : "");
        item.setStorefrontUiType(view.getStorefrontUiType());
        item.setMore(true);
        item.setAddedtoGA(Boolean.TRUE);
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction), SFUtils.INSTANCE.setExpIds(item, view));
    }

    public static boolean isValidTextFooter(View view) {
        if (view.getFooter() != null) {
            return (TextUtils.isEmpty(view.getFooter().getTitle()) && TextUtils.isEmpty(view.getFooter().getCtaLabel())) ? false : true;
        }
        return false;
    }

    private static void loadImage(String str, int i10, int i11, ImageView imageView, boolean z10, Context context, Item item) {
        HomeUtils.d("loadImage called with viewMeasuredWidth = " + i10, false);
        HomeUtils.d("loadImage called with url = " + str, false);
        if (i10 > 0) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("imwidth", String.valueOf(i10));
            builderBuildUpon.appendQueryParameter("impolicy", "hq");
            try {
                if (SFArtifact.getInstance().getSfRemoteDataManager().isImFormatEnabled()) {
                    builderBuildUpon.appendQueryParameter("imformat", "chrome");
                }
            } catch (Exception e10) {
                LogUtils.e("ClickableRVChildViewHolder", "Unexpected exception", e10);
            }
            str = builderBuildUpon.toString();
        }
        String str2 = str;
        if (imageView == null || imageView.getContext() == null) {
            return;
        }
        Drawable customPlaceHolder = getCustomPlaceHolder(item, context);
        MetaDetails metaDetails = (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        if (i11 == 0) {
            ImageUtility.getInstance().loadImageWithOutCornerRadius(imageView, str2, z10, context, verticalName, customPlaceHolder, getImageCallback(item, imageView, str2), metaDetails);
        } else if (i11 > 0) {
            ImageUtility.getInstance().loadImageWithPlaceHolder(imageView, str2, i11, z10, context, verticalName, customPlaceHolder, getImageCallback(item, imageView, str2), metaDetails);
        }
    }

    public static void loadImageAsync(ImageView imageView, Context context, Item item, String str) {
        Drawable customPlaceHolder = getCustomPlaceHolder(item, context);
        MetaDetails metaDetails = (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        ImageUtility.getInstance();
        ImageUtility.loadImageAsync(imageView, context, item.getmImageUrl(), str, customPlaceHolder, metaDetails);
    }

    public static void loadImageWithOutCornerRadius(ImageView imageView, Item item, boolean z10, Context context, String str) {
        ImageUtility.getInstance().loadImageWithOutCornerRadius(imageView, item.getmImageUrl(), z10, context, str, getCustomPlaceHolder(item, context), null, (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null));
    }

    public static void loadItemImageUrl(ImageView imageView, Item item, int i10, boolean z10, boolean z11, int i11, Context context, boolean z12, boolean z13, CustomAction customAction) {
        String str = item.getmImageUrl();
        Drawable placeholderDrawable = null;
        MetaDetails metaDetails = (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        if (z13 && customAction != null && imageView != null) {
            placeholderDrawable = ImageUtility.getPlaceholderDrawable(imageView.getContext(), customAction);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (context == null) {
            context = imageView.getContext();
        }
        if (z11) {
            ImageUtility.getInstance().loadImageWithOutPlaceHolder(imageView, str, z10, context, verticalName, metaDetails);
            return;
        }
        Context context2 = context;
        if (z12) {
            ImageUtility.getInstance().loadImageWithOvalPlaceHolder(imageView, str, i10, z10, context2, verticalName, metaDetails);
            return;
        }
        if (i11 != 0) {
            ImageUtility.getInstance().loadImageWithCustomPlaceHolder(imageView, str, z10, Integer.valueOf(i11), context2, verticalName, null, metaDetails);
            return;
        }
        if (placeholderDrawable != null) {
            ImageUtility.getInstance().loadImageWithCustomPlaceHolder(imageView, str, z10, placeholderDrawable, context2, verticalName, null, metaDetails);
        } else if (i10 == 0) {
            ImageUtility.getInstance().loadImageWithOutCornerRadius(imageView, str, z10, context2, verticalName, metaDetails);
        } else if (i10 > 0) {
            ImageUtility.getInstance().loadImageWithPlaceHolder(imageView, str, i10, z10, context2, verticalName, metaDetails);
        }
    }

    public static void setImagePostMeasure(final ImageView imageView, final Item item, final int i10, final boolean z10, Context context) {
        if (item != null) {
            if (context == null) {
                context = imageView.getContext();
            }
            final Context context2 = context;
            final String str = (ViewHolderFactory.TYPE_THIN_SMALL_BANNER.equalsIgnoreCase(item.getParentType()) && "v2".equalsIgnoreCase(item.getStorefrontUiType()) && !StringUtils.isEmpty(item.getmAltImageUrl())) ? item.getmAltImageUrl() : item.getmImageUrl();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (SFArtifact.getInstance().getSfRemoteDataManager().isAkamaiParamsEnabled()) {
                loadImage(str, 0, i10, imageView, z10, context2, item);
            } else if (item.getImageWidth() == -1) {
                imageView.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.H8UuVVi
                    @Override // java.lang.Runnable
                    public final void run() {
                        ClickableRVChildViewHolder.eImdmIyv(imageView, item, str, i10, z10, context2);
                    }
                });
            } else {
                loadImage(str, item.getImageWidth(), i10, imageView, z10, context2, item);
            }
        }
    }

    public static void setImageUrl(ImageView imageView, String str, int i10, boolean z10, boolean z11, int i11, Context context, boolean z12, CustomAction customAction, boolean z13) {
        MetaDetails metaDetails = null;
        Drawable placeholderDrawable = (!z13 || customAction == null || imageView == null) ? null : ImageUtility.getPlaceholderDrawable(imageView.getContext(), customAction);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context context2 = context == null ? imageView.getContext() : context;
        if (customAction != null && customAction.getIsfContainerDataProvider() != null && customAction.getIsfContainerDataProvider().getMetaDetails() != null) {
            metaDetails = customAction.getIsfContainerDataProvider().getMetaDetails();
        }
        MetaDetails metaDetails2 = metaDetails;
        if (z11) {
            ImageUtility.getInstance().loadImageWithOutPlaceHolder(imageView, str, z10, context2, verticalName, metaDetails2);
            return;
        }
        Context context3 = context2;
        if (z12) {
            ImageUtility.getInstance().loadImageWithOvalPlaceHolder(imageView, str, i10, z10, context3, verticalName, metaDetails2);
            return;
        }
        if (placeholderDrawable != null) {
            ImageUtility.getInstance().loadImageWithCustomPlaceHolder(imageView, str, z10, placeholderDrawable, context3, verticalName, null, metaDetails2);
            return;
        }
        if (i11 != 0) {
            ImageUtility.getInstance().loadImageWithCustomPlaceHolder(imageView, str, z10, Integer.valueOf(i11), context3, verticalName, null, metaDetails2);
        } else if (i10 == 0) {
            ImageUtility.getInstance().loadImageWithOutCornerRadius(imageView, str, z10, context3, verticalName, metaDetails2);
        } else if (i10 > 0) {
            ImageUtility.getInstance().loadImageWithPlaceHolder(imageView, str, i10, z10, context3, verticalName, metaDetails2);
        }
    }

    public static void setOnlyImageUrl(ImageView imageView, String str, Context context, CustomAction customAction) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (context == null) {
            context = imageView.getContext();
        }
        ImageUtility.getInstance().loadImageWithOutCornerRadius(imageView, str, false, context, verticalName, (customAction == null || customAction.getIsfContainerDataProvider() == null || customAction.getIsfContainerDataProvider().getMetaDetails() == null) ? null : customAction.getIsfContainerDataProvider().getMetaDetails());
    }

    public boolean checkHeaderSubtitleVisibility(View view) {
        return (ViewHolderFactory.TYPE_LIST_BIG.equals(view.getType()) || ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equals(view.getType()) || ViewHolderFactory.TYPE_CAROUSEL_BS1.equals(view.getType())) ? false : true;
    }

    public boolean checkV1HeaderIconVisibility(View view) {
        if (view == null || view.getViewTab() == null || view.getViewTab().getType() == null) {
            return false;
        }
        return "image".equalsIgnoreCase(view.getViewTab().getType()) || SFConstants.TYPE_BIG_IMAGE.equalsIgnoreCase(view.getViewTab().getType());
    }

    public boolean checkV1WidgetHeaderVisibility(View view) {
        return "v1".equalsIgnoreCase(getStorefrontUIType());
    }

    public boolean checkViewAllImageVisibilityForCommonHeader(View view) {
        if ((view != null && view.getViewTab() != null && view.getViewTab().getType() != null && !"image".equalsIgnoreCase(view.getViewTab().getType()) && !SFConstants.TYPE_BIG_IMAGE.equalsIgnoreCase(view.getViewTab().getType())) || view == null || view.getViewTab() == null) {
            return false;
        }
        return !TextUtils.isEmpty(view.getViewTab().getImageUrl());
    }

    public boolean checkViewAllVisibility(View view) {
        if (view != null && (view.isValidVewAllData() || view.isShowOnlyViewAllData())) {
            return true;
        }
        if (view == null || (TextUtils.isEmpty(view.getmSeeAllSeoUrl()) && TextUtils.isEmpty(view.getSeourl()) && TextUtils.isEmpty(view.getmSeeAllUrl()))) {
            return false;
        }
        return view.getType().equals(ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON_2XN) || view.getType().equals(ViewHolderFactory.TYPE_CAROUSEL_BS1) || view.getType().equals("carousel-2") || view.getType().equals(ViewHolderFactory.TYPE_SMART_ICON_GRID);
    }

    public boolean checkViewAllVisibilityForCommonHeader(View view) {
        if (view != null && view.getViewTab() != null && TextUtils.isEmpty(view.getViewTab().getType()) && view.shouldShowViewTabImage()) {
            return false;
        }
        if (view == null || view.getViewTab() == null || view.getViewTab().getType() == null || view.getViewTab().getType().equals("text")) {
            return checkViewAllVisibility(view);
        }
        return false;
    }

    public boolean checkWidgetHeaderVisibility(View view) {
        return "v2".equalsIgnoreCase(getStorefrontUIType()) && view != null && this.widgetWithTitleHeaderSet.contains(view.getType());
    }

    public void dismissTooltipOnViewAllClick() {
        CustomAction customAction = this.customAction;
        if (customAction == null || customAction.getIsfContainerDataProvider() == null) {
            return;
        }
        ITooltipManager tooltipManager = this.customAction.getIsfContainerDataProvider().getTooltipManager();
        if (tooltipManager instanceof SfTooltipManager) {
            SfTooltipManager sfTooltipManager = (SfTooltipManager) tooltipManager;
            sfTooltipManager.resetWalkthroughFromVertical();
            sfTooltipManager.dismissCurrentTooltipPopup();
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        verticalName = view.getVerticalName();
    }

    public void enableItemClick() {
        this.mChildBinding.setVariable(BR.handler, this);
    }

    public void fireGA(String str, Item item, int i10, AppCompatImageView appCompatImageView) {
        if (SFBaseViewHolder.isSfImplementationAvailable()) {
            if (appCompatImageView != null) {
                appCompatImageView.performClick();
            }
            SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(this.mChildBinding.getRoot().getContext(), "brandstore_widget", "visit_store_clicked", str, null, "homepage", "homescreen");
        }
    }

    public void fireViewAllButtonGa(Item item, String str) {
        if (this.gaListener == null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(this.mChildBinding.getRoot().getContext(), this.mChildBinding.getRoot().getContext().getString(R.string.menu_widget), !TextUtils.isEmpty(item.getmName()) ? item.getmName() : "_clicked", str, null, "/", this.mChildBinding.getRoot().getContext().getString(R.string.verticalId));
        } else {
            item.getStateMap().put(SFConstants.FLAVOUR_KEY, CustomActionHelper.INSTANCE.getFlavour(this.customAction));
            this.gaListener.onItemClick(item, 0, true);
        }
    }

    public android.view.View.OnClickListener getClickListener(final Item item, final int i10) {
        return new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.ClickableRVChildViewHolder.3
            @Override // android.view.View.OnClickListener
            public void onClick(android.view.View view) {
                item.getParentType();
                ClickableRVChildViewHolder.this.handleDeepLink(item, i10);
            }
        };
    }

    public Context getContext() {
        CustomAction customAction = this.customAction;
        return (customAction == null || customAction.getActivityListener() == null) ? this.mChildBinding.getRoot().getContext() : this.customAction.getActivityListener().getHostActivity();
    }

    public String getViewAllDeepLink(View view) {
        if (TextUtils.isEmpty(view.getmSeeAllSeoUrl())) {
            return !TextUtils.isEmpty(view.getSeourl()) ? view.getSeourl() : view.getmSeeAllUrl();
        }
        return view.getmSeeAllSeoUrl();
    }

    public String getViewAllLabel(View view) {
        return (view == null || !(view.isValidVewAllData() || view.isShowOnlyViewAllData())) ? this.mChildBinding.getRoot().getContext().getString(R.string.view_all) : view.getViewTab().getLabel();
    }

    public void handleCTAClick(Item item) {
        try {
            Item item2 = (Item) new Gson().fromJson(new Gson().toJson(item), Item.class);
            if (item.getCta() != null && !StringUtils.isEmpty(item.getCta().getUrl())) {
                item2.setmUrl(item.getCta().getUrl());
            }
            handleDeepLink(item2, getAbsoluteAdapterPosition());
        } catch (Exception e10) {
            LogUtils.e("ClickableRVChildViewHolder", "Unexpected exception", e10);
            LogUtils.printStackTrace(e10);
        }
    }

    public void handleDeepLink(Item item, int i10) {
        try {
            if (SFConstants.SF_POPUP.equals(Uri.parse(item.getMUrl()).getHost())) {
                item.setUrl(getLocationForClickForFolderView(item, i10));
            }
        } catch (Exception e10) {
            LogUtils.e("ClickableRVChildViewHolder", "Unexpected exception", e10);
            e10.getMessage();
        }
        DeeplLinkHandler.INSTANCE.handleDeepLink(item, i10, this.gaListener, getGAData(), CustomActionHelper.INSTANCE.getHostActivity(this.mChildBinding.getRoot().getContext(), this.customAction), this.customAction);
    }

    public void handleDeeplinkWithOutPromotionClick(Item item, int i10) {
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.mChildBinding.getRoot().getContext(), this.customAction), item);
    }

    public void handleFooterClick(View view) {
        SFJsonObject propertiesMap = view.getPropertiesMap();
        if (view.getFooter() == null || TextUtils.isEmpty(view.getFooter().getCtaUrl())) {
            return;
        }
        String ctaUrl = view.getFooter().getCtaUrl();
        String string = !TextUtils.isEmpty(propertiesMap.getString("tab_ga_category")) ? propertiesMap.getString("tab_ga_category") : view.getTitle();
        if (TextUtils.isEmpty(ctaUrl)) {
            return;
        }
        Item itemConstructItem = constructItem(ctaUrl);
        itemConstructItem.setParentType(string);
        itemConstructItem.setType(view.getType());
        itemConstructItem.setmId(view.getId().toString() + propertiesMap.getString(SFTabbed1Fragment.TAB_NAME));
        itemConstructItem.setmName("footer_cta");
        itemConstructItem.setTag(view.getId().toString());
        itemConstructItem.setAddedtoGA(Boolean.TRUE);
        itemConstructItem.setMore(true);
        itemConstructItem.setStorefrontId(view.getStorefrontId());
        if (view.getGaKey() != null) {
            itemConstructItem.setScreenName(view.getGaKey());
        }
        itemConstructItem.setVerticalName(view.getVerticalName());
        Item expIds = SFUtils.INSTANCE.setExpIds(itemConstructItem, view);
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction), expIds);
        fireHeaderFooterGA(expIds, view.getTitle(), view, SFConstants.FOOTER_CTA_CLICKED);
    }

    public void handleGridDeepLink(CJRGridProduct cJRGridProduct, int i10) {
        if (!SFBaseViewHolder.isSfImplementationAvailable() || cJRGridProduct == null) {
            return;
        }
        Item item = new Item();
        if (cJRGridProduct.getAttribute() != null) {
            item.setmUrl(cJRGridProduct.getAttribute().getH5DeeplinkUrl());
        }
        item.setmId(cJRGridProduct.getProductID() == null ? "0" : cJRGridProduct.getProductID());
        item.setPosition(i10);
        item.setmName(cJRGridProduct.getName());
        Map<String, Object> gAData = getGAData();
        if (gAData == null) {
            gAData = new HashMap<>();
        }
        gAData.put(GAUtil.KEY_PREV_GA_KEY, GaBuilder.getDimension24ForInfiniteGrid(gAData));
        item.setGaData(gAData);
        cJRGridProduct.setGaData(gAData);
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.mChildBinding.getRoot().getContext(), this.customAction), item);
    }

    public void handleHeaderClick(View view) {
        SFJsonObject propertiesMap = view.getPropertiesMap();
        if (TextUtils.isEmpty(getViewAllDeepLink(view))) {
            return;
        }
        String viewAllDeepLink = getViewAllDeepLink(view);
        String string = !TextUtils.isEmpty(propertiesMap.getString("tab_ga_category")) ? propertiesMap.getString("tab_ga_category") : view.getTitle();
        if (TextUtils.isEmpty(viewAllDeepLink)) {
            return;
        }
        Item itemConstructItem = constructItem(viewAllDeepLink);
        itemConstructItem.setParentType(string);
        itemConstructItem.setType(view.getType());
        itemConstructItem.setmId(view.getId().toString() + propertiesMap.getString(SFTabbed1Fragment.TAB_NAME));
        itemConstructItem.setmName("main_header");
        itemConstructItem.setTag(view.getId().toString());
        itemConstructItem.setAddedtoGA(Boolean.TRUE);
        itemConstructItem.setMore(true);
        itemConstructItem.setStorefrontId(view.getStorefrontId());
        if (view.getGaKey() != null) {
            itemConstructItem.setScreenName(view.getGaKey());
        }
        itemConstructItem.setVerticalName(view.getVerticalName());
        Item expIds = SFUtils.INSTANCE.setExpIds(itemConstructItem, view);
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction), expIds);
        fireHeaderFooterGA(expIds, view.getTitle(), view, SFConstants.MAIN_HEADER_CLICKED);
    }

    public void handleOnlyViewAllClick(View view) {
        Item item = new Item();
        item.setmUrl(getViewAllDeepLink(view));
        item.setUrlType(view.getUrlType());
        item.setmId(view.getId() + view.getShowMoreLabel());
        item.setParentType(view.getTitle());
        item.setmName("View All");
        item.setMore(true);
        item.setAddedtoGA(Boolean.TRUE);
        item.setGaData(getGAData());
        item.setStorefrontUiType(view.getStorefrontUiType());
        Item expIds = SFUtils.INSTANCE.setExpIds(item, view);
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.mChildBinding.getRoot().getContext(), this.customAction), expIds);
        dismissTooltipOnViewAllClick();
        fireViewAllButtonGa(expIds, view.getTitle());
    }

    public void handleRedirectionTabVCtaClick(View view) {
        handleCommonTabVCtaClick(view);
        sendCustomEventForCommonTabVCta(view, SFConstants.SF_BILL_PENDING_ANIMATION_CLICKED, getContext());
    }

    public void handleSubHeaderClick(View view) {
        SFJsonObject propertiesMap = view.getPropertiesMap();
        if (view.getHeader() == null || TextUtils.isEmpty(view.getHeader().getUrl())) {
            return;
        }
        String url = view.getHeader().getUrl();
        String string = !TextUtils.isEmpty(propertiesMap.getString("tab_ga_category")) ? propertiesMap.getString("tab_ga_category") : view.getTitle();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        Item itemConstructItem = constructItem(url);
        itemConstructItem.setParentType(string);
        itemConstructItem.setType(view.getType());
        itemConstructItem.setmId(view.getId().toString() + propertiesMap.getString(SFTabbed1Fragment.TAB_NAME));
        itemConstructItem.setmName("header_url");
        itemConstructItem.setTag(view.getId().toString());
        itemConstructItem.setAddedtoGA(Boolean.TRUE);
        itemConstructItem.setMore(true);
        itemConstructItem.setStorefrontId(view.getStorefrontId());
        if (view.getGaKey() != null) {
            itemConstructItem.setScreenName(view.getGaKey());
        }
        itemConstructItem.setVerticalName(view.getVerticalName());
        Item expIds = SFUtils.INSTANCE.setExpIds(itemConstructItem, view);
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction), expIds);
        fireHeaderFooterGA(expIds, view.getTitle(), view, SFConstants.HEADER_CTA_CLICKED);
    }

    public void handleToggleClick(Item item, int i10, boolean z10) {
        if (item == null || StringUtils.isEmpty(item.getTag())) {
            return;
        }
        DeeplLinkHandler.INSTANCE.firePromotionCLick(item, i10, getIgaHandlerListener(), getmCustomAction());
        if (notifyVerticalForClick(item, i10, z10)) {
            return;
        }
        sendToggleEventToClientApp(item, z10);
    }

    public void handleViewAllClick(View view) {
        if (!view.isValidVewAllData()) {
            handleOnlyViewAllClick(view);
        } else {
            viewAllRedirection(view);
            sendViewAllEvent(view);
        }
    }

    public void handleViewAllClickFor4xn(View view) {
        if (view == null || view.getViewTab() == null || TextUtils.isEmpty(view.getViewTab().getUrl())) {
            return;
        }
        viewAllRedirection(view);
        sendViewAllEvent(view);
    }

    public SFHandler initAutoScrollNew(View view, SFHandler sFHandler, ITimerListener iTimerListener, long j10, boolean z10) {
        if (view != null) {
            if (sFHandler != null) {
                sFHandler.stopHandler();
            }
            if (!z10) {
                LogUtils.d(TAG, "SWIPING disabled for" + view.getId());
                return null;
            }
            try {
                LogUtils.d(TAG, "swiping enabled" + view.getId() + "swipeDuration " + j10);
                return new SFHandler(iTimerListener, j10, 1);
            } catch (OutOfMemoryError e10) {
                LogUtils.e("ClickableRVChildViewHolder", "Unexpected exception", e10);
                LogUtils.printStackTrace(e10);
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
        return null;
    }

    public final boolean notifyVerticalForClick(Item item, int i10, boolean z10) {
        VerticalVHClickListener verticalClickListener;
        CustomAction customAction = this.customAction;
        if (customAction == null || (verticalClickListener = customAction.getVerticalClickListener()) == null || !verticalClickListener.onToggleClick(item, i10, z10)) {
            return false;
        }
        LogUtils.d(TAG, "Toggle click handled by client for item: " + item.getmTag() + ", value: " + z10);
        return true;
    }

    public void sendCustomEventForCommonTabVCta(View view, String str, Context context) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", str);
        map.put("vertical_name", view.getVerticalName());
        map.put("screenName", view.getGaKey());
        map.put("event_category", view.getTitle());
        map.put("view_id", view.getId());
        map.put(GAUtil.EVENT, "custom_event");
        if (view.getPropertiesMap() != null) {
            String string = view.getPropertiesMap().getString(SFConstants.TAB_VTEXT1);
            if (string != null && !TextUtils.isEmpty(string)) {
                map.put("event_label", string);
            }
            String string2 = view.getPropertiesMap().getString(SFConstants.TAB_VTEXT2);
            if (string2 != null && !TextUtils.isEmpty(string2)) {
                map.put("event_label2", string2);
            }
        }
        map.toString();
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
    }

    public void sendToggleEventToClientApp(Item item, boolean z10) {
        LogUtils.d(TAG, "Toggle value set for item: " + item.getmTag() + ", value: " + z10 + " calling jarvis bridge");
        SFArtifact.getInstance().getCommunicationListener().setToggleValue(getContext(), item.getmTag(), z10);
    }

    public void sendViewAllEvent(View view) {
        Item item = new Item();
        item.setType(view.getType());
        item.setmId(view.getId().toString());
        item.setmName("View All");
        item.setTag(view.getmViewTag());
        item.setAddedtoGA(Boolean.TRUE);
        item.setMore(true);
        item.setVerticalName(view.getVerticalName());
        item.setScreenName(view.getGaKey());
        item.setmTitle(view.getTitle());
        item.setmId(String.valueOf(view.getId()));
        item.setStorefrontId(view.getStorefrontId());
        item.setmSearchTerm(view.getmSearchTerm());
        item.setAdRequestId(view.getAdRequestId());
        item.setmTag(view.getmViewTag());
        item.setStorefrontUiType(view.getStorefrontUiType());
        if (view.getGaData().get(SFConstants.WIDGET_BIND_POSITION) instanceof Integer) {
            try {
                item.setPosition(Integer.parseInt(String.valueOf(view.getGaData().get(SFConstants.WIDGET_BIND_POSITION))) + 1);
            } catch (Exception e10) {
                LogUtils.e("ClickableRVChildViewHolder", "Unexpected exception", e10);
                item.setPosition(-1);
                e10.getMessage();
            }
        } else {
            item.setPosition(-1);
        }
        Item expIds = SFUtils.INSTANCE.setExpIds(item, view);
        GaHandler.getInstance().sendViewAllCustomEvent(getContext(), expIds.getScreenName(), expIds.getViewExp(), expIds.getPageExp(), expIds.getItemExp(), expIds.getType(), expIds.getVerticalName(), expIds.getmName() + "_clicked", expIds.getmId(), expIds.getmTitle(), expIds.getStorefrontId(), expIds.getmSearchTerm(), expIds.getAdRequestId(), expIds.getPosition(), getStorefrontUIType(), CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction));
    }

    public void viewAllRedirection(View view) {
        if (view.getViewTab() == null || TextUtils.isEmpty(view.getViewTab().getUrl())) {
            return;
        }
        Uri uri = Uri.parse(view.getViewTab().getUrl());
        if (uri != null) {
            try {
                if (SFConstants.LOCAL_VERTICAL.equals(uri.getHost())) {
                    if (this.customAction.getVerticalClickListener() != null) {
                        if (this.customAction.getVerticalClickListener().onLocalVerticalViewAllClick(view, view.getViewTab().getUrl())) {
                            dismissTooltipOnViewAllClick();
                            return;
                        } else {
                            defaultDeeplinkHandling(view);
                            dismissTooltipOnViewAllClick();
                            return;
                        }
                    }
                    return;
                }
            } catch (Exception e10) {
                LogUtils.e("ClickableRVChildViewHolder", "Unexpected exception", e10);
                LogUtils.printStackTrace(e10);
                return;
            }
        }
        defaultDeeplinkHandling(view);
    }

    public ClickableRVChildViewHolder(android.view.View view) {
        super(view);
        this.widgetWithTitleHeaderSet = net.one97.storefront.utils.IGmZk.eszJ2B0a(new String[]{ViewHolderFactory.TYPE_LIST_BIG, ViewHolderFactory.TYPE_LINE_LINK_DISPLAY, ViewHolderFactory.TYPE_PORTRAIT_3XN, "carousel-2", ViewHolderFactory.TYPE_CAROUSEL_TOI, ViewHolderFactory.TYPE_CASHBACK_OFFER_WIDGET, ViewHolderFactory.TYPE_SMART_ICON_LIST, ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL, ViewHolderFactory.TYPE_COMBO_CAROUSEL, ViewHolderFactory.TYPE_CAROUSEL_4, ViewHolderFactory.TYPE_CAROUSEL_TICKER, ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON, ViewHolderFactory.TYPE_PORTRAIT_CARD_CAROUSEL, ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, ViewHolderFactory.TYPE_CAROUSEL_BS1, ViewHolderFactory.TYPE_COMBO_STATIC, ViewHolderFactory.TYPE_COMBO_STATIC_V2, ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN, ViewHolderFactory.TYPE_ITEM_TABBED, ViewHolderFactory.CASHBACK_ACTIVE_OFFER, ViewHolderFactory.TYPE_TRAVEL_WIDGET});
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void inValidConfig(View view) {
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
    }
}
