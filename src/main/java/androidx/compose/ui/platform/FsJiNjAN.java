package androidx.compose.ui.platform;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FsJiNjAN implements O4Wup9pT {
    public final Context eszJ2B0a;

    public FsJiNjAN(Context context) {
        this.eszJ2B0a = context;
    }

    @Override // androidx.compose.ui.platform.O4Wup9pT
    public void eszJ2B0a(String str) {
        try {
            this.eszJ2B0a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e10) {
            throw new IllegalArgumentException("Can't open " + str + '.', e10);
        }
    }
}
