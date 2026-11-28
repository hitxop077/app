package u7rjw8k1;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Gyx10a extends ROakya {
    public Gyx10a() {
        super(false);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "long";
    }

    @Override // u7rjw8k1.ROakya
    public /* bridge */ /* synthetic */ void oZ7qYn(Bundle bundle, String str, Object obj) {
        uTIfLNK0(bundle, str, ((Number) obj).longValue());
    }

    @Override // u7rjw8k1.ROakya
    public Long q1ORKN(String value) {
        String strSubstring;
        long j10;
        Intrinsics.checkNotNullParameter(value, "value");
        if (StringsKt.endsWith$default(value, "L", false, 2, (Object) null)) {
            strSubstring = value.substring(0, value.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = value;
        }
        if (StringsKt.startsWith$default(value, "0x", false, 2, (Object) null)) {
            String strSubstring2 = strSubstring.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            j10 = Long.parseLong(strSubstring2, CharsKt.checkRadix(16));
        } else {
            j10 = Long.parseLong(strSubstring);
        }
        return Long.valueOf(j10);
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public Long eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        return Long.valueOf(sw8h7mi.RFQ3AA8.q1ORKN(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), key));
    }

    public void uTIfLNK0(Bundle bundle, String key, long j10) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        sw8h7mi.Lx1jI.rjljd6i(sw8h7mi.Lx1jI.eszJ2B0a(bundle), key, j10);
    }
}
