package org.jetbrains.compose.resources;

import kotlin.jvm.internal.Intrinsics;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JQAVH implements Bv3FS {
    public final String njNibPNp;

    public JQAVH(String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.njNibPNp = language;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || JQAVH.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.njNibPNp, ((JQAVH) obj).njNibPNp);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public String toString() {
        return "LanguageQualifier(language='" + this.njNibPNp + AKXHYEfN.xZgifHZkliL;
    }
}
