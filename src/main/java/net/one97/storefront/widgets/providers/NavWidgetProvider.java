package net.one97.storefront.widgets.providers;

import an89d.W7Cnq5;
import androidx.fragment.app.FragmentActivity;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.smarticongrid.view.FloatingNavigationBottomView;
import net.one97.storefront.widgets.component.smarticongrid.view.FloatingNavigationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
class NavWidgetProvider extends BaseWidgetProvider {
    private static final String NAV_BAR_TYPE_V4 = "v4";

    public NavWidgetProvider(View view) {
        super(view);
    }

    private IStaticWidget getNavigationView(FragmentActivity fragmentActivity, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        return (view.getPropertiesMap() == null || !NAV_BAR_TYPE_V4.equalsIgnoreCase(view.getPropertiesMap().getString(SFConstants.NAV_BAR_TYPE))) ? new FloatingNavigationView(fragmentActivity, view, iGAHandlerListener, customAction) : new FloatingNavigationBottomView(fragmentActivity, view, iGAHandlerListener, customAction);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public int getWidgetType() {
        return 104;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public boolean isValid() {
        return !W7Cnq5.eszJ2B0a(getView().getItems());
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public IStaticWidget getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener) {
        return getWidget(fragmentActivity, iGAHandlerListener, (CustomAction) null);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public IStaticWidget getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        try {
            if ("floating-nav".equalsIgnoreCase(getView().getType()) && isValid()) {
                return getNavigationView(fragmentActivity, getView(), iGAHandlerListener, customAction);
            }
            return null;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }
}
