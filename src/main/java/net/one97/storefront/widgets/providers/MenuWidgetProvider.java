package net.one97.storefront.widgets.providers;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Objects;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.activity.SFSliderActivity;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.component.customviews.SFPopupWindowOld;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class MenuWidgetProvider extends BaseWidgetProvider {
    public MenuWidgetProvider(View view) {
        super(view);
    }

    @ExcludeFromJacocoGeneratedReport
    private SFPopupWindowOld createPopup(android.view.View view) {
        SFPopupWindowOld sFPopupWindowOld = new SFPopupWindowOld(view);
        sFPopupWindowOld.setBackgroundDrawable(new ColorDrawable(0));
        sFPopupWindowOld.setOutsideTouchable(false);
        sFPopupWindowOld.setFocusable(true);
        sFPopupWindowOld.setTouchable(true);
        return sFPopupWindowOld;
    }

    @ExcludeFromJacocoGeneratedReport
    private android.view.View getPopupView(Activity activity) {
        return ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(R.layout.sf_header_menu, (ViewGroup) null);
    }

    @ExcludeFromJacocoGeneratedReport
    private SFWidget getWindowMenu(final Activity activity, View view, IGAHandlerListener iGAHandlerListener) {
        return new SFWidget() { // from class: net.one97.storefront.widgets.providers.MenuWidgetProvider.1
            @Override // net.one97.storefront.widgets.blueprints.SFWidget
            public void showWidget(HashMap<String, Object> map) {
                Intent intent = new Intent(activity, (Class<?>) SFSliderActivity.class);
                MenuWidgetProvider.this.getView().getSubViews().size();
                Objects.toString(MenuWidgetProvider.this.getView().getSubViews());
                MenuWidgetProvider.this.getView().getType();
                MenuWidgetProvider.this.getView();
                if (MenuWidgetProvider.this.getView().getmMetaLayout() != null && MenuWidgetProvider.this.getView().getmMetaLayout().getBgColor() != null) {
                    intent.putExtra(SFConstants.SF_BG_COLOR, MenuWidgetProvider.this.getView().getmMetaLayout().getBgColor());
                }
                intent.putExtra("sf_menu_model", MenuWidgetProvider.this.getView().getSubViews());
                intent.putExtra("origin", SFConstants.SF_MENU_WIDGET);
                if (map.containsKey(SFConstants.SF_BASE_VC_TAG) && (map.get(SFConstants.SF_BASE_VC_TAG) instanceof String)) {
                    intent.putExtra(SFConstants.SF_BASE_VC_TAG, (String) map.get(SFConstants.SF_BASE_VC_TAG));
                }
                if (Boolean.TRUE.equals(map.get(SFConstants.IS_DARK_SUPPORT))) {
                    intent.putExtra("is_dark", SFArtifact.getInstance().getCommunicationListener().isDarkThemeEnabled(activity));
                }
                activity.startActivity(intent);
            }

            @Override // net.one97.storefront.widgets.blueprints.SFWidget
            public void dismissWidget() {
            }

            @Override // net.one97.storefront.widgets.blueprints.SFWidget
            public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
            }
        };
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFWidget getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener) {
        return getWindowMenu(fragmentActivity, getView(), iGAHandlerListener);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public int getWidgetType() {
        return 100;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public boolean isValid() {
        View view = getView();
        Objects.toString(view.getSubViews());
        return !view.getSubViews().isEmpty();
    }
}
