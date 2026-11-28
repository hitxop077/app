package net.one97.paytm.upi.transaction.mandate.base;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.upi.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¨\u0006\b"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/base/MandateBaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class MandateBaseActivity extends PaytmActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(QChIE25g.zDWsfFRp().ivfTYNl().getBaseContext(newBase));
    }
}
