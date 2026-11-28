package zu;

import com.android.volley.VolleyError;
import java.util.Objects;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class F2eIDhA8 {
    public static int eszJ2B0a(VolleyError volleyError) {
        if (volleyError != null) {
            try {
                if (volleyError.networkResponse.statusCode == 401) {
                    LogUtil.INSTANCE.getClass();
                    return 401;
                }
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("ApiErrorHandler", "ApiErrorHandler ==:: " + e10, e10);
                return 503;
            }
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        Objects.toString(volleyError);
        logUtil.getClass();
        return 503;
    }
}
