package net.one97.paytm;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.appcompat.app.ActionBar;
import com.pairip.VMRunner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.shopping.CJREMIModel;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRWebViewActivity extends PaytmActivity {
    public String ca3iT;
    public String fdmP9GD;
    public String i2VlO;
    public WebView vo5p9AUA;
    public ActionBar vskcqLTQ;
    public String xINpNt2d;
    public boolean xnFvJEz;
    public Menu zigsCJW;
    public String njNibPNp = "invoice";
    public boolean gmzPK = true;
    public boolean zYD7SXW6 = false;
    public boolean pz7TsV = false;
    public boolean dNE3s = false;
    public boolean bBHqyf = false;
    public WebViewClient cOkM2 = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnClickListener {
        public MY3jR() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            p497q7.VX4rr.rjljd6i(AJRWebViewActivity.this);
            AJRWebViewActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xINpNt2d(String str) {
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, str, null);
    }

    private void xnFvJEz() {
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        cJRHomePageItem.setUrl(net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext()).bsO5Vo("home_url", "", true));
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(this);
        intentELbhX59K.putExtra("extra_home_data", cJRHomePageItem);
        intentELbhX59K.putExtra(p497q7.SFMiYa.MAINTAINANCE_ERROR_503, true);
        intentELbhX59K.addFlags(67108864);
        intentELbhX59K.addFlags(268435456);
        intentELbhX59K.setFlags(536870912);
        startActivity(intentELbhX59K);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        ssvz6b3.MY3jR.eszJ2B0a(this);
    }

    public final void fdmP9GD(String str) {
        Uri uri = Uri.parse(str);
        if (uri.getQueryParameterNames().contains(p497q7.SFMiYa.EMI_BANK_ID)) {
            String queryParameter = uri.getQueryParameter(p497q7.SFMiYa.EMI_BANK_ID);
            String queryParameter2 = uri.getQueryParameter(p497q7.SFMiYa.EMI_PLAN_ID);
            String queryParameter3 = uri.getQueryParameter(p497q7.SFMiYa.EMI_OFFER_DESC);
            String queryParameter4 = uri.getQueryParameter("bank_name");
            String queryParameter5 = uri.getQueryParameter(p497q7.SFMiYa.EMI_CASHBACK_AMOUNT);
            CJREMIModel cJREMIModel = new CJREMIModel();
            cJREMIModel.setOfferDetails(queryParameter3);
            cJREMIModel.setBankName(queryParameter4);
            cJREMIModel.setCashbackAmount(i2VlO(queryParameter5));
            cJREMIModel.setBank_id(i2VlO(queryParameter));
            cJREMIModel.setPlan_id(i2VlO(queryParameter2));
            ytgMq(cJREMIModel);
        }
    }

    public final Intent getOnActivityResultData() {
        Bundle bundle = new Bundle();
        if (getIntent().getExtras() != null) {
            bundle.putAll(getIntent().getExtras());
        }
        return new Intent().putExtras(bundle);
    }

    public final int i2VlO(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            e10.getMessage();
            return 0;
        }
    }

    public final void nhkrxQ() throws Throwable {
        FileOutputStream fileOutputStream;
        View viewFindViewById = findViewById(R.id.payment_webview);
        viewFindViewById.setDrawingCacheEnabled(true);
        Bitmap drawingCache = viewFindViewById.getDrawingCache();
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        FileOutputStream fileOutputStream3 = null;
        FileOutputStream fileOutputStream4 = null;
        String path = getExternalFilesDir(null).getPath();
        File file = new File(path, this.njNibPNp + "0.jpg");
        int i10 = 0;
        while (file.exists()) {
            try {
                try {
                    i10++;
                    file = new File(path, this.njNibPNp + i10 + ".jpg");
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e10) {
                e10.getMessage();
                return;
            }
        }
        try {
            if (file.exists()) {
                fileOutputStream = null;
            } else {
                fileOutputStream = new FileOutputStream(file);
                try {
                    drawingCache.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    MediaStore.Images.Media.insertImage(getContentResolver(), drawingCache, p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE, this.njNibPNp);
                } catch (FileNotFoundException e11) {
                    e = e11;
                    fileOutputStream3 = fileOutputStream;
                    e.getMessage();
                    if (fileOutputStream3 == null) {
                        return;
                    } else {
                        fileOutputStream3.close();
                    }
                } catch (IOException e12) {
                    e = e12;
                    fileOutputStream4 = fileOutputStream;
                    e.getMessage();
                    if (fileOutputStream4 == null) {
                        return;
                    } else {
                        fileOutputStream4.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e13) {
                            e13.getMessage();
                        }
                    }
                    throw th;
                }
            }
            if (this.bBHqyf) {
                String str2 = Build.MANUFACTURER;
                try {
                    str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException e14) {
                    e14.getMessage();
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("application/image");
                if (p497q7.LNd998w.bsO5Vo(this) != null) {
                    intent.putExtra("android.intent.extra.EMAIL", new String[]{p497q7.LNd998w.bsO5Vo(this)});
                }
                intent.putExtra("android.intent.extra.SUBJECT", "Your Invoice");
                intent.putExtra("android.intent.extra.TEXT", "\n\n\n\n\n-----------------------------------------------------------\nPaytm " + str + " on " + Character.toUpperCase(str2.charAt(0)) + str2.substring(1) + " " + Build.MODEL + " running Android " + Build.VERSION.RELEASE);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("file:///mnt/sdcard/invoice");
                sb2.append(i10);
                sb2.append(".jpg");
                intent.putExtra("android.intent.extra.STREAM", Uri.parse(sb2.toString()));
                startActivity(Intent.createChooser(intent, "Send Mail..."));
            } else {
                p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.invoice_save), getResources().getString(R.string.invoice_save_body));
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        } catch (FileNotFoundException e15) {
            e = e15;
        } catch (IOException e16) {
            e = e16;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.pz7TsV) {
            xnFvJEz();
            return;
        }
        setResult(0, getOnActivityResultData());
        if (this.vo5p9AUA.canGoBack()) {
            this.vo5p9AUA.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        VMRunner.invoke("aA82vomLpY0o6CZK", new Object[]{this, bundle});
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        String str = this.i2VlO;
        if (str == null || !str.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE)) {
            return true;
        }
        getMenuInflater().inflate(R.menu.invoice_menu_items, menu);
        this.zigsCJW = menu;
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        Menu menu;
        if (i10 == 82 && (menu = this.zigsCJW) != null) {
            menu.performIdentifierAction(R.id.menu_overflow, 0);
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) throws Throwable {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId == R.id.email) {
            try {
                this.bBHqyf = true;
                qLTwSRg();
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        } else if (itemId == R.id.save) {
            try {
                this.bBHqyf = false;
                qLTwSRg();
            } catch (Exception e11) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e11.getMessage();
                }
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.dNE3s = true;
        p497q7.LNd998w.ivfTYNl();
        if (this.zYD7SXW6) {
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) throws Throwable {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 56) {
            if (p497q7.VX4rr.q1ORKN(iArr)) {
                nhkrxQ();
            } else {
                if (p497q7.VX4rr.qLLw0g(strArr, iArr, "android.permission.WRITE_EXTERNAL_STORAGE", this) == 1) {
                    return;
                }
                showWriteExternalStorageAlertDialog();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.dNE3s && this.pz7TsV) {
            xnFvJEz();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final void qLTwSRg() throws Throwable {
        if (!p497q7.VX4rr.dUI84() || p497q7.VX4rr.osx7Pl0E(this)) {
            nhkrxQ();
        } else {
            p497q7.VX4rr.zPJpxWz(this);
        }
    }

    public final void sRtu3PUY() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"care@paytm.com"});
        try {
            startActivity(Intent.createChooser(intent, getResources().getString(R.string.send_mail)));
        } catch (ActivityNotFoundException e10) {
            e10.getMessage();
        }
    }

    public final void showWriteExternalStorageAlertDialog() {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(getResources().getString(R.string.write_to_sdcard_permission_alert_msg));
            builder.setPositiveButton(getResources().getString(R.string.action_settings), new MY3jR());
            builder.setNegativeButton(getResources().getString(R.string.cancel), new AAnYcst());
            builder.show();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void ytgMq(CJREMIModel cJREMIModel) {
        Intent intent = new Intent();
        intent.putExtra(p497q7.SFMiYa.EMI_DATA, cJREMIModel);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends WebViewClient {
        public RFQ3AA8() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            ((ProgressBar) AJRWebViewActivity.this.findViewById(R.id.webview_load_indicator)).setVisibility(8);
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            ((ProgressBar) AJRWebViewActivity.this.findViewById(R.id.webview_load_indicator)).setVisibility(0);
            if (str != null && str.toLowerCase().contains(p497q7.SFMiYa.CONTINGENCY_CALL_BACK)) {
                if (TextUtils.isEmpty(AJRWebViewActivity.this.xINpNt2d) || !AJRWebViewActivity.this.xINpNt2d.equalsIgnoreCase("Contingency")) {
                    super.onPageStarted(webView, str, bitmap);
                    return;
                } else {
                    AJRWebViewActivity.this.finish();
                    return;
                }
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(AJRWebViewActivity.this.xINpNt2d) && AJRWebViewActivity.this.xINpNt2d.equalsIgnoreCase("Order_summary") && !TextUtils.isEmpty(AJRWebViewActivity.this.fdmP9GD)) {
                if (str.contains("myorders/" + AJRWebViewActivity.this.fdmP9GD)) {
                    AJRWebViewActivity aJRWebViewActivity = AJRWebViewActivity.this;
                    aJRWebViewActivity.setResult(-1, aJRWebViewActivity.getOnActivityResultData());
                    AJRWebViewActivity.this.finish();
                    return;
                }
            }
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (AJRWebViewActivity.this.getIntent().hasExtra("From") && AJRWebViewActivity.this.getIntent().getStringExtra("From").equalsIgnoreCase(p497q7.SFMiYa.NO_COST_EMI) && !TextUtils.isEmpty(str)) {
                AJRWebViewActivity.this.fdmP9GD(str);
            }
            if (p497q7.Lx1jI.m9CVKvQy(AJRWebViewActivity.this, str)) {
                return true;
            }
            if (str != null && str.toLowerCase().contains(p497q7.SFMiYa.MAIL_CALL_BACK)) {
                AJRWebViewActivity.this.sRtu3PUY();
                return true;
            }
            if (str.startsWith("market://")) {
                AJRWebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            }
            if (!Uri.parse(str).getScheme().equals("paytmmp")) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            if (AJRWebViewActivity.this.xnFvJEz && str.contains(p497q7.SFMiYa.URL_TYPE_UPI_LANDING)) {
                AJRWebViewActivity.this.finish();
            } else {
                AJRWebViewActivity.this.xINpNt2d(str);
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
        }
    }
}
