package q1m97za7;

import android.net.Uri;
import coil.util.Lx1jI;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements LNd998w {
    public final boolean aXYSYCVY(Uri uri) {
        String scheme;
        if (!Lx1jI.mTWLV(uri) && ((scheme = uri.getScheme()) == null || Intrinsics.areEqual(scheme, "file"))) {
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            if (StringsKt.startsWith$default((CharSequence) path, '/', false, 2, (Object) null) && Lx1jI.oZ7qYn(uri) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // q1m97za7.LNd998w
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public File eszJ2B0a(Uri uri, azd8af.Lx1jI lx1jI) {
        if (!aXYSYCVY(uri)) {
            return null;
        }
        if (!Intrinsics.areEqual(uri.getScheme(), "file")) {
            return new File(uri.toString());
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path);
        }
        return null;
    }
}
