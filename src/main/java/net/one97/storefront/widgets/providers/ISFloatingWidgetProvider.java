package net.one97.storefront.widgets.providers;

import an89d.W7Cnq5;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.activity.FloatingInterstitialActivity;
import net.one97.storefront.widgets.component.customviews.SFISView;
import net.one97.storefront.widgets.component.interstitial.RenderDelay;
import net.one97.storefront.widgets.factory.SFWidgetFactory;
import net.one97.storefront.widgets.viewmodel.InterStitialSharedViewModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J.\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J,\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001c\u0010\u0016\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0004J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/widgets/providers/ISFloatingWidgetProvider;", "Lnet/one97/storefront/widgets/providers/BaseWidgetProvider;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "getWidget", "Lnet/one97/storefront/widgets/component/customviews/SFISView;", "activity", "Landroidx/fragment/app/FragmentActivity;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "isValid", "", "getWidgetType", "", SFMiYa.KEY_CONTACT_IMAGEURL, "", "clickUrl", "adItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "createIntent", "isUniqueWidget", "itemID", "resolveLayoutJson", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ISFloatingWidgetProvider extends BaseWidgetProvider {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/one97/storefront/widgets/providers/ISFloatingWidgetProvider$Companion;", "", "<init>", "()V", "parseFloatingLayoutConfig", "Lnet/one97/storefront/widgets/providers/FloatingLayoutConfig;", "layoutJson", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "parseFloatingLayoutConfig$storefront_release", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FloatingLayoutConfig parseFloatingLayoutConfig$storefront_release(SFJsonObject layoutJson) {
            return new FloatingLayoutConfig(layoutJson != null ? layoutJson.getIntOrDefault(SFConstants.X_PERC, -1) : -1, layoutJson != null ? layoutJson.getIntOrDefault(SFConstants.Y_PERC, -1) : -1, layoutJson != null ? layoutJson.getIntOrDefault(SFConstants.WIDTH_PERC, -1) : -1, layoutJson != null ? layoutJson.getDouble(SFConstants.ASPECT_RATIO) : -1.0d, layoutJson != null ? layoutJson.getIntOrDefault(SFConstants.BOTTOM_OFFSET_PX, -1) : -1, layoutJson != null ? layoutJson.getIntOrDefault(SFConstants.MARGIN_HORIZONTAL_PX, -1) : -1);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ISFloatingWidgetProvider(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    private final SFISView createIntent(FragmentActivity activity, String imageUrl, String clickUrl, Item adItem) {
        boolean z10;
        SFISView sFISView = new SFISView(activity, FloatingInterstitialActivity.class, RenderDelay.getRenderDelayMs(getView()));
        sFISView.putExtra(SFConstants.ISV_IMG_URL, imageUrl);
        sFISView.putExtra(SFConstants.ISV_CLICK_URL, clickUrl);
        sFISView.putExtra(SFConstants.ISV_AD_ITEM, adItem);
        String videoUrl = adItem.getVideoUrl();
        if (videoUrl != null) {
            if (StringsKt.isBlank(videoUrl)) {
                videoUrl = null;
            }
            if (videoUrl != null) {
                sFISView.putStringExtra(SFConstants.ISV_LOTTIE_URL, videoUrl);
            }
        }
        sFISView.putExtra(SFConstants.IS_BG_ACTIVE, getView().isBGActive());
        if (getView().getPropertiesMap().containsKey(SFConstants.CLOSE_BUTTON)) {
            Object obj = getView().getPropertiesMap().get(SFConstants.CLOSE_BUTTON);
            if (StringsKt.equals(obj != null ? obj.toString() : null, SDKConstants.FALSE, true)) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = true;
        }
        boolean booleanWithDefValue = getView().getPropertiesMap().getBooleanWithDefValue(SFConstants.ALLOW_INTERACTION, true);
        boolean booleanWithDefValue2 = getView().getPropertiesMap().getBooleanWithDefValue(SFConstants.LOOP, false);
        FloatingLayoutConfig floatingLayoutConfig$storefront_release = INSTANCE.parseFloatingLayoutConfig$storefront_release(resolveLayoutJson());
        sFISView.putExtra(SFConstants.CLOSE_BUTTON, z10);
        sFISView.putExtra(SFConstants.ALLOW_INTERACTION, booleanWithDefValue);
        sFISView.putExtra(SFConstants.LOOP, booleanWithDefValue2);
        sFISView.putIntExtra(SFConstants.X_PERC, floatingLayoutConfig$storefront_release.getXPerc());
        sFISView.putIntExtra(SFConstants.Y_PERC, floatingLayoutConfig$storefront_release.getYPerc());
        sFISView.putIntExtra(SFConstants.WIDTH_PERC, floatingLayoutConfig$storefront_release.getWidthPerc());
        sFISView.putExtra(SFConstants.ASPECT_RATIO, floatingLayoutConfig$storefront_release.getAspectRatio());
        sFISView.putIntExtra(SFConstants.BOTTOM_OFFSET_PX, floatingLayoutConfig$storefront_release.getBottomOffsetPx());
        sFISView.putIntExtra(SFConstants.MARGIN_HORIZONTAL_PX, floatingLayoutConfig$storefront_release.getMarginHorizontalPx());
        sFISView.putExtra(SFConstants.VIEW_IMAGE_URL, getView().getImageUrl());
        if (adItem.isCacheResponse()) {
            sFISView.putExtra(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, true);
        }
        floatingLayoutConfig$storefront_release.getXPerc();
        floatingLayoutConfig$storefront_release.getYPerc();
        floatingLayoutConfig$storefront_release.getWidthPerc();
        floatingLayoutConfig$storefront_release.getAspectRatio();
        floatingLayoutConfig$storefront_release.getBottomOffsetPx();
        floatingLayoutConfig$storefront_release.getMarginHorizontalPx();
        return sFISView;
    }

    private final SFJsonObject resolveLayoutJson() {
        Object obj = getView().getPropertiesMap().get("layout");
        if (obj instanceof SFJsonObject) {
            return (SFJsonObject) obj;
        }
        if (obj == null) {
            return null;
        }
        return getView().getPropertiesMap().getJsonObject("layout");
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public int getWidgetType() {
        return 112;
    }

    public final boolean isUniqueWidget(FragmentActivity activity, String itemID) {
        Intrinsics.checkNotNull(activity);
        return ((InterStitialSharedViewModel) new KpPYc30(activity).eszJ2B0a(InterStitialSharedViewModel.class)).isUniqueWidget(itemID);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public boolean isValid() {
        View view = getView();
        if (W7Cnq5.eszJ2B0a(view.getItems())) {
            return false;
        }
        Item item = view.getItems().get(0);
        return (TextUtils.isEmpty(item.getmImageUrl()) && TextUtils.isEmpty(item.getVideoUrl())) ? false : true;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFISView getWidget(FragmentActivity activity, IGAHandlerListener gaListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            View view = getView();
            if (!StringsKt.equals(SFWidgetFactory.TYPE_INTERSTITIAL_FLOATING, view.getType(), true) || !isValid()) {
                return null;
            }
            Item item = view.getItems().get(0);
            String str = item.getmImageUrl();
            String mUrl = item.getMUrl();
            Intrinsics.checkNotNull(item);
            return getWidget(activity, str, mUrl, item);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    private final SFISView getWidget(FragmentActivity activity, String imageUrl, String clickUrl, Item adItem) {
        if (isUniqueWidget(activity, adItem.getmId())) {
            return createIntent(activity, imageUrl, clickUrl, adItem);
        }
        return null;
    }
}
