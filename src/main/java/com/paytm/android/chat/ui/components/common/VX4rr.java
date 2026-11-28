package com.paytm.android.chat.ui.components.common;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.layout.BcXKTU;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.Wg91SLQ;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class VX4rr {
    public static final Unit dUI84(androidx.compose.ui.JQAVH jqavh, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(jqavh, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v17, types: [T, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.ArrayList, java.util.Collection] */
    public static final androidx.compose.ui.layout.O0DWnU ivfTYNl(Function2 function2, Wg91SLQ SubcomposeLayout, fxz8mb.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List listTV9jQB5 = SubcomposeLayout.tV9jQB5(0, function2);
        ?? arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTV9jQB5, 10));
        Iterator it2 = listTV9jQB5.iterator();
        while (it2.hasNext()) {
            arrayList.add(((androidx.compose.ui.layout.QChIE25g) it2.next()).pIeOLUO0(aAnYcst.jAM6dcNA()));
        }
        objectRef.element = arrayList;
        long jEszJ2B0a = fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
        for (CuakH3s9 cuakH3s9 : (Iterable) arrayList) {
            jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(Math.max(fxz8mb.NUIvmoc.dUI84(jEszJ2B0a), cuakH3s9.yeAakhkZ()), fxz8mb.NUIvmoc.osx7Pl0E(jEszJ2B0a) + cuakH3s9.sxIF4R1());
        }
        if (!((Collection) objectRef.element).isEmpty() && ((List) objectRef.element).size() > 1) {
            List listTV9jQB6 = SubcomposeLayout.tV9jQB5(1, function2);
            ?? arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTV9jQB6, 10));
            Iterator it3 = listTV9jQB6.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((androidx.compose.ui.layout.QChIE25g) it3.next()).pIeOLUO0(fxz8mb.RFQ3AA8.aXYSYCVY(fxz8mb.NUIvmoc.dUI84(jEszJ2B0a), fxz8mb.AAnYcst.q1ORKN(aAnYcst.jAM6dcNA()), 0, 0, 12, null)));
            }
            objectRef.element = arrayList2;
        }
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(SubcomposeLayout, Math.min(fxz8mb.NUIvmoc.dUI84(jEszJ2B0a), fxz8mb.AAnYcst.q1ORKN(aAnYcst.jAM6dcNA())), Math.min(fxz8mb.NUIvmoc.osx7Pl0E(jEszJ2B0a), fxz8mb.AAnYcst.qLLw0g(aAnYcst.jAM6dcNA())), null, new Function1() { // from class: com.paytm.android.chat.ui.components.common.AL02fFI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VX4rr.osx7Pl0E(objectRef, (CuakH3s9.MY3jR) obj);
            }
        }, 4, null);
    }

    public static final Unit osx7Pl0E(Ref.ObjectRef objectRef, CuakH3s9.MY3jR layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        int iSxIF4R1 = 0;
        for (CuakH3s9 cuakH3s9 : (Iterable) objectRef.element) {
            CuakH3s9.MY3jR mY3jR = layout;
            CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s9, 0, iSxIF4R1, 0.0f, 4, null);
            iSxIF4R1 += cuakH3s9.sxIF4R1();
            layout = mY3jR;
        }
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(final androidx.compose.ui.JQAVH jqavh, final Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1934256722);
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
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i14 != 0) {
                function2 = RFQ3AA8.eszJ2B0a.eszJ2B0a();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1934256722, i12, -1, "com.paytm.android.chat.ui.components.common.SubComposeColumn (SubComposeColumn.kt:18)");
            }
            sFMiYaMK94T.rJCQt16(5004770);
            boolean z10 = (i12 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function2() { // from class: com.paytm.android.chat.ui.components.common.ZTkvew3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VX4rr.ivfTYNl(function2, (Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            BcXKTU.eszJ2B0a(jqavh, (Function2) objSgXstV, sFMiYaMK94T, i12 & 14, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.ZQB7k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VX4rr.dUI84(jqavh, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
