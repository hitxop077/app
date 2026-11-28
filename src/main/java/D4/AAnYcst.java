package D4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: D4.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0027AAnYcst implements AAnYcst {
        public final RFQ3AA8 eszJ2B0a;

        public C0027AAnYcst(RFQ3AA8 data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0027AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C0027AAnYcst) obj).eszJ2B0a);
        }

        public final RFQ3AA8 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
    }
}
