package p663vn;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements VI3TfJlk {
    public VVpVRy eszJ2B0a;

    public XbU7b(VVpVRy vVpVRy) {
        this.eszJ2B0a = vVpVRy;
    }

    @Override // p663vn.VVpVRy
    public void aXYSYCVY(VVpVRy vVpVRy) {
        this.eszJ2B0a = vVpVRy;
    }

    public VVpVRy eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // p663vn.VVpVRy
    public Pair eszJ2B0a(MY3jR notification) {
        Pair pairEszJ2B0a;
        Pair pairEszJ2B0a2;
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (notification.eLbhX59K() != null && (StringsKt.isBlank(notification.eLbhX59K()) || !Bv3FS.eszJ2B0a.eszJ2B0a(notification.eLbhX59K()))) {
            return TuplesKt.to(Boolean.FALSE, "Notification imageUrl is invalid");
        }
        VVpVRy vVpVRyELbhX59K = eLbhX59K();
        Boolean boolValueOf = Boolean.valueOf((vVpVRyELbhX59K == null || (pairEszJ2B0a2 = vVpVRyELbhX59K.eszJ2B0a(notification)) == null) ? true : ((Boolean) pairEszJ2B0a2.getFirst()).booleanValue());
        VVpVRy vVpVRyELbhX59K2 = eLbhX59K();
        return TuplesKt.to(boolValueOf, (vVpVRyELbhX59K2 == null || (pairEszJ2B0a = vVpVRyELbhX59K2.eszJ2B0a(notification)) == null) ? null : (String) pairEszJ2B0a.getSecond());
    }

    public /* synthetic */ XbU7b(VVpVRy vVpVRy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : vVpVRy);
    }
}
