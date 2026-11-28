package net.one97.storefront.widgets.component.customviews;

import android.view.View;
import android.widget.PopupWindow;
import java.util.HashMap;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.constant.SFWidgetActions;
import net.one97.storefront.widgets.constant.SFWidgetKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFPopupWindowOld extends PopupWindow implements SFWidget {
    public SFPopupWindowOld(View view) {
        super(view, -2, -2);
    }

    private void performActions(HashMap<String, Object> map) {
        Object obj = map != null ? map.get(SFWidgetActions.ACTION_CLIP_ENABLED) : null;
        if (obj != null) {
            setClippingEnabled(Boolean.parseBoolean(obj.toString()));
        }
    }

    private void showView(HashMap<String, Object> map) {
        showAsDropDown(SFWidget.getView(map, SFWidgetKeys.KEY_ANCHOR), SFWidget.getInt(map, SFWidgetKeys.KEY_X_OFFSET), SFWidget.getInt(map, SFWidgetKeys.KEY_Y_OFFSET));
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void dismissWidget() {
        if (isShowing()) {
            dismiss();
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void setOnDismissListener(final SFWidget.DismissListener dismissListener) {
        if (dismissListener != null) {
            super.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: net.one97.storefront.widgets.component.customviews.HicDZW
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    dismissListener.onDismiss();
                }
            });
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void showWidget(HashMap<String, Object> map) {
        try {
            showView(map);
            performActions(map);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }
}
