package androidx.compose.material;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.LuF0Mbnr;
import com.paytm.network.utils.RedirectTrail;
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
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IDClkQ0 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.foundation.JQAVH $border;
        final /* synthetic */ long $color;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $contentColor;
        final /* synthetic */ float $elevation;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ H2DWl $shape;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, long j11, androidx.compose.foundation.JQAVH jqavh2, float f10, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
            this.$shape = h2DWl;
            this.$color = j10;
            this.$contentColor = j11;
            this.$border = jqavh2;
            this.$elevation = f10;
            this.$content = function2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            IDClkQ0.eszJ2B0a(this.$modifier, this.$shape, this.$color, this.$contentColor, this.$border, this.$elevation, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.foundation.JQAVH $border;
        final /* synthetic */ long $color;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $contentColor;
        final /* synthetic */ float $elevation;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Unit> $onClick;
        final /* synthetic */ H2DWl $shape;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function0<Unit> function0, androidx.compose.ui.JQAVH jqavh, boolean z10, H2DWl h2DWl, long j10, long j11, androidx.compose.foundation.JQAVH jqavh2, float f10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.$onClick = function0;
            this.$modifier = jqavh;
            this.$enabled = z10;
            this.$shape = h2DWl;
            this.$color = j10;
            this.$contentColor = j11;
            this.$border = jqavh2;
            this.$elevation = f10;
            this.$interactionSource = vVpVRy;
            this.$content = function2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            IDClkQ0.aXYSYCVY(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$color, this.$contentColor, this.$border, this.$elevation, this.$interactionSource, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ float $absoluteElevation;
        final /* synthetic */ androidx.compose.foundation.JQAVH $border;
        final /* synthetic */ long $color;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ float $elevation;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ H2DWl $shape;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            int label;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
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

        /* JADX INFO: renamed from: androidx.compose.material.IDClkQ0$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0440MY3jR extends Lambda implements Function1 {
            public static final C0440MY3jR INSTANCE = new C0440MY3jR();

            public C0440MY3jR() {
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
        public MY3jR(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, float f10, androidx.compose.foundation.JQAVH jqavh2, float f11, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$modifier = jqavh;
            this.$shape = h2DWl;
            this.$color = j10;
            this.$absoluteElevation = f10;
            this.$border = jqavh2;
            this.$elevation = f11;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1822160838, i10, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:114)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(IDClkQ0.ivfTYNl(this.$modifier, this.$shape, IDClkQ0.osx7Pl0E(this.$color, (Qq2TyU2J) sFMiYa.gA0EO(AfGFIA.zDWsfFRp()), this.$absoluteElevation, sFMiYa, 0), this.$border, this.$elevation), false, C0440MY3jR.INSTANCE), Unit.INSTANCE, new AAnYcst(null));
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
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ float $absoluteElevation;
        final /* synthetic */ androidx.compose.foundation.JQAVH $border;
        final /* synthetic */ long $color;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ float $elevation;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Unit> $onClick;
        final /* synthetic */ H2DWl $shape;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, float f10, androidx.compose.foundation.JQAVH jqavh2, float f11, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z10, Function0<Unit> function0, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$modifier = jqavh;
            this.$shape = h2DWl;
            this.$color = j10;
            this.$absoluteElevation = f10;
            this.$border = jqavh2;
            this.$elevation = f11;
            this.$interactionSource = vVpVRy;
            this.$enabled = z10;
            this.$onClick = function0;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(2031491085, i10, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(IDClkQ0.ivfTYNl(Kuh1mAB7.eLbhX59K(this.$modifier), this.$shape, IDClkQ0.osx7Pl0E(this.$color, (Qq2TyU2J) sFMiYa.gA0EO(AfGFIA.zDWsfFRp()), this.$absoluteElevation, sFMiYa, 0), this.$border, this.$elevation), this.$interactionSource, D4KLUvX.dUI84(false, 0.0f, 0L, sFMiYa, 0, 7), this.$enabled, null, null, this.$onClick, 24, null);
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

    /* JADX WARN: Code duplicated, block: B:101:0x0120  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x0131  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:112:0x0142  */
    /* JADX WARN: Code duplicated, block: B:116:0x015a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0168  */
    /* JADX WARN: Code duplicated, block: B:129:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x018e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0193  */
    /* JADX WARN: Code duplicated, block: B:134:0x0196  */
    /* JADX WARN: Code duplicated, block: B:137:0x019f  */
    /* JADX WARN: Code duplicated, block: B:140:0x01af  */
    /* JADX WARN: Code duplicated, block: B:141:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01da  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:158:0x0240  */
    /* JADX WARN: Code duplicated, block: B:162:0x0258  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109  */
    /* JADX WARN: Code duplicated, block: B:96:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x0116  */
    public static final void aXYSYCVY(Function0 function0, androidx.compose.ui.JQAVH jqavh, boolean z10, H2DWl h2DWl, long j10, long j11, androidx.compose.foundation.JQAVH jqavh2, float f10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh3;
        int i13;
        boolean z11;
        int i14;
        int i15;
        H2DWl h2DWlEszJ2B0a;
        int i16;
        long jUYRSwDm;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        long jAXYSYCVY;
        androidx.compose.foundation.JQAVH jqavh4;
        float fQLLw0g;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2;
        androidx.compose.foundation.JQAVH jqavh5;
        boolean z12;
        float f11;
        long j12;
        androidx.compose.ui.JQAVH jqavh6;
        H2DWl h2DWl2;
        long j13;
        androidx.compose.foundation.JQAVH jqavh7;
        float f12;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy3;
        boolean z13;
        OTtpwH oTtpwHNyeBEo;
        int i25;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1560876237);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i26 = i11 & 2;
        if (i26 == 0) {
            if ((i10 & 48) == 0) {
                jqavh3 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        h2DWlEszJ2B0a = h2DWl;
                        if (sFMiYaMK94T.mTWLV(h2DWlEszJ2B0a)) {
                            i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i12 |= i16;
                    }
                    if ((i10 & 24576) == 0) {
                        if ((i11 & 16) == 0) {
                            jUYRSwDm = j10;
                            int i27 = sFMiYaMK94T.bsO5Vo(jUYRSwDm) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                            i12 |= i27;
                        } else {
                            jUYRSwDm = j10;
                        }
                        i12 |= i27;
                    } else {
                        jUYRSwDm = j10;
                    }
                    if ((196608 & i10) == 0) {
                        int i28 = i12;
                        if ((i11 & 32) == 0 || !sFMiYaMK94T.bsO5Vo(j11)) {
                            i25 = 65536;
                        } else {
                            i25 = 131072;
                        }
                        i17 = i28 | i25;
                    } else {
                        i17 = i12;
                    }
                    i18 = i11 & 64;
                    if (i18 != 0) {
                        i17 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(jqavh2)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i17 |= i19;
                    }
                    i20 = i11 & 128;
                    if (i20 != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (sFMiYaMK94T.oyaOvpOs(f10)) {
                                i21 = 8388608;
                            } else {
                                i21 = 4194304;
                            }
                            i17 |= i21;
                        }
                        i22 = i11 & 256;
                        if (i22 != 0) {
                            if ((i10 & 100663296) == 0) {
                                if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                                    i23 = 67108864;
                                } else {
                                    i23 = 33554432;
                                }
                                i17 |= i23;
                            }
                            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    if (sFMiYaMK94T.aNB31q(function2)) {
                                        i24 = 536870912;
                                    } else {
                                        i24 = 268435456;
                                    }
                                    i17 |= i24;
                                }
                                if ((i17 & 306783379) == 306783378 || !sFMiYaMK94T.aXYSYCVY()) {
                                    sFMiYaMK94T.fIz14cTt();
                                    if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                                        if (i26 != 0) {
                                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                        }
                                        if (i13 != 0) {
                                            z11 = true;
                                        }
                                        if (i15 != 0) {
                                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                        }
                                        if ((i11 & 16) != 0) {
                                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                            i17 &= -57345;
                                        }
                                        if ((i11 & 32) != 0) {
                                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                            i17 &= -458753;
                                        } else {
                                            jAXYSYCVY = j11;
                                        }
                                        if (i18 != 0) {
                                            jqavh4 = null;
                                        } else {
                                            jqavh4 = jqavh2;
                                        }
                                        if (i20 != 0) {
                                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                        } else {
                                            fQLLw0g = f10;
                                        }
                                        if (i22 != 0) {
                                            vVpVRy2 = null;
                                        } else {
                                            vVpVRy2 = vVpVRy;
                                        }
                                        jqavh5 = jqavh4;
                                        z12 = z11;
                                        f11 = fQLLw0g;
                                    } else {
                                        sFMiYaMK94T.qLLw0g();
                                        if ((i11 & 16) != 0) {
                                            i17 &= -57345;
                                        }
                                        if ((i11 & 32) != 0) {
                                            i17 &= -458753;
                                        }
                                        jAXYSYCVY = j11;
                                        jqavh5 = jqavh2;
                                        f11 = f10;
                                        vVpVRy2 = vVpVRy;
                                        z12 = z11;
                                    }
                                    H2DWl h2DWl3 = h2DWlEszJ2B0a;
                                    long j14 = jUYRSwDm;
                                    sFMiYaMK94T.egsKh();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                    }
                                    float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                    androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g2))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh8, h2DWl3, j14, fQLLw0g2, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                    j12 = jAXYSYCVY;
                                    jqavh6 = jqavh8;
                                    h2DWl2 = h2DWl3;
                                    j13 = j14;
                                    jqavh7 = jqavh5;
                                    f12 = f11;
                                    vVpVRy3 = vVpVRy2;
                                    z13 = z12;
                                } else {
                                    sFMiYaMK94T.qLLw0g();
                                    jqavh6 = jqavh3;
                                    z13 = z11;
                                    h2DWl2 = h2DWlEszJ2B0a;
                                    j13 = jUYRSwDm;
                                    j12 = j11;
                                    jqavh7 = jqavh2;
                                    f12 = f10;
                                    vVpVRy3 = vVpVRy;
                                }
                                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                                if (oTtpwHNyeBEo != null) {
                                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                                }
                            }
                            i17 |= 805306368;
                            if ((i17 & 306783379) == 306783378) {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl4 = h2DWlEszJ2B0a;
                                long j15 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g3))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh9, h2DWl4, j15, fQLLw0g3, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh9;
                                h2DWl2 = h2DWl4;
                                j13 = j15;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            } else {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl5 = h2DWlEszJ2B0a;
                                long j16 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g4 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g4))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh10, h2DWl5, j16, fQLLw0g4, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh10;
                                h2DWl2 = h2DWl5;
                                j13 = j16;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                            }
                        }
                        i17 |= 100663296;
                        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                if (sFMiYaMK94T.aNB31q(function2)) {
                                    i24 = 536870912;
                                } else {
                                    i24 = 268435456;
                                }
                                i17 |= i24;
                            }
                            if ((i17 & 306783379) == 306783378) {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl6 = h2DWlEszJ2B0a;
                                long j17 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g5 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g5))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11, h2DWl6, j17, fQLLw0g5, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh11;
                                h2DWl2 = h2DWl6;
                                j13 = j17;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            } else {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl7 = h2DWlEszJ2B0a;
                                long j18 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g6 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g6))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh12, h2DWl7, j18, fQLLw0g6, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh12;
                                h2DWl2 = h2DWl7;
                                j13 = j18;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                            }
                        }
                        i17 |= 805306368;
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl8 = h2DWlEszJ2B0a;
                            long j19 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g7 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g7))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh13, h2DWl8, j19, fQLLw0g7, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh13;
                            h2DWl2 = h2DWl8;
                            j13 = j19;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl9 = h2DWlEszJ2B0a;
                            long j110 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g8 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g8))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh14, h2DWl9, j110, fQLLw0g8, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh14;
                            h2DWl2 = h2DWl9;
                            j13 = j110;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 12582912;
                    i22 = i11 & 256;
                    if (i22 != 0) {
                        if ((i10 & 100663296) == 0) {
                            if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                                i23 = 67108864;
                            } else {
                                i23 = 33554432;
                            }
                            i17 |= i23;
                        }
                        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                if (sFMiYaMK94T.aNB31q(function2)) {
                                    i24 = 536870912;
                                } else {
                                    i24 = 268435456;
                                }
                                i17 |= i24;
                            }
                            if ((i17 & 306783379) == 306783378) {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl10 = h2DWlEszJ2B0a;
                                long j111 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g9 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g9))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh15, h2DWl10, j111, fQLLw0g9, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh15;
                                h2DWl2 = h2DWl10;
                                j13 = j111;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            } else {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl11 = h2DWlEszJ2B0a;
                                long j112 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g10 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g10))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh16, h2DWl11, j112, fQLLw0g10, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh16;
                                h2DWl2 = h2DWl11;
                                j13 = j112;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                            }
                        }
                        i17 |= 805306368;
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl12 = h2DWlEszJ2B0a;
                            long j113 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g11 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh17, h2DWl12, j113, fQLLw0g11, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh17;
                            h2DWl2 = h2DWl12;
                            j13 = j113;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl13 = h2DWlEszJ2B0a;
                            long j114 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g12 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh18 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g12))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh18, h2DWl13, j114, fQLLw0g12, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh18;
                            h2DWl2 = h2DWl13;
                            j13 = j114;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 100663296;
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl14 = h2DWlEszJ2B0a;
                            long j115 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g13 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh19 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g13))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh19, h2DWl14, j115, fQLLw0g13, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh19;
                            h2DWl2 = h2DWl14;
                            j13 = j115;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl15 = h2DWlEszJ2B0a;
                            long j116 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g14 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh110 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g14))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh110, h2DWl15, j116, fQLLw0g14, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh110;
                            h2DWl2 = h2DWl15;
                            j13 = j116;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl16 = h2DWlEszJ2B0a;
                        long j117 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g15 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g15))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111, h2DWl16, j117, fQLLw0g15, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111;
                        h2DWl2 = h2DWl16;
                        j13 = j117;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl17 = h2DWlEszJ2B0a;
                        long j118 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g16 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh112 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g16))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh112, h2DWl17, j118, fQLLw0g16, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh112;
                        h2DWl2 = h2DWl17;
                        j13 = j118;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i12 |= 3072;
                h2DWlEszJ2B0a = h2DWl;
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jUYRSwDm = j10;
                        if (sFMiYaMK94T.bsO5Vo(jUYRSwDm)) {
                        }
                        i12 |= i27;
                    } else {
                        jUYRSwDm = j10;
                    }
                    i12 |= i27;
                } else {
                    jUYRSwDm = j10;
                }
                if ((196608 & i10) == 0) {
                    int i29 = i12;
                    if ((i11 & 32) == 0) {
                        i25 = 65536;
                    } else {
                        i25 = 65536;
                    }
                    i17 = i29 | i25;
                } else {
                    i17 = i12;
                }
                i18 = i11 & 64;
                if (i18 != 0) {
                    i17 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i17 |= i19;
                }
                i20 = i11 & 128;
                if (i20 != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f10)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i17 |= i21;
                    }
                    i22 = i11 & 256;
                    if (i22 != 0) {
                        if ((i10 & 100663296) == 0) {
                            if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                                i23 = 67108864;
                            } else {
                                i23 = 33554432;
                            }
                            i17 |= i23;
                        }
                        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                if (sFMiYaMK94T.aNB31q(function2)) {
                                    i24 = 536870912;
                                } else {
                                    i24 = 268435456;
                                }
                                i17 |= i24;
                            }
                            if ((i17 & 306783379) == 306783378) {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl18 = h2DWlEszJ2B0a;
                                long j119 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g17 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh113 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g17))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh113, h2DWl18, j119, fQLLw0g17, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh113;
                                h2DWl2 = h2DWl18;
                                j13 = j119;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            } else {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl19 = h2DWlEszJ2B0a;
                                long j1110 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g18 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh114 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g18))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh114, h2DWl19, j1110, fQLLw0g18, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh114;
                                h2DWl2 = h2DWl19;
                                j13 = j1110;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                            }
                        }
                        i17 |= 805306368;
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl110 = h2DWlEszJ2B0a;
                            long j1111 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g19 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh115 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g19))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh115, h2DWl110, j1111, fQLLw0g19, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh115;
                            h2DWl2 = h2DWl110;
                            j13 = j1111;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl111 = h2DWlEszJ2B0a;
                            long j1112 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh116 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh116, h2DWl111, j1112, fQLLw0g110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh116;
                            h2DWl2 = h2DWl111;
                            j13 = j1112;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 100663296;
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl112 = h2DWlEszJ2B0a;
                            long j1113 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh117 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh117, h2DWl112, j1113, fQLLw0g111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh117;
                            h2DWl2 = h2DWl112;
                            j13 = j1113;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl113 = h2DWlEszJ2B0a;
                            long j1114 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh118 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh118, h2DWl113, j1114, fQLLw0g112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh118;
                            h2DWl2 = h2DWl113;
                            j13 = j1114;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl114 = h2DWlEszJ2B0a;
                        long j1115 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh119 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh119, h2DWl114, j1115, fQLLw0g113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh119;
                        h2DWl2 = h2DWl114;
                        j13 = j1115;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl115 = h2DWlEszJ2B0a;
                        long j1116 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1110 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1110, h2DWl115, j1116, fQLLw0g114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1110;
                        h2DWl2 = h2DWl115;
                        j13 = j1116;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 12582912;
                i22 = i11 & 256;
                if (i22 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i17 |= i23;
                    }
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl116 = h2DWlEszJ2B0a;
                            long j1117 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh1111 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111, h2DWl116, j1117, fQLLw0g115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh1111;
                            h2DWl2 = h2DWl116;
                            j13 = j1117;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl117 = h2DWlEszJ2B0a;
                            long j1118 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh1112 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1112, h2DWl117, j1118, fQLLw0g116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh1112;
                            h2DWl2 = h2DWl117;
                            j13 = j1118;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl118 = h2DWlEszJ2B0a;
                        long j1119 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1113 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1113, h2DWl118, j1119, fQLLw0g117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1113;
                        h2DWl2 = h2DWl118;
                        j13 = j1119;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl119 = h2DWlEszJ2B0a;
                        long j11110 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1114 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1114, h2DWl119, j11110, fQLLw0g118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1114;
                        h2DWl2 = h2DWl119;
                        j13 = j11110;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 100663296;
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl1110 = h2DWlEszJ2B0a;
                        long j11111 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1115 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1115, h2DWl1110, j11111, fQLLw0g119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1115;
                        h2DWl2 = h2DWl1110;
                        j13 = j11111;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl1111 = h2DWlEszJ2B0a;
                        long j11112 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g1110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1116 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1116, h2DWl1111, j11112, fQLLw0g1110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1116;
                        h2DWl2 = h2DWl1111;
                        j13 = j11112;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1112 = h2DWlEszJ2B0a;
                    long j11113 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1117 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1117, h2DWl1112, j11113, fQLLw0g1111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1117;
                    h2DWl2 = h2DWl1112;
                    j13 = j11113;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1113 = h2DWlEszJ2B0a;
                    long j11114 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1118 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1118, h2DWl1113, j11114, fQLLw0g1112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1118;
                    h2DWl2 = h2DWl1113;
                    j13 = j11114;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i12 |= 384;
            z11 = z10;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    h2DWlEszJ2B0a = h2DWl;
                    if (sFMiYaMK94T.mTWLV(h2DWlEszJ2B0a)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jUYRSwDm = j10;
                        if (sFMiYaMK94T.bsO5Vo(jUYRSwDm)) {
                        }
                        i12 |= i27;
                    } else {
                        jUYRSwDm = j10;
                    }
                    i12 |= i27;
                } else {
                    jUYRSwDm = j10;
                }
                if ((196608 & i10) == 0) {
                    int i210 = i12;
                    if ((i11 & 32) == 0) {
                        i25 = 65536;
                    } else {
                        i25 = 65536;
                    }
                    i17 = i210 | i25;
                } else {
                    i17 = i12;
                }
                i18 = i11 & 64;
                if (i18 != 0) {
                    i17 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i17 |= i19;
                }
                i20 = i11 & 128;
                if (i20 != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f10)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i17 |= i21;
                    }
                    i22 = i11 & 256;
                    if (i22 != 0) {
                        if ((i10 & 100663296) == 0) {
                            if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                                i23 = 67108864;
                            } else {
                                i23 = 33554432;
                            }
                            i17 |= i23;
                        }
                        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                if (sFMiYaMK94T.aNB31q(function2)) {
                                    i24 = 536870912;
                                } else {
                                    i24 = 268435456;
                                }
                                i17 |= i24;
                            }
                            if ((i17 & 306783379) == 306783378) {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl1114 = h2DWlEszJ2B0a;
                                long j11115 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g1113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh1119 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1119, h2DWl1114, j11115, fQLLw0g1113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh1119;
                                h2DWl2 = h2DWl1114;
                                j13 = j11115;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            } else {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl1115 = h2DWlEszJ2B0a;
                                long j11116 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g1114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh11110 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11110, h2DWl1115, j11116, fQLLw0g1114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh11110;
                                h2DWl2 = h2DWl1115;
                                j13 = j11116;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                            }
                        }
                        i17 |= 805306368;
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl1116 = h2DWlEszJ2B0a;
                            long j11117 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g1115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11111 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111, h2DWl1116, j11117, fQLLw0g1115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11111;
                            h2DWl2 = h2DWl1116;
                            j13 = j11117;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl1117 = h2DWlEszJ2B0a;
                            long j11118 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g1116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11112 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11112, h2DWl1117, j11118, fQLLw0g1116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11112;
                            h2DWl2 = h2DWl1117;
                            j13 = j11118;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 100663296;
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl1118 = h2DWlEszJ2B0a;
                            long j11119 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g1117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11113 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11113, h2DWl1118, j11119, fQLLw0g1117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11113;
                            h2DWl2 = h2DWl1118;
                            j13 = j11119;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl1119 = h2DWlEszJ2B0a;
                            long j111110 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g1118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11114 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11114, h2DWl1119, j111110, fQLLw0g1118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11114;
                            h2DWl2 = h2DWl1119;
                            j13 = j111110;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11110 = h2DWlEszJ2B0a;
                        long j111111 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g1119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh11115 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11115, h2DWl11110, j111111, fQLLw0g1119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh11115;
                        h2DWl2 = h2DWl11110;
                        j13 = j111111;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111 = h2DWlEszJ2B0a;
                        long j111112 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh11116 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11116, h2DWl11111, j111112, fQLLw0g11110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh11116;
                        h2DWl2 = h2DWl11111;
                        j13 = j111112;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 12582912;
                i22 = i11 & 256;
                if (i22 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i17 |= i23;
                    }
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl11112 = h2DWlEszJ2B0a;
                            long j111113 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g11111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11117 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11117, h2DWl11112, j111113, fQLLw0g11111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11117;
                            h2DWl2 = h2DWl11112;
                            j13 = j111113;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl11113 = h2DWlEszJ2B0a;
                            long j111114 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g11112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11118 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11118, h2DWl11113, j111114, fQLLw0g11112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11118;
                            h2DWl2 = h2DWl11113;
                            j13 = j111114;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11114 = h2DWlEszJ2B0a;
                        long j111115 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh11119 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11119, h2DWl11114, j111115, fQLLw0g11113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh11119;
                        h2DWl2 = h2DWl11114;
                        j13 = j111115;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11115 = h2DWlEszJ2B0a;
                        long j111116 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111110 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111110, h2DWl11115, j111116, fQLLw0g11114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111110;
                        h2DWl2 = h2DWl11115;
                        j13 = j111116;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 100663296;
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11116 = h2DWlEszJ2B0a;
                        long j111117 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111111 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111, h2DWl11116, j111117, fQLLw0g11115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111111;
                        h2DWl2 = h2DWl11116;
                        j13 = j111117;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11117 = h2DWlEszJ2B0a;
                        long j111118 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111112 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111112, h2DWl11117, j111118, fQLLw0g11116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111112;
                        h2DWl2 = h2DWl11117;
                        j13 = j111118;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl11118 = h2DWlEszJ2B0a;
                    long j111119 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g11117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh111113 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111113, h2DWl11118, j111119, fQLLw0g11117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh111113;
                    h2DWl2 = h2DWl11118;
                    j13 = j111119;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl11119 = h2DWlEszJ2B0a;
                    long j1111110 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g11118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh111114 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111114, h2DWl11119, j1111110, fQLLw0g11118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh111114;
                    h2DWl2 = h2DWl11119;
                    j13 = j1111110;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i12 |= 3072;
            h2DWlEszJ2B0a = h2DWl;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    jUYRSwDm = j10;
                    if (sFMiYaMK94T.bsO5Vo(jUYRSwDm)) {
                    }
                    i12 |= i27;
                } else {
                    jUYRSwDm = j10;
                }
                i12 |= i27;
            } else {
                jUYRSwDm = j10;
            }
            if ((196608 & i10) == 0) {
                int i211 = i12;
                if ((i11 & 32) == 0) {
                    i25 = 65536;
                } else {
                    i25 = 65536;
                }
                i17 = i211 | i25;
            } else {
                i17 = i12;
            }
            i18 = i11 & 64;
            if (i18 != 0) {
                i17 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i17 |= i19;
            }
            i20 = i11 & 128;
            if (i20 != 0) {
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f10)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i17 |= i21;
                }
                i22 = i11 & 256;
                if (i22 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i17 |= i23;
                    }
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl111110 = h2DWlEszJ2B0a;
                            long j1111111 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g11119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh111115 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111115, h2DWl111110, j1111111, fQLLw0g11119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh111115;
                            h2DWl2 = h2DWl111110;
                            j13 = j1111111;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl111111 = h2DWlEszJ2B0a;
                            long j1111112 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g111110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh111116 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111116, h2DWl111111, j1111112, fQLLw0g111110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh111116;
                            h2DWl2 = h2DWl111111;
                            j13 = j1111112;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111112 = h2DWlEszJ2B0a;
                        long j1111113 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111117 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111117, h2DWl111112, j1111113, fQLLw0g111111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111117;
                        h2DWl2 = h2DWl111112;
                        j13 = j1111113;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111113 = h2DWlEszJ2B0a;
                        long j1111114 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111118 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111118, h2DWl111113, j1111114, fQLLw0g111112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111118;
                        h2DWl2 = h2DWl111113;
                        j13 = j1111114;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 100663296;
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111114 = h2DWlEszJ2B0a;
                        long j1111115 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111119 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111119, h2DWl111114, j1111115, fQLLw0g111113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111119;
                        h2DWl2 = h2DWl111114;
                        j13 = j1111115;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111115 = h2DWlEszJ2B0a;
                        long j1111116 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1111110 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111110, h2DWl111115, j1111116, fQLLw0g111114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1111110;
                        h2DWl2 = h2DWl111115;
                        j13 = j1111116;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111116 = h2DWlEszJ2B0a;
                    long j1111117 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111, h2DWl111116, j1111117, fQLLw0g111115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111;
                    h2DWl2 = h2DWl111116;
                    j13 = j1111117;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111117 = h2DWlEszJ2B0a;
                    long j1111118 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111112 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111112, h2DWl111117, j1111118, fQLLw0g111116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111112;
                    h2DWl2 = h2DWl111117;
                    j13 = j1111118;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 12582912;
            i22 = i11 & 256;
            if (i22 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i17 |= i23;
                }
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111118 = h2DWlEszJ2B0a;
                        long j1111119 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1111113 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111113, h2DWl111118, j1111119, fQLLw0g111117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1111113;
                        h2DWl2 = h2DWl111118;
                        j13 = j1111119;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111119 = h2DWlEszJ2B0a;
                        long j11111110 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1111114 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111114, h2DWl111119, j11111110, fQLLw0g111118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1111114;
                        h2DWl2 = h2DWl111119;
                        j13 = j11111110;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111110 = h2DWlEszJ2B0a;
                    long j11111111 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111115 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111115, h2DWl1111110, j11111111, fQLLw0g111119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111115;
                    h2DWl2 = h2DWl1111110;
                    j13 = j11111111;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111111 = h2DWlEszJ2B0a;
                    long j11111112 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111116 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111116, h2DWl1111111, j11111112, fQLLw0g1111110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111116;
                    h2DWl2 = h2DWl1111111;
                    j13 = j11111112;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 100663296;
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i17 |= i24;
                }
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111112 = h2DWlEszJ2B0a;
                    long j11111113 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111117 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111117, h2DWl1111112, j11111113, fQLLw0g1111111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111117;
                    h2DWl2 = h2DWl1111112;
                    j13 = j11111113;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111113 = h2DWlEszJ2B0a;
                    long j11111114 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111118 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111118, h2DWl1111113, j11111114, fQLLw0g1111112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111118;
                    h2DWl2 = h2DWl1111113;
                    j13 = j11111114;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 805306368;
            if ((i17 & 306783379) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111114 = h2DWlEszJ2B0a;
                long j11111115 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g1111113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh1111119 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111119, h2DWl1111114, j11111115, fQLLw0g1111113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh1111119;
                h2DWl2 = h2DWl1111114;
                j13 = j11111115;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111115 = h2DWlEszJ2B0a;
                long j11111116 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g1111114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh11111110 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111110, h2DWl1111115, j11111116, fQLLw0g1111114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh11111110;
                h2DWl2 = h2DWl1111115;
                j13 = j11111116;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
            }
        }
        i12 |= 48;
        jqavh3 = jqavh;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    h2DWlEszJ2B0a = h2DWl;
                    if (sFMiYaMK94T.mTWLV(h2DWlEszJ2B0a)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jUYRSwDm = j10;
                        if (sFMiYaMK94T.bsO5Vo(jUYRSwDm)) {
                        }
                        i12 |= i27;
                    } else {
                        jUYRSwDm = j10;
                    }
                    i12 |= i27;
                } else {
                    jUYRSwDm = j10;
                }
                if ((196608 & i10) == 0) {
                    int i212 = i12;
                    if ((i11 & 32) == 0) {
                        i25 = 65536;
                    } else {
                        i25 = 65536;
                    }
                    i17 = i212 | i25;
                } else {
                    i17 = i12;
                }
                i18 = i11 & 64;
                if (i18 != 0) {
                    i17 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i17 |= i19;
                }
                i20 = i11 & 128;
                if (i20 != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f10)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i17 |= i21;
                    }
                    i22 = i11 & 256;
                    if (i22 != 0) {
                        if ((i10 & 100663296) == 0) {
                            if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                                i23 = 67108864;
                            } else {
                                i23 = 33554432;
                            }
                            i17 |= i23;
                        }
                        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                if (sFMiYaMK94T.aNB31q(function2)) {
                                    i24 = 536870912;
                                } else {
                                    i24 = 268435456;
                                }
                                i17 |= i24;
                            }
                            if ((i17 & 306783379) == 306783378) {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl1111116 = h2DWlEszJ2B0a;
                                long j11111117 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g1111115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh11111111 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111, h2DWl1111116, j11111117, fQLLw0g1111115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh11111111;
                                h2DWl2 = h2DWl1111116;
                                j13 = j11111117;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            } else {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i10 & 1) != 0) {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                } else {
                                    if (i26 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i15 != 0) {
                                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                        i17 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                        i17 &= -458753;
                                    } else {
                                        jAXYSYCVY = j11;
                                    }
                                    if (i18 != 0) {
                                        jqavh4 = null;
                                    } else {
                                        jqavh4 = jqavh2;
                                    }
                                    if (i20 != 0) {
                                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                    } else {
                                        fQLLw0g = f10;
                                    }
                                    if (i22 != 0) {
                                        vVpVRy2 = null;
                                    } else {
                                        vVpVRy2 = vVpVRy;
                                    }
                                    jqavh5 = jqavh4;
                                    z12 = z11;
                                    f11 = fQLLw0g;
                                }
                                H2DWl h2DWl1111117 = h2DWlEszJ2B0a;
                                long j11111118 = jUYRSwDm;
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                                }
                                float fQLLw0g1111116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                                androidx.compose.ui.JQAVH jqavh11111112 = jqavh3;
                                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111112, h2DWl1111117, j11111118, fQLLw0g1111116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                j12 = jAXYSYCVY;
                                jqavh6 = jqavh11111112;
                                h2DWl2 = h2DWl1111117;
                                j13 = j11111118;
                                jqavh7 = jqavh5;
                                f12 = f11;
                                vVpVRy3 = vVpVRy2;
                                z13 = z12;
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                            }
                        }
                        i17 |= 805306368;
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl1111118 = h2DWlEszJ2B0a;
                            long j11111119 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g1111117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11111113 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111113, h2DWl1111118, j11111119, fQLLw0g1111117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11111113;
                            h2DWl2 = h2DWl1111118;
                            j13 = j11111119;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl1111119 = h2DWlEszJ2B0a;
                            long j111111110 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g1111118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11111114 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111114, h2DWl1111119, j111111110, fQLLw0g1111118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11111114;
                            h2DWl2 = h2DWl1111119;
                            j13 = j111111110;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 100663296;
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl11111110 = h2DWlEszJ2B0a;
                            long j111111111 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g1111119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11111115 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111115, h2DWl11111110, j111111111, fQLLw0g1111119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11111115;
                            h2DWl2 = h2DWl11111110;
                            j13 = j111111111;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl11111111 = h2DWlEszJ2B0a;
                            long j111111112 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g11111110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11111116 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111116, h2DWl11111111, j111111112, fQLLw0g11111110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11111116;
                            h2DWl2 = h2DWl11111111;
                            j13 = j111111112;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111112 = h2DWlEszJ2B0a;
                        long j111111113 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh11111117 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111117, h2DWl11111112, j111111113, fQLLw0g11111111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh11111117;
                        h2DWl2 = h2DWl11111112;
                        j13 = j111111113;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111113 = h2DWlEszJ2B0a;
                        long j111111114 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh11111118 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111118, h2DWl11111113, j111111114, fQLLw0g11111112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh11111118;
                        h2DWl2 = h2DWl11111113;
                        j13 = j111111114;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 12582912;
                i22 = i11 & 256;
                if (i22 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i17 |= i23;
                    }
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl11111114 = h2DWlEszJ2B0a;
                            long j111111115 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g11111113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11111119 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111119, h2DWl11111114, j111111115, fQLLw0g11111113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11111119;
                            h2DWl2 = h2DWl11111114;
                            j13 = j111111115;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl11111115 = h2DWlEszJ2B0a;
                            long j111111116 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g11111114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh111111110 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111110, h2DWl11111115, j111111116, fQLLw0g11111114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh111111110;
                            h2DWl2 = h2DWl11111115;
                            j13 = j111111116;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111116 = h2DWlEszJ2B0a;
                        long j111111117 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111111111 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111, h2DWl11111116, j111111117, fQLLw0g11111115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111111111;
                        h2DWl2 = h2DWl11111116;
                        j13 = j111111117;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111117 = h2DWlEszJ2B0a;
                        long j111111118 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111111112 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111112, h2DWl11111117, j111111118, fQLLw0g11111116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111111112;
                        h2DWl2 = h2DWl11111117;
                        j13 = j111111118;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 100663296;
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111118 = h2DWlEszJ2B0a;
                        long j111111119 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111111113 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111113, h2DWl11111118, j111111119, fQLLw0g11111117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111111113;
                        h2DWl2 = h2DWl11111118;
                        j13 = j111111119;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111119 = h2DWlEszJ2B0a;
                        long j1111111110 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111111114 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111114, h2DWl11111119, j1111111110, fQLLw0g11111118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111111114;
                        h2DWl2 = h2DWl11111119;
                        j13 = j1111111110;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111110 = h2DWlEszJ2B0a;
                    long j1111111111 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g11111119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh111111115 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111115, h2DWl111111110, j1111111111, fQLLw0g11111119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh111111115;
                    h2DWl2 = h2DWl111111110;
                    j13 = j1111111111;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111111 = h2DWlEszJ2B0a;
                    long j1111111112 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111111110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh111111116 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111116, h2DWl111111111, j1111111112, fQLLw0g111111110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh111111116;
                    h2DWl2 = h2DWl111111111;
                    j13 = j1111111112;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i12 |= 3072;
            h2DWlEszJ2B0a = h2DWl;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    jUYRSwDm = j10;
                    if (sFMiYaMK94T.bsO5Vo(jUYRSwDm)) {
                    }
                    i12 |= i27;
                } else {
                    jUYRSwDm = j10;
                }
                i12 |= i27;
            } else {
                jUYRSwDm = j10;
            }
            if ((196608 & i10) == 0) {
                int i213 = i12;
                if ((i11 & 32) == 0) {
                    i25 = 65536;
                } else {
                    i25 = 65536;
                }
                i17 = i213 | i25;
            } else {
                i17 = i12;
            }
            i18 = i11 & 64;
            if (i18 != 0) {
                i17 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i17 |= i19;
            }
            i20 = i11 & 128;
            if (i20 != 0) {
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f10)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i17 |= i21;
                }
                i22 = i11 & 256;
                if (i22 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i17 |= i23;
                    }
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl111111112 = h2DWlEszJ2B0a;
                            long j1111111113 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g111111111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh111111117 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111117, h2DWl111111112, j1111111113, fQLLw0g111111111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh111111117;
                            h2DWl2 = h2DWl111111112;
                            j13 = j1111111113;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl111111113 = h2DWlEszJ2B0a;
                            long j1111111114 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g111111112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh111111118 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111118, h2DWl111111113, j1111111114, fQLLw0g111111112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh111111118;
                            h2DWl2 = h2DWl111111113;
                            j13 = j1111111114;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111111114 = h2DWlEszJ2B0a;
                        long j1111111115 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111111113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111111119 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111119, h2DWl111111114, j1111111115, fQLLw0g111111113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111111119;
                        h2DWl2 = h2DWl111111114;
                        j13 = j1111111115;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111111115 = h2DWlEszJ2B0a;
                        long j1111111116 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111111114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1111111110 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111110, h2DWl111111115, j1111111116, fQLLw0g111111114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1111111110;
                        h2DWl2 = h2DWl111111115;
                        j13 = j1111111116;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 100663296;
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111111116 = h2DWlEszJ2B0a;
                        long j1111111117 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111111115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1111111111 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111, h2DWl111111116, j1111111117, fQLLw0g111111115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1111111111;
                        h2DWl2 = h2DWl111111116;
                        j13 = j1111111117;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111111117 = h2DWlEszJ2B0a;
                        long j1111111118 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111111116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1111111112 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111112, h2DWl111111117, j1111111118, fQLLw0g111111116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1111111112;
                        h2DWl2 = h2DWl111111117;
                        j13 = j1111111118;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111118 = h2DWlEszJ2B0a;
                    long j1111111119 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111111117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111113 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111113, h2DWl111111118, j1111111119, fQLLw0g111111117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111113;
                    h2DWl2 = h2DWl111111118;
                    j13 = j1111111119;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111119 = h2DWlEszJ2B0a;
                    long j11111111110 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111111118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111114 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111114, h2DWl111111119, j11111111110, fQLLw0g111111118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111114;
                    h2DWl2 = h2DWl111111119;
                    j13 = j11111111110;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 12582912;
            i22 = i11 & 256;
            if (i22 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i17 |= i23;
                }
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl1111111110 = h2DWlEszJ2B0a;
                        long j11111111111 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111111119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1111111115 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111115, h2DWl1111111110, j11111111111, fQLLw0g111111119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1111111115;
                        h2DWl2 = h2DWl1111111110;
                        j13 = j11111111111;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl1111111111 = h2DWlEszJ2B0a;
                        long j11111111112 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g1111111110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1111111116 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111116, h2DWl1111111111, j11111111112, fQLLw0g1111111110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1111111116;
                        h2DWl2 = h2DWl1111111111;
                        j13 = j11111111112;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111111112 = h2DWlEszJ2B0a;
                    long j11111111113 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111111111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111117 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111117, h2DWl1111111112, j11111111113, fQLLw0g1111111111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111117;
                    h2DWl2 = h2DWl1111111112;
                    j13 = j11111111113;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111111113 = h2DWlEszJ2B0a;
                    long j11111111114 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111111112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111118 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111118, h2DWl1111111113, j11111111114, fQLLw0g1111111112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111118;
                    h2DWl2 = h2DWl1111111113;
                    j13 = j11111111114;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 100663296;
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i17 |= i24;
                }
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111111114 = h2DWlEszJ2B0a;
                    long j11111111115 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111111113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111119 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111119, h2DWl1111111114, j11111111115, fQLLw0g1111111113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111119;
                    h2DWl2 = h2DWl1111111114;
                    j13 = j11111111115;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111111115 = h2DWlEszJ2B0a;
                    long j11111111116 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111111114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh11111111110 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111110, h2DWl1111111115, j11111111116, fQLLw0g1111111114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh11111111110;
                    h2DWl2 = h2DWl1111111115;
                    j13 = j11111111116;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 805306368;
            if ((i17 & 306783379) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111111116 = h2DWlEszJ2B0a;
                long j11111111117 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g1111111115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh11111111111 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111111, h2DWl1111111116, j11111111117, fQLLw0g1111111115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh11111111111;
                h2DWl2 = h2DWl1111111116;
                j13 = j11111111117;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111111117 = h2DWlEszJ2B0a;
                long j11111111118 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g1111111116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh11111111112 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111112, h2DWl1111111117, j11111111118, fQLLw0g1111111116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh11111111112;
                h2DWl2 = h2DWl1111111117;
                j13 = j11111111118;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
            }
        }
        i12 |= 384;
        z11 = z10;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                h2DWlEszJ2B0a = h2DWl;
                if (sFMiYaMK94T.mTWLV(h2DWlEszJ2B0a)) {
                    i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i16;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    jUYRSwDm = j10;
                    if (sFMiYaMK94T.bsO5Vo(jUYRSwDm)) {
                    }
                    i12 |= i27;
                } else {
                    jUYRSwDm = j10;
                }
                i12 |= i27;
            } else {
                jUYRSwDm = j10;
            }
            if ((196608 & i10) == 0) {
                int i214 = i12;
                if ((i11 & 32) == 0) {
                    i25 = 65536;
                } else {
                    i25 = 65536;
                }
                i17 = i214 | i25;
            } else {
                i17 = i12;
            }
            i18 = i11 & 64;
            if (i18 != 0) {
                i17 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i17 |= i19;
            }
            i20 = i11 & 128;
            if (i20 != 0) {
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f10)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i17 |= i21;
                }
                i22 = i11 & 256;
                if (i22 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i17 |= i23;
                    }
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i17 |= i24;
                        }
                        if ((i17 & 306783379) == 306783378) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl1111111118 = h2DWlEszJ2B0a;
                            long j11111111119 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g1111111117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11111111113 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111113, h2DWl1111111118, j11111111119, fQLLw0g1111111117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11111111113;
                            h2DWl2 = h2DWl1111111118;
                            j13 = j11111111119;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0) {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            } else {
                                if (i26 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                                }
                                if ((i11 & 16) != 0) {
                                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                    i17 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                    i17 &= -458753;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if (i18 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i20 != 0) {
                                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                } else {
                                    fQLLw0g = f10;
                                }
                                if (i22 != 0) {
                                    vVpVRy2 = null;
                                } else {
                                    vVpVRy2 = vVpVRy;
                                }
                                jqavh5 = jqavh4;
                                z12 = z11;
                                f11 = fQLLw0g;
                            }
                            H2DWl h2DWl1111111119 = h2DWlEszJ2B0a;
                            long j111111111110 = jUYRSwDm;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                            }
                            float fQLLw0g1111111118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                            androidx.compose.ui.JQAVH jqavh11111111114 = jqavh3;
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111114, h2DWl1111111119, j111111111110, fQLLw0g1111111118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j12 = jAXYSYCVY;
                            jqavh6 = jqavh11111111114;
                            h2DWl2 = h2DWl1111111119;
                            j13 = j111111111110;
                            jqavh7 = jqavh5;
                            f12 = f11;
                            vVpVRy3 = vVpVRy2;
                            z13 = z12;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111111110 = h2DWlEszJ2B0a;
                        long j111111111111 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g1111111119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh11111111115 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111115, h2DWl11111111110, j111111111111, fQLLw0g1111111119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh11111111115;
                        h2DWl2 = h2DWl11111111110;
                        j13 = j111111111111;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111111111 = h2DWlEszJ2B0a;
                        long j111111111112 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111111110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh11111111116 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111116, h2DWl11111111111, j111111111112, fQLLw0g11111111110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh11111111116;
                        h2DWl2 = h2DWl11111111111;
                        j13 = j111111111112;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 100663296;
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111111112 = h2DWlEszJ2B0a;
                        long j111111111113 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111111111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh11111111117 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111117, h2DWl11111111112, j111111111113, fQLLw0g11111111111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh11111111117;
                        h2DWl2 = h2DWl11111111112;
                        j13 = j111111111113;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111111113 = h2DWlEszJ2B0a;
                        long j111111111114 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111111112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh11111111118 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111118, h2DWl11111111113, j111111111114, fQLLw0g11111111112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh11111111118;
                        h2DWl2 = h2DWl11111111113;
                        j13 = j111111111114;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl11111111114 = h2DWlEszJ2B0a;
                    long j111111111115 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g11111111113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh11111111119 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111119, h2DWl11111111114, j111111111115, fQLLw0g11111111113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh11111111119;
                    h2DWl2 = h2DWl11111111114;
                    j13 = j111111111115;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl11111111115 = h2DWlEszJ2B0a;
                    long j111111111116 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g11111111114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh111111111110 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111110, h2DWl11111111115, j111111111116, fQLLw0g11111111114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh111111111110;
                    h2DWl2 = h2DWl11111111115;
                    j13 = j111111111116;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 12582912;
            i22 = i11 & 256;
            if (i22 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i17 |= i23;
                }
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111111116 = h2DWlEszJ2B0a;
                        long j111111111117 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111111115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111111111111 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111111, h2DWl11111111116, j111111111117, fQLLw0g11111111115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111111111111;
                        h2DWl2 = h2DWl11111111116;
                        j13 = j111111111117;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl11111111117 = h2DWlEszJ2B0a;
                        long j111111111118 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g11111111116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111111111112 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111112, h2DWl11111111117, j111111111118, fQLLw0g11111111116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111111111112;
                        h2DWl2 = h2DWl11111111117;
                        j13 = j111111111118;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl11111111118 = h2DWlEszJ2B0a;
                    long j111111111119 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g11111111117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh111111111113 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111113, h2DWl11111111118, j111111111119, fQLLw0g11111111117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh111111111113;
                    h2DWl2 = h2DWl11111111118;
                    j13 = j111111111119;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl11111111119 = h2DWlEszJ2B0a;
                    long j1111111111110 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g11111111118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh111111111114 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111114, h2DWl11111111119, j1111111111110, fQLLw0g11111111118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh111111111114;
                    h2DWl2 = h2DWl11111111119;
                    j13 = j1111111111110;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 100663296;
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i17 |= i24;
                }
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111111110 = h2DWlEszJ2B0a;
                    long j1111111111111 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g11111111119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh111111111115 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11111111119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111115, h2DWl111111111110, j1111111111111, fQLLw0g11111111119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh111111111115;
                    h2DWl2 = h2DWl111111111110;
                    j13 = j1111111111111;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111111111 = h2DWlEszJ2B0a;
                    long j1111111111112 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111111111110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh111111111116 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111116, h2DWl111111111111, j1111111111112, fQLLw0g111111111110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh111111111116;
                    h2DWl2 = h2DWl111111111111;
                    j13 = j1111111111112;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 805306368;
            if ((i17 & 306783379) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl111111111112 = h2DWlEszJ2B0a;
                long j1111111111113 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g111111111111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh111111111117 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111117, h2DWl111111111112, j1111111111113, fQLLw0g111111111111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh111111111117;
                h2DWl2 = h2DWl111111111112;
                j13 = j1111111111113;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl111111111113 = h2DWlEszJ2B0a;
                long j1111111111114 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g111111111112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh111111111118 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111118, h2DWl111111111113, j1111111111114, fQLLw0g111111111112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh111111111118;
                h2DWl2 = h2DWl111111111113;
                j13 = j1111111111114;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
            }
        }
        i12 |= 3072;
        h2DWlEszJ2B0a = h2DWl;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                jUYRSwDm = j10;
                if (sFMiYaMK94T.bsO5Vo(jUYRSwDm)) {
                }
                i12 |= i27;
            } else {
                jUYRSwDm = j10;
            }
            i12 |= i27;
        } else {
            jUYRSwDm = j10;
        }
        if ((196608 & i10) == 0) {
            int i215 = i12;
            if ((i11 & 32) == 0) {
                i25 = 65536;
            } else {
                i25 = 65536;
            }
            i17 = i215 | i25;
        } else {
            i17 = i12;
        }
        i18 = i11 & 64;
        if (i18 != 0) {
            i17 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (sFMiYaMK94T.mTWLV(jqavh2)) {
                i19 = 1048576;
            } else {
                i19 = 524288;
            }
            i17 |= i19;
        }
        i20 = i11 & 128;
        if (i20 != 0) {
            if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f10)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i17 |= i21;
            }
            i22 = i11 & 256;
            if (i22 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i17 |= i23;
                }
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i17 |= i24;
                    }
                    if ((i17 & 306783379) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111111111114 = h2DWlEszJ2B0a;
                        long j1111111111115 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111111111113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh111111111119 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh111111111119, h2DWl111111111114, j1111111111115, fQLLw0g111111111113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh111111111119;
                        h2DWl2 = h2DWl111111111114;
                        j13 = j1111111111115;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                                i17 &= -458753;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if (i18 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i20 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f10;
                            }
                            if (i22 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy;
                            }
                            jqavh5 = jqavh4;
                            z12 = z11;
                            f11 = fQLLw0g;
                        }
                        H2DWl h2DWl111111111115 = h2DWlEszJ2B0a;
                        long j1111111111116 = jUYRSwDm;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        float fQLLw0g111111111114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                        androidx.compose.ui.JQAVH jqavh1111111111110 = jqavh3;
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111110, h2DWl111111111115, j1111111111116, fQLLw0g111111111114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j12 = jAXYSYCVY;
                        jqavh6 = jqavh1111111111110;
                        h2DWl2 = h2DWl111111111115;
                        j13 = j1111111111116;
                        jqavh7 = jqavh5;
                        f12 = f11;
                        vVpVRy3 = vVpVRy2;
                        z13 = z12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111111116 = h2DWlEszJ2B0a;
                    long j1111111111117 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111111111115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111111111 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111111, h2DWl111111111116, j1111111111117, fQLLw0g111111111115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111111111;
                    h2DWl2 = h2DWl111111111116;
                    j13 = j1111111111117;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111111117 = h2DWlEszJ2B0a;
                    long j1111111111118 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111111111116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111111112 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111112, h2DWl111111111117, j1111111111118, fQLLw0g111111111116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111111112;
                    h2DWl2 = h2DWl111111111117;
                    j13 = j1111111111118;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 100663296;
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i17 |= i24;
                }
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111111118 = h2DWlEszJ2B0a;
                    long j1111111111119 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111111111117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111111113 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111113, h2DWl111111111118, j1111111111119, fQLLw0g111111111117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111111113;
                    h2DWl2 = h2DWl111111111118;
                    j13 = j1111111111119;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl111111111119 = h2DWlEszJ2B0a;
                    long j11111111111110 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g111111111118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111111114 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111114, h2DWl111111111119, j11111111111110, fQLLw0g111111111118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111111114;
                    h2DWl2 = h2DWl111111111119;
                    j13 = j11111111111110;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 805306368;
            if ((i17 & 306783379) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111111111110 = h2DWlEszJ2B0a;
                long j11111111111111 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g111111111119 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh1111111111115 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g111111111119))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111115, h2DWl1111111111110, j11111111111111, fQLLw0g111111111119, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh1111111111115;
                h2DWl2 = h2DWl1111111111110;
                j13 = j11111111111111;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111111111111 = h2DWlEszJ2B0a;
                long j11111111111112 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g1111111111110 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh1111111111116 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111110))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111116, h2DWl1111111111111, j11111111111112, fQLLw0g1111111111110, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh1111111111116;
                h2DWl2 = h2DWl1111111111111;
                j13 = j11111111111112;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
            }
        }
        i17 |= 12582912;
        i22 = i11 & 256;
        if (i22 != 0) {
            if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i17 |= i23;
            }
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i17 |= i24;
                }
                if ((i17 & 306783379) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111111111112 = h2DWlEszJ2B0a;
                    long j11111111111113 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111111111111 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111111117 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111111))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111117, h2DWl1111111111112, j11111111111113, fQLLw0g1111111111111, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111111117;
                    h2DWl2 = h2DWl1111111111112;
                    j13 = j11111111111113;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i15 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            i17 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                            i17 &= -458753;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if (i18 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i20 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f10;
                        }
                        if (i22 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy;
                        }
                        jqavh5 = jqavh4;
                        z12 = z11;
                        f11 = fQLLw0g;
                    }
                    H2DWl h2DWl1111111111113 = h2DWlEszJ2B0a;
                    long j11111111111114 = jUYRSwDm;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    float fQLLw0g1111111111112 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                    androidx.compose.ui.JQAVH jqavh1111111111118 = jqavh3;
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111112))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111118, h2DWl1111111111113, j11111111111114, fQLLw0g1111111111112, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = jAXYSYCVY;
                    jqavh6 = jqavh1111111111118;
                    h2DWl2 = h2DWl1111111111113;
                    j13 = j11111111111114;
                    jqavh7 = jqavh5;
                    f12 = f11;
                    vVpVRy3 = vVpVRy2;
                    z13 = z12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
                }
            }
            i17 |= 805306368;
            if ((i17 & 306783379) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111111111114 = h2DWlEszJ2B0a;
                long j11111111111115 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g1111111111113 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh1111111111119 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111113))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh1111111111119, h2DWl1111111111114, j11111111111115, fQLLw0g1111111111113, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh1111111111119;
                h2DWl2 = h2DWl1111111111114;
                j13 = j11111111111115;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111111111115 = h2DWlEszJ2B0a;
                long j11111111111116 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g1111111111114 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh11111111111110 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111114))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111111110, h2DWl1111111111115, j11111111111116, fQLLw0g1111111111114, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh11111111111110;
                h2DWl2 = h2DWl1111111111115;
                j13 = j11111111111116;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
            }
        }
        i17 |= 100663296;
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i17 |= i24;
            }
            if ((i17 & 306783379) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111111111116 = h2DWlEszJ2B0a;
                long j11111111111117 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g1111111111115 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh11111111111111 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111115))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111111111, h2DWl1111111111116, j11111111111117, fQLLw0g1111111111115, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh11111111111111;
                h2DWl2 = h2DWl1111111111116;
                j13 = j11111111111117;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (i15 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        i17 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                        i17 &= -458753;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if (i18 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i20 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f10;
                    }
                    if (i22 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy;
                    }
                    jqavh5 = jqavh4;
                    z12 = z11;
                    f11 = fQLLw0g;
                }
                H2DWl h2DWl1111111111117 = h2DWlEszJ2B0a;
                long j11111111111118 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                float fQLLw0g1111111111116 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
                androidx.compose.ui.JQAVH jqavh11111111111112 = jqavh3;
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111116))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111111112, h2DWl1111111111117, j11111111111118, fQLLw0g1111111111116, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = jAXYSYCVY;
                jqavh6 = jqavh11111111111112;
                h2DWl2 = h2DWl1111111111117;
                j13 = j11111111111118;
                jqavh7 = jqavh5;
                f12 = f11;
                vVpVRy3 = vVpVRy2;
                z13 = z12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
            }
        }
        i17 |= 805306368;
        if ((i17 & 306783379) == 306783378) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if (i15 != 0) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if ((i11 & 16) != 0) {
                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    i17 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                    i17 &= -458753;
                } else {
                    jAXYSYCVY = j11;
                }
                if (i18 != 0) {
                    jqavh4 = null;
                } else {
                    jqavh4 = jqavh2;
                }
                if (i20 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g = f10;
                }
                if (i22 != 0) {
                    vVpVRy2 = null;
                } else {
                    vVpVRy2 = vVpVRy;
                }
                jqavh5 = jqavh4;
                z12 = z11;
                f11 = fQLLw0g;
            } else {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if (i15 != 0) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if ((i11 & 16) != 0) {
                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    i17 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                    i17 &= -458753;
                } else {
                    jAXYSYCVY = j11;
                }
                if (i18 != 0) {
                    jqavh4 = null;
                } else {
                    jqavh4 = jqavh2;
                }
                if (i20 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g = f10;
                }
                if (i22 != 0) {
                    vVpVRy2 = null;
                } else {
                    vVpVRy2 = vVpVRy;
                }
                jqavh5 = jqavh4;
                z12 = z11;
                f11 = fQLLw0g;
            }
            H2DWl h2DWl1111111111118 = h2DWlEszJ2B0a;
            long j11111111111119 = jUYRSwDm;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
            }
            float fQLLw0g1111111111117 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
            androidx.compose.ui.JQAVH jqavh11111111111113 = jqavh3;
            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111117))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111111113, h2DWl1111111111118, j11111111111119, fQLLw0g1111111111117, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j12 = jAXYSYCVY;
            jqavh6 = jqavh11111111111113;
            h2DWl2 = h2DWl1111111111118;
            j13 = j11111111111119;
            jqavh7 = jqavh5;
            f12 = f11;
            vVpVRy3 = vVpVRy2;
            z13 = z12;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if (i15 != 0) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if ((i11 & 16) != 0) {
                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    i17 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                    i17 &= -458753;
                } else {
                    jAXYSYCVY = j11;
                }
                if (i18 != 0) {
                    jqavh4 = null;
                } else {
                    jqavh4 = jqavh2;
                }
                if (i20 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g = f10;
                }
                if (i22 != 0) {
                    vVpVRy2 = null;
                } else {
                    vVpVRy2 = vVpVRy;
                }
                jqavh5 = jqavh4;
                z12 = z11;
                f11 = fQLLw0g;
            } else {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if (i15 != 0) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if ((i11 & 16) != 0) {
                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    i17 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i17 >> 12) & 14);
                    i17 &= -458753;
                } else {
                    jAXYSYCVY = j11;
                }
                if (i18 != 0) {
                    jqavh4 = null;
                } else {
                    jqavh4 = jqavh2;
                }
                if (i20 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g = f10;
                }
                if (i22 != 0) {
                    vVpVRy2 = null;
                } else {
                    vVpVRy2 = vVpVRy;
                }
                jqavh5 = jqavh4;
                z12 = z11;
                f11 = fQLLw0g;
            }
            H2DWl h2DWl1111111111119 = h2DWlEszJ2B0a;
            long j111111111111110 = jUYRSwDm;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1560876237, i17, -1, "androidx.compose.material.Surface (Surface.kt:218)");
            }
            float fQLLw0g1111111111118 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + f11);
            androidx.compose.ui.JQAVH jqavh11111111111114 = jqavh3;
            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(jAXYSYCVY)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g1111111111118))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2031491085, true, new RFQ3AA8(jqavh11111111111114, h2DWl1111111111119, j111111111111110, fQLLw0g1111111111118, jqavh5, f11, vVpVRy2, z12, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j12 = jAXYSYCVY;
            jqavh6 = jqavh11111111111114;
            h2DWl2 = h2DWl1111111111119;
            j13 = j111111111111110;
            jqavh7 = jqavh5;
            f12 = f11;
            vVpVRy3 = vVpVRy2;
            z13 = z12;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function0, jqavh6, z13, h2DWl2, j13, j12, jqavh7, f12, vVpVRy3, function2, i10, i11));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:107:0x0137  */
    /* JADX WARN: Code duplicated, block: B:109:0x0144  */
    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:112:0x0159  */
    /* JADX WARN: Code duplicated, block: B:115:0x0165  */
    /* JADX WARN: Code duplicated, block: B:118:0x01be  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0116  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, long j11, androidx.compose.foundation.JQAVH jqavh2, float f10, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        androidx.compose.ui.JQAVH jqavh3;
        int i12;
        H2DWl h2DWlEszJ2B0a;
        long jUYRSwDm;
        long j12;
        int i13;
        androidx.compose.foundation.JQAVH jqavh4;
        int i14;
        int i15;
        float f11;
        int i16;
        int i17;
        androidx.compose.ui.JQAVH jqavh5;
        androidx.compose.ui.JQAVH jqavh6;
        float fQLLw0g;
        H2DWl h2DWl2;
        long j13;
        androidx.compose.foundation.JQAVH jqavh7;
        H2DWl h2DWl3;
        long j14;
        androidx.compose.foundation.JQAVH jqavh8;
        float f12;
        long j15;
        OTtpwH oTtpwHNyeBEo;
        int i18;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1412203386);
        int i19 = i11 & 1;
        if (i19 != 0) {
            i12 = i10 | 6;
            jqavh3 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh3 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh3) ? 4 : 2) | i10;
        } else {
            jqavh3 = jqavh;
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                h2DWlEszJ2B0a = h2DWl;
                i12 |= sFMiYaMK94T.mTWLV(h2DWlEszJ2B0a) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                if ((i11 & 4) == 0) {
                    jUYRSwDm = j10;
                    int i21 = sFMiYaMK94T.bsO5Vo(jUYRSwDm) ? 256 : 128;
                    i12 |= i21;
                } else {
                    jUYRSwDm = j10;
                }
                i12 |= i21;
            } else {
                jUYRSwDm = j10;
            }
            if ((i10 & 3072) == 0) {
                j12 = j11;
                if ((i11 & 8) == 0 || !sFMiYaMK94T.bsO5Vo(j12)) {
                    i18 = RedirectTrail.MAX_SERIALIZED_LEN;
                } else {
                    i18 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                }
                i12 |= i18;
            } else {
                j12 = j11;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    jqavh4 = jqavh2;
                    if (sFMiYaMK94T.mTWLV(jqavh4)) {
                        i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i14 = 8192;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    if ((196608 & i10) == 0) {
                        f11 = f10;
                        if (sFMiYaMK94T.oyaOvpOs(f11)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i12 |= i17;
                    }
                    if ((i12 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                            if (i19 != 0) {
                                jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh5 = jqavh3;
                            }
                            if (i20 != 0) {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                                jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                            }
                            if ((i11 & 8) != 0) {
                                long jAXYSYCVY = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                                i12 &= -7169;
                                j12 = jAXYSYCVY;
                            }
                            if (i13 != 0) {
                                jqavh4 = null;
                            }
                            if (i15 != 0) {
                                jqavh6 = jqavh5;
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                                h2DWl2 = h2DWlEszJ2B0a;
                                j13 = jUYRSwDm;
                                jqavh7 = jqavh4;
                            } else {
                                jqavh6 = jqavh5;
                            }
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                            }
                            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g2))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g2, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            h2DWl3 = h2DWl2;
                            j14 = j13;
                            jqavh8 = jqavh7;
                            f12 = fQLLw0g;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            jqavh6 = jqavh3;
                        }
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                        }
                        float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                        androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g3))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g3, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        h2DWl3 = h2DWl2;
                        j14 = j13;
                        jqavh8 = jqavh7;
                        f12 = fQLLw0g;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        jqavh6 = jqavh3;
                        h2DWl3 = h2DWlEszJ2B0a;
                        j14 = jUYRSwDm;
                        jqavh8 = jqavh4;
                        f12 = f11;
                    }
                    j15 = j12;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh6, h2DWl3, j14, j15, jqavh8, f12, function2, i10, i11));
                    }
                }
                i12 |= 196608;
                f11 = f10;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                }
                if ((i12 & 599187) == 599186) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY2 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY2;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY3 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY3;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                    }
                    float fQLLw0g4 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g4))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g4, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    h2DWl3 = h2DWl2;
                    j14 = j13;
                    jqavh8 = jqavh7;
                    f12 = fQLLw0g;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY4 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY4;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY5 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY5;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                    }
                    float fQLLw0g5 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g5))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g5, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    h2DWl3 = h2DWl2;
                    j14 = j13;
                    jqavh8 = jqavh7;
                    f12 = fQLLw0g;
                }
                j15 = j12;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh6, h2DWl3, j14, j15, jqavh8, f12, function2, i10, i11));
                }
            }
            i12 |= 24576;
            jqavh4 = jqavh2;
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                }
                if ((i12 & 599187) == 599186) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY6 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY6;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY7 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY7;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                    }
                    float fQLLw0g6 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g6))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g6, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    h2DWl3 = h2DWl2;
                    j14 = j13;
                    jqavh8 = jqavh7;
                    f12 = fQLLw0g;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY8 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY8;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY9 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY9;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                    }
                    float fQLLw0g7 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g7))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g7, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    h2DWl3 = h2DWl2;
                    j14 = j13;
                    jqavh8 = jqavh7;
                    f12 = fQLLw0g;
                }
                j15 = j12;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh6, h2DWl3, j14, j15, jqavh8, f12, function2, i10, i11));
                }
            }
            i12 |= 196608;
            f11 = f10;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            }
            if ((i12 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY10 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY10;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY11 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY11;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                float fQLLw0g8 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g8))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g8, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                h2DWl3 = h2DWl2;
                j14 = j13;
                jqavh8 = jqavh7;
                f12 = fQLLw0g;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY12 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY12;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY13 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY13;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                float fQLLw0g9 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g9))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g9, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                h2DWl3 = h2DWl2;
                j14 = j13;
                jqavh8 = jqavh7;
                f12 = fQLLw0g;
            }
            j15 = j12;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh6, h2DWl3, j14, j15, jqavh8, f12, function2, i10, i11));
            }
        }
        i12 |= 48;
        h2DWlEszJ2B0a = h2DWl;
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                jUYRSwDm = j10;
                if (sFMiYaMK94T.bsO5Vo(jUYRSwDm)) {
                }
                i12 |= i21;
            } else {
                jUYRSwDm = j10;
            }
            i12 |= i21;
        } else {
            jUYRSwDm = j10;
        }
        if ((i10 & 3072) == 0) {
            j12 = j11;
            if ((i11 & 8) == 0) {
                i18 = RedirectTrail.MAX_SERIALIZED_LEN;
            } else {
                i18 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i18;
        } else {
            j12 = j11;
        }
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                jqavh4 = jqavh2;
                if (sFMiYaMK94T.mTWLV(jqavh4)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                }
                if ((i12 & 599187) == 599186) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY14 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY14;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY15 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY15;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                    }
                    float fQLLw0g10 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g10))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g10, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    h2DWl3 = h2DWl2;
                    j14 = j13;
                    jqavh8 = jqavh7;
                    f12 = fQLLw0g;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY16 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY16;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh5 = jqavh3;
                        }
                        if (i20 != 0) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                        }
                        if ((i11 & 8) != 0) {
                            long jAXYSYCVY17 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jAXYSYCVY17;
                        }
                        if (i13 != 0) {
                            jqavh4 = null;
                        }
                        if (i15 != 0) {
                            jqavh6 = jqavh5;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                        } else {
                            jqavh6 = jqavh5;
                            h2DWl2 = h2DWlEszJ2B0a;
                            j13 = jUYRSwDm;
                            jqavh7 = jqavh4;
                            fQLLw0g = f11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                    }
                    float fQLLw0g11 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                    androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g11))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g11, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    h2DWl3 = h2DWl2;
                    j14 = j13;
                    jqavh8 = jqavh7;
                    f12 = fQLLw0g;
                }
                j15 = j12;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh6, h2DWl3, j14, j15, jqavh8, f12, function2, i10, i11));
                }
            }
            i12 |= 196608;
            f11 = f10;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            }
            if ((i12 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY18 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY18;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY19 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY19;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                float fQLLw0g12 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g12))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g12, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                h2DWl3 = h2DWl2;
                j14 = j13;
                jqavh8 = jqavh7;
                f12 = fQLLw0g;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY110 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY110;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY111 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY111;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                float fQLLw0g13 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g13))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g13, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                h2DWl3 = h2DWl2;
                j14 = j13;
                jqavh8 = jqavh7;
                f12 = fQLLw0g;
            }
            j15 = j12;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh6, h2DWl3, j14, j15, jqavh8, f12, function2, i10, i11));
            }
        }
        i12 |= 24576;
        jqavh4 = jqavh2;
        i15 = i11 & 32;
        if (i15 != 0) {
            if ((196608 & i10) == 0) {
                f11 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            }
            if ((i12 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY112 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY112;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY113 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY113;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                float fQLLw0g14 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g14))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g14, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                h2DWl3 = h2DWl2;
                j14 = j13;
                jqavh8 = jqavh7;
                f12 = fQLLw0g;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY114 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY114;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh5 = jqavh3;
                    }
                    if (i20 != 0) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                    }
                    if ((i11 & 8) != 0) {
                        long jAXYSYCVY115 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                        i12 &= -7169;
                        j12 = jAXYSYCVY115;
                    }
                    if (i13 != 0) {
                        jqavh4 = null;
                    }
                    if (i15 != 0) {
                        jqavh6 = jqavh5;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                    } else {
                        jqavh6 = jqavh5;
                        h2DWl2 = h2DWlEszJ2B0a;
                        j13 = jUYRSwDm;
                        jqavh7 = jqavh4;
                        fQLLw0g = f11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                float fQLLw0g15 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
                androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g15))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g15, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                h2DWl3 = h2DWl2;
                j14 = j13;
                jqavh8 = jqavh7;
                f12 = fQLLw0g;
            }
            j15 = j12;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh6, h2DWl3, j14, j15, jqavh8, f12, function2, i10, i11));
            }
        }
        i12 |= 196608;
        f11 = f10;
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(function2)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i12 |= i17;
        }
        if ((i12 & 599187) == 599186) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh5 = jqavh3;
                }
                if (i20 != 0) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                }
                if ((i11 & 8) != 0) {
                    long jAXYSYCVY116 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                    i12 &= -7169;
                    j12 = jAXYSYCVY116;
                }
                if (i13 != 0) {
                    jqavh4 = null;
                }
                if (i15 != 0) {
                    jqavh6 = jqavh5;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    h2DWl2 = h2DWlEszJ2B0a;
                    j13 = jUYRSwDm;
                    jqavh7 = jqavh4;
                } else {
                    jqavh6 = jqavh5;
                    h2DWl2 = h2DWlEszJ2B0a;
                    j13 = jUYRSwDm;
                    jqavh7 = jqavh4;
                    fQLLw0g = f11;
                }
            } else {
                if (i19 != 0) {
                    jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh5 = jqavh3;
                }
                if (i20 != 0) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                }
                if ((i11 & 8) != 0) {
                    long jAXYSYCVY117 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                    i12 &= -7169;
                    j12 = jAXYSYCVY117;
                }
                if (i13 != 0) {
                    jqavh4 = null;
                }
                if (i15 != 0) {
                    jqavh6 = jqavh5;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    h2DWl2 = h2DWlEszJ2B0a;
                    j13 = jUYRSwDm;
                    jqavh7 = jqavh4;
                } else {
                    jqavh6 = jqavh5;
                    h2DWl2 = h2DWlEszJ2B0a;
                    j13 = jUYRSwDm;
                    jqavh7 = jqavh4;
                    fQLLw0g = f11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
            }
            float fQLLw0g16 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g16))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g16, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            h2DWl3 = h2DWl2;
            j14 = j13;
            jqavh8 = jqavh7;
            f12 = fQLLw0g;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh5 = jqavh3;
                }
                if (i20 != 0) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                }
                if ((i11 & 8) != 0) {
                    long jAXYSYCVY118 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                    i12 &= -7169;
                    j12 = jAXYSYCVY118;
                }
                if (i13 != 0) {
                    jqavh4 = null;
                }
                if (i15 != 0) {
                    jqavh6 = jqavh5;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    h2DWl2 = h2DWlEszJ2B0a;
                    j13 = jUYRSwDm;
                    jqavh7 = jqavh4;
                } else {
                    jqavh6 = jqavh5;
                    h2DWl2 = h2DWlEszJ2B0a;
                    j13 = jUYRSwDm;
                    jqavh7 = jqavh4;
                    fQLLw0g = f11;
                }
            } else {
                if (i19 != 0) {
                    jqavh5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh5 = jqavh3;
                }
                if (i20 != 0) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jUYRSwDm = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).uYRSwDm();
                }
                if ((i11 & 8) != 0) {
                    long jAXYSYCVY119 = Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYaMK94T, (i12 >> 6) & 14);
                    i12 &= -7169;
                    j12 = jAXYSYCVY119;
                }
                if (i13 != 0) {
                    jqavh4 = null;
                }
                if (i15 != 0) {
                    jqavh6 = jqavh5;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    h2DWl2 = h2DWlEszJ2B0a;
                    j13 = jUYRSwDm;
                    jqavh7 = jqavh4;
                } else {
                    jqavh6 = jqavh5;
                    h2DWl2 = h2DWlEszJ2B0a;
                    j13 = jUYRSwDm;
                    jqavh7 = jqavh4;
                    fQLLw0g = f11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1412203386, i12, -1, "androidx.compose.material.Surface (Surface.kt:108)");
            }
            float fQLLw0g17 = fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) sFMiYaMK94T.gA0EO(AfGFIA.eLbhX59K())).rJCQt16() + fQLLw0g);
            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Gyx10a.eszJ2B0a().zDWsfFRp(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j12)), AfGFIA.eLbhX59K().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fQLLw0g17))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1822160838, true, new MY3jR(jqavh6, h2DWl2, j13, fQLLw0g17, jqavh7, fQLLw0g, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            h2DWl3 = h2DWl2;
            j14 = j13;
            jqavh8 = jqavh7;
            f12 = fQLLw0g;
        }
        j15 = j12;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh6, h2DWl3, j14, j15, jqavh8, f12, function2, i10, i11));
        }
    }

    public static final androidx.compose.ui.JQAVH ivfTYNl(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, androidx.compose.foundation.JQAVH jqavh2, float f10) {
        androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.ui.draw.AXWzg4r.aXYSYCVY(jqavh, f10, h2DWl, false, 0L, 0L, 24, null);
        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
        if (jqavh2 != null) {
            jqavhIvfTYNl = androidx.compose.foundation.GU39Hcg.ivfTYNl(jqavhIvfTYNl, jqavh2, h2DWl);
        }
        return androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhAXYSYCVY.ivfTYNl(jqavhIvfTYNl), j10, h2DWl), h2DWl);
    }

    public static final long osx7Pl0E(long j10, Qq2TyU2J qq2TyU2J, float f10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        long jEszJ2B0a;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1561611256, i10, -1, "androidx.compose.material.surfaceColorAtElevation (Surface.kt:495)");
        }
        if (!androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYa, 6).uYRSwDm()) || qq2TyU2J == null) {
            sFMiYa.rJCQt16(1082239839);
            sFMiYa.uYRSwDm();
            jEszJ2B0a = j10;
        } else {
            sFMiYa.rJCQt16(1082171732);
            jEszJ2B0a = qq2TyU2J.eszJ2B0a(j10, f10, sFMiYa, (i10 & 14) | ((i10 >> 3) & 112) | ((i10 << 3) & 896));
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jEszJ2B0a;
    }
}
