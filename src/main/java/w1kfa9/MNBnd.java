package w1kfa9;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MNBnd implements androidx.camera.core.impl.Ctz0A {
    public final androidx.camera.core.impl.DuA2vx dUI84;
    public final boolean eLbhX59K;
    public final int ivfTYNl;
    public final Map osx7Pl0E = new HashMap();
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static EncoderProfiles eszJ2B0a(String str, int i10) {
            return CamcorderProfile.getAll(str, i10);
        }
    }

    public MNBnd(String str, androidx.camera.core.impl.DuA2vx duA2vx) {
        boolean z10;
        int i10;
        this.zDWsfFRp = str;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            nuw20tz.BcXKTU.q1ORKN("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z10 = false;
            i10 = -1;
        }
        this.eLbhX59K = z10;
        this.ivfTYNl = i10;
        this.dUI84 = duA2vx;
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public boolean aXYSYCVY(int i10) {
        return this.eLbhX59K && eszJ2B0a(i10) != null;
    }

    public final boolean dUI84(androidx.camera.core.impl.OhhnIqrf ohhnIqrf) {
        CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.dUI84.aXYSYCVY(CamcorderProfileResolutionQuirk.class);
        if (camcorderProfileResolutionQuirk == null) {
            return true;
        }
        List listIvfTYNl = ohhnIqrf.ivfTYNl();
        if (listIvfTYNl.isEmpty()) {
            return true;
        }
        return camcorderProfileResolutionQuirk.dUI84().contains(((androidx.camera.core.impl.OhhnIqrf.RFQ3AA8) listIvfTYNl.get(0)).qLLw0g());
    }

    public final androidx.camera.core.impl.OhhnIqrf eLbhX59K(int i10) {
        CamcorderProfile camcorderProfile;
        try {
            camcorderProfile = CamcorderProfile.get(this.ivfTYNl, i10);
        } catch (RuntimeException e10) {
            nuw20tz.BcXKTU.uTIfLNK0("Camera2EncoderProfilesProvider", "Unable to get CamcorderProfile by quality: " + i10, e10);
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return l3dsan.MY3jR.eszJ2B0a(camcorderProfile);
        }
        return null;
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public androidx.camera.core.impl.OhhnIqrf eszJ2B0a(int i10) {
        androidx.camera.core.impl.OhhnIqrf ohhnIqrfIvfTYNl = null;
        if (!this.eLbhX59K || !CamcorderProfile.hasProfile(this.ivfTYNl, i10)) {
            return null;
        }
        if (this.osx7Pl0E.containsKey(Integer.valueOf(i10))) {
            return (androidx.camera.core.impl.OhhnIqrf) this.osx7Pl0E.get(Integer.valueOf(i10));
        }
        androidx.camera.core.impl.OhhnIqrf ohhnIqrfOsx7Pl0E = osx7Pl0E(i10);
        if (ohhnIqrfOsx7Pl0E == null || dUI84(ohhnIqrfOsx7Pl0E)) {
            ohhnIqrfIvfTYNl = ohhnIqrfOsx7Pl0E;
        } else if (i10 == 1) {
            ohhnIqrfIvfTYNl = zDWsfFRp();
        } else if (i10 == 0) {
            ohhnIqrfIvfTYNl = ivfTYNl();
        }
        this.osx7Pl0E.put(Integer.valueOf(i10), ohhnIqrfIvfTYNl);
        return ohhnIqrfIvfTYNl;
    }

    public final androidx.camera.core.impl.OhhnIqrf ivfTYNl() {
        for (int size = androidx.camera.core.impl.Ctz0A.aXYSYCVY.size() - 1; size >= 0; size--) {
            androidx.camera.core.impl.OhhnIqrf ohhnIqrfEszJ2B0a = eszJ2B0a(size);
            if (ohhnIqrfEszJ2B0a != null) {
                return ohhnIqrfEszJ2B0a;
            }
        }
        return null;
    }

    public final androidx.camera.core.impl.OhhnIqrf osx7Pl0E(int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            EncoderProfiles encoderProfilesEszJ2B0a = MY3jR.eszJ2B0a(this.zDWsfFRp, i10);
            if (encoderProfilesEszJ2B0a == null) {
                return null;
            }
            if (h0lz8lnm.N1vNRFSd.aXYSYCVY(InvalidVideoProfilesQuirk.class) != null) {
                nuw20tz.BcXKTU.eszJ2B0a("Camera2EncoderProfilesProvider", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
            } else {
                try {
                    return l3dsan.MY3jR.aXYSYCVY(encoderProfilesEszJ2B0a);
                } catch (NullPointerException e10) {
                    nuw20tz.BcXKTU.uTIfLNK0("Camera2EncoderProfilesProvider", "Failed to create EncoderProfilesProxy, EncoderProfiles might  contain invalid video profiles. Use CamcorderProfile instead.", e10);
                }
            }
        }
        return eLbhX59K(i10);
    }

    public final androidx.camera.core.impl.OhhnIqrf zDWsfFRp() {
        Iterator it2 = androidx.camera.core.impl.Ctz0A.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.OhhnIqrf ohhnIqrfEszJ2B0a = eszJ2B0a(((Integer) it2.next()).intValue());
            if (ohhnIqrfEszJ2B0a != null) {
                return ohhnIqrfEszJ2B0a;
            }
        }
        return null;
    }
}
