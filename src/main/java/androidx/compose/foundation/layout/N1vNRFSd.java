package androidx.compose.foundation.layout;

import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final InterfaceC0355N1vNRFSd aXYSYCVY = new Lx1jI();
    public static final InterfaceC0355N1vNRFSd eLbhX59K = new LNd998w();
    public static final VVpVRy zDWsfFRp = new Bv3FS();
    public static final VVpVRy ivfTYNl = new AAnYcst();
    public static final XbU7b osx7Pl0E = new RFQ3AA8();
    public static final XbU7b dUI84 = new HicDZW();
    public static final XbU7b oZ7qYn = new GU39Hcg();
    public static final XbU7b rjljd6i = new W7Cnq5();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements VVpVRy {
        @Override // androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public void aXYSYCVY(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, int[] iArr2) {
            N1vNRFSd.eszJ2B0a.qLLw0g(i10, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Bottom";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements VVpVRy {
        @Override // androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public void aXYSYCVY(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, int[] iArr2) {
            N1vNRFSd.eszJ2B0a.zPJpxWz(iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Top";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements XbU7b {
        public final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(0);

        @Override // androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public void aXYSYCVY(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, int[] iArr2) {
            N1vNRFSd.eszJ2B0a.uTIfLNK0(i10, iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
        public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
            if (aXWzg4r == fxz8mb.AXWzg4r.Ltr) {
                N1vNRFSd.eszJ2B0a.uTIfLNK0(i10, iArr, iArr2, false);
            } else {
                N1vNRFSd.eszJ2B0a.uTIfLNK0(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd, androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public float eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "Arrangement#SpaceBetween";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements XbU7b {
        public final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(0);

        @Override // androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public void aXYSYCVY(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, int[] iArr2) {
            N1vNRFSd.eszJ2B0a.uYRSwDm(i10, iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
        public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
            if (aXWzg4r == fxz8mb.AXWzg4r.Ltr) {
                N1vNRFSd.eszJ2B0a.uYRSwDm(i10, iArr, iArr2, false);
            } else {
                N1vNRFSd.eszJ2B0a.uYRSwDm(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd, androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public float eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "Arrangement#SpaceEvenly";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements XbU7b {
        public final boolean aXYSYCVY;
        public final Function2 eLbhX59K;
        public final float eszJ2B0a;
        public final float zDWsfFRp;

        public /* synthetic */ JQAVH(float f10, boolean z10, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, z10, function2);
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public void aXYSYCVY(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, int[] iArr2) {
            eLbhX59K(lNd998w, i10, iArr, fxz8mb.AXWzg4r.Ltr, iArr2);
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
        public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
            int i11;
            int i12;
            if (iArr.length == 0) {
                return;
            }
            int iE0iijGfH = lNd998w.e0iijGfH(this.eszJ2B0a);
            boolean z10 = this.aXYSYCVY && aXWzg4r == fxz8mb.AXWzg4r.Rtl;
            N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
            if (z10) {
                int length = iArr.length - 1;
                i11 = 0;
                i12 = 0;
                while (-1 < length) {
                    int i13 = iArr[length];
                    int iMin = Math.min(i11, i10 - i13);
                    iArr2[length] = iMin;
                    int iMin2 = Math.min(iE0iijGfH, (i10 - iMin) - i13);
                    int i14 = iArr2[length] + i13 + iMin2;
                    length--;
                    i12 = iMin2;
                    i11 = i14;
                }
            } else {
                int length2 = iArr.length;
                int i15 = 0;
                i11 = 0;
                i12 = 0;
                int i16 = 0;
                while (i15 < length2) {
                    int i17 = iArr[i15];
                    int iMin3 = Math.min(i11, i10 - i17);
                    iArr2[i16] = iMin3;
                    int iMin4 = Math.min(iE0iijGfH, (i10 - iMin3) - i17);
                    int i18 = iArr2[i16] + i17 + iMin4;
                    i15++;
                    i12 = iMin4;
                    i11 = i18;
                    i16++;
                }
            }
            int i19 = i11 - i12;
            Function2 function2 = this.eLbhX59K;
            if (function2 == null || i19 >= i10) {
                return;
            }
            int iIntValue = ((Number) function2.invoke(Integer.valueOf(i10 - i19), aXWzg4r)).intValue();
            int length3 = iArr2.length;
            for (int i20 = 0; i20 < length3; i20++) {
                iArr2[i20] = iArr2[i20] + iIntValue;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JQAVH)) {
                return false;
            }
            JQAVH jqavh = (JQAVH) obj;
            return fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, jqavh.eszJ2B0a) && this.aXYSYCVY == jqavh.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, jqavh.eLbhX59K);
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd, androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public float eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iUYRSwDm = ((fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31;
            Function2 function2 = this.eLbhX59K;
            return iUYRSwDm + (function2 == null ? 0 : function2.hashCode());
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.aXYSYCVY ? "" : "Absolute");
            sb2.append("Arrangement#spacedAligned(");
            sb2.append((Object) fxz8mb.GU39Hcg.yxejkub(this.eszJ2B0a));
            sb2.append(", ");
            sb2.append(this.eLbhX59K);
            sb2.append(')');
            return sb2.toString();
        }

        public JQAVH(float f10, boolean z10, Function2 function2) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = function2;
            this.zDWsfFRp = f10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements InterfaceC0355N1vNRFSd {
        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
        public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
            if (aXWzg4r == fxz8mb.AXWzg4r.Ltr) {
                N1vNRFSd.eszJ2B0a.qLLw0g(i10, iArr, iArr2, false);
            } else {
                N1vNRFSd.eszJ2B0a.zPJpxWz(iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#End";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements InterfaceC0355N1vNRFSd {
        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
        public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
            if (aXWzg4r == fxz8mb.AXWzg4r.Ltr) {
                N1vNRFSd.eszJ2B0a.zPJpxWz(iArr, iArr2, false);
            } else {
                N1vNRFSd.eszJ2B0a.qLLw0g(i10, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#Start";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();
        public static final InterfaceC0355N1vNRFSd aXYSYCVY = new AAnYcst();
        public static final InterfaceC0355N1vNRFSd eLbhX59K = new C0353MY3jR();
        public static final InterfaceC0355N1vNRFSd zDWsfFRp = new RFQ3AA8();
        public static final InterfaceC0355N1vNRFSd ivfTYNl = new C0354N1vNRFSd();
        public static final InterfaceC0355N1vNRFSd osx7Pl0E = new XbU7b();
        public static final InterfaceC0355N1vNRFSd dUI84 = new LNd998w();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements InterfaceC0355N1vNRFSd {
            @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
            public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
                N1vNRFSd.eszJ2B0a.zPJpxWz(iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Left";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements InterfaceC0355N1vNRFSd {
            @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
            public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
                N1vNRFSd.eszJ2B0a.q1ORKN(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceAround";
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0353MY3jR implements InterfaceC0355N1vNRFSd {
            @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
            public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
                N1vNRFSd.eszJ2B0a.rjljd6i(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Center";
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.N1vNRFSd$MY3jR$N1vNRFSd, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0354N1vNRFSd implements InterfaceC0355N1vNRFSd {
            @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
            public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
                N1vNRFSd.eszJ2B0a.uTIfLNK0(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceBetween";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements InterfaceC0355N1vNRFSd {
            @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
            public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
                N1vNRFSd.eszJ2B0a.qLLw0g(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Right";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b implements InterfaceC0355N1vNRFSd {
            @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
            public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
                N1vNRFSd.eszJ2B0a.uYRSwDm(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceEvenly";
            }
        }

        public final InterfaceC0355N1vNRFSd aXYSYCVY() {
            return zDWsfFRp;
        }

        public final XbU7b eLbhX59K(float f10) {
            return new JQAVH(f10, false, null, 0 == true ? 1 : 0);
        }

        public final InterfaceC0355N1vNRFSd eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0355N1vNRFSd {
        void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2);

        default float eszJ2B0a() {
            return fxz8mb.GU39Hcg.qLLw0g(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements XbU7b {
        public final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(0);

        @Override // androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public void aXYSYCVY(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, int[] iArr2) {
            N1vNRFSd.eszJ2B0a.rjljd6i(i10, iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
        public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
            if (aXWzg4r == fxz8mb.AXWzg4r.Ltr) {
                N1vNRFSd.eszJ2B0a.rjljd6i(i10, iArr, iArr2, false);
            } else {
                N1vNRFSd.eszJ2B0a.rjljd6i(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd, androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public float eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "Arrangement#Center";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function2 {
        public static final SFMiYa INSTANCE = new SFMiYa();

        public SFMiYa() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (fxz8mb.AXWzg4r) obj2);
        }

        public final Integer invoke(int i10, fxz8mb.AXWzg4r aXWzg4r) {
            return Integer.valueOf(androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g().eszJ2B0a(0, i10, aXWzg4r));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.RFQ3AA8.AAnYcst $alignment;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst) {
            super(2);
            this.$alignment = aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (fxz8mb.AXWzg4r) obj2);
        }

        public final Integer invoke(int i10, fxz8mb.AXWzg4r aXWzg4r) {
            return Integer.valueOf(this.$alignment.eszJ2B0a(0, i10, aXWzg4r));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface VVpVRy {
        void aXYSYCVY(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, int[] iArr2);

        default float eszJ2B0a() {
            return fxz8mb.GU39Hcg.qLLw0g(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements XbU7b {
        public final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(0);

        @Override // androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public void aXYSYCVY(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, int[] iArr2) {
            N1vNRFSd.eszJ2B0a.q1ORKN(i10, iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd
        public void eLbhX59K(fxz8mb.LNd998w lNd998w, int i10, int[] iArr, fxz8mb.AXWzg4r aXWzg4r, int[] iArr2) {
            if (aXWzg4r == fxz8mb.AXWzg4r.Ltr) {
                N1vNRFSd.eszJ2B0a.q1ORKN(i10, iArr, iArr2, false);
            } else {
                N1vNRFSd.eszJ2B0a.q1ORKN(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd, androidx.compose.foundation.layout.N1vNRFSd.VVpVRy
        public float eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "Arrangement#SpaceAround";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b extends InterfaceC0355N1vNRFSd, VVpVRy {
    }

    public final XbU7b aXYSYCVY() {
        return osx7Pl0E;
    }

    public final InterfaceC0355N1vNRFSd dUI84() {
        return aXYSYCVY;
    }

    public final InterfaceC0355N1vNRFSd eLbhX59K() {
        return eLbhX59K;
    }

    public final VVpVRy eszJ2B0a() {
        return ivfTYNl;
    }

    public final XbU7b ivfTYNl() {
        return oZ7qYn;
    }

    public final InterfaceC0355N1vNRFSd mTWLV(float f10, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst) {
        return new JQAVH(f10, true, new U080F(aAnYcst), null);
    }

    public final VVpVRy oZ7qYn() {
        return zDWsfFRp;
    }

    public final XbU7b osx7Pl0E() {
        return dUI84;
    }

    public final void q1ORKN(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = !(iArr.length == 0) ? (i10 - i12) / iArr.length : 0.0f;
        float f10 = length / 2;
        if (z10) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = Math.round(f10);
                f10 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f10);
            f10 += i16 + length;
            i11++;
            i15++;
        }
    }

    public final void qLLw0g(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        int i14 = i10 - i12;
        if (!z10) {
            int length = iArr.length;
            int i15 = 0;
            while (i11 < length) {
                int i16 = iArr[i11];
                iArr2[i15] = i14;
                i14 += i16;
                i11++;
                i15++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i17 = iArr[length2];
            iArr2[length2] = i14;
            i14 += i17;
        }
    }

    public final void rjljd6i(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float f10 = (i10 - i12) / 2;
        if (!z10) {
            int length = iArr.length;
            int i14 = 0;
            while (i11 < length) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f10);
                f10 += i15;
                i11++;
                i14++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i16 = iArr[length2];
            iArr2[length2] = Math.round(f10);
            f10 += i16;
        }
    }

    public final void uTIfLNK0(int i10, int[] iArr, int[] iArr2, boolean z10) {
        if (iArr.length == 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float fMax = (i10 - i12) / Math.max(ArraysKt.getLastIndex(iArr), 1);
        float f10 = (z10 && iArr.length == 1) ? fMax : 0.0f;
        if (z10) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i14 = iArr[length];
                iArr2[length] = Math.round(f10);
                f10 += i14 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i15 = 0;
        while (i11 < length2) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f10);
            f10 += i16 + fMax;
            i11++;
            i15++;
        }
    }

    public final void uYRSwDm(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = (i10 - i12) / (iArr.length + 1);
        if (z10) {
            float f10 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = Math.round(f10);
                f10 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f11 = length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f11);
            f11 += i16 + length;
            i11++;
            i15++;
        }
    }

    public final XbU7b yxejkub(float f10) {
        return new JQAVH(f10, true, SFMiYa.INSTANCE, null);
    }

    public final XbU7b zDWsfFRp() {
        return rjljd6i;
    }

    public final void zPJpxWz(int[] iArr, int[] iArr2, boolean z10) {
        int i10 = 0;
        if (!z10) {
            int length = iArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i10 < length) {
                int i13 = iArr[i10];
                iArr2[i11] = i12;
                i12 += i13;
                i10++;
                i11++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i14 = iArr[length2];
            iArr2[length2] = i10;
            i10 += i14;
        }
    }
}
