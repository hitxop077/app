package wr6ejf8;

import aa9a0.SFMiYa;
import coil3.EY5bX;
import coil3.util.ZKBAd;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements RFQ3AA8 {
    @Override // wr6ejf8.RFQ3AA8
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public String eszJ2B0a(EY5bX eY5bX, SFMiYa sFMiYa) {
        if (!Intrinsics.areEqual(eY5bX.eLbhX59K(), "android.resource")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(eY5bX);
        sb2.append(':');
        sb2.append(ZKBAd.zDWsfFRp(sFMiYa.eLbhX59K().getResources().getConfiguration()));
        return sb2.toString();
    }
}
