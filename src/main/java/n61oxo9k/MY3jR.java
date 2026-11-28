package n61oxo9k;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends ClickableSpan {
    public final int gmzPK;
    public final int njNibPNp;
    public final LksRT6 vo5p9AUA;

    public MY3jR(int i10, LksRT6 lksRT6, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = lksRT6;
        this.gmzPK = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.njNibPNp);
        this.vo5p9AUA.qCP0O(this.gmzPK, bundle);
    }
}
