package net.one97.paytm.upi.transaction.mandate.confirmation.activity;

import Bo.AAnYcst;
import Oo.MY3jR;
import Zj.N1vNRFSd;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.databinding.LNd998w;
import net.one97.paytm.upi.transaction.mandate.base.MandateBaseActivity;
import net.one97.paytm.upi.transaction.mandate.confirmation.fragments.NUIvmoc;
import p497q7.SFMiYa;
import p573so.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/confirmation/activity/MandateConfirmationDetailActivity;", "Lnet/one97/paytm/upi/transaction/mandate/base/MandateBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "z4RQA", "Landroidx/fragment/app/Fragment;", "fragment", "", "isAdd", "kbvYIwF", "(Landroidx/fragment/app/Fragment;Z)V", "Lnet/one97/paytm/upi/databinding/LNd998w;", "njNibPNp", "Lnet/one97/paytm/upi/databinding/LNd998w;", "binding", "vo5p9AUA", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandateConfirmationDetailActivity extends MandateBaseActivity {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public LNd998w binding;

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void eLbhX59K(Companion companion, MY3jR.C0149MY3jR c0149MY3jR, Hj.LNd998w lNd998w, long j10, RFQ3AA8 rfq3aa8, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                j10 = 0;
            }
            companion.aXYSYCVY(c0149MY3jR, lNd998w, j10, rfq3aa8);
        }

        public final void aXYSYCVY(MY3jR.C0149MY3jR confirmationIntentModel, Hj.LNd998w source, long j10, RFQ3AA8 invokeSource) {
            Intrinsics.checkNotNullParameter(confirmationIntentModel, "confirmationIntentModel");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(invokeSource, "invokeSource");
            Intent intent = new Intent(confirmationIntentModel.aXYSYCVY(), (Class<?>) MandateConfirmationDetailActivity.class);
            intent.putExtra(AAnYcst.class.getSimpleName(), confirmationIntentModel.eLbhX59K());
            intent.putExtra(Hj.LNd998w.class.getSimpleName(), source);
            intent.putExtra(SFMiYa.EXTRA_OAUTH_APP_PUSHED_BG_TIMER, j10);
            intent.putExtra(RFQ3AA8.class.getSimpleName(), invokeSource);
            if (confirmationIntentModel.eszJ2B0a()) {
                intent.setFlags(268468224);
            }
            confirmationIntentModel.aXYSYCVY().startActivity(intent);
        }

        public final void eszJ2B0a(MY3jR.C0149MY3jR confirmationIntentModel, Hj.LNd998w source, long j10, RFQ3AA8 invokeSource) {
            Intrinsics.checkNotNullParameter(confirmationIntentModel, "confirmationIntentModel");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(invokeSource, "invokeSource");
            Intent intent = new Intent(confirmationIntentModel.aXYSYCVY(), (Class<?>) MandateConfirmationDetailActivity.class);
            intent.putExtra(AAnYcst.class.getSimpleName(), confirmationIntentModel.eLbhX59K());
            intent.putExtra(Hj.LNd998w.class.getSimpleName(), source);
            intent.putExtra(SFMiYa.EXTRA_OAUTH_APP_PUSHED_BG_TIMER, j10);
            intent.putExtra(RFQ3AA8.class.getSimpleName(), invokeSource);
            if (confirmationIntentModel.eszJ2B0a()) {
                intent.setFlags(33587200);
            }
            confirmationIntentModel.aXYSYCVY().startActivity(intent);
        }

        public Companion() {
        }
    }

    public final void kbvYIwF(Fragment fragment, boolean isAdd) {
        if (getSupportFragmentManager().iQPti(fragment.getClass().getSimpleName()) != null || isFinishing()) {
            return;
        }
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        N1vNRFSd.eszJ2B0a.eLbhX59K();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ZTkvew3.gbFHS2(fc6oya3h.RFQ3AA8.eLbhX59K(this, HicDZW.white), this);
        LNd998w lNd998wELbhX59K = LNd998w.eLbhX59K(getLayoutInflater());
        this.binding = lNd998wELbhX59K;
        if (lNd998wELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lNd998wELbhX59K = null;
        }
        setContentView(lNd998wELbhX59K.getRoot());
        z4RQA();
    }

    public final void z4RQA() {
        if (getIntent().hasExtra(AAnYcst.class.getSimpleName()) && getIntent().hasExtra(Hj.LNd998w.class.getSimpleName())) {
            NUIvmoc.Companion mY3jR = NUIvmoc.INSTANCE;
            Serializable serializableExtra = getIntent().getSerializableExtra(AAnYcst.class.getSimpleName());
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.deeplink.model.MandateConfirmationUiModelPlugin");
            Serializable serializableExtra2 = getIntent().getSerializableExtra(Hj.LNd998w.class.getSimpleName());
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.constants.MandateSource");
            kbvYIwF(mY3jR.eszJ2B0a((AAnYcst) serializableExtra, (Hj.LNd998w) serializableExtra2), false);
        }
    }
}
