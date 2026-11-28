package net.one97.paytm.smssdk.common.dedupe;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.GU39Hcg;
import net.one97.paytm.smssdk.JQAVH;
import p207gn.SmsDedupeItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final String eszJ2B0a = AAnYcst.class.getSimpleName();
    public final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.common.dedupe.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(AAnYcst.osx7Pl0E());
        }
    });
    public final HashMap eLbhX59K = new HashMap();

    public static final long osx7Pl0E() {
        p056bn.MY3jR mY3jROyaOvpOs = JQAVH.eszJ2B0a.oyaOvpOs();
        Long DEFAULT_MAX_UPLOADED_SMS_TIME_BUFFER = GU39Hcg.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_MAX_UPLOADED_SMS_TIME_BUFFER, "DEFAULT_MAX_UPLOADED_SMS_TIME_BUFFER");
        return mY3jROyaOvpOs.getLongFromGTM("sms_duplicate_time_buffer", DEFAULT_MAX_UPLOADED_SMS_TIME_BUFFER.longValue());
    }

    public final long aXYSYCVY() {
        return ((Number) this.aXYSYCVY.getValue()).longValue();
    }

    public final Object dUI84(Context context, net.one97.paytm.smssdk.common.dedupe.repository.MY3jR mY3jR, Continuation continuation) {
        return mY3jR.ivfTYNl(context, this.eLbhX59K, continuation);
    }

    public final boolean eLbhX59K(SmsDedupeItem smsData) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        if (this.eLbhX59K.isEmpty()) {
            return false;
        }
        ArrayList arrayList = (ArrayList) this.eLbhX59K.get(RFQ3AA8.eszJ2B0a.aXYSYCVY(smsData));
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Objects.toString(smsData);
        Objects.toString(arrayList);
        Long smsDateTime = smsData.getSmsDateTime();
        if (smsDateTime == null) {
            return false;
        }
        long jLongValue = smsDateTime.longValue();
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (zDWsfFRp(((Number) it2.next()).longValue(), jLongValue)) {
                return true;
            }
        }
        return false;
    }

    public final void ivfTYNl() {
        this.eLbhX59K.clear();
    }

    public final boolean zDWsfFRp(long j10, long j11) {
        try {
            return Math.abs(j11 - j10) <= aXYSYCVY() * ((long) 1000);
        } catch (Exception unused) {
        }
    }
}
