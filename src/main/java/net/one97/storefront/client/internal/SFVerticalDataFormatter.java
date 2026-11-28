package net.one97.storefront.client.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/client/internal/SFVerticalDataFormatter;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFVerticalDataFormatter {
    public static final int $stable = 0;
    private static final String KEY_UDATA = "udata";
    private static final String KEY_VISIBILITY = "vkeys";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = SFVerticalDataFormatter.class.getSimpleName();
    private static final Lazy<ISFVerticalCacheDataManager> sfVerticalCacheManager$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.client.internal.AliKj1I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFVerticalDataFormatter.sfVerticalCacheManager_delegate$lambda$0();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J(\u0010\u0016\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\u0017\u001a\u0012\u0012\u0002\b\u0003\u0018\u00010\u0018j\b\u0012\u0002\b\u0003\u0018\u0001`\u0019H\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fJ,\u0010 \u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u00052\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0#J\u000e\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u0005R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lnet/one97/storefront/client/internal/SFVerticalDataFormatter$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "sfVerticalCacheManager", "Lnet/one97/storefront/client/internal/ISFVerticalCacheDataManager;", "getSfVerticalCacheManager", "()Lnet/one97/storefront/client/internal/ISFVerticalCacheDataManager;", "sfVerticalCacheManager$delegate", "Lkotlin/Lazy;", "KEY_UDATA", "KEY_VISIBILITY", "checkVisibility", "", "properties", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "computeSubArrayResult", "validation", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "formatData", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "formatField", "value", "FieldSetter", "Lkotlin/Function1;", "logMsg", "msg", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean computeSubArrayResult(ISFVerticalCacheDataManager sfVerticalCacheManager, ArrayList<?> validation) {
            if (validation == null || validation.size() == 0) {
                return true;
            }
            int size = validation.size();
            boolean z10 = true;
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = validation.get(i10);
                String strSubstring = null;
                String str = obj instanceof String ? (String) obj : null;
                if (!TextUtils.isEmpty(str)) {
                    boolean z11 = str != null && str.charAt(0) == '!';
                    if (!z11) {
                        strSubstring = str;
                    } else if (str != null) {
                        strSubstring = str.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        SFUtils sFUtils = SFUtils.INSTANCE;
                        Intrinsics.checkNotNull(strSubstring);
                        boolean object = sFUtils.parseObject(sfVerticalCacheManager.getVerticalData(strSubstring));
                        if (z11) {
                            object = !object;
                        }
                        z10 = z10 && object;
                    }
                }
                if (!z10) {
                    break;
                }
            }
            return z10;
        }

        private final ISFVerticalCacheDataManager getSfVerticalCacheManager() {
            return (ISFVerticalCacheDataManager) SFVerticalDataFormatter.sfVerticalCacheManager$delegate.getValue();
        }

        public final boolean checkVisibility(SFJsonObject properties) {
            if (properties != null && !properties.isEmpty() && properties.get(SFVerticalDataFormatter.KEY_VISIBILITY) != null) {
                Object obj = properties.get(SFVerticalDataFormatter.KEY_VISIBILITY);
                if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() == 0) {
                        return true;
                    }
                    int size = ((Collection) obj).size();
                    boolean z10 = false;
                    for (int i10 = 0; i10 < size; i10++) {
                        Object obj2 = arrayList.get(i10);
                        z10 = z10 || computeSubArrayResult(getSfVerticalCacheManager(), obj2 instanceof ArrayList ? (ArrayList) obj2 : null);
                    }
                    return z10;
                }
            }
            return true;
        }

        public final void formatData(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            SFJsonObject propertiesMap = view.getPropertiesMap();
            if (propertiesMap == null || !SFUtils.INSTANCE.parseObject(propertiesMap.get(SFVerticalDataFormatter.KEY_UDATA))) {
                return;
            }
            boolean z10 = formatField(getSfVerticalCacheManager(), view.getTitle(), new SFVerticalDataFormatter$Companion$formatData$1(view)) && formatField(getSfVerticalCacheManager(), view.getSubtitle(), new SFVerticalDataFormatter$Companion$formatData$2(view));
            if (formatField(getSfVerticalCacheManager(), view.getImageUrl(), new SFVerticalDataFormatter$Companion$formatData$3(view)) && z10) {
                propertiesMap.put(SFVerticalDataFormatter.KEY_UDATA, Boolean.FALSE);
            }
        }

        public final boolean formatField(ISFVerticalCacheDataManager sfVerticalCacheManager, String value, Function1<? super String, Unit> FieldSetter) {
            Intrinsics.checkNotNullParameter(sfVerticalCacheManager, "sfVerticalCacheManager");
            Intrinsics.checkNotNullParameter(FieldSetter, "FieldSetter");
            if (value == null || value.length() == 0) {
                return true;
            }
            Intrinsics.checkNotNull(value);
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) value, "${", 0, false, 6, (Object) null);
            String strReplace$default = value;
            boolean z10 = true;
            while (iIndexOf$default != -1) {
                int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) value, "}", iIndexOf$default, false, 4, (Object) null);
                if (iIndexOf$default2 != -1) {
                    String strSubstring = value.substring(iIndexOf$default + 2, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    List listSplit$default = StringsKt.split$default((CharSequence) strSubstring, new String[]{","}, false, 0, 6, (Object) null);
                    Object verticalData = sfVerticalCacheManager.getVerticalData(StringsKt.trim((CharSequence) listSplit$default.get(0)).toString());
                    if (verticalData != null) {
                        int i10 = iIndexOf$default2 + 1;
                        String strSubstring2 = value.substring(iIndexOf$default, i10);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        logMsg("Replacing " + strSubstring2 + " with " + verticalData);
                        String strSubstring3 = value.substring(iIndexOf$default, i10);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        strReplace$default = StringsKt.replace$default(strReplace$default, strSubstring3, verticalData.toString(), false, 4, (Object) null);
                    } else if (listSplit$default.size() > 1) {
                        int i11 = iIndexOf$default2 + 1;
                        String strSubstring4 = value.substring(iIndexOf$default, i11);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        strReplace$default = StringsKt.replace$default(strReplace$default, strSubstring4, StringsKt.trim((CharSequence) listSplit$default.get(1)).toString(), false, 4, (Object) null);
                        String strSubstring5 = value.substring(iIndexOf$default, i11);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                        logMsg("Replacing " + strSubstring5 + " with default value " + StringsKt.trim((CharSequence) listSplit$default.get(1)).toString());
                    } else {
                        String strSubstring6 = value.substring(iIndexOf$default, iIndexOf$default2 + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                        logMsg("could not replace " + strSubstring6);
                        z10 = false;
                    }
                }
                iIndexOf$default = StringsKt.indexOf$default((CharSequence) value, "${", iIndexOf$default2 + 1, false, 4, (Object) null);
            }
            FieldSetter.invoke(strReplace$default);
            return z10;
        }

        public final String getTAG() {
            return SFVerticalDataFormatter.TAG;
        }

        public final void logMsg(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtils.d(getTAG(), msg);
        }

        private Companion() {
        }

        public final void formatData(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            SFJsonObject customProperties = item.getCustomProperties();
            if (customProperties == null || !SFUtils.INSTANCE.parseObject(customProperties.get(SFVerticalDataFormatter.KEY_UDATA))) {
                return;
            }
            boolean z10 = false;
            boolean z11 = formatField(getSfVerticalCacheManager(), item.getItemSubtitle(), new SFVerticalDataFormatter$Companion$formatData$5(item)) && formatField(getSfVerticalCacheManager(), item.getmTitle(), new SFVerticalDataFormatter$Companion$formatData$4(item));
            if (formatField(getSfVerticalCacheManager(), item.getmName(), new SFVerticalDataFormatter$Companion$formatData$6(item)) && z11) {
                z10 = true;
            }
            if (formatField(getSfVerticalCacheManager(), item.getmImageUrl(), new SFVerticalDataFormatter$Companion$formatData$7(item)) && z10) {
                customProperties.put(SFVerticalDataFormatter.KEY_UDATA, Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ISFVerticalCacheDataManager sfVerticalCacheManager_delegate$lambda$0() {
        return SFArtifact.getInstance().getSfVerticalCacheManager();
    }
}
