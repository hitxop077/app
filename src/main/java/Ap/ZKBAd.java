package Ap;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class ZKBAd {
    public final int aXYSYCVY;
    public final View eszJ2B0a;

    public ZKBAd(View view, int i10) {
        this.eszJ2B0a = view;
        this.aXYSYCVY = i10;
    }

    public final View aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZKBAd)) {
            return false;
        }
        ZKBAd zKBAd = (ZKBAd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, zKBAd.eszJ2B0a) && this.aXYSYCVY == zKBAd.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        View view = this.eszJ2B0a;
        return ((view == null ? 0 : view.hashCode()) * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "GmvStreakWidgetState(view=" + this.eszJ2B0a + ", revision=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ ZKBAd(View view, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : view, (i11 & 2) != 0 ? 0 : i10);
    }
}
