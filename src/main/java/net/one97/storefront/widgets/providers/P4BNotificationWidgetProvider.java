package net.one97.storefront.widgets.providers;

import an89d.W7Cnq5;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.widgets.component.customviews.SFNotificationPopup;
import net.one97.storefront.widgets.factory.SFWidgetFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class P4BNotificationWidgetProvider extends BaseWidgetProvider {
    public P4BNotificationWidgetProvider(View view) {
        super(view);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public int getWidgetType() {
        return 103;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public boolean isValid() {
        View view = getView();
        return (W7Cnq5.eszJ2B0a(view.getItems()) || TextUtils.isEmpty(view.getItems().get(0).getmImageUrl())) ? false : true;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFNotificationPopup getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener) {
        try {
            View view = getView();
            if (SFWidgetFactory.TYPE_OVERLAY_BANNER.equalsIgnoreCase(view.getType()) && isValid()) {
                return new SFNotificationPopup(fragmentActivity, view.getItems().get(0), iGAHandlerListener);
            }
            return null;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }
}
