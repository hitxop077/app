package zu;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class FsJiNjAN implements BgOcqi {
    public final /* synthetic */ String aXYSYCVY;
    public final /* synthetic */ AL02fFI eszJ2B0a;

    public FsJiNjAN(AL02fFI aL02fFI, String str) {
        this.eszJ2B0a = aL02fFI;
        this.aXYSYCVY = str;
    }

    @Override // zu.BgOcqi
    public final void aXYSYCVY(int i10, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.eszJ2B0a.eszJ2B0a.yDLVZ(new Response(-9, "F", "callDoAffirmation onTokenFailed Error code: " + i10 + "||" + error));
    }

    @Override // zu.BgOcqi
    public final void eszJ2B0a() {
        AL02fFI aL02fFI = this.eszJ2B0a;
        String publicKey = this.aXYSYCVY;
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FjjWA4N(publicKey, null, aL02fFI), 2, null);
    }
}
