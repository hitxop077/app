package Im;

import M6.LNd998w;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import net.one97.paytm.scanner.utils.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 implements LNd998w, p011a7.AAnYcst {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static LNd998w.RFQ3AA8 aXYSYCVY = LNd998w.RFQ3AA8.QR_CODE;
    public static final MY3jR eLbhX59K = MY3jR.eszJ2B0a;
    public static final AAnYcst zDWsfFRp = AAnYcst.eszJ2B0a;
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: Im.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.rjljd6i();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w.AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();
        public static final ItX6BnZf aXYSYCVY = FsJiNjAN.eszJ2B0a(Boolean.valueOf(ScanConfigStore.INSTANCE.isAutoZoomEnabled()));
        public static final boolean eLbhX59K = H8UuVVi.aXYSYCVY();

        @Override // M6.LNd998w.AAnYcst
        public boolean aXYSYCVY() {
            return eLbhX59K;
        }

        @Override // M6.LNd998w.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public ItX6BnZf eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements LNd998w.MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();
        public static final ItX6BnZf aXYSYCVY = FsJiNjAN.eszJ2B0a(Boolean.TRUE);
        public static final long eLbhX59K = 2000;
        public static final boolean zDWsfFRp = true;
        public static final float ivfTYNl = 0.88f;

        @Override // M6.LNd998w.MY3jR
        public boolean aXYSYCVY() {
            return zDWsfFRp;
        }

        @Override // M6.LNd998w.MY3jR
        public long eLbhX59K() {
            return eLbhX59K;
        }

        @Override // M6.LNd998w.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public ItX6BnZf eszJ2B0a() {
            return aXYSYCVY;
        }

        @Override // M6.LNd998w.MY3jR
        public float zDWsfFRp() {
            return ivfTYNl;
        }
    }

    public static final Z6.LNd998w rjljd6i() {
        return ScanConfigStore.INSTANCE.getScanosaurConfig().aXYSYCVY();
    }

    @Override // M6.LNd998w
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public AAnYcst aXYSYCVY() {
        return zDWsfFRp;
    }

    @Override // p011a7.AAnYcst
    public Z6.LNd998w eLbhX59K() {
        return (Z6.LNd998w) ivfTYNl.getValue();
    }

    @Override // M6.LNd998w
    public LNd998w.RFQ3AA8 eszJ2B0a() {
        return aXYSYCVY;
    }

    public final ItX6BnZf oZ7qYn() {
        return zDWsfFRp().eszJ2B0a();
    }

    @Override // M6.LNd998w
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public MY3jR zDWsfFRp() {
        return eLbhX59K;
    }

    public void zPJpxWz(LNd998w.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        aXYSYCVY = rfq3aa8;
    }
}
