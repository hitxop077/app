package xkbswm;

import Xi.LNd998w;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final AAnYcst aXYSYCVY = new AAnYcst(null);
    public static final int eLbhX59K = 8;
    public static final String zDWsfFRp = MY3jR.class.getSimpleName();
    public final PrintAttributes eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: xkbswm.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2338MY3jR {

        /* JADX INFO: renamed from: xkbswm.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2339MY3jR {
            public static /* synthetic */ void eszJ2B0a(InterfaceC2338MY3jR interfaceC2338MY3jR, Object obj, int i10, Object obj2) {
                if (obj2 != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailure");
                }
                if ((i10 & 1) != 0) {
                    obj = null;
                }
                interfaceC2338MY3jR.aXYSYCVY(obj);
            }
        }

        void aXYSYCVY(Object obj);

        void eszJ2B0a(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends PrintDocumentAdapter.LayoutResultCallback {
        public final /* synthetic */ MY3jR aXYSYCVY;
        public final /* synthetic */ File eLbhX59K;
        public final /* synthetic */ PrintDocumentAdapter eszJ2B0a;
        public final /* synthetic */ InterfaceC2338MY3jR ivfTYNl;
        public final /* synthetic */ String zDWsfFRp;

        /* JADX INFO: renamed from: xkbswm.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2340MY3jR extends PrintDocumentAdapter.WriteResultCallback {
            public final /* synthetic */ String aXYSYCVY;
            public final /* synthetic */ InterfaceC2338MY3jR eLbhX59K;
            public final /* synthetic */ File eszJ2B0a;

            public C2340MY3jR(File file, String str, InterfaceC2338MY3jR interfaceC2338MY3jR) {
                this.eszJ2B0a = file;
                this.aXYSYCVY = str;
                this.eLbhX59K = interfaceC2338MY3jR;
            }

            @Override // android.print.PrintDocumentAdapter.WriteResultCallback
            public void onWriteFinished(PageRange[] pages) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                super.onWriteFinished(pages);
                if (pages.length == 0) {
                    InterfaceC2338MY3jR.C2339MY3jR.eszJ2B0a(this.eLbhX59K, null, 1, null);
                    return;
                }
                String absolutePath = new File(this.eszJ2B0a, this.aXYSYCVY).getAbsolutePath();
                InterfaceC2338MY3jR interfaceC2338MY3jR = this.eLbhX59K;
                Intrinsics.checkNotNull(absolutePath);
                interfaceC2338MY3jR.eszJ2B0a(absolutePath);
            }
        }

        public RFQ3AA8(PrintDocumentAdapter printDocumentAdapter, MY3jR mY3jR, File file, String str, InterfaceC2338MY3jR interfaceC2338MY3jR) {
            this.eszJ2B0a = printDocumentAdapter;
            this.aXYSYCVY = mY3jR;
            this.eLbhX59K = file;
            this.zDWsfFRp = str;
            this.ivfTYNl = interfaceC2338MY3jR;
        }

        @Override // android.print.PrintDocumentAdapter.LayoutResultCallback
        public void onLayoutFinished(PrintDocumentInfo info, boolean z10) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.eszJ2B0a.onWrite(new PageRange[]{PageRange.ALL_PAGES}, this.aXYSYCVY.aXYSYCVY(this.eLbhX59K, this.zDWsfFRp), new CancellationSignal(), new C2340MY3jR(this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl));
        }
    }

    public MY3jR(PrintAttributes printAttributes) {
        this.eszJ2B0a = printAttributes;
    }

    public final ParcelFileDescriptor aXYSYCVY(File file, String str) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        try {
            file2.createNewFile();
            return ParcelFileDescriptor.open(file2, 805306368);
        } catch (Exception e10) {
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String TAG = zDWsfFRp;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ycaGN.eLbhX59K(TAG, "Failed to open ParcelFileDescriptor", e10);
            return null;
        }
    }

    public final void eLbhX59K(PrintDocumentAdapter printAdapter, File path, String fileName, InterfaceC2338MY3jR callback) {
        InterfaceC2338MY3jR interfaceC2338MY3jR;
        Intrinsics.checkNotNullParameter(printAdapter, "printAdapter");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            interfaceC2338MY3jR = callback;
            try {
                printAdapter.onLayout(null, this.eszJ2B0a, null, new RFQ3AA8(printAdapter, this, path, fileName, interfaceC2338MY3jR), null);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                interfaceC2338MY3jR.aXYSYCVY(th3.getMessage());
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th3);
                }
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixPdfPrint", "Failed to print pdf " + th3.getMessage());
            }
        } catch (Throwable th4) {
            th = th4;
            interfaceC2338MY3jR = callback;
        }
    }
}
