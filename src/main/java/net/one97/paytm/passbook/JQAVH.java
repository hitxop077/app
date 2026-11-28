package net.one97.paytm.passbook;

import android.content.Context;
import androidx.work.LksRT6;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.passbook.syncmanager.app.UTHSyncManagerWorker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final androidx.work.N1vNRFSd aXYSYCVY() {
        androidx.work.N1vNRFSd.MY3jR mY3jR = new androidx.work.N1vNRFSd.MY3jR();
        mY3jR.aXYSYCVY(LksRT6.CONNECTED);
        if (GTMLoader.pGHyP().mK94T("passbook_sync_manager_battery_constraint", true)) {
            mY3jR.eLbhX59K(true);
        }
        if (GTMLoader.pGHyP().mK94T("passbook_sync_manager_storage_constraint", false)) {
            mY3jR.ivfTYNl(true);
        }
        if (GTMLoader.pGHyP().mK94T("passbook_sync_manager_idle_constraint", false)) {
            mY3jR.zDWsfFRp(true);
        }
        return mY3jR.eszJ2B0a();
    }

    public final boolean eLbhX59K() {
        return AAnYcst.aXYSYCVY().isUserWhitelistedForBackgroundSync() && !AAnYcst.aXYSYCVY().isAllDataFetchedInBackground();
    }

    public final void eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(context).eLbhX59K("UTH_SYNC_MGR");
    }

    public final void ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (eLbhX59K()) {
            com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(context).dUI84(p376m7.MY3jR.PASSBOOK_SYNC_MANAGER, p345l7.AAnYcst.KEEP, zDWsfFRp());
        } else if (AAnYcst.aXYSYCVY().getBooleanFromGTM("passbook_sync_manager_cancel", false)) {
            eszJ2B0a(context);
        }
    }

    public final o7.AAnYcst.MY3jR zDWsfFRp() {
        o7.AAnYcst.MY3jR mY3jR = new o7.AAnYcst.MY3jR(UTHSyncManagerWorker.class, 360L);
        mY3jR.eszJ2B0a("UTH_SYNC_MGR");
        mY3jR.yxejkub(eszJ2B0a.aXYSYCVY());
        return mY3jR;
    }
}
