package androidx.compose.ui.semantics;

import androidx.compose.ui.layout.IMpOqqn;
import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.DrXCNOo9;
import androidx.compose.ui.node.EY5bX;
import androidx.compose.ui.node.MCUSO;
import androidx.compose.ui.node.OhhnIqrf;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public final boolean aXYSYCVY;
    public final int dUI84;
    public final EY5bX eLbhX59K;
    public final androidx.compose.ui.JQAVH.RFQ3AA8 eszJ2B0a;
    public boolean ivfTYNl;
    public SFMiYa osx7Pl0E;
    public final JQAVH zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ String $contentDescription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str) {
            super(1);
            this.$contentDescription = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(XR9Xco xR9Xco) {
            AXWzg4r.akPTh9t(xR9Xco, this.$contentDescription);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(EY5bX eY5bX) {
            JQAVH jqavhMyMyVU = eY5bX.myMyVU();
            boolean z10 = false;
            if (jqavhMyMyVU != null && jqavhMyMyVU.eImdmIyv()) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ W7Cnq5 $nodeRole;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(W7Cnq5 w7Cnq5) {
            super(1);
            this.$nodeRole = w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(XR9Xco xR9Xco) {
            AXWzg4r.cn2fu(xR9Xco, this.$nodeRole.uYRSwDm());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(EY5bX eY5bX) {
            JQAVH jqavhMyMyVU = eY5bX.myMyVU();
            boolean z10 = false;
            if (jqavhMyMyVU != null && jqavhMyMyVU.eImdmIyv()) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends androidx.compose.ui.JQAVH.RFQ3AA8 implements OhhnIqrf {
        public final /* synthetic */ Function1 xnFvJEz;

        public RFQ3AA8(Function1 function1) {
            this.xnFvJEz = function1;
        }

        @Override // androidx.compose.ui.node.OhhnIqrf
        public void pYrsb(XR9Xco xR9Xco) {
            this.xnFvJEz.invoke(xR9Xco);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(EY5bX eY5bX) {
            return Boolean.valueOf(eY5bX.e13FQ6().jAM6dcNA(Db8eU7XV.eszJ2B0a(8)));
        }
    }

    public SFMiYa(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, boolean z10, EY5bX eY5bX, JQAVH jqavh) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = z10;
        this.eLbhX59K = eY5bX;
        this.zDWsfFRp = jqavh;
        this.dUI84 = eY5bX.zgyCN88q();
    }

    public static /* synthetic */ List dUI84(SFMiYa sFMiYa, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = new ArrayList();
        }
        return sFMiYa.osx7Pl0E(list);
    }

    public static /* synthetic */ List jdF33N(SFMiYa sFMiYa, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        return sFMiYa.wtGiK9b(z10, z11);
    }

    public static /* synthetic */ List uTIfLNK0(SFMiYa sFMiYa, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = !sFMiYa.aXYSYCVY;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        return sFMiYa.q1ORKN(z10, z11, z12);
    }

    public final void aXYSYCVY(List list) {
        W7Cnq5 w7Cnq5OZ7qYn = U080F.oZ7qYn(this);
        if (w7Cnq5OZ7qYn != null && this.zDWsfFRp.eImdmIyv() && !list.isEmpty()) {
            list.add(eLbhX59K(w7Cnq5OZ7qYn, new MY3jR(w7Cnq5OZ7qYn)));
        }
        JQAVH jqavh = this.zDWsfFRp;
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        if (jqavh.dUI84(gyx10a.zDWsfFRp()) && !list.isEmpty() && this.zDWsfFRp.eImdmIyv()) {
            List list2 = (List) Lx1jI.eszJ2B0a(this.zDWsfFRp, gyx10a.zDWsfFRp());
            String str = list2 != null ? (String) CollectionsKt.firstOrNull(list2) : null;
            if (str != null) {
                list.add(0, eLbhX59K(null, new AAnYcst(str)));
            }
        }
    }

    public final fu36n3.HicDZW bsO5Vo() {
        androidx.compose.ui.node.JQAVH jqavhDUI84;
        if (!this.zDWsfFRp.eImdmIyv() || (jqavhDUI84 = U080F.dUI84(this.eLbhX59K)) == null) {
            jqavhDUI84 = this.eszJ2B0a;
        }
        return MCUSO.eLbhX59K(jqavhDUI84.wtGiK9b(), MCUSO.eszJ2B0a(this.zDWsfFRp));
    }

    public final boolean c1pvtY() {
        return this.ivfTYNl;
    }

    public final boolean eImdmIyv() {
        return this.aXYSYCVY && this.zDWsfFRp.eImdmIyv();
    }

    public final SFMiYa eLbhX59K(W7Cnq5 w7Cnq5, Function1 function1) {
        JQAVH jqavh = new JQAVH();
        jqavh.fk0tr(false);
        jqavh.wtGiK9b(false);
        function1.invoke(jqavh);
        SFMiYa sFMiYa = new SFMiYa(new RFQ3AA8(function1), false, new EY5bX(true, w7Cnq5 != null ? U080F.rjljd6i(this) : U080F.ivfTYNl(this)), jqavh);
        sFMiYa.ivfTYNl = true;
        sFMiYa.osx7Pl0E = this;
        return sFMiYa;
    }

    public final boolean eTQUrp() {
        return !this.ivfTYNl && oyaOvpOs().isEmpty() && U080F.osx7Pl0E(this.eLbhX59K, LNd998w.INSTANCE) == null;
    }

    public final SFMiYa eszJ2B0a() {
        return new SFMiYa(this.eszJ2B0a, true, this.eLbhX59K, this.zDWsfFRp);
    }

    public final DrXCNOo9 ivfTYNl() {
        if (this.ivfTYNl) {
            SFMiYa sFMiYaJAM6dcNA = jAM6dcNA();
            if (sFMiYaJAM6dcNA != null) {
                return sFMiYaJAM6dcNA.ivfTYNl();
            }
            return null;
        }
        androidx.compose.ui.node.JQAVH jqavhDUI84 = U080F.dUI84(this.eLbhX59K);
        if (jqavhDUI84 == null) {
            jqavhDUI84 = this.eszJ2B0a;
        }
        return androidx.compose.ui.node.Lx1jI.oZ7qYn(jqavhDUI84, Db8eU7XV.eszJ2B0a(8));
    }

    public final SFMiYa jAM6dcNA() {
        SFMiYa sFMiYa = this.osx7Pl0E;
        if (sFMiYa != null) {
            return sFMiYa;
        }
        EY5bX eY5bXOsx7Pl0E = this.aXYSYCVY ? U080F.osx7Pl0E(this.eLbhX59K, N1vNRFSd.INSTANCE) : null;
        if (eY5bXOsx7Pl0E == null) {
            eY5bXOsx7Pl0E = U080F.osx7Pl0E(this.eLbhX59K, XbU7b.INSTANCE);
        }
        if (eY5bXOsx7Pl0E == null) {
            return null;
        }
        return U080F.eszJ2B0a(eY5bXOsx7Pl0E, this.aXYSYCVY);
    }

    public final boolean mK94T() {
        DrXCNOo9 drXCNOo9IvfTYNl = ivfTYNl();
        if (drXCNOo9IvfTYNl != null) {
            return drXCNOo9IvfTYNl.mam7B();
        }
        return false;
    }

    public final IMpOqqn mTWLV() {
        return this.eLbhX59K;
    }

    public final long n84TFkA9() {
        DrXCNOo9 drXCNOo9IvfTYNl = ivfTYNl();
        return drXCNOo9IvfTYNl != null ? drXCNOo9IvfTYNl.aXYSYCVY() : fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
    }

    public final void nyeBEo(JQAVH jqavh) {
        if (this.zDWsfFRp.c1pvtY()) {
            return;
        }
        List listJdF33N = jdF33N(this, false, false, 3, null);
        int size = listJdF33N.size();
        for (int i10 = 0; i10 < size; i10++) {
            SFMiYa sFMiYa = (SFMiYa) listJdF33N.get(i10);
            if (!sFMiYa.eImdmIyv()) {
                jqavh.nyeBEo(sFMiYa.zDWsfFRp);
                sFMiYa.nyeBEo(jqavh);
            }
        }
    }

    public final fu36n3.HicDZW oZ7qYn() {
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9IH2Sq1o7;
        SFMiYa sFMiYaJAM6dcNA = jAM6dcNA();
        if (sFMiYaJAM6dcNA == null) {
            return fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
        }
        DrXCNOo9 drXCNOo9IvfTYNl = ivfTYNl();
        if (drXCNOo9IvfTYNl != null) {
            if (!drXCNOo9IvfTYNl.oyaOvpOs()) {
                drXCNOo9IvfTYNl = null;
            }
            if (drXCNOo9IvfTYNl != null && (jg4Z0Io9IH2Sq1o7 = drXCNOo9IvfTYNl.iH2Sq1o7()) != null) {
                return androidx.compose.ui.layout.Jg4Z0Io9.fk0tr(androidx.compose.ui.node.Lx1jI.oZ7qYn(sFMiYaJAM6dcNA.eszJ2B0a, Db8eU7XV.eszJ2B0a(8)), jg4Z0Io9IH2Sq1o7, false, 2, null);
            }
        }
        return fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
    }

    public final List osx7Pl0E(List list) {
        List listJdF33N = jdF33N(this, false, false, 3, null);
        int size = listJdF33N.size();
        for (int i10 = 0; i10 < size; i10++) {
            SFMiYa sFMiYa = (SFMiYa) listJdF33N.get(i10);
            if (sFMiYa.eImdmIyv()) {
                list.add(sFMiYa);
            } else if (!sFMiYa.zDWsfFRp.c1pvtY()) {
                sFMiYa.osx7Pl0E(list);
            }
        }
        return list;
    }

    public final List oyaOvpOs() {
        return uTIfLNK0(this, false, true, false, 4, null);
    }

    public final List q1ORKN(boolean z10, boolean z11, boolean z12) {
        if (z10 || !this.zDWsfFRp.c1pvtY()) {
            return eImdmIyv() ? dUI84(this, null, 1, null) : wtGiK9b(z11, z12);
        }
        return CollectionsKt.emptyList();
    }

    public final List qLLw0g() {
        return uTIfLNK0(this, false, false, false, 7, null);
    }

    public final EY5bX rJCQt16() {
        return this.eLbhX59K;
    }

    public final fu36n3.HicDZW rjljd6i() {
        fu36n3.HicDZW hicDZWAXYSYCVY;
        DrXCNOo9 drXCNOo9IvfTYNl = ivfTYNl();
        if (drXCNOo9IvfTYNl != null) {
            if (!drXCNOo9IvfTYNl.oyaOvpOs()) {
                drXCNOo9IvfTYNl = null;
            }
            if (drXCNOo9IvfTYNl != null && (hicDZWAXYSYCVY = androidx.compose.ui.layout.XR9Xco.aXYSYCVY(drXCNOo9IvfTYNl)) != null) {
                return hicDZWAXYSYCVY;
            }
        }
        return fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
    }

    public final long rtsRj() {
        DrXCNOo9 drXCNOo9IvfTYNl = ivfTYNl();
        if (drXCNOo9IvfTYNl != null) {
            if (!drXCNOo9IvfTYNl.oyaOvpOs()) {
                drXCNOo9IvfTYNl = null;
            }
            if (drXCNOo9IvfTYNl != null) {
                return androidx.compose.ui.layout.XR9Xco.ivfTYNl(drXCNOo9IvfTYNl);
            }
        }
        return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
    }

    public final JQAVH sMxPLer() {
        return this.zDWsfFRp;
    }

    public final JQAVH uYRSwDm() {
        if (!eImdmIyv()) {
            return this.zDWsfFRp;
        }
        JQAVH jqavhQ1ORKN = this.zDWsfFRp.q1ORKN();
        nyeBEo(jqavhQ1ORKN);
        return jqavhQ1ORKN;
    }

    public final List wtGiK9b(boolean z10, boolean z11) {
        if (this.ivfTYNl) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        zDWsfFRp(this.eLbhX59K, arrayList, z11);
        if (z10) {
            aXYSYCVY(arrayList);
        }
        return arrayList;
    }

    public final int yxejkub() {
        return this.dUI84;
    }

    public final void zDWsfFRp(EY5bX eY5bX, List list, boolean z10) {
        androidx.compose.runtime.collection.AAnYcst aAnYcstPIeOLUO0 = eY5bX.pIeOLUO0();
        int iBsO5Vo = aAnYcstPIeOLUO0.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstPIeOLUO0.oyaOvpOs();
            int i10 = 0;
            do {
                EY5bX eY5bX2 = (EY5bX) objArrOyaOvpOs[i10];
                if (eY5bX2.oyaOvpOs() && (z10 || !eY5bX2.bJd1xA())) {
                    if (eY5bX2.e13FQ6().jAM6dcNA(Db8eU7XV.eszJ2B0a(8))) {
                        list.add(U080F.eszJ2B0a(eY5bX2, this.aXYSYCVY));
                    } else {
                        zDWsfFRp(eY5bX2, list, z10);
                    }
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public final fu36n3.HicDZW zPJpxWz() {
        fu36n3.HicDZW hicDZWELbhX59K;
        DrXCNOo9 drXCNOo9IvfTYNl = ivfTYNl();
        if (drXCNOo9IvfTYNl != null) {
            if (!drXCNOo9IvfTYNl.oyaOvpOs()) {
                drXCNOo9IvfTYNl = null;
            }
            if (drXCNOo9IvfTYNl != null && (hicDZWELbhX59K = androidx.compose.ui.layout.XR9Xco.eLbhX59K(drXCNOo9IvfTYNl)) != null) {
                return hicDZWELbhX59K;
            }
        }
        return fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
    }
}
