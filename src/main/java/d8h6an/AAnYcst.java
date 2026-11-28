package d8h6an;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends JmXmcSi {
    public Map aXYSYCVY;
    public Integer eszJ2B0a;

    @Override // d8h6an.JmXmcSi
    public final JmXmcSi aXYSYCVY(Map map) {
        if (map == null) {
            throw new NullPointerException("Null splitInstallErrorCodeByModule");
        }
        this.aXYSYCVY = map;
        return this;
    }

    @Override // d8h6an.JmXmcSi
    public final Jg4Z0Io9 eLbhX59K() {
        if (this.aXYSYCVY != null) {
            return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY, null);
        }
        throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
    }

    @Override // d8h6an.JmXmcSi
    public final JmXmcSi eszJ2B0a(int i10) {
        this.eszJ2B0a = Integer.valueOf(i10);
        return this;
    }

    @Override // d8h6an.JmXmcSi
    public final Map zDWsfFRp() {
        Map map = this.aXYSYCVY;
        if (map != null) {
            return map;
        }
        throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
    }
}
