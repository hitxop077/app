package S0;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import com.google.zxing.client.android.CaptureActivity;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends Thread {
    public Handler gmzPK;
    public final CaptureActivity njNibPNp;
    public final Map vo5p9AUA;
    public final CountDownLatch zYD7SXW6 = new CountDownLatch(1);

    public GU39Hcg(CaptureActivity captureActivity, Collection collection, Map map, String str, com.google.zxing.O5Z56VT6 o5z56vt6) {
        this.njNibPNp = captureActivity;
        EnumMap enumMap = new EnumMap(com.google.zxing.N1vNRFSd.class);
        this.vo5p9AUA = enumMap;
        if (map != null) {
            enumMap.putAll(map);
        }
        if (collection == null || collection.isEmpty()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(captureActivity);
            collection = EnumSet.noneOf(com.google.zxing.MY3jR.class);
            if (defaultSharedPreferences.getBoolean("preferences_decode_1D_product", true)) {
                collection.addAll(N1vNRFSd.aXYSYCVY);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_1D_industrial", true)) {
                collection.addAll(N1vNRFSd.eLbhX59K);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_QR", true)) {
                collection.addAll(N1vNRFSd.ivfTYNl);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_Data_Matrix", true)) {
                collection.addAll(N1vNRFSd.osx7Pl0E);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_Aztec", false)) {
                collection.addAll(N1vNRFSd.dUI84);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_PDF417", false)) {
                collection.addAll(N1vNRFSd.oZ7qYn);
            }
        }
        enumMap.put(com.google.zxing.N1vNRFSd.POSSIBLE_FORMATS, collection);
        if (str != null) {
            enumMap.put(com.google.zxing.N1vNRFSd.CHARACTER_SET, str);
        }
        enumMap.put(com.google.zxing.N1vNRFSd.NEED_RESULT_POINT_CALLBACK, o5z56vt6);
        Objects.toString(enumMap);
    }

    public Handler eszJ2B0a() {
        try {
            this.zYD7SXW6.await();
        } catch (InterruptedException unused) {
        }
        return this.gmzPK;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.gmzPK = new XbU7b(this.njNibPNp, this.vo5p9AUA);
        this.zYD7SXW6.countDown();
        Looper.loop();
    }
}
