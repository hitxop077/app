package u7rjw8k1;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa extends ROakya {
    public SFMiYa() {
        super(false);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "integer";
    }

    @Override // u7rjw8k1.ROakya
    public /* bridge */ /* synthetic */ void oZ7qYn(Bundle bundle, String str, Object obj) {
        uTIfLNK0(bundle, str, ((Number) obj).intValue());
    }

    @Override // u7rjw8k1.ROakya
    public Integer q1ORKN(String value) {
        int i10;
        Intrinsics.checkNotNullParameter(value, "value");
        if (StringsKt.startsWith$default(value, "0x", false, 2, (Object) null)) {
            String strSubstring = value.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            i10 = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
        } else {
            i10 = Integer.parseInt(value);
        }
        return Integer.valueOf(i10);
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public Integer eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        return Integer.valueOf(sw8h7mi.RFQ3AA8.zPJpxWz(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), key));
    }

    public void uTIfLNK0(Bundle bundle, String key, int i10) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        sw8h7mi.Lx1jI.dUI84(sw8h7mi.Lx1jI.eszJ2B0a(bundle), key, i10);
    }
}
