package net.one97.storefront.view.viewholder;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LytJourneyV2RootBinding;
import net.one97.storefront.databinding.LytJwActiveItemBinding;
import net.one97.storefront.databinding.LytJwInactiveItemBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ITimerListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.Accessibility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.JWTimerModel;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFHandler;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.DiffItemAdapter;
import net.one97.storefront.view.util.TimerUtils;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\b\u0007\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0002YZB#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0010H\u0002JS\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020%H\u0002J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020,H\u0002J\u0018\u0010-\u001a\u00020\u00102\u0006\u0010+\u001a\u00020,2\u0006\u0010.\u001a\u00020%H\u0002J \u0010/\u001a\u00020\u00102\u0006\u0010+\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u0010.\u001a\u00020%H\u0002J\u0010\u00102\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u00103\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00104\u001a\u00020,H\u0002J\u0010\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020,H\u0002J\u0012\u00107\u001a\u0004\u0018\u0001082\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u00109\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010:\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010;\u001a\u00020\u0010H\u0002J\b\u0010<\u001a\u00020\u0010H\u0002J\u001a\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u00020?2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010@\u001a\u00020\u00102\u0006\u0010>\u001a\u00020?2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010A\u001a\u00020\u0010H\u0016J\n\u0010B\u001a\u0004\u0018\u00010CH\u0016J\f\u0010D\u001a\u00020%*\u00020,H\u0002J\u0014\u0010E\u001a\u00020\u0010*\u00020,2\u0006\u0010F\u001a\u00020%H\u0002J\f\u0010G\u001a\u00020\u0010*\u00020HH\u0002J\f\u0010I\u001a\u00020\u0010*\u00020HH\u0002J\u0014\u0010J\u001a\u00020\u0010*\u00020,2\u0006\u0010K\u001a\u00020LH\u0002J\f\u0010M\u001a\u00020L*\u00020,H\u0002J\f\u0010N\u001a\u00020L*\u00020,H\u0002J\f\u0010O\u001a\u00020%*\u00020\u0018H\u0002J\f\u0010P\u001a\u00020%*\u00020\u0018H\u0002J\f\u0010Q\u001a\u00020%*\u00020\u0018H\u0002J\u001a\u0010R\u001a\u00020\u00102\b\u00104\u001a\u0004\u0018\u00010,2\b\u0010S\u001a\u0004\u0018\u00010\u0018J\u0012\u0010T\u001a\u0002012\b\u0010S\u001a\u0004\u0018\u00010\u0018H\u0002J\u001a\u0010U\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010\u00182\b\u0010V\u001a\u0004\u0018\u00010,J\u001c\u0010W\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010\u00182\b\u0010V\u001a\u0004\u0018\u00010,H\u0002J\u001c\u0010X\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010V\u001a\u0004\u0018\u00010,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lnet/one97/storefront/view/viewholder/JourneyWidgetV2;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/listeners/ITimerListener;", "binding", "Lnet/one97/storefront/databinding/LytJourneyV2RootBinding;", "mGAListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "mCustomAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LytJourneyV2RootBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getMGAListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getMCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setupVHForHomeRevampV3", "", "updateWidgetForV2AndDarkType", "clRoot", "Landroidx/constraintlayout/widget/ConstraintLayout;", "sfHandler", "Lnet/one97/storefront/utils/SFHandler;", "doBinding", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "renderItems", "handleAccessibility", "setBackground", "viewGroup", "Landroid/view/ViewGroup;", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "", "color", "", "bgColor", "verticalName", "showCTA", "", "customAction", "(Landroid/view/ViewGroup;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/one97/storefront/widgets/callback/CustomAction;)V", "renderCTA", "showCta", "renderSimpleItem", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "startTimerForItem", "forMultiItem", "initTimer", "timerKey", "", "renderStateItems", "handlePromotionalImpressionForMultiItem", "jwCtaItem", "handlePromotionalImpressionForSingleItem", "singleItem", "computeTimerModel", "Lnet/one97/storefront/modal/sfcommon/JWTimerModel;", "startShimmer", "stopShimmer", "showShimmerView", "hideShimmerView", "onViewDetachedFromWindow", "holder", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "onViewAttachedToWindow", "onTick", "getView", "Landroid/app/Activity;", "isTimerModelMade", "setTimerModelMade", "flag", "show", "Landroid/view/View;", "hide", "setToggleTime", PaytmDbTables$EventLogColumns.COLUMN_TIME, "", "getToggleTime", "getToggleIntervalMillis", "shimmerShown", "isAwaitingVerticalItems", "isConfigFailed", "handleJWCTADeepLink", "sfView", "getItemPosForMultiItems", "handleJWRVClick", "ctaItem", "handleCustomClickImpression", "handleJWMultipleViewDeepLink", "Companion", "JWItemAdapter", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JourneyWidgetV2 extends ClickableRVChildViewHolder implements ITimerListener {
    private static final long AUTOSCROLL_TIME_THRESOLD = 100;
    private static final int DEFAULT_TIMER_DELAY = 5;
    public static final int ITEM_SIZE_FOR_SIMPLE_VIEW = 1;
    public static final String KEY_BG_IMAGE = "bg_image";
    public static final String KEY_BG_IMAGE_LARGE = "bg_image_large";
    public static final String KEY_COMPLETE_COLOR = "complete_color";
    public static final String KEY_CURRENT_COLOR = "active_color_gradient";
    public static final String KEY_CURRENT_ITEM_INDEX = "curr_item_index";
    public static final String KEY_DARK_MODE_ENABLED = "dark_mode_enabled";
    public static final String KEY_INACTIVE_COLOR = "inactive_color";
    public static final String KEY_RIPPLE_IMAGE = "ripple_image";
    public static final String KEY_SHOW_CTA = "show_cta";
    public static final String KEY_TIMER_TEXT = "timer_text";
    public static final int MESSAGE_KEY_TIMER = 456;
    public static final int MESSAGE_KEY_TIMER_WITH_DELAY = 123;
    private static final long ONE_SECOND_IN_MS = 1000;
    private final LytJourneyV2RootBinding binding;
    private final CustomAction mCustomAction;
    private final IGAHandlerListener mGAListener;
    private SFHandler sfHandler;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = Reflection.getOrCreateKotlinClass(JourneyWidgetV2.class).getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0007J3\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0002\u0010$J.\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010\u00072\b\u0010+\u001a\u0004\u0018\u00010,H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$Companion;", "", "<init>", "()V", "ITEM_SIZE_FOR_SIMPLE_VIEW", "", RkpDetection.RKP_TAG, "", "getTAG", "()Ljava/lang/String;", "MESSAGE_KEY_TIMER_WITH_DELAY", "MESSAGE_KEY_TIMER", "DEFAULT_TIMER_DELAY", "ONE_SECOND_IN_MS", "", "KEY_CURRENT_COLOR", "KEY_INACTIVE_COLOR", "KEY_COMPLETE_COLOR", "KEY_RIPPLE_IMAGE", "KEY_SHOW_CTA", "KEY_BG_IMAGE", "KEY_BG_IMAGE_LARGE", "KEY_DARK_MODE_ENABLED", "KEY_TIMER_TEXT", "KEY_CURRENT_ITEM_INDEX", "AUTOSCROLL_TIME_THRESOLD", "logMsg", "", "msg", "bindExpiryText", "textView", "Landroid/widget/TextView;", "itemSubtitle", "expiryTime", "timerModel", "Lnet/one97/storefront/modal/sfcommon/JWTimerModel;", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/Long;Lnet/one97/storefront/modal/sfcommon/JWTimerModel;)V", "setGradientBackground", SFConstants.VIEW, "Landroid/view/View;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "propertyKey", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void bindExpiryText(TextView textView, String itemSubtitle, Long expiryTime, JWTimerModel timerModel) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
        }

        public final String getTAG() {
            return JourneyWidgetV2.TAG;
        }

        public final void logMsg(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtils.d(getTAG(), msg);
        }

        @JvmStatic
        public final void setGradientBackground(View view, Item item, String propertyKey, CustomAction customAction) {
            Object obj;
            String string;
            Intrinsics.checkNotNullParameter(view, "view");
            if (propertyKey == null || item == null) {
                return;
            }
            SFJsonObject viewPropertiesMap = item.getViewPropertiesMap();
            String str = "";
            if (viewPropertiesMap == null || !viewPropertiesMap.containsKey((Object) propertyKey)) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackgroundColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.color_BEF2DC, "", customAction), false, 4, null));
                return;
            }
            SFJsonObject viewPropertiesMap2 = item.getViewPropertiesMap();
            if (viewPropertiesMap2 == null || (obj = viewPropertiesMap2.get((Object) propertyKey)) == null) {
                return;
            }
            if (obj instanceof List) {
                List mutableList = CollectionsKt.toMutableList((Collection) obj);
                if (!mutableList.isEmpty() && mutableList.size() < 2) {
                    mutableList.add(((List) obj).get(0));
                }
                ArrayList<String> arrayList = new ArrayList();
                for (Object obj2 : mutableList) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                for (String str3 : arrayList) {
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    arrayList2.add(Integer.valueOf(SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.color_BEF2DC, str3, customAction), false, 4, null)));
                }
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, CollectionsKt.toIntArray(arrayList2)));
                return;
            }
            if (!(obj instanceof String)) {
                Context context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                view.setBackgroundColor(SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.color_BEF2DC, "", customAction), false, 4, null));
                return;
            }
            List<String> mutableList2 = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) obj, new String[]{","}, false, 0, 6, (Object) null));
            if (mutableList2.size() <= 1) {
                Context context4 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                SFPalette.BG bg2 = SFPalette.BG.VIEW_BG_COLOR;
                int i10 = R.color.color_BEF2DC;
                String str4 = (String) CollectionsKt.getOrNull(mutableList2, 0);
                if (str4 != null && (string = StringsKt.trim((CharSequence) str4).toString()) != null) {
                    str = string;
                }
                view.setBackgroundColor(SFPaletteUtility.resolveColor$default(context4, SFPaletteUtility.createSfBgColor(bg2, i10, str, customAction), false, 4, null));
                return;
            }
            ArrayList<String> arrayList3 = new ArrayList();
            for (String str5 : mutableList2) {
                if (str5 != null) {
                    arrayList3.add(str5);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (String str6 : arrayList3) {
                Context context5 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                arrayList4.add(Integer.valueOf(SFPaletteUtility.resolveColor$default(context5, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.color_BEF2DC, str6, customAction), false, 4, null)));
            }
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, CollectionsKt.toIntArray(arrayList4)));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0003 !\"B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ,\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J \u0010\u0017\u001a\u00020\u000f2\u000e\u0010\u0018\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J \u0010\u001a\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\u000bH\u0016J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter$BaseJWVH;", "Lnet/one97/storefront/view/viewholder/JourneyWidgetV2;", "mGAListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "mCustomAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/view/viewholder/JourneyWidgetV2;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "ITEM_TYPE_ACTIVE", "", "ITEM_TYPE_INACTIVE", "currItemIndex", "updateItems", "", "newItems", "", "Lnet/one97/storefront/modal/sfcommon/Item;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "runnable", "Ljava/lang/Runnable;", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemCount", "getItemViewType", "BaseJWVH", "InactiveJWItemVH", "ActiveJWItemVH", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class JWItemAdapter extends DiffItemAdapter<BaseJWVH> {
        private final int ITEM_TYPE_ACTIVE;
        private final int ITEM_TYPE_INACTIVE;
        private int currItemIndex;
        private final CustomAction mCustomAction;
        private final IGAHandlerListener mGAListener;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\n0\u0001R\u00060\u0002R\u00020\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter$ActiveJWItemVH;", "Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter$BaseJWVH;", "Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter;", "Lnet/one97/storefront/view/viewholder/JourneyWidgetV2;", "Lnet/one97/storefront/databinding/LytJwActiveItemBinding;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "mCustomAction", "<init>", "(Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter;Lnet/one97/storefront/databinding/LytJwActiveItemBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/sfbaseviews/SFBaseImageView;", "getChildVHImageView", "()Lnet/one97/storefront/sfbaseviews/SFBaseImageView;", "Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "", "isLastItem", "", "updateBindingVariables", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/modal/sfcommon/Item;IZ)V", "Lnet/one97/storefront/databinding/LytJwActiveItemBinding;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public final class ActiveJWItemVH extends BaseJWVH {
            private final LytJwActiveItemBinding binding;
            final /* synthetic */ JWItemAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ActiveJWItemVH(JWItemAdapter jWItemAdapter, LytJwActiveItemBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
                super(jWItemAdapter, binding, iGAHandlerListener, customAction);
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.this$0 = jWItemAdapter;
                this.binding = binding;
            }

            @Override // net.one97.storefront.view.viewholder.JourneyWidgetV2.JWItemAdapter.BaseJWVH
            public void updateBindingVariables(androidx.databinding.VI3TfJlk binding, Item item, int position, boolean isLastItem) {
                Intrinsics.checkNotNullParameter(binding, "binding");
                Intrinsics.checkNotNullParameter(item, "item");
                super.updateBindingVariables(binding, item, position, isLastItem);
                LytJwActiveItemBinding lytJwActiveItemBinding = binding instanceof LytJwActiveItemBinding ? (LytJwActiveItemBinding) binding : null;
                if (lytJwActiveItemBinding != null) {
                    lytJwActiveItemBinding.setIsLastItem(Boolean.valueOf(isLastItem));
                    SFJsonObject viewPropertiesMap = item.getViewPropertiesMap();
                    lytJwActiveItemBinding.setRippleImage(viewPropertiesMap != null ? viewPropertiesMap.getString(JourneyWidgetV2.KEY_RIPPLE_IMAGE) : null);
                }
            }

            @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
            public SFBaseImageView getChildVHImageView() {
                SFBaseImageView imgIcon = this.binding.imgIcon;
                Intrinsics.checkNotNullExpressionValue(imgIcon, "imgIcon");
                return imgIcon;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b¦\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter$BaseJWVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Landroidx/databinding/VI3TfJlk;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "mCustomAction", "<init>", "(Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter;Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroid/widget/ImageView;", "imageView", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "isActive", "", "setRoundedBackground", "(Landroid/widget/ImageView;Lnet/one97/storefront/modal/sfcommon/Item;Z)V", "", "position", "isLastItem", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;IZ)V", "updateBindingVariables", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/modal/sfcommon/Item;IZ)V", "Landroidx/databinding/VI3TfJlk;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public abstract class BaseJWVH extends ClickableRVChildViewHolder {
            private final androidx.databinding.VI3TfJlk binding;
            final /* synthetic */ JWItemAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BaseJWVH(JWItemAdapter jWItemAdapter, androidx.databinding.VI3TfJlk binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
                super(binding, iGAHandlerListener, customAction);
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.this$0 = jWItemAdapter;
                this.binding = binding;
            }

            private final void setRoundedBackground(ImageView imageView, Item item, boolean isActive) {
                String string;
                int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(2);
                Integer numValueOf = null;
                String string2 = null;
                numValueOf = null;
                if (isActive) {
                    SFJsonObject viewPropertiesMap = item.getViewPropertiesMap();
                    Object obj = viewPropertiesMap != null ? viewPropertiesMap.get(JourneyWidgetV2.KEY_CURRENT_COLOR) : null;
                    if (obj instanceof List) {
                        Object objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) obj);
                        if (objLastOrNull != null) {
                            string2 = objLastOrNull.toString();
                        }
                    } else {
                        string2 = obj instanceof String ? (String) CollectionsKt.lastOrNull(StringsKt.split$default((CharSequence) obj, new String[]{","}, false, 0, 6, (Object) null)) : "";
                    }
                    numValueOf = Integer.valueOf(resolveColorInVH(SFPalette.BG.ITEM_BG_COLOR, string2, R.color.transparent));
                } else {
                    SFJsonObject viewPropertiesMap2 = item.getViewPropertiesMap();
                    if (viewPropertiesMap2 != null && (string = viewPropertiesMap2.getString(JourneyWidgetV2.KEY_INACTIVE_COLOR)) != null) {
                        numValueOf = Integer.valueOf(resolveColorInVH(SFPalette.BG.ITEM_BG_COLOR, string, R.color.transparent));
                    }
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : p497q7.SFMiYa.QR_KEY_BLACK;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(0);
                gradientDrawable.setStroke(iOsx7Pl0E, iIntValue);
                imageView.setClipToOutline(true);
                imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: net.one97.storefront.view.viewholder.JourneyWidgetV2$JWItemAdapter$BaseJWVH$setRoundedBackground$1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View p10, Outline outline) {
                        int iMin = Math.min(p10 != null ? p10.getWidth() : 0, p10 != null ? p10.getHeight() : 0);
                        if (outline != null) {
                            outline.setOval(0, 0, iMin, iMin);
                        }
                    }
                });
                imageView.setForeground(gradientDrawable);
            }

            public void bindItem(Item item, int position, boolean isLastItem) {
                Intrinsics.checkNotNullParameter(item, "item");
                updateBindingVariables(this.binding, item, position, isLastItem);
                this.binding.executePendingBindings();
                ImageView childVHImageView = getChildVHImageView();
                Intrinsics.checkNotNullExpressionValue(childVHImageView, "getChildVHImageView(...)");
                setRoundedBackground(childVHImageView, item, getItemViewType() == this.this$0.ITEM_TYPE_ACTIVE);
            }

            public void updateBindingVariables(androidx.databinding.VI3TfJlk binding, Item item, int position, boolean isLastItem) {
                Intrinsics.checkNotNullParameter(binding, "binding");
                Intrinsics.checkNotNullParameter(item, "item");
                binding.setVariable(BR.item, item);
                binding.setVariable(BR.view, this.this$0.getView());
                binding.setVariable(BR.position, Integer.valueOf(position));
                binding.setVariable(BR.handler, JourneyWidgetV2.this);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\n0\u0001R\u00060\u0002R\u00020\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter$InactiveJWItemVH;", "Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter$BaseJWVH;", "Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter;", "Lnet/one97/storefront/view/viewholder/JourneyWidgetV2;", "Lnet/one97/storefront/databinding/LytJwInactiveItemBinding;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "mCustomAction", "<init>", "(Lnet/one97/storefront/view/viewholder/JourneyWidgetV2$JWItemAdapter;Lnet/one97/storefront/databinding/LytJwInactiveItemBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/sfbaseviews/SFBaseImageView;", "getChildVHImageView", "()Lnet/one97/storefront/sfbaseviews/SFBaseImageView;", "Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "", "isLastItem", "", "updateBindingVariables", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/modal/sfcommon/Item;IZ)V", "Lnet/one97/storefront/databinding/LytJwInactiveItemBinding;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public final class InactiveJWItemVH extends BaseJWVH {
            private final LytJwInactiveItemBinding binding;
            final /* synthetic */ JWItemAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InactiveJWItemVH(JWItemAdapter jWItemAdapter, LytJwInactiveItemBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
                super(jWItemAdapter, binding, iGAHandlerListener, customAction);
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.this$0 = jWItemAdapter;
                this.binding = binding;
            }

            @Override // net.one97.storefront.view.viewholder.JourneyWidgetV2.JWItemAdapter.BaseJWVH
            public void updateBindingVariables(androidx.databinding.VI3TfJlk binding, Item item, int position, boolean isLastItem) {
                Intrinsics.checkNotNullParameter(binding, "binding");
                Intrinsics.checkNotNullParameter(item, "item");
                super.updateBindingVariables(binding, item, position, isLastItem);
                LytJwInactiveItemBinding lytJwInactiveItemBinding = binding instanceof LytJwInactiveItemBinding ? (LytJwInactiveItemBinding) binding : null;
                if (lytJwInactiveItemBinding != null) {
                    JWItemAdapter jWItemAdapter = this.this$0;
                    lytJwInactiveItemBinding.setIsComplete(Boolean.valueOf(jWItemAdapter.currItemIndex != -1 && position > jWItemAdapter.currItemIndex));
                    lytJwInactiveItemBinding.setIsFirstItem(Boolean.valueOf(position == jWItemAdapter.getItems().size() - 1 || position == jWItemAdapter.currItemIndex - 1));
                }
            }

            @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
            public SFBaseImageView getChildVHImageView() {
                SFBaseImageView imgIcon = this.binding.imgIcon;
                Intrinsics.checkNotNullExpressionValue(imgIcon, "imgIcon");
                return imgIcon;
            }
        }

        public JWItemAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
            super(null, 1, null);
            this.mGAListener = iGAHandlerListener;
            this.mCustomAction = customAction;
            this.ITEM_TYPE_ACTIVE = 1;
            this.currItemIndex = -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void updateItems$lambda$2(Runnable runnable, JWItemAdapter jWItemAdapter, net.one97.storefront.modal.sfcommon.View view) {
            Object objM429constructorimpl;
            HashMap<Object, Object> stateMap;
            Object obj;
            String string;
            try {
                Result.Companion companion = Result.INSTANCE;
                jWItemAdapter.currItemIndex = (view == null || (stateMap = view.getStateMap()) == null || (obj = stateMap.get(JourneyWidgetV2.KEY_CURRENT_ITEM_INDEX)) == null || (string = obj.toString()) == null) ? -1 : Integer.parseInt(string);
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                jWItemAdapter.currItemIndex = -1;
            }
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return getItems().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int position) {
            Item item = (Item) CollectionsKt.getOrNull(getItems(), position);
            if (item != null) {
                return "current".equals(item.getTag()) ? this.ITEM_TYPE_ACTIVE : this.ITEM_TYPE_INACTIVE;
            }
            return super.getItemViewType(position);
        }

        @Override // net.one97.storefront.view.adapter.DiffItemAdapter
        public void updateItems(List<? extends Item> newItems, final net.one97.storefront.modal.sfcommon.View view, final Runnable runnable) {
            super.updateItems(newItems, view, new Runnable() { // from class: net.one97.storefront.view.viewholder.PNhZ1c
                @Override // java.lang.Runnable
                public final void run() {
                    JourneyWidgetV2.JWItemAdapter.updateItems$lambda$2(runnable, this, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(BaseJWVH holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Item item = (Item) CollectionsKt.getOrNull(getItems(), position);
            if (item != null) {
                holder.bindItem(item, position, position == 0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public BaseJWVH onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (this.ITEM_TYPE_ACTIVE == viewType) {
                LytJwActiveItemBinding lytJwActiveItemBindingInflate = LytJwActiveItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(lytJwActiveItemBindingInflate, "inflate(...)");
                return new ActiveJWItemVH(this, lytJwActiveItemBindingInflate, this.mGAListener, this.mCustomAction);
            }
            LytJwInactiveItemBinding lytJwInactiveItemBindingInflate = LytJwInactiveItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(lytJwInactiveItemBindingInflate, "inflate(...)");
            return new InactiveJWItemVH(this, lytJwInactiveItemBindingInflate, this.mGAListener, this.mCustomAction);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JourneyWidgetV2(LytJourneyV2RootBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.mGAListener = iGAHandlerListener;
        this.mCustomAction = customAction;
        if (Intrinsics.areEqual("v2", getStorefrontUIType())) {
            ConstraintLayout clRoot = binding.clRoot;
            Intrinsics.checkNotNullExpressionValue(clRoot, "clRoot");
            updateWidgetForV2AndDarkType(clRoot);
        }
        binding.rvItems.setLayoutManager(new LinearLayoutManager(binding.getRoot().getContext(), 0, true));
        binding.rvItems.setAdapter(new JWItemAdapter(iGAHandlerListener, customAction));
        binding.setVariable(BR.handler, this);
        setupVHForHomeRevampV3();
    }

    @JvmStatic
    public static final void bindExpiryText(TextView textView, String str, Long l10, JWTimerModel jWTimerModel) {
        INSTANCE.bindExpiryText(textView, str, l10, jWTimerModel);
    }

    private final JWTimerModel computeTimerModel(Item item) {
        SFJsonObject viewPropertiesMap = item.getViewPropertiesMap();
        String string = viewPropertiesMap != null ? viewPropertiesMap.getString(KEY_TIMER_TEXT) : null;
        String string2 = item.getCustomProperties().getString(p497q7.SFMiYa.DATE_FORMAT);
        if (string2 == null) {
            string2 = "";
        }
        boolean zAXYSYCVY = p497q7.IJQvNt.aXYSYCVY(item.getmExpiryDate());
        long timeDifference = TimerUtils.INSTANCE.getTimeDifference(item.getmExpiryDate());
        if (zAXYSYCVY) {
            return null;
        }
        if (timeDifference <= 0) {
            if (string == null) {
                string = "";
            }
            return new JWTimerModel(string, 0L, string2);
        }
        if (string == null) {
            string = "";
        }
        return new JWTimerModel(string, timeDifference, string2);
    }

    private final int getItemPosForMultiItems(net.one97.storefront.modal.sfcommon.View sfView) {
        List<Item> items;
        int i10 = 0;
        if (sfView == null || (items = sfView.getItems()) == null) {
            return 0;
        }
        Iterator<Item> it2 = items.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(it2.next().getTag(), "current")) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private final long getToggleIntervalMillis(Item item) {
        SFJsonObject viewPropertiesMap = item.getViewPropertiesMap();
        return ((long) (viewPropertiesMap != null ? viewPropertiesMap.getIntOrDefault("timer_start_delay", 5) : 5)) * 1000;
    }

    private final long getToggleTime(Item item) {
        Object obj = item.getStateMap().get(SFConstants.TOGGLE_TIME);
        Long l10 = obj instanceof Long ? (Long) obj : null;
        if (l10 != null) {
            return l10.longValue();
        }
        return 0L;
    }

    private final void handleAccessibility() {
        String title;
        Accessibility accessibility;
        String accessibilityLabel;
        Accessibility accessibility2;
        ItemCTA cta;
        String accessibilityLabel2;
        Accessibility accessibility3;
        Accessibility accessibility4;
        Accessibility accessibility5;
        Accessibility accessibility6;
        String accessibilityLabel3 = null;
        if (this.binding.getItem() != null) {
            LytJourneyV2RootBinding lytJourneyV2RootBinding = this.binding;
            ConstraintLayout constraintLayout = lytJourneyV2RootBinding.clRoot;
            Item item = lytJourneyV2RootBinding.getItem();
            String accessibilityLabel4 = (item == null || (accessibility6 = item.getAccessibility()) == null) ? null : accessibility6.getAccessibilityLabel();
            if (accessibilityLabel4 == null || accessibilityLabel4.length() == 0) {
                accessibilityLabel3 = ((Object) this.binding.tvTitle.getText()) + " button";
            } else {
                Item item2 = this.binding.getItem();
                if (item2 != null && (accessibility5 = item2.getAccessibility()) != null) {
                    accessibilityLabel3 = accessibility5.getAccessibilityLabel();
                }
            }
            constraintLayout.setContentDescription(accessibilityLabel3);
            return;
        }
        net.one97.storefront.modal.sfcommon.View view = this.binding.getView();
        String accessibilityLabel5 = (view == null || (accessibility4 = view.getAccessibility()) == null) ? null : accessibility4.getAccessibilityLabel();
        final String string = "";
        if (accessibilityLabel5 == null || accessibilityLabel5.length() == 0) {
            LytJourneyV2RootBinding lytJourneyV2RootBinding2 = this.binding;
            ConstraintLayout constraintLayout2 = lytJourneyV2RootBinding2.clRoot;
            net.one97.storefront.modal.sfcommon.View view2 = lytJourneyV2RootBinding2.getView();
            constraintLayout2.setContentDescription(view2 != null ? view2.getTitle() : null);
        } else {
            LytJourneyV2RootBinding lytJourneyV2RootBinding3 = this.binding;
            ConstraintLayout constraintLayout3 = lytJourneyV2RootBinding3.clRoot;
            net.one97.storefront.modal.sfcommon.View view3 = lytJourneyV2RootBinding3.getView();
            if (view3 == null || (accessibility3 = view3.getAccessibility()) == null || (accessibilityLabel2 = accessibility3.getAccessibilityLabel()) == null) {
                accessibilityLabel2 = "";
            }
            constraintLayout3.setContentDescription(accessibilityLabel2);
        }
        Item item3 = this.binding.getItem2();
        LytJourneyV2RootBinding lytJourneyV2RootBinding4 = this.binding;
        View view4 = lytJourneyV2RootBinding4.ctaView;
        Item item4 = lytJourneyV2RootBinding4.getItem2();
        if (item4 == null || (cta = item4.getCta()) == null || (title = cta.getTitle()) == null) {
            title = "";
        }
        view4.setContentDescription(title);
        if (item3 != null && (accessibility2 = item3.getAccessibility()) != null) {
            accessibilityLabel3 = accessibility2.getAccessibilityLabel();
        }
        if (accessibilityLabel3 == null || accessibilityLabel3.length() == 0) {
            string = this.binding.getRoot().getContext().getString(R.string.sf_journey_check_status_fallback);
        } else if (item3 != null && (accessibility = item3.getAccessibility()) != null && (accessibilityLabel = accessibility.getAccessibilityLabel()) != null) {
            string = accessibilityLabel;
        }
        Intrinsics.checkNotNull(string);
        androidx.core.view.B7egvu.iQPti(this.binding.dummyRvMock, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewholder.JourneyWidgetV2.handleAccessibility.1
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.rjljd6i);
                info.u4hrVG5i(true);
                info.pv6OM(string);
            }
        });
    }

    private final void handleCustomClickImpression(net.one97.storefront.modal.sfcommon.View sfView, Item ctaItem) {
        String verticalName;
        String gaKey;
        Object id2;
        String str;
        int i10;
        String str2;
        List<Item> list;
        List<Item> items;
        List listReversed;
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        String str3 = "";
        if (sfView == null || (verticalName = sfView.getVerticalName()) == null) {
            verticalName = "";
        }
        map.put("vertical_name", verticalName);
        if (sfView == null || (gaKey = sfView.getGaKey()) == null) {
            gaKey = "";
        }
        map.put("screenName", gaKey);
        map.put("event_action", "jw-progress-clicked");
        if (sfView == null || (id2 = sfView.getId()) == null) {
            id2 = "";
        }
        map.put("view_id", id2);
        if (ctaItem == null || (str = ctaItem.getmId()) == null) {
            str = "";
        }
        map.put("item_id", str);
        int size = 0;
        if (sfView != null && (items = sfView.getItems()) != null && (listReversed = CollectionsKt.reversed(items)) != null) {
            Iterator it2 = listReversed.iterator();
            i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                } else if (Intrinsics.areEqual(((Item) it2.next()).getTag(), "current")) {
                    break;
                } else {
                    i10++;
                }
            }
        } else {
            i10 = 0;
        }
        if (sfView != null && (list = sfView.mItems) != null) {
            size = list.size();
        }
        map.put("item_pos", Integer.valueOf(size - i10));
        map.put(GAUtil.ITEM_COUNT, Integer.valueOf(size));
        if (ctaItem != null && (str2 = ctaItem.getmSource()) != null) {
            str3 = str2;
        }
        map.put("event_label", str3);
        map.put("is_dark", Boolean.valueOf(CustomActionHelper.INSTANCE.isDarkModeEnabled(this.mCustomAction)));
        Context context = SFArtifact.getInstance().getContext();
        if (context != null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
        }
    }

    private final void handleJWMultipleViewDeepLink(net.one97.storefront.modal.sfcommon.View view, Item ctaItem) {
        if (view != null) {
            Item item = new Item();
            item.setmUrl(view.getSeourl());
            item.setmName(view.getTitle());
            item.setUrlType(view.getUrlType());
            item.setmId(view.getId().toString());
            item.setParentType(view.getType());
            item.setAddedtoGA(Boolean.TRUE);
            item.setGaData(getGAData());
            item.setStorefrontUiType(view.getStorefrontUiType());
            item.setmSource(ctaItem != null ? ctaItem.getmSource() : null);
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), getmCustomAction()), item);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleJWRVClick$lambda$20(JourneyWidgetV2 journeyWidgetV2) {
        journeyWidgetV2.binding.rvItems.setAlpha(1.0f);
    }

    private final void handlePromotionalImpressionForMultiItem(net.one97.storefront.modal.sfcommon.View view, Item jwCtaItem) {
        handleGAImpression(jwCtaItem, getItemPosForMultiItems(view));
    }

    private final void handlePromotionalImpressionForSingleItem(Item singleItem) {
        handleGAImpression(singleItem, 0);
    }

    private final void hide(View view) {
        if (view.getVisibility() != 8) {
            view.setVisibility(8);
        }
    }

    private final void hideShimmerView() {
        INSTANCE.logMsg("Shimmer view is hidden");
        ShimmerFrameLayout shimmerFrameLayout = this.binding.shimmerView;
        shimmerFrameLayout.mTWLV();
        Intrinsics.checkNotNull(shimmerFrameLayout);
        hide(shimmerFrameLayout);
    }

    private final void initTimer(Item item, int timerKey, boolean forMultiItem) {
        this.binding.setTimerModel(computeTimerModel(item));
        JWTimerModel timerModel = this.binding.getTimerModel();
        Companion companion = INSTANCE;
        companion.logMsg("TimerModel computed with key " + timerKey + " " + timerModel);
        if (timerModel == null) {
            if (forMultiItem && p497q7.IJQvNt.aXYSYCVY(item.getItemSubtitle())) {
                net.one97.storefront.modal.sfcommon.View view = this.binding.getView();
                item.setItemSubtitle(view != null ? view.getSubtitle() : null);
                return;
            }
            return;
        }
        if (timerModel.getExpiryTime() > 0) {
            SFHandler sFHandler = this.sfHandler;
            if (sFHandler != null) {
                if (sFHandler != null) {
                    sFHandler.stopHandler();
                }
                companion.logMsg("Stopped previous handler " + this.sfHandler);
            }
            SFHandler sFHandler2 = new SFHandler(this, 1000L, timerKey);
            this.sfHandler = sFHandler2;
            companion.logMsg("Scheduled handler for 1000ms callback " + sFHandler2);
        }
    }

    private final boolean isAwaitingVerticalItems(net.one97.storefront.modal.sfcommon.View view) {
        if (view.getExternalState() != net.one97.storefront.modal.sfcommon.View.ExternalProcessingState.STARTED) {
            return false;
        }
        List<Item> items = view.getItems();
        if (items == null) {
            items = CollectionsKt.emptyList();
        }
        List<Item> list = items;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Item item : list) {
                if (item != null && item.isVerticalResolved()) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean isConfigFailed(net.one97.storefront.modal.sfcommon.View view) {
        return view.getStateMap().get(SFConstants.CONFIG_RESPONSE_STATUS) == SFAsyncDataSourceManager.Status.FAILURE;
    }

    private final boolean isTimerModelMade(Item item) {
        return Intrinsics.areEqual(item.getStateMap().get(SFConstants.TIMER_MODEL), Boolean.TRUE);
    }

    private final void renderCTA(boolean showCta) {
        Item.LayoutData layout;
        Item.LayoutData layout2;
        if (!showCta) {
            Group grpCta = this.binding.grpCta;
            Intrinsics.checkNotNullExpressionValue(grpCta, "grpCta");
            hide(grpCta);
            return;
        }
        Group grpCta2 = this.binding.grpCta;
        Intrinsics.checkNotNullExpressionValue(grpCta2, "grpCta");
        show(grpCta2);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        TextView txvCta = this.binding.txvCta;
        Intrinsics.checkNotNullExpressionValue(txvCta, "txvCta");
        companion.setCustomFont(txvCta, getContext(), SFConstants.INTER_MEDIUM);
        Item item2 = this.binding.getItem2();
        String bgColor = (item2 == null || (layout2 = item2.getLayout()) == null) ? null : layout2.getBgColor();
        Item item3 = this.binding.getItem2();
        String borderColor = (item3 == null || (layout = item3.getLayout()) == null) ? null : layout.getBorderColor();
        Drawable background = this.binding.ctaView.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(HomeRevampV3.getWidgetCornerRadius(getmCustomAction(), p497q7.LNd998w.osx7Pl0E(16)));
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        View ctaView = this.binding.ctaView;
        Intrinsics.checkNotNullExpressionValue(ctaView, "ctaView");
        SFPalette.BG bg2 = SFPalette.BG.CTA_PRIMARY_STRONG;
        int i10 = R.color.transparent;
        widgetUtil.updateContainerBackground(ctaView, SFPaletteUtility.createSfBgColor(bg2, i10, bgColor, getmCustomAction()), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.CTA_BORDER_COLOR, i10, borderColor, getmCustomAction()), (Integer) 1);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    private final void renderItems(net.one97.storefront.modal.sfcommon.View view) {
        boolean z10;
        String str;
        MetaLayout metaLayout;
        String[] mBgGradient;
        boolean z11 = view.getPropertiesMap().getBoolean(KEY_SHOW_CTA);
        boolean z12 = view.getPropertiesMap().getBoolean(KEY_DARK_MODE_ENABLED);
        List<Item> items = view.getItems();
        if ((items != null ? items.size() : 0) > 1) {
            renderStateItems(view);
        } else {
            List<Item> items2 = view.getItems();
            if (items2 != null && items2.size() == 1) {
                List<Item> items3 = view.getItems();
                Item item = items3 != null ? items3.get(0) : null;
                if (item != null) {
                    renderSimpleItem(item);
                    z10 = false;
                }
                if (z10) {
                    str = KEY_BG_IMAGE_LARGE;
                } else {
                    str = KEY_BG_IMAGE;
                }
                ConstraintLayout clRoot = this.binding.clRoot;
                Intrinsics.checkNotNullExpressionValue(clRoot, "clRoot");
                String string = view.getPropertiesMap().getString(str);
                metaLayout = view.getmMetaLayout();
                if (metaLayout != null) {
                    mBgGradient = metaLayout.getMBgGradient();
                } else {
                    mBgGradient = null;
                }
                MetaLayout metaLayout2 = view.getmMetaLayout();
                String bgColor = metaLayout2 != null ? metaLayout2.getBgColor() : null;
                String verticalName = view.getVerticalName();
                Intrinsics.checkNotNullExpressionValue(verticalName, "getVerticalName(...)");
                setBackground(clRoot, string, mBgGradient, bgColor, verticalName, z10, getmCustomAction());
                renderCTA(z10);
                handleAccessibility();
                this.binding.setDarkModeEnabled(Boolean.valueOf(z12));
                this.binding.executePendingBindings();
            }
            INSTANCE.logMsg("No items found in view so cannot render data " + view.getStateMap() + " " + view.isCacheResponse());
            removeViewHolder(view);
        }
        z10 = z11;
        if (z10) {
            str = KEY_BG_IMAGE_LARGE;
        } else {
            str = KEY_BG_IMAGE;
        }
        ConstraintLayout clRoot2 = this.binding.clRoot;
        Intrinsics.checkNotNullExpressionValue(clRoot2, "clRoot");
        String string2 = view.getPropertiesMap().getString(str);
        metaLayout = view.getmMetaLayout();
        if (metaLayout != null) {
            mBgGradient = metaLayout.getMBgGradient();
        } else {
            mBgGradient = null;
        }
        MetaLayout metaLayout3 = view.getmMetaLayout();
        if (metaLayout3 != null) {
        }
        String verticalName2 = view.getVerticalName();
        Intrinsics.checkNotNullExpressionValue(verticalName2, "getVerticalName(...)");
        setBackground(clRoot2, string2, mBgGradient, bgColor, verticalName2, z10, getmCustomAction());
        renderCTA(z10);
        handleAccessibility();
        this.binding.setDarkModeEnabled(Boolean.valueOf(z12));
        this.binding.executePendingBindings();
    }

    private final void renderSimpleItem(Item item) {
        String itemSubtitle;
        Group grpMultiItem = this.binding.grpMultiItem;
        Intrinsics.checkNotNullExpressionValue(grpMultiItem, "grpMultiItem");
        hide(grpMultiItem);
        Group grpSingleItem = this.binding.grpSingleItem;
        Intrinsics.checkNotNullExpressionValue(grpSingleItem, "grpSingleItem");
        show(grpSingleItem);
        View ctaView = this.binding.ctaView;
        Intrinsics.checkNotNullExpressionValue(ctaView, "ctaView");
        hide(ctaView);
        this.binding.setItem(item);
        this.binding.setItem2(null);
        this.binding.setTimerModel(null);
        this.binding.executePendingBindings();
        setToggleTime(item, System.currentTimeMillis());
        startTimerForItem(item, false);
        handlePromotionalImpressionForSingleItem(item);
        LytJourneyV2RootBinding lytJourneyV2RootBinding = this.binding;
        TextView textView = lytJourneyV2RootBinding.tvSubtitle;
        Item item2 = lytJourneyV2RootBinding.getItem();
        if (item2 == null || (itemSubtitle = item2.getItemSubtitle()) == null) {
            itemSubtitle = "";
        }
        textView.setText(itemSubtitle);
    }

    private final void renderStateItems(net.one97.storefront.modal.sfcommon.View view) {
        String itemSubtitle;
        String itemSubtitle2;
        Group grpMultiItem = this.binding.grpMultiItem;
        Intrinsics.checkNotNullExpressionValue(grpMultiItem, "grpMultiItem");
        show(grpMultiItem);
        Group grpSingleItem = this.binding.grpSingleItem;
        Intrinsics.checkNotNullExpressionValue(grpSingleItem, "grpSingleItem");
        hide(grpSingleItem);
        List<Item> items = view.getItems();
        List<? extends Item> listReversed = items != null ? CollectionsKt.reversed(items) : null;
        final int i10 = 0;
        if (listReversed != null) {
            Iterator<? extends Item> it2 = listReversed.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                } else if (Intrinsics.areEqual(it2.next().getTag(), "current")) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        RecyclerView recyclerView = this.binding.rvItems;
        view.getStateMap().put(KEY_CURRENT_ITEM_INDEX, Integer.valueOf(i10));
        RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
        JWItemAdapter jWItemAdapter = adapter instanceof JWItemAdapter ? (JWItemAdapter) adapter : null;
        if (jWItemAdapter != null) {
            jWItemAdapter.updateItems(listReversed, view, new Runnable() { // from class: net.one97.storefront.view.viewholder.FtRxP0tp
                @Override // java.lang.Runnable
                public final void run() {
                    JourneyWidgetV2.renderStateItems$lambda$14$lambda$13(this.njNibPNp, i10);
                }
            });
        }
        Item item = listReversed != null ? (Item) CollectionsKt.getOrNull(listReversed, i10) : null;
        boolean z10 = view.getPropertiesMap().getBoolean(KEY_SHOW_CTA);
        if (item != null) {
            boolean zAXYSYCVY = p497q7.IJQvNt.aXYSYCVY(item.getmExpiryDate());
            INSTANCE.logMsg("Current item subtitle = " + item.getItemSubtitle());
            String str = "";
            if (zAXYSYCVY || !z10) {
                itemSubtitle = item.getItemSubtitle();
                if (itemSubtitle == null) {
                    itemSubtitle = view.getSubtitle();
                }
            } else {
                itemSubtitle = item.getItemSubtitle();
                if (itemSubtitle == null) {
                    itemSubtitle = "";
                }
            }
            item.setItemSubtitle(itemSubtitle);
            this.binding.setItem(null);
            this.binding.setItem2(item);
            this.binding.setView(view);
            this.binding.executePendingBindings();
            setTimerModelMade(item, z10);
            setToggleTime(item, System.currentTimeMillis());
            startTimerForItem(item, true);
            handlePromotionalImpressionForMultiItem(view, item);
            LytJourneyV2RootBinding lytJourneyV2RootBinding = this.binding;
            TextView textView = lytJourneyV2RootBinding.tvSubtitle2;
            Item item2 = lytJourneyV2RootBinding.getItem2();
            if (item2 != null && (itemSubtitle2 = item2.getItemSubtitle()) != null) {
                str = itemSubtitle2;
            }
            textView.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderStateItems$lambda$14$lambda$13(final JourneyWidgetV2 journeyWidgetV2, final int i10) {
        journeyWidgetV2.binding.rvItems.postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.IJQvNt
            @Override // java.lang.Runnable
            public final void run() {
                JourneyWidgetV2.renderStateItems$lambda$14$lambda$13$lambda$12(this.njNibPNp, i10);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderStateItems$lambda$14$lambda$13$lambda$12(JourneyWidgetV2 journeyWidgetV2, int i10) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            journeyWidgetV2.binding.rvItems.scrollToPosition(i10);
            INSTANCE.logMsg("Scrolled to position " + i10);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            INSTANCE.logMsg("Exception while scrolling to position " + i10);
        }
    }

    private final void setBackground(ViewGroup viewGroup, String imageUrl, String[] color, String bgColor, String verticalName, boolean showCTA, CustomAction customAction) {
        if (imageUrl != null && imageUrl.length() != 0) {
            Context context = viewGroup.getContext();
            MetaDetails metaDetails = new MetaDetails("");
            metaDetails.setDarkModeEnabled(CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction));
            Unit unit = Unit.INSTANCE;
            ImageUtility.loadBackgroundImageAsync(viewGroup, context, imageUrl, verticalName, metaDetails);
            return;
        }
        if (color != null && color.length >= 2) {
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
            ArrayList arrayList = new ArrayList(color.length);
            for (String str : color) {
                Context context2 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                arrayList.add(Integer.valueOf(SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.transparent, str, customAction), false, 4, null)));
            }
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt.toIntArray(arrayList));
            gradientDrawable.setCornerRadius(HomeRevampV3.getWidgetCornerRadius(getmCustomAction(), p497q7.LNd998w.osx7Pl0E(8)));
            viewGroup.setBackground(gradientDrawable);
            return;
        }
        if (p497q7.IJQvNt.aXYSYCVY(bgColor)) {
            viewGroup.setBackground(null);
            return;
        }
        GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.LEFT_RIGHT;
        Context context3 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        SFPalette.BG bg2 = SFPalette.BG.VIEW_BG_COLOR;
        int i10 = R.color.transparent;
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBgColor(bg2, i10, bgColor, customAction), false, 4, null);
        Context context4 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation2, new int[]{iResolveColor$default, SFPaletteUtility.resolveColor$default(context4, SFPaletteUtility.createSfBgColor(bg2, i10, bgColor, customAction), false, 4, null)});
        gradientDrawable2.setCornerRadius(HomeRevampV3.getWidgetCornerRadius(getmCustomAction(), p497q7.LNd998w.osx7Pl0E(8)));
        viewGroup.setBackground(gradientDrawable2);
    }

    @JvmStatic
    public static final void setGradientBackground(View view, Item item, String str, CustomAction customAction) {
        INSTANCE.setGradientBackground(view, item, str, customAction);
    }

    private final void setTimerModelMade(Item item, boolean z10) {
        HashMap<Object, Object> stateMap = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(SFConstants.TIMER_MODEL, Boolean.valueOf(z10));
    }

    private final void setToggleTime(Item item, long j10) {
        HashMap<Object, Object> stateMap = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(SFConstants.TOGGLE_TIME, Long.valueOf(j10));
    }

    private final boolean shimmerShown(net.one97.storefront.modal.sfcommon.View view) {
        return Intrinsics.areEqual(view.getStateMap().get(SFConstants.SHOW_SHIMMER), Boolean.TRUE);
    }

    private final void show(View view) {
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    private final void showShimmerView() {
        INSTANCE.logMsg("Shimmer view is shown");
        ShimmerFrameLayout shimmerFrameLayout = this.binding.shimmerView;
        Intrinsics.checkNotNull(shimmerFrameLayout);
        show(shimmerFrameLayout);
        shimmerFrameLayout.yxejkub();
    }

    private final void startTimerForItem(final Item item, final boolean forMultiItem) {
        long intOrDefault;
        boolean z10 = forMultiItem || "activated".equals(item.getTag()) || "inactive".equals(item.getTag());
        INSTANCE.logMsg("Timer needed " + z10 + " multi item = " + forMultiItem + " tag = " + item.getTag());
        if (!z10) {
            SFHandler sFHandler = this.sfHandler;
            if (sFHandler != null) {
                sFHandler.stopHandler();
                return;
            }
            return;
        }
        Handler mainThreadHandler = getMainThreadHandler();
        Runnable runnable = new Runnable() { // from class: net.one97.storefront.view.viewholder.D4KLUvX
            @Override // java.lang.Runnable
            public final void run() {
                JourneyWidgetV2.startTimerForItem$lambda$8(this.njNibPNp, item, forMultiItem);
            }
        };
        if (isTimerModelMade(item)) {
            intOrDefault = 0;
        } else {
            SFJsonObject viewPropertiesMap = item.getViewPropertiesMap();
            intOrDefault = ((long) (viewPropertiesMap != null ? viewPropertiesMap.getIntOrDefault("timer_start_delay", 5) : 5)) * 1000;
        }
        mainThreadHandler.postDelayed(runnable, intOrDefault);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTimerForItem$lambda$8(JourneyWidgetV2 journeyWidgetV2, Item item, boolean z10) {
        journeyWidgetV2.setTimerModelMade(item, true);
        journeyWidgetV2.initTimer(item, 123, z10);
    }

    private final void updateWidgetForV2AndDarkType(ConstraintLayout clRoot) {
        ViewGroup.LayoutParams layoutParams = clRoot.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(MathKt.roundToInt(widgetUtil.getWLeftRightMarginV2()), MathKt.roundToInt(widgetUtil.getWTopBottomMarginV2()), MathKt.roundToInt(widgetUtil.getWLeftRightMarginV2()), MathKt.roundToInt(widgetUtil.getWTopBottomMarginV2()));
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        super.doBinding(view);
        if (view != null) {
            boolean z10 = view.getExternalConfig() != null;
            if (z10 && isAwaitingVerticalItems(view)) {
                INSTANCE.logMsg("Awaiting vertical items, showing shimmer " + view.getStateMap());
                showShimmerView();
                return;
            }
            if (shimmerShown(view) && z10) {
                return;
            }
            if (!isConfigFailed(view) || !z10) {
                renderItems(view);
                return;
            }
            if (!isConfigFailed(view)) {
                INSTANCE.logMsg("Lost in space " + view.getStateMap());
                return;
            }
            Companion companion = INSTANCE;
            companion.logMsg("Deleting VH " + view.getStateMap());
            companion.logMsg("view.item = " + view.getItems() + " view.cache = " + view.isCacheResponse());
            removeViewHolder(view);
        }
    }

    public final CustomAction getMCustomAction() {
        return this.mCustomAction;
    }

    public final IGAHandlerListener getMGAListener() {
        return this.mGAListener;
    }

    @Override // net.one97.storefront.listeners.ITimerListener
    public Activity getView() {
        return CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), getmCustomAction());
    }

    public final void handleJWCTADeepLink(Item jwCtaItem, net.one97.storefront.modal.sfcommon.View sfView) {
        if (jwCtaItem == null || jwCtaItem.getCta() == null) {
            return;
        }
        jwCtaItem.setmUrl(jwCtaItem.getCta().getUrl());
        String urlType = jwCtaItem.getCta().getUrlType();
        if (urlType == null) {
            urlType = jwCtaItem.getUrlType();
        }
        jwCtaItem.setUrlType(urlType);
        int itemPosForMultiItems = getItemPosForMultiItems(sfView);
        jwCtaItem.setPosition(itemPosForMultiItems);
        DeeplLinkHandler.INSTANCE.handleDeepLink(jwCtaItem, itemPosForMultiItems, this.mGAListener, jwCtaItem.getGaData(), CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), getmCustomAction()), getmCustomAction());
    }

    public final void handleJWRVClick(net.one97.storefront.modal.sfcommon.View sfView, Item ctaItem) {
        this.binding.rvItems.setAlpha(0.3f);
        handleJWMultipleViewDeepLink(sfView, ctaItem);
        handleCustomClickImpression(sfView, ctaItem);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.KpPYc30
            @Override // java.lang.Runnable
            public final void run() {
                JourneyWidgetV2.handleJWRVClick$lambda$20(this.njNibPNp);
            }
        }, 200L);
    }

    @Override // net.one97.storefront.listeners.ITimerListener
    public void onTick() {
        JWTimerModel timerModel = this.binding.getTimerModel();
        TextView tvSubtitle2 = this.binding.tvSubtitle2;
        Intrinsics.checkNotNullExpressionValue(tvSubtitle2, "tvSubtitle2");
        Item item2 = this.binding.getItem2();
        Group grpSingleItem = this.binding.grpSingleItem;
        Intrinsics.checkNotNullExpressionValue(grpSingleItem, "grpSingleItem");
        if (grpSingleItem.getVisibility() == 0) {
            LytJourneyV2RootBinding lytJourneyV2RootBinding = this.binding;
            TextView textView = lytJourneyV2RootBinding.tvSubtitle;
            item2 = lytJourneyV2RootBinding.getItem();
            tvSubtitle2 = textView;
        }
        if (item2 != null) {
            boolean z10 = ((System.currentTimeMillis() - getToggleTime(item2)) / getToggleIntervalMillis(item2)) % ((long) 2) == 1;
            JWTimerModel timerModel2 = this.binding.getTimerModel();
            if (timerModel2 != null) {
                timerModel2.decrementExpiryTime();
            }
            if (z10) {
                String preText = timerModel != null ? timerModel.getPreText() : null;
                tvSubtitle2.setText(preText + " " + TimerUtils.INSTANCE.getDynamicTimeInFormat(timerModel != null ? timerModel.getExpiryTime() : 0L));
            } else {
                String itemSubtitle = item2.getItemSubtitle();
                if (itemSubtitle == null) {
                    itemSubtitle = "";
                }
                tvSubtitle2.setText(itemSubtitle);
            }
        }
        this.binding.executePendingBindings();
        Companion companion = INSTANCE;
        JWTimerModel timerModel3 = this.binding.getTimerModel();
        Long lValueOf = timerModel3 != null ? Long.valueOf(timerModel3.getExpiryTime()) : null;
        companion.logMsg("Timer ticked " + lValueOf + " " + ((Object) tvSubtitle2.getText()));
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(SFBaseViewHolder holder, net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder, view);
        SFHandler sFHandler = this.sfHandler;
        if (sFHandler != null) {
            sFHandler.restartHandler();
        }
        INSTANCE.logMsg("Timer restarted on view attached");
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder holder, net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder, view);
        SFHandler sFHandler = this.sfHandler;
        if (sFHandler != null) {
            sFHandler.stopHandler();
        }
        INSTANCE.logMsg("Timer stopped Due to de-attach");
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        LytJourneyV2RootBinding lytJourneyV2RootBinding = this.binding;
        View view = lytJourneyV2RootBinding.shimmerBg;
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(lytJourneyV2RootBinding.getRoot().getContext(), R.drawable.sf_jw_shimmer_bg_v3);
        if (drawableOsx7Pl0E != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawableOsx7Pl0E.setTint(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR, R.color.color_D8E7F7, null, getmCustomAction()), false, 4, null));
        }
        view.setBackground(drawableOsx7Pl0E);
        ShimmerFrameLayout shimmerFrameLayout = this.binding.shimmerView;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        shimmerFrameLayout.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR, R.color.color_EBF2FB, null, getmCustomAction()), false, 4, null)));
        ViewGroup.LayoutParams layoutParams = this.binding.tvSubtitle2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, p497q7.LNd998w.osx7Pl0E(16));
        this.binding.tvTitle.setTextSize(1, 16.0f);
        this.binding.tvSubtitle.setTextSize(1, 12.0f);
        this.binding.tvTitle2.setTextSize(1, 16.0f);
        this.binding.tvSubtitle2.setTextSize(1, 10.0f);
        this.binding.txvCta.setTextSize(1, 10.0f);
        this.binding.txvBtnCta.setTextSize(1, 12.0f);
        ConstraintLayout constraintLayout = this.binding.clRoot;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context3 = constraintLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        constraintLayout.setForeground(widgetUtil.setCustomForeground(context3, Integer.valueOf(HomeRevampV3.getWIDGET_CORNER_RADIUS()), getmCustomAction()));
        LytJourneyV2RootBinding lytJourneyV2RootBinding2 = this.binding;
        TextView textView = lytJourneyV2RootBinding2.txvBtnCta;
        Context context4 = lytJourneyV2RootBinding2.clRoot.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView.setForeground(widgetUtil.setCustomForeground(context4, Integer.valueOf(HomeRevampV3.getWIDGET_CORNER_RADIUS()), getmCustomAction()));
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        if (shimmerShown(view)) {
            showShimmerView();
        } else {
            hideShimmerView();
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        hideShimmerView();
    }
}
