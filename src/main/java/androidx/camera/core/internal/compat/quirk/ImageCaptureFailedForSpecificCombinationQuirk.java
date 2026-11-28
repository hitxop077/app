package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import nuw20tz.B7egvu;
import nuw20tz.HUwff;
import nuw20tz.Sk4GIh;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements S104V {
    public static final Set eszJ2B0a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean dUI84() {
        return "oneplus".equalsIgnoreCase(Build.BRAND) && "cph2583".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean oZ7qYn() {
        return SFMiYa.GOOGLE.equalsIgnoreCase(Build.BRAND) && eszJ2B0a.contains(Build.MODEL.toLowerCase());
    }

    public static boolean zPJpxWz() {
        return dUI84() || oZ7qYn();
    }

    public final boolean q1ORKN(String str, Collection collection) {
        return str.equals("1") && rjljd6i(collection);
    }

    public boolean qLLw0g(String str, Collection collection) {
        if (dUI84()) {
            return q1ORKN(str, collection);
        }
        if (oZ7qYn()) {
            return uTIfLNK0(str, collection);
        }
        return false;
    }

    public final boolean rjljd6i(Collection collection) {
        if (collection.size() != 3) {
            return false;
        }
        Iterator it2 = collection.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            if (sk4GIh instanceof HUwff) {
                z10 = true;
            } else if (sk4GIh instanceof B7egvu) {
                z12 = true;
            } else if (sk4GIh.q1ORKN().ivfTYNl(Ncz6mJ.z3luKc)) {
                z11 = sk4GIh.q1ORKN().jNLC3lHE() == CkUmZ9.AAnYcst.VIDEO_CAPTURE;
            }
        }
        return z10 && z11 && z12;
    }

    public final boolean uTIfLNK0(String str, Collection collection) {
        return str.equals("1") && rjljd6i(collection);
    }
}
