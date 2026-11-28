package net.one97.paytm.passbook.v2.home.ui;

import android.content.Intent;
import kotlin.Metadata;
import net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/passbook/v2/home/ui/PassbookHomeActivityV2;", "Lnet/one97/paytm/passbook/uthlisting/ui/view/UTHBaseActivity;", "<init>", "()V", "Lsd/HicDZW;", "getFragment", "()Lsd/HicDZW;", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookHomeActivityV2 extends UTHBaseActivity {
    public static final int $stable = 0;

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseActivity
    public p562sd.HicDZW getFragment() {
        PassbookHomeFragmentV2.Companion companion = PassbookHomeFragmentV2.INSTANCE;
        Intent intent = getIntent();
        return companion.eszJ2B0a(intent != null ? intent.getStringExtra("tooltip_enabled_feature") : null);
    }
}
