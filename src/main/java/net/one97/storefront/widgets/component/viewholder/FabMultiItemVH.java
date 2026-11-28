package net.one97.storefront.widgets.component.viewholder;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import ffhdx.Lx1jI;
import net.one97.storefront.BR;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemFloatingNavMultiBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FabMultiItemVH extends FabBaseVH {
    private String animationUrl;
    private ItemFloatingNavMultiBinding mViewDataBinding;
    private View navView;
    String textColor;

    public FabMultiItemVH(ItemFloatingNavMultiBinding itemFloatingNavMultiBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, View view) {
        super(itemFloatingNavMultiBinding, iGAHandlerListener, customAction);
        this.textColor = SFConstants.SF_DARK_COLOR_CONSTANT;
        this.mViewDataBinding = itemFloatingNavMultiBinding;
        this.navView = view;
    }

    private void downloadImageFromURL(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        VVpVRy.zPJpxWz(getContext()).pIeOLUO0(str).gbFHS2(null, new RFQ3AA8() { // from class: net.one97.storefront.widgets.component.viewholder.FabMultiItemVH.1
            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                LogUtils.printStackTrace(exc);
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable drawable, LNd998w lNd998w) {
                if ((drawable instanceof ufnph8.RFQ3AA8) || ((drawable instanceof Lx1jI) && SFUtils.INSTANCE.isGif((Lx1jI) drawable))) {
                    FabMultiItemVH.this.animationUrl = str;
                }
            }
        });
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public void bindItem(Item item, net.one97.storefront.modal.sfcommon.View view) {
        SFBaseViewHolder.handleTooltipForView(view, 104, this, getmCustomAction());
        downloadImageFromURL(view.getItems().get(getAdapterPosition()).getmAltImageUrl());
        setGAData(view.getGaData());
        handleGAImpression(item, getAdapterPosition());
        enableItemClick();
        this.mViewDataBinding.setVariable(BR.item, item);
        this.mViewDataBinding.setVariable(BR.position, Integer.valueOf(getAdapterPosition()));
        this.mViewDataBinding.executePendingBindings();
        String str = " button " + (getAbsoluteAdapterPosition() + 1) + " of " + view.getItems().size();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(!StringUtils.isEmpty(item.getmTitle()) ? item.getmTitle() : item.getmName());
        sb2.append(str);
        CommonViewBindings.setAccessibilityItemContentDescription(this.mViewDataBinding.itemParent, item, sb2.toString(), str);
        if ("v2".equalsIgnoreCase(view.getStorefrontUiType())) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.mViewDataBinding.itemParent.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).width = p497q7.LNd998w.osx7Pl0E(58);
            this.mViewDataBinding.itemParent.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = getLottieView().getLayoutParams();
            layoutParams2.width = p497q7.LNd998w.osx7Pl0E(58);
            layoutParams2.height = p497q7.LNd998w.osx7Pl0E(33);
            getLottieView().setLayoutParams(layoutParams2);
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            SFRobotoTextView sFRobotoTextView = this.mViewDataBinding.categoryTitle;
            companion.setCustomFont(sFRobotoTextView, sFRobotoTextView.getContext(), SFConstants.INTER_MEDIUM);
            if (item.getLayout() != null && !TextUtils.isEmpty(item.getLayout().getTextColor())) {
                this.textColor = item.getLayout().getTextColor();
            }
            SFRobotoTextView sFRobotoTextView2 = this.mViewDataBinding.categoryTitle;
            sFRobotoTextView2.setTextColor(SFSColorUtils.getParsedColor(this.textColor, sFRobotoTextView2.getContext()));
            this.mViewDataBinding.categoryTitle.setTextSize(1, 10.0f);
            this.mViewDataBinding.categoryTitle.setMaxLines(1);
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.mViewDataBinding.categoryTitle.getLayoutParams();
            layoutParams3.setMargins(0, p497q7.LNd998w.osx7Pl0E(6), 0, p497q7.LNd998w.osx7Pl0E(8));
            this.mViewDataBinding.categoryTitle.setLayoutParams(layoutParams3);
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) this.mViewDataBinding.groupImageView.getLayoutParams();
            layoutParams4.setMargins(0, p497q7.LNd998w.osx7Pl0E(8), 0, 0);
            this.mViewDataBinding.groupImageView.setLayoutParams(layoutParams4);
        } else {
            RecyclerView.LayoutParams layoutParams5 = (RecyclerView.LayoutParams) this.mViewDataBinding.itemParent.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams5).width = p497q7.LNd998w.osx7Pl0E(70);
            this.mViewDataBinding.itemParent.setLayoutParams(layoutParams5);
            ViewGroup.LayoutParams layoutParams6 = getLottieView().getLayoutParams();
            layoutParams6.width = p497q7.LNd998w.osx7Pl0E(70);
            layoutParams6.height = p497q7.LNd998w.osx7Pl0E(50);
            getLottieView().setLayoutParams(layoutParams6);
            this.mViewDataBinding.categoryTitle.setTypeface(Typeface.SANS_SERIF);
            this.textColor = SFConstants.SF_WHITE_COLOR_CONSTANT;
            if (item.getLayout() != null && !TextUtils.isEmpty(item.getLayout().getTextColor())) {
                this.textColor = item.getLayout().getTextColor();
            }
            SFRobotoTextView sFRobotoTextView3 = this.mViewDataBinding.categoryTitle;
            sFRobotoTextView3.setTextColor(SFSColorUtils.getParsedColor(this.textColor, sFRobotoTextView3.getContext()));
            this.mViewDataBinding.categoryTitle.setTextSize(1, 11.0f);
            this.mViewDataBinding.categoryTitle.setMaxLines(2);
            ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) this.mViewDataBinding.categoryTitle.getLayoutParams();
            layoutParams7.setMargins(0, p497q7.LNd998w.osx7Pl0E(4), 0, p497q7.LNd998w.osx7Pl0E(10));
            this.mViewDataBinding.categoryTitle.setLayoutParams(layoutParams7);
            ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) this.mViewDataBinding.groupImageView.getLayoutParams();
            layoutParams8.setMargins(0, p497q7.LNd998w.osx7Pl0E(10), 0, 0);
            this.mViewDataBinding.groupImageView.setLayoutParams(layoutParams8);
        }
        if (TextUtils.isEmpty(item.getmTitle())) {
            this.mViewDataBinding.categoryTitle.setVisibility(4);
            this.mViewDataBinding.categoryTitle.setHeight(0);
            ViewGroup.LayoutParams layoutParams9 = this.mViewDataBinding.groupImageView.getLayoutParams();
            if (layoutParams9 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = p497q7.LNd998w.osx7Pl0E(20);
            }
            if (!"v2".equalsIgnoreCase(view.getStorefrontUiType())) {
                ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) this.mViewDataBinding.categoryTitle.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams10).bottomMargin = p497q7.LNd998w.osx7Pl0E(20) - p497q7.LNd998w.osx7Pl0E(4);
                this.mViewDataBinding.categoryTitle.setLayoutParams(layoutParams10);
            }
        }
        handleTooltipForItem(item, getAdapterPosition());
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public String getAnimationUrl() {
        return this.animationUrl;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        ItemFloatingNavMultiBinding itemFloatingNavMultiBinding = this.mViewDataBinding;
        if (itemFloatingNavMultiBinding != null) {
            return itemFloatingNavMultiBinding.groupImageView;
        }
        return null;
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public View getImageView() {
        return this.mViewDataBinding.groupImageView;
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public View getLottieView() {
        return this.mViewDataBinding.animationView;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(Item item) {
        return this.mViewDataBinding.itemParent;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(net.one97.storefront.modal.sfcommon.View view, String str) {
        return this.navView;
    }
}
