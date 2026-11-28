package androidx.compose.ui.text.font;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S extends VI3TfJlk {
    public final ZTkvew3 pz7TsV;

    public I1KGSb0S(ZTkvew3 zTkvew3) {
        super(true, null);
        this.pz7TsV = zTkvew3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I1KGSb0S) && Intrinsics.areEqual(this.pz7TsV, ((I1KGSb0S) obj).pz7TsV);
    }

    public int hashCode() {
        return this.pz7TsV.hashCode();
    }

    public String toString() {
        return "LoadedFontFamily(typeface=" + this.pz7TsV + ')';
    }

    public final ZTkvew3 yxejkub() {
        return this.pz7TsV;
    }
}
