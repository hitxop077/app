package com.paytm.sprint.sdk.debug;

import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.SprintScreenUiState;
import com.paytm.sprint.sdk.cache.CacheType;
import com.paytm.sprint.sdk.platform.SprintPlatform_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ \u0010\u000e\u001a\u00020\u000f*\u00060\u0010j\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J \u0010\u0014\u001a\u00020\u000f*\u00060\u0010j\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\rH\u0002J'\u0010\u0015\u001a\u00020\u000f*\u00060\u0010j\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0002\u0010\u0017J\f\u0010\u0018\u001a\u00020\u0005*\u00020\u0005H\u0002¨\u0006\u0019"}, d2 = {"Lcom/paytm/sprint/sdk/debug/DebugBundleBuilder;", "", "<init>", "()V", "build", "", "model", "Lcom/paytm/sprint/sdk/SprintModel;", "uiState", "Lcom/paytm/sprint/sdk/SprintScreenUiState;", "buffer", "Lcom/paytm/sprint/sdk/debug/DebugEventBuffer;", OAuthDataProviderImpl.IS_DARK_MODE, "", "appendJsonString", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "key", "value", "appendJsonBool", "appendJsonNullableNumber", "", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Long;)V", "jsonEscape", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugBundleBuilder {
    public static final int $stable = 0;
    public static final DebugBundleBuilder INSTANCE = new DebugBundleBuilder();

    private DebugBundleBuilder() {
    }

    private final void appendJsonBool(StringBuilder sb2, String str, boolean z10) {
        sb2.append("  " + jsonEscape(str) + ": " + z10 + ",");
        sb2.append('\n');
    }

    private final void appendJsonNullableNumber(StringBuilder sb2, String str, Long l10) {
        if (l10 == null) {
            sb2.append("  " + jsonEscape(str) + ": null,");
            sb2.append('\n');
            return;
        }
        sb2.append("  " + jsonEscape(str) + ": " + l10 + ",");
        sb2.append('\n');
    }

    private final void appendJsonString(StringBuilder sb2, String str, String str2) {
        sb2.append("  " + jsonEscape(str) + ": " + jsonEscape(str2) + ",");
        sb2.append('\n');
    }

    private final String jsonEscape(String str) {
        return "\"" + StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "\\", "\\\\", false, 4, (Object) null), "\"", "\\\"", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), "\r", "\\r", false, 4, (Object) null), "\t", "\\t", false, 4, (Object) null) + "\"";
    }

    public final String build(SprintModel model, SprintScreenUiState uiState, DebugEventBuffer buffer, boolean isDarkMode) {
        String strName;
        char c10;
        String str;
        String str2;
        String strName2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        SprintDebugState debugState = uiState.getDebugState();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        char c11 = '\n';
        sb2.append('\n');
        appendJsonString(sb2, "sdkVersion", "2");
        String str3 = "";
        appendJsonString(sb2, "commitSha", "");
        appendJsonString(sb2, PayUtility.PLATFORM, SprintPlatform_androidKt.getSprintPlatform());
        appendJsonBool(sb2, OAuthDataProviderImpl.IS_DARK_MODE, isDarkMode);
        appendJsonString(sb2, "layoutUrl", model.getLayout().getLayoutUrl());
        appendJsonString(sb2, "dataUrl", model.getData().getDataUrl());
        String layoutCacheTag = model.getLayout().getLayoutCacheTag();
        if (layoutCacheTag == null) {
            layoutCacheTag = "";
        }
        appendJsonString(sb2, "layoutCacheTag", layoutCacheTag);
        String dataCacheTag = model.getData().getDataCacheTag();
        if (dataCacheTag == null) {
            dataCacheTag = "";
        }
        appendJsonString(sb2, "dataCacheTag", dataCacheTag);
        CacheType cacheLayoutType = uiState.getCacheLayoutType();
        if (cacheLayoutType == null || (strName = cacheLayoutType.name()) == null) {
            strName = "";
        }
        appendJsonString(sb2, "cacheLayoutType", strName);
        CacheType cacheDataType = uiState.getCacheDataType();
        if (cacheDataType != null && (strName2 = cacheDataType.name()) != null) {
            str3 = strName2;
        }
        appendJsonString(sb2, "cacheDataType", str3);
        appendJsonBool(sb2, "cacheLayoutFailed", uiState.getCacheLayoutFailed());
        appendJsonBool(sb2, "cacheDataFailed", uiState.getCacheDataFailed());
        appendJsonBool(sb2, "networkLayoutFailed", uiState.getNetworkLayoutFailed());
        appendJsonBool(sb2, "networkDataFailed", uiState.getNetworkDataFailed());
        appendJsonBool(sb2, "cacheRenderSkipped", uiState.getCacheRenderSkipped());
        appendJsonBool(sb2, "networkCycleSkipped", uiState.getNetworkCycleSkipped());
        appendJsonString(sb2, "renderCycle", uiState.getRenderCycle().name());
        appendJsonNullableNumber(sb2, "cacheDurationMs", debugState.getCacheDurationMs());
        appendJsonNullableNumber(sb2, "networkDurationMs", debugState.getNetworkDurationMs());
        sb2.append("  \"extras\": {");
        String str4 = "}";
        if (model.getExtras().isEmpty()) {
            sb2.append("}");
        } else {
            sb2.append('\n');
            int i10 = 0;
            for (Object obj : model.getExtras().entrySet()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Map.Entry entry = (Map.Entry) obj;
                String str5 = (String) entry.getKey();
                String str6 = (String) entry.getValue();
                DebugBundleBuilder debugBundleBuilder = INSTANCE;
                sb2.append("    " + debugBundleBuilder.jsonEscape(str5) + ": " + debugBundleBuilder.jsonEscape(str6));
                if (i10 < model.getExtras().size() - 1) {
                    sb2.append(",");
                }
                sb2.append('\n');
                i10 = i11;
            }
            sb2.append("  }");
        }
        sb2.append(",");
        sb2.append('\n');
        List<DebugEvent> listTail = buffer.tail(buffer.getSize());
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listTail) {
            DebugEvent debugEvent = (DebugEvent) obj2;
            if (Intrinsics.areEqual(debugEvent.getLevel(), "WARN") || Intrinsics.areEqual(debugEvent.getLevel(), "ERROR")) {
                arrayList.add(obj2);
            }
        }
        sb2.append("  \"warnings\": [");
        String str7 = "]";
        String str8 = "  ]";
        if (arrayList.isEmpty()) {
            c10 = '\n';
            str = "}";
            str2 = "]";
            sb2.append(str2);
        } else {
            sb2.append('\n');
            Iterator it2 = arrayList.iterator();
            int i12 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DebugEvent debugEvent2 = (DebugEvent) next;
                String str9 = str4;
                long timestampMs = debugEvent2.getTimestampMs();
                DebugBundleBuilder debugBundleBuilder2 = INSTANCE;
                Iterator it3 = it2;
                ArrayList arrayList2 = arrayList;
                String str10 = str7;
                sb2.append("    {\"ts\": " + timestampMs + ", \"level\": " + debugBundleBuilder2.jsonEscape(debugEvent2.getLevel()) + ", \"tag\": " + debugBundleBuilder2.jsonEscape(debugEvent2.getTag()) + ", \"count\": " + debugEvent2.getCount() + ", \"message\": " + debugBundleBuilder2.jsonEscape(debugEvent2.getMessage()) + str9);
                if (i12 < arrayList2.size() - 1) {
                    sb2.append(",");
                }
                sb2.append('\n');
                it2 = it3;
                str4 = str9;
                c11 = '\n';
                i12 = i13;
                arrayList = arrayList2;
                str7 = str10;
            }
            c10 = c11;
            str = str4;
            sb2.append("  ]");
            str2 = str7;
        }
        sb2.append(",");
        sb2.append(c10);
        List<DebugEvent> listTail2 = buffer.tail(20);
        sb2.append("  \"events\": [");
        if (listTail2.isEmpty()) {
            sb2.append(str2);
        } else {
            sb2.append(c10);
            Iterator it4 = listTail2.iterator();
            int i14 = 0;
            while (it4.hasNext()) {
                Object next2 = it4.next();
                int i15 = i14 + 1;
                if (i14 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DebugEvent debugEvent3 = (DebugEvent) next2;
                Iterator it5 = it4;
                long timestampMs2 = debugEvent3.getTimestampMs();
                DebugBundleBuilder debugBundleBuilder3 = INSTANCE;
                List<DebugEvent> list = listTail2;
                String str11 = str8;
                sb2.append("    {\"ts\": " + timestampMs2 + ", \"level\": " + debugBundleBuilder3.jsonEscape(debugEvent3.getLevel()) + ", \"tag\": " + debugBundleBuilder3.jsonEscape(debugEvent3.getTag()) + ", \"count\": " + debugEvent3.getCount() + ", \"message\": " + debugBundleBuilder3.jsonEscape(debugEvent3.getMessage()) + str);
                if (i14 < list.size() - 1) {
                    sb2.append(",");
                }
                sb2.append('\n');
                it4 = it5;
                listTail2 = list;
                i14 = i15;
                str8 = str11;
            }
            c10 = '\n';
            sb2.append(str8);
        }
        sb2.append(c10);
        sb2.append(str);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
