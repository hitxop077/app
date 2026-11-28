package coil.compose;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.Lx1jI;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.TEyEX;
import androidx.compose.ui.semantics.AXWzg4r;
import androidx.compose.ui.semantics.VVpVRy;
import androidx.compose.ui.semantics.XR9Xco;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ Function0 $factory;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Function0 function0) {
            super(0);
            this.$factory = function0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.W7Cnq5, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.node.W7Cnq5 invoke() {
            return this.$factory.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $alignment;
        final /* synthetic */ float $alpha;
        final /* synthetic */ CpUzy $colorFilter;
        final /* synthetic */ String $contentDescription;
        final /* synthetic */ Lx1jI $contentScale;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ androidx.compose.ui.graphics.painter.LNd998w $painter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.graphics.painter.LNd998w lNd998w, String str, androidx.compose.ui.RFQ3AA8 rfq3aa8, Lx1jI lx1jI, float f10, CpUzy cpUzy, int i10) {
            super(2);
            this.$modifier = jqavh;
            this.$painter = lNd998w;
            this.$contentDescription = str;
            this.$alignment = rfq3aa8;
            this.$contentScale = lx1jI;
            this.$alpha = f10;
            this.$colorFilter = cpUzy;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            MY3jR.aXYSYCVY(this.$modifier, this.$painter, this.$contentDescription, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: coil.compose.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0801MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $alignment;
        final /* synthetic */ float $alpha;
        final /* synthetic */ CpUzy $colorFilter;
        final /* synthetic */ String $contentDescription;
        final /* synthetic */ Lx1jI $contentScale;
        final /* synthetic */ int $filterQuality;
        final /* synthetic */ coil.N1vNRFSd $imageLoader;
        final /* synthetic */ Object $model;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function1<coil.compose.AAnYcst.RFQ3AA8, Unit> $onState;
        final /* synthetic */ Function1<coil.compose.AAnYcst.RFQ3AA8, coil.compose.AAnYcst.RFQ3AA8> $transform;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0801MY3jR(Object obj, String str, coil.N1vNRFSd n1vNRFSd, androidx.compose.ui.JQAVH jqavh, Function1<? super coil.compose.AAnYcst.RFQ3AA8, ? extends coil.compose.AAnYcst.RFQ3AA8> function1, Function1<? super coil.compose.AAnYcst.RFQ3AA8, Unit> function2, androidx.compose.ui.RFQ3AA8 rfq3aa8, Lx1jI lx1jI, float f10, CpUzy cpUzy, int i10, int i11, int i12, int i13) {
            super(2);
            this.$model = obj;
            this.$contentDescription = str;
            this.$imageLoader = n1vNRFSd;
            this.$modifier = jqavh;
            this.$transform = function1;
            this.$onState = function2;
            this.$alignment = rfq3aa8;
            this.$contentScale = lx1jI;
            this.$alpha = f10;
            this.$colorFilter = cpUzy;
            this.$filterQuality = i10;
            this.$$changed = i11;
            this.$$changed1 = i12;
            this.$$default = i13;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            MY3jR.eszJ2B0a(this.$model, this.$contentDescription, this.$imageLoader, this.$modifier, this.$transform, this.$onState, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, this.$filterQuality, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), FOuNY.eszJ2B0a(this.$$changed1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ String $contentDescription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str) {
            super(1);
            this.$contentDescription = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(XR9Xco xR9Xco) {
            AXWzg4r.akPTh9t(xR9Xco, this.$contentDescription);
            AXWzg4r.cn2fu(xR9Xco, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.zDWsfFRp());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements UvR31Td {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        /* JADX INFO: renamed from: coil.compose.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0802MY3jR extends Lambda implements Function1 {
            public static final C0802MY3jR INSTANCE = new C0802MY3jR();

            public C0802MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(CuakH3s9.MY3jR mY3jR) {
            }
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final O0DWnU mo12measure3p2s80s(QLaNltKD qLaNltKD, List list, long j10) {
            return QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.uTIfLNK0(j10), null, C0802MY3jR.INSTANCE, 4, null);
        }
    }

    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.graphics.painter.LNd998w lNd998w, String str, androidx.compose.ui.RFQ3AA8 rfq3aa8, Lx1jI lx1jI, float f10, CpUzy cpUzy, SFMiYa sFMiYa, int i10) {
        int i11;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(10290533);
        if (Gyx10a.d3penA()) {
            i11 = i10;
            Gyx10a.rrOpSI(10290533, i11, -1, "coil.compose.Content (AsyncImage.kt:156)");
        } else {
            i11 = i10;
        }
        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.draw.GU39Hcg.aXYSYCVY(zDWsfFRp(jqavh, str)).ivfTYNl(new coil.compose.N1vNRFSd(lNd998w, rfq3aa8, lx1jI, f10, cpUzy));
        RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
        sFMiYaMK94T.myMyVU(544976794);
        fxz8mb.LNd998w lNd998w2 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
        fxz8mb.AXWzg4r aXWzg4r = (fxz8mb.AXWzg4r) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN());
        TEyEX tEyEX = (TEyEX) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.rtsRj());
        androidx.compose.ui.JQAVH jqavhDUI84 = androidx.compose.ui.GU39Hcg.dUI84(sFMiYaMK94T, jqavhIvfTYNl);
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
        Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
        sFMiYaMK94T.myMyVU(1405779621);
        if (sFMiYaMK94T.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYaMK94T.rjljd6i();
        if (sFMiYaMK94T.eImdmIyv()) {
            sFMiYaMK94T.rrOpSI(new AAnYcst(function0EszJ2B0a));
        } else {
            sFMiYaMK94T.ivfTYNl();
        }
        SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rfq3aa9, mY3jR.ivfTYNl());
        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, lNd998w2, mY3jR.eLbhX59K());
        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, aXWzg4r, mY3jR.zDWsfFRp());
        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, tEyEX, mY3jR.oZ7qYn());
        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhDUI84, mY3jR.osx7Pl0E());
        sFMiYaMK94T.dUI84();
        sFMiYaMK94T.bzHsCEa();
        sFMiYaMK94T.bzHsCEa();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo == null) {
            return;
        }
        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(jqavh, lNd998w, str, rfq3aa8, lx1jI, f10, cpUzy, i11));
    }

    public static final void eszJ2B0a(Object obj, String str, coil.N1vNRFSd n1vNRFSd, androidx.compose.ui.JQAVH jqavh, Function1 function1, Function1 function2, androidx.compose.ui.RFQ3AA8 rfq3aa8, Lx1jI lx1jI, float f10, CpUzy cpUzy, int i10, SFMiYa sFMiYa, int i11, int i12, int i13) {
        int iAXYSYCVY;
        int i14;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2030202961);
        androidx.compose.ui.JQAVH jqavh2 = (i13 & 8) != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh;
        Function1 function1EszJ2B0a = (i13 & 16) != 0 ? coil.compose.AAnYcst.gzG2nSGx.eszJ2B0a() : function1;
        Function1 function3 = (i13 & 32) != 0 ? null : function2;
        androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = (i13 & 64) != 0 ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl() : rfq3aa8;
        Lx1jI lx1jIIvfTYNl = (i13 & 128) != 0 ? Lx1jI.eszJ2B0a.ivfTYNl() : lx1jI;
        float f11 = (i13 & 256) != 0 ? 1.0f : f10;
        CpUzy cpUzy2 = (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : cpUzy;
        if ((i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            i14 = i12 & (-15);
            iAXYSYCVY = androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.aXYSYCVY();
        } else {
            iAXYSYCVY = i10;
            i14 = i12;
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-2030202961, i11, i14, "coil.compose.AsyncImage (AsyncImage.kt:118)");
        }
        azd8af.W7Cnq5 w7Cnq5Osx7Pl0E = osx7Pl0E(JQAVH.zDWsfFRp(obj, sFMiYaMK94T, 8), lx1jIIvfTYNl, sFMiYaMK94T, 8 | ((i11 >> 18) & 112));
        int i15 = i11 >> 6;
        int i16 = i11 >> 9;
        int i17 = i16 & 57344;
        Function1 function4 = function1EszJ2B0a;
        Function1 function5 = function3;
        Lx1jI lx1jI2 = lx1jIIvfTYNl;
        int i18 = iAXYSYCVY;
        coil.compose.AAnYcst aAnYcstZDWsfFRp = coil.compose.RFQ3AA8.zDWsfFRp(w7Cnq5Osx7Pl0E, n1vNRFSd, function4, function5, lx1jI2, i18, sFMiYaMK94T, ((i14 << 15) & 458752) | (i15 & 7168) | (i15 & 896) | 72 | i17, 0);
        l2hxr7s.HicDZW hicDZWF4bPf = w7Cnq5Osx7Pl0E.f4bPf();
        aXYSYCVY(hicDZWF4bPf instanceof coil.compose.LNd998w ? jqavh2.ivfTYNl((androidx.compose.ui.JQAVH) hicDZWF4bPf) : jqavh2, aAnYcstZDWsfFRp, str, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYaMK94T, (i16 & 7168) | ((i11 << 3) & 896) | i17 | (i16 & 458752) | (3670016 & i16));
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo == null) {
            return;
        }
        oTtpwHNyeBEo.eszJ2B0a(new C0801MY3jR(obj, str, n1vNRFSd, jqavh2, function1EszJ2B0a, function3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, iAXYSYCVY, i11, i12, i13));
    }

    public static final l2hxr7s.GU39Hcg ivfTYNl(long j10) {
        if (fxz8mb.AAnYcst.mTWLV(j10)) {
            return null;
        }
        return new l2hxr7s.GU39Hcg(fxz8mb.AAnYcst.oZ7qYn(j10) ? l2hxr7s.MY3jR.eszJ2B0a(fxz8mb.AAnYcst.q1ORKN(j10)) : l2hxr7s.RFQ3AA8.AAnYcst.eszJ2B0a, fxz8mb.AAnYcst.dUI84(j10) ? l2hxr7s.MY3jR.eszJ2B0a(fxz8mb.AAnYcst.qLLw0g(j10)) : l2hxr7s.RFQ3AA8.AAnYcst.eszJ2B0a);
    }

    public static final azd8af.W7Cnq5 osx7Pl0E(azd8af.W7Cnq5 w7Cnq5, Lx1jI lx1jI, SFMiYa sFMiYa, int i10) {
        l2hxr7s.HicDZW hicDZWEszJ2B0a;
        sFMiYa.myMyVU(402368983);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(402368983, i10, -1, "coil.compose.updateRequest (AsyncImage.kt:183)");
        }
        if (w7Cnq5.rJCQt16().uTIfLNK0() == null) {
            if (Intrinsics.areEqual(lx1jI, Lx1jI.eszJ2B0a.dUI84())) {
                hicDZWEszJ2B0a = l2hxr7s.JQAVH.eszJ2B0a(l2hxr7s.GU39Hcg.zDWsfFRp);
            } else {
                sFMiYa.myMyVU(-492369756);
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new coil.compose.LNd998w();
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.bzHsCEa();
                hicDZWEszJ2B0a = (l2hxr7s.HicDZW) objSgXstV;
            }
            w7Cnq5 = azd8af.W7Cnq5.m7KrVcu(w7Cnq5, null, 1, null).q1ORKN(hicDZWEszJ2B0a).eszJ2B0a();
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.bzHsCEa();
        return w7Cnq5;
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, String str) {
        return str != null ? VVpVRy.zDWsfFRp(jqavh, false, new N1vNRFSd(str), 1, null) : jqavh;
    }
}
