package androidx.compose.ui.node;

import android.view.View;
import androidx.compose.ui.graphics.Uax1Qkb;
import androidx.compose.ui.platform.JyjRhy;
import androidx.compose.ui.platform.KPH7ZX6;
import androidx.compose.ui.platform.SvaBAkIt;
import androidx.compose.ui.platform.TEyEX;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface PNhZ1c extends androidx.compose.ui.input.pointer.QLaNltKD {
    public static final MY3jR oZ7qYn = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void q1ORKN();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static boolean aXYSYCVY;
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final boolean eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    static /* synthetic */ void aXYSYCVY(PNhZ1c pNhZ1c, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        pNhZ1c.eszJ2B0a(z10);
    }

    static /* synthetic */ void eTQUrp(PNhZ1c pNhZ1c, EY5bX eY5bX, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        if ((i10 & 8) != 0) {
            z12 = true;
        }
        pNhZ1c.zPJpxWz(eY5bX, z10, z11, z12);
    }

    static /* synthetic */ FtRxP0tp jAM6dcNA(PNhZ1c pNhZ1c, Function2 function2, Function0 function0, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i10 & 4) != 0) {
            rfq3aa8 = null;
        }
        return pNhZ1c.dUI84(function2, function0, rfq3aa8);
    }

    static /* synthetic */ void osx7Pl0E(PNhZ1c pNhZ1c, EY5bX eY5bX, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        pNhZ1c.rJCQt16(eY5bX, z10);
    }

    static /* synthetic */ void uTIfLNK0(PNhZ1c pNhZ1c, EY5bX eY5bX, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        pNhZ1c.q1ORKN(eY5bX, z10, z11);
    }

    void c1pvtY();

    FtRxP0tp dUI84(Function2 function2, Function0 function0, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8);

    void eLbhX59K(EY5bX eY5bX);

    void eszJ2B0a(boolean z10);

    androidx.compose.ui.platform.GU39Hcg getAccessibilityManager();

    xl5xlb0t.W7Cnq5 getAutofill();

    xl5xlb0t.XR9Xco getAutofillTree();

    androidx.compose.ui.platform.TPlO3 getClipboardManager();

    CoroutineContext getCoroutineContext();

    fxz8mb.LNd998w getDensity();

    androidx.compose.ui.draganddrop.RFQ3AA8 getDragAndDropManager();

    androidx.compose.ui.focus.VI3TfJlk getFocusOwner();

    androidx.compose.ui.text.font.VI3TfJlk.AAnYcst getFontFamilyResolver();

    androidx.compose.ui.text.font.U080F.MY3jR getFontLoader();

    Uax1Qkb getGraphicsContext();

    eypyc9v.MY3jR getHapticFeedBack();

    w55ucy1o.AAnYcst getInputModeManager();

    fxz8mb.AXWzg4r getLayoutDirection();

    androidx.compose.ui.modifier.XbU7b getModifierLocalManager();

    androidx.compose.ui.layout.CuakH3s9.MY3jR getPlacementScope();

    androidx.compose.ui.input.pointer.H8UuVVi getPointerIconService();

    EY5bX getRoot();

    AfGFIA getSharedDrawScope();

    boolean getShowLayoutBounds();

    ROakya getSnapshotObserver();

    KPH7ZX6 getSoftwareKeyboardController();

    androidx.compose.ui.text.input.FsJiNjAN getTextInputService();

    SvaBAkIt getTextToolbar();

    TEyEX getViewConfiguration();

    JyjRhy getWindowInfo();

    void mTWLV(EY5bX eY5bX);

    void n84TFkA9(EY5bX eY5bX);

    void oZ7qYn(EY5bX eY5bX, long j10);

    void oyaOvpOs(EY5bX eY5bX);

    void q1ORKN(EY5bX eY5bX, boolean z10, boolean z11);

    void qLLw0g();

    void rJCQt16(EY5bX eY5bX, boolean z10);

    long rjljd6i(long j10);

    Object rtsRj(Function2 function2, Continuation continuation);

    void sMxPLer(Function0 function0);

    void setShowLayoutBounds(boolean z10);

    long uYRSwDm(long j10);

    void zDWsfFRp(View view);

    void zPJpxWz(EY5bX eY5bX, boolean z10, boolean z11, boolean z12);
}
