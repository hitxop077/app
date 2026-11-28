package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements XR9Xco {
    public final VVpVRy[] njNibPNp;

    public LNd998w(VVpVRy[] generatedAdapters) {
        Intrinsics.checkNotNullParameter(generatedAdapters, "generatedAdapters");
        this.njNibPNp = generatedAdapters;
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J();
        for (VVpVRy vVpVRy : this.njNibPNp) {
            vVpVRy.eszJ2B0a(source, event, false, qq2TyU2J);
        }
        for (VVpVRy vVpVRy2 : this.njNibPNp) {
            vVpVRy2.eszJ2B0a(source, event, true, qq2TyU2J);
        }
    }
}
