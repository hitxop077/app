package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BB13E1gA extends BcXKTU {
    public final long eszJ2B0a;

    public /* synthetic */ BB13E1gA(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    @Override // androidx.compose.ui.graphics.BcXKTU
    /* JADX INFO: renamed from: applyTo-Pq9zytI, reason: not valid java name */
    public void mo201applyToPq9zytI(long j10, PEHS84h pEHS84h, float f10) {
        long jUTIfLNK0;
        pEHS84h.eLbhX59K(1.0f);
        if (f10 == 1.0f) {
            jUTIfLNK0 = this.eszJ2B0a;
        } else {
            long j11 = this.eszJ2B0a;
            jUTIfLNK0 = ANa7XE.uTIfLNK0(j11, ANa7XE.mTWLV(j11) * f10, 0.0f, 0.0f, 0.0f, 14, null);
        }
        pEHS84h.rtsRj(jUTIfLNK0);
        if (pEHS84h.sMxPLer() != null) {
            pEHS84h.gA0EO(null);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BB13E1gA) && ANa7XE.yxejkub(this.eszJ2B0a, ((BB13E1gA) obj).eszJ2B0a);
    }

    public final long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ANa7XE.n84TFkA9(this.eszJ2B0a);
    }

    public String toString() {
        return "SolidColor(value=" + ((Object) ANa7XE.bsO5Vo(this.eszJ2B0a)) + ')';
    }

    public BB13E1gA(long j10) {
        super(null);
        this.eszJ2B0a = j10;
    }
}
