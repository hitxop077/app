package ebfs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import zu.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class YHTVA extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            if (!StringsKt.equals$default(intent.getAction(), "android.intent.action.TIME_SET", false, 2, null) && !StringsKt.equals$default(intent.getAction(), "android.intent.action.TIMEZONE_CHANGED", false, 2, null)) {
                return;
            }
            if (N5ObrQe.fih7CMk != null) {
                CPitRVD.eszJ2B0a();
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.printException(e10);
        }
    }
}
