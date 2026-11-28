package androidx.compose.ui.platform;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SiyNFU {
    public final androidx.collection.ItX6BnZf aXYSYCVY = androidx.collection.NUIvmoc.aXYSYCVY();
    public final androidx.compose.ui.semantics.JQAVH eszJ2B0a;

    public SiyNFU(androidx.compose.ui.semantics.SFMiYa sFMiYa, androidx.collection.U080F u080f) {
        this.eszJ2B0a = sFMiYa.sMxPLer();
        List listOyaOvpOs = sFMiYa.oyaOvpOs();
        int size = listOyaOvpOs.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.semantics.SFMiYa sFMiYa2 = (androidx.compose.ui.semantics.SFMiYa) listOyaOvpOs.get(i10);
            if (u080f.eszJ2B0a(sFMiYa2.yxejkub())) {
                this.aXYSYCVY.osx7Pl0E(sFMiYa2.yxejkub());
            }
        }
    }

    public final androidx.compose.ui.semantics.JQAVH aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final androidx.collection.ItX6BnZf eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
