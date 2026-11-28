package n31mu2;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import nuw20tz.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg implements XbU7b.MY3jR {
    public static final XbU7b eszJ2B0a = new XbU7b(new GU39Hcg());
    public static final Set aXYSYCVY = Collections.singleton(AfGFIA.zDWsfFRp);

    @Override // n31mu2.XbU7b.MY3jR
    public Set aXYSYCVY() {
        return aXYSYCVY;
    }

    @Override // n31mu2.XbU7b.MY3jR
    public Set eLbhX59K(AfGFIA afGFIA) {
        wodoxfe.HicDZW.aXYSYCVY(AfGFIA.zDWsfFRp.equals(afGFIA), "DynamicRange is not supported: " + afGFIA);
        return aXYSYCVY;
    }

    @Override // n31mu2.XbU7b.MY3jR
    public DynamicRangeProfiles eszJ2B0a() {
        return null;
    }
}
