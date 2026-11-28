package net.one97.storefront.view.viewholder;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.ItemSmartIconListBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SmartGroupGridUtil;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002J\b\u0010 \u001a\u00020\u0013H\u0002J\b\u0010!\u001a\u00020\u0013H\u0002J \u0010\"\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u001bJ\u0018\u0010%\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0017H\u0002J\u001a\u0010'\u001a\u00020\u00132\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010(\u001a\u00020)H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006*"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartItemListItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/ItemSmartIconListBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Lnet/one97/storefront/databinding/ItemSmartIconListBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/modal/sfcommon/View;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/ItemSmartIconListBinding;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "applyInitialsFallback", "applyLabelTopSpacing", "isLabelSpaceRequired", "", "setTopMargin", "viewToResize", "Landroid/view/View;", "topMargin", "applyItemTitleStyle", "applyIconSizeFromContainer", "setLabelData", "Landroid/widget/TextView;", TooltipItemAddressModel.TYPE_ITEM, "setIconSize", "containerSizePx", "setCircularImage", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartItemListItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private View view;
    private final ItemSmartIconListBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartItemListItemVH(ItemSmartIconListBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, View view) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.view = view;
        if (StringsKt.equals("v2", getStorefrontUIType(), true)) {
            ViewGroup.LayoutParams layoutParams = viewBinding.accSmartIconLl.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            ViewGroup.LayoutParams layoutParams2 = viewBinding.tvName.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) WidgetUtil.INSTANCE.getItemRightMargin();
        }
    }

    private final void applyIconSizeFromContainer() {
        View view = this.view;
        int iConvertDpToPixel = ViewUtils.convertDpToPixel(SmartItemListItemVHKt.resolveSmartIconListContainerSizeDp(view != null ? view.getContainerSize() : null), getContext());
        SFBaseImageView imgSmartIcon = this.viewBinding.imgSmartIcon;
        Intrinsics.checkNotNullExpressionValue(imgSmartIcon, "imgSmartIcon");
        setIconSize(imgSmartIcon, iConvertDpToPixel);
        TextView textView = this.viewBinding.textView;
        Intrinsics.checkNotNullExpressionValue(textView, "textView");
        setIconSize(textView, iConvertDpToPixel);
    }

    private final void applyInitialsFallback(Item data) {
        if (!TextUtils.isEmpty(data.getmImageUrl())) {
            this.viewBinding.imgSmartIcon.setVisibility(0);
            this.viewBinding.textView.setVisibility(8);
            return;
        }
        this.viewBinding.imgSmartIcon.setVisibility(4);
        String nameIntial = !TextUtils.isEmpty(data.getNameIntial()) ? data.getNameIntial() : SmartGroupGridUtil.getFirstLetter(data);
        if (TextUtils.isEmpty(nameIntial)) {
            this.viewBinding.textView.setVisibility(4);
            return;
        }
        this.viewBinding.textView.setVisibility(0);
        this.viewBinding.textView.setText(nameIntial);
        SFPalette sFPalette = SFPalette.INSTANCE;
        Intrinsics.checkNotNull(nameIntial);
        Pair<String, String> userInitialColors = sFPalette.getUserInitialColors(nameIntial);
        String first = userInitialColors.getFirst();
        this.viewBinding.textView.setTextColor(SFSColorUtils.getParsedColor(userInitialColors.getSecond(), this.viewBinding.textView.getContext()));
        TextView textView = this.viewBinding.textView;
        Intrinsics.checkNotNullExpressionValue(textView, "textView");
        SFPaletteUtility.setSfBgColor(textView, SFPaletteUtility.createSfBgColor(SFPalette.BG.ICON_BG_COLOR, R.color.color_DEF6FF, first, getmCustomAction()));
    }

    private final void applyItemTitleStyle() {
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        TextView tvName = this.viewBinding.tvName;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        companion.setCustomFont(tvName, getContext(), SFConstants.INTER_MEDIUM);
        TextView tvName2 = this.viewBinding.tvName;
        Intrinsics.checkNotNullExpressionValue(tvName2, "tvName");
        SFPaletteUtility.setSfTextColor(tvName2, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, getmCustomAction()));
    }

    private final void applyLabelTopSpacing(boolean isLabelSpaceRequired) {
        int dimensionPixelSize = isLabelSpaceRequired ? getContext().getResources().getDimensionPixelSize(R.dimen.wTopBottomMarginV1) : 0;
        SFBaseImageView imgSmartIcon = this.viewBinding.imgSmartIcon;
        Intrinsics.checkNotNullExpressionValue(imgSmartIcon, "imgSmartIcon");
        setTopMargin(imgSmartIcon, dimensionPixelSize);
        TextView textView = this.viewBinding.textView;
        Intrinsics.checkNotNullExpressionValue(textView, "textView");
        setTopMargin(textView, dimensionPixelSize);
    }

    private final void setCircularImage(View view, Item data) {
        Object orDefault = data.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        MetaDetails metaDetails = orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null;
        if (StringsKt.equals(view != null ? view.getType() : null, ViewHolderFactory.TYPE_SMART_ICON_LIST, true)) {
            if ((view != null ? view.getProperties() : null) != null && view.getProperties().isItemTypeCircular()) {
                SFBaseImageView sFBaseImageView = this.viewBinding.imgSmartIcon;
                ImageUtility.loadImageAsync(sFBaseImageView, sFBaseImageView.getContext(), data.getmImageUrl(), view.getVerticalName(), ImageUtility.getPlaceholderDrawable(this.viewBinding.imgSmartIcon.getContext(), getmCustomAction()), metaDetails);
                return;
            }
        }
        ImageUtility.getInstance().loadImageWithThemePlaceHolder(this.viewBinding.imgSmartIcon, data.getmImageUrl(), false, view != null ? view.getVerticalName() : null, ImageUtility.getPlaceholderDrawable(this.viewBinding.imgSmartIcon.getContext(), getmCustomAction()), metaDetails);
    }

    private final void setIconSize(android.view.View viewToResize, int containerSizePx) {
        ViewGroup.LayoutParams layoutParams = viewToResize.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (layoutParams.width == containerSizePx && layoutParams.height == containerSizePx) {
            return;
        }
        layoutParams.width = containerSizePx;
        layoutParams.height = containerSizePx;
        viewToResize.setLayoutParams(layoutParams);
    }

    private final void setTopMargin(android.view.View viewToResize, int topMargin) {
        ViewGroup.LayoutParams layoutParams = viewToResize.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || marginLayoutParams.topMargin == topMargin) {
            return;
        }
        marginLayoutParams.topMargin = topMargin;
        viewToResize.setLayoutParams(marginLayoutParams);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean tagRequired = data.getTagRequired(position);
        applyLabelTopSpacing(tagRequired);
        applyItemTitleStyle();
        applyIconSizeFromContainer();
        setCircularImage(this.view, data);
        super.bindItem(data, position);
        applyInitialsFallback(data);
        TextView tvLabel = this.viewBinding.tvLabel;
        Intrinsics.checkNotNullExpressionValue(tvLabel, "tvLabel");
        setLabelData(tvLabel, data, tagRequired);
        View view = this.view;
        if (HomeRevampV3.isSmartIconListV1New(view != null ? view.getType() : null, getStorefrontUIType(), getmCustomAction())) {
            RecyclerView.GU39Hcg bindingAdapter = getBindingAdapter();
            int itemCount = bindingAdapter != null ? bindingAdapter.getItemCount() : 0;
            int iResolveSmartIconListSpanCount = SmartItemListItemVHKt.resolveSmartIconListSpanCount(this.view);
            boolean z10 = iResolveSmartIconListSpanCount <= 1 || position / iResolveSmartIconListSpanCount == RangesKt.coerceAtLeast(itemCount - 1, 0) / iResolveSmartIconListSpanCount;
            boolean z11 = iResolveSmartIconListSpanCount <= 1 || position % iResolveSmartIconListSpanCount == iResolveSmartIconListSpanCount - 1;
            android.view.View root = this.viewBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            HomeRevampV3.applySmartIconListCell(root, this.viewBinding.imgSmartIcon, getmCustomAction(), z10, z11);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        SFBaseImageView imgSmartIcon = this.viewBinding.imgSmartIcon;
        Intrinsics.checkNotNullExpressionValue(imgSmartIcon, "imgSmartIcon");
        return imgSmartIcon;
    }

    public final View getView() {
        return this.view;
    }

    public final ItemSmartIconListBinding getViewBinding() {
        return this.viewBinding;
    }

    public final void setLabelData(TextView view, Item item, boolean isLabelSpaceRequired) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (item == null || item.getLayout() == null) {
            view.setVisibility(isLabelSpaceRequired ? 4 : 8);
            return;
        }
        Item.LayoutData layout = item.getLayout();
        if (TextUtils.isEmpty(layout.getmLabel())) {
            view.setVisibility(isLabelSpaceRequired ? 4 : 8);
        } else {
            view.setText(layout.getmLabel());
            view.setVisibility(0);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        SFPalette.BG bg2 = SFPalette.BG.BADGE_BACKGROUND_HIGHLIGHT;
        Item.LayoutData layout2 = item.getLayout();
        gradientDrawable.setColor(resolveColorInVH(bg2, layout2 != null ? layout2.getLabelBgColor() : null, R.color.sf_tag_bg_color));
        gradientDrawable.setCornerRadius(ViewUtils.convertDpToPixel(20.0f, getContext()));
        view.setBackground(gradientDrawable);
        SFPalette.TEXT text = SFPalette.TEXT.BADGE_TEXT_HIGHLIGHT;
        Item.LayoutData layout3 = item.getLayout();
        view.setTextColor(resolveColorInVH(text, layout3 != null ? layout3.getLabelColor() : null, R.color.color_101010));
    }

    public final void setView(View view) {
        this.view = view;
    }
}
