package ap6shhu;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco extends H8UuVVi {
    public XR9Xco(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // ap6shhu.H8UuVVi
    public final boolean aXYSYCVY() {
        return true;
    }

    @Override // ap6shhu.H8UuVVi
    public final void eszJ2B0a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            zDWsfFRp(null);
        } else {
            eLbhX59K(new LksRT6(4, "Invalid response to one way request", null));
        }
    }
}
