package androidx.work.impl.constraints;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: androidx.work.impl.constraints.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0733AAnYcst extends AAnYcst {
        public final int eszJ2B0a;

        public C0733AAnYcst(int i10) {
            super(null);
            this.eszJ2B0a = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0733AAnYcst) && this.eszJ2B0a == ((C0733AAnYcst) obj).eszJ2B0a;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Integer.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "ConstraintsNotMet(reason=" + this.eszJ2B0a + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
