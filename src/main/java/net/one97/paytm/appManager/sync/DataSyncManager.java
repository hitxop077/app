package net.one97.paytm.appManager.sync;

import Ub.AAnYcst;
import Vb.LNd998w;
import android.content.Context;
import android.os.AsyncTask;
import androidx.work.LksRT6;
import androidx.work.N1vNRFSd;
import androidx.work.XbU7b;
import com.paytm.taskpilot.JQAVH;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.appManager.utility.AppManagerHelper;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0003R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lnet/one97/paytm/appManager/sync/DataSyncManager;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "intervalThreshold", "appManagerRawDataVersion", "lastSyncedVersion", "", "isThresholdReached", "(Landroid/content/Context;JJJ)Z", CJRConstants.PAGE_SIZE, "deltaVersion", "isForceRefresh", "", "scheduleSyncJob", "(Landroid/content/Context;JJJJZ)V", "clearResources$appmanager_paytmRelease", "clearResources", "", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Lcom/paytm/taskpilot/JQAVH;", "taskPilot", "Lcom/paytm/taskpilot/JQAVH;", "", "RUN_ATTAMPT_COUNT", "I", "getRUN_ATTAMPT_COUNT", "()I", "setRUN_ATTAMPT_COUNT", "(I)V", "isSyncInProgress", "Z", "()Z", "setSyncInProgress", "(Z)V", "appmanager_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataSyncManager {
    public static final DataSyncManager INSTANCE = new DataSyncManager();
    private static int RUN_ATTAMPT_COUNT = 0;
    private static final String TAG = "DataSyncManager";
    private static volatile boolean isSyncInProgress;
    private static JQAVH taskPilot;

    private DataSyncManager() {
    }

    private final boolean isThresholdReached(Context context, long intervalThreshold, long appManagerRawDataVersion, long lastSyncedVersion) {
        if (!isSyncInProgress) {
            long jAXYSYCVY = Zb.MY3jR.eszJ2B0a.aXYSYCVY(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > jAXYSYCVY + intervalThreshold) {
                AppManagerHelper.getImplListener().sendThresholdDataToHawkEye(jCurrentTimeMillis, jAXYSYCVY, intervalThreshold, SFConstants.THRESHOLD);
                return true;
            }
            if (appManagerRawDataVersion > lastSyncedVersion) {
                AppManagerHelper.getImplListener().sendThresholdDataToHawkEye(appManagerRawDataVersion, lastSyncedVersion, 0L, "firebase");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleSyncJob$lambda$1(long j10, boolean z10, long j11, long j12, long j13, Context context) {
        N1vNRFSd n1vNRFSdEszJ2B0a = new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eszJ2B0a();
        p437o7.MY3jR.C2138MY3jR c2138MY3jRAXYSYCVY = new p437o7.MY3jR.C2138MY3jR(SyncAndSaveWork.class).uYRSwDm(n1vNRFSdEszJ2B0a).eszJ2B0a("SyncAndSaveWork").mTWLV(4L, TimeUnit.SECONDS).q1ORKN(androidx.work.MY3jR.EXPONENTIAL, 1L, TimeUnit.MINUTES).rJCQt16(new XbU7b.MY3jR().ivfTYNl("isForceRefresh", z10).zPJpxWz("appmanager_page_size", j11).zPJpxWz("appmanager_delta", j12).zPJpxWz("app_manager_raw_data_version", j13).eszJ2B0a()).aXYSYCVY();
        if (taskPilot == null) {
            taskPilot = JQAVH.eszJ2B0a.eszJ2B0a(context);
        }
        if (z10) {
            JQAVH jqavh = taskPilot;
            if (jqavh != null) {
                jqavh.osx7Pl0E(p376m7.MY3jR.APP_MANAGER, p345l7.MY3jR.KEEP, c2138MY3jRAXYSYCVY);
                return;
            }
            return;
        }
        long jZDWsfFRp = Zb.MY3jR.eszJ2B0a.zDWsfFRp(context);
        if (INSTANCE.isThresholdReached(context, j10, j13, jZDWsfFRp)) {
            if (Intrinsics.compare(jZDWsfFRp, -1L) == 0) {
                LNd998w.dUI84.eszJ2B0a(new MY3jR(c2138MY3jRAXYSYCVY));
                return;
            }
            JQAVH jqavh2 = taskPilot;
            if (jqavh2 != null) {
                jqavh2.osx7Pl0E(p376m7.MY3jR.APP_MANAGER, p345l7.MY3jR.KEEP, c2138MY3jRAXYSYCVY);
            }
            isSyncInProgress = true;
        }
    }

    public final void clearResources$appmanager_paytmRelease() {
        taskPilot = null;
        isSyncInProgress = false;
    }

    public final int getRUN_ATTAMPT_COUNT() {
        return RUN_ATTAMPT_COUNT;
    }

    public final boolean isSyncInProgress() {
        return isSyncInProgress;
    }

    public final synchronized void scheduleSyncJob(final Context context, final long intervalThreshold, final long appManagerRawDataVersion, final long pageSize, final long deltaVersion, final boolean isForceRefresh) {
        Intrinsics.checkNotNullParameter(context, "context");
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.appManager.sync.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                DataSyncManager.scheduleSyncJob$lambda$1(intervalThreshold, isForceRefresh, pageSize, deltaVersion, appManagerRawDataVersion, context);
            }
        });
    }

    public final void setRUN_ATTAMPT_COUNT(int i10) {
        RUN_ATTAMPT_COUNT = i10;
    }

    public final void setSyncInProgress(boolean z10) {
        isSyncInProgress = z10;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements AAnYcst {
        public final /* synthetic */ p437o7.MY3jR.C2138MY3jR eszJ2B0a;

        public MY3jR(p437o7.MY3jR.C2138MY3jR c2138MY3jR) {
            this.eszJ2B0a = c2138MY3jR;
        }

        @Override // Ub.AAnYcst
        public void eszJ2B0a(boolean z10) {
            if (!z10) {
                JQAVH jqavh = DataSyncManager.taskPilot;
                if (jqavh != null) {
                    jqavh.osx7Pl0E(p376m7.MY3jR.APP_MANAGER, p345l7.MY3jR.KEEP, this.eszJ2B0a);
                }
                DataSyncManager dataSyncManager = DataSyncManager.INSTANCE;
                dataSyncManager.setSyncInProgress(true);
                dataSyncManager.isSyncInProgress();
            }
            LNd998w.dUI84.zDWsfFRp(this);
        }

        @Override // Ub.AAnYcst
        public void aXYSYCVY(boolean z10) {
        }
    }
}
