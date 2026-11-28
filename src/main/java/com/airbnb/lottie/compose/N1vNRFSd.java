package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.Qq2TyU2J;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.layout.ROakya;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.QChIE25g;
import com.airbnb.lottie.UvR31Td;
import com.airbnb.lottie.ZnYtB8l;
import com.paytm.network.utils.RedirectTrail;
import fxz8mb.O5Z56VT6;
import java.util.Map;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $alignment;
        final /* synthetic */ boolean $applyOpacityToLayers;
        final /* synthetic */ com.airbnb.lottie.MY3jR $asyncUpdates;
        final /* synthetic */ Rect $bounds;
        final /* synthetic */ boolean $clipTextToBoundingBox;
        final /* synthetic */ boolean $clipToCompositionBounds;
        final /* synthetic */ com.airbnb.lottie.HicDZW $composition;
        final /* synthetic */ androidx.compose.ui.layout.Lx1jI $contentScale;
        final /* synthetic */ Context $context;
        final /* synthetic */ QChIE25g $drawable;
        final /* synthetic */ SFMiYa $dynamicProperties;
        final /* synthetic */ boolean $enableMergePaths;
        final /* synthetic */ Map<String, Typeface> $fontMap;
        final /* synthetic */ boolean $maintainOriginalImageBounds;
        final /* synthetic */ Matrix $matrix;
        final /* synthetic */ boolean $outlineMasksAndMattes;
        final /* synthetic */ Function0<Float> $progress;
        final /* synthetic */ ZnYtB8l $renderMode;
        final /* synthetic */ boolean $safeMode;
        final /* synthetic */ FjjWA4N $setDynamicProperties$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Rect rect, androidx.compose.ui.layout.Lx1jI lx1jI, androidx.compose.ui.RFQ3AA8 rfq3aa8, Matrix matrix, QChIE25g qChIE25g, boolean z10, boolean z11, ZnYtB8l znYtB8l, com.airbnb.lottie.MY3jR mY3jR, com.airbnb.lottie.HicDZW hicDZW, Map<String, ? extends Typeface> map, SFMiYa sFMiYa, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, Context context, Function0<Float> function0, FjjWA4N fjjWA4N) {
            super(1);
            this.$bounds = rect;
            this.$contentScale = lx1jI;
            this.$alignment = rfq3aa8;
            this.$matrix = matrix;
            this.$drawable = qChIE25g;
            this.$enableMergePaths = z10;
            this.$safeMode = z11;
            this.$renderMode = znYtB8l;
            this.$asyncUpdates = mY3jR;
            this.$composition = hicDZW;
            this.$fontMap = map;
            this.$outlineMasksAndMattes = z12;
            this.$applyOpacityToLayers = z13;
            this.$maintainOriginalImageBounds = z14;
            this.$clipToCompositionBounds = z15;
            this.$clipTextToBoundingBox = z16;
            this.$context = context;
            this.$progress = function0;
            this.$setDynamicProperties$delegate = fjjWA4N;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b Canvas) {
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            Rect rect = this.$bounds;
            androidx.compose.ui.layout.Lx1jI lx1jI = this.$contentScale;
            androidx.compose.ui.RFQ3AA8 rfq3aa8 = this.$alignment;
            Matrix matrix = this.$matrix;
            QChIE25g qChIE25g = this.$drawable;
            boolean z10 = this.$enableMergePaths;
            boolean z11 = this.$safeMode;
            ZnYtB8l znYtB8l = this.$renderMode;
            com.airbnb.lottie.MY3jR mY3jR = this.$asyncUpdates;
            com.airbnb.lottie.HicDZW hicDZW = this.$composition;
            Map<String, Typeface> map = this.$fontMap;
            boolean z12 = this.$outlineMasksAndMattes;
            boolean z13 = this.$applyOpacityToLayers;
            boolean z14 = this.$maintainOriginalImageBounds;
            boolean z15 = this.$clipToCompositionBounds;
            boolean z16 = this.$clipTextToBoundingBox;
            Context context = this.$context;
            Function0<Float> function0 = this.$progress;
            FjjWA4N fjjWA4N = this.$setDynamicProperties$delegate;
            Wg91SLQ wg91SLQZDWsfFRp = Canvas.oG3PNj().zDWsfFRp();
            long jEszJ2B0a = fu36n3.SFMiYa.eszJ2B0a(rect.width(), rect.height());
            long jEszJ2B0a2 = O5Z56VT6.eszJ2B0a(MathKt.roundToInt(fu36n3.VVpVRy.rjljd6i(Canvas.eszJ2B0a())), MathKt.roundToInt(fu36n3.VVpVRy.dUI84(Canvas.eszJ2B0a())));
            long jEszJ2B0a3 = lx1jI.eszJ2B0a(jEszJ2B0a, Canvas.eszJ2B0a());
            long jEszJ2B0a4 = rfq3aa8.eszJ2B0a(N1vNRFSd.oZ7qYn(jEszJ2B0a, jEszJ2B0a3), jEszJ2B0a2, Canvas.getLayoutDirection());
            matrix.reset();
            matrix.preTranslate(fxz8mb.SFMiYa.zPJpxWz(jEszJ2B0a4), fxz8mb.SFMiYa.qLLw0g(jEszJ2B0a4));
            matrix.preScale(ROakya.aXYSYCVY(jEszJ2B0a3), ROakya.eLbhX59K(jEszJ2B0a3));
            qChIE25g.z3luKc(UvR31Td.MergePathsApi19, z10);
            qChIE25g.bYzRfh(z11);
            qChIE25g.nCkWf(znYtB8l);
            qChIE25g.nZaGFW(mY3jR);
            qChIE25g.gGesuy64(hicDZW);
            qChIE25g.pfHToxF(map);
            N1vNRFSd.ivfTYNl(fjjWA4N);
            qChIE25g.pjLCAo(z12);
            qChIE25g.pv6OM(z13);
            qChIE25g.rD35B(z14);
            qChIE25g.oG3PNj(z15);
            qChIE25g.rE2D9ww(z16);
            h7sblt.GU39Hcg gU39HcgJNLC3lHE = qChIE25g.jNLC3lHE();
            if (qChIE25g.sMxPLer(context) || gU39HcgJNLC3lHE == null) {
                qChIE25g.yeAakhkZ(function0.invoke().floatValue());
            } else {
                qChIE25g.yeAakhkZ(gU39HcgJNLC3lHE.aXYSYCVY);
            }
            qChIE25g.setBounds(0, 0, rect.width(), rect.height());
            qChIE25g.gA0EO(Qq2TyU2J.zDWsfFRp(wg91SLQZDWsfFRp), matrix);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ GU39Hcg $progress$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(GU39Hcg gU39Hcg) {
            super(0);
            this.$progress$delegate = gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(N1vNRFSd.zDWsfFRp(this.$progress$delegate));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $alignment;
        final /* synthetic */ boolean $applyOpacityToLayers;
        final /* synthetic */ com.airbnb.lottie.MY3jR $asyncUpdates;
        final /* synthetic */ boolean $clipTextToBoundingBox;
        final /* synthetic */ boolean $clipToCompositionBounds;
        final /* synthetic */ com.airbnb.lottie.HicDZW $composition;
        final /* synthetic */ androidx.compose.ui.layout.Lx1jI $contentScale;
        final /* synthetic */ SFMiYa $dynamicProperties;
        final /* synthetic */ boolean $enableMergePaths;
        final /* synthetic */ Map<String, Typeface> $fontMap;
        final /* synthetic */ boolean $maintainOriginalImageBounds;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ boolean $outlineMasksAndMattes;
        final /* synthetic */ Function0<Float> $progress;
        final /* synthetic */ ZnYtB8l $renderMode;
        final /* synthetic */ boolean $safeMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(com.airbnb.lottie.HicDZW hicDZW, Function0<Float> function0, androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11, boolean z12, ZnYtB8l znYtB8l, boolean z13, SFMiYa sFMiYa, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, boolean z14, boolean z15, Map<String, ? extends Typeface> map, com.airbnb.lottie.MY3jR mY3jR, boolean z16, int i10, int i11, int i12) {
            super(2);
            this.$composition = hicDZW;
            this.$progress = function0;
            this.$modifier = jqavh;
            this.$outlineMasksAndMattes = z10;
            this.$applyOpacityToLayers = z11;
            this.$enableMergePaths = z12;
            this.$renderMode = znYtB8l;
            this.$maintainOriginalImageBounds = z13;
            this.$alignment = rfq3aa8;
            this.$contentScale = lx1jI;
            this.$clipToCompositionBounds = z14;
            this.$clipTextToBoundingBox = z15;
            this.$fontMap = map;
            this.$asyncUpdates = mY3jR;
            this.$safeMode = z16;
            this.$$changed = i10;
            this.$$changed1 = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            N1vNRFSd.aXYSYCVY(this.$composition, this.$progress, this.$modifier, this.$outlineMasksAndMattes, this.$applyOpacityToLayers, this.$enableMergePaths, this.$renderMode, this.$maintainOriginalImageBounds, null, this.$alignment, this.$contentScale, this.$clipToCompositionBounds, this.$clipTextToBoundingBox, this.$fontMap, this.$asyncUpdates, this.$safeMode, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), FOuNY.eszJ2B0a(this.$$changed1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0825N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ int $$changed2;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $alignment;
        final /* synthetic */ boolean $applyOpacityToLayers;
        final /* synthetic */ com.airbnb.lottie.MY3jR $asyncUpdates;
        final /* synthetic */ JQAVH $clipSpec;
        final /* synthetic */ boolean $clipTextToBoundingBox;
        final /* synthetic */ boolean $clipToCompositionBounds;
        final /* synthetic */ com.airbnb.lottie.HicDZW $composition;
        final /* synthetic */ androidx.compose.ui.layout.Lx1jI $contentScale;
        final /* synthetic */ SFMiYa $dynamicProperties;
        final /* synthetic */ boolean $enableMergePaths;
        final /* synthetic */ Map<String, Typeface> $fontMap;
        final /* synthetic */ boolean $isPlaying;
        final /* synthetic */ int $iterations;
        final /* synthetic */ boolean $maintainOriginalImageBounds;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ boolean $outlineMasksAndMattes;
        final /* synthetic */ ZnYtB8l $renderMode;
        final /* synthetic */ boolean $restartOnPlay;
        final /* synthetic */ boolean $reverseOnRepeat;
        final /* synthetic */ boolean $safeMode;
        final /* synthetic */ float $speed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0825N1vNRFSd(com.airbnb.lottie.HicDZW hicDZW, androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11, JQAVH jqavh2, float f10, int i10, boolean z12, boolean z13, boolean z14, ZnYtB8l znYtB8l, boolean z15, boolean z16, SFMiYa sFMiYa, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, boolean z17, boolean z18, Map<String, ? extends Typeface> map, boolean z19, com.airbnb.lottie.MY3jR mY3jR, int i11, int i12, int i13, int i14) {
            super(2);
            this.$composition = hicDZW;
            this.$modifier = jqavh;
            this.$isPlaying = z10;
            this.$restartOnPlay = z11;
            this.$speed = f10;
            this.$iterations = i10;
            this.$outlineMasksAndMattes = z12;
            this.$applyOpacityToLayers = z13;
            this.$enableMergePaths = z14;
            this.$renderMode = znYtB8l;
            this.$reverseOnRepeat = z15;
            this.$maintainOriginalImageBounds = z16;
            this.$alignment = rfq3aa8;
            this.$contentScale = lx1jI;
            this.$clipToCompositionBounds = z17;
            this.$clipTextToBoundingBox = z18;
            this.$fontMap = map;
            this.$safeMode = z19;
            this.$asyncUpdates = mY3jR;
            this.$$changed = i11;
            this.$$changed1 = i12;
            this.$$changed2 = i13;
            this.$$default = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            N1vNRFSd.eszJ2B0a(this.$composition, this.$modifier, this.$isPlaying, this.$restartOnPlay, null, this.$speed, this.$iterations, this.$outlineMasksAndMattes, this.$applyOpacityToLayers, this.$enableMergePaths, this.$renderMode, this.$reverseOnRepeat, this.$maintainOriginalImageBounds, null, this.$alignment, this.$contentScale, this.$clipToCompositionBounds, this.$clipTextToBoundingBox, this.$fontMap, this.$safeMode, this.$asyncUpdates, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), FOuNY.eszJ2B0a(this.$$changed1), FOuNY.eszJ2B0a(this.$$changed2), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $alignment;
        final /* synthetic */ boolean $applyOpacityToLayers;
        final /* synthetic */ com.airbnb.lottie.MY3jR $asyncUpdates;
        final /* synthetic */ boolean $clipTextToBoundingBox;
        final /* synthetic */ boolean $clipToCompositionBounds;
        final /* synthetic */ com.airbnb.lottie.HicDZW $composition;
        final /* synthetic */ androidx.compose.ui.layout.Lx1jI $contentScale;
        final /* synthetic */ SFMiYa $dynamicProperties;
        final /* synthetic */ boolean $enableMergePaths;
        final /* synthetic */ Map<String, Typeface> $fontMap;
        final /* synthetic */ boolean $maintainOriginalImageBounds;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ boolean $outlineMasksAndMattes;
        final /* synthetic */ Function0<Float> $progress;
        final /* synthetic */ ZnYtB8l $renderMode;
        final /* synthetic */ boolean $safeMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(com.airbnb.lottie.HicDZW hicDZW, Function0<Float> function0, androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11, boolean z12, ZnYtB8l znYtB8l, boolean z13, SFMiYa sFMiYa, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, boolean z14, boolean z15, Map<String, ? extends Typeface> map, com.airbnb.lottie.MY3jR mY3jR, boolean z16, int i10, int i11, int i12) {
            super(2);
            this.$composition = hicDZW;
            this.$progress = function0;
            this.$modifier = jqavh;
            this.$outlineMasksAndMattes = z10;
            this.$applyOpacityToLayers = z11;
            this.$enableMergePaths = z12;
            this.$renderMode = znYtB8l;
            this.$maintainOriginalImageBounds = z13;
            this.$alignment = rfq3aa8;
            this.$contentScale = lx1jI;
            this.$clipToCompositionBounds = z14;
            this.$clipTextToBoundingBox = z15;
            this.$fontMap = map;
            this.$asyncUpdates = mY3jR;
            this.$safeMode = z16;
            this.$$changed = i10;
            this.$$changed1 = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            N1vNRFSd.aXYSYCVY(this.$composition, this.$progress, this.$modifier, this.$outlineMasksAndMattes, this.$applyOpacityToLayers, this.$enableMergePaths, this.$renderMode, this.$maintainOriginalImageBounds, null, this.$alignment, this.$contentScale, this.$clipToCompositionBounds, this.$clipTextToBoundingBox, this.$fontMap, this.$asyncUpdates, this.$safeMode, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), FOuNY.eszJ2B0a(this.$$changed1), this.$$default);
        }
    }

    public static final void aXYSYCVY(com.airbnb.lottie.HicDZW hicDZW, Function0 progress, androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11, boolean z12, ZnYtB8l znYtB8l, boolean z13, SFMiYa sFMiYa, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, boolean z14, boolean z15, Map map, com.airbnb.lottie.MY3jR mY3jR, boolean z16, androidx.compose.runtime.SFMiYa sFMiYa2, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa2.mK94T(-674272918);
        androidx.compose.ui.JQAVH jqavh2 = (i12 & 4) != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh;
        boolean z17 = (i12 & 8) != 0 ? false : z10;
        boolean z18 = (i12 & 16) != 0 ? false : z11;
        boolean z19 = (i12 & 32) != 0 ? false : z12;
        ZnYtB8l znYtB8l2 = (i12 & 64) != 0 ? ZnYtB8l.AUTOMATIC : znYtB8l;
        boolean z20 = (i12 & 128) != 0 ? false : z13;
        SFMiYa sFMiYa3 = (i12 & 256) != 0 ? null : sFMiYa;
        androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl() : rfq3aa8;
        androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl = (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl() : lx1jI;
        boolean z21 = (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? true : z14;
        boolean z22 = (i12 & 4096) != 0 ? false : z15;
        Map map2 = (i12 & 8192) != 0 ? null : map;
        com.airbnb.lottie.MY3jR mY3jR2 = (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? com.airbnb.lottie.MY3jR.AUTOMATIC : mY3jR;
        boolean z23 = (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z16;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-674272918, i10, i11, "com.airbnb.lottie.compose.LottieAnimation (LottieAnimation.kt:96)");
        }
        sFMiYaMK94T.myMyVU(185152144);
        Object objSgXstV = sFMiYaMK94T.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR3.eszJ2B0a()) {
            objSgXstV = new QChIE25g();
            sFMiYaMK94T.z3luKc(objSgXstV);
        }
        QChIE25g qChIE25g = (QChIE25g) objSgXstV;
        sFMiYaMK94T.bzHsCEa();
        sFMiYaMK94T.myMyVU(185152191);
        Object objSgXstV2 = sFMiYaMK94T.sgXstV();
        if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
            objSgXstV2 = new Matrix();
            sFMiYaMK94T.z3luKc(objSgXstV2);
        }
        Matrix matrix = (Matrix) objSgXstV2;
        sFMiYaMK94T.bzHsCEa();
        sFMiYaMK94T.myMyVU(185152271);
        boolean zMTWLV = sFMiYaMK94T.mTWLV(hicDZW);
        Object objSgXstV3 = sFMiYaMK94T.sgXstV();
        if (zMTWLV || objSgXstV3 == mY3jR3.eszJ2B0a()) {
            objSgXstV3 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
            sFMiYaMK94T.z3luKc(objSgXstV3);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV3;
        sFMiYaMK94T.bzHsCEa();
        sFMiYaMK94T.myMyVU(185152323);
        if (hicDZW == null || hicDZW.zDWsfFRp() == 0.0f) {
            androidx.compose.ui.JQAVH jqavh3 = jqavh2;
            boolean z24 = z19;
            ZnYtB8l znYtB8l3 = znYtB8l2;
            SFMiYa sFMiYa4 = sFMiYa3;
            boolean z25 = z17;
            boolean z26 = z18;
            boolean z27 = z21;
            boolean z28 = z22;
            boolean z29 = z23;
            Map map3 = map2;
            androidx.compose.ui.layout.Lx1jI lx1jI2 = lx1jIIvfTYNl;
            boolean z30 = z20;
            com.airbnb.lottie.MY3jR mY3jR4 = mY3jR2;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(jqavh3, sFMiYaMK94T, (i10 >> 6) & 14);
            sFMiYaMK94T.bzHsCEa();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new MY3jR(hicDZW, progress, jqavh3, z25, z26, z24, znYtB8l3, z30, sFMiYa4, rfq3aa8IvfTYNl, lx1jI2, z27, z28, map3, mY3jR4, z29, i10, i11, i12));
                return;
            }
            return;
        }
        sFMiYaMK94T.bzHsCEa();
        Rect rectAXYSYCVY = hicDZW.aXYSYCVY();
        Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        androidx.compose.ui.JQAVH jqavhEszJ2B0a = W7Cnq5.eszJ2B0a(jqavh2, rectAXYSYCVY.width(), rectAXYSYCVY.height());
        androidx.compose.ui.JQAVH jqavh4 = jqavh2;
        boolean z31 = z19;
        androidx.compose.ui.layout.Lx1jI lx1jI3 = lx1jIIvfTYNl;
        ZnYtB8l znYtB8l4 = znYtB8l2;
        androidx.compose.ui.RFQ3AA8 rfq3aa9 = rfq3aa8IvfTYNl;
        boolean z32 = z23;
        com.airbnb.lottie.MY3jR mY3jR5 = mY3jR2;
        AAnYcst aAnYcst = new AAnYcst(rectAXYSYCVY, lx1jI3, rfq3aa9, matrix, qChIE25g, z31, z32, znYtB8l4, mY3jR5, hicDZW, map2, sFMiYa3, z17, z18, z20, z21, z22, context, progress, fjjWA4N);
        boolean z33 = z21;
        boolean z34 = z20;
        SFMiYa sFMiYa5 = sFMiYa3;
        boolean z35 = z17;
        boolean z36 = z18;
        boolean z37 = z22;
        Map map4 = map2;
        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a, aAnYcst, sFMiYaMK94T, 0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new RFQ3AA8(hicDZW, progress, jqavh4, z35, z36, z31, znYtB8l4, z34, sFMiYa5, rfq3aa9, lx1jI3, z33, z37, map4, mY3jR5, z32, i10, i11, i12));
        }
    }

    public static final SFMiYa eLbhX59K(FjjWA4N fjjWA4N) {
        android.support.v4.media.MY3jR.eszJ2B0a(fjjWA4N.getValue());
        return null;
    }

    public static final void eszJ2B0a(com.airbnb.lottie.HicDZW hicDZW, androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11, JQAVH jqavh2, float f10, int i10, boolean z12, boolean z13, boolean z14, ZnYtB8l znYtB8l, boolean z15, boolean z16, SFMiYa sFMiYa, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, boolean z17, boolean z18, Map map, boolean z19, com.airbnb.lottie.MY3jR mY3jR, androidx.compose.runtime.SFMiYa sFMiYa2, int i11, int i12, int i13, int i14) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa2.mK94T(-1151869807);
        androidx.compose.ui.JQAVH jqavh3 = (i14 & 2) != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh;
        boolean z20 = (i14 & 4) != 0 ? true : z10;
        boolean z21 = (i14 & 8) != 0 ? true : z11;
        JQAVH jqavh4 = (i14 & 16) != 0 ? null : jqavh2;
        float f11 = (i14 & 32) != 0 ? 1.0f : f10;
        int i15 = (i14 & 64) != 0 ? 1 : i10;
        boolean z22 = (i14 & 128) != 0 ? false : z12;
        boolean z23 = (i14 & 256) != 0 ? false : z13;
        boolean z24 = (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z14;
        ZnYtB8l znYtB8l2 = (i14 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? ZnYtB8l.AUTOMATIC : znYtB8l;
        boolean z25 = (i14 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z15;
        boolean z26 = (i14 & 4096) != 0 ? false : z16;
        SFMiYa sFMiYa3 = (i14 & 8192) != 0 ? null : sFMiYa;
        androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = (i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl() : rfq3aa8;
        androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl = (i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl() : lx1jI;
        boolean z27 = (i14 & 65536) != 0 ? true : z17;
        boolean z28 = (i14 & 131072) != 0 ? false : z18;
        Map map2 = (i14 & 262144) != 0 ? null : map;
        boolean z29 = (i14 & 524288) != 0 ? false : z19;
        com.airbnb.lottie.MY3jR mY3jR2 = (i14 & 1048576) != 0 ? com.airbnb.lottie.MY3jR.AUTOMATIC : mY3jR;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1151869807, i11, i12, "com.airbnb.lottie.compose.LottieAnimation (LottieAnimation.kt:219)");
        }
        int i16 = i11 >> 3;
        boolean z30 = z20;
        boolean z31 = z21;
        JQAVH jqavh5 = jqavh4;
        int i17 = i15;
        boolean z32 = z25;
        GU39Hcg gU39HcgELbhX59K = com.airbnb.lottie.compose.MY3jR.eLbhX59K(hicDZW, z30, z31, z32, jqavh5, f11, i17, null, false, false, sFMiYaMK94T, (i16 & 896) | (i16 & 112) | 8 | ((i12 << 6) & 7168) | (i11 & 57344) | (i11 & 458752) | (i11 & 3670016), 896);
        androidx.compose.ui.JQAVH jqavh6 = jqavh3;
        boolean z33 = z24;
        sFMiYaMK94T.myMyVU(185157520);
        boolean zMTWLV = sFMiYaMK94T.mTWLV(gU39HcgELbhX59K);
        Object objSgXstV = sFMiYaMK94T.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new LNd998w(gU39HcgELbhX59K);
            sFMiYaMK94T.z3luKc(objSgXstV);
        }
        Function0 function0 = (Function0) objSgXstV;
        sFMiYaMK94T.bzHsCEa();
        int i18 = i11 >> 12;
        int i19 = i12 << 15;
        int i20 = (i18 & 7168) | ((i11 << 3) & 896) | 134217736 | (i18 & 57344) | (i18 & 458752) | ((i12 << 18) & 3670016) | (29360128 & i19) | (i19 & 1879048192);
        int i21 = i12 >> 15;
        androidx.compose.ui.RFQ3AA8 rfq3aa9 = rfq3aa8IvfTYNl;
        ZnYtB8l znYtB8l3 = znYtB8l2;
        boolean z34 = z22;
        boolean z35 = z23;
        androidx.compose.ui.layout.Lx1jI lx1jI2 = lx1jIIvfTYNl;
        boolean z36 = z27;
        boolean z37 = z28;
        Map map3 = map2;
        boolean z38 = z29;
        com.airbnb.lottie.MY3jR mY3jR3 = mY3jR2;
        aXYSYCVY(hicDZW, function0, jqavh6, z34, z35, z33, znYtB8l3, z26, sFMiYa3, rfq3aa9, lx1jI2, z36, z37, map3, mY3jR3, z38, sFMiYaMK94T, i20, (i21 & 896) | (i21 & 14) | 4096 | (i21 & 112) | ((i13 << 12) & 57344) | ((i12 >> 12) & 458752), 0);
        float f12 = f11;
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new C0825N1vNRFSd(hicDZW, jqavh6, z30, z31, jqavh5, f12, i17, z34, z35, z33, znYtB8l3, z32, z26, sFMiYa3, rfq3aa9, lx1jI2, z36, z37, map3, z38, mY3jR3, i11, i12, i13, i14));
        }
    }

    public static final /* synthetic */ SFMiYa ivfTYNl(FjjWA4N fjjWA4N) {
        eLbhX59K(fjjWA4N);
        return null;
    }

    public static final long oZ7qYn(long j10, long j11) {
        return O5Z56VT6.eszJ2B0a((int) (fu36n3.VVpVRy.rjljd6i(j10) * ROakya.aXYSYCVY(j11)), (int) (fu36n3.VVpVRy.dUI84(j10) * ROakya.eLbhX59K(j11)));
    }

    public static final float zDWsfFRp(GU39Hcg gU39Hcg) {
        return ((Number) gU39Hcg.getValue()).floatValue();
    }
}
