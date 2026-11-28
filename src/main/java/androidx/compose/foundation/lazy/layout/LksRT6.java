package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.layout.AjKBk;
import androidx.compose.ui.layout.BcXKTU;
import androidx.compose.ui.layout.Wg91SLQ;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function0<JmXmcSi> $itemProvider;
        final /* synthetic */ Function2<RkdvoZ, fxz8mb.AAnYcst, androidx.compose.ui.layout.O0DWnU> $measurePolicy;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Qq2TyU2J $prefetchState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function0<? extends JmXmcSi> function0, androidx.compose.ui.JQAVH jqavh, Qq2TyU2J qq2TyU2J, Function2<? super RkdvoZ, ? super fxz8mb.AAnYcst, ? extends androidx.compose.ui.layout.O0DWnU> function2, int i10, int i11) {
            super(2);
            this.$itemProvider = function0;
            this.$modifier = jqavh;
            this.$prefetchState = qq2TyU2J;
            this.$measurePolicy = function2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            LksRT6.eszJ2B0a(this.$itemProvider, this.$modifier, this.$prefetchState, this.$measurePolicy, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ QwG7ExJ $currentItemProvider;
        final /* synthetic */ Function2<RkdvoZ, fxz8mb.AAnYcst, androidx.compose.ui.layout.O0DWnU> $measurePolicy;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Qq2TyU2J $prefetchState;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function2 {
            final /* synthetic */ O5Z56VT6 $itemContentFactory;
            final /* synthetic */ Function2<RkdvoZ, fxz8mb.AAnYcst, androidx.compose.ui.layout.O0DWnU> $measurePolicy;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(O5Z56VT6 o5z56vt6, Function2<? super RkdvoZ, ? super fxz8mb.AAnYcst, ? extends androidx.compose.ui.layout.O0DWnU> function2) {
                super(2);
                this.$itemContentFactory = o5z56vt6;
                this.$measurePolicy = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m94invoke0kLqBqw((Wg91SLQ) obj, ((fxz8mb.AAnYcst) obj2).jAM6dcNA());
            }

            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
            public final androidx.compose.ui.layout.O0DWnU m94invoke0kLqBqw(Wg91SLQ wg91SLQ, long j10) {
                return this.$measurePolicy.invoke(new IMpOqqn(this.$itemContentFactory, wg91SLQ), fxz8mb.AAnYcst.eszJ2B0a(j10));
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LksRT6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0362MY3jR extends Lambda implements Function1 {
            final /* synthetic */ ZQB7k $executor;
            final /* synthetic */ O5Z56VT6 $itemContentFactory;
            final /* synthetic */ Qq2TyU2J $prefetchState;
            final /* synthetic */ AjKBk $subcomposeLayoutState;

            /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LksRT6$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0363MY3jR implements androidx.compose.runtime.UvR31Td {
                public final /* synthetic */ Qq2TyU2J eszJ2B0a;

                public C0363MY3jR(Qq2TyU2J qq2TyU2J) {
                    this.eszJ2B0a = qq2TyU2J;
                }

                @Override // androidx.compose.runtime.UvR31Td
                public void dispose() {
                    this.eszJ2B0a.osx7Pl0E(null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0362MY3jR(Qq2TyU2J qq2TyU2J, O5Z56VT6 o5z56vt6, AjKBk ajKBk, ZQB7k zQB7k) {
                super(1);
                this.$prefetchState = qq2TyU2J;
                this.$itemContentFactory = o5z56vt6;
                this.$subcomposeLayoutState = ajKBk;
                this.$executor = zQB7k;
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
                this.$prefetchState.osx7Pl0E(new FsJiNjAN(this.$itemContentFactory, this.$subcomposeLayoutState, this.$executor));
                return new C0363MY3jR(this.$prefetchState);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function0 {
            final /* synthetic */ QwG7ExJ $currentItemProvider;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(QwG7ExJ qwG7ExJ) {
                super(0);
                this.$currentItemProvider = qwG7ExJ;
            }

            @Override // kotlin.jvm.functions.Function0
            public final JmXmcSi invoke() {
                return (JmXmcSi) ((Function0) this.$currentItemProvider.getValue()).invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Qq2TyU2J qq2TyU2J, androidx.compose.ui.JQAVH jqavh, Function2<? super RkdvoZ, ? super fxz8mb.AAnYcst, ? extends androidx.compose.ui.layout.O0DWnU> function2, QwG7ExJ qwG7ExJ) {
            super(3);
            this.$prefetchState = qq2TyU2J;
            this.$modifier = jqavh;
            this.$measurePolicy = function2;
            this.$currentItemProvider = qwG7ExJ;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((androidx.compose.runtime.saveable.LNd998w) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.saveable.LNd998w lNd998w, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1488997347, i10, -1, "androidx.compose.foundation.lazy.layout.LazyLayout.<anonymous> (LazyLayout.kt:82)");
            }
            QwG7ExJ qwG7ExJ = this.$currentItemProvider;
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new O5Z56VT6(lNd998w, new RFQ3AA8(qwG7ExJ));
                sFMiYa.z3luKc(objSgXstV);
            }
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) objSgXstV;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new AjKBk(new XR9Xco(o5z56vt6));
                sFMiYa.z3luKc(objSgXstV2);
            }
            AjKBk ajKBk = (AjKBk) objSgXstV2;
            if (this.$prefetchState != null) {
                sFMiYa.rJCQt16(205264983);
                ZQB7k zQB7kZDWsfFRp = this.$prefetchState.zDWsfFRp();
                if (zQB7kZDWsfFRp == null) {
                    sFMiYa.rJCQt16(6622915);
                    zQB7kZDWsfFRp = AL02fFI.eszJ2B0a(sFMiYa, 0);
                } else {
                    sFMiYa.rJCQt16(6621830);
                }
                sFMiYa.uYRSwDm();
                Object obj = this.$prefetchState;
                Object[] objArr = {obj, o5z56vt6, ajKBk, zQB7kZDWsfFRp};
                boolean zMTWLV = sFMiYa.mTWLV(obj) | sFMiYa.aNB31q(o5z56vt6) | sFMiYa.aNB31q(ajKBk) | sFMiYa.aNB31q(zQB7kZDWsfFRp);
                Qq2TyU2J qq2TyU2J = this.$prefetchState;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new C0362MY3jR(qq2TyU2J, o5z56vt6, ajKBk, zQB7kZDWsfFRp);
                    sFMiYa.z3luKc(objSgXstV3);
                }
                androidx.compose.runtime.CWlPQz9u.zDWsfFRp(objArr, (Function1) objSgXstV3, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(205858881);
                sFMiYa.uYRSwDm();
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = AfGFIA.aXYSYCVY(this.$modifier, this.$prefetchState);
            boolean zMTWLV2 = sFMiYa.mTWLV(o5z56vt6) | sFMiYa.mTWLV(this.$measurePolicy);
            Function2<RkdvoZ, fxz8mb.AAnYcst, androidx.compose.ui.layout.O0DWnU> function2 = this.$measurePolicy;
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new AAnYcst(o5z56vt6, function2);
                sFMiYa.z3luKc(objSgXstV4);
            }
            BcXKTU.aXYSYCVY(ajKBk, jqavhAXYSYCVY, (Function2) objSgXstV4, sFMiYa, AjKBk.osx7Pl0E, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public static final void eszJ2B0a(Function0 function0, androidx.compose.ui.JQAVH jqavh, Qq2TyU2J qq2TyU2J, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2002163445);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(qq2TyU2J) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i14 != 0) {
                qq2TyU2J = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2002163445, i12, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:78)");
            }
            UvR31Td.eszJ2B0a(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1488997347, true, new MY3jR(qq2TyU2J, jqavh, function2, SvaBAkIt.jAM6dcNA(function0, sFMiYaMK94T, i12 & 14)), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.ui.JQAVH jqavh2 = jqavh;
        Qq2TyU2J qq2TyU2J2 = qq2TyU2J;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function0, jqavh2, qq2TyU2J2, function2, i10, i11));
        }
    }
}
