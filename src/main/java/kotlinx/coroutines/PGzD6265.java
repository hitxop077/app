package kotlinx.coroutines;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PGzD6265 {
    public final VVpVRy aXYSYCVY;
    public final Function3 eLbhX59K;
    public final Object eszJ2B0a;
    public final Throwable ivfTYNl;
    public final Object zDWsfFRp;

    public PGzD6265(Object obj, VVpVRy vVpVRy, Function3 function3, Object obj2, Throwable th2) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = vVpVRy;
        this.eLbhX59K = function3;
        this.zDWsfFRp = obj2;
        this.ivfTYNl = th2;
    }

    public static /* synthetic */ PGzD6265 aXYSYCVY(PGzD6265 pGzD6265, Object obj, VVpVRy vVpVRy, Function3 function3, Object obj2, Throwable th2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = pGzD6265.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            vVpVRy = pGzD6265.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            function3 = pGzD6265.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            obj2 = pGzD6265.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            th2 = pGzD6265.ivfTYNl;
        }
        Throwable th3 = th2;
        Function3 function4 = function3;
        return pGzD6265.eszJ2B0a(obj, vVpVRy, function4, obj2, th3);
    }

    public final boolean eLbhX59K() {
        return this.ivfTYNl != null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PGzD6265)) {
            return false;
        }
        PGzD6265 pGzD6265 = (PGzD6265) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, pGzD6265.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, pGzD6265.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, pGzD6265.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, pGzD6265.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, pGzD6265.ivfTYNl);
    }

    public final PGzD6265 eszJ2B0a(Object obj, VVpVRy vVpVRy, Function3 function3, Object obj2, Throwable th2) {
        return new PGzD6265(obj, vVpVRy, function3, obj2, th2);
    }

    public int hashCode() {
        Object obj = this.eszJ2B0a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        VVpVRy vVpVRy = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (vVpVRy == null ? 0 : vVpVRy.hashCode())) * 31;
        Function3 function3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Object obj2 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th2 = this.ivfTYNl;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.eszJ2B0a + ", cancelHandler=" + this.aXYSYCVY + ", onCancellation=" + this.eLbhX59K + ", idempotentResume=" + this.zDWsfFRp + ", cancelCause=" + this.ivfTYNl + ')';
    }

    public final void zDWsfFRp(VI3TfJlk vI3TfJlk, Throwable th2) {
        VVpVRy vVpVRy = this.aXYSYCVY;
        if (vVpVRy != null) {
            vI3TfJlk.qLLw0g(vVpVRy, th2);
        }
        Function3 function3 = this.eLbhX59K;
        if (function3 != null) {
            vI3TfJlk.q1ORKN(function3, th2, this.eszJ2B0a);
        }
    }

    public /* synthetic */ PGzD6265(Object obj, VVpVRy vVpVRy, Function3 function3, Object obj2, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? null : vVpVRy, (i10 & 4) != 0 ? null : function3, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th2);
    }
}
