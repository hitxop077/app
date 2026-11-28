package N5;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final Regex eszJ2B0a = new Regex("\\s+");

    public static String aXYSYCVY() {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod(CJRConstants.KEY_ACTION_GET, String.class).invoke(null, "service.adb.tcp.port");
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            return str == null ? "" : str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean eLbhX59K(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.hardware.usb.action.USB_STATE"));
            if (intentRegisterReceiver != null) {
                boolean booleanExtra = intentRegisterReceiver.getBooleanExtra("connected", false);
                boolean booleanExtra2 = intentRegisterReceiver.getBooleanExtra("adb", false);
                if (booleanExtra && booleanExtra2) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            th2.getMessage();
            return false;
        }
    }

    public static AAnYcst eszJ2B0a(Context context) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) != 0 && eLbhX59K(context)) {
                return new AAnYcst(true, MY3jR.WIRED);
            }
        } catch (Throwable unused) {
        }
        Integer intOrNull = StringsKt.toIntOrNull(aXYSYCVY());
        if (intOrNull != null && intOrNull.intValue() > 0) {
            Integer intOrNull2 = StringsKt.toIntOrNull(aXYSYCVY());
            if (intOrNull2 != null && intOrNull2.intValue() > 0) {
                String str = String.format("%04X", Arrays.copyOf(new Object[]{intOrNull2}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                Iterator it2 = SequencesKt.sequenceOf((Object[]) new String[]{"/proc/net/tcp", "/proc/net/tcp6"}).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File((String) it2.next())), Charsets.UTF_8), 8192);
                        try {
                            Iterator it3 = SequencesKt.drop(TextStreamsKt.lineSequence(bufferedReader), 1).iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z11 = false;
                                    break;
                                }
                                List<String> listSplit = eszJ2B0a.split(StringsKt.trim((CharSequence) it3.next()).toString(), 0);
                                if (listSplit.size() >= 4 && StringsKt.equals(StringsKt.substringAfter(listSplit.get(1), ':', ""), str, true) && Intrinsics.areEqual(listSplit.get(3), WebLogin.RESPONSE_CODE_SUCCESS)) {
                                    z11 = true;
                                    break;
                                }
                            }
                            CloseableKt.closeFinally(bufferedReader, null);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(bufferedReader, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable unused2) {
                        z11 = false;
                    }
                    if (z11) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                z10 = false;
                break;
            }
            if (z10) {
                return new AAnYcst(true, MY3jR.WIRELESS);
            }
        }
        return new AAnYcst(false, MY3jR.OTHER);
    }
}
