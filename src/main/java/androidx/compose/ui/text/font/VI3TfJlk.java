package androidx.compose.ui.text.font;

import androidx.compose.runtime.QwG7ExJ;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VI3TfJlk {
    public final boolean njNibPNp;
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public static final ECK8f gmzPK = new JQAVH();
    public static final RNKsLmd zYD7SXW6 = new RNKsLmd("sans-serif", "FontFamily.SansSerif");
    public static final RNKsLmd xINpNt2d = new RNKsLmd("serif", "FontFamily.Serif");
    public static final RNKsLmd fdmP9GD = new RNKsLmd("monospace", "FontFamily.Monospace");
    public static final RNKsLmd vskcqLTQ = new RNKsLmd("cursive", "FontFamily.Cursive");

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        static /* synthetic */ QwG7ExJ aXYSYCVY(AAnYcst aAnYcst, VI3TfJlk vI3TfJlk, ZKBAd zKBAd, int i10, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ");
            }
            if ((i12 & 1) != 0) {
                vI3TfJlk = null;
            }
            if ((i12 & 2) != 0) {
                zKBAd = ZKBAd.vo5p9AUA.dUI84();
            }
            if ((i12 & 4) != 0) {
                i10 = IMpOqqn.aXYSYCVY.aXYSYCVY();
            }
            if ((i12 & 8) != 0) {
                i11 = PGzD6265.aXYSYCVY.eszJ2B0a();
            }
            return aAnYcst.eszJ2B0a(vI3TfJlk, zKBAd, i10, i11);
        }

        QwG7ExJ eszJ2B0a(VI3TfJlk vI3TfJlk, ZKBAd zKBAd, int i10, int i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ECK8f aXYSYCVY() {
            return VI3TfJlk.gmzPK;
        }

        public final RNKsLmd eLbhX59K() {
            return VI3TfJlk.fdmP9GD;
        }

        public final RNKsLmd eszJ2B0a() {
            return VI3TfJlk.vskcqLTQ;
        }

        public final RNKsLmd ivfTYNl() {
            return VI3TfJlk.xINpNt2d;
        }

        public final RNKsLmd zDWsfFRp() {
            return VI3TfJlk.zYD7SXW6;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ VI3TfJlk(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    public VI3TfJlk(boolean z10) {
        this.njNibPNp = z10;
    }
}
