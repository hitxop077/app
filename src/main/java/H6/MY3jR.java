package H6;

import D6.AAnYcst;
import G6.XR9Xco;
import M6.LNd998w;
import android.content.Context;
import android.net.Uri;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.RkdvoZ;
import com.paytm.scannerx.camera.RFQ3AA8;
import com.paytm.scannerx.usecase.HicDZW;
import com.paytm.scannerx.usecase.N1vNRFSd;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements D6.MY3jR {
    public static final C0067MY3jR mTWLV = new C0067MY3jR(null);
    public final RFQ3AA8 aXYSYCVY;
    public final UjGBKKw dUI84;
    public final Context eLbhX59K;
    public final LNd998w ivfTYNl;
    public final UjGBKKw oZ7qYn;
    public final com.paytm.scannerx.scan.MY3jR osx7Pl0E;
    public final Set q1ORKN;
    public final ItX6BnZf qLLw0g;
    public final QLaNltKD rjljd6i;
    public final N1vNRFSd uTIfLNK0;
    public final Executor uYRSwDm;
    public AAnYcst yxejkub;
    public final M6.MY3jR zDWsfFRp;
    public final ItX6BnZf zPJpxWz;

    /* JADX INFO: renamed from: H6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0067MY3jR {
        public /* synthetic */ C0067MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0067MY3jR() {
        }
    }

    public MY3jR(RFQ3AA8 rfq3aa8, Context context, M6.MY3jR mY3jR, LNd998w lNd998w, com.paytm.scannerx.scan.MY3jR mY3jR2, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, QLaNltKD qLaNltKD, ItX6BnZf itX6BnZf, ItX6BnZf itX6BnZf2, Set set, N1vNRFSd n1vNRFSd, Executor executor) {
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = context;
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = lNd998w;
        this.osx7Pl0E = mY3jR2;
        this.dUI84 = ujGBKKw;
        this.oZ7qYn = ujGBKKw2;
        this.rjljd6i = qLaNltKD;
        this.zPJpxWz = itX6BnZf;
        this.qLLw0g = itX6BnZf2;
        this.q1ORKN = set;
        this.uTIfLNK0 = n1vNRFSd;
        this.uYRSwDm = executor;
    }

    @Override // D6.MY3jR
    public Object aXYSYCVY(Uri uri, LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        return this.osx7Pl0E.mTWLV(uri, rfq3aa8, continuation);
    }

    @Override // D6.MY3jR
    public void dUI84(RkdvoZ lifecycleOwner, PreviewView previewView) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        this.osx7Pl0E.jAM6dcNA(previewView, lifecycleOwner);
    }

    @Override // D6.MY3jR
    public void eLbhX59K() {
        this.osx7Pl0E.rtsRj();
    }

    @Override // D6.MY3jR
    public RFQ3AA8 eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // D6.MY3jR
    public void ivfTYNl(AAnYcst aAnYcst) {
        this.yxejkub = aAnYcst;
        this.osx7Pl0E.rJCQt16(aAnYcst);
    }

    @Override // D6.MY3jR
    public void osx7Pl0E(int i10, int i11) {
        com.paytm.scannerx.analyzer.camera.MY3jR mY3jRQLLw0g = this.osx7Pl0E.qLLw0g();
        if (mY3jRQLLw0g != null) {
            E6.AAnYcst aAnYcstUTIfLNK0 = mY3jRQLLw0g.uTIfLNK0();
            if (aAnYcstUTIfLNK0 instanceof com.paytm.scannerx.analyzer.camera.image.MY3jR) {
                ((com.paytm.scannerx.analyzer.camera.image.MY3jR) aAnYcstUTIfLNK0).qLLw0g(i10, i11);
            }
        }
    }

    @Override // D6.MY3jR
    public AAnYcst zDWsfFRp() {
        return this.yxejkub;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MY3jR(XR9Xco component) {
        Intrinsics.checkNotNullParameter(component, "component");
        RFQ3AA8 rfq3aa8EszJ2B0a = component.eszJ2B0a();
        Context context = component.getContext();
        M6.MY3jR mY3jRELbhX59K = component.eLbhX59K();
        LNd998w lNd998wZDWsfFRp = component.zDWsfFRp();
        com.paytm.scannerx.scan.MY3jR mY3jRAXYSYCVY = component.aXYSYCVY();
        UjGBKKw ujGBKKwEszJ2B0a = Q5YIo.eszJ2B0a();
        UjGBKKw ujGBKKwEszJ2B0a2 = Q5YIo.eszJ2B0a();
        QLaNltKD qLaNltKDAXYSYCVY = YcaGN.aXYSYCVY();
        Boolean bool = Boolean.FALSE;
        this(rfq3aa8EszJ2B0a, context, mY3jRELbhX59K, lNd998wZDWsfFRp, mY3jRAXYSYCVY, ujGBKKwEszJ2B0a, ujGBKKwEszJ2B0a2, qLaNltKDAXYSYCVY, FsJiNjAN.eszJ2B0a(bool), FsJiNjAN.eszJ2B0a(bool), SetsKt.emptySet(), HicDZW.eszJ2B0a(component.getContext()), Ctz0A.eszJ2B0a(Q5YIo.eLbhX59K().cn2fu()));
    }
}
