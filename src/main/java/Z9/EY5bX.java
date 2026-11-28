package Z9;

import android.content.ComponentName;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class EY5bX {
    public static boolean aXYSYCVY(Context context, String componentFlatString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(componentFlatString, "componentFlatString");
        ComponentName componentName = ComponentName.unflattenFromString(componentFlatString);
        if (componentName != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(componentName);
            return componentEnabledSetting == 2 || componentEnabledSetting == 3;
        }
        throw new IllegalArgumentException("Invalid component: " + componentFlatString);
    }

    public static UWNdZ28P eszJ2B0a(Context context, List requiredServices) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requiredServices, "requiredServices");
        ArrayList arrayList = new ArrayList();
        for (Object obj : requiredServices) {
            boolean zAXYSYCVY = false;
            try {
                zAXYSYCVY = aXYSYCVY(context, (String) obj);
            } catch (IllegalArgumentException e10) {
                LogUtil logUtil = LogUtil.INSTANCE;
                e10.toString();
                logUtil.getClass();
            } catch (Exception e11) {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                e11.toString();
                logUtil2.getClass();
            }
            if (zAXYSYCVY) {
                arrayList.add(obj);
            }
        }
        return new UWNdZ28P(arrayList, !arrayList.isEmpty());
    }
}
