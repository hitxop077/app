package androidx.compose.runtime.livedata;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.O0DWnU;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.UvR31Td;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import androidx.lifecycle.compose.RFQ3AA8;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ RkdvoZ $lifecycleOwner;
        final /* synthetic */ FjjWA4N $state;
        final /* synthetic */ ZKBAd $this_observeAsState;

        /* JADX INFO: renamed from: androidx.compose.runtime.livedata.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0498MY3jR implements UvR31Td {
            public final /* synthetic */ RNKsLmd aXYSYCVY;
            public final /* synthetic */ ZKBAd eszJ2B0a;

            public C0498MY3jR(ZKBAd zKBAd, RNKsLmd rNKsLmd) {
                this.eszJ2B0a = zKBAd;
                this.aXYSYCVY = rNKsLmd;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.removeObserver(this.aXYSYCVY);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ZKBAd zKBAd, RkdvoZ rkdvoZ, FjjWA4N fjjWA4N) {
            super(1);
            this.$this_observeAsState = zKBAd;
            this.$lifecycleOwner = rkdvoZ;
            this.$state = fjjWA4N;
        }

        @Override // kotlin.jvm.functions.Function1
        public final UvR31Td invoke(O0DWnU o0DWnU) {
            final FjjWA4N fjjWA4N = this.$state;
            RNKsLmd rNKsLmd = new RNKsLmd() { // from class: androidx.compose.runtime.livedata.MY3jR
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    fjjWA4N.setValue(obj);
                }
            };
            this.$this_observeAsState.observe(this.$lifecycleOwner, rNKsLmd);
            return new C0498MY3jR(this.$this_observeAsState, rNKsLmd);
        }
    }

    public static final QwG7ExJ eszJ2B0a(ZKBAd zKBAd, Object obj, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(411178300, i10, -1, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:57)");
        }
        RkdvoZ rkdvoZ = (RkdvoZ) sFMiYa.gA0EO(RFQ3AA8.eLbhX59K());
        Object objSgXstV = sFMiYa.sgXstV();
        SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            if (zKBAd.isInitialized()) {
                obj = zKBAd.getValue();
            }
            objSgXstV = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        boolean zANB31q = sFMiYa.aNB31q(zKBAd) | sFMiYa.aNB31q(rkdvoZ);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new MY3jR(zKBAd, rkdvoZ, fjjWA4N);
            sFMiYa.z3luKc(objSgXstV2);
        }
        CWlPQz9u.aXYSYCVY(zKBAd, rkdvoZ, (Function1) objSgXstV2, sFMiYa, i10 & 14);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return fjjWA4N;
    }
}
