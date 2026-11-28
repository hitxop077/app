package Ia;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg implements SFMiYa {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SFMiYa.MY3jR {
        public final VVpVRy[] aXYSYCVY;
        public final AtomicInteger eszJ2B0a = new AtomicInteger();

        public AAnYcst(VVpVRy[] vVpVRyArr) {
            this.aXYSYCVY = vVpVRyArr;
        }

        @Override // Ia.SFMiYa.MY3jR
        public VVpVRy next() {
            return this.aXYSYCVY[this.eszJ2B0a.getAndIncrement() & (this.aXYSYCVY.length - 1)];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SFMiYa.MY3jR {
        public final VVpVRy[] aXYSYCVY;
        public final AtomicLong eszJ2B0a = new AtomicLong();

        public MY3jR(VVpVRy[] vVpVRyArr) {
            this.aXYSYCVY = vVpVRyArr;
        }

        @Override // Ia.SFMiYa.MY3jR
        public VVpVRy next() {
            return this.aXYSYCVY[(int) Math.abs(this.eszJ2B0a.getAndIncrement() % ((long) this.aXYSYCVY.length))];
        }
    }

    public static boolean aXYSYCVY(int i10) {
        return ((-i10) & i10) == i10;
    }

    @Override // Ia.SFMiYa
    public SFMiYa.MY3jR eszJ2B0a(VVpVRy[] vVpVRyArr) {
        return aXYSYCVY(vVpVRyArr.length) ? new AAnYcst(vVpVRyArr) : new MY3jR(vVpVRyArr);
    }
}
