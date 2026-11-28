package androidx.compose.ui.node;

import android.view.View;
import androidx.compose.ui.platform.TEyEX;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import com.paytm.network.utils.RedirectTrail;
import java.util.Comparator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class EY5bX implements androidx.compose.runtime.Bv3FS, androidx.compose.ui.layout.D4KLUvX, VaiTyLF, androidx.compose.ui.layout.IMpOqqn, androidx.compose.ui.node.W7Cnq5, PNhZ1c.AAnYcst {
    public androidx.compose.runtime.RkdvoZ aunfN;
    public int bBHqyf;
    public W7Cnq5 c7YX1WU9;
    public androidx.compose.ui.semantics.JQAVH cOkM2;
    public AndroidViewHolder ca3iT;
    public boolean dNE3s;
    public final UjGBKKw egwiL;
    public int fdmP9GD;
    public Function1 gWHlGdCk;
    public int gmzPK;
    public TEyEX gzG2nSGx;
    public androidx.compose.ui.layout.ZKBAd hPPIn;
    public EY5bX i2VlO;
    public boolean iAc5tE;
    public final VX4rr jac3rpKK;
    public boolean jjhZYMmG;
    public fxz8mb.LNd998w kEFka3;
    public androidx.compose.ui.layout.UvR31Td lw3QOa;
    public W7Cnq5 lxTJQA;
    public Function1 mmRtg;
    public fxz8mb.AXWzg4r nhkrxQ;
    public final boolean njNibPNp;
    public androidx.compose.runtime.collection.AAnYcst pz7TsV;
    public LksRT6 qLTwSRg;
    public androidx.compose.ui.JQAVH rNBr2J6;
    public final androidx.compose.runtime.collection.AAnYcst sRtu3PUY;
    public DrXCNOo9 tEbMphw;
    public androidx.compose.ui.JQAVH tsE7SX;
    public boolean unpHX;
    public int vo5p9AUA;
    public final ZTkvew3 vskcqLTQ;
    public boolean vzUOf;
    public EY5bX xINpNt2d;
    public boolean xnFvJEz;
    public boolean ytgMq;
    public boolean zYD7SXW6;
    public PNhZ1c zigsCJW;
    public static final LNd998w xDFeab8G = new LNd998w(null);
    public static final int kTQyJgB = 8;
    public static final XbU7b qfNLGfG = new RFQ3AA8();
    public static final Function0 iKLSkMU1 = MY3jR.INSTANCE;
    public static final TEyEX pl7gz = new AAnYcst();
    public static final Comparator dUMDR3 = new Comparator() { // from class: androidx.compose.ui.node.ZKBAd
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return EY5bX.uYRSwDm((EY5bX) obj, (EY5bX) obj2);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TEyEX {
        @Override // androidx.compose.ui.platform.TEyEX
        public long dUI84() {
            return fxz8mb.Lx1jI.aXYSYCVY.aXYSYCVY();
        }

        @Override // androidx.compose.ui.platform.TEyEX
        public float eLbhX59K() {
            return 16.0f;
        }

        @Override // androidx.compose.ui.platform.TEyEX
        public long eszJ2B0a() {
            return 40L;
        }

        @Override // androidx.compose.ui.platform.TEyEX
        public long ivfTYNl() {
            return 300L;
        }

        @Override // androidx.compose.ui.platform.TEyEX
        public long osx7Pl0E() {
            return 400L;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class GU39Hcg {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N1vNRFSd.values().length];
            try {
                iArr[N1vNRFSd.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function0 {
        public HicDZW() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m213invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m213invoke() {
            EY5bX.this.bzHsCEa().ydGaB1bU();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function0 {
        final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.semantics.JQAVH> $config;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(Ref.ObjectRef<androidx.compose.ui.semantics.JQAVH> objectRef) {
            super(0);
            this.$config = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m214invoke();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v8 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.AAnYcst] */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.AAnYcst] */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r6v11 */
        /* JADX WARN: Type inference failed for: r6v7, types: [T, androidx.compose.ui.semantics.JQAVH] */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m214invoke() {
            VX4rr vX4rrE13FQ6 = EY5bX.this.e13FQ6();
            int iEszJ2B0a = Db8eU7XV.eszJ2B0a(8);
            Ref.ObjectRef<androidx.compose.ui.semantics.JQAVH> objectRef = this.$config;
            if ((vX4rrE13FQ6.rjljd6i() & iEszJ2B0a) != 0) {
                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8MTWLV = vX4rrE13FQ6.mTWLV(); rfq3aa8MTWLV != null; rfq3aa8MTWLV = rfq3aa8MTWLV.rOicYIrx()) {
                    if ((rfq3aa8MTWLV.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8MTWLV;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof OhhnIqrf) {
                                OhhnIqrf ohhnIqrf = (OhhnIqrf) DUI84;
                                if (ohhnIqrf.ixFdeR()) {
                                    ?? jqavh = new androidx.compose.ui.semantics.JQAVH();
                                    objectRef.element = jqavh;
                                    jqavh.wtGiK9b(true);
                                }
                                if (ohhnIqrf.bJd1xA()) {
                                    objectRef.element.fk0tr(true);
                                }
                                ohhnIqrf.pYrsb(objectRef.element);
                            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                int i10 = 0;
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                                while (rfq3aa8AJzbOa5L != null) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        aAnYcst = aAnYcst;
                                        if (i10 == 1) {
                                            DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst == 0) {
                                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (DUI84 != 0) {
                                                aAnYcst.eLbhX59K(DUI84);
                                                DUI84 = 0;
                                            }
                                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                }
                                if (i10 == 1) {
                                }
                            }
                            DUI84 = Lx1jI.dUI84(aAnYcst);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Comparator aXYSYCVY() {
            return EY5bX.dUMDR3;
        }

        public final Function0 eszJ2B0a() {
            return EY5bX.iKLSkMU1;
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final EY5bX invoke() {
            return new EY5bX(false, 0 == true ? 1 : 0, 3, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        Measuring,
        LookaheadMeasuring,
        LayingOut,
        LookaheadLayingOut,
        Idle
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends XbU7b {
        public RFQ3AA8() {
            super("Undefined intrinsics block and it is required");
        }

        public Void ivfTYNl(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
            throw new IllegalStateException("Undefined measure and it is required");
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public /* bridge */ /* synthetic */ androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
            return (androidx.compose.ui.layout.O0DWnU) ivfTYNl(qLaNltKD, list, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum W7Cnq5 {
        InMeasureBlock,
        InLayoutBlock,
        NotUsed
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b implements androidx.compose.ui.layout.UvR31Td {
        public final String eszJ2B0a;

        public XbU7b(String str) {
            this.eszJ2B0a = str;
        }

        public Void aXYSYCVY(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            throw new IllegalStateException(this.eszJ2B0a.toString());
        }

        public Void eLbhX59K(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            throw new IllegalStateException(this.eszJ2B0a.toString());
        }

        public Void eszJ2B0a(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            throw new IllegalStateException(this.eszJ2B0a.toString());
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public /* bridge */ /* synthetic */ int maxIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            return ((Number) eszJ2B0a(nUIvmoc, list, i10)).intValue();
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public /* bridge */ /* synthetic */ int maxIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            return ((Number) aXYSYCVY(nUIvmoc, list, i10)).intValue();
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public /* bridge */ /* synthetic */ int minIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            return ((Number) eLbhX59K(nUIvmoc, list, i10)).intValue();
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public /* bridge */ /* synthetic */ int minIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            return ((Number) zDWsfFRp(nUIvmoc, list, i10)).intValue();
        }

        public Void zDWsfFRp(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            throw new IllegalStateException(this.eszJ2B0a.toString());
        }
    }

    public EY5bX(boolean z10, int i10) {
        this.njNibPNp = z10;
        this.vo5p9AUA = i10;
        this.vskcqLTQ = new ZTkvew3(new androidx.compose.runtime.collection.AAnYcst(new EY5bX[16], 0), new HicDZW());
        this.sRtu3PUY = new androidx.compose.runtime.collection.AAnYcst(new EY5bX[16], 0);
        this.ytgMq = true;
        this.lw3QOa = qfNLGfG;
        this.kEFka3 = I1KGSb0S.eszJ2B0a;
        this.nhkrxQ = fxz8mb.AXWzg4r.Ltr;
        this.gzG2nSGx = pl7gz;
        this.aunfN = androidx.compose.runtime.RkdvoZ.aXYSYCVY.eszJ2B0a();
        W7Cnq5 w7Cnq5 = W7Cnq5.NotUsed;
        this.lxTJQA = w7Cnq5;
        this.c7YX1WU9 = w7Cnq5;
        this.jac3rpKK = new VX4rr(this);
        this.egwiL = new UjGBKKw(this);
        this.vzUOf = true;
        this.tsE7SX = androidx.compose.ui.JQAVH.eszJ2B0a;
    }

    public static /* synthetic */ void aB0u11(EY5bX eY5bX, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        eY5bX.u4hrVG5i(j10, jmXmcSi, z12, z11);
    }

    public static /* synthetic */ void dSqtT(EY5bX eY5bX, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        eY5bX.tLvuDX9(z10, z11, z12);
    }

    private final float k1RnCK1W() {
        return pXVfQS().kHUok5hr();
    }

    public static /* synthetic */ String nyeBEo(EY5bX eY5bX, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return eY5bX.eTQUrp(i10);
    }

    public static /* synthetic */ void pCNha(EY5bX eY5bX, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        eY5bX.eS7gMnr(z10);
    }

    public static /* synthetic */ void pv6OM(EY5bX eY5bX, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        eY5bX.sgCXktTD(j10, jmXmcSi, z10, z11);
    }

    public static /* synthetic */ void qTUhfZ(EY5bX eY5bX, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        eY5bX.leZeY(z10, z11, z12);
    }

    public static /* synthetic */ boolean r1Qlf(EY5bX eY5bX, fxz8mb.AAnYcst aAnYcst, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aAnYcst = eY5bX.egwiL.eImdmIyv();
        }
        return eY5bX.k3b39g5(aAnYcst);
    }

    public static /* synthetic */ void tF6en9aP(EY5bX eY5bX, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        eY5bX.yRR2N(z10);
    }

    public static final int uYRSwDm(EY5bX eY5bX, EY5bX eY5bX2) {
        return eY5bX.k1RnCK1W() == eY5bX2.k1RnCK1W() ? Intrinsics.compare(eY5bX.pGHyP(), eY5bX2.pGHyP()) : Float.compare(eY5bX.k1RnCK1W(), eY5bX2.k1RnCK1W());
    }

    public static /* synthetic */ boolean xAepMXB(EY5bX eY5bX, fxz8mb.AAnYcst aAnYcst, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aAnYcst = eY5bX.egwiL.mK94T();
        }
        return eY5bX.h50zL1N(aAnYcst);
    }

    public final int aNB31q() {
        return this.bBHqyf;
    }

    @Override // androidx.compose.ui.node.W7Cnq5
    public void aXYSYCVY(fxz8mb.LNd998w lNd998w) {
        if (Intrinsics.areEqual(this.kEFka3, lNd998w)) {
            return;
        }
        this.kEFka3 = lNd998w;
        e0iijGfH();
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = this.jac3rpKK.qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
            if ((Db8eU7XV.eszJ2B0a(16) & rfq3aa8QLLw0g.lRish()) != 0) {
                ((Wg91SLQ) rfq3aa8QLLw0g).vBYu1();
            } else if (rfq3aa8QLLw0g instanceof androidx.compose.ui.draw.N1vNRFSd) {
                ((androidx.compose.ui.draw.N1vNRFSd) rfq3aa8QLLw0g).tF6en9aP();
            }
        }
    }

    public final LksRT6 ajI4U() {
        LksRT6 lksRT6 = this.qLTwSRg;
        if (lksRT6 != null) {
            return lksRT6;
        }
        LksRT6 lksRT7 = new LksRT6(this, zlPyDfl());
        this.qLTwSRg = lksRT7;
        return lksRT7;
    }

    public final boolean akPTh9t() {
        return this.egwiL.z3luKc();
    }

    public TEyEX asrpyB() {
        return this.gzG2nSGx;
    }

    public final androidx.compose.ui.layout.ZKBAd ax4dV() {
        return this.hPPIn;
    }

    public boolean bJd1xA() {
        return this.jjhZYMmG;
    }

    public final void bYzRfh(int i10, int i11, int i12) {
        if (i10 == i11) {
            return;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            this.vskcqLTQ.eszJ2B0a(i10 > i11 ? i11 + i13 : (i11 + i12) - 2, (EY5bX) this.vskcqLTQ.dUI84(i10 > i11 ? i10 + i13 : i10));
        }
        fJF5ikJ();
        cSo0B();
        jwHWK();
    }

    public final boolean baBvqf() {
        return this.egwiL.d3penA();
    }

    @Override // androidx.compose.ui.layout.IMpOqqn
    public boolean bsO5Vo() {
        return pXVfQS().bsO5Vo();
    }

    public final UjGBKKw bzHsCEa() {
        return this.egwiL;
    }

    @Override // androidx.compose.ui.layout.IMpOqqn
    public androidx.compose.ui.layout.IMpOqqn c1pvtY() {
        return rCZ0V();
    }

    public final androidx.compose.runtime.collection.AAnYcst cNOKsX() {
        i8UtiT();
        if (this.fdmP9GD == 0) {
            return this.vskcqLTQ.osx7Pl0E();
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.pz7TsV;
        Intrinsics.checkNotNull(aAnYcst);
        return aAnYcst;
    }

    public final void cSo0B() {
        EY5bX eY5bX;
        if (this.fdmP9GD > 0) {
            this.dNE3s = true;
        }
        if (!this.njNibPNp || (eY5bX = this.i2VlO) == null) {
            return;
        }
        eY5bX.cSo0B();
    }

    public final List ceTXybVl() {
        UjGBKKw.MY3jR mY3jROqgjooY = oqgjooY();
        Intrinsics.checkNotNull(mY3jROqgjooY);
        return mY3jROqgjooY.owktvLvb();
    }

    @Override // androidx.compose.ui.node.VaiTyLF
    public boolean cn2fu() {
        return oyaOvpOs();
    }

    public final List d3penA() {
        return pXVfQS().mdZSo();
    }

    @Override // androidx.compose.ui.node.W7Cnq5
    public void dUI84(androidx.compose.ui.layout.UvR31Td uvR31Td) {
        if (Intrinsics.areEqual(this.lw3QOa, uvR31Td)) {
            return;
        }
        this.lw3QOa = uvR31Td;
        LksRT6 lksRT6 = this.qLTwSRg;
        if (lksRT6 != null) {
            lksRT6.qLLw0g(zlPyDfl());
        }
        jwHWK();
    }

    public final AfGFIA dhljW() {
        return I1KGSb0S.aXYSYCVY(this).getSharedDrawScope();
    }

    public final void e0iijGfH() {
        jwHWK();
        EY5bX eY5bXRCZ0V = rCZ0V();
        if (eY5bXRCZ0V != null) {
            eY5bXRCZ0V.oG3PNj();
        }
        gGesuy64();
    }

    public final VX4rr e13FQ6() {
        return this.jac3rpKK;
    }

    @Override // androidx.compose.ui.layout.IMpOqqn
    public List eImdmIyv() {
        return this.jac3rpKK.uYRSwDm();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // androidx.compose.ui.node.W7Cnq5
    public void eLbhX59K(fxz8mb.AXWzg4r aXWzg4r) {
        if (this.nhkrxQ != aXWzg4r) {
            this.nhkrxQ = aXWzg4r;
            e0iijGfH();
            VX4rr vX4rr = this.jac3rpKK;
            int iEszJ2B0a = Db8eU7XV.eszJ2B0a(4);
            if ((vX4rr.rjljd6i() & iEszJ2B0a) != 0) {
                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = vX4rr.qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
                    if ((rfq3aa8QLLw0g.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8QLLw0g;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof NUIvmoc) {
                                NUIvmoc nUIvmoc = (NUIvmoc) DUI84;
                                if (nUIvmoc instanceof androidx.compose.ui.draw.N1vNRFSd) {
                                    ((androidx.compose.ui.draw.N1vNRFSd) nUIvmoc).tF6en9aP();
                                }
                            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                int i10 = 0;
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                                while (rfq3aa8AJzbOa5L != null) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        aAnYcst = aAnYcst;
                                        if (i10 == 1) {
                                            DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst == 0) {
                                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (DUI84 != 0) {
                                                aAnYcst.eLbhX59K(DUI84);
                                                DUI84 = 0;
                                            }
                                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                }
                                if (i10 == 1) {
                                }
                            }
                            DUI84 = Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    if ((rfq3aa8QLLw0g.zY0gbzI() & iEszJ2B0a) == 0) {
                        return;
                    }
                }
            }
        }
    }

    public final void eS7gMnr(boolean z10) {
        PNhZ1c pNhZ1c;
        if (this.njNibPNp || (pNhZ1c = this.zigsCJW) == null) {
            return;
        }
        PNhZ1c.uTIfLNK0(pNhZ1c, this, false, z10, 2, null);
    }

    public final String eTQUrp(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            int i12 = 0;
            do {
                sb2.append(((EY5bX) objArrOyaOvpOs[i12]).eTQUrp(i10 + 1));
                i12++;
            } while (i12 < iBsO5Vo);
        }
        String string = sb2.toString();
        if (i10 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean egsKh() {
        return this.unpHX;
    }

    public final void elpzZmY() {
        this.egwiL.sVizei();
    }

    @Override // androidx.compose.runtime.Bv3FS
    public void eszJ2B0a() {
        AndroidViewHolder androidViewHolder = this.ca3iT;
        if (androidViewHolder != null) {
            androidViewHolder.eszJ2B0a();
        }
        androidx.compose.ui.layout.ZKBAd zKBAd = this.hPPIn;
        if (zKBAd != null) {
            zKBAd.eszJ2B0a();
        }
        DrXCNOo9 drXCNOo9RoOlr = m7KrVcu().roOlr();
        for (DrXCNOo9 drXCNOo9YRhi0ouT = yRhi0ouT(); !Intrinsics.areEqual(drXCNOo9YRhi0ouT, drXCNOo9RoOlr) && drXCNOo9YRhi0ouT != null; drXCNOo9YRhi0ouT = drXCNOo9YRhi0ouT.roOlr()) {
            drXCNOo9YRhi0ouT.um2Aw();
        }
    }

    public final List f4bPf() {
        return cNOKsX().qLLw0g();
    }

    public final void fDw2PHn(EY5bX eY5bX) {
        if (eY5bX.egwiL.rtsRj() > 0) {
            UjGBKKw ujGBKKw = this.egwiL;
            ujGBKKw.bzHsCEa(ujGBKKw.rtsRj() - 1);
        }
        if (this.zigsCJW != null) {
            eY5bX.wtGiK9b();
        }
        eY5bX.i2VlO = null;
        eY5bX.yRhi0ouT().jHZuq(null);
        if (eY5bX.njNibPNp) {
            this.fdmP9GD--;
            androidx.compose.runtime.collection.AAnYcst aAnYcstOsx7Pl0E = eY5bX.vskcqLTQ.osx7Pl0E();
            int iBsO5Vo = aAnYcstOsx7Pl0E.bsO5Vo();
            if (iBsO5Vo > 0) {
                Object[] objArrOyaOvpOs = aAnYcstOsx7Pl0E.oyaOvpOs();
                int i10 = 0;
                do {
                    ((EY5bX) objArrOyaOvpOs[i10]).yRhi0ouT().jHZuq(null);
                    i10++;
                } while (i10 < iBsO5Vo);
            }
        }
        cSo0B();
        fJF5ikJ();
    }

    public final List fIz14cTt() {
        return this.vskcqLTQ.aXYSYCVY();
    }

    public final void fJF5ikJ() {
        if (!this.njNibPNp) {
            this.ytgMq = true;
            return;
        }
        EY5bX eY5bXRCZ0V = rCZ0V();
        if (eY5bXRCZ0V != null) {
            eY5bXRCZ0V.fJF5ikJ();
        }
    }

    public final boolean fk0tr() {
        androidx.compose.ui.node.AAnYcst aAnYcstWtGiK9b;
        androidx.compose.ui.node.MY3jR mY3jRJAM6dcNA;
        UjGBKKw ujGBKKw = this.egwiL;
        return ujGBKKw.jAM6dcNA().jAM6dcNA().qLLw0g() || !((aAnYcstWtGiK9b = ujGBKKw.wtGiK9b()) == null || (mY3jRJAM6dcNA = aAnYcstWtGiK9b.jAM6dcNA()) == null || !mY3jRJAM6dcNA.qLLw0g());
    }

    public final int g6RGH0(int i10) {
        return ajI4U().rjljd6i(i10);
    }

    public final void gA0EO(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        yRhi0ouT().jcL6PiUV(wg91SLQ, rfq3aa8);
    }

    public final void gGesuy64() {
        DrXCNOo9 drXCNOo9YRhi0ouT = yRhi0ouT();
        DrXCNOo9 drXCNOo9M7KrVcu = m7KrVcu();
        while (drXCNOo9YRhi0ouT != drXCNOo9M7KrVcu) {
            Intrinsics.checkNotNull(drXCNOo9YRhi0ouT, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            AliKj1I aliKj1I = (AliKj1I) drXCNOo9YRhi0ouT;
            FtRxP0tp ftRxP0tpRFPiQv6 = aliKj1I.rFPiQv6();
            if (ftRxP0tpRFPiQv6 != null) {
                ftRxP0tpRFPiQv6.invalidate();
            }
            drXCNOo9YRhi0ouT = aliKj1I.roOlr();
        }
        FtRxP0tp ftRxP0tpRFPiQv7 = m7KrVcu().rFPiQv6();
        if (ftRxP0tpRFPiQv7 != null) {
            ftRxP0tpRFPiQv7.invalidate();
        }
    }

    public final W7Cnq5 gOqrBax() {
        return this.lxTJQA;
    }

    public final W7Cnq5 gbFHS2() {
        W7Cnq5 w7Cnq5MdZSo;
        UjGBKKw.MY3jR mY3jROqgjooY = oqgjooY();
        return (mY3jROqgjooY == null || (w7Cnq5MdZSo = mY3jROqgjooY.mdZSo()) == null) ? W7Cnq5.NotUsed : w7Cnq5MdZSo;
    }

    @Override // androidx.compose.ui.layout.IMpOqqn
    public int getHeight() {
        return this.egwiL.c1pvtY();
    }

    @Override // androidx.compose.ui.layout.IMpOqqn
    public fxz8mb.AXWzg4r getLayoutDirection() {
        return this.nhkrxQ;
    }

    @Override // androidx.compose.ui.layout.IMpOqqn
    public int getWidth() {
        return this.egwiL.myMyVU();
    }

    public final boolean h50zL1N(fxz8mb.AAnYcst aAnYcst) {
        if (aAnYcst == null || this.xINpNt2d == null) {
            return false;
        }
        UjGBKKw.MY3jR mY3jROqgjooY = oqgjooY();
        Intrinsics.checkNotNull(mY3jROqgjooY);
        return mY3jROqgjooY.vtWRdB6(aAnYcst.jAM6dcNA());
    }

    public final void hFmLjv() {
        this.egwiL.fIz14cTt();
    }

    public View hOK23P5() {
        AndroidViewHolder androidViewHolder = this.ca3iT;
        if (androidViewHolder != null) {
            return androidViewHolder.getInteropView();
        }
        return null;
    }

    public final void hdY4U1I(W7Cnq5 w7Cnq5) {
        this.lxTJQA = w7Cnq5;
    }

    public final EY5bX htsFy() {
        return this.xINpNt2d;
    }

    public final void hykDcAq(boolean z10) {
        this.unpHX = z10;
    }

    public final void i8UtiT() {
        if (this.fdmP9GD > 0) {
            kuaYnerb();
        }
    }

    public final void iH2Sq1o7() {
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            int i10 = 0;
            do {
                EY5bX eY5bX = (EY5bX) objArrOyaOvpOs[i10];
                W7Cnq5 w7Cnq5 = eY5bX.c7YX1WU9;
                eY5bX.lxTJQA = w7Cnq5;
                if (w7Cnq5 != W7Cnq5.NotUsed) {
                    eY5bX.iH2Sq1o7();
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public final void iQJlO() {
        int iIvfTYNl = this.vskcqLTQ.ivfTYNl();
        while (true) {
            iIvfTYNl--;
            if (-1 >= iIvfTYNl) {
                this.vskcqLTQ.eLbhX59K();
                return;
            }
            fDw2PHn((EY5bX) this.vskcqLTQ.zDWsfFRp(iIvfTYNl));
        }
    }

    public final PNhZ1c iQPti() {
        return this.zigsCJW;
    }

    public final void iqeJCB() {
        if (this.lxTJQA == W7Cnq5.NotUsed) {
            mK94T();
        }
        pXVfQS().lJEvO();
    }

    @Override // androidx.compose.runtime.Bv3FS
    public void ivfTYNl() {
        AndroidViewHolder androidViewHolder = this.ca3iT;
        if (androidViewHolder != null) {
            androidViewHolder.ivfTYNl();
        }
        androidx.compose.ui.layout.ZKBAd zKBAd = this.hPPIn;
        if (zKBAd != null) {
            zKBAd.ivfTYNl();
        }
        this.jjhZYMmG = true;
        jAMNa31d();
        if (oyaOvpOs()) {
            o2Yc6s8();
        }
    }

    public final int ixFdeR(int i10) {
        return ajI4U().ivfTYNl(i10);
    }

    public final void jAM6dcNA(androidx.compose.ui.JQAVH jqavh) {
        this.tsE7SX = jqavh;
        this.jac3rpKK.fk0tr(jqavh);
        this.egwiL.htsFy();
        if (this.xINpNt2d == null && this.jac3rpKK.jAM6dcNA(Db8eU7XV.eszJ2B0a(ConstantsKt.MINIMUM_BLOCK_SIZE))) {
            q621agW(this);
        }
    }

    public final void jAMNa31d() {
        this.jac3rpKK.eImdmIyv();
    }

    public final boolean jNLC3lHE() {
        return this.egwiL.eTQUrp();
    }

    public final int jQ1un5PA(int i10) {
        return ajI4U().aXYSYCVY(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public final void jdF33N() {
        if (kOOHmYh() != N1vNRFSd.Idle || jNLC3lHE() || baBvqf() || bJd1xA() || !bsO5Vo()) {
            return;
        }
        VX4rr vX4rr = this.jac3rpKK;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(256);
        if ((vX4rr.rjljd6i() & iEszJ2B0a) != 0) {
            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = vX4rr.qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
                if ((rfq3aa8QLLw0g.lRish() & iEszJ2B0a) != 0) {
                    ?? DUI84 = rfq3aa8QLLw0g;
                    ?? aAnYcst = 0;
                    while (DUI84 != 0) {
                        if (DUI84 instanceof AXWzg4r) {
                            AXWzg4r aXWzg4r = (AXWzg4r) DUI84;
                            aXWzg4r.egsKh(Lx1jI.oZ7qYn(aXWzg4r, Db8eU7XV.eszJ2B0a(256)));
                        } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                            int i10 = 0;
                            DUI84 = DUI84;
                            aAnYcst = aAnYcst;
                            while (rfq3aa8AJzbOa5L != null) {
                                if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                    i10++;
                                    aAnYcst = aAnYcst;
                                    if (i10 == 1) {
                                        DUI84 = rfq3aa8AJzbOa5L;
                                    } else {
                                        if (aAnYcst == 0) {
                                            aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                        }
                                        if (DUI84 != 0) {
                                            aAnYcst.eLbhX59K(DUI84);
                                            DUI84 = 0;
                                        }
                                        aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                    }
                                }
                                rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                            }
                            if (i10 == 1) {
                            }
                        }
                        DUI84 = Lx1jI.dUI84(aAnYcst);
                    }
                }
                if ((rfq3aa8QLLw0g.zY0gbzI() & iEszJ2B0a) == 0) {
                    return;
                }
            }
        }
    }

    public final void jwHWK() {
        if (this.xINpNt2d != null) {
            qTUhfZ(this, false, false, false, 7, null);
        } else {
            dSqtT(this, false, false, false, 7, null);
        }
    }

    public final boolean k3b39g5(fxz8mb.AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            return false;
        }
        if (this.lxTJQA == W7Cnq5.NotUsed) {
            n84TFkA9();
        }
        return pXVfQS().m8rcW6(aAnYcst.jAM6dcNA());
    }

    public final int k85yoboL(int i10) {
        return ajI4U().eLbhX59K(i10);
    }

    public final N1vNRFSd kOOHmYh() {
        return this.egwiL.nyeBEo();
    }

    public final void ksKCnVS(boolean z10) {
        this.vzUOf = z10;
    }

    public final void kuaYnerb() {
        if (this.dNE3s) {
            int i10 = 0;
            this.dNE3s = false;
            androidx.compose.runtime.collection.AAnYcst aAnYcst = this.pz7TsV;
            if (aAnYcst == null) {
                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new EY5bX[16], 0);
                this.pz7TsV = aAnYcst;
            }
            aAnYcst.q1ORKN();
            androidx.compose.runtime.collection.AAnYcst aAnYcstOsx7Pl0E = this.vskcqLTQ.osx7Pl0E();
            int iBsO5Vo = aAnYcstOsx7Pl0E.bsO5Vo();
            if (iBsO5Vo > 0) {
                Object[] objArrOyaOvpOs = aAnYcstOsx7Pl0E.oyaOvpOs();
                do {
                    EY5bX eY5bX = (EY5bX) objArrOyaOvpOs[i10];
                    if (eY5bX.njNibPNp) {
                        aAnYcst.zDWsfFRp(aAnYcst.bsO5Vo(), eY5bX.cNOKsX());
                    } else {
                        aAnYcst.eLbhX59K(eY5bX);
                    }
                    i10++;
                } while (i10 < iBsO5Vo);
            }
            this.egwiL.ydGaB1bU();
        }
    }

    public final void leZeY(boolean z10, boolean z11, boolean z12) {
        if (!(this.xINpNt2d != null)) {
            hery3p.MY3jR.aXYSYCVY("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
        }
        PNhZ1c pNhZ1c = this.zigsCJW;
        if (pNhZ1c == null || this.xnFvJEz || this.njNibPNp) {
            return;
        }
        pNhZ1c.zPJpxWz(this, true, z10, z11);
        if (z12) {
            UjGBKKw.MY3jR mY3jROqgjooY = oqgjooY();
            Intrinsics.checkNotNull(mY3jROqgjooY);
            mY3jROqgjooY.vZ7b2(z10);
        }
    }

    public final DrXCNOo9 m7KrVcu() {
        return this.jac3rpKK.q1ORKN();
    }

    public final void mK94T() {
        this.c7YX1WU9 = this.lxTJQA;
        this.lxTJQA = W7Cnq5.NotUsed;
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            int i10 = 0;
            do {
                EY5bX eY5bX = (EY5bX) objArrOyaOvpOs[i10];
                if (eY5bX.lxTJQA == W7Cnq5.InLayoutBlock) {
                    eY5bX.mK94T();
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public final void mdZSo(Function1 function1) {
        this.gWHlGdCk = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.ui.semantics.JQAVH] */
    public final androidx.compose.ui.semantics.JQAVH myMyVU() {
        if (!oyaOvpOs() || bJd1xA()) {
            return null;
        }
        if (!this.jac3rpKK.jAM6dcNA(Db8eU7XV.eszJ2B0a(8)) || this.cOkM2 != null) {
            return this.cOkM2;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new androidx.compose.ui.semantics.JQAVH();
        I1KGSb0S.aXYSYCVY(this).getSnapshotObserver().zPJpxWz(this, new JQAVH(objectRef));
        T t10 = objectRef.element;
        this.cOkM2 = (androidx.compose.ui.semantics.JQAVH) t10;
        return (androidx.compose.ui.semantics.JQAVH) t10;
    }

    public void n40GqHTQ(int i10) {
        this.vo5p9AUA = i10;
    }

    public final void n84TFkA9() {
        this.c7YX1WU9 = this.lxTJQA;
        this.lxTJQA = W7Cnq5.NotUsed;
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            int i10 = 0;
            do {
                EY5bX eY5bX = (EY5bX) objArrOyaOvpOs[i10];
                if (eY5bX.lxTJQA != W7Cnq5.NotUsed) {
                    eY5bX.n84TFkA9();
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public final int nCkWf(int i10) {
        return ajI4U().dUI84(i10);
    }

    public final void nZaGFW(int i10, EY5bX eY5bX) {
        if (!(eY5bX.i2VlO == null)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot insert ");
            sb2.append(eY5bX);
            sb2.append(" because it already has a parent. This tree: ");
            sb2.append(nyeBEo(this, 0, 1, null));
            sb2.append(" Other tree: ");
            EY5bX eY5bX2 = eY5bX.i2VlO;
            sb2.append(eY5bX2 != null ? nyeBEo(eY5bX2, 0, 1, null) : null);
            hery3p.MY3jR.aXYSYCVY(sb2.toString());
        }
        if (!(eY5bX.zigsCJW == null)) {
            hery3p.MY3jR.aXYSYCVY("Cannot insert " + eY5bX + " because it already has an owner. This tree: " + nyeBEo(this, 0, 1, null) + " Other tree: " + nyeBEo(eY5bX, 0, 1, null));
        }
        eY5bX.i2VlO = this;
        this.vskcqLTQ.eszJ2B0a(i10, eY5bX);
        fJF5ikJ();
        if (eY5bX.njNibPNp) {
            this.fdmP9GD++;
        }
        cSo0B();
        PNhZ1c pNhZ1c = this.zigsCJW;
        if (pNhZ1c != null) {
            eY5bX.rtsRj(pNhZ1c);
        }
        if (eY5bX.egwiL.rtsRj() > 0) {
            UjGBKKw ujGBKKw = this.egwiL;
            ujGBKKw.bzHsCEa(ujGBKKw.rtsRj() + 1);
        }
    }

    public final void o2Yc6s8() {
        this.cOkM2 = null;
        I1KGSb0S.aXYSYCVY(this).c1pvtY();
    }

    public final W7Cnq5 oFBLnx7() {
        return pXVfQS().pYrsb();
    }

    public final void oG3PNj() {
        DrXCNOo9 drXCNOo9RrOpSI = rrOpSI();
        if (drXCNOo9RrOpSI != null) {
            drXCNOo9RrOpSI.sjlceay();
            return;
        }
        EY5bX eY5bXRCZ0V = rCZ0V();
        if (eY5bXRCZ0V != null) {
            eY5bXRCZ0V.oG3PNj();
        }
    }

    @Override // androidx.compose.ui.node.W7Cnq5
    public void oZ7qYn(androidx.compose.ui.JQAVH jqavh) {
        if (!(!this.njNibPNp || supclA() == androidx.compose.ui.JQAVH.eszJ2B0a)) {
            hery3p.MY3jR.eszJ2B0a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (bJd1xA()) {
            hery3p.MY3jR.eszJ2B0a("modifier is updated when deactivated");
        }
        if (oyaOvpOs()) {
            jAM6dcNA(jqavh);
        } else {
            this.rNBr2J6 = jqavh;
        }
    }

    public final boolean oZuW0() {
        return pXVfQS().xaBTL6e();
    }

    public final UjGBKKw.MY3jR oqgjooY() {
        return this.egwiL.egsKh();
    }

    @Override // androidx.compose.ui.layout.D4KLUvX
    public void osx7Pl0E() {
        EY5bX eY5bX;
        if (this.xINpNt2d != null) {
            eY5bX = this;
            qTUhfZ(eY5bX, false, false, false, 5, null);
        } else {
            dSqtT(this, false, false, false, 5, null);
            eY5bX = this;
        }
        fxz8mb.AAnYcst aAnYcstEImdmIyv = eY5bX.egwiL.eImdmIyv();
        if (aAnYcstEImdmIyv != null) {
            PNhZ1c pNhZ1c = eY5bX.zigsCJW;
            if (pNhZ1c != null) {
                pNhZ1c.oZ7qYn(this, aAnYcstEImdmIyv.jAM6dcNA());
                return;
            }
            return;
        }
        PNhZ1c pNhZ1c2 = eY5bX.zigsCJW;
        if (pNhZ1c2 != null) {
            PNhZ1c.aXYSYCVY(pNhZ1c2, false, 1, null);
        }
    }

    public final void owktvLvb(EY5bX eY5bX) {
        if (GU39Hcg.eszJ2B0a[eY5bX.kOOHmYh().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + eY5bX.kOOHmYh());
        }
        if (eY5bX.akPTh9t()) {
            qTUhfZ(eY5bX, true, false, false, 6, null);
            return;
        }
        if (eY5bX.wZvYQ()) {
            eY5bX.yRR2N(true);
        }
        if (eY5bX.baBvqf()) {
            dSqtT(eY5bX, true, false, false, 6, null);
        } else if (eY5bX.jNLC3lHE()) {
            eY5bX.eS7gMnr(true);
        }
    }

    @Override // androidx.compose.ui.layout.IMpOqqn
    public boolean oyaOvpOs() {
        return this.zigsCJW != null;
    }

    public final int pGHyP() {
        return pXVfQS().t6NhO2();
    }

    public final androidx.compose.runtime.collection.AAnYcst pIeOLUO0() {
        if (this.ytgMq) {
            this.sRtu3PUY.q1ORKN();
            androidx.compose.runtime.collection.AAnYcst aAnYcst = this.sRtu3PUY;
            aAnYcst.zDWsfFRp(aAnYcst.bsO5Vo(), cNOKsX());
            this.sRtu3PUY.ceTXybVl(dUMDR3);
            this.ytgMq = false;
        }
        return this.sRtu3PUY;
    }

    public final void pRC4y(Function1 function1) {
        this.mmRtg = function1;
    }

    public final UjGBKKw.AAnYcst pXVfQS() {
        return this.egwiL.ceTXybVl();
    }

    public final void pe41HzYS(int i10, int i11) {
        if (!(i11 >= 0)) {
            hery3p.MY3jR.eszJ2B0a("count (" + i11 + ") must be greater than 0");
        }
        int i12 = (i11 + i10) - 1;
        if (i10 > i12) {
            return;
        }
        while (true) {
            fDw2PHn((EY5bX) this.vskcqLTQ.zDWsfFRp(i12));
            if (i12 == i10) {
                return;
            } else {
                i12--;
            }
        }
    }

    public final void pfHToxF() {
        this.egwiL.sgXstV();
    }

    public final int pjLCAo(int i10) {
        return ajI4U().zDWsfFRp(i10);
    }

    public final boolean pwNLHN6() {
        return this.zYD7SXW6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // androidx.compose.ui.node.PNhZ1c.AAnYcst
    public void q1ORKN() {
        DrXCNOo9 drXCNOo9M7KrVcu = m7KrVcu();
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(128);
        boolean zRjljd6i = TPlO3.rjljd6i(iEszJ2B0a);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8YFlnvGrD = drXCNOo9M7KrVcu.yFlnvGrD();
        if (!zRjljd6i && (rfq3aa8YFlnvGrD = rfq3aa8YFlnvGrD.rOicYIrx()) == null) {
            return;
        }
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8POWyalWZ = drXCNOo9M7KrVcu.pOWyalWZ(zRjljd6i); rfq3aa8POWyalWZ != null && (rfq3aa8POWyalWZ.zY0gbzI() & iEszJ2B0a) != 0; rfq3aa8POWyalWZ = rfq3aa8POWyalWZ.fxjjp3L()) {
            if ((rfq3aa8POWyalWZ.lRish() & iEszJ2B0a) != 0) {
                ?? DUI84 = rfq3aa8POWyalWZ;
                ?? aAnYcst = 0;
                while (DUI84 != 0) {
                    if (DUI84 instanceof IMpOqqn) {
                        ((IMpOqqn) DUI84).ydGaB1bU(m7KrVcu());
                    } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                        int i10 = 0;
                        DUI84 = DUI84;
                        aAnYcst = aAnYcst;
                        while (rfq3aa8AJzbOa5L != null) {
                            if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                i10++;
                                aAnYcst = aAnYcst;
                                if (i10 == 1) {
                                    DUI84 = rfq3aa8AJzbOa5L;
                                } else {
                                    if (aAnYcst == 0) {
                                        aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                    }
                                    if (DUI84 != 0) {
                                        aAnYcst.eLbhX59K(DUI84);
                                        DUI84 = 0;
                                    }
                                    aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                }
                            }
                            rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                            DUI84 = DUI84;
                            aAnYcst = aAnYcst;
                        }
                        if (i10 == 1) {
                        }
                    }
                    DUI84 = Lx1jI.dUI84(aAnYcst);
                }
            }
            if (rfq3aa8POWyalWZ == rfq3aa8YFlnvGrD) {
                return;
            }
        }
    }

    public final void q621agW(EY5bX eY5bX) {
        if (Intrinsics.areEqual(eY5bX, this.xINpNt2d)) {
            return;
        }
        this.xINpNt2d = eY5bX;
        if (eY5bX != null) {
            this.egwiL.rJCQt16();
            DrXCNOo9 drXCNOo9RoOlr = m7KrVcu().roOlr();
            for (DrXCNOo9 drXCNOo9YRhi0ouT = yRhi0ouT(); !Intrinsics.areEqual(drXCNOo9YRhi0ouT, drXCNOo9RoOlr) && drXCNOo9YRhi0ouT != null; drXCNOo9YRhi0ouT = drXCNOo9YRhi0ouT.roOlr()) {
                drXCNOo9YRhi0ouT.mbqfW();
            }
        }
        jwHWK();
    }

    public final boolean qCP0O() {
        return this.iAc5tE;
    }

    @Override // androidx.compose.runtime.Bv3FS
    public void qLLw0g() {
        if (!oyaOvpOs()) {
            hery3p.MY3jR.eszJ2B0a("onReuse is only expected on attached node");
        }
        AndroidViewHolder androidViewHolder = this.ca3iT;
        if (androidViewHolder != null) {
            androidViewHolder.qLLw0g();
        }
        androidx.compose.ui.layout.ZKBAd zKBAd = this.hPPIn;
        if (zKBAd != null) {
            zKBAd.qLLw0g();
        }
        if (bJd1xA()) {
            this.jjhZYMmG = false;
            o2Yc6s8();
        } else {
            jAMNa31d();
        }
        n40GqHTQ(androidx.compose.ui.semantics.VVpVRy.aXYSYCVY());
        this.jac3rpKK.oyaOvpOs();
        this.jac3rpKK.mK94T();
        owktvLvb(this);
    }

    public final void r5PETn() {
        if (jNLC3lHE() || baBvqf() || this.iAc5tE) {
            return;
        }
        I1KGSb0S.aXYSYCVY(this).eLbhX59K(this);
    }

    public final EY5bX rCZ0V() {
        EY5bX eY5bX = this.i2VlO;
        while (eY5bX != null && eY5bX.njNibPNp) {
            eY5bX = eY5bX.i2VlO;
        }
        return eY5bX;
    }

    public final Boolean rD35B() {
        UjGBKKw.MY3jR mY3jROqgjooY = oqgjooY();
        if (mY3jROqgjooY != null) {
            return Boolean.valueOf(mY3jROqgjooY.bsO5Vo());
        }
        return null;
    }

    public final void rE2D9ww() {
        if (this.jac3rpKK.rJCQt16(Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN) | Db8eU7XV.eszJ2B0a(EmiUtil.EMI_PLAN_REQUEST_CODE) | Db8eU7XV.eszJ2B0a(4096))) {
            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = this.jac3rpKK.qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
                if (((Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN) & rfq3aa8QLLw0g.lRish()) != 0) | ((Db8eU7XV.eszJ2B0a(EmiUtil.EMI_PLAN_REQUEST_CODE) & rfq3aa8QLLw0g.lRish()) != 0) | ((Db8eU7XV.eszJ2B0a(4096) & rfq3aa8QLLw0g.lRish()) != 0)) {
                    TPlO3.eszJ2B0a(rfq3aa8QLLw0g);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // androidx.compose.ui.node.W7Cnq5
    public void rjljd6i(androidx.compose.runtime.RkdvoZ rkdvoZ) {
        this.aunfN = rkdvoZ;
        aXYSYCVY((fxz8mb.LNd998w) rkdvoZ.eszJ2B0a(androidx.compose.ui.platform.CuakH3s9.ivfTYNl()));
        eLbhX59K((fxz8mb.AXWzg4r) rkdvoZ.eszJ2B0a(androidx.compose.ui.platform.CuakH3s9.q1ORKN()));
        zPJpxWz((TEyEX) rkdvoZ.eszJ2B0a(androidx.compose.ui.platform.CuakH3s9.rtsRj()));
        VX4rr vX4rr = this.jac3rpKK;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        if ((vX4rr.rjljd6i() & iEszJ2B0a) != 0) {
            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = vX4rr.qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
                if ((rfq3aa8QLLw0g.lRish() & iEszJ2B0a) != 0) {
                    ?? DUI84 = rfq3aa8QLLw0g;
                    ?? aAnYcst = 0;
                    while (DUI84 != 0) {
                        if (DUI84 instanceof androidx.compose.ui.node.GU39Hcg) {
                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = ((androidx.compose.ui.node.GU39Hcg) DUI84).wtGiK9b();
                            if (rfq3aa8WtGiK9b.aaT6EaG()) {
                                TPlO3.ivfTYNl(rfq3aa8WtGiK9b);
                            } else {
                                rfq3aa8WtGiK9b.jcL6PiUV(true);
                            }
                        } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                            int i10 = 0;
                            DUI84 = DUI84;
                            aAnYcst = aAnYcst;
                            while (rfq3aa8AJzbOa5L != null) {
                                if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                    i10++;
                                    aAnYcst = aAnYcst;
                                    if (i10 == 1) {
                                        DUI84 = rfq3aa8AJzbOa5L;
                                    } else {
                                        if (aAnYcst == 0) {
                                            aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                        }
                                        if (DUI84 != 0) {
                                            aAnYcst.eLbhX59K(DUI84);
                                            DUI84 = 0;
                                        }
                                        aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                    }
                                }
                                rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                            }
                            if (i10 == 1) {
                            }
                        }
                        DUI84 = Lx1jI.dUI84(aAnYcst);
                    }
                }
                if ((rfq3aa8QLLw0g.zY0gbzI() & iEszJ2B0a) == 0) {
                    return;
                }
            }
        }
    }

    public final DrXCNOo9 rrOpSI() {
        if (this.vzUOf) {
            DrXCNOo9 drXCNOo9M7KrVcu = m7KrVcu();
            DrXCNOo9 drXCNOo9E6rmnLZn = yRhi0ouT().e6rmnLZn();
            this.tEbMphw = null;
            while (!Intrinsics.areEqual(drXCNOo9M7KrVcu, drXCNOo9E6rmnLZn)) {
                if ((drXCNOo9M7KrVcu != null ? drXCNOo9M7KrVcu.rFPiQv6() : null) != null) {
                    this.tEbMphw = drXCNOo9M7KrVcu;
                    break;
                }
                drXCNOo9M7KrVcu = drXCNOo9M7KrVcu != null ? drXCNOo9M7KrVcu.e6rmnLZn() : null;
            }
        }
        DrXCNOo9 drXCNOo9 = this.tEbMphw;
        if (drXCNOo9 == null || drXCNOo9.rFPiQv6() != null) {
            return drXCNOo9;
        }
        hery3p.MY3jR.eLbhX59K("layer was not set");
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    public final void rtsRj(PNhZ1c pNhZ1c) {
        boolean z10;
        EY5bX eY5bX;
        int i10 = 0;
        if (!(this.zigsCJW == null)) {
            hery3p.MY3jR.aXYSYCVY("Cannot attach " + this + " as it already is attached.  Tree: " + nyeBEo(this, 0, 1, null));
        }
        EY5bX eY5bX2 = this.i2VlO;
        if (eY5bX2 == null) {
            z10 = true;
        } else if (Intrinsics.areEqual(eY5bX2 != null ? eY5bX2.zigsCJW : null, pNhZ1c)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Attaching to a different owner(");
            sb2.append(pNhZ1c);
            sb2.append(") than the parent's owner(");
            EY5bX eY5bXRCZ0V = rCZ0V();
            sb2.append(eY5bXRCZ0V != null ? eY5bXRCZ0V.zigsCJW : null);
            sb2.append("). This tree: ");
            sb2.append(nyeBEo(this, 0, 1, null));
            sb2.append(" Parent tree: ");
            EY5bX eY5bX3 = this.i2VlO;
            sb2.append(eY5bX3 != null ? nyeBEo(eY5bX3, 0, 1, null) : null);
            hery3p.MY3jR.aXYSYCVY(sb2.toString());
        }
        EY5bX eY5bXRCZ0V2 = rCZ0V();
        if (eY5bXRCZ0V2 == null) {
            pXVfQS().gUh8W(true);
            UjGBKKw.MY3jR mY3jROqgjooY = oqgjooY();
            if (mY3jROqgjooY != null) {
                mY3jROqgjooY.cS1hSU(true);
            }
        }
        yRhi0ouT().jHZuq(eY5bXRCZ0V2 != null ? eY5bXRCZ0V2.m7KrVcu() : null);
        this.zigsCJW = pNhZ1c;
        this.bBHqyf = (eY5bXRCZ0V2 != null ? eY5bXRCZ0V2.bBHqyf : -1) + 1;
        androidx.compose.ui.JQAVH jqavh = this.rNBr2J6;
        if (jqavh != null) {
            jAM6dcNA(jqavh);
        }
        this.rNBr2J6 = null;
        if (this.jac3rpKK.jAM6dcNA(Db8eU7XV.eszJ2B0a(8))) {
            o2Yc6s8();
        }
        pNhZ1c.oyaOvpOs(this);
        if (this.zYD7SXW6) {
            q621agW(this);
        } else {
            EY5bX eY5bX4 = this.i2VlO;
            if (eY5bX4 == null || (eY5bX = eY5bX4.xINpNt2d) == null) {
                eY5bX = this.xINpNt2d;
            }
            q621agW(eY5bX);
            if (this.xINpNt2d == null && this.jac3rpKK.jAM6dcNA(Db8eU7XV.eszJ2B0a(ConstantsKt.MINIMUM_BLOCK_SIZE))) {
                q621agW(this);
            }
        }
        if (!bJd1xA()) {
            this.jac3rpKK.oyaOvpOs();
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcstOsx7Pl0E = this.vskcqLTQ.osx7Pl0E();
        int iBsO5Vo = aAnYcstOsx7Pl0E.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstOsx7Pl0E.oyaOvpOs();
            do {
                ((EY5bX) objArrOyaOvpOs[i10]).rtsRj(pNhZ1c);
                i10++;
            } while (i10 < iBsO5Vo);
        }
        if (!bJd1xA()) {
            this.jac3rpKK.mK94T();
        }
        jwHWK();
        if (eY5bXRCZ0V2 != null) {
            eY5bXRCZ0V2.jwHWK();
        }
        DrXCNOo9 drXCNOo9RoOlr = m7KrVcu().roOlr();
        for (DrXCNOo9 drXCNOo9YRhi0ouT = yRhi0ouT(); !Intrinsics.areEqual(drXCNOo9YRhi0ouT, drXCNOo9RoOlr) && drXCNOo9YRhi0ouT != null; drXCNOo9YRhi0ouT = drXCNOo9YRhi0ouT.roOlr()) {
            drXCNOo9YRhi0ouT.mVdmkF();
        }
        Function1 function1 = this.gWHlGdCk;
        if (function1 != null) {
            function1.invoke(pNhZ1c);
        }
        this.egwiL.htsFy();
        if (bJd1xA()) {
            return;
        }
        rE2D9ww();
    }

    public final void rxiMtKDl() {
        this.egwiL.m7KrVcu();
    }

    @Override // androidx.compose.ui.layout.IMpOqqn
    public androidx.compose.ui.layout.Jg4Z0Io9 sMxPLer() {
        return m7KrVcu();
    }

    public final boolean sVizei() {
        long jYwA25jds = m7KrVcu().ywA25jds();
        return fxz8mb.AAnYcst.zPJpxWz(jYwA25jds) && fxz8mb.AAnYcst.rjljd6i(jYwA25jds);
    }

    public final void sgCXktTD(long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11) {
        yRhi0ouT().kD6QDVn(DrXCNOo9.xDFeab8G.aXYSYCVY(), DrXCNOo9.mpAwBV(yRhi0ouT(), j10, false, 2, null), jmXmcSi, true, z11);
    }

    public androidx.compose.runtime.RkdvoZ sgXstV() {
        return this.aunfN;
    }

    public androidx.compose.ui.JQAVH supclA() {
        return this.tsE7SX;
    }

    public final void sxIF4R1() {
        this.egwiL.aNB31q();
    }

    public final void tLvuDX9(boolean z10, boolean z11, boolean z12) {
        PNhZ1c pNhZ1c;
        if (this.xnFvJEz || this.njNibPNp || (pNhZ1c = this.zigsCJW) == null) {
            return;
        }
        PNhZ1c.eTQUrp(pNhZ1c, this, false, z10, z11, 2, null);
        if (z12) {
            pXVfQS().zY0gbzI(z10);
        }
    }

    public final void tV9jQB5() {
        if (this.lxTJQA == W7Cnq5.NotUsed) {
            mK94T();
        }
        UjGBKKw.MY3jR mY3jROqgjooY = oqgjooY();
        Intrinsics.checkNotNull(mY3jROqgjooY);
        mY3jROqgjooY.rOicYIrx();
    }

    public String toString() {
        return androidx.compose.ui.platform.ANa7XE.eszJ2B0a(this, null) + " children: " + f4bPf().size() + " measurePolicy: " + zlPyDfl();
    }

    public final void u4hrVG5i(long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11) {
        yRhi0ouT().kD6QDVn(DrXCNOo9.xDFeab8G.eszJ2B0a(), DrXCNOo9.mpAwBV(yRhi0ouT(), j10, false, 2, null), jmXmcSi, z10, z11);
    }

    public final void ueK9oLv(androidx.compose.ui.layout.ZKBAd zKBAd) {
        this.hPPIn = zKBAd;
    }

    public final void vBYu1(AndroidViewHolder androidViewHolder) {
        this.ca3iT = androidViewHolder;
    }

    public final void vY04b(boolean z10) {
        this.zYD7SXW6 = z10;
    }

    public final boolean wZvYQ() {
        return this.egwiL.fk0tr();
    }

    public final void wsnPLH(boolean z10) {
        this.iAc5tE = z10;
    }

    public final void wtGiK9b() {
        PNhZ1c pNhZ1c = this.zigsCJW;
        if (pNhZ1c == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot detach node that is already detached!  Tree: ");
            EY5bX eY5bXRCZ0V = rCZ0V();
            sb2.append(eY5bXRCZ0V != null ? nyeBEo(eY5bXRCZ0V, 0, 1, null) : null);
            hery3p.MY3jR.eLbhX59K(sb2.toString());
            throw new KotlinNothingValueException();
        }
        EY5bX eY5bXRCZ0V2 = rCZ0V();
        if (eY5bXRCZ0V2 != null) {
            eY5bXRCZ0V2.oG3PNj();
            eY5bXRCZ0V2.jwHWK();
            UjGBKKw.AAnYcst aAnYcstPXVfQS = pXVfQS();
            W7Cnq5 w7Cnq5 = W7Cnq5.NotUsed;
            aAnYcstPXVfQS.rJZoEBN(w7Cnq5);
            UjGBKKw.MY3jR mY3jROqgjooY = oqgjooY();
            if (mY3jROqgjooY != null) {
                mY3jROqgjooY.rGuJugJ(w7Cnq5);
            }
        }
        this.egwiL.gOqrBax();
        Function1 function1 = this.mmRtg;
        if (function1 != null) {
            function1.invoke(pNhZ1c);
        }
        if (this.jac3rpKK.jAM6dcNA(Db8eU7XV.eszJ2B0a(8))) {
            o2Yc6s8();
        }
        this.jac3rpKK.eTQUrp();
        this.xnFvJEz = true;
        androidx.compose.runtime.collection.AAnYcst aAnYcstOsx7Pl0E = this.vskcqLTQ.osx7Pl0E();
        int iBsO5Vo = aAnYcstOsx7Pl0E.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstOsx7Pl0E.oyaOvpOs();
            int i10 = 0;
            do {
                ((EY5bX) objArrOyaOvpOs[i10]).wtGiK9b();
                i10++;
            } while (i10 < iBsO5Vo);
        }
        this.xnFvJEz = false;
        this.jac3rpKK.n84TFkA9();
        pNhZ1c.n84TFkA9(this);
        this.zigsCJW = null;
        q621agW(null);
        this.bBHqyf = 0;
        pXVfQS().rGuJugJ();
        UjGBKKw.MY3jR mY3jROqgjooY2 = oqgjooY();
        if (mY3jROqgjooY2 != null) {
            mY3jROqgjooY2.lAA5v0F();
        }
    }

    public final int wzitIAJ8(int i10) {
        return ajI4U().oZ7qYn(i10);
    }

    public final void xtDvlagA(int i10, int i11) {
        androidx.compose.ui.layout.CuakH3s9.MY3jR placementScope;
        DrXCNOo9 drXCNOo9M7KrVcu;
        if (this.lxTJQA == W7Cnq5.NotUsed) {
            mK94T();
        }
        EY5bX eY5bXRCZ0V = rCZ0V();
        if (eY5bXRCZ0V == null || (drXCNOo9M7KrVcu = eY5bXRCZ0V.m7KrVcu()) == null || (placementScope = drXCNOo9M7KrVcu.vZ7b2()) == null) {
            placementScope = I1KGSb0S.aXYSYCVY(this).getPlacementScope();
        }
        androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(placementScope, pXVfQS(), i10, i11, 0.0f, 4, null);
    }

    public final void yRR2N(boolean z10) {
        PNhZ1c pNhZ1c;
        if (this.njNibPNp || (pNhZ1c = this.zigsCJW) == null) {
            return;
        }
        pNhZ1c.q1ORKN(this, true, z10);
    }

    public final DrXCNOo9 yRhi0ouT() {
        return this.jac3rpKK.yxejkub();
    }

    public fxz8mb.LNd998w ydGaB1bU() {
        return this.kEFka3;
    }

    public final int yeAakhkZ(int i10) {
        return ajI4U().osx7Pl0E(i10);
    }

    public final AndroidViewHolder yiLiUsMh() {
        return this.ca3iT;
    }

    public final boolean z3luKc() {
        return this.rNBr2J6 != null;
    }

    @Override // androidx.compose.ui.node.W7Cnq5
    public void zDWsfFRp(int i10) {
        this.gmzPK = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // androidx.compose.ui.node.W7Cnq5
    public void zPJpxWz(TEyEX tEyEX) {
        if (Intrinsics.areEqual(this.gzG2nSGx, tEyEX)) {
            return;
        }
        this.gzG2nSGx = tEyEX;
        VX4rr vX4rr = this.jac3rpKK;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(16);
        if ((vX4rr.rjljd6i() & iEszJ2B0a) != 0) {
            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = vX4rr.qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
                if ((rfq3aa8QLLw0g.lRish() & iEszJ2B0a) != 0) {
                    ?? DUI84 = rfq3aa8QLLw0g;
                    ?? aAnYcst = 0;
                    while (DUI84 != 0) {
                        if (DUI84 instanceof Wg91SLQ) {
                            ((Wg91SLQ) DUI84).t6NhO2();
                        } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                            int i10 = 0;
                            DUI84 = DUI84;
                            aAnYcst = aAnYcst;
                            while (rfq3aa8AJzbOa5L != null) {
                                if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                    i10++;
                                    aAnYcst = aAnYcst;
                                    if (i10 == 1) {
                                        DUI84 = rfq3aa8AJzbOa5L;
                                    } else {
                                        if (aAnYcst == 0) {
                                            aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                        }
                                        if (DUI84 != 0) {
                                            aAnYcst.eLbhX59K(DUI84);
                                            DUI84 = 0;
                                        }
                                        aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                    }
                                }
                                rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                            }
                            if (i10 == 1) {
                            }
                        }
                        DUI84 = Lx1jI.dUI84(aAnYcst);
                    }
                }
                if ((rfq3aa8QLLw0g.zY0gbzI() & iEszJ2B0a) == 0) {
                    return;
                }
            }
        }
    }

    public int zgyCN88q() {
        return this.vo5p9AUA;
    }

    public androidx.compose.ui.layout.UvR31Td zlPyDfl() {
        return this.lw3QOa;
    }

    public /* synthetic */ EY5bX(boolean z10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? androidx.compose.ui.semantics.VVpVRy.aXYSYCVY() : i10);
    }
}
