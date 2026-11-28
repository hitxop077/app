package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class B7egvu implements XR9Xco {
    public final VVpVRy njNibPNp;

    public B7egvu(VVpVRy generatedAdapter) {
        Intrinsics.checkNotNullParameter(generatedAdapter, "generatedAdapter");
        this.njNibPNp = generatedAdapter;
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        this.njNibPNp.eszJ2B0a(source, event, false, null);
        this.njNibPNp.eszJ2B0a(source, event, true, null);
    }
}
