package tf9n8a5;

import android.net.wifi.WifiManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class YcaGN extends Lambda implements Function0 {
    public static final YcaGN ihueSqAL = new YcaGN();

    public YcaGN() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Object systemService = NVYHbAY.yDLVZ().getApplicationContext().getSystemService("wifi");
        if (systemService instanceof WifiManager) {
            return (WifiManager) systemService;
        }
        return null;
    }
}
