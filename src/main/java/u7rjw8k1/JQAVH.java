package u7rjw8k1;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH extends ROakya {
    public JQAVH() {
        super(false);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "float";
    }

    @Override // u7rjw8k1.ROakya
    public /* bridge */ /* synthetic */ void oZ7qYn(Bundle bundle, String str, Object obj) {
        uTIfLNK0(bundle, str, ((Number) obj).floatValue());
    }

    @Override // u7rjw8k1.ROakya
    public Float q1ORKN(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return Float.valueOf(Float.parseFloat(value));
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public Float eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        return Float.valueOf(sw8h7mi.RFQ3AA8.oZ7qYn(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), key));
    }

    public void uTIfLNK0(Bundle bundle, String key, float f10) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        sw8h7mi.Lx1jI.ivfTYNl(sw8h7mi.Lx1jI.eszJ2B0a(bundle), key, f10);
    }
}
