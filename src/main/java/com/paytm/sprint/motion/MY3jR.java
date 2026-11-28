package com.paytm.sprint.motion;

import com.airbnb.lottie.AXWzg4r;
import com.airbnb.lottie.Kuh1mAB7;
import java.io.ByteArrayInputStream;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final boolean aXYSYCVY(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == 80 && bArr[1] == 75;
    }

    public final com.airbnb.lottie.HicDZW eszJ2B0a(byte[] bytes, String cacheKey) throws Throwable {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Kuh1mAB7 kuh1mAB7SgXstV = (StringsKt.endsWith(cacheKey, ".lottie", true) || aXYSYCVY(bytes)) ? AXWzg4r.sgXstV(new ZipInputStream(new ByteArrayInputStream(bytes)), cacheKey) : AXWzg4r.eTQUrp(StringsKt.decodeToString(bytes), cacheKey);
        if (kuh1mAB7SgXstV.eszJ2B0a() != null) {
            Throwable thEszJ2B0a = kuh1mAB7SgXstV.eszJ2B0a();
            if (thEszJ2B0a != null) {
                throw thEszJ2B0a;
            }
            throw new IllegalStateException(("Lottie parse failed for " + cacheKey).toString());
        }
        com.airbnb.lottie.HicDZW hicDZW = (com.airbnb.lottie.HicDZW) kuh1mAB7SgXstV.aXYSYCVY();
        if (hicDZW != null) {
            return hicDZW;
        }
        throw new IllegalStateException(("Lottie composition was null for " + cacheKey).toString());
    }
}
