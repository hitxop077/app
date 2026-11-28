package p072c8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class EzDLb {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public EzDLb(String title, String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        this.eszJ2B0a = title;
        this.aXYSYCVY = message;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EzDLb)) {
            return false;
        }
        EzDLb ezDLb = (EzDLb) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, ezDLb.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, ezDLb.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ErrorUiModel(title=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ")";
    }
}
