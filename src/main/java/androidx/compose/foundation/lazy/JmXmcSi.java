package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi implements androidx.compose.foundation.lazy.layout.AliKj1I {
    public final androidx.compose.foundation.lazy.layout.RkdvoZ aXYSYCVY;
    public final long eLbhX59K;
    public final VVpVRy eszJ2B0a;

    public /* synthetic */ JmXmcSi(long j10, boolean z10, VVpVRy vVpVRy, androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, z10, vVpVRy, rkdvoZ);
    }

    public static /* synthetic */ AXWzg4r ivfTYNl(JmXmcSi jmXmcSi, int i10, long j10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAndMeasure-0kLqBqw");
        }
        if ((i11 & 2) != 0) {
            j10 = jmXmcSi.eLbhX59K;
        }
        return jmXmcSi.zDWsfFRp(i10, j10);
    }

    public abstract AXWzg4r aXYSYCVY(int i10, Object obj, Object obj2, List list, long j10);

    public final androidx.compose.foundation.lazy.layout.H8UuVVi dUI84() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    @Override // androidx.compose.foundation.lazy.layout.AliKj1I
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AXWzg4r eszJ2B0a(int i10, int i11, int i12, long j10) {
        return zDWsfFRp(i10, j10);
    }

    public final long osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final AXWzg4r zDWsfFRp(int i10, long j10) {
        return aXYSYCVY(i10, this.eszJ2B0a.getKey(i10), this.eszJ2B0a.getContentType(i10), this.aXYSYCVY.yiLiUsMh(i10, j10), j10);
    }

    public JmXmcSi(long j10, boolean z10, VVpVRy vVpVRy, androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ) {
        this.eszJ2B0a = vVpVRy;
        this.aXYSYCVY = rkdvoZ;
        this.eLbhX59K = fxz8mb.RFQ3AA8.aXYSYCVY(0, z10 ? fxz8mb.AAnYcst.q1ORKN(j10) : Integer.MAX_VALUE, 0, z10 ? IntCompanionObject.MAX_VALUE : fxz8mb.AAnYcst.qLLw0g(j10), 5, null);
    }
}
