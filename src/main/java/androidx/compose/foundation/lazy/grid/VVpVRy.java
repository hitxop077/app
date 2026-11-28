package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy implements Bv3FS {
    public final JQAVH aXYSYCVY;
    public final androidx.compose.foundation.lazy.layout.H8UuVVi eLbhX59K;
    public final AfGFIA eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $index;
        final /* synthetic */ Object $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, Object obj, int i11) {
            super(2);
            this.$index = i10;
            this.$key = obj;
            this.$$changed = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            VVpVRy.this.Item(this.$index, this.$key, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $index;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10) {
            super(2);
            this.$index = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(726189336, i10, -1, "androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl.Item.<anonymous> (LazyGridItemProvider.kt:76)");
            }
            JQAVH jqavh = VVpVRy.this.aXYSYCVY;
            int i11 = this.$index;
            androidx.compose.foundation.lazy.layout.LNd998w.MY3jR mY3jR = jqavh.q1ORKN().get(i11);
            ((HicDZW) mY3jR.eLbhX59K()).eszJ2B0a().invoke(VI3TfJlk.eszJ2B0a, Integer.valueOf(i11 - mY3jR.aXYSYCVY()), sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public VVpVRy(AfGFIA afGFIA, JQAVH jqavh, androidx.compose.foundation.lazy.layout.H8UuVVi h8UuVVi) {
        this.eszJ2B0a = afGFIA;
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = h8UuVVi;
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public void Item(int i10, Object obj, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        int i12;
        int i13;
        Object obj2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1493551140);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(obj) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(this) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            i13 = i10;
            obj2 = obj;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1493551140, i12, -1, "androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl.Item (LazyGridItemProvider.kt:74)");
            }
            i13 = i10;
            obj2 = obj;
            androidx.compose.foundation.lazy.layout.ZKBAd.eszJ2B0a(obj2, i13, this.eszJ2B0a.mK94T(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(726189336, true, new MY3jR(i10), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 14) | 3072 | ((i12 << 3) & 112));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(i13, obj2, i11));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VVpVRy) {
            return Intrinsics.areEqual(this.aXYSYCVY, ((VVpVRy) obj).aXYSYCVY);
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.grid.Bv3FS
    public androidx.compose.foundation.lazy.layout.H8UuVVi eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public Object getContentType(int i10) {
        return this.aXYSYCVY.qLLw0g(i10);
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public int getIndex(Object obj) {
        return eszJ2B0a().getIndex(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public int getItemCount() {
        return this.aXYSYCVY.uTIfLNK0();
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public Object getKey(int i10) {
        Object key = eszJ2B0a().getKey(i10);
        return key == null ? this.aXYSYCVY.uYRSwDm(i10) : key;
    }

    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }

    @Override // androidx.compose.foundation.lazy.grid.Bv3FS
    public Qq2TyU2J zDWsfFRp() {
        return this.aXYSYCVY.rJCQt16();
    }
}
