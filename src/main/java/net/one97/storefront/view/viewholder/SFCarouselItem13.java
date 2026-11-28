package net.one97.storefront.view.viewholder;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemCarousel13Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFCarouselItem13 extends SFItemRVViewHolder {
    private String aspectRatio;
    private final int cornerRadius;
    private final int firstAndLastSpacing;
    private final boolean isHomeClass;
    private final int itemSpacing;
    private final ItemCarousel13Binding mViewDataBinding;
    private int maxItemCount;
    private RecyclerView rv;
    private int screenSize;

    public SFCarouselItem13(ItemCarousel13Binding itemCarousel13Binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, String str, View view) {
        super(itemCarousel13Binding, iGAHandlerListener, customAction);
        this.itemSpacing = (int) ("v2".equalsIgnoreCase(getStorefrontUIType()) ? WidgetUtil.INSTANCE.getWTopBottomMarginV2() : WidgetUtil.INSTANCE.getItemLeftMargin());
        this.firstAndLastSpacing = (int) ("v2".equalsIgnoreCase(getStorefrontUIType()) ? WidgetUtil.INSTANCE.getWLeftRightMarginV2() : WidgetUtil.INSTANCE.getWidgetLeftMargin());
        this.aspectRatio = "";
        this.mViewDataBinding = itemCarousel13Binding;
        this.screenSize = i10;
        this.isHomeClass = ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS.equalsIgnoreCase(str);
        itemCarousel13Binding.carousel13Image.setForeground(WidgetUtil.INSTANCE.setCustomForeground(getContext(), 0, getmCustomAction()));
        if ("banner-curtain".equalsIgnoreCase(str)) {
            itemCarousel13Binding.carousel13Image.setBackground(null);
            this.cornerRadius = 0;
        } else {
            if (!ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS.equalsIgnoreCase(str)) {
                this.cornerRadius = 21;
                return;
            }
            this.cornerRadius = 0;
            itemCarousel13Binding.carousel13Image.setBackground(null);
            SFBaseImageView sFBaseImageView = itemCarousel13Binding.carousel13Image;
            sFBaseImageView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_banner_curtain_rounded));
            sFBaseImageView.setClipToOutline(true);
        }
    }

    private int calculateItemWidth(double d10, int i10) {
        return Math.abs((int) (((double) (this.screenSize - ((((int) d10) + 1) * i10))) / d10));
    }

    private int getItemWidth(int i10) {
        return this.screenSize - (i10 + i10);
    }

    private void setConstraintLayoutParam(ConstraintLayout constraintLayout, int i10, int i11) {
        constraintLayout.setLayoutParams(new ConstraintLayout.LayoutParams(i10, i11));
    }

    private void setImage(Item item) {
        if (ImageUtility.isActivitydestroyed(this.mViewDataBinding.carousel13Image.getContext())) {
            return;
        }
        Drawable customPlaceHolder = ClickableRVChildViewHolder.getCustomPlaceHolder(item, this.mViewDataBinding.carousel13Image.getContext());
        HomeUtils.d("loadImageWithPlaceHolder called with url https://www.google.com", false);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.mViewDataBinding.carousel13Image.getContext()).pIeOLUO0(item.getmImageUrl()).aB0u11(customPlaceHolder).zPJpxWz(customPlaceHolder).ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).q1ORKN().e13FQ6(true).bJd1xA(item.getVerticalName(), item.getVerticalName());
        int i10 = this.cornerRadius;
        if (i10 > 0) {
            c1237MY3jRBJd1xA = c1237MY3jRBJd1xA.oG3PNj(i10);
        }
        c1237MY3jRBJd1xA.oFBLnx7(this.mViewDataBinding.carousel13Image);
    }

    public void adjustItemWidthForThisMargin(ImageView imageView, ConstraintLayout constraintLayout, int i10) {
        setImageAndContainerWidthBasedOnDisplay(imageView, constraintLayout, getItemWidth(i10), i10, i10);
    }

    public void bindItem(Item item, View view, RecyclerView recyclerView) {
        this.rv = recyclerView;
        setGAData(view.getGaData());
        handleGAImpression(item, getAdapterPosition() % view.mItems.size());
        enableItemClick();
        setDrawable(item, view);
        setImage(item);
        this.mViewDataBinding.setVariable(BR.item, item);
        this.mViewDataBinding.setVariable(BR.position, Integer.valueOf(getAdapterPosition() % view.mItems.size()));
        this.mViewDataBinding.executePendingBindings();
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        ItemCarousel13Binding itemCarousel13Binding = this.mViewDataBinding;
        if (itemCarousel13Binding != null) {
            return itemCarousel13Binding.carousel13Image;
        }
        return null;
    }

    public ConstraintLayout.LayoutParams setContainerSpacing(int i10, int i11) {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(i10, 0, i11, 0);
        return layoutParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.recyclerview.widget.RecyclerView$GMtmhHQ, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.SFCarouselItem13] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [net.one97.storefront.view.viewholder.SFCarouselItem13] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v27, types: [net.one97.storefront.view.viewholder.SFCarouselItem13] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v42 */
    public void setDrawable(Item item, View view) {
        Resources resources;
        int i10;
        ?? r10;
        NumberFormatException numberFormatException;
        ?? r11;
        SFBaseImageView sFBaseImageView = this.mViewDataBinding.carousel13Image;
        if (view.getmMetaLayout() != null) {
            this.aspectRatio = view.getmMetaLayout().getAspectRatio();
        }
        if (!TextUtils.isEmpty(this.aspectRatio)) {
            ((ConstraintLayout.LayoutParams) sFBaseImageView.getLayoutParams()).ceTXybVl = this.aspectRatio + ":1";
        }
        ConstraintLayout constraintLayout = this.mViewDataBinding.carousel13Container;
        if (view.getOrientation() == SFUtils.BannerOrientation.VERTICAL) {
            setImageWidthBasedOnDisplaySize(sFBaseImageView, view);
            setConstraintLayoutParam(constraintLayout, -1, -2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mViewDataBinding.carousel13Image.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, p497q7.LNd998w.osx7Pl0E(5), marginLayoutParams.rightMargin, p497q7.LNd998w.osx7Pl0E(5));
            return;
        }
        if (view.getItems() != null) {
            if (!ViewHolderFactory.ADS_DYNAMIC_BANNER_WIDGET.equals(view.getType())) {
                setImageWidthBasedOnDisplaySize(sFBaseImageView, view);
                if (view.getmMetaLayout() != null && !view.getmMetaLayout().isPeakin()) {
                    setConstraintLayoutParam(constraintLayout, -1, -2);
                    return;
                }
                if ("v2".equalsIgnoreCase(getStorefrontUIType())) {
                    resources = getContext().getResources();
                    i10 = R.dimen.dimen_12dp;
                } else {
                    resources = getContext().getResources();
                    i10 = R.dimen.dimen_15dp;
                }
                int dimension = (int) resources.getDimension(i10);
                int dimension2 = (int) getContext().getResources().getDimension(R.dimen.dimen_3dp);
                if ("banner-curtain".equalsIgnoreCase(view.getType())) {
                    if (this.isHomeClass) {
                        Resources resources2 = getContext().getResources();
                        int i11 = R.dimen.dimen_12dp;
                        int dimension3 = (int) resources2.getDimension(i11);
                        dimension2 = (int) getContext().getResources().getDimension(i11);
                        dimension = dimension3;
                    } else {
                        dimension = 0;
                        dimension2 = 0;
                    }
                }
                if (getAdapterPosition() == 0) {
                    constraintLayout.setLayoutParams(setContainerSpacing(dimension, dimension2));
                    return;
                } else if (getAdapterPosition() == this.maxItemCount - 1) {
                    constraintLayout.setLayoutParams(setContainerSpacing(dimension2, dimension));
                    return;
                } else {
                    constraintLayout.setLayoutParams(setContainerSpacing(dimension2, dimension2));
                    return;
                }
            }
            if (view.getItems().size() <= 1) {
                adjustItemWidthForThisMargin(sFBaseImageView, constraintLayout, (int) getContext().getResources().getDimension(R.dimen.dimen_40dp));
                return;
            }
            if (view.getmMetaLayout() == null || !view.getmMetaLayout().isPeakin() || view.getmMetaLayout().getPeakInValue() == null) {
                adjustItemWidthForThisMargin(sFBaseImageView, constraintLayout, this.firstAndLastSpacing);
                return;
            }
            try {
                double d10 = Double.parseDouble(view.getmMetaLayout().getPeakInValue());
                if (d10 > 0.0d) {
                    ?? r12 = this.itemSpacing;
                    int iCalculateItemWidth = calculateItemWidth(d10, r12);
                    try {
                        if (getAbsoluteAdapterPosition() == 0) {
                            try {
                                setImageAndContainerWidthBasedOnDisplay(sFBaseImageView, constraintLayout, iCalculateItemWidth, this.firstAndLastSpacing, this.itemSpacing);
                                return;
                            } catch (NumberFormatException e10) {
                                e = e10;
                                r12 = this;
                                numberFormatException = e;
                                r11 = r12;
                                LogUtils.e("SFCarouselItem13", "Error parsing peakIn value, defaulting to firstAndLastSpacing", numberFormatException);
                                adjustItemWidthForThisMargin(sFBaseImageView, constraintLayout, r11.firstAndLastSpacing);
                            }
                        }
                        try {
                            if (getAbsoluteAdapterPosition() == this.maxItemCount - 1) {
                                setImageAndContainerWidthBasedOnDisplay(sFBaseImageView, constraintLayout, iCalculateItemWidth, this.itemSpacing, this.firstAndLastSpacing);
                                return;
                            } else {
                                int i12 = this.itemSpacing;
                                setImageAndContainerWidthBasedOnDisplay(sFBaseImageView, constraintLayout, iCalculateItemWidth, i12, i12);
                                return;
                            }
                        } catch (NumberFormatException e11) {
                            e = e11;
                            r10 = this;
                        }
                    } catch (NumberFormatException e12) {
                        e = e12;
                    }
                } else {
                    r10 = this;
                    try {
                        adjustItemWidthForThisMargin(sFBaseImageView, constraintLayout, r10.firstAndLastSpacing);
                        return;
                    } catch (NumberFormatException e13) {
                        e = e13;
                    }
                }
            } catch (NumberFormatException e14) {
                e = e14;
                r10 = this;
            }
            numberFormatException = e;
            r11 = r10;
            LogUtils.e("SFCarouselItem13", "Error parsing peakIn value, defaulting to firstAndLastSpacing", numberFormatException);
            adjustItemWidthForThisMargin(sFBaseImageView, constraintLayout, r11.firstAndLastSpacing);
        }
    }

    public void setImageAndContainerWidthBasedOnDisplay(ImageView imageView, ConstraintLayout constraintLayout, int i10, int i11, int i12) {
        imageView.getLayoutParams().width = i10;
        imageView.requestLayout();
        constraintLayout.setLayoutParams(setContainerSpacing(i11, i12));
    }

    public void setImageWidthBasedOnDisplaySize(ImageView imageView, View view) {
        Resources resources;
        int i10;
        if ("v2".equalsIgnoreCase(getStorefrontUIType())) {
            resources = getContext().getResources();
            i10 = R.dimen.dimen_24dp;
        } else {
            resources = getContext().getResources();
            i10 = R.dimen.dimen_35dp;
        }
        int dimension = (int) resources.getDimension(i10);
        if ("banner-curtain".equalsIgnoreCase(view.getType())) {
            dimension = this.isHomeClass ? (int) getContext().getResources().getDimension(R.dimen.dimen_24dp) : 0;
        }
        imageView.getLayoutParams().width = this.screenSize - dimension;
        imageView.requestLayout();
    }

    public void setMaxItemCount(int i10) {
        this.maxItemCount = i10;
    }
}
