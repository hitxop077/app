package net.one97.storefront.view.viewholder;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemSmartGrpGridComboBinding;
import net.one97.storefront.databinding.ItemStaticComboNx2Binding;
import net.one97.storefront.databinding.ItemStaticComboNx3Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.IOnVisibilityCallback;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SmartGroupGridUtil;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010!\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(¨\u0006)"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboItemNX3VH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "Landroidx/databinding/VI3TfJlk;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroid/view/ViewGroup;", "parent", "", "subViewType", "", "itemWidth", "itemHeight", "parentType", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/ViewGroup;Ljava/lang/String;IILjava/lang/String;)V", "", "updateWidgetForV2Type", "()V", "binding", "updateViewSize", "(Landroidx/databinding/VI3TfJlk;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "updateBG", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "calculateItemHeight", "(Ljava/lang/String;)I", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "position", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;I)V", "Landroid/widget/ImageView;", "getChildVHImageView", "()Landroid/widget/ImageView;", "Landroidx/databinding/VI3TfJlk;", "Landroid/view/ViewGroup;", "Ljava/lang/String;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class StaticComboItemNX3VH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final ViewGroup parent;
    private final String parentType;
    private final String subViewType;
    private final androidx.databinding.VI3TfJlk viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticComboItemNX3VH(androidx.databinding.VI3TfJlk viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup parent, String subViewType, int i10, int i11, String parentType) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(subViewType, "subViewType");
        Intrinsics.checkNotNullParameter(parentType, "parentType");
        this.viewBinding = viewBinding;
        this.parent = parent;
        this.subViewType = subViewType;
        this.parentType = parentType;
        if (viewBinding instanceof ItemSmartGrpGridComboBinding) {
            if (ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC.equals(subViewType)) {
                ((ItemSmartGrpGridComboBinding) viewBinding).getRoot().getLayoutParams().width = i10 / 2;
                ((ItemSmartGrpGridComboBinding) viewBinding).getRoot().getLayoutParams().height = i11 / 2;
            }
            if (ViewHolderFactory.TYPE_COMBO_2X1.equals(subViewType)) {
                ((ItemSmartGrpGridComboBinding) viewBinding).getRoot().getLayoutParams().width = i10;
                ((ItemSmartGrpGridComboBinding) viewBinding).getRoot().getLayoutParams().height = i11;
                LinearLayout linearLayout = ((ItemSmartGrpGridComboBinding) viewBinding).accClParent;
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                linearLayout.setPadding((int) widgetUtil.getWLeftRightPaddingV2(), ((ItemSmartGrpGridComboBinding) viewBinding).accClParent.getPaddingTop(), (int) widgetUtil.getWLeftRightPaddingV2(), ((ItemSmartGrpGridComboBinding) viewBinding).accClParent.getPaddingBottom());
            }
            ((ItemSmartGrpGridComboBinding) viewBinding).textView.setOnVisibilityCallback(new IOnVisibilityCallback() { // from class: net.one97.storefront.view.viewholder.D49PXsbM
                @Override // net.one97.storefront.listeners.IOnVisibilityCallback
                public final void onVisibilityVisible() {
                    StaticComboItemNX3VH._init_$lambda$0(this.eszJ2B0a);
                }
            });
        }
        if (StringsKt.equals("v2", getStorefrontUIType(), true)) {
            updateWidgetForV2Type();
        }
        viewBinding.getRoot().getLayoutParams().height = calculateItemHeight(subViewType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(StaticComboItemNX3VH staticComboItemNX3VH) {
        ((ItemSmartGrpGridComboBinding) staticComboItemNX3VH.viewBinding).textView.setBackground(SmartGroupGridUtil.setDrawableColor(staticComboItemNX3VH.getContext().getResources().getColor(R.color.transparent), staticComboItemNX3VH.getContext()));
    }

    private final int calculateItemHeight(String subViewType) {
        int measuredHeight;
        double d10;
        float dimension;
        double d11;
        if (this.viewBinding.getRoot().getMeasuredHeight() != 0) {
            measuredHeight = this.viewBinding.getRoot().getMeasuredHeight();
        } else if (this.viewBinding.getRoot().getParent() instanceof ViewGroup) {
            ViewParent parent = this.viewBinding.getRoot().getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            measuredHeight = ((ViewGroup) parent).getMeasuredHeight();
        } else {
            measuredHeight = this.parent.getMeasuredHeight();
        }
        if (!Intrinsics.areEqual(subViewType, ViewHolderFactory.TYPE_COMBO_RECTANGLE_STATIC) && Intrinsics.areEqual(subViewType, ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC)) {
            if (ViewHolderFactory.TYPE_COMBO_STATIC_V2.equals(this.parentType)) {
                d10 = measuredHeight;
                dimension = getContext().getResources().getDimension(R.dimen.dimen_12dp);
            } else {
                d10 = measuredHeight;
                dimension = getContext().getResources().getDimension(R.dimen.dimen_15dp);
            }
            d11 = (d10 - (((double) dimension) * ((double) 2))) / ((double) 3);
        } else {
            double d12 = measuredHeight;
            float wLeftRightMarginV2 = WidgetUtil.INSTANCE.getWLeftRightMarginV2();
            d11 = (d12 - ((double) wLeftRightMarginV2)) / ((double) 2);
        }
        return (int) d11;
    }

    private final void updateBG(Item item) {
        int i10 = ("v1".equals(getStorefrontUIType()) || "v2".equals(getStorefrontUIType())) ? R.color.widget_border_color_regular : R.color.widget_border_color_dark;
        int i11 = R.color.transparent;
        if (ViewHolderFactory.TYPE_COMBO_RECTANGLE_STATIC.equals(this.subViewType)) {
            androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
            if (vI3TfJlk instanceof ItemStaticComboNx2Binding) {
                CommonViewBindings.setStrokeAndBgColor(((ItemStaticComboNx2Binding) vI3TfJlk).accLlChild, item, i10, i11);
                return;
            }
        }
        if (ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC.equals(this.subViewType)) {
            androidx.databinding.VI3TfJlk vI3TfJlk2 = this.viewBinding;
            if (vI3TfJlk2 instanceof ItemStaticComboNx3Binding) {
                CommonViewBindings.setStrokeAndBgColor(((ItemStaticComboNx3Binding) vI3TfJlk2).accLlChild, item, i10, i11);
                return;
            }
        }
        if (ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC.equals(this.subViewType) && (this.viewBinding instanceof ItemStaticComboNx2Binding)) {
            if ("v1".equals(getStorefrontUIType()) || "v2".equals(getStorefrontUIType())) {
                CommonViewBindings.setStrokeAndBgColor(((ItemStaticComboNx2Binding) this.viewBinding).accLlChild, item, i11, R.color.white);
            } else {
                CommonViewBindings.setStrokeAndBgColor(((ItemStaticComboNx2Binding) this.viewBinding).accLlChild, item, i11, R.color.sf_view_bg_color);
            }
        }
    }

    private final void updateViewSize(androidx.databinding.VI3TfJlk binding) {
        if (binding instanceof ItemStaticComboNx2Binding) {
            ItemStaticComboNx2Binding itemStaticComboNx2Binding = (ItemStaticComboNx2Binding) binding;
            ViewGroup.LayoutParams layoutParams = itemStaticComboNx2Binding.tvTitle.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams2 = itemStaticComboNx2Binding.tvName.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            ViewGroup.LayoutParams layoutParams3 = itemStaticComboNx2Binding.ivImg.getLayoutParams();
            itemStaticComboNx2Binding.imgBg.setVisibility(4);
            if (ViewHolderFactory.TYPE_COMBO_STATIC_V2.equals(this.parentType)) {
                int iConvertDpToPixel = ViewUtils.convertDpToPixel(36.0f, getContext());
                if (layoutParams3.width == iConvertDpToPixel || layoutParams3.height == iConvertDpToPixel) {
                    return;
                }
                layoutParams3.width = iConvertDpToPixel;
                layoutParams3.height = iConvertDpToPixel;
                ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
                SFRobotoTextView tvTitle = itemStaticComboNx2Binding.tvTitle;
                Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
                companion.setCustomFont(tvTitle, getContext(), SFConstants.INTER_REGULAR);
                itemStaticComboNx2Binding.tvTitle.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_101010));
                itemStaticComboNx2Binding.tvTitle.setMaxLines(1);
                marginLayoutParams.topMargin = ViewUtils.convertDpToPixel(0.0f, getContext());
                marginLayoutParams.setMarginStart(ViewUtils.convertDpToPixel(8.0f, getContext()));
                marginLayoutParams2.setMarginStart(ViewUtils.convertDpToPixel(8.0f, getContext()));
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                ConstraintLayout accLlChild = itemStaticComboNx2Binding.accLlChild;
                Intrinsics.checkNotNullExpressionValue(accLlChild, "accLlChild");
                widgetUtil.setWidgetContainerPadding(accLlChild, widgetUtil.getWLeftRightPaddingV2(), -1.0f, widgetUtil.getWLeftRightPaddingV2(), -1.0f);
                return;
            }
            int iConvertDpToPixel2 = ViewUtils.convertDpToPixel(48.0f, getContext());
            if (layoutParams3.width == iConvertDpToPixel2 || layoutParams3.height == iConvertDpToPixel2) {
                return;
            }
            layoutParams3.width = iConvertDpToPixel2;
            layoutParams3.height = iConvertDpToPixel2;
            ExtensionUtils.Companion companion2 = ExtensionUtils.INSTANCE;
            SFRobotoTextView tvTitle2 = itemStaticComboNx2Binding.tvTitle;
            Intrinsics.checkNotNullExpressionValue(tvTitle2, "tvTitle");
            companion2.setCustomFont(tvTitle2, getContext(), SFConstants.INTER_MEDIUM);
            itemStaticComboNx2Binding.tvTitle.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_9D9EA0));
            itemStaticComboNx2Binding.tvTitle.setMaxLines(2);
            marginLayoutParams.topMargin = ViewUtils.convertDpToPixel(10.0f, getContext());
            marginLayoutParams.setMarginStart(ViewUtils.convertDpToPixel(12.0f, getContext()));
            marginLayoutParams2.setMarginStart(ViewUtils.convertDpToPixel(12.0f, getContext()));
            WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
            ConstraintLayout accLlChild2 = itemStaticComboNx2Binding.accLlChild;
            Intrinsics.checkNotNullExpressionValue(accLlChild2, "accLlChild");
            widgetUtil2.setWidgetContainerPadding(accLlChild2, widgetUtil2.getWLeftRightMarginV2(), -1.0f, widgetUtil2.getWLeftRightMarginV2(), -1.0f);
        }
    }

    private final void updateWidgetForV2Type() {
        if (ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC.equals(this.subViewType) || ViewHolderFactory.TYPE_COMBO_2X1.equals(this.subViewType)) {
            androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
            if (vI3TfJlk instanceof ItemSmartGrpGridComboBinding) {
                ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
                SFRobotoTextView categoryTitle = ((ItemSmartGrpGridComboBinding) vI3TfJlk).categoryTitle;
                Intrinsics.checkNotNullExpressionValue(categoryTitle, "categoryTitle");
                companion.setCustomFont(categoryTitle, getContext(), SFConstants.INTER_MEDIUM);
                return;
            }
        }
        if (ViewHolderFactory.TYPE_COMBO_RECTANGLE_STATIC.equals(this.subViewType)) {
            androidx.databinding.VI3TfJlk vI3TfJlk2 = this.viewBinding;
            if (vI3TfJlk2 instanceof ItemStaticComboNx2Binding) {
                ExtensionUtils.Companion companion2 = ExtensionUtils.INSTANCE;
                SFRobotoTextView tvName = ((ItemStaticComboNx2Binding) vI3TfJlk2).tvName;
                Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
                companion2.setCustomFont(tvName, getContext(), SFConstants.INTER_MEDIUM);
                SFRobotoTextView tvTitle = ((ItemStaticComboNx2Binding) this.viewBinding).tvTitle;
                Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
                companion2.setCustomFont(tvTitle, getContext(), SFConstants.INTER_REGULAR);
                return;
            }
        }
        if (ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC.equals(this.subViewType)) {
            androidx.databinding.VI3TfJlk vI3TfJlk3 = this.viewBinding;
            if (vI3TfJlk3 instanceof ItemStaticComboNx3Binding) {
                ExtensionUtils.Companion companion3 = ExtensionUtils.INSTANCE;
                SFRobotoTextView tvName2 = ((ItemStaticComboNx3Binding) vI3TfJlk3).tvName;
                Intrinsics.checkNotNullExpressionValue(tvName2, "tvName");
                companion3.setCustomFont(tvName2, getContext(), SFConstants.INTER_MEDIUM);
                return;
            }
        }
        if (ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC.equals(this.subViewType)) {
            androidx.databinding.VI3TfJlk vI3TfJlk4 = this.viewBinding;
            if (vI3TfJlk4 instanceof ItemStaticComboNx2Binding) {
                ExtensionUtils.Companion companion4 = ExtensionUtils.INSTANCE;
                SFRobotoTextView tvName3 = ((ItemStaticComboNx2Binding) vI3TfJlk4).tvName;
                Intrinsics.checkNotNullExpressionValue(tvName3, "tvName");
                companion4.setCustomFont(tvName3, getContext(), SFConstants.INTER_MEDIUM);
                SFRobotoTextView tvTitle2 = ((ItemStaticComboNx2Binding) this.viewBinding).tvTitle;
                Intrinsics.checkNotNullExpressionValue(tvTitle2, "tvTitle");
                companion4.setCustomFont(tvTitle2, getContext(), SFConstants.INTER_REGULAR);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    public void bindItem(Item item, View view, int position) {
        Item item2;
        int i10;
        Intrinsics.checkNotNullParameter(item, "item");
        setGAData(view != null ? view.getGaData() : null);
        item.setGparentPos(view != null ? view.getParentPos() : null);
        if (ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC.equals(this.subViewType) || ViewHolderFactory.TYPE_COMBO_2X1.equals(this.subViewType)) {
            androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
            if (vI3TfJlk instanceof ItemSmartGrpGridComboBinding) {
                item2 = item;
                i10 = position;
                SmartGroupItemVH.doImageWork(((ItemSmartGrpGridComboBinding) vI3TfJlk).groupImageView, ((ItemSmartGrpGridComboBinding) vI3TfJlk).textView, null, item2, view, i10, getmCustomAction());
            } else {
                item2 = item;
                i10 = position;
            }
        } else {
            item2 = item;
            i10 = position;
        }
        updateViewSize(this.viewBinding);
        updateBG(item2);
        this.viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eLbhX59K, item2);
        this.viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.zDWsfFRp, Integer.valueOf(i10));
        this.viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.aXYSYCVY, this);
        this.viewBinding.executePendingBindings();
        handleGAImpression(item2, i10);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
        if (vI3TfJlk instanceof ItemStaticComboNx2Binding) {
            return ((ItemStaticComboNx2Binding) vI3TfJlk).ivImg;
        }
        if (vI3TfJlk instanceof ItemStaticComboNx3Binding) {
            return ((ItemStaticComboNx3Binding) vI3TfJlk).ivImg;
        }
        if (vI3TfJlk instanceof ItemSmartGrpGridComboBinding) {
            return ((ItemSmartGrpGridComboBinding) vI3TfJlk).groupImageView;
        }
        return null;
    }
}
