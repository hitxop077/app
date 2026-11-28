package p455oq;

import Am.LNd998w;
import Am.N1vNRFSd;
import Am.RFQ3AA8;
import Am.XbU7b;
import W3.Gyx10a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.chat.MTERolloutManager;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.paytm.pd.RkdvoZ;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements Rm.MY3jR, Gyx10a {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static String ivfTYNl;
    public static View zDWsfFRp;
    public final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: oq.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(AAnYcst.osx7Pl0E());
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(String str) {
            AAnYcst.ivfTYNl = str;
        }

        public final void eszJ2B0a(View view) {
            AAnYcst.zDWsfFRp = view;
        }

        public MY3jR() {
        }
    }

    public static final boolean osx7Pl0E() {
        return MTERolloutManager.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY(), "scanBoundaryDetection");
    }

    @Override // W3.Gyx10a
    public View aXYSYCVY() {
        return zDWsfFRp;
    }

    @Override // Rm.MY3jR
    public RFQ3AA8 eszJ2B0a(PaytmActivity activity, LNd998w controller, N1vNRFSd scanConfigData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(scanConfigData, "scanConfigData");
        RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
        com.paytm.android.pd.databinding.RFQ3AA8 rfq3aa8IvfTYNl = rkdvoZ.ivfTYNl(activity);
        controller.m8rcW6(XbU7b.SCANNER_UI_BINDING_CREATION_TIME, rkdvoZ.osx7Pl0E());
        PDDeeplinkHandler.AAnYcst aAnYcstOZ7qYn = PDDeeplinkHandler.eszJ2B0a.oZ7qYn(activity, rfq3aa8IvfTYNl, scanConfigData, controller, this);
        controller.m8rcW6(XbU7b.MODULE_INIT_TIME, aAnYcstOZ7qYn.eLbhX59K());
        controller.m8rcW6(XbU7b.SCANNER_UI_CONTAINER_CREATION_TIME, aAnYcstOZ7qYn.aXYSYCVY());
        return aAnYcstOZ7qYn.eszJ2B0a();
    }
}
