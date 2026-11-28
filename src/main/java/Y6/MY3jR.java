package Y6;

import M6.LNd998w;
import R6.AAnYcst;
import X6.Jg4Z0Io9;
import android.net.Uri;
import androidx.lifecycle.RkdvoZ;
import com.paytm.scanosaur.camera.core.RFQ3AA8;
import com.paytm.scanosaur.camera.view.CameraPreviewView;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements AAnYcst {
    public final Jg4Z0Io9 aXYSYCVY;
    public final com.paytm.scanosaur.scanner.MY3jR eLbhX59K;
    public final RFQ3AA8 zDWsfFRp;

    public MY3jR(Jg4Z0Io9 scanosaurComponent) {
        Intrinsics.checkNotNullParameter(scanosaurComponent, "scanosaurComponent");
        this.aXYSYCVY = scanosaurComponent;
        this.eLbhX59K = scanosaurComponent.aXYSYCVY();
        this.zDWsfFRp = scanosaurComponent.eszJ2B0a();
    }

    @Override // R6.AAnYcst
    public Object aXYSYCVY(Uri uri, LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        return this.eLbhX59K.jAM6dcNA(uri, rfq3aa8, continuation);
    }

    @Override // R6.AAnYcst
    public void dUI84(R6.MY3jR mY3jR) {
        this.eLbhX59K.rtsRj(mY3jR);
    }

    @Override // R6.AAnYcst
    public void eLbhX59K() {
        this.eLbhX59K.n84TFkA9();
    }

    @Override // R6.AAnYcst
    public RFQ3AA8 eszJ2B0a() {
        return this.zDWsfFRp;
    }

    @Override // R6.AAnYcst
    public boolean ivfTYNl() {
        return this.aXYSYCVY.eLbhX59K().aXYSYCVY();
    }

    @Override // R6.AAnYcst
    public void oZ7qYn(boolean z10) {
        this.aXYSYCVY.eLbhX59K().eLbhX59K(z10);
    }

    @Override // R6.AAnYcst
    public void osx7Pl0E(RkdvoZ lifecycleOwner, CameraPreviewView previewView) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        this.eLbhX59K.oyaOvpOs(previewView, lifecycleOwner);
    }

    @Override // R6.AAnYcst
    public R6.MY3jR zDWsfFRp() {
        return this.eLbhX59K.q1ORKN();
    }
}
