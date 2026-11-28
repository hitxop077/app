package androidx.compose.ui.text.platform;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy implements VI3TfJlk {
    public QwG7ExJ eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.emoji2.text.RFQ3AA8.XbU7b {
        public final /* synthetic */ VVpVRy aXYSYCVY;
        public final /* synthetic */ FjjWA4N eszJ2B0a;

        public MY3jR(FjjWA4N fjjWA4N, VVpVRy vVpVRy) {
            this.eszJ2B0a = fjjWA4N;
            this.aXYSYCVY = vVpVRy;
        }

        @Override // androidx.emoji2.text.RFQ3AA8.XbU7b
        public void aXYSYCVY() {
            this.eszJ2B0a.setValue(Boolean.TRUE);
            this.aXYSYCVY.eszJ2B0a = new NUIvmoc(true);
        }

        @Override // androidx.emoji2.text.RFQ3AA8.XbU7b
        public void eszJ2B0a(Throwable th2) {
            this.aXYSYCVY.eszJ2B0a = Gyx10a.eszJ2B0a;
        }
    }

    public VVpVRy() {
        this.eszJ2B0a = androidx.emoji2.text.RFQ3AA8.qLLw0g() ? eLbhX59K() : null;
    }

    public final QwG7ExJ eLbhX59K() {
        androidx.emoji2.text.RFQ3AA8 rfq3aa8ELbhX59K = androidx.emoji2.text.RFQ3AA8.eLbhX59K();
        if (rfq3aa8ELbhX59K.dUI84() == 1) {
            return new NUIvmoc(true);
        }
        FjjWA4N fjjWA4NIvfTYNl = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
        rfq3aa8ELbhX59K.bsO5Vo(new MY3jR(fjjWA4NIvfTYNl, this));
        return fjjWA4NIvfTYNl;
    }

    @Override // androidx.compose.ui.text.platform.VI3TfJlk
    public QwG7ExJ eszJ2B0a() {
        QwG7ExJ qwG7ExJ = this.eszJ2B0a;
        if (qwG7ExJ != null) {
            Intrinsics.checkNotNull(qwG7ExJ);
            return qwG7ExJ;
        }
        if (!androidx.emoji2.text.RFQ3AA8.qLLw0g()) {
            return Gyx10a.eszJ2B0a;
        }
        QwG7ExJ qwG7ExJELbhX59K = eLbhX59K();
        this.eszJ2B0a = qwG7ExJELbhX59K;
        Intrinsics.checkNotNull(qwG7ExJELbhX59K);
        return qwG7ExJELbhX59K;
    }
}
