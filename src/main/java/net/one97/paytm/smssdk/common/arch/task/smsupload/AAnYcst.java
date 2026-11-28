package net.one97.paytm.smssdk.common.arch.task.smsupload;

import android.content.Context;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import p482pn.SmsPayload;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        String simpleName = AAnYcst.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.aXYSYCVY = simpleName;
    }

    public final SmsPayload eszJ2B0a(int i10, int i11, List smsList, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(smsList, "smsList");
        JQAVH jqavh = JQAVH.eszJ2B0a;
        int iSMxPLer = jqavh.sMxPLer();
        boolean zJdF33N = SmsSdkUtils.eszJ2B0a.jdF33N(this.eszJ2B0a);
        List listQLLw0g = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.qLLw0g(this.eszJ2B0a);
        Objects.toString(listQLLw0g);
        int i12 = i10 * iSMxPLer;
        List listSubList = smsList.subList(i12, i10 == i11 + (-1) ? smsList.size() : i12 + iSMxPLer);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(((p146en.AAnYcst) listSubList.get(listSubList.size() - 1)).getSmsDateTime());
        Objects.toString(calendar.getTime());
        return p512qn.MY3jR.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, listSubList, listQLLw0g, zJdF33N, z10, j10, jqavh.eImdmIyv());
    }
}
