package Tb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends MY3jR {
    public /* synthetic */ AAnYcst(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(String message, Throwable th2) {
        super(message, th2, "KEY_NOT_FOUND");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
