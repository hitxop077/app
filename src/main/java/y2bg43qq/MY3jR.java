package y2bg43qq;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final List eszJ2B0a;

    public MY3jR(List list) {
        Objects.requireNonNull(list);
        this.eszJ2B0a = list;
    }

    public static MY3jR eszJ2B0a(Bundle bundle) {
        return new MY3jR(p4g65ppv.RFQ3AA8.aXYSYCVY(bundle, "androidx.browser.trusted.KEY_URIS", Uri.class));
    }

    public Bundle aXYSYCVY() {
        Bundle bundle = new Bundle();
        if (this.eszJ2B0a != null) {
            bundle.putParcelableArrayList("androidx.browser.trusted.KEY_URIS", new ArrayList<>(this.eszJ2B0a));
        }
        return bundle;
    }
}
