package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000¨\u0006\u0004"}, d2 = {"parseSfH5AspectRatio", "", "raw", "", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SFH5WidgetVHKt {
    public static final float parseSfH5AspectRatio(String str) {
        Float floatOrNull;
        if (str != null && !StringsKt.isBlank(str) && (floatOrNull = StringsKt.toFloatOrNull(StringsKt.trim((CharSequence) str).toString())) != null) {
            float fFloatValue = floatOrNull.floatValue();
            if (fFloatValue > 0.0f) {
                return fFloatValue;
            }
        }
        return 1.0f;
    }
}
