package Qc;

import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: Qc.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0168AAnYcst extends AAnYcst {
        public abstract View eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.eszJ2B0a = exception;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Failure(exception=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
