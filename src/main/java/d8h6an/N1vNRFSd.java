package d8h6an;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends Jg4Z0Io9 {
    public final Integer aXYSYCVY;
    public final Map eLbhX59K;

    public /* synthetic */ N1vNRFSd(Integer num, Map map, LNd998w lNd998w) {
        this.aXYSYCVY = num;
        this.eLbhX59K = map;
    }

    @Override // d8h6an.Jg4Z0Io9
    public final Map aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Jg4Z0Io9) {
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
            Integer num = this.aXYSYCVY;
            if (num != null ? num.equals(jg4Z0Io9.eszJ2B0a()) : jg4Z0Io9.eszJ2B0a() == null) {
                if (this.eLbhX59K.equals(jg4Z0Io9.aXYSYCVY())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // d8h6an.Jg4Z0Io9
    public final Integer eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int hashCode() {
        Integer num = this.aXYSYCVY;
        return (((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.aXYSYCVY + ", splitInstallErrorCodeByModule=" + String.valueOf(this.eLbhX59K) + "}";
    }
}
