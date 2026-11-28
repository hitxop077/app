package V9;

import android.view.ViewGroup;
import android.widget.Button;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Wg91SLQ {
    public static final void eLbhX59K(Button button, int i10, int i11, int i12) {
        if (button == null) {
            return;
        }
        try {
            int dimensionPixelSize = button.getResources().getDimensionPixelSize(i11);
            Integer numValueOf = i12 != 0 ? Integer.valueOf(button.getResources().getDimensionPixelSize(i12)) : null;
            eszJ2B0a(button, i10);
            ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = dimensionPixelSize;
                if (numValueOf != null) {
                    layoutParams.width = numValueOf.intValue();
                }
                button.setLayoutParams(layoutParams);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AlertButtonDimens", e10.toString(), null, 4, null);
        }
    }

    public static final void eszJ2B0a(Button button, int i10) {
        if (button == null) {
            return;
        }
        try {
            button.setTextSize(0, button.getResources().getDimension(i10));
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AlertButtonDimens", e10.toString(), null, 4, null);
        }
    }
}
