package androidx.work.impl.utils;

import android.os.Build;
import androidx.work.CWlPQz9u;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public static final weea2.JmXmcSi aXYSYCVY(weea2.JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        androidx.work.N1vNRFSd n1vNRFSd = workSpec.zPJpxWz;
        String str = workSpec.eLbhX59K;
        if (Intrinsics.areEqual(str, ConstraintTrackingWorker.class.getName()) || !(n1vNRFSd.oZ7qYn() || n1vNRFSd.qLLw0g())) {
            return workSpec;
        }
        androidx.work.XbU7b xbU7bEszJ2B0a = new androidx.work.XbU7b.MY3jR().eLbhX59K(workSpec.ivfTYNl).q1ORKN("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str).eszJ2B0a();
        String name = ConstraintTrackingWorker.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "name");
        return weea2.JmXmcSi.ivfTYNl(workSpec, null, null, name, null, xbU7bEszJ2B0a, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
    }

    public static final weea2.JmXmcSi eLbhX59K(weea2.JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        boolean zZPJpxWz = workSpec.ivfTYNl.zPJpxWz("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean zZPJpxWz2 = workSpec.ivfTYNl.zPJpxWz("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean zZPJpxWz3 = workSpec.ivfTYNl.zPJpxWz("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (zZPJpxWz || !zZPJpxWz2 || !zZPJpxWz3) {
            return workSpec;
        }
        return weea2.JmXmcSi.ivfTYNl(workSpec, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", null, new androidx.work.XbU7b.MY3jR().eLbhX59K(workSpec.ivfTYNl).q1ORKN("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", workSpec.eLbhX59K).eszJ2B0a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
    }

    public static final void eszJ2B0a(WorkDatabase workDatabase, androidx.work.RFQ3AA8 configuration, androidx.work.impl.EY5bX continuation) {
        int i10;
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        List listMutableListOf = CollectionsKt.mutableListOf(continuation);
        int i11 = 0;
        while (!listMutableListOf.isEmpty()) {
            androidx.work.impl.EY5bX eY5bX = (androidx.work.impl.EY5bX) CollectionsKt.removeLast(listMutableListOf);
            List listZPJpxWz = eY5bX.zPJpxWz();
            Intrinsics.checkNotNullExpressionValue(listZPJpxWz, "current.work");
            List list = listZPJpxWz;
            if ((list instanceof Collection) && list.isEmpty()) {
                i10 = 0;
            } else {
                Iterator it2 = list.iterator();
                i10 = 0;
                while (it2.hasNext()) {
                    if (((CWlPQz9u) it2.next()).zDWsfFRp().zPJpxWz.dUI84() && (i10 = i10 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i11 += i10;
            List listRjljd6i = eY5bX.rjljd6i();
            if (listRjljd6i != null) {
                listMutableListOf.addAll(listRjljd6i);
            }
        }
        if (i11 == 0) {
            return;
        }
        int iJAM6dcNA = workDatabase.bsO5Vo().jAM6dcNA();
        int iAXYSYCVY = configuration.aXYSYCVY();
        if (iJAM6dcNA + i11 <= iAXYSYCVY) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + iAXYSYCVY + ";\nalready enqueued count: " + iJAM6dcNA + ";\ncurrent enqueue operation count: " + i11 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    public static final weea2.JmXmcSi zDWsfFRp(List schedulers, weea2.JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(schedulers, "schedulers");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        weea2.JmXmcSi jmXmcSiELbhX59K = eLbhX59K(workSpec);
        return Build.VERSION.SDK_INT < 26 ? aXYSYCVY(jmXmcSiELbhX59K) : jmXmcSiELbhX59K;
    }
}
