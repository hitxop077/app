package net.one97.storefront.widgets.component.viewholder;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import ffhdx.Lx1jI;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemFloatingNavBottomBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.adapter.FloatingNavigationBottomAdapter;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u001a\u001a\u00020\tH\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lnet/one97/storefront/widgets/component/viewholder/FabBottomItemVH;", "Lnet/one97/storefront/widgets/component/viewholder/FabBaseVH;", "itemView", "Lnet/one97/storefront/databinding/ItemFloatingNavBottomBinding;", "listener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "navView", "Landroid/view/View;", "adapter", "Lnet/one97/storefront/widgets/component/adapter/FloatingNavigationBottomAdapter;", "<init>", "(Lnet/one97/storefront/databinding/ItemFloatingNavBottomBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/View;Lnet/one97/storefront/widgets/component/adapter/FloatingNavigationBottomAdapter;)V", "mViewDataBinding", "animationUrl", "", "bindItem", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "downloadImageFromURL", "url", "getAnimationUrl", "getImageView", "getLottieView", "getChildVHImageView", "Landroid/widget/ImageView;", "getWidgetViewForTooltip", "tooltipType", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FabBottomItemVH extends FabBaseVH {
    public static final int $stable = 8;
    private final FloatingNavigationBottomAdapter adapter;
    private String animationUrl;
    private final ItemFloatingNavBottomBinding mViewDataBinding;
    private final View navView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FabBottomItemVH(ItemFloatingNavBottomBinding itemView, IGAHandlerListener listener, CustomAction customAction, View navView, FloatingNavigationBottomAdapter adapter) {
        super(itemView, listener, customAction);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        Intrinsics.checkNotNullParameter(navView, "navView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.navView = navView;
        this.adapter = adapter;
        this.mViewDataBinding = itemView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindItem$lambda$4(RecyclerView recyclerView, int i10) {
        RecyclerView.GU39Hcg adapter;
        int width = recyclerView.getWidth();
        if (width <= 0 || width >= i10 || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        RecyclerView.GU39Hcg adapter2 = recyclerView.getAdapter();
        adapter.notifyItemRangeChanged(0, RangesKt.coerceAtLeast(adapter2 != null ? adapter2.getItemCount() : 0, 0));
    }

    private final void downloadImageFromURL(final String url) {
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).gbFHS2(null, new RFQ3AA8() { // from class: net.one97.storefront.widgets.component.viewholder.FabBottomItemVH.downloadImageFromURL.1
            @Override // B7.RFQ3AA8
            public void onError(Exception e10) {
                if (e10 != null) {
                    e10.getMessage();
                }
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable resource, LNd998w imageDataSource) {
                if ((resource instanceof ufnph8.RFQ3AA8) || ((resource instanceof Lx1jI) && SFUtils.INSTANCE.isGif((Lx1jI) resource))) {
                    FabBottomItemVH.this.animationUrl = url;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:30:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0113  */
    /* JADX WARN: Code duplicated, block: B:34:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x0180  */
    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public void bindItem(Item item, net.one97.storefront.modal.sfcommon.View view) {
        Integer numValueOf;
        Item item2;
        String urlType;
        boolean z10;
        SFJsonObject customProperties;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(view, "view");
        SFBaseViewHolder.handleTooltipForView(view, 104, this, getmCustomAction());
        int adapterPosition = getAdapterPosition();
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Item item3 = (Item) CollectionsKt.getOrNull(items, adapterPosition);
        if (item3 != null && (str = item3.getmAltImageUrl()) != null) {
            downloadImageFromURL(str);
        }
        LinearLayout linearLayout = this.mViewDataBinding.itemParent;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        linearLayout.setForeground(widgetUtil.setCustomForeground(context, 0, getmCustomAction()));
        setGAData(view.getGaData());
        handleGAImpression(item, adapterPosition);
        enableItemClick();
        this.mViewDataBinding.setVariable(BR.item, item);
        this.mViewDataBinding.setVariable(BR.position, Integer.valueOf(adapterPosition));
        this.mViewDataBinding.executePendingBindings();
        List<Item> items2 = view.getItems();
        String str2 = " button " + (getAbsoluteAdapterPosition() + 1) + " of " + items2.size();
        String str3 = item.getmTitle();
        String textColor = null;
        if (str3 == null) {
            str3 = item.getmName();
        } else {
            if (StringUtils.isEmpty(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = item.getmName();
            }
        }
        if (str3 == null) {
            str3 = "";
        }
        CommonViewBindings.setAccessibilityItemContentDescription(this.mViewDataBinding.itemParent, item, str3 + str2, str2);
        int iCoerceAtMost = RangesKt.coerceAtMost(items2.size(), 5);
        if (iCoerceAtMost > 0) {
            Context context2 = this.mViewDataBinding.itemParent.getContext();
            ViewParent parent = this.mViewDataBinding.itemParent.getParent();
            final RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
            final int i10 = context2.getResources().getDisplayMetrics().widthPixels;
            if (recyclerView != null) {
                numValueOf = Integer.valueOf(recyclerView.getWidth());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    if (recyclerView != null) {
                        numValueOf = Integer.valueOf(recyclerView.getMeasuredWidth());
                        if (numValueOf.intValue() <= 0) {
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                }
            } else if (recyclerView != null) {
                numValueOf = Integer.valueOf(recyclerView.getMeasuredWidth());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : i10;
            if (numValueOf == null && recyclerView != null) {
                recyclerView.post(new Runnable() { // from class: net.one97.storefront.widgets.component.viewholder.MY3jR
                    @Override // java.lang.Runnable
                    public final void run() {
                        FabBottomItemVH.bindItem$lambda$4(recyclerView, i10);
                    }
                });
            }
            int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.dimen_112dp);
            int i11 = iCoerceAtMost / 2;
            if ((iCoerceAtMost == 3 || iCoerceAtMost == 5) && i11 < items2.size()) {
                Intrinsics.checkNotNull(items2);
                Item item4 = (Item) CollectionsKt.getOrNull(items2, i11);
                if ((item4 == null || (customProperties = item4.getCustomProperties()) == null || !customProperties.getBoolean("is_highlighted")) && ((item2 = (Item) CollectionsKt.getOrNull(items2, i11)) == null || (urlType = item2.getUrlType()) == null || !StringsKt.equals(urlType, SFMiYa.URL_TYPE_HOMEPAGE_SCAN, true))) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            ViewGroup.LayoutParams layoutParams = this.mViewDataBinding.itemParent.getLayoutParams();
            RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                if (z10) {
                    iIntValue -= dimensionPixelSize;
                    iCoerceAtMost--;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = iIntValue / iCoerceAtMost;
                this.mViewDataBinding.itemParent.setLayoutParams(layoutParams2);
                this.mViewDataBinding.categoryTitle.setMaxWidth(((ViewGroup.MarginLayoutParams) layoutParams2).width);
                ViewGroup.LayoutParams layoutParams3 = this.mViewDataBinding.iconContainer.getLayoutParams();
                int i12 = (int) (((ViewGroup.MarginLayoutParams) layoutParams2).width * 0.9f);
                if (context2.getResources().getDimensionPixelSize(R.dimen.dimen_56dp) > i12) {
                    layoutParams3.width = i12;
                    this.mViewDataBinding.iconContainer.setLayoutParams(layoutParams3);
                }
            }
        }
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        SFRobotoTextView categoryTitle = this.mViewDataBinding.categoryTitle;
        Intrinsics.checkNotNullExpressionValue(categoryTitle, "categoryTitle");
        companion.setCustomFont(categoryTitle, this.mViewDataBinding.categoryTitle.getContext(), SFConstants.INTER_MEDIUM);
        this.mViewDataBinding.categoryTitle.setTextSize(1, 12.0f);
        this.mViewDataBinding.categoryTitle.setMaxLines(1);
        if (this.adapter.getSelectedPosition() == adapterPosition) {
            this.mViewDataBinding.getRoot().setClickable(false);
            this.mViewDataBinding.activeIndicator.setVisibility(0);
            SFRobotoTextView sFRobotoTextView = this.mViewDataBinding.categoryTitle;
            SFPalette.TEXT text = SFPalette.TEXT.FLOATING_HIGHLIGHT_TEXT_COLOR;
            Item.LayoutData layout = item.getLayout();
            setTextColor(sFRobotoTextView, text, layout != null ? layout.getLabelColor() : null, R.color.color_1576DB);
            View view2 = this.mViewDataBinding.activeIndicator;
            Context context3 = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            SFPalette.BG bg2 = SFPalette.BG.BACKGROUND_OFFSET_2_STRONG;
            int i13 = R.color.color_D8E7F7;
            Item.LayoutData layout2 = item.getLayout();
            view2.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBgColor(bg2, i13, layout2 != null ? layout2.getLabelBgColor() : null, getmCustomAction()), false, 4, null)));
            String str4 = item.getmAltImageUrl();
            if (str4 != null) {
                String str5 = str4.length() > 0 ? str4 : null;
                if (str5 != null) {
                    ImageUtility.getInstance().loadImageWithPlaceHolder(this.mViewDataBinding.groupImageView, str5, 0, false, getContext(), view.getVerticalName(), ImageUtility.getPlaceholderDrawable(getContext(), getmCustomAction()), null, null);
                }
            }
        } else {
            this.mViewDataBinding.activeIndicator.setVisibility(8);
            Item.LayoutData layout3 = item.getLayout();
            if (layout3 != null) {
                if (TextUtils.isEmpty(layout3.getTextColor())) {
                    layout3 = null;
                }
                if (layout3 != null) {
                    textColor = layout3.getTextColor();
                }
            }
            setTextColor(this.mViewDataBinding.categoryTitle, SFPalette.TEXT.ITEM_MODERATE_SUBTITLE_COLOR, textColor, R.color.color_414244);
        }
        if (TextUtils.isEmpty(item.getmTitle())) {
            this.mViewDataBinding.categoryTitle.setVisibility(8);
        } else {
            this.mViewDataBinding.categoryTitle.setVisibility(0);
        }
        handleTooltipForItem(item, adapterPosition);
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
        SFBaseImageView animationView = this.mViewDataBinding.animationView;
        Intrinsics.checkNotNullExpressionValue(animationView, "animationView");
        return animationView;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LinearLayout itemParent = this.mViewDataBinding.itemParent;
        Intrinsics.checkNotNullExpressionValue(itemParent, "itemParent");
        return itemParent;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(net.one97.storefront.modal.sfcommon.View view, String tooltipType) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.navView;
    }
}
