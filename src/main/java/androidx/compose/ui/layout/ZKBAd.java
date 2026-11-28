package androidx.compose.ui.layout;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Wl27nX2;
import androidx.compose.ui.node.IvVqPzQ;
import androidx.compose.ui.platform.EmRtIy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZKBAd implements androidx.compose.runtime.Bv3FS {
    public int cOkM2;
    public ZIAa4n gmzPK;
    public final androidx.compose.ui.node.EY5bX njNibPNp;
    public androidx.compose.runtime.O5Z56VT6 vo5p9AUA;
    public int xINpNt2d;
    public int xnFvJEz;
    public int zYD7SXW6;
    public final HashMap fdmP9GD = new HashMap();
    public final HashMap vskcqLTQ = new HashMap();
    public final RFQ3AA8 pz7TsV = new RFQ3AA8();
    public final AAnYcst dNE3s = new AAnYcst();
    public final HashMap i2VlO = new HashMap();
    public final ZIAa4n.MY3jR zigsCJW = new ZIAa4n.MY3jR(null, 1, null);
    public final Map ca3iT = new LinkedHashMap();
    public final androidx.compose.runtime.collection.AAnYcst bBHqyf = new androidx.compose.runtime.collection.AAnYcst(new Object[16], 0);
    public final String sRtu3PUY = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements Wg91SLQ, QLaNltKD {
        public final /* synthetic */ RFQ3AA8 njNibPNp;

        public AAnYcst() {
            this.njNibPNp = ZKBAd.this.pz7TsV;
        }

        @Override // fxz8mb.Bv3FS
        public float aNB31q(long j10) {
            return this.njNibPNp.aNB31q(j10);
        }

        @Override // fxz8mb.LNd998w
        public int e0iijGfH(float f10) {
            return this.njNibPNp.e0iijGfH(f10);
        }

        @Override // fxz8mb.Bv3FS
        public long elpzZmY(float f10) {
            return this.njNibPNp.elpzZmY(f10);
        }

        @Override // fxz8mb.LNd998w
        public float getDensity() {
            return this.njNibPNp.getDensity();
        }

        @Override // androidx.compose.ui.layout.NUIvmoc
        public fxz8mb.AXWzg4r getLayoutDirection() {
            return this.njNibPNp.getLayoutDirection();
        }

        @Override // fxz8mb.Bv3FS
        public float hdY4U1I() {
            return this.njNibPNp.hdY4U1I();
        }

        @Override // androidx.compose.ui.layout.QLaNltKD
        public O0DWnU i8UtiT(int i10, int i11, Map map, Function1 function1, Function1 function2) {
            return this.njNibPNp.i8UtiT(i10, i11, map, function1, function2);
        }

        @Override // fxz8mb.LNd998w
        public float n84TFkA9(int i10) {
            return this.njNibPNp.n84TFkA9(i10);
        }

        @Override // androidx.compose.ui.layout.NUIvmoc
        public boolean nCkWf() {
            return this.njNibPNp.nCkWf();
        }

        @Override // androidx.compose.ui.layout.QLaNltKD
        public O0DWnU qTUhfZ(int i10, int i11, Map map, Function1 function1) {
            return this.njNibPNp.qTUhfZ(i10, i11, map, function1);
        }

        @Override // fxz8mb.LNd998w
        public float r1Qlf(long j10) {
            return this.njNibPNp.r1Qlf(j10);
        }

        @Override // fxz8mb.LNd998w
        public long r5PETn(long j10) {
            return this.njNibPNp.r5PETn(j10);
        }

        @Override // fxz8mb.LNd998w
        public long rrOpSI(float f10) {
            return this.njNibPNp.rrOpSI(f10);
        }

        @Override // fxz8mb.LNd998w
        public long sgXstV(long j10) {
            return this.njNibPNp.sgXstV(j10);
        }

        @Override // androidx.compose.ui.layout.Wg91SLQ
        public List tV9jQB5(Object obj, Function2 function2) {
            androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) ZKBAd.this.vskcqLTQ.get(obj);
            List listD3penA = eY5bX != null ? eY5bX.d3penA() : null;
            return listD3penA != null ? listD3penA : ZKBAd.this.fk0tr(obj, function2);
        }

        @Override // fxz8mb.LNd998w
        public float u4hrVG5i(float f10) {
            return this.njNibPNp.u4hrVG5i(f10);
        }

        @Override // fxz8mb.LNd998w
        public int vY04b(long j10) {
            return this.njNibPNp.vY04b(j10);
        }

        @Override // fxz8mb.LNd998w
        public float wsnPLH(float f10) {
            return this.njNibPNp.wsnPLH(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ MY3jR $nodeState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GU39Hcg(MY3jR mY3jR, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$nodeState = mY3jR;
            this.$content = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1750409193, i10, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:493)");
            }
            boolean zEszJ2B0a = this.$nodeState.eszJ2B0a();
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$content;
            sFMiYa.zPJpxWz(207, Boolean.valueOf(zEszJ2B0a));
            boolean zRtsRj = sFMiYa.rtsRj(zEszJ2B0a);
            sFMiYa.rJCQt16(-869707859);
            if (zEszJ2B0a) {
                function2.invoke(sFMiYa, 0);
            } else {
                sFMiYa.eszJ2B0a(zRtsRj);
            }
            sFMiYa.uYRSwDm();
            sFMiYa.f4bPf();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends androidx.compose.ui.node.EY5bX.XbU7b {
        public final /* synthetic */ Function2 eLbhX59K;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements O0DWnU {
            public final /* synthetic */ ZKBAd aXYSYCVY;
            public final /* synthetic */ int eLbhX59K;
            public final /* synthetic */ O0DWnU eszJ2B0a;
            public final /* synthetic */ O0DWnU zDWsfFRp;

            public AAnYcst(O0DWnU o0DWnU, ZKBAd zKBAd, int i10, O0DWnU o0DWnU2) {
                this.aXYSYCVY = zKBAd;
                this.eLbhX59K = i10;
                this.zDWsfFRp = o0DWnU2;
                this.eszJ2B0a = o0DWnU;
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public int getHeight() {
                return this.eszJ2B0a.getHeight();
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public int getWidth() {
                return this.eszJ2B0a.getWidth();
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public Map jAM6dcNA() {
                return this.eszJ2B0a.jAM6dcNA();
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public void oyaOvpOs() {
                this.aXYSYCVY.zYD7SXW6 = this.eLbhX59K;
                this.zDWsfFRp.oyaOvpOs();
                ZKBAd zKBAd = this.aXYSYCVY;
                zKBAd.c1pvtY(zKBAd.zYD7SXW6);
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public Function1 rtsRj() {
                return this.eszJ2B0a.rtsRj();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements O0DWnU {
            public final /* synthetic */ ZKBAd aXYSYCVY;
            public final /* synthetic */ int eLbhX59K;
            public final /* synthetic */ O0DWnU eszJ2B0a;
            public final /* synthetic */ O0DWnU zDWsfFRp;

            public MY3jR(O0DWnU o0DWnU, ZKBAd zKBAd, int i10, O0DWnU o0DWnU2) {
                this.aXYSYCVY = zKBAd;
                this.eLbhX59K = i10;
                this.zDWsfFRp = o0DWnU2;
                this.eszJ2B0a = o0DWnU;
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public int getHeight() {
                return this.eszJ2B0a.getHeight();
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public int getWidth() {
                return this.eszJ2B0a.getWidth();
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public Map jAM6dcNA() {
                return this.eszJ2B0a.jAM6dcNA();
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public void oyaOvpOs() {
                this.aXYSYCVY.xINpNt2d = this.eLbhX59K;
                this.zDWsfFRp.oyaOvpOs();
                this.aXYSYCVY.eImdmIyv();
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public Function1 rtsRj() {
                return this.eszJ2B0a.rtsRj();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Function2 function2, String str) {
            super(str);
            this.eLbhX59K = function2;
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public O0DWnU mo12measure3p2s80s(QLaNltKD qLaNltKD, List list, long j10) {
            ZKBAd.this.pz7TsV.jAM6dcNA(qLaNltKD.getLayoutDirection());
            ZKBAd.this.pz7TsV.osx7Pl0E(qLaNltKD.getDensity());
            ZKBAd.this.pz7TsV.yxejkub(qLaNltKD.hdY4U1I());
            if (qLaNltKD.nCkWf() || ZKBAd.this.njNibPNp.htsFy() == null) {
                ZKBAd.this.zYD7SXW6 = 0;
                O0DWnU o0DWnU = (O0DWnU) this.eLbhX59K.invoke(ZKBAd.this.pz7TsV, fxz8mb.AAnYcst.eszJ2B0a(j10));
                return new AAnYcst(o0DWnU, ZKBAd.this, ZKBAd.this.zYD7SXW6, o0DWnU);
            }
            ZKBAd.this.xINpNt2d = 0;
            O0DWnU o0DWnU2 = (O0DWnU) this.eLbhX59K.invoke(ZKBAd.this.dNE3s, fxz8mb.AAnYcst.eszJ2B0a(j10));
            return new MY3jR(o0DWnU2, ZKBAd.this, ZKBAd.this.xINpNt2d, o0DWnU2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Map.Entry<Object, AjKBk.MY3jR> entry) {
            boolean z10;
            Object key = entry.getKey();
            AjKBk.MY3jR value = entry.getValue();
            int iSMxPLer = ZKBAd.this.bBHqyf.sMxPLer(key);
            if (iSMxPLer < 0 || iSMxPLer >= ZKBAd.this.xINpNt2d) {
                value.dispose();
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements Wg91SLQ {
        public float gmzPK;
        public fxz8mb.AXWzg4r njNibPNp = fxz8mb.AXWzg4r.Rtl;
        public float vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements O0DWnU {
            public final /* synthetic */ int aXYSYCVY;
            public final /* synthetic */ Function1 dUI84;
            public final /* synthetic */ Map eLbhX59K;
            public final /* synthetic */ int eszJ2B0a;
            public final /* synthetic */ RFQ3AA8 ivfTYNl;
            public final /* synthetic */ ZKBAd osx7Pl0E;
            public final /* synthetic */ Function1 zDWsfFRp;

            public MY3jR(int i10, int i11, Map map, Function1 function1, RFQ3AA8 rfq3aa8, ZKBAd zKBAd, Function1 function2) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = i11;
                this.eLbhX59K = map;
                this.zDWsfFRp = function1;
                this.ivfTYNl = rfq3aa8;
                this.osx7Pl0E = zKBAd;
                this.dUI84 = function2;
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public int getHeight() {
                return this.aXYSYCVY;
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public int getWidth() {
                return this.eszJ2B0a;
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public Map jAM6dcNA() {
                return this.eLbhX59K;
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public void oyaOvpOs() {
                androidx.compose.ui.node.YcaGN ycaGNLfkSI;
                if (!this.ivfTYNl.nCkWf() || (ycaGNLfkSI = this.osx7Pl0E.njNibPNp.m7KrVcu().lfkSI()) == null) {
                    this.dUI84.invoke(this.osx7Pl0E.njNibPNp.m7KrVcu().vZ7b2());
                } else {
                    this.dUI84.invoke(ycaGNLfkSI.vZ7b2());
                }
            }

            @Override // androidx.compose.ui.layout.O0DWnU
            public Function1 rtsRj() {
                return this.zDWsfFRp;
            }
        }

        public RFQ3AA8() {
        }

        @Override // fxz8mb.LNd998w
        public float getDensity() {
            return this.vo5p9AUA;
        }

        @Override // androidx.compose.ui.layout.NUIvmoc
        public fxz8mb.AXWzg4r getLayoutDirection() {
            return this.njNibPNp;
        }

        @Override // fxz8mb.Bv3FS
        public float hdY4U1I() {
            return this.gmzPK;
        }

        @Override // androidx.compose.ui.layout.QLaNltKD
        public O0DWnU i8UtiT(int i10, int i11, Map map, Function1 function1, Function1 function2) {
            if (!((i10 & p497q7.SFMiYa.QR_KEY_BLACK) == 0 && ((-16777216) & i11) == 0)) {
                hery3p.MY3jR.aXYSYCVY("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new MY3jR(i10, i11, map, function1, this, ZKBAd.this, function2);
        }

        public void jAM6dcNA(fxz8mb.AXWzg4r aXWzg4r) {
            this.njNibPNp = aXWzg4r;
        }

        @Override // androidx.compose.ui.layout.NUIvmoc
        public boolean nCkWf() {
            return ZKBAd.this.njNibPNp.kOOHmYh() == androidx.compose.ui.node.EY5bX.N1vNRFSd.LookaheadLayingOut || ZKBAd.this.njNibPNp.kOOHmYh() == androidx.compose.ui.node.EY5bX.N1vNRFSd.LookaheadMeasuring;
        }

        public void osx7Pl0E(float f10) {
            this.vo5p9AUA = f10;
        }

        @Override // androidx.compose.ui.layout.Wg91SLQ
        public List tV9jQB5(Object obj, Function2 function2) {
            return ZKBAd.this.f4bPf(obj, function2);
        }

        public void yxejkub(float f10) {
            this.gmzPK = f10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements AjKBk.MY3jR {
        public final /* synthetic */ Object aXYSYCVY;

        public W7Cnq5(Object obj) {
            this.aXYSYCVY = obj;
        }

        @Override // androidx.compose.ui.layout.AjKBk.MY3jR
        public void aXYSYCVY(int i10, long j10) {
            androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) ZKBAd.this.i2VlO.get(this.aXYSYCVY);
            if (eY5bX == null || !eY5bX.oyaOvpOs()) {
                return;
            }
            int size = eY5bX.f4bPf().size();
            if (i10 < 0 || i10 >= size) {
                throw new IndexOutOfBoundsException("Index (" + i10 + ") is out of bound of [0, " + size + ')');
            }
            if (eY5bX.bsO5Vo()) {
                throw new IllegalArgumentException("Pre-measure called on node that is not placed");
            }
            androidx.compose.ui.node.EY5bX eY5bX2 = ZKBAd.this.njNibPNp;
            eY5bX2.xnFvJEz = true;
            androidx.compose.ui.node.I1KGSb0S.aXYSYCVY(eY5bX).oZ7qYn((androidx.compose.ui.node.EY5bX) eY5bX.f4bPf().get(i10), j10);
            eY5bX2.xnFvJEz = false;
        }

        @Override // androidx.compose.ui.layout.AjKBk.MY3jR
        public void dispose() {
            ZKBAd.this.nyeBEo();
            androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) ZKBAd.this.i2VlO.remove(this.aXYSYCVY);
            if (eY5bX != null) {
                if (ZKBAd.this.cOkM2 <= 0) {
                    throw new IllegalStateException("No pre-composed items to dispose");
                }
                int iIndexOf = ZKBAd.this.njNibPNp.fIz14cTt().indexOf(eY5bX);
                if (iIndexOf < ZKBAd.this.njNibPNp.fIz14cTt().size() - ZKBAd.this.cOkM2) {
                    throw new IllegalStateException("Item is not in pre-composed item range");
                }
                ZKBAd.this.xnFvJEz++;
                ZKBAd.this.cOkM2--;
                int size = (ZKBAd.this.njNibPNp.fIz14cTt().size() - ZKBAd.this.cOkM2) - ZKBAd.this.xnFvJEz;
                ZKBAd.this.jdF33N(iIndexOf, size, 1);
                ZKBAd.this.c1pvtY(size);
            }
        }

        @Override // androidx.compose.ui.layout.AjKBk.MY3jR
        public int eLbhX59K() {
            List listF4bPf;
            androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) ZKBAd.this.i2VlO.get(this.aXYSYCVY);
            if (eY5bX == null || (listF4bPf = eY5bX.f4bPf()) == null) {
                return 0;
            }
            return listF4bPf.size();
        }

        @Override // androidx.compose.ui.layout.AjKBk.MY3jR
        public void eszJ2B0a(Object obj, Function1 function1) {
            androidx.compose.ui.node.VX4rr vX4rrE13FQ6;
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g;
            androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) ZKBAd.this.i2VlO.get(this.aXYSYCVY);
            if (eY5bX == null || (vX4rrE13FQ6 = eY5bX.e13FQ6()) == null || (rfq3aa8QLLw0g = vX4rrE13FQ6.qLLw0g()) == null) {
                return;
            }
            IvVqPzQ.ivfTYNl(rfq3aa8QLLw0g, obj, function1);
        }
    }

    public ZKBAd(androidx.compose.ui.node.EY5bX eY5bX, ZIAa4n zIAa4n) {
        this.njNibPNp = eY5bX;
        this.gmzPK = zIAa4n;
    }

    public static /* synthetic */ void gA0EO(ZKBAd zKBAd, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 1;
        }
        zKBAd.jdF33N(i10, i11, i12);
    }

    public final androidx.compose.ui.node.EY5bX aNB31q(Object obj) {
        int i10;
        if (this.xnFvJEz == 0) {
            return null;
        }
        int size = this.njNibPNp.fIz14cTt().size() - this.cOkM2;
        int i11 = size - this.xnFvJEz;
        int i12 = size - 1;
        int i13 = i12;
        while (true) {
            if (i13 < i11) {
                i10 = -1;
                break;
            }
            if (Intrinsics.areEqual(eTQUrp(i13), obj)) {
                i10 = i13;
                break;
            }
            i13--;
        }
        if (i10 == -1) {
            while (true) {
                if (i12 < i11) {
                    i13 = i12;
                    break;
                }
                Object obj2 = this.fdmP9GD.get((androidx.compose.ui.node.EY5bX) this.njNibPNp.fIz14cTt().get(i12));
                Intrinsics.checkNotNull(obj2);
                MY3jR mY3jR = (MY3jR) obj2;
                if (mY3jR.osx7Pl0E() == BcXKTU.eszJ2B0a || this.gmzPK.aXYSYCVY(obj, mY3jR.osx7Pl0E())) {
                    mY3jR.uTIfLNK0(obj);
                    i13 = i12;
                    i10 = i13;
                    break;
                }
                i12--;
            }
        }
        if (i10 == -1) {
            return null;
        }
        if (i13 != i11) {
            jdF33N(i13, i11, 1);
        }
        this.xnFvJEz--;
        androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) this.njNibPNp.fIz14cTt().get(i11);
        Object obj3 = this.fdmP9GD.get(eY5bX);
        Intrinsics.checkNotNull(obj3);
        MY3jR mY3jR2 = (MY3jR) obj3;
        mY3jR2.oZ7qYn(AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null));
        mY3jR2.q1ORKN(true);
        mY3jR2.qLLw0g(true);
        return eY5bX;
    }

    public final androidx.compose.ui.node.EY5bX bsO5Vo(int i10) {
        androidx.compose.ui.node.EY5bX eY5bX = new androidx.compose.ui.node.EY5bX(true, 0, 2, null);
        androidx.compose.ui.node.EY5bX eY5bX2 = this.njNibPNp;
        eY5bX2.xnFvJEz = true;
        this.njNibPNp.nZaGFW(i10, eY5bX);
        eY5bX2.xnFvJEz = false;
        return eY5bX;
    }

    public final void c1pvtY(int i10) {
        boolean z10 = false;
        this.xnFvJEz = 0;
        int size = (this.njNibPNp.fIz14cTt().size() - this.cOkM2) - 1;
        if (i10 <= size) {
            this.zigsCJW.clear();
            if (i10 <= size) {
                int i11 = i10;
                while (true) {
                    this.zigsCJW.add(eTQUrp(i11));
                    if (i11 == size) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.gmzPK.eszJ2B0a(this.zigsCJW);
            androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
            Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
            boolean z11 = false;
            while (size >= i10) {
                try {
                    androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) this.njNibPNp.fIz14cTt().get(size);
                    Object obj = this.fdmP9GD.get(eY5bX);
                    Intrinsics.checkNotNull(obj);
                    MY3jR mY3jR2 = (MY3jR) obj;
                    Object objOsx7Pl0E = mY3jR2.osx7Pl0E();
                    if (this.zigsCJW.contains(objOsx7Pl0E)) {
                        this.xnFvJEz++;
                        if (mY3jR2.eszJ2B0a()) {
                            egsKh(eY5bX);
                            mY3jR2.dUI84(false);
                            z11 = true;
                        }
                    } else {
                        androidx.compose.ui.node.EY5bX eY5bX2 = this.njNibPNp;
                        eY5bX2.xnFvJEz = true;
                        this.fdmP9GD.remove(eY5bX);
                        Wl27nX2 wl27nX2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (wl27nX2AXYSYCVY != null) {
                            wl27nX2AXYSYCVY.dispose();
                        }
                        this.njNibPNp.pe41HzYS(size, 1);
                        eY5bX2.xnFvJEz = false;
                    }
                    this.vskcqLTQ.remove(objOsx7Pl0E);
                    size--;
                } catch (Throwable th2) {
                    mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                    throw th2;
                }
            }
            Unit unit = Unit.INSTANCE;
            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
            z10 = z11;
        }
        if (z10) {
            androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.uYRSwDm();
        }
        nyeBEo();
    }

    public final void ceTXybVl(androidx.compose.runtime.O5Z56VT6 o5z56vt6) {
        this.vo5p9AUA = o5z56vt6;
    }

    public final void d3penA(ZIAa4n zIAa4n) {
        if (this.gmzPK != zIAa4n) {
            this.gmzPK = zIAa4n;
            wtGiK9b(false);
            androidx.compose.ui.node.EY5bX.dSqtT(this.njNibPNp, false, false, false, 7, null);
        }
    }

    public final void eImdmIyv() {
        CollectionsKt.removeAll(this.ca3iT.entrySet(), new N1vNRFSd());
    }

    public final Object eTQUrp(int i10) {
        Object obj = this.fdmP9GD.get((androidx.compose.ui.node.EY5bX) this.njNibPNp.fIz14cTt().get(i10));
        Intrinsics.checkNotNull(obj);
        return ((MY3jR) obj).osx7Pl0E();
    }

    public final void egsKh(androidx.compose.ui.node.EY5bX eY5bX) {
        androidx.compose.ui.node.UjGBKKw.AAnYcst aAnYcstPXVfQS = eY5bX.pXVfQS();
        androidx.compose.ui.node.EY5bX.W7Cnq5 w7Cnq5 = androidx.compose.ui.node.EY5bX.W7Cnq5.NotUsed;
        aAnYcstPXVfQS.rJZoEBN(w7Cnq5);
        androidx.compose.ui.node.UjGBKKw.MY3jR mY3jROqgjooY = eY5bX.oqgjooY();
        if (mY3jROqgjooY != null) {
            mY3jROqgjooY.rGuJugJ(w7Cnq5);
        }
    }

    @Override // androidx.compose.runtime.Bv3FS
    public void eszJ2B0a() {
        sMxPLer();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0083  */
    public final List f4bPf(Object obj, Function2 function2) {
        ZKBAd zKBAd;
        nyeBEo();
        androidx.compose.ui.node.EY5bX.N1vNRFSd n1vNRFSdKOOHmYh = this.njNibPNp.kOOHmYh();
        androidx.compose.ui.node.EY5bX.N1vNRFSd n1vNRFSd = androidx.compose.ui.node.EY5bX.N1vNRFSd.Measuring;
        if (!(n1vNRFSdKOOHmYh == n1vNRFSd || n1vNRFSdKOOHmYh == androidx.compose.ui.node.EY5bX.N1vNRFSd.LayingOut || n1vNRFSdKOOHmYh == androidx.compose.ui.node.EY5bX.N1vNRFSd.LookaheadMeasuring || n1vNRFSdKOOHmYh == androidx.compose.ui.node.EY5bX.N1vNRFSd.LookaheadLayingOut)) {
            hery3p.MY3jR.aXYSYCVY("subcompose can only be used inside the measure or layout blocks");
        }
        HashMap map = this.vskcqLTQ;
        Object obj2 = map.get(obj);
        if (obj2 == null) {
            obj2 = (androidx.compose.ui.node.EY5bX) this.i2VlO.remove(obj);
            if (obj2 != null) {
                if (!(this.cOkM2 > 0)) {
                    hery3p.MY3jR.aXYSYCVY("Check failed.");
                }
                this.cOkM2--;
            } else {
                androidx.compose.ui.node.EY5bX eY5bXANB31q = aNB31q(obj);
                if (eY5bXANB31q == null) {
                    eY5bXANB31q = bsO5Vo(this.zYD7SXW6);
                }
                obj2 = eY5bXANB31q;
            }
            map.put(obj, obj2);
        }
        androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) obj2;
        if (CollectionsKt.getOrNull(this.njNibPNp.fIz14cTt(), this.zYD7SXW6) == eY5bX) {
            zKBAd = this;
        } else {
            int iIndexOf = this.njNibPNp.fIz14cTt().indexOf(eY5bX);
            int i10 = this.zYD7SXW6;
            if (iIndexOf < i10) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i10 != iIndexOf) {
                zKBAd = this;
                gA0EO(zKBAd, iIndexOf, i10, 0, 4, null);
            } else {
                zKBAd = this;
            }
        }
        zKBAd.zYD7SXW6++;
        sgXstV(eY5bX, obj, function2);
        return (n1vNRFSdKOOHmYh == n1vNRFSd || n1vNRFSdKOOHmYh == androidx.compose.ui.node.EY5bX.N1vNRFSd.LayingOut) ? eY5bX.d3penA() : eY5bX.ceTXybVl();
    }

    public final List fk0tr(Object obj, Function2 function2) {
        if (this.bBHqyf.bsO5Vo() < this.xINpNt2d) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        int iBsO5Vo = this.bBHqyf.bsO5Vo();
        int i10 = this.xINpNt2d;
        if (iBsO5Vo == i10) {
            this.bBHqyf.eLbhX59K(obj);
        } else {
            this.bBHqyf.z3luKc(i10, obj);
        }
        this.xINpNt2d++;
        if (!this.i2VlO.containsKey(obj)) {
            this.ca3iT.put(obj, z3luKc(obj, function2));
            if (this.njNibPNp.kOOHmYh() == androidx.compose.ui.node.EY5bX.N1vNRFSd.LayingOut) {
                this.njNibPNp.yRR2N(true);
            } else {
                androidx.compose.ui.node.EY5bX.qTUhfZ(this.njNibPNp, true, false, false, 6, null);
            }
        }
        androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) this.i2VlO.get(obj);
        if (eY5bX == null) {
            return CollectionsKt.emptyList();
        }
        List listMdZSo = eY5bX.pXVfQS().mdZSo();
        int size = listMdZSo.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((androidx.compose.ui.node.UjGBKKw.AAnYcst) listMdZSo.get(i11)).lAA5v0F();
        }
        return listMdZSo;
    }

    @Override // androidx.compose.runtime.Bv3FS
    public void ivfTYNl() {
        wtGiK9b(true);
    }

    public final void jdF33N(int i10, int i11, int i12) {
        androidx.compose.ui.node.EY5bX eY5bX = this.njNibPNp;
        eY5bX.xnFvJEz = true;
        this.njNibPNp.bYzRfh(i10, i11, i12);
        eY5bX.xnFvJEz = false;
    }

    public final void mK94T() {
        if (this.xnFvJEz != this.njNibPNp.fIz14cTt().size()) {
            Iterator it2 = this.fdmP9GD.entrySet().iterator();
            while (it2.hasNext()) {
                ((MY3jR) ((Map.Entry) it2.next()).getValue()).qLLw0g(true);
            }
            if (this.njNibPNp.baBvqf()) {
                return;
            }
            androidx.compose.ui.node.EY5bX.dSqtT(this.njNibPNp, false, false, false, 7, null);
        }
    }

    public final void myMyVU(androidx.compose.ui.node.EY5bX eY5bX, MY3jR mY3jR) {
        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR2 = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR2.zDWsfFRp();
        Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR2.osx7Pl0E(lx1jIZDWsfFRp);
        try {
            androidx.compose.ui.node.EY5bX eY5bX2 = this.njNibPNp;
            eY5bX2.xnFvJEz = true;
            Function2 function2ELbhX59K = mY3jR.eLbhX59K();
            Wl27nX2 wl27nX2AXYSYCVY = mY3jR.aXYSYCVY();
            androidx.compose.runtime.O5Z56VT6 o5z56vt6 = this.vo5p9AUA;
            if (o5z56vt6 == null) {
                throw new IllegalStateException("parent composition reference not set");
            }
            mY3jR.rjljd6i(ydGaB1bU(wl27nX2AXYSYCVY, eY5bX, mY3jR.ivfTYNl(), o5z56vt6, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1750409193, true, new GU39Hcg(mY3jR, function2ELbhX59K))));
            mY3jR.q1ORKN(false);
            eY5bX2.xnFvJEz = false;
            Unit unit = Unit.INSTANCE;
            mY3jR2.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
        } catch (Throwable th2) {
            mY3jR2.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
            throw th2;
        }
    }

    public final UvR31Td n84TFkA9(Function2 function2) {
        return new LNd998w(function2, this.sRtu3PUY);
    }

    public final void nyeBEo() {
        int size = this.njNibPNp.fIz14cTt().size();
        if (this.fdmP9GD.size() != size) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + this.fdmP9GD.size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((size - this.xnFvJEz) - this.cOkM2 >= 0) {
            if (this.i2VlO.size() == this.cOkM2) {
                return;
            }
            throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.cOkM2 + ". Map size " + this.i2VlO.size()).toString());
        }
        throw new IllegalArgumentException(("Incorrect state. Total children " + size + ". Reusable children " + this.xnFvJEz + ". Precomposed children " + this.cOkM2).toString());
    }

    @Override // androidx.compose.runtime.Bv3FS
    public void qLLw0g() {
        wtGiK9b(false);
    }

    public final void sMxPLer() {
        androidx.compose.ui.node.EY5bX eY5bX = this.njNibPNp;
        eY5bX.xnFvJEz = true;
        Iterator it2 = this.fdmP9GD.values().iterator();
        while (it2.hasNext()) {
            Wl27nX2 wl27nX2AXYSYCVY = ((MY3jR) it2.next()).aXYSYCVY();
            if (wl27nX2AXYSYCVY != null) {
                wl27nX2AXYSYCVY.dispose();
            }
        }
        this.njNibPNp.iQJlO();
        eY5bX.xnFvJEz = false;
        this.fdmP9GD.clear();
        this.vskcqLTQ.clear();
        this.cOkM2 = 0;
        this.xnFvJEz = 0;
        this.i2VlO.clear();
        nyeBEo();
    }

    public final void sgXstV(androidx.compose.ui.node.EY5bX eY5bX, Object obj, Function2 function2) {
        HashMap map = this.fdmP9GD;
        Object obj2 = map.get(eY5bX);
        if (obj2 == null) {
            MY3jR mY3jR = new MY3jR(obj, JQAVH.eszJ2B0a.eszJ2B0a(), null, 4, null);
            map.put(eY5bX, mY3jR);
            obj2 = mY3jR;
        }
        MY3jR mY3jR2 = (MY3jR) obj2;
        Wl27nX2 wl27nX2AXYSYCVY = mY3jR2.aXYSYCVY();
        boolean zRtsRj = wl27nX2AXYSYCVY != null ? wl27nX2AXYSYCVY.rtsRj() : true;
        if (mY3jR2.eLbhX59K() != function2 || zRtsRj || mY3jR2.zDWsfFRp()) {
            mY3jR2.zPJpxWz(function2);
            myMyVU(eY5bX, mY3jR2);
            mY3jR2.qLLw0g(false);
        }
    }

    public final void wtGiK9b(boolean z10) {
        this.cOkM2 = 0;
        this.i2VlO.clear();
        int size = this.njNibPNp.fIz14cTt().size();
        if (this.xnFvJEz != size) {
            this.xnFvJEz = size;
            androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
            Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
            for (int i10 = 0; i10 < size; i10++) {
                try {
                    androidx.compose.ui.node.EY5bX eY5bX = (androidx.compose.ui.node.EY5bX) this.njNibPNp.fIz14cTt().get(i10);
                    MY3jR mY3jR2 = (MY3jR) this.fdmP9GD.get(eY5bX);
                    if (mY3jR2 != null && mY3jR2.eszJ2B0a()) {
                        egsKh(eY5bX);
                        if (z10) {
                            Wl27nX2 wl27nX2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (wl27nX2AXYSYCVY != null) {
                                wl27nX2AXYSYCVY.deactivate();
                            }
                            mY3jR2.oZ7qYn(AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null));
                        } else {
                            mY3jR2.dUI84(false);
                        }
                        mY3jR2.uTIfLNK0(BcXKTU.eszJ2B0a);
                    }
                } catch (Throwable th2) {
                    mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                    throw th2;
                }
            }
            Unit unit = Unit.INSTANCE;
            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
            this.vskcqLTQ.clear();
        }
        nyeBEo();
    }

    public final Wl27nX2 ydGaB1bU(Wl27nX2 wl27nX2, androidx.compose.ui.node.EY5bX eY5bX, boolean z10, androidx.compose.runtime.O5Z56VT6 o5z56vt6, Function2 function2) {
        if (wl27nX2 == null || wl27nX2.isDisposed()) {
            wl27nX2 = EmRtIy.eszJ2B0a(eY5bX, o5z56vt6);
        }
        if (z10) {
            wl27nX2.dUI84(function2);
            return wl27nX2;
        }
        wl27nX2.aXYSYCVY(function2);
        return wl27nX2;
    }

    public final AjKBk.MY3jR z3luKc(Object obj, Function2 function2) {
        if (!this.njNibPNp.oyaOvpOs()) {
            return new XbU7b();
        }
        nyeBEo();
        if (!this.vskcqLTQ.containsKey(obj)) {
            this.ca3iT.remove(obj);
            HashMap map = this.i2VlO;
            Object objANB31q = map.get(obj);
            if (objANB31q == null) {
                objANB31q = aNB31q(obj);
                if (objANB31q != null) {
                    jdF33N(this.njNibPNp.fIz14cTt().indexOf(objANB31q), this.njNibPNp.fIz14cTt().size(), 1);
                    this.cOkM2++;
                } else {
                    objANB31q = bsO5Vo(this.njNibPNp.fIz14cTt().size());
                    this.cOkM2++;
                }
                map.put(obj, objANB31q);
            }
            sgXstV((androidx.compose.ui.node.EY5bX) objANB31q, obj, function2);
        }
        return new W7Cnq5(obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Function2 aXYSYCVY;
        public Wl27nX2 eLbhX59K;
        public Object eszJ2B0a;
        public boolean ivfTYNl;
        public FjjWA4N osx7Pl0E;
        public boolean zDWsfFRp;

        public MY3jR(Object obj, Function2 function2, Wl27nX2 wl27nX2) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = function2;
            this.eLbhX59K = wl27nX2;
            this.osx7Pl0E = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
        }

        public final Wl27nX2 aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final void dUI84(boolean z10) {
            this.osx7Pl0E.setValue(Boolean.valueOf(z10));
        }

        public final Function2 eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final boolean eszJ2B0a() {
            return ((Boolean) this.osx7Pl0E.getValue()).booleanValue();
        }

        public final boolean ivfTYNl() {
            return this.ivfTYNl;
        }

        public final void oZ7qYn(FjjWA4N fjjWA4N) {
            this.osx7Pl0E = fjjWA4N;
        }

        public final Object osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public final void q1ORKN(boolean z10) {
            this.ivfTYNl = z10;
        }

        public final void qLLw0g(boolean z10) {
            this.zDWsfFRp = z10;
        }

        public final void rjljd6i(Wl27nX2 wl27nX2) {
            this.eLbhX59K = wl27nX2;
        }

        public final void uTIfLNK0(Object obj) {
            this.eszJ2B0a = obj;
        }

        public final boolean zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public final void zPJpxWz(Function2 function2) {
            this.aXYSYCVY = function2;
        }

        public /* synthetic */ MY3jR(Object obj, Function2 function2, Wl27nX2 wl27nX2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, function2, (i10 & 4) != 0 ? null : wl27nX2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements AjKBk.MY3jR {
        @Override // androidx.compose.ui.layout.AjKBk.MY3jR
        public void dispose() {
        }
    }
}
