package com.paytm.sprint.sdk.debug;

import Ac.RFQ3AA8;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/debug/PiiRedactor;", "", "<init>", "()V", "REDACTED", "", "DENY_LIST", "", "redact", "", "params", "isDenied", "", "key", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PiiRedactor {
    public static final String REDACTED = "[REDACTED]";
    public static final PiiRedactor INSTANCE = new PiiRedactor();
    private static final Set<String> DENY_LIST = SetsKt.setOf((Object[]) new String[]{"password", "passwd", SFMiYa.KEY_PIN, "otp", "cvv", "cvc", BaseViewModel.PaymentType.CARD, "cardnumber", "cardno", "token", "accesstoken", "idtoken", "authtoken", "refreshtoken", SFMiYa.KEY_SECRET, "apikey", HicDZW.KEY_PHONE, "mobile", "phonenumber", "email", "emailid", "aadhaar", "aadhar", "ssn", "pan", "pancard", "dob", "dateofbirth", "account", "accountnumber", "ifsc", "vpa", "upi"});
    public static final int $stable = 8;

    private PiiRedactor() {
    }

    public final boolean isDenied(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String lowerCase = key.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(lowerCase, "_", "", false, 4, (Object) null), RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null), " ", "", false, 4, (Object) null);
        Set<String> set = DENY_LIST;
        if (set.contains(strReplace$default)) {
            return true;
        }
        Set<String> set2 = set;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator<T> it2 = set2.iterator();
            while (it2.hasNext()) {
                if (StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) it2.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Map<String, String> redact(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
        Iterator<T> it2 = params.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (INSTANCE.isDenied(str)) {
                str2 = REDACTED;
            }
            linkedHashMap.put(key, str2);
        }
        return linkedHashMap;
    }
}
