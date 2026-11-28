package p596tg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    public final boolean eszJ2B0a(String previousDisplay, String incomingDisplay, W7Cnq5 country, boolean z10) {
        Intrinsics.checkNotNullParameter(previousDisplay, "previousDisplay");
        Intrinsics.checkNotNullParameter(incomingDisplay, "incomingDisplay");
        Intrinsics.checkNotNullParameter(country, "country");
        VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
        return vVpVRy.eszJ2B0a(previousDisplay, country, z10) == 0 && vVpVRy.eszJ2B0a(incomingDisplay, country, z10) >= 4;
    }
}
