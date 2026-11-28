package net.one97.paytm.upi.transaction.deeplink;

import Ao.GU39Hcg;
import Vj.MY3jR;
import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.W7Cnq5;
import androidx.lifecycle.KpPYc30;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.JQAVH;
import net.one97.paytm.pluginupi.common.model.VI3TfJlk;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.common.util.Qq2TyU2J;
import net.one97.paytm.upi.databinding.UpiDeeplinkResolverBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0017\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b\u0015\u0010'¨\u0006)"}, d2 = {"Lnet/one97/paytm/upi/transaction/deeplink/DeeplinkResolverActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "kbvYIwF", "nimiGA", "njNibPNp", "I", "REQUEST_CODE_RESET_MPIN", "vo5p9AUA", "REQUEST_CODE_REGISTRATION_SET_MPIN", "Lnet/one97/paytm/upi/databinding/UpiDeeplinkResolverBinding;", "gmzPK", "Lnet/one97/paytm/upi/databinding/UpiDeeplinkResolverBinding;", "getMBinding", "()Lnet/one97/paytm/upi/databinding/UpiDeeplinkResolverBinding;", "ldrPnFf5", "(Lnet/one97/paytm/upi/databinding/UpiDeeplinkResolverBinding;)V", "mBinding", "Lnet/one97/paytm/upi/transaction/deeplink/DeeplinkResolverViewModel;", "zYD7SXW6", "Lnet/one97/paytm/upi/transaction/deeplink/DeeplinkResolverViewModel;", "z4RQA", "()Lnet/one97/paytm/upi/transaction/deeplink/DeeplinkResolverViewModel;", "(Lnet/one97/paytm/upi/transaction/deeplink/DeeplinkResolverViewModel;)V", "mviewModel", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeeplinkResolverActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public UpiDeeplinkResolverBinding mBinding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int REQUEST_CODE_RESET_MPIN = 10;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int REQUEST_CODE_REGISTRATION_SET_MPIN = 13;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public DeeplinkResolverViewModel mviewModel;

    public final void kbvYIwF() {
        DeepLinkData deepLinkData = (DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA");
        if (deepLinkData == null) {
            finish();
            return;
        }
        z4RQA().mdZSo(VVpVRy.eImdmIyv(deepLinkData.getMDeepLinkUri()));
        if (Intrinsics.areEqual(deepLinkData.getMFeatureType(), "resetPin")) {
            if (VI3TfJlk.SUCCESS.isSuccessful()) {
                z4RQA().q621agW();
                nimiGA();
                return;
            }
            String str = (String) z4RQA().hdY4U1I().get("ac");
            List listWsnPLH = z4RQA().wsnPLH();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listWsnPLH) {
                if (Intrinsics.areEqual(((JQAVH) obj).getAccRefId(), str)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                finish();
            }
        }
    }

    public final void ldrPnFf5(UpiDeeplinkResolverBinding upiDeeplinkResolverBinding) {
        Intrinsics.checkNotNullParameter(upiDeeplinkResolverBinding, "<set-?>");
        this.mBinding = upiDeeplinkResolverBinding;
    }

    public final void njNibPNp(DeeplinkResolverViewModel deeplinkResolverViewModel) {
        Intrinsics.checkNotNullParameter(deeplinkResolverViewModel, "<set-?>");
        this.mviewModel = deeplinkResolverViewModel;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.REQUEST_CODE_REGISTRATION_SET_MPIN && resultCode == -1) {
            kbvYIwF();
            return;
        }
        if (requestCode != this.REQUEST_CODE_RESET_MPIN || resultCode != -1) {
            finish();
            return;
        }
        if (data == null || !data.hasExtra("selected_bank_object")) {
            Qq2TyU2J.eszJ2B0a.eLbhX59K(new Qq2TyU2J.AAnYcst(BankPPSCTAAction.RESET_MPIN_CTA_ACTION, "SUCCESS"));
        } else {
            Serializable serializableExtra = data.getSerializableExtra("selected_bank_object");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginBankAccountDetails.UpiPluginBankAccount");
            Qq2TyU2J.eszJ2B0a.eLbhX59K(new Qq2TyU2J.AAnYcst(BankPPSCTAAction.RESET_MPIN_CTA_ACTION, (JQAVH) serializableExtra));
        }
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ldrPnFf5((UpiDeeplinkResolverBinding) W7Cnq5.zPJpxWz(this, SFMiYa.upi_deeplink_resolver));
        HicDZW hicDZWOZ7qYn = MY3jR.oZ7qYn(this);
        Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn, "provideUpiProfileRepository(...)");
        njNibPNp((DeeplinkResolverViewModel) new KpPYc30(this, new GU39Hcg(hicDZWOZ7qYn)).eszJ2B0a(DeeplinkResolverViewModel.class));
        kbvYIwF();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        kbvYIwF();
    }

    public final DeeplinkResolverViewModel z4RQA() {
        DeeplinkResolverViewModel deeplinkResolverViewModel = this.mviewModel;
        if (deeplinkResolverViewModel != null) {
            return deeplinkResolverViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mviewModel");
        return null;
    }

    public final void nimiGA() {
    }
}
