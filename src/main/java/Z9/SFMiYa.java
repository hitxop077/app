package Z9;

import com.android.volley.toolbox.StringRequest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFMiYa extends StringRequest {
    public SFMiYa(String str, AL02fFI aL02fFI, DbVfpSJ dbVfpSJ) {
        super(1, str, aL02fFI, dbVfpSJ);
    }

    @Override // com.android.volley.Request
    public final byte[] getBody() {
        byte[] bytes = "".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // com.android.volley.Request
    public final String getBodyContentType() {
        return "text/plain; charset=utf-8";
    }
}
