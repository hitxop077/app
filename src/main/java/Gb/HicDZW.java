package Gb;

import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW {
    public final H8UuVVi aXYSYCVY;
    public final LNd998w eszJ2B0a;

    public HicDZW() {
        O5Z56VT6 o5z56vt6 = new O5Z56VT6();
        this.eszJ2B0a = new LNd998w(o5z56vt6);
        this.aXYSYCVY = new H8UuVVi(o5z56vt6);
    }

    public static String eszJ2B0a(InstalledAppMetaData installedAppMetaData) {
        return installedAppMetaData.getPackageName() + "|" + installedAppMetaData.getBaseApkHash();
    }
}
