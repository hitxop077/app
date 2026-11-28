package p269io.ktor.utils.io;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r extends IllegalStateException {
    public /* synthetic */ AXWzg4r(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(String taskName, Throwable th2) {
        super("Concurrent " + taskName + " attempts", th2);
        Intrinsics.checkNotNullParameter(taskName, "taskName");
    }
}
