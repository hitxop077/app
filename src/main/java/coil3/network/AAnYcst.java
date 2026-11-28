package coil3.network;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface AAnYcst {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;
    public static final AAnYcst aXYSYCVY = new coil3.network.internal.MY3jR();

    /* JADX INFO: renamed from: coil3.network.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0818AAnYcst {
        public final VI3TfJlk aXYSYCVY;
        public final SFMiYa eszJ2B0a = null;

        public C0818AAnYcst(VI3TfJlk vI3TfJlk) {
            this.aXYSYCVY = vI3TfJlk;
        }

        public final VI3TfJlk aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0818AAnYcst)) {
                return false;
            }
            C0818AAnYcst c0818AAnYcst = (C0818AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c0818AAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0818AAnYcst.aXYSYCVY);
        }

        public final SFMiYa eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            SFMiYa sFMiYa = this.eszJ2B0a;
            int iHashCode = (sFMiYa != null ? sFMiYa.hashCode() : 0) * 31;
            VI3TfJlk vI3TfJlk = this.aXYSYCVY;
            return iHashCode + (vI3TfJlk != null ? vI3TfJlk.hashCode() : 0);
        }

        public String toString() {
            return "ReadResult(request=" + this.eszJ2B0a + ", response=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
    }

    Object aXYSYCVY(VI3TfJlk vI3TfJlk, SFMiYa sFMiYa, VI3TfJlk vI3TfJlk2, aa9a0.SFMiYa sFMiYa2, Continuation continuation);

    Object eszJ2B0a(VI3TfJlk vI3TfJlk, SFMiYa sFMiYa, aa9a0.SFMiYa sFMiYa2, Continuation continuation);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final MY3jR aXYSYCVY = new MY3jR(null);
        public static final RFQ3AA8 eLbhX59K = new RFQ3AA8();
        public final VI3TfJlk eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        public RFQ3AA8(VI3TfJlk vI3TfJlk) {
            this.eszJ2B0a = vI3TfJlk;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final VI3TfJlk eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            VI3TfJlk vI3TfJlk = this.eszJ2B0a;
            if (vI3TfJlk != null) {
                return vI3TfJlk.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "WriteResult(response=" + this.eszJ2B0a + ')';
        }

        public RFQ3AA8() {
            this.eszJ2B0a = null;
        }
    }
}
