package U9;

import klo.yui.bnm.ApiHandler;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 {
    public static void eszJ2B0a() {
        if (N5ObrQe.ewJcJR) {
            try {
                ApiHandler.class.getDeclaredMethod("commonCallBackInstance", null).invoke(ApiHandler.class.getDeclaredConstructor(null).newInstance(null), null);
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "ApiCoordinator", "Reflection failed: " + e10.getMessage(), null, 4, null);
            }
        }
    }
}
