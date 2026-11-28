package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Bv3FS {
        public final YcaGN aXYSYCVY;
        public final VVpVRy eLbhX59K;
        public final String eszJ2B0a;

        public /* synthetic */ AAnYcst(String str, YcaGN ycaGN, VVpVRy vVpVRy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : ycaGN, (i10 & 4) != 0 ? null : vVpVRy);
        }

        @Override // androidx.compose.ui.text.Bv3FS
        public YcaGN aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(aXYSYCVY(), aAnYcst.aXYSYCVY()) && Intrinsics.areEqual(eszJ2B0a(), aAnYcst.eszJ2B0a());
        }

        @Override // androidx.compose.ui.text.Bv3FS
        public VVpVRy eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            YcaGN ycaGNAXYSYCVY = aXYSYCVY();
            int iHashCode2 = (iHashCode + (ycaGNAXYSYCVY != null ? ycaGNAXYSYCVY.hashCode() : 0)) * 31;
            VVpVRy vVpVRyEszJ2B0a = eszJ2B0a();
            return iHashCode2 + (vVpVRyEszJ2B0a != null ? vVpVRyEszJ2B0a.hashCode() : 0);
        }

        public String toString() {
            return "LinkAnnotation.Url(url=" + this.eszJ2B0a + ')';
        }

        public AAnYcst(String str, YcaGN ycaGN, VVpVRy vVpVRy) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = ycaGN;
            this.eLbhX59K = vVpVRy;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Bv3FS {
        public final YcaGN aXYSYCVY;
        public final VVpVRy eLbhX59K;
        public final String eszJ2B0a;

        public /* synthetic */ MY3jR(String str, YcaGN ycaGN, VVpVRy vVpVRy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : ycaGN, vVpVRy);
        }

        @Override // androidx.compose.ui.text.Bv3FS
        public YcaGN aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(aXYSYCVY(), mY3jR.aXYSYCVY()) && Intrinsics.areEqual(eszJ2B0a(), mY3jR.eszJ2B0a());
        }

        @Override // androidx.compose.ui.text.Bv3FS
        public VVpVRy eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            YcaGN ycaGNAXYSYCVY = aXYSYCVY();
            int iHashCode2 = (iHashCode + (ycaGNAXYSYCVY != null ? ycaGNAXYSYCVY.hashCode() : 0)) * 31;
            VVpVRy vVpVRyEszJ2B0a = eszJ2B0a();
            return iHashCode2 + (vVpVRyEszJ2B0a != null ? vVpVRyEszJ2B0a.hashCode() : 0);
        }

        public String toString() {
            return "LinkAnnotation.Clickable(tag=" + this.eszJ2B0a + ')';
        }

        public MY3jR(String str, YcaGN ycaGN, VVpVRy vVpVRy) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = ycaGN;
            this.eLbhX59K = vVpVRy;
        }
    }

    public /* synthetic */ Bv3FS(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract YcaGN aXYSYCVY();

    public abstract VVpVRy eszJ2B0a();

    public Bv3FS() {
    }
}
