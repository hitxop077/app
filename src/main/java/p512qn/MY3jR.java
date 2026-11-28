package p512qn;

import android.content.Context;
import android.os.Build;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.consent.RFQ3AA8;
import p482pn.SmsPayload;
import p497q7.Lx1jI;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final C2208MY3jR eszJ2B0a = new C2208MY3jR(null);

    /* JADX INFO: renamed from: qn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2208MY3jR {
        public /* synthetic */ C2208MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SmsPayload eszJ2B0a(Context context, List payload, List preference, boolean z10, boolean z11, long j10, long j11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(preference, "preference");
            String strANB31q = Lx1jI.aNB31q(context);
            Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
            String BRAND = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            JQAVH jqavh = JQAVH.eszJ2B0a;
            String strMK94T = jqavh.mK94T();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strYxejkub = jqavh.yxejkub();
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            String strValueOf = String.valueOf(Lx1jI.wzitIAJ8());
            long jIvfTYNl = ZQB7k.eszJ2B0a.ivfTYNl();
            String strNCkWf = Lx1jI.nCkWf(context);
            Intrinsics.checkNotNullExpressionValue(strNCkWf, "getNetworkType(...)");
            int iHOK23P5 = Lx1jI.hOK23P5(context);
            SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
            double dRtsRj = companion.rtsRj(context);
            double dOyaOvpOs = companion.oyaOvpOs(context);
            int iZPJpxWz = companion.zPJpxWz(context, jqavh.osx7Pl0E());
            String strDhljW = Lx1jI.dhljW(context);
            Intrinsics.checkNotNullExpressionValue(strDhljW, "getDeviceID(...)");
            return new SmsPayload(strANB31q, BRAND, strMK94T, "androidapp", jCurrentTimeMillis, "smsEvent", strYxejkub, MODEL, "android", strValueOf, payload, preference, jIvfTYNl, "sms", strNCkWf, iHOK23P5, dRtsRj, dOyaOvpOs, iZPJpxWz, z10, z11, j10, j11, strDhljW, RFQ3AA8.eszJ2B0a.eLbhX59K("ocl.permission.universal.sms_read_consent"));
        }

        public C2208MY3jR() {
        }
    }
}
