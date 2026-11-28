package m3u9lm;

import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.H8UuVVi;
import androidx.work.impl.WorkDatabase;
import easypay.manager.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final String eszJ2B0a;

    static {
        String strRjljd6i = H8UuVVi.rjljd6i("SystemJobScheduler");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"SystemJobScheduler\")");
        eszJ2B0a = strRjljd6i;
    }

    public static final List aXYSYCVY(JobScheduler jobScheduler) {
        Intrinsics.checkNotNullParameter(jobScheduler, "<this>");
        try {
            return MY3jR.eszJ2B0a.eszJ2B0a(jobScheduler);
        } catch (Throwable th2) {
            H8UuVVi.ivfTYNl().zDWsfFRp(eszJ2B0a, "getAllPendingJobs() is not reliable on this device.", th2);
            return null;
        }
    }

    public static final JobScheduler eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        return Build.VERSION.SDK_INT >= 34 ? RFQ3AA8.eszJ2B0a.eszJ2B0a(jobScheduler) : jobScheduler;
    }

    public static final String eszJ2B0a(Context context, WorkDatabase workDatabase, androidx.work.RFQ3AA8 configuration) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        int i10 = Build.VERSION.SDK_INT;
        int i11 = i10 >= 31 ? Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN : 100;
        int size = workDatabase.bsO5Vo().bsO5Vo().size();
        String strJoinToString$default = "<faulty JobScheduler failed to getPendingJobs>";
        if (i10 >= 34) {
            JobScheduler jobSchedulerELbhX59K = eLbhX59K(context);
            List listAXYSYCVY = aXYSYCVY(jobSchedulerELbhX59K);
            if (listAXYSYCVY != null) {
                List listDUI84 = VVpVRy.dUI84(context, jobSchedulerELbhX59K);
                int size2 = listDUI84 != null ? listAXYSYCVY.size() - listDUI84.size() : 0;
                String str2 = null;
                if (size2 == 0) {
                    str = null;
                } else {
                    str = size2 + " of which are not owned by WorkManager";
                }
                Object systemService = context.getSystemService("jobscheduler");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                List listDUI85 = VVpVRy.dUI84(context, (JobScheduler) systemService);
                int size3 = listDUI85 != null ? listDUI85.size() : 0;
                if (size3 != 0) {
                    str2 = size3 + " from WorkManager in the default namespace";
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{listAXYSYCVY.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str2}), ",\n", null, null, 0, null, null, 62, null);
            }
        } else {
            List listDUI86 = VVpVRy.dUI84(context, eLbhX59K(context));
            if (listDUI86 != null) {
                strJoinToString$default = listDUI86.size() + " jobs from WorkManager";
            }
        }
        return "JobScheduler " + i11 + " job limit exceeded.\nIn JobScheduler there are " + strJoinToString$default + ".\nThere are " + size + " jobs tracked by WorkManager's database;\nthe Configuration limit is " + configuration.oZ7qYn() + '.';
    }
}
