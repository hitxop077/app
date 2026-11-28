package androidx.compose.ui.node;

import java.util.Comparator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class KpPYc30 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public EY5bX[] aXYSYCVY;
    public final androidx.compose.runtime.collection.AAnYcst eszJ2B0a = new androidx.compose.runtime.collection.AAnYcst(new EY5bX[16], 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: androidx.compose.ui.node.KpPYc30$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0519MY3jR implements Comparator {
            public static final C0519MY3jR njNibPNp = new C0519MY3jR();

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public int compare(EY5bX eY5bX, EY5bX eY5bX2) {
                int iCompare = Intrinsics.compare(eY5bX2.aNB31q(), eY5bX.aNB31q());
                return iCompare != 0 ? iCompare : Intrinsics.compare(eY5bX.hashCode(), eY5bX2.hashCode());
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final void aXYSYCVY(EY5bX eY5bX) {
        eY5bX.jdF33N();
        int i10 = 0;
        eY5bX.wsnPLH(false);
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = eY5bX.cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            do {
                aXYSYCVY((EY5bX) objArrOyaOvpOs[i10]);
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a.eImdmIyv();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void eszJ2B0a() {
        EY5bX[] eY5bXArr;
        this.eszJ2B0a.ceTXybVl(MY3jR.C0519MY3jR.njNibPNp);
        int iBsO5Vo = this.eszJ2B0a.bsO5Vo();
        EY5bX[] eY5bXArr2 = this.aXYSYCVY;
        if (eY5bXArr2 != null) {
            int length = eY5bXArr2.length;
            eY5bXArr = eY5bXArr2;
            if (length < iBsO5Vo) {
                eY5bXArr = new EY5bX[Math.max(16, this.eszJ2B0a.bsO5Vo())];
            }
        } else {
            eY5bXArr = new EY5bX[Math.max(16, this.eszJ2B0a.bsO5Vo())];
        }
        this.aXYSYCVY = null;
        for (int i10 = 0; i10 < iBsO5Vo; i10++) {
            eY5bXArr[i10] = this.eszJ2B0a.oyaOvpOs()[i10];
        }
        this.eszJ2B0a.q1ORKN();
        while (true) {
            iBsO5Vo--;
            if (-1 >= iBsO5Vo) {
                this.aXYSYCVY = eY5bXArr;
                return;
            }
            EY5bX eY5bX = eY5bXArr[iBsO5Vo];
            Intrinsics.checkNotNull(eY5bX);
            if (eY5bX.qCP0O()) {
                aXYSYCVY(eY5bX);
            }
        }
    }

    public final void ivfTYNl(EY5bX eY5bX) {
        this.eszJ2B0a.q1ORKN();
        this.eszJ2B0a.eLbhX59K(eY5bX);
        eY5bX.wsnPLH(true);
    }

    public final void osx7Pl0E(EY5bX eY5bX) {
        this.eszJ2B0a.nyeBEo(eY5bX);
    }

    public final void zDWsfFRp(EY5bX eY5bX) {
        this.eszJ2B0a.eLbhX59K(eY5bX);
        eY5bX.wsnPLH(true);
    }
}
