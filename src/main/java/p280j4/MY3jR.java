package p280j4;

import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final Pair eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Pair data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final Pair eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: j4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1467MY3jR extends MY3jR {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1467MY3jR(String responseCode) {
            super(null);
            Intrinsics.checkNotNullParameter(responseCode, "responseCode");
            this.eszJ2B0a = responseCode;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1467MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C1467MY3jR) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "InviteError(responseCode=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
