package p579t;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public static /* synthetic */ ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 eLbhX59K(JQAVH jqavh, String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        if ((i12 & 8) != 0) {
            z10 = false;
        }
        return jqavh.aXYSYCVY(str, i10, i11, z10);
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 aXYSYCVY(String processName, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 rfq3aa8EszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.eszJ2B0a().ivfTYNl(processName).zDWsfFRp(i10).eLbhX59K(i11).aXYSYCVY(z10).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(rfq3aa8EszJ2B0a, "builder()\n      .setProc…ltProcess)\n      .build()");
        return rfq3aa8EszJ2B0a;
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 eszJ2B0a(String processName, int i10, int i11) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        return eLbhX59K(this, processName, i10, i11, false, 8, null);
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 ivfTYNl(Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        int iMyPid = Process.myPid();
        Iterator it2 = zDWsfFRp(context).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8) next).eLbhX59K() != iMyPid);
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 rfq3aa8 = (ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8) next;
        return rfq3aa8 == null ? eLbhX59K(this, osx7Pl0E(), iMyPid, 0, false, 12, null) : rfq3aa8;
    }

    public final String osx7Pl0E() {
        String processName;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33) {
            return (i10 < 28 || (processName = Application.getProcessName()) == null) ? "" : processName;
        }
        String strMyProcessName = Process.myProcessName();
        Intrinsics.checkNotNullExpressionValue(strMyProcessName, "{\n      Process.myProcessName()\n    }");
        return strMyProcessName;
    }

    public final List zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i10) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            arrayList2.add(ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.eszJ2B0a().ivfTYNl(runningAppProcessInfo.processName).zDWsfFRp(runningAppProcessInfo.pid).eLbhX59K(runningAppProcessInfo.importance).aXYSYCVY(Intrinsics.areEqual(runningAppProcessInfo.processName, str)).eszJ2B0a());
        }
        return arrayList2;
    }
}
