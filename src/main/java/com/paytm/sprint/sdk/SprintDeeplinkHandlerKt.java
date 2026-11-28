package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.platform.PlatformContext;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.LayoutConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001\u001a\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0001\u001a&\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"SPRINT_SCREEN_KEY", "", "urlDecode", "value", "urlDecodeBase64", "parseDeeplink", "Lcom/paytm/sprint/sdk/DeeplinkParseResult;", "deeplinkUrl", "handleDeeplink", "", "context", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "handleDeeplinkWithError", "Lkotlin/Pair;", "presentModel", "", "model", "Lcom/paytm/sprint/sdk/SprintModel;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintDeeplinkHandlerKt {
    public static final String SPRINT_SCREEN_KEY = "screen";

    public static final boolean handleDeeplink(PlatformContext context, String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        return handleDeeplinkWithError(context, deeplinkUrl).getFirst().booleanValue();
    }

    public static final Pair<Boolean, String> handleDeeplinkWithError(PlatformContext context, String deeplinkUrl) {
        Pair<Boolean, String> pair;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        try {
            DeeplinkParseResult deeplink = parseDeeplink(deeplinkUrl);
            if (!(deeplink instanceof DeeplinkParseResult.Success)) {
                if (deeplink instanceof DeeplinkParseResult.Error) {
                    return new Pair<>(Boolean.FALSE, ((DeeplinkParseResult.Error) deeplink).getMessage());
                }
                throw new NoWhenBranchMatchedException();
            }
            try {
                presentModel(context, ((DeeplinkParseResult.Success) deeplink).getModel());
                return new Pair<>(Boolean.TRUE, null);
            } catch (Exception e10) {
                String message = e10.getMessage();
                if (message == null) {
                    message = "Failed to launch screen";
                }
                pair = new Pair<>(Boolean.FALSE, message);
                return pair;
            }
        } catch (Throwable th2) {
            Boolean bool = Boolean.FALSE;
            String message2 = th2.getMessage();
            if (message2 == null) {
                message2 = th2.toString();
            }
            pair = new Pair<>(bool, message2);
            return pair;
        }
    }

    public static final DeeplinkParseResult parseDeeplink(String deeplinkUrl) {
        String ut2;
        DataConfig dataConfig;
        String lowerCase;
        String lowerCase2;
        String string;
        String string2;
        String string3;
        String strUrlDecodeBase64;
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        try {
            String strSubstringAfter = StringsKt.substringAfter(deeplinkUrl, "?", "");
            if (strSubstringAfter.length() == 0) {
                return new DeeplinkParseResult.Error("No query parameters found in deeplink");
            }
            List listSplit$default = StringsKt.split$default((CharSequence) strSubstringAfter, new String[]{"&"}, false, 0, 6, (Object) null);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10)), 16));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) it2.next(), new String[]{p497q7.SFMiYa.EQUAL_TO}, false, 2, 2, (Object) null);
                String str = (String) listSplit$default2.get(0);
                if (listSplit$default2.size() > 1) {
                    strUrlDecodeBase64 = Intrinsics.areEqual(str, "data") ? urlDecodeBase64((String) listSplit$default2.get(1)) : urlDecode((String) listSplit$default2.get(1));
                } else {
                    strUrlDecodeBase64 = "";
                }
                Pair pair = TuplesKt.to(str, strUrlDecodeBase64);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            String str2 = (String) linkedHashMap.get("data");
            if (str2 == null) {
                return new DeeplinkParseResult.Error("Missing 'data' query parameter in deeplink");
            }
            int length = str2.length() % 4;
            if (length != 0) {
                str2 = str2 + StringsKt.repeat(p497q7.SFMiYa.EQUAL_TO, 4 - length);
            }
            byte[] bArrDecodeBase64 = SprintDeeplinkHandler_androidKt.decodeBase64(str2);
            if (bArrDecodeBase64 == null) {
                return new DeeplinkParseResult.Error("Failed to decode base64 data");
            }
            String strDecodeToString = StringsKt.decodeToString(bArrDecodeBase64);
            String str3 = null;
            Db.AAnYcst aAnYcstAXYSYCVY = Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.O5Z56VT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SprintDeeplinkHandlerKt.parseDeeplink$lambda$3((Db.N1vNRFSd) obj);
                }
            }, 1, null);
            aAnYcstAXYSYCVY.eszJ2B0a();
            DeeplinkPayload deeplinkPayload = (DeeplinkPayload) aAnYcstAXYSYCVY.zDWsfFRp(DeeplinkPayload.INSTANCE.serializer(), strDecodeToString);
            Object objResolveUrlFromDirectOrTag = GtmUrlResolverKt.resolveUrlFromDirectOrTag(deeplinkPayload.getL().getU(), deeplinkPayload.getL().getUt(), "layout");
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objResolveUrlFromDirectOrTag);
            if (thM432exceptionOrNullimpl != null) {
                return new DeeplinkParseResult.Error("Failed to resolve layout URL: " + thM432exceptionOrNullimpl.getMessage());
            }
            String str4 = (String) objResolveUrlFromDirectOrTag;
            if (deeplinkPayload.getD() == null) {
                dataConfig = new DataConfig("", null, null, null, MapsKt.emptyMap(), null, 34, null);
            } else {
                String u10 = deeplinkPayload.getD().getU();
                if ((u10 == null || StringsKt.isBlank(u10)) && ((ut2 = deeplinkPayload.getD().getUt()) == null || StringsKt.isBlank(ut2))) {
                    dataConfig = new DataConfig("", null, deeplinkPayload.getD().getT(), deeplinkPayload.getD().getC(), deeplinkPayload.getD().getM(), null, 34, null);
                } else {
                    Object objResolveUrlFromDirectOrTag2 = GtmUrlResolverKt.resolveUrlFromDirectOrTag(deeplinkPayload.getD().getU(), deeplinkPayload.getD().getUt(), "data");
                    Throwable thM432exceptionOrNullimpl2 = Result.m432exceptionOrNullimpl(objResolveUrlFromDirectOrTag2);
                    if (thM432exceptionOrNullimpl2 != null) {
                        return new DeeplinkParseResult.Error("Failed to resolve data URL: " + thM432exceptionOrNullimpl2.getMessage());
                    }
                    dataConfig = new DataConfig((String) objResolveUrlFromDirectOrTag2, null, deeplinkPayload.getD().getT(), deeplinkPayload.getD().getC(), deeplinkPayload.getD().getM(), null, 34, null);
                }
            }
            DataConfig dataConfig2 = dataConfig;
            LayoutConfig layoutConfig = new LayoutConfig(str4, (String) null, deeplinkPayload.getL().getT(), deeplinkPayload.getL().getC(), deeplinkPayload.getL().getM(), 2, (DefaultConstructorMarker) null);
            String str5 = (String) linkedHashMap.get("mode");
            if (str5 == null || (string3 = StringsKt.trim((CharSequence) str5).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            String str6 = (Intrinsics.areEqual(lowerCase, "bs") || Intrinsics.areEqual(lowerCase, "popup")) ? lowerCase : null;
            String str7 = (String) linkedHashMap.get("presentation");
            if (str7 == null || (string2 = StringsKt.trim((CharSequence) str7).toString()) == null) {
                lowerCase2 = null;
            } else {
                lowerCase2 = string2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            }
            String str8 = (Intrinsics.areEqual(lowerCase2, "push") || Intrinsics.areEqual(lowerCase2, "present")) ? lowerCase2 : null;
            RefreshPolicy refreshPolicyFromString = RefreshPolicy.INSTANCE.fromString((String) linkedHashMap.get("refPolicy"));
            String str9 = (String) linkedHashMap.get("screen");
            if (str9 != null && (string = StringsKt.trim((CharSequence) str9).toString()) != null && string.length() > 0) {
                str3 = string;
            }
            return new DeeplinkParseResult.Success(new SprintModel(layoutConfig, dataConfig2, deeplinkPayload.getT(), (str3 == null || deeplinkPayload.getP().containsKey("screen")) ? deeplinkPayload.getP() : MapsKt.plus(deeplinkPayload.getP(), TuplesKt.to("screen", str3)), null, null, str6, str8, refreshPolicyFromString, 48, null));
        } catch (Exception e10) {
            return new DeeplinkParseResult.Error("Failed to parse deeplink: " + e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseDeeplink$lambda$3(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    public static final void presentModel(PlatformContext context, SprintModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        String mode = model.getMode();
        if (Intrinsics.areEqual(mode, "bs")) {
            SprintDeeplinkHandler_androidKt.launchSprintBottomSheet(context, model);
        } else if (Intrinsics.areEqual(mode, "popup")) {
            SprintDeeplinkHandler_androidKt.launchSprintDialog(context, model);
        } else {
            SprintDeeplinkHandler_androidKt.launchSprintScreen(context, model);
        }
    }

    private static final String urlDecode(String str) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '%') {
                int i11 = i10 + 2;
                if (i11 < str.length()) {
                    String strSubstring = str.substring(i10 + 1, i10 + 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Integer intOrNull = StringsKt.toIntOrNull(strSubstring, 16);
                    if (intOrNull != null) {
                        sb2.append((char) intOrNull.intValue());
                        i10 = i11;
                    } else {
                        sb2.append(cCharAt);
                    }
                } else {
                    sb2.append(cCharAt);
                }
            } else if (cCharAt != '+') {
                sb2.append(cCharAt);
            } else {
                sb2.append(' ');
            }
            i10++;
        }
        return sb2.toString();
    }

    private static final String urlDecodeBase64(String str) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '%') {
                int i11 = i10 + 2;
                if (i11 < str.length()) {
                    String strSubstring = str.substring(i10 + 1, i10 + 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Integer intOrNull = StringsKt.toIntOrNull(strSubstring, 16);
                    if (intOrNull != null) {
                        sb2.append((char) intOrNull.intValue());
                        i10 = i11;
                    } else {
                        sb2.append(cCharAt);
                    }
                } else {
                    sb2.append(cCharAt);
                }
            } else {
                sb2.append(cCharAt);
            }
            i10++;
        }
        return sb2.toString();
    }
}
