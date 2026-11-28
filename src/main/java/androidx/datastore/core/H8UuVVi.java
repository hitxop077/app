package androidx.datastore.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class H8UuVVi extends ItX6BnZf {
    public final Throwable aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H8UuVVi(Throwable readException, int i10) {
        super(i10, null);
        Intrinsics.checkNotNullParameter(readException, "readException");
        this.aXYSYCVY = readException;
    }

    public final Throwable aXYSYCVY() {
        return this.aXYSYCVY;
    }
}
