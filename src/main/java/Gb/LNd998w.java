package Gb;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public final O5Z56VT6 eszJ2B0a;

    public LNd998w(O5Z56VT6 jsonHelper) {
        Intrinsics.checkNotNullParameter(jsonHelper, "jsonHelper");
        this.eszJ2B0a = jsonHelper;
    }

    public static String eszJ2B0a(InstalledAppMetaData installedAppMetaData) {
        return installedAppMetaData.getPackageName() + "|" + installedAppMetaData.getBaseApkHash();
    }
}
