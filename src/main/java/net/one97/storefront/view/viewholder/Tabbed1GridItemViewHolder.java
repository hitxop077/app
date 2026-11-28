package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import easypay.manager.Constants;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.Tabbed1GridItemNewBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.InfiniteGridRVAdapterListener;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u000203H\u0002J \u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u001a\u00109\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u0005H\u0016J\b\u0010;\u001a\u000205H\u0002J)\u0010<\u001a\u00020\u00032\b\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010=J\b\u0010>\u001a\u000205H\u0002J\b\u0010?\u001a\u000205H\u0002J(\u0010@\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020\u0005J\u0010\u0010D\u001a\u0002052\u0006\u00106\u001a\u000207H\u0002J\u0010\u0010E\u001a\u0002052\u0006\u0010F\u001a\u00020\u0011H\u0002J\b\u0010G\u001a\u000205H\u0002J\u0010\u0010H\u001a\u0002052\u0006\u00106\u001a\u000207H\u0002J\"\u0010I\u001a\u0002052\b\u0010A\u001a\u0004\u0018\u00010B2\b\u0010J\u001a\u0004\u0018\u00010B2\u0006\u00106\u001a\u000207J6\u0010K\u001a\u0002052\u0006\u0010L\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u00052\b\u0010N\u001a\u0004\u0018\u00010B2\b\u0010O\u001a\u0004\u0018\u00010B2\b\u0010P\u001a\u0004\u0018\u00010BH\u0002J\u0019\u0010Q\u001a\u0004\u0018\u00010\u00112\b\u00106\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0002\u0010RJ\u0018\u0010S\u001a\u00020\u00052\u0006\u0010T\u001a\u0002002\u0006\u00102\u001a\u000203H\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lnet/one97/storefront/view/viewholder/Tabbed1GridItemViewHolder;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "sfItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "size", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "viewDataBinding", "Lnet/one97/storefront/databinding/Tabbed1GridItemNewBinding;", "mListener", "Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "singleTab", "", "sfView", "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/Integer;Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/databinding/Tabbed1GridItemNewBinding;Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/listeners/IGAHandlerListener;ZLnet/one97/storefront/modal/sfcommon/View;)V", "getSfItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "getSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getViewDataBinding", "()Lnet/one97/storefront/databinding/Tabbed1GridItemNewBinding;", "setViewDataBinding", "(Lnet/one97/storefront/databinding/Tabbed1GridItemNewBinding;)V", "getMListener", "()Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;", "setMListener", "(Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;)V", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getSingleTab", "()Z", "getSfView", "()Lnet/one97/storefront/modal/sfcommon/View;", "showTitle", "showSubTitle", "showName", "showBrand", "convertPixelsToDp", "", "px", "context", "Landroid/content/Context;", "handleGAProductImpression", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/grid/CJRGridProduct;", "position", "handleGridDeepLink", "grid", "handleInteraction", "createItemFromCJRGrid", "(Lnet/one97/storefront/modal/grid/CJRGridProduct;ILjava/lang/Integer;)Lnet/one97/storefront/modal/sfcommon/Item;", "setGradientBackground", "handleTextVisibility", "bind", "userTier", "", "contentsSize", "handleVisibilityBasedOnEmptyFieldsAndProperties", "handleAccessibility", "isLocked", "handleMargins", "handleImage", "ratingLockDiscountPriority", "productTier", "handleLDRView", "binding", "lockedDiscountRating", "discountLockRatingBg", "discountLockRatingIV", "discountLockRatingTV", "showRating", "(Lnet/one97/storefront/modal/grid/CJRGridProduct;)Ljava/lang/Boolean;", "convertDpToPixel", "dp", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabbed1GridItemViewHolder extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private CustomAction customAction;
    private InfiniteGridRVAdapterListener mListener;
    private final Item sfItem;
    private final View sfView;
    private boolean showBrand;
    private boolean showName;
    private boolean showSubTitle;
    private boolean showTitle;
    private final boolean singleTab;
    private final Integer size;
    private Tabbed1GridItemNewBinding viewDataBinding;

    public /* synthetic */ Tabbed1GridItemViewHolder(Item item, Integer num, RecyclerView recyclerView, Tabbed1GridItemNewBinding tabbed1GridItemNewBinding, InfiniteGridRVAdapterListener infiniteGridRVAdapterListener, CustomAction customAction, IGAHandlerListener iGAHandlerListener, boolean z10, View view, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(item, num, recyclerView, tabbed1GridItemNewBinding, infiniteGridRVAdapterListener, customAction, iGAHandlerListener, (i10 & 128) != 0 ? false : z10, view);
    }

    private final int convertDpToPixel(float dp2, Context context) {
        return (int) (dp2 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    private final float convertPixelsToDp(float px, Context context) {
        return px / (context.getResources().getDisplayMetrics().densityDpi / Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
    }

    private final Item createItemFromCJRGrid(CJRGridProduct item, int position, Integer size) {
        String parentId;
        String parentId2;
        Item item2 = new Item();
        View view = this.sfView;
        Long lValueOf = null;
        setGAData(view != null ? view.getGaData() : null);
        item2.setmId(item != null ? item.getProductID() : null);
        item2.setmName(item != null ? item.getBrand() : null);
        Item item3 = this.sfItem;
        item2.setParentType(item3 != null ? item3.getParentType() : null);
        Item item4 = this.sfItem;
        item2.setScreenName(item4 != null ? item4.getScreenName() : null);
        Item item5 = this.sfItem;
        item2.setVerticalName(item5 != null ? item5.getVerticalName() : null);
        Item item6 = this.sfItem;
        item2.setAdRequestId(item6 != null ? item6.getAdRequestId() : null);
        item2.setPosition(position);
        item2.setmTitle(item != null ? item.getName() : null);
        item2.setGaData(item != null ? item.getGaData() : null);
        item2.setItemListSize(size != null ? size.intValue() : 0);
        Item item7 = this.sfItem;
        item2.setViewTag(item7 != null ? item7.getViewTag() : null);
        Item item8 = this.sfItem;
        item2.setContainerinstatnceid(item8 != null ? item8.getContainerinstatnceid() : null);
        Item item9 = this.sfItem;
        item2.setmGaCategory(item9 != null ? item9.getmGaCategory() : null);
        Item item10 = this.sfItem;
        item2.setVariantInstanceId(item10 != null ? item10.getVariantInstanceId() : null);
        Item item11 = this.sfItem;
        item2.setStorefrontId(item11 != null ? item11.getStorefrontId() : null);
        Item item12 = this.sfItem;
        item2.setSanitizeTime(item12 != null ? item12.getSanitizeTime() : null);
        Item item13 = this.sfItem;
        item2.setServerTime(item13 != null ? item13.getServerTime() : null);
        Item item14 = this.sfItem;
        item2.setCtCampaignId(item14 != null ? item14.getCtCampaignId() : null);
        Item item15 = this.sfItem;
        item2.setCtVariantId(item15 != null ? item15.getCtVariantId() : null);
        item2.setmTitle(item != null ? item.getBrand() : null);
        Item item16 = this.sfItem;
        item2.setCmpSrc(item16 != null ? item16.getCmpSrc() : null);
        item2.setmEffectivePrice(1);
        Item item17 = this.sfItem;
        item2.setParentBindPosition(item17 != null ? item17.getParentBindPosition() : 0);
        Item item18 = this.sfItem;
        String string = (item18 == null || (parentId2 = item18.getParentId()) == null) ? null : parentId2.toString();
        Item item19 = this.sfItem;
        if (item19 != null && (parentId = item19.getParentId()) != null) {
            lValueOf = Long.valueOf(Long.parseLong(parentId));
        }
        item2.setParentId(string, lValueOf);
        return item2;
    }

    private final void handleAccessibility(boolean isLocked) {
        ConstraintLayout constraintLayout;
        String str;
        TextView textView;
        TextView textView2;
        SFRobotoTextView sFRobotoTextView;
        SFRobotoTextView sFRobotoTextView2;
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding = this.viewDataBinding;
        if (tabbed1GridItemNewBinding != null && (constraintLayout = tabbed1GridItemNewBinding.toplayout) != null) {
            if (isLocked) {
                str = "Item " + (getAbsoluteAdapterPosition() + 1) + "\nThis is locked";
            } else {
                if (tabbed1GridItemNewBinding != null && constraintLayout != null) {
                    constraintLayout.setClickable(true);
                }
                int absoluteAdapterPosition = getAbsoluteAdapterPosition() + 1;
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding2 = this.viewDataBinding;
                CharSequence text = (tabbed1GridItemNewBinding2 == null || (sFRobotoTextView2 = tabbed1GridItemNewBinding2.itemBrandName) == null) ? null : sFRobotoTextView2.getText();
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding3 = this.viewDataBinding;
                CharSequence text2 = (tabbed1GridItemNewBinding3 == null || (sFRobotoTextView = tabbed1GridItemNewBinding3.itemName1) == null) ? null : sFRobotoTextView.getText();
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding4 = this.viewDataBinding;
                CharSequence text3 = (tabbed1GridItemNewBinding4 == null || (textView2 = tabbed1GridItemNewBinding4.title) == null) ? null : textView2.getText();
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding5 = this.viewDataBinding;
                str = "Item " + absoluteAdapterPosition + "\n" + ((Object) text) + "\n" + ((Object) text2) + "\n" + ((Object) text3) + "\n" + ((Object) ((tabbed1GridItemNewBinding5 == null || (textView = tabbed1GridItemNewBinding5.subtitle1) == null) ? null : textView.getText()));
            }
            constraintLayout.setContentDescription(str);
        }
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding6 = this.viewDataBinding;
        ConstraintLayout constraintLayout2 = tabbed1GridItemNewBinding6 != null ? tabbed1GridItemNewBinding6.toplayout : null;
        Intrinsics.checkNotNull(constraintLayout2);
        androidx.core.view.B7egvu.iQPti(constraintLayout2, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewholder.Tabbed1GridItemViewHolder.handleAccessibility.1
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(android.view.View host, n61oxo9k.LksRT6 info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.cNOKsX(null);
            }
        });
    }

    private final void handleGAProductImpression(CJRGridProduct item, int position, int size) {
        handleGAImpression(createItemFromCJRGrid(item, position, Integer.valueOf(size)), position);
    }

    private final void handleImage(CJRGridProduct item) {
        String productImageUrl;
        CJRGridProduct item2;
        CJRGridProduct.Attribute attribute;
        Drawable placeholderDrawable = SFUtils.isDarkUIType(this.customAction) ? ImageUtility.getPlaceholderDrawable(getContext(), this.customAction) : fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_grid_placeholder_tabbed1);
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding = this.viewDataBinding;
        if (TextUtils.isEmpty((tabbed1GridItemNewBinding == null || (item2 = tabbed1GridItemNewBinding.getItem()) == null || (attribute = item2.getAttribute()) == null) ? null : attribute.getProductImageUrl())) {
            productImageUrl = item.imageUrl;
        } else {
            CJRGridProduct.Attribute attribute2 = item.getAttribute();
            productImageUrl = attribute2 != null ? attribute2.getProductImageUrl() : null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRIvfTYNl = mY3jR.eszJ2B0a(context).ivfTYNl(B7.AAnYcst.ALL);
        Item item3 = this.sfItem;
        String verticalName = item3 != null ? item3.getVerticalName() : null;
        Item item4 = this.sfItem;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRIvfTYNl.bJd1xA(verticalName, item4 != null ? item4.getVerticalName() : null).aB0u11(placeholderDrawable), productImageUrl, null, 2, null);
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding2 = this.viewDataBinding;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, tabbed1GridItemNewBinding2 != null ? tabbed1GridItemNewBinding2.itemImage1 : null, null, 2, null);
    }

    private final void handleInteraction() {
        RoundedImageViewUtility roundedImageViewUtility;
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding = this.viewDataBinding;
        if (tabbed1GridItemNewBinding == null || (roundedImageViewUtility = tabbed1GridItemNewBinding.itemImage1) == null) {
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable customForeground = widgetUtil.setCustomForeground(context, Integer.valueOf(getContext().getResources().getDimensionPixelSize(R.dimen.dimen_13dp)), this.customAction);
        if (customForeground == null) {
            customForeground = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_item_list_ripple_13dp_radius);
        }
        roundedImageViewUtility.setForeground(customForeground);
    }

    private final void handleLDRView(Tabbed1GridItemNewBinding binding, int lockedDiscountRating, String discountLockRatingBg, String discountLockRatingIV, String discountLockRatingTV) {
        binding.llRatingDiscountLock.setVisibility(0);
        if (lockedDiscountRating == 1 || lockedDiscountRating == 3) {
            if (lockedDiscountRating == 3) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = binding.ivRatingStar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), Integer.valueOf(R.drawable.tabbed1_star), null, 2, null), binding.ivRatingStar, null, 2, null);
                binding.ivRatingStar.setVisibility(0);
                binding.ivLock.setVisibility(8);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context2 = binding.ivLock.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), discountLockRatingIV, null, 2, null), binding.ivLock, null, 2, null);
                binding.ivLock.setVisibility(0);
                binding.ivRatingStar.setVisibility(8);
            }
        }
        if (discountLockRatingTV != null) {
            binding.tvDiscountRating.setText(discountLockRatingTV);
            binding.tvDiscountRating.setVisibility(0);
        }
        if (binding.llRatingDiscountLock.getBackground() instanceof GradientDrawable) {
            Drawable background = binding.llRatingDiscountLock.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(SFSColorUtils.getParsedColor(discountLockRatingBg, binding.getRoot().getContext(), R.color.transparent));
        }
    }

    private final void handleMargins() {
        ViewGroup.LayoutParams layoutParams;
        if (this.singleTab) {
            if (getAbsoluteAdapterPosition() == 0 || getAbsoluteAdapterPosition() == 1) {
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding = this.viewDataBinding;
                Intrinsics.checkNotNull(tabbed1GridItemNewBinding, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
                ConstraintLayout constraintLayout = tabbed1GridItemNewBinding.toplayout;
                layoutParams = constraintLayout != null ? constraintLayout.getLayoutParams() : null;
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
                GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = convertDpToPixel(0.0f, context);
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding2 = this.viewDataBinding;
                Intrinsics.checkNotNull(tabbed1GridItemNewBinding2, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
                ConstraintLayout constraintLayout2 = tabbed1GridItemNewBinding2.toplayout;
                if (constraintLayout2 != null) {
                    constraintLayout2.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            }
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding3 = this.viewDataBinding;
            Intrinsics.checkNotNull(tabbed1GridItemNewBinding3, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
            ConstraintLayout constraintLayout3 = tabbed1GridItemNewBinding3.toplayout;
            layoutParams = constraintLayout3 != null ? constraintLayout3.getLayoutParams() : null;
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.LayoutParams layoutParams3 = (GridLayoutManager.LayoutParams) layoutParams;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = convertDpToPixel(12.0f, context2);
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding4 = this.viewDataBinding;
            Intrinsics.checkNotNull(tabbed1GridItemNewBinding4, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
            ConstraintLayout constraintLayout4 = tabbed1GridItemNewBinding4.toplayout;
            if (constraintLayout4 != null) {
                constraintLayout4.setLayoutParams(layoutParams3);
            }
        }
    }

    private final void handleTextVisibility() {
        TextView textView;
        TextView textView2;
        SFRobotoTextView sFRobotoTextView;
        SFRobotoTextView sFRobotoTextView2;
        SFRobotoTextView sFRobotoTextView3;
        SFRobotoTextView sFRobotoTextView4;
        TextView textView3;
        TextView textView4;
        SFJsonObject viewPropertiesMap;
        Item item = this.sfItem;
        Object obj = (item == null || (viewPropertiesMap = item.getViewPropertiesMap()) == null) ? null : viewPropertiesMap.get((Object) "show_widget_fields");
        if (obj != null && (obj instanceof Map)) {
            Map map = (Map) obj;
            Object obj2 = map.get("product_grid_title");
            Object obj3 = map.get("product_grid_subtitle");
            Object obj4 = map.get("brand");
            Object obj5 = map.get("name");
            SFUtils sFUtils = SFUtils.INSTANCE;
            this.showTitle = sFUtils.parseObjectWithDefaultValue(obj2, true);
            this.showSubTitle = sFUtils.parseObjectWithDefaultValue(obj3, true);
            this.showBrand = sFUtils.parseObjectWithDefaultValue(obj4, true);
            this.showName = sFUtils.parseObjectWithDefaultValue(obj5, true);
        }
        if (this.showTitle) {
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding = this.viewDataBinding;
            if (tabbed1GridItemNewBinding != null && (textView4 = tabbed1GridItemNewBinding.title) != null) {
                textView4.setVisibility(0);
            }
        } else {
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding2 = this.viewDataBinding;
            if (tabbed1GridItemNewBinding2 != null && (textView = tabbed1GridItemNewBinding2.title) != null) {
                textView.setVisibility(8);
            }
        }
        if (this.showSubTitle) {
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding3 = this.viewDataBinding;
            if (tabbed1GridItemNewBinding3 != null && (textView3 = tabbed1GridItemNewBinding3.subtitle1) != null) {
                textView3.setVisibility(0);
            }
        } else {
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding4 = this.viewDataBinding;
            if (tabbed1GridItemNewBinding4 != null && (textView2 = tabbed1GridItemNewBinding4.subtitle1) != null) {
                textView2.setVisibility(8);
            }
        }
        if (this.showBrand) {
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding5 = this.viewDataBinding;
            if (tabbed1GridItemNewBinding5 != null && (sFRobotoTextView4 = tabbed1GridItemNewBinding5.itemBrandName) != null) {
                sFRobotoTextView4.setVisibility(0);
            }
        } else {
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding6 = this.viewDataBinding;
            if (tabbed1GridItemNewBinding6 != null && (sFRobotoTextView = tabbed1GridItemNewBinding6.itemBrandName) != null) {
                sFRobotoTextView.setVisibility(8);
            }
        }
        if (this.showName) {
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding7 = this.viewDataBinding;
            if (tabbed1GridItemNewBinding7 == null || (sFRobotoTextView3 = tabbed1GridItemNewBinding7.itemName1) == null) {
                return;
            }
            sFRobotoTextView3.setVisibility(0);
            return;
        }
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding8 = this.viewDataBinding;
        if (tabbed1GridItemNewBinding8 == null || (sFRobotoTextView2 = tabbed1GridItemNewBinding8.itemName1) == null) {
            return;
        }
        sFRobotoTextView2.setVisibility(8);
    }

    private final void handleVisibilityBasedOnEmptyFieldsAndProperties(CJRGridProduct item) {
        String offerV1Text;
        SFRobotoTextView sFRobotoTextView;
        SFRobotoTextView sFRobotoTextView2;
        SFRobotoTextView sFRobotoTextView3;
        SFRobotoTextView sFRobotoTextView4;
        SFRobotoTextView sFRobotoTextView5;
        SFRobotoTextView sFRobotoTextView6;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        CJRGridProduct.Attribute attribute = item.getAttribute();
        String offerV1Subtext = null;
        if (TextUtils.isEmpty(attribute != null ? attribute.getProduct_grid_title() : null)) {
            offerV1Text = StringUtils.getOfferV1Text(item);
        } else {
            CJRGridProduct.Attribute attribute2 = item.getAttribute();
            offerV1Text = attribute2 != null ? attribute2.getProduct_grid_title() : null;
        }
        if (this.showTitle) {
            if (TextUtils.isEmpty(offerV1Text)) {
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding = this.viewDataBinding;
                if (tabbed1GridItemNewBinding != null && (textView4 = tabbed1GridItemNewBinding.title) != null) {
                    textView4.setVisibility(8);
                }
            } else {
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding2 = this.viewDataBinding;
                if (tabbed1GridItemNewBinding2 != null && (textView6 = tabbed1GridItemNewBinding2.title) != null) {
                    textView6.setText(offerV1Text);
                }
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding3 = this.viewDataBinding;
                if (tabbed1GridItemNewBinding3 != null && (textView5 = tabbed1GridItemNewBinding3.title) != null) {
                    textView5.setVisibility(0);
                }
            }
        }
        CJRGridProduct.Attribute attribute3 = item.getAttribute();
        if (TextUtils.isEmpty(attribute3 != null ? attribute3.getProduct_grid_subtitle() : null)) {
            offerV1Subtext = StringUtils.getOfferV1Subtext(item);
        } else {
            CJRGridProduct.Attribute attribute4 = item.getAttribute();
            if (attribute4 != null) {
                offerV1Subtext = attribute4.getProduct_grid_subtitle();
            }
        }
        if (this.showSubTitle) {
            if (TextUtils.isEmpty(offerV1Subtext)) {
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding4 = this.viewDataBinding;
                if (tabbed1GridItemNewBinding4 != null && (textView = tabbed1GridItemNewBinding4.subtitle1) != null) {
                    textView.setVisibility(8);
                }
            } else {
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding5 = this.viewDataBinding;
                if (tabbed1GridItemNewBinding5 != null && (textView3 = tabbed1GridItemNewBinding5.subtitle1) != null) {
                    textView3.setText(offerV1Subtext);
                }
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding6 = this.viewDataBinding;
                if (tabbed1GridItemNewBinding6 != null && (textView2 = tabbed1GridItemNewBinding6.subtitle1) != null) {
                    textView2.setVisibility(0);
                }
            }
        }
        String brand = item.getBrand();
        if (this.showBrand) {
            if (TextUtils.isEmpty(brand)) {
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding7 = this.viewDataBinding;
                if (tabbed1GridItemNewBinding7 != null && (sFRobotoTextView4 = tabbed1GridItemNewBinding7.itemBrandName) != null) {
                    sFRobotoTextView4.setVisibility(8);
                }
            } else {
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding8 = this.viewDataBinding;
                if (tabbed1GridItemNewBinding8 != null && (sFRobotoTextView6 = tabbed1GridItemNewBinding8.itemBrandName) != null) {
                    sFRobotoTextView6.setText(brand);
                }
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding9 = this.viewDataBinding;
                if (tabbed1GridItemNewBinding9 != null && (sFRobotoTextView5 = tabbed1GridItemNewBinding9.itemBrandName) != null) {
                    sFRobotoTextView5.setVisibility(0);
                }
            }
        }
        String name = item.getName();
        if (this.showName) {
            if (TextUtils.isEmpty(name)) {
                Tabbed1GridItemNewBinding tabbed1GridItemNewBinding10 = this.viewDataBinding;
                if (tabbed1GridItemNewBinding10 == null || (sFRobotoTextView = tabbed1GridItemNewBinding10.itemName1) == null) {
                    return;
                }
                sFRobotoTextView.setVisibility(8);
                return;
            }
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding11 = this.viewDataBinding;
            if (tabbed1GridItemNewBinding11 != null && (sFRobotoTextView3 = tabbed1GridItemNewBinding11.itemName1) != null) {
                sFRobotoTextView3.setText(name);
            }
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding12 = this.viewDataBinding;
            if (tabbed1GridItemNewBinding12 == null || (sFRobotoTextView2 = tabbed1GridItemNewBinding12.itemName1) == null) {
                return;
            }
            sFRobotoTextView2.setVisibility(0);
        }
    }

    private final void setGradientBackground() {
        RoundedImageViewUtility roundedImageViewUtility;
        SFJsonObject viewPropertiesMap;
        RoundedImageViewUtility roundedImageViewUtility2;
        android.view.View root;
        Item item = this.sfItem;
        Context context = null;
        if (item == null || (viewPropertiesMap = item.getViewPropertiesMap()) == null || !viewPropertiesMap.getBooleanWithDefValue("is_gradient", true)) {
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding = this.viewDataBinding;
            if (tabbed1GridItemNewBinding == null || (roundedImageViewUtility = tabbed1GridItemNewBinding.itemImage1Mask) == null) {
                return;
            }
            roundedImageViewUtility.setForeground(null);
            return;
        }
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding2 = this.viewDataBinding;
        if (tabbed1GridItemNewBinding2 == null || (roundedImageViewUtility2 = tabbed1GridItemNewBinding2.itemImage1Mask) == null) {
            return;
        }
        if (tabbed1GridItemNewBinding2 != null && (root = tabbed1GridItemNewBinding2.getRoot()) != null) {
            context = root.getContext();
        }
        Intrinsics.checkNotNull(context);
        roundedImageViewUtility2.setForeground(fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.sf_tabbed1_gradient_foreground));
    }

    private final Boolean showRating(CJRGridProduct item) {
        return Boolean.valueOf((item == null || TextUtils.isEmpty(item.getmAvgRating())) ? false : true);
    }

    public final void bind(CJRGridProduct item, int position, String userTier, int contentsSize) {
        Intrinsics.checkNotNullParameter(item, "item");
        enableItemClick();
        setGAData(item.getGaData());
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding = this.viewDataBinding;
        Intrinsics.checkNotNull(tabbed1GridItemNewBinding);
        tabbed1GridItemNewBinding.setVariable(BR.item, item);
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding2 = this.viewDataBinding;
        Intrinsics.checkNotNull(tabbed1GridItemNewBinding2);
        tabbed1GridItemNewBinding2.setVariable(BR.position, Integer.valueOf(position));
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding3 = this.viewDataBinding;
        Intrinsics.checkNotNull(tabbed1GridItemNewBinding3);
        tabbed1GridItemNewBinding3.executePendingBindings();
        handleMargins();
        handleImage(item);
        ratingLockDiscountPriority(userTier, item.getAttribute().getProductTier(), item);
        handleVisibilityBasedOnEmptyFieldsAndProperties(item);
        handleGAProductImpression(item, position, contentsSize);
        handleAccessibility(item.getIsLocked());
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final InfiniteGridRVAdapterListener getMListener() {
        return this.mListener;
    }

    public final Item getSfItem() {
        return this.sfItem;
    }

    public final View getSfView() {
        return this.sfView;
    }

    public final boolean getSingleTab() {
        return this.singleTab;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final Tabbed1GridItemNewBinding getViewDataBinding() {
        return this.viewDataBinding;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleGridDeepLink(CJRGridProduct grid, int position) {
        Item itemCreateItemFromCJRGrid = createItemFromCJRGrid(grid, position, this.size);
        ExtensionUtils.INSTANCE.setPromotionCLickData(itemCreateItemFromCJRGrid, this.customAction);
        IGAHandlerListener igaHandlerListener = getIgaHandlerListener();
        if (igaHandlerListener != null) {
            igaHandlerListener.onItemClick(itemCreateItemFromCJRGrid, position);
        }
        handleInteraction();
        if (grid == null || !grid.getIsLocked()) {
            super.handleGridDeepLink(grid, position);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    public final void ratingLockDiscountPriority(String userTier, String productTier, CJRGridProduct item) {
        boolean z10;
        Tabbed1GridItemViewHolder tabbed1GridItemViewHolder;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(item, "item");
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding = this.viewDataBinding;
        if (tabbed1GridItemNewBinding != null) {
            Intrinsics.checkNotNull(tabbed1GridItemNewBinding, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
            boolean z13 = true;
            if (userTier != null) {
                if (productTier != null) {
                    try {
                        if (((int) Double.parseDouble(userTier)) < ((int) Double.parseDouble(productTier))) {
                            CJRGridProduct.Attribute attribute = item.getAttribute();
                            if (!TextUtils.isEmpty(attribute != null ? attribute.getLockedImage() : null)) {
                                CJRGridProduct.Attribute attribute2 = item.getAttribute();
                                String lockedImage = attribute2 != null ? attribute2.getLockedImage() : null;
                                item.setIsLocked(true);
                                handleLDRView(tabbed1GridItemNewBinding, 1, null, lockedImage, null);
                                z12 = true;
                            }
                        }
                        LogUtils.e("Tabbed1GridItemViewHolder", "user tier is lesser than product tier and image url is null/empty");
                        item.setIsLocked(false);
                    } catch (Exception e10) {
                        LogUtils.e("Tabbed1GridItemViewHolder", "Exception in U-TIER OR P_TIER: " + e10.getMessage());
                        item.setIsLocked(false);
                    }
                    z12 = false;
                } else {
                    z12 = false;
                }
                z10 = z12;
            } else {
                z10 = false;
            }
            String str = "#21C179";
            if (z10) {
                tabbed1GridItemViewHolder = this;
                z11 = false;
            } else {
                try {
                    String discountPercent = item.getDiscountPercent();
                    int i10 = discountPercent != null ? (int) Double.parseDouble(discountPercent) : 0;
                    if (i10 > 0) {
                        tabbed1GridItemViewHolder = this;
                        try {
                            tabbed1GridItemViewHolder.handleLDRView(tabbed1GridItemNewBinding, 2, (1 > i10 || i10 >= 31) ? "#21C179" : "#FF9D00", null, i10 + "% OFF");
                            z11 = true;
                        } catch (Exception e11) {
                            e = e11;
                            LogUtils.e("Tabbed1GridItemViewHolder", "Exception in DISCOUNT: " + e.getMessage());
                            z11 = false;
                        }
                    } else {
                        tabbed1GridItemViewHolder = this;
                        z11 = false;
                    }
                } catch (Exception e12) {
                    e = e12;
                    tabbed1GridItemViewHolder = this;
                }
            }
            if (z10 || z11 || !Intrinsics.areEqual(tabbed1GridItemViewHolder.showRating(item), Boolean.TRUE)) {
                z13 = false;
            } else {
                try {
                    String str2 = item.getmAvgRating();
                    Double dValueOf = str2 != null ? Double.valueOf(Double.parseDouble(str2)) : null;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str3 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{dValueOf}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    double d10 = Double.parseDouble(str3);
                    if (d10 < 2.0d) {
                        str = "#FD5154";
                    } else if (d10 < 4.0d) {
                        str = "#FF9D00";
                    }
                    tabbed1GridItemViewHolder.handleLDRView(tabbed1GridItemNewBinding, 3, str, null, String.valueOf(d10));
                } catch (Exception e13) {
                    LogUtils.e("Tabbed1GridItemViewHolder", "Exception in RATING: " + e13.getMessage());
                }
            }
            if (z10 || z11 || z13) {
                return;
            }
            tabbed1GridItemNewBinding.llRatingDiscountLock.setVisibility(8);
            tabbed1GridItemNewBinding.ivLock.setVisibility(8);
            tabbed1GridItemNewBinding.ivRatingStar.setVisibility(8);
            tabbed1GridItemNewBinding.tvDiscountRating.setVisibility(8);
        }
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setMListener(InfiniteGridRVAdapterListener infiniteGridRVAdapterListener) {
        this.mListener = infiniteGridRVAdapterListener;
    }

    public final void setViewDataBinding(Tabbed1GridItemNewBinding tabbed1GridItemNewBinding) {
        this.viewDataBinding = tabbed1GridItemNewBinding;
    }

    public Tabbed1GridItemViewHolder(Item item, Integer num, RecyclerView recyclerView, Tabbed1GridItemNewBinding tabbed1GridItemNewBinding, InfiniteGridRVAdapterListener infiniteGridRVAdapterListener, CustomAction customAction, IGAHandlerListener iGAHandlerListener, boolean z10, View view) {
        Float fValueOf;
        android.view.View root;
        super(tabbed1GridItemNewBinding, iGAHandlerListener, customAction);
        this.sfItem = item;
        this.size = num;
        this.viewDataBinding = tabbed1GridItemNewBinding;
        this.mListener = infiniteGridRVAdapterListener;
        this.customAction = customAction;
        this.singleTab = z10;
        this.sfView = view;
        this.showTitle = true;
        this.showSubTitle = true;
        this.showName = true;
        this.showBrand = true;
        Context context = (tabbed1GridItemNewBinding == null || (root = tabbed1GridItemNewBinding.getRoot()) == null) ? null : root.getContext();
        Intrinsics.checkNotNull(context);
        if (recyclerView != null) {
            recyclerView.getWidth();
            fValueOf = Float.valueOf(convertPixelsToDp(recyclerView.getWidth(), context));
        } else {
            fValueOf = null;
        }
        Float fValueOf2 = fValueOf != null ? Float.valueOf(fValueOf.floatValue() - convertPixelsToDp(convertDpToPixel(12.0f, context), context)) : null;
        Float fValueOf3 = fValueOf2 != null ? Float.valueOf(fValueOf2.floatValue() / 2) : null;
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding2 = this.viewDataBinding;
        Intrinsics.checkNotNull(tabbed1GridItemNewBinding2, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
        ConstraintLayout constraintLayout = tabbed1GridItemNewBinding2.toplayout;
        ViewGroup.LayoutParams layoutParams = constraintLayout != null ? constraintLayout.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding3 = this.viewDataBinding;
        if (tabbed1GridItemNewBinding3 != null) {
            Intrinsics.checkNotNull(tabbed1GridItemNewBinding3, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
            ViewGroup.LayoutParams layoutParams3 = tabbed1GridItemNewBinding3.itemImage1.getLayoutParams();
            if (layoutParams3 != null) {
                Float f10 = fValueOf3 != null ? fValueOf3 : null;
                Intrinsics.checkNotNull(f10);
                layoutParams3.width = convertDpToPixel(f10.floatValue(), context);
            }
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding4 = this.viewDataBinding;
            Intrinsics.checkNotNull(tabbed1GridItemNewBinding4, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
            ViewGroup.LayoutParams layoutParams4 = tabbed1GridItemNewBinding4.itemImage1.getLayoutParams();
            if (layoutParams4 != null) {
                Float f11 = fValueOf3 != null ? fValueOf3 : null;
                Intrinsics.checkNotNull(f11);
                layoutParams4.height = convertDpToPixel(f11.floatValue(), context);
            }
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding5 = this.viewDataBinding;
            Intrinsics.checkNotNull(tabbed1GridItemNewBinding5, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
            ViewGroup.LayoutParams layoutParams5 = tabbed1GridItemNewBinding5.itemImage1Mask.getLayoutParams();
            if (layoutParams5 != null) {
                Float f12 = fValueOf3 != null ? fValueOf3 : null;
                Intrinsics.checkNotNull(f12);
                layoutParams5.width = convertDpToPixel(f12.floatValue(), context);
            }
            Tabbed1GridItemNewBinding tabbed1GridItemNewBinding6 = this.viewDataBinding;
            Intrinsics.checkNotNull(tabbed1GridItemNewBinding6, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
            ViewGroup.LayoutParams layoutParams6 = tabbed1GridItemNewBinding6.itemImage1Mask.getLayoutParams();
            if (layoutParams6 != null) {
                Float f13 = fValueOf3 != null ? fValueOf3 : null;
                Intrinsics.checkNotNull(f13);
                layoutParams6.height = convertDpToPixel(f13.floatValue(), context);
            }
        }
        Intrinsics.checkNotNull(fValueOf3);
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = convertDpToPixel(fValueOf3.floatValue(), context);
        Tabbed1GridItemNewBinding tabbed1GridItemNewBinding7 = this.viewDataBinding;
        Intrinsics.checkNotNull(tabbed1GridItemNewBinding7, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1GridItemNewBinding");
        ConstraintLayout constraintLayout2 = tabbed1GridItemNewBinding7.toplayout;
        if (constraintLayout2 != null) {
            constraintLayout2.setLayoutParams(layoutParams2);
        }
        handleTextVisibility();
        setGradientBackground();
    }
}
