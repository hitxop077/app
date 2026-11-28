package net.one97.storefront.widgets.providers;

import an89d.W7Cnq5;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.activity.InterstetialActivity;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.component.customviews.SFISBottomSheetView;
import net.one97.storefront.widgets.component.customviews.SFISView;
import net.one97.storefront.widgets.component.interstitial.RenderDelay;
import net.one97.storefront.widgets.factory.SFWidgetFactory;
import net.one97.storefront.widgets.viewmodel.InterStitialSharedViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ISWidgetProvider extends BaseWidgetProvider {
    public ISWidgetProvider(View view) {
        super(view);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFWidget getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener) {
        try {
            View view = getView();
            if (!SFWidgetFactory.TYPE_INTERSTETIAL.equalsIgnoreCase(view.getType()) || !isValid()) {
                return null;
            }
            Item item = view.getItems().get(0);
            return getWidget(fragmentActivity, item.getmImageUrl(), item.getMUrl(), item);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public int getWidgetType() {
        return 101;
    }

    public boolean isUniqueWidget(FragmentActivity fragmentActivity, String str) {
        return ((InterStitialSharedViewModel) new KpPYc30(fragmentActivity).eszJ2B0a(InterStitialSharedViewModel.class)).isUniqueWidget(str);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public boolean isValid() {
        View view = getView();
        return (W7Cnq5.eszJ2B0a(view.getItems()) || TextUtils.isEmpty(view.getItems().get(0).getmImageUrl())) ? false : true;
    }

    private SFWidget getWidget(FragmentActivity fragmentActivity, String str, String str2, Item item) {
        if (!isUniqueWidget(fragmentActivity, item.getmId())) {
            return null;
        }
        if (SFConstants.ITEM_TYPE_INTERSTITIAL_BS.equalsIgnoreCase(item.getItemType())) {
            return new SFISBottomSheetView(fragmentActivity, item, item.isCacheResponse(), getView().getmMetaLayout() != null ? getView().getmMetaLayout().getBgColorForNonRV() : null, RenderDelay.getRenderDelayMs(getView()));
        }
        SFISView sFISView = new SFISView(fragmentActivity, InterstetialActivity.class, RenderDelay.getRenderDelayMs(getView()));
        sFISView.putExtra(SFConstants.ISV_IMG_URL, str);
        sFISView.putExtra(SFConstants.ISV_CLICK_URL, str2);
        sFISView.putExtra(SFConstants.ISV_AD_ITEM, item);
        sFISView.putExtra(SFConstants.IS_BG_ACTIVE, getView().isBGActive());
        if (item.isCacheResponse()) {
            sFISView.putExtra(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, true);
        }
        return sFISView;
    }
}
