package n31mu2;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import nuw20tz.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements XbU7b.MY3jR {
    public final DynamicRangeProfiles eszJ2B0a;

    public W7Cnq5(Object obj) {
        this.eszJ2B0a = (DynamicRangeProfiles) obj;
    }

    public static Set ivfTYNl(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            hashSet.add(osx7Pl0E(((Long) it2.next()).longValue()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public static AfGFIA osx7Pl0E(long j10) {
        return (AfGFIA) wodoxfe.HicDZW.oZ7qYn(LNd998w.aXYSYCVY(j10), "Dynamic range profile cannot be converted to a DynamicRange object: " + j10);
    }

    @Override // n31mu2.XbU7b.MY3jR
    public Set aXYSYCVY() {
        return ivfTYNl(this.eszJ2B0a.getSupportedProfiles());
    }

    @Override // n31mu2.XbU7b.MY3jR
    public Set eLbhX59K(AfGFIA afGFIA) {
        Long lZDWsfFRp = zDWsfFRp(afGFIA);
        wodoxfe.HicDZW.aXYSYCVY(lZDWsfFRp != null, "DynamicRange is not supported: " + afGFIA);
        return ivfTYNl(this.eszJ2B0a.getProfileCaptureRequestConstraints(lZDWsfFRp.longValue()));
    }

    @Override // n31mu2.XbU7b.MY3jR
    public DynamicRangeProfiles eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final Long zDWsfFRp(AfGFIA afGFIA) {
        return LNd998w.eszJ2B0a(afGFIA, this.eszJ2B0a);
    }
}
