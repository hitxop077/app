package androidx.compose.ui;

import androidx.compose.ui.node.D4KLUvX;
import androidx.compose.ui.node.DrXCNOo9;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface JQAVH {
    public static final MY3jR eszJ2B0a = MY3jR.zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst extends JQAVH {
        @Override // androidx.compose.ui.JQAVH
        default boolean aXYSYCVY(Function1 function1) {
            return ((Boolean) function1.invoke(this)).booleanValue();
        }

        @Override // androidx.compose.ui.JQAVH
        default boolean eLbhX59K(Function1 function1) {
            return ((Boolean) function1.invoke(this)).booleanValue();
        }

        @Override // androidx.compose.ui.JQAVH
        default Object eszJ2B0a(Object obj, Function2 function2) {
            return function2.invoke(obj, this);
        }
    }

    boolean aXYSYCVY(Function1 function1);

    boolean eLbhX59K(Function1 function1);

    Object eszJ2B0a(Object obj, Function2 function2);

    default JQAVH ivfTYNl(JQAVH jqavh) {
        return jqavh == eszJ2B0a ? this : new XbU7b(this, jqavh);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 implements androidx.compose.ui.node.JQAVH {
        public boolean bBHqyf;
        public boolean ca3iT;
        public boolean dNE3s;
        public RFQ3AA8 fdmP9GD;
        public int gmzPK;
        public boolean i2VlO;
        public DrXCNOo9 pz7TsV;
        public QLaNltKD vo5p9AUA;
        public D4KLUvX vskcqLTQ;
        public RFQ3AA8 xINpNt2d;
        public boolean zigsCJW;
        public RFQ3AA8 njNibPNp = this;
        public int zYD7SXW6 = -1;

        public final boolean aaT6EaG() {
            return this.bBHqyf;
        }

        public final void ahxwvx7(Function0 function0) {
            androidx.compose.ui.node.Lx1jI.uYRSwDm(this).sMxPLer(function0);
        }

        public void cS1hSU() {
            if (this.bBHqyf) {
                hery3p.MY3jR.aXYSYCVY("node attached multiple times");
            }
            if (!(this.pz7TsV != null)) {
                hery3p.MY3jR.aXYSYCVY("attach invoked on a node without a coordinator");
            }
            this.bBHqyf = true;
            this.zigsCJW = true;
        }

        public boolean dQccS3() {
            return true;
        }

        public final void eGN7m5(int i10) {
            this.zYD7SXW6 = i10;
        }

        public final void eeGvX4e(RFQ3AA8 rfq3aa8) {
            this.fdmP9GD = rfq3aa8;
        }

        public final RFQ3AA8 fxjjp3L() {
            return this.fdmP9GD;
        }

        public void gUh8W() {
            if (!this.bBHqyf) {
                hery3p.MY3jR.aXYSYCVY("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.zigsCJW) {
                hery3p.MY3jR.aXYSYCVY("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.zigsCJW = false;
            m8rcW6();
            this.ca3iT = true;
        }

        public void hOufK() {
            if (!this.bBHqyf) {
                hery3p.MY3jR.aXYSYCVY("Cannot detach a node that is not attached");
            }
            if (this.zigsCJW) {
                hery3p.MY3jR.aXYSYCVY("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.ca3iT) {
                hery3p.MY3jR.aXYSYCVY("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.bBHqyf = false;
            QLaNltKD qLaNltKD = this.vo5p9AUA;
            if (qLaNltKD != null) {
                YcaGN.zDWsfFRp(qLaNltKD, new Lx1jI());
                this.vo5p9AUA = null;
            }
        }

        public final void jcL6PiUV(boolean z10) {
            this.i2VlO = z10;
        }

        public void kYt7w() {
            if (!this.bBHqyf) {
                hery3p.MY3jR.aXYSYCVY("node detached multiple times");
            }
            if (!(this.pz7TsV != null)) {
                hery3p.MY3jR.aXYSYCVY("detach invoked on a node without a coordinator");
            }
            if (!this.ca3iT) {
                hery3p.MY3jR.aXYSYCVY("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.ca3iT = false;
            lJEvO();
        }

        public void kwniG(RFQ3AA8 rfq3aa8) {
            this.njNibPNp = rfq3aa8;
        }

        public final QLaNltKD lAA5v0F() {
            QLaNltKD qLaNltKD = this.vo5p9AUA;
            if (qLaNltKD != null) {
                return qLaNltKD;
            }
            QLaNltKD qLaNltKDEszJ2B0a = YcaGN.eszJ2B0a(androidx.compose.ui.node.Lx1jI.uYRSwDm(this).getCoroutineContext().plus(FtzTzIH2.eszJ2B0a((IDClkQ0) androidx.compose.ui.node.Lx1jI.uYRSwDm(this).getCoroutineContext().get(IDClkQ0.eTQUrp))));
            this.vo5p9AUA = qLaNltKDEszJ2B0a;
            return qLaNltKDEszJ2B0a;
        }

        public final boolean lLajV96G() {
            return this.dNE3s;
        }

        public final int lRish() {
            return this.gmzPK;
        }

        public void mnnFu(DrXCNOo9 drXCNOo9) {
            this.pz7TsV = drXCNOo9;
        }

        public final void o8XBpFs(int i10) {
            this.gmzPK = i10;
        }

        public final void ouycaSm(RFQ3AA8 rfq3aa8) {
            this.xINpNt2d = rfq3aa8;
        }

        public final boolean rGuJugJ() {
            return this.i2VlO;
        }

        public void rJZoEBN() {
            if (!this.bBHqyf) {
                hery3p.MY3jR.aXYSYCVY("reset() called on an unattached node");
            }
            nTsRtF9();
        }

        public final RFQ3AA8 rOicYIrx() {
            return this.xINpNt2d;
        }

        public final void uGNMI(boolean z10) {
            this.dNE3s = z10;
        }

        public final D4KLUvX vtWRdB6() {
            return this.vskcqLTQ;
        }

        @Override // androidx.compose.ui.node.JQAVH
        public final RFQ3AA8 wtGiK9b() {
            return this.njNibPNp;
        }

        public final DrXCNOo9 xaBTL6e() {
            return this.pz7TsV;
        }

        public final int zY0gbzI() {
            return this.zYD7SXW6;
        }

        public final void zqwV0(D4KLUvX d4KLUvX) {
            this.vskcqLTQ = d4KLUvX;
        }

        public void lJEvO() {
        }

        public void m8rcW6() {
        }

        public void nTsRtF9() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public static final /* synthetic */ MY3jR zDWsfFRp = new MY3jR();

        @Override // androidx.compose.ui.JQAVH
        public boolean aXYSYCVY(Function1 function1) {
            return true;
        }

        @Override // androidx.compose.ui.JQAVH
        public boolean eLbhX59K(Function1 function1) {
            return false;
        }

        public String toString() {
            return "Modifier";
        }

        @Override // androidx.compose.ui.JQAVH
        public JQAVH ivfTYNl(JQAVH jqavh) {
            return jqavh;
        }

        @Override // androidx.compose.ui.JQAVH
        public Object eszJ2B0a(Object obj, Function2 function2) {
            return obj;
        }
    }
}
