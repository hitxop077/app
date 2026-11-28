package p021ai.protectt.app.security.main;

import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SIEW {
    public static AppProtecttInteractorContract.IntegrationErrorCallBack ihueSqAL;
    public static final LinkedHashMap zhrt = new LinkedHashMap();
    public static final HashSet yDLVZ = new HashSet();

    public static void ihueSqAL(int i10, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        LinkedHashMap linkedHashMap = zhrt;
        synchronized (linkedHashMap) {
            if (linkedHashMap.containsKey(Integer.valueOf(i10))) {
                return;
            }
            linkedHashMap.put(Integer.valueOf(i10), errorMessage);
            AppProtecttInteractorContract.IntegrationErrorCallBack integrationErrorCallBack = ihueSqAL;
            if (integrationErrorCallBack != null) {
                yDLVZ.add(Integer.valueOf(i10));
            } else {
                integrationErrorCallBack = null;
            }
            LogUtil.error$default(LogUtil.INSTANCE, "IntegrationError", "code=" + i10 + " message=" + errorMessage, null, 4, null);
            ihueSqAL(integrationErrorCallBack, i10, errorMessage);
        }
    }

    public static void ihueSqAL(AppProtecttInteractorContract.IntegrationErrorCallBack integrationErrorCallBack, int i10, String str) {
        if (integrationErrorCallBack != null) {
            try {
                integrationErrorCallBack.onIntegrationError(i10, str);
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("IntegrationError", "host callback threw: " + e10, e10);
            }
        }
    }
}
