package p773zh;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final Context eszJ2B0a;

        public AAnYcst(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.eszJ2B0a = context;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final Context eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Deeplink(context=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: zh.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2401MY3jR implements MY3jR {
        public final int aXYSYCVY;
        public final p744yh.RFQ3AA8 eLbhX59K;
        public final Context eszJ2B0a;

        public C2401MY3jR(Context context, int i10, p744yh.RFQ3AA8 item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.eszJ2B0a = context;
            this.aXYSYCVY = i10;
            this.eLbhX59K = item;
        }

        public final p744yh.RFQ3AA8 aXYSYCVY() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2401MY3jR)) {
                return false;
            }
            C2401MY3jR c2401MY3jR = (C2401MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c2401MY3jR.eszJ2B0a) && this.aXYSYCVY == c2401MY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, c2401MY3jR.eLbhX59K);
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            Context context = this.eszJ2B0a;
            return ((((context == null ? 0 : context.hashCode()) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "CardClicked(context=" + this.eszJ2B0a + ", index=" + this.aXYSYCVY + ", item=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return -2059565492;
        }

        public String toString() {
            return SFMiYa.RETRY;
        }
    }
}
