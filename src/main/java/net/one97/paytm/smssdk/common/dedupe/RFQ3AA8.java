package net.one97.paytm.smssdk.common.dedupe;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p207gn.SmsDedupeItem;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final String aXYSYCVY(SmsDedupeItem smsData) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        String smsSenderID = smsData.getSmsSenderID();
        if (smsSenderID == null) {
            smsSenderID = "";
        }
        String smsBody = smsData.getSmsBody();
        String lowerCase = (smsSenderID + (smsBody != null ? smsBody : "")).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return eszJ2B0a(StringsKt.trim((CharSequence) lowerCase).toString());
    }

    public final String eszJ2B0a(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strZPJpxWz = Lx1jI.zPJpxWz(messageDigest.digest(bytes));
        Intrinsics.checkNotNullExpressionValue(strZPJpxWz, "bytesToHex(...)");
        return strZPJpxWz;
    }
}
