package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.ItemSmartStatusTiBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.SFListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J(\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0014j\b\u0012\u0004\u0012\u00020\u0011`\u0015H\u0002J:\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\u001c\u0010 \u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010#\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFSmartStatusTi;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/ItemSmartStatusTiBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefrontUiType", "", "<init>", "(Lnet/one97/storefront/databinding/ItemSmartStatusTiBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;)V", "shimmerLayout", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "checkForBannerVisibility", "subViews", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "setCTAUi", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "activated", "", "color", "", "cornerRadius", "strokeWidth", "strokeColor", "setUpUi", "startShimmer", "stopShimmer", "setBg", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSmartStatusTi extends ClickableRVChildViewHolder {
    public static final String TYPE_SUBVIEW_SMART_STATUS_TI = "card-ti";
    private final CustomAction customAction;
    private ShimmerFrameLayout shimmerLayout;
    private final ItemSmartStatusTiBinding viewBinding;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFSmartStatusTi(ItemSmartStatusTiBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.customAction = customAction;
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        TextView tvTitle = viewBinding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        companion.setCustomFont(tvTitle, getContext(), SFConstants.INTER_BOLD);
        TextView tvCta = viewBinding.tvCta;
        Intrinsics.checkNotNullExpressionValue(tvCta, "tvCta");
        companion.setCustomFont(tvCta, getContext(), SFConstants.INTER_MEDIUM);
        setBg();
        this.shimmerLayout = viewBinding.shimmerLayout;
    }

    private final void checkForBannerVisibility(final View view, ArrayList<View> subViews) {
        if (getBindingAdapterPosition() != -1) {
            Utils.runOnMainThread(new Runnable() { // from class: net.one97.storefront.view.viewholder.TYys0Y
                @Override // java.lang.Runnable
                public final void run() {
                    SFSmartStatusTi.checkForBannerVisibility$lambda$1(this.njNibPNp, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkForBannerVisibility$lambda$1(SFSmartStatusTi sFSmartStatusTi, View view) {
        SFListener sfListener;
        CustomAction customAction = sFSmartStatusTi.customAction;
        if (customAction == null || (sfListener = customAction.getSfListener()) == null) {
            return;
        }
        ArrayList<View> subViews = view.getSubViews();
        Intrinsics.checkNotNullExpressionValue(subViews, "getSubViews(...)");
        sfListener.performModelReplaceWithList(view, subViews);
    }

    private final void setBg() {
        super.setupVHForHomeRevampV3();
        ConstraintLayout constraintLayout = this.viewBinding.accClParent;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        constraintLayout.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.white, null, this.customAction), false, 4, null), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(2000), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        ConstraintLayout constraintLayout2 = this.viewBinding.accClParent;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        constraintLayout2.setForeground(widgetUtil.setCustomForeground(context3, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(2000)), this.customAction));
    }

    private final void setCTAUi(Item item, boolean activated, int color, int cornerRadius, int strokeWidth, int strokeColor) {
        ItemCTA cta;
        ItemCTA cta2;
        ItemCTA cta3;
        ItemCTA cta4;
        ItemCTA cta5;
        TextView textView = this.viewBinding.tvCta;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : color, (96 & 4) != 0 ? 0 : cornerRadius, (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : strokeColor, (96 & 16) == 0 ? strokeWidth : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        TextView textView2 = this.viewBinding.tvCta;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setForeground(widgetUtil.setCustomForeground(context2, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(0)), this.customAction));
        String labelTextColor = null;
        if (activated) {
            this.viewBinding.tvCta.setText((item == null || (cta3 = item.getCta()) == null) ? null : cta3.getAltLabel());
            this.viewBinding.tvCta.setTextColor(resolveColorInVH(SFPalette.TEXT.ACTIVATE_CTA_TEXT_COLOR, (item == null || (cta2 = item.getCta()) == null) ? null : cta2.getTextColor(), R.color.color_158939));
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context3), (item == null || (cta = item.getCta()) == null) ? null : cta.getIconImageUrl(), null, 2, null).ivfTYNl(B7.AAnYcst.ALL).aB0u11(ImageUtility.getPlaceholderDrawable(getContext(), getmCustomAction())).gbFHS2(null, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.viewholder.SFSmartStatusTi.setCTAUi.1
                @Override // B7.RFQ3AA8
                public void onError(Exception exception) {
                    SFSmartStatusTi.this.viewBinding.tvCta.setCompoundDrawables(null, null, null, null);
                }

                @Override // B7.RFQ3AA8
                public void onSuccess(Drawable drawable, B7.LNd998w dataSource) {
                    if (drawable != null) {
                        SFSmartStatusTi sFSmartStatusTi = SFSmartStatusTi.this;
                        Resources resources = sFSmartStatusTi.viewBinding.getRoot().getContext().getResources();
                        int i10 = R.dimen.dimen_16dp;
                        drawable.setBounds(0, 0, resources.getDimensionPixelSize(i10), sFSmartStatusTi.viewBinding.getRoot().getContext().getResources().getDimensionPixelSize(i10));
                    }
                    SFSmartStatusTi.this.viewBinding.tvCta.setCompoundDrawables(null, null, drawable, null);
                }
            });
            return;
        }
        this.viewBinding.tvCta.setText((item == null || (cta5 = item.getCta()) == null) ? null : cta5.getLabel());
        this.viewBinding.tvCta.setCompoundDrawables(null, null, null, null);
        TextView textView3 = this.viewBinding.tvCta;
        SFPalette.TEXT text = SFPalette.TEXT.NON_ACTIVATE_CTA_TEXT_COLOR;
        if (item != null && (cta4 = item.getCta()) != null) {
            labelTextColor = cta4.getLabelTextColor();
        }
        textView3.setTextColor(resolveColorInVH(text, labelTextColor, R.color.color_004299));
    }

    private final void setUpUi(View view, Item item) {
        ItemCTA cta;
        ItemCTA cta2;
        HashMap<Object, Object> stateMap;
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(SFConstants.LEVEL_UP_IS_COMPLETED);
        boolean zAreEqual = Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE);
        if (view != null) {
            view.getmViewTag();
        }
        if (zAreEqual) {
            this.viewBinding.tvCta.setClickable(false);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ACTIVATE_BG_COLOR, R.color.color_E8F3EB, (item == null || (cta = item.getCta()) == null) ? null : cta.getBgColor(), this.customAction), false, 4, null);
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(40);
            int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(0);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            setCTAUi(item, zAreEqual, iResolveColor$default, iOsx7Pl0E, iOsx7Pl0E2, SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ACTIVATE_BORDER_COLOR, R.color.transparent, null, this.customAction), false, 4, null));
            return;
        }
        this.viewBinding.tvCta.setClickable(true);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBgColor(SFPalette.BG.NON_ACTIVATE_BG_COLOR, R.color.transparent, null, this.customAction), false, 4, null);
        int iOsx7Pl0E3 = p497q7.LNd998w.osx7Pl0E(40);
        int iOsx7Pl0E4 = p497q7.LNd998w.osx7Pl0E(1);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        setCTAUi(item, zAreEqual, iResolveColor$default2, iOsx7Pl0E3, iOsx7Pl0E4, SFPaletteUtility.resolveColor$default(context4, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.NON_ACTIVATE_BORDER_COLOR, R.color.color_004299, (item == null || (cta2 = item.getCta()) == null) ? null : cta2.getBorderColor(), this.customAction), false, 4, null));
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        ArrayList<View> subViews;
        View view2;
        List<Item> items;
        Item item;
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        setGAData(view.getGaData());
        this.viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.aXYSYCVY, this);
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue() || (subViews = view.getSubViews()) == null || (view2 = (View) CollectionsKt.firstOrNull((List) subViews)) == null || (items = view2.getItems()) == null || (item = (Item) CollectionsKt.firstOrNull((List) items)) == null) {
            return;
        }
        ArrayList<View> subViews2 = view.getSubViews();
        View view3 = subViews2 != null ? (View) CollectionsKt.firstOrNull((List) subViews2) : null;
        if (!Intrinsics.areEqual(TYPE_SUBVIEW_SMART_STATUS_TI, view3 != null ? view3.getType() : null)) {
            ArrayList<View> subViews3 = view.getSubViews();
            Intrinsics.checkNotNullExpressionValue(subViews3, "getSubViews(...)");
            checkForBannerVisibility(view, subViews3);
        }
        this.viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eLbhX59K, item);
        this.viewBinding.executePendingBindings();
        if (view3 != null) {
            view3.setParentPos(String.valueOf(getBindingAdapterPosition() + 1));
        }
        item.setGparentPos(view3 != null ? view3.getParentPos() : null);
        handleGAImpression(item, 0);
        ArrayList<View> subViews4 = view.getSubViews();
        setUpUi(subViews4 != null ? (View) CollectionsKt.firstOrNull((List) subViews4) : null, item);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            super.startShimmer(view);
            this.viewBinding.ivImage.setVisibility(8);
            this.viewBinding.tvTitle.setVisibility(8);
            this.viewBinding.tvCta.setVisibility(8);
            this.viewBinding.tvSubtitle.setVisibility(8);
            ShimmerFrameLayout shimmerFrameLayout = this.shimmerLayout;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(0);
            }
            android.view.View view2 = this.viewBinding.shimmerLl;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            SFPalette.BG bg2 = SFPalette.BG.SHIMMER_FG_COLOR;
            int i10 = R.color.color_D8E7F7;
            view2.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(bg2, i10, null, this.customAction), false, 4, null), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(2000), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
            ShimmerFrameLayout shimmerFrameLayout2 = this.viewBinding.shimmerLayout;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            shimmerFrameLayout2.setBackground(widgetUtil.getCustomBackground(context3, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context3, R.color.transparent) : SFPaletteUtility.resolveColor$default(context4, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR, i10, null, this.customAction), false, 4, null), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(2000), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context3, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
            this.viewBinding.getRoot().setPadding(0, 0, 0, 0);
            ShimmerFrameLayout shimmerFrameLayout3 = this.shimmerLayout;
            if (shimmerFrameLayout3 != null) {
                shimmerFrameLayout3.yxejkub();
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        this.viewBinding.ivImage.setVisibility(0);
        this.viewBinding.tvTitle.setVisibility(0);
        this.viewBinding.tvCta.setVisibility(0);
        this.viewBinding.tvSubtitle.setVisibility(0);
        ShimmerFrameLayout shimmerFrameLayout = this.shimmerLayout;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setVisibility(8);
        }
        this.viewBinding.getRoot().setPadding(p497q7.LNd998w.osx7Pl0E(12), p497q7.LNd998w.osx7Pl0E(8), p497q7.LNd998w.osx7Pl0E(12), p497q7.LNd998w.osx7Pl0E(8));
        ShimmerFrameLayout shimmerFrameLayout2 = this.shimmerLayout;
        if (shimmerFrameLayout2 != null) {
            shimmerFrameLayout2.mTWLV();
        }
    }
}
