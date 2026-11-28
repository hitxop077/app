package p579t;

import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p490q0.LNd998w;
import p490q0.XbU7b;
import p727y.HicDZW;
import p727y.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements XbU7b {
    public final U080F eszJ2B0a;

    public N1vNRFSd(U080F userMetadata) {
        Intrinsics.checkNotNullParameter(userMetadata, "userMetadata");
        this.eszJ2B0a = userMetadata;
    }

    @Override // p490q0.XbU7b
    public void eszJ2B0a(p490q0.N1vNRFSd rolloutsState) {
        Intrinsics.checkNotNullParameter(rolloutsState, "rolloutsState");
        U080F u080f = this.eszJ2B0a;
        Set setAXYSYCVY = rolloutsState.aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(setAXYSYCVY, "rolloutsState.rolloutAssignments");
        Set<LNd998w> set = setAXYSYCVY;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (LNd998w lNd998w : set) {
            arrayList.add(HicDZW.aXYSYCVY(lNd998w.zDWsfFRp(), lNd998w.aXYSYCVY(), lNd998w.eLbhX59K(), lNd998w.osx7Pl0E(), lNd998w.ivfTYNl()));
        }
        u080f.jAM6dcNA(arrayList);
        W7Cnq5.osx7Pl0E().aXYSYCVY("Updated Crashlytics Rollout State");
    }
}
