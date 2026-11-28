package com.paytm.android.chat.ui.components.chat.bottombar;

import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.FsJiNjAN;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.semantics.XR9Xco;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.MenuItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function4 {
        final /* synthetic */ List $items;
        final /* synthetic */ Function2 $onMenuItemClick$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List list, Function2 function2) {
            super(4);
            this.$items = list;
            this.$onMenuItemClick$inlined = function2;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (sFMiYa.mTWLV(rfq3aa8) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= sFMiYa.n84TFkA9(i10) ? 32 : 16;
            }
            if ((i12 & 147) == 146 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            MenuItem menuItem = (MenuItem) this.$items.get(i10);
            sFMiYa.rJCQt16(-1485650164);
            U080F.osx7Pl0E(menuItem, this.$onMenuItemClick$inlined, sFMiYa, 0);
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ List $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(List list) {
            super(1);
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            this.$items.get(i10);
            return null;
        }
    }

    public static final Unit dUI84(MenuItem menuItem, Function2 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        osx7Pl0E(menuItem, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(Function2 function2, boolean z10, MenuItem menuItem) {
        function2.invoke(Boolean.valueOf(z10), menuItem);
        return Unit.INSTANCE;
    }

    public static final void osx7Pl0E(final MenuItem item, final Function2 onMenuItemClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onMenuItemClick, "onMenuItemClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1089742641);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(item) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onMenuItemClick) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1089742641, i11, -1, "com.paytm.android.chat.ui.components.chat.bottombar.ChatBottomBarMenuItem (ChatBottomMenuItems.kt:57)");
            }
            String title = item.getTitle();
            if (title != null && title.length() != 0) {
                List<MenuItem> items = item.getItems();
                boolean z10 = items == null || items.isEmpty();
                final boolean z11 = !z10;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zRtsRj = ((i11 & 14) == 4) | ((i11 & 112) == 32) | sFMiYaMK94T.rtsRj(z11);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (zRtsRj || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.oZ7qYn(onMenuItemClick, z11, item);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(mY3jR, false, null, (Function0) objSgXstV, 3, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.rjljd6i((XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV2, 1, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(40))), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(9));
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1197339047);
                if (!z10) {
                    FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_ic_menu, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_more_options, sFMiYaMK94T, 0), Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(20)), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconUniversalStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), sFMiYaMK94T, 384, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                HTDmd.aXYSYCVY(item.getTitle(), null, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY(), sFMiYaMK94T, 0, 0, 65530);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.SFMiYa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return U080F.dUI84(item, onMenuItemClick, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(ComposeList composeList, Function2 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        zPJpxWz(composeList, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(ComposeList composeList, Function2 function2, androidx.compose.foundation.lazy.LksRT6 LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyRow.rjljd6i(composeList.size(), null, new MY3jR(composeList), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new AAnYcst(composeList, function2)));
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(final ComposeList menuItems, final Function2 onMenuItemClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(onMenuItemClick, "onMenuItemClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-927138497);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(menuItems) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onMenuItemClick) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-927138497, i11, -1, "com.paytm.android.chat.ui.components.chat.bottombar.ChatBottomMenuItems (ChatBottomMenuItems.kt:38)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface3, sFMiYaMK94T, 0), sFMiYaMK94T, 0), null, 2, null);
            float f10 = 16;
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f10);
            float f11 = 8;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(jqavhZDWsfFRp, fQLLw0g, fQLLw0g2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 4, null), "mlp-chat-bottom-menus");
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f11));
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean z10 = ((i11 & 14) == 4) | ((i11 & 112) == 32);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return U080F.qLLw0g(menuItems, onMenuItemClick, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(null, null, null, false, xbU7bYxejkub, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, 24576, 239);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Lx1jI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return U080F.q1ORKN(menuItems, onMenuItemClick, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
