package androidx.datastore.core;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc extends ItX6BnZf {
    public final Throwable aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NUIvmoc(Throwable finalException) {
        super(IntCompanionObject.MAX_VALUE, null);
        Intrinsics.checkNotNullParameter(finalException, "finalException");
        this.aXYSYCVY = finalException;
    }

    public final Throwable aXYSYCVY() {
        return this.aXYSYCVY;
    }
}
