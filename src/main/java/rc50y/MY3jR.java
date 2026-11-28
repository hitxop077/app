package rc50y;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final List eLbhX59K;
    public final String eszJ2B0a;

    public MY3jR(String str, String str2, List list) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = list;
    }

    public Bundle eszJ2B0a() {
        Bundle bundle = new Bundle();
        bundle.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.eszJ2B0a);
        bundle.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.aXYSYCVY);
        if (this.eLbhX59K != null) {
            bundle.putParcelableArrayList("androidx.browser.trusted.sharing.KEY_URIS", new ArrayList<>(this.eLbhX59K));
        }
        return bundle;
    }
}
