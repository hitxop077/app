package com.paytm.network.utils;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000fH\u0007J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0007J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u0016\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005J\u0016\u0010\u001c\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0002J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\b\u0010\u001f\u001a\u00020\u0015H\u0002J\u0006\u0010 \u001a\u00020\u001aJ\r\u0010!\u001a\u00020\tH\u0000¢\u0006\u0002\b\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006#"}, d2 = {"Lcom/paytm/network/utils/BrotliUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "brotliEnabledApis", "", "minCoresReqForBrotli", "", "getMinCoresReqForBrotli", "()I", "minCoresReqForBrotli$delegate", "Lkotlin/Lazy;", "convertReader", "Ljava/io/Reader;", "jsonBytes", "", "convertString", "reader", "createBrotliEnabledApiList", "", "apiString", "getBrotliEnabledApisAsList", "getBrotliEnabledApisAsList$networkmodule_release", "isBrotliEnabledForApi", "", "api", "setBrotliEnabledApiList", "apiList", "getBrotliEnabledApiList", "clearBrotliEnabledApiList", "isBrotliEnabledForClient", "getCurrentProcessorCores", "getCurrentProcessorCores$networkmodule_release", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrotliUtils {
    private static final String TAG = "BrotliUtils";
    public static final BrotliUtils INSTANCE = new BrotliUtils();
    private static final List<String> brotliEnabledApis = new ArrayList();

    /* JADX INFO: renamed from: minCoresReqForBrotli$delegate, reason: from kotlin metadata */
    private static final Lazy minCoresReqForBrotli = LazyKt.lazy(new Function0() { // from class: com.paytm.network.utils.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(BrotliUtils.minCoresReqForBrotli_delegate$lambda$0());
        }
    });

    private BrotliUtils() {
    }

    private final void clearBrotliEnabledApiList() {
        brotliEnabledApis.clear();
    }

    @JvmStatic
    public static final Reader convertReader(byte[] jsonBytes) {
        Intrinsics.checkNotNullParameter(jsonBytes, "jsonBytes");
        try {
            return new InputStreamReader(new Bt.AAnYcst(new ByteArrayInputStream(jsonBytes)));
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @JvmStatic
    public static final String convertString(Reader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(reader);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append("\n");
            }
            reader.close();
            bufferedReader.close();
        } catch (IOException e10) {
            e10.getMessage();
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final void createBrotliEnabledApiList(String apiString) {
        BrotliUtils brotliUtils = INSTANCE;
        brotliUtils.clearBrotliEnabledApiList();
        if (apiString == null || StringsKt.isBlank(apiString)) {
            return;
        }
        brotliUtils.setBrotliEnabledApiList(brotliUtils.getBrotliEnabledApisAsList$networkmodule_release(apiString));
    }

    private final int getMinCoresReqForBrotli() {
        return ((Number) minCoresReqForBrotli.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int minCoresReqForBrotli_delegate$lambda$0() {
        return NetworkModule.getProvider().getMinCoresReqForBrotli();
    }

    private final void setBrotliEnabledApiList(List<String> apiList) {
        Objects.toString(apiList);
        brotliEnabledApis.addAll(apiList);
    }

    public final List<String> getBrotliEnabledApiList() {
        return brotliEnabledApis;
    }

    public final List<String> getBrotliEnabledApisAsList$networkmodule_release(String apiString) {
        Intrinsics.checkNotNullParameter(apiString, "apiString");
        try {
            if (StringsKt.isBlank(apiString)) {
                return new ArrayList();
            }
            Object objFromJson = new Gson().fromJson(apiString, (Class<Object>) String[].class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return ArraysKt.toMutableList((Object[]) objFromJson);
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public final int getCurrentProcessorCores$networkmodule_release() {
        return Runtime.getRuntime().availableProcessors();
    }

    public final boolean isBrotliEnabledForApi(String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        return getBrotliEnabledApiList().contains(api);
    }

    public final boolean isBrotliEnabledForClient() {
        int currentProcessorCores$networkmodule_release = getCurrentProcessorCores$networkmodule_release();
        if (NetworkModule.getProvider() == null || currentProcessorCores$networkmodule_release < getMinCoresReqForBrotli()) {
            return false;
        }
        NetworkModule.getProvider().getMinCoresReqForBrotli();
        return true;
    }
}
