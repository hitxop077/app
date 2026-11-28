package com.paytm.android.pd.tomobilenew.reminders.ui.fragment;

import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.O5Z56VT6;
import androidx.compose.foundation.layout.VI3TfJlk;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.text.ZTkvew3;
import com.paytm.android.pd.common.compose.ZKBAd;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.UjGBKKw;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ Function0 fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ p674w4.LNd998w njNibPNp;
        public final /* synthetic */ androidx.compose.ui.JQAVH pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Function0 vskcqLTQ;
        public final /* synthetic */ Function0 xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public MY3jR(p674w4.LNd998w lNd998w, String str, String str2, String str3, Function0 function0, Function0 function1, Function0 function2, androidx.compose.ui.JQAVH jqavh) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
            this.zYD7SXW6 = str3;
            this.xINpNt2d = function0;
            this.fdmP9GD = function1;
            this.vskcqLTQ = function2;
            this.pz7TsV = jqavh;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-565636516, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.ReminderConfirmationBottomSheet.<anonymous> (ReminderConfirmationBottomSheet.kt:83)");
            }
            SFMiYa.ivfTYNl(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, sFMiYa, 0, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0157  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0114  */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:95:0x011e  */
    /* JADX WARN: Code duplicated, block: B:98:0x014d  */
    public static final void eLbhX59K(final p674w4.LNd998w reminderData, final String titleText, final String primaryButtonText, final String secondaryButtonText, androidx.compose.ui.JQAVH jqavh, final Function0 onPrimaryButtonClicked, final Function0 onSecondaryButtonClicked, final Function0 onCloseClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.JQAVH jqavh3;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(reminderData, "reminderData");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(secondaryButtonText, "secondaryButtonText");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClicked, "onPrimaryButtonClicked");
        Intrinsics.checkNotNullParameter(onSecondaryButtonClicked, "onSecondaryButtonClicked");
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2039987599);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(reminderData) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(titleText) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(primaryButtonText) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(secondaryButtonText) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i16 = i11 & 16;
        if (i16 == 0) {
            if ((i10 & 24576) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(onPrimaryButtonClicked)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i12 |= i13;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(onSecondaryButtonClicked)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i12 |= i14;
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(onCloseClicked)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i12 |= i15;
            }
            if ((4793491 & i12) == 4793490 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(2039987599, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.ReminderConfirmationBottomSheet (ReminderConfirmationBottomSheet.kt:81)");
                }
                Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
                Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-565636516, true, new MY3jR(reminderData, titleText, primaryButtonText, secondaryButtonText, onPrimaryButtonClicked, onSecondaryButtonClicked, onCloseClicked, jqavh5), sFMiYaMK94T, 54), sFMiYaMK94T, 48, 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SFMiYa.zDWsfFRp(reminderData, titleText, primaryButtonText, secondaryButtonText, jqavh4, onPrimaryButtonClicked, onSecondaryButtonClicked, onCloseClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        jqavh2 = jqavh;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(onPrimaryButtonClicked)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i12 |= i13;
        }
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(onSecondaryButtonClicked)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i12 |= i14;
        }
        if ((i11 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.aNB31q(onCloseClicked)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i12 |= i15;
        }
        if ((4793491 & i12) == 4793490) {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(2039987599, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.ReminderConfirmationBottomSheet (ReminderConfirmationBottomSheet.kt:81)");
            }
            Boolean boolAkPTh9t2 = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t2, "isDarkModeEnabled(...)");
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            ZKBAd.aXYSYCVY(boolAkPTh9t2.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-565636516, true, new MY3jR(reminderData, titleText, primaryButtonText, secondaryButtonText, onPrimaryButtonClicked, onSecondaryButtonClicked, onCloseClicked, jqavh6), sFMiYaMK94T, 54), sFMiYaMK94T, 48, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(2039987599, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.ReminderConfirmationBottomSheet (ReminderConfirmationBottomSheet.kt:81)");
            }
            Boolean boolAkPTh9t3 = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t3, "isDarkModeEnabled(...)");
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            ZKBAd.aXYSYCVY(boolAkPTh9t3.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-565636516, true, new MY3jR(reminderData, titleText, primaryButtonText, secondaryButtonText, onPrimaryButtonClicked, onSecondaryButtonClicked, onCloseClicked, jqavh7), sFMiYaMK94T, 54), sFMiYaMK94T, 48, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SFMiYa.zDWsfFRp(reminderData, titleText, primaryButtonText, secondaryButtonText, jqavh4, onPrimaryButtonClicked, onSecondaryButtonClicked, onCloseClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01da  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:111:0x022b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0237  */
    /* JADX WARN: Code duplicated, block: B:115:0x023b  */
    /* JADX WARN: Code duplicated, block: B:118:0x025a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0268  */
    /* JADX WARN: Code duplicated, block: B:123:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:127:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0131  */
    /* JADX WARN: Code duplicated, block: B:93:0x0134  */
    /* JADX WARN: Code duplicated, block: B:96:0x013b  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a9  */
    public static final void ivfTYNl(final p674w4.LNd998w reminderData, final String titleText, final String primaryButtonText, final String secondaryButtonText, final Function0 onPrimaryButtonClicked, final Function0 onSecondaryButtonClicked, final Function0 onCloseClicked, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(reminderData, "reminderData");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(secondaryButtonText, "secondaryButtonText");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClicked, "onPrimaryButtonClicked");
        Intrinsics.checkNotNullParameter(onSecondaryButtonClicked, "onSecondaryButtonClicked");
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2039230356);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = i10 | (sFMiYaMK94T.mTWLV(reminderData) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(titleText) ? 32 : 16;
        }
        int i14 = i12;
        if ((i11 & 4) != 0) {
            i14 |= 384;
            i13 = 16;
        } else {
            i13 = 16;
            if ((i10 & 384) == 0) {
                i14 |= sFMiYaMK94T.mTWLV(primaryButtonText) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i14 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(secondaryButtonText) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i14 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(onPrimaryButtonClicked) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i14 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(onSecondaryButtonClicked) ? 131072 : 65536;
        }
        if ((i11 & 64) != 0) {
            i14 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(onCloseClicked) ? 1048576 : 524288;
        }
        int i15 = 128 & i11;
        if (i15 == 0) {
            if ((12582912 & i10) == 0) {
                jqavh2 = jqavh;
                i14 |= sFMiYaMK94T.mTWLV(jqavh2) ? 8388608 : 4194304;
            }
            if ((i14 & 4793491) == 4793490 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-2039230356, i14, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.ReminderConfirmationBottomSheetContent (ReminderConfirmationBottomSheet.kt:106)");
                }
                float f10 = 20;
                float f11 = i13;
                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.eTQUrp(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface2, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 12, null)), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f11));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null);
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR3, 1.0f, false, 2, null);
                float f12 = 8;
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                int i16 = i14;
                IvVqPzQ.aXYSYCVY(titleText, Db8eU7XV.uYRSwDm(jqavhIvfTYNl, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 11, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i14 >> 3) & 14, 0, 65532);
                O0DWnU.aXYSYCVY(yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.paytm_v3_close_button, sFMiYaMK94T, 6), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_close, sFMiYaMK94T, 0), com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(mY3jR3, false, null, 0L, onCloseClicked, 7, null), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 0, 56);
                sFMiYaMK94T.dUI84();
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                UjGBKKw.c1pvtY(reminderData, mY3jR3, sFMiYaMK94T, (i16 & 14) | 48, 0);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                float f13 = 40;
                androidx.compose.ui.JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.eLbhX59K(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), false, null, 0L, onPrimaryButtonClicked, 7, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), fxz8mb.GU39Hcg.qLLw0g(f11));
                ZTkvew3 zTkvew3EgsKh = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
                long jDUI84 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
                sFMiYa2 = sFMiYaMK94T;
                IvVqPzQ.aXYSYCVY(primaryButtonText, jqavhZPJpxWz, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(zTkvew3EgsKh, jDUI84, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR4.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa2, (i16 >> 6) & 14, 0, 65532);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
                IvVqPzQ.aXYSYCVY(secondaryButtonText, Db8eU7XV.zPJpxWz(androidx.compose.foundation.GU39Hcg.osx7Pl0E(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundNeutralInverse, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), false, null, 0L, onSecondaryButtonClicked, 7, null), fxz8mb.GU39Hcg.qLLw0g(1), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.borderPrimaryStrong, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), fxz8mb.GU39Hcg.qLLw0g(f11)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textPrimaryStrong, sFMiYa2, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR4.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa2, (i16 >> 9) & 14, 0, 65532);
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SFMiYa.osx7Pl0E(reminderData, titleText, primaryButtonText, secondaryButtonText, onPrimaryButtonClicked, onSecondaryButtonClicked, onCloseClicked, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 12582912;
        jqavh2 = jqavh;
        if ((i14 & 4793491) == 4793490) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-2039230356, i14, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.ReminderConfirmationBottomSheetContent (ReminderConfirmationBottomSheet.kt:106)");
            }
            float f14 = 20;
            float f15 = i13;
            androidx.compose.ui.JQAVH jqavhQLLw0g2 = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.eTQUrp(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface2, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, 0.0f, 12, null)), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f15));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a2 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR6.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR6.osx7Pl0E());
            O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR7, 0.0f, 1, null);
            UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR5.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
            function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhIvfTYNl2 = CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR7, 1.0f, false, 2, null);
            float f16 = 8;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            int i17 = i14;
            IvVqPzQ.aXYSYCVY(titleText, Db8eU7XV.uYRSwDm(jqavhIvfTYNl2, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f16), 0.0f, 11, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i14 >> 3) & 14, 0, 65532);
            O0DWnU.aXYSYCVY(yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.paytm_v3_close_button, sFMiYaMK94T, 6), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_close, sFMiYaMK94T, 0), com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(mY3jR7, false, null, 0L, onCloseClicked, 7, null), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 0, 56);
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(f15)), sFMiYaMK94T, 6);
            UjGBKKw.c1pvtY(reminderData, mY3jR7, sFMiYaMK94T, (i17 & 14) | 48, 0);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(f15)), sFMiYaMK94T, 6);
            float f17 = 40;
            androidx.compose.ui.JQAVH jqavhZPJpxWz2 = Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.eLbhX59K(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(Wg91SLQ.oZ7qYn(mY3jR7, 0.0f, 1, null), false, null, 0L, onPrimaryButtonClicked, 7, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f17))), fxz8mb.GU39Hcg.qLLw0g(f15));
            ZTkvew3 zTkvew3EgsKh2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
            long jDUI85 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.aXYSYCVY(primaryButtonText, jqavhZPJpxWz2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(zTkvew3EgsKh2, jDUI85, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR8.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa2, (i17 >> 6) & 14, 0, 65532);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(f16)), sFMiYa2, 6);
            IvVqPzQ.aXYSYCVY(secondaryButtonText, Db8eU7XV.zPJpxWz(androidx.compose.foundation.GU39Hcg.osx7Pl0E(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.oZ7qYn(mY3jR7, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundNeutralInverse, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f17))), false, null, 0L, onSecondaryButtonClicked, 7, null), fxz8mb.GU39Hcg.qLLw0g(1), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.borderPrimaryStrong, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f17))), fxz8mb.GU39Hcg.qLLw0g(f15)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textPrimaryStrong, sFMiYa2, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR8.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa2, (i17 >> 9) & 14, 0, 65532);
            sFMiYa2.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-2039230356, i14, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.ReminderConfirmationBottomSheetContent (ReminderConfirmationBottomSheet.kt:106)");
            }
            float f18 = 20;
            float f19 = i13;
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.eTQUrp(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface2, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(f18), 0.0f, 0.0f, 12, null)), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f19));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a3 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR9.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR10.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR10.dUI84());
            function2AXYSYCVY = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR10.osx7Pl0E());
            O5Z56VT6 o5z56vt8 = O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR11 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(mY3jR11, 0.0f, 1, null);
            UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR9.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
            function0EszJ2B0a2 = mY3jR10.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR10.dUI84());
            function2AXYSYCVY2 = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR10.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhIvfTYNl3 = CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR11, 1.0f, false, 2, null);
            float f110 = 8;
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            int i18 = i14;
            IvVqPzQ.aXYSYCVY(titleText, Db8eU7XV.uYRSwDm(jqavhIvfTYNl3, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f110), 0.0f, 11, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i14 >> 3) & 14, 0, 65532);
            O0DWnU.aXYSYCVY(yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.paytm_v3_close_button, sFMiYaMK94T, 6), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_close, sFMiYaMK94T, 0), com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(mY3jR11, false, null, 0L, onCloseClicked, 7, null), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 0, 56);
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR11, fxz8mb.GU39Hcg.qLLw0g(f19)), sFMiYaMK94T, 6);
            UjGBKKw.c1pvtY(reminderData, mY3jR11, sFMiYaMK94T, (i18 & 14) | 48, 0);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR11, fxz8mb.GU39Hcg.qLLw0g(f19)), sFMiYaMK94T, 6);
            float f111 = 40;
            androidx.compose.ui.JQAVH jqavhZPJpxWz3 = Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.eLbhX59K(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(Wg91SLQ.oZ7qYn(mY3jR11, 0.0f, 1, null), false, null, 0L, onPrimaryButtonClicked, 7, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f111))), fxz8mb.GU39Hcg.qLLw0g(f19));
            ZTkvew3 zTkvew3EgsKh3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
            long jDUI86 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR12 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.aXYSYCVY(primaryButtonText, jqavhZPJpxWz3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(zTkvew3EgsKh3, jDUI86, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR12.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa2, (i18 >> 6) & 14, 0, 65532);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR11, fxz8mb.GU39Hcg.qLLw0g(f110)), sFMiYa2, 6);
            IvVqPzQ.aXYSYCVY(secondaryButtonText, Db8eU7XV.zPJpxWz(androidx.compose.foundation.GU39Hcg.osx7Pl0E(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.oZ7qYn(mY3jR11, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundNeutralInverse, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f111))), false, null, 0L, onSecondaryButtonClicked, 7, null), fxz8mb.GU39Hcg.qLLw0g(1), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.borderPrimaryStrong, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f111))), fxz8mb.GU39Hcg.qLLw0g(f19)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textPrimaryStrong, sFMiYa2, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR12.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa2, (i18 >> 9) & 14, 0, 65532);
            sFMiYa2.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SFMiYa.osx7Pl0E(reminderData, titleText, primaryButtonText, secondaryButtonText, onPrimaryButtonClicked, onSecondaryButtonClicked, onCloseClicked, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit osx7Pl0E(p674w4.LNd998w lNd998w, String str, String str2, String str3, Function0 function0, Function0 function1, Function0 function2, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ivfTYNl(lNd998w, str, str2, str3, function0, function1, function2, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(p674w4.LNd998w lNd998w, String str, String str2, String str3, androidx.compose.ui.JQAVH jqavh, Function0 function0, Function0 function1, Function0 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(lNd998w, str, str2, str3, jqavh, function0, function1, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
