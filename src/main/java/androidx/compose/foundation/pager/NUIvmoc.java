package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.ZKBAd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc implements androidx.compose.foundation.lazy.layout.JmXmcSi {
    public final androidx.compose.foundation.lazy.layout.U080F aXYSYCVY;
    public final androidx.compose.foundation.lazy.layout.H8UuVVi eLbhX59K;
    public final AliKj1I eszJ2B0a;
    public final XR9Xco zDWsfFRp = XR9Xco.eszJ2B0a;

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
            NUIvmoc.this.Item(this.$index, this.$key, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1142237095, i10, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item.<anonymous> (LazyLayoutPager.kt:208)");
            }
            androidx.compose.foundation.lazy.layout.U080F u080f = NUIvmoc.this.aXYSYCVY;
            int i11 = this.$index;
            NUIvmoc nUIvmoc = NUIvmoc.this;
            androidx.compose.foundation.lazy.layout.LNd998w.MY3jR mY3jR = u080f.q1ORKN().get(i11);
            ((Bv3FS) mY3jR.eLbhX59K()).eszJ2B0a().invoke(nUIvmoc.zDWsfFRp, Integer.valueOf(i11 - mY3jR.aXYSYCVY()), sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public NUIvmoc(AliKj1I aliKj1I, androidx.compose.foundation.lazy.layout.U080F u080f, androidx.compose.foundation.lazy.layout.H8UuVVi h8UuVVi) {
        this.eszJ2B0a = aliKj1I;
        this.aXYSYCVY = u080f;
        this.eLbhX59K = h8UuVVi;
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public void Item(int i10, Object obj, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        int i12;
        int i13;
        Object obj2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1201380429);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1201380429, i12, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item (LazyLayoutPager.kt:206)");
            }
            i13 = i10;
            obj2 = obj;
            ZKBAd.eszJ2B0a(obj2, i13, this.eszJ2B0a.d3penA(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1142237095, true, new MY3jR(i10), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 14) | 3072 | ((i12 << 3) & 112));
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
        if (obj instanceof NUIvmoc) {
            return Intrinsics.areEqual(this.aXYSYCVY, ((NUIvmoc) obj).aXYSYCVY);
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public int getIndex(Object obj) {
        return this.eLbhX59K.getIndex(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public int getItemCount() {
        return this.aXYSYCVY.uTIfLNK0();
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public Object getKey(int i10) {
        Object key = this.eLbhX59K.getKey(i10);
        return key == null ? this.aXYSYCVY.uYRSwDm(i10) : key;
    }

    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }
}
