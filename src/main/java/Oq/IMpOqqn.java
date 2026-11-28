package Oq;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class IMpOqqn extends IOException {
    public final AAnYcst errorCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(AAnYcst errorCode) {
        super("stream was reset: " + errorCode);
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.errorCode = errorCode;
    }
}
