package p409na;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class FsJiNjAN {
    public static final boolean aXYSYCVY(BgOcqi bgOcqi) {
        Intrinsics.checkNotNullParameter(bgOcqi, "<this>");
        return Intrinsics.areEqual(bgOcqi.getName(), "ws") || Intrinsics.areEqual(bgOcqi.getName(), "wss");
    }

    public static final boolean eszJ2B0a(BgOcqi bgOcqi) {
        Intrinsics.checkNotNullParameter(bgOcqi, "<this>");
        return Intrinsics.areEqual(bgOcqi.getName(), "https") || Intrinsics.areEqual(bgOcqi.getName(), "wss");
    }
}
