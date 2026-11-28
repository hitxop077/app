package g2e9ul;

import com.google.android.gms.location.ActivityTransition;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ItX6BnZf implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ActivityTransition activityTransition = (ActivityTransition) obj;
        ActivityTransition activityTransition2 = (ActivityTransition) obj2;
        f5zilcb.VVpVRy.uTIfLNK0(activityTransition);
        f5zilcb.VVpVRy.uTIfLNK0(activityTransition2);
        int iQLLw0g = activityTransition.qLLw0g();
        int iQLLw0g2 = activityTransition2.qLLw0g();
        if (iQLLw0g != iQLLw0g2) {
            return iQLLw0g >= iQLLw0g2 ? 1 : -1;
        }
        int iQ1ORKN = activityTransition.q1ORKN();
        int iQ1ORKN2 = activityTransition2.q1ORKN();
        if (iQ1ORKN == iQ1ORKN2) {
            return 0;
        }
        return iQ1ORKN >= iQ1ORKN2 ? 1 : -1;
    }
}
