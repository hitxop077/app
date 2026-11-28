package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class HTDmd extends p257ib.Gyx10a implements IJQvNt, HUwff {
    public GJpNs6 zYD7SXW6;

    @Override // kotlinx.coroutines.HUwff
    public XaeRKn aXYSYCVY() {
        return null;
    }

    public abstract void bsO5Vo(Throwable th2);

    @Override // kotlinx.coroutines.IJQvNt
    public void dispose() {
        oyaOvpOs().rD35B(this);
    }

    @Override // kotlinx.coroutines.HUwff
    public boolean isActive() {
        return true;
    }

    public abstract boolean n84TFkA9();

    public final GJpNs6 oyaOvpOs() {
        GJpNs6 gJpNs6 = this.zYD7SXW6;
        if (gJpNs6 != null) {
            return gJpNs6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        return null;
    }

    public final void sMxPLer(GJpNs6 gJpNs6) {
        this.zYD7SXW6 = gJpNs6;
    }

    @Override // p257ib.Gyx10a
    public String toString() {
        return FsJiNjAN.eszJ2B0a(this) + '@' + FsJiNjAN.aXYSYCVY(this) + "[job@" + FsJiNjAN.aXYSYCVY(oyaOvpOs()) + ']';
    }
}
