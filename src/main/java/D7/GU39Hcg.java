package D7;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class GU39Hcg {
    public String aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final List zDWsfFRp;

    public GU39Hcg(String groupName, String flowName, boolean z10, List destination, String str) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.eszJ2B0a = groupName;
        this.aXYSYCVY = flowName;
        this.eLbhX59K = z10;
        this.zDWsfFRp = destination;
        this.ivfTYNl = str;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final List eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public final String zDWsfFRp() {
        return this.ivfTYNl;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(String groupName, String flowName) {
        this(groupName, flowName, true, CollectionsKt.arrayListOf(MY3jR.FIREBASE, MY3jR.HAWKEYE), null);
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(String groupName, String flowName, List destination) {
        this(groupName, flowName, true, destination, null);
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(destination, "destination");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(String groupName, String flowName, List destination, String vertical) {
        this(groupName, flowName, true, destination, vertical);
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
    }
}
