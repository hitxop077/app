package net.one97.paytm.upi.transaction.mandate.view;

import Hj.LNd998w;
import Io.MandateDefaultResponseModelPlugin;
import Zo.CreateMandateUiModelPlugin;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import fc6oya3h.RFQ3AA8;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.databinding.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0003R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/view/DefferedMandatePostTransactionActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "isAdd", "", "nimiGA", "(Landroidx/fragment/app/Fragment;Z)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lnet/one97/paytm/upi/databinding/N1vNRFSd;", "njNibPNp", "Lnet/one97/paytm/upi/databinding/N1vNRFSd;", "z4RQA", "()Lnet/one97/paytm/upi/databinding/N1vNRFSd;", "kbvYIwF", "(Lnet/one97/paytm/upi/databinding/N1vNRFSd;)V", "binding", "vo5p9AUA", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefferedMandatePostTransactionActivity extends PaytmActivity {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public N1vNRFSd binding;

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.view.DefferedMandatePostTransactionActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, MandateDefaultResponseModelPlugin mandateDefaultResponseModel, CreateMandateUiModelPlugin createMandateUIData, LNd998w source) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mandateDefaultResponseModel, "mandateDefaultResponseModel");
            Intrinsics.checkNotNullParameter(createMandateUIData, "createMandateUIData");
            Intrinsics.checkNotNullParameter(source, "source");
            Intent intent = new Intent(context, (Class<?>) DefferedMandatePostTransactionActivity.class);
            intent.putExtra("create_mandate_response_model", mandateDefaultResponseModel);
            intent.putExtra("create_mandate_data", createMandateUIData);
            intent.putExtra("mandate_source", source);
            if (source == LNd998w.INTENT) {
                intent.setFlags(33587200);
            }
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    private final void nimiGA(Fragment fragment, boolean isAdd) {
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        if (!isAdd) {
            uvR31TdRtsRj.oyaOvpOs(Bv3FS.container, fragment);
            uvR31TdRtsRj.q1ORKN();
        } else {
            uvR31TdRtsRj.aXYSYCVY(Bv3FS.container, fragment);
            uvR31TdRtsRj.oZ7qYn(fragment.getClass().getSimpleName());
            uvR31TdRtsRj.qLLw0g();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        if (QChIE25g.zDWsfFRp().ivfTYNl() == null) {
            super.attachBaseContext(newBase);
            return;
        }
        ContextWrapper contextWrapperIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl().ivfTYNl(newBase);
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    public final void kbvYIwF(N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<set-?>");
        this.binding = n1vNRFSd;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        QChIE25g.zDWsfFRp().ivfTYNl().rrOpSI(this, null);
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        kbvYIwF(N1vNRFSd.eLbhX59K(getLayoutInflater()));
        setContentView(z4RQA().getRoot());
        ZTkvew3.gbFHS2(RFQ3AA8.eLbhX59K(this, HicDZW.white), this);
        Serializable serializableExtra = getIntent().getSerializableExtra("create_mandate_data");
        CreateMandateUiModelPlugin createMandateUiModelPlugin = serializableExtra instanceof CreateMandateUiModelPlugin ? (CreateMandateUiModelPlugin) serializableExtra : null;
        if (createMandateUiModelPlugin != null) {
            MY3jR.Companion companion = MY3jR.INSTANCE;
            Serializable serializableExtra2 = getIntent().getSerializableExtra("create_mandate_response_model");
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateDefaultResponseModelPlugin");
            Serializable serializableExtra3 = getIntent().getSerializableExtra("mandate_source");
            Intrinsics.checkNotNull(serializableExtra3, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.constants.MandateSource");
            nimiGA(companion.eszJ2B0a((MandateDefaultResponseModelPlugin) serializableExtra2, createMandateUiModelPlugin, (LNd998w) serializableExtra3), false);
        }
    }

    public final N1vNRFSd z4RQA() {
        N1vNRFSd n1vNRFSd = this.binding;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }
}
