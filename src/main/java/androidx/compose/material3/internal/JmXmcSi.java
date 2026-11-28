package androidx.compose.material3.internal;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi {
    public static final String eszJ2B0a(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-907677715, i11, -1, "androidx.compose.material3.internal.getString (Strings.android.kt:30)");
        }
        sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E());
        String string = ((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getResources().getString(i10);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return string;
    }
}
