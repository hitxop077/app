package marire;

import androidx.compose.ui.semantics.AAnYcst;
import androidx.compose.ui.semantics.Gyx10a;
import androidx.compose.ui.semantics.JQAVH;
import androidx.compose.ui.semantics.Lx1jI;
import androidx.compose.ui.semantics.SFMiYa;
import fu36n3.GU39Hcg;
import fu36n3.W7Cnq5;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: marire.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1560MY3jR extends Lambda implements Function0 {
        public static final C1560MY3jR INSTANCE = new C1560MY3jR();

        public C1560MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    public static final boolean aXYSYCVY(SFMiYa sFMiYa) {
        JQAVH jqavhUYRSwDm = sFMiYa.uYRSwDm();
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        return (Lx1jI.eszJ2B0a(jqavhUYRSwDm, gyx10a.eszJ2B0a()) == null && Lx1jI.eszJ2B0a(sFMiYa.uYRSwDm(), gyx10a.mK94T()) == null) ? false : true;
    }

    public static final boolean eLbhX59K(AAnYcst aAnYcst) {
        return aAnYcst.aXYSYCVY() < 0 || aAnYcst.eszJ2B0a() < 0;
    }

    public static final boolean eszJ2B0a(List list) {
        List listEmptyList;
        long jBsO5Vo;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() == 0 || list.size() == 1) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList();
            Object obj = list.get(0);
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i10 = 0;
            while (i10 < lastIndex) {
                i10++;
                Object obj2 = list.get(i10);
                SFMiYa sFMiYa = (SFMiYa) obj2;
                SFMiYa sFMiYa2 = (SFMiYa) obj;
                listEmptyList.add(W7Cnq5.zDWsfFRp(GU39Hcg.eszJ2B0a(Math.abs(W7Cnq5.uTIfLNK0(sFMiYa2.rjljd6i().dUI84()) - W7Cnq5.uTIfLNK0(sFMiYa.rjljd6i().dUI84())), Math.abs(W7Cnq5.uYRSwDm(sFMiYa2.rjljd6i().dUI84()) - W7Cnq5.uYRSwDm(sFMiYa.rjljd6i().dUI84())))));
                obj = obj2;
            }
        }
        if (listEmptyList.size() == 1) {
            jBsO5Vo = ((W7Cnq5) CollectionsKt.first(listEmptyList)).bsO5Vo();
        } else {
            if (listEmptyList.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objFirst = CollectionsKt.first((List<? extends Object>) listEmptyList);
            int lastIndex2 = CollectionsKt.getLastIndex(listEmptyList);
            if (1 <= lastIndex2) {
                int i11 = 1;
                while (true) {
                    objFirst = W7Cnq5.zDWsfFRp(W7Cnq5.jAM6dcNA(((W7Cnq5) objFirst).bsO5Vo(), ((W7Cnq5) listEmptyList.get(i11)).bsO5Vo()));
                    if (i11 == lastIndex2) {
                        break;
                    }
                    i11++;
                }
            }
            jBsO5Vo = ((W7Cnq5) objFirst).bsO5Vo();
        }
        return W7Cnq5.uYRSwDm(jBsO5Vo) < W7Cnq5.uTIfLNK0(jBsO5Vo);
    }

    public static final void ivfTYNl(SFMiYa sFMiYa, LksRT6 lksRT6) {
        JQAVH jqavhUYRSwDm = sFMiYa.uYRSwDm();
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        android.support.v4.media.MY3jR.eszJ2B0a(Lx1jI.eszJ2B0a(jqavhUYRSwDm, gyx10a.aXYSYCVY()));
        SFMiYa sFMiYaJAM6dcNA = sFMiYa.jAM6dcNA();
        if (sFMiYaJAM6dcNA == null || Lx1jI.eszJ2B0a(sFMiYaJAM6dcNA.uYRSwDm(), gyx10a.mK94T()) == null) {
            return;
        }
        AAnYcst aAnYcst = (AAnYcst) Lx1jI.eszJ2B0a(sFMiYaJAM6dcNA.uYRSwDm(), gyx10a.eszJ2B0a());
        if ((aAnYcst == null || !eLbhX59K(aAnYcst)) && sFMiYa.uYRSwDm().dUI84(gyx10a.eTQUrp())) {
            ArrayList arrayList = new ArrayList();
            List listOyaOvpOs = sFMiYaJAM6dcNA.oyaOvpOs();
            int size = listOyaOvpOs.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                SFMiYa sFMiYa2 = (SFMiYa) listOyaOvpOs.get(i11);
                if (sFMiYa2.uYRSwDm().dUI84(Gyx10a.eszJ2B0a.eTQUrp())) {
                    arrayList.add(sFMiYa2);
                    if (sFMiYa2.rJCQt16().pGHyP() < sFMiYa.rJCQt16().pGHyP()) {
                        i10++;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zEszJ2B0a = eszJ2B0a(arrayList);
            LksRT6.W7Cnq5 w7Cnq5Osx7Pl0E = LksRT6.W7Cnq5.osx7Pl0E(zEszJ2B0a ? 0 : i10, 1, zEszJ2B0a ? i10 : 0, 1, false, ((Boolean) sFMiYa.uYRSwDm().mTWLV(Gyx10a.eszJ2B0a.eTQUrp(), C1560MY3jR.INSTANCE)).booleanValue());
            if (w7Cnq5Osx7Pl0E != null) {
                lksRT6.sgCXktTD(w7Cnq5Osx7Pl0E);
            }
        }
    }

    public static final LksRT6.XbU7b osx7Pl0E(AAnYcst aAnYcst) {
        return LksRT6.XbU7b.zDWsfFRp(aAnYcst.aXYSYCVY(), aAnYcst.eszJ2B0a(), false, 0);
    }

    public static final void zDWsfFRp(SFMiYa sFMiYa, LksRT6 lksRT6) {
        JQAVH jqavhUYRSwDm = sFMiYa.uYRSwDm();
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        AAnYcst aAnYcst = (AAnYcst) Lx1jI.eszJ2B0a(jqavhUYRSwDm, gyx10a.eszJ2B0a());
        if (aAnYcst != null) {
            lksRT6.aB0u11(osx7Pl0E(aAnYcst));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (Lx1jI.eszJ2B0a(sFMiYa.uYRSwDm(), gyx10a.mK94T()) != null) {
            List listOyaOvpOs = sFMiYa.oyaOvpOs();
            int size = listOyaOvpOs.size();
            for (int i10 = 0; i10 < size; i10++) {
                SFMiYa sFMiYa2 = (SFMiYa) listOyaOvpOs.get(i10);
                if (sFMiYa2.uYRSwDm().dUI84(Gyx10a.eszJ2B0a.eTQUrp())) {
                    arrayList.add(sFMiYa2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zEszJ2B0a = eszJ2B0a(arrayList);
        lksRT6.aB0u11(LksRT6.XbU7b.zDWsfFRp(zEszJ2B0a ? 1 : arrayList.size(), zEszJ2B0a ? arrayList.size() : 1, false, 0));
    }
}
