package Bu;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import org.json.JSONObject;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.SignalDto;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import zu.AL02fFI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class H8UuVVi implements kotlinx.coroutines.flow.JQAVH {
    public static final H8UuVVi njNibPNp = new H8UuVVi();

    public static Unit eszJ2B0a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("sessionId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = jSONObject.optString("deviceId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strOptString3 = jSONObject.optString("signal");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            SignalDto signalDto = new SignalDto(strOptString, strOptString2, strOptString3, String.valueOf(System.currentTimeMillis()));
            AL02fFI aL02fFI = N5ObrQe.hVQe;
            if (aL02fFI != null) {
                Intrinsics.checkNotNullParameter(signalDto, "signalDto");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new zu.UjGBKKw(signalDto, aL02fFI, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "setSignalLogs", "signalLogs dispatch failed: " + e10, null, 4, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return eszJ2B0a((String) obj);
    }
}
