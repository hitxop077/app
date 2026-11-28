package L0;

import com.google.android.gms.internal.mlkit_vision_text_common.LuK8f;
import com.google.android.gms.internal.mlkit_vision_text_common.Lz95qjo;
import com.google.android.gms.internal.mlkit_vision_text_common.NirTNuLI;
import com.google.android.gms.internal.mlkit_vision_text_common.O4802q;
import com.google.android.gms.internal.mlkit_vision_text_common.Pajtr;
import com.google.android.gms.internal.mlkit_vision_text_common.R2PfpT;
import com.google.android.gms.internal.mlkit_vision_text_common.RxOSikXE;
import com.google.android.gms.internal.mlkit_vision_text_common.U9qpao;
import com.google.android.gms.internal.mlkit_vision_text_common.Wk92Wgca;
import com.google.android.gms.internal.mlkit_vision_text_common.XmPz73u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(U9qpao u9qpao, final boolean z10, final RxOSikXE rxOSikXE) {
        u9qpao.osx7Pl0E(new NirTNuLI() { // from class: L0.SFMiYa
            @Override // com.google.android.gms.internal.mlkit_vision_text_common.NirTNuLI
            public final R2PfpT zza() {
                Pajtr pajtr = new Pajtr();
                XmPz73u xmPz73u = z10 ? XmPz73u.TYPE_THICK : XmPz73u.TYPE_THIN;
                RxOSikXE rxOSikXE2 = rxOSikXE;
                pajtr.ivfTYNl(xmPz73u);
                Lz95qjo lz95qjo = new Lz95qjo();
                lz95qjo.aXYSYCVY(rxOSikXE2);
                pajtr.dUI84(lz95qjo.eLbhX59K());
                return O4802q.ivfTYNl(pajtr);
            }
        }, Wk92Wgca.ON_DEVICE_TEXT_LOAD);
    }

    public static LuK8f eszJ2B0a(int i10) {
        switch (i10) {
            case 1:
                return LuK8f.LATIN;
            case 2:
                return LuK8f.LATIN_AND_CHINESE;
            case 3:
                return LuK8f.LATIN_AND_DEVANAGARI;
            case 4:
                return LuK8f.LATIN_AND_JAPANESE;
            case 5:
                return LuK8f.LATIN_AND_KOREAN;
            case 6:
                return LuK8f.CREDIT_CARD;
            case 7:
                return LuK8f.DOCUMENT;
            case 8:
                return LuK8f.PIXEL_AI;
            default:
                return LuK8f.TYPE_UNKNOWN;
        }
    }
}
