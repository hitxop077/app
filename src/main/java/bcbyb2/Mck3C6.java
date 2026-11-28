package bcbyb2;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Mck3C6 implements com.google.android.gms.internal.measurement.YHkH3a {
    public final /* synthetic */ BUkEd aXYSYCVY;
    public final /* synthetic */ String eszJ2B0a;

    public Mck3C6(BUkEd bUkEd, String str) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = bUkEd;
    }

    @Override // com.google.android.gms.internal.measurement.YHkH3a
    public final String dUI84(String str) {
        Map map = (Map) this.aXYSYCVY.zDWsfFRp.get(this.eszJ2B0a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
