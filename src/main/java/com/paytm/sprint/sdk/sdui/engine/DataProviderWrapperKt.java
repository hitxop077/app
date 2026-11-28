package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.delegates.PlatformReactiveJsonStream;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u001a²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u00158\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "config", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindValue", "Landroidx/compose/ui/JQAVH;", "modifier", "Lkotlin/Function0;", "", "content", "DataProviderWrapper", "(Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Landroidx/compose/ui/JQAVH;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/SFMiYa;II)V", "Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "stream", "", "storeAt", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer;", "trace", "countingEmissions", "(Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;Ljava/lang/String;Lcom/paytm/sprint/sdk/debug/DataTraceBuffer;)Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "", "documentEpoch", "", "dpRevMap", "", "isLoading", "hasError", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DataProviderWrapperKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0241  */
    /* JADX WARN: Code duplicated, block: B:102:0x0268  */
    /* JADX WARN: Code duplicated, block: B:106:0x0276  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:122:0x0300  */
    /* JADX WARN: Code duplicated, block: B:124:0x0308 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x030a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0314  */
    /* JADX WARN: Code duplicated, block: B:130:0x031f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0329  */
    /* JADX WARN: Code duplicated, block: B:137:0x0357  */
    /* JADX WARN: Code duplicated, block: B:141:0x0399  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:152:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:154:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:155:0x0406  */
    /* JADX WARN: Code duplicated, block: B:158:0x0422  */
    /* JADX WARN: Code duplicated, block: B:161:0x042b  */
    /* JADX WARN: Code duplicated, block: B:163:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:? A[LOOP:0: B:131:0x0323->B:165:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    /* JADX WARN: Code duplicated, block: B:73:0x016c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x0217  */
    /* JADX WARN: Code duplicated, block: B:94:0x0225  */
    /* JADX WARN: Code duplicated, block: B:96:0x0235  */
    /* JADX WARN: Code duplicated, block: B:98:0x023d  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0174, please report this as an issue */
    public static final void DataProviderWrapper(final ResolvedDataProviderConfig config, final BindsValue bindValue, androidx.compose.ui.JQAVH jqavh, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh3;
        boolean zMTWLV;
        Object objSgXstV;
        BindsValue bindsValue;
        androidx.compose.runtime.QwG7ExJ qwG7ExJAXYSYCVY;
        Long l10;
        long jLongValue;
        boolean zMTWLV2;
        Object objSgXstV2;
        String str;
        boolean zMTWLV3;
        Object objSgXstV3;
        String str2;
        boolean zMTWLV4;
        Object objSgXstV4;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        boolean zMTWLV5;
        Object objSgXstV5;
        androidx.compose.runtime.FjjWA4N fjjWA4N2;
        boolean zMTWLV6;
        Object objSgXstV6;
        SprintLogger sprintLogger;
        SprintLogger.Level level;
        boolean z10;
        JsonElement jsonElement;
        boolean z11;
        DataProviderReactiveStreamController dataProviderReactiveStreamController;
        DataTraceBuffer dataTraceBuffer;
        boolean zMTWLV7;
        Object objSgXstV7;
        Boolean boolValueOf;
        List<DataProviderSourceConfig> sources;
        Iterator<T> it2;
        DataProviderSourceConfig dataProviderSourceConfig;
        boolean z12;
        Boolean bool;
        boolean zANB31q;
        Object dataProviderWrapperKt$DataProviderWrapper$3$1;
        String str3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> content = function2;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(36280079);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(config) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(bindValue) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(content)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            i14 = i12;
            if ((i14 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(36280079, i14, -1, "com.paytm.sprint.sdk.sdui.engine.DataProviderWrapper (DataProviderWrapper.kt:29)");
                }
                sFMiYaMK94T.rJCQt16(-1996598180);
                zMTWLV = sFMiYaMK94T.mTWLV(bindValue);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = bindValue.getRootScope();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bindsValue = (BindsValue) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJAXYSYCVY = androidx.compose.runtime.SvaBAkIt.aXYSYCVY(bindsValue.getDocumentReplaceEpochFlow(), null, sFMiYaMK94T, 0, 1);
                l10 = DataProviderWrapper$lambda$2(androidx.compose.runtime.SvaBAkIt.aXYSYCVY(bindsValue.getDataProviderRevalidationRevisionsFlow(), null, sFMiYaMK94T, 0, 1)).get(config.getStoreAt());
                if (l10 != null) {
                    jLongValue = l10.longValue();
                } else {
                    jLongValue = 0;
                }
                List<DataProviderSourceConfig> sources2 = config.getSources();
                sFMiYaMK94T.rJCQt16(-1996589043);
                zMTWLV2 = sFMiYaMK94T.mTWLV(sources2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = CollectionsKt.joinToString$default(config.getSources(), ";", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.NUIvmoc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DataProviderWrapperKt.DataProviderWrapper$lambda$4$lambda$3((DataProviderSourceConfig) obj);
                        }
                    }, 30, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                str = (String) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                String storeAt = config.getStoreAt();
                String renderMode = config.getRenderMode();
                long jDataProviderWrapper$lambda$1 = DataProviderWrapper$lambda$1(qwG7ExJAXYSYCVY);
                sFMiYaMK94T.rJCQt16(-1996584846);
                zMTWLV3 = sFMiYaMK94T.mTWLV(storeAt) | sFMiYaMK94T.mTWLV(renderMode) | sFMiYaMK94T.mTWLV(str) | sFMiYaMK94T.bsO5Vo(jDataProviderWrapper$lambda$1) | sFMiYaMK94T.bsO5Vo(jLongValue);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = config.getStoreAt() + '|' + config.getRenderMode() + '|' + DataProviderWrapper$lambda$1(qwG7ExJAXYSYCVY) + '|' + jLongValue + '|' + str;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                str2 = (String) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1996573805);
                zMTWLV4 = sFMiYaMK94T.mTWLV(str2);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                    objSgXstV4 = fjjWA4NIvfTYNl;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1996571724);
                zMTWLV5 = sFMiYaMK94T.mTWLV(str2);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zMTWLV5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1996569292);
                zMTWLV6 = sFMiYaMK94T.mTWLV(str2);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (!zMTWLV6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = DataProviderResolutionEngine.INSTANCE.resolveInitialData(config, bindValue, bindsValue);
                    sprintLogger = SprintLogger.INSTANCE;
                    level = SprintLogger.Level.DEBUG;
                    if (sprintLogger.isEnabled(level)) {
                        String storeAt2 = config.getStoreAt();
                        if (objSgXstV6 != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        sprintLogger.log(level, "SprintDP", "initial storeAt=" + storeAt2 + " sources=" + str + " received=" + z10);
                    }
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    i14 = i14;
                    jqavh3 = jqavh3;
                }
                jsonElement = (JsonElement) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                if (jsonElement == null && DataProviderWrapper$lambda$8(fjjWA4N)) {
                    if (DataProviderResolutionEngine.INSTANCE.shouldImmediateSeedRawItems(config, bindsValue)) {
                        SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                        SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
                        if (sprintLogger2.isEnabled(level2)) {
                            sprintLogger2.log(level2, "SprintDP", "seed-merge storeAt=" + config.getStoreAt());
                        }
                        bindsValue.mergeAtPath(config.getStoreAt(), jsonElement);
                    } else {
                        SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
                        SprintLogger.Level level3 = SprintLogger.Level.DEBUG;
                        if (sprintLogger3.isEnabled(level3)) {
                            sprintLogger3.log(level3, "SprintDP", "seed-skip (preserved at storeAt) storeAt=" + config.getStoreAt());
                        }
                    }
                    z11 = false;
                    DataProviderWrapper$lambda$9(fjjWA4N, false);
                } else {
                    z11 = false;
                }
                dataProviderReactiveStreamController = (DataProviderReactiveStreamController) sFMiYaMK94T.gA0EO(LocalDataProviderReactiveStreamControllerKt.getLocalDataProviderReactiveStreamController());
                dataTraceBuffer = (DataTraceBuffer) sFMiYaMK94T.gA0EO(LocalDataTraceBufferKt.getLocalDataTraceBuffer());
                sFMiYaMK94T.rJCQt16(-1996534826);
                zMTWLV7 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(dataTraceBuffer);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zMTWLV7 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    if (dataTraceBuffer != null) {
                        sources = config.getSources();
                        if (!(sources instanceof Collection) && sources.isEmpty()) {
                            z12 = z11;
                            break;
                        }
                        it2 = sources.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z12 = z11;
                                break;
                            }
                            dataProviderSourceConfig = (DataProviderSourceConfig) it2.next();
                            if (DataProviderCache.get$default(bindsValue.getDataProviderCache(), dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), null, null, 48, null) != null) {
                                z12 = true;
                                break;
                            }
                        }
                        boolValueOf = Boolean.valueOf(z12);
                    } else {
                        boolValueOf = null;
                    }
                    sFMiYaMK94T.z3luKc(boolValueOf);
                    objSgXstV7 = boolValueOf;
                }
                bool = (Boolean) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1996488260);
                zANB31q = sFMiYaMK94T.aNB31q(bindsValue) | sFMiYaMK94T.aNB31q(config) | sFMiYaMK94T.mTWLV(fjjWA4N) | sFMiYaMK94T.mTWLV(bool) | sFMiYaMK94T.aNB31q(dataTraceBuffer) | sFMiYaMK94T.mTWLV(str) | sFMiYaMK94T.aNB31q(bindValue) | sFMiYaMK94T.aNB31q(dataProviderReactiveStreamController) | sFMiYaMK94T.mTWLV(fjjWA4N2);
                Object objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (!zANB31q || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    str3 = str2;
                    dataProviderWrapperKt$DataProviderWrapper$3$1 = new DataProviderWrapperKt$DataProviderWrapper$3$1(bindsValue, config, dataTraceBuffer, bindValue, dataProviderReactiveStreamController, fjjWA4N, bool, str, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(dataProviderWrapperKt$DataProviderWrapper$3$1);
                } else {
                    str3 = str2;
                    dataProviderWrapperKt$DataProviderWrapper$3$1 = objSgXstV8;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str3, (Function2) dataProviderWrapperKt$DataProviderWrapper$3$1, sFMiYaMK94T, z11);
                if (DataProviderWrapper$lambda$8(fjjWA4N) || config.getShimmer() == null) {
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh4 = jqavh3;
                    if (DataProviderWrapper$lambda$11(fjjWA4N2)) {
                        sFMiYa2.rJCQt16(-1757750782);
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2.rJCQt16(-1996361968);
                        content = function2;
                        content.invoke(sFMiYa2, Integer.valueOf((i14 >> 9) & 14));
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.rJCQt16(-1996367559);
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh4 = jqavh3;
                    ShimmerEffectKt.ShimmerEffect(config.getShimmer(), jqavh4, bindValue, sFMiYa2, ((i14 >> 3) & 112) | ((i14 << 3) & 896), 0);
                    sFMiYa2.uYRSwDm();
                }
                content = function2;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final androidx.compose.ui.JQAVH jqavh5 = jqavh4;
                final Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3 = content;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.engine.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DataProviderWrapperKt.DataProviderWrapper$lambda$21(config, bindValue, jqavh5, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(content)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        i14 = i12;
        if ((i14 & 1171) == 1170) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(36280079, i14, -1, "com.paytm.sprint.sdk.sdui.engine.DataProviderWrapper (DataProviderWrapper.kt:29)");
            }
            sFMiYaMK94T.rJCQt16(-1996598180);
            zMTWLV = sFMiYaMK94T.mTWLV(bindValue);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV = bindValue.getRootScope();
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = bindValue.getRootScope();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            bindsValue = (BindsValue) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJAXYSYCVY = androidx.compose.runtime.SvaBAkIt.aXYSYCVY(bindsValue.getDocumentReplaceEpochFlow(), null, sFMiYaMK94T, 0, 1);
            l10 = DataProviderWrapper$lambda$2(androidx.compose.runtime.SvaBAkIt.aXYSYCVY(bindsValue.getDataProviderRevalidationRevisionsFlow(), null, sFMiYaMK94T, 0, 1)).get(config.getStoreAt());
            if (l10 != null) {
                jLongValue = l10.longValue();
            } else {
                jLongValue = 0;
            }
            List<DataProviderSourceConfig> sources3 = config.getSources();
            sFMiYaMK94T.rJCQt16(-1996589043);
            zMTWLV2 = sFMiYaMK94T.mTWLV(sources3);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV2 = CollectionsKt.joinToString$default(config.getSources(), ";", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.NUIvmoc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DataProviderWrapperKt.DataProviderWrapper$lambda$4$lambda$3((DataProviderSourceConfig) obj);
                    }
                }, 30, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = CollectionsKt.joinToString$default(config.getSources(), ";", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.NUIvmoc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DataProviderWrapperKt.DataProviderWrapper$lambda$4$lambda$3((DataProviderSourceConfig) obj);
                    }
                }, 30, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            str = (String) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            String storeAt3 = config.getStoreAt();
            String renderMode2 = config.getRenderMode();
            long jDataProviderWrapper$lambda$2 = DataProviderWrapper$lambda$1(qwG7ExJAXYSYCVY);
            sFMiYaMK94T.rJCQt16(-1996584846);
            zMTWLV3 = sFMiYaMK94T.mTWLV(storeAt3) | sFMiYaMK94T.mTWLV(renderMode2) | sFMiYaMK94T.mTWLV(str) | sFMiYaMK94T.bsO5Vo(jDataProviderWrapper$lambda$2) | sFMiYaMK94T.bsO5Vo(jLongValue);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV3) {
                objSgXstV3 = config.getStoreAt() + '|' + config.getRenderMode() + '|' + DataProviderWrapper$lambda$1(qwG7ExJAXYSYCVY) + '|' + jLongValue + '|' + str;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = config.getStoreAt() + '|' + config.getRenderMode() + '|' + DataProviderWrapper$lambda$1(qwG7ExJAXYSYCVY) + '|' + jLongValue + '|' + str;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            str2 = (String) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1996573805);
            zMTWLV4 = sFMiYaMK94T.mTWLV(str2);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV4) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl2);
                objSgXstV4 = fjjWA4NIvfTYNl2;
            } else {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl3);
                objSgXstV4 = fjjWA4NIvfTYNl3;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1996571724);
            zMTWLV5 = sFMiYaMK94T.mTWLV(str2);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV5) {
                objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1996569292);
            zMTWLV6 = sFMiYaMK94T.mTWLV(str2);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zMTWLV6) {
                objSgXstV6 = DataProviderResolutionEngine.INSTANCE.resolveInitialData(config, bindValue, bindsValue);
                sprintLogger = SprintLogger.INSTANCE;
                level = SprintLogger.Level.DEBUG;
                if (sprintLogger.isEnabled(level)) {
                    String storeAt4 = config.getStoreAt();
                    if (objSgXstV6 != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sprintLogger.log(level, "SprintDP", "initial storeAt=" + storeAt4 + " sources=" + str + " received=" + z10);
                }
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = DataProviderResolutionEngine.INSTANCE.resolveInitialData(config, bindValue, bindsValue);
                sprintLogger = SprintLogger.INSTANCE;
                level = SprintLogger.Level.DEBUG;
                if (sprintLogger.isEnabled(level)) {
                    String storeAt5 = config.getStoreAt();
                    if (objSgXstV6 != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sprintLogger.log(level, "SprintDP", "initial storeAt=" + storeAt5 + " sources=" + str + " received=" + z10);
                }
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            jsonElement = (JsonElement) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            if (jsonElement == null) {
                z11 = false;
            } else {
                z11 = false;
            }
            dataProviderReactiveStreamController = (DataProviderReactiveStreamController) sFMiYaMK94T.gA0EO(LocalDataProviderReactiveStreamControllerKt.getLocalDataProviderReactiveStreamController());
            dataTraceBuffer = (DataTraceBuffer) sFMiYaMK94T.gA0EO(LocalDataTraceBufferKt.getLocalDataTraceBuffer());
            sFMiYaMK94T.rJCQt16(-1996534826);
            zMTWLV7 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(dataTraceBuffer);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zMTWLV7) {
                if (dataTraceBuffer != null) {
                    sources = config.getSources();
                    if (!(sources instanceof Collection)) {
                        it2 = sources.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z12 = z11;
                                break;
                            }
                            dataProviderSourceConfig = (DataProviderSourceConfig) it2.next();
                            if (DataProviderCache.get$default(bindsValue.getDataProviderCache(), dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), null, null, 48, null) != null) {
                                z12 = true;
                                break;
                            }
                        }
                    } else {
                        it2 = sources.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z12 = z11;
                                break;
                            }
                            dataProviderSourceConfig = (DataProviderSourceConfig) it2.next();
                            if (DataProviderCache.get$default(bindsValue.getDataProviderCache(), dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), null, null, 48, null) != null) {
                                z12 = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z12);
                } else {
                    boolValueOf = null;
                }
                sFMiYaMK94T.z3luKc(boolValueOf);
                objSgXstV7 = boolValueOf;
            } else {
                if (dataTraceBuffer != null) {
                    sources = config.getSources();
                    if (!(sources instanceof Collection)) {
                        it2 = sources.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z12 = z11;
                                break;
                            }
                            dataProviderSourceConfig = (DataProviderSourceConfig) it2.next();
                            if (DataProviderCache.get$default(bindsValue.getDataProviderCache(), dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), null, null, 48, null) != null) {
                                z12 = true;
                                break;
                            }
                        }
                    } else {
                        it2 = sources.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z12 = z11;
                                break;
                            }
                            dataProviderSourceConfig = (DataProviderSourceConfig) it2.next();
                            if (DataProviderCache.get$default(bindsValue.getDataProviderCache(), dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), null, null, 48, null) != null) {
                                z12 = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z12);
                } else {
                    boolValueOf = null;
                }
                sFMiYaMK94T.z3luKc(boolValueOf);
                objSgXstV7 = boolValueOf;
            }
            bool = (Boolean) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1996488260);
            zANB31q = sFMiYaMK94T.aNB31q(bindsValue) | sFMiYaMK94T.aNB31q(config) | sFMiYaMK94T.mTWLV(fjjWA4N) | sFMiYaMK94T.mTWLV(bool) | sFMiYaMK94T.aNB31q(dataTraceBuffer) | sFMiYaMK94T.mTWLV(str) | sFMiYaMK94T.aNB31q(bindValue) | sFMiYaMK94T.aNB31q(dataProviderReactiveStreamController) | sFMiYaMK94T.mTWLV(fjjWA4N2);
            Object objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                str3 = str2;
                dataProviderWrapperKt$DataProviderWrapper$3$1 = new DataProviderWrapperKt$DataProviderWrapper$3$1(bindsValue, config, dataTraceBuffer, bindValue, dataProviderReactiveStreamController, fjjWA4N, bool, str, fjjWA4N2, null);
                sFMiYaMK94T.z3luKc(dataProviderWrapperKt$DataProviderWrapper$3$1);
            } else {
                str3 = str2;
                dataProviderWrapperKt$DataProviderWrapper$3$1 = new DataProviderWrapperKt$DataProviderWrapper$3$1(bindsValue, config, dataTraceBuffer, bindValue, dataProviderReactiveStreamController, fjjWA4N, bool, str, fjjWA4N2, null);
                sFMiYaMK94T.z3luKc(dataProviderWrapperKt$DataProviderWrapper$3$1);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(str3, (Function2) dataProviderWrapperKt$DataProviderWrapper$3$1, sFMiYaMK94T, z11);
            if (DataProviderWrapper$lambda$8(fjjWA4N)) {
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh3;
                if (DataProviderWrapper$lambda$11(fjjWA4N2)) {
                    sFMiYa2.rJCQt16(-1757750782);
                    sFMiYa2.uYRSwDm();
                    content = function2;
                } else {
                    sFMiYa2.rJCQt16(-1996361968);
                    content = function2;
                    content.invoke(sFMiYa2, Integer.valueOf((i14 >> 9) & 14));
                    sFMiYa2.uYRSwDm();
                }
            } else {
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh3;
                if (DataProviderWrapper$lambda$11(fjjWA4N2)) {
                    sFMiYa2.rJCQt16(-1757750782);
                    sFMiYa2.uYRSwDm();
                    content = function2;
                } else {
                    sFMiYa2.rJCQt16(-1996361968);
                    content = function2;
                    content.invoke(sFMiYa2, Integer.valueOf((i14 >> 9) & 14));
                    sFMiYa2.uYRSwDm();
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(36280079, i14, -1, "com.paytm.sprint.sdk.sdui.engine.DataProviderWrapper (DataProviderWrapper.kt:29)");
            }
            sFMiYaMK94T.rJCQt16(-1996598180);
            zMTWLV = sFMiYaMK94T.mTWLV(bindValue);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV = bindValue.getRootScope();
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = bindValue.getRootScope();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            bindsValue = (BindsValue) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJAXYSYCVY = androidx.compose.runtime.SvaBAkIt.aXYSYCVY(bindsValue.getDocumentReplaceEpochFlow(), null, sFMiYaMK94T, 0, 1);
            l10 = DataProviderWrapper$lambda$2(androidx.compose.runtime.SvaBAkIt.aXYSYCVY(bindsValue.getDataProviderRevalidationRevisionsFlow(), null, sFMiYaMK94T, 0, 1)).get(config.getStoreAt());
            if (l10 != null) {
                jLongValue = l10.longValue();
            } else {
                jLongValue = 0;
            }
            List<DataProviderSourceConfig> sources4 = config.getSources();
            sFMiYaMK94T.rJCQt16(-1996589043);
            zMTWLV2 = sFMiYaMK94T.mTWLV(sources4);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV2 = CollectionsKt.joinToString$default(config.getSources(), ";", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.NUIvmoc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DataProviderWrapperKt.DataProviderWrapper$lambda$4$lambda$3((DataProviderSourceConfig) obj);
                    }
                }, 30, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = CollectionsKt.joinToString$default(config.getSources(), ";", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.NUIvmoc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DataProviderWrapperKt.DataProviderWrapper$lambda$4$lambda$3((DataProviderSourceConfig) obj);
                    }
                }, 30, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            str = (String) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            String storeAt6 = config.getStoreAt();
            String renderMode3 = config.getRenderMode();
            long jDataProviderWrapper$lambda$3 = DataProviderWrapper$lambda$1(qwG7ExJAXYSYCVY);
            sFMiYaMK94T.rJCQt16(-1996584846);
            zMTWLV3 = sFMiYaMK94T.mTWLV(storeAt6) | sFMiYaMK94T.mTWLV(renderMode3) | sFMiYaMK94T.mTWLV(str) | sFMiYaMK94T.bsO5Vo(jDataProviderWrapper$lambda$3) | sFMiYaMK94T.bsO5Vo(jLongValue);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV3) {
                objSgXstV3 = config.getStoreAt() + '|' + config.getRenderMode() + '|' + DataProviderWrapper$lambda$1(qwG7ExJAXYSYCVY) + '|' + jLongValue + '|' + str;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = config.getStoreAt() + '|' + config.getRenderMode() + '|' + DataProviderWrapper$lambda$1(qwG7ExJAXYSYCVY) + '|' + jLongValue + '|' + str;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            str2 = (String) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1996573805);
            zMTWLV4 = sFMiYaMK94T.mTWLV(str2);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV4) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl4);
                objSgXstV4 = fjjWA4NIvfTYNl4;
            } else {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl5);
                objSgXstV4 = fjjWA4NIvfTYNl5;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1996571724);
            zMTWLV5 = sFMiYaMK94T.mTWLV(str2);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV5) {
                objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1996569292);
            zMTWLV6 = sFMiYaMK94T.mTWLV(str2);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zMTWLV6) {
                objSgXstV6 = DataProviderResolutionEngine.INSTANCE.resolveInitialData(config, bindValue, bindsValue);
                sprintLogger = SprintLogger.INSTANCE;
                level = SprintLogger.Level.DEBUG;
                if (sprintLogger.isEnabled(level)) {
                    String storeAt7 = config.getStoreAt();
                    if (objSgXstV6 != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sprintLogger.log(level, "SprintDP", "initial storeAt=" + storeAt7 + " sources=" + str + " received=" + z10);
                }
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = DataProviderResolutionEngine.INSTANCE.resolveInitialData(config, bindValue, bindsValue);
                sprintLogger = SprintLogger.INSTANCE;
                level = SprintLogger.Level.DEBUG;
                if (sprintLogger.isEnabled(level)) {
                    String storeAt8 = config.getStoreAt();
                    if (objSgXstV6 != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sprintLogger.log(level, "SprintDP", "initial storeAt=" + storeAt8 + " sources=" + str + " received=" + z10);
                }
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            jsonElement = (JsonElement) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            if (jsonElement == null) {
                z11 = false;
            } else {
                z11 = false;
            }
            dataProviderReactiveStreamController = (DataProviderReactiveStreamController) sFMiYaMK94T.gA0EO(LocalDataProviderReactiveStreamControllerKt.getLocalDataProviderReactiveStreamController());
            dataTraceBuffer = (DataTraceBuffer) sFMiYaMK94T.gA0EO(LocalDataTraceBufferKt.getLocalDataTraceBuffer());
            sFMiYaMK94T.rJCQt16(-1996534826);
            zMTWLV7 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(dataTraceBuffer);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zMTWLV7) {
                if (dataTraceBuffer != null) {
                    sources = config.getSources();
                    if (!(sources instanceof Collection)) {
                        it2 = sources.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z12 = z11;
                                break;
                            }
                            dataProviderSourceConfig = (DataProviderSourceConfig) it2.next();
                            if (DataProviderCache.get$default(bindsValue.getDataProviderCache(), dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), null, null, 48, null) != null) {
                                z12 = true;
                                break;
                            }
                        }
                    } else {
                        it2 = sources.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z12 = z11;
                                break;
                            }
                            dataProviderSourceConfig = (DataProviderSourceConfig) it2.next();
                            if (DataProviderCache.get$default(bindsValue.getDataProviderCache(), dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), null, null, 48, null) != null) {
                                z12 = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z12);
                } else {
                    boolValueOf = null;
                }
                sFMiYaMK94T.z3luKc(boolValueOf);
                objSgXstV7 = boolValueOf;
            } else {
                if (dataTraceBuffer != null) {
                    sources = config.getSources();
                    if (!(sources instanceof Collection)) {
                        it2 = sources.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z12 = z11;
                                break;
                            }
                            dataProviderSourceConfig = (DataProviderSourceConfig) it2.next();
                            if (DataProviderCache.get$default(bindsValue.getDataProviderCache(), dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), null, null, 48, null) != null) {
                                z12 = true;
                                break;
                            }
                        }
                    } else {
                        it2 = sources.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z12 = z11;
                                break;
                            }
                            dataProviderSourceConfig = (DataProviderSourceConfig) it2.next();
                            if (DataProviderCache.get$default(bindsValue.getDataProviderCache(), dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod(), config.getStoreAt(), dataProviderSourceConfig.getDatasourceType(), null, null, 48, null) != null) {
                                z12 = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z12);
                } else {
                    boolValueOf = null;
                }
                sFMiYaMK94T.z3luKc(boolValueOf);
                objSgXstV7 = boolValueOf;
            }
            bool = (Boolean) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1996488260);
            zANB31q = sFMiYaMK94T.aNB31q(bindsValue) | sFMiYaMK94T.aNB31q(config) | sFMiYaMK94T.mTWLV(fjjWA4N) | sFMiYaMK94T.mTWLV(bool) | sFMiYaMK94T.aNB31q(dataTraceBuffer) | sFMiYaMK94T.mTWLV(str) | sFMiYaMK94T.aNB31q(bindValue) | sFMiYaMK94T.aNB31q(dataProviderReactiveStreamController) | sFMiYaMK94T.mTWLV(fjjWA4N2);
            Object objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                str3 = str2;
                dataProviderWrapperKt$DataProviderWrapper$3$1 = new DataProviderWrapperKt$DataProviderWrapper$3$1(bindsValue, config, dataTraceBuffer, bindValue, dataProviderReactiveStreamController, fjjWA4N, bool, str, fjjWA4N2, null);
                sFMiYaMK94T.z3luKc(dataProviderWrapperKt$DataProviderWrapper$3$1);
            } else {
                str3 = str2;
                dataProviderWrapperKt$DataProviderWrapper$3$1 = new DataProviderWrapperKt$DataProviderWrapper$3$1(bindsValue, config, dataTraceBuffer, bindValue, dataProviderReactiveStreamController, fjjWA4N, bool, str, fjjWA4N2, null);
                sFMiYaMK94T.z3luKc(dataProviderWrapperKt$DataProviderWrapper$3$1);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(str3, (Function2) dataProviderWrapperKt$DataProviderWrapper$3$1, sFMiYaMK94T, z11);
            if (DataProviderWrapper$lambda$8(fjjWA4N)) {
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh3;
                if (DataProviderWrapper$lambda$11(fjjWA4N2)) {
                    sFMiYa2.rJCQt16(-1757750782);
                    sFMiYa2.uYRSwDm();
                    content = function2;
                } else {
                    sFMiYa2.rJCQt16(-1996361968);
                    content = function2;
                    content.invoke(sFMiYa2, Integer.valueOf((i14 >> 9) & 14));
                    sFMiYa2.uYRSwDm();
                }
            } else {
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh3;
                if (DataProviderWrapper$lambda$11(fjjWA4N2)) {
                    sFMiYa2.rJCQt16(-1757750782);
                    sFMiYa2.uYRSwDm();
                    content = function2;
                } else {
                    sFMiYa2.rJCQt16(-1996361968);
                    content = function2;
                    content.invoke(sFMiYa2, Integer.valueOf((i14 >> 9) & 14));
                    sFMiYa2.uYRSwDm();
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final androidx.compose.ui.JQAVH jqavh6 = jqavh4;
            final Function2 function4 = content;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.engine.O5Z56VT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataProviderWrapperKt.DataProviderWrapper$lambda$21(config, bindValue, jqavh6, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long DataProviderWrapper$lambda$1(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).longValue();
    }

    private static final boolean DataProviderWrapper$lambda$11(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DataProviderWrapper$lambda$12(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    private static final Map<String, Long> DataProviderWrapper$lambda$2(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return (Map) qwG7ExJ.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DataProviderWrapper$lambda$21(ResolvedDataProviderConfig resolvedDataProviderConfig, BindsValue bindsValue, androidx.compose.ui.JQAVH jqavh, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        DataProviderWrapper(resolvedDataProviderConfig, bindsValue, jqavh, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence DataProviderWrapper$lambda$4$lambda$3(DataProviderSourceConfig it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getKey() + p497q7.SFMiYa.COLON + it2.getMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DataProviderWrapper$lambda$8(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DataProviderWrapper$lambda$9(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    private static final void DataProviderWrapper$traceDp(Boolean bool, DataTraceBuffer dataTraceBuffer, ResolvedDataProviderConfig resolvedDataProviderConfig, String str, String str2, String str3, Long l10, Boolean bool2, String str4) {
        if (dataTraceBuffer == null) {
            return;
        }
        dataTraceBuffer.trace(new DataTraceBuffer.DataProviderEntry(resolvedDataProviderConfig.getStoreAt(), str, str2, str3, resolvedDataProviderConfig.getRenderMode(), resolvedDataProviderConfig.getPrefetch(), l10, bool2, 0, 0, str4, TimeUtils_androidKt.currentTimeMillis(), 768, null));
    }

    public static /* synthetic */ void DataProviderWrapper$traceDp$default(Boolean bool, DataTraceBuffer dataTraceBuffer, ResolvedDataProviderConfig resolvedDataProviderConfig, String str, String str2, String str3, Long l10, Boolean bool2, String str4, int i10, Object obj) {
        if ((i10 & 64) != 0) {
            l10 = null;
        }
        if ((i10 & 128) != 0) {
            bool2 = bool;
        }
        if ((i10 & 256) != 0) {
            str4 = null;
        }
        DataProviderWrapper$traceDp(bool, dataTraceBuffer, resolvedDataProviderConfig, str, str2, str3, l10, bool2, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlatformReactiveJsonStream countingEmissions(final PlatformReactiveJsonStream platformReactiveJsonStream, final String str, final DataTraceBuffer dataTraceBuffer) {
        return new PlatformReactiveJsonStream() { // from class: com.paytm.sprint.sdk.sdui.engine.JmXmcSi
            @Override // com.paytm.sprint.sdk.delegates.PlatformReactiveJsonStream
            public final kotlinx.coroutines.IDClkQ0 startCollect(kotlinx.coroutines.QLaNltKD qLaNltKD, Function1 function1) {
                return DataProviderWrapperKt.countingEmissions$lambda$23(platformReactiveJsonStream, dataTraceBuffer, str, qLaNltKD, function1);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.coroutines.IDClkQ0 countingEmissions$lambda$23(PlatformReactiveJsonStream platformReactiveJsonStream, final DataTraceBuffer dataTraceBuffer, final String str, kotlinx.coroutines.QLaNltKD scope, final Function1 onEach) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onEach, "onEach");
        return platformReactiveJsonStream.startCollect(scope, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DataProviderWrapperKt.countingEmissions$lambda$23$lambda$22(dataTraceBuffer, str, onEach, (JsonElement) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit countingEmissions$lambda$23$lambda$22(DataTraceBuffer dataTraceBuffer, String str, Function1 function1, JsonElement json) {
        Intrinsics.checkNotNullParameter(json, "json");
        dataTraceBuffer.incrementReactiveEmission(str);
        function1.invoke(json);
        return Unit.INSTANCE;
    }
}
