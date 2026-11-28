package androidx.compose.material;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.graphics.DVb0tc;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TPlO3 {
    public static final float eszJ2B0a = Db8eU7XV.eszJ2B0a.aXYSYCVY();
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(240);
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(40);
    public static final androidx.compose.animation.core.H8UuVVi zDWsfFRp = new androidx.compose.animation.core.H8UuVVi(0.2f, 0.0f, 0.8f, 1.0f);
    public static final androidx.compose.animation.core.H8UuVVi ivfTYNl = new androidx.compose.animation.core.H8UuVVi(0.4f, 0.0f, 1.0f, 1.0f);
    public static final androidx.compose.animation.core.H8UuVVi osx7Pl0E = new androidx.compose.animation.core.H8UuVVi(0.0f, 0.0f, 0.65f, 1.0f);
    public static final androidx.compose.animation.core.H8UuVVi dUI84 = new androidx.compose.animation.core.H8UuVVi(0.1f, 0.0f, 0.45f, 1.0f);
    public static final androidx.compose.animation.core.H8UuVVi oZ7qYn = new androidx.compose.animation.core.H8UuVVi(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $backgroundColor;
        final /* synthetic */ long $color;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ float $progress;
        final /* synthetic */ int $strokeCap;
        final /* synthetic */ float $strokeWidth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(float f10, androidx.compose.ui.JQAVH jqavh, long j10, float f11, long j11, int i10, int i11, int i12) {
            super(2);
            this.$progress = f10;
            this.$modifier = jqavh;
            this.$color = j10;
            this.$strokeWidth = f11;
            this.$backgroundColor = j11;
            this.$strokeCap = i10;
            this.$$changed = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            TPlO3.eszJ2B0a(this.$progress, this.$modifier, this.$color, this.$strokeWidth, this.$backgroundColor, this.$strokeCap, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function1 {
        public static final Bv3FS INSTANCE = new Bv3FS();

        public Bv3FS() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1800);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 1267), TPlO3.dUI84);
            aAnYcst.osx7Pl0E(Float.valueOf(1.0f), 1800);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $backgroundColor;
        final /* synthetic */ long $color;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ int $strokeCap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(androidx.compose.ui.JQAVH jqavh, long j10, long j11, int i10, int i11, int i12) {
            super(2);
            this.$modifier = jqavh;
            this.$color = j10;
            this.$backgroundColor = j11;
            this.$strokeCap = i10;
            this.$$changed = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            TPlO3.dUI84(this.$modifier, this.$color, this.$backgroundColor, this.$strokeCap, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        public static final HicDZW INSTANCE = new HicDZW();

        public HicDZW() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1800);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 0), TPlO3.zDWsfFRp);
            aAnYcst.osx7Pl0E(Float.valueOf(1.0f), 750);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function1 {
        public static final JQAVH INSTANCE = new JQAVH();

        public JQAVH() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1800);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 333), TPlO3.ivfTYNl);
            aAnYcst.osx7Pl0E(Float.valueOf(1.0f), 1183);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $backgroundColor;
        final /* synthetic */ long $color;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ int $strokeCap;
        final /* synthetic */ float $strokeWidth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.compose.ui.JQAVH jqavh, long j10, float f10, long j11, int i10, int i11, int i12) {
            super(2);
            this.$modifier = jqavh;
            this.$color = j10;
            this.$strokeWidth = f10;
            this.$backgroundColor = j11;
            this.$strokeCap = i10;
            this.$$changed = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            TPlO3.aXYSYCVY(this.$modifier, this.$color, this.$strokeWidth, this.$backgroundColor, this.$strokeCap, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function1 {
        public static final Lx1jI INSTANCE = new Lx1jI();

        public Lx1jI() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1800);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 1000), TPlO3.osx7Pl0E);
            aAnYcst.osx7Pl0E(Float.valueOf(1.0f), 1567);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ long $backgroundColor;
        final /* synthetic */ float $coercedProgress;
        final /* synthetic */ long $color;
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.Lx1jI $stroke;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI, long j11) {
            super(1);
            this.$coercedProgress = f10;
            this.$backgroundColor = j10;
            this.$stroke = lx1jI;
            this.$color = j11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            float f10 = this.$coercedProgress * 360.0f;
            TPlO3.gA0EO(xbU7b, this.$backgroundColor, this.$stroke);
            TPlO3.fk0tr(xbU7b, 270.0f, f10, this.$color, this.$stroke);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1332);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 0), TPlO3.oZ7qYn);
            aAnYcst.osx7Pl0E(Float.valueOf(290.0f), 666);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ long $backgroundColor;
        final /* synthetic */ QwG7ExJ $baseRotation$delegate;
        final /* synthetic */ long $color;
        final /* synthetic */ QwG7ExJ $currentRotation$delegate;
        final /* synthetic */ QwG7ExJ $endAngle$delegate;
        final /* synthetic */ QwG7ExJ $startAngle$delegate;
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.Lx1jI $stroke;
        final /* synthetic */ float $strokeWidth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI, float f10, long j11, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, QwG7ExJ qwG7ExJ3, QwG7ExJ qwG7ExJ4) {
            super(1);
            this.$backgroundColor = j10;
            this.$stroke = lx1jI;
            this.$strokeWidth = f10;
            this.$color = j11;
            this.$currentRotation$delegate = qwG7ExJ;
            this.$endAngle$delegate = qwG7ExJ2;
            this.$startAngle$delegate = qwG7ExJ3;
            this.$baseRotation$delegate = qwG7ExJ4;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            TPlO3.gA0EO(xbU7b, this.$backgroundColor, this.$stroke);
            TPlO3.z3luKc(xbU7b, TPlO3.ivfTYNl(this.$startAngle$delegate) + (((TPlO3.osx7Pl0E(this.$currentRotation$delegate) * 216.0f) % 360.0f) - 90.0f) + TPlO3.eLbhX59K(this.$baseRotation$delegate), this.$strokeWidth, Math.abs(TPlO3.zDWsfFRp(this.$endAngle$delegate) - TPlO3.ivfTYNl(this.$startAngle$delegate)), this.$color, this.$stroke);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function1 {
        public static final SFMiYa INSTANCE = new SFMiYa();

        public SFMiYa() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function3 {
        final /* synthetic */ float $padding;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ int $paddingPx;
            final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i10) {
                super(1);
                this.$placeable = cuakH3s9;
                this.$paddingPx = i10;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
                androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, 0, -this.$paddingPx, 0.0f, 4, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(float f10) {
            super(3);
            this.$padding = f10;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m149invoke3p2s80s((androidx.compose.ui.layout.QLaNltKD) obj, (androidx.compose.ui.layout.QChIE25g) obj2, ((fxz8mb.AAnYcst) obj3).jAM6dcNA());
        }

        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
        public final androidx.compose.ui.layout.O0DWnU m149invoke3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
            int iE0iijGfH = qLaNltKD.e0iijGfH(this.$padding);
            int i10 = iE0iijGfH * 2;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.yxejkub(j10, 0, i10));
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1() - i10, null, new MY3jR(cuakH3s9PIeOLUO0, iE0iijGfH), 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ long $backgroundColor;
        final /* synthetic */ long $color;
        final /* synthetic */ QwG7ExJ $firstLineHead$delegate;
        final /* synthetic */ QwG7ExJ $firstLineTail$delegate;
        final /* synthetic */ QwG7ExJ $secondLineHead$delegate;
        final /* synthetic */ QwG7ExJ $secondLineTail$delegate;
        final /* synthetic */ int $strokeCap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(long j10, int i10, long j11, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, QwG7ExJ qwG7ExJ3, QwG7ExJ qwG7ExJ4) {
            super(1);
            this.$backgroundColor = j10;
            this.$strokeCap = i10;
            this.$color = j11;
            this.$firstLineHead$delegate = qwG7ExJ;
            this.$firstLineTail$delegate = qwG7ExJ2;
            this.$secondLineHead$delegate = qwG7ExJ3;
            this.$secondLineTail$delegate = qwG7ExJ4;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            androidx.compose.ui.graphics.drawscope.XbU7b xbU7b2;
            float fDUI84 = fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a());
            TPlO3.ceTXybVl(xbU7b, this.$backgroundColor, fDUI84, this.$strokeCap);
            if (TPlO3.oZ7qYn(this.$firstLineHead$delegate) - TPlO3.rjljd6i(this.$firstLineTail$delegate) > 0.0f) {
                xbU7b2 = xbU7b;
                TPlO3.egsKh(xbU7b2, TPlO3.oZ7qYn(this.$firstLineHead$delegate), TPlO3.rjljd6i(this.$firstLineTail$delegate), this.$color, fDUI84, this.$strokeCap);
            } else {
                xbU7b2 = xbU7b;
            }
            if (TPlO3.zPJpxWz(this.$secondLineHead$delegate) - TPlO3.qLLw0g(this.$secondLineTail$delegate) > 0.0f) {
                TPlO3.egsKh(xbU7b2, TPlO3.zPJpxWz(this.$secondLineHead$delegate), TPlO3.qLLw0g(this.$secondLineTail$delegate), this.$color, fDUI84, this.$strokeCap);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1332);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 666), TPlO3.oZ7qYn);
            aAnYcst.osx7Pl0E(Float.valueOf(290.0f), aAnYcst.aXYSYCVY());
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0281  */
    /* JADX WARN: Code duplicated, block: B:104:0x0287  */
    /* JADX WARN: Code duplicated, block: B:110:0x0296  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc A[PHI: r1 r4 r9 r11 r13
  0x00cc: PHI (r1v11 androidx.compose.ui.JQAVH) = (r1v3 androidx.compose.ui.JQAVH), (r1v14 androidx.compose.ui.JQAVH) binds: [B:87:0x0100, B:73:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r4v24 int) = (r4v13 int), (r4v26 int) binds: [B:87:0x0100, B:73:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r9v8 long) = (r9v2 long), (r9v1 long) binds: [B:87:0x0100, B:73:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r11v18 float) = (r11v3 float), (r11v2 float) binds: [B:87:0x0100, B:73:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r13v30 long) = (r13v2 long), (r13v1 long) binds: [B:87:0x0100, B:73:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x0116  */
    /* JADX WARN: Code duplicated, block: B:94:0x0251  */
    /* JADX WARN: Code duplicated, block: B:95:0x0254  */
    /* JADX WARN: Code duplicated, block: B:98:0x0274  */
    /* JADX WARN: Code duplicated, block: B:99:0x0277  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, long j10, float f10, long j11, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        long jZPJpxWz;
        float fAXYSYCVY;
        int i14;
        long jIvfTYNl;
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        int iELbhX59K;
        int i17;
        long j12;
        float f11;
        long j13;
        androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI;
        QwG7ExJ qwG7ExJAXYSYCVY;
        QwG7ExJ qwG7ExJEszJ2B0a;
        QwG7ExJ qwG7ExJEszJ2B0a2;
        QwG7ExJ qwG7ExJEszJ2B0a3;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objSgXstV;
        long j14;
        int i18;
        long j15;
        float f12;
        long j16;
        androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1119119072);
        int i19 = i12 & 1;
        if (i19 != 0) {
            i13 = i11 | 6;
            jqavh2 = jqavh;
        } else if ((i11 & 6) == 0) {
            jqavh2 = jqavh;
            i13 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i11;
        } else {
            jqavh2 = jqavh;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            jZPJpxWz = j10;
            i13 |= ((i12 & 2) == 0 && sFMiYaMK94T.bsO5Vo(jZPJpxWz)) ? 32 : 16;
        } else {
            jZPJpxWz = j10;
        }
        int i20 = i12 & 4;
        if (i20 == 0) {
            if ((i11 & 384) == 0) {
                fAXYSYCVY = f10;
                i13 |= sFMiYaMK94T.oyaOvpOs(fAXYSYCVY) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    jIvfTYNl = j11;
                    if (sFMiYaMK94T.bsO5Vo(jIvfTYNl)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i15;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        i16 = i10;
                        int i21 = sFMiYaMK94T.n84TFkA9(i16) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                        i13 |= i21;
                    } else {
                        i16 = i10;
                    }
                    i13 |= i21;
                } else {
                    i16 = i10;
                }
                if ((i13 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        }
                        if (i20 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i14 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 16) != 0) {
                            iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                            i17 = i13 & (-57345);
                        }
                        j12 = jZPJpxWz;
                        f11 = fAXYSYCVY;
                        j13 = jIvfTYNl;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1119119072, i17, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
                        }
                        lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iELbhX59K, 0, null, 26, null);
                        int i22 = iELbhX59K;
                        androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                        androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                        androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                        androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                        int i23 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                        int i24 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                        boolean z13 = true;
                        qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K, 0, 5, wg91SLQZPJpxWz, qChIE25gIvfTYNl, null, sFMiYaMK94T, i23 | 432 | (i24 << 12), 16);
                        qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i23 | 432 | (i24 << 9), 8);
                        qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(N1vNRFSd.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i23 | 432 | (i24 << 9), 8);
                        qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(XbU7b.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i23 | 432 | (i24 << 9), 8);
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh5), eLbhX59K);
                        if ((i17 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean zANB31q = z10 | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                        if ((i17 & 896) == 256) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z14 = zANB31q | z11;
                        if ((((i17 & 112) ^ 48) > 32 || !sFMiYaMK94T.bsO5Vo(j12)) && (i17 & 48) != 32) {
                        }
                        z12 = z14 | z13;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (!z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            j14 = j12;
                            objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            j14 = j12;
                        }
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA, (Function1) objSgXstV, sFMiYaMK94T, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i18 = i22;
                        j15 = j13;
                        f12 = f11;
                        j16 = j14;
                        jqavh4 = jqavh5;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                        }
                        if ((i12 & 16) != 0) {
                            i13 &= -57345;
                        }
                        jqavh3 = jqavh2;
                    }
                    i17 = i13;
                    iELbhX59K = i16;
                    j12 = jZPJpxWz;
                    f11 = fAXYSYCVY;
                    j13 = jIvfTYNl;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1119119072, i17, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
                    }
                    lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iELbhX59K, 0, null, 26, null);
                    int i25 = iELbhX59K;
                    androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K2 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                    androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz2 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                    androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                    androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl2 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                    int i26 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                    int i27 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                    boolean z15 = true;
                    qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K2, 0, 5, wg91SLQZPJpxWz2, qChIE25gIvfTYNl2, null, sFMiYaMK94T, i26 | 432 | (i27 << 12), 16);
                    qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                    qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(N1vNRFSd.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                    qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(XbU7b.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh6), eLbhX59K);
                    if ((i17 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zANB31q2 = z10 | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                    if ((i17 & 896) == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z16 = zANB31q2 | z11;
                    z15 = ((i17 & 112) ^ 48) > 32 ? false : false;
                    z12 = z16 | z15;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        j14 = j12;
                        objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        j14 = j12;
                        objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA2, (Function1) objSgXstV, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i18 = i25;
                    j15 = j13;
                    f12 = f11;
                    j16 = j14;
                    jqavh4 = jqavh6;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                    i18 = i16;
                    j16 = jZPJpxWz;
                    f12 = fAXYSYCVY;
                    j15 = jIvfTYNl;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(jqavh4, j16, f12, j15, i18, i11, i12));
                }
            }
            i13 |= 3072;
            jIvfTYNl = j11;
            if ((i11 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    i16 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i16)) {
                    }
                    i13 |= i21;
                } else {
                    i16 = i10;
                }
                i13 |= i21;
            } else {
                i16 = i10;
            }
            if ((i13 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    }
                    if (i20 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i14 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 16) != 0) {
                        iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                        i17 = i13 & (-57345);
                    } else {
                        i17 = i13;
                        iELbhX59K = i16;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    }
                    if (i20 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i14 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 16) != 0) {
                        iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                        i17 = i13 & (-57345);
                    } else {
                        i17 = i13;
                        iELbhX59K = i16;
                    }
                }
                j12 = jZPJpxWz;
                f11 = fAXYSYCVY;
                j13 = jIvfTYNl;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1119119072, i17, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iELbhX59K, 0, null, 26, null);
                int i28 = iELbhX59K;
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K3 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz3 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl3 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                int i29 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i210 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                boolean z17 = true;
                qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K3, 0, 5, wg91SLQZPJpxWz3, qChIE25gIvfTYNl3, null, sFMiYaMK94T, i29 | 432 | (i210 << 12), 16);
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i29 | 432 | (i210 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(N1vNRFSd.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i29 | 432 | (i210 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(XbU7b.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i29 | 432 | (i210 << 9), 8);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh7), eLbhX59K);
                if ((i17 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q3 = z10 | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                if ((i17 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z18 = zANB31q3 | z11;
                if (((i17 & 112) ^ 48) > 32) {
                }
                z12 = z18 | z17;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    j14 = j12;
                    objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j14 = j12;
                    objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA3, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i18 = i28;
                j15 = j13;
                f12 = f11;
                j16 = j14;
                jqavh4 = jqavh7;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    }
                    if (i20 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i14 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 16) != 0) {
                        iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                        i17 = i13 & (-57345);
                    } else {
                        i17 = i13;
                        iELbhX59K = i16;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    }
                    if (i20 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i14 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 16) != 0) {
                        iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                        i17 = i13 & (-57345);
                    } else {
                        i17 = i13;
                        iELbhX59K = i16;
                    }
                }
                j12 = jZPJpxWz;
                f11 = fAXYSYCVY;
                j13 = jIvfTYNl;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1119119072, i17, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iELbhX59K, 0, null, 26, null);
                int i211 = iELbhX59K;
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K4 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz4 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl4 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                int i212 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i213 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                boolean z19 = true;
                qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K4, 0, 5, wg91SLQZPJpxWz4, qChIE25gIvfTYNl4, null, sFMiYaMK94T, i212 | 432 | (i213 << 12), 16);
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(N1vNRFSd.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(XbU7b.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA4 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh8), eLbhX59K);
                if ((i17 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q4 = z10 | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                if ((i17 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z110 = zANB31q4 | z11;
                if (((i17 & 112) ^ 48) > 32) {
                }
                z12 = z110 | z19;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    j14 = j12;
                    objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j14 = j12;
                    objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA4, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i18 = i211;
                j15 = j13;
                f12 = f11;
                j16 = j14;
                jqavh4 = jqavh8;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(jqavh4, j16, f12, j15, i18, i11, i12));
            }
        }
        i13 |= 384;
        fAXYSYCVY = f10;
        i14 = i12 & 8;
        if (i14 != 0) {
            if ((i11 & 3072) == 0) {
                jIvfTYNl = j11;
                if (sFMiYaMK94T.bsO5Vo(jIvfTYNl)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i15;
            }
            if ((i11 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    i16 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i16)) {
                    }
                    i13 |= i21;
                } else {
                    i16 = i10;
                }
                i13 |= i21;
            } else {
                i16 = i10;
            }
            if ((i13 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    }
                    if (i20 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i14 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 16) != 0) {
                        iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                        i17 = i13 & (-57345);
                    } else {
                        i17 = i13;
                        iELbhX59K = i16;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    }
                    if (i20 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i14 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 16) != 0) {
                        iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                        i17 = i13 & (-57345);
                    } else {
                        i17 = i13;
                        iELbhX59K = i16;
                    }
                }
                j12 = jZPJpxWz;
                f11 = fAXYSYCVY;
                j13 = jIvfTYNl;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1119119072, i17, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iELbhX59K, 0, null, 26, null);
                int i214 = iELbhX59K;
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K5 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz5 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl5 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                int i215 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i216 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                boolean z111 = true;
                qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K5, 0, 5, wg91SLQZPJpxWz5, qChIE25gIvfTYNl5, null, sFMiYaMK94T, i215 | 432 | (i216 << 12), 16);
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i215 | 432 | (i216 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(N1vNRFSd.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i215 | 432 | (i216 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(XbU7b.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i215 | 432 | (i216 << 9), 8);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA5 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh9), eLbhX59K);
                if ((i17 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q5 = z10 | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                if ((i17 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z112 = zANB31q5 | z11;
                if (((i17 & 112) ^ 48) > 32) {
                }
                z12 = z112 | z111;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    j14 = j12;
                    objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j14 = j12;
                    objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA5, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i18 = i214;
                j15 = j13;
                f12 = f11;
                j16 = j14;
                jqavh4 = jqavh9;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    }
                    if (i20 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i14 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 16) != 0) {
                        iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                        i17 = i13 & (-57345);
                    } else {
                        i17 = i13;
                        iELbhX59K = i16;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    }
                    if (i20 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i14 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 16) != 0) {
                        iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                        i17 = i13 & (-57345);
                    } else {
                        i17 = i13;
                        iELbhX59K = i16;
                    }
                }
                j12 = jZPJpxWz;
                f11 = fAXYSYCVY;
                j13 = jIvfTYNl;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1119119072, i17, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iELbhX59K, 0, null, 26, null);
                int i217 = iELbhX59K;
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K6 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz6 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl6 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                int i218 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i219 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                boolean z113 = true;
                qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K6, 0, 5, wg91SLQZPJpxWz6, qChIE25gIvfTYNl6, null, sFMiYaMK94T, i218 | 432 | (i219 << 12), 16);
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i218 | 432 | (i219 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(N1vNRFSd.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i218 | 432 | (i219 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(XbU7b.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i218 | 432 | (i219 << 9), 8);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA6 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh10), eLbhX59K);
                if ((i17 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q6 = z10 | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                if ((i17 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z114 = zANB31q6 | z11;
                if (((i17 & 112) ^ 48) > 32) {
                }
                z12 = z114 | z113;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    j14 = j12;
                    objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j14 = j12;
                    objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA6, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i18 = i217;
                j15 = j13;
                f12 = f11;
                j16 = j14;
                jqavh4 = jqavh10;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(jqavh4, j16, f12, j15, i18, i11, i12));
            }
        }
        i13 |= 3072;
        jIvfTYNl = j11;
        if ((i11 & 24576) == 0) {
            if ((i12 & 16) == 0) {
                i16 = i10;
                if (sFMiYaMK94T.n84TFkA9(i16)) {
                }
                i13 |= i21;
            } else {
                i16 = i10;
            }
            i13 |= i21;
        } else {
            i16 = i10;
        }
        if ((i13 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i19 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                    jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                }
                if (i20 != 0) {
                    fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                }
                if (i14 != 0) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                if ((i12 & 16) != 0) {
                    iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                    i17 = i13 & (-57345);
                } else {
                    i17 = i13;
                    iELbhX59K = i16;
                }
            } else {
                if (i19 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                    jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                }
                if (i20 != 0) {
                    fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                }
                if (i14 != 0) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                if ((i12 & 16) != 0) {
                    iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                    i17 = i13 & (-57345);
                } else {
                    i17 = i13;
                    iELbhX59K = i16;
                }
            }
            j12 = jZPJpxWz;
            f11 = fAXYSYCVY;
            j13 = jIvfTYNl;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1119119072, i17, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
            }
            lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iELbhX59K, 0, null, 26, null);
            int i2110 = iELbhX59K;
            androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K7 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
            androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz7 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl7 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
            int i2111 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
            int i2112 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
            boolean z115 = true;
            qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K7, 0, 5, wg91SLQZPJpxWz7, qChIE25gIvfTYNl7, null, sFMiYaMK94T, i2111 | 432 | (i2112 << 12), 16);
            qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i2111 | 432 | (i2112 << 9), 8);
            qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(N1vNRFSd.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i2111 | 432 | (i2112 << 9), 8);
            qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(XbU7b.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i2111 | 432 | (i2112 << 9), 8);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA7 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh11), eLbhX59K);
            if ((i17 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zANB31q7 = z10 | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
            if ((i17 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z116 = zANB31q7 | z11;
            if (((i17 & 112) ^ 48) > 32) {
            }
            z12 = z116 | z115;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12) {
                j14 = j12;
                objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                j14 = j12;
                objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA7, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i18 = i2110;
            j15 = j13;
            f12 = f11;
            j16 = j14;
            jqavh4 = jqavh11;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i19 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                    jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                }
                if (i20 != 0) {
                    fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                }
                if (i14 != 0) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                if ((i12 & 16) != 0) {
                    iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                    i17 = i13 & (-57345);
                } else {
                    i17 = i13;
                    iELbhX59K = i16;
                }
            } else {
                if (i19 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                    jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                }
                if (i20 != 0) {
                    fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                }
                if (i14 != 0) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                if ((i12 & 16) != 0) {
                    iELbhX59K = DVb0tc.eszJ2B0a.eLbhX59K();
                    i17 = i13 & (-57345);
                } else {
                    i17 = i13;
                    iELbhX59K = i16;
                }
            }
            j12 = jZPJpxWz;
            f11 = fAXYSYCVY;
            j13 = jIvfTYNl;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1119119072, i17, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:365)");
            }
            lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iELbhX59K, 0, null, 26, null);
            int i2113 = iELbhX59K;
            androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K8 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
            androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz8 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
            androidx.compose.ui.JQAVH jqavh12 = jqavh3;
            androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl8 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
            int i2114 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
            int i2115 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
            boolean z117 = true;
            qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K8, 0, 5, wg91SLQZPJpxWz8, qChIE25gIvfTYNl8, null, sFMiYaMK94T, i2114 | 432 | (i2115 << 12), 16);
            qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i2114 | 432 | (i2115 << 9), 8);
            qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(N1vNRFSd.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i2114 | 432 | (i2115 << 9), 8);
            qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(XbU7b.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i2114 | 432 | (i2115 << 9), 8);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA8 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh12), eLbhX59K);
            if ((i17 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zANB31q8 = z10 | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
            if ((i17 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z118 = zANB31q8 | z11;
            if (((i17 & 112) ^ 48) > 32) {
            }
            z12 = z118 | z117;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12) {
                j14 = j12;
                objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                j14 = j12;
                objSgXstV = new RFQ3AA8(j13, lx1jI, f11, j14, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA8, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i18 = i2113;
            j15 = j13;
            f12 = f11;
            j16 = j14;
            jqavh4 = jqavh12;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(jqavh4, j16, f12, j15, i18, i11, i12));
        }
    }

    public static final void ceTXybVl(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, long j10, float f10, int i10) {
        egsKh(xbU7b, 0.0f, 1.0f, j10, f10, i10);
    }

    public static final androidx.compose.ui.JQAVH d3penA(androidx.compose.ui.JQAVH jqavh) {
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(10);
        return androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(androidx.compose.ui.layout.GMtmhHQ.eszJ2B0a(jqavh, new VVpVRy(fQLLw0g)), true, SFMiYa.INSTANCE), 0.0f, fQLLw0g, 1, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void dUI84(androidx.compose.ui.JQAVH jqavh, long j10, long j11, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        long jZPJpxWz;
        long j12;
        int iEszJ2B0a;
        androidx.compose.ui.JQAVH jqavh3;
        long jUTIfLNK0;
        int i14;
        long j13;
        long j14;
        long j15;
        long j16;
        int i15;
        androidx.compose.ui.JQAVH jqavh4;
        long j17;
        int i16;
        long j18;
        int i17;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1501635280);
        int i18 = i12 & 1;
        if (i18 != 0) {
            i13 = i11 | 6;
            jqavh2 = jqavh;
        } else if ((i11 & 6) == 0) {
            jqavh2 = jqavh;
            i13 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i11;
        } else {
            jqavh2 = jqavh;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            jZPJpxWz = j10;
            i13 |= ((i12 & 2) == 0 && sFMiYaMK94T.bsO5Vo(jZPJpxWz)) ? 32 : 16;
        } else {
            jZPJpxWz = j10;
        }
        if ((i11 & 384) == 0) {
            j12 = j11;
            i13 |= ((i12 & 4) == 0 && sFMiYaMK94T.bsO5Vo(j12)) ? 256 : 128;
        } else {
            j12 = j11;
        }
        if ((i11 & 3072) == 0) {
            if ((i12 & 8) == 0) {
                iEszJ2B0a = i10;
                if (sFMiYaMK94T.n84TFkA9(iEszJ2B0a)) {
                    i17 = 2048;
                }
                i13 |= i17;
            } else {
                iEszJ2B0a = i10;
            }
            i17 = RedirectTrail.MAX_SERIALIZED_LEN;
            i13 |= i17;
        } else {
            iEszJ2B0a = i10;
        }
        if ((i13 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh4 = jqavh2;
            i16 = iEszJ2B0a;
            j18 = jZPJpxWz;
            j17 = j12;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                jqavh3 = i18 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
                if ((i12 & 2) != 0) {
                    jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    i13 &= -113;
                }
                long j19 = jZPJpxWz;
                if ((i12 & 4) != 0) {
                    jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(j19, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                    i13 &= -897;
                } else {
                    jUTIfLNK0 = j12;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                }
                long j20 = jUTIfLNK0;
                i14 = i13;
                j13 = j19;
                j14 = j20;
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                }
                if ((i12 & 4) != 0) {
                    i13 &= -897;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                }
                jqavh3 = jqavh2;
                j14 = j12;
                long j21 = jZPJpxWz;
                i14 = i13;
                j13 = j21;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1501635280, i14, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:143)");
            }
            androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
            androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(HicDZW.INSTANCE), null, 0L, 6, null);
            int i19 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
            int i20 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
            long j22 = j14;
            boolean z10 = true;
            androidx.compose.ui.JQAVH jqavh5 = jqavh3;
            int i21 = i14;
            QwG7ExJ qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 1.0f, qChIE25gIvfTYNl, null, sFMiYaMK94T, i19 | 432 | (i20 << 9), 8);
            QwG7ExJ qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(JQAVH.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i19 | 432 | (i20 << 9), 8);
            long j23 = j13;
            QwG7ExJ qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(Lx1jI.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i19 | 432 | (i20 << 9), 8);
            QwG7ExJ qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(Bv3FS.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i19 | 432 | (i20 << 9), 8);
            androidx.compose.ui.JQAVH jqavhOyaOvpOs = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(d3penA(jqavh5)), aXYSYCVY, eszJ2B0a);
            boolean zMTWLV = ((((i21 & 896) ^ 384) > 256 && sFMiYaMK94T.bsO5Vo(j22)) || (i21 & 384) == 256) | ((((i21 & 7168) ^ 3072) > 2048 && sFMiYaMK94T.n84TFkA9(iEszJ2B0a)) || (i21 & 3072) == 2048) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2);
            if ((((i21 & 112) ^ 48) <= 32 || !sFMiYaMK94T.bsO5Vo(j23)) && (i21 & 48) != 32) {
                z10 = false;
            }
            boolean zMTWLV2 = zMTWLV | z10 | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a4);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV2 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                j15 = j23;
                j16 = j22;
                i15 = iEszJ2B0a;
                W7Cnq5 w7Cnq5 = new W7Cnq5(j16, i15, j15, qwG7ExJEszJ2B0a, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                sFMiYaMK94T.z3luKc(w7Cnq5);
                objSgXstV = w7Cnq5;
            } else {
                i15 = iEszJ2B0a;
                j15 = j23;
                j16 = j22;
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh5;
            j17 = j16;
            i16 = i15;
            j18 = j15;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new GU39Hcg(jqavh4, j18, j17, i16, i11, i12));
        }
    }

    public static final float eLbhX59K(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final void egsKh(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, float f11, long j10, float f12, int i10) {
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a());
        float fDUI84 = fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a());
        float f13 = 2;
        float f14 = fDUI84 / f13;
        boolean z10 = xbU7b.getLayoutDirection() == fxz8mb.AXWzg4r.Ltr;
        float f15 = (z10 ? f10 : 1.0f - f11) * fRjljd6i;
        float f16 = (z10 ? f11 : 1.0f - f10) * fRjljd6i;
        if (DVb0tc.ivfTYNl(i10, DVb0tc.eszJ2B0a.eszJ2B0a()) || fDUI84 > fRjljd6i) {
            androidx.compose.ui.graphics.drawscope.XbU7b.pXVfQS(xbU7b, j10, fu36n3.GU39Hcg.eszJ2B0a(f15, f14), fu36n3.GU39Hcg.eszJ2B0a(f16, f14), f12, 0, null, 0.0f, null, 0, 496, null);
            return;
        }
        float f17 = f12 / f13;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(f17, fRjljd6i - f17);
        float fFloatValue = ((Number) RangesKt.coerceIn(Float.valueOf(f15), closedFloatingPointRangeRangeTo)).floatValue();
        float fFloatValue2 = ((Number) RangesKt.coerceIn(Float.valueOf(f16), closedFloatingPointRangeRangeTo)).floatValue();
        if (Math.abs(f11 - f10) > 0.0f) {
            androidx.compose.ui.graphics.drawscope.XbU7b.pXVfQS(xbU7b, j10, fu36n3.GU39Hcg.eszJ2B0a(fFloatValue, f14), fu36n3.GU39Hcg.eszJ2B0a(fFloatValue2, f14), f12, i10, null, 0.0f, null, 0, 480, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:106:0x013a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0184  */
    /* JADX WARN: Code duplicated, block: B:110:0x0187  */
    /* JADX WARN: Code duplicated, block: B:113:0x0196  */
    /* JADX WARN: Code duplicated, block: B:115:0x019c  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01de  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x0077  */
    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0080  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4 A[PHI: r3 r5 r8 r10 r14
  0x00e4: PHI (r3v27 int) = (r3v17 int), (r3v28 int), (r3v29 int) binds: [B:95:0x0110, B:82:0x00e1, B:83:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e4: PHI (r5v6 androidx.compose.ui.JQAVH) = (r5v3 androidx.compose.ui.JQAVH), (r5v2 androidx.compose.ui.JQAVH), (r5v2 androidx.compose.ui.JQAVH) binds: [B:95:0x0110, B:82:0x00e1, B:83:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e4: PHI (r8v6 float) = (r8v3 float), (r8v2 float), (r8v2 float) binds: [B:95:0x0110, B:82:0x00e1, B:83:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e4: PHI (r10v5 long) = (r10v2 long), (r10v1 long), (r10v1 long) binds: [B:95:0x0110, B:82:0x00e1, B:83:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e4: PHI (r14v6 long) = (r14v3 long), (r14v2 long), (r14v2 long) binds: [B:95:0x0110, B:82:0x00e1, B:83:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0124  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void eszJ2B0a(float f10, androidx.compose.ui.JQAVH jqavh, long j10, float f11, long j11, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        long jZPJpxWz;
        int i14;
        float fAXYSYCVY;
        int i15;
        int i16;
        long jIvfTYNl;
        int i17;
        int i18;
        int iEszJ2B0a;
        float f12;
        androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI;
        float f13;
        boolean z10;
        boolean z11;
        Object objSgXstV;
        long j12;
        long j13;
        OTtpwH oTtpwHNyeBEo;
        int i19;
        int i20;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1746618448);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.oyaOvpOs(f10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i21 = i12 & 2;
        if (i21 == 0) {
            if ((i11 & 48) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 384) == 0) {
                jZPJpxWz = j10;
                if ((i12 & 4) == 0 || !sFMiYaMK94T.bsO5Vo(jZPJpxWz)) {
                    i20 = 128;
                } else {
                    i20 = 256;
                }
                i13 |= i20;
            } else {
                jZPJpxWz = j10;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    fAXYSYCVY = f11;
                    if (sFMiYaMK94T.oyaOvpOs(fAXYSYCVY)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i15;
                }
                i16 = i12 & 16;
                if (i16 != 0) {
                    if ((i11 & 24576) == 0) {
                        jIvfTYNl = j11;
                        if (sFMiYaMK94T.bsO5Vo(jIvfTYNl)) {
                            i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i17 = 8192;
                        }
                        i13 |= i17;
                    }
                    if ((i11 & 196608) == 0) {
                        i18 = i10;
                        if ((i12 & 32) == 0 || !sFMiYaMK94T.n84TFkA9(i18)) {
                            i19 = 65536;
                        } else {
                            i19 = 131072;
                        }
                        i13 |= i19;
                    } else {
                        i18 = i10;
                    }
                    if ((i13 & 74899) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i11 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                            if (i21 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if ((i12 & 4) != 0) {
                                jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                                i13 &= -897;
                            }
                            if (i14 != 0) {
                                fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                            }
                            if (i16 != 0) {
                                jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                            }
                            if ((i12 & 32) != 0) {
                                i13 &= -458753;
                                iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                            }
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                            }
                            f12 = f10 >= 0.0f ? f10 : 0.0f;
                            if (f12 > 1.0f) {
                                f12 = 1.0f;
                            }
                            lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                            f13 = f12;
                            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                            boolean zOyaOvpOs = sFMiYaMK94T.oyaOvpOs(f13);
                            boolean z12 = true;
                            if ((57344 & i13) == 16384) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            boolean zANB31q = zOyaOvpOs | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                            if ((((i13 & 896) ^ 384) > 256 || !sFMiYaMK94T.bsO5Vo(jZPJpxWz)) && (i13 & 384) != 256) {
                            }
                            z11 = zANB31q | z12;
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA, (Function1) objSgXstV, sFMiYaMK94T, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            if ((i12 & 4) != 0) {
                                i13 &= -897;
                            }
                            if ((i12 & 32) != 0) {
                                i13 &= -458753;
                            }
                        }
                        iEszJ2B0a = i18;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                        }
                        if (f10 >= 0.0f) {
                        }
                        if (f12 > 1.0f) {
                            f12 = 1.0f;
                        }
                        lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                        f13 = f12;
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                        boolean zOyaOvpOs2 = sFMiYaMK94T.oyaOvpOs(f13);
                        boolean z13 = true;
                        if ((57344 & i13) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean zANB31q2 = zOyaOvpOs2 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                        z13 = ((i13 & 896) ^ 384) > 256 ? false : false;
                        z11 = zANB31q2 | z13;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z11) {
                            objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA2, (Function1) objSgXstV, sFMiYaMK94T, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        iEszJ2B0a = i18;
                    }
                    j12 = jZPJpxWz;
                    j13 = jIvfTYNl;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(f10, jqavh2, j12, fAXYSYCVY, j13, iEszJ2B0a, i11, i12));
                    }
                }
                i13 |= 24576;
                jIvfTYNl = j11;
                if ((i11 & 196608) == 0) {
                    i18 = i10;
                    if ((i12 & 32) == 0) {
                        i19 = 65536;
                    } else {
                        i19 = 65536;
                    }
                    i13 |= i19;
                } else {
                    i18 = i10;
                }
                if ((i13 & 74899) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    } else {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f10 >= 0.0f) {
                    }
                    if (f12 > 1.0f) {
                        f12 = 1.0f;
                    }
                    lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                    f13 = f12;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                    boolean zOyaOvpOs3 = sFMiYaMK94T.oyaOvpOs(f13);
                    boolean z14 = true;
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zANB31q3 = zOyaOvpOs3 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    z11 = zANB31q3 | z14;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA3, (Function1) objSgXstV, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    } else {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f10 >= 0.0f) {
                    }
                    if (f12 > 1.0f) {
                        f12 = 1.0f;
                    }
                    lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                    f13 = f12;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA4 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                    boolean zOyaOvpOs4 = sFMiYaMK94T.oyaOvpOs(f13);
                    boolean z15 = true;
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zANB31q4 = zOyaOvpOs4 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    z11 = zANB31q4 | z15;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA4, (Function1) objSgXstV, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                j12 = jZPJpxWz;
                j13 = jIvfTYNl;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(f10, jqavh2, j12, fAXYSYCVY, j13, iEszJ2B0a, i11, i12));
                }
            }
            i13 |= 3072;
            fAXYSYCVY = f11;
            i16 = i12 & 16;
            if (i16 != 0) {
                if ((i11 & 24576) == 0) {
                    jIvfTYNl = j11;
                    if (sFMiYaMK94T.bsO5Vo(jIvfTYNl)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i13 |= i17;
                }
                if ((i11 & 196608) == 0) {
                    i18 = i10;
                    if ((i12 & 32) == 0) {
                        i19 = 65536;
                    } else {
                        i19 = 65536;
                    }
                    i13 |= i19;
                } else {
                    i18 = i10;
                }
                if ((i13 & 74899) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    } else {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f10 >= 0.0f) {
                    }
                    if (f12 > 1.0f) {
                        f12 = 1.0f;
                    }
                    lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                    f13 = f12;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA5 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                    boolean zOyaOvpOs5 = sFMiYaMK94T.oyaOvpOs(f13);
                    boolean z16 = true;
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zANB31q5 = zOyaOvpOs5 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    z11 = zANB31q5 | z16;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA5, (Function1) objSgXstV, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    } else {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f10 >= 0.0f) {
                    }
                    if (f12 > 1.0f) {
                        f12 = 1.0f;
                    }
                    lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                    f13 = f12;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA6 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                    boolean zOyaOvpOs6 = sFMiYaMK94T.oyaOvpOs(f13);
                    boolean z17 = true;
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zANB31q6 = zOyaOvpOs6 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    z11 = zANB31q6 | z17;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA6, (Function1) objSgXstV, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                j12 = jZPJpxWz;
                j13 = jIvfTYNl;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(f10, jqavh2, j12, fAXYSYCVY, j13, iEszJ2B0a, i11, i12));
                }
            }
            i13 |= 24576;
            jIvfTYNl = j11;
            if ((i11 & 196608) == 0) {
                i18 = i10;
                if ((i12 & 32) == 0) {
                    i19 = 65536;
                } else {
                    i19 = 65536;
                }
                i13 |= i19;
            } else {
                i18 = i10;
            }
            if ((i13 & 74899) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f10 >= 0.0f) {
                }
                if (f12 > 1.0f) {
                    f12 = 1.0f;
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                f13 = f12;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA7 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                boolean zOyaOvpOs7 = sFMiYaMK94T.oyaOvpOs(f13);
                boolean z18 = true;
                if ((57344 & i13) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q7 = zOyaOvpOs7 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                if (((i13 & 896) ^ 384) > 256) {
                }
                z11 = zANB31q7 | z18;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA7, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f10 >= 0.0f) {
                }
                if (f12 > 1.0f) {
                    f12 = 1.0f;
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                f13 = f12;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA8 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                boolean zOyaOvpOs8 = sFMiYaMK94T.oyaOvpOs(f13);
                boolean z19 = true;
                if ((57344 & i13) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q8 = zOyaOvpOs8 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                if (((i13 & 896) ^ 384) > 256) {
                }
                z11 = zANB31q8 | z19;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA8, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            j12 = jZPJpxWz;
            j13 = jIvfTYNl;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(f10, jqavh2, j12, fAXYSYCVY, j13, iEszJ2B0a, i11, i12));
            }
        }
        i13 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 384) == 0) {
            jZPJpxWz = j10;
            if ((i12 & 4) == 0) {
                i20 = 128;
            } else {
                i20 = 128;
            }
            i13 |= i20;
        } else {
            jZPJpxWz = j10;
        }
        i14 = i12 & 8;
        if (i14 != 0) {
            if ((i11 & 3072) == 0) {
                fAXYSYCVY = f11;
                if (sFMiYaMK94T.oyaOvpOs(fAXYSYCVY)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i15;
            }
            i16 = i12 & 16;
            if (i16 != 0) {
                if ((i11 & 24576) == 0) {
                    jIvfTYNl = j11;
                    if (sFMiYaMK94T.bsO5Vo(jIvfTYNl)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i13 |= i17;
                }
                if ((i11 & 196608) == 0) {
                    i18 = i10;
                    if ((i12 & 32) == 0) {
                        i19 = 65536;
                    } else {
                        i19 = 65536;
                    }
                    i13 |= i19;
                } else {
                    i18 = i10;
                }
                if ((i13 & 74899) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    } else {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f10 >= 0.0f) {
                    }
                    if (f12 > 1.0f) {
                        f12 = 1.0f;
                    }
                    lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                    f13 = f12;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA9 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                    boolean zOyaOvpOs9 = sFMiYaMK94T.oyaOvpOs(f13);
                    boolean z110 = true;
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zANB31q9 = zOyaOvpOs9 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    z11 = zANB31q9 | z110;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA9, (Function1) objSgXstV, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    } else {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                        }
                        if (i16 != 0) {
                            jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                        }
                        if ((i12 & 32) != 0) {
                            i13 &= -458753;
                            iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                        } else {
                            iEszJ2B0a = i18;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                    }
                    if (f10 >= 0.0f) {
                    }
                    if (f12 > 1.0f) {
                        f12 = 1.0f;
                    }
                    lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                    f13 = f12;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA10 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                    boolean zOyaOvpOs10 = sFMiYaMK94T.oyaOvpOs(f13);
                    boolean z111 = true;
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zANB31q10 = zOyaOvpOs10 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    z11 = zANB31q10 | z111;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA10, (Function1) objSgXstV, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                j12 = jZPJpxWz;
                j13 = jIvfTYNl;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(f10, jqavh2, j12, fAXYSYCVY, j13, iEszJ2B0a, i11, i12));
                }
            }
            i13 |= 24576;
            jIvfTYNl = j11;
            if ((i11 & 196608) == 0) {
                i18 = i10;
                if ((i12 & 32) == 0) {
                    i19 = 65536;
                } else {
                    i19 = 65536;
                }
                i13 |= i19;
            } else {
                i18 = i10;
            }
            if ((i13 & 74899) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f10 >= 0.0f) {
                }
                if (f12 > 1.0f) {
                    f12 = 1.0f;
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                f13 = f12;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA11 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                boolean zOyaOvpOs11 = sFMiYaMK94T.oyaOvpOs(f13);
                boolean z112 = true;
                if ((57344 & i13) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q11 = zOyaOvpOs11 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                if (((i13 & 896) ^ 384) > 256) {
                }
                z11 = zANB31q11 | z112;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA11, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f10 >= 0.0f) {
                }
                if (f12 > 1.0f) {
                    f12 = 1.0f;
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                f13 = f12;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA12 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                boolean zOyaOvpOs12 = sFMiYaMK94T.oyaOvpOs(f13);
                boolean z113 = true;
                if ((57344 & i13) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q12 = zOyaOvpOs12 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                if (((i13 & 896) ^ 384) > 256) {
                }
                z11 = zANB31q12 | z113;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA12, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            j12 = jZPJpxWz;
            j13 = jIvfTYNl;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(f10, jqavh2, j12, fAXYSYCVY, j13, iEszJ2B0a, i11, i12));
            }
        }
        i13 |= 3072;
        fAXYSYCVY = f11;
        i16 = i12 & 16;
        if (i16 != 0) {
            if ((i11 & 24576) == 0) {
                jIvfTYNl = j11;
                if (sFMiYaMK94T.bsO5Vo(jIvfTYNl)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i13 |= i17;
            }
            if ((i11 & 196608) == 0) {
                i18 = i10;
                if ((i12 & 32) == 0) {
                    i19 = 65536;
                } else {
                    i19 = 65536;
                }
                i13 |= i19;
            } else {
                i18 = i10;
            }
            if ((i13 & 74899) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f10 >= 0.0f) {
                }
                if (f12 > 1.0f) {
                    f12 = 1.0f;
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                f13 = f12;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA13 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                boolean zOyaOvpOs13 = sFMiYaMK94T.oyaOvpOs(f13);
                boolean z114 = true;
                if ((57344 & i13) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q13 = zOyaOvpOs13 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                if (((i13 & 896) ^ 384) > 256) {
                }
                z11 = zANB31q13 | z114;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA13, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                    }
                    if (i16 != 0) {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                        iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                    } else {
                        iEszJ2B0a = i18;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
                }
                if (f10 >= 0.0f) {
                }
                if (f12 > 1.0f) {
                    f12 = 1.0f;
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
                f13 = f12;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA14 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
                boolean zOyaOvpOs14 = sFMiYaMK94T.oyaOvpOs(f13);
                boolean z115 = true;
                if ((57344 & i13) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q14 = zOyaOvpOs14 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
                if (((i13 & 896) ^ 384) > 256) {
                }
                z11 = zANB31q14 | z115;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA14, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            j12 = jZPJpxWz;
            j13 = jIvfTYNl;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(f10, jqavh2, j12, fAXYSYCVY, j13, iEszJ2B0a, i11, i12));
            }
        }
        i13 |= 24576;
        jIvfTYNl = j11;
        if ((i11 & 196608) == 0) {
            i18 = i10;
            if ((i12 & 32) == 0) {
                i19 = 65536;
            } else {
                i19 = 65536;
            }
            i13 |= i19;
        } else {
            i18 = i10;
        }
        if ((i13 & 74899) == 74898) {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i21 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    i13 &= -897;
                }
                if (i14 != 0) {
                    fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                }
                if (i16 != 0) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                if ((i12 & 32) != 0) {
                    i13 &= -458753;
                    iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                } else {
                    iEszJ2B0a = i18;
                }
            } else {
                if (i21 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    i13 &= -897;
                }
                if (i14 != 0) {
                    fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                }
                if (i16 != 0) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                if ((i12 & 32) != 0) {
                    i13 &= -458753;
                    iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                } else {
                    iEszJ2B0a = i18;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
            }
            if (f10 >= 0.0f) {
            }
            if (f12 > 1.0f) {
                f12 = 1.0f;
            }
            lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
            f13 = f12;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA15 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
            boolean zOyaOvpOs15 = sFMiYaMK94T.oyaOvpOs(f13);
            boolean z116 = true;
            if ((57344 & i13) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zANB31q15 = zOyaOvpOs15 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
            if (((i13 & 896) ^ 384) > 256) {
            }
            z11 = zANB31q15 | z116;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA15, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i21 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    i13 &= -897;
                }
                if (i14 != 0) {
                    fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                }
                if (i16 != 0) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                if ((i12 & 32) != 0) {
                    i13 &= -458753;
                    iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                } else {
                    iEszJ2B0a = i18;
                }
            } else {
                if (i21 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    jZPJpxWz = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).zPJpxWz();
                    i13 &= -897;
                }
                if (i14 != 0) {
                    fAXYSYCVY = Db8eU7XV.eszJ2B0a.aXYSYCVY();
                }
                if (i16 != 0) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                if ((i12 & 32) != 0) {
                    i13 &= -458753;
                    iEszJ2B0a = DVb0tc.eszJ2B0a.eszJ2B0a();
                } else {
                    iEszJ2B0a = i18;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:326)");
            }
            if (f10 >= 0.0f) {
            }
            if (f12 > 1.0f) {
                f12 = 1.0f;
            }
            lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fAXYSYCVY), 0.0f, iEszJ2B0a, 0, null, 26, null);
            f13 = f12;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA16 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eLbhX59K(jqavh2, f13, null, 0, 6, null), eLbhX59K);
            boolean zOyaOvpOs16 = sFMiYaMK94T.oyaOvpOs(f13);
            boolean z117 = true;
            if ((57344 & i13) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zANB31q16 = zOyaOvpOs16 | z10 | sFMiYaMK94T.aNB31q(lx1jI);
            if (((i13 & 896) ^ 384) > 256) {
            }
            z11 = zANB31q16 | z117;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(f13, jIvfTYNl, lx1jI, jZPJpxWz);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA16, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        j12 = jZPJpxWz;
        j13 = jIvfTYNl;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(f10, jqavh2, j12, fAXYSYCVY, j13, iEszJ2B0a, i11, i12));
        }
    }

    public static final void fk0tr(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI) {
        jdF33N(xbU7b, f10, f11, j10, lx1jI);
    }

    public static final void gA0EO(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI) {
        jdF33N(xbU7b, 0.0f, 360.0f, j10, lx1jI);
    }

    public static final float ivfTYNl(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final void jdF33N(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI) {
        float f12 = 2;
        float fOsx7Pl0E = lx1jI.osx7Pl0E() / f12;
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()) - (f12 * fOsx7Pl0E);
        androidx.compose.ui.graphics.drawscope.XbU7b.dhljW(xbU7b, j10, f10, f11, false, fu36n3.GU39Hcg.eszJ2B0a(fOsx7Pl0E, fOsx7Pl0E), fu36n3.SFMiYa.eszJ2B0a(fRjljd6i, fRjljd6i), 0.0f, lx1jI, null, 0, 832, null);
    }

    public static final float oZ7qYn(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final int osx7Pl0E(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).intValue();
    }

    public static final float qLLw0g(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final float rjljd6i(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final void z3luKc(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, float f11, float f12, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI) {
        jdF33N(xbU7b, f10 + (DVb0tc.ivfTYNl(lx1jI.aXYSYCVY(), DVb0tc.eszJ2B0a.eszJ2B0a()) ? 0.0f : ((f11 / fxz8mb.GU39Hcg.qLLw0g(eLbhX59K / 2)) * 57.29578f) / 2.0f), Math.max(f12, 0.1f), j10, lx1jI);
    }

    public static final float zDWsfFRp(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final float zPJpxWz(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }
}
