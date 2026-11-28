package net.one97.storefront.widgets.component.viewholder;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import ffhdx.Lx1jI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemFloatingNavBottomCenterBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.adapter.FloatingNavigationBottomAdapter;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u001a\u001a\u00020\tH\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lnet/one97/storefront/widgets/component/viewholder/FabBottomCenterItemVH;", "Lnet/one97/storefront/widgets/component/viewholder/FabBaseVH;", "itemView", "Lnet/one97/storefront/databinding/ItemFloatingNavBottomCenterBinding;", "listener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "navView", "Landroid/view/View;", "adapter", "Lnet/one97/storefront/widgets/component/adapter/FloatingNavigationBottomAdapter;", "<init>", "(Lnet/one97/storefront/databinding/ItemFloatingNavBottomCenterBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/View;Lnet/one97/storefront/widgets/component/adapter/FloatingNavigationBottomAdapter;)V", "mViewDataBinding", "animationUrl", "", "bindItem", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "downloadImageFromURL", "url", "getAnimationUrl", "getImageView", "getLottieView", "getChildVHImageView", "Landroid/widget/ImageView;", "getWidgetViewForTooltip", "tooltipType", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FabBottomCenterItemVH extends FabBaseVH {
    public static final int $stable = 8;
    private String animationUrl;
    private final ItemFloatingNavBottomCenterBinding mViewDataBinding;
    private final View navView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FabBottomCenterItemVH(ItemFloatingNavBottomCenterBinding itemView, IGAHandlerListener listener, CustomAction customAction, View navView, FloatingNavigationBottomAdapter adapter) {
        super(itemView, listener, customAction);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        Intrinsics.checkNotNullParameter(navView, "navView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.navView = navView;
        this.mViewDataBinding = itemView;
    }

    private final void downloadImageFromURL(final String url) {
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).gbFHS2(null, new RFQ3AA8() { // from class: net.one97.storefront.widgets.component.viewholder.FabBottomCenterItemVH.downloadImageFromURL.1
            @Override // B7.RFQ3AA8
            public void onError(Exception e10) {
                if (e10 != null) {
                    e10.getMessage();
                }
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable resource, LNd998w imageDataSource) {
                if ((resource instanceof ufnph8.RFQ3AA8) || ((resource instanceof Lx1jI) && SFUtils.INSTANCE.isGif((Lx1jI) resource))) {
                    FabBottomCenterItemVH.this.animationUrl = url;
                }
            }
        });
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public void bindItem(Item item, net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(view, "view");
        setGAData(view.getGaData());
        handleGAImpression(item, getAdapterPosition());
        enableItemClick();
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        LinearLayout centerItemParent = this.mViewDataBinding.centerItemParent;
        Intrinsics.checkNotNullExpressionValue(centerItemParent, "centerItemParent");
        homeRevampV3.setForeGround(centerItemParent, getmCustomAction());
        this.mViewDataBinding.setVariable(BR.item, item);
        this.mViewDataBinding.setVariable(BR.position, Integer.valueOf(getAdapterPosition()));
        this.mViewDataBinding.executePendingBindings();
        View root = this.mViewDataBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        int dimensionPixelSize = root.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_112dp);
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        String textColor = null;
        RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = dimensionPixelSize;
            root.setLayoutParams(layoutParams2);
            this.mViewDataBinding.categoryTitle.setMaxWidth(((ViewGroup.MarginLayoutParams) layoutParams2).width);
        }
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        SFRobotoTextView categoryTitle = this.mViewDataBinding.categoryTitle;
        Intrinsics.checkNotNullExpressionValue(categoryTitle, "categoryTitle");
        companion.setCustomFont(categoryTitle, this.mViewDataBinding.categoryTitle.getContext(), SFConstants.INTER_MEDIUM);
        this.mViewDataBinding.categoryTitle.setTextSize(1, 12.0f);
        LinearLayout linearLayout = this.mViewDataBinding.centerItemParent;
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SFPalette.BG bg2 = SFPalette.BG.BACKGROUND_STRONG;
        int i10 = R.color.color_004299;
        Item.LayoutData layout = item.getLayout();
        linearLayout.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, layout != null ? layout.getLabelBgColor() : null, getmCustomAction()), false, 4, null)));
        Item.LayoutData layout2 = item.getLayout();
        if (layout2 != null) {
            if (TextUtils.isEmpty(layout2.getTextColor())) {
                layout2 = null;
            }
            if (layout2 != null) {
                textColor = layout2.getTextColor();
            }
        }
        setTextColor(this.mViewDataBinding.categoryTitle, SFPalette.TEXT.ITEM_TEXT_UNIVERSAL_LIGHT, textColor, R.color.color_ffffff);
        handleTooltipForItem(item, getAdapterPosition());
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public String getAnimationUrl() {
        return this.animationUrl;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        return this.mViewDataBinding.groupImageView;
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public View getImageView() {
        SFBaseImageView groupImageView = this.mViewDataBinding.groupImageView;
        Intrinsics.checkNotNullExpressionValue(groupImageView, "groupImageView");
        return groupImageView;
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public View getLottieView() {
        SFBaseImageView groupImageView = this.mViewDataBinding.groupImageView;
        Intrinsics.checkNotNullExpressionValue(groupImageView, "groupImageView");
        return groupImageView;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        View root = this.mViewDataBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(net.one97.storefront.modal.sfcommon.View view, String tooltipType) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.navView;
    }
}
