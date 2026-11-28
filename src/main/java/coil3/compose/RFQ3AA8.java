package coil3.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface RFQ3AA8 {
    public static final C0813RFQ3AA8 eszJ2B0a = C0813RFQ3AA8.eszJ2B0a;
    public static final RFQ3AA8 aXYSYCVY = new AAnYcst();
    public static final RFQ3AA8 eLbhX59K = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        @Override // coil3.compose.RFQ3AA8
        public boolean aXYSYCVY(Object obj, Object obj2) {
            if (this == obj2) {
                return true;
            }
            if (!(obj instanceof aa9a0.XbU7b) || !(obj2 instanceof aa9a0.XbU7b)) {
                return Intrinsics.areEqual(obj, obj2);
            }
            aa9a0.XbU7b xbU7b = (aa9a0.XbU7b) obj;
            aa9a0.XbU7b xbU7b2 = (aa9a0.XbU7b) obj2;
            return Intrinsics.areEqual(xbU7b.eLbhX59K(), xbU7b2.eLbhX59K()) && Intrinsics.areEqual(xbU7b.zDWsfFRp(), xbU7b2.zDWsfFRp()) && Intrinsics.areEqual(xbU7b.rJCQt16(), xbU7b2.rJCQt16()) && Intrinsics.areEqual(xbU7b.jAM6dcNA(), xbU7b2.jAM6dcNA()) && Intrinsics.areEqual(xbU7b.rjljd6i(), xbU7b2.rjljd6i()) && Intrinsics.areEqual(xbU7b.c1pvtY(), xbU7b2.c1pvtY()) && xbU7b.sMxPLer() == xbU7b2.sMxPLer() && xbU7b.bsO5Vo() == xbU7b2.bsO5Vo();
        }

        @Override // coil3.compose.RFQ3AA8
        public int eLbhX59K(Object obj) {
            if (!(obj instanceof aa9a0.XbU7b)) {
                if (obj != null) {
                    return obj.hashCode();
                }
                return 0;
            }
            aa9a0.XbU7b xbU7b = (aa9a0.XbU7b) obj;
            int iHashCode = ((xbU7b.eLbhX59K().hashCode() * 31) + xbU7b.zDWsfFRp().hashCode()) * 31;
            String strRJCQt16 = xbU7b.rJCQt16();
            int iHashCode2 = (((iHashCode + (strRJCQt16 != null ? strRJCQt16.hashCode() : 0)) * 31) + xbU7b.jAM6dcNA().hashCode()) * 31;
            String strRjljd6i = xbU7b.rjljd6i();
            return ((((((iHashCode2 + (strRjljd6i != null ? strRjljd6i.hashCode() : 0)) * 31) + xbU7b.c1pvtY().hashCode()) * 31) + xbU7b.sMxPLer().hashCode()) * 31) + xbU7b.bsO5Vo().hashCode();
        }

        public String toString() {
            return "AsyncImageModelEqualityDelegate.Default";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        @Override // coil3.compose.RFQ3AA8
        public boolean aXYSYCVY(Object obj, Object obj2) {
            return Intrinsics.areEqual(obj, obj2);
        }

        @Override // coil3.compose.RFQ3AA8
        public int eLbhX59K(Object obj) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "AsyncImageModelEqualityDelegate.AllProperties";
        }
    }

    /* JADX INFO: renamed from: coil3.compose.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0813RFQ3AA8 {
        public static final /* synthetic */ C0813RFQ3AA8 eszJ2B0a = new C0813RFQ3AA8();
    }

    boolean aXYSYCVY(Object obj, Object obj2);

    int eLbhX59K(Object obj);
}
