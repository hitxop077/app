package androidx.work.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I implements IMpOqqn {
    public final IMpOqqn aXYSYCVY;
    public final Object eLbhX59K;

    public AliKj1I(IMpOqqn delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.aXYSYCVY = delegate;
        this.eLbhX59K = new Object();
    }

    @Override // androidx.work.impl.IMpOqqn
    public RkdvoZ eLbhX59K(weea2.VVpVRy id2) {
        RkdvoZ rkdvoZELbhX59K;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.eLbhX59K) {
            rkdvoZELbhX59K = this.aXYSYCVY.eLbhX59K(id2);
        }
        return rkdvoZELbhX59K;
    }

    @Override // androidx.work.impl.IMpOqqn
    public boolean eszJ2B0a(weea2.VVpVRy id2) {
        boolean zEszJ2B0a;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.eLbhX59K) {
            zEszJ2B0a = this.aXYSYCVY.eszJ2B0a(id2);
        }
        return zEszJ2B0a;
    }

    @Override // androidx.work.impl.IMpOqqn
    public List remove(String workSpecId) {
        List listRemove;
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        synchronized (this.eLbhX59K) {
            listRemove = this.aXYSYCVY.remove(workSpecId);
        }
        return listRemove;
    }

    @Override // androidx.work.impl.IMpOqqn
    public RkdvoZ zDWsfFRp(weea2.VVpVRy id2) {
        RkdvoZ rkdvoZZDWsfFRp;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.eLbhX59K) {
            rkdvoZZDWsfFRp = this.aXYSYCVY.zDWsfFRp(id2);
        }
        return rkdvoZZDWsfFRp;
    }
}
