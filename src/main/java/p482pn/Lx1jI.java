package p482pn;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements Serializable {
    private final int imageUri;
    private final String text;

    public Lx1jI(int i10, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.imageUri = i10;
        this.text = text;
    }

    public static /* synthetic */ Lx1jI copy$default(Lx1jI lx1jI, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = lx1jI.imageUri;
        }
        if ((i11 & 2) != 0) {
            str = lx1jI.text;
        }
        return lx1jI.copy(i10, str);
    }

    public final int component1() {
        return this.imageUri;
    }

    public final String component2() {
        return this.text;
    }

    public final Lx1jI copy(int i10, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Lx1jI(i10, text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return this.imageUri == lx1jI.imageUri && Intrinsics.areEqual(this.text, lx1jI.text);
    }

    public final int getImageUri() {
        return this.imageUri;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (Integer.hashCode(this.imageUri) * 31) + this.text.hashCode();
    }

    public String toString() {
        return "Pointer(imageUri=" + this.imageUri + ", text=" + this.text + ")";
    }
}
