package y2bg43qq;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements U080F {
        @Override // y2bg43qq.U080F
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 0);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements U080F {
        @Override // y2bg43qq.U080F
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 3);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements U080F {
        @Override // y2bg43qq.U080F
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 2);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements U080F {
        @Override // y2bg43qq.U080F
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 4);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements U080F {
        public final int aXYSYCVY;
        public final boolean eszJ2B0a;

        public RFQ3AA8(boolean z10, int i10) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = i10;
        }

        @Override // y2bg43qq.U080F
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 1);
            bundle.putBoolean("androidx.browser.trusted.displaymode.KEY_STICKY", this.eszJ2B0a);
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE", this.aXYSYCVY);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements U080F {
        @Override // y2bg43qq.U080F
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 5);
            return bundle;
        }
    }

    Bundle toBundle();
}
