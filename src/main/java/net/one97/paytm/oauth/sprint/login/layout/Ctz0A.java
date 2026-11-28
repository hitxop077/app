package net.one97.paytm.oauth.sprint.login.layout;

import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Ctz0A {
    public static final Ctz0A eszJ2B0a = new Ctz0A();

    public static final CharSequence eLbhX59K(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String aXYSYCVY(String value) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(value, "value");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return StringsKt.take(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.FjjWA4N
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ctz0A.eLbhX59K(((Byte) obj).byteValue());
            }
        }, 30, (Object) null), 12);
    }

    public final String zDWsfFRp(String str) {
        Object objM429constructorimpl;
        URI uri;
        String host;
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = string.length() > 0 ? string : null;
        if (str2 != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(new URI(str2));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            uri = (URI) objM429constructorimpl;
        } else {
            uri = null;
        }
        if (uri == null || !StringsKt.equals(uri.getScheme(), "https", true) || (host = uri.getHost()) == null || StringsKt.isBlank(host)) {
            return null;
        }
        return string;
    }
}
