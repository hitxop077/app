package bwq1zg;

import android.net.Uri;
import azd8af.Lx1jI;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements AAnYcst {
    @Override // bwq1zg.AAnYcst
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public String eszJ2B0a(Uri uri, Lx1jI lx1jI) {
        if (!Intrinsics.areEqual(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uri);
        sb2.append('-');
        sb2.append(coil.util.Lx1jI.qLLw0g(lx1jI.dUI84().getResources().getConfiguration()));
        return sb2.toString();
    }
}
