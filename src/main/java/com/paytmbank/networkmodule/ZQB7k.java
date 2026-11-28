package com.paytmbank.networkmodule;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.networkmodule.model.PBNetworkSSLPin;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.CertificatePinner;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ZQB7k {
    public static LinkedHashMap aXYSYCVY(Context context) {
        String sSLPinningConfig;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (context != null && (sSLPinningConfig = PBNetworkModule.getSSLPinningConfig()) != null && sSLPinningConfig.length() != 0) {
            try {
                List<PBNetworkSSLPin> list = (List) new Gson().fromJson(sSLPinningConfig, new TypeToken<List<? extends PBNetworkSSLPin>>() { // from class: com.paytmbank.networkmodule.utils.PBNetworkSSLPinningUtils$getPinsForCronetEngine$listType$1
                }.getType());
                if (list != null && !list.isEmpty()) {
                    for (PBNetworkSSLPin pBNetworkSSLPin : list) {
                        try {
                            if (pBNetworkSSLPin.isValid()) {
                                String domain = pBNetworkSSLPin.getDomain();
                                Intrinsics.checkNotNullExpressionValue(domain, "getDomain(...)");
                                String strSubstringAfter$default = StringsKt.substringAfter$default(domain, "*.", (String) null, 2, (Object) null);
                                cr.GU39Hcg.MY3jR mY3jR = p090cr.GU39Hcg.Companion;
                                String value = pBNetworkSSLPin.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                String strSubstring = value.substring(7);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                p090cr.GU39Hcg gU39HcgEszJ2B0a = mY3jR.eszJ2B0a(strSubstring);
                                if (gU39HcgEszJ2B0a == null) {
                                    throw new IllegalArgumentException("Invalid pin hash: " + pBNetworkSSLPin.getValue());
                                }
                                if (linkedHashMap.containsKey(strSubstringAfter$default)) {
                                    Set set = (Set) linkedHashMap.get(strSubstringAfter$default);
                                    if (set != null) {
                                        set.add(gU39HcgEszJ2B0a.toByteArray());
                                        linkedHashMap.put(strSubstringAfter$default, set);
                                    }
                                } else {
                                    linkedHashMap.put(strSubstringAfter$default, SetsKt.mutableSetOf(gU39HcgEszJ2B0a.toByteArray()));
                                }
                                pBNetworkSSLPin.getValue();
                            } else {
                                continue;
                            }
                        } catch (Exception e10) {
                            e10.getMessage();
                        }
                    }
                }
            } catch (Exception e11) {
                e11.getMessage();
            }
        }
        return linkedHashMap;
    }

    public static final CertificatePinner eszJ2B0a(Context context) {
        if (context != null) {
            String sSLPinningConfig = PBNetworkModule.getSSLPinningConfig();
            if (!TextUtils.isEmpty(sSLPinningConfig)) {
                try {
                    List<PBNetworkSSLPin> list = (List) new Gson().fromJson(sSLPinningConfig, new TypeToken<List<? extends PBNetworkSSLPin>>() { // from class: com.paytmbank.networkmodule.utils.PBNetworkSSLPinningUtils$buildCertificatePinner$listType$1
                    }.getType());
                    if (list != null && !list.isEmpty()) {
                        CertificatePinner.Builder builder = new CertificatePinner.Builder();
                        for (PBNetworkSSLPin pBNetworkSSLPin : list) {
                            try {
                                if (pBNetworkSSLPin.isValid()) {
                                    String domain = pBNetworkSSLPin.getDomain();
                                    Intrinsics.checkNotNullExpressionValue(domain, "getDomain(...)");
                                    builder.add(domain, pBNetworkSSLPin.getValue());
                                    pBNetworkSSLPin.getDomain();
                                    pBNetworkSSLPin.getValue();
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
}
