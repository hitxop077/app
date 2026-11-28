package androidx.compose.ui.graphics;

import android.content.ComponentCallbacks2;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.graphics.layer.view.DrawChildContainer;
import androidx.compose.ui.graphics.layer.view.ViewLayerContainer;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S implements Uax1Qkb {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static boolean osx7Pl0E = true;
    public DrawChildContainer eLbhX59K;
    public final ViewGroup eszJ2B0a;
    public final Object aXYSYCVY = new Object();
    public final ComponentCallbacks2 zDWsfFRp = null;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        @JvmStatic
        public static final long eszJ2B0a(View view) {
            return view.getUniqueDrawingId();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public I1KGSb0S(ViewGroup viewGroup) {
        this.eszJ2B0a = viewGroup;
    }

    @Override // androidx.compose.ui.graphics.Uax1Qkb
    public void aXYSYCVY(androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        synchronized (this.aXYSYCVY) {
            rfq3aa8.egsKh();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final long eLbhX59K(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AAnYcst.eszJ2B0a(view);
        }
        return -1L;
    }

    @Override // androidx.compose.ui.graphics.Uax1Qkb
    public androidx.compose.ui.graphics.layer.RFQ3AA8 eszJ2B0a() {
        androidx.compose.ui.graphics.layer.LNd998w gMtmhHQ;
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8;
        synchronized (this.aXYSYCVY) {
            try {
                long jELbhX59K = eLbhX59K(this.eszJ2B0a);
                if (Build.VERSION.SDK_INT >= 29) {
                    gMtmhHQ = new androidx.compose.ui.graphics.layer.ItX6BnZf(jELbhX59K, null, null, 6, null);
                } else if (osx7Pl0E) {
                    try {
                        gMtmhHQ = new androidx.compose.ui.graphics.layer.XbU7b(this.eszJ2B0a, jELbhX59K, null, null, 12, null);
                    } catch (Throwable unused) {
                        osx7Pl0E = false;
                        gMtmhHQ = new androidx.compose.ui.graphics.layer.GMtmhHQ(zDWsfFRp(this.eszJ2B0a), jELbhX59K, null, null, 12, null);
                    }
                } else {
                    gMtmhHQ = new androidx.compose.ui.graphics.layer.GMtmhHQ(zDWsfFRp(this.eszJ2B0a), jELbhX59K, null, null, 12, null);
                }
                rfq3aa8 = new androidx.compose.ui.graphics.layer.RFQ3AA8(gMtmhHQ, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rfq3aa8;
    }

    public final DrawChildContainer zDWsfFRp(ViewGroup viewGroup) {
        DrawChildContainer drawChildContainer = this.eLbhX59K;
        if (drawChildContainer != null) {
            return drawChildContainer;
        }
        ViewLayerContainer viewLayerContainer = new ViewLayerContainer(viewGroup.getContext());
        viewGroup.addView(viewLayerContainer);
        this.eLbhX59K = viewLayerContainer;
        return viewLayerContainer;
    }
}
