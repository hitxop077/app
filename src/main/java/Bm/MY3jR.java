package Bm;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.activity.PaySendActivityV2;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final PaySendActivityV2 eszJ2B0a;

    public MY3jR(PaySendActivityV2 activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eszJ2B0a = activity;
    }

    public final void aXYSYCVY(String str, Bundle bundle) {
        if (TextUtils.isEmpty(str) || !StringsKt.equals(str, ScanNPayPaymentsConstants.SINGLE_API_CALL, true) || bundle == null) {
            return;
        }
        String string = bundle.getString("qrCodeId", "");
        if (TextUtils.isEmpty(string) || this.eszJ2B0a.isFinishing()) {
            return;
        }
        this.eszJ2B0a.unpHX(true, string, bundle.getBoolean("shouldInvokeRecentFlow"));
    }

    public final void eszJ2B0a(Intent intent) {
        if ((intent != null ? intent.getExtras() : null) != null) {
            String stringExtra = intent.getStringExtra("TRIGGER");
            this.eszJ2B0a.xnFvJEz().ahxwvx7(stringExtra);
            this.eszJ2B0a.xnFvJEz().nMgzJAb(Intrinsics.areEqual("MIDDLE_SCAN", stringExtra));
            this.eszJ2B0a.xnFvJEz().hLnhOuCL(intent.getBooleanExtra("scan_only", false));
            this.eszJ2B0a.xnFvJEz().e6rmnLZn(intent.getBooleanExtra("is_from_H5", false));
            this.eszJ2B0a.xnFvJEz().kD6QDVn(intent.getIntExtra("scannerType", 4));
            this.eszJ2B0a.xnFvJEz().roOlr(intent.getBooleanExtra(SFMiYa.KEY_IS_READ_TEXT, false));
            this.eszJ2B0a.xnFvJEz().jG8vLKI(intent.getBooleanExtra("imei_validate", false));
            String stringExtra2 = intent.getStringExtra("utm_medium");
            this.eszJ2B0a.xnFvJEz().mam7B(stringExtra2);
            if (stringExtra2 != null) {
                QrScanSessionLogger.setLaunchSource(stringExtra2);
            } else {
                QrScanSessionLogger.setLaunchSource("");
            }
        }
    }
}
