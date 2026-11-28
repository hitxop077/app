package Z9;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PGzD6265 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PGzD6265(Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PGzD6265(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new PGzD6265(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Object systemService = this.ihueSqAL.getApplicationContext().getSystemService("wifi");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
            WifiManager wifiManager = (WifiManager) systemService;
            List<ScanResult> scanResults = wifiManager.getScanResults();
            Intrinsics.checkNotNullExpressionValue(scanResults, "getScanResults(...)");
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            Intrinsics.checkNotNullExpressionValue(connectionInfo, "getConnectionInfo(...)");
            String ssid = connectionInfo.getSSID();
            if (ssid != null && ssid.length() != 0) {
                String ssid2 = connectionInfo.getSSID();
                Intrinsics.checkNotNullExpressionValue(ssid2, "getSSID(...)");
                String strSubstring = ssid2.substring(1, ssid.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (!Intrinsics.areEqual(strSubstring, "unknown ssid")) {
                    for (ScanResult scanResult : scanResults) {
                        if (Intrinsics.areEqual(strSubstring, scanResult.SSID)) {
                            String str = scanResult.capabilities;
                            Intrinsics.checkNotNull(str);
                            int i10 = 0;
                            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "WPA2", false, 2, (Object) null)) {
                                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "WPA", false, 2, (Object) null)) {
                                    if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "WEP", false, 2, (Object) null)) {
                                        ArrayList arrayList = N5ObrQe.jVotww;
                                        int size = arrayList.size();
                                        while (i10 < size) {
                                            Object obj2 = arrayList.get(i10);
                                            i10++;
                                            Rule rule = (Rule) obj2;
                                            String methodname = rule.getMethodname();
                                            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                                            if (Intrinsics.areEqual(methodname, "wifiSecurity")) {
                                                Ncz6mJ.xAepMXB(rule, ssid + p497q7.SFMiYa.COLON + str);
                                                break;
                                            }
                                        }
                                    } else {
                                        Ncz6mJ.oyaOvpOs(43, null);
                                    }
                                } else {
                                    Ncz6mJ.oyaOvpOs(43, null);
                                }
                            } else {
                                Ncz6mJ.oyaOvpOs(43, null);
                            }
                        }
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            logUtil.error("ScanUtils", "isWiFiSecured" + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
