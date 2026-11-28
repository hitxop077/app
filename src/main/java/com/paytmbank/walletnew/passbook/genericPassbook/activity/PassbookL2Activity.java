package com.paytmbank.walletnew.passbook.genericPassbook.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.JwMBi;
import com.paytmbank.walletnew.NhWfWlu;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/paytmbank/walletnew/passbook/genericPassbook/activity/PassbookL2Activity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "<init>", "()V", "", "updateFragment", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "Lcom/paytmbank/walletnew/passbook/genericPassbook/fragment/PassbookL2Fragment;", "mL2Fragment", "Lcom/paytmbank/walletnew/passbook/genericPassbook/fragment/PassbookL2Fragment;", "getML2Fragment", "()Lcom/paytmbank/walletnew/passbook/genericPassbook/fragment/PassbookL2Fragment;", "setML2Fragment", "(Lcom/paytmbank/walletnew/passbook/genericPassbook/fragment/PassbookL2Fragment;)V", "Lcom/paytmbank/walletnew/NhWfWlu;", "mDataModel", "Lcom/paytmbank/walletnew/NhWfWlu;", "getMDataModel", "()Lcom/paytmbank/walletnew/NhWfWlu;", "setMDataModel", "(Lcom/paytmbank/walletnew/NhWfWlu;)V", "passbookType", "I", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookL2Activity extends BaseActivity {
    public NhWfWlu mDataModel;
    public PassbookL2Fragment mL2Fragment;
    private int passbookType = Integer.MIN_VALUE;

    private final void updateFragment() {
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(IN53Wicu.l2Fragment);
        Intrinsics.checkNotNull(fragmentYRhi0ouT, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment");
        setML2Fragment((PassbookL2Fragment) fragmentYRhi0ouT);
        getML2Fragment().updateData(getMDataModel());
        View view = getML2Fragment().getView();
        if (view != null) {
            getMDataModel().rjljd6i(view);
        }
    }

    public final NhWfWlu getMDataModel() {
        NhWfWlu nhWfWlu = this.mDataModel;
        if (nhWfWlu != null) {
            return nhWfWlu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDataModel");
        return null;
    }

    public final PassbookL2Fragment getML2Fragment() {
        PassbookL2Fragment passbookL2Fragment = this.mL2Fragment;
        if (passbookL2Fragment != null) {
            return passbookL2Fragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mL2Fragment");
        return null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1234) {
            updateFragment();
        } else {
            getMDataModel().zDWsfFRp(requestCode, resultCode, data);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BaseActivity.Companion mY3jR = BaseActivity.INSTANCE;
        if (mY3jR.eszJ2B0a() == 1 || mY3jR.eszJ2B0a() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_pass_activity_l2);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        int intExtra = getIntent().getIntExtra(CJRConstants.Passbook_TYPE, Integer.MIN_VALUE);
        this.passbookType = intExtra;
        if (intExtra == Integer.MIN_VALUE) {
            finish();
            return;
        }
        NhWfWlu nhWfWluEszJ2B0a = JwMBi.eszJ2B0a(this, intExtra, this);
        if (nhWfWluEszJ2B0a == null) {
            finish();
        }
        Intrinsics.checkNotNull(nhWfWluEszJ2B0a);
        setMDataModel(nhWfWluEszJ2B0a);
        updateFragment();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (this.mDataModel != null) {
            getMDataModel().dUI84(menu, getMenuInflater());
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.mDataModel != null) {
            getMDataModel().oZ7qYn(item);
        }
        return super.onOptionsItemSelected(item);
    }

    public final void setMDataModel(NhWfWlu nhWfWlu) {
        Intrinsics.checkNotNullParameter(nhWfWlu, "<set-?>");
        this.mDataModel = nhWfWlu;
    }

    public final void setML2Fragment(PassbookL2Fragment passbookL2Fragment) {
        Intrinsics.checkNotNullParameter(passbookL2Fragment, "<set-?>");
        this.mL2Fragment = passbookL2Fragment;
    }
}
