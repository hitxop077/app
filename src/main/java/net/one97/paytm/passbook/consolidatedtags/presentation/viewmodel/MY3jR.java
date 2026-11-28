package net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public final int aXYSYCVY;
    public final boolean eLbhX59K;
    public final List eszJ2B0a;

    public MY3jR(List tabs, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        this.eszJ2B0a = tabs;
        this.aXYSYCVY = i10;
        this.eLbhX59K = z10;
    }

    public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, List list, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = mY3jR.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            i10 = mY3jR.aXYSYCVY;
        }
        if ((i11 & 4) != 0) {
            z10 = mY3jR.eLbhX59K;
        }
        return mY3jR.eszJ2B0a(list, i10, z10);
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
    }

    public final MY3jR eszJ2B0a(List tabs, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        return new MY3jR(tabs, i10, z10);
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "InstrumentFilterState(tabs=" + this.eszJ2B0a + ", selectedIndex=" + this.aXYSYCVY + ", isLoading=" + this.eLbhX59K + ")";
    }

    public final List zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ MY3jR(List list, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? CollectionsKt.emptyList() : list, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? true : z10);
    }
}
