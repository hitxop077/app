package com.paytm.android.chat.ui.components.common;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.CuakH3s9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class XR9Xco {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.layout.UvR31Td {
        public final /* synthetic */ float eszJ2B0a;

        public MY3jR(float f10) {
            this.eszJ2B0a = f10;
        }

        public static final Unit aXYSYCVY(List list, float f10, CuakH3s9.MY3jR layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Iterator it2 = list.iterator();
            int iYeAakhkZ = 0;
            while (it2.hasNext()) {
                CuakH3s9 cuakH3s9 = (CuakH3s9) it2.next();
                layout.q1ORKN(cuakH3s9, iYeAakhkZ, 0, 0.0f);
                iYeAakhkZ += (int) (cuakH3s9.yeAakhkZ() * f10);
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD MeasurePolicy, List measurables, long j10) {
            int i10;
            int iYeAakhkZ;
            Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            if (measurables.size() <= 0) {
                throw new IllegalArgumentException("Measurable Count should be greater than 0");
            }
            List list = measurables;
            final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((androidx.compose.ui.layout.QChIE25g) it2.next()).pIeOLUO0(j10));
            }
            Iterator it3 = arrayList.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            int iSxIF4R1 = ((CuakH3s9) it3.next()).sxIF4R1();
            loop1: while (true) {
                i10 = iSxIF4R1;
                do {
                    if (!it3.hasNext()) {
                        break loop1;
                    }
                    iSxIF4R1 = ((CuakH3s9) it3.next()).sxIF4R1();
                } while (i10 >= iSxIF4R1);
            }
            if (arrayList.size() > 1) {
                Iterator it4 = arrayList.subList(1, arrayList.size()).iterator();
                int iYeAakhkZ2 = 0;
                while (it4.hasNext()) {
                    iYeAakhkZ2 += ((CuakH3s9) it4.next()).yeAakhkZ();
                }
                iYeAakhkZ = (int) ((iYeAakhkZ2 * this.eszJ2B0a) + ((CuakH3s9) arrayList.get(0)).yeAakhkZ());
            } else {
                iYeAakhkZ = ((CuakH3s9) arrayList.get(0)).yeAakhkZ();
            }
            int i11 = iYeAakhkZ;
            final float f10 = this.eszJ2B0a;
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(MeasurePolicy, i11, i10, null, new Function1() { // from class: com.paytm.android.chat.ui.components.common.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return XR9Xco.MY3jR.aXYSYCVY(arrayList, f10, (CuakH3s9.MY3jR) obj);
                }
            }, 4, null);
        }
    }

    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, float f10, final Function2 content, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(709383648);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.oyaOvpOs(f10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(content) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i14 != 0) {
                f10 = 0.7f;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(709383648, i12, -1, "com.paytm.android.chat.ui.components.common.OverlappingLayout (OverlappingLayout.kt:12)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdZDWsfFRp = zDWsfFRp(f10);
            if (0.0f > f10 || f10 > 1.0f) {
                throw new IllegalArgumentException("The overlapFactor should always be in (0, 1)");
            }
            int i15 = ((i12 >> 6) & 14) | ((i12 << 3) & 112);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            int i16 = ((i15 << 6) & 896) | 6;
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdZDWsfFRp, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            content.invoke(sFMiYaMK94T, Integer.valueOf((i16 >> 6) & 14));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        final androidx.compose.ui.JQAVH jqavh2 = jqavh;
        final float f11 = f10;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.JmXmcSi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XR9Xco.eLbhX59K(jqavh2, f11, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(androidx.compose.ui.JQAVH jqavh, float f10, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(jqavh, f10, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.layout.UvR31Td zDWsfFRp(float f10) {
        return new MY3jR(f10);
    }
}
