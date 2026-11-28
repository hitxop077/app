package androidx.compose.foundation.pager;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements W7Cnq5 {
        public final float eszJ2B0a;

        public /* synthetic */ AAnYcst(float f10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AAnYcst) {
                return fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
            }
            return false;
        }

        @Override // androidx.compose.foundation.pager.W7Cnq5
        public int eszJ2B0a(fxz8mb.LNd998w lNd998w, int i10, int i11) {
            return lNd998w.e0iijGfH(this.eszJ2B0a);
        }

        public int hashCode() {
            return fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a);
        }

        public AAnYcst(float f10) {
            this.eszJ2B0a = f10;
        }
    }

    int eszJ2B0a(fxz8mb.LNd998w lNd998w, int i10, int i11);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements W7Cnq5 {
        public static final MY3jR eszJ2B0a = new MY3jR();

        @Override // androidx.compose.foundation.pager.W7Cnq5
        public int eszJ2B0a(fxz8mb.LNd998w lNd998w, int i10, int i11) {
            return i10;
        }
    }
}
