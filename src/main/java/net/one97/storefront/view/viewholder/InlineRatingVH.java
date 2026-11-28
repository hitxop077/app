package net.one97.storefront.view.viewholder;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LytInlineRatingBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewholder.ui.theme.ThemeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.SFListener;
import net.one97.storefront.widgets.component.apprating.AppRatingV2ThemeHelper;
import net.one97.storefront.widgets.component.apprating.PaytmAppRatingWidget;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010\u001aJ\u000f\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010!J\u001f\u0010$\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b&\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lnet/one97/storefront/view/viewholder/InlineRatingVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/databinding/LytInlineRatingBinding;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/LytInlineRatingBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "resolveCornerRadiusDp", "(Lnet/one97/storefront/modal/sfcommon/View;)F", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "", GAUtil.EVENT, "", "handleItemEvent", "(Lnet/one97/storefront/modal/sfcommon/Item;ILjava/lang/String;Lnet/one97/storefront/modal/sfcommon/View;)V", "rating", "fireUserRatingSelectionEvent", "(Lnet/one97/storefront/modal/sfcommon/View;I)V", "redirectThreshold", "openInAppRatingPopup", "(Lnet/one97/storefront/modal/sfcommon/View;II)V", "scheduleInlineRatingWidgetRemoval", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "cancelPendingWidgetRemoval", "()V", "removeInlineRatingWidget", "resetInlineStarSelection", "openRatingBottomSheet", "(ILnet/one97/storefront/modal/sfcommon/View;)V", "doBinding", "Lnet/one97/storefront/databinding/LytInlineRatingBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "pendingRemovalRunnable", "Ljava/lang/Runnable;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "Landroidx/compose/runtime/AjKBk;", "inlineStarResetKey", "Landroidx/compose/runtime/AjKBk;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InlineRatingVH extends ClickableRVChildViewHolder {
    private static final float DEFAULT_CORNER_RADIUS_DP = 18.0f;
    private static final long INLINE_RATING_REMOVE_DELAY_MS = 1000;
    public static final int STAR_COUNT = 5;
    public static final int SUBTITLE_MAX_LINES = 1;
    private static final String TAG = "InlineRatingVH";
    public static final int TITLE_MAX_LINES = 1;
    public static final int TITLE_SUBTITLE_GAP_DP = 4;
    private final ComposeView composeView;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final androidx.compose.runtime.AjKBk inlineStarResetKey;
    private final Handler mainHandler;
    private Runnable pendingRemovalRunnable;
    private final LytInlineRatingBinding viewBinding;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineRatingVH(LytInlineRatingBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.mainHandler = new Handler(Looper.getMainLooper());
        ComposeView inlineRatingComposeView = viewBinding.inlineRatingComposeView;
        Intrinsics.checkNotNullExpressionValue(inlineRatingComposeView, "inlineRatingComposeView");
        this.composeView = inlineRatingComposeView;
        this.inlineStarResetKey = androidx.compose.runtime.ANdw3bYe.eszJ2B0a(0);
    }

    private final void cancelPendingWidgetRemoval() {
        Runnable runnable = this.pendingRemovalRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.pendingRemovalRunnable = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013  */
    private final void fireUserRatingSelectionEvent(View view, int rating) {
        String verticalName = view.getVerticalName();
        if (verticalName == null) {
            verticalName = "Paytm";
        } else {
            if (verticalName.length() <= 0) {
                verticalName = null;
            }
            if (verticalName == null) {
                verticalName = "Paytm";
            }
        }
        String str = verticalName;
        AppRatingUtils.fireUserRatingSelectionEvent$default(AppRatingUtils.INSTANCE, str, str, rating, null, view, null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleItemEvent(Item item, int position, String event, View view) {
        item.setGparentPos(view.getParentPos());
        HashMap map = new HashMap();
        map.put(SFConstants.WIDGET_BIND_POSITION, 0);
        setGAData(map);
        if (StringsKt.equals(SFConstants.GA, event, true)) {
            handleGAImpression(item, 0);
            return;
        }
        if (StringsKt.equals(SFConstants.CLICK, event, true)) {
            DeeplLinkHandler.INSTANCE.firePromotionCLick(item, position, this.gaListener, this.customAction);
            int i10 = position + 1;
            fireUserRatingSelectionEvent(view, i10);
            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
            int gTMInt = communicationListener != null ? communicationListener.getGTMInt(SFConstants.PLAY_STORE_REDIRECT_THRESHOLD, 5) : 5;
            if (InlineRatingVHKt.shouldOpenInAppRatingPopup(view, i10, gTMInt)) {
                openInAppRatingPopup(view, i10, gTMInt);
            } else {
                openRatingBottomSheet(i10, view);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    private final void openInAppRatingPopup(View view, int rating, int redirectThreshold) {
        String string;
        LogUtils.d(TAG, "Star tapped: " + rating + " — opening in-app rating popup");
        Activity hostActivity = CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction);
        if (hostActivity == null) {
            return;
        }
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        appRatingUtils.saveUserRating(rating, hostActivity);
        appRatingUtils.saveInlineRatingCooldownPref(hostActivity, rating, redirectThreshold);
        SFJsonObject propertiesMap = view.getPropertiesMap();
        if (propertiesMap == null || (string = propertiesMap.getString(SFGTMConstants.KEY_STORE_RATING_DEEPLINK)) == null) {
            string = RatingViewModel.DEFAULT_IN_APP_RATING_DEEPLINK;
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                string = RatingViewModel.DEFAULT_IN_APP_RATING_DEEPLINK;
            }
        }
        AppRatingUtils.fireRatingDeeplink$default(appRatingUtils, hostActivity, string, null, 4, null);
        String verticalName = view.getVerticalName();
        if (verticalName == null) {
            verticalName = "Paytm";
        } else {
            if (verticalName.length() <= 0) {
                verticalName = null;
            }
            if (verticalName == null) {
                verticalName = "Paytm";
            }
        }
        appRatingUtils.fireInAppRatingPopupCTAClickEvent(verticalName, verticalName, null, view);
        scheduleInlineRatingWidgetRemoval(view);
    }

    private final void openRatingBottomSheet(int rating, final View view) {
        LogUtils.d(TAG, "Star tapped: " + rating + " — opening rating-v2 bottom sheet");
        Activity hostActivity = CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction);
        FragmentActivity fragmentActivity = hostActivity instanceof FragmentActivity ? (FragmentActivity) hostActivity : null;
        if (fragmentActivity == null) {
            LogUtils.e(TAG, "openRatingBottomSheet: host activity unavailable");
            return;
        }
        final int absoluteAdapterPosition = getAbsoluteAdapterPosition();
        try {
            PaytmAppRatingWidget.INSTANCE.showFromInlineRating(fragmentActivity, view, rating, this.customAction, new Function1() { // from class: net.one97.storefront.view.viewholder.B7egvu
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InlineRatingVH.openRatingBottomSheet$lambda$9(this.njNibPNp, view, absoluteAdapterPosition, ((Boolean) obj).booleanValue());
                }
            });
        } catch (Exception e10) {
            LogUtils.e(TAG, "openRatingBottomSheet failed", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openRatingBottomSheet$lambda$9(InlineRatingVH inlineRatingVH, View view, int i10, boolean z10) {
        if (z10) {
            inlineRatingVH.removeInlineRatingWidget(view, i10);
        } else {
            inlineRatingVH.resetInlineStarSelection();
        }
        return Unit.INSTANCE;
    }

    private final void removeInlineRatingWidget(View view, int position) {
        SFListener sfListener;
        CustomAction customAction = this.customAction;
        if (customAction == null || (sfListener = customAction.getSfListener()) == null) {
            return;
        }
        sfListener.notifyModelRemovedWithModel(position, view);
    }

    public static /* synthetic */ void removeInlineRatingWidget$default(InlineRatingVH inlineRatingVH, View view, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = inlineRatingVH.getAbsoluteAdapterPosition();
        }
        inlineRatingVH.removeInlineRatingWidget(view, i10);
    }

    private final void resetInlineStarSelection() {
        androidx.compose.runtime.AjKBk ajKBk = this.inlineStarResetKey;
        ajKBk.dUI84(ajKBk.zDWsfFRp() + 1);
    }

    private final float resolveCornerRadiusDp(View view) {
        MetaLayout metaLayout = view.getmMetaLayout();
        return InlineRatingVHKt.resolveInlineRatingCornerRadiusDp$default(metaLayout != null ? metaLayout.getBorderRadius() : null, 0.0f, 2, null);
    }

    private final void scheduleInlineRatingWidgetRemoval(final View view) {
        cancelPendingWidgetRemoval();
        final int absoluteAdapterPosition = getAbsoluteAdapterPosition();
        Runnable runnable = new Runnable() { // from class: net.one97.storefront.view.viewholder.DrXCNOo9
            @Override // java.lang.Runnable
            public final void run() {
                InlineRatingVH.scheduleInlineRatingWidgetRemoval$lambda$6(this.njNibPNp, view, absoluteAdapterPosition);
            }
        };
        this.mainHandler.postDelayed(runnable, 1000L);
        this.pendingRemovalRunnable = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleInlineRatingWidgetRemoval$lambda$6(InlineRatingVH inlineRatingVH, View view, int i10) {
        inlineRatingVH.removeInlineRatingWidget(view, i10);
        inlineRatingVH.pendingRemovalRunnable = null;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(final View view) {
        cancelPendingWidgetRemoval();
        super.doBinding(view);
        if (view == null) {
            return;
        }
        List<Item> items = view.getItems();
        List<Item> list = items;
        if (list == null || list.isEmpty()) {
            LogUtils.e(TAG, "inline-rating: no items — skipping bind");
            this.composeView.setContent(ComposableSingletons$InlineRatingVHKt.INSTANCE.m2092getLambda1$storefront_release());
            this.itemView.setVisibility(8);
            return;
        }
        final Item item = (Item) CollectionsKt.firstOrNull((List) items);
        if (item == null) {
            LogUtils.e(TAG, "inline-rating: null first item — skipping bind");
            this.composeView.setContent(ComposableSingletons$InlineRatingVHKt.INSTANCE.m2093getLambda2$storefront_release());
            this.itemView.setVisibility(8);
            return;
        }
        String str = item.getmTitle();
        if (str == null) {
            str = "";
        }
        final String itemSubtitle = item.getItemSubtitle();
        if (itemSubtitle == null) {
            itemSubtitle = "";
        }
        Item.LayoutData layout = item.getLayout();
        MetaLayout metaLayout = view.getmMetaLayout();
        List listEmptyList = null;
        String titleTextColor = layout != null ? layout.getTitleTextColor() : null;
        String nameTextColor = layout != null ? layout.getNameTextColor() : null;
        String str2 = metaLayout != null ? metaLayout.getmBoundaryColor() : null;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.POSITIVE_STRONG_TEXT_COLOR, R.color.color_158939, titleTextColor, this.customAction), false, 4, null);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_282828, nameTextColor, this.customAction), false, 4, null);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        final int iResolveColor$default3 = SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.BORDER_TRANSPARENT, R.color.transparent, str2, this.customAction), false, 4, null);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        final int iResolveColor$default4 = SFPaletteUtility.resolveColor$default(context4, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.sf_white, null, this.customAction), false, 4, null);
        final float fResolveCornerRadiusDp = resolveCornerRadiusDp(view);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        int[] gradientColorArray = WidgetUtil.getGradientColorArray(view, context5);
        if (gradientColorArray != null) {
            listEmptyList = new ArrayList(gradientColorArray.length);
            for (int i10 : gradientColorArray) {
                listEmptyList.add(androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(i10)));
            }
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        AppRatingV2ThemeHelper appRatingV2ThemeHelper = AppRatingV2ThemeHelper.INSTANCE;
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        final int iEmptyStarDrawableRes = appRatingV2ThemeHelper.emptyStarDrawableRes(context6, this.customAction);
        ComposeView composeView = this.composeView;
        composeView.setViewCompositionStrategy(androidx.compose.ui.platform.A1EmNsWL.N1vNRFSd.aXYSYCVY);
        final List list2 = listEmptyList;
        final String str3 = str;
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(828940696, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.InlineRatingVH$doBinding$1$1

            /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.InlineRatingVH$doBinding$1$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
                final /* synthetic */ int $borderColor;
                final /* synthetic */ float $cornerRadiusDp;
                final /* synthetic */ int $emptyStarRes;
                final /* synthetic */ Item $firstItem;
                final /* synthetic */ List<androidx.compose.ui.graphics.ANa7XE> $gradientColors;
                final /* synthetic */ int $starResetKey;
                final /* synthetic */ String $subtitle;
                final /* synthetic */ int $subtitleColor;
                final /* synthetic */ int $surfaceBgColor;
                final /* synthetic */ String $title;
                final /* synthetic */ int $titleColor;
                final /* synthetic */ View $view;
                final /* synthetic */ InlineRatingVH this$0;

                public AnonymousClass1(int i10, Item item, String str, String str2, int i11, int i12, int i13, int i14, List<androidx.compose.ui.graphics.ANa7XE> list, View view, float f10, int i15, InlineRatingVH inlineRatingVH) {
                    this.$starResetKey = i10;
                    this.$firstItem = item;
                    this.$title = str;
                    this.$subtitle = str2;
                    this.$titleColor = i11;
                    this.$subtitleColor = i12;
                    this.$borderColor = i13;
                    this.$surfaceBgColor = i14;
                    this.$gradientColors = list;
                    this.$view = view;
                    this.$cornerRadiusDp = f10;
                    this.$emptyStarRes = i15;
                    this.this$0 = inlineRatingVH;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(InlineRatingVH inlineRatingVH, View view, Item item, int i10, String event) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(event, "event");
                    inlineRatingVH.handleItemEvent(item, i10, event, view);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                    invoke(sFMiYa, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:26:0x00c3  */
                /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    String str;
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1823145197, i10, -1, "net.one97.storefront.view.viewholder.InlineRatingVH.doBinding.<anonymous>.<anonymous>.<anonymous> (InlineRatingVH.kt:177)");
                    }
                    int i11 = this.$starResetKey;
                    Item item = this.$firstItem;
                    String str2 = this.$title;
                    String str3 = this.$subtitle;
                    long jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(this.$titleColor);
                    long jAXYSYCVY2 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(this.$subtitleColor);
                    long jAXYSYCVY3 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(this.$borderColor);
                    long jAXYSYCVY4 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(this.$surfaceBgColor);
                    List<androidx.compose.ui.graphics.ANa7XE> list = this.$gradientColors;
                    MetaLayout metaLayout = this.$view.getmMetaLayout();
                    String gradientAlignment = metaLayout != null ? metaLayout.getGradientAlignment() : null;
                    float f10 = this.$cornerRadiusDp;
                    int i12 = this.$emptyStarRes;
                    sFMiYa.rJCQt16(370300205);
                    boolean zANB31q = sFMiYa.aNB31q(this.this$0) | sFMiYa.aNB31q(this.$view);
                    final InlineRatingVH inlineRatingVH = this.this$0;
                    final View view = this.$view;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (!zANB31q) {
                        str = str3;
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        }
                        sFMiYa.uYRSwDm();
                        InlineRatingVHKt.m2103InlineRatingContenttxrcZTo(i11, item, str2, str, jAXYSYCVY, jAXYSYCVY2, jAXYSYCVY3, jAXYSYCVY4, list, gradientAlignment, f10, i12, (Function3) objSgXstV, sFMiYa, 0, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    str = str3;
                    objSgXstV = 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x009b: CONSTRUCTOR (r0v2 'objSgXstV' java.lang.Object) = 
                          (r2v11 'inlineRatingVH' net.one97.storefront.view.viewholder.InlineRatingVH A[DONT_INLINE])
                          (r3v4 'view' net.one97.storefront.modal.sfcommon.View A[DONT_INLINE])
                         A[MD:(net.one97.storefront.view.viewholder.InlineRatingVH, net.one97.storefront.modal.sfcommon.View):void (m)] (LINE:20) call: net.one97.storefront.view.viewholder.Db8eU7XV.<init>(net.one97.storefront.view.viewholder.InlineRatingVH, net.one97.storefront.modal.sfcommon.View):void type: CONSTRUCTOR in method: net.one97.storefront.view.viewholder.InlineRatingVH$doBinding$1$1.1.invoke(androidx.compose.runtime.SFMiYa, int):void, file: classes5.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: net.one97.storefront.view.viewholder.Db8eU7XV, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 19 more
                        */
                    /*
                        this = this;
                        r0 = r21
                        r1 = r22
                        r2 = r23
                        r3 = r2 & 3
                        r4 = 2
                        if (r3 != r4) goto L16
                        boolean r3 = r1.aXYSYCVY()
                        if (r3 != 0) goto L12
                        goto L16
                    L12:
                        r1.qLLw0g()
                        return
                    L16:
                        boolean r3 = androidx.compose.runtime.Gyx10a.d3penA()
                        if (r3 == 0) goto L25
                        r3 = -1
                        java.lang.String r4 = "net.one97.storefront.view.viewholder.InlineRatingVH.doBinding.<anonymous>.<anonymous>.<anonymous> (InlineRatingVH.kt:177)"
                        r5 = 1823145197(0x6caafced, float:1.6536944E27)
                        androidx.compose.runtime.Gyx10a.rrOpSI(r5, r2, r3, r4)
                    L25:
                        int r2 = r0.$starResetKey
                        r3 = r2
                        net.one97.storefront.modal.sfcommon.Item r2 = r0.$firstItem
                        r4 = r3
                        java.lang.String r3 = r0.$title
                        r5 = r4
                        java.lang.String r4 = r0.$subtitle
                        int r6 = r0.$titleColor
                        long r6 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(r6)
                        int r8 = r0.$subtitleColor
                        long r8 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(r8)
                        int r10 = r0.$borderColor
                        long r10 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(r10)
                        int r12 = r0.$surfaceBgColor
                        long r12 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(r12)
                        r14 = r5
                        r5 = r6
                        r7 = r8
                        r9 = r10
                        r11 = r12
                        java.util.List<androidx.compose.ui.graphics.ANa7XE> r13 = r0.$gradientColors
                        net.one97.storefront.modal.sfcommon.View r15 = r0.$view
                        net.one97.storefront.modal.sfcommon.MetaLayout r15 = r15.getmMetaLayout()
                        if (r15 == 0) goto L5e
                        java.lang.String r15 = r15.getGradientAlignment()
                    L5b:
                        r16 = r2
                        goto L60
                    L5e:
                        r15 = 0
                        goto L5b
                    L60:
                        float r2 = r0.$cornerRadiusDp
                        r17 = r2
                        int r2 = r0.$emptyStarRes
                        r18 = r2
                        r2 = 370300205(0x1612552d, float:1.1820663E-25)
                        r1.rJCQt16(r2)
                        net.one97.storefront.view.viewholder.InlineRatingVH r2 = r0.this$0
                        boolean r2 = r1.aNB31q(r2)
                        r23 = r2
                        net.one97.storefront.modal.sfcommon.View r2 = r0.$view
                        boolean r2 = r1.aNB31q(r2)
                        r2 = r23 | r2
                        r23 = r2
                        net.one97.storefront.view.viewholder.InlineRatingVH r2 = r0.this$0
                        r19 = r3
                        net.one97.storefront.modal.sfcommon.View r3 = r0.$view
                        java.lang.Object r0 = r1.sgXstV()
                        if (r23 != 0) goto L97
                        androidx.compose.runtime.SFMiYa$MY3jR r20 = androidx.compose.runtime.SFMiYa.eszJ2B0a
                        r23 = r4
                        java.lang.Object r4 = r20.eszJ2B0a()
                        if (r0 != r4) goto La1
                        goto L99
                    L97:
                        r23 = r4
                    L99:
                        net.one97.storefront.view.viewholder.Db8eU7XV r0 = new net.one97.storefront.view.viewholder.Db8eU7XV
                        r0.<init>(r2, r3)
                        r1.z3luKc(r0)
                    La1:
                        kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
                        r1.uYRSwDm()
                        r3 = r19
                        r19 = 0
                        r20 = 0
                        r4 = r23
                        r2 = r16
                        r16 = r18
                        r18 = r1
                        r1 = r14
                        r14 = r15
                        r15 = r17
                        r17 = r0
                        net.one97.storefront.view.viewholder.InlineRatingVHKt.m2103InlineRatingContenttxrcZTo(r1, r2, r3, r4, r5, r7, r9, r11, r13, r14, r15, r16, r17, r18, r19, r20)
                        boolean r0 = androidx.compose.runtime.Gyx10a.d3penA()
                        if (r0 == 0) goto Lc6
                        androidx.compose.runtime.Gyx10a.m7KrVcu()
                    Lc6:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.viewholder.InlineRatingVH$doBinding$1$1.AnonymousClass1.invoke(androidx.compose.runtime.SFMiYa, int):void");
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                invoke(sFMiYa, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
                if ((i11 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(828940696, i11, -1, "net.one97.storefront.view.viewholder.InlineRatingVH.doBinding.<anonymous>.<anonymous> (InlineRatingVH.kt:175)");
                }
                ThemeKt.AndroidmodulestorefrontTheme(false, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1823145197, true, new AnonymousClass1(this.this$0.inlineStarResetKey.zDWsfFRp(), item, str3, itemSubtitle, iResolveColor$default, iResolveColor$default2, iResolveColor$default3, iResolveColor$default4, list2, view, fResolveCornerRadiusDp, iEmptyStarDrawableRes, this.this$0), sFMiYa, 54), sFMiYa, 384, 3);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }));
        this.itemView.setVisibility(0);
    }
}
