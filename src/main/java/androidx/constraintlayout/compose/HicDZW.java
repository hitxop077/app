package androidx.constraintlayout.compose;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public int aXYSYCVY;
    public final List eszJ2B0a = new ArrayList();
    public final int eLbhX59K = 1000;
    public int zDWsfFRp = 1000;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final Object eszJ2B0a;

        public AAnYcst(Object id2, int i10) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.eszJ2B0a = id2;
            this.aXYSYCVY = i10;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY;
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "HorizontalAnchor(id=" + this.eszJ2B0a + ", index=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ androidx.constraintlayout.compose.XbU7b[] $elements;
        final /* synthetic */ int $id;
        final /* synthetic */ float $margin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(int i10, float f10, androidx.constraintlayout.compose.XbU7b[] xbU7bArr) {
            super(1);
            this.$id = i10;
            this.$margin = f10;
            this.$elements = xbU7bArr;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((H8UuVVi) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(H8UuVVi state) {
            Intrinsics.checkNotNullParameter(state, "state");
            c70hupm.MY3jR mY3jRAXYSYCVY = state.aXYSYCVY(Integer.valueOf(this.$id), vdb0zgj.N1vNRFSd.AAnYcst.BOTTOM);
            androidx.constraintlayout.compose.XbU7b[] xbU7bArr = this.$elements;
            ArrayList arrayList = new ArrayList(xbU7bArr.length);
            for (androidx.constraintlayout.compose.XbU7b xbU7b : xbU7bArr) {
                arrayList.add(xbU7b.eLbhX59K());
            }
            Object[] array = arrayList.toArray(new Object[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            mY3jRAXYSYCVY.ydGaB1bU(Arrays.copyOf(array, array.length));
            mY3jRAXYSYCVY.bsO5Vo(state.zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(this.$margin)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Object eszJ2B0a;

        public MY3jR(Object id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.eszJ2B0a = id2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "BaselineAnchor(id=" + this.eszJ2B0a + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ int $id;
        final /* synthetic */ float $offset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(int i10, float f10) {
            super(1);
            this.$id = i10;
            this.$offset = f10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((H8UuVVi) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(H8UuVVi state) {
            Intrinsics.checkNotNullParameter(state, "state");
            c70hupm.RFQ3AA8 rfq3aa8UYRSwDm = state.uYRSwDm(Integer.valueOf(this.$id));
            float f10 = this.$offset;
            if (state.mTWLV() == fxz8mb.AXWzg4r.Ltr) {
                rfq3aa8UYRSwDm.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(f10));
            } else {
                rfq3aa8UYRSwDm.dUI84(fxz8mb.GU39Hcg.oZ7qYn(f10));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final int aXYSYCVY;
        public final Object eszJ2B0a;

        public RFQ3AA8(Object id2, int i10) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.eszJ2B0a = id2;
            this.aXYSYCVY = i10;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "VerticalAnchor(id=" + this.eszJ2B0a + ", index=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ androidx.constraintlayout.compose.XbU7b[] $elements;
        final /* synthetic */ int $id;
        final /* synthetic */ float $margin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(int i10, float f10, androidx.constraintlayout.compose.XbU7b[] xbU7bArr) {
            super(1);
            this.$id = i10;
            this.$margin = f10;
            this.$elements = xbU7bArr;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((H8UuVVi) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(H8UuVVi state) {
            Intrinsics.checkNotNullParameter(state, "state");
            c70hupm.MY3jR mY3jRAXYSYCVY = state.aXYSYCVY(Integer.valueOf(this.$id), vdb0zgj.N1vNRFSd.AAnYcst.TOP);
            androidx.constraintlayout.compose.XbU7b[] xbU7bArr = this.$elements;
            ArrayList arrayList = new ArrayList(xbU7bArr.length);
            for (androidx.constraintlayout.compose.XbU7b xbU7b : xbU7bArr) {
                arrayList.add(xbU7b.eLbhX59K());
            }
            Object[] array = arrayList.toArray(new Object[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            mY3jRAXYSYCVY.ydGaB1bU(Arrays.copyOf(array, array.length));
            mY3jRAXYSYCVY.bsO5Vo(state.zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(this.$margin)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        final /* synthetic */ int $id;
        final /* synthetic */ float $offset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(int i10, float f10) {
            super(1);
            this.$id = i10;
            this.$offset = f10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((H8UuVVi) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(H8UuVVi state) {
            Intrinsics.checkNotNullParameter(state, "state");
            c70hupm.RFQ3AA8 rfq3aa8UYRSwDm = state.uYRSwDm(Integer.valueOf(this.$id));
            float f10 = this.$offset;
            if (state.mTWLV() == fxz8mb.AXWzg4r.Ltr) {
                rfq3aa8UYRSwDm.dUI84(fxz8mb.GU39Hcg.oZ7qYn(f10));
            } else {
                rfq3aa8UYRSwDm.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(f10));
            }
        }
    }

    public static /* synthetic */ AAnYcst eLbhX59K(HicDZW hicDZW, androidx.constraintlayout.compose.XbU7b[] xbU7bArr, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBottomBarrier-3ABfNKs");
        }
        if ((i10 & 2) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return hicDZW.aXYSYCVY(xbU7bArr, f10);
    }

    public static /* synthetic */ AAnYcst oZ7qYn(HicDZW hicDZW, androidx.constraintlayout.compose.XbU7b[] xbU7bArr, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTopBarrier-3ABfNKs");
        }
        if ((i10 & 2) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return hicDZW.dUI84(xbU7bArr, f10);
    }

    public final AAnYcst aXYSYCVY(androidx.constraintlayout.compose.XbU7b[] elements, float f10) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iOsx7Pl0E = osx7Pl0E();
        this.eszJ2B0a.add(new LNd998w(iOsx7Pl0E, f10, elements));
        qLLw0g(15);
        for (androidx.constraintlayout.compose.XbU7b xbU7b : elements) {
            qLLw0g(xbU7b.hashCode());
        }
        qLLw0g(fxz8mb.GU39Hcg.uYRSwDm(f10));
        return new AAnYcst(Integer.valueOf(iOsx7Pl0E), 0);
    }

    public final AAnYcst dUI84(androidx.constraintlayout.compose.XbU7b[] elements, float f10) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iOsx7Pl0E = osx7Pl0E();
        this.eszJ2B0a.add(new W7Cnq5(iOsx7Pl0E, f10, elements));
        qLLw0g(12);
        for (androidx.constraintlayout.compose.XbU7b xbU7b : elements) {
            qLLw0g(xbU7b.hashCode());
        }
        qLLw0g(fxz8mb.GU39Hcg.uYRSwDm(f10));
        return new AAnYcst(Integer.valueOf(iOsx7Pl0E), 0);
    }

    public final void eszJ2B0a(H8UuVVi state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(state);
        }
    }

    public final RFQ3AA8 ivfTYNl(float f10) {
        int iOsx7Pl0E = osx7Pl0E();
        this.eszJ2B0a.add(new XbU7b(iOsx7Pl0E, f10));
        qLLw0g(1);
        qLLw0g(fxz8mb.GU39Hcg.uYRSwDm(f10));
        return new RFQ3AA8(Integer.valueOf(iOsx7Pl0E), 0);
    }

    public final int osx7Pl0E() {
        int i10 = this.zDWsfFRp;
        this.zDWsfFRp = i10 + 1;
        return i10;
    }

    public final void qLLw0g(int i10) {
        this.aXYSYCVY = ((this.aXYSYCVY * 1009) + i10) % 1000000007;
    }

    public final int rjljd6i() {
        return this.aXYSYCVY;
    }

    public final RFQ3AA8 zDWsfFRp(float f10) {
        int iOsx7Pl0E = osx7Pl0E();
        this.eszJ2B0a.add(new N1vNRFSd(iOsx7Pl0E, f10));
        qLLw0g(5);
        qLLw0g(fxz8mb.GU39Hcg.uYRSwDm(f10));
        return new RFQ3AA8(Integer.valueOf(iOsx7Pl0E), 0);
    }

    public void zPJpxWz() {
        this.eszJ2B0a.clear();
        this.zDWsfFRp = this.eLbhX59K;
        this.aXYSYCVY = 0;
    }
}
