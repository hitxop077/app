package A0;

import f5zilcb.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public final boolean aXYSYCVY;
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public boolean eszJ2B0a = false;
        public boolean aXYSYCVY = false;

        public MY3jR aXYSYCVY() {
            this.aXYSYCVY = true;
            return this;
        }

        public AAnYcst eszJ2B0a() {
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, null);
        }
    }

    public /* synthetic */ AAnYcst(boolean z10, boolean z11, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Boolean.valueOf(this.eszJ2B0a), Boolean.valueOf(this.aXYSYCVY));
    }
}
