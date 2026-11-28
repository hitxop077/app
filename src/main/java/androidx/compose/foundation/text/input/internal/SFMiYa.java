package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.CursorAnchorInfo;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    @JvmStatic
    public static final CursorAnchorInfo.Builder eszJ2B0a(CursorAnchorInfo.Builder builder, androidx.compose.ui.text.QLaNltKD qLaNltKD, fu36n3.HicDZW hicDZW) {
        int iJAM6dcNA;
        int iJAM6dcNA2;
        if (!hicDZW.rJCQt16() && (iJAM6dcNA = qLaNltKD.jAM6dcNA(hicDZW.q1ORKN())) <= (iJAM6dcNA2 = qLaNltKD.jAM6dcNA(hicDZW.ivfTYNl()))) {
            while (true) {
                builder.addVisibleLineBounds(qLaNltKD.rtsRj(iJAM6dcNA), qLaNltKD.bsO5Vo(iJAM6dcNA), qLaNltKD.oyaOvpOs(iJAM6dcNA), qLaNltKD.uTIfLNK0(iJAM6dcNA));
                if (iJAM6dcNA == iJAM6dcNA2) {
                    break;
                }
                iJAM6dcNA++;
            }
        }
        return builder;
    }
}
