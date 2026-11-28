package g2e9ul;

import com.google.android.gms.location.DetectedActivity;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qq2TyU2J implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        DetectedActivity detectedActivity = (DetectedActivity) obj;
        DetectedActivity detectedActivity2 = (DetectedActivity) obj2;
        f5zilcb.VVpVRy.uTIfLNK0(detectedActivity);
        f5zilcb.VVpVRy.uTIfLNK0(detectedActivity2);
        int iCompareTo = Integer.valueOf(detectedActivity2.qLLw0g()).compareTo(Integer.valueOf(detectedActivity.qLLw0g()));
        return iCompareTo == 0 ? Integer.valueOf(detectedActivity.q1ORKN()).compareTo(Integer.valueOf(detectedActivity2.q1ORKN())) : iCompareTo;
    }
}
