package nhyo99;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Kuh1mAB7 {
    public static boolean aXYSYCVY(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static String eszJ2B0a(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return p021ai.protectt.app.security.attestation.U080F.eszJ2B0a("|", arrayList);
    }
}
