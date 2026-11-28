package net.one97.storefront.widgets.providers;

import an89d.W7Cnq5;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.component.interstitial.InterstitialRenderDelay;
import net.one97.storefront.widgets.component.interstitial.RenderDelay;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.factory.SFWidgetFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@ExcludeFromJacocoGeneratedReport
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u001c\u0010\u0010\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/widgets/providers/SFDeeplinkWidgetProvider;", "Lnet/one97/storefront/widgets/providers/BaseWidgetProvider;", "modelView", "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "getModelView", "()Lnet/one97/storefront/modal/sfcommon/View;", "getWidget", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "activity", "Landroidx/fragment/app/FragmentActivity;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "fireImpressionAndDeeplink", "", "isValid", "", "getWidgetType", "", "InterstitialV2GAHandler", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFDeeplinkWidgetProvider extends BaseWidgetProvider {
    public static final int $stable = 8;
    private final View modelView;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/storefront/widgets/providers/SFDeeplinkWidgetProvider$InterstitialV2GAHandler;", "Lnet/one97/storefront/common/StoreFrontGAHandler;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "getScreenName", "", "getVerticalID", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InterstitialV2GAHandler extends StoreFrontGAHandler {
        public static final int $stable = 8;
        private final Item item;

        public InterstitialV2GAHandler(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            item.setmIsFollowing(Boolean.TRUE);
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            String screenName = this.item.getScreenName();
            return screenName == null ? "" : screenName;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            String verticalId = this.item.getVerticalId();
            return verticalId == null ? "" : verticalId;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFDeeplinkWidgetProvider(View modelView) {
        super(modelView);
        Intrinsics.checkNotNullParameter(modelView, "modelView");
        this.modelView = modelView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireImpressionAndDeeplink(FragmentActivity activity, Item item) {
        String str;
        String adRequestId;
        ISFCommunicationListener communicationListener;
        if (item != null) {
            if (item.isCacheResponse()) {
                item.getmId();
                item.getStateMap().put(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, Boolean.TRUE);
                item.setEventLabel2GA(SFConstants.RESUBMITTED_RELAUNCH);
            }
            new InterstitialV2GAHandler(item).fireImpression(item, 0);
        }
        SFArtifact sFArtifact = SFArtifact.getInstance();
        if (sFArtifact != null && (communicationListener = sFArtifact.getCommunicationListener()) != null) {
            communicationListener.handleDeepLink(activity, item);
        }
        SFUtils sFUtils = SFUtils.INSTANCE;
        if (sFUtils.logHomeHawkeyeLogging()) {
            if (item != null) {
                item.getParentType();
            }
            SFUtils.logInterstitialStateOnHawkeye$default(sFUtils, SFConstants.DEEPLINK_TRIGGRED, item != null ? item.getParentType() : null, SFUtils.getDetails$default(sFUtils, null, (item == null || (adRequestId = item.getAdRequestId()) == null) ? "" : adRequestId, (item == null || (str = item.getmId()) == null) ? "" : str, 1, null), null, 8, null);
        }
    }

    public final View getModelView() {
        return this.modelView;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFWidget getWidget(FragmentActivity activity, IGAHandlerListener gaListener) {
        try {
            View view = getView();
            if (!StringsKt.equals(SFWidgetFactory.TYPE_INTERSTITIAL_V2, view.getType(), true) || !isValid()) {
                return null;
            }
            List<Item> items = view.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            Item item = (Item) CollectionsKt.getOrNull(items, 0);
            if (item != null) {
                return getWidget(activity, item);
            }
            return null;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public int getWidgetType() {
        return 111;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public boolean isValid() {
        return !W7Cnq5.eszJ2B0a(getView().getItems());
    }

    private final SFWidget getWidget(FragmentActivity activity, Item item) {
        return new AnonymousClass1(activity, RenderDelay.getRenderDelayMs(getView()), new InterstitialRenderDelay(), this, item);
    }

    /* JADX INFO: renamed from: net.one97.storefront.widgets.providers.SFDeeplinkWidgetProvider$getWidget$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"net/one97/storefront/widgets/providers/SFDeeplinkWidgetProvider$getWidget$1", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "showWidget", "", "queryMap", "Ljava/util/HashMap;", "", "", "setOnDismissListener", "dismissListener", "Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;", "dismissWidget", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements SFWidget {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ long $delayMs;
        final /* synthetic */ InterstitialRenderDelay $interstitialRenderDelay;
        final /* synthetic */ Item $item;
        final /* synthetic */ SFDeeplinkWidgetProvider this$0;

        public AnonymousClass1(FragmentActivity fragmentActivity, long j10, InterstitialRenderDelay interstitialRenderDelay, SFDeeplinkWidgetProvider sFDeeplinkWidgetProvider, Item item) {
            this.$activity = fragmentActivity;
            this.$delayMs = j10;
            this.$interstitialRenderDelay = interstitialRenderDelay;
            this.this$0 = sFDeeplinkWidgetProvider;
            this.$item = item;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showWidget$lambda$0(SFDeeplinkWidgetProvider sFDeeplinkWidgetProvider, FragmentActivity fragmentActivity, Item item, InterstitialRenderDelay interstitialRenderDelay) {
            sFDeeplinkWidgetProvider.fireImpressionAndDeeplink(fragmentActivity, item);
            interstitialRenderDelay.complete();
        }

        @Override // net.one97.storefront.widgets.blueprints.SFWidget
        public void dismissWidget() {
            this.$interstitialRenderDelay.cancel();
        }

        @Override // net.one97.storefront.widgets.blueprints.SFWidget
        public void showWidget(HashMap<String, Object> queryMap) {
            FragmentActivity fragmentActivity = this.$activity;
            if (fragmentActivity == null || this.$delayMs <= 0) {
                this.this$0.fireImpressionAndDeeplink(fragmentActivity, this.$item);
                return;
            }
            if (this.$interstitialRenderDelay.getPending()) {
                return;
            }
            final InterstitialRenderDelay interstitialRenderDelay = this.$interstitialRenderDelay;
            final FragmentActivity fragmentActivity2 = this.$activity;
            long j10 = this.$delayMs;
            final SFDeeplinkWidgetProvider sFDeeplinkWidgetProvider = this.this$0;
            final Item item = this.$item;
            interstitialRenderDelay.schedule(fragmentActivity2, j10, new Runnable() { // from class: net.one97.storefront.widgets.providers.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    SFDeeplinkWidgetProvider.AnonymousClass1.showWidget$lambda$0(sFDeeplinkWidgetProvider, fragmentActivity2, item, interstitialRenderDelay);
                }
            });
        }

        @Override // net.one97.storefront.widgets.blueprints.SFWidget
        public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
        }
    }
}
