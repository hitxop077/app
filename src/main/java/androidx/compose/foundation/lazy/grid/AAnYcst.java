package androidx.compose.foundation.lazy.grid;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public final int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
            if (i10 > 0) {
                return;
            }
            throw new IllegalArgumentException(("Provided count " + i10 + " should be larger than zero").toString());
        }

        public boolean equals(Object obj) {
            return (obj instanceof MY3jR) && this.eszJ2B0a == ((MY3jR) obj).eszJ2B0a;
        }

        @Override // androidx.compose.foundation.lazy.grid.AAnYcst
        public List eszJ2B0a(fxz8mb.LNd998w lNd998w, int i10, int i11) {
            return GU39Hcg.eLbhX59K(i10, this.eszJ2B0a, i11);
        }

        public int hashCode() {
            return -this.eszJ2B0a;
        }
    }

    List eszJ2B0a(fxz8mb.LNd998w lNd998w, int i10, int i11);
}
