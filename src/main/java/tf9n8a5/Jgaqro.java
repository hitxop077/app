package tf9n8a5;

import android.net.wifi.WifiManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jgaqro extends Lambda implements Function0 {
    public static final Jgaqro ihueSqAL = new Jgaqro();

    public Jgaqro() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WifiManager wifiManager = (WifiManager) O5Z56VT6.zDWsfFRp.getValue();
        if (wifiManager != null) {
            return Boolean.valueOf(wifiManager.isWifiEnabled());
        }
        return null;
    }
}
