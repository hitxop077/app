package androidx.compose.material3;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.graphics.DVb0tc;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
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
public abstract class ZQB7k {
    public static final androidx.compose.ui.JQAVH aXYSYCVY;
    public static final androidx.compose.animation.core.H8UuVVi dUI84;
    public static final float eLbhX59K;
    public static final float eszJ2B0a;
    public static final float ivfTYNl;
    public static final androidx.compose.animation.core.H8UuVVi oZ7qYn;
    public static final androidx.compose.animation.core.H8UuVVi osx7Pl0E;
    public static final androidx.compose.animation.core.H8UuVVi rjljd6i;
    public static final float zDWsfFRp;
    public static final androidx.compose.animation.core.H8UuVVi zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Function0<Float> $coercedProgress;
        final /* synthetic */ long $color;
        final /* synthetic */ float $gapSize;
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.Lx1jI $stroke;
        final /* synthetic */ int $strokeCap;
        final /* synthetic */ float $strokeWidth;
        final /* synthetic */ long $trackColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Function0<Float> function0, int i10, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI, long j11) {
            super(1);
            this.$coercedProgress = function0;
            this.$strokeCap = i10;
            this.$gapSize = f10;
            this.$strokeWidth = f11;
            this.$trackColor = j10;
            this.$stroke = lx1jI;
            this.$color = j11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            float fFloatValue = this.$coercedProgress.invoke().floatValue() * 360.0f;
            float fQLLw0g = (((DVb0tc.ivfTYNl(this.$strokeCap, DVb0tc.eszJ2B0a.eszJ2B0a()) || fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a()) > fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a())) ? this.$gapSize : fxz8mb.GU39Hcg.qLLw0g(this.$gapSize + this.$strokeWidth)) / ((float) (((double) xbU7b.u4hrVG5i(fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()))) * 3.141592653589793d))) * 360.0f;
            ZQB7k.mTWLV(xbU7b, 270.0f + fFloatValue + Math.min(fFloatValue, fQLLw0g), (360.0f - fFloatValue) - (Math.min(fFloatValue, fQLLw0g) * 2), this.$trackColor, this.$stroke);
            ZQB7k.jAM6dcNA(xbU7b, 270.0f, fFloatValue, this.$color, this.$stroke);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends Lambda implements Function1 {
        public static final AXWzg4r INSTANCE = new AXWzg4r();

        public AXWzg4r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1800);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 1000), ZQB7k.oZ7qYn);
            aAnYcst.osx7Pl0E(Float.valueOf(1.0f), 1567);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function1 {
        final /* synthetic */ Function0<Float> $coercedProgress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Function0<Float> function0) {
            super(1);
            this.$coercedProgress = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.supclA(xR9Xco, new androidx.compose.ui.semantics.XbU7b(this.$coercedProgress.invoke().floatValue(), RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        public static final GU39Hcg INSTANCE = new GU39Hcg();

        public GU39Hcg() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1332);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 666), ZQB7k.zPJpxWz);
            aAnYcst.osx7Pl0E(Float.valueOf(290.0f), aAnYcst.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function0 {
        final /* synthetic */ Function0<Float> $progress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(Function0<Float> function0) {
            super(0);
            this.$progress = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(RangesKt.coerceIn(this.$progress.invoke().floatValue(), 0.0f, 1.0f));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function3 {
        public static final HicDZW INSTANCE = new HicDZW();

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

        public HicDZW() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m170invoke3p2s80s((androidx.compose.ui.layout.QLaNltKD) obj, (androidx.compose.ui.layout.QChIE25g) obj2, ((fxz8mb.AAnYcst) obj3).jAM6dcNA());
        }

        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
        public final androidx.compose.ui.layout.O0DWnU m170invoke3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
            int iE0iijGfH = qLaNltKD.e0iijGfH(ZQB7k.eszJ2B0a);
            int i10 = iE0iijGfH * 2;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.yxejkub(j10, 0, i10));
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1() - i10, null, new MY3jR(cuakH3s9PIeOLUO0, iE0iijGfH), 4, null);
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
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends Lambda implements Function1 {
        public static final JmXmcSi INSTANCE = new JmXmcSi();

        public JmXmcSi() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1800);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 1267), ZQB7k.rjljd6i);
            aAnYcst.osx7Pl0E(Float.valueOf(1.0f), 1800);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ QwG7ExJ $baseRotation;
        final /* synthetic */ long $color;
        final /* synthetic */ QwG7ExJ $currentRotation;
        final /* synthetic */ QwG7ExJ $endAngle;
        final /* synthetic */ QwG7ExJ $startAngle;
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.Lx1jI $stroke;
        final /* synthetic */ float $strokeWidth;
        final /* synthetic */ long $trackColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, QwG7ExJ qwG7ExJ3, QwG7ExJ qwG7ExJ4, float f10, long j11) {
            super(1);
            this.$trackColor = j10;
            this.$stroke = lx1jI;
            this.$currentRotation = qwG7ExJ;
            this.$endAngle = qwG7ExJ2;
            this.$startAngle = qwG7ExJ3;
            this.$baseRotation = qwG7ExJ4;
            this.$strokeWidth = f10;
            this.$color = j11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            ZQB7k.rJCQt16(xbU7b, this.$trackColor, this.$stroke);
            ZQB7k.rtsRj(xbU7b, ((Number) this.$startAngle.getValue()).floatValue() + (((((Number) this.$currentRotation.getValue()).floatValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) this.$baseRotation.getValue()).floatValue(), this.$strokeWidth, Math.abs(((Number) this.$endAngle.getValue()).floatValue() - ((Number) this.$startAngle.getValue()).floatValue()), this.$color, this.$stroke);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function1 {
        final /* synthetic */ long $color;
        final /* synthetic */ int $strokeCap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(long j10, int i10) {
            super(1);
            this.$color = j10;
            this.$strokeCap = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            ZTkvew3 zTkvew3 = ZTkvew3.eszJ2B0a;
            zTkvew3.eszJ2B0a(xbU7b, zTkvew3.uTIfLNK0(), this.$color, this.$strokeCap);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Function0<Float> $coercedProgress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Function0<Float> function0) {
            super(1);
            this.$coercedProgress = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.supclA(xR9Xco, new androidx.compose.ui.semantics.XbU7b(this.$coercedProgress.invoke().floatValue(), RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $color;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ int $strokeCap;
        final /* synthetic */ float $strokeWidth;
        final /* synthetic */ long $trackColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.compose.ui.JQAVH jqavh, long j10, float f10, long j11, int i10, int i11, int i12) {
            super(2);
            this.$modifier = jqavh;
            this.$color = j10;
            this.$strokeWidth = f10;
            this.$trackColor = j11;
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
            ZQB7k.aXYSYCVY(this.$modifier, this.$color, this.$strokeWidth, this.$trackColor, this.$strokeCap, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function1 {
        public static final NUIvmoc INSTANCE = new NUIvmoc();

        public NUIvmoc() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1800);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 0), ZQB7k.osx7Pl0E);
            aAnYcst.osx7Pl0E(Float.valueOf(1.0f), 750);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends Lambda implements Function1 {
        public static final O5Z56VT6 INSTANCE = new O5Z56VT6();

        public O5Z56VT6() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1800);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 333), ZQB7k.dUI84);
            aAnYcst.osx7Pl0E(Float.valueOf(1.0f), 1183);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $color;
        final /* synthetic */ float $gapSize;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Float> $progress;
        final /* synthetic */ int $strokeCap;
        final /* synthetic */ float $strokeWidth;
        final /* synthetic */ long $trackColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Function0<Float> function0, androidx.compose.ui.JQAVH jqavh, long j10, float f10, long j11, int i10, float f11, int i11, int i12) {
            super(2);
            this.$progress = function0;
            this.$modifier = jqavh;
            this.$color = j10;
            this.$strokeWidth = f10;
            this.$trackColor = j11;
            this.$strokeCap = i10;
            this.$gapSize = f11;
            this.$$changed = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ZQB7k.eszJ2B0a(this.$progress, this.$modifier, this.$color, this.$strokeWidth, this.$trackColor, this.$strokeCap, this.$gapSize, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $color;
        final /* synthetic */ Function1<androidx.compose.ui.graphics.drawscope.XbU7b, Unit> $drawStopIndicator;
        final /* synthetic */ float $gapSize;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Float> $progress;
        final /* synthetic */ int $strokeCap;
        final /* synthetic */ long $trackColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SFMiYa(Function0<Float> function0, androidx.compose.ui.JQAVH jqavh, long j10, long j11, int i10, float f10, Function1<? super androidx.compose.ui.graphics.drawscope.XbU7b, Unit> function1, int i11, int i12) {
            super(2);
            this.$progress = function0;
            this.$modifier = jqavh;
            this.$color = j10;
            this.$trackColor = j11;
            this.$strokeCap = i10;
            this.$gapSize = f10;
            this.$drawStopIndicator = function1;
            this.$$changed = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ZQB7k.eLbhX59K(this.$progress, this.$modifier, this.$color, this.$trackColor, this.$strokeCap, this.$gapSize, this.$drawStopIndicator, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function1 {
        final /* synthetic */ long $color;
        final /* synthetic */ QwG7ExJ $firstLineHead;
        final /* synthetic */ QwG7ExJ $firstLineTail;
        final /* synthetic */ float $gapSize;
        final /* synthetic */ QwG7ExJ $secondLineHead;
        final /* synthetic */ QwG7ExJ $secondLineTail;
        final /* synthetic */ int $strokeCap;
        final /* synthetic */ long $trackColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(int i10, float f10, QwG7ExJ qwG7ExJ, long j10, QwG7ExJ qwG7ExJ2, long j11, QwG7ExJ qwG7ExJ3, QwG7ExJ qwG7ExJ4) {
            super(1);
            this.$strokeCap = i10;
            this.$gapSize = f10;
            this.$firstLineHead = qwG7ExJ;
            this.$trackColor = j10;
            this.$firstLineTail = qwG7ExJ2;
            this.$color = j11;
            this.$secondLineHead = qwG7ExJ3;
            this.$secondLineTail = qwG7ExJ4;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            androidx.compose.ui.graphics.drawscope.XbU7b xbU7b2;
            float fDUI84 = fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a());
            float fQLLw0g = ((DVb0tc.ivfTYNl(this.$strokeCap, DVb0tc.eszJ2B0a.eszJ2B0a()) || fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a()) > fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a())) ? this.$gapSize : fxz8mb.GU39Hcg.qLLw0g(this.$gapSize + xbU7b.u4hrVG5i(fDUI84))) / xbU7b.u4hrVG5i(fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()));
            if (((Number) this.$firstLineHead.getValue()).floatValue() < 1.0f - fQLLw0g) {
                xbU7b2 = xbU7b;
                ZQB7k.oyaOvpOs(xbU7b2, ((Number) this.$firstLineHead.getValue()).floatValue() > 0.0f ? ((Number) this.$firstLineHead.getValue()).floatValue() + fQLLw0g : 0.0f, 1.0f, this.$trackColor, fDUI84, this.$strokeCap);
            } else {
                xbU7b2 = xbU7b;
            }
            if (((Number) this.$firstLineHead.getValue()).floatValue() - ((Number) this.$firstLineTail.getValue()).floatValue() > 0.0f) {
                ZQB7k.oyaOvpOs(xbU7b2, ((Number) this.$firstLineHead.getValue()).floatValue(), ((Number) this.$firstLineTail.getValue()).floatValue(), this.$color, fDUI84, this.$strokeCap);
            }
            if (((Number) this.$firstLineTail.getValue()).floatValue() > fQLLw0g) {
                ZQB7k.oyaOvpOs(xbU7b2, ((Number) this.$secondLineHead.getValue()).floatValue() > 0.0f ? ((Number) this.$secondLineHead.getValue()).floatValue() + fQLLw0g : 0.0f, ((Number) this.$firstLineTail.getValue()).floatValue() < 1.0f ? ((Number) this.$firstLineTail.getValue()).floatValue() - fQLLw0g : 1.0f, this.$trackColor, fDUI84, this.$strokeCap);
            }
            if (((Number) this.$secondLineHead.getValue()).floatValue() - ((Number) this.$secondLineTail.getValue()).floatValue() > 0.0f) {
                ZQB7k.oyaOvpOs(xbU7b2, ((Number) this.$secondLineHead.getValue()).floatValue(), ((Number) this.$secondLineTail.getValue()).floatValue(), this.$color, fDUI84, this.$strokeCap);
            }
            if (((Number) this.$secondLineTail.getValue()).floatValue() > fQLLw0g) {
                ZQB7k.oyaOvpOs(xbU7b2, 0.0f, ((Number) this.$secondLineTail.getValue()).floatValue() < 1.0f ? ((Number) this.$secondLineTail.getValue()).floatValue() - fQLLw0g : 1.0f, this.$trackColor, fDUI84, this.$strokeCap);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $color;
        final /* synthetic */ float $gapSize;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ int $strokeCap;
        final /* synthetic */ long $trackColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(androidx.compose.ui.JQAVH jqavh, long j10, long j11, int i10, float f10, int i11, int i12) {
            super(2);
            this.$modifier = jqavh;
            this.$color = j10;
            this.$trackColor = j11;
            this.$strokeCap = i10;
            this.$gapSize = f10;
            this.$$changed = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ZQB7k.zDWsfFRp(this.$modifier, this.$color, this.$trackColor, this.$strokeCap, this.$gapSize, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function1 {
        final /* synthetic */ Function0<Float> $coercedProgress;
        final /* synthetic */ long $color;
        final /* synthetic */ Function1<androidx.compose.ui.graphics.drawscope.XbU7b, Unit> $drawStopIndicator;
        final /* synthetic */ float $gapSize;
        final /* synthetic */ int $strokeCap;
        final /* synthetic */ long $trackColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public VVpVRy(int i10, float f10, Function0<Float> function0, long j10, long j11, Function1<? super androidx.compose.ui.graphics.drawscope.XbU7b, Unit> function1) {
            super(1);
            this.$strokeCap = i10;
            this.$gapSize = f10;
            this.$coercedProgress = function0;
            this.$trackColor = j10;
            this.$color = j11;
            this.$drawStopIndicator = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            androidx.compose.ui.graphics.drawscope.XbU7b xbU7b2;
            float fDUI84 = fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a());
            float fQLLw0g = ((DVb0tc.ivfTYNl(this.$strokeCap, DVb0tc.eszJ2B0a.eszJ2B0a()) || fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a()) > fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a())) ? this.$gapSize : fxz8mb.GU39Hcg.qLLw0g(this.$gapSize + xbU7b.u4hrVG5i(fDUI84))) / xbU7b.u4hrVG5i(fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()));
            float fFloatValue = this.$coercedProgress.invoke().floatValue();
            float fMin = fFloatValue + Math.min(fFloatValue, fQLLw0g);
            if (fMin <= 1.0f) {
                xbU7b2 = xbU7b;
                ZQB7k.oyaOvpOs(xbU7b2, fMin, 1.0f, this.$trackColor, fDUI84, this.$strokeCap);
            } else {
                xbU7b2 = xbU7b;
            }
            ZQB7k.oyaOvpOs(xbU7b2, 0.0f, fFloatValue, this.$color, fDUI84, this.$strokeCap);
            this.$drawStopIndicator.invoke(xbU7b2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        public static final W7Cnq5 INSTANCE = new W7Cnq5();

        public W7Cnq5() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1332);
            aAnYcst.ivfTYNl(aAnYcst.osx7Pl0E(Float.valueOf(0.0f), 0), ZQB7k.zPJpxWz);
            aAnYcst.osx7Pl0E(Float.valueOf(290.0f), 666);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Function0<Float> $progress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function0<Float> function0) {
            super(0);
            this.$progress = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(RangesKt.coerceIn(this.$progress.invoke().floatValue(), 0.0f, 1.0f));
        }
    }

    static {
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(10);
        eszJ2B0a = fQLLw0g;
        aXYSYCVY = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(androidx.compose.ui.layout.GMtmhHQ.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, HicDZW.INSTANCE), true, JQAVH.INSTANCE), 0.0f, fQLLw0g, 1, null);
        eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(240);
        hxbkw.U080F u080f = hxbkw.U080F.eszJ2B0a;
        zDWsfFRp = u080f.osx7Pl0E();
        ivfTYNl = fxz8mb.GU39Hcg.qLLw0g(u080f.eLbhX59K() - fxz8mb.GU39Hcg.qLLw0g(u080f.osx7Pl0E() * 2));
        osx7Pl0E = new androidx.compose.animation.core.H8UuVVi(0.2f, 0.0f, 0.8f, 1.0f);
        dUI84 = new androidx.compose.animation.core.H8UuVVi(0.4f, 0.0f, 1.0f, 1.0f);
        oZ7qYn = new androidx.compose.animation.core.H8UuVVi(0.0f, 0.0f, 0.65f, 1.0f);
        rjljd6i = new androidx.compose.animation.core.H8UuVVi(0.1f, 0.0f, 0.45f, 1.0f);
        zPJpxWz = new androidx.compose.animation.core.H8UuVVi(0.4f, 0.0f, 0.2f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0286  */
    /* JADX WARN: Code duplicated, block: B:103:0x0289  */
    /* JADX WARN: Code duplicated, block: B:106:0x0293  */
    /* JADX WARN: Code duplicated, block: B:108:0x0299  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:121:0x02da  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7 A[PHI: r1 r4 r9 r11 r13
  0x00c7: PHI (r1v13 androidx.compose.ui.JQAVH) = (r1v3 androidx.compose.ui.JQAVH), (r1v16 androidx.compose.ui.JQAVH) binds: [B:86:0x00f7, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r4v23 int) = (r4v14 int), (r4v25 int) binds: [B:86:0x00f7, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r9v10 long) = (r9v2 long), (r9v1 long) binds: [B:86:0x00f7, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r11v22 float) = (r11v3 float), (r11v2 float) binds: [B:86:0x00f7, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r13v18 long) = (r13v2 long), (r13v1 long) binds: [B:86:0x00f7, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x010c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0256  */
    /* JADX WARN: Code duplicated, block: B:95:0x025c  */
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
        long jAXYSYCVY;
        float fOZ7qYn;
        long jOsx7Pl0E;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        int iIvfTYNl;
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
        Object objSgXstV;
        long j14;
        long j15;
        long j16;
        float f12;
        long j17;
        int i18;
        androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        int i19;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-115871647);
        int i20 = i12 & 1;
        if (i20 != 0) {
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
            jAXYSYCVY = j10;
            i13 |= ((i12 & 2) == 0 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) ? 32 : 16;
        } else {
            jAXYSYCVY = j10;
        }
        int i21 = i12 & 4;
        if (i21 == 0) {
            if ((i11 & 384) == 0) {
                fOZ7qYn = f10;
                i13 |= sFMiYaMK94T.oyaOvpOs(fOZ7qYn) ? 256 : 128;
            }
            if ((i11 & 3072) == 0) {
                jOsx7Pl0E = j11;
                if ((i12 & 8) == 0 || !sFMiYaMK94T.bsO5Vo(jOsx7Pl0E)) {
                    i19 = RedirectTrail.MAX_SERIALIZED_LEN;
                } else {
                    i19 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                }
                i13 |= i19;
            } else {
                jOsx7Pl0E = j11;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i11 & 24576) == 0) {
                    i15 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i15)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i13 |= i16;
                }
                if ((i13 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i20 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i12 & 2) != 0) {
                            jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                            i13 &= -113;
                        }
                        if (i21 != 0) {
                            fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                        }
                        if ((i12 & 8) != 0) {
                            i13 &= -7169;
                            jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                        }
                        if (i14 != 0) {
                            iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                            i17 = i13;
                        }
                        j12 = jAXYSYCVY;
                        f11 = fOZ7qYn;
                        j13 = jOsx7Pl0E;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-115871647, i17, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                        }
                        lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iIvfTYNl, 0, null, 26, null);
                        int i22 = iIvfTYNl;
                        androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                        androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                        androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                        androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                        int i23 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                        int i24 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                        boolean z12 = true;
                        qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K, 0, 5, wg91SLQZPJpxWz, qChIE25gIvfTYNl, null, sFMiYaMK94T, i23 | 432 | (i24 << 12), 16);
                        qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i23 | 432 | (i24 << 9), 8);
                        qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(W7Cnq5.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i23 | 432 | (i24 << 9), 8);
                        qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(GU39Hcg.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i23 | 432 | (i24 << 9), 8);
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh5), ivfTYNl);
                        boolean zANB31q = ((((i17 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(j13)) || (i17 & 3072) == 2048) | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                        if ((i17 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z13 = z10 | zANB31q;
                        if ((((i17 & 112) ^ 48) > 32 || !sFMiYaMK94T.bsO5Vo(j12)) && (i17 & 48) != 32) {
                        }
                        z11 = z13 | z12;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (!z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            j14 = j12;
                            j15 = j13;
                            objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            j14 = j12;
                            j15 = j13;
                        }
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA, (Function1) objSgXstV, sFMiYaMK94T, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j16 = j15;
                        f12 = f11;
                        j17 = j14;
                        i18 = i22;
                        jqavh4 = jqavh5;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                        }
                        if ((i12 & 8) != 0) {
                            i13 &= -7169;
                        }
                        jqavh3 = jqavh2;
                    }
                    i17 = i13;
                    iIvfTYNl = i15;
                    j12 = jAXYSYCVY;
                    f11 = fOZ7qYn;
                    j13 = jOsx7Pl0E;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-115871647, i17, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                    }
                    lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iIvfTYNl, 0, null, 26, null);
                    int i25 = iIvfTYNl;
                    androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K2 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                    androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz2 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                    androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                    androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl2 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                    int i26 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                    int i27 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                    boolean z14 = true;
                    qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K2, 0, 5, wg91SLQZPJpxWz2, qChIE25gIvfTYNl2, null, sFMiYaMK94T, i26 | 432 | (i27 << 12), 16);
                    qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                    qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(W7Cnq5.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                    qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(GU39Hcg.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh6), ivfTYNl);
                    boolean zANB31q2 = ((((i17 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(j13)) || (i17 & 3072) == 2048) | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                    if ((i17 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z15 = z10 | zANB31q2;
                    z14 = ((i17 & 112) ^ 48) > 32 ? false : false;
                    z11 = z15 | z14;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        j14 = j12;
                        j15 = j13;
                        objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        j14 = j12;
                        j15 = j13;
                        objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA2, (Function1) objSgXstV, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j16 = j15;
                    f12 = f11;
                    j17 = j14;
                    i18 = i25;
                    jqavh4 = jqavh6;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                    i18 = i15;
                    j17 = jAXYSYCVY;
                    f12 = fOZ7qYn;
                    j16 = jOsx7Pl0E;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(jqavh4, j17, f12, j16, i18, i11, i12));
                }
            }
            i13 |= 24576;
            i15 = i10;
            if ((i13 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if (i21 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                    }
                    if (i14 != 0) {
                        iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        iIvfTYNl = i15;
                    }
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if (i21 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                    }
                    if (i14 != 0) {
                        iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        iIvfTYNl = i15;
                    }
                }
                j12 = jAXYSYCVY;
                f11 = fOZ7qYn;
                j13 = jOsx7Pl0E;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-115871647, i17, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iIvfTYNl, 0, null, 26, null);
                int i28 = iIvfTYNl;
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K3 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz3 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl3 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                int i29 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i210 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                boolean z16 = true;
                qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K3, 0, 5, wg91SLQZPJpxWz3, qChIE25gIvfTYNl3, null, sFMiYaMK94T, i29 | 432 | (i210 << 12), 16);
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i29 | 432 | (i210 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(W7Cnq5.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i29 | 432 | (i210 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(GU39Hcg.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i29 | 432 | (i210 << 9), 8);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh7), ivfTYNl);
                boolean zANB31q3 = ((((i17 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(j13)) || (i17 & 3072) == 2048) | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                if ((i17 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z17 = z10 | zANB31q3;
                if (((i17 & 112) ^ 48) > 32) {
                }
                z11 = z17 | z16;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    j14 = j12;
                    j15 = j13;
                    objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j14 = j12;
                    j15 = j13;
                    objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA3, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j16 = j15;
                f12 = f11;
                j17 = j14;
                i18 = i28;
                jqavh4 = jqavh7;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if (i21 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                    }
                    if (i14 != 0) {
                        iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        iIvfTYNl = i15;
                    }
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if (i21 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                    }
                    if (i14 != 0) {
                        iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        iIvfTYNl = i15;
                    }
                }
                j12 = jAXYSYCVY;
                f11 = fOZ7qYn;
                j13 = jOsx7Pl0E;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-115871647, i17, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iIvfTYNl, 0, null, 26, null);
                int i211 = iIvfTYNl;
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K4 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz4 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl4 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                int i212 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i213 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                boolean z18 = true;
                qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K4, 0, 5, wg91SLQZPJpxWz4, qChIE25gIvfTYNl4, null, sFMiYaMK94T, i212 | 432 | (i213 << 12), 16);
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(W7Cnq5.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(GU39Hcg.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA4 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh8), ivfTYNl);
                boolean zANB31q4 = ((((i17 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(j13)) || (i17 & 3072) == 2048) | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                if ((i17 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z19 = z10 | zANB31q4;
                if (((i17 & 112) ^ 48) > 32) {
                }
                z11 = z19 | z18;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    j14 = j12;
                    j15 = j13;
                    objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j14 = j12;
                    j15 = j13;
                    objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA4, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j16 = j15;
                f12 = f11;
                j17 = j14;
                i18 = i211;
                jqavh4 = jqavh8;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(jqavh4, j17, f12, j16, i18, i11, i12));
            }
        }
        i13 |= 384;
        fOZ7qYn = f10;
        if ((i11 & 3072) == 0) {
            jOsx7Pl0E = j11;
            if ((i12 & 8) == 0) {
                i19 = RedirectTrail.MAX_SERIALIZED_LEN;
            } else {
                i19 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i13 |= i19;
        } else {
            jOsx7Pl0E = j11;
        }
        i14 = i12 & 16;
        if (i14 != 0) {
            if ((i11 & 24576) == 0) {
                i15 = i10;
                if (sFMiYaMK94T.n84TFkA9(i15)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i13 |= i16;
            }
            if ((i13 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if (i21 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                    }
                    if (i14 != 0) {
                        iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        iIvfTYNl = i15;
                    }
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if (i21 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                    }
                    if (i14 != 0) {
                        iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        iIvfTYNl = i15;
                    }
                }
                j12 = jAXYSYCVY;
                f11 = fOZ7qYn;
                j13 = jOsx7Pl0E;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-115871647, i17, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iIvfTYNl, 0, null, 26, null);
                int i214 = iIvfTYNl;
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K5 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz5 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl5 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                int i215 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i216 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                boolean z110 = true;
                qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K5, 0, 5, wg91SLQZPJpxWz5, qChIE25gIvfTYNl5, null, sFMiYaMK94T, i215 | 432 | (i216 << 12), 16);
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i215 | 432 | (i216 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(W7Cnq5.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i215 | 432 | (i216 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(GU39Hcg.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i215 | 432 | (i216 << 9), 8);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA5 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh9), ivfTYNl);
                boolean zANB31q5 = ((((i17 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(j13)) || (i17 & 3072) == 2048) | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                if ((i17 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z111 = z10 | zANB31q5;
                if (((i17 & 112) ^ 48) > 32) {
                }
                z11 = z111 | z110;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    j14 = j12;
                    j15 = j13;
                    objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j14 = j12;
                    j15 = j13;
                    objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA5, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j16 = j15;
                f12 = f11;
                j17 = j14;
                i18 = i214;
                jqavh4 = jqavh9;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if (i21 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                    }
                    if (i14 != 0) {
                        iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        iIvfTYNl = i15;
                    }
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if (i21 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                    }
                    if (i14 != 0) {
                        iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        iIvfTYNl = i15;
                    }
                }
                j12 = jAXYSYCVY;
                f11 = fOZ7qYn;
                j13 = jOsx7Pl0E;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-115871647, i17, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
                }
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iIvfTYNl, 0, null, 26, null);
                int i217 = iIvfTYNl;
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K6 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz6 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
                androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl6 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
                int i218 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i219 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                boolean z112 = true;
                qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K6, 0, 5, wg91SLQZPJpxWz6, qChIE25gIvfTYNl6, null, sFMiYaMK94T, i218 | 432 | (i219 << 12), 16);
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i218 | 432 | (i219 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(W7Cnq5.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i218 | 432 | (i219 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(GU39Hcg.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i218 | 432 | (i219 << 9), 8);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA6 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh10), ivfTYNl);
                boolean zANB31q6 = ((((i17 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(j13)) || (i17 & 3072) == 2048) | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                if ((i17 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z113 = z10 | zANB31q6;
                if (((i17 & 112) ^ 48) > 32) {
                }
                z11 = z113 | z112;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    j14 = j12;
                    j15 = j13;
                    objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j14 = j12;
                    j15 = j13;
                    objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA6, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j16 = j15;
                f12 = f11;
                j17 = j14;
                i18 = i217;
                jqavh4 = jqavh10;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(jqavh4, j17, f12, j16, i18, i11, i12));
            }
        }
        i13 |= 24576;
        i15 = i10;
        if ((i13 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                    i13 &= -113;
                }
                if (i21 != 0) {
                    fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                }
                if (i14 != 0) {
                    iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                    i17 = i13;
                } else {
                    i17 = i13;
                    iIvfTYNl = i15;
                }
            } else {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                    i13 &= -113;
                }
                if (i21 != 0) {
                    fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                }
                if (i14 != 0) {
                    iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                    i17 = i13;
                } else {
                    i17 = i13;
                    iIvfTYNl = i15;
                }
            }
            j12 = jAXYSYCVY;
            f11 = fOZ7qYn;
            j13 = jOsx7Pl0E;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-115871647, i17, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
            }
            lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iIvfTYNl, 0, null, 26, null);
            int i2110 = iIvfTYNl;
            androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K7 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
            androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz7 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl7 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
            int i2111 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
            int i2112 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
            boolean z114 = true;
            qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K7, 0, 5, wg91SLQZPJpxWz7, qChIE25gIvfTYNl7, null, sFMiYaMK94T, i2111 | 432 | (i2112 << 12), 16);
            qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i2111 | 432 | (i2112 << 9), 8);
            qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(W7Cnq5.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i2111 | 432 | (i2112 << 9), 8);
            qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(GU39Hcg.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i2111 | 432 | (i2112 << 9), 8);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA7 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh11), ivfTYNl);
            boolean zANB31q7 = ((((i17 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(j13)) || (i17 & 3072) == 2048) | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
            if ((i17 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z115 = z10 | zANB31q7;
            if (((i17 & 112) ^ 48) > 32) {
            }
            z11 = z115 | z114;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11) {
                j14 = j12;
                j15 = j13;
                objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                j14 = j12;
                j15 = j13;
                objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA7, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j16 = j15;
            f12 = f11;
            j17 = j14;
            i18 = i2110;
            jqavh4 = jqavh11;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                    i13 &= -113;
                }
                if (i21 != 0) {
                    fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                }
                if (i14 != 0) {
                    iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                    i17 = i13;
                } else {
                    i17 = i13;
                    iIvfTYNl = i15;
                }
            } else {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                    i13 &= -113;
                }
                if (i21 != 0) {
                    fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    jOsx7Pl0E = ZTkvew3.eszJ2B0a.osx7Pl0E(sFMiYaMK94T, 6);
                }
                if (i14 != 0) {
                    iIvfTYNl = ZTkvew3.eszJ2B0a.ivfTYNl();
                    i17 = i13;
                } else {
                    i17 = i13;
                    iIvfTYNl = i15;
                }
            }
            j12 = jAXYSYCVY;
            f11 = fOZ7qYn;
            j13 = jOsx7Pl0E;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-115871647, i17, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)");
            }
            lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(f11), 0.0f, iIvfTYNl, 0, null, 26, null);
            int i2113 = iIvfTYNl;
            androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K8 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
            androidx.compose.animation.core.Wg91SLQ wg91SLQZPJpxWz8 = androidx.compose.animation.core.FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
            androidx.compose.ui.JQAVH jqavh12 = jqavh3;
            androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl8 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(6660, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null);
            int i2114 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
            int i2115 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
            boolean z116 = true;
            qwG7ExJAXYSYCVY = androidx.compose.animation.core.O0DWnU.aXYSYCVY(uvR31TdELbhX59K8, 0, 5, wg91SLQZPJpxWz8, qChIE25gIvfTYNl8, null, sFMiYaMK94T, i2114 | 432 | (i2115 << 12), 16);
            qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 286.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1332, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), null, 0L, 6, null), null, sFMiYaMK94T, i2114 | 432 | (i2115 << 9), 8);
            qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(W7Cnq5.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i2114 | 432 | (i2115 << 9), 8);
            qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 290.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(GU39Hcg.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i2114 | 432 | (i2115 << 9), 8);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA8 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh12), ivfTYNl);
            boolean zANB31q8 = ((((i17 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(j13)) || (i17 & 3072) == 2048) | sFMiYaMK94T.aNB31q(lx1jI) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
            if ((i17 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z117 = z10 | zANB31q8;
            if (((i17 & 112) ^ 48) > 32) {
            }
            z11 = z117 | z116;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11) {
                j14 = j12;
                j15 = j13;
                objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                j14 = j12;
                j15 = j13;
                objSgXstV = new LNd998w(j15, lx1jI, qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a, f11, j14);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA8, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j16 = j15;
            f12 = f11;
            j17 = j14;
            i18 = i2113;
            jqavh4 = jqavh12;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(jqavh4, j17, f12, j16, i18, i11, i12));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0126  */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:107:0x0137  */
    /* JADX WARN: Code duplicated, block: B:109:0x013a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0144  */
    /* JADX WARN: Code duplicated, block: B:114:0x014c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0152  */
    /* JADX WARN: Code duplicated, block: B:122:0x0161  */
    /* JADX WARN: Code duplicated, block: B:123:0x0163  */
    /* JADX WARN: Code duplicated, block: B:126:0x016b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0173  */
    /* JADX WARN: Code duplicated, block: B:133:0x018f  */
    /* JADX WARN: Code duplicated, block: B:136:0x019d  */
    /* JADX WARN: Code duplicated, block: B:137:0x019f  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:158:0x0209  */
    /* JADX WARN: Code duplicated, block: B:160:0x020f  */
    /* JADX WARN: Code duplicated, block: B:166:0x021f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0225  */
    /* JADX WARN: Code duplicated, block: B:174:0x0236  */
    /* JADX WARN: Code duplicated, block: B:176:0x023c  */
    /* JADX WARN: Code duplicated, block: B:182:0x024a  */
    /* JADX WARN: Code duplicated, block: B:186:0x025a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0278  */
    /* JADX WARN: Code duplicated, block: B:193:0x028b  */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:96:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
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
    public static final void eLbhX59K(Function0 function0, androidx.compose.ui.JQAVH jqavh, long j10, long j11, int i10, float f10, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        long jRjljd6i;
        long jQ1ORKN;
        int i14;
        int i15;
        int i16;
        int i17;
        float fZPJpxWz;
        int i18;
        Function1 function2;
        androidx.compose.ui.JQAVH jqavh3;
        int iQLLw0g;
        float f11;
        int i19;
        boolean z10;
        boolean z11;
        Object objSgXstV;
        boolean z12;
        Object objSgXstV2;
        Function0 function3;
        boolean zMTWLV;
        Object objSgXstV3;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objSgXstV4;
        Function1 function4;
        long j12;
        long j13;
        int i20;
        float f12;
        long j14;
        Function1 function5;
        OTtpwH oTtpwHNyeBEo;
        int i21;
        int i22;
        int i23;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-339970038);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.aNB31q(function0) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i24 = i12 & 2;
        if (i24 == 0) {
            if ((i11 & 48) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 384) == 0) {
                jRjljd6i = j10;
                if ((i12 & 4) == 0 || !sFMiYaMK94T.bsO5Vo(jRjljd6i)) {
                    i23 = 128;
                } else {
                    i23 = 256;
                }
                i13 |= i23;
            } else {
                jRjljd6i = j10;
            }
            if ((i11 & 3072) == 0) {
                jQ1ORKN = j11;
                if ((i12 & 8) == 0 || !sFMiYaMK94T.bsO5Vo(jQ1ORKN)) {
                    i22 = RedirectTrail.MAX_SERIALIZED_LEN;
                } else {
                    i22 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                }
                i13 |= i22;
            } else {
                jQ1ORKN = j11;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i11 & 24576) == 0) {
                    i15 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i15)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i13 |= i16;
                }
                i17 = i12 & 32;
                if (i17 != 0) {
                    i13 |= 196608;
                    fZPJpxWz = f10;
                } else {
                    fZPJpxWz = f10;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(fZPJpxWz)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i13 |= i18;
                    }
                }
                if ((i11 & 1572864) == 0) {
                    function2 = function1;
                    if ((i12 & 64) == 0 || !sFMiYaMK94T.aNB31q(function2)) {
                        i21 = 524288;
                    } else {
                        i21 = 1048576;
                    }
                    i13 |= i21;
                } else {
                    function2 = function1;
                }
                if ((i13 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    boolean z16 = true;
                    if ((i11 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i24 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i12 & 4) != 0) {
                            jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                            i13 &= -897;
                        }
                        if ((i12 & 8) != 0) {
                            jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                            i13 &= -7169;
                        }
                        if (i14 != 0) {
                            iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                        } else {
                            iQLLw0g = i15;
                        }
                        if (i17 != 0) {
                            fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                        }
                        if ((i12 & 64) != 0) {
                            boolean z17 = (((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 384) == 256;
                            if ((57344 & i13) == 16384) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z17 | z10;
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            i13 &= -3670017;
                        }
                        f11 = fZPJpxWz;
                        i19 = iQLLw0g;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i12 & 4) != 0) {
                            i13 &= -897;
                        }
                        if ((i12 & 8) != 0) {
                            i13 &= -7169;
                        }
                        if ((i12 & 64) != 0) {
                            i13 &= -3670017;
                        }
                        f11 = fZPJpxWz;
                        jqavh3 = jqavh2;
                        i19 = i15;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-339970038, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                    }
                    if ((i13 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z12 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Gyx10a(function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function3 = (Function0) objSgXstV2;
                    androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavh3.ivfTYNl(aXYSYCVY);
                    zMTWLV = sFMiYaMK94T.mTWLV(function3);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Bv3FS(function3);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    androidx.compose.ui.JQAVH jqavhOyaOvpOs = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhIvfTYNl, true, (Function1) objSgXstV3), eLbhX59K, zDWsfFRp);
                    if ((57344 & i13) == 16384) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((458752 & i13) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean zMTWLV2 = z13 | z14 | sFMiYaMK94T.mTWLV(function3) | ((((i13 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 3072) == 2048) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 384) == 256);
                    if ((((3670016 & i13) ^ 1572864) > 1048576 || !sFMiYaMK94T.mTWLV(function2)) && (i13 & 1572864) != 1048576) {
                    }
                    z15 = zMTWLV2 | z16;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (!z15 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        function4 = function2;
                        j12 = jRjljd6i;
                        j13 = jQ1ORKN;
                        objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        function4 = function2;
                        j12 = jRjljd6i;
                        j13 = jQ1ORKN;
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs, (Function1) objSgXstV4, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i20 = i19;
                    f12 = f11;
                    jQ1ORKN = j13;
                    j14 = j12;
                    function5 = function4;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    f12 = fZPJpxWz;
                    jqavh3 = jqavh2;
                    i20 = i15;
                    j14 = jRjljd6i;
                    function5 = function2;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new SFMiYa(function0, jqavh3, j14, jQ1ORKN, i20, f12, function5, i11, i12));
                }
            }
            i13 |= 24576;
            i15 = i10;
            i17 = i12 & 32;
            if (i17 != 0) {
                i13 |= 196608;
                fZPJpxWz = f10;
            } else {
                fZPJpxWz = f10;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(fZPJpxWz)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i13 |= i18;
                }
            }
            if ((i11 & 1572864) == 0) {
                function2 = function1;
                if ((i12 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i13 |= i21;
            } else {
                function2 = function1;
            }
            if ((i13 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                boolean z18 = true;
                if ((i11 & 1) != 0) {
                    if (i24 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 4) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -7169;
                    }
                    if (i14 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    } else {
                        iQLLw0g = i15;
                    }
                    if (i17 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    }
                    if ((i12 & 64) != 0) {
                        if (((i13 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i13) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z11) {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        i13 &= -3670017;
                    }
                    f11 = fZPJpxWz;
                    i19 = iQLLw0g;
                } else {
                    if (i24 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 4) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -7169;
                    }
                    if (i14 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    } else {
                        iQLLw0g = i15;
                    }
                    if (i17 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    }
                    if ((i12 & 64) != 0) {
                        if (((i13 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i13) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z11) {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        i13 &= -3670017;
                    }
                    f11 = fZPJpxWz;
                    i19 = iQLLw0g;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-339970038, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                }
                if ((i13 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new Gyx10a(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Gyx10a(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                function3 = (Function0) objSgXstV2;
                androidx.compose.ui.JQAVH jqavhIvfTYNl2 = jqavh3.ivfTYNl(aXYSYCVY);
                zMTWLV = sFMiYaMK94T.mTWLV(function3);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Bv3FS(function3);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Bv3FS(function3);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.ui.JQAVH jqavhOyaOvpOs2 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhIvfTYNl2, true, (Function1) objSgXstV3), eLbhX59K, zDWsfFRp);
                if ((57344 & i13) == 16384) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((458752 & i13) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean zMTWLV3 = z13 | z14 | sFMiYaMK94T.mTWLV(function3) | ((((i13 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 3072) == 2048) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 384) == 256);
                z18 = ((3670016 & i13) ^ 1572864) > 1048576 ? false : false;
                z15 = zMTWLV3 | z18;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    function4 = function2;
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    function4 = function2;
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs2, (Function1) objSgXstV4, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i20 = i19;
                f12 = f11;
                jQ1ORKN = j13;
                j14 = j12;
                function5 = function4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                boolean z19 = true;
                if ((i11 & 1) != 0) {
                    if (i24 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 4) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -7169;
                    }
                    if (i14 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    } else {
                        iQLLw0g = i15;
                    }
                    if (i17 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    }
                    if ((i12 & 64) != 0) {
                        if (((i13 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i13) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z11) {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        i13 &= -3670017;
                    }
                    f11 = fZPJpxWz;
                    i19 = iQLLw0g;
                } else {
                    if (i24 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 4) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -7169;
                    }
                    if (i14 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    } else {
                        iQLLw0g = i15;
                    }
                    if (i17 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    }
                    if ((i12 & 64) != 0) {
                        if (((i13 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i13) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z11) {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        i13 &= -3670017;
                    }
                    f11 = fZPJpxWz;
                    i19 = iQLLw0g;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-339970038, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                }
                if ((i13 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new Gyx10a(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Gyx10a(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                function3 = (Function0) objSgXstV2;
                androidx.compose.ui.JQAVH jqavhIvfTYNl3 = jqavh3.ivfTYNl(aXYSYCVY);
                zMTWLV = sFMiYaMK94T.mTWLV(function3);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Bv3FS(function3);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Bv3FS(function3);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.ui.JQAVH jqavhOyaOvpOs3 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhIvfTYNl3, true, (Function1) objSgXstV3), eLbhX59K, zDWsfFRp);
                if ((57344 & i13) == 16384) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((458752 & i13) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean zMTWLV4 = z13 | z14 | sFMiYaMK94T.mTWLV(function3) | ((((i13 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 3072) == 2048) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 384) == 256);
                if (((3670016 & i13) ^ 1572864) > 1048576) {
                }
                z15 = zMTWLV4 | z19;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    function4 = function2;
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    function4 = function2;
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs3, (Function1) objSgXstV4, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i20 = i19;
                f12 = f11;
                jQ1ORKN = j13;
                j14 = j12;
                function5 = function4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new SFMiYa(function0, jqavh3, j14, jQ1ORKN, i20, f12, function5, i11, i12));
            }
        }
        i13 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 384) == 0) {
            jRjljd6i = j10;
            if ((i12 & 4) == 0) {
                i23 = 128;
            } else {
                i23 = 128;
            }
            i13 |= i23;
        } else {
            jRjljd6i = j10;
        }
        if ((i11 & 3072) == 0) {
            jQ1ORKN = j11;
            if ((i12 & 8) == 0) {
                i22 = RedirectTrail.MAX_SERIALIZED_LEN;
            } else {
                i22 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i13 |= i22;
        } else {
            jQ1ORKN = j11;
        }
        i14 = i12 & 16;
        if (i14 != 0) {
            if ((i11 & 24576) == 0) {
                i15 = i10;
                if (sFMiYaMK94T.n84TFkA9(i15)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i13 |= i16;
            }
            i17 = i12 & 32;
            if (i17 != 0) {
                i13 |= 196608;
                fZPJpxWz = f10;
            } else {
                fZPJpxWz = f10;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(fZPJpxWz)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i13 |= i18;
                }
            }
            if ((i11 & 1572864) == 0) {
                function2 = function1;
                if ((i12 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i13 |= i21;
            } else {
                function2 = function1;
            }
            if ((i13 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                boolean z110 = true;
                if ((i11 & 1) != 0) {
                    if (i24 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 4) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -7169;
                    }
                    if (i14 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    } else {
                        iQLLw0g = i15;
                    }
                    if (i17 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    }
                    if ((i12 & 64) != 0) {
                        if (((i13 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i13) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z11) {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        i13 &= -3670017;
                    }
                    f11 = fZPJpxWz;
                    i19 = iQLLw0g;
                } else {
                    if (i24 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 4) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -7169;
                    }
                    if (i14 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    } else {
                        iQLLw0g = i15;
                    }
                    if (i17 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    }
                    if ((i12 & 64) != 0) {
                        if (((i13 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i13) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z11) {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        i13 &= -3670017;
                    }
                    f11 = fZPJpxWz;
                    i19 = iQLLw0g;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-339970038, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                }
                if ((i13 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new Gyx10a(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Gyx10a(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                function3 = (Function0) objSgXstV2;
                androidx.compose.ui.JQAVH jqavhIvfTYNl4 = jqavh3.ivfTYNl(aXYSYCVY);
                zMTWLV = sFMiYaMK94T.mTWLV(function3);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Bv3FS(function3);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Bv3FS(function3);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.ui.JQAVH jqavhOyaOvpOs4 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhIvfTYNl4, true, (Function1) objSgXstV3), eLbhX59K, zDWsfFRp);
                if ((57344 & i13) == 16384) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((458752 & i13) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean zMTWLV5 = z13 | z14 | sFMiYaMK94T.mTWLV(function3) | ((((i13 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 3072) == 2048) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 384) == 256);
                if (((3670016 & i13) ^ 1572864) > 1048576) {
                }
                z15 = zMTWLV5 | z110;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    function4 = function2;
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    function4 = function2;
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs4, (Function1) objSgXstV4, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i20 = i19;
                f12 = f11;
                jQ1ORKN = j13;
                j14 = j12;
                function5 = function4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                boolean z111 = true;
                if ((i11 & 1) != 0) {
                    if (i24 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 4) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -7169;
                    }
                    if (i14 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    } else {
                        iQLLw0g = i15;
                    }
                    if (i17 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    }
                    if ((i12 & 64) != 0) {
                        if (((i13 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i13) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z11) {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        i13 &= -3670017;
                    }
                    f11 = fZPJpxWz;
                    i19 = iQLLw0g;
                } else {
                    if (i24 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 4) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -7169;
                    }
                    if (i14 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    } else {
                        iQLLw0g = i15;
                    }
                    if (i17 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    }
                    if ((i12 & 64) != 0) {
                        if (((i13 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i13) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z11) {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        i13 &= -3670017;
                    }
                    f11 = fZPJpxWz;
                    i19 = iQLLw0g;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-339970038, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
                }
                if ((i13 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new Gyx10a(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Gyx10a(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                function3 = (Function0) objSgXstV2;
                androidx.compose.ui.JQAVH jqavhIvfTYNl5 = jqavh3.ivfTYNl(aXYSYCVY);
                zMTWLV = sFMiYaMK94T.mTWLV(function3);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Bv3FS(function3);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Bv3FS(function3);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.ui.JQAVH jqavhOyaOvpOs5 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhIvfTYNl5, true, (Function1) objSgXstV3), eLbhX59K, zDWsfFRp);
                if ((57344 & i13) == 16384) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((458752 & i13) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean zMTWLV6 = z13 | z14 | sFMiYaMK94T.mTWLV(function3) | ((((i13 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 3072) == 2048) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 384) == 256);
                if (((3670016 & i13) ^ 1572864) > 1048576) {
                }
                z15 = zMTWLV6 | z111;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    function4 = function2;
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    function4 = function2;
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs5, (Function1) objSgXstV4, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i20 = i19;
                f12 = f11;
                jQ1ORKN = j13;
                j14 = j12;
                function5 = function4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new SFMiYa(function0, jqavh3, j14, jQ1ORKN, i20, f12, function5, i11, i12));
            }
        }
        i13 |= 24576;
        i15 = i10;
        i17 = i12 & 32;
        if (i17 != 0) {
            i13 |= 196608;
            fZPJpxWz = f10;
        } else {
            fZPJpxWz = f10;
            if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(fZPJpxWz)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i13 |= i18;
            }
        }
        if ((i11 & 1572864) == 0) {
            function2 = function1;
            if ((i12 & 64) == 0) {
                i21 = 524288;
            } else {
                i21 = 524288;
            }
            i13 |= i21;
        } else {
            function2 = function1;
        }
        if ((i13 & 599187) == 599186) {
            sFMiYaMK94T.fIz14cTt();
            boolean z112 = true;
            if ((i11 & 1) != 0) {
                if (i24 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 4) != 0) {
                    jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if ((i12 & 8) != 0) {
                    jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                    i13 &= -7169;
                }
                if (i14 != 0) {
                    iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                } else {
                    iQLLw0g = i15;
                }
                if (i17 != 0) {
                    fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                }
                if ((i12 & 64) != 0) {
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z17 | z10;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    i13 &= -3670017;
                }
                f11 = fZPJpxWz;
                i19 = iQLLw0g;
            } else {
                if (i24 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 4) != 0) {
                    jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if ((i12 & 8) != 0) {
                    jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                    i13 &= -7169;
                }
                if (i14 != 0) {
                    iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                } else {
                    iQLLw0g = i15;
                }
                if (i17 != 0) {
                    fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                }
                if ((i12 & 64) != 0) {
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z17 | z10;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    i13 &= -3670017;
                }
                f11 = fZPJpxWz;
                i19 = iQLLw0g;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-339970038, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
            }
            if ((i13 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new Gyx10a(function0);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Gyx10a(function0);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            function3 = (Function0) objSgXstV2;
            androidx.compose.ui.JQAVH jqavhIvfTYNl6 = jqavh3.ivfTYNl(aXYSYCVY);
            zMTWLV = sFMiYaMK94T.mTWLV(function3);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Bv3FS(function3);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Bv3FS(function3);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.ui.JQAVH jqavhOyaOvpOs6 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhIvfTYNl6, true, (Function1) objSgXstV3), eLbhX59K, zDWsfFRp);
            if ((57344 & i13) == 16384) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((458752 & i13) == 131072) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolean zMTWLV7 = z13 | z14 | sFMiYaMK94T.mTWLV(function3) | ((((i13 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 3072) == 2048) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 384) == 256);
            if (((3670016 & i13) ^ 1572864) > 1048576) {
            }
            z15 = zMTWLV7 | z112;
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (z15) {
                function4 = function2;
                j12 = jRjljd6i;
                j13 = jQ1ORKN;
                objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                function4 = function2;
                j12 = jRjljd6i;
                j13 = jQ1ORKN;
                objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs6, (Function1) objSgXstV4, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i20 = i19;
            f12 = f11;
            jQ1ORKN = j13;
            j14 = j12;
            function5 = function4;
        } else {
            sFMiYaMK94T.fIz14cTt();
            boolean z113 = true;
            if ((i11 & 1) != 0) {
                if (i24 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 4) != 0) {
                    jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if ((i12 & 8) != 0) {
                    jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                    i13 &= -7169;
                }
                if (i14 != 0) {
                    iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                } else {
                    iQLLw0g = i15;
                }
                if (i17 != 0) {
                    fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                }
                if ((i12 & 64) != 0) {
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z17 | z10;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    i13 &= -3670017;
                }
                f11 = fZPJpxWz;
                i19 = iQLLw0g;
            } else {
                if (i24 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 4) != 0) {
                    jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if ((i12 & 8) != 0) {
                    jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                    i13 &= -7169;
                }
                if (i14 != 0) {
                    iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                } else {
                    iQLLw0g = i15;
                }
                if (i17 != 0) {
                    fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                }
                if ((i12 & 64) != 0) {
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i13) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z17 | z10;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Lx1jI(jRjljd6i, iQLLw0g);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    i13 &= -3670017;
                }
                f11 = fZPJpxWz;
                i19 = iQLLw0g;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-339970038, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)");
            }
            if ((i13 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new Gyx10a(function0);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Gyx10a(function0);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            function3 = (Function0) objSgXstV2;
            androidx.compose.ui.JQAVH jqavhIvfTYNl7 = jqavh3.ivfTYNl(aXYSYCVY);
            zMTWLV = sFMiYaMK94T.mTWLV(function3);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Bv3FS(function3);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Bv3FS(function3);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.ui.JQAVH jqavhOyaOvpOs7 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhIvfTYNl7, true, (Function1) objSgXstV3), eLbhX59K, zDWsfFRp);
            if ((57344 & i13) == 16384) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((458752 & i13) == 131072) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolean zMTWLV8 = z13 | z14 | sFMiYaMK94T.mTWLV(function3) | ((((i13 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 3072) == 2048) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 384) == 256);
            if (((3670016 & i13) ^ 1572864) > 1048576) {
            }
            z15 = zMTWLV8 | z113;
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (z15) {
                function4 = function2;
                j12 = jRjljd6i;
                j13 = jQ1ORKN;
                objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                function4 = function2;
                j12 = jRjljd6i;
                j13 = jQ1ORKN;
                objSgXstV4 = new VVpVRy(i19, f11, function3, j13, j12, function4);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs7, (Function1) objSgXstV4, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i20 = i19;
            f12 = f11;
            jQ1ORKN = j13;
            j14 = j12;
            function5 = function4;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new SFMiYa(function0, jqavh3, j14, jQ1ORKN, i20, f12, function5, i11, i12));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:105:0x0133  */
    /* JADX WARN: Code duplicated, block: B:107:0x0136  */
    /* JADX WARN: Code duplicated, block: B:109:0x013f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0151  */
    /* JADX WARN: Code duplicated, block: B:115:0x0160  */
    /* JADX WARN: Code duplicated, block: B:116:0x0162  */
    /* JADX WARN: Code duplicated, block: B:119:0x0169  */
    /* JADX WARN: Code duplicated, block: B:121:0x0171  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:129:0x01db  */
    /* JADX WARN: Code duplicated, block: B:130:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:143:0x0204  */
    /* JADX WARN: Code duplicated, block: B:149:0x0219  */
    /* JADX WARN: Code duplicated, block: B:151:0x021f  */
    /* JADX WARN: Code duplicated, block: B:157:0x022e  */
    /* JADX WARN: Code duplicated, block: B:161:0x023e  */
    /* JADX WARN: Code duplicated, block: B:164:0x025e  */
    /* JADX WARN: Code duplicated, block: B:168:0x026d  */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x0077  */
    /* JADX WARN: Code duplicated, block: B:49:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:93:0x0105 A[PHI: r3 r6 r7 r11 r13 r15
  0x0105: PHI (r3v29 int) = (r3v20 int), (r3v31 int) binds: [B:108:0x013d, B:92:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r6v6 androidx.compose.ui.JQAVH) = (r6v3 androidx.compose.ui.JQAVH), (r6v2 androidx.compose.ui.JQAVH) binds: [B:108:0x013d, B:92:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r7v10 long) = (r7v7 long), (r7v11 long) binds: [B:108:0x013d, B:92:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r11v5 long) = (r11v2 long), (r11v1 long) binds: [B:108:0x013d, B:92:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r13v6 float) = (r13v3 float), (r13v2 float) binds: [B:108:0x013d, B:92:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r15v16 int) = (r15v2 int), (r15v1 int) binds: [B:108:0x013d, B:92:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x010c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0114  */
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
    public static final void eszJ2B0a(Function0 function0, androidx.compose.ui.JQAVH jqavh, long j10, float f10, long j11, int i10, float f11, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        long jAXYSYCVY;
        int i14;
        float fOZ7qYn;
        int i15;
        long j12;
        int i16;
        int iELbhX59K;
        int i17;
        int i18;
        float f12;
        int i19;
        long jZDWsfFRp;
        float fDUI84;
        int i20;
        boolean z10;
        Object objSgXstV;
        Function0 function1;
        androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI;
        boolean zMTWLV;
        Object objSgXstV2;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean zANB31q;
        Object objSgXstV3;
        long j13;
        long j14;
        float f13;
        float f14;
        long j15;
        OTtpwH oTtpwHNyeBEo;
        int i21;
        int i22;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1798883595);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.aNB31q(function0) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i23 = i12 & 2;
        if (i23 == 0) {
            if ((i11 & 48) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 384) == 0) {
                jAXYSYCVY = j10;
                if ((i12 & 4) == 0 || !sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) {
                    i22 = 128;
                } else {
                    i22 = 256;
                }
                i13 |= i22;
            } else {
                jAXYSYCVY = j10;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    fOZ7qYn = f10;
                    if (sFMiYaMK94T.oyaOvpOs(fOZ7qYn)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i15;
                }
                if ((i11 & 24576) == 0) {
                    j12 = j11;
                    if ((i12 & 16) == 0 || !sFMiYaMK94T.bsO5Vo(j12)) {
                        i21 = 8192;
                    } else {
                        i21 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    }
                    i13 |= i21;
                } else {
                    j12 = j11;
                }
                i16 = i12 & 32;
                if (i16 != 0) {
                    i13 |= 196608;
                    iELbhX59K = i10;
                } else {
                    iELbhX59K = i10;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.n84TFkA9(iELbhX59K)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i13 |= i17;
                    }
                }
                i18 = i12 & 64;
                if (i18 != 0) {
                    i13 |= 1572864;
                    f12 = f11;
                } else {
                    f12 = f11;
                    if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f12)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i13 |= i19;
                    }
                }
                if ((i13 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i23 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                        }
                        if ((i12 & 16) != 0) {
                            jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i13 &= -57345;
                        } else {
                            jZDWsfFRp = j12;
                        }
                        if (i16 != 0) {
                            iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                        }
                        if (i18 != 0) {
                            fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                        }
                        i20 = iELbhX59K;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1798883595, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                        }
                        if ((i13 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new XbU7b(function0);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function1 = (Function0) objSgXstV;
                        lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fOZ7qYn), 0.0f, i20, 0, null, 26, null);
                        zMTWLV = sFMiYaMK94T.mTWLV(function1);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new MY3jR(function1);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh2, true, (Function1) objSgXstV2), ivfTYNl);
                        boolean zMTWLV2 = sFMiYaMK94T.mTWLV(function1);
                        if ((i13 & 458752) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z14 = z11 | zMTWLV2;
                        if ((3670016 & i13) == 1048576) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        boolean z15 = z14 | z12;
                        if ((i13 & 7168) == 2048) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zANB31q = z15 | z13 | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) || (i13 & 24576) == 16384) | sFMiYaMK94T.aNB31q(lx1jI) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) || (i13 & 384) == 256);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (!zANB31q || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            j13 = jZDWsfFRp;
                            j14 = jAXYSYCVY;
                            f13 = fOZ7qYn;
                            objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            j13 = jZDWsfFRp;
                            j14 = jAXYSYCVY;
                            f13 = fOZ7qYn;
                        }
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA, (Function1) objSgXstV3, sFMiYaMK94T, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f14 = f13;
                        j12 = j13;
                        j15 = j14;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i12 & 4) != 0) {
                            i13 &= -897;
                        }
                        if ((i12 & 16) != 0) {
                            i13 &= -57345;
                        }
                        jZDWsfFRp = j12;
                    }
                    fDUI84 = f12;
                    i20 = iELbhX59K;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1798883595, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                    }
                    if ((i13 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new XbU7b(function0);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new XbU7b(function0);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function1 = (Function0) objSgXstV;
                    lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fOZ7qYn), 0.0f, i20, 0, null, 26, null);
                    zMTWLV = sFMiYaMK94T.mTWLV(function1);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV2 = new MY3jR(function1);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(function1);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh2, true, (Function1) objSgXstV2), ivfTYNl);
                    boolean zMTWLV3 = sFMiYaMK94T.mTWLV(function1);
                    if ((i13 & 458752) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z16 = z11 | zMTWLV3;
                    if ((3670016 & i13) == 1048576) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean z17 = z16 | z12;
                    if ((i13 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zANB31q = z17 | z13 | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) || (i13 & 24576) == 16384) | sFMiYaMK94T.aNB31q(lx1jI) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) || (i13 & 384) == 256);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        j13 = jZDWsfFRp;
                        j14 = jAXYSYCVY;
                        f13 = fOZ7qYn;
                        objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        j13 = jZDWsfFRp;
                        j14 = jAXYSYCVY;
                        f13 = fOZ7qYn;
                        objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA2, (Function1) objSgXstV3, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f14 = f13;
                    j12 = j13;
                    j15 = j14;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    j15 = jAXYSYCVY;
                    f14 = fOZ7qYn;
                    fDUI84 = f12;
                    i20 = iELbhX59K;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(function0, jqavh2, j15, f14, j12, i20, fDUI84, i11, i12));
                }
            }
            i13 |= 3072;
            fOZ7qYn = f10;
            if ((i11 & 24576) == 0) {
                j12 = j11;
                if ((i12 & 16) == 0) {
                    i21 = 8192;
                } else {
                    i21 = 8192;
                }
                i13 |= i21;
            } else {
                j12 = j11;
            }
            i16 = i12 & 32;
            if (i16 != 0) {
                i13 |= 196608;
                iELbhX59K = i10;
            } else {
                iELbhX59K = i10;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(iELbhX59K)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i13 |= i17;
                }
            }
            i18 = i12 & 64;
            if (i18 != 0) {
                i13 |= 1572864;
                f12 = f11;
            } else {
                f12 = f11;
                if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f12)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i13 |= i19;
                }
            }
            if ((i13 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 16) != 0) {
                        jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i13 &= -57345;
                    } else {
                        jZDWsfFRp = j12;
                    }
                    if (i16 != 0) {
                        iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                    }
                    if (i18 != 0) {
                        fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f12;
                    }
                } else {
                    if (i23 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 16) != 0) {
                        jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i13 &= -57345;
                    } else {
                        jZDWsfFRp = j12;
                    }
                    if (i16 != 0) {
                        iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                    }
                    if (i18 != 0) {
                        fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f12;
                    }
                }
                i20 = iELbhX59K;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1798883595, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                }
                if ((i13 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new XbU7b(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new XbU7b(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function1 = (Function0) objSgXstV;
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fOZ7qYn), 0.0f, i20, 0, null, 26, null);
                zMTWLV = sFMiYaMK94T.mTWLV(function1);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new MY3jR(function1);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(function1);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh2, true, (Function1) objSgXstV2), ivfTYNl);
                boolean zMTWLV4 = sFMiYaMK94T.mTWLV(function1);
                if ((i13 & 458752) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z18 = z11 | zMTWLV4;
                if ((3670016 & i13) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z19 = z18 | z12;
                if ((i13 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zANB31q = z19 | z13 | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) || (i13 & 24576) == 16384) | sFMiYaMK94T.aNB31q(lx1jI) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) || (i13 & 384) == 256);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    j13 = jZDWsfFRp;
                    j14 = jAXYSYCVY;
                    f13 = fOZ7qYn;
                    objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    j13 = jZDWsfFRp;
                    j14 = jAXYSYCVY;
                    f13 = fOZ7qYn;
                    objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA3, (Function1) objSgXstV3, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f14 = f13;
                j12 = j13;
                j15 = j14;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 16) != 0) {
                        jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i13 &= -57345;
                    } else {
                        jZDWsfFRp = j12;
                    }
                    if (i16 != 0) {
                        iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                    }
                    if (i18 != 0) {
                        fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f12;
                    }
                } else {
                    if (i23 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 16) != 0) {
                        jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i13 &= -57345;
                    } else {
                        jZDWsfFRp = j12;
                    }
                    if (i16 != 0) {
                        iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                    }
                    if (i18 != 0) {
                        fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f12;
                    }
                }
                i20 = iELbhX59K;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1798883595, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                }
                if ((i13 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new XbU7b(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new XbU7b(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function1 = (Function0) objSgXstV;
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fOZ7qYn), 0.0f, i20, 0, null, 26, null);
                zMTWLV = sFMiYaMK94T.mTWLV(function1);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new MY3jR(function1);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(function1);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.ui.JQAVH jqavhJAM6dcNA4 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh2, true, (Function1) objSgXstV2), ivfTYNl);
                boolean zMTWLV5 = sFMiYaMK94T.mTWLV(function1);
                if ((i13 & 458752) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z110 = z11 | zMTWLV5;
                if ((3670016 & i13) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z111 = z110 | z12;
                if ((i13 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zANB31q = z111 | z13 | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) || (i13 & 24576) == 16384) | sFMiYaMK94T.aNB31q(lx1jI) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) || (i13 & 384) == 256);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    j13 = jZDWsfFRp;
                    j14 = jAXYSYCVY;
                    f13 = fOZ7qYn;
                    objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    j13 = jZDWsfFRp;
                    j14 = jAXYSYCVY;
                    f13 = fOZ7qYn;
                    objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA4, (Function1) objSgXstV3, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f14 = f13;
                j12 = j13;
                j15 = j14;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(function0, jqavh2, j15, f14, j12, i20, fDUI84, i11, i12));
            }
        }
        i13 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 384) == 0) {
            jAXYSYCVY = j10;
            if ((i12 & 4) == 0) {
                i22 = 128;
            } else {
                i22 = 128;
            }
            i13 |= i22;
        } else {
            jAXYSYCVY = j10;
        }
        i14 = i12 & 8;
        if (i14 != 0) {
            if ((i11 & 3072) == 0) {
                fOZ7qYn = f10;
                if (sFMiYaMK94T.oyaOvpOs(fOZ7qYn)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i15;
            }
            if ((i11 & 24576) == 0) {
                j12 = j11;
                if ((i12 & 16) == 0) {
                    i21 = 8192;
                } else {
                    i21 = 8192;
                }
                i13 |= i21;
            } else {
                j12 = j11;
            }
            i16 = i12 & 32;
            if (i16 != 0) {
                i13 |= 196608;
                iELbhX59K = i10;
            } else {
                iELbhX59K = i10;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(iELbhX59K)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i13 |= i17;
                }
            }
            i18 = i12 & 64;
            if (i18 != 0) {
                i13 |= 1572864;
                f12 = f11;
            } else {
                f12 = f11;
                if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f12)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i13 |= i19;
                }
            }
            if ((i13 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 16) != 0) {
                        jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i13 &= -57345;
                    } else {
                        jZDWsfFRp = j12;
                    }
                    if (i16 != 0) {
                        iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                    }
                    if (i18 != 0) {
                        fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f12;
                    }
                } else {
                    if (i23 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 16) != 0) {
                        jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i13 &= -57345;
                    } else {
                        jZDWsfFRp = j12;
                    }
                    if (i16 != 0) {
                        iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                    }
                    if (i18 != 0) {
                        fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f12;
                    }
                }
                i20 = iELbhX59K;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1798883595, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                }
                if ((i13 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new XbU7b(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new XbU7b(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function1 = (Function0) objSgXstV;
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fOZ7qYn), 0.0f, i20, 0, null, 26, null);
                zMTWLV = sFMiYaMK94T.mTWLV(function1);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new MY3jR(function1);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(function1);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.ui.JQAVH jqavhJAM6dcNA5 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh2, true, (Function1) objSgXstV2), ivfTYNl);
                boolean zMTWLV6 = sFMiYaMK94T.mTWLV(function1);
                if ((i13 & 458752) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z112 = z11 | zMTWLV6;
                if ((3670016 & i13) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z113 = z112 | z12;
                if ((i13 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zANB31q = z113 | z13 | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) || (i13 & 24576) == 16384) | sFMiYaMK94T.aNB31q(lx1jI) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) || (i13 & 384) == 256);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    j13 = jZDWsfFRp;
                    j14 = jAXYSYCVY;
                    f13 = fOZ7qYn;
                    objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    j13 = jZDWsfFRp;
                    j14 = jAXYSYCVY;
                    f13 = fOZ7qYn;
                    objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA5, (Function1) objSgXstV3, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f14 = f13;
                j12 = j13;
                j15 = j14;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 16) != 0) {
                        jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i13 &= -57345;
                    } else {
                        jZDWsfFRp = j12;
                    }
                    if (i16 != 0) {
                        iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                    }
                    if (i18 != 0) {
                        fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f12;
                    }
                } else {
                    if (i23 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i14 != 0) {
                        fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                    }
                    if ((i12 & 16) != 0) {
                        jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i13 &= -57345;
                    } else {
                        jZDWsfFRp = j12;
                    }
                    if (i16 != 0) {
                        iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                    }
                    if (i18 != 0) {
                        fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f12;
                    }
                }
                i20 = iELbhX59K;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1798883595, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
                }
                if ((i13 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new XbU7b(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new XbU7b(function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function1 = (Function0) objSgXstV;
                lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fOZ7qYn), 0.0f, i20, 0, null, 26, null);
                zMTWLV = sFMiYaMK94T.mTWLV(function1);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new MY3jR(function1);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(function1);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.ui.JQAVH jqavhJAM6dcNA6 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh2, true, (Function1) objSgXstV2), ivfTYNl);
                boolean zMTWLV7 = sFMiYaMK94T.mTWLV(function1);
                if ((i13 & 458752) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z114 = z11 | zMTWLV7;
                if ((3670016 & i13) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z115 = z114 | z12;
                if ((i13 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zANB31q = z115 | z13 | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) || (i13 & 24576) == 16384) | sFMiYaMK94T.aNB31q(lx1jI) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) || (i13 & 384) == 256);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    j13 = jZDWsfFRp;
                    j14 = jAXYSYCVY;
                    f13 = fOZ7qYn;
                    objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    j13 = jZDWsfFRp;
                    j14 = jAXYSYCVY;
                    f13 = fOZ7qYn;
                    objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA6, (Function1) objSgXstV3, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f14 = f13;
                j12 = j13;
                j15 = j14;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(function0, jqavh2, j15, f14, j12, i20, fDUI84, i11, i12));
            }
        }
        i13 |= 3072;
        fOZ7qYn = f10;
        if ((i11 & 24576) == 0) {
            j12 = j11;
            if ((i12 & 16) == 0) {
                i21 = 8192;
            } else {
                i21 = 8192;
            }
            i13 |= i21;
        } else {
            j12 = j11;
        }
        i16 = i12 & 32;
        if (i16 != 0) {
            i13 |= 196608;
            iELbhX59K = i10;
        } else {
            iELbhX59K = i10;
            if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.n84TFkA9(iELbhX59K)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i13 |= i17;
            }
        }
        i18 = i12 & 64;
        if (i18 != 0) {
            i13 |= 1572864;
            f12 = f11;
        } else {
            f12 = f11;
            if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f12)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i13 |= i19;
            }
        }
        if ((i13 & 599187) == 599186) {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i23 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if (i14 != 0) {
                    fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                }
                if ((i12 & 16) != 0) {
                    jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i13 &= -57345;
                } else {
                    jZDWsfFRp = j12;
                }
                if (i16 != 0) {
                    iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                }
                if (i18 != 0) {
                    fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                } else {
                    fDUI84 = f12;
                }
            } else {
                if (i23 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if (i14 != 0) {
                    fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                }
                if ((i12 & 16) != 0) {
                    jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i13 &= -57345;
                } else {
                    jZDWsfFRp = j12;
                }
                if (i16 != 0) {
                    iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                }
                if (i18 != 0) {
                    fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                } else {
                    fDUI84 = f12;
                }
            }
            i20 = iELbhX59K;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1798883595, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
            }
            if ((i13 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new XbU7b(function0);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new XbU7b(function0);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            function1 = (Function0) objSgXstV;
            lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fOZ7qYn), 0.0f, i20, 0, null, 26, null);
            zMTWLV = sFMiYaMK94T.mTWLV(function1);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new MY3jR(function1);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(function1);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.ui.JQAVH jqavhJAM6dcNA7 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh2, true, (Function1) objSgXstV2), ivfTYNl);
            boolean zMTWLV8 = sFMiYaMK94T.mTWLV(function1);
            if ((i13 & 458752) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z116 = z11 | zMTWLV8;
            if ((3670016 & i13) == 1048576) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z117 = z116 | z12;
            if ((i13 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            zANB31q = z117 | z13 | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) || (i13 & 24576) == 16384) | sFMiYaMK94T.aNB31q(lx1jI) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) || (i13 & 384) == 256);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                j13 = jZDWsfFRp;
                j14 = jAXYSYCVY;
                f13 = fOZ7qYn;
                objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                j13 = jZDWsfFRp;
                j14 = jAXYSYCVY;
                f13 = fOZ7qYn;
                objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA7, (Function1) objSgXstV3, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f14 = f13;
            j12 = j13;
            j15 = j14;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i23 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if (i14 != 0) {
                    fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                }
                if ((i12 & 16) != 0) {
                    jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i13 &= -57345;
                } else {
                    jZDWsfFRp = j12;
                }
                if (i16 != 0) {
                    iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                }
                if (i18 != 0) {
                    fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                } else {
                    fDUI84 = f12;
                }
            } else {
                if (i23 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    jAXYSYCVY = ZTkvew3.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if (i14 != 0) {
                    fOZ7qYn = ZTkvew3.eszJ2B0a.oZ7qYn();
                }
                if ((i12 & 16) != 0) {
                    jZDWsfFRp = ZTkvew3.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i13 &= -57345;
                } else {
                    jZDWsfFRp = j12;
                }
                if (i16 != 0) {
                    iELbhX59K = ZTkvew3.eszJ2B0a.eLbhX59K();
                }
                if (i18 != 0) {
                    fDUI84 = ZTkvew3.eszJ2B0a.dUI84();
                } else {
                    fDUI84 = f12;
                }
            }
            i20 = iELbhX59K;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1798883595, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)");
            }
            if ((i13 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new XbU7b(function0);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new XbU7b(function0);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            function1 = (Function0) objSgXstV;
            lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fOZ7qYn), 0.0f, i20, 0, null, 26, null);
            zMTWLV = sFMiYaMK94T.mTWLV(function1);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new MY3jR(function1);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(function1);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.ui.JQAVH jqavhJAM6dcNA8 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh2, true, (Function1) objSgXstV2), ivfTYNl);
            boolean zMTWLV9 = sFMiYaMK94T.mTWLV(function1);
            if ((i13 & 458752) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z118 = z11 | zMTWLV9;
            if ((3670016 & i13) == 1048576) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z119 = z118 | z12;
            if ((i13 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            zANB31q = z119 | z13 | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) || (i13 & 24576) == 16384) | sFMiYaMK94T.aNB31q(lx1jI) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) || (i13 & 384) == 256);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                j13 = jZDWsfFRp;
                j14 = jAXYSYCVY;
                f13 = fOZ7qYn;
                objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                j13 = jZDWsfFRp;
                j14 = jAXYSYCVY;
                f13 = fOZ7qYn;
                objSgXstV3 = new AAnYcst(function1, i20, fDUI84, f13, j13, lx1jI, j14);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhJAM6dcNA8, (Function1) objSgXstV3, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f14 = f13;
            j12 = j13;
            j15 = j14;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(function0, jqavh2, j15, f14, j12, i20, fDUI84, i11, i12));
        }
    }

    public static final void jAM6dcNA(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI) {
        mTWLV(xbU7b, f10, f11, j10, lx1jI);
    }

    public static final void mTWLV(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI) {
        float f12 = 2;
        float fOsx7Pl0E = lx1jI.osx7Pl0E() / f12;
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()) - (f12 * fOsx7Pl0E);
        androidx.compose.ui.graphics.drawscope.XbU7b.dhljW(xbU7b, j10, f10, f11, false, fu36n3.GU39Hcg.eszJ2B0a(fOsx7Pl0E, fOsx7Pl0E), fu36n3.SFMiYa.eszJ2B0a(fRjljd6i, fRjljd6i), 0.0f, lx1jI, null, 0, 832, null);
    }

    public static final void oyaOvpOs(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, float f11, long j10, float f12, int i10) {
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

    public static final void rJCQt16(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI) {
        mTWLV(xbU7b, 0.0f, 360.0f, j10, lx1jI);
    }

    public static final void rtsRj(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, float f11, float f12, long j10, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI) {
        mTWLV(xbU7b, f10 + (DVb0tc.ivfTYNl(lx1jI.aXYSYCVY(), DVb0tc.eszJ2B0a.eszJ2B0a()) ? 0.0f : ((f11 / fxz8mb.GU39Hcg.qLLw0g(ivfTYNl / 2)) * 57.29578f) / 2.0f), Math.max(f12, 0.1f), j10, lx1jI);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0246  */
    /* JADX WARN: Code duplicated, block: B:103:0x024c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0261  */
    /* JADX WARN: Code duplicated, block: B:111:0x0267  */
    /* JADX WARN: Code duplicated, block: B:117:0x0282  */
    /* JADX WARN: Code duplicated, block: B:121:0x0290  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7 A[PHI: r2 r4 r9 r11 r14
  0x00c7: PHI (r2v6 androidx.compose.ui.JQAVH) = (r2v2 androidx.compose.ui.JQAVH), (r2v9 androidx.compose.ui.JQAVH) binds: [B:86:0x00f5, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r4v26 int) = (r4v14 int), (r4v28 int) binds: [B:86:0x00f5, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r9v5 long) = (r9v2 long), (r9v1 long) binds: [B:86:0x00f5, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r11v5 long) = (r11v2 long), (r11v1 long) binds: [B:86:0x00f5, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r14v27 int) = (r14v3 int), (r14v2 int) binds: [B:86:0x00f5, B:72:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:93:0x022a  */
    /* JADX WARN: Code duplicated, block: B:94:0x022c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0235  */
    /* JADX WARN: Code duplicated, block: B:98:0x0237  */
    public static final void zDWsfFRp(androidx.compose.ui.JQAVH jqavh, long j10, long j11, int i10, float f10, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        long jRjljd6i;
        long jQ1ORKN;
        int iQLLw0g;
        int i14;
        float f11;
        int i15;
        androidx.compose.ui.JQAVH jqavh3;
        float fZPJpxWz;
        int i16;
        QwG7ExJ qwG7ExJEszJ2B0a;
        QwG7ExJ qwG7ExJEszJ2B0a2;
        QwG7ExJ qwG7ExJEszJ2B0a3;
        QwG7ExJ qwG7ExJEszJ2B0a4;
        boolean z10;
        boolean z11;
        boolean zMTWLV;
        Object objSgXstV;
        long j12;
        long j13;
        androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        int i17;
        long j14;
        long j15;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(567589233);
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
            jRjljd6i = j10;
            i13 |= ((i12 & 2) == 0 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) ? 32 : 16;
        } else {
            jRjljd6i = j10;
        }
        if ((i11 & 384) == 0) {
            jQ1ORKN = j11;
            i13 |= ((i12 & 4) == 0 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) ? 256 : 128;
        } else {
            jQ1ORKN = j11;
        }
        int i19 = i12 & 8;
        if (i19 == 0) {
            if ((i11 & 3072) == 0) {
                iQLLw0g = i10;
                i13 |= sFMiYaMK94T.n84TFkA9(iQLLw0g) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i11 & 24576) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i15 = 8192;
                    }
                    i13 |= i15;
                }
                if ((i13 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i12 & 2) != 0) {
                            jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                            i13 &= -113;
                        }
                        if ((i12 & 4) != 0) {
                            jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                            i13 &= -897;
                        }
                        if (i19 != 0) {
                            iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                        }
                        if (i14 != 0) {
                            fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                        }
                        i16 = iQLLw0g;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(567589233, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                        }
                        androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                        androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(NUIvmoc.INSTANCE), null, 0L, 6, null);
                        int i20 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                        int i21 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                        qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 1.0f, qChIE25gIvfTYNl, null, sFMiYaMK94T, i20 | 432 | (i21 << 9), 8);
                        qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(O5Z56VT6.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i20 | 432 | (i21 << 9), 8);
                        qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(AXWzg4r.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i20 | 432 | (i21 << 9), 8);
                        qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(JmXmcSi.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i20 | 432 | (i21 << 9), 8);
                        androidx.compose.ui.JQAVH jqavhOyaOvpOs = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh3.ivfTYNl(aXYSYCVY)), eLbhX59K, zDWsfFRp);
                        if ((i13 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((57344 & i13) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zMTWLV = z11 | z10 | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 384) == 256) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | ((((i13 & 112) ^ 48) <= 32 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 48) == 32) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a4);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (!zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            j12 = jRjljd6i;
                            j13 = jQ1ORKN;
                            objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            j12 = jRjljd6i;
                            j13 = jQ1ORKN;
                        }
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs, (Function1) objSgXstV, sFMiYaMK94T, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        sFMiYa2 = sFMiYaMK94T;
                        i17 = i16;
                        f11 = fZPJpxWz;
                        j14 = j13;
                        j15 = j12;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                        }
                        if ((i12 & 4) != 0) {
                            i13 &= -897;
                        }
                        jqavh3 = jqavh2;
                    }
                    fZPJpxWz = f11;
                    i16 = iQLLw0g;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(567589233, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                    }
                    androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K2 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                    androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl2 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(NUIvmoc.INSTANCE), null, 0L, 6, null);
                    int i22 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                    int i23 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                    qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 1.0f, qChIE25gIvfTYNl2, null, sFMiYaMK94T, i22 | 432 | (i23 << 9), 8);
                    qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(O5Z56VT6.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i22 | 432 | (i23 << 9), 8);
                    qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(AXWzg4r.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i22 | 432 | (i23 << 9), 8);
                    qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K2, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(JmXmcSi.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i22 | 432 | (i23 << 9), 8);
                    androidx.compose.ui.JQAVH jqavhOyaOvpOs2 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh3.ivfTYNl(aXYSYCVY)), eLbhX59K, zDWsfFRp);
                    if ((i13 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((57344 & i13) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | z10 | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 384) == 256) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | ((((i13 & 112) ^ 48) <= 32 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 48) == 32) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a4);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        j12 = jRjljd6i;
                        j13 = jQ1ORKN;
                        objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        j12 = jRjljd6i;
                        j13 = jQ1ORKN;
                        objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs2, (Function1) objSgXstV, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    i17 = i16;
                    f11 = fZPJpxWz;
                    j14 = j13;
                    j15 = j12;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh4 = jqavh2;
                    j15 = jRjljd6i;
                    j14 = jQ1ORKN;
                    i17 = iQLLw0g;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new VI3TfJlk(jqavh4, j15, j14, i17, f11, i11, i12));
                }
            }
            i13 |= 24576;
            f11 = f10;
            if ((i13 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i19 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    }
                    if (i14 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    } else {
                        fZPJpxWz = f11;
                    }
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i19 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    }
                    if (i14 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    } else {
                        fZPJpxWz = f11;
                    }
                }
                i16 = iQLLw0g;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(567589233, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                }
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K3 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl3 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(NUIvmoc.INSTANCE), null, 0L, 6, null);
                int i24 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i25 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 1.0f, qChIE25gIvfTYNl3, null, sFMiYaMK94T, i24 | 432 | (i25 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(O5Z56VT6.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i24 | 432 | (i25 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(AXWzg4r.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i24 | 432 | (i25 << 9), 8);
                qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K3, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(JmXmcSi.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i24 | 432 | (i25 << 9), 8);
                androidx.compose.ui.JQAVH jqavhOyaOvpOs3 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh3.ivfTYNl(aXYSYCVY)), eLbhX59K, zDWsfFRp);
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((57344 & i13) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | z10 | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 384) == 256) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | ((((i13 & 112) ^ 48) <= 32 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 48) == 32) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a4);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs3, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                i17 = i16;
                f11 = fZPJpxWz;
                j14 = j13;
                j15 = j12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i19 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    }
                    if (i14 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    } else {
                        fZPJpxWz = f11;
                    }
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i19 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    }
                    if (i14 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    } else {
                        fZPJpxWz = f11;
                    }
                }
                i16 = iQLLw0g;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(567589233, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                }
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K4 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl4 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(NUIvmoc.INSTANCE), null, 0L, 6, null);
                int i26 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i27 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 1.0f, qChIE25gIvfTYNl4, null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(O5Z56VT6.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(AXWzg4r.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K4, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(JmXmcSi.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i26 | 432 | (i27 << 9), 8);
                androidx.compose.ui.JQAVH jqavhOyaOvpOs4 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh3.ivfTYNl(aXYSYCVY)), eLbhX59K, zDWsfFRp);
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((57344 & i13) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | z10 | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 384) == 256) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | ((((i13 & 112) ^ 48) <= 32 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 48) == 32) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a4);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs4, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                i17 = i16;
                f11 = fZPJpxWz;
                j14 = j13;
                j15 = j12;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new VI3TfJlk(jqavh4, j15, j14, i17, f11, i11, i12));
            }
        }
        i13 |= 3072;
        iQLLw0g = i10;
        i14 = i12 & 16;
        if (i14 != 0) {
            if ((i11 & 24576) == 0) {
                f11 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i13 |= i15;
            }
            if ((i13 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i19 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    }
                    if (i14 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    } else {
                        fZPJpxWz = f11;
                    }
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i19 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    }
                    if (i14 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    } else {
                        fZPJpxWz = f11;
                    }
                }
                i16 = iQLLw0g;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(567589233, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                }
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K5 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl5 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(NUIvmoc.INSTANCE), null, 0L, 6, null);
                int i28 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i29 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 1.0f, qChIE25gIvfTYNl5, null, sFMiYaMK94T, i28 | 432 | (i29 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(O5Z56VT6.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i28 | 432 | (i29 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(AXWzg4r.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i28 | 432 | (i29 << 9), 8);
                qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K5, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(JmXmcSi.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i28 | 432 | (i29 << 9), 8);
                androidx.compose.ui.JQAVH jqavhOyaOvpOs5 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh3.ivfTYNl(aXYSYCVY)), eLbhX59K, zDWsfFRp);
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((57344 & i13) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | z10 | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 384) == 256) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | ((((i13 & 112) ^ 48) <= 32 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 48) == 32) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a4);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs5, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                i17 = i16;
                f11 = fZPJpxWz;
                j14 = j13;
                j15 = j12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i19 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    }
                    if (i14 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    } else {
                        fZPJpxWz = f11;
                    }
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 2) != 0) {
                        jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                        i13 &= -897;
                    }
                    if (i19 != 0) {
                        iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                    }
                    if (i14 != 0) {
                        fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                    } else {
                        fZPJpxWz = f11;
                    }
                }
                i16 = iQLLw0g;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(567589233, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
                }
                androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K6 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
                androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl6 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(NUIvmoc.INSTANCE), null, 0L, 6, null);
                int i210 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
                int i211 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
                qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 1.0f, qChIE25gIvfTYNl6, null, sFMiYaMK94T, i210 | 432 | (i211 << 9), 8);
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(O5Z56VT6.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i210 | 432 | (i211 << 9), 8);
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(AXWzg4r.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i210 | 432 | (i211 << 9), 8);
                qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K6, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(JmXmcSi.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i210 | 432 | (i211 << 9), 8);
                androidx.compose.ui.JQAVH jqavhOyaOvpOs6 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh3.ivfTYNl(aXYSYCVY)), eLbhX59K, zDWsfFRp);
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((57344 & i13) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | z10 | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 384) == 256) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | ((((i13 & 112) ^ 48) <= 32 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 48) == 32) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a4);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    j12 = jRjljd6i;
                    j13 = jQ1ORKN;
                    objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs6, (Function1) objSgXstV, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                i17 = i16;
                f11 = fZPJpxWz;
                j14 = j13;
                j15 = j12;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new VI3TfJlk(jqavh4, j15, j14, i17, f11, i11, i12));
            }
        }
        i13 |= 24576;
        f11 = f10;
        if ((i13 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                    i13 &= -113;
                }
                if ((i12 & 4) != 0) {
                    jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if (i19 != 0) {
                    iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                }
                if (i14 != 0) {
                    fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                } else {
                    fZPJpxWz = f11;
                }
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                    i13 &= -113;
                }
                if ((i12 & 4) != 0) {
                    jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if (i19 != 0) {
                    iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                }
                if (i14 != 0) {
                    fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                } else {
                    fZPJpxWz = f11;
                }
            }
            i16 = iQLLw0g;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(567589233, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
            }
            androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K7 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
            androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl7 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(NUIvmoc.INSTANCE), null, 0L, 6, null);
            int i212 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
            int i213 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
            qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 1.0f, qChIE25gIvfTYNl7, null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
            qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(O5Z56VT6.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
            qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(AXWzg4r.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
            qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K7, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(JmXmcSi.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i212 | 432 | (i213 << 9), 8);
            androidx.compose.ui.JQAVH jqavhOyaOvpOs7 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh3.ivfTYNl(aXYSYCVY)), eLbhX59K, zDWsfFRp);
            if ((i13 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((57344 & i13) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMTWLV = z11 | z10 | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 384) == 256) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | ((((i13 & 112) ^ 48) <= 32 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 48) == 32) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a4);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                j12 = jRjljd6i;
                j13 = jQ1ORKN;
                objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                j12 = jRjljd6i;
                j13 = jQ1ORKN;
                objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs7, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            i17 = i16;
            f11 = fZPJpxWz;
            j14 = j13;
            j15 = j12;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                    i13 &= -113;
                }
                if ((i12 & 4) != 0) {
                    jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if (i19 != 0) {
                    iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                }
                if (i14 != 0) {
                    fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                } else {
                    fZPJpxWz = f11;
                }
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 2) != 0) {
                    jRjljd6i = ZTkvew3.eszJ2B0a.rjljd6i(sFMiYaMK94T, 6);
                    i13 &= -113;
                }
                if ((i12 & 4) != 0) {
                    jQ1ORKN = ZTkvew3.eszJ2B0a.q1ORKN(sFMiYaMK94T, 6);
                    i13 &= -897;
                }
                if (i19 != 0) {
                    iQLLw0g = ZTkvew3.eszJ2B0a.qLLw0g();
                }
                if (i14 != 0) {
                    fZPJpxWz = ZTkvew3.eszJ2B0a.zPJpxWz();
                } else {
                    fZPJpxWz = f11;
                }
            }
            i16 = iQLLw0g;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(567589233, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)");
            }
            androidx.compose.animation.core.UvR31Td uvR31TdELbhX59K8 = androidx.compose.animation.core.O0DWnU.eLbhX59K(null, sFMiYaMK94T, 0, 1);
            androidx.compose.animation.core.QChIE25g qChIE25gIvfTYNl8 = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(NUIvmoc.INSTANCE), null, 0L, 6, null);
            int i214 = androidx.compose.animation.core.UvR31Td.osx7Pl0E;
            int i215 = androidx.compose.animation.core.QChIE25g.zDWsfFRp;
            qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 1.0f, qChIE25gIvfTYNl8, null, sFMiYaMK94T, i214 | 432 | (i215 << 9), 8);
            qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(O5Z56VT6.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i214 | 432 | (i215 << 9), 8);
            qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(AXWzg4r.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i214 | 432 | (i215 << 9), 8);
            qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(uvR31TdELbhX59K8, 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(JmXmcSi.INSTANCE), null, 0L, 6, null), null, sFMiYaMK94T, i214 | 432 | (i215 << 9), 8);
            androidx.compose.ui.JQAVH jqavhOyaOvpOs8 = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.FtRxP0tp.eszJ2B0a(jqavh3.ivfTYNl(aXYSYCVY)), eLbhX59K, zDWsfFRp);
            if ((i13 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((57344 & i13) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMTWLV = z11 | z10 | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | ((((i13 & 896) ^ 384) <= 256 && sFMiYaMK94T.bsO5Vo(jQ1ORKN)) || (i13 & 384) == 256) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | ((((i13 & 112) ^ 48) <= 32 && sFMiYaMK94T.bsO5Vo(jRjljd6i)) || (i13 & 48) == 32) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a3) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a4);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                j12 = jRjljd6i;
                j13 = jQ1ORKN;
                objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                j12 = jRjljd6i;
                j13 = jQ1ORKN;
                objSgXstV = new U080F(i16, fZPJpxWz, qwG7ExJEszJ2B0a, j13, qwG7ExJEszJ2B0a2, j12, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOyaOvpOs8, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            i17 = i16;
            f11 = fZPJpxWz;
            j14 = j13;
            j15 = j12;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new VI3TfJlk(jqavh4, j15, j14, i17, f11, i11, i12));
        }
    }
}
