package p663vn;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements VVpVRy {
    public final Set aXYSYCVY;
    public VVpVRy eLbhX59K;
    public final Map eszJ2B0a;

    public AAnYcst(Map parameters, Set usedParameters, VVpVRy vVpVRy) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(usedParameters, "usedParameters");
        this.eszJ2B0a = parameters;
        this.aXYSYCVY = usedParameters;
        this.eLbhX59K = vVpVRy;
    }

    public VVpVRy eLbhX59K() {
        return this.eLbhX59K;
    }

    @Override // p663vn.VVpVRy
    public Pair eszJ2B0a(MY3jR notification) {
        Pair pairEszJ2B0a;
        Pair pairEszJ2B0a2;
        Intrinsics.checkNotNullParameter(notification, "notification");
        Set setKeySet = this.eszJ2B0a.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator it2 = setKeySet.iterator();
            while (it2.hasNext()) {
                if (!this.aXYSYCVY.contains((String) it2.next())) {
                    return TuplesKt.to(Boolean.FALSE, "Not all parameters are used in the notification");
                }
            }
        }
        VVpVRy vVpVRyELbhX59K = eLbhX59K();
        Boolean boolValueOf = Boolean.valueOf((vVpVRyELbhX59K == null || (pairEszJ2B0a2 = vVpVRyELbhX59K.eszJ2B0a(notification)) == null) ? true : ((Boolean) pairEszJ2B0a2.getFirst()).booleanValue());
        VVpVRy vVpVRyELbhX59K2 = eLbhX59K();
        return TuplesKt.to(boolValueOf, (vVpVRyELbhX59K2 == null || (pairEszJ2B0a = vVpVRyELbhX59K2.eszJ2B0a(notification)) == null) ? null : (String) pairEszJ2B0a.getSecond());
    }

    public /* synthetic */ AAnYcst(Map map, Set set, VVpVRy vVpVRy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, set, (i10 & 4) != 0 ? null : vVpVRy);
    }
}
