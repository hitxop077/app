package dagger.hilt.android.internal.lifecycle;

import java.io.Closeable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class MY3jR implements Closeable, AutoCloseable {
    public final /* synthetic */ RetainedLifecycleImpl njNibPNp;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.njNibPNp.dispatchOnCleared();
    }
}
