package p663vn;

import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import p603tn.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F implements N1vNRFSd {
    public final Map eszJ2B0a;

    public U080F(Map senderIdToImageUrlMap) {
        Intrinsics.checkNotNullParameter(senderIdToImageUrlMap, "senderIdToImageUrlMap");
        this.eszJ2B0a = senderIdToImageUrlMap;
    }

    @Override // p663vn.N1vNRFSd
    public String eszJ2B0a(MY3jR smsData) {
        Object next;
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        if (SmsSdkUtils.eszJ2B0a.gA0EO(JQAVH.eszJ2B0a.oyaOvpOs().getContext())) {
            return (String) CollectionsKt.random(this.eszJ2B0a.values(), Random.INSTANCE);
        }
        String receiverOperator = smsData.getReceiverOperator();
        if (receiverOperator != null) {
            String lowerCase = receiverOperator.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                Iterator it2 = this.eszJ2B0a.entrySet().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) ((Map.Entry) next).getKey(), false, 2, (Object) null));
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    return (String) entry.getValue();
                }
            }
        }
        return null;
    }
}
