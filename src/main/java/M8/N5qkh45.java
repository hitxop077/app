package M8;

import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class N5qkh45 {
    public static final Unit aXYSYCVY(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.text.QLaNltKD textLayoutResult) {
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        if (textLayoutResult.jdF33N(textLayoutResult.uYRSwDm() - 1)) {
            long jQLLw0g = ((fxz8mb.Jg4Z0Io9) fjjWA4N.getValue()).qLLw0g();
            fxz8mb.XR9Xco.aXYSYCVY(jQLLw0g);
            fjjWA4N.setValue(fxz8mb.Jg4Z0Io9.aXYSYCVY(fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQLLw0g), fxz8mb.Jg4Z0Io9.oZ7qYn(jQLLw0g) * 0.9f)));
        }
        return Unit.INSTANCE;
    }

    public static final Unit bsO5Vo(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit dUI84(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit eLbhX59K(androidx.compose.ui.JQAVH jqavh, String str, long j10, int i10, androidx.compose.ui.text.ZTkvew3 zTkvew3, long j11, int i11, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        rjljd6i(jqavh, str, j10, i10, zTkvew3, j11, i11, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i12 | 1), i13);
        return Unit.INSTANCE;
    }

    public static final Unit eszJ2B0a(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        oZ7qYn(androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), sFMiYa);
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(BankPPSCTATheme bankPPSCTATheme, String str, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.foundation.layout.Q5YIo q5YIo, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        zPJpxWz(bankPPSCTATheme, str, jqavh, zTkvew3, q5YIo, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit jAM6dcNA(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void mTWLV(final BankPPSCTATheme theme, final String label, final androidx.compose.ui.JQAVH modifier, final androidx.compose.ui.text.ZTkvew3 txtStyle, final androidx.compose.foundation.layout.Q5YIo q5YIo, final Function0 onClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.foundation.layout.Q5YIo q5YIo2;
        boolean z10;
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(txtStyle, "txtStyle");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-742493615);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(theme) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(label) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(modifier) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(txtStyle) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            q5YIo2 = q5YIo;
            i11 |= sFMiYaMK94T.mTWLV(q5YIo2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            q5YIo2 = q5YIo;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onClicked) ? 131072 : 65536;
        }
        if ((74899 & i11) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-742493615, i11, -1, "com.paytmbank.ppssdk.view.widget.ChooseSecButton (BankPPSUtilComposeUIs.kt:85)");
            }
            int i12 = UWNdZ28P.eszJ2B0a[theme.ordinal()];
            if (i12 == 1) {
                int i13 = i11;
                sFMiYaMK94T.rJCQt16(-1926770669);
                int i14 = PxxW8Q1.bank_pps_color_00b8f5;
                sFMiYaMK94T.rJCQt16(-477787436);
                z10 = (i13 & 458752) == 131072;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: M8.RZwu3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N5qkh45.oyaOvpOs(onClicked);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                int i15 = ((i13 >> 3) & 14) | 48;
                int i16 = i13 << 3;
                rJCQt16(label, 50, i14, modifier, txtStyle, q5YIo, function0, sFMiYaMK94T, i15 | (i16 & 7168) | (i16 & 57344) | (i16 & 458752));
                sFMiYaMK94T.uYRSwDm();
            } else if (i12 != 2) {
                sFMiYaMK94T.rJCQt16(-1926050508);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1926390640);
                int i17 = i11;
                int i18 = PxxW8Q1.bank_pps_color_00b8f5;
                sFMiYaMK94T.rJCQt16(-477775084);
                z10 = (i17 & 458752) == 131072;
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: M8.ZbNvtLI
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N5qkh45.n84TFkA9(onClicked);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i19 = ((i17 >> 3) & 14) | 48;
                int i20 = i17 << 3;
                qLLw0g(label, 50, i18, modifier, txtStyle, q5YIo2, (Function0) objSgXstV2, sFMiYaMK94T, (57344 & i20) | i19 | (i20 & 7168) | (i20 & 458752));
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.SggC3CNl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N5qkh45.uTIfLNK0(theme, label, modifier, txtStyle, q5YIo, onClicked, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n84TFkA9(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(final int i10, androidx.compose.runtime.SFMiYa sFMiYa) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1029079211);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1029079211, i10, -1, "com.paytmbank.ppssdk.view.widget.DrawDashedLine (BankPPSUtilComposeUIs.kt:240)");
            }
            final androidx.compose.ui.graphics.C0PPI c0ppiEszJ2B0a = androidx.compose.ui.graphics.C0PPI.eszJ2B0a.eszJ2B0a(new float[]{10.0f, 10.0f}, 0.0f);
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(1));
            sFMiYaMK94T.rJCQt16(-2059631060);
            boolean zANB31q = sFMiYaMK94T.aNB31q(c0ppiEszJ2B0a);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: M8.F0vTb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return N5qkh45.zDWsfFRp(c0ppiEszJ2B0a, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhRjljd6i, (Function1) objSgXstV, sFMiYaMK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.SvuYQNU
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N5qkh45.eszJ2B0a(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit osx7Pl0E(String str, int i10, int i11, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.foundation.layout.Q5YIo q5YIo, Function0 function0, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        qLLw0g(str, i10, i11, jqavh, zTkvew3, q5YIo, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i12 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final long q1ORKN(int i10, androidx.compose.runtime.SFMiYa sFMiYa) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1108702613, 0, -1, "com.paytmbank.ppssdk.view.widget.fontDimensionResource (BankPPSUtilComposeUIs.kt:41)");
        }
        long jOZ7qYn = fxz8mb.XR9Xco.oZ7qYn(yse280u.XbU7b.eszJ2B0a(i10, sFMiYa, 0));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jOZ7qYn;
    }

    public static final void qLLw0g(final String label, final int i10, final int i11, final androidx.compose.ui.JQAVH modifier, final androidx.compose.ui.text.ZTkvew3 txtStyle, final androidx.compose.foundation.layout.Q5YIo q5YIo, final Function0 onClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i12) {
        int i13;
        int i14;
        boolean z10;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(txtStyle, "txtStyle");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1793943195);
        if ((i12 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(label) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 = i10;
            i13 |= sFMiYaMK94T.n84TFkA9(i14) ? 32 : 16;
        } else {
            i14 = i10;
        }
        if ((i12 & 384) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i11) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(modifier) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 24576) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(txtStyle) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i12) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(q5YIo) ? 131072 : 65536;
        }
        if ((1572864 & i12) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(onClicked) ? 1048576 : 524288;
        }
        if ((599187 & i13) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1793943195, i13, -1, "com.paytmbank.ppssdk.view.widget.ButtonWithRoundedCorner (BankPPSUtilComposeUIs.kt:202)");
            }
            if (q5YIo != null) {
                sFMiYaMK94T.rJCQt16(188617513);
                r11p5ikb.W7Cnq5 w7Cnq5EszJ2B0a = r11p5ikb.GU39Hcg.eszJ2B0a(i14);
                int i15 = i13 >> 6;
                androidx.compose.material.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.compose.material.XbU7b.eszJ2B0a.eszJ2B0a(yse280u.AAnYcst.eszJ2B0a(i11, sFMiYaMK94T, i15 & 14), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), 0L, 0L, sFMiYaMK94T, (androidx.compose.material.XbU7b.q1ORKN << 12) | 48, 12);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.rJCQt16(1253011890);
                z10 = (i13 & 3670016) == 1048576;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: M8.LQxb1W8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N5qkh45.dUI84(onClicked);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material.GU39Hcg.eszJ2B0a((Function0) objSgXstV, modifier, false, null, null, w7Cnq5EszJ2B0a, null, n1vNRFSdEszJ2B0a, q5YIo, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1573840560, true, new Vaeqw(label, txtStyle), sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 112) | 805330944 | ((i13 << 9) & 234881024), 76);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(189154743);
                r11p5ikb.W7Cnq5 w7Cnq5EszJ2B0a2 = r11p5ikb.GU39Hcg.eszJ2B0a(i10);
                int i16 = i13;
                int i17 = i16 >> 6;
                androidx.compose.material.N1vNRFSd n1vNRFSdEszJ2B0a2 = androidx.compose.material.XbU7b.eszJ2B0a.eszJ2B0a(yse280u.AAnYcst.eszJ2B0a(i11, sFMiYaMK94T, i17 & 14), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), 0L, 0L, sFMiYaMK94T, (androidx.compose.material.XbU7b.q1ORKN << 12) | 48, 12);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.rJCQt16(1253029266);
                z10 = (i16 & 3670016) == 1048576;
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: M8.ZNtCTIY
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N5qkh45.yxejkub(onClicked);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material.GU39Hcg.eszJ2B0a((Function0) objSgXstV2, modifier, false, null, null, w7Cnq5EszJ2B0a2, null, n1vNRFSdEszJ2B0a2, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-325142023, true, new VsPVe(label, txtStyle), sFMiYaMK94T, 54), sFMiYaMK94T, (i17 & 112) | 805330944, 332);
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.JdrFMi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N5qkh45.osx7Pl0E(label, i10, i11, modifier, txtStyle, q5YIo, onClicked, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void rJCQt16(final String label, final int i10, final int i11, final androidx.compose.ui.JQAVH modifier, final androidx.compose.ui.text.ZTkvew3 txtStyle, final androidx.compose.foundation.layout.Q5YIo q5YIo, final Function0 onClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i12) {
        int i13;
        int i14;
        boolean z10;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(txtStyle, "txtStyle");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(913129955);
        if ((i12 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(label) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 = i10;
            i13 |= sFMiYaMK94T.n84TFkA9(i14) ? 32 : 16;
        } else {
            i14 = i10;
        }
        if ((i12 & 384) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i11) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(modifier) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 24576) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(txtStyle) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i12) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(q5YIo) ? 131072 : 65536;
        }
        if ((1572864 & i12) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(onClicked) ? 1048576 : 524288;
        }
        if ((599187 & i13) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(913129955, i13, -1, "com.paytmbank.ppssdk.view.widget.OutlinedStrokeButton (BankPPSUtilComposeUIs.kt:158)");
            }
            if (q5YIo != null) {
                sFMiYaMK94T.rJCQt16(-118714819);
                int i15 = i13 >> 6;
                int i16 = i15 & 14;
                int i17 = i13;
                androidx.compose.foundation.JQAVH jqavhEszJ2B0a = androidx.compose.foundation.Lx1jI.eszJ2B0a(fxz8mb.GU39Hcg.qLLw0g(1), yse280u.AAnYcst.eszJ2B0a(i11, sFMiYaMK94T, i16));
                r11p5ikb.W7Cnq5 w7Cnq5EszJ2B0a = r11p5ikb.GU39Hcg.eszJ2B0a(i14);
                androidx.compose.material.N1vNRFSd n1vNRFSdOZ7qYn = androidx.compose.material.XbU7b.eszJ2B0a.oZ7qYn(0L, yse280u.AAnYcst.eszJ2B0a(i11, sFMiYaMK94T, i16), 0L, sFMiYaMK94T, androidx.compose.material.XbU7b.q1ORKN << 9, 5);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.rJCQt16(-696564248);
                z10 = (i17 & 3670016) == 1048576;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: M8.Wn5N6LvC
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N5qkh45.bsO5Vo(onClicked);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material.GU39Hcg.eLbhX59K((Function0) objSgXstV, modifier, false, null, null, w7Cnq5EszJ2B0a, jqavhEszJ2B0a, n1vNRFSdOZ7qYn, q5YIo, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1992258634, true, new MYv3LMK(i11, label, txtStyle), sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 112) | 805306368 | ((i17 << 9) & 234881024), 28);
                sFMiYaMK94T.uYRSwDm();
            } else {
                int i18 = i13;
                sFMiYaMK94T.rJCQt16(-118028634);
                int i19 = i18 >> 6;
                int i20 = i19 & 14;
                androidx.compose.foundation.JQAVH jqavhEszJ2B0a2 = androidx.compose.foundation.Lx1jI.eszJ2B0a(fxz8mb.GU39Hcg.qLLw0g(1), yse280u.AAnYcst.eszJ2B0a(i11, sFMiYaMK94T, i20));
                r11p5ikb.W7Cnq5 w7Cnq5EszJ2B0a2 = r11p5ikb.GU39Hcg.eszJ2B0a(i10);
                androidx.compose.material.N1vNRFSd n1vNRFSdOZ7qYn2 = androidx.compose.material.XbU7b.eszJ2B0a.oZ7qYn(0L, yse280u.AAnYcst.eszJ2B0a(i11, sFMiYaMK94T, i20), 0L, sFMiYaMK94T, androidx.compose.material.XbU7b.q1ORKN << 9, 5);
                sFMiYaMK94T.rJCQt16(-696542040);
                z10 = (i18 & 3670016) == 1048576;
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: M8.ZDPWXd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N5qkh45.sMxPLer(onClicked);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material.GU39Hcg.eLbhX59K((Function0) objSgXstV2, modifier, false, null, null, w7Cnq5EszJ2B0a2, jqavhEszJ2B0a2, n1vNRFSdOZ7qYn2, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1335843981, true, new PwmNtje(label, i11), sFMiYaMK94T, 54), sFMiYaMK94T, (i19 & 112) | 805306368, 284);
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.MOQYNQe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N5qkh45.uYRSwDm(label, i10, i11, modifier, txtStyle, q5YIo, onClicked, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0145  */
    /* JADX WARN: Code duplicated, block: B:109:0x014a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0156  */
    /* JADX WARN: Code duplicated, block: B:115:0x016e  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:121:0x0200  */
    /* JADX WARN: Code duplicated, block: B:125:0x0210  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123  */
    /* JADX WARN: Code duplicated, block: B:99:0x012a  */
    public static final void rjljd6i(androidx.compose.ui.JQAVH jqavh, final String text, long j10, int i10, final androidx.compose.ui.text.ZTkvew3 textStyle, long j11, int i11, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13) {
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        long j12;
        int iEszJ2B0a;
        int i15;
        long jUYRSwDm;
        int i16;
        int i17;
        int i18;
        long jDUI84;
        int i19;
        long j13;
        long j14;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        final long j15;
        final int i20;
        final int i21;
        final long j16;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        int i22;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1064512146);
        int i23 = i13 & 1;
        if (i23 != 0) {
            i14 = i12 | 6;
            jqavh2 = jqavh;
        } else if ((i12 & 6) == 0) {
            jqavh2 = jqavh;
            i14 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i12;
        } else {
            jqavh2 = jqavh;
            i14 = i12;
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(text) ? 32 : 16;
        }
        int i24 = i13 & 4;
        if (i24 == 0) {
            if ((i12 & 384) == 0) {
                j12 = j10;
                i14 |= sFMiYaMK94T.bsO5Vo(j12) ? 256 : 128;
            }
            if ((i12 & 3072) == 0) {
                if ((i13 & 8) == 0) {
                    iEszJ2B0a = i10;
                    if (sFMiYaMK94T.n84TFkA9(iEszJ2B0a)) {
                        i22 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    }
                    i14 |= i22;
                } else {
                    iEszJ2B0a = i10;
                }
                i22 = RedirectTrail.MAX_SERIALIZED_LEN;
                i14 |= i22;
            } else {
                iEszJ2B0a = i10;
            }
            if ((i13 & 16) != 0) {
                i14 |= 24576;
            } else if ((i12 & 24576) == 0) {
                if (sFMiYaMK94T.mTWLV(textStyle)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i14 |= i15;
            }
            if ((196608 & i12) == 0) {
                if ((i13 & 32) == 0) {
                    jUYRSwDm = j11;
                    int i25 = sFMiYaMK94T.bsO5Vo(jUYRSwDm) ? 131072 : 65536;
                    i14 |= i25;
                } else {
                    jUYRSwDm = j11;
                }
                i14 |= i25;
            } else {
                jUYRSwDm = j11;
            }
            i16 = i13 & 64;
            if (i16 != 0) {
                i14 |= 1572864;
                i17 = i11;
            } else {
                i17 = i11;
                if ((i12 & 1572864) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i17)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i14 |= i18;
                }
            }
            if ((i14 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if (i23 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i24 != 0) {
                        jDUI84 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84();
                    } else {
                        jDUI84 = j12;
                    }
                    if ((i13 & 8) != 0) {
                        i14 &= -7169;
                        iEszJ2B0a = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                    }
                    if ((i13 & 32) != 0) {
                        jUYRSwDm = textStyle.uYRSwDm();
                        i14 &= -458753;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i17;
                    }
                    j13 = jDUI84;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i13 & 8) != 0) {
                        i14 &= -7169;
                    }
                    if ((i13 & 32) != 0) {
                        i14 &= -458753;
                    }
                    i19 = i17;
                    j13 = j12;
                }
                int i26 = iEszJ2B0a;
                j14 = jUYRSwDm;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1064512146, i14, -1, "com.paytmbank.ppssdk.view.widget.ResponsiveText (BankPPSUtilComposeUIs.kt:52)");
                }
                sFMiYaMK94T.rJCQt16(1041766940);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(j14), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                long jQLLw0g = ((fxz8mb.Jg4Z0Io9) fjjWA4N.getValue()).qLLw0g();
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN = textStyle.q1ORKN();
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub = textStyle.yxejkub();
                androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt16 = textStyle.rJCQt16();
                long jN84TFkA9 = textStyle.n84TFkA9();
                int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.text.style.JQAVH jqavhOZ7qYn = androidx.compose.ui.text.style.JQAVH.oZ7qYn(i26);
                sFMiYaMK94T.rJCQt16(1041781823);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: M8.LoWAB
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return N5qkh45.aXYSYCVY(fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                jqavh3 = jqavh4;
                androidx.compose.material.HTDmd.aXYSYCVY(text, jqavh3, j13, jQLLw0g, iMpOqqnYxejkub, zKBAdRJCQt16, vI3TfJlkQ1ORKN, 0L, null, jqavhOZ7qYn, jN84TFkA9, iAXYSYCVY, false, i19, 0, (Function1) objSgXstV2, null, sFMiYa2, ((i14 >> 3) & 14) | ((i14 << 3) & 112) | (i14 & 896) | ((i14 << 18) & 1879048192), ((i14 >> 9) & 7168) | 196656, p497q7.SFMiYa.SMS_UPLOAD_FREQUENCY);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j15 = j13;
                i20 = i19;
                i21 = i26;
                j16 = j14;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                i20 = i17;
                jqavh3 = jqavh2;
                j15 = j12;
                i21 = iEszJ2B0a;
                j16 = jUYRSwDm;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.QBYFX
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return N5qkh45.eLbhX59K(jqavh3, text, j15, i21, textStyle, j16, i20, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 384;
        j12 = j10;
        if ((i12 & 3072) == 0) {
            if ((i13 & 8) == 0) {
                iEszJ2B0a = i10;
                if (sFMiYaMK94T.n84TFkA9(iEszJ2B0a)) {
                    i22 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                }
                i14 |= i22;
            } else {
                iEszJ2B0a = i10;
            }
            i22 = RedirectTrail.MAX_SERIALIZED_LEN;
            i14 |= i22;
        } else {
            iEszJ2B0a = i10;
        }
        if ((i13 & 16) != 0) {
            i14 |= 24576;
        } else if ((i12 & 24576) == 0) {
            if (sFMiYaMK94T.mTWLV(textStyle)) {
                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i15 = 8192;
            }
            i14 |= i15;
        }
        if ((196608 & i12) == 0) {
            if ((i13 & 32) == 0) {
                jUYRSwDm = j11;
                if (sFMiYaMK94T.bsO5Vo(jUYRSwDm)) {
                }
                i14 |= i25;
            } else {
                jUYRSwDm = j11;
            }
            i14 |= i25;
        } else {
            jUYRSwDm = j11;
        }
        i16 = i13 & 64;
        if (i16 != 0) {
            i14 |= 1572864;
            i17 = i11;
        } else {
            i17 = i11;
            if ((i12 & 1572864) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i17)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i14 |= i18;
            }
        }
        if ((i14 & 599187) == 599186) {
            sFMiYaMK94T.fIz14cTt();
            if ((i12 & 1) != 0) {
                if (i23 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i24 != 0) {
                    jDUI84 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84();
                } else {
                    jDUI84 = j12;
                }
                if ((i13 & 8) != 0) {
                    i14 &= -7169;
                    iEszJ2B0a = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                }
                if ((i13 & 32) != 0) {
                    jUYRSwDm = textStyle.uYRSwDm();
                    i14 &= -458753;
                }
                if (i16 != 0) {
                    i19 = 1;
                } else {
                    i19 = i17;
                }
                j13 = jDUI84;
            } else {
                if (i23 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i24 != 0) {
                    jDUI84 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84();
                } else {
                    jDUI84 = j12;
                }
                if ((i13 & 8) != 0) {
                    i14 &= -7169;
                    iEszJ2B0a = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                }
                if ((i13 & 32) != 0) {
                    jUYRSwDm = textStyle.uYRSwDm();
                    i14 &= -458753;
                }
                if (i16 != 0) {
                    i19 = 1;
                } else {
                    i19 = i17;
                }
                j13 = jDUI84;
            }
            int i27 = iEszJ2B0a;
            j14 = jUYRSwDm;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1064512146, i14, -1, "com.paytmbank.ppssdk.view.widget.ResponsiveText (BankPPSUtilComposeUIs.kt:52)");
            }
            sFMiYaMK94T.rJCQt16(1041766940);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(j14), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            long jQLLw0g2 = ((fxz8mb.Jg4Z0Io9) fjjWA4N.getValue()).qLLw0g();
            androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN2 = textStyle.q1ORKN();
            androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub2 = textStyle.yxejkub();
            androidx.compose.ui.JQAVH jqavh5 = jqavh2;
            androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt17 = textStyle.rJCQt16();
            long jN84TFkA10 = textStyle.n84TFkA9();
            int iAXYSYCVY2 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.text.style.JQAVH jqavhOZ7qYn2 = androidx.compose.ui.text.style.JQAVH.oZ7qYn(i27);
            sFMiYaMK94T.rJCQt16(1041781823);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: M8.LoWAB
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return N5qkh45.aXYSYCVY(fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh5;
            androidx.compose.material.HTDmd.aXYSYCVY(text, jqavh3, j13, jQLLw0g2, iMpOqqnYxejkub2, zKBAdRJCQt17, vI3TfJlkQ1ORKN2, 0L, null, jqavhOZ7qYn2, jN84TFkA10, iAXYSYCVY2, false, i19, 0, (Function1) objSgXstV2, null, sFMiYa2, ((i14 >> 3) & 14) | ((i14 << 3) & 112) | (i14 & 896) | ((i14 << 18) & 1879048192), ((i14 >> 9) & 7168) | 196656, p497q7.SFMiYa.SMS_UPLOAD_FREQUENCY);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j15 = j13;
            i20 = i19;
            i21 = i27;
            j16 = j14;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i12 & 1) != 0) {
                if (i23 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i24 != 0) {
                    jDUI84 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84();
                } else {
                    jDUI84 = j12;
                }
                if ((i13 & 8) != 0) {
                    i14 &= -7169;
                    iEszJ2B0a = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                }
                if ((i13 & 32) != 0) {
                    jUYRSwDm = textStyle.uYRSwDm();
                    i14 &= -458753;
                }
                if (i16 != 0) {
                    i19 = 1;
                } else {
                    i19 = i17;
                }
                j13 = jDUI84;
            } else {
                if (i23 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i24 != 0) {
                    jDUI84 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84();
                } else {
                    jDUI84 = j12;
                }
                if ((i13 & 8) != 0) {
                    i14 &= -7169;
                    iEszJ2B0a = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                }
                if ((i13 & 32) != 0) {
                    jUYRSwDm = textStyle.uYRSwDm();
                    i14 &= -458753;
                }
                if (i16 != 0) {
                    i19 = 1;
                } else {
                    i19 = i17;
                }
                j13 = jDUI84;
            }
            int i28 = iEszJ2B0a;
            j14 = jUYRSwDm;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1064512146, i14, -1, "com.paytmbank.ppssdk.view.widget.ResponsiveText (BankPPSUtilComposeUIs.kt:52)");
            }
            sFMiYaMK94T.rJCQt16(1041766940);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(j14), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            long jQLLw0g3 = ((fxz8mb.Jg4Z0Io9) fjjWA4N.getValue()).qLLw0g();
            androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN3 = textStyle.q1ORKN();
            androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub3 = textStyle.yxejkub();
            androidx.compose.ui.JQAVH jqavh6 = jqavh2;
            androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt18 = textStyle.rJCQt16();
            long jN84TFkA11 = textStyle.n84TFkA9();
            int iAXYSYCVY3 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.text.style.JQAVH jqavhOZ7qYn3 = androidx.compose.ui.text.style.JQAVH.oZ7qYn(i28);
            sFMiYaMK94T.rJCQt16(1041781823);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: M8.LoWAB
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return N5qkh45.aXYSYCVY(fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh6;
            androidx.compose.material.HTDmd.aXYSYCVY(text, jqavh3, j13, jQLLw0g3, iMpOqqnYxejkub3, zKBAdRJCQt18, vI3TfJlkQ1ORKN3, 0L, null, jqavhOZ7qYn3, jN84TFkA11, iAXYSYCVY3, false, i19, 0, (Function1) objSgXstV2, null, sFMiYa2, ((i14 >> 3) & 14) | ((i14 << 3) & 112) | (i14 & 896) | ((i14 << 18) & 1879048192), ((i14 >> 9) & 7168) | 196656, p497q7.SFMiYa.SMS_UPLOAD_FREQUENCY);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j15 = j13;
            i20 = i19;
            i21 = i28;
            j16 = j14;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.QBYFX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N5qkh45.eLbhX59K(jqavh3, text, j15, i21, textStyle, j16, i20, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rtsRj(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(BankPPSCTATheme bankPPSCTATheme, String str, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.foundation.layout.Q5YIo q5YIo, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        mTWLV(bankPPSCTATheme, str, jqavh, zTkvew3, q5YIo, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(String str, int i10, int i11, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.foundation.layout.Q5YIo q5YIo, Function0 function0, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        rJCQt16(str, i10, i11, jqavh, zTkvew3, q5YIo, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i12 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(androidx.compose.ui.graphics.C0PPI c0ppi, androidx.compose.ui.graphics.drawscope.XbU7b Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        androidx.compose.ui.graphics.drawscope.XbU7b.pXVfQS(Canvas, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(PxxW8Q1.bank_pps_color_divider_21101010), fu36n3.GU39Hcg.eszJ2B0a(0.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(Canvas.eszJ2B0a()), 0.0f), 0.0f, 0, c0ppi, 0.0f, null, 0, 472, null);
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(final BankPPSCTATheme theme, final String label, final androidx.compose.ui.JQAVH modifier, final androidx.compose.ui.text.ZTkvew3 txtStyle, final androidx.compose.foundation.layout.Q5YIo q5YIo, final Function0 onClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.foundation.layout.Q5YIo q5YIo2;
        boolean z10;
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(txtStyle, "txtStyle");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-874709886);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(theme) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(label) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(modifier) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(txtStyle) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            q5YIo2 = q5YIo;
            i11 |= sFMiYaMK94T.mTWLV(q5YIo2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            q5YIo2 = q5YIo;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onClicked) ? 131072 : 65536;
        }
        if ((74899 & i11) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-874709886, i11, -1, "com.paytmbank.ppssdk.view.widget.ChoosePrimaryButton (BankPPSUtilComposeUIs.kt:125)");
            }
            int i12 = UWNdZ28P.eszJ2B0a[theme.ordinal()];
            if (i12 == 3) {
                int i13 = i11;
                sFMiYaMK94T.rJCQt16(-1158162165);
                int i14 = PxxW8Q1.bank_pps_color_00b8f5;
                sFMiYaMK94T.rJCQt16(932479429);
                z10 = (i13 & 458752) == 131072;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: M8.FLPyF60W
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N5qkh45.jAM6dcNA(onClicked);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                int i15 = ((i13 >> 3) & 14) | 48;
                int i16 = i13 << 3;
                rJCQt16(label, 15, i14, modifier, txtStyle, q5YIo, function0, sFMiYaMK94T, i15 | (i16 & 7168) | (i16 & 57344) | (i16 & 458752));
                sFMiYaMK94T.uYRSwDm();
            } else if (i12 != 4) {
                sFMiYaMK94T.rJCQt16(-1157468509);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1157799992);
                int i17 = i11;
                int i18 = PxxW8Q1.bank_pps_color_00b8f5;
                sFMiYaMK94T.rJCQt16(932491205);
                z10 = (i17 & 458752) == 131072;
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: M8.EknO3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N5qkh45.rtsRj(onClicked);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i19 = ((i17 >> 3) & 14) | 48;
                int i20 = i17 << 3;
                qLLw0g(label, 15, i18, modifier, txtStyle, q5YIo2, (Function0) objSgXstV2, sFMiYaMK94T, (i20 & 7168) | i19 | (i20 & 57344) | (i20 & 458752));
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.D49PXsbM
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N5qkh45.ivfTYNl(theme, label, modifier, txtStyle, q5YIo, onClicked, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
