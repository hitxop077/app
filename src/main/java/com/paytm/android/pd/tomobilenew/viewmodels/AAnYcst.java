package com.paytm.android.pd.tomobilenew.viewmodels;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final List eszJ2B0a;

    public AAnYcst(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.eszJ2B0a = list;
    }

    public final List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
    }

    public final AAnYcst eszJ2B0a(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new AAnYcst(list);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "ContactData(list=" + this.eszJ2B0a + ")";
    }
}
