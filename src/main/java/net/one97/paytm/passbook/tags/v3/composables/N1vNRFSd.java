package net.one97.paytm.passbook.tags.v3.composables;

import android.content.res.Configuration;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ net.one97.paytm.passbook.tags.v3.N1vNRFSd njNibPNp;
        public final /* synthetic */ androidx.compose.ui.focus.LksRT6 vo5p9AUA;
        public final /* synthetic */ Function1 zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function4 {
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ net.one97.paytm.passbook.tags.v3.N1vNRFSd njNibPNp;
            public final /* synthetic */ androidx.compose.ui.focus.LksRT6 vo5p9AUA;
            public final /* synthetic */ Function1 zYD7SXW6;

            public MY3jR(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, androidx.compose.ui.focus.LksRT6 lksRT6, Function1 function1, Function1 function2) {
                this.njNibPNp = n1vNRFSd;
                this.vo5p9AUA = lksRT6;
                this.gmzPK = function1;
                this.zYD7SXW6 = function2;
            }

            public final void eszJ2B0a(androidx.compose.animation.LNd998w AnimatedContent, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1948299699, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.TagBottomSheetContent.<anonymous>.<anonymous> (AddOrEditTagScreen.kt:96)");
                }
                if (z10) {
                    sFMiYa.rJCQt16(-1422403476);
                    I1KGSb0S.nyeBEo(this.njNibPNp, this.vo5p9AUA, null, this.gmzPK, this.zYD7SXW6, sFMiYa, 0, 4);
                    sFMiYa.uYRSwDm();
                } else {
                    sFMiYa.rJCQt16(-1422168093);
                    DrXCNOo9.eLbhX59K(this.njNibPNp, null, this.gmzPK, this.zYD7SXW6, sFMiYa, 0, 2);
                    sFMiYa.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                eszJ2B0a((androidx.compose.animation.LNd998w) obj, ((Boolean) obj2).booleanValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, androidx.compose.ui.focus.LksRT6 lksRT6, Function1 function1, Function1 function2) {
            this.njNibPNp = n1vNRFSd;
            this.vo5p9AUA = lksRT6;
            this.gmzPK = function1;
            this.zYD7SXW6 = function2;
        }

        public final void eszJ2B0a(androidx.compose.animation.O0DWnU SharedTransitionLayout, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(SharedTransitionLayout, "$this$SharedTransitionLayout");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-713534314, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.TagBottomSheetContent.<anonymous> (AddOrEditTagScreen.kt:92)");
            }
            androidx.compose.animation.AAnYcst.aXYSYCVY(Boolean.valueOf(this.njNibPNp.gA0EO()), null, null, null, "searchScreenTransition", null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1948299699, true, new MY3jR(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6), sFMiYa, 54), sFMiYa, 1597440, 46);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.O0DWnU) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public MY3jR(Object obj) {
            super(1, obj, AddOrEditTagViewModel.class, "handleUiEvent", "handleUiEvent(Lnet/one97/paytm/passbook/tags/v3/domain/TagVmEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((net.one97.paytm.passbook.tags.v3.domain.IMpOqqn) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(net.one97.paytm.passbook.tags.v3.domain.IMpOqqn p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((AddOrEditTagViewModel) this.receiver).hOufK(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[IGWlX.values().length];
            try {
                iArr[IGWlX.Timeout.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IGWlX.ClickedOk.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IGWlX.ClickedX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final Unit dUI84(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0244  */
    /* JADX WARN: Code duplicated, block: B:103:0x024a  */
    /* JADX WARN: Code duplicated, block: B:107:0x026b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0276  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x0128  */
    /* JADX WARN: Code duplicated, block: B:67:0x015b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0167  */
    /* JADX WARN: Code duplicated, block: B:71:0x016b  */
    /* JADX WARN: Code duplicated, block: B:74:0x018a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0198  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0204  */
    /* JADX WARN: Code duplicated, block: B:90:0x020a  */
    /* JADX WARN: Code duplicated, block: B:91:0x020f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0212  */
    /* JADX WARN: Code duplicated, block: B:94:0x021b  */
    /* JADX WARN: Code duplicated, block: B:97:0x022c  */
    /* JADX WARN: Code duplicated, block: B:98:0x022e  */
    public static final void ivfTYNl(float f10, final AddOrEditTagViewModel viewModel, androidx.compose.ui.JQAVH jqavh, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        float f11;
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        int i13;
        float f12;
        androidx.compose.ui.JQAVH jqavh3;
        QwG7ExJ qwG7ExJAXYSYCVY;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        Object objSgXstV2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        boolean zANB31q;
        Object objSgXstV3;
        int i14;
        final float f13;
        final net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstIvfTYNl;
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstRGuJugJ;
        String strZDWsfFRp;
        final String string;
        boolean z10;
        boolean zMTWLV;
        Object objSgXstV4;
        OTtpwH oTtpwHNyeBEo;
        final Function1 uiEvent = function1;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(uiEvent, "uiEvent");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1075046542);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            f11 = f10;
        } else if ((i10 & 6) == 0) {
            f11 = f10;
            i12 = (sFMiYaMK94T.oyaOvpOs(f11) ? 4 : 2) | i10;
        } else {
            f11 = f10;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(viewModel) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(uiEvent)) {
                    i13 = 2048;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    f12 = 0.75f;
                } else {
                    f12 = f11;
                }
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1075046542, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.AddOrEditTagScreen (AddOrEditTagScreen.kt:33)");
                }
                qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(viewModel.getState(), null, sFMiYaMK94T, 0, 1);
                float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(((Configuration) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E())).screenHeightDp) * f12);
                sFMiYaMK94T.rJCQt16(2078552069);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.ui.focus.LksRT6 lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                float f14 = 16;
                androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavh3, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, 0.0f, 12, null)), 0.0f, 1, null), fQLLw0g);
                sFMiYaMK94T.rJCQt16(2078563239);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return N1vNRFSd.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhRjljd6i, false, (Function1) objSgXstV2, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSdOsx7Pl0E = osx7Pl0E(qwG7ExJAXYSYCVY);
                sFMiYaMK94T.rJCQt16(-538904993);
                zANB31q = sFMiYaMK94T.aNB31q(viewModel);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new MY3jR(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                i14 = i12 & 7168;
                zPJpxWz(n1vNRFSdOsx7Pl0E, lksRT6, (Function1) ((KFunction) objSgXstV3), uiEvent, sFMiYaMK94T, i14 | 48);
                uiEvent = uiEvent;
                sFMiYaMK94T.rJCQt16(-538901374);
                if (osx7Pl0E(qwG7ExJAXYSYCVY).nyeBEo()) {
                    aAnYcstIvfTYNl = osx7Pl0E(qwG7ExJAXYSYCVY).ivfTYNl();
                    if (aAnYcstIvfTYNl != null || (strZDWsfFRp = aAnYcstIvfTYNl.zDWsfFRp()) == null) {
                        aAnYcstRGuJugJ = viewModel.get_selectedTag();
                        if (aAnYcstRGuJugJ != null) {
                            strZDWsfFRp = aAnYcstRGuJugJ.zDWsfFRp();
                        } else {
                            strZDWsfFRp = null;
                        }
                    }
                    if (strZDWsfFRp != null) {
                        string = StringsKt.trim((CharSequence) strZDWsfFRp).toString();
                    } else {
                        string = null;
                    }
                    String strRtsRj = osx7Pl0E(qwG7ExJAXYSYCVY).rtsRj();
                    sFMiYaMK94T.rJCQt16(-538889929);
                    if (i14 == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zMTWLV = sFMiYaMK94T.mTWLV(string) | z10 | sFMiYaMK94T.aNB31q(viewModel) | sFMiYaMK94T.mTWLV(aAnYcstIvfTYNl);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV || objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.AAnYcst
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return N1vNRFSd.oZ7qYn(uiEvent, string, viewModel, aAnYcstIvfTYNl, (IGWlX) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CadWAic.zPJpxWz(aAnYcstIvfTYNl, strRtsRj, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, (Function1) objSgXstV4, sFMiYaMK94T, 384);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh3;
                f13 = f12;
            } else {
                sFMiYaMK94T.qLLw0g();
                f13 = f11;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return N1vNRFSd.rjljd6i(f13, viewModel, jqavh2, uiEvent, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(uiEvent)) {
                i13 = 2048;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            if (i15 != 0) {
                f12 = 0.75f;
            } else {
                f12 = f11;
            }
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1075046542, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.AddOrEditTagScreen (AddOrEditTagScreen.kt:33)");
            }
            qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(viewModel.getState(), null, sFMiYaMK94T, 0, 1);
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(((Configuration) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E())).screenHeightDp) * f12);
            sFMiYaMK94T.rJCQt16(2078552069);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new androidx.compose.ui.focus.LksRT6();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.focus.LksRT6 lksRT7 = (androidx.compose.ui.focus.LksRT6) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            float f15 = 16;
            androidx.compose.ui.JQAVH jqavhRjljd6i2 = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavh3, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f15), 0.0f, 0.0f, 12, null)), 0.0f, 1, null), fQLLw0g2);
            sFMiYaMK94T.rJCQt16(2078563239);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return N1vNRFSd.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhRjljd6i2, false, (Function1) objSgXstV2, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSdOsx7Pl0E2 = osx7Pl0E(qwG7ExJAXYSYCVY);
            sFMiYaMK94T.rJCQt16(-538904993);
            zANB31q = sFMiYaMK94T.aNB31q(viewModel);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV3 = new MY3jR(viewModel);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new MY3jR(viewModel);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            i14 = i12 & 7168;
            zPJpxWz(n1vNRFSdOsx7Pl0E2, lksRT7, (Function1) ((KFunction) objSgXstV3), uiEvent, sFMiYaMK94T, i14 | 48);
            uiEvent = uiEvent;
            sFMiYaMK94T.rJCQt16(-538901374);
            if (osx7Pl0E(qwG7ExJAXYSYCVY).nyeBEo()) {
                aAnYcstIvfTYNl = osx7Pl0E(qwG7ExJAXYSYCVY).ivfTYNl();
                if (aAnYcstIvfTYNl != null) {
                    aAnYcstRGuJugJ = viewModel.get_selectedTag();
                    if (aAnYcstRGuJugJ != null) {
                        strZDWsfFRp = aAnYcstRGuJugJ.zDWsfFRp();
                    } else {
                        strZDWsfFRp = null;
                    }
                } else {
                    aAnYcstRGuJugJ = viewModel.get_selectedTag();
                    if (aAnYcstRGuJugJ != null) {
                        strZDWsfFRp = aAnYcstRGuJugJ.zDWsfFRp();
                    } else {
                        strZDWsfFRp = null;
                    }
                }
                if (strZDWsfFRp != null) {
                    string = StringsKt.trim((CharSequence) strZDWsfFRp).toString();
                } else {
                    string = null;
                }
                String strRtsRj2 = osx7Pl0E(qwG7ExJAXYSYCVY).rtsRj();
                sFMiYaMK94T.rJCQt16(-538889929);
                if (i14 == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zMTWLV = sFMiYaMK94T.mTWLV(string) | z10 | sFMiYaMK94T.aNB31q(viewModel) | sFMiYaMK94T.mTWLV(aAnYcstIvfTYNl);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return N1vNRFSd.oZ7qYn(uiEvent, string, viewModel, aAnYcstIvfTYNl, (IGWlX) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return N1vNRFSd.oZ7qYn(uiEvent, string, viewModel, aAnYcstIvfTYNl, (IGWlX) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                CadWAic.zPJpxWz(aAnYcstIvfTYNl, strRtsRj2, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, (Function1) objSgXstV4, sFMiYaMK94T, 384);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
            f13 = f12;
        } else {
            if (i15 != 0) {
                f12 = 0.75f;
            } else {
                f12 = f11;
            }
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1075046542, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.AddOrEditTagScreen (AddOrEditTagScreen.kt:33)");
            }
            qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(viewModel.getState(), null, sFMiYaMK94T, 0, 1);
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(((Configuration) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E())).screenHeightDp) * f12);
            sFMiYaMK94T.rJCQt16(2078552069);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new androidx.compose.ui.focus.LksRT6();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.focus.LksRT6 lksRT8 = (androidx.compose.ui.focus.LksRT6) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            float f16 = 16;
            androidx.compose.ui.JQAVH jqavhRjljd6i3 = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavh3, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(f16), 0.0f, 0.0f, 12, null)), 0.0f, 1, null), fQLLw0g3);
            sFMiYaMK94T.rJCQt16(2078563239);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return N1vNRFSd.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhRjljd6i3, false, (Function1) objSgXstV2, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSdOsx7Pl0E3 = osx7Pl0E(qwG7ExJAXYSYCVY);
            sFMiYaMK94T.rJCQt16(-538904993);
            zANB31q = sFMiYaMK94T.aNB31q(viewModel);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV3 = new MY3jR(viewModel);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new MY3jR(viewModel);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            i14 = i12 & 7168;
            zPJpxWz(n1vNRFSdOsx7Pl0E3, lksRT8, (Function1) ((KFunction) objSgXstV3), uiEvent, sFMiYaMK94T, i14 | 48);
            uiEvent = uiEvent;
            sFMiYaMK94T.rJCQt16(-538901374);
            if (osx7Pl0E(qwG7ExJAXYSYCVY).nyeBEo()) {
                aAnYcstIvfTYNl = osx7Pl0E(qwG7ExJAXYSYCVY).ivfTYNl();
                if (aAnYcstIvfTYNl != null) {
                    aAnYcstRGuJugJ = viewModel.get_selectedTag();
                    if (aAnYcstRGuJugJ != null) {
                        strZDWsfFRp = aAnYcstRGuJugJ.zDWsfFRp();
                    } else {
                        strZDWsfFRp = null;
                    }
                } else {
                    aAnYcstRGuJugJ = viewModel.get_selectedTag();
                    if (aAnYcstRGuJugJ != null) {
                        strZDWsfFRp = aAnYcstRGuJugJ.zDWsfFRp();
                    } else {
                        strZDWsfFRp = null;
                    }
                }
                if (strZDWsfFRp != null) {
                    string = StringsKt.trim((CharSequence) strZDWsfFRp).toString();
                } else {
                    string = null;
                }
                String strRtsRj3 = osx7Pl0E(qwG7ExJAXYSYCVY).rtsRj();
                sFMiYaMK94T.rJCQt16(-538889929);
                if (i14 == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zMTWLV = sFMiYaMK94T.mTWLV(string) | z10 | sFMiYaMK94T.aNB31q(viewModel) | sFMiYaMK94T.mTWLV(aAnYcstIvfTYNl);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return N1vNRFSd.oZ7qYn(uiEvent, string, viewModel, aAnYcstIvfTYNl, (IGWlX) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return N1vNRFSd.oZ7qYn(uiEvent, string, viewModel, aAnYcstIvfTYNl, (IGWlX) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                CadWAic.zPJpxWz(aAnYcstIvfTYNl, strRtsRj3, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, (Function1) objSgXstV4, sFMiYaMK94T, 384);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
            f13 = f12;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N1vNRFSd.rjljd6i(f13, viewModel, jqavh2, uiEvent, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oZ7qYn(Function1 function1, String str, AddOrEditTagViewModel addOrEditTagViewModel, net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst, IGWlX reason) {
        String str2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        int i10 = RFQ3AA8.eszJ2B0a[reason.ordinal()];
        if (i10 == 1) {
            str2 = "timedout";
        } else if (i10 == 2) {
            str2 = "clicked ok";
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "clicked x";
        }
        function1.invoke(new net.one97.paytm.passbook.tags.v3.domain.RkdvoZ.LNd998w("edit_tag_success_pop_over", str, str2, false, 8, null));
        addOrEditTagViewModel.aJzbOa5L();
        function1.invoke(new net.one97.paytm.passbook.tags.v3.domain.RkdvoZ.XbU7b(aAnYcst));
        function1.invoke(net.one97.paytm.passbook.tags.v3.domain.RkdvoZ.RFQ3AA8.eszJ2B0a);
        return Unit.INSTANCE;
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd osx7Pl0E(QwG7ExJ qwG7ExJ) {
        return (net.one97.paytm.passbook.tags.v3.N1vNRFSd) qwG7ExJ.getValue();
    }

    public static final Unit qLLw0g(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, androidx.compose.ui.focus.LksRT6 lksRT6, Function1 function1, Function1 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        zPJpxWz(n1vNRFSd, lksRT6, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(float f10, AddOrEditTagViewModel addOrEditTagViewModel, androidx.compose.ui.JQAVH jqavh, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ivfTYNl(f10, addOrEditTagViewModel, jqavh, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(final net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, final androidx.compose.ui.focus.LksRT6 lksRT6, final Function1 function1, final Function1 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1915031660);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(n1vNRFSd) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(lksRT6) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1915031660, i11, -1, "net.one97.paytm.passbook.tags.v3.composables.TagBottomSheetContent (AddOrEditTagScreen.kt:90)");
            }
            androidx.compose.animation.CWlPQz9u.eLbhX59K(null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-713534314, true, new AAnYcst(n1vNRFSd, lksRT6, function1, function2), sFMiYaMK94T, 54), sFMiYaMK94T, 48, 1);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N1vNRFSd.qLLw0g(n1vNRFSd, lksRT6, function1, function2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
