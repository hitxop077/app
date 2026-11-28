package net.one97.storefront.widgets.blueprints;

import androidx.fragment.app.FragmentActivity;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public interface IWidgetProvider {
    SFWidget getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener);

    default SFWidget getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        return null;
    }

    int getWidgetType();

    boolean isValid();
}
