package q1m97za7;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import azd8af.Lx1jI;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements LNd998w {
    public final boolean aXYSYCVY(int i10, Context context) {
        try {
            return context.getResources().getResourceEntryName(i10) != null;
        } catch (Resources.NotFoundException unused) {
        }
    }

    public Uri eLbhX59K(int i10, Lx1jI lx1jI) {
        if (!aXYSYCVY(i10, lx1jI.dUI84())) {
            return null;
        }
        Uri uri = Uri.parse("android.resource://" + lx1jI.dUI84().getPackageName() + '/' + i10);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        return uri;
    }

    @Override // q1m97za7.LNd998w
    public /* bridge */ /* synthetic */ Object eszJ2B0a(Object obj, Lx1jI lx1jI) {
        return eLbhX59K(((Number) obj).intValue(), lx1jI);
    }
}
