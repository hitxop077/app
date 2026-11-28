package com.paytm.android.pd.tomobilenew.compose.ui;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p524r4.CTAConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class I1KGSb0S {
    public static final List jAM6dcNA(List list, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((CTAConfig) obj).getShow(), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!Intrinsics.areEqual(((CTAConfig) obj2).getCta(), CTAConfig.FAVOURITE_CTA) || z10) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (!Intrinsics.areEqual(((CTAConfig) obj3).getCta(), CTAConfig.REMINDER_CTA) || z11) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    public static final Unit mTWLV(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(final androidx.compose.ui.JQAVH modifier, final int i10, final String text, final boolean z10, final boolean z11, final Function0 onClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        int i13;
        float f10;
        int i14;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1404317415);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(text) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onClick) ? 131072 : 65536;
        }
        if ((74899 & i12) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1404317415, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.ActionRow (LongPressSheet.kt:234)");
            }
            float f11 = 16;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(modifier, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11));
            sFMiYaMK94T.rJCQt16(-2017398561);
            boolean z12 = (458752 & i12) == 131072;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.AfGFIA
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return I1KGSb0S.rjljd6i(onClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOZ7qYn = com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(jqavhZPJpxWz, false, null, 0L, (Function0) objSgXstV, 7, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            if (z11) {
                sFMiYaMK94T.rJCQt16(1810508042);
                f10 = f11;
                i14 = 0;
                i13 = i12;
                androidx.compose.material3.ZQB7k.aXYSYCVY(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(24)), "actionProgressIndicator"), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(2), 0L, 0, sFMiYaMK94T, 390, 24);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.uYRSwDm();
            } else {
                i13 = i12;
                f10 = f11;
                i14 = 0;
                sFMiYaMK94T.rJCQt16(1810869440);
                androidx.compose.material3.Qq2TyU2J.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i10, sFMiYaMK94T, (i13 >> 3) & 14), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(24)), "actionIcon"), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 432, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), "actionText");
            androidx.compose.ui.text.ZTkvew3 zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
            long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(i14);
            int i15 = Kc.AAnYcst.textNeutralStrong;
            int i16 = (i13 >> 6) & 14;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavhEszJ2B0a, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3ELbhX59K, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i15, sFMiYaMK94T, i14), 0L, null, null, null, null, null, jRjljd6i, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYa2, i16, 3120, 55292);
            sFMiYaMK94T = sFMiYa2;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(-1188483172);
            if (z10) {
                androidx.compose.material3.Qq2TyU2J.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_right, sFMiYaMK94T, 0), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(24)), "actionChevron"), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i15, sFMiYaMK94T, 0), sFMiYaMK94T, 432, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.RNKsLmd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return I1KGSb0S.zPJpxWz(modifier, i10, text, z10, z11, onClick, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(String str, String str2, String str3, boolean z10, ComposeList composeList, boolean z11, boolean z12, boolean z13, Function0 function0, Function0 function1, Function0 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        qLLw0g(str, str2, str3, z10, composeList, z11, z12, z13, function0, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11));
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(final String name, final String imageUrl, final String initials, final boolean z10, final ComposeList ctaList, final boolean z11, final boolean z12, final boolean z13, final Function0 onFavouritesActionClicked, final Function0 onSetReminder, final Function0 onCloseClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        boolean z14;
        boolean z15;
        int i13;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(ctaList, "ctaList");
        Intrinsics.checkNotNullParameter(onFavouritesActionClicked, "onFavouritesActionClicked");
        Intrinsics.checkNotNullParameter(onSetReminder, "onSetReminder");
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-955152689);
        if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(name) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(imageUrl) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(initials) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            z14 = z10;
            i12 |= sFMiYaMK94T.rtsRj(z14) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        } else {
            z14 = z10;
        }
        if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(ctaList) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            z15 = z11;
            i12 |= sFMiYaMK94T.rtsRj(z15) ? 131072 : 65536;
        } else {
            z15 = z11;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z12) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z13) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onFavouritesActionClicked) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onSetReminder) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (sFMiYaMK94T.aNB31q(onCloseClicked) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i12 & 306783379) == 306783378 && (i13 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-955152689, i12, i13, "com.paytm.android.pd.tomobilenew.compose.ui.LongPressSheet (LongPressSheet.kt:57)");
            }
            int i14 = i13;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface3, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 12, null));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            uTIfLNK0(name, imageUrl, initials, z14, ctaList, z15, z12, z13, onFavouritesActionClicked, onSetReminder, onCloseClicked, sFMiYaMK94T, 2147483646 & i12, i14 & 14);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.ItX6BnZf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return I1KGSb0S.q1ORKN(name, imageUrl, initials, z10, ctaList, z11, z12, z13, onFavouritesActionClicked, onSetReminder, onCloseClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rJCQt16(String str, String str2, String str3, boolean z10, ComposeList composeList, boolean z11, boolean z12, boolean z13, Function0 function0, Function0 function1, Function0 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uTIfLNK0(str, str2, str3, z10, composeList, z11, z12, z13, function0, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11));
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void uTIfLNK0(final String name, final String imageUrl, final String initials, final boolean z10, ComposeList composeList, boolean z11, final boolean z12, boolean z13, final Function0 onFavouritesActionClicked, final Function0 onSetReminder, final Function0 onCloseClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.runtime.SFMiYa sFMiYa2;
        boolean z14;
        boolean z15;
        ComposeList ctaList = composeList;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(ctaList, "ctaList");
        Intrinsics.checkNotNullParameter(onFavouritesActionClicked, "onFavouritesActionClicked");
        Intrinsics.checkNotNullParameter(onSetReminder, "onSetReminder");
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1561445474);
        int i12 = (i10 & 6) == 0 ? (sFMiYaMK94T.mTWLV(name) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(imageUrl) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(initials) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(ctaList) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z11) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z12) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z13) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onFavouritesActionClicked) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onSetReminder) ? 536870912 : 268435456;
        }
        int i13 = (i11 & 6) == 0 ? i11 | (sFMiYaMK94T.aNB31q(onCloseClicked) ? 4 : 2) : i11;
        if ((i12 & 306783379) == 306783378 && (i13 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            z14 = z11;
            z15 = z13;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1561445474, i12, i13, "com.paytm.android.pd.tomobilenew.compose.ui.LongPressSheetContent (LongPressSheet.kt:96)");
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR.dUI84();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI84, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-465125671);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.paytm_v3_close_button, sFMiYaMK94T, 0);
            long jDUI84 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, 0);
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_close, sFMiYaMK94T, 0);
            float f10 = 24;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10));
            sFMiYaMK94T.rJCQt16(-14997726);
            boolean z16 = (i13 & 14) == 4;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z16 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return I1KGSb0S.mTWLV(onCloseClicked);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.Qq2TyU2J.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, o5z56vt6.eLbhX59K(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(jqavhJAM6dcNA, false, null, 0L, (Function0) objSgXstV, 7, null), mY3jR.zPJpxWz()), jDUI84, sFMiYaMK94T, 0, 0);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.dUI84(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR2);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            int i14 = i12;
            com.paytm.android.pd.common.compose.BgOcqi.dUI84(mY3jR2, name, initials, imageUrl, fxz8mb.GU39Hcg.qLLw0g(64), null, 0L, false, null, null, sFMiYaMK94T, ((i12 << 3) & 112) | 24582 | (i12 & 896) | ((i12 << 6) & 7168), 992);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(name, S9Hj6Bxi.eszJ2B0a(mY3jR2, "longPressSheetName"), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.rjljd6i(0), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, (i14 & 14) | 48, 3120, 55292);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
            if (composeList.isEmpty()) {
                sFMiYa2.uYRSwDm();
                ctaList = composeList;
                z14 = z11;
                z15 = z13;
            } else {
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralInverse, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.qLLw0g(), sFMiYa2, 0);
                int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhELbhX59K);
                Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                ctaList = composeList;
                z14 = z11;
                z15 = z13;
                List listJAM6dcNA = jAM6dcNA(ctaList, z14, z15);
                sFMiYa2.rJCQt16(1798627606);
                int i15 = 0;
                for (Object obj : listJAM6dcNA) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String cta = ((CTAConfig) obj).getCta();
                    if (Intrinsics.areEqual(cta, CTAConfig.FAVOURITE_CTA)) {
                        sFMiYa2.rJCQt16(1746589099);
                        final String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(z10 ? p760z3.VI3TfJlk.pd_new_suggestion_remove_from_favourites : p760z3.VI3TfJlk.pd_new_suggestion_add_to_favourites, sFMiYa2, 0);
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "favouritesActionRow");
                        sFMiYa2.rJCQt16(-774926637);
                        boolean zMTWLV = sFMiYa2.mTWLV(strAXYSYCVY2);
                        Object objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.ZKBAd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return I1KGSb0S.uYRSwDm(strAXYSYCVY2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhEszJ2B0a, true, (Function1) objSgXstV2), z10 ? Kc.N1vNRFSd.ic_star_slash : Kc.N1vNRFSd.star_off, strAXYSYCVY2, false, z12, onFavouritesActionClicked, sFMiYa2, ((i14 >> 6) & 57344) | 3072 | (458752 & (i14 >> 9)));
                        sFMiYa2.uYRSwDm();
                    } else {
                        if (Intrinsics.areEqual(cta, CTAConfig.REMINDER_CTA)) {
                            sFMiYa2.rJCQt16(1747625522);
                            final String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_new_suggestion_set_a_reminder, sFMiYa2, 0);
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "setReminderActionRow");
                            sFMiYa2.rJCQt16(-774897573);
                            boolean zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY3);
                            Object objSgXstV3 = sFMiYa2.sgXstV();
                            if (zMTWLV2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.EY5bX
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return I1KGSb0S.yxejkub(strAXYSYCVY3, (androidx.compose.ui.semantics.XR9Xco) obj2);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV3);
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhEszJ2B0a2, true, (Function1) objSgXstV3), p760z3.Lx1jI.calender2, strAXYSYCVY3, true, false, onSetReminder, sFMiYa2, (458752 & (i14 >> 12)) | 27648);
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2.rJCQt16(1748427585);
                            sFMiYa2.uYRSwDm();
                        }
                        i15 = i16;
                    }
                    sFMiYa2.rJCQt16(1798692320);
                    if (i15 != CollectionsKt.getLastIndex(listJAM6dcNA)) {
                        androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYa2;
                        androidx.compose.material3.PGzD6265.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(56), 0.0f, 0.0f, 0.0f, 14, null), fxz8mb.GU39Hcg.qLLw0g(1), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralWeak, sFMiYa2, 0), sFMiYa3, 54, 0);
                        sFMiYa2 = sFMiYa3;
                    }
                    sFMiYa2.uYRSwDm();
                    i15 = i16;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final boolean z17 = z14;
            final boolean z18 = z15;
            final ComposeList composeList2 = ctaList;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Qq2TyU2J
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return I1KGSb0S.rJCQt16(name, imageUrl, initials, z10, composeList2, z17, z12, z18, onFavouritesActionClicked, onSetReminder, onCloseClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit uYRSwDm(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(androidx.compose.ui.JQAVH jqavh, int i10, String str, boolean z10, boolean z11, Function0 function0, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oZ7qYn(jqavh, i10, str, z10, z11, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }
}
