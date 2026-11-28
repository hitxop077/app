package com.paytm.android.pd.tomobilenew.reminders.usecase;

import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements MY3jR {
    @Override // com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR
    public String eszJ2B0a(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Uri.Builder builderBuildUpon = Uri.parse("paytmmp://chat").buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
