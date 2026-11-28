package androidx.compose.ui.graphics;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class WEiZIW {
    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, H2DWl h2DWl, boolean z10, IeqQhX ieqQhX, long j11, long j12, int i10) {
        return jqavh.ivfTYNl(new GraphicsLayerElement(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, h2DWl, z10, ieqQhX, j11, j12, i10, null));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, H2DWl h2DWl, boolean z10, IeqQhX ieqQhX, long j11, long j12, int i10, int i11, Object obj) {
        return aXYSYCVY(jqavh, (i11 & 1) != 0 ? 1.0f : f10, (i11 & 2) != 0 ? 1.0f : f11, (i11 & 4) == 0 ? f12 : 1.0f, (i11 & 8) != 0 ? 0.0f : f13, (i11 & 16) != 0 ? 0.0f : f14, (i11 & 32) != 0 ? 0.0f : f15, (i11 & 64) != 0 ? 0.0f : f16, (i11 & 128) != 0 ? 0.0f : f17, (i11 & 256) == 0 ? f18 : 0.0f, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 8.0f : f19, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? GOAYge.aXYSYCVY.eszJ2B0a() : j10, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? LuF0Mbnr.eszJ2B0a() : h2DWl, (i11 & 4096) != 0 ? false : z10, (i11 & 8192) != 0 ? null : ieqQhX, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? XHtY1tQ.eszJ2B0a() : j11, (32768 & i11) != 0 ? XHtY1tQ.eszJ2B0a() : j12, (i11 & 65536) != 0 ? QwG7ExJ.eszJ2B0a.eszJ2B0a() : i10);
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Function1 function1) {
        return jqavh.ivfTYNl(new BlockGraphicsLayerElement(function1));
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh) {
        return androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? jqavh.ivfTYNl(eLbhX59K(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131071, null)) : jqavh;
    }
}
