package net.one97.paytm.upi.transaction.mandate.ipo.activities;

import Qo.XbU7b;
import Ro.GMtmhHQ;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.transaction.mandate.base.MandateBaseActivity;
import p573so.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/ipo/activities/IPOLandingActivity;", "Lnet/one97/paytm/upi/transaction/mandate/base/MandateBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/fragment/app/Fragment;", "fragment", "", "isAdd", "z4RQA", "(Landroidx/fragment/app/Fragment;Z)V", "njNibPNp", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IPOLandingActivity extends MandateBaseActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.ipo.activities.IPOLandingActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, RFQ3AA8 invokeSource) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(invokeSource, "invokeSource");
            Intent intent = new Intent(context, (Class<?>) IPOLandingActivity.class);
            intent.putExtra(XbU7b.class.getSimpleName(), XbU7b.MY3jR.INSTANCE);
            intent.putExtra(RFQ3AA8.class.getSimpleName(), invokeSource);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ZTkvew3.gbFHS2(R.color.white, this);
        setContentView(SFMiYa.ipo_listing_activity);
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra(XbU7b.class.getSimpleName())) {
            z4RQA(Ro.SFMiYa.INSTANCE.eszJ2B0a(), false);
            return;
        }
        Intent intent2 = getIntent();
        Serializable serializableExtra = intent2 != null ? intent2.getSerializableExtra(XbU7b.class.getSimpleName()) : null;
        if (serializableExtra instanceof XbU7b.AAnYcst) {
            z4RQA(Ro.SFMiYa.INSTANCE.eszJ2B0a(), false);
        } else if (serializableExtra instanceof XbU7b.MY3jR) {
            z4RQA(GMtmhHQ.INSTANCE.eszJ2B0a(), false);
        }
    }

    public final void z4RQA(Fragment fragment, boolean isAdd) {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(fragment.getClass().getSimpleName());
        if (!isAdd || fragment.isAdded() || fragmentIQPti == null || isFinishing()) {
            getSupportFragmentManager().rtsRj().oyaOvpOs(Bv3FS.container, fragment).uTIfLNK0();
        } else {
            getSupportFragmentManager().rtsRj().aXYSYCVY(Bv3FS.container, fragment).oZ7qYn(fragment.getClass().getSimpleName()).qLLw0g();
        }
    }
}
