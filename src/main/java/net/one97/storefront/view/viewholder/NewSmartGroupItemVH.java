package net.one97.storefront.view.viewholder;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.customviews.SmartTextView;
import net.one97.storefront.databinding.Card2xnItemBinding;
import net.one97.storefront.databinding.NewItemSmartGrpGridBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageStateCallback;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class NewSmartGroupItemVH extends SmartGroupItemVH {
    private androidx.databinding.VI3TfJlk viewBind;

    public NewSmartGroupItemVH(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, int i11) {
        super(vI3TfJlk, iGAHandlerListener, customAction, i10);
        this.viewBind = vI3TfJlk;
        if (vI3TfJlk instanceof NewItemSmartGrpGridBinding) {
            if (i11 == 777) {
                setDimensionRatio(getImageViewBG(), SFConstants.CARD_4XN_RATION);
            } else if (i11 == 778) {
                setDimensionRatio(getImageViewBG(), SFConstants.CARD_3XN_RATION);
            }
        } else if (vI3TfJlk instanceof Card2xnItemBinding) {
            if (i11 == 779) {
                setDimensionRatio(getImageViewBG(), SFConstants.CARD_2XN_RATION);
            } else if (i11 == 780) {
                setDimensionRatio(getImageViewBG(), SFConstants.CARD_1XN_RATION);
            }
        }
        doWorkOnInit(i10);
    }

    private void applySmartCard4xnV1ItemStyle(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (ViewHolderFactory.LAYOUT_SMART_CARD_4XN.equalsIgnoreCase(view.getType()) && HomeRevampV3.isSmartCard4xnV1New(getStorefrontUIType(), getmCustomAction())) {
            ViewGroup acclParent = getAcclParent();
            if (acclParent != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) acclParent.getLayoutParams()) != null) {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = p497q7.LNd998w.osx7Pl0E(8);
                acclParent.setLayoutParams(marginLayoutParams);
            }
            androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBind;
            if (vI3TfJlk != null) {
                vI3TfJlk.executePendingBindings();
            }
            SFRobotoTextView categoryTitle = getCategoryTitle();
            if (categoryTitle != null) {
                ExtensionUtils.INSTANCE.setCustomFont(categoryTitle, categoryTitle.getContext(), SFConstants.INTER_REGULAR);
            }
        }
    }

    private void handleData(Item item, View view, int i10) {
        handleFullAndSmallImage(item, view);
        SmartGroupItemVH.showHideTopLabel(getTvLabel(), item, view, i10, null, null, getmCustomAction());
        applySmartCard4xnV1ItemStyle(view);
    }

    private void handleFullAndSmallImage(Item item, View view) {
        int i10 = R.color.color_F3F6F9;
        int iConvertDpToPixel = 0;
        boolean z10 = ViewHolderFactory.LAYOUT_SMART_CARD_4XN.equalsIgnoreCase(view.getType()) && HomeRevampV3.isSmartCard4xnV1New(getStorefrontUIType(), getmCustomAction());
        if (item.getLayout() == null || item.getLayout().getBgColor() == null || item.getLayout().getBgColor().isEmpty()) {
            if (z10) {
                ViewGroup acclParent = getAcclParent();
                if (acclParent != null) {
                    acclParent.setBackgroundTintList(null);
                    Drawable background = acclParent.getBackground();
                    if (background != null) {
                        Drawable drawableMutate = background.mutate();
                        drawableMutate.setTintList(null);
                        acclParent.setBackground(drawableMutate);
                    }
                    SFPaletteUtility.setSfBgColor(acclParent, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.white, null, getmCustomAction()));
                }
            } else {
                int i11 = ViewHolderFactory.LAYOUT_SMART_CARD_4XN.equalsIgnoreCase(view.getType()) ? R.color.color_F5F5F5 : R.color.transparent_bg;
                ViewGroup acclParent2 = getAcclParent();
                if (acclParent2 != null && acclParent2.getBackground() != null) {
                    acclParent2.getBackground().setTint(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i11));
                }
            }
            boolean z11 = (item.getmAltImageUrl() == null || item.getmAltImageUrl().isEmpty()) ? false : true;
            if (z10 && z11) {
                iConvertDpToPixel = ViewUtils.convertDpToPixel(24.0f, getContext());
            } else if (!z10 && z11) {
                iConvertDpToPixel = ViewUtils.convertDpToPixel(8.0f, getContext());
            }
            handleImages(item, view, iConvertDpToPixel);
        } else {
            ViewGroup acclParent3 = getAcclParent();
            if (acclParent3 != null && acclParent3.getBackground() != null) {
                acclParent3.getBackground().setTint(SFSColorUtils.getParsedColor(item.getLayout().getBgColor(), getContext(), i10));
            }
            handleImages(item, view, 0);
        }
        if (!z10 || getAcclParent() == null) {
            return;
        }
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        HomeRevampV3.clipToUniformCornerRadius(getAcclParent(), 24);
        HomeRevampV3.applyThemedItemRipple(getAcclParent(), 24, getmCustomAction());
    }

    private void handleImages(Item item, View view, int i10) {
        if (item != null) {
            MetaDetails metaDetails = (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
            Drawable placeholderDrawable = ImageUtility.getPlaceholderDrawable(getContext(), getmCustomAction());
            if (i10 == 0) {
                getImageViewBG().setVisibility(4);
                ImageUtility.getInstance().loadImageWithCustomPlaceHolder(getImageView(), item.getmImageUrl(), false, placeholderDrawable, getContext(), view.getVerticalName(), new ImageStateCallback<Drawable>(item, item.getmImageUrl(), view.getVerticalId()) { // from class: net.one97.storefront.view.viewholder.NewSmartGroupItemVH.1
                    @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
                    public void onError(Exception exc) {
                        super.onError(exc);
                        NewSmartGroupItemVH.this.getImageView().setVisibility(0);
                    }

                    @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
                    public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                        super.onSuccess(drawable, lNd998w);
                        NewSmartGroupItemVH.this.getImageView().setVisibility(0);
                    }
                }, metaDetails);
            } else if (item.getmAltImageUrl() == null || item.getmAltImageUrl().isEmpty()) {
                getImageView().setVisibility(4);
                getImageViewBG().setVisibility(4);
            } else {
                getImageView().setVisibility(4);
                ImageUtility.getInstance().loadImageWithPlaceHolder(getImageViewBG(), item.getmAltImageUrl(), i10, false, getContext(), view.getVerticalName(), placeholderDrawable, new ImageStateCallback<Drawable>(item, item.getmAltImageUrl(), view.getVerticalId()) { // from class: net.one97.storefront.view.viewholder.NewSmartGroupItemVH.2
                    @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
                    public void onError(Exception exc) {
                        super.onError(exc);
                        NewSmartGroupItemVH.this.getImageViewBG().setVisibility(0);
                    }

                    @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
                    public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                        super.onSuccess(drawable, lNd998w);
                        NewSmartGroupItemVH.this.getImageViewBG().setVisibility(0);
                    }
                }, metaDetails);
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupItemVH
    public void doWorkOnBindItem(Item item, int i10, View view) {
        getDataBinding().setVariable(BR.item, item);
        getDataBinding().setVariable(BR.position, Integer.valueOf(i10));
        handleData(item, view, i10);
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupItemVH
    public ViewGroup getAcclParent() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBind;
        if (vI3TfJlk instanceof NewItemSmartGrpGridBinding) {
            return ((NewItemSmartGrpGridBinding) vI3TfJlk).accClParent;
        }
        if (vI3TfJlk instanceof Card2xnItemBinding) {
            return ((Card2xnItemBinding) vI3TfJlk).accClParent;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupItemVH
    public SFRobotoTextView getCategoryTitle() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBind;
        if (vI3TfJlk instanceof NewItemSmartGrpGridBinding) {
            return ((NewItemSmartGrpGridBinding) vI3TfJlk).categoryTitle;
        }
        if (vI3TfJlk instanceof Card2xnItemBinding) {
            return ((Card2xnItemBinding) vI3TfJlk).categoryTitle;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupItemVH, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        if (this.viewBind != null) {
            return getImageViewBG();
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupItemVH
    public androidx.databinding.VI3TfJlk getDataBinding() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBind;
        return vI3TfJlk != null ? vI3TfJlk : super.getDataBinding();
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupItemVH
    public AppCompatImageView getImageView() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBind;
        if (vI3TfJlk instanceof NewItemSmartGrpGridBinding) {
            return ((NewItemSmartGrpGridBinding) vI3TfJlk).groupImageViewSmall;
        }
        if (vI3TfJlk instanceof Card2xnItemBinding) {
            return ((Card2xnItemBinding) vI3TfJlk).groupImageViewSmall;
        }
        return null;
    }

    public AppCompatImageView getImageViewBG() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBind;
        if (vI3TfJlk instanceof NewItemSmartGrpGridBinding) {
            return ((NewItemSmartGrpGridBinding) vI3TfJlk).groupImageView;
        }
        if (vI3TfJlk instanceof Card2xnItemBinding) {
            return ((Card2xnItemBinding) vI3TfJlk).groupImageView;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupItemVH
    public SmartTextView getTextView() {
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupItemVH
    public TextView getTvLabel() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBind;
        if (vI3TfJlk instanceof NewItemSmartGrpGridBinding) {
            return ((NewItemSmartGrpGridBinding) vI3TfJlk).tvLabel;
        }
        if (vI3TfJlk instanceof Card2xnItemBinding) {
            return ((Card2xnItemBinding) vI3TfJlk).tvLabel;
        }
        return null;
    }

    public void setDimensionRatio(android.view.View view, String str) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view.getParent();
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(constraintLayout);
        rfq3aa8.gOqrBax(view.getId(), str);
        rfq3aa8.rjljd6i(constraintLayout);
    }
}
