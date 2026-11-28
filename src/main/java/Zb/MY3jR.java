package Zb;

import Sb.MetaInfo;
import android.content.Context;
import android.content.SharedPreferences;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.appManager.utility.AppManagerHelper;
import p015ac.AAnYcst;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String aXYSYCVY = "appmanager_last_synced_time";
    public static final String eLbhX59K = "appmanager_version";
    public static final String zDWsfFRp = "appmanager_saved_cache_data";
    public static final String ivfTYNl = "db_one_time_clear";

    public final long aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return eLbhX59K(context).rtsRj(aXYSYCVY, -1L, false);
    }

    public final void dUI84(boolean z10) {
        AAnYcst.eszJ2B0a.osx7Pl0E(z10);
    }

    public final C6.AAnYcst eLbhX59K(Context context) {
        return C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
    }

    public final boolean eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences("qabuild_pref", 0).getBoolean(ivfTYNl, false);
    }

    public final boolean ivfTYNl() {
        return AAnYcst.eszJ2B0a.eLbhX59K();
    }

    public final void oZ7qYn(Context context, MetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        zPJpxWz(context, metaInfo.getVersion());
        rjljd6i(context, System.currentTimeMillis());
    }

    public final void osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("qabuild_pref", 0).edit();
        editorEdit.putBoolean(ivfTYNl, true);
        editorEdit.commit();
    }

    public final void rjljd6i(Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        eLbhX59K(context).nyeBEo(aXYSYCVY, j10, false);
    }

    public final long zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppManagerHelper.getImplListener().getBuildType();
        if (C6.AAnYcst.q1ORKN(eLbhX59K(context), "enableAppManagerPagination", false, false, 4, null)) {
            return 1000L;
        }
        return eLbhX59K(context).rtsRj(eLbhX59K, -1L, false);
    }

    public final void zPJpxWz(Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        eLbhX59K(context).nyeBEo(eLbhX59K, j10, false);
    }
}
