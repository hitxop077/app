package Gb;

import V9.CuakH3s9;
import Z9.Ic4QO;
import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F {
    public static final void aXYSYCVY(xu.N1vNRFSd adapter) {
        Intrinsics.checkNotNullParameter(adapter, "$adapter");
        adapter.notifyDataSetChanged();
    }

    public static void eLbhX59K(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        final xu.N1vNRFSd n1vNRFSd = CuakH3s9.iQPti;
        if (n1vNRFSd == null) {
            return;
        }
        n1vNRFSd.fdmP9GD.clear();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = list.get(i10);
            i10++;
            arrayList.add(((InstalledAppMetaData) obj).getPackageName());
        }
        Iterator it2 = CollectionsKt.distinct(arrayList).iterator();
        while (it2.hasNext()) {
            n1vNRFSd.fdmP9GD.add((String) it2.next());
        }
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new Runnable() { // from class: Gb.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    U080F.zDWsfFRp(n1vNRFSd);
                }
            });
        }
    }

    public static void eszJ2B0a(ArrayList list) {
        final xu.N1vNRFSd n1vNRFSd;
        Intrinsics.checkNotNullParameter(list, "list");
        Ic4QO ic4QO = N5ObrQe.b21f;
        if (ic4QO == null || (n1vNRFSd = ic4QO.sMxPLer) == null) {
            return;
        }
        n1vNRFSd.fdmP9GD.clear();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = list.get(i10);
            i10++;
            arrayList.add(((InstalledAppMetaData) obj).getPackageName());
        }
        Iterator it2 = CollectionsKt.distinct(arrayList).iterator();
        while (it2.hasNext()) {
            n1vNRFSd.fdmP9GD.add((String) it2.next());
        }
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new Runnable() { // from class: Gb.SFMiYa
                @Override // java.lang.Runnable
                public final void run() {
                    U080F.aXYSYCVY(n1vNRFSd);
                }
            });
        }
    }

    public static final void zDWsfFRp(xu.N1vNRFSd adapter) {
        Intrinsics.checkNotNullParameter(adapter, "$adapter");
        adapter.notifyDataSetChanged();
    }
}
