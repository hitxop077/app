package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CPitRVD extends IeqQhX {
    public final IeqQhX aXYSYCVY;
    public final float eLbhX59K;
    public final int ivfTYNl;
    public final float zDWsfFRp;

    public /* synthetic */ CPitRVD(IeqQhX ieqQhX, float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(ieqQhX, f10, f11, i10);
    }

    @Override // androidx.compose.ui.graphics.IeqQhX
    public RenderEffect aXYSYCVY() {
        return XlD7V.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CPitRVD)) {
            return false;
        }
        CPitRVD cPitRVD = (CPitRVD) obj;
        return this.eLbhX59K == cPitRVD.eLbhX59K && this.zDWsfFRp == cPitRVD.zDWsfFRp && RVhqXS.osx7Pl0E(this.ivfTYNl, cPitRVD.ivfTYNl) && Intrinsics.areEqual(this.aXYSYCVY, cPitRVD.aXYSYCVY);
    }

    public int hashCode() {
        IeqQhX ieqQhX = this.aXYSYCVY;
        return ((((((ieqQhX != null ? ieqQhX.hashCode() : 0) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + RVhqXS.dUI84(this.ivfTYNl);
    }

    public CPitRVD(IeqQhX ieqQhX, float f10, float f11, int i10) {
        super(null);
        this.aXYSYCVY = ieqQhX;
        this.eLbhX59K = f10;
        this.zDWsfFRp = f11;
        this.ivfTYNl = i10;
    }

    public String toString() {
        return "BlurEffect(renderEffect=" + this.aXYSYCVY + ", radiusX=" + this.eLbhX59K + ", radiusY=" + this.zDWsfFRp + gVZkz.ICLO + ((Object) RVhqXS.oZ7qYn(this.ivfTYNl)) + ')';
    }
}
