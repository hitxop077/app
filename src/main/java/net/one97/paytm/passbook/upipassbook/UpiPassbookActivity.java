package net.one97.paytm.passbook.upipassbook;

import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lnet/one97/paytm/passbook/upipassbook/UpiPassbookActivity;", "Lnet/one97/paytm/passbook/uthlisting/ui/view/UTHBaseActivity;", "<init>", "()V", "Lsd/HicDZW;", "getFragment", "()Lsd/HicDZW;", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPassbookActivity extends UTHBaseActivity {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_BALANCEMAP = "balanceMap";
    public static final String EXTRA_BANK = "bank";
    public static final String EXTRA_IS_CC_UPI_PASSBOOK = "isCCUpiPassbook";

    /* JADX INFO: renamed from: net.one97.paytm.passbook.upipassbook.UpiPassbookActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, UpiSinglePspBankAccount bank, HashMap map, Boolean bool) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bank, "bank");
            if (!(context instanceof Activity)) {
                Intent intent = new Intent(context, (Class<?>) UpiPassbookActivity.class);
                intent.putExtra("bank", bank);
                context.startActivity(intent);
                return;
            }
            Activity activity = (Activity) context;
            Intent intent2 = new Intent(context, (Class<?>) UpiPassbookActivity.class);
            intent2.putExtra("bank", bank);
            if (map != null) {
                intent2.putExtra("balanceMap", map);
            }
            intent2.putExtra(UpiPassbookActivity.EXTRA_IS_CC_UPI_PASSBOOK, bool);
            activity.startActivityForResult(intent2, 105);
        }

        public Companion() {
        }
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseActivity
    public p562sd.HicDZW getFragment() {
        Intent intent = getIntent();
        HashMap map = null;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("bank") : null;
        UpiSinglePspBankAccount upiSinglePspBankAccount = serializableExtra instanceof UpiSinglePspBankAccount ? (UpiSinglePspBankAccount) serializableExtra : null;
        if (upiSinglePspBankAccount == null) {
            return null;
        }
        UpiPassbookFragment.Companion companion = UpiPassbookFragment.INSTANCE;
        try {
            Intent intent2 = getIntent();
            Serializable serializableExtra2 = intent2 != null ? intent2.getSerializableExtra("balanceMap") : null;
            if (serializableExtra2 instanceof HashMap) {
                map = (HashMap) serializableExtra2;
            }
        } catch (Exception unused) {
        }
        Intent intent3 = getIntent();
        return companion.eszJ2B0a(upiSinglePspBankAccount, map, intent3 != null ? intent3.getBooleanExtra(EXTRA_IS_CC_UPI_PASSBOOK, false) : false);
    }
}
