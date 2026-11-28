package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Kuh1mAB7 implements XR9Xco {
    public final AL02fFI njNibPNp;

    public Kuh1mAB7(AL02fFI provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.njNibPNp = provider;
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == VI3TfJlk.MY3jR.ON_CREATE) {
            source.getLifecycle().zDWsfFRp(this);
            this.njNibPNp.ivfTYNl();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
