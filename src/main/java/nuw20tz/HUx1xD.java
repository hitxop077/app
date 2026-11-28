package nuw20tz;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HUx1xD extends androidx.camera.core.AAnYcst {
    public final AtomicBoolean zYD7SXW6;

    public HUx1xD(androidx.camera.core.LNd998w lNd998w) {
        super(lNd998w);
        this.zYD7SXW6 = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.AAnYcst, androidx.camera.core.LNd998w, java.lang.AutoCloseable
    public void close() {
        if (this.zYD7SXW6.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
