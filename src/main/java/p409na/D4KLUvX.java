package p409na;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class D4KLUvX {
    public static final String aXYSYCVY(TPlO3 tPlO3) {
        Intrinsics.checkNotNullParameter(tPlO3, "<this>");
        StringBuilder sb2 = new StringBuilder();
        ECK8f.osx7Pl0E(sb2, tPlO3.getEncodedUser(), tPlO3.getEncodedPassword());
        return sb2.toString();
    }

    public static final String eszJ2B0a(TPlO3 tPlO3) {
        Intrinsics.checkNotNullParameter(tPlO3, "<this>");
        return aXYSYCVY(tPlO3) + ECK8f.oZ7qYn(tPlO3);
    }
}
