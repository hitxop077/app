package p344l6;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends Throwable {
    private final String errorCode;

    public MY3jR() {
        this.errorCode = "UNKNOWN";
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public MY3jR(String str) {
        super(str);
        this.errorCode = "UNKNOWN";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(String str, String errorCode) {
        super(str);
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.errorCode = errorCode;
    }
}
