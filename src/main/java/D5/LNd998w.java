package D5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends Exception {
    public final String zzzipaaa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(String reason, Throwable cause) {
        super(reason, cause);
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.zzzipaaa = reason;
    }

    public final String zzzipaaa() {
        return this.zzzipaaa;
    }
}
