package kotlinx.coroutines;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class D4KLUvX implements VVpVRy {
    public final IJQvNt njNibPNp;

    public D4KLUvX(IJQvNt iJQvNt) {
        this.njNibPNp = iJQvNt;
    }

    @Override // kotlinx.coroutines.VVpVRy
    public void aXYSYCVY(Throwable th2) {
        this.njNibPNp.dispose();
    }

    public String toString() {
        return "DisposeOnCancel[" + this.njNibPNp + ']';
    }
}
