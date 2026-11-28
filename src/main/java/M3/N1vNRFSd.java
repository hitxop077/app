package M3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd {
    public final W7Cnq5 aXYSYCVY;
    public final String eszJ2B0a;

    public N1vNRFSd(String message, W7Cnq5 snackBarVariant) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(snackBarVariant, "snackBarVariant");
        this.eszJ2B0a = message;
        this.aXYSYCVY = snackBarVariant;
    }

    public final W7Cnq5 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ N1vNRFSd(String str, W7Cnq5 w7Cnq5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? W7Cnq5.ERROR : w7Cnq5);
    }
}
