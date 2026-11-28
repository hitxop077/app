package com.paytm.contactsSdk.utils;

import androidx.work.XR9Xco;
import com.google.gson.Gson;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.contactsSdk.models.EnrichmentData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/paytm/contactsSdk/utils/EnrichmentUtil;", "", "<init>", "()V", "Lcom/paytm/contactsSdk/models/EnrichmentData;", "enrichmentData", "", "featureKey", "Lorg/json/JSONObject;", "featureJson", "", "prepareEnrichmentData", "(Lcom/paytm/contactsSdk/models/EnrichmentData;Ljava/lang/String;Lorg/json/JSONObject;)V", "Lcom/google/gson/Gson;", "getGsonObject", "()Lcom/google/gson/Gson;", "Lkotlinx/coroutines/SFMiYa;", "Landroidx/work/XR9Xco$MY3jR;", "result", "resumeIfActive", "(Lkotlinx/coroutines/SFMiYa;Landroidx/work/XR9Xco$MY3jR;)V", "gson", "Lcom/google/gson/Gson;", "getGson", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EnrichmentUtil {
    public static final EnrichmentUtil INSTANCE = new EnrichmentUtil();
    private static final Gson gson = new Gson();

    private EnrichmentUtil() {
    }

    public final Gson getGson() {
        return gson;
    }

    public final Gson getGsonObject() {
        return gson;
    }

    public final void resumeIfActive(SFMiYa sFMiYa, XR9Xco.MY3jR result) {
        Intrinsics.checkNotNullParameter(sFMiYa, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        if (sFMiYa.isActive()) {
            sFMiYa.resumeWith(Result.m429constructorimpl(result));
        }
    }

    public final void prepareEnrichmentData(EnrichmentData enrichmentData, String featureKey, JSONObject featureJson) {
        Intrinsics.checkNotNullParameter(enrichmentData, "enrichmentData");
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        Intrinsics.checkNotNullParameter(featureJson, "featureJson");
        long j10 = Long.parseLong(featureJson.get("value").toString());
        switch (featureKey.hashCode()) {
            case 1568194883:
                if (featureKey.equals(fsCaRAQgJwKsm.Cga)) {
                    enrichmentData.setEnrichmentBitCodeCol_0(j10);
                    break;
                }
                break;
            case 1568194884:
                if (featureKey.equals("flagBitMask1")) {
                    enrichmentData.setEnrichmentBitCodeCol_1(j10);
                    break;
                }
                break;
            case 1568194885:
                if (featureKey.equals("flagBitMask2")) {
                    enrichmentData.setEnrichmentBitCodeCol_2(j10);
                    break;
                }
                break;
            case 1568194886:
                if (featureKey.equals("flagBitMask3")) {
                    enrichmentData.setEnrichmentBitCodeCol_3(j10);
                    break;
                }
                break;
        }
    }
}
