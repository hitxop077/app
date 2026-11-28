package p663vn;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements VI3TfJlk {
    public VVpVRy eszJ2B0a;

    public RFQ3AA8(VVpVRy vVpVRy) {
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
        String strEszJ2B0a = notification.eszJ2B0a();
        if (strEszJ2B0a == null || strEszJ2B0a.length() == 0 || !Bv3FS.eszJ2B0a.eszJ2B0a(notification.eszJ2B0a())) {
            return TuplesKt.to(Boolean.FALSE, "Notification deeplink is invalid");
        }
        VVpVRy vVpVRyELbhX59K = eLbhX59K();
        Boolean boolValueOf = Boolean.valueOf((vVpVRyELbhX59K == null || (pairEszJ2B0a2 = vVpVRyELbhX59K.eszJ2B0a(notification)) == null) ? true : ((Boolean) pairEszJ2B0a2.getFirst()).booleanValue());
        VVpVRy vVpVRyELbhX59K2 = eLbhX59K();
        return TuplesKt.to(boolValueOf, (vVpVRyELbhX59K2 == null || (pairEszJ2B0a = vVpVRyELbhX59K2.eszJ2B0a(notification)) == null) ? null : (String) pairEszJ2B0a.getSecond());
    }

    public /* synthetic */ RFQ3AA8(VVpVRy vVpVRy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : vVpVRy);
    }
}
