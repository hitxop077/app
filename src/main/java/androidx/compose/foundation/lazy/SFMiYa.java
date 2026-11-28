package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.ZKBAd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa implements VVpVRy {
    public final Lx1jI aXYSYCVY;
    public final LNd998w eLbhX59K;
    public final PGzD6265 eszJ2B0a;
    public final androidx.compose.foundation.lazy.layout.H8UuVVi zDWsfFRp;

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
            SFMiYa.this.Item(this.$index, this.$key, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-824725566, i10, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item.<anonymous> (LazyListItemProvider.kt:77)");
            }
            Lx1jI lx1jI = SFMiYa.this.aXYSYCVY;
            int i11 = this.$index;
            SFMiYa sFMiYa2 = SFMiYa.this;
            androidx.compose.foundation.lazy.layout.LNd998w.MY3jR mY3jR = lx1jI.q1ORKN().get(i11);
            ((JQAVH) mY3jR.eLbhX59K()).eszJ2B0a().invoke(sFMiYa2.aXYSYCVY(), Integer.valueOf(i11 - mY3jR.aXYSYCVY()), sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public SFMiYa(PGzD6265 pGzD6265, Lx1jI lx1jI, LNd998w lNd998w, androidx.compose.foundation.lazy.layout.H8UuVVi h8UuVVi) {
        this.eszJ2B0a = pGzD6265;
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = lNd998w;
        this.zDWsfFRp = h8UuVVi;
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public void Item(int i10, Object obj, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        int i12;
        int i13;
        Object obj2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-462424778);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-462424778, i12, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item (LazyListItemProvider.kt:75)");
            }
            i13 = i10;
            obj2 = obj;
            ZKBAd.eszJ2B0a(obj2, i13, this.eszJ2B0a.eTQUrp(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-824725566, true, new MY3jR(i10), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 14) | 3072 | ((i12 << 3) & 112));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(i13, obj2, i11));
        }
    }

    @Override // androidx.compose.foundation.lazy.VVpVRy
    public LNd998w aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.foundation.lazy.VVpVRy
    public List eLbhX59K() {
        return this.aXYSYCVY.yxejkub();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SFMiYa) {
            return Intrinsics.areEqual(this.aXYSYCVY, ((SFMiYa) obj).aXYSYCVY);
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.VVpVRy
    public androidx.compose.foundation.lazy.layout.H8UuVVi eszJ2B0a() {
        return this.zDWsfFRp;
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
}
