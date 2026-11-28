package androidx.compose.foundation.text;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final Pair eszJ2B0a = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());

    /* JADX INFO: renamed from: androidx.compose.foundation.text.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0381AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ List<androidx.compose.ui.text.LNd998w.RFQ3AA8> $inlineContents;
        final /* synthetic */ androidx.compose.ui.text.LNd998w $text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0381AAnYcst(androidx.compose.ui.text.LNd998w lNd998w, List<androidx.compose.ui.text.LNd998w.RFQ3AA8> list, int i10) {
            super(2);
            this.$text = lNd998w;
            this.$inlineContents = list;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            AAnYcst.eszJ2B0a(this.$text, this.$inlineContents, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.layout.UvR31Td {
        public static final MY3jR eszJ2B0a = new MY3jR();

        /* JADX INFO: renamed from: androidx.compose.foundation.text.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0382MY3jR extends Lambda implements Function1 {
            final /* synthetic */ List<androidx.compose.ui.layout.CuakH3s9> $placeables;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0382MY3jR(List<? extends androidx.compose.ui.layout.CuakH3s9> list) {
                super(1);
                this.$placeables = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
                List<androidx.compose.ui.layout.CuakH3s9> list = this.$placeables;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, list.get(i10), 0, 0, 0.0f, 4, null);
                }
            }
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(((androidx.compose.ui.layout.QChIE25g) list.get(i10)).pIeOLUO0(j10));
            }
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.q1ORKN(j10), fxz8mb.AAnYcst.qLLw0g(j10), null, new C0382MY3jR(arrayList), 4, null);
        }
    }

    public static final boolean aXYSYCVY(androidx.compose.ui.text.LNd998w lNd998w) {
        return lNd998w.mTWLV("androidx.compose.foundation.text.inlineContent", 0, lNd998w.qLLw0g().length());
    }

    public static final Pair eLbhX59K(androidx.compose.ui.text.LNd998w lNd998w, Map map) {
        if (map == null || map.isEmpty()) {
            return eszJ2B0a;
        }
        List listZPJpxWz = lNd998w.zPJpxWz("androidx.compose.foundation.text.inlineContent", 0, lNd998w.qLLw0g().length());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = listZPJpxWz.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) listZPJpxWz.get(i10);
            Gyx10a gyx10a = (Gyx10a) map.get(rfq3aa8.ivfTYNl());
            if (gyx10a != null) {
                arrayList.add(new androidx.compose.ui.text.LNd998w.RFQ3AA8(gyx10a.aXYSYCVY(), rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp()));
                arrayList2.add(new androidx.compose.ui.text.LNd998w.RFQ3AA8(gyx10a.eszJ2B0a(), rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp()));
            }
        }
        return new Pair(arrayList, arrayList2);
    }

    public static final void eszJ2B0a(androidx.compose.ui.text.LNd998w lNd998w, List list, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1794596951);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(lNd998w) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(list) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1794596951, i11, -1, "androidx.compose.foundation.text.InlineChildren (AnnotatedStringResolveInlineContent.kt:73)");
            }
            int size = list.size();
            int i12 = 0;
            int i13 = 0;
            while (i13 < size) {
                androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) list.get(i13);
                Function3 function3 = (Function3) rfq3aa8.eszJ2B0a();
                int iAXYSYCVY = rfq3aa8.aXYSYCVY();
                int iELbhX59K = rfq3aa8.eLbhX59K();
                MY3jR mY3jR = MY3jR.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, i12);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR2);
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
                int i14 = i12;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, mY3jR, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                function3.invoke(lNd998w.subSequence(iAXYSYCVY, iELbhX59K).qLLw0g(), sFMiYaMK94T, Integer.valueOf(i14));
                sFMiYaMK94T.dUI84();
                i13++;
                i12 = i14;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new C0381AAnYcst(lNd998w, list, i10));
        }
    }
}
