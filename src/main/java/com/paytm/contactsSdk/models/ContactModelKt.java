package com.paytm.contactsSdk.models;

import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.utils.EnrichmentUtil;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\u001a\u001d\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0004\u001a\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, d2 = {"getCategoriesId", "", "", "featureJson", "(Ljava/lang/String;)[Ljava/lang/String;", "getCustId", "getScore", "", "contacts-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ContactModelKt {
    public static final String[] getCategoriesId(String str) {
        JSONArray jSONArrayOptJSONArray;
        if (str == null || str.length() == 0 || !StringsKt.contains$default((CharSequence) str, (CharSequence) ContactsConstant.CATEGORIES_CMA_ID_LIST, false, 2, (Object) null) || (jSONArrayOptJSONArray = new JSONObject(str).optJSONArray(ContactsConstant.CATEGORIES_CMA_ID_LIST)) == null) {
            return null;
        }
        return (String[]) EnrichmentUtil.INSTANCE.getGsonObject().fromJson(jSONArrayOptJSONArray.toString(), String[].class);
    }

    public static final String getCustId(String str) {
        String strOptString;
        if (str == null || str.length() == 0 || !StringsKt.contains$default((CharSequence) str, (CharSequence) "custId", false, 2, (Object) null) || (strOptString = new JSONObject(str).optString("custId")) == null) {
            return null;
        }
        return strOptString;
    }

    public static final double getScore(String str) {
        if (str == null || str.length() == 0 || !StringsKt.contains$default((CharSequence) str, (CharSequence) ContactsConstant.SCORE, false, 2, (Object) null)) {
            return 0.0d;
        }
        return new JSONObject(str).optDouble(ContactsConstant.SCORE, 0.0d);
    }
}
