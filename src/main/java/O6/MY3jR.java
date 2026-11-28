package O6;

import N6.AAnYcst;
import android.content.Context;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.RkdvoZ;
import com.paytm.scannerx.camera.RFQ3AA8;
import com.paytm.scannerx.scan.LNd998w;
import com.paytm.scannerx.scan.XbU7b;
import com.paytm.scannerx.usecase.N1vNRFSd;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements N6.MY3jR {
    public final Context aXYSYCVY;
    public final UjGBKKw dUI84;
    public final M6.MY3jR eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public final QLaNltKD ivfTYNl;
    public final N1vNRFSd oZ7qYn;
    public final Set osx7Pl0E;
    public AAnYcst q1ORKN;
    public final LNd998w qLLw0g;
    public final Executor rjljd6i;
    public final UjGBKKw zDWsfFRp;
    public final M6.RFQ3AA8 zPJpxWz;

    /* JADX INFO: renamed from: O6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0142MY3jR implements XbU7b {
        public final /* synthetic */ AAnYcst eszJ2B0a;

        public C0142MY3jR(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // com.paytm.scannerx.scan.XbU7b
        public void bsO5Vo(J6.N1vNRFSd data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a.bsO5Vo(data);
        }

        @Override // com.paytm.scannerx.scan.XbU7b
        public void eLbhX59K() {
            this.eszJ2B0a.eLbhX59K();
        }
    }

    public MY3jR(RFQ3AA8 cameraManager, Context context, M6.MY3jR cameraSpec, UjGBKKw analysisDispatcher, QLaNltKD analysisScope, Set featureExtensions, UjGBKKw scannerDispatcher, N1vNRFSd createInputImageFromUriUseCase, Executor mainExecutor, M6.RFQ3AA8 textScannerConfig) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraSpec, "cameraSpec");
        Intrinsics.checkNotNullParameter(analysisDispatcher, "analysisDispatcher");
        Intrinsics.checkNotNullParameter(analysisScope, "analysisScope");
        Intrinsics.checkNotNullParameter(featureExtensions, "featureExtensions");
        Intrinsics.checkNotNullParameter(scannerDispatcher, "scannerDispatcher");
        Intrinsics.checkNotNullParameter(createInputImageFromUriUseCase, "createInputImageFromUriUseCase");
        Intrinsics.checkNotNullParameter(mainExecutor, "mainExecutor");
        Intrinsics.checkNotNullParameter(textScannerConfig, "textScannerConfig");
        this.eszJ2B0a = cameraManager;
        this.aXYSYCVY = context;
        this.eLbhX59K = cameraSpec;
        this.zDWsfFRp = analysisDispatcher;
        this.ivfTYNl = analysisScope;
        this.osx7Pl0E = featureExtensions;
        this.dUI84 = scannerDispatcher;
        this.oZ7qYn = createInputImageFromUriUseCase;
        this.rjljd6i = mainExecutor;
        this.zPJpxWz = textScannerConfig;
        this.qLLw0g = new LNd998w(context, zDWsfFRp(), cameraSpec, analysisDispatcher, analysisScope, featureExtensions, scannerDispatcher, createInputImageFromUriUseCase, mainExecutor, textScannerConfig);
    }

    @Override // N6.MY3jR
    public void aXYSYCVY(AAnYcst aAnYcst) {
        this.q1ORKN = aAnYcst;
        this.qLLw0g.yxejkub(aAnYcst != null ? new C0142MY3jR(aAnYcst) : null);
    }

    @Override // N6.MY3jR
    public void eLbhX59K(RkdvoZ lifecycleOwner, PreviewView previewView) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        this.qLLw0g.mTWLV(lifecycleOwner, previewView);
    }

    @Override // N6.MY3jR
    public void eszJ2B0a() {
        this.qLLw0g.rJCQt16();
    }

    public RFQ3AA8 zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
