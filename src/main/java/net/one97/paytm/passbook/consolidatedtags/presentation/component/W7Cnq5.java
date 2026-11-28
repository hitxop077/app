package net.one97.paytm.passbook.consolidatedtags.presentation.component;

import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class W7Cnq5 {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(18);
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(9);
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(1);
    public static final float zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(4);
    public static final float ivfTYNl = fxz8mb.GU39Hcg.qLLw0g(12);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ float gmzPK;
        public final /* synthetic */ List njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ boolean xINpNt2d;
        public final /* synthetic */ float zYD7SXW6;

        public AAnYcst(List list, boolean z10, float f10, float f11, boolean z11) {
            this.njNibPNp = list;
            this.vo5p9AUA = z10;
            this.gmzPK = f10;
            this.zYD7SXW6 = f11;
            this.xINpNt2d = z11;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            List listPlus;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            int i11 = (i10 & 6) == 0 ? i10 | (sFMiYa.mTWLV(BoxWithConstraints) ? 4 : 2) : i10;
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-900760376, i11, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendBudgetBar.<anonymous> (ExpenditureBar.kt:116)");
            }
            float fIvfTYNl = BoxWithConstraints.ivfTYNl();
            List list = this.njNibPNp;
            float f10 = this.zYD7SXW6;
            List arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(Float.valueOf(((net.one97.paytm.passbook.consolidatedtags.domain.usecase.AAnYcst) it2.next()).eszJ2B0a() * f10));
            }
            if (this.vo5p9AUA) {
                arrayList = CollectionsKt.plus((Collection<? extends Float>) arrayList, Float.valueOf(this.gmzPK * 100.0f));
            }
            if (this.vo5p9AUA) {
                int size = this.njNibPNp.size();
                ArrayList arrayList2 = new ArrayList(size);
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList2.add(fxz8mb.GU39Hcg.oZ7qYn(W7Cnq5.zDWsfFRp));
                }
                listPlus = CollectionsKt.plus((Collection<? extends fxz8mb.GU39Hcg>) arrayList2, fxz8mb.GU39Hcg.oZ7qYn(W7Cnq5.ivfTYNl));
            } else {
                int size2 = this.njNibPNp.size();
                ArrayList arrayList3 = new ArrayList(size2);
                for (int i13 = 0; i13 < size2; i13++) {
                    arrayList3.add(fxz8mb.GU39Hcg.oZ7qYn(W7Cnq5.zDWsfFRp));
                }
                listPlus = arrayList3;
            }
            List listJAM6dcNA = W7Cnq5.jAM6dcNA(fIvfTYNl, arrayList, listPlus);
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(W7Cnq5.eLbhX59K);
            List list2 = this.njNibPNp;
            boolean z10 = this.vo5p9AUA;
            boolean z11 = this.xINpNt2d;
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(xbU7bYxejkub, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYa, 6);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            sFMiYa.rJCQt16(733655441);
            int i14 = 0;
            for (Object obj : list2) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, ((fxz8mb.GU39Hcg) listJAM6dcNA.get(i14)).rJCQt16()), 0.0f, 1, null), VI3TfJlk.eszJ2B0a.eszJ2B0a(((net.one97.paytm.passbook.consolidatedtags.domain.usecase.AAnYcst) obj).aXYSYCVY()), null, 2, null), sFMiYa, 0);
                i14 = i15;
            }
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(733665606);
            if (z10) {
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, ((fxz8mb.GU39Hcg) CollectionsKt.last(listJAM6dcNA)).rJCQt16()), 0.0f, 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(z11 ? net.one97.paytm.passbook.Bv3FS.backgroundNegativeStrong : net.one97.paytm.passbook.Bv3FS.backgroundOffset2Strong, sFMiYa, 0), null, 2, null), sFMiYa, 0);
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.SFMiYa) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ List njNibPNp;

        public MY3jR(List list) {
            this.njNibPNp = list;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            int i11 = (i10 & 6) == 0 ? i10 | (sFMiYa.mTWLV(BoxWithConstraints) ? 4 : 2) : i10;
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-40390722, i11, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.ExpenditureBar.<anonymous> (ExpenditureBar.kt:63)");
            }
            float fIvfTYNl = BoxWithConstraints.ivfTYNl();
            List list = this.njNibPNp;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(Float.valueOf(((net.one97.paytm.passbook.consolidatedtags.domain.usecase.AAnYcst) it2.next()).eszJ2B0a()));
            }
            int size = this.njNibPNp.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i12 = 0; i12 < size; i12++) {
                arrayList2.add(fxz8mb.GU39Hcg.oZ7qYn(W7Cnq5.zDWsfFRp));
            }
            List listJAM6dcNA = W7Cnq5.jAM6dcNA(fIvfTYNl, arrayList, arrayList2);
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(W7Cnq5.eLbhX59K);
            List list2 = this.njNibPNp;
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(xbU7bYxejkub, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYa, 6);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            sFMiYa.rJCQt16(-648285195);
            int i13 = 0;
            for (Object obj : list2) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, ((fxz8mb.GU39Hcg) listJAM6dcNA.get(i13)).rJCQt16()), 0.0f, 1, null), VI3TfJlk.eszJ2B0a.eszJ2B0a(((net.one97.paytm.passbook.consolidatedtags.domain.usecase.AAnYcst) obj).aXYSYCVY()), null, 2, null), sFMiYa, 0);
                i13 = i14;
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.SFMiYa) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit dUI84(boolean z10, int i10, androidx.compose.ui.JQAVH jqavh, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        osx7Pl0E(z10, i10, jqavh, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final List jAM6dcNA(float f10, List list, List list2) {
        int size = list.size();
        if (size == 0) {
            return CollectionsKt.emptyList();
        }
        int i10 = 0;
        float f11 = 0;
        float fRJCQt16 = ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(f10 - fxz8mb.GU39Hcg.qLLw0g(eLbhX59K * RangesKt.coerceAtLeast(size - 1, 0)))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(f11)))).rJCQt16();
        List list3 = list2;
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f11);
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g + ((fxz8mb.GU39Hcg) it2.next()).rJCQt16());
        }
        float fRJCQt17 = ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fRJCQt16 - fQLLw0g)), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(f11)))).rJCQt16();
        List list4 = list;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(CollectionsKt.sumOfFloat(list4), 0.0f);
        if (fCoerceAtLeast <= 0.0f) {
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(fRJCQt17 / size);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList.add(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) it3.next()).rJCQt16() + fQLLw0g2)));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        for (Object obj : list4) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) list2.get(i10)).rJCQt16() + fxz8mb.GU39Hcg.qLLw0g((((Number) obj).floatValue() / fCoerceAtLeast) * fRJCQt17))));
            i10 = i11;
        }
        return arrayList2;
    }

    public static final void oZ7qYn(final List segments, final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(segments, "segments");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-953553304);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(segments) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-953553304, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.ExpenditureBar (ExpenditureBar.kt:53)");
            }
            if (segments.isEmpty()) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return W7Cnq5.rjljd6i(segments, jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh, 0.0f, 1, null), eszJ2B0a), r11p5ikb.GU39Hcg.ivfTYNl(aXYSYCVY)), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-40390722, true, new MY3jR(segments), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.XbU7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return W7Cnq5.zPJpxWz(segments, jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x0112  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x021b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0225  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void osx7Pl0E(final boolean z10, final int i10, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        r11p5ikb.W7Cnq5 w7Cnq5EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1899196179);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            i14 = i10;
        } else {
            i14 = i10;
            if ((i11 & 48) == 0) {
                i13 |= sFMiYaMK94T.n84TFkA9(i14) ? 32 : 16;
            }
        }
        int i15 = i12 & 4;
        if (i15 == 0) {
            if ((i11 & 384) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i13 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1899196179, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.BudgetPill (ExpenditureBar.kt:189)");
                }
                w7Cnq5EszJ2B0a = r11p5ikb.GU39Hcg.eszJ2B0a(50);
                if (z10) {
                    sFMiYaMK94T.rJCQt16(770762352);
                    float f10 = 2;
                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, w7Cnq5EszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNegativeWeak, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), fxz8mb.GU39Hcg.qLLw0g(f10));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f10)), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.pb_up_arrow, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(8)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.iconNegativeStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 432, 0);
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_over_spent, new Object[]{AfGFIA.sMxPLer(i14)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNegativeStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, 0, 0, 65530);
                    sFMiYa2.dUI84();
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(771643496);
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_remaining, new Object[]{AfGFIA.sMxPLer(i10)}, sFMiYaMK94T, 0), Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, w7Cnq5EszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), fxz8mb.GU39Hcg.qLLw0g(2)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, 0, 0, 65528);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AAnYcst
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return W7Cnq5.dUI84(z10, i10, jqavh4, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        jqavh2 = jqavh;
        if ((i13 & 147) == 146) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1899196179, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.BudgetPill (ExpenditureBar.kt:189)");
            }
            w7Cnq5EszJ2B0a = r11p5ikb.GU39Hcg.eszJ2B0a(50);
            if (z10) {
                sFMiYaMK94T.rJCQt16(770762352);
                float f11 = 2;
                androidx.compose.ui.JQAVH jqavhQLLw0g2 = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, w7Cnq5EszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNegativeWeak, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), fxz8mb.GU39Hcg.qLLw0g(f11));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f11)), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g2);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.pb_up_arrow, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(8)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.iconNegativeStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 432, 0);
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_over_spent, new Object[]{AfGFIA.sMxPLer(i14)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNegativeStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, 0, 0, 65530);
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(771643496);
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_remaining, new Object[]{AfGFIA.sMxPLer(i10)}, sFMiYaMK94T, 0), Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, w7Cnq5EszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), fxz8mb.GU39Hcg.qLLw0g(2)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, 0, 0, 65528);
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1899196179, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.BudgetPill (ExpenditureBar.kt:189)");
            }
            w7Cnq5EszJ2B0a = r11p5ikb.GU39Hcg.eszJ2B0a(50);
            if (z10) {
                sFMiYaMK94T.rJCQt16(770762352);
                float f12 = 2;
                androidx.compose.ui.JQAVH jqavhQLLw0g3 = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, w7Cnq5EszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNegativeWeak, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), fxz8mb.GU39Hcg.qLLw0g(f12));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f12)), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.pb_up_arrow, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(8)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.iconNegativeStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 432, 0);
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_over_spent, new Object[]{AfGFIA.sMxPLer(i14)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNegativeStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, 0, 0, 65530);
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(771643496);
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_remaining, new Object[]{AfGFIA.sMxPLer(i10)}, sFMiYaMK94T, 0), Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, w7Cnq5EszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), fxz8mb.GU39Hcg.qLLw0g(2)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, 0, 0, 65528);
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return W7Cnq5.dUI84(z10, i10, jqavh4, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(List list, int i10, int i11, androidx.compose.ui.JQAVH jqavh, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        qLLw0g(list, i10, i11, jqavh, sFMiYa, FOuNY.eszJ2B0a(i12 | 1), i13);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:80:0x0130  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void qLLw0g(final List segments, final int i10, final int i11, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13) {
        int i14;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        OTtpwH oTtpwHNyeBEo2;
        Intrinsics.checkNotNullParameter(segments, "segments");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-365596302);
        if ((i13 & 1) != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (sFMiYaMK94T.aNB31q(segments) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i13 & 4) != 0) {
            i14 |= 384;
        } else if ((i12 & 384) == 0) {
            i14 |= sFMiYaMK94T.n84TFkA9(i11) ? 256 : 128;
        }
        int i15 = i13 & 8;
        if (i15 == 0) {
            if ((i12 & 3072) == 0) {
                jqavh2 = jqavh;
                i14 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i14 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-365596302, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendBudgetBar (ExpenditureBar.kt:98)");
                }
                if (!segments.isEmpty() || i11 <= 0) {
                    jqavh4 = jqavh3;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return W7Cnq5.q1ORKN(segments, i10, i11, jqavh4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                boolean z10 = false;
                boolean z11 = i10 > i11;
                float fCoerceIn = RangesKt.coerceIn(Math.min(i10, i11) / Math.max(i10, Math.max(i11, 1)), 0.0f, 1.0f);
                float fCoerceAtLeast = RangesKt.coerceAtLeast(1.0f - fCoerceIn, 0.0f);
                if (fCoerceAtLeast > 0.0f && i10 != i11) {
                    z10 = true;
                }
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), eszJ2B0a), r11p5ikb.GU39Hcg.ivfTYNl(aXYSYCVY));
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-900760376, true, new AAnYcst(segments, z10, fCoerceAtLeast, fCoerceIn, z11), sFMiYaMK94T, 54);
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(jqavhEszJ2B0a, null, false, mY3jRIvfTYNl, sFMiYaMK94T, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
            }
            oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.LNd998w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return W7Cnq5.uTIfLNK0(segments, i10, i11, jqavh2, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 3072;
        jqavh2 = jqavh;
        if ((i14 & 1171) == 1170) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-365596302, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendBudgetBar (ExpenditureBar.kt:98)");
            }
            if (segments.isEmpty()) {
            }
            jqavh4 = jqavh3;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return W7Cnq5.q1ORKN(segments, i10, i11, jqavh4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        if (i15 != 0) {
            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
        } else {
            jqavh3 = jqavh2;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-365596302, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendBudgetBar (ExpenditureBar.kt:98)");
        }
        if (segments.isEmpty()) {
        }
        jqavh4 = jqavh3;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return W7Cnq5.q1ORKN(segments, i10, i11, jqavh4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
            return;
        }
        return;
        oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return W7Cnq5.uTIfLNK0(segments, i10, i11, jqavh2, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rjljd6i(List list, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oZ7qYn(list, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(List list, int i10, int i11, androidx.compose.ui.JQAVH jqavh, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        qLLw0g(list, i10, i11, jqavh, sFMiYa, FOuNY.eszJ2B0a(i12 | 1), i13);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(List list, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oZ7qYn(list, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
