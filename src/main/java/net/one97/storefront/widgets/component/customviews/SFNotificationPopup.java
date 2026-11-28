package net.one97.storefront.widgets.component.customviews;

import android.text.TextUtils;
import android.view.View;
import androidx.databinding.VI3TfJlk;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.SfNotificationPopupBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFWidgetUtils;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J0\u0010\u001a\u001a\u00020\u00172&\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001eH\u0016J\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u0005J \u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0002J\u0006\u0010\"\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lnet/one97/storefront/widgets/component/customviews/SFNotificationPopup;", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "activity", "Landroidx/fragment/app/FragmentActivity;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/listeners/IGAHandlerListener;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "binding", "Lnet/one97/storefront/databinding/SfNotificationPopupBinding;", "dimissListener", "Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;", "HTTP", "", "setOnDismissListener", "", "dismissListener", "dismissWidget", "showWidget", "queryMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "handleDeeplink", "url", "schemeName", "getView", "Landroid/view/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFNotificationPopup implements SFWidget {
    public static final int $stable = 8;
    private final String HTTP;
    private final FragmentActivity activity;
    private final SfNotificationPopupBinding binding;
    private SFWidget.DismissListener dimissListener;
    private final IGAHandlerListener gaListener;
    private final Item item;

    public SFNotificationPopup(FragmentActivity activity, Item item, IGAHandlerListener iGAHandlerListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(item, "item");
        this.activity = activity;
        this.item = item;
        this.gaListener = iGAHandlerListener;
        VI3TfJlk vI3TfJlkOZ7qYn = androidx.databinding.W7Cnq5.oZ7qYn(activity.getLayoutInflater(), R.layout.sf_notification_popup, null, false);
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkOZ7qYn, "inflate(...)");
        SfNotificationPopupBinding sfNotificationPopupBinding = (SfNotificationPopupBinding) vI3TfJlkOZ7qYn;
        this.binding = sfNotificationPopupBinding;
        this.HTTP = "http";
        sfNotificationPopupBinding.setItem(item);
        sfNotificationPopupBinding.setClickhandler(this);
        sfNotificationPopupBinding.executePendingBindings();
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void dismissWidget() {
        this.binding.getRoot().setVisibility(8);
        SFWidget.DismissListener dismissListener = this.dimissListener;
        if (dismissListener != null) {
            dismissListener.onDismiss();
        }
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final Item getItem() {
        return this.item;
    }

    public final View getView() {
        IGAHandlerListener iGAHandlerListener = this.gaListener;
        if (iGAHandlerListener != null) {
            iGAHandlerListener.fireImpression(this.item, 0);
        }
        View root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void handleDeeplink(Item item) {
        String hostScheme;
        ISFCommunicationListener communicationListener;
        Intrinsics.checkNotNullParameter(item, "item");
        IGAHandlerListener iGAHandlerListener = this.gaListener;
        if (iGAHandlerListener != null) {
            iGAHandlerListener.onItemClick(item, 0);
        }
        String mUrl = item.getMUrl();
        if (TextUtils.isEmpty(mUrl)) {
            return;
        }
        SFArtifact sFArtifact = SFArtifact.getInstance();
        if (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null || (hostScheme = communicationListener.getHostScheme()) == null) {
            hostScheme = "paytmmp://";
        }
        Intrinsics.checkNotNull(mUrl);
        handleDeeplink(item, mUrl, hostScheme);
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
        this.dimissListener = dismissListener;
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void showWidget(HashMap<String, Object> queryMap) {
        this.binding.getRoot().setVisibility(0);
        IGAHandlerListener iGAHandlerListener = this.gaListener;
        if (iGAHandlerListener != null) {
            iGAHandlerListener.fireImpression(this.item, 0);
        }
    }

    private final void handleDeeplink(Item item, String url, String schemeName) {
        SFArtifact sFArtifact;
        ISFCommunicationListener communicationListener;
        ISFCommunicationListener communicationListener2;
        if (StringsKt.startsWith$default(url, schemeName, false, 2, (Object) null)) {
            SFArtifact sFArtifact2 = SFArtifact.getInstance();
            if (sFArtifact2 == null || (communicationListener2 = sFArtifact2.getCommunicationListener()) == null) {
                return;
            }
            communicationListener2.handleDeepLink(this.activity, item);
            return;
        }
        if (!StringsKt.startsWith$default(url, this.HTTP, false, 2, (Object) null) || (sFArtifact = SFArtifact.getInstance()) == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) {
            return;
        }
        communicationListener.openTargetScreen(this.activity, SFConstants.TargetScreenType.SCREEN_TYPE_EMBED, SFWidgetUtils.getTargetIntent(url));
    }
}
