package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Pair;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.customviews.SmartTextView;
import net.one97.storefront.databinding.Card2xnItemBinding;
import net.one97.storefront.databinding.ItemSmartGrpGridBinding;
import net.one97.storefront.databinding.NewItemSmartGrpGridBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.IOnVisibilityCallback;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageStateCallback;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.ProgrammaticIconAdsHelper;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.SmartGroupGridUtil;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SmartGroupItemVH extends ClickableRVChildViewHolder {
    public static final String TAG = "SmartGroupItemVH";
    private final CustomAction customAction;
    private ItemSmartGrpGridBinding dataBinding;
    private final Context mContext;
    androidx.databinding.VI3TfJlk viewDataBinding;

    public SmartGroupItemVH(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, String str) {
        this(vI3TfJlk, iGAHandlerListener, customAction, i10);
    }

    private static void applyInput4xnLabelTopSpacing(TextView textView, ImageView imageView, TextView textView2, boolean z10) {
        int iOsx7Pl0E = z10 ? p497q7.LNd998w.osx7Pl0E(14) : 0;
        if (textView != null && textView.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (!z10) {
                layoutParams.height = 0;
            } else if (textView.getVisibility() == 4) {
                layoutParams.height = iOsx7Pl0E;
            } else {
                layoutParams.height = -2;
            }
            textView.setLayoutParams(layoutParams);
        }
        setTopMarginIfChanged(imageView, 0);
        setTopMarginIfChanged(textView2, 0);
    }

    private void applyProgrammaticImageAdBinding(Item item, int i10) {
        ProgrammaticIconAdsHelper.applyProgrammaticImageAdBinding(this.mContext, item, getCategoryTitle(), i10);
    }

    private static ImageStateCallback<Drawable> createIconImageCallback(final ImageView imageView, final Item item, String str, CJRCommonNetworkCall.VerticalId verticalId) {
        return new ImageStateCallback<Drawable>(item, str, verticalId) { // from class: net.one97.storefront.view.viewholder.SmartGroupItemVH.1
            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
            public void onError(Exception exc) {
                super.onError(exc);
                SmartGroupItemVH.notifyParentImageLoaded(imageView, item, false);
            }

            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                super.onSuccess(drawable, lNd998w);
                SmartGroupItemVH.notifyParentImageLoaded(imageView, item, true);
            }
        };
    }

    public static void doImageWork(ImageView imageView, SmartTextView smartTextView, TextView textView, Item item, View view, int i10, CustomAction customAction) {
        doImageWork(imageView, smartTextView, textView, item, view, i10, 0, customAction);
    }

    private static boolean isCircularIcon(Item item) {
        return item != null && item.getStateMap().containsKey(SFConstants.IS_CIRCULAR) && SFUtils.INSTANCE.parseObject(item.getStateMap().get(SFConstants.IS_CIRCULAR));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doWorkOnInit$0() {
        getTextView().setBackground(SmartGroupGridUtil.setDrawableColor(this.mContext.getResources().getColor(R.color.transparent), this.mContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleGAImpression$1(Item item, int i10) {
        super.handleGAImpression(item, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$imageLoadedSuccessfully$2(Item item, int i10) {
        super.handleGAImpression(item, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyParentImageLoaded(ImageView imageView, Item item, boolean z10) {
        SFBaseViewHolder sFBaseViewHolder;
        if (ProgrammaticIconAdsHelper.isProgrammaticImageAd(item) && (imageView instanceof SFImageView) && (sFBaseViewHolder = ((SFImageView) imageView).parentVH) != null) {
            sFBaseViewHolder.imageLoadedSuccessfully(item, z10);
        }
    }

    public static void setCircleViewColor(ImageView imageView, SmartTextView smartTextView, Item item, CustomAction customAction) {
        if (!TextUtils.isEmpty(ProgrammaticIconAdsHelper.resolveIconImageUrl(item)) || item.isMore()) {
            imageView.setVisibility(0);
            if (smartTextView != null) {
                smartTextView.setVisibility(8);
                return;
            }
            return;
        }
        imageView.setVisibility(8);
        String nameIntial = !TextUtils.isEmpty(item.getNameIntial()) ? item.getNameIntial() : SmartGroupGridUtil.getFirstLetter(item);
        Pair<String, String> userInitialColors = SFPalette.INSTANCE.getUserInitialColors(nameIntial);
        String strComponent1 = !TextUtils.isEmpty(userInitialColors.component1()) ? userInitialColors.component1() : "";
        if (smartTextView != null) {
            smartTextView.setVisibility(0);
            smartTextView.setTextColor(SFSColorUtils.getParsedColor(userInitialColors.component2(), smartTextView.getContext()));
            smartTextView.setText(nameIntial);
            SFPaletteUtility.setSfBgColor(smartTextView, SFPaletteUtility.createSfBgColor(SFPalette.BG.ICON_BG_COLOR, R.color.color_DEF6FF, strComponent1, customAction));
        }
    }

    public static void setDrawable(ImageView imageView, Item item, View view, int i10, int i11) {
        if (item != null) {
            boolean zIsCircularIcon = isCircularIcon(item);
            String strResolveIconImageUrl = ProgrammaticIconAdsHelper.resolveIconImageUrl(item);
            ImageStateCallback<Drawable> imageStateCallbackCreateIconImageCallback = createIconImageCallback(imageView, item, strResolveIconImageUrl, view.getVerticalId());
            if (i11 == 0) {
                int i12 = R.drawable.sf_smart_grid_placeholder;
                if (SFUtils.INSTANCE.isDarkModeEnabled(item)) {
                    i12 = R.drawable.sf_smart_grid_placeholder_dark;
                }
                ImageUtility.getInstance().loadImageWithCustomPlaceHolder(imageView, strResolveIconImageUrl, false, Integer.valueOf(i12), imageView.getContext(), view.getVerticalName(), imageStateCallbackCreateIconImageCallback, (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null), zIsCircularIcon);
                return;
            }
            if (imageView.getTag() == null) {
                imageView.setImageResource(i11);
                if (item.getCustomProperties().containsKey(SFConstants.BUNDLE_ICON_URL)) {
                    imageView.setTag(item.getCustomProperties().getString(SFConstants.BUNDLE_ICON_URL));
                }
            }
            ImageUtility.getInstance().loadImageWithCustomPlaceHolder(imageView, strResolveIconImageUrl, false, Integer.valueOf(i11), imageView.getContext(), view.getVerticalName(), imageStateCallbackCreateIconImageCallback, (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null), zIsCircularIcon);
        }
    }

    private void setIconSize(android.view.View view, int i10) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || layoutParams.width == i10 || layoutParams.height == i10) {
            return;
        }
        layoutParams.width = i10;
        layoutParams.height = i10;
    }

    private static void setTopMarginIfChanged(android.view.View view, int i10) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.topMargin == i10) {
                return;
            }
            marginLayoutParams.topMargin = i10;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void setlableText(TextView textView, Item item) {
        if (item != null) {
            try {
                if (item.getLayout() != null && !TextUtils.isEmpty(item.getLayout().getmLabel())) {
                    textView.setText(item.getLayout().getmLabel());
                    return;
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return;
            }
        }
        textView.setVisibility(8);
    }

    private void setupVHForHomeExp(ItemSmartGrpGridBinding itemSmartGrpGridBinding) {
        ViewGroup.LayoutParams layoutParams = itemSmartGrpGridBinding.tvLabel.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = p497q7.LNd998w.osx7Pl0E(12);
        }
        ViewGroup.LayoutParams layoutParams2 = itemSmartGrpGridBinding.categoryTitle.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = p497q7.LNd998w.osx7Pl0E(8);
        }
        HomeRevampV3.INSTANCE.setItemTextStyle(itemSmartGrpGridBinding.categoryTitle, getmCustomAction());
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    public static void showHideTopLabel(TextView textView, Item item, View view, int i10, ImageView imageView, TextView textView2, CustomAction customAction) {
        if (textView != null) {
            int i11 = 4;
            if (!ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN.equalsIgnoreCase(view.getType()) && !ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID.equalsIgnoreCase(view.getType()) && !ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN.equalsIgnoreCase(view.getType()) && !ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN.equals(view.getType()) && !ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN_V2.equals(view.getType()) && !ViewHolderFactory.LAYOUT_SMART_CARD_4XN.equals(view.getType())) {
                if (item != null && item.getLayout() != null && !TextUtils.isEmpty(item.getLayout().getmLabel())) {
                    i11 = 0;
                }
                textView.setVisibility(i11);
                return;
            }
            boolean zEqualsIgnoreCase = ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN.equalsIgnoreCase(view.getType());
            boolean z10 = true;
            if (zEqualsIgnoreCase) {
                HomeRevampV3.input4xnTagEnabled(view.getType(), textView);
                if (item == null || !item.getTagRequired(i10)) {
                    z10 = false;
                }
            } else if (!HomeRevampV3.input4xnTagEnabled(view.getType(), textView) && (item == null || !item.getTagRequired(i10))) {
                z10 = false;
            }
            HomeRevampV3.adjustVHFor4xnItem(view.getType(), imageView, textView2);
            if (item != null && item.getLayout() != null && z10) {
                Item.LayoutData layout = item.getLayout();
                if (TextUtils.isEmpty(layout.getmLabel())) {
                    textView.setVisibility(4);
                } else {
                    textView.setText(layout.getmLabel());
                    textView.setVisibility(0);
                    SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.LABEL_TEXT_COLOR, R.color.color_text_101010, layout.getLabelColor(), customAction));
                    Drawable background = textView.getBackground();
                    if (background instanceof GradientDrawable) {
                        background.clearColorFilter();
                        SFPaletteUtility.setSfBgColor(textView, SFPaletteUtility.createSfBgColor(SFPalette.BG.LABEL_BG_COLOR, R.color.sf_tag_bg_color, layout.getLabelBgColor(), customAction));
                    }
                }
            } else if (z10) {
                textView.setVisibility(4);
            } else {
                textView.setVisibility(8);
            }
            if (zEqualsIgnoreCase) {
                applyInput4xnLabelTopSpacing(textView, imageView, textView2, z10);
            }
        }
    }

    public void applyTitleColor(View view) {
        ExtensionUtils.INSTANCE.setCustomFont(getCategoryTitle(), getCategoryTitle().getContext(), SFConstants.INTER_MEDIUM);
        if (WidgetUtil.INSTANCE.isBgGradientPresent(view)) {
            SFPaletteUtility.setSfTextColor(getCategoryTitle(), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TEXT_UNIVERSAL_LIGHT, R.color.color_ffffff, null, this.customAction));
            return;
        }
        int i10 = R.color.home_text_color;
        if ("v2".equals(SFUtils.getStorefrontUIType(this.customAction))) {
            i10 = R.color.title_color_regular;
        }
        SFPaletteUtility.setSfTextColor(getCategoryTitle(), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, i10, null, this.customAction));
    }

    public void attachItem() {
        Item boundItem = getBoundItem();
        if (boundItem == null || boundItem.isGaAdded()) {
            return;
        }
        handleGAImpression(boundItem, getAdapterPosition());
    }

    public void bindItem(Item item, View view, int i10) {
        doWorkOnBindItem(item, i10, view);
        setGAData(view.getGaData());
        reBind(item, view, i10);
        SFPreInflateLayoutManager.INSTANCE.logD("executed pending bindings for " + item.getmName() + "\b" + view.getTitle());
    }

    public void doWorkOnBindItem(Item item, int i10, View view) {
        getDataBinding().setVariable(BR.item, item);
        getDataBinding().setVariable(BR.position, Integer.valueOf(i10));
        item.setPosition(i10 + 1);
        AppCompatImageView imageView = getImageView();
        if (imageView instanceof SFImageView) {
            ((SFImageView) imageView).parentVH = this;
        }
        doImageWork(imageView, getTextView(), getTvLabel(), item, view, i10, getBundleIconByTag(item.getCustomProperties()), getmCustomAction());
        applyProgrammaticImageAdBinding(item, i10);
        applyTitleColor(view);
    }

    public void doWorkOnInit(int i10) {
        if (getTextView() != null) {
            getTextView().setOnVisibilityCallback(new IOnVisibilityCallback() { // from class: net.one97.storefront.view.viewholder.L6ItbIS
                @Override // net.one97.storefront.listeners.IOnVisibilityCallback
                public final void onVisibilityVisible() {
                    this.eszJ2B0a.lambda$doWorkOnInit$0();
                }
            });
        }
        getTvLabel().setBackground(CommonViewBindings.getRoundedDrawable(resolveColorInVH(SFPalette.BG.LABEL_BG_COLOR, (String) null, R.color.sf_white), this.mContext));
        if (i10 == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN)) {
            "v1".equals(getStorefrontUIType());
            int iConvertDpToPixel = ViewUtils.convertDpToPixel(48.0f, getContext());
            if (getTextView() != null) {
                getTextView().setTextSize(1, 16.0f);
                ExtensionUtils.INSTANCE.setCustomFont(getTextView(), getContext(), SFConstants.INTER_SEMIBOLD);
            }
            setIconSize(getImageView(), iConvertDpToPixel);
            setIconSize(getTextView(), iConvertDpToPixel);
            if ("v1".equals(getStorefrontUIType())) {
                setupVHForHomeExp(this.dataBinding);
            }
        } else if (i10 == -1 && !(this instanceof NewSmartGroupItemVH)) {
            int iConvertDpToPixel2 = ViewUtils.convertDpToPixel("v1".equals(getStorefrontUIType()) ? 32.0f : 36.0f, getContext());
            if (getTextView() != null) {
                getTextView().setTextSize(2, "v1".equals(getStorefrontUIType()) ? 12.0f : 18.0f);
            }
            setIconSize(getImageView(), iConvertDpToPixel2);
            setIconSize(getTextView(), iConvertDpToPixel2);
            if ("v1".equals(getStorefrontUIType())) {
                setupVHForHomeExp(this.dataBinding);
            }
        }
        if ("v2".equals(getStorefrontUIType())) {
            if (this.viewDataBinding instanceof NewItemSmartGrpGridBinding) {
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                ViewGroup acclParent = getAcclParent();
                Resources resources = getContext().getResources();
                int i11 = R.dimen.dimen_4dp;
                widgetUtil.setWidgetContainerMargin(acclParent, -1.0f, resources.getDimension(i11), -1.0f, getContext().getResources().getDimension(i11));
            } else {
                WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
                ViewGroup acclParent2 = getAcclParent();
                Resources resources2 = getContext().getResources();
                int i12 = R.dimen.smart_4xn_item_vertical_margin_v2;
                widgetUtil2.setWidgetContainerMargin(acclParent2, -1.0f, resources2.getDimension(i12), -1.0f, getContext().getResources().getDimension(i12));
            }
            getCategoryTitle().setTextSize(1, WidgetUtil.INSTANCE.getTitleSizeV2());
            ExtensionUtils.INSTANCE.setCustomFont(getCategoryTitle(), getContext(), SFConstants.INTER_MEDIUM);
            if (i10 != ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN)) {
                setIconSize(getImageView(), ViewUtils.convertDpToPixel(36.0f, getContext()));
                setIconSize(getTextView(), ViewUtils.convertDpToPixel(36.0f, getContext()));
            }
        }
    }

    public void doWorkOnReBind(Item item, int i10) {
        if (item == null || getDataBinding() == null) {
            return;
        }
        getDataBinding().setVariable(BR.item, item);
        handleTooltipForItem(item, i10);
    }

    public ViewGroup getAcclParent() {
        return this.dataBinding.accClParent;
    }

    public Item getBoundItem() {
        if (getDataBinding() != null) {
            if (getDataBinding() instanceof ItemSmartGrpGridBinding) {
                return ((ItemSmartGrpGridBinding) getDataBinding()).getItem();
            }
            if (getDataBinding() instanceof NewItemSmartGrpGridBinding) {
                return ((NewItemSmartGrpGridBinding) getDataBinding()).getItem();
            }
            if (getDataBinding() instanceof Card2xnItemBinding) {
                return ((Card2xnItemBinding) getDataBinding()).getItem();
            }
        }
        return null;
    }

    public SFRobotoTextView getCategoryTitle() {
        return this.dataBinding.categoryTitle;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        ItemSmartGrpGridBinding itemSmartGrpGridBinding = this.dataBinding;
        if (itemSmartGrpGridBinding != null) {
            return itemSmartGrpGridBinding.groupImageView;
        }
        return null;
    }

    public androidx.databinding.VI3TfJlk getDataBinding() {
        return this.viewDataBinding;
    }

    public AppCompatImageView getImageView() {
        return this.dataBinding.groupImageView;
    }

    public SmartTextView getTextView() {
        return this.dataBinding.textView;
    }

    public TextView getTvLabel() {
        return this.dataBinding.tvLabel;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public android.view.View getWidgetView(Item item) {
        return getAcclParent();
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void handleGAImpression(Item item, int i10) {
        if (item == null) {
            return;
        }
        if (ProgrammaticIconAdsHelper.shouldDeferStandardImpression(item)) {
            item.getmId();
            ProgrammaticIconAdsHelper.fireDeferredImpressionIfImageAlreadyLoaded(item, i10, new ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler() { // from class: net.one97.storefront.view.viewholder.YPuLKyXn
                @Override // net.one97.storefront.utils.ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler
                public final void fireImpression(Item item2, int i11) {
                    this.eszJ2B0a.lambda$handleGAImpression$1(item2, i11);
                }
            });
        } else {
            item.getmId();
            super.handleGAImpression(item, i10);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void imageLoadedSuccessfully(Item item, boolean z10) {
        super.imageLoadedSuccessfully(item, z10);
        ProgrammaticIconAdsHelper.handleProgrammaticIconImageLoadResult(this.mContext, item, getAdapterPosition(), z10, new ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler() { // from class: net.one97.storefront.view.viewholder.GYgUjW6
            @Override // net.one97.storefront.utils.ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler
            public final void fireImpression(Item item2, int i10) {
                this.eszJ2B0a.lambda$imageLoadedSuccessfully$2(item2, i10);
            }
        });
    }

    public void makeIcon32By32() {
        setIconSize(getImageView(), ViewUtils.convertDpToPixel(32.0f, getContext()));
        setIconSize(getTextView(), ViewUtils.convertDpToPixel(32.0f, getContext()));
    }

    public void makeTitle2LineAndTopMargin() {
        getCategoryTitle().setMinLines(2);
        getCategoryTitle().setTextSize(1, 12.0f);
        getCategoryTitle().setLineHeight(1, 16.0f);
        ExtensionUtils.INSTANCE.setCustomFont(getCategoryTitle(), getCategoryTitle().getContext(), SFConstants.INTER_MEDIUM);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getCategoryTitle().getLayoutParams();
        marginLayoutParams.setMargins(0, ViewUtils.convertDpToPixel(8.0f, getContext()), 0, 0);
        getCategoryTitle().setLayoutParams(marginLayoutParams);
    }

    public void reBind(Item item, View view, int i10) {
        setGAData(view.getGaData());
        if (item != null && getDataBinding() != null) {
            getDataBinding().setVariable(BR.item, item);
            getDataBinding().setVariable(BR.position, Integer.valueOf(i10));
        }
        if (item != null && !item.isGaAdded()) {
            LogUtils.d(getClass().getSimpleName(), "Rebinding for pos " + i10);
            handleGAImpression(item, i10);
        }
        doWorkOnReBind(item, i10);
    }

    public SmartGroupItemVH(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.dataBinding = null;
        this.viewDataBinding = null;
        this.mContext = vI3TfJlk.getRoot().getContext();
        this.customAction = customAction;
        this.viewDataBinding = vI3TfJlk;
        enableItemClick();
        if (vI3TfJlk instanceof ItemSmartGrpGridBinding) {
            this.dataBinding = (ItemSmartGrpGridBinding) vI3TfJlk;
            if (getImageView() instanceof SFImageView) {
                ((SFImageView) getImageView()).parentVH = this;
            }
            doWorkOnInit(i10);
        }
    }

    public static void doImageWork(ImageView imageView, SmartTextView smartTextView, TextView textView, Item item, View view, int i10, int i11, CustomAction customAction) {
        setCircleViewColor(imageView, smartTextView, item, customAction);
        setDrawable(imageView, item, view, i10, i11);
        showHideTopLabel(textView, item, view, i10, imageView, smartTextView, customAction);
    }
}
