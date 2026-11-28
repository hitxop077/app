package net.one97.paytm.moneytransfer.eas_revamp.components;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas_revamp.models.ui.EduWidgetUIModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AWBQ0Hz {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ EduWidgetUIModel $eduWidgetUiModel$inlined;
        final /* synthetic */ int $maxLines$inlined;
        final /* synthetic */ Function0 $onHelpersChanged;
        final /* synthetic */ androidx.constraintlayout.compose.Bv3FS $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.constraintlayout.compose.Bv3FS bv3FS, int i10, Function0 function0, EduWidgetUIModel eduWidgetUIModel, int i11) {
            super(2);
            this.$scope = bv3FS;
            this.$onHelpersChanged = function0;
            this.$eduWidgetUiModel$inlined = eduWidgetUIModel;
            this.$maxLines$inlined = i11;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0186 A[PHI: r3
  0x0186: PHI (r3v4 boolean) = (r3v17 boolean), (r3v14 boolean) binds: [B:44:0x0184, B:40:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:49:0x0193  */
        /* JADX WARN: Code duplicated, block: B:52:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:54:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:59:0x0207  */
        /* JADX WARN: Code duplicated, block: B:64:0x0236  */
        /* JADX WARN: Code duplicated, block: B:67:0x02bb  */
        /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r35v0, types: [androidx.compose.runtime.SFMiYa] */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v16 */
        /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v19 */
        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            androidx.constraintlayout.compose.Bv3FS bv3FS;
            androidx.constraintlayout.compose.XbU7b xbU7b;
            androidx.constraintlayout.compose.XbU7b xbU7b2;
            androidx.constraintlayout.compose.XbU7b xbU7b3;
            int i11;
            androidx.compose.ui.JQAVH.MY3jR mY3jR;
            Unit unit;
            androidx.constraintlayout.compose.Bv3FS bv3FS2;
            ?? r11;
            boolean z10;
            boolean z11;
            ?? r10;
            ?? r12;
            androidx.compose.ui.text.LNd998w.MY3jR mY3jR2;
            Map mapEmptyMap;
            androidx.constraintlayout.compose.XbU7b xbU7b4;
            boolean zMTWLV;
            Object objSgXstV;
            boolean zANB31q;
            Object objSgXstV2;
            if (((i10 & 11) ^ 2) == 0 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            int iRjljd6i = this.$scope.rjljd6i();
            this.$scope.zPJpxWz();
            androidx.constraintlayout.compose.Bv3FS bv3FS3 = this.$scope;
            sFMiYa.rJCQt16(771033423);
            androidx.constraintlayout.compose.Bv3FS.AAnYcst aAnYcstUYRSwDm = bv3FS3.uYRSwDm();
            androidx.constraintlayout.compose.XbU7b xbU7bEszJ2B0a = aAnYcstUYRSwDm.eszJ2B0a();
            androidx.constraintlayout.compose.XbU7b xbU7bZDWsfFRp = aAnYcstUYRSwDm.zDWsfFRp();
            androidx.constraintlayout.compose.XbU7b xbU7bIvfTYNl = aAnYcstUYRSwDm.ivfTYNl();
            androidx.constraintlayout.compose.XbU7b xbU7bOsx7Pl0E = aAnYcstUYRSwDm.osx7Pl0E();
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYa.rJCQt16(-1914791466);
            boolean zMTWLV2 = sFMiYa.mTWLV(xbU7bEszJ2B0a);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new RFQ3AA8(xbU7bEszJ2B0a);
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(bv3FS3.q1ORKN(mY3jR3, xbU7bIvfTYNl, (Function1) objSgXstV3), sFMiYa, 0);
            String str = (String) this.$eduWidgetUiModel$inlined.getBackground().getFirst();
            if (str == null || StringsKt.isBlank(str)) {
                str = null;
            }
            sFMiYa.rJCQt16(-1914751815);
            if (str == null) {
                i11 = iRjljd6i;
                bv3FS = bv3FS3;
                xbU7b3 = xbU7bOsx7Pl0E;
                xbU7b = xbU7bEszJ2B0a;
                xbU7b2 = xbU7bZDWsfFRp;
                mY3jR = mY3jR3;
                unit = null;
            } else {
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                androidx.compose.ui.layout.Lx1jI lx1jIAXYSYCVY = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY();
                sFMiYa.rJCQt16(1845499424);
                Object objSgXstV4 = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                    objSgXstV4 = LNd998w.njNibPNp;
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN = bv3FS3.q1ORKN(mY3jR3, xbU7bZDWsfFRp, (Function1) objSgXstV4);
                sFMiYa.rJCQt16(1845510909);
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                    objSgXstV5 = N1vNRFSd.njNibPNp;
                    sFMiYa.z3luKc(objSgXstV5);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhQ1ORKN, (Function1) objSgXstV5);
                sFMiYa.rJCQt16(1845485282);
                Object objSgXstV6 = sFMiYa.sgXstV();
                if (objSgXstV6 == mY3jR4.eszJ2B0a()) {
                    objSgXstV6 = XbU7b.njNibPNp;
                    sFMiYa.z3luKc(objSgXstV6);
                }
                sFMiYa.uYRSwDm();
                bv3FS = bv3FS3;
                xbU7b = xbU7bEszJ2B0a;
                xbU7b2 = xbU7bZDWsfFRp;
                xbU7b3 = xbU7bOsx7Pl0E;
                i11 = iRjljd6i;
                mY3jR = mY3jR3;
                hicDZW.oZ7qYn(str, null, (Function1) objSgXstV6, "Education widget background", jqavhEszJ2B0a, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-743212059, true, new W7Cnq5(this.$eduWidgetUiModel$inlined, bv3FS3, xbU7bZDWsfFRp), sFMiYa, 54), null, lx1jIAXYSYCVY, 0.0f, null, null, sFMiYa, 102239616, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3746);
                unit = Unit.INSTANCE;
            }
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-1914753715);
            if (unit == null) {
                bv3FS2 = bv3FS;
                r11 = 0;
                AWBQ0Hz.eLbhX59K(this.$eduWidgetUiModel$inlined, bv3FS2, xbU7b2, sFMiYa, 0);
            } else {
                bv3FS2 = bv3FS;
                r11 = 0;
            }
            sFMiYa.uYRSwDm();
            String str2 = (String) this.$eduWidgetUiModel$inlined.getIcon().getFirst();
            if (str2 != null) {
                z10 = true;
                z11 = true;
                if (!StringsKt.isBlank(str2)) {
                    r10 = z11;
                    r12 = z11;
                }
                mY3jR2 = new androidx.compose.ui.text.LNd998w.MY3jR(r11, r12, null);
                if (r10 != 0) {
                    androidx.compose.foundation.text.NUIvmoc.aXYSYCVY(mY3jR2, "imageId", null, 2, null);
                }
                mY3jR2.zPJpxWz(this.$eduWidgetUiModel$inlined.getMsg());
                androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = mY3jR2.rJCQt16();
                sFMiYa.rJCQt16(-1914693902);
                if (r10 != 0) {
                    mapEmptyMap = MapsKt.mapOf(TuplesKt.to("imageId", new androidx.compose.foundation.text.Gyx10a(new androidx.compose.ui.text.IMpOqqn(fxz8mb.XR9Xco.rjljd6i(20), fxz8mb.XR9Xco.rjljd6i(16), androidx.compose.ui.text.PGzD6265.eszJ2B0a.osx7Pl0E(), null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1324001791, r12, new JQAVH(this.$eduWidgetUiModel$inlined, bv3FS2), sFMiYa, 54))));
                } else {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Map map = mapEmptyMap;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-1914651473);
                xbU7b4 = xbU7b;
                zMTWLV = sFMiYa.mTWLV(xbU7b4);
                objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new GU39Hcg(xbU7b4);
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN2 = bv3FS2.q1ORKN(mY3jR, xbU7b3, (Function1) objSgXstV);
                sFMiYa.rJCQt16(-1914642884);
                zANB31q = sFMiYa.aNB31q(this.$eduWidgetUiModel$inlined);
                objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new HicDZW(this.$eduWidgetUiModel$inlined);
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                float f10 = 4;
                androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt16, androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, r11, (Function1) objSgXstV2, r12, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(8), fxz8mb.GU39Hcg.qLLw0g(f10), 1, null), null, r11, 3, null), C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralStrong, sFMiYa, r11), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, this.$maxLines$inlined, 0, map, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa, 0, 48, 87544);
                sFMiYa.uYRSwDm();
                if (this.$scope.rjljd6i() != i11) {
                    this.$onHelpersChanged.invoke();
                }
            }
            z10 = true;
            z11 = z10;
            if (this.$eduWidgetUiModel$inlined.getIcon().getSecond() != null) {
                r10 = z11;
                r12 = z11;
            } else {
                r10 = r11;
                r12 = z10;
            }
            mY3jR2 = new androidx.compose.ui.text.LNd998w.MY3jR(r11, r12, null);
            if (r10 != 0) {
                androidx.compose.foundation.text.NUIvmoc.aXYSYCVY(mY3jR2, "imageId", null, 2, null);
            }
            mY3jR2.zPJpxWz(this.$eduWidgetUiModel$inlined.getMsg());
            androidx.compose.ui.text.LNd998w lNd998wRJCQt17 = mY3jR2.rJCQt16();
            sFMiYa.rJCQt16(-1914693902);
            if (r10 != 0) {
                mapEmptyMap = MapsKt.mapOf(TuplesKt.to("imageId", new androidx.compose.foundation.text.Gyx10a(new androidx.compose.ui.text.IMpOqqn(fxz8mb.XR9Xco.rjljd6i(20), fxz8mb.XR9Xco.rjljd6i(16), androidx.compose.ui.text.PGzD6265.eszJ2B0a.osx7Pl0E(), null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1324001791, r12, new JQAVH(this.$eduWidgetUiModel$inlined, bv3FS2), sFMiYa, 54))));
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Map map2 = mapEmptyMap;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-1914651473);
            xbU7b4 = xbU7b;
            zMTWLV = sFMiYa.mTWLV(xbU7b4);
            objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV) {
                objSgXstV = new GU39Hcg(xbU7b4);
                sFMiYa.z3luKc(objSgXstV);
            } else {
                objSgXstV = new GU39Hcg(xbU7b4);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = bv3FS2.q1ORKN(mY3jR, xbU7b3, (Function1) objSgXstV);
            sFMiYa.rJCQt16(-1914642884);
            zANB31q = sFMiYa.aNB31q(this.$eduWidgetUiModel$inlined);
            objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q) {
                objSgXstV2 = new HicDZW(this.$eduWidgetUiModel$inlined);
                sFMiYa.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new HicDZW(this.$eduWidgetUiModel$inlined);
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            float f11 = 4;
            androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt17, androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN3, r11, (Function1) objSgXstV2, r12, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(8), fxz8mb.GU39Hcg.qLLw0g(f11), 1, null), null, r11, 3, null), C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralStrong, sFMiYa, r11), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, this.$maxLines$inlined, 0, map2, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa, 0, 48, 87544);
            sFMiYa.uYRSwDm();
            if (this.$scope.rjljd6i() != i11) {
                this.$onHelpersChanged.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements Function1 {
        public static final Bv3FS njNibPNp = new Bv3FS();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "edu-widget-icon");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;

        public GU39Hcg(androidx.constraintlayout.compose.XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.N1vNRFSd.uTIfLNK0(constrainAs, this.njNibPNp.aXYSYCVY(), constrainAs.dUI84().aXYSYCVY(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 60, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.zDWsfFRp(), constrainAs.dUI84().eszJ2B0a(), 0.0f, 0.0f, 6, null);
            constrainAs.mTWLV(androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a.eLbhX59K());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Function1 {
        public final /* synthetic */ EduWidgetUIModel njNibPNp;

        public HicDZW(EduWidgetUIModel eduWidgetUIModel) {
            this.njNibPNp = eduWidgetUIModel;
        }

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "edu-widget-text");
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, this.njNibPNp.getMsg());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Function3 {
        public final /* synthetic */ EduWidgetUIModel njNibPNp;
        public final /* synthetic */ androidx.constraintlayout.compose.Bv3FS vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function1 {
            public static final AAnYcst njNibPNp = new AAnYcst();

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR invoke(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return it2.e13FQ6(true).asrpyB(false);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function1 {
            public static final MY3jR njNibPNp = new MY3jR();

            public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                androidx.compose.ui.semantics.AXWzg4r.rCZ0V(clearAndSetSemantics, "edu-widget-icon");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements Function3 {
            public final /* synthetic */ EduWidgetUIModel njNibPNp;

            public RFQ3AA8(EduWidgetUIModel eduWidgetUIModel) {
                this.njNibPNp = eduWidgetUIModel;
            }

            public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-744927264, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.EduWidget.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EduWidget.kt:144)");
                }
                AWBQ0Hz.zDWsfFRp(this.njNibPNp, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public JQAVH(EduWidgetUIModel eduWidgetUIModel, androidx.constraintlayout.compose.Bv3FS bv3FS) {
            this.njNibPNp = eduWidgetUIModel;
            this.vo5p9AUA = bv3FS;
        }

        public final void eszJ2B0a(String it2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1324001791, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.EduWidget.<anonymous>.<anonymous> (EduWidget.kt:136)");
            }
            String str = (String) this.njNibPNp.getIcon().getFirst();
            Unit unit = null;
            if (str == null || StringsKt.isBlank(str)) {
                str = null;
            }
            sFMiYa.rJCQt16(1845548853);
            if (str != null) {
                EduWidgetUIModel eduWidgetUIModel = this.njNibPNp;
                String str2 = str;
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                float f10 = 16;
                androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Wg91SLQ.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.c1pvtY(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(36)), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(24));
                sFMiYa.rJCQt16(-667381640);
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = MY3jR.njNibPNp;
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhZPJpxWz, (Function1) objSgXstV);
                sFMiYa.rJCQt16(-667402299);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = AAnYcst.njNibPNp;
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                hicDZW.oZ7qYn(str2, null, (Function1) objSgXstV2, "Education widget icon", jqavhEszJ2B0a, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-744927264, true, new RFQ3AA8(eduWidgetUIModel), sFMiYa, 54), null, lx1jIIvfTYNl, 0.0f, null, null, sFMiYa, 102239616, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3746);
                unit = Unit.INSTANCE;
            }
            sFMiYa.uYRSwDm();
            if (unit == null) {
                AWBQ0Hz.zDWsfFRp(this.njNibPNp, sFMiYa, 0);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((String) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function1 {
        public static final LNd998w njNibPNp = new LNd998w();

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.N1vNRFSd.uTIfLNK0(constrainAs, constrainAs.dUI84().zDWsfFRp(), constrainAs.dUI84().aXYSYCVY(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 60, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.zDWsfFRp(), constrainAs.dUI84().eszJ2B0a(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.O5Z56VT6.AAnYcst aAnYcst = androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a;
            constrainAs.mTWLV(aAnYcst.eszJ2B0a());
            constrainAs.uYRSwDm(aAnYcst.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Function1 {
        public static final Lx1jI njNibPNp = new Lx1jI();

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.N1vNRFSd.uTIfLNK0(constrainAs, constrainAs.dUI84().zDWsfFRp(), constrainAs.dUI84().aXYSYCVY(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 60, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.zDWsfFRp(), constrainAs.dUI84().eszJ2B0a(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.O5Z56VT6.AAnYcst aAnYcst = androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a;
            constrainAs.mTWLV(aAnYcst.eszJ2B0a());
            constrainAs.uYRSwDm(aAnYcst.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.constraintlayout.compose.XR9Xco $measurer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.constraintlayout.compose.XR9Xco xR9Xco) {
            super(1);
            this.$measurer = xR9Xco;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.constraintlayout.compose.LksRT6.eszJ2B0a(semantics, this.$measurer);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function1 {
        public static final N1vNRFSd njNibPNp = new N1vNRFSd();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;

        public RFQ3AA8(androidx.constraintlayout.compose.XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), this.njNibPNp.zDWsfFRp(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.ivfTYNl(), this.njNibPNp.aXYSYCVY(), 0.0f, 0.0f, 6, null);
            constrainAs.mTWLV(androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a.zDWsfFRp());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function3 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b gmzPK;
        public final /* synthetic */ EduWidgetUIModel njNibPNp;
        public final /* synthetic */ androidx.constraintlayout.compose.Bv3FS vo5p9AUA;

        public W7Cnq5(EduWidgetUIModel eduWidgetUIModel, androidx.constraintlayout.compose.Bv3FS bv3FS, androidx.constraintlayout.compose.XbU7b xbU7b) {
            this.njNibPNp = eduWidgetUIModel;
            this.vo5p9AUA = bv3FS;
            this.gmzPK = xbU7b;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-743212059, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.EduWidget.<anonymous>.<anonymous>.<anonymous> (EduWidget.kt:93)");
            }
            AWBQ0Hz.eLbhX59K(this.njNibPNp, this.vo5p9AUA, this.gmzPK, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function1 {
        public static final XbU7b njNibPNp = new XbU7b();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR invoke(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return it2.e13FQ6(true).asrpyB(false);
        }
    }

    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, final int i10, final EduWidgetUIModel eduWidgetUiModel, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        Intrinsics.checkNotNullParameter(eduWidgetUiModel, "eduWidgetUiModel");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1223777413);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(eduWidgetUiModel) : sFMiYaMK94T.aNB31q(eduWidgetUiModel) ? 256 : 128;
        }
        if ((i13 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i14 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1223777413, i13, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.EduWidget (EduWidget.kt:46)");
            }
            androidx.compose.ui.JQAVH jqavhGA0EO = androidx.compose.foundation.layout.Wg91SLQ.gA0EO(jqavh, null, false, 3, null);
            sFMiYaMK94T.myMyVU(-270267587);
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.XR9Xco xR9Xco = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.Bv3FS bv3FS = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.bzHsCEa();
            Pair pairOsx7Pl0E = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS, (androidx.compose.runtime.FjjWA4N) objSgXstV3, xR9Xco, sFMiYaMK94T, 4544);
            sFMiYaMK94T = sFMiYaMK94T;
            androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhGA0EO, false, new MY3jR(xR9Xco), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new AAnYcst(bv3FS, 0, (Function0) pairOsx7Pl0E.component2(), eduWidgetUiModel, i10)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E.component1(), sFMiYaMK94T, 48, 0);
            sFMiYaMK94T.bzHsCEa();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        final androidx.compose.ui.JQAVH jqavh2 = jqavh;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.A1EmNsWL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AWBQ0Hz.ivfTYNl(jqavh2, i10, eduWidgetUiModel, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void eLbhX59K(EduWidgetUIModel eduWidgetUIModel, androidx.constraintlayout.compose.Bv3FS bv3FS, androidx.constraintlayout.compose.XbU7b xbU7b, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-572212622);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-572212622, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.EduWidget.<anonymous>.useNativeBackground (EduWidget.kt:60)");
        }
        Integer num = (Integer) eduWidgetUIModel.getBackground().getSecond();
        if (num != null) {
            int iIntValue = num.intValue();
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYa.rJCQt16(827184564);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = Lx1jI.njNibPNp;
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.draw.U080F.aXYSYCVY(bv3FS.q1ORKN(mY3jR, xbU7b, (Function1) objSgXstV), yse280u.N1vNRFSd.eLbhX59K(iIntValue, sFMiYa, 0), false, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), 0.0f, null, 54, null), sFMiYa, 0);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public static final Unit ivfTYNl(androidx.compose.ui.JQAVH jqavh, int i10, EduWidgetUIModel eduWidgetUIModel, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        aXYSYCVY(jqavh, i10, eduWidgetUIModel, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(EduWidgetUIModel eduWidgetUIModel, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(1407927175);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1407927175, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.EduWidget.<anonymous>.useNativeIcon (EduWidget.kt:112)");
        }
        Integer num = (Integer) eduWidgetUIModel.getIcon().getSecond();
        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(num != null ? num.intValue() : net.one97.paytm.moneytransfer.NUIvmoc.mt_bulb, sFMiYa, 0);
        androidx.compose.ui.layout.Lx1jI lx1jIOsx7Pl0E = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.osx7Pl0E();
        androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(16));
        sFMiYa.rJCQt16(120292259);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = Bv3FS.njNibPNp;
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, "Education widget icon", androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhRjljd6i, false, (Function1) objSgXstV, 1, null), null, lx1jIOsx7Pl0E, 0.0f, null, sFMiYa, 24624, 104);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }
}
