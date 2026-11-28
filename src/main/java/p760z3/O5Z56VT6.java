package p760z3;

import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class O5Z56VT6 {
    public static final boolean eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getPropertiesMap() != null && view.getPropertiesMap().getBoolean(SFConstants.CUSTOM_GLOBAL_KEY);
    }
}
