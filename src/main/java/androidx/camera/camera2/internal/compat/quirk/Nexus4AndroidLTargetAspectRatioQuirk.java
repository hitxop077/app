package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements S104V {
    public static final List eszJ2B0a = Arrays.asList("NEXUS 4");

    public static boolean oZ7qYn() {
        AddMoneyConstants.TOP_UP_CLIENT_NAME.equalsIgnoreCase(Build.BRAND);
        return false;
    }

    public int dUI84() {
        return 2;
    }
}
