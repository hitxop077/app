package coil3;

import android.content.Context;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Context eszJ2B0a;
        public aa9a0.XbU7b.AAnYcst aXYSYCVY = aa9a0.XbU7b.AAnYcst.mTWLV;
        public Lazy eLbhX59K = null;
        public Lazy zDWsfFRp = null;
        public JQAVH.RFQ3AA8 ivfTYNl = null;
        public GU39Hcg osx7Pl0E = null;
        public final Bv3FS.MY3jR dUI84 = new Bv3FS.MY3jR();

        public MY3jR(Context context) {
            this.eszJ2B0a = coil3.util.LNd998w.aXYSYCVY(context);
        }

        public static final coil3.disk.MY3jR ivfTYNl() {
            return coil3.disk.W7Cnq5.zDWsfFRp();
        }

        public static final b0p387t.LNd998w zDWsfFRp(MY3jR mY3jR) {
            return b0p387t.LNd998w.MY3jR.zDWsfFRp(new b0p387t.LNd998w.MY3jR(), mY3jR.eszJ2B0a, 0.0d, 2, null).aXYSYCVY();
        }

        public final NUIvmoc eLbhX59K() {
            Context context = this.eszJ2B0a;
            aa9a0.XbU7b.AAnYcst aAnYcst = this.aXYSYCVY;
            aa9a0.XbU7b.AAnYcst aAnYcstEszJ2B0a = aAnYcst.eszJ2B0a((8191 & 1) != 0 ? aAnYcst.eszJ2B0a : null, (8191 & 2) != 0 ? aAnYcst.aXYSYCVY : null, (8191 & 4) != 0 ? aAnYcst.eLbhX59K : null, (8191 & 8) != 0 ? aAnYcst.zDWsfFRp : null, (8191 & 16) != 0 ? aAnYcst.ivfTYNl : null, (8191 & 32) != 0 ? aAnYcst.osx7Pl0E : null, (8191 & 64) != 0 ? aAnYcst.dUI84 : null, (8191 & 128) != 0 ? aAnYcst.oZ7qYn : null, (8191 & 256) != 0 ? aAnYcst.rjljd6i : null, (8191 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? aAnYcst.zPJpxWz : null, (8191 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? aAnYcst.qLLw0g : null, (8191 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? aAnYcst.q1ORKN : null, (8191 & 4096) != 0 ? aAnYcst.uTIfLNK0 : null, (8191 & 8192) != 0 ? aAnYcst.uYRSwDm : this.dUI84.eszJ2B0a());
            Lazy lazy = this.eLbhX59K;
            if (lazy == null) {
                lazy = LazyKt.lazy(new Function0() { // from class: coil3.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NUIvmoc.MY3jR.zDWsfFRp(this.njNibPNp);
                    }
                });
            }
            Lazy lazy2 = this.zDWsfFRp;
            if (lazy2 == null) {
                lazy2 = LazyKt.lazy(new Function0() { // from class: coil3.Gyx10a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NUIvmoc.MY3jR.ivfTYNl();
                    }
                });
            }
            JQAVH.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
            if (rfq3aa8 == null) {
                rfq3aa8 = JQAVH.RFQ3AA8.aXYSYCVY;
            }
            GU39Hcg gU39Hcg = this.osx7Pl0E;
            if (gU39Hcg == null) {
                gU39Hcg = new GU39Hcg();
            }
            return new Jg4Z0Io9(new Jg4Z0Io9.MY3jR(context, aAnYcstEszJ2B0a, lazy, lazy2, rfq3aa8, gU39Hcg, null));
        }

        public final Bv3FS.MY3jR osx7Pl0E() {
            return this.dUI84;
        }
    }

    aa9a0.XbU7b.AAnYcst aXYSYCVY();

    b0p387t.LNd998w eLbhX59K();

    coil3.disk.MY3jR eszJ2B0a();

    GU39Hcg getComponents();

    Object zDWsfFRp(aa9a0.XbU7b xbU7b, Continuation continuation);
}
