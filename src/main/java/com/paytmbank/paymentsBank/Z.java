package com.paytmbank.paymentsBank;

import G8.BgOcqi;
import G8.EzDLb;
import G8.FsJiNjAN;
import G8.IGWlX;
import G8.RkdvoZ;
import G8.UjGBKKw;
import G8.UvR31Td;
import G8.YcaGN;
import android.R;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.ActionBar;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.paymentsBank.Z;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import p497q7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class Z extends PaytmActivity implements G8.AAnYcst, EzDLb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MY3jR f1970c = new MY3jR(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f1971d = Z.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ProgressDialog f1972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1973b;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements FsJiNjAN {
        public AAnYcst() {
        }

        @Override // G8.FsJiNjAN
        public void a(boolean z10) {
            if (!z10 || Z.this.f1973b) {
                return;
            }
            Z.this.f1973b = true;
            BgOcqi.eszJ2B0a.osx7Pl0E(Z.this, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    private final void kbvYIwF(boolean z10) {
        z4RQA(this).getRootView().setFilterTouchesWhenObscured(z10);
    }

    private final ViewGroup z4RQA(Activity activity) {
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewGroup) viewFindViewById;
    }

    @Override // G8.AAnYcst
    /* JADX INFO: renamed from: a */
    public void onResponse(PBNetworkDataModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        if (PaymentsBankHelper.isNullInstance()) {
            super.attachBaseContext(newBase);
        } else {
            super.attachBaseContext(PaymentsBankHelper.getImplListener().getBaseContext(newBase));
            ssvz6b3.MY3jR.eszJ2B0a(this);
        }
    }

    public final void b(boolean z10) {
        if (getSupportActionBar() != null) {
            ActionBar supportActionBar = getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar);
            supportActionBar.sMxPLer(z10);
            ActionBar supportActionBar2 = getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar2);
            supportActionBar2.wtGiK9b(UvR31Td.pb_ic_back);
            ActionBar supportActionBar3 = getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar3);
            supportActionBar3.eImdmIyv(true);
            ActionBar supportActionBar4 = getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar4);
            supportActionBar4.oyaOvpOs(new ColorDrawable(getResources().getColor(UjGBKKw.white)));
        }
    }

    public final void g() {
        try {
            Object systemService = getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (getCurrentFocus() != null) {
                View currentFocus = getCurrentFocus();
                Intrinsics.checkNotNull(currentFocus);
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void h() {
        try {
            ProgressDialog progressDialog = this.f1972a;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (!progressDialog.isShowing() || isFinishing()) {
                    return;
                }
                ProgressDialog progressDialog2 = this.f1972a;
                Intrinsics.checkNotNull(progressDialog2);
                progressDialog2.dismiss();
                this.f1972a = null;
            }
        } catch (Exception unused) {
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        PBUtils.INSTANCE.checkAndDisableScreenRecording(this);
        super.onCreate(bundle);
        if (PaymentsBankHelper.isNullInstance()) {
            finish();
            return;
        }
        kbvYIwF(PaymentsBankHelper.getImplListener().getBooleanFromGTM("isBankTbJCheckEnable", false));
        BgOcqi bgOcqi = BgOcqi.eszJ2B0a;
        if (bgOcqi.zPJpxWz()) {
            bgOcqi.oZ7qYn(this, new AAnYcst());
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        g();
        try {
            onBackPressed();
            return true;
        } catch (IllegalStateException unused) {
            return true;
        }
    }

    public final void a(Context context, String str) {
        if (context != null || isFinishing()) {
            ProgressDialog progressDialog = this.f1972a;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (progressDialog.isShowing()) {
                    return;
                }
            }
            ProgressDialog progressDialog2 = new ProgressDialog(context);
            this.f1972a = progressDialog2;
            try {
                Intrinsics.checkNotNull(progressDialog2);
                progressDialog2.setProgressStyle(0);
                ProgressDialog progressDialog3 = this.f1972a;
                Intrinsics.checkNotNull(progressDialog3);
                progressDialog3.setMessage(str);
                ProgressDialog progressDialog4 = this.f1972a;
                Intrinsics.checkNotNull(progressDialog4);
                progressDialog4.setCancelable(false);
                ProgressDialog progressDialog5 = this.f1972a;
                Intrinsics.checkNotNull(progressDialog5);
                progressDialog5.setCanceledOnTouchOutside(false);
                ProgressDialog progressDialog6 = this.f1972a;
                Intrinsics.checkNotNull(progressDialog6);
                progressDialog6.show();
            } catch (IllegalArgumentException e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void a(final IGWlX iGWlX) {
        if (isFinishing()) {
            return;
        }
        final JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(getResources().getString(YcaGN.no_connection));
        jmXmcSi.zDWsfFRp(getResources().getString(YcaGN.no_internet));
        jmXmcSi.eLbhX59K(-3, getResources().getString(YcaGN.network_retry_yes), new View.OnClickListener() { // from class: G8.D4KLUvX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Z.a(jmXmcSi, this, iGWlX, view);
            }
        });
        jmXmcSi.show();
    }

    public static final void a(JmXmcSi jmXmcSi, Z z10, IGWlX iGWlX, View view) {
        jmXmcSi.cancel();
        if (p497q7.Lx1jI.eGN7m5(z10)) {
            RkdvoZ.eszJ2B0a(z10).aXYSYCVY(iGWlX);
        } else {
            z10.a(iGWlX);
        }
    }

    public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
    }
}
