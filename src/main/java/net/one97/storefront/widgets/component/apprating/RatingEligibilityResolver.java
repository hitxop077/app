package net.one97.storefront.widgets.component.apprating;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.interstitial.RenderDelay;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0007J\u0018\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0012\u0010\u0016\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u0012\u0010\u0017\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u0012\u0010\u0018\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u0012\u0010\u0019\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/RatingEligibilityResolver;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "RATING_THRESHOLD_FOR_GOOGLE_WIDGET", "", "KEY_VERTICAL_PROPERTIES", "KEY_ON_DEMAND", "shouldDisplayPaytmRatingWidget", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "context", "Landroid/content/Context;", "fiveStarTimestamp", "", "lessThanFiveStarTimestamp", "notRatedTimestamp", "viewedTimeGap", "shouldOpenGooglePopup", "getRenderDelayMs", "isOnDemand", "isGoogleWidgetEnabled", "isCustomWidgetEnabled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RatingEligibilityResolver {
    public static final int $stable = 0;
    public static final RatingEligibilityResolver INSTANCE = new RatingEligibilityResolver();
    public static final String KEY_ON_DEMAND = "on_demand";
    public static final String KEY_VERTICAL_PROPERTIES = "vertical_properties";
    private static final int RATING_THRESHOLD_FOR_GOOGLE_WIDGET = 5;
    private static final String TAG = "RatingEligibilityResolver";

    private RatingEligibilityResolver() {
    }

    @JvmStatic
    public static final long getRenderDelayMs(View view) {
        return RenderDelay.getRenderDelayMs(view);
    }

    @JvmStatic
    public static final boolean isCustomWidgetEnabled(View view) {
        List<Item> items;
        if (view != null && (items = view.getItems()) != null) {
            for (Item item : items) {
                if (item != null) {
                    String str = item.getmName();
                    String itemType = item.getItemType();
                    RATING_WIDGET_TYPE rating_widget_type = RATING_WIDGET_TYPE.CUSTOM;
                    if (StringsKt.equals(rating_widget_type.getType(), str, true) || StringsKt.equals(rating_widget_type.getType(), itemType, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isGoogleWidgetEnabled(View view) {
        List<Item> items;
        if (view != null && (items = view.getItems()) != null) {
            for (Item item : items) {
                if (item != null) {
                    String str = item.getmName();
                    String itemType = item.getItemType();
                    RATING_WIDGET_TYPE rating_widget_type = RATING_WIDGET_TYPE.GOOGLE;
                    if (StringsKt.equals(rating_widget_type.getType(), str, true) || StringsKt.equals(rating_widget_type.getType(), itemType, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOnDemand(View view) {
        SFJsonObject jsonObject;
        if (view == null || view.getPropertiesMap() == null || (jsonObject = view.getPropertiesMap().getJsonObject("vertical_properties")) == null) {
            return false;
        }
        return jsonObject.getBooleanWithDefValue("on_demand", false);
    }

    @JvmStatic
    public static final boolean shouldDisplayPaytmRatingWidget(View view, Context context, long fiveStarTimestamp, long lessThanFiveStarTimestamp, long notRatedTimestamp, long viewedTimeGap) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        boolean z10 = appRatingUtils.isGoogleWidgetTimeoutOver(context) && isCustomWidgetEnabled(view) && appRatingUtils.isViewedCoolOffOver(context, viewedTimeGap) && Lx1jI.mHsPVeZ1(context, fiveStarTimestamp, lessThanFiveStarTimestamp, notRatedTimestamp);
        appRatingUtils.shouldEnablePaytmRatingWidgetForDebug(context);
        int iShouldEnablePaytmRatingWidgetForDebug = appRatingUtils.shouldEnablePaytmRatingWidgetForDebug(context);
        if (iShouldEnablePaytmRatingWidgetForDebug == 1) {
            return true;
        }
        if (iShouldEnablePaytmRatingWidgetForDebug != 2) {
            return z10;
        }
        return false;
    }

    @JvmStatic
    public static final boolean shouldOpenGooglePopup(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        boolean z10 = appRatingUtils.isGoogleWidgetTimeoutOver(context) && appRatingUtils.isCustomWidgetCooloffOver(context) && (isGoogleWidgetEnabled(view) || (appRatingUtils.getUserSavedRating(context) >= 5));
        appRatingUtils.shouldEnableGoogleRatingWidgetForDebug(context);
        int iShouldEnableGoogleRatingWidgetForDebug = appRatingUtils.shouldEnableGoogleRatingWidgetForDebug(context);
        if (iShouldEnableGoogleRatingWidgetForDebug == 1) {
            return true;
        }
        if (iShouldEnableGoogleRatingWidgetForDebug != 2) {
            return z10;
        }
        return false;
    }
}
