package p156f2;

import android.telephony.PhoneNumberUtils;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p249i3.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Jg4Z0Io9 {
    public static final boolean eszJ2B0a(TextView messageText, ImageView statusIcon, ImageView fileIcon, String str) {
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        Intrinsics.checkNotNullParameter(statusIcon, "statusIcon");
        Intrinsics.checkNotNullParameter(fileIcon, "fileIcon");
        if (str == null) {
            return false;
        }
        boolean zIsBlank = StringsKt.isBlank(str);
        if (!zIsBlank) {
            messageText.setText(str, TextView.BufferType.NORMAL);
            XbU7b.eszJ2B0a(messageText);
            messageText.setContentDescription(PhoneNumberUtils.createTtsSpannable(str));
        }
        messageText.setVisibility(zIsBlank ? 8 : 0);
        statusIcon.setVisibility(8);
        fileIcon.setVisibility(8);
        return true;
    }
}
