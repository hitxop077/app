package Q2;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void aXYSYCVY(RFQ3AA8 rfq3aa8, View view, String str, boolean z10, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addContentAndActionDescription");
            }
            if ((i10 & 8) != 0) {
                str2 = null;
            }
            rfq3aa8.aXYSYCVY(view, str, z10, str2);
        }

        public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, View view, String str, String str2, boolean z10, String str3, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addContentAndActionDescription");
            }
            if ((i10 & 16) != 0) {
                str3 = null;
            }
            rfq3aa8.eszJ2B0a(view, str, str2, z10, str3);
        }
    }

    void aXYSYCVY(View view, String str, boolean z10, String str2);

    void eszJ2B0a(View view, String str, String str2, boolean z10, String str3);
}
