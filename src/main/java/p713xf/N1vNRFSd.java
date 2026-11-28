package p713xf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class N1vNRFSd {
    public static final int eszJ2B0a = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.aXYSYCVY = url;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.aXYSYCVY, ((AAnYcst) obj).aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "UrlResource(url=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends N1vNRFSd {
        public final int aXYSYCVY;

        public MY3jR(int i10) {
            super(null);
            this.aXYSYCVY = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && this.aXYSYCVY == ((MY3jR) obj).aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "LocalIntResource(id=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ N1vNRFSd(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public N1vNRFSd() {
    }
}
