package net.one97.paytm.landingpage.activity;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SearchView;
import androidx.drawerlayout.widget.DrawerLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.one97.paytm.LV4CzgpJ;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.shopping.CJRCatalog;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.widgets.CartMenuView;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.IGWlX;
import net.one97.paytm.utils.XaeRKn;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class HomeBaseActivity extends PaytmActivity implements CartMenuView.AAnYcst, DialogInterface.OnCancelListener, LV4CzgpJ, DrawerLayout.N1vNRFSd {
    public ProgressDialog bBHqyf;
    public LottieAnimationView ca3iT;
    public CJRCatalog gmzPK;
    public D7.RFQ3AA8 gzG2nSGx;
    public FrameLayout i2VlO;
    public MenuItem lw3QOa;
    public FrameLayout nhkrxQ;
    public DrawerLayout njNibPNp;
    public net.one97.paytm.landingpage.utils.N1vNRFSd pz7TsV;
    public p502qd.LNd998w qLTwSRg;
    public SearchView vo5p9AUA;
    public CharSequence xINpNt2d;
    public MenuItem ytgMq;
    public MenuItem zYD7SXW6;
    public FrameLayout zigsCJW;
    public static final HashMap aunfN = new HashMap();
    public static final HashMap lxTJQA = new HashMap();
    public static final String c7YX1WU9 = HomeBaseActivity.class.getSimpleName();
    public boolean fdmP9GD = false;
    public boolean vskcqLTQ = false;
    public final p443oe.MY3jR dNE3s = new p443oe.MY3jR();
    public boolean xnFvJEz = false;
    public boolean cOkM2 = false;
    public boolean sRtu3PUY = false;
    public boolean kEFka3 = false;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        LogUtils.d("HomeBaseActivity", "flyout width after post = " + this.nhkrxQ.getMeasuredWidth());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(p563se.W7Cnq5.osx7Pl0E(context));
        CJRJarvisApplication.getAppContext().stopAppInitToActivityInitTrace();
        unpHX();
    }

    public final void c7YX1WU9() {
        DrawerLayout drawerLayout = this.njNibPNp;
        if (drawerLayout != null) {
            drawerLayout.eszJ2B0a(this);
        }
    }

    public void fdmP9GD() {
        LottieAnimationView lottieAnimationView = this.ca3iT;
        if (lottieAnimationView != null) {
            this.i2VlO.removeView(lottieAnimationView);
            this.ca3iT.cancelAnimation();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public FrameLayout gmzPK() {
        return this.nhkrxQ;
    }

    public void i2VlO() {
        if (CJRJarvisApplication.isPaytmDarkModeEnabled()) {
            fdmP9GD();
            int iAXYSYCVY = Yc.XbU7b.eszJ2B0a.aXYSYCVY(this, R.attr.surface1, "'home_screen_background_color' @ HomeBaseActivity for DarkMode");
            this.njNibPNp.setBackgroundColor(iAXYSYCVY);
            getWindow().setStatusBarColor(iAXYSYCVY);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            if (this.ca3iT != null && !OAuthUtils.fk0tr()) {
                this.ca3iT.playAnimation();
                return;
            } else {
                fdmP9GD();
                this.njNibPNp.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.white));
                return;
            }
        }
        if (this.njNibPNp != null) {
            try {
                getWindow().setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.splash_bg));
                this.njNibPNp.setBackgroundResource(R.drawable.background_splash);
            } catch (Throwable th2) {
                Ac.HicDZW.zDWsfFRp(th2);
            }
        }
        fdmP9GD();
    }

    public void jac3rpKK() {
        D7.RFQ3AA8 rfq3aa8 = this.gzG2nSGx;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
        }
    }

    public void kbvYIwF() {
        DrawerLayout drawerLayout = this.njNibPNp;
        if (drawerLayout == null || !drawerLayout.wtGiK9b(8388611)) {
            return;
        }
        this.njNibPNp.zDWsfFRp(8388611);
    }

    public void ldrPnFf5() {
        CJRCatalog cJRCatalog = new CJRCatalog();
        CJRCatalog cJRCatalog2 = this.gmzPK;
        if (cJRCatalog2 != null) {
            cJRCatalog.setSearchQueryUrl(cJRCatalog2.getSearchQueryUrl());
            cJRCatalog.setAllCatalogList(this.gmzPK.getAllCatalogList());
        }
        this.pz7TsV = new net.one97.paytm.landingpage.utils.N1vNRFSd(this, cJRCatalog);
    }

    public void nhkrxQ(boolean z10) {
        try {
            MenuItem menuItem = this.lw3QOa;
            if (menuItem != null) {
                this.sRtu3PUY = z10;
                menuItem.setVisible(z10);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final float nimiGA(int i10) {
        return i10 / 100.0f;
    }

    public DrawerLayout njNibPNp() {
        return this.njNibPNp;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        removeProgressDialog();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View homeBaseActivityView = CJRJarvisApplication.getAppContext().getHomeBaseActivityView();
        homeBaseActivityView.setBackgroundColor(Yc.XbU7b.eszJ2B0a.aXYSYCVY(this, R.attr.surface1, "'home_activity_main' -> background_color' @ HomeBaseActivity"));
        setContentView(homeBaseActivityView);
        CJRJarvisApplication.getAppContext().resetHomeBaseActivityView();
        this.njNibPNp = (DrawerLayout) findViewById(R.id.drawer_layout);
        this.i2VlO = (FrameLayout) findViewById(R.id.root_frame);
        this.zigsCJW = (FrameLayout) findViewById(R.id.content_frame);
        this.ca3iT = (LottieAnimationView) findViewById(R.id.lottieAnimationView);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.flyout_frame);
        this.nhkrxQ = frameLayout;
        if (frameLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            try {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.nhkrxQ.getLayoutParams();
                marginLayoutParams.setMargins(vo5p9AUA(nimiGA(GTMLoader.pGHyP().pIeOLUO0("flyout_wperc", 90))), 0, 0, 0);
                this.nhkrxQ.setLayoutParams(marginLayoutParams);
                LogUtils.d("HomeBaseActivity", "margin =  " + marginLayoutParams.leftMargin + "\t width = " + marginLayoutParams.width);
                this.nhkrxQ.post(new Runnable() { // from class: net.one97.paytm.landingpage.activity.DrXCNOo9
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.lambda$onCreate$0();
                    }
                });
            } catch (Error unused) {
                LogUtils.d("HomeBaseActivity", "method no found");
            }
        } else {
            LogUtils.d("HomeBaseActivity", "else case");
        }
        this.njNibPNp.setDrawerLockMode(1);
        c7YX1WU9();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.home_action_bar_menu, menu);
        setTitle(this.xINpNt2d);
        MenuItem menuItemFindItem = menu.findItem(R.id.action_search);
        this.zYD7SXW6 = menuItemFindItem;
        SearchView searchView = (SearchView) menuItemFindItem.getActionView();
        this.vo5p9AUA = searchView;
        if (searchView != null) {
            searchView.setQueryHint(getResources().getString(R.string.search));
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.action_cart);
        this.ytgMq = menuItemFindItem2;
        this.dNE3s.eszJ2B0a(this, (CartMenuView) menuItemFindItem2.getActionView());
        sRtu3PUY();
        this.lw3QOa = menu.findItem(R.id.action_profile);
        return super.onCreateOptionsMenu(menu);
    }

    public void onDrawerClosed(View view) {
        Ac.RFQ3AA8.gaSentHomeCashbackIconClick = false;
        net.one97.paytm.landingpage.utils.N1vNRFSd n1vNRFSd = this.pz7TsV;
        if (n1vNRFSd != null) {
            n1vNRFSd.zDWsfFRp();
        }
        p502qd.LNd998w lNd998w = this.qLTwSRg;
        if (lNd998w != null) {
            lNd998w.oZ7qYn();
            p442od.MY3jR.eszJ2B0a.eszJ2B0a();
        }
        supportInvalidateOptionsMenu();
        if (view instanceof LinearLayout) {
            this.njNibPNp.setDrawerLockMode(0, 8388611);
        }
        qLTwSRg(true);
        tEbMphw(Boolean.FALSE);
    }

    public void onDrawerOpened(View view) {
        p497q7.Lx1jI.kHUok5hr(this, 0);
        supportInvalidateOptionsMenu();
        p502qd.LNd998w lNd998w = this.qLTwSRg;
        if (lNd998w != null) {
            lNd998w.rjljd6i();
            p442od.MY3jR.eszJ2B0a.aXYSYCVY();
            M7.U080F.eszJ2B0a.bsO5Vo(M7.JQAVH.AJRMainActivity);
        }
        qLTwSRg(false);
        tEbMphw(Boolean.TRUE);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            p497q7.Lx1jI.kHUok5hr(this, 0);
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        p497q7.LNd998w.ivfTYNl();
        removeProgressDialog();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setSearchButtonVisibility(this.xnFvJEz);
        nhkrxQ(this.sRtu3PUY);
        xnFvJEz(this.cOkM2);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        net.one97.paytm.landingpage.utils.N1vNRFSd n1vNRFSd = this.pz7TsV;
        if (n1vNRFSd != null) {
            n1vNRFSd.ivfTYNl();
        }
        p502qd.LNd998w lNd998w = this.qLTwSRg;
        if (lNd998w != null) {
            lNd998w.zPJpxWz();
        }
        if (net.one97.paytm.landingpage.activity.darkmode.N1vNRFSd.eLbhX59K().ivfTYNl()) {
            net.one97.paytm.landingpage.activity.darkmode.N1vNRFSd.eLbhX59K().osx7Pl0E(false);
        }
        sRtu3PUY();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
    public void pXVfQS(int i10) {
        this.njNibPNp.wtGiK9b(8388611);
        if (i10 == 1 && !this.njNibPNp.wtGiK9b(8388611)) {
            this.kEFka3 = true;
        }
        AJRMainActivity aJRMainActivity = (AJRMainActivity) this;
        if (i10 == 1 || i10 == 2) {
            Objects.toString(aJRMainActivity.xcLzV.osx7Pl0E());
            this.njNibPNp.fk0tr(8388611);
            this.njNibPNp.wtGiK9b(8388611);
            if (aJRMainActivity.xcLzV.osx7Pl0E() == net.one97.paytm.landingpage.utils.JmXmcSi.DECLARED && (this.njNibPNp.fk0tr(8388611) || !this.njNibPNp.wtGiK9b(8388611))) {
                aJRMainActivity.eQ6LSz5a();
            }
        }
        if (i10 == 0 && !this.njNibPNp.ceTXybVl() && aJRMainActivity.xcLzV.osx7Pl0E() != net.one97.paytm.landingpage.utils.JmXmcSi.DECLARED) {
            aJRMainActivity.iSYsk6K = false;
            aJRMainActivity.yCg4C59z();
        }
        if (CJRJarvisApplication.isPaytmProModeEnabled()) {
            if (i10 == 1 || i10 == 2) {
                qLTwSRg(false);
            } else if (this.njNibPNp.ceTXybVl()) {
                qLTwSRg(false);
                tEbMphw(Boolean.TRUE);
            } else {
                qLTwSRg(true);
                tEbMphw(Boolean.FALSE);
            }
        }
    }

    public final void qLTwSRg(boolean z10) {
        if (this instanceof AJRMainActivity) {
            ((AJRMainActivity) this).wt5kWWR(z10);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
    public void rD35B(View view, float f10) {
        if (f10 == 1.0f && this.kEFka3) {
            p574sp.AAnYcst.aXYSYCVY(this, Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY, "hamburger_swiped", "/");
            p442od.MY3jR.eszJ2B0a.eLbhX59K();
            this.kEFka3 = !this.kEFka3;
        }
    }

    public void removeProgressDialog() {
        ProgressDialog progressDialog = this.bBHqyf;
        if (progressDialog == null || !progressDialog.isShowing() || isFinishing()) {
            return;
        }
        this.bBHqyf.dismiss();
        this.bBHqyf = null;
    }

    public final void sRtu3PUY() {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(getApplicationContext());
        int iRJCQt16 = aAnYcstEszJ2B0a != null ? aAnYcstEszJ2B0a.rJCQt16("cart_item_qty", 0, false) : 0;
        if (iRJCQt16 > 0) {
            this.dNE3s.aXYSYCVY(String.valueOf(iRJCQt16));
        } else {
            this.dNE3s.eLbhX59K(8);
        }
    }

    public void setCartMenuViewClick(View view) {
        kbvYIwF();
        p497q7.Lx1jI.kHUok5hr(this, 0);
        this.zYD7SXW6.collapseActionView();
        p594te.MY3jR.c1pvtY();
        net.one97.paytm.gtm.LNd998w.xAepMXB(Ac.RFQ3AA8.GTM_EVENT_PRODUCT_CART_BUTTON_CLICKED, Ac.RFQ3AA8.GTM_KEY_SCREEN_PRODUCT_SCREEN, this);
    }

    public void setSearchButtonVisibility(boolean z10) {
        try {
            if (this.zYD7SXW6 != null) {
                this.xnFvJEz = z10;
                if (14 <= p497q7.Lx1jI.wzitIAJ8() && !z10 && this.zYD7SXW6.isActionViewExpanded()) {
                    this.zYD7SXW6.collapseActionView();
                }
                this.zYD7SXW6.setVisible(z10);
                this.fdmP9GD = z10;
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public void showProgressDialog(Context context, String str) {
        if (context != null || isFinishing()) {
            ProgressDialog progressDialog = this.bBHqyf;
            if (progressDialog == null || !progressDialog.isShowing()) {
                ProgressDialog progressDialog2 = new ProgressDialog(context);
                this.bBHqyf = progressDialog2;
                try {
                    progressDialog2.setProgressStyle(0);
                    this.bBHqyf.setMessage(str);
                    this.bBHqyf.setCancelable(false);
                    this.bBHqyf.setCanceledOnTouchOutside(false);
                    this.bBHqyf.show();
                } catch (IllegalArgumentException e10) {
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e10.getMessage();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void tEbMphw(Boolean bool) {
        if (this instanceof AJRMainActivity) {
            ((AJRMainActivity) this).mQ7QZuNA(bool.booleanValue());
        }
    }

    public final void unpHX() {
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg("launch_trace", "home_launch_flow", vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{D7.MY3jR.PULSE, D7.MY3jR.HAWKEYE}), "/"));
        this.gzG2nSGx = rfq3aa8AXYSYCVY;
        rfq3aa8AXYSYCVY.uYRSwDm("activity_init_oncreate_end", 1000L);
        IGWlX.eszJ2B0a.eszJ2B0a(this.gzG2nSGx);
    }

    public final int vo5p9AUA(float f10) {
        LogUtils.d("HomeBaseActivity", "finalMargin called for  ratio = " + f10);
        if (f10 < 0.8f || f10 > 1.0f) {
            f10 = 0.9f;
        }
        LogUtils.d("HomeBaseActivity", "Going to calculate width for ratio =  " + f10);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        float f11 = f10 * i10;
        int i11 = i10 - ((int) f11);
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(64);
        LogUtils.d("HomeBaseActivity", "Default flyout margin = " + iOsx7Pl0E);
        int i12 = iOsx7Pl0E - i11;
        LogUtils.d("HomeBaseActivity", "target width = " + f11 + "\t marginNeeded- = " + i11 + "\t delta = " + i12);
        return -i12;
    }

    public void xINpNt2d(String str, IJRDataModel iJRDataModel, String str2, int i10, ArrayList arrayList, boolean z10, String str3) {
        if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase("nolink")) {
            net.one97.paytm.utils.H8UuVVi.rtsRj(iJRDataModel instanceof CJRHomePageItem ? ((CJRHomePageItem) iJRDataModel).getCategoryId() : null, this, str, iJRDataModel, str2, i10, arrayList, z10, str3);
        }
    }

    public void xnFvJEz(boolean z10) {
        MenuItem menuItem = this.ytgMq;
        if (menuItem != null) {
            this.cOkM2 = z10;
            menuItem.setVisible(z10);
            this.vskcqLTQ = z10;
            this.dNE3s.eLbhX59K(z10 ? 0 : 8);
            sRtu3PUY();
        }
    }

    public void ytgMq(Map map, Map map2) {
        aunfN.putAll(map);
        lxTJQA.putAll(map2);
    }

    @Override // net.one97.paytm.LV4CzgpJ
    public void zYD7SXW6(IJRPaytmDataModel iJRPaytmDataModel, String str) {
        if (iJRPaytmDataModel != null && p497q7.SFMiYa.FILE_CATALOG_LIST.equals(str)) {
            this.pz7TsV = new net.one97.paytm.landingpage.utils.N1vNRFSd(this, (CJRCatalog) iJRPaytmDataModel);
        }
    }

    @Override // net.one97.paytm.LV4CzgpJ
    public void cC1u7(String str) {
    }
}
