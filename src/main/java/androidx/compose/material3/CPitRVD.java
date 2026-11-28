package androidx.compose.material3;

import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.LuF0Mbnr;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CPitRVD {
    public static final androidx.compose.runtime.HUx1xD eszJ2B0a = androidx.compose.runtime.LksRT6.zDWsfFRp(null, MY3jR.INSTANCE, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ float $absoluteElevation;
        final /* synthetic */ androidx.compose.foundation.JQAVH $border;
        final /* synthetic */ long $color;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ float $shadowElevation;
        final /* synthetic */ H2DWl $shape;

        /* JADX INFO: renamed from: androidx.compose.material3.CPitRVD$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0466AAnYcst extends SuspendLambda implements Function2 {
            int label;

            public C0466AAnYcst(Continuation<? super C0466AAnYcst> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0466AAnYcst(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
                return ((C0466AAnYcst) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.semantics.XR9Xco) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
                androidx.compose.ui.semantics.AXWzg4r.wZvYQ(xR9Xco, true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, float f10, androidx.compose.foundation.JQAVH jqavh2, float f11, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$modifier = jqavh;
            this.$shape = h2DWl;
            this.$color = j10;
            this.$absoluteElevation = f10;
            this.$border = jqavh2;
            this.$shadowElevation = f11;
            this.$content = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-70914509, i10, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:108)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(CPitRVD.osx7Pl0E(this.$modifier, this.$shape, CPitRVD.dUI84(this.$color, this.$absoluteElevation, sFMiYa, 0), this.$border, ((fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(this.$shadowElevation)), false, MY3jR.INSTANCE), Unit.INSTANCE, new C0466AAnYcst(null));
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$content;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), true);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            function2.invoke(sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return fxz8mb.GU39Hcg.oZ7qYn(m158invokeD9Ej5fM());
        }

        /* JADX INFO: renamed from: invoke-D9Ej5fM, reason: not valid java name */
        public final float m158invokeD9Ej5fM() {
            return fxz8mb.GU39Hcg.qLLw0g(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ float $absoluteElevation;
        final /* synthetic */ androidx.compose.foundation.JQAVH $border;
        final /* synthetic */ long $color;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Unit> $onClick;
        final /* synthetic */ float $shadowElevation;
        final /* synthetic */ H2DWl $shape;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, float f10, androidx.compose.foundation.JQAVH jqavh2, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z10, Function0<Unit> function0, float f11, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$modifier = jqavh;
            this.$shape = h2DWl;
            this.$color = j10;
            this.$absoluteElevation = f10;
            this.$border = jqavh2;
            this.$interactionSource = vVpVRy;
            this.$enabled = z10;
            this.$onClick = function0;
            this.$shadowElevation = f11;
            this.$content = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1279702876, i10, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:209)");
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(CPitRVD.osx7Pl0E(AfGFIA.aXYSYCVY(this.$modifier), this.$shape, CPitRVD.dUI84(this.$color, this.$absoluteElevation, sFMiYa, 0), this.$border, ((fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(this.$shadowElevation)), this.$interactionSource, Db8eU7XV.zDWsfFRp(false, 0.0f, 0L, sFMiYa, 0, 7), this.$enabled, null, null, this.$onClick, 24, null);
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$content;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), true);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhAXYSYCVY);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            function2.invoke(sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public static final void aXYSYCVY(Function0 function0, androidx.compose.ui.JQAVH jqavh, boolean z10, H2DWl h2DWl, long j10, long j11, float f10, float f11, androidx.compose.foundation.JQAVH jqavh2, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11, int i12) {
        androidx.compose.ui.JQAVH jqavh3 = (i12 & 2) != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh;
        boolean z11 = (i12 & 4) != 0 ? true : z10;
        H2DWl h2DWlEszJ2B0a = (i12 & 8) != 0 ? LuF0Mbnr.eszJ2B0a() : h2DWl;
        long jEgsKh = (i12 & 16) != 0 ? RNKsLmd.eszJ2B0a.eszJ2B0a(sFMiYa, 6).egsKh() : j10;
        long jELbhX59K = (i12 & 32) != 0 ? O5Z56VT6.eLbhX59K(jEgsKh, sFMiYa, (i10 >> 12) & 14) : j11;
        float fQLLw0g = (i12 & 64) != 0 ? fxz8mb.GU39Hcg.qLLw0g(0) : f10;
        float fQLLw0g2 = (i12 & 128) != 0 ? fxz8mb.GU39Hcg.qLLw0g(0) : f11;
        androidx.compose.foundation.JQAVH jqavh4 = (i12 & 256) != 0 ? null : jqavh2;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? vVpVRy : null;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-789752804, i10, i11, "androidx.compose.material3.Surface (Surface.kt:203)");
        }
        androidx.compose.runtime.HUx1xD hUx1xD = eszJ2B0a;
        float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYa.gA0EO(hUx1xD)).rJCQt16() + fQLLw0g);
        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{LksRT6.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jELbhX59K)), hUx1xD.zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g3))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1279702876, true, new RFQ3AA8(jqavh3, h2DWlEszJ2B0a, jEgsKh, fQLLw0g3, jqavh4, vVpVRy2, z11, function0, fQLLw0g2, function2), sFMiYa, 54), sFMiYa, androidx.compose.runtime.HTDmd.rjljd6i | 48);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }

    public static final long dUI84(long j10, float f10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2079918090, i10, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:465)");
        }
        long jEszJ2B0a = O5Z56VT6.eszJ2B0a(RNKsLmd.eszJ2B0a.eszJ2B0a(sFMiYa, 6), j10, f10, sFMiYa, (i10 << 3) & 1008);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jEszJ2B0a;
    }

    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, long j11, float f10, float f11, androidx.compose.foundation.JQAVH jqavh2, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 1) != 0) {
            jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            h2DWl = LuF0Mbnr.eszJ2B0a();
        }
        if ((i11 & 4) != 0) {
            j10 = RNKsLmd.eszJ2B0a.eszJ2B0a(sFMiYa, 6).egsKh();
        }
        if ((i11 & 8) != 0) {
            j11 = O5Z56VT6.eLbhX59K(j10, sFMiYa, (i10 >> 6) & 14);
        }
        if ((i11 & 16) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i11 & 32) != 0) {
            f11 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i11 & 64) != 0) {
            jqavh2 = null;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-513881741, i10, -1, "androidx.compose.material3.Surface (Surface.kt:102)");
        }
        androidx.compose.runtime.HUx1xD hUx1xD = eszJ2B0a;
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYa.gA0EO(hUx1xD)).rJCQt16() + f10);
        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{LksRT6.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j11)), hUx1xD.zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-70914509, true, new AAnYcst(jqavh, h2DWl, j10, fQLLw0g, jqavh2, f11, function2), sFMiYa, 54), sFMiYa, androidx.compose.runtime.HTDmd.rjljd6i | 48);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }

    public static final androidx.compose.runtime.HUx1xD ivfTYNl() {
        return eszJ2B0a;
    }

    public static final androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, androidx.compose.foundation.JQAVH jqavh2, float f10) {
        H2DWl h2DWl2;
        androidx.compose.ui.JQAVH jqavhELbhX59K;
        if (f10 > 0.0f) {
            h2DWl2 = h2DWl;
            jqavhELbhX59K = androidx.compose.ui.graphics.WEiZIW.eLbhX59K(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f10, 0.0f, 0.0f, 0.0f, 0.0f, 0L, h2DWl2, false, null, 0L, 0L, 0, 124895, null);
        } else {
            h2DWl2 = h2DWl;
            jqavhELbhX59K = androidx.compose.ui.JQAVH.eszJ2B0a;
        }
        return androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavh.ivfTYNl(jqavhELbhX59K).ivfTYNl(jqavh2 != null ? androidx.compose.foundation.GU39Hcg.ivfTYNl(androidx.compose.ui.JQAVH.eszJ2B0a, jqavh2, h2DWl2) : androidx.compose.ui.JQAVH.eszJ2B0a), j10, h2DWl2), h2DWl2);
    }
}
