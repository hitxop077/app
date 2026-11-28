package com.paytm.android.pd.tomobilenew.compose.ui;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.android.pd.tobank.states.ComposeList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class FtzTzIH2 {
    public static final Sequence eszJ2B0a;

    static {
        r4.PGzD6265.AAnYcst aAnYcst = r4.PGzD6265.AAnYcst.ANALYTICS;
        eszJ2B0a = SequencesKt.sequenceOf((Object[]) new r4.PGzD6265.MY3jR[]{new r4.PGzD6265.MY3jR("1", "rule_123", "exp_123", "type_a", "Mama", "https://example.com/avatar1.png", false, false, "app://chat?userId=1", "rule_123,rule_123", aAnYcst), new r4.PGzD6265.MY3jR("2", "rule_456", "exp_456", "type_b", "Radhika Landlord", "https://example.com/avatar2.png", true, false, "app://chat?userId=2", "rule_456,rule_456", aAnYcst), new r4.PGzD6265.MY3jR("3", "rule_789", "exp_789", "type_c", "Sukhi Maid", "https://example.com/avatar3.png", false, false, "app://chat?userId=1", "rule_789,rule_789", aAnYcst)});
    }

    public static final void dUI84(final ComposeList itemsList, final Function0 onConfirmFavouritesClicked, final Function0 onCloseClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(itemsList, "itemsList");
        Intrinsics.checkNotNullParameter(onConfirmFavouritesClicked, "onConfirmFavouritesClicked");
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(965562922);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(itemsList) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onConfirmFavouritesClicked) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onCloseClicked) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(965562922, i11, -1, "com.paytm.android.pd.tomobilenew.compose.ui.SuggestedFavouritesSheet (SuggestedFavouritesSheet.kt:54)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl(), null, 2, null);
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface3, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 12, null));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            rjljd6i(itemsList, onConfirmFavouritesClicked, onCloseClicked, sFMiYaMK94T, i11 & 1022);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.IvVqPzQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FtzTzIH2.oZ7qYn(itemsList, onConfirmFavouritesClicked, onCloseClicked, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ivfTYNl(final androidx.compose.ui.JQAVH jqavh, final r4.PGzD6265.MY3jR mY3jR, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-788321566);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(mY3jR) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-788321566, i11, -1, "com.paytm.android.pd.tomobilenew.compose.ui.SuggestedFavouriteItem (SuggestedFavouritesSheet.kt:206)");
            }
            androidx.compose.ui.JQAVH jqavhEImdmIyv = androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(jqavh, 0.0f, fxz8mb.GU39Hcg.qLLw0g(76), 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.dUI84(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEImdmIyv);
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
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            com.paytm.android.pd.common.compose.BgOcqi.dUI84(S9Hj6Bxi.eszJ2B0a(mY3jR4, "suggestedFavouriteAvatar"), mY3jR.getName(), mY3jR.getInitial(), mY3jR.getAvatarUrl(), fxz8mb.GU39Hcg.qLLw0g(64), Float.valueOf(1.0f), 0L, false, null, null, sFMiYa2, 221190, 960);
            com.paytm.android.pd.common.compose.BgOcqi.ivfTYNl(S9Hj6Bxi.eszJ2B0a(bv3FS.dUI84(mY3jR4, mY3jR2.uYRSwDm()), "suggestionFavIcon"), fxz8mb.GU39Hcg.qLLw0g(20), fxz8mb.GU39Hcg.qLLw0g((float) 2.5d), null, sFMiYa2, 3504);
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYa2, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(mY3jR.getName(), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 2, null), "suggestedFavouriteName"), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 2, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa2, 48, 3072, 56824);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.IGmZk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FtzTzIH2.osx7Pl0E(jqavh, mY3jR, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oZ7qYn(ComposeList composeList, Function0 function0, Function0 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        dUI84(composeList, function0, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(androidx.compose.ui.JQAVH jqavh, r4.PGzD6265.MY3jR mY3jR, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ivfTYNl(jqavh, mY3jR, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void rjljd6i(final ComposeList composeList, Function0 function0, final Function0 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function0 function2 = function0;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-840080765);
        int i11 = (i10 & 6) == 0 ? (sFMiYaMK94T.mTWLV(composeList) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-840080765, i11, -1, "com.paytm.android.pd.tomobilenew.compose.ui.SuggestedFavouritesSheetContent (SuggestedFavouritesSheet.kt:84)");
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR.dUI84();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 12;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10));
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
            androidx.compose.ui.JQAVH jqavhZPJpxWz2 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(4));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.q1ORKN(), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_new_suggested_favourites_title, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, S9Hj6Bxi.eszJ2B0a(mY3jR2, "sheetTitle"), 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null), 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.rjljd6i(0), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, 0, 0, 65020);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.paytm_v3_close_button, sFMiYaMK94T, 0);
            long jDUI84 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, 0);
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_close, sFMiYaMK94T, 0);
            float f11 = 24;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11));
            sFMiYaMK94T.rJCQt16(-1293561401);
            boolean z10 = (i11 & 896) == 256;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.IDClkQ0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FtzTzIH2.qLLw0g(function1);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.Qq2TyU2J.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, bcXKTU.eLbhX59K(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(jqavhJAM6dcNA, false, null, 0L, (Function0) objSgXstV, 7, null), mY3jR.rjljd6i()), jDUI84, sFMiYaMK94T, 0, 0);
            sFMiYaMK94T.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralInverse, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhZPJpxWz3 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11));
            float f12 = 40;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.mTWLV(fxz8mb.GU39Hcg.qLLw0g(f12), mY3jR.dUI84()), mY3jR.q1ORKN(), sFMiYaMK94T, 54);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz3);
            Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(733997803);
            int i12 = 0;
            for (Object obj : composeList) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ivfTYNl(S9Hj6Bxi.eszJ2B0a(bcXKTU.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, false), "suggestedFavouriteItem"), (r4.PGzD6265.MY3jR) obj, sFMiYaMK94T, 0);
                i12 = i13;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(mY3jR4, "suggestedFavouritesNote"), 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(5));
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_new_suggested_favourites_note, sFMiYaMK94T, 0);
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY2, jqavhQLLw0g, 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR5.eszJ2B0a()), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralModerate, sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.rjljd6i(0), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, 0, 3120, 54780);
            sFMiYaMK94T.dUI84();
            float f13 = 16;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, 6);
            function2 = function0;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_new_suggested_favourites_cta_text, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.eLbhX59K(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(mY3jR4, "suggestedFavouritesCta"), false, null, 0L, function2, 7, null), yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f13)), 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR5.eszJ2B0a()), 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.rjljd6i(0), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, 0, 0, 65020);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.PI2oT3rO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FtzTzIH2.zPJpxWz(composeList, function2, function1, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit zPJpxWz(ComposeList composeList, Function0 function0, Function0 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        rjljd6i(composeList, function0, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
