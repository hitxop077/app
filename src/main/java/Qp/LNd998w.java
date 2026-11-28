package Qp;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w implements Sp.LNd998w {
    public final Context eszJ2B0a;

    public LNd998w(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    public final C6.AAnYcst eszJ2B0a() {
        return CashbackPreferenceUtility.INSTANCE.getHomeLaunchPreference(this.eszJ2B0a);
    }

    @Override // Sp.LNd998w
    public String getString(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String strSMxPLer = C6.AAnYcst.sMxPLer(eszJ2B0a(), key, defaultValue, false, 4, null);
        return strSMxPLer == null ? defaultValue : strSMxPLer;
    }

    @Override // Sp.LNd998w
    public void putString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        eszJ2B0a().wtGiK9b(key, value, false);
    }
}
