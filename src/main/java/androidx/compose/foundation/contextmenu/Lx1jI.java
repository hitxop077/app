package androidx.compose.foundation.contextmenu;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.foundation.layout.CWlPQz9u;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FsJiNjAN;
import androidx.compose.foundation.layout.O5Z56VT6;
import androidx.compose.foundation.layout.VI3TfJlk;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.draw.AXWzg4r;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.window.Gyx10a;
import androidx.compose.ui.window.NUIvmoc;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final androidx.compose.foundation.contextmenu.AAnYcst aXYSYCVY;
    public static final NUIvmoc eszJ2B0a = new NUIvmoc(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ Function0<Unit> $onClick;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, Function0<Unit> function0) {
            super(0);
            this.$enabled = z10;
            this.$onClick = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m63invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m63invoke() {
            if (this.$enabled) {
                this.$onClick.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function1<W7Cnq5, Unit> $contextMenuBuilderBlock;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Gyx10a $popupPositionProvider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Gyx10a gyx10a, Function0<Unit> function0, androidx.compose.ui.JQAVH jqavh, Function1<? super W7Cnq5, Unit> function1, int i10, int i11) {
            super(2);
            this.$popupPositionProvider = gyx10a;
            this.$onDismiss = function0;
            this.$modifier = jqavh;
            this.$contextMenuBuilderBlock = function1;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            Lx1jI.zDWsfFRp(this.$popupPositionProvider, this.$onDismiss, this.$modifier, this.$contextMenuBuilderBlock, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.foundation.contextmenu.AAnYcst $colors;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.NUIvmoc, SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, androidx.compose.ui.JQAVH jqavh, Function3<? super androidx.compose.foundation.layout.NUIvmoc, ? super SFMiYa, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.$colors = aAnYcst;
            this.$modifier = jqavh;
            this.$content = function3;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            Lx1jI.eszJ2B0a(this.$colors, this.$modifier, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.contextmenu.AAnYcst $colors;
        final /* synthetic */ Function1<W7Cnq5, Unit> $contextMenuBuilderBlock;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function3 {
            final /* synthetic */ androidx.compose.foundation.contextmenu.AAnYcst $colors;
            final /* synthetic */ Function1<W7Cnq5, Unit> $contextMenuBuilderBlock;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Function1<? super W7Cnq5, Unit> function1, androidx.compose.foundation.contextmenu.AAnYcst aAnYcst) {
                super(3);
                this.$contextMenuBuilderBlock = function1;
                this.$colors = aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((androidx.compose.foundation.layout.NUIvmoc) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.layout.NUIvmoc nUIvmoc, SFMiYa sFMiYa, int i10) {
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1156688164, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous>.<anonymous> (ContextMenuUi.android.kt:128)");
                }
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new W7Cnq5();
                    sFMiYa.z3luKc(objSgXstV);
                }
                W7Cnq5 w7Cnq5 = (W7Cnq5) objSgXstV;
                Function1<W7Cnq5, Unit> function1 = this.$contextMenuBuilderBlock;
                androidx.compose.foundation.contextmenu.AAnYcst aAnYcst = this.$colors;
                w7Cnq5.aXYSYCVY();
                function1.invoke(w7Cnq5);
                w7Cnq5.eszJ2B0a(aAnYcst, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, androidx.compose.ui.JQAVH jqavh, Function1<? super W7Cnq5, Unit> function1) {
            super(2);
            this.$colors = aAnYcst;
            this.$modifier = jqavh;
            this.$contextMenuBuilderBlock = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(795909757, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.android.kt:127)");
            }
            androidx.compose.foundation.contextmenu.AAnYcst aAnYcst = this.$colors;
            Lx1jI.eszJ2B0a(aAnYcst, this.$modifier, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1156688164, true, new MY3jR(this.$contextMenuBuilderBlock, aAnYcst), sFMiYa, 54), sFMiYa, 384, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.foundation.contextmenu.AAnYcst $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ String $label;
        final /* synthetic */ Function3<ANa7XE, SFMiYa, Integer, Unit> $leadingIcon;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Unit> $onClick;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(String str, boolean z10, androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, androidx.compose.ui.JQAVH jqavh, Function3<? super ANa7XE, ? super SFMiYa, ? super Integer, Unit> function3, Function0<Unit> function0, int i10, int i11) {
            super(2);
            this.$label = str;
            this.$enabled = z10;
            this.$colors = aAnYcst;
            this.$modifier = jqavh;
            this.$leadingIcon = function3;
            this.$onClick = function0;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            Lx1jI.aXYSYCVY(this.$label, this.$enabled, this.$colors, this.$modifier, this.$leadingIcon, this.$onClick, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.foundation.contextmenu.AAnYcst $colors;
        final /* synthetic */ Function1<W7Cnq5, Unit> $contextMenuBuilderBlock;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Gyx10a $popupPositionProvider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Gyx10a gyx10a, Function0<Unit> function0, androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, Function1<? super W7Cnq5, Unit> function1, int i10, int i11) {
            super(2);
            this.$popupPositionProvider = gyx10a;
            this.$onDismiss = function0;
            this.$modifier = jqavh;
            this.$colors = aAnYcst;
            this.$contextMenuBuilderBlock = function1;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            Lx1jI.eLbhX59K(this.$popupPositionProvider, this.$onDismiss, this.$modifier, this.$colors, this.$contextMenuBuilderBlock, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    static {
        ANa7XE.MY3jR mY3jR = ANa7XE.aXYSYCVY;
        aXYSYCVY = new androidx.compose.foundation.contextmenu.AAnYcst(mY3jR.dUI84(), mY3jR.eszJ2B0a(), mY3jR.eszJ2B0a(), ANa7XE.uTIfLNK0(mY3jR.eszJ2B0a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ANa7XE.uTIfLNK0(mY3jR.eszJ2B0a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019f  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:110:0x0210  */
    /* JADX WARN: Code duplicated, block: B:113:0x021c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0220  */
    /* JADX WARN: Code duplicated, block: B:117:0x023f  */
    /* JADX WARN: Code duplicated, block: B:119:0x024d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0266  */
    /* JADX WARN: Code duplicated, block: B:123:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0282  */
    /* JADX WARN: Code duplicated, block: B:127:0x0287  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0101  */
    /* JADX WARN: Code duplicated, block: B:89:0x0109  */
    /* JADX WARN: Code duplicated, block: B:91:0x0111  */
    /* JADX WARN: Code duplicated, block: B:94:0x0170  */
    /* JADX WARN: Code duplicated, block: B:97:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    public static final void aXYSYCVY(String str, boolean z10, androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, androidx.compose.ui.JQAVH jqavh, Function3 function3, Function0 function0, SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.foundation.contextmenu.AAnYcst aAnYcst2;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        Function3 function4;
        int i14;
        int i15;
        int i16;
        GU39Hcg gU39Hcg;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objSgXstV;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR;
        Function0 function0EszJ2B0a;
        SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        long jAXYSYCVY;
        long jELbhX59K;
        SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH jqavh3;
        Function3 function5;
        OTtpwH oTtpwHNyeBEo;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(791018367);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
            aAnYcst2 = aAnYcst;
        } else {
            aAnYcst2 = aAnYcst;
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(aAnYcst2) ? 256 : 128;
            }
        }
        int i17 = i11 & 8;
        if (i17 == 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    function4 = function3;
                    if (sFMiYaMK94T.aNB31q(function4)) {
                        i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i14 = 8192;
                    }
                    i12 |= i14;
                }
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i12 |= i15;
                }
                i16 = i12;
                if ((74899 & i16) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        function4 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(791018367, i16, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                    }
                    gU39Hcg = GU39Hcg.eszJ2B0a;
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Osx7Pl0E = gU39Hcg.osx7Pl0E();
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(gU39Hcg.zDWsfFRp());
                    if ((i16 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if ((458752 & i16) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z13 || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new AAnYcst(z10, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                    androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.n84TFkA9(Wg91SLQ.oZ7qYn(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavh4, z10, str, null, (Function0) objSgXstV, 4, null), 0.0f, 1, null), gU39Hcg.aXYSYCVY(), gU39Hcg.dUI84(), gU39Hcg.eszJ2B0a(), gU39Hcg.dUI84()), gU39Hcg.zDWsfFRp(), 0.0f, 2, null);
                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(xbU7bYxejkub, interfaceC0503RFQ3AA8Osx7Pl0E, sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                    mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    if (function4 == null) {
                        sFMiYaMK94T.rJCQt16(554568909);
                    } else {
                        sFMiYaMK94T.rJCQt16(554568910);
                        androidx.compose.ui.JQAVH jqavhRJCQt16 = Wg91SLQ.rJCQt16(androidx.compose.ui.JQAVH.eszJ2B0a, gU39Hcg.ivfTYNl(), 0.0f, gU39Hcg.ivfTYNl(), gU39Hcg.ivfTYNl(), 2, null);
                        UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRJCQt16);
                        function0EszJ2B0a2 = mY3jR.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR.dUI84());
                        function2AXYSYCVY2 = mY3jR.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR.osx7Pl0E());
                        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                        if (z10) {
                            jAXYSYCVY = aAnYcst2.zDWsfFRp();
                        } else {
                            jAXYSYCVY = aAnYcst2.aXYSYCVY();
                        }
                        function4.invoke(ANa7XE.rjljd6i(jAXYSYCVY), sFMiYaMK94T, 0);
                        sFMiYaMK94T.dUI84();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (z10) {
                        jELbhX59K = aAnYcst2.ivfTYNl();
                    } else {
                        jELbhX59K = aAnYcst2.eLbhX59K();
                    }
                    Function3 function6 = function4;
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.foundation.text.LNd998w.aXYSYCVY(str, bcXKTU.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, true), gU39Hcg.zPJpxWz(jELbhX59K), null, 0, false, 1, 0, null, sFMiYa2, (i16 & 14) | 1572864, 440);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh4;
                    function5 = function6;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh3 = jqavh2;
                    function5 = function4;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(str, z10, aAnYcst, jqavh3, function5, function0, i10, i11));
                }
            }
            i12 |= 24576;
            function4 = function3;
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i12 |= i15;
            }
            i16 = i12;
            if ((74899 & i16) == 74898) {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    function4 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(791018367, i16, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                gU39Hcg = GU39Hcg.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Osx7Pl0E2 = gU39Hcg.osx7Pl0E();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(gU39Hcg.zDWsfFRp());
                if ((i16 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((458752 & i16) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV = new AAnYcst(z10, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new AAnYcst(z10, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                androidx.compose.ui.JQAVH jqavhQ1ORKN2 = Db8eU7XV.q1ORKN(Wg91SLQ.n84TFkA9(Wg91SLQ.oZ7qYn(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavh5, z10, str, null, (Function0) objSgXstV, 4, null), 0.0f, 1, null), gU39Hcg.aXYSYCVY(), gU39Hcg.dUI84(), gU39Hcg.eszJ2B0a(), gU39Hcg.dUI84()), gU39Hcg.zDWsfFRp(), 0.0f, 2, null);
                UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(xbU7bYxejkub2, interfaceC0503RFQ3AA8Osx7Pl0E2, sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN2);
                mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                if (function4 == null) {
                    sFMiYaMK94T.rJCQt16(554568909);
                } else {
                    sFMiYaMK94T.rJCQt16(554568910);
                    androidx.compose.ui.JQAVH jqavhRJCQt17 = Wg91SLQ.rJCQt16(androidx.compose.ui.JQAVH.eszJ2B0a, gU39Hcg.ivfTYNl(), 0.0f, gU39Hcg.ivfTYNl(), gU39Hcg.ivfTYNl(), 2, null);
                    UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRJCQt17);
                    function0EszJ2B0a2 = mY3jR.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR.dUI84());
                    function2AXYSYCVY2 = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR.osx7Pl0E());
                    Bv3FS bv3FS2 = Bv3FS.eszJ2B0a;
                    if (z10) {
                        jAXYSYCVY = aAnYcst2.zDWsfFRp();
                    } else {
                        jAXYSYCVY = aAnYcst2.aXYSYCVY();
                    }
                    function4.invoke(ANa7XE.rjljd6i(jAXYSYCVY), sFMiYaMK94T, 0);
                    sFMiYaMK94T.dUI84();
                }
                sFMiYaMK94T.uYRSwDm();
                if (z10) {
                    jELbhX59K = aAnYcst2.ivfTYNl();
                } else {
                    jELbhX59K = aAnYcst2.eLbhX59K();
                }
                Function3 function7 = function4;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.foundation.text.LNd998w.aXYSYCVY(str, bcXKTU2.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, true), gU39Hcg.zPJpxWz(jELbhX59K), null, 0, false, 1, 0, null, sFMiYa2, (i16 & 14) | 1572864, 440);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh5;
                function5 = function7;
            } else {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    function4 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(791018367, i16, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                gU39Hcg = GU39Hcg.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Osx7Pl0E3 = gU39Hcg.osx7Pl0E();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(gU39Hcg.zDWsfFRp());
                if ((i16 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((458752 & i16) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV = new AAnYcst(z10, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new AAnYcst(z10, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                androidx.compose.ui.JQAVH jqavhQ1ORKN3 = Db8eU7XV.q1ORKN(Wg91SLQ.n84TFkA9(Wg91SLQ.oZ7qYn(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavh6, z10, str, null, (Function0) objSgXstV, 4, null), 0.0f, 1, null), gU39Hcg.aXYSYCVY(), gU39Hcg.dUI84(), gU39Hcg.eszJ2B0a(), gU39Hcg.dUI84()), gU39Hcg.zDWsfFRp(), 0.0f, 2, null);
                UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(xbU7bYxejkub3, interfaceC0503RFQ3AA8Osx7Pl0E3, sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
                mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR.osx7Pl0E());
                BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
                if (function4 == null) {
                    sFMiYaMK94T.rJCQt16(554568909);
                } else {
                    sFMiYaMK94T.rJCQt16(554568910);
                    androidx.compose.ui.JQAVH jqavhRJCQt18 = Wg91SLQ.rJCQt16(androidx.compose.ui.JQAVH.eszJ2B0a, gU39Hcg.ivfTYNl(), 0.0f, gU39Hcg.ivfTYNl(), gU39Hcg.ivfTYNl(), 2, null);
                    UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRJCQt18);
                    function0EszJ2B0a2 = mY3jR.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR.dUI84());
                    function2AXYSYCVY2 = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR.osx7Pl0E());
                    Bv3FS bv3FS3 = Bv3FS.eszJ2B0a;
                    if (z10) {
                        jAXYSYCVY = aAnYcst2.zDWsfFRp();
                    } else {
                        jAXYSYCVY = aAnYcst2.aXYSYCVY();
                    }
                    function4.invoke(ANa7XE.rjljd6i(jAXYSYCVY), sFMiYaMK94T, 0);
                    sFMiYaMK94T.dUI84();
                }
                sFMiYaMK94T.uYRSwDm();
                if (z10) {
                    jELbhX59K = aAnYcst2.ivfTYNl();
                } else {
                    jELbhX59K = aAnYcst2.eLbhX59K();
                }
                Function3 function8 = function4;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.foundation.text.LNd998w.aXYSYCVY(str, bcXKTU3.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, true), gU39Hcg.zPJpxWz(jELbhX59K), null, 0, false, 1, 0, null, sFMiYa2, (i16 & 14) | 1572864, 440);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh6;
                function5 = function8;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(str, z10, aAnYcst, jqavh3, function5, function0, i10, i11));
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                function4 = function3;
                if (sFMiYaMK94T.aNB31q(function4)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i12 |= i15;
            }
            i16 = i12;
            if ((74899 & i16) == 74898) {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    function4 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(791018367, i16, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                gU39Hcg = GU39Hcg.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Osx7Pl0E4 = gU39Hcg.osx7Pl0E();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(gU39Hcg.zDWsfFRp());
                if ((i16 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((458752 & i16) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV = new AAnYcst(z10, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new AAnYcst(z10, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                androidx.compose.ui.JQAVH jqavhQ1ORKN4 = Db8eU7XV.q1ORKN(Wg91SLQ.n84TFkA9(Wg91SLQ.oZ7qYn(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavh7, z10, str, null, (Function0) objSgXstV, 4, null), 0.0f, 1, null), gU39Hcg.aXYSYCVY(), gU39Hcg.dUI84(), gU39Hcg.eszJ2B0a(), gU39Hcg.dUI84()), gU39Hcg.zDWsfFRp(), 0.0f, 2, null);
                UvR31Td uvR31TdAXYSYCVY4 = VaiTyLF.aXYSYCVY(xbU7bYxejkub4, interfaceC0503RFQ3AA8Osx7Pl0E4, sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN4);
                mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY4, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR.osx7Pl0E());
                BcXKTU bcXKTU4 = BcXKTU.eszJ2B0a;
                if (function4 == null) {
                    sFMiYaMK94T.rJCQt16(554568909);
                } else {
                    sFMiYaMK94T.rJCQt16(554568910);
                    androidx.compose.ui.JQAVH jqavhRJCQt19 = Wg91SLQ.rJCQt16(androidx.compose.ui.JQAVH.eszJ2B0a, gU39Hcg.ivfTYNl(), 0.0f, gU39Hcg.ivfTYNl(), gU39Hcg.ivfTYNl(), 2, null);
                    UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRJCQt19);
                    function0EszJ2B0a2 = mY3jR.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn4, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR.dUI84());
                    function2AXYSYCVY2 = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR.osx7Pl0E());
                    Bv3FS bv3FS4 = Bv3FS.eszJ2B0a;
                    if (z10) {
                        jAXYSYCVY = aAnYcst2.zDWsfFRp();
                    } else {
                        jAXYSYCVY = aAnYcst2.aXYSYCVY();
                    }
                    function4.invoke(ANa7XE.rjljd6i(jAXYSYCVY), sFMiYaMK94T, 0);
                    sFMiYaMK94T.dUI84();
                }
                sFMiYaMK94T.uYRSwDm();
                if (z10) {
                    jELbhX59K = aAnYcst2.ivfTYNl();
                } else {
                    jELbhX59K = aAnYcst2.eLbhX59K();
                }
                Function3 function9 = function4;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.foundation.text.LNd998w.aXYSYCVY(str, bcXKTU4.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, true), gU39Hcg.zPJpxWz(jELbhX59K), null, 0, false, 1, 0, null, sFMiYa2, (i16 & 14) | 1572864, 440);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh7;
                function5 = function9;
            } else {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    function4 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(791018367, i16, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                gU39Hcg = GU39Hcg.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Osx7Pl0E5 = gU39Hcg.osx7Pl0E();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(gU39Hcg.zDWsfFRp());
                if ((i16 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((458752 & i16) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV = new AAnYcst(z10, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new AAnYcst(z10, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                androidx.compose.ui.JQAVH jqavhQ1ORKN5 = Db8eU7XV.q1ORKN(Wg91SLQ.n84TFkA9(Wg91SLQ.oZ7qYn(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavh8, z10, str, null, (Function0) objSgXstV, 4, null), 0.0f, 1, null), gU39Hcg.aXYSYCVY(), gU39Hcg.dUI84(), gU39Hcg.eszJ2B0a(), gU39Hcg.dUI84()), gU39Hcg.zDWsfFRp(), 0.0f, 2, null);
                UvR31Td uvR31TdAXYSYCVY5 = VaiTyLF.aXYSYCVY(xbU7bYxejkub5, interfaceC0503RFQ3AA8Osx7Pl0E5, sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN5);
                mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR.osx7Pl0E());
                BcXKTU bcXKTU5 = BcXKTU.eszJ2B0a;
                if (function4 == null) {
                    sFMiYaMK94T.rJCQt16(554568909);
                } else {
                    sFMiYaMK94T.rJCQt16(554568910);
                    androidx.compose.ui.JQAVH jqavhRJCQt110 = Wg91SLQ.rJCQt16(androidx.compose.ui.JQAVH.eszJ2B0a, gU39Hcg.ivfTYNl(), 0.0f, gU39Hcg.ivfTYNl(), gU39Hcg.ivfTYNl(), 2, null);
                    UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRJCQt110);
                    function0EszJ2B0a2 = mY3jR.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn5, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR.dUI84());
                    function2AXYSYCVY2 = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR.osx7Pl0E());
                    Bv3FS bv3FS5 = Bv3FS.eszJ2B0a;
                    if (z10) {
                        jAXYSYCVY = aAnYcst2.zDWsfFRp();
                    } else {
                        jAXYSYCVY = aAnYcst2.aXYSYCVY();
                    }
                    function4.invoke(ANa7XE.rjljd6i(jAXYSYCVY), sFMiYaMK94T, 0);
                    sFMiYaMK94T.dUI84();
                }
                sFMiYaMK94T.uYRSwDm();
                if (z10) {
                    jELbhX59K = aAnYcst2.ivfTYNl();
                } else {
                    jELbhX59K = aAnYcst2.eLbhX59K();
                }
                Function3 function10 = function4;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.foundation.text.LNd998w.aXYSYCVY(str, bcXKTU5.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, true), gU39Hcg.zPJpxWz(jELbhX59K), null, 0, false, 1, 0, null, sFMiYa2, (i16 & 14) | 1572864, 440);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh8;
                function5 = function10;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(str, z10, aAnYcst, jqavh3, function5, function0, i10, i11));
            }
        }
        i12 |= 24576;
        function4 = function3;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(function0)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i12 |= i15;
        }
        i16 = i12;
        if ((74899 & i16) == 74898) {
            if (i17 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                function4 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(791018367, i16, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
            }
            gU39Hcg = GU39Hcg.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Osx7Pl0E6 = gU39Hcg.osx7Pl0E();
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(gU39Hcg.zDWsfFRp());
            if ((i16 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((458752 & i16) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z11 | z12;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV = new AAnYcst(z10, function0);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new AAnYcst(z10, function0);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavh9 = jqavh2;
            androidx.compose.ui.JQAVH jqavhQ1ORKN6 = Db8eU7XV.q1ORKN(Wg91SLQ.n84TFkA9(Wg91SLQ.oZ7qYn(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavh9, z10, str, null, (Function0) objSgXstV, 4, null), 0.0f, 1, null), gU39Hcg.aXYSYCVY(), gU39Hcg.dUI84(), gU39Hcg.eszJ2B0a(), gU39Hcg.dUI84()), gU39Hcg.zDWsfFRp(), 0.0f, 2, null);
            UvR31Td uvR31TdAXYSYCVY6 = VaiTyLF.aXYSYCVY(xbU7bYxejkub6, interfaceC0503RFQ3AA8Osx7Pl0E6, sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN6);
            mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY6, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR.dUI84());
            function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR.osx7Pl0E());
            BcXKTU bcXKTU6 = BcXKTU.eszJ2B0a;
            if (function4 == null) {
                sFMiYaMK94T.rJCQt16(554568909);
            } else {
                sFMiYaMK94T.rJCQt16(554568910);
                androidx.compose.ui.JQAVH jqavhRJCQt111 = Wg91SLQ.rJCQt16(androidx.compose.ui.JQAVH.eszJ2B0a, gU39Hcg.ivfTYNl(), 0.0f, gU39Hcg.ivfTYNl(), gU39Hcg.ivfTYNl(), 2, null);
                UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRJCQt111);
                function0EszJ2B0a2 = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn6, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR.dUI84());
                function2AXYSYCVY2 = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR.osx7Pl0E());
                Bv3FS bv3FS6 = Bv3FS.eszJ2B0a;
                if (z10) {
                    jAXYSYCVY = aAnYcst2.zDWsfFRp();
                } else {
                    jAXYSYCVY = aAnYcst2.aXYSYCVY();
                }
                function4.invoke(ANa7XE.rjljd6i(jAXYSYCVY), sFMiYaMK94T, 0);
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            if (z10) {
                jELbhX59K = aAnYcst2.ivfTYNl();
            } else {
                jELbhX59K = aAnYcst2.eLbhX59K();
            }
            Function3 function11 = function4;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.text.LNd998w.aXYSYCVY(str, bcXKTU6.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, true), gU39Hcg.zPJpxWz(jELbhX59K), null, 0, false, 1, 0, null, sFMiYa2, (i16 & 14) | 1572864, 440);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh9;
            function5 = function11;
        } else {
            if (i17 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                function4 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(791018367, i16, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
            }
            gU39Hcg = GU39Hcg.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Osx7Pl0E7 = gU39Hcg.osx7Pl0E();
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(gU39Hcg.zDWsfFRp());
            if ((i16 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((458752 & i16) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z11 | z12;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV = new AAnYcst(z10, function0);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new AAnYcst(z10, function0);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavh10 = jqavh2;
            androidx.compose.ui.JQAVH jqavhQ1ORKN7 = Db8eU7XV.q1ORKN(Wg91SLQ.n84TFkA9(Wg91SLQ.oZ7qYn(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavh10, z10, str, null, (Function0) objSgXstV, 4, null), 0.0f, 1, null), gU39Hcg.aXYSYCVY(), gU39Hcg.dUI84(), gU39Hcg.eszJ2B0a(), gU39Hcg.dUI84()), gU39Hcg.zDWsfFRp(), 0.0f, 2, null);
            UvR31Td uvR31TdAXYSYCVY7 = VaiTyLF.aXYSYCVY(xbU7bYxejkub7, interfaceC0503RFQ3AA8Osx7Pl0E7, sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN7);
            mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY7, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR.dUI84());
            function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR.osx7Pl0E());
            BcXKTU bcXKTU7 = BcXKTU.eszJ2B0a;
            if (function4 == null) {
                sFMiYaMK94T.rJCQt16(554568909);
            } else {
                sFMiYaMK94T.rJCQt16(554568910);
                androidx.compose.ui.JQAVH jqavhRJCQt112 = Wg91SLQ.rJCQt16(androidx.compose.ui.JQAVH.eszJ2B0a, gU39Hcg.ivfTYNl(), 0.0f, gU39Hcg.ivfTYNl(), gU39Hcg.ivfTYNl(), 2, null);
                UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRJCQt112);
                function0EszJ2B0a2 = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn7, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR.dUI84());
                function2AXYSYCVY2 = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR.osx7Pl0E());
                Bv3FS bv3FS7 = Bv3FS.eszJ2B0a;
                if (z10) {
                    jAXYSYCVY = aAnYcst2.zDWsfFRp();
                } else {
                    jAXYSYCVY = aAnYcst2.aXYSYCVY();
                }
                function4.invoke(ANa7XE.rjljd6i(jAXYSYCVY), sFMiYaMK94T, 0);
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            if (z10) {
                jELbhX59K = aAnYcst2.ivfTYNl();
            } else {
                jELbhX59K = aAnYcst2.eLbhX59K();
            }
            Function3 function12 = function4;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.text.LNd998w.aXYSYCVY(str, bcXKTU7.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, true), gU39Hcg.zPJpxWz(jELbhX59K), null, 0, false, 1, 0, null, sFMiYa2, (i16 & 14) | 1572864, 440);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh10;
            function5 = function12;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(str, z10, aAnYcst, jqavh3, function5, function0, i10, i11));
        }
    }

    public static final long dUI84(ColorStateList colorStateList, long j10) {
        int iQLLw0g = IvVqPzQ.qLLw0g(j10);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iQLLw0g)) : null;
        return (numValueOf == null || numValueOf.intValue() == iQLLw0g) ? j10 : IvVqPzQ.aXYSYCVY(numValueOf.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x007a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0083  */
    /* JADX WARN: Code duplicated, block: B:60:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x009c  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void eLbhX59K(Gyx10a gyx10a, Function0 function0, androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, Function1 function1, SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh3;
        OTtpwH oTtpwHNyeBEo;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1447189339);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(gyx10a) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.mTWLV(aAnYcst)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1447189339, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)");
                }
                androidx.compose.ui.window.RFQ3AA8.eszJ2B0a(gyx10a, function0, eszJ2B0a, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(795909757, true, new N1vNRFSd(aAnYcst, jqavh3, function1), sFMiYaMK94T, 54), sFMiYaMK94T, (i12 & 14) | SDKConstants.REQUEST_CODE_SECURITY_SHIELD | (i12 & 112), 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new XbU7b(gyx10a, function0, jqavh2, aAnYcst, function1, i10, i11));
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.mTWLV(aAnYcst)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(function1)) {
                i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i14 = 8192;
            }
            i12 |= i14;
        }
        if ((i12 & 9363) == 9362) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1447189339, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)");
            }
            androidx.compose.ui.window.RFQ3AA8.eszJ2B0a(gyx10a, function0, eszJ2B0a, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(795909757, true, new N1vNRFSd(aAnYcst, jqavh3, function1), sFMiYaMK94T, 54), sFMiYaMK94T, (i12 & 14) | SDKConstants.REQUEST_CODE_SECURITY_SHIELD | (i12 & 112), 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1447189339, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)");
            }
            androidx.compose.ui.window.RFQ3AA8.eszJ2B0a(gyx10a, function0, eszJ2B0a, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(795909757, true, new N1vNRFSd(aAnYcst, jqavh3, function1), sFMiYaMK94T, 54), sFMiYaMK94T, (i12 & 14) | SDKConstants.REQUEST_CODE_SECURITY_SHIELD | (i12 & 112), 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new XbU7b(gyx10a, function0, jqavh2, aAnYcst, function1, i10, i11));
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x0102  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:56:0x0133  */
    /* JADX WARN: Code duplicated, block: B:59:0x0160  */
    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void eszJ2B0a(androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, androidx.compose.ui.JQAVH jqavh, Function3 function3, SFMiYa sFMiYa, int i10, int i11) {
        androidx.compose.foundation.contextmenu.AAnYcst aAnYcst2;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        OTtpwH oTtpwHNyeBEo;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-921259293);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            aAnYcst2 = aAnYcst;
        } else if ((i10 & 6) == 0) {
            aAnYcst2 = aAnYcst;
            i12 = (sFMiYaMK94T.mTWLV(aAnYcst2) ? 4 : 2) | i10;
        } else {
            aAnYcst2 = aAnYcst;
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-921259293, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)");
                }
                GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.VaiTyLF.osx7Pl0E(Db8eU7XV.q1ORKN(CWlPQz9u.aXYSYCVY(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(AXWzg4r.aXYSYCVY(jqavh2, gU39Hcg.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(gU39Hcg.eLbhX59K()), false, 0L, 0L, 28, null), aAnYcst2.eszJ2B0a(), null, 2, null), FsJiNjAN.Max), 0.0f, gU39Hcg.rjljd6i(), 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null);
                int i15 = (i12 << 3) & 7168;
                UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR.osx7Pl0E());
                function3.invoke(O5Z56VT6.eszJ2B0a, sFMiYaMK94T, Integer.valueOf(((i15 >> 6) & 112) | 6));
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new MY3jR(aAnYcst2, jqavh2, function3, i10, i11));
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(function3)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i12 & 147) == 146) {
            if (i14 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-921259293, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)");
            }
            GU39Hcg gU39Hcg2 = GU39Hcg.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.foundation.VaiTyLF.osx7Pl0E(Db8eU7XV.q1ORKN(CWlPQz9u.aXYSYCVY(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(AXWzg4r.aXYSYCVY(jqavh2, gU39Hcg2.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(gU39Hcg2.eLbhX59K()), false, 0L, 0L, 28, null), aAnYcst2.eszJ2B0a(), null, 2, null), FsJiNjAN.Max), 0.0f, gU39Hcg2.rjljd6i(), 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null);
            int i16 = (i12 << 3) & 7168;
            UvR31Td uvR31TdEszJ2B0a2 = VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR2.osx7Pl0E());
            function3.invoke(O5Z56VT6.eszJ2B0a, sFMiYaMK94T, Integer.valueOf(((i16 >> 6) & 112) | 6));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i14 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-921259293, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)");
            }
            GU39Hcg gU39Hcg3 = GU39Hcg.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.foundation.VaiTyLF.osx7Pl0E(Db8eU7XV.q1ORKN(CWlPQz9u.aXYSYCVY(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(AXWzg4r.aXYSYCVY(jqavh2, gU39Hcg3.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(gU39Hcg3.eLbhX59K()), false, 0L, 0L, 28, null), aAnYcst2.eszJ2B0a(), null, 2, null), FsJiNjAN.Max), 0.0f, gU39Hcg3.rjljd6i(), 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null);
            int i17 = (i12 << 3) & 7168;
            UvR31Td uvR31TdEszJ2B0a3 = VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E5);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
            function3.invoke(O5Z56VT6.eszJ2B0a, sFMiYaMK94T, Integer.valueOf(((i17 >> 6) & 112) | 6));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(aAnYcst2, jqavh2, function3, i10, i11));
        }
    }

    public static final androidx.compose.foundation.contextmenu.AAnYcst ivfTYNl(int i10, int i11, SFMiYa sFMiYa, int i12, int i13) {
        int i14 = (i13 & 1) != 0 ? R.style.Widget.PopupMenu : i10;
        int i15 = (i13 & 2) != 0 ? R.style.TextAppearance.Widget.PopupMenu.Large : i11;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1689505294, i12, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:354)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        boolean zMTWLV = sFMiYa.mTWLV((Configuration) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E())) | sFMiYa.mTWLV(context);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            androidx.compose.foundation.contextmenu.AAnYcst aAnYcst = aXYSYCVY;
            long jOZ7qYn = oZ7qYn(context, i14, R.attr.colorBackground, aAnYcst.eszJ2B0a());
            ColorStateList colorStateListRjljd6i = rjljd6i(context, i15, R.attr.textColorPrimary);
            long jDUI84 = dUI84(colorStateListRjljd6i, aAnYcst.ivfTYNl());
            long jOsx7Pl0E = osx7Pl0E(colorStateListRjljd6i, aAnYcst.eLbhX59K());
            Object aAnYcst2 = new androidx.compose.foundation.contextmenu.AAnYcst(jOZ7qYn, jDUI84, jDUI84, jOsx7Pl0E, jOsx7Pl0E, null);
            sFMiYa.z3luKc(aAnYcst2);
            objSgXstV = aAnYcst2;
        }
        androidx.compose.foundation.contextmenu.AAnYcst aAnYcst3 = (androidx.compose.foundation.contextmenu.AAnYcst) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return aAnYcst3;
    }

    public static final long oZ7qYn(Context context, int i10, int i11, long j10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, new int[]{i11});
        int iQLLw0g = IvVqPzQ.qLLw0g(j10);
        int color = typedArrayObtainStyledAttributes.getColor(0, iQLLw0g);
        typedArrayObtainStyledAttributes.recycle();
        return color == iQLLw0g ? j10 : IvVqPzQ.aXYSYCVY(color);
    }

    public static final long osx7Pl0E(ColorStateList colorStateList, long j10) {
        int iQLLw0g = IvVqPzQ.qLLw0g(j10);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iQLLw0g)) : null;
        return (numValueOf == null || numValueOf.intValue() == iQLLw0g) ? j10 : IvVqPzQ.aXYSYCVY(numValueOf.intValue());
    }

    public static final ColorStateList rjljd6i(Context context, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, new int[]{i11});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }

    public static final void zDWsfFRp(Gyx10a gyx10a, Function0 function0, androidx.compose.ui.JQAVH jqavh, Function1 function1, SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        Gyx10a gyx10a2;
        Function0 function2;
        Function1 function3;
        androidx.compose.ui.JQAVH jqavh2;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(712057293);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(gyx10a) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function1) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function3 = function1;
            jqavh2 = jqavh;
            function2 = function0;
            gyx10a2 = gyx10a;
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            androidx.compose.ui.JQAVH jqavh3 = jqavh;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(712057293, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:103)");
            }
            eLbhX59K(gyx10a, function0, jqavh3, ivfTYNl(0, 0, sFMiYaMK94T, 0, 3), function1, sFMiYaMK94T, (i12 & 1022) | ((i12 << 3) & 57344), 0);
            gyx10a2 = gyx10a;
            function2 = function0;
            function3 = function1;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(gyx10a2, function2, jqavh2, function3, i10, i11));
        }
    }
}
