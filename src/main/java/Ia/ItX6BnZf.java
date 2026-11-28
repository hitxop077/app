package Ia;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ItX6BnZf implements JmXmcSi {
    public static final p269io.netty.util.internal.logging.LNd998w osx7Pl0E = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(ItX6BnZf.class);
    public final boolean ivfTYNl;
    public final PGzD6265[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends ItX6BnZf {
        public final /* synthetic */ PGzD6265 dUI84;
        public final /* synthetic */ AXWzg4r oZ7qYn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, PGzD6265[] pGzD6265Arr, PGzD6265 pGzD6265, AXWzg4r aXWzg4r) {
            super(z10, pGzD6265Arr);
            this.dUI84 = pGzD6265;
            this.oZ7qYn = aXWzg4r;
        }

        @Override // Ia.ItX6BnZf, Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) throws ExecutionException, InterruptedException {
            if (this.dUI84.isCancelled() && aXWzg4r.isCancelled()) {
                return;
            }
            super.eszJ2B0a(this.oZ7qYn);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements JmXmcSi {
        public final /* synthetic */ AXWzg4r zDWsfFRp;

        public MY3jR(AXWzg4r aXWzg4r) {
            this.zDWsfFRp = aXWzg4r;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            if (aXWzg4r.isCancelled()) {
                this.zDWsfFRp.cancel(false);
            }
        }
    }

    public ItX6BnZf(boolean z10, PGzD6265... pGzD6265Arr) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(pGzD6265Arr, "promises");
        for (PGzD6265 pGzD6265 : pGzD6265Arr) {
            p269io.netty.util.internal.VVpVRy.zDWsfFRp(pGzD6265, "promise");
        }
        this.zDWsfFRp = (PGzD6265[]) pGzD6265Arr.clone();
        this.ivfTYNl = z10;
    }

    public static AXWzg4r aXYSYCVY(AXWzg4r aXWzg4r, PGzD6265 pGzD6265) {
        return eLbhX59K(true, aXWzg4r, pGzD6265);
    }

    public static AXWzg4r eLbhX59K(boolean z10, AXWzg4r aXWzg4r, PGzD6265 pGzD6265) {
        pGzD6265.eszJ2B0a((JmXmcSi) new MY3jR(aXWzg4r));
        aXWzg4r.eszJ2B0a(new AAnYcst(z10, new PGzD6265[]{pGzD6265}, pGzD6265, aXWzg4r));
        return aXWzg4r;
    }

    @Override // Ia.JmXmcSi
    public void eszJ2B0a(AXWzg4r aXWzg4r) throws ExecutionException, InterruptedException {
        p269io.netty.util.internal.logging.LNd998w lNd998w = this.ivfTYNl ? osx7Pl0E : null;
        int i10 = 0;
        if (aXWzg4r.jAM6dcNA()) {
            Object obj = aXWzg4r.get();
            PGzD6265[] pGzD6265Arr = this.zDWsfFRp;
            int length = pGzD6265Arr.length;
            while (i10 < length) {
                p269io.netty.util.internal.O5Z56VT6.eLbhX59K(pGzD6265Arr[i10], obj, lNd998w);
                i10++;
            }
            return;
        }
        if (aXWzg4r.isCancelled()) {
            PGzD6265[] pGzD6265Arr2 = this.zDWsfFRp;
            int length2 = pGzD6265Arr2.length;
            while (i10 < length2) {
                p269io.netty.util.internal.O5Z56VT6.eszJ2B0a(pGzD6265Arr2[i10], lNd998w);
                i10++;
            }
            return;
        }
        Throwable thOsx7Pl0E = aXWzg4r.osx7Pl0E();
        PGzD6265[] pGzD6265Arr3 = this.zDWsfFRp;
        int length3 = pGzD6265Arr3.length;
        while (i10 < length3) {
            p269io.netty.util.internal.O5Z56VT6.aXYSYCVY(pGzD6265Arr3[i10], thOsx7Pl0E, lNd998w);
            i10++;
        }
    }
}
