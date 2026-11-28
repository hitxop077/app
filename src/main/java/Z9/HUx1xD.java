package Z9;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HUx1xD {
    public static void eszJ2B0a(Activity activity, Rule rule) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            if (Build.VERSION.SDK_INT >= 29 && !activity.isFinishing() && !activity.isDestroyed()) {
                ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
                Window window = activity.getWindow();
                Window.Callback callback = window != null ? window.getCallback() : null;
                if (viewGroup == null || callback == null || (viewGroup.getAccessibilityDelegate() instanceof S2Bdu)) {
                    return;
                }
                LogUtil.INSTANCE.getClass();
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                S2Bdu s2Bdu = new S2Bdu(NVYHbAY.yDLVZ(), rule);
                activity.getWindow().setCallback(new AXWzg4r(callback, s2Bdu, rule));
                viewGroup.setAccessibilityDelegate(s2Bdu);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.getMessage();
            logUtil.getClass();
        }
    }
}
