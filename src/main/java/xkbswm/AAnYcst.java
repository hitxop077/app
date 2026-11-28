package xkbswm;

import Xi.LNd998w;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.webkit.WebView;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.YcaGN;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: renamed from: xkbswm.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2337AAnYcst implements xkbswm.MY3jR.InterfaceC2338MY3jR {
        public final /* synthetic */ MY3jR eszJ2B0a;

        public C2337AAnYcst(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // xkbswm.MY3jR.InterfaceC2338MY3jR
        public void aXYSYCVY(Object obj) {
            this.eszJ2B0a.aXYSYCVY(obj);
        }

        @Override // xkbswm.MY3jR.InterfaceC2338MY3jR
        public void eszJ2B0a(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.eszJ2B0a.eszJ2B0a(path);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(Object obj);

        void eszJ2B0a(String str);
    }

    public final void eszJ2B0a(WebView webView, File directory, String fileName, MY3jR callback) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            xkbswm.MY3jR mY3jR = new xkbswm.MY3jR(new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).setResolution(new PrintAttributes.Resolution(SFMiYa.ATTACHMENT_TYPE_PDF, SFMiYa.ATTACHMENT_TYPE_PDF, 300, 300)).setMinMargins(PrintAttributes.Margins.NO_MARGINS).build());
            PrintDocumentAdapter printDocumentAdapterCreatePrintDocumentAdapter = webView.createPrintDocumentAdapter("Phoenix Document");
            Intrinsics.checkNotNullExpressionValue(printDocumentAdapterCreatePrintDocumentAdapter, "createPrintDocumentAdapter(...)");
            mY3jR.eLbhX59K(printDocumentAdapterCreatePrintDocumentAdapter, directory, fileName, new C2337AAnYcst(callback));
        } catch (Throwable th2) {
            callback.aXYSYCVY(th2.getMessage());
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
            if (phoenixAnalyticsEventProvider != null) {
                phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
            }
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixPdfPrint", "Failed to print pdf " + th2.getMessage());
        }
    }
}
