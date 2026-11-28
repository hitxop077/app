package com.paytm.network.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.NetworkModuleProvider;
import com.paytm.network.model.CJRSSLPin;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.CertificatePinner;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010#\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\"\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0015\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/paytm/network/utils/SSLPinningUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "buildCertificatePinner", "Lokhttp3/CertificatePinner;", "context", "Landroid/content/Context;", "getPinsForCronetEngine", "", "", "", "byteArrayToHex", "byteArray", "byteArrayToHex$networkmodule_release", "validateSHA256", "", "hashStr", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SSLPinningUtils {
    public static final SSLPinningUtils INSTANCE = new SSLPinningUtils();
    public static final String TAG = "SSLPinningUtils";

    private SSLPinningUtils() {
    }

    @JvmStatic
    public static final CertificatePinner buildCertificatePinner(Context context) {
        if (context != null) {
            String sSLPinningConfig = NetworkModule.getSSLPinningConfig();
            if (!TextUtils.isEmpty(sSLPinningConfig)) {
                try {
                    List<CJRSSLPin> list = (List) new Gson().fromJson(sSLPinningConfig, new TypeToken<List<? extends CJRSSLPin>>() { // from class: com.paytm.network.utils.SSLPinningUtils$buildCertificatePinner$listType$1
                    }.getType());
                    if (list != null && !list.isEmpty()) {
                        CertificatePinner.Builder builder = new CertificatePinner.Builder();
                        for (CJRSSLPin cJRSSLPin : list) {
                            try {
                                if (cJRSSLPin.isValid()) {
                                    String domain = cJRSSLPin.getDomain();
                                    Intrinsics.checkNotNullExpressionValue(domain, "getDomain(...)");
                                    builder.add(domain, cJRSSLPin.getValue());
                                    cJRSSLPin.getDomain();
                                    cJRSSLPin.getValue();
                                } else {
                                    cJRSSLPin.toString();
                                }
                            } catch (Exception e10) {
                                e10.getMessage();
                            }
                        }
                        return builder.build();
                    }
                } catch (Exception e11) {
                    e11.getMessage();
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence byteArrayToHex$lambda$1(byte b10) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void validateSHA256(String hashStr) {
        if (hashStr.length() != 64 || !new Regex("[0-9a-fA-F]+").matches(hashStr)) {
            throw new IllegalArgumentException("Invalid SHA256 hash format.");
        }
    }

    public final String byteArrayToHex$networkmodule_release(byte[] byteArray) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        return ArraysKt.joinToString$default(byteArray, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.paytm.network.utils.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SSLPinningUtils.byteArrayToHex$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final Map<String, Set<byte[]>> getPinsForCronetEngine(Context context) {
        String sSLPinningConfig;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (context != null && (sSLPinningConfig = NetworkModule.getSSLPinningConfig()) != null && sSLPinningConfig.length() != 0) {
            try {
                List<CJRSSLPin> list = (List) new Gson().fromJson(sSLPinningConfig, new TypeToken<List<? extends CJRSSLPin>>() { // from class: com.paytm.network.utils.SSLPinningUtils$getPinsForCronetEngine$listType$1
                }.getType());
                if (list != null && !list.isEmpty()) {
                    for (CJRSSLPin cJRSSLPin : list) {
                        try {
                            if (cJRSSLPin.isValid()) {
                                String value = cJRSSLPin.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                String strSubstring = value.substring(7);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                byte[] bArrDecode = Base64.decode(strSubstring, 0);
                                Intrinsics.checkNotNull(bArrDecode);
                                validateSHA256(byteArrayToHex$networkmodule_release(bArrDecode));
                                String domain = cJRSSLPin.getDomain();
                                Intrinsics.checkNotNullExpressionValue(domain, "getDomain(...)");
                                String strSubstringAfter$default = StringsKt.substringAfter$default(domain, "*.", (String) null, 2, (Object) null);
                                if (linkedHashMap.containsKey(strSubstringAfter$default)) {
                                    Set set = (Set) linkedHashMap.get(strSubstringAfter$default);
                                    if (set != null) {
                                        set.add(bArrDecode);
                                        linkedHashMap.put(strSubstringAfter$default, set);
                                    }
                                } else {
                                    linkedHashMap.put(strSubstringAfter$default, SetsKt.mutableSetOf(bArrDecode));
                                }
                                cJRSSLPin.getValue();
                                Unit unit = Unit.INSTANCE;
                            } else {
                                cJRSSLPin.toString();
                                NetworkModuleProvider provider = NetworkModule.getProvider();
                                if (provider != null) {
                                    NetworkModuleProvider.DefaultImpls.logHawkEyeEvent$default(provider, "SSL_Pinning_Error", null, null, cJRSSLPin.getDomain(), cJRSSLPin.getValue(), null, null, null, null, "Pin is Invalid", null, null, 3558, null);
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            }
                        } catch (Exception e10) {
                            e10.getMessage();
                            NetworkModuleProvider provider2 = NetworkModule.getProvider();
                            if (provider2 != null) {
                                NetworkModuleProvider.DefaultImpls.logHawkEyeEvent$default(provider2, "SSL_Pinning_Error", null, null, cJRSSLPin.getDomain(), cJRSSLPin.getValue(), null, null, null, null, e10.getMessage(), null, null, 3558, null);
                                Unit unit3 = Unit.INSTANCE;
                            }
                        }
                    }
                }
            } catch (Exception e11) {
                e11.getMessage();
                NetworkModuleProvider provider3 = NetworkModule.getProvider();
                if (provider3 != null) {
                    NetworkModuleProvider.DefaultImpls.logHawkEyeEvent$default(provider3, "SSL_Pinning_Error", null, null, "Gson Conversion Failed", null, null, null, null, null, e11.getMessage(), null, null, 3574, null);
                }
            }
        }
        return linkedHashMap;
    }
}
