package net.one97.storefront.widgets.blueprints;

import android.view.View;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public interface SFWidget {

    /* JADX INFO: compiled from: Obfuscated */
    public interface DismissListener {
        void onDismiss();
    }

    static int getInt(HashMap<String, Object> map, String str) {
        Object obj = map != null ? map.get(str) : null;
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    static View getView(HashMap<String, Object> map, String str) {
        Object obj = map != null ? map.get(str) : null;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    void dismissWidget();

    void setOnDismissListener(DismissListener dismissListener);

    void showWidget(HashMap<String, Object> map);
}
