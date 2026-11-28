package com.paytm.android.chat.connectivity;

import V2.ChatChannelData;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.utils.AppUtilKt;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class EMQXMessageClassifierKt {
    public static final F2.MY3jR eszJ2B0a(p702x3.RFQ3AA8 rfq3aa8) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.paytm.android.chat.connectivity.EMQXMessageClassifierKt$toSocketEvent$mapTypeForGson$1
        }.getType();
        String str = (String) CollectionsKt.lastOrNull(StringsKt.split$default((CharSequence) rfq3aa8.aXYSYCVY(), new String[]{"/"}, false, 0, 6, (Object) null));
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 949444906) {
                if (iHashCode != 2023630815) {
                    if (iHashCode == 2141246174 && lowerCase.equals("transaction")) {
                        ChatChannelData chatChannelData = (ChatChannelData) AppUtilKt.sMxPLer().fromJson(rfq3aa8.eszJ2B0a(), ChatChannelData.class);
                        Intrinsics.checkNotNull(chatChannelData);
                        return new F2.MY3jR.AAnYcst(chatChannelData);
                    }
                } else if (lowerCase.equals("lite_topup")) {
                    Object objFromJson = AppUtilKt.sMxPLer().fromJson(rfq3aa8.eszJ2B0a(), type);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    return new F2.MY3jR.LNd998w((Map) objFromJson);
                }
            } else if (lowerCase.equals(SDKConstants.PUSH_FROM_COLLECT)) {
                Object objFromJson2 = AppUtilKt.sMxPLer().fromJson(rfq3aa8.eszJ2B0a(), type);
                Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                return new F2.MY3jR.RFQ3AA8((Map) objFromJson2);
            }
        }
        Object objFromJson3 = AppUtilKt.sMxPLer().fromJson(rfq3aa8.eszJ2B0a(), type);
        Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
        return new F2.MY3jR.C0042MY3jR((Map) objFromJson3);
    }
}
