package Qf;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.AXWzg4r;
import net.one97.paytm.moneytransfer.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public static final String aXYSYCVY(String str) throws IOException {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        return string == null ? "" : string;
    }

    public static final void eLbhX59K(Context context, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (context == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(AXWzg4r.layout_custom_toast, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(O5Z56VT6.toast_text)).setText(message);
        Toast toast = new Toast(context);
        toast.setDuration(0);
        toast.setView(viewInflate);
        toast.setGravity(48, 0, 0);
        toast.show();
    }

    public static final boolean eszJ2B0a(String str, String str2) {
        return StringsKt.equals(aXYSYCVY(str), aXYSYCVY(str2), true);
    }

    public static final int ivfTYNl(String str, int i10) {
        Integer intOrNull;
        return (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? i10 : intOrNull.intValue();
    }

    public static final boolean zDWsfFRp(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return Character.isLetter(str.charAt(0));
    }
}
