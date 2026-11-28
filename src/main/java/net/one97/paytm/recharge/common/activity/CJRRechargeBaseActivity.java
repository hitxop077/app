package net.one97.paytm.recharge.common.activity;

import Ml.JQAVH;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.core.view.PGzD6265;
import androidx.fragment.app.Fragment;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.RedirectTrail;
import net.one97.paytm.common.entity.auth.LogoutModel;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.U080F;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.Jg4Z0Io9;
import net.one97.paytm.recharge.common.utils.RechargeIconMenuView;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.widget.EditView;
import p497q7.IJQvNt;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class CJRRechargeBaseActivity extends CJRRechargeLowerBaseActivity implements EditView.AAnYcst, RechargeIconMenuView.AAnYcst, DialogInterface.OnCancelListener, JQAVH, Ml.N1vNRFSd {
    public boolean dNE3s;
    public CharSequence fdmP9GD;
    public TextView gmzPK;
    public MenuItem pz7TsV;
    public MenuItem vskcqLTQ;
    public ProgressDialog xINpNt2d;
    public ActionBar zYD7SXW6;
    public final int vo5p9AUA = 45;
    public boolean i2VlO = true;
    public boolean zigsCJW = false;
    public final Jg4Z0Io9 ca3iT = new Jg4Z0Io9();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements DialogInterface.OnClickListener {
        public LNd998w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            CJRRechargeBaseActivity.this.showDeveloperOptionsScreen();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CJRRechargeBaseActivity.this.njNibPNp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements DialogInterface.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements DialogInterface.OnClickListener {
        public final /* synthetic */ NetworkCustomError njNibPNp;

        public RFQ3AA8(NetworkCustomError networkCustomError) {
            this.njNibPNp = networkCustomError;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            CJRRechargeBaseActivity.this.xINpNt2d(this.njNibPNp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void njNibPNp() {
        if (this.dNE3s) {
            onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xINpNt2d(NetworkCustomError networkCustomError) {
        CJRRechargeUtilities.INSTANCE.signOut(this, true, networkCustomError);
        Intent intent = new Intent(this, (Class<?>) Ql.MY3jR.eszJ2B0a.aXYSYCVY());
        intent.putExtra("authError", true);
        intent.putExtra("VERTICAL_NAME", "Recharge");
        startActivityForResult(intent, 3);
    }

    private void ytgMq() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        String string = getResources().getString(Gyx10a.retry);
        builder.setTitle(string).setMessage(getResources().getString(Gyx10a.please_retry_now)).setCancelable(false);
        builder.setPositiveButton(getResources().getString(Gyx10a.f4007ok), new AAnYcst());
        builder.show();
    }

    public Fragment ahxwvx7(int i10) {
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(CJRRechargeUtilities.INSTANCE.getRestringValue(context));
    }

    public void fdmP9GD(boolean z10) {
        MenuItem menuItem = this.vskcqLTQ;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
    }

    public abstract void gmzPK();

    public void hideKeyboard() {
        try {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        } catch (Exception unused) {
        }
    }

    public void i2VlO(boolean z10) {
        this.dNE3s = z10;
    }

    public int ldrPnFf5() {
        return -1;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        removeProgressDialog();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Lx1jI.uYRSwDm(this);
        super.onCreate(bundle);
        getWindow().clearFlags(RedirectTrail.MAX_SERIALIZED_LEN);
        this.zigsCJW = true;
        setUpActionBar();
        int iLdrPnFf5 = ldrPnFf5();
        if (iLdrPnFf5 != -1) {
            setTheme(iLdrPnFf5);
        }
        CJRRechargeUtilities.INSTANCE.dropBreadCrumb(getClass().getSimpleName(), bundle == null ? "Activity Created" : "Activity Recreated");
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(U080F.recharge_action_bar_menu, menu);
        MenuItem menuItemFindItem = menu.findItem(VVpVRy.action_edit);
        this.pz7TsV = menuItemFindItem;
        this.ca3iT.aXYSYCVY(this, (EditView) PGzD6265.aXYSYCVY(menuItemFindItem));
        xnFvJEz(8);
        MenuItem menuItemFindItem2 = menu.findItem(VVpVRy.action_bbps);
        this.vskcqLTQ = menuItemFindItem2;
        this.ca3iT.eszJ2B0a(this, (RechargeIconMenuView) PGzD6265.aXYSYCVY(menuItemFindItem2));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            hideKeyboard();
            try {
                onBackPressed();
            } catch (IllegalStateException unused) {
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeLowerBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        Lx1jI.n84TFkA9();
        super.onPause();
        removeProgressDialog();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        if (this.zigsCJW) {
            gmzPK();
            this.zigsCJW = false;
        }
        super.onStart();
    }

    public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        if (networkCustomError == null || IJQvNt.aXYSYCVY(networkCustomError.getFullUrl())) {
            return;
        }
        String strSVizei = GTMLoader.eszJ2B0a.sVizei();
        if (TextUtils.isEmpty(strSVizei) || !networkCustomError.getFullUrl().contains(strSVizei) || isFinishing()) {
            return;
        }
        qLTwSRg(networkCustomError);
    }

    public void qLTwSRg(NetworkCustomError networkCustomError) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        String string = getResources().getString(Gyx10a.title_401_410);
        builder.setTitle(string).setMessage(getResources().getString(Gyx10a.message_401_410)).setCancelable(false);
        builder.setPositiveButton(getResources().getString(Gyx10a.f4007ok), new RFQ3AA8(networkCustomError));
        builder.show();
    }

    public void removeProgressDialog() {
        try {
            ProgressDialog progressDialog = this.xINpNt2d;
            if (progressDialog == null || !progressDialog.isShowing() || isFinishing()) {
                return;
            }
            this.xINpNt2d.dismiss();
            this.xINpNt2d = null;
        } catch (Exception e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }

    public void sRtu3PUY(Nl.MY3jR mY3jR) {
        AL02fFI.aNB31q(mY3jR, this, this, null);
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.fdmP9GD = charSequence;
        int i10 = this.i2VlO ? 40 : 45;
        String string = charSequence.toString();
        if (string != null && string.length() > 0) {
            string = string.substring(0, 1).toUpperCase() + string.substring(1);
        }
        if (this instanceof AJRRechargeUtilityActivity) {
            this.gmzPK.setText(string);
            this.gmzPK.setTextSize(2, 17.0f);
        }
        if (string.length() > i10) {
            string = string.substring(0, i10 - 3);
            if (string.trim().length() > 0) {
                string = string + SFMiYa.ELLIPSIZE;
            }
        }
        TextView textView = this.gmzPK;
        if (textView != null) {
            textView.setText(string);
        }
    }

    public void setUpActionBar() {
        Lx1jI.yRR2N(this);
        ActionBar supportActionBar = getSupportActionBar();
        this.zYD7SXW6 = supportActionBar;
        if (supportActionBar != null) {
            supportActionBar.sMxPLer(true);
            this.zYD7SXW6.mK94T(false);
            this.zYD7SXW6.eImdmIyv(true);
            this.zYD7SXW6.c1pvtY(true);
            this.zYD7SXW6.n84TFkA9(net.one97.paytm.recharge.SFMiYa.recharge_action_bar_title);
            this.zYD7SXW6.eTQUrp(2.0f);
            TextView textView = (TextView) findViewById(VVpVRy.text1);
            this.gmzPK = textView;
            textView.setInputType(524288);
            this.gmzPK.setEllipsize(TextUtils.TruncateAt.END);
            this.gmzPK.setTextSize(19.0f);
            this.gmzPK.setMaxLines(1);
            this.gmzPK.setOnClickListener(new MY3jR());
            Lx1jI.eeLOeo0r(this, this.gmzPK, 0);
            this.zYD7SXW6.oyaOvpOs(new ColorDrawable(getResources().getColor(net.one97.paytm.recharge.JQAVH.white)));
        }
    }

    public final void showDeveloperOptionsScreen() {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS");
            intent.setFlags(1073741824);
            startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public void showProgressDialog(Context context, String str) {
        if (context != null || isFinishing()) {
            ProgressDialog progressDialog = this.xINpNt2d;
            if (progressDialog == null || !progressDialog.isShowing()) {
                ProgressDialog progressDialog2 = new ProgressDialog(context);
                this.xINpNt2d = progressDialog2;
                try {
                    progressDialog2.setProgressStyle(0);
                    this.xINpNt2d.setMessage(str);
                    this.xINpNt2d.setCancelable(false);
                    this.xINpNt2d.setCanceledOnTouchOutside(false);
                    this.xINpNt2d.show();
                } catch (IllegalArgumentException e10) {
                    e10.getMessage();
                } catch (Exception unused) {
                }
            }
        }
    }

    public void showWrongSettingsDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(Gyx10a.error_title_dont_keep_activities));
        builder.setMessage(getResources().getString(Gyx10a.error_message_dont_keep_activities));
        builder.setPositiveButton(getResources().getString(Gyx10a.f4007ok), new LNd998w());
        builder.setNegativeButton(getResources().getString(Gyx10a.cancel), new N1vNRFSd());
        builder.show();
    }

    public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
        LogoutModel logoutModel;
        if (!(iJRPaytmDataModel instanceof LogoutModel) || (logoutModel = (LogoutModel) iJRPaytmDataModel) == null || isFinishing()) {
            return;
        }
        if (logoutModel.isLoggedOut()) {
            qLTwSRg(null);
        } else {
            ytgMq();
        }
    }

    public boolean vo5p9AUA() {
        MenuItem menuItem = this.vskcqLTQ;
        return menuItem != null && menuItem.isVisible();
    }

    public void xnFvJEz(int i10) {
        this.ca3iT.ivfTYNl(i10);
    }

    @Override // net.one97.paytm.widget.EditView.AAnYcst
    public void onEditViewClick(View view) {
    }

    @Override // net.one97.paytm.recharge.common.utils.RechargeIconMenuView.AAnYcst
    public void onIconMenuClick(View view) {
    }
}
