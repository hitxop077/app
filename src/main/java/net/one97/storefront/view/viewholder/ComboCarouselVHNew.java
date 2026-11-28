package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemBorderCardRootRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.DiffItemAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0004,-./B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016J\u0006\u0010\u001d\u001a\u00020\u0019J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\u0012\u0010\u001f\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010 \u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010!\u001a\u00020\u0019H\u0002J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010#\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0014J#\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0)H\u0002¢\u0006\u0002\u0010*J\b\u0010+\u001a\u00020\u0019H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselVHNew;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/ItemBorderCardRootRvBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefrontUiType", "", "isFooterNeeded", "", "<init>", "(Lnet/one97/storefront/databinding/ItemBorderCardRootRvBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;Z)V", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getStorefrontUiType", "()Ljava/lang/String;", "adapter", "Lnet/one97/storefront/view/viewholder/ComboCarouselVHNew$ViewAdapterNew;", "mView", "Lnet/one97/storefront/modal/sfcommon/View;", "footerView", "Landroid/view/View;", "onViewDetachedFromWindow", "", "holder", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", SFConstants.VIEW, "setupAccessibility", "setupV1Chrome", "applyV1CarouselRootSpacing", "bindV1HeaderCta", "applyV1ViewAllRipple", "updateWidgetForV2AndDarkType", "doBinding", "getParsedColors", "", "context", "Landroid/content/Context;", "bgGradint", "", "(Landroid/content/Context;[Ljava/lang/String;)[I", "resetWidgetState", "Companion", "ViewAdapterNew", "ISfComboCarouselSubWidget", "GroupedItemDecoration", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComboCarouselVHNew extends ClickableRVChildViewHolder {
    public static final int COMBO_CAROUSEL_HEIGHT = 192;
    public static final int COMBO_RECTANGLE_1_HEIGHT_DP = 92;
    public static final int COMBO_SPAN_COUNT = 6;
    public static final int EXISTING_ITEM_CORNER_RADIUS_DP = 12;
    private static final Map<String, Integer> MAP;
    public static final int V1_STACKED_RECT_GAP_DP = 8;
    public static final int V1_VIEW_ALL_RIPPLE_RADIUS_DP = 12;
    private static HashMap<Integer, String> viewTypeMap;
    private ViewAdapterNew adapter;
    private final ItemBorderCardRootRvBinding binding;
    private final CustomAction customAction;
    private View footerView;
    private final boolean isFooterNeeded;
    private net.one97.storefront.modal.sfcommon.View mView;
    private final String storefrontUiType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0007J\u001c\u0010\u001e\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0007J\u001c\u0010 \u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0007J\u001c\u0010!\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0007J.\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0007J.\u0010'\u001a\u00020\u00062\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0007J6\u0010(\u001a\u00020)2\u0006\u0010#\u001a\u00020$2\u0006\u0010*\u001a\u00020+2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0007J:\u0010,\u001a\u00020-2\u0006\u0010*\u001a\u00020+2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&H\u0007J\u0012\u00100\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u00101\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0007J.\u00102\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u00103\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010&H\u0007J.\u00104\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010&H\u0007J \u00106\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0007H\u0007J\u0018\u0010:\u001a\u00020\u00072\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010<H\u0007J\u0010\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0006H\u0007J\u000e\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020\u001aJ\u001e\u0010A\u001a\u00020-2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020+0<2\u0006\u0010B\u001a\u00020\u0007H\u0002R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR6\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00060\u000bj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0006`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselVHNew$Companion;", "", "<init>", "()V", "MAP", "", "", "", "getMAP", "()Ljava/util/Map;", "viewTypeMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getViewTypeMap", "()Ljava/util/HashMap;", "setViewTypeMap", "(Ljava/util/HashMap;)V", "COMBO_CAROUSEL_HEIGHT", "COMBO_SPAN_COUNT", "COMBO_RECTANGLE_1_HEIGHT_DP", "EXISTING_ITEM_CORNER_RADIUS_DP", "V1_STACKED_RECT_GAP_DP", "V1_VIEW_ALL_RIPPLE_RADIUS_DP", "shouldShowV1HeaderCta", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "isV1Chrome", "storefrontUiType", "itemImageCornerRadiusDp", "squareOrRectImageClipRadiusDp", "viewType", "bannerPicassoCornerRadiusDp", "shouldUseBannerDarkPlaceholder", "bannerImagePlaceholderColor", "context", "Landroid/content/Context;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "bannerImagePlaceholderHex", "bannerImagePlaceholder", "Landroid/graphics/drawable/Drawable;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "applyV1BannerPlaceholderMeta", "", "providerMeta", "Lnet/one97/storefront/client/MetaDetails;", "stackedRectGapDp", "stackedRectDecorationTopPx", "nx2CardBgColor", "metaBgColor", "nx2DividerColor", "metaBoundaryColor", "shouldApplyV1GroupEndSpacing", "position", p497q7.SFMiYa.EXTRA_INTENT_ITEM_COUNT, "itemsInLastColumn", "lastColumnItemCount", "items", "", "getSpanLookup", "itemViewLayout", "modifyItemsForCombo", "subView", "markItems", "noOfItemsInSpan", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void applyV1BannerPlaceholderMeta$default(Companion companion, Item item, String str, String str2, MetaDetails metaDetails, CustomAction customAction, int i10, Object obj) {
            if ((i10 & 16) != 0) {
                customAction = null;
            }
            companion.applyV1BannerPlaceholderMeta(item, str, str2, metaDetails, customAction);
        }

        private final void markItems(List<? extends Item> items, int noOfItemsInSpan) {
            HashMap<Object, Object> stateMap;
            HashMap<Object, Object> stateMap2;
            int size = items.size();
            int i10 = noOfItemsInSpan - 1;
            if (i10 < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                Item item = (Item) CollectionsKt.getOrNull(items, i11);
                if (item != null && (stateMap2 = item.getStateMap()) != null) {
                    stateMap2.put(SFConstants.GROUP_START_ITEM, Boolean.TRUE);
                }
                Item item2 = (Item) CollectionsKt.getOrNull(items, (size - 1) - i11);
                if (item2 != null && (stateMap = item2.getStateMap()) != null) {
                    stateMap.put(SFConstants.GROUP_END_ITEM, Boolean.TRUE);
                }
                if (i11 == i10) {
                    return;
                } else {
                    i11++;
                }
            }
        }

        @JvmStatic
        public final void applyV1BannerPlaceholderMeta(Item item, String storefrontUiType, String viewType, MetaDetails providerMeta, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (shouldUseBannerDarkPlaceholder(storefrontUiType, viewType)) {
                Object obj = item.getStateMap().get(SFConstants.SF_META_DETAILS);
                MetaDetails metaDetails = obj instanceof MetaDetails ? (MetaDetails) obj : null;
                if (metaDetails == null) {
                    metaDetails = new MetaDetails(providerMeta != null ? providerMeta.getVerticalIdentifier() : null);
                    metaDetails.setCornerRadii(providerMeta != null ? providerMeta.getCornerRadii() : null);
                }
                metaDetails.setDarkModeEnabled(CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction));
                HashMap<Object, Object> stateMap = item.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                stateMap.put(SFConstants.SF_META_DETAILS, metaDetails);
            }
        }

        @JvmStatic
        public final Drawable bannerImagePlaceholder(Context context, Item item, CustomAction customAction, String storefrontUiType, String viewType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(item, "item");
            Drawable customPlaceHolder = ClickableRVChildViewHolder.getCustomPlaceHolder(item, context);
            Intrinsics.checkNotNullExpressionValue(customPlaceHolder, "getCustomPlaceHolder(...)");
            return customPlaceHolder;
        }

        @JvmStatic
        public final int bannerImagePlaceholderColor(Context context, CustomAction customAction, String storefrontUiType, String viewType) {
            Intrinsics.checkNotNullParameter(context, "context");
            int i10 = CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction) ? R.color.widget_placeholder_color_dark : R.color.transparent;
            return !shouldUseBannerDarkPlaceholder(storefrontUiType, viewType) ? fc6oya3h.RFQ3AA8.eLbhX59K(context, i10) : SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.IMAGE_PLACEHOLDER_BG_COLOR, i10, null, customAction), false, 4, null);
        }

        @JvmStatic
        public final String bannerImagePlaceholderHex(Context context, CustomAction customAction, String storefrontUiType, String viewType) {
            Intrinsics.checkNotNullParameter(context, "context");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("#%06x", Arrays.copyOf(new Object[]{Integer.valueOf(bannerImagePlaceholderColor(context, customAction, storefrontUiType, viewType) & 16777215)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @JvmStatic
        public final int bannerPicassoCornerRadiusDp(String storefrontUiType, String viewType) {
            return 12;
        }

        public final Map<String, Integer> getMAP() {
            return ComboCarouselVHNew.MAP;
        }

        @JvmStatic
        public final int getSpanLookup(String itemViewLayout) {
            Intrinsics.checkNotNullParameter(itemViewLayout, "itemViewLayout");
            if (ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE.equals(itemViewLayout) || ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT.equals(itemViewLayout)) {
                return 6;
            }
            return ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2.equals(itemViewLayout) ? 2 : 3;
        }

        public final HashMap<Integer, String> getViewTypeMap() {
            return ComboCarouselVHNew.viewTypeMap;
        }

        @JvmStatic
        public final boolean isV1Chrome(String storefrontUiType) {
            return StringsKt.equals("v1", storefrontUiType, true);
        }

        @JvmStatic
        public final int itemImageCornerRadiusDp(String storefrontUiType) {
            return isV1Chrome(storefrontUiType) ? 24 : 12;
        }

        @JvmStatic
        public final int lastColumnItemCount(List<? extends Item> items) {
            Item item;
            String parentType;
            if (items == null || (item = (Item) CollectionsKt.lastOrNull((List) items)) == null) {
                return 1;
            }
            Object obj = item.getStateMap().get(SFConstants.COMBO_SUBVIEW);
            net.one97.storefront.modal.sfcommon.View view = obj instanceof net.one97.storefront.modal.sfcommon.View ? (net.one97.storefront.modal.sfcommon.View) obj : null;
            if ((view == null || (parentType = view.getType()) == null) && (parentType = item.getParentType()) == null) {
                parentType = "";
            }
            int spanLookup = getSpanLookup(parentType);
            if (spanLookup <= 0) {
                return 1;
            }
            return RangesKt.coerceAtLeast(6 / spanLookup, 1);
        }

        public final void modifyItemsForCombo(net.one97.storefront.modal.sfcommon.View subView) {
            Intrinsics.checkNotNullParameter(subView, "subView");
            String type = subView.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            int spanLookup = 6 / getSpanLookup(type);
            List<Item> items = subView.getItems();
            for (int size = items != null ? items.size() : 0; size % spanLookup != 0; size--) {
                subView.getItems().remove(size - 1);
            }
            List<Item> items2 = subView.getItems();
            Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
            markItems(items2, spanLookup);
        }

        @JvmStatic
        public final int nx2CardBgColor(Context context, String storefrontUiType, String metaBgColor, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(context, "context");
            return isV1Chrome(storefrontUiType) ? SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, R.color.sf_white, metaBgColor, customAction), false, 4, null) : SFSColorUtils.getParsedColor(metaBgColor, context, R.color.sf_white);
        }

        @JvmStatic
        public final int nx2DividerColor(Context context, String storefrontUiType, String metaBoundaryColor, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(context, "context");
            return isV1Chrome(storefrontUiType) ? SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ITEM_BORDER, R.color.transparent, metaBoundaryColor, customAction), false, 4, null) : SFSColorUtils.getParsedColor(metaBoundaryColor, context, R.color.color_F5F9FE);
        }

        public final void setViewTypeMap(HashMap<Integer, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            ComboCarouselVHNew.viewTypeMap = map;
        }

        @JvmStatic
        public final boolean shouldApplyV1GroupEndSpacing(int position, int itemCount, int itemsInLastColumn) {
            return position >= 0 && itemCount > 0 && itemsInLastColumn > 0 && position < itemCount - itemsInLastColumn;
        }

        @JvmStatic
        public final boolean shouldShowV1HeaderCta(net.one97.storefront.modal.sfcommon.View view) {
            return HomeRevampV3.shouldShowInlineViewTabV3(view);
        }

        @JvmStatic
        public final boolean shouldUseBannerDarkPlaceholder(String storefrontUiType, String viewType) {
            return squareOrRectImageClipRadiusDp(storefrontUiType, viewType) > 0;
        }

        @JvmStatic
        public final int squareOrRectImageClipRadiusDp(String storefrontUiType, String viewType) {
            if (isV1Chrome(storefrontUiType)) {
                return (ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE.equals(viewType) || ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT.equals(viewType) || ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT.equals(viewType) || ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2.equals(viewType)) ? 24 : 0;
            }
            return 0;
        }

        @JvmStatic
        public final int stackedRectDecorationTopPx(String storefrontUiType) {
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(stackedRectGapDp(storefrontUiType));
            return !isV1Chrome(storefrontUiType) ? iOsx7Pl0E : RangesKt.coerceAtLeast(iOsx7Pl0E - RangesKt.coerceAtLeast(p497q7.LNd998w.osx7Pl0E(96) - p497q7.LNd998w.osx7Pl0E(92), 0), 0);
        }

        @JvmStatic
        public final int stackedRectGapDp(String storefrontUiType) {
            return isV1Chrome(storefrontUiType) ? 8 : 4;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselVHNew$GroupedItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "Landroid/content/Context;", "context", "", "storefrontUiType", "", "interItemHorizontalSpacing", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Landroid/content/Context;Ljava/lang/String;ILnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", SFConstants.VIEW, "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "Landroid/graphics/Canvas;", "c", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "Ljava/lang/String;", "I", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroid/graphics/Paint;", "borderPaint", "Landroid/graphics/Paint;", "borderWidth", "", "cornerRadius", "F", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GroupedItemDecoration extends RecyclerView.U080F {
        public static final int $stable = 8;
        private final Paint borderPaint;
        private final int borderWidth;
        private final float cornerRadius;
        private final CustomAction customAction;
        private final int interItemHorizontalSpacing;
        private final String storefrontUiType;

        public GroupedItemDecoration(Context context, String storefrontUiType, int i10, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
            this.storefrontUiType = storefrontUiType;
            this.interItemHorizontalSpacing = i10;
            this.customAction = customAction;
            Paint paint = new Paint();
            this.borderPaint = paint;
            paint.setAntiAlias(true);
            paint.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.black));
            paint.setStyle(Paint.Style.STROKE);
            this.borderWidth = p497q7.LNd998w.osx7Pl0E(1);
            this.cornerRadius = ComboCarouselVHNew.INSTANCE.isV1Chrome(storefrontUiType) ? p497q7.LNd998w.osx7Pl0E(24) : context.getResources().getDimension(R.dimen.dimen_12dp);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
            String type;
            HashMap<Object, Object> stateMap;
            HashMap<Object, Object> stateMap2;
            HashMap<Object, Object> stateMap3;
            List<Item> items;
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition != -1) {
                RecyclerView.GU39Hcg adapter = parent.getAdapter();
                DiffItemAdapter diffItemAdapter = adapter instanceof DiffItemAdapter ? (DiffItemAdapter) adapter : null;
                Item item = (diffItemAdapter == null || (items = diffItemAdapter.getItems()) == null) ? null : (Item) CollectionsKt.getOrNull(items, childAdapterPosition);
                Object obj = (item == null || (stateMap3 = item.getStateMap()) == null) ? null : stateMap3.get(SFConstants.COMBO_SUBVIEW_ITEM_INDEX);
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : -1;
                RecyclerView.GU39Hcg adapter2 = parent.getAdapter();
                Integer numValueOf = adapter2 != null ? Integer.valueOf(adapter2.getItemViewType(childAdapterPosition)) : null;
                Object obj2 = (item == null || (stateMap2 = item.getStateMap()) == null) ? null : stateMap2.get(SFConstants.COMBO_SUBVIEW);
                net.one97.storefront.modal.sfcommon.View view2 = obj2 instanceof net.one97.storefront.modal.sfcommon.View ? (net.one97.storefront.modal.sfcommon.View) obj2 : null;
                Companion companion = ComboCarouselVHNew.INSTANCE;
                if (view2 == null || (type = view2.getType()) == null) {
                    type = "";
                }
                int spanLookup = 6 / companion.getSpanLookup(type);
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    int iStackedRectDecorationTopPx = companion.stackedRectDecorationTopPx(this.storefrontUiType);
                    if (iIntValue % spanLookup == 1) {
                        outRect.top = iStackedRectDecorationTopPx;
                    }
                    if (iIntValue > spanLookup - 1) {
                        outRect.left = this.interItemHorizontalSpacing;
                    }
                } else if (numValueOf != null && numValueOf.intValue() == 5) {
                    int i10 = iIntValue % spanLookup;
                    if (i10 == 0) {
                        outRect.bottom = p497q7.LNd998w.osx7Pl0E(4) * 2;
                    } else if (i10 == 1) {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(4);
                        outRect.bottom = p497q7.LNd998w.osx7Pl0E(4);
                    } else {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(4) * 2;
                    }
                    if (iIntValue > spanLookup - 1) {
                        outRect.left = this.interItemHorizontalSpacing;
                    }
                } else if (numValueOf != null && numValueOf.intValue() == 3) {
                    if (iIntValue % spanLookup == 1) {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(4);
                    }
                    if (iIntValue > spanLookup - 1) {
                        outRect.left = p497q7.LNd998w.osx7Pl0E(8);
                    }
                } else if (((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 4)) && iIntValue > spanLookup - 1) {
                    outRect.left = this.interItemHorizontalSpacing;
                }
                if ((item == null || (stateMap = item.getStateMap()) == null) ? false : Intrinsics.areEqual(stateMap.get(SFConstants.GROUP_END_ITEM), Boolean.TRUE)) {
                    if (StringsKt.equals("v2", this.storefrontUiType, true)) {
                        outRect.right = (int) WidgetUtil.INSTANCE.getWLeftRightMarginV2();
                        return;
                    }
                    if (companion.isV1Chrome(this.storefrontUiType)) {
                        RecyclerView.GU39Hcg adapter3 = parent.getAdapter();
                        int itemCount = adapter3 != null ? adapter3.getItemCount() : 0;
                        RecyclerView.GU39Hcg adapter4 = parent.getAdapter();
                        DiffItemAdapter diffItemAdapter2 = adapter4 instanceof DiffItemAdapter ? (DiffItemAdapter) adapter4 : null;
                        if (companion.shouldApplyV1GroupEndSpacing(childAdapterPosition, itemCount, companion.lastColumnItemCount(diffItemAdapter2 != null ? diffItemAdapter2.getItems() : null))) {
                            outRect.right = HomeRevampV3.INSTANCE.getLEFT_RIGHT_MARGIN_V3();
                        }
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void onDraw(Canvas c10, RecyclerView parent, RecyclerView.IMpOqqn state) {
            int i10;
            RecyclerView.GU39Hcg adapter;
            HashMap<Object, Object> stateMap;
            HashMap<Object, Object> stateMap2;
            HashMap<Object, Object> stateMap3;
            HashMap<Object, Object> stateMap4;
            List<Item> items;
            RecyclerView parent2 = parent;
            int i11 = 2;
            Intrinsics.checkNotNullParameter(c10, "c");
            Intrinsics.checkNotNullParameter(parent2, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childCount = parent2.getChildCount();
            int i12 = 0;
            while (i12 < childCount) {
                View childAt = parent2.getChildAt(i12);
                int childAdapterPosition = parent2.getChildAdapterPosition(childAt);
                if (childAdapterPosition == -1 || (adapter = parent2.getAdapter()) == null || adapter.getItemViewType(childAdapterPosition) != 0) {
                    i10 = i11;
                } else {
                    RecyclerView.GU39Hcg adapter2 = parent2.getAdapter();
                    DiffItemAdapter diffItemAdapter = adapter2 instanceof DiffItemAdapter ? (DiffItemAdapter) adapter2 : null;
                    Item item = (diffItemAdapter == null || (items = diffItemAdapter.getItems()) == null) ? null : items.get(childAdapterPosition);
                    Object obj = (item == null || (stateMap4 = item.getStateMap()) == null) ? null : stateMap4.get(SFConstants.COMBO_SUBVIEW_ITEM_INDEX);
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    LogUtils.d("onDraw", iIntValue + " for item " + (item != null ? item.getmName() : null));
                    Object obj2 = (item == null || (stateMap3 = item.getStateMap()) == null) ? null : stateMap3.get(SFConstants.COMBO_SUBVIEW);
                    net.one97.storefront.modal.sfcommon.View view = obj2 instanceof net.one97.storefront.modal.sfcommon.View ? (net.one97.storefront.modal.sfcommon.View) obj2 : null;
                    boolean z10 = iIntValue % i11 == 0;
                    Object obj3 = (item == null || (stateMap2 = item.getStateMap()) == null) ? null : stateMap2.get(SFConstants.GROUP_START_ITEM);
                    Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    Object obj4 = (item == null || (stateMap = item.getStateMap()) == null) ? null : stateMap.get(SFConstants.GROUP_END_ITEM);
                    Boolean bool2 = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                    boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                    float f10 = 0.0f;
                    float f11 = (z10 && zBooleanValue) ? this.cornerRadius : 0.0f;
                    float f12 = (z10 && zBooleanValue2) ? this.cornerRadius : 0.0f;
                    float f13 = (z10 || !zBooleanValue) ? 0.0f : this.cornerRadius;
                    if (!z10 && zBooleanValue2) {
                        f10 = this.cornerRadius;
                    }
                    MetaLayout metaLayout = view != null ? view.getmMetaLayout() : null;
                    Paint paint = this.borderPaint;
                    Companion companion = ComboCarouselVHNew.INSTANCE;
                    i10 = i11;
                    Context context = parent2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    paint.setColor(companion.nx2DividerColor(context, this.storefrontUiType, metaLayout != null ? metaLayout.getmBoundaryColor() : null, this.customAction));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    float[] fArr = new float[8];
                    fArr[0] = f11;
                    fArr[1] = f11;
                    fArr[i10] = f12;
                    fArr[3] = f12;
                    fArr[4] = f10;
                    fArr[5] = f10;
                    fArr[6] = f13;
                    fArr[7] = f13;
                    gradientDrawable.setCornerRadii(fArr);
                    Context context2 = childAt.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    gradientDrawable.setColor(companion.nx2CardBgColor(context2, this.storefrontUiType, metaLayout != null ? metaLayout.getBgColor() : null, this.customAction));
                    gradientDrawable.setStroke(this.borderWidth, this.borderPaint.getColor());
                    androidx.core.view.B7egvu.ax4dV(childAt, gradientDrawable);
                }
                i12++;
                parent2 = parent;
                i11 = i10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bb\u0018\u0000 \u00032\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselVHNew$ISfComboCarouselSubWidget;", "", "SfComboCarouselSubWidget", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ISfComboCarouselSubWidget {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int TYPE_COMBO_CAROUSEL_NX2 = 0;
        public static final int TYPE_COMBO_CAROUSEL_NX2_BUTTON = 3;
        public static final int TYPE_COMBO_CAROUSEL_NX2_PORTRAIT = 4;
        public static final int TYPE_COMBO_CAROUSEL_NX2_RECT = 1;
        public static final int TYPE_COMBO_CAROUSEL_NX2_RECT_V2 = 5;
        public static final int TYPE_COMBO_CAROUSEL_SQUARE = 2;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselVHNew$ISfComboCarouselSubWidget$Companion;", "", "<init>", "()V", "TYPE_COMBO_CAROUSEL_NX2", "", "TYPE_COMBO_CAROUSEL_NX2_RECT", "TYPE_COMBO_CAROUSEL_SQUARE", "TYPE_COMBO_CAROUSEL_NX2_BUTTON", "TYPE_COMBO_CAROUSEL_NX2_PORTRAIT", "TYPE_COMBO_CAROUSEL_NX2_RECT_V2", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int TYPE_COMBO_CAROUSEL_NX2 = 0;
            public static final int TYPE_COMBO_CAROUSEL_NX2_BUTTON = 3;
            public static final int TYPE_COMBO_CAROUSEL_NX2_PORTRAIT = 4;
            public static final int TYPE_COMBO_CAROUSEL_NX2_RECT = 1;
            public static final int TYPE_COMBO_CAROUSEL_NX2_RECT_V2 = 5;
            public static final int TYPE_COMBO_CAROUSEL_SQUARE = 2;

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Retention(RetentionPolicy.RUNTIME)
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselVHNew$ISfComboCarouselSubWidget$SfComboCarouselSubWidget;", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public @interface SfComboCarouselSubWidget {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0010\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bH\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u000bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f`\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselVHNew$ViewAdapterNew;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH$ComboItemVH;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "viewMap", "Ljava/util/HashMap;", "", "Landroid/view/View;", "Lkotlin/collections/HashMap;", "getViewMap", "()Ljava/util/HashMap;", "getItemCount", "getItemViewType", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewAdapterNew extends DiffItemAdapter<ComboCarouselChildVH.ComboItemVH> {
        public static final int $stable = 8;
        private final CustomAction customAction;
        private final IGAHandlerListener gaListener;
        private final HashMap<Integer, View> viewMap;

        public ViewAdapterNew(IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
            super(null, 1, null);
            this.gaListener = iGAHandlerListener;
            this.customAction = customAction;
            this.viewMap = new HashMap<>();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return getItems().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int position) {
            String parentType = getItems().get(position).getParentType();
            if (parentType == null) {
                return 2;
            }
            switch (parentType.hashCode()) {
                case -348075655:
                    return !parentType.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2) ? 2 : 5;
                case 411552256:
                    return !parentType.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2) ? 2 : 0;
                case 823913722:
                    return !parentType.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT) ? 2 : 4;
                case 1397826641:
                    return !parentType.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_BUTTON) ? 2 : 3;
                case 1651339668:
                    return !parentType.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT) ? 2 : 1;
                case 1880839740:
                    parentType.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE);
                    return 2;
                default:
                    return 2;
            }
        }

        public final HashMap<Integer, View> getViewMap() {
            return this.viewMap;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(ComboCarouselChildVH.ComboItemVH holder, final int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bindItem(getItems().get(position), getView(), position);
            this.viewMap.put(Integer.valueOf(position), holder.itemView);
            View view = this.viewMap.get(Integer.valueOf(position));
            if (view == null || this.viewMap.size() <= 1) {
                return;
            }
            androidx.core.view.B7egvu.iQPti(view, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewholder.ComboCarouselVHNew$ViewAdapterNew$onBindViewHolder$1$1
                @Override // androidx.core.view.MY3jR
                public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.fJF5ikJ(this.this$0.getViewMap().get(Integer.valueOf(position - 1)));
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public ComboCarouselChildVH.ComboItemVH onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Companion companion = ComboCarouselVHNew.INSTANCE;
            String str = companion.getViewTypeMap().get(Integer.valueOf(viewType));
            Intrinsics.checkNotNull(str);
            String str2 = str;
            Integer num = companion.getMAP().get(str2);
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            if (StringsKt.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_BUTTON, str2, false)) {
                androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, iIntValue);
                Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
                return new ComboCarouselChildVH.ComboButtonItemVH(viewBinding, this.gaListener, this.customAction, str2);
            }
            androidx.databinding.VI3TfJlk viewBinding2 = DataBindingUtils.getViewBinding(parent, iIntValue);
            Intrinsics.checkNotNullExpressionValue(viewBinding2, "getViewBinding(...)");
            return new ComboCarouselChildVH.ComboItemVH(viewBinding2, this.gaListener, this.customAction, str2);
        }
    }

    static {
        int i10 = R.layout.item_smart_grp_grid_combo;
        Pair pair = new Pair(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2, Integer.valueOf(i10));
        int i11 = R.layout.item_image_banner_rect_combo;
        Pair pair2 = new Pair(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT, Integer.valueOf(i11));
        int i12 = R.layout.item_image_banner_combo;
        MAP = MapsKt.mapOf(pair, pair2, new Pair(ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE, Integer.valueOf(i12)), new Pair(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_BUTTON, Integer.valueOf(i10)), new Pair(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, Integer.valueOf(i12)), new Pair(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2, Integer.valueOf(i11)));
        HashMap<Integer, String> map = new HashMap<>();
        map.put(0, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2);
        map.put(1, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT);
        map.put(2, ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE);
        map.put(3, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_BUTTON);
        map.put(4, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT);
        map.put(5, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2);
        viewTypeMap = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboCarouselVHNew(ItemBorderCardRootRvBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String storefrontUiType, boolean z10) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.binding = binding;
        this.customAction = customAction;
        this.storefrontUiType = storefrontUiType;
        this.isFooterNeeded = z10;
        if (z10) {
            binding.footerTv.setVisibility(0);
        }
        int itemLeftMargin = (int) WidgetUtil.INSTANCE.getItemLeftMargin();
        RecyclerView recyclerView = binding.accRvThinBanner;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(binding.getRoot().getContext(), 6, 0, false);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.AAnYcst() { // from class: net.one97.storefront.view.viewholder.ComboCarouselVHNew$1$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.AAnYcst
            public int getSpanSize(int position) {
                if (this.this$0.mView == null) {
                    return 1;
                }
                net.one97.storefront.modal.sfcommon.View view = this.this$0.mView;
                Intrinsics.checkNotNull(view);
                List<Item> items = view.getItems();
                Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                Item item = (Item) CollectionsKt.getOrNull(items, position);
                String parentType = item != null ? item.getParentType() : null;
                this.this$0.setupAccessibility();
                if (ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE.equals(parentType) || ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT.equals(parentType)) {
                    return 6;
                }
                return ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2.equals(parentType) ? 2 : 3;
            }
        });
        recyclerView.setLayoutManager(gridLayoutManager);
        RecyclerView recyclerView2 = binding.accRvThinBanner;
        Context context = binding.accRvThinBanner.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView2.addItemDecoration(new GroupedItemDecoration(context, storefrontUiType, itemLeftMargin, customAction));
        this.adapter = new ViewAdapterNew(iGAHandlerListener, customAction);
        SFUtils sFUtils = SFUtils.INSTANCE;
        RecyclerView accRvThinBanner = binding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        SFUtils.setScrollObserverForImpression$default(sFUtils, customAction, accRvThinBanner, null, null, 12, null);
        binding.accRvThinBanner.setAdapter(this.adapter);
        binding.accRvThinBanner.getLayoutParams().height = p497q7.LNd998w.osx7Pl0E(192);
        if (StringsKt.equals("v2", storefrontUiType, true)) {
            updateWidgetForV2AndDarkType(binding);
        } else if (INSTANCE.isV1Chrome(storefrontUiType)) {
            setupV1Chrome();
        }
    }

    @JvmStatic
    public static final void applyV1BannerPlaceholderMeta(Item item, String str, String str2, MetaDetails metaDetails, CustomAction customAction) {
        INSTANCE.applyV1BannerPlaceholderMeta(item, str, str2, metaDetails, customAction);
    }

    private final void applyV1CarouselRootSpacing(net.one97.storefront.modal.sfcommon.View view) {
        ConstraintLayout accClParent = this.binding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        ItemBorderCardRootRvBinding itemBorderCardRootRvBinding = this.binding;
        HomeRevampV3.applyComboCarouselRoot(accClParent, itemBorderCardRootRvBinding.accRvThinBanner, itemBorderCardRootRvBinding.viewName, this.customAction, view);
        this.binding.accRvThinBanner.setClipToOutline(false);
        this.binding.accClParent.setClipChildren(false);
        this.binding.accClParent.setClipToPadding(false);
    }

    private final void applyV1ViewAllRipple() {
        ItemBorderCardRootRvBinding itemBorderCardRootRvBinding = this.binding;
        LinearLayout linearLayout = itemBorderCardRootRvBinding.accTextRightContainer;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = itemBorderCardRootRvBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        linearLayout.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(12)), this.customAction));
    }

    @JvmStatic
    public static final Drawable bannerImagePlaceholder(Context context, Item item, CustomAction customAction, String str, String str2) {
        return INSTANCE.bannerImagePlaceholder(context, item, customAction, str, str2);
    }

    @JvmStatic
    public static final int bannerImagePlaceholderColor(Context context, CustomAction customAction, String str, String str2) {
        return INSTANCE.bannerImagePlaceholderColor(context, customAction, str, str2);
    }

    @JvmStatic
    public static final String bannerImagePlaceholderHex(Context context, CustomAction customAction, String str, String str2) {
        return INSTANCE.bannerImagePlaceholderHex(context, customAction, str, str2);
    }

    @JvmStatic
    public static final int bannerPicassoCornerRadiusDp(String str, String str2) {
        return INSTANCE.bannerPicassoCornerRadiusDp(str, str2);
    }

    private final void bindV1HeaderCta(net.one97.storefront.modal.sfcommon.View view) {
        ViewTab viewTab;
        this.binding.executePendingBindings();
        this.binding.subtitle.setVisibility(8);
        String label = null;
        String title = view != null ? view.getTitle() : null;
        if (title == null || title.length() == 0) {
            this.binding.view.setVisibility(8);
        }
        boolean zShouldShowV1HeaderCta = INSTANCE.shouldShowV1HeaderCta(view);
        this.binding.accTextRightContainer.setVisibility(zShouldShowV1HeaderCta ? 0 : 8);
        if (zShouldShowV1HeaderCta) {
            TextView textView = this.binding.rightTextView;
            if (view != null && (viewTab = view.getViewTab()) != null) {
                label = viewTab.getLabel();
            }
            textView.setText(label);
            TextView rightTextView = this.binding.rightTextView;
            Intrinsics.checkNotNullExpressionValue(rightTextView, "rightTextView");
            HomeRevampV3.bindInlineViewTabTextStyle(rightTextView, view, this.customAction, this.storefrontUiType);
            LinearLayout accTextRightContainer = this.binding.accTextRightContainer;
            Intrinsics.checkNotNullExpressionValue(accTextRightContainer, "accTextRightContainer");
            HomeRevampV3.bindInlineViewTabContainerStyle(accTextRightContainer, view, this.customAction, this.storefrontUiType);
            applyV1ViewAllRipple();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doBinding$lambda$6(net.one97.storefront.modal.sfcommon.View view, ComboCarouselVHNew comboCarouselVHNew) {
        HashMap<Object, Object> stateMap;
        Object obj;
        RecyclerView.VI3TfJlk layoutManager;
        if (view == null || (stateMap = view.getStateMap()) == null || (obj = stateMap.get("rv_state")) == null || (layoutManager = comboCarouselVHNew.binding.accRvThinBanner.getLayoutManager()) == null) {
            return;
        }
        layoutManager.onRestoreInstanceState((Parcelable) obj);
    }

    private final int[] getParsedColors(Context context, String[] bgGradint) {
        int length = bgGradint.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = SFSColorUtils.getParsedColor(bgGradint[i10], context);
        }
        return iArr;
    }

    @JvmStatic
    public static final int getSpanLookup(String str) {
        return INSTANCE.getSpanLookup(str);
    }

    @JvmStatic
    public static final boolean isV1Chrome(String str) {
        return INSTANCE.isV1Chrome(str);
    }

    @JvmStatic
    public static final int itemImageCornerRadiusDp(String str) {
        return INSTANCE.itemImageCornerRadiusDp(str);
    }

    @JvmStatic
    public static final int lastColumnItemCount(List<? extends Item> list) {
        return INSTANCE.lastColumnItemCount(list);
    }

    @JvmStatic
    public static final int nx2CardBgColor(Context context, String str, String str2, CustomAction customAction) {
        return INSTANCE.nx2CardBgColor(context, str, str2, customAction);
    }

    @JvmStatic
    public static final int nx2DividerColor(Context context, String str, String str2, CustomAction customAction) {
        return INSTANCE.nx2DividerColor(context, str, str2, customAction);
    }

    private final void setupV1Chrome() {
        this.binding.setCustomAction(this.customAction);
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        SFRobotoTextView viewName = this.binding.viewName;
        Intrinsics.checkNotNullExpressionValue(viewName, "viewName");
        homeRevampV3.setTitleStyle(viewName, this.customAction);
        androidx.core.view.B7egvu.rCZ0V(this.binding.viewName, true);
        this.binding.subtitle.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.binding.accTextRightContainer.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(homeRevampV3.getSPACE_TITLE_START());
        }
        this.binding.accTextRightContainer.setMinimumHeight(0);
        this.binding.accTextRightContainer.setMinimumWidth(0);
    }

    @JvmStatic
    public static final boolean shouldApplyV1GroupEndSpacing(int i10, int i11, int i12) {
        return INSTANCE.shouldApplyV1GroupEndSpacing(i10, i11, i12);
    }

    @JvmStatic
    public static final boolean shouldShowV1HeaderCta(net.one97.storefront.modal.sfcommon.View view) {
        return INSTANCE.shouldShowV1HeaderCta(view);
    }

    @JvmStatic
    public static final boolean shouldUseBannerDarkPlaceholder(String str, String str2) {
        return INSTANCE.shouldUseBannerDarkPlaceholder(str, str2);
    }

    @JvmStatic
    public static final int squareOrRectImageClipRadiusDp(String str, String str2) {
        return INSTANCE.squareOrRectImageClipRadiusDp(str, str2);
    }

    @JvmStatic
    public static final int stackedRectDecorationTopPx(String str) {
        return INSTANCE.stackedRectDecorationTopPx(str);
    }

    @JvmStatic
    public static final int stackedRectGapDp(String str) {
        return INSTANCE.stackedRectGapDp(str);
    }

    private final void updateWidgetForV2AndDarkType(final ItemBorderCardRootRvBinding binding) {
        ViewStub viewStubRjljd6i;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accClParent = binding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        float f10 = 2;
        widgetUtil.setWidgetContainerPadding(accClParent, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2() * f10, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2() * f10);
        binding.accRvThinBanner.setPadding((int) widgetUtil.getWLeftRightMarginV2(), binding.accRvThinBanner.getPaddingTop(), binding.accRvThinBanner.getPaddingRight(), binding.accRvThinBanner.getPaddingBottom());
        binding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.GMtmhHQ
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                ComboCarouselVHNew.updateWidgetForV2AndDarkType$lambda$3(binding, viewStub, view);
            }
        });
        androidx.databinding.Gyx10a headerViewStub = binding.headerViewStub;
        Intrinsics.checkNotNullExpressionValue(headerViewStub, "headerViewStub");
        if (headerViewStub.rjljd6i() == null || headerViewStub.zPJpxWz() || (viewStubRjljd6i = headerViewStub.rjljd6i()) == null) {
            return;
        }
        viewStubRjljd6i.inflate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWidgetForV2AndDarkType$lambda$3(ItemBorderCardRootRvBinding itemBorderCardRootRvBinding, ViewStub viewStub, View view) {
        ViewGroup.LayoutParams layoutParams = itemBorderCardRootRvBinding.view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams).zPJpxWz = viewStub.getId();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(final net.one97.storefront.modal.sfcommon.View view) {
        super.doBinding(view);
        if (view != null) {
            view.setParentPos(String.valueOf(getAbsoluteAdapterPosition() + 1));
        }
        this.binding.setView(view);
        this.binding.setHandler(this);
        this.binding.setCustomAction(this.customAction);
        this.mView = view;
        if (view != null) {
            DiffItemAdapter.updateItems$default(this.adapter, view.getItems(), view, null, 4, null);
            if (StringsKt.equals("v2", this.storefrontUiType, true)) {
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                Context context = this.binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ConstraintLayout accClParent = this.binding.accClParent;
                Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
                WidgetUtil.setBgAndRadiusV2$default(widgetUtil, view, context, accClParent, null, 8, null);
            } else if (INSTANCE.isV1Chrome(this.storefrontUiType)) {
                setupV1Chrome();
                bindV1HeaderCta(view);
                applyV1CarouselRootSpacing(view);
                ConstraintLayout accClParent2 = this.binding.accClParent;
                Intrinsics.checkNotNullExpressionValue(accClParent2, "accClParent");
                HomeRevampV3.applyComboCarouselRootChrome(accClParent2, view, this.customAction);
            }
        }
        this.binding.accRvThinBanner.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.ItX6BnZf
            @Override // java.lang.Runnable
            public final void run() {
                ComboCarouselVHNew.doBinding$lambda$6(view, this);
            }
        });
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder holder, net.one97.storefront.modal.sfcommon.View view) {
        HashMap<Object, Object> stateMap;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder, view);
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return;
        }
        RecyclerView.VI3TfJlk layoutManager = this.binding.accRvThinBanner.getLayoutManager();
        stateMap.put("rv_state", layoutManager != null ? layoutManager.onSaveInstanceState() : null);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void resetWidgetState() {
        if (this.adapter.getItemCount() > 0) {
            resetRecyclerViewState(this.binding.accRvThinBanner);
        }
    }

    public final void setupAccessibility() {
        RecyclerView recyclerView = this.binding.accRvThinBanner;
        recyclerView.setAccessibilityDelegateCompat(new androidx.recyclerview.widget.XR9Xco(recyclerView) { // from class: net.one97.storefront.view.viewholder.ComboCarouselVHNew.setupAccessibility.1
            @Override // androidx.recyclerview.widget.XR9Xco
            public androidx.core.view.MY3jR getItemDelegate() {
                return new androidx.recyclerview.widget.XR9Xco.MY3jR(this) { // from class: net.one97.storefront.view.viewholder.ComboCarouselVHNew$setupAccessibility$1$getItemDelegate$1
                    {
                        super(this);
                    }

                    @Override // androidx.recyclerview.widget.XR9Xco.MY3jR, androidx.core.view.MY3jR
                    public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        if (info.bsO5Vo() != null) {
                            info.sgCXktTD(null);
                        }
                    }
                };
            }

            @Override // androidx.recyclerview.widget.XR9Xco, androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                n61oxo9k.LksRT6.XbU7b xbU7bN84TFkA9 = info.n84TFkA9();
                if (xbU7bN84TFkA9 != null) {
                    info.aB0u11(n61oxo9k.LksRT6.XbU7b.zDWsfFRp(0, 0, xbU7bN84TFkA9.aXYSYCVY(), xbU7bN84TFkA9.eszJ2B0a()));
                }
            }
        });
    }
}
