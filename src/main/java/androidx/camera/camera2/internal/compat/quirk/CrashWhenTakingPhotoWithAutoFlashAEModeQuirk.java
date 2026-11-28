package androidx.camera.camera2.internal.compat.quirk;

import Oa.zP.COsHXoE;
import android.os.Build;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class CrashWhenTakingPhotoWithAutoFlashAEModeQuirk implements S104V {
    public static final List eszJ2B0a = Arrays.asList("SM-A3000", "SM-A3009", "SM-A300F", "SM-A300FU", COsHXoE.lBBRwY, "SM-A300H", "SM-A300M", "SM-A300X", "SM-A300XU", "SM-A300XZ", "SM-A300Y", "SM-A300YZ", "SM-J510FN", "5059X");

    public static boolean dUI84() {
        return eszJ2B0a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
