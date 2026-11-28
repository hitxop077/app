package net.one97.paytm.upi.transaction.mandate.detail.activity;

import No.XbU7b;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.transaction.mandate.base.MandateBaseActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003¨\u0006\f"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/detail/activity/MandateDetailActivity;", "Lnet/one97/paytm/upi/transaction/mandate/base/MandateBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "z4RQA", "njNibPNp", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandateDetailActivity extends MandateBaseActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.detail.activity.MandateDetailActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, SFMiYa mandateItem) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
            Intent intent = new Intent(context, (Class<?>) MandateDetailActivity.class);
            intent.putExtra(SFMiYa.class.getSimpleName(), mandateItem);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ZTkvew3.gbFHS2(R.color.white, this);
        z4RQA();
    }

    public final void z4RQA() {
        Bundle bundle = new Bundle();
        if (getIntent().hasExtra(SFMiYa.class.getSimpleName())) {
            bundle.putSerializable("mandateItem", getIntent().getSerializableExtra(SFMiYa.class.getSimpleName()));
            getSupportFragmentManager().rtsRj().eLbhX59K(R.id.content, XbU7b.INSTANCE.eszJ2B0a(bundle), "MandateViewDetailFragment").qLLw0g();
        }
    }
}
