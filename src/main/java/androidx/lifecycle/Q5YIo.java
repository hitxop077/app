package androidx.lifecycle;

import java.io.Closeable;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q5YIo {
    private final bwv65fs.W7Cnq5 impl = new bwv65fs.W7Cnq5();

    public final void addCloseable(String key, AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        bwv65fs.W7Cnq5 w7Cnq5 = this.impl;
        if (w7Cnq5 != null) {
            w7Cnq5.ivfTYNl(key, closeable);
        }
    }

    public final void clear$lifecycle_viewmodel_release() {
        bwv65fs.W7Cnq5 w7Cnq5 = this.impl;
        if (w7Cnq5 != null) {
            w7Cnq5.osx7Pl0E();
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        bwv65fs.W7Cnq5 w7Cnq5 = this.impl;
        if (w7Cnq5 != null) {
            return (T) w7Cnq5.oZ7qYn(key);
        }
        return null;
    }

    public void addCloseable(AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        bwv65fs.W7Cnq5 w7Cnq5 = this.impl;
        if (w7Cnq5 != null) {
            w7Cnq5.zDWsfFRp(closeable);
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced by `AutoCloseable` overload.")
    public /* synthetic */ void addCloseable(Closeable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        bwv65fs.W7Cnq5 w7Cnq5 = this.impl;
        if (w7Cnq5 != null) {
            w7Cnq5.zDWsfFRp(closeable);
        }
    }

    public void onCleared() {
    }
}
