package hirp4pk;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class U080F extends vtiwnr1.RFQ3AA8 {
    public final MY3jR eszJ2B0a = new MY3jR() { // from class: hirp4pk.VVpVRy
        @Override // hirp4pk.U080F.MY3jR
        public final void eszJ2B0a(String str) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: hirp4pk.SFMiYa
                @Override // java.lang.Runnable
                public final void run() {
                    U080F.eszJ2B0a(str);
                }
            });
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(String str);
    }

    public static /* synthetic */ void eszJ2B0a(String str) {
        throw new RuntimeException(str);
    }

    @Override // vtiwnr1.RFQ3AA8
    public Bundle extraCallbackWithResult(String str, Bundle bundle) {
        String string = bundle != null ? bundle.getString("crash_reason") : null;
        if (string == null) {
            return Bundle.EMPTY;
        }
        Bundle bundle2 = new Bundle();
        if (str.equals("quality_enforcement.crash")) {
            bundle2.putBoolean("success", true);
            this.eszJ2B0a.eszJ2B0a(string);
        }
        return bundle2;
    }
}
