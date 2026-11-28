package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f implements XR9Xco, AutoCloseable {
    public boolean gmzPK;
    public final String njNibPNp;
    public final FsJiNjAN vo5p9AUA;

    public ECK8f(String key, FsJiNjAN handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.njNibPNp = key;
        this.vo5p9AUA = handle;
    }

    public final boolean dUI84() {
        return this.gmzPK;
    }

    public final void eszJ2B0a(sw8h7mi.W7Cnq5 registry, VI3TfJlk lifecycle) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (this.gmzPK) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.gmzPK = true;
        lifecycle.eszJ2B0a(this);
        registry.eLbhX59K(this.njNibPNp, this.vo5p9AUA.aXYSYCVY());
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == VI3TfJlk.MY3jR.ON_DESTROY) {
            this.gmzPK = false;
            source.getLifecycle().zDWsfFRp(this);
        }
    }

    public final FsJiNjAN osx7Pl0E() {
        return this.vo5p9AUA;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}
