package Y2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class U080F {
    public final MY3jR aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String label, String deeplink) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.eszJ2B0a = label;
            this.aXYSYCVY = deeplink;
        }

        public final String aXYSYCVY() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "CTA(label=" + this.eszJ2B0a + ", deeplink=" + this.aXYSYCVY + ")";
        }
    }

    public U080F(String msg, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.eszJ2B0a = msg;
        this.aXYSYCVY = mY3jR;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, u080f.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, u080f.aXYSYCVY);
    }

    public final MY3jR eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        MY3jR mY3jR = this.aXYSYCVY;
        return iHashCode + (mY3jR == null ? 0 : mY3jR.hashCode());
    }

    public String toString() {
        return "MaxHistoryNoteCardData(msg=" + this.eszJ2B0a + ", cta=" + this.aXYSYCVY + ")";
    }
}
