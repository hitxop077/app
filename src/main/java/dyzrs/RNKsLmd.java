package dyzrs;

import android.util.Size;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface RNKsLmd {
    public static final RNKsLmd eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RNKsLmd {
        @Override // dyzrs.RNKsLmd
        public Set aXYSYCVY() {
            return new HashSet();
        }

        @Override // dyzrs.RNKsLmd
        public List ivfTYNl(nuw20tz.AfGFIA afGFIA) {
            return new ArrayList();
        }
    }

    Set aXYSYCVY();

    default Bv3FS eLbhX59K(Size size, nuw20tz.AfGFIA afGFIA) {
        return Bv3FS.dUI84;
    }

    default uek85m.GU39Hcg eszJ2B0a(Size size, nuw20tz.AfGFIA afGFIA) {
        return null;
    }

    List ivfTYNl(nuw20tz.AfGFIA afGFIA);

    default uek85m.GU39Hcg zDWsfFRp(Bv3FS bv3FS, nuw20tz.AfGFIA afGFIA) {
        return null;
    }
}
