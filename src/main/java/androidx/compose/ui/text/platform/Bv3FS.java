package androidx.compose.ui.text.platform;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS extends ClickableSpan {
    public final androidx.compose.ui.text.Bv3FS njNibPNp;

    public Bv3FS(androidx.compose.ui.text.Bv3FS bv3FS) {
        this.njNibPNp = bv3FS;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        androidx.compose.ui.text.VVpVRy vVpVRyEszJ2B0a = this.njNibPNp.eszJ2B0a();
        if (vVpVRyEszJ2B0a != null) {
            vVpVRyEszJ2B0a.eszJ2B0a(this.njNibPNp);
        }
    }
}
