package p447oi;

import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XbU7b {
    public final View aXYSYCVY;
    public final boolean eLbhX59K;
    public final View eszJ2B0a;

    public XbU7b(View view, View view2, boolean z10) {
        this.eszJ2B0a = view;
        this.aXYSYCVY = view2;
        this.eLbhX59K = z10;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final View eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && this.eLbhX59K == xbU7b.eLbhX59K;
    }

    public final View eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        View view = this.eszJ2B0a;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        View view2 = this.aXYSYCVY;
        return ((iHashCode + (view2 != null ? view2.hashCode() : 0)) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "RevampTxnListingChrome(bottomLoader=" + this.eszJ2B0a + ", overlayError=" + this.aXYSYCVY + ", legacyLoaderUsesSurface1=" + this.eLbhX59K + ")";
    }

    public /* synthetic */ XbU7b(View view, View view2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : view, (i10 & 2) != 0 ? null : view2, (i10 & 4) != 0 ? false : z10);
    }
}
