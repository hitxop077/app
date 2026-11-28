package Zj;

import android.content.Context;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public static final String aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strUeK9oLv = p497q7.Lx1jI.ueK9oLv(context);
        if (!TextUtils.isEmpty(strUeK9oLv)) {
            return strUeK9oLv;
        }
        String strBsO5Vo = QLaNltKD.eszJ2B0a.aXYSYCVY(context).bsO5Vo("user_primary_name", "", true);
        if (!TextUtils.isEmpty(strBsO5Vo)) {
            return strBsO5Vo;
        }
        String strSupclA = p497q7.Lx1jI.supclA(context);
        return !TextUtils.isEmpty(strSupclA) ? strSupclA : p497q7.Lx1jI.jQ1un5PA(context);
    }

    public static final String eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strBsO5Vo = QLaNltKD.eszJ2B0a.aXYSYCVY(context).bsO5Vo("user_primary_name", "", true);
        if (!TextUtils.isEmpty(strBsO5Vo)) {
            return strBsO5Vo;
        }
        String strSupclA = p497q7.Lx1jI.supclA(context);
        if (!TextUtils.isEmpty(strSupclA)) {
            return strSupclA;
        }
        String strUeK9oLv = p497q7.Lx1jI.ueK9oLv(context);
        return !TextUtils.isEmpty(strUeK9oLv) ? strUeK9oLv : p497q7.Lx1jI.jQ1un5PA(context);
    }

    public static final String eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strBsO5Vo = QLaNltKD.eszJ2B0a.aXYSYCVY(context).bsO5Vo("home_user_primary_name", vCeOCsg.DaCeEhAhIOv, false);
        if (TextUtils.isEmpty(strBsO5Vo)) {
            return null;
        }
        return strBsO5Vo;
    }
}
