package net.one97.storefront.view.viewholder;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemListBigBinding;
import net.one97.storefront.databinding.LayoutLineLinkDisplayItemBinding;
import net.one97.storefront.databinding.LayoutRecentBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class VerticalListItemVH extends SFItemRVViewHolder {
    private static final float ITEM_HORIZONTAL_PADDING = 12.0f;
    private static final float ITEM_VERTICAL_PADDING = 8.0f;
    private final androidx.databinding.VI3TfJlk dataBinding;

    public VerticalListItemVH(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.dataBinding = vI3TfJlk;
        enableItemClick();
        if (ViewHolderFactory.TYPE_LIST_BIG.equals(ViewHolderFactory.getViewType(i10)) || ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equals(ViewHolderFactory.getViewType(i10))) {
            if ("v1".equals(getStorefrontUIType())) {
                setupVHForHomeRevampV3();
            } else if ("v2".equals(getStorefrontUIType())) {
                updateWidgetForV2(vI3TfJlk);
            }
        }
    }

    private void checkAndSetHomeExp(Item item) {
        if ("v1".equals(getStorefrontUIType()) && (this.dataBinding instanceof LayoutLineLinkDisplayItemBinding)) {
            String textColor = (item == null || item.getCta() == null || item.getCta().getTextColor() == null) ? null : item.getCta().getTextColor();
            HomeRevampV3.INSTANCE.setHeaderCtaStyle(((LayoutLineLinkDisplayItemBinding) this.dataBinding).tvCta, getmCustomAction());
            SFPaletteUtility.setSfTextColor(((LayoutLineLinkDisplayItemBinding) this.dataBinding).tvCta, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.HEADER_CTA_TEXT_COLOR, R.color.cta_color_regular, textColor, getmCustomAction()));
        }
    }

    private void removeCtaBorder() {
        ((LayoutLineLinkDisplayItemBinding) this.dataBinding).rlCta.setPadding(0, 0, 0, 0);
        ((LayoutLineLinkDisplayItemBinding) this.dataBinding).rlCta.setBackgroundResource(0);
    }

    private void setCtaBorder(Item item) {
        if (StringUtils.isEmpty(item.getCta().getBorderColor()) && StringUtils.isEmpty(item.getCta().getBgColor())) {
            removeCtaBorder();
            return;
        }
        int iConvertDpToPixel = ViewUtils.convertDpToPixel(8.0f, getContext());
        int iConvertDpToPixel2 = ViewUtils.convertDpToPixel(12.0f, getContext());
        int i10 = R.color.sf_white;
        int i11 = R.color.color_00B8F5;
        String bgColor = item.getCta() != null ? item.getCta().getBgColor() : null;
        String borderColor = item.getCta() != null ? item.getCta().getBorderColor() : null;
        ((LayoutLineLinkDisplayItemBinding) this.dataBinding).rlCta.setBackgroundResource(R.drawable.sf_video_cta);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.updateContainerBackground((View) ((LayoutLineLinkDisplayItemBinding) this.dataBinding).rlCta, SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_BG_COLOR, i10, bgColor, getmCustomAction()), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.CTA_BORDER_COLOR, i11, borderColor, getmCustomAction()), (Integer) 1);
        androidx.databinding.VI3TfJlk vI3TfJlk = this.dataBinding;
        ((LayoutLineLinkDisplayItemBinding) vI3TfJlk).rlCta.setForeground(widgetUtil.setCustomForeground(vI3TfJlk.getRoot().getContext(), 100, getmCustomAction()));
        ((LayoutLineLinkDisplayItemBinding) this.dataBinding).rlCta.setPadding(iConvertDpToPixel2, iConvertDpToPixel, iConvertDpToPixel2, iConvertDpToPixel);
    }

    private void setCtaImage(Item item, net.one97.storefront.modal.sfcommon.View view) {
        if (!StringUtils.isEmpty(item.getCta().getIconImageUrl())) {
            String iconImageUrl = item.getCta().getIconImageUrl();
            ((LayoutLineLinkDisplayItemBinding) this.dataBinding).ctaIconSmall.setVisibility(0);
            ((LayoutLineLinkDisplayItemBinding) this.dataBinding).ctaIconBig.setVisibility(8);
            setDrawable(((LayoutLineLinkDisplayItemBinding) this.dataBinding).ctaIconSmall, iconImageUrl, view);
            return;
        }
        if (StringUtils.isEmpty(view.getImageUrl())) {
            ((LayoutLineLinkDisplayItemBinding) this.dataBinding).ctaIconBig.setVisibility(8);
            ((LayoutLineLinkDisplayItemBinding) this.dataBinding).ctaIconSmall.setVisibility(8);
        } else {
            String imageUrl = view.getImageUrl();
            ((LayoutLineLinkDisplayItemBinding) this.dataBinding).ctaIconBig.setVisibility(0);
            ((LayoutLineLinkDisplayItemBinding) this.dataBinding).ctaIconSmall.setVisibility(8);
            setDrawable(((LayoutLineLinkDisplayItemBinding) this.dataBinding).ctaIconBig, imageUrl, view);
        }
    }

    private void setDrawable(ImageView imageView, String str, net.one97.storefront.modal.sfcommon.View view) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ImageUtility.getInstance().loadImageWithOutPlaceHolder(imageView, str, false, getContext(), view.getVerticalName(), (getmCustomAction() == null || getmCustomAction().getIsfContainerDataProvider() == null || getmCustomAction().getIsfContainerDataProvider().getMetaDetails() == null) ? null : getmCustomAction().getIsfContainerDataProvider().getMetaDetails());
    }

    private void updateLineLinkForV2(LayoutLineLinkDisplayItemBinding layoutLineLinkDisplayItemBinding) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(layoutLineLinkDisplayItemBinding.searchItemTextContainer, widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomItemSpacingV2(), widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomItemSpacingV2());
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        companion.setCustomFont(layoutLineLinkDisplayItemBinding.popularSearchItemText, getContext(), SFConstants.INTER_SEMIBOLD);
        companion.setCustomFont(layoutLineLinkDisplayItemBinding.searchItemTitle, getContext(), SFConstants.INTER_REGULAR);
        companion.setCustomFont(layoutLineLinkDisplayItemBinding.searchItemSubtitle, getContext(), SFConstants.INTER_REGULAR);
        companion.setCustomFont(layoutLineLinkDisplayItemBinding.tvCta, getContext(), SFConstants.INTER_SEMIBOLD);
        ((ViewGroup.MarginLayoutParams) layoutLineLinkDisplayItemBinding.imgIcon.getLayoutParams()).setMarginEnd((int) widgetUtil.getWLeftRightItemSpacingV2());
        ((ViewGroup.MarginLayoutParams) layoutLineLinkDisplayItemBinding.textView.getLayoutParams()).setMarginEnd((int) widgetUtil.getWLeftRightItemSpacingV2());
    }

    private void updateListBigForV2(ItemListBigBinding itemListBigBinding) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(itemListBigBinding.clParent, widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomItemSpacingV2(), widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomItemSpacingV2());
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        companion.setCustomFont(itemListBigBinding.name, getContext(), SFConstants.INTER_SEMIBOLD);
        companion.setCustomFont(itemListBigBinding.title, getContext(), SFConstants.INTER_REGULAR);
        companion.setCustomFont(itemListBigBinding.subTitle, getContext(), SFConstants.INTER_REGULAR);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) itemListBigBinding.name.getLayoutParams();
        marginLayoutParams.setMarginStart((int) widgetUtil.getWLeftRightItemSpacingV2());
        marginLayoutParams.setMarginEnd(0);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) itemListBigBinding.title.getLayoutParams();
        marginLayoutParams2.setMarginStart((int) widgetUtil.getWLeftRightItemSpacingV2());
        marginLayoutParams2.setMarginEnd(0);
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) itemListBigBinding.subTitle.getLayoutParams();
        marginLayoutParams3.setMarginStart((int) widgetUtil.getWLeftRightItemSpacingV2());
        marginLayoutParams3.setMarginEnd(0);
    }

    private void updateWidgetForV2(androidx.databinding.VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk instanceof ItemListBigBinding) {
            updateListBigForV2((ItemListBigBinding) vI3TfJlk);
            return;
        }
        if (vI3TfJlk instanceof LayoutLineLinkDisplayItemBinding) {
            updateLineLinkForV2((LayoutLineLinkDisplayItemBinding) vI3TfJlk);
            return;
        }
        if (vI3TfJlk instanceof LayoutRecentBinding) {
            LayoutRecentBinding layoutRecentBinding = (LayoutRecentBinding) vI3TfJlk;
            TextView textView = layoutRecentBinding.popularSearchItemText;
            ExtensionUtils.INSTANCE.setCustomFont(textView, getContext(), SFConstants.INTER_MEDIUM);
            int paddingLeft = textView.getPaddingLeft();
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            textView.setPadding(paddingLeft, (int) widgetUtil.getWTopBottomItemSpacingV2(), textView.getPaddingRight(), (int) widgetUtil.getWTopBottomItemSpacingV2());
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_F5F9FE));
            gradientDrawable.setCornerRadius(p497q7.LNd998w.osx7Pl0E(3));
            ((ViewGroup.MarginLayoutParams) layoutRecentBinding.ivTrending.getLayoutParams()).topMargin = p497q7.LNd998w.osx7Pl0E(10);
            layoutRecentBinding.ivTrending.setBackground(gradientDrawable);
            layoutRecentBinding.ivTrending.setImageTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_7E7E7E)));
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void attachItem(Item item) {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.dataBinding;
        if (vI3TfJlk instanceof LayoutLineLinkDisplayItemBinding) {
            item = ((LayoutLineLinkDisplayItemBinding) vI3TfJlk).getItem();
        } else if (vI3TfJlk instanceof ItemListBigBinding) {
            item = ((ItemListBigBinding) vI3TfJlk).getItem();
        } else if (vI3TfJlk instanceof LayoutRecentBinding) {
            item = ((LayoutRecentBinding) vI3TfJlk).getItem();
        }
        super.attachItem(item);
        handleGAImpression(item, getAdapterPosition());
    }

    public void bindItem(net.one97.storefront.modal.sfcommon.View view, Item item) {
        setGAData(view.getGaData());
        androidx.databinding.VI3TfJlk vI3TfJlk = this.dataBinding;
        if (vI3TfJlk instanceof LayoutLineLinkDisplayItemBinding) {
            if (item == null || item.getCta() == null) {
                removeCtaBorder();
            } else {
                setCtaImage(item, view);
                setCtaBorder(item);
            }
            if (item != null && !StringUtils.isEmpty(item.getmImageUrl())) {
                if (view.getProperties() == null || !view.getProperties().isItemTypeCircular()) {
                    ClickableRVChildViewHolder.loadImageWithOutCornerRadius(((LayoutLineLinkDisplayItemBinding) this.dataBinding).imgIcon, item, false, getContext(), view.getVerticalName());
                } else {
                    ClickableRVChildViewHolder.loadImageAsync(((LayoutLineLinkDisplayItemBinding) this.dataBinding).imgIcon, getContext(), item, view.getVerticalName());
                }
            }
        } else if (vI3TfJlk instanceof ItemListBigBinding) {
            if ("v1".equals(getStorefrontUIType())) {
                ((ItemListBigBinding) this.dataBinding).listBigImage.setShapeAppearanceModel(q2br1ibc.SFMiYa.aXYSYCVY(getContext(), 0, R.style.sf_roundedImageView_v3).uTIfLNK0());
            } else {
                ((ItemListBigBinding) this.dataBinding).listBigImage.setShapeAppearanceModel(q2br1ibc.SFMiYa.aXYSYCVY(getContext(), 0, R.style.sf_roundedImageView).uTIfLNK0());
            }
        }
        androidx.databinding.VI3TfJlk vI3TfJlk2 = this.dataBinding;
        if (vI3TfJlk2 instanceof LayoutRecentBinding) {
            setDrawable(((LayoutRecentBinding) vI3TfJlk2).ivTrending, view.getImageUrl(), view);
        }
        this.dataBinding.setVariable(BR.view, view);
        this.dataBinding.setVariable(BR.item, item);
        this.dataBinding.setVariable(BR.position, Integer.valueOf(getAdapterPosition()));
        this.dataBinding.executePendingBindings();
        if ("v1".equals(getStorefrontUIType())) {
            checkAndSetHomeExp(item);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.dataBinding;
        if (vI3TfJlk == null) {
            return null;
        }
        if (vI3TfJlk instanceof LayoutLineLinkDisplayItemBinding) {
            return ((LayoutLineLinkDisplayItemBinding) vI3TfJlk).imgIcon;
        }
        if (vI3TfJlk instanceof ItemListBigBinding) {
            return ((ItemListBigBinding) vI3TfJlk).listBigImage;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        super.setupVHForHomeRevampV3();
        androidx.databinding.VI3TfJlk vI3TfJlk = this.dataBinding;
        if (vI3TfJlk instanceof ItemListBigBinding) {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            ConstraintLayout constraintLayout = ((ItemListBigBinding) vI3TfJlk).clParent;
            Resources resources = getContext().getResources();
            int i10 = R.dimen.dimen_12dp;
            widgetUtil.setWidgetContainerPadding(constraintLayout, resources.getDimension(i10), getContext().getResources().getDimension(i10), -1.0f, getContext().getResources().getDimension(i10));
            ((ItemListBigBinding) this.dataBinding).name.setTextSize(1, 14.0f);
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            companion.setCustomFont(((ItemListBigBinding) this.dataBinding).name, getContext(), SFConstants.INTER_REGULAR);
            if (((ItemListBigBinding) this.dataBinding).name.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) ((ItemListBigBinding) this.dataBinding).name.getLayoutParams()).setMarginStart(p497q7.LNd998w.osx7Pl0E(12));
            }
            SFRobotoTextView sFRobotoTextView = ((ItemListBigBinding) this.dataBinding).name;
            SFPalette.TEXT text = SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR;
            int i11 = R.color.color_282828;
            SFPaletteUtility.setSfTextColor(sFRobotoTextView, SFPaletteUtility.createSfTextColor(text, i11, null, getmCustomAction()));
            ((ItemListBigBinding) this.dataBinding).title.setTextSize(1, 12.0f);
            companion.setCustomFont(((ItemListBigBinding) this.dataBinding).title, getContext(), SFConstants.INTER_REGULAR);
            if (((ItemListBigBinding) this.dataBinding).title.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) ((ItemListBigBinding) this.dataBinding).title.getLayoutParams()).setMarginStart(p497q7.LNd998w.osx7Pl0E(12));
            }
            SFPaletteUtility.setSfTextColor(((ItemListBigBinding) this.dataBinding).title, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.color_7E7E7E, null, getmCustomAction()));
            ((ItemListBigBinding) this.dataBinding).subTitle.setTextSize(1, 12.0f);
            companion.setCustomFont(((ItemListBigBinding) this.dataBinding).subTitle, getContext(), SFConstants.INTER_REGULAR);
            if (((ItemListBigBinding) this.dataBinding).subTitle.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) ((ItemListBigBinding) this.dataBinding).subTitle.getLayoutParams()).setMarginStart(p497q7.LNd998w.osx7Pl0E(12));
            }
            SFPaletteUtility.setSfTextColor(((ItemListBigBinding) this.dataBinding).subTitle, SFPaletteUtility.createSfTextColor(text, i11, null, getmCustomAction()));
            androidx.databinding.VI3TfJlk vI3TfJlk2 = this.dataBinding;
            ((ItemListBigBinding) vI3TfJlk2).clParent.setForeground(widgetUtil.setCustomForeground(vI3TfJlk2.getRoot().getContext(), 0, getmCustomAction()));
            return;
        }
        if (vI3TfJlk instanceof LayoutLineLinkDisplayItemBinding) {
            WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
            RelativeLayout relativeLayout = ((LayoutLineLinkDisplayItemBinding) vI3TfJlk).searchItemTextContainer;
            Resources resources2 = getContext().getResources();
            int i12 = R.dimen.dimen_16dp;
            float dimension = resources2.getDimension(i12);
            Resources resources3 = getContext().getResources();
            int i13 = R.dimen.dimen_12dp;
            widgetUtil2.setWidgetContainerPadding(relativeLayout, dimension, resources3.getDimension(i13), getContext().getResources().getDimension(i12), getContext().getResources().getDimension(i13));
            ((LayoutLineLinkDisplayItemBinding) this.dataBinding).popularSearchItemText.setTextSize(1, 14.0f);
            ExtensionUtils.Companion companion2 = ExtensionUtils.INSTANCE;
            companion2.setCustomFont(((LayoutLineLinkDisplayItemBinding) this.dataBinding).popularSearchItemText, getContext(), SFConstants.INTER_REGULAR);
            SFRobotoTextView sFRobotoTextView2 = ((LayoutLineLinkDisplayItemBinding) this.dataBinding).popularSearchItemText;
            SFPalette.TEXT text2 = SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR;
            int i14 = R.color.color_282828;
            SFPaletteUtility.setSfTextColor(sFRobotoTextView2, SFPaletteUtility.createSfTextColor(text2, i14, null, getmCustomAction()));
            ((LayoutLineLinkDisplayItemBinding) this.dataBinding).searchItemTitle.setTextSize(1, 12.0f);
            companion2.setCustomFont(((LayoutLineLinkDisplayItemBinding) this.dataBinding).searchItemTitle, getContext(), SFConstants.INTER_REGULAR);
            SFPaletteUtility.setSfTextColor(((LayoutLineLinkDisplayItemBinding) this.dataBinding).searchItemTitle, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.color_7E7E7E, null, getmCustomAction()));
            ((LayoutLineLinkDisplayItemBinding) this.dataBinding).searchItemSubtitle.setTextSize(1, 12.0f);
            companion2.setCustomFont(((LayoutLineLinkDisplayItemBinding) this.dataBinding).searchItemSubtitle, getContext(), SFConstants.INTER_REGULAR);
            SFPaletteUtility.setSfTextColor(((LayoutLineLinkDisplayItemBinding) this.dataBinding).searchItemSubtitle, SFPaletteUtility.createSfTextColor(text2, i14, null, getmCustomAction()));
            HomeRevampV3.INSTANCE.setHeaderCtaStyle(((LayoutLineLinkDisplayItemBinding) this.dataBinding).tvCta, getmCustomAction());
            androidx.databinding.VI3TfJlk vI3TfJlk3 = this.dataBinding;
            ((LayoutLineLinkDisplayItemBinding) vI3TfJlk3).searchItemTextContainer.setForeground(widgetUtil2.setCustomForeground(vI3TfJlk3.getRoot().getContext(), 0, getmCustomAction()));
        }
    }
}
