package net.one97.paytm;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.SearchView;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.CJRVolley;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.CJRFlyoutCatalog;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.auth.LogoutModel;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.shopping.CJRCatalog;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRShoppingCart;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.widgets.IconMenuView;
import net.one97.paytm.landingpage.widgets.SignInMenuView;
import net.one97.paytm.widget.EditView;
import net.one97.paytm.widget.NotificationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CJRActionBarBaseActivity extends PaytmActivity implements PaytmCommonApiListener, LV4CzgpJ, NotificationView.AAnYcst, EditView.AAnYcst, SignInMenuView.AAnYcst, IconMenuView.AAnYcst, DialogInterface.OnCancelListener {
    public MenuItem aunfN;
    public String bBHqyf;
    public MenuItem c7YX1WU9;
    public ProgressBar cOkM2;
    public CJRFrequentOrderList ca3iT;
    public FrameLayout dNE3s;
    public MenuItem egwiL;
    public ActionBar fdmP9GD;
    public TextView gmzPK;
    public MenuItem gzG2nSGx;
    public MenuItem hPPIn;
    public ZTkvew3 i2VlO;
    public MenuItem jac3rpKK;
    public MenuItem kEFka3;
    public boolean lw3QOa;
    public MenuItem lxTJQA;
    public MenuItem nhkrxQ;
    public CJRCatalog pz7TsV;
    public androidx.appcompat.app.MY3jR qLTwSRg;
    public DrawerLayout sRtu3PUY;
    public MenuItem tEbMphw;
    public boolean tsE7SX;
    public MenuItem unpHX;
    public TextView vo5p9AUA;
    public SearchView vskcqLTQ;
    public boolean xnFvJEz;
    public CharSequence ytgMq;
    public ProgressDialog zigsCJW;
    public static HashMap rVVCuD = new HashMap();
    public static HashMap jG3Kcwxd = new HashMap();
    public final int njNibPNp = 45;
    public boolean zYD7SXW6 = false;
    public final ECK8f xINpNt2d = new ECK8f();
    public boolean vzUOf = false;
    public boolean rNBr2J6 = true;
    public boolean gWHlGdCk = true;
    public boolean mmRtg = true;
    public boolean iAc5tE = false;
    public boolean jjhZYMmG = true;
    public boolean xDFeab8G = true;
    public boolean kTQyJgB = false;
    public boolean qfNLGfG = true;
    public boolean iKLSkMU1 = false;
    public boolean pl7gz = false;
    public boolean dUMDR3 = false;
    public boolean utI2b6 = false;
    public String qIFPdAS = p497q7.SFMiYa.CART_ID_RECHARGE;
    public boolean rIHX3 = false;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class AAnYcst implements PaytmCommonApiListener {
        public AAnYcst() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            CJRActionBarBaseActivity.this.xnFvJEz = false;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CJRFrequentOrderList) {
                CJRActionBarBaseActivity cJRActionBarBaseActivity = CJRActionBarBaseActivity.this;
                cJRActionBarBaseActivity.xnFvJEz = false;
                CJRFrequentOrderList cJRFrequentOrderList = (CJRFrequentOrderList) iJRPaytmDataModel;
                cJRActionBarBaseActivity.ca3iT = cJRFrequentOrderList;
                if (cJRFrequentOrderList != null) {
                    cJRActionBarBaseActivity.gWHlGdCk(cJRFrequentOrderList);
                    ((CJRJarvisApplication) CJRActionBarBaseActivity.this.getApplication()).setFrequentOrderList(CJRActionBarBaseActivity.this.ca3iT);
                }
                CJRActionBarBaseActivity.nimiGA(CJRActionBarBaseActivity.this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends androidx.appcompat.app.MY3jR {
        public final /* synthetic */ Activity ca3iT;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Activity activity, DrawerLayout drawerLayout, int i10, int i11, Activity activity2) {
            super(activity, drawerLayout, i10, i11);
            this.ca3iT = activity2;
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void onDrawerClosed(View view) {
            Ac.RFQ3AA8.gaSentHomeCashbackIconClick = false;
            ZTkvew3 zTkvew3 = CJRActionBarBaseActivity.this.i2VlO;
            if (zTkvew3 != null) {
                zTkvew3.ivfTYNl();
            }
            CJRActionBarBaseActivity.this.supportInvalidateOptionsMenu();
            try {
                if (net.one97.paytm.utils.ItX6BnZf.zDWsfFRp() || !(view instanceof LinearLayout)) {
                    return;
                }
                CJRActionBarBaseActivity.this.sRtu3PUY.setDrawerLockMode(0, 8388611);
            } catch (Exception unused) {
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void onDrawerOpened(View view) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.ca3iT.getSystemService("input_method");
            View currentFocus = this.ca3iT.getCurrentFocus();
            if (currentFocus != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
            CJRActionBarBaseActivity.this.supportInvalidateOptionsMenu();
            ZTkvew3 zTkvew3 = CJRActionBarBaseActivity.this.i2VlO;
            if (zTkvew3 != null) {
                zTkvew3.osx7Pl0E();
            }
            if (net.one97.paytm.utils.ItX6BnZf.zDWsfFRp() || p497q7.SFMiYa.isBranerImpressionFired || !CJRActionBarBaseActivity.this.sRtu3PUY.wtGiK9b(8388611)) {
                return;
            }
            CJRActionBarBaseActivity.this.xINpNt2d();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class N1vNRFSd implements DialogInterface.OnClickListener {
        public final /* synthetic */ NetworkCustomError njNibPNp;

        public N1vNRFSd(NetworkCustomError networkCustomError) {
            this.njNibPNp = networkCustomError;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            CJRActionBarBaseActivity.this.xDFeab8G(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (net.one97.paytm.utils.ItX6BnZf.zDWsfFRp()) {
                return;
            }
            CJRActionBarBaseActivity.this.nhkrxQ();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface W7Cnq5 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends AsyncTask {
        public final WeakReference aXYSYCVY;
        public final WeakReference eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public interface MY3jR {
            void eszJ2B0a(CJRActionBarBaseActivity cJRActionBarBaseActivity);
        }

        public XbU7b(CJRActionBarBaseActivity cJRActionBarBaseActivity) {
            this.eszJ2B0a = new WeakReference(cJRActionBarBaseActivity);
            this.aXYSYCVY = new WeakReference(cJRActionBarBaseActivity.getApplicationContext());
        }

        public static /* synthetic */ void eLbhX59K(CJRCatalog cJRCatalog, CJRActionBarBaseActivity cJRActionBarBaseActivity) {
            cJRActionBarBaseActivity.pz7TsV = cJRCatalog;
            cJRCatalog.setParentNameItems(new ArrayList<>());
            p740yc.JQAVH.eLbhX59K.aXYSYCVY(cJRActionBarBaseActivity.pz7TsV);
        }

        public static /* synthetic */ void eszJ2B0a(CJRActionBarBaseActivity cJRActionBarBaseActivity) {
            if (cJRActionBarBaseActivity.isFinishing()) {
                return;
            }
            if (cJRActionBarBaseActivity.qLTwSRg.aXYSYCVY()) {
                cJRActionBarBaseActivity.xnFvJEz();
            }
            cJRActionBarBaseActivity.tsE7SX();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(CJRCatalog cJRCatalog) {
            osx7Pl0E(new MY3jR() { // from class: net.one97.paytm.FsJiNjAN
                @Override // net.one97.paytm.CJRActionBarBaseActivity.XbU7b.MY3jR
                public final void eszJ2B0a(CJRActionBarBaseActivity cJRActionBarBaseActivity) {
                    CJRActionBarBaseActivity.XbU7b.eszJ2B0a(cJRActionBarBaseActivity);
                }
            });
        }

        public void osx7Pl0E(final MY3jR mY3jR) {
            final CJRActionBarBaseActivity cJRActionBarBaseActivity = (CJRActionBarBaseActivity) this.eszJ2B0a.get();
            if (cJRActionBarBaseActivity == null || mY3jR == null) {
                return;
            }
            cJRActionBarBaseActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.Kuh1mAB7
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.eszJ2B0a(cJRActionBarBaseActivity);
                }
            });
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public CJRCatalog doInBackground(Void... voidArr) {
            CJRFlyoutCatalog cJRFlyoutCatalog = (CJRFlyoutCatalog) CJRVolley.getCachedData(GTMLoader.pGHyP().oqgjooY() + p497q7.Bv3FS.eLbhX59K((Context) this.aXYSYCVY.get(), true), (Context) this.aXYSYCVY.get(), new CJRFlyoutCatalog());
            if (cJRFlyoutCatalog == null || cJRFlyoutCatalog.getFlyoutCatalog() == null) {
                return null;
            }
            final CJRCatalog flyoutCatalog = cJRFlyoutCatalog.getFlyoutCatalog();
            osx7Pl0E(new MY3jR() { // from class: net.one97.paytm.BgOcqi
                @Override // net.one97.paytm.CJRActionBarBaseActivity.XbU7b.MY3jR
                public final void eszJ2B0a(CJRActionBarBaseActivity cJRActionBarBaseActivity) {
                    CJRActionBarBaseActivity.XbU7b.eLbhX59K(flyoutCatalog, cJRActionBarBaseActivity);
                }
            });
            return flyoutCatalog;
        }
    }

    public static void jjhZYMmG(Context context, String str, String str2, String str3) {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(context, str, str2, str3, null, "/top-left-nav", "homescreen");
    }

    public static /* bridge */ /* synthetic */ W7Cnq5 nimiGA(CJRActionBarBaseActivity cJRActionBarBaseActivity) {
        cJRActionBarBaseActivity.getClass();
        return null;
    }

    private void xcLzV(NetworkCustomError networkCustomError) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        String string = getResources().getString(R.string.title_401_410);
        builder.setTitle(string).setMessage(getResources().getString(R.string.message_401_410)).setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.f3883ok), new N1vNRFSd(networkCustomError));
        builder.show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if ((this instanceof AJRRechargePaymentActivity) || (this instanceof AJREmbedWebView)) {
            super.attachBaseContext(context);
        } else {
            super.attachBaseContext(p563se.W7Cnq5.osx7Pl0E(context));
        }
        ssvz6b3.MY3jR.eszJ2B0a(this);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    public void b1ifR025(String str) {
        this.xINpNt2d.uTIfLNK0(str);
    }

    public boolean c7YX1WU9() {
        return this.utI2b6;
    }

    public void closeSearchView() {
        SearchView searchView = this.vskcqLTQ;
        if (searchView != null) {
            searchView.setIconified(true);
        }
        this.kEFka3.setActionView((View) null);
    }

    public void d2pAT(boolean z10) {
        this.utI2b6 = z10;
    }

    public void dUMDR3(int i10) {
        this.xINpNt2d.oZ7qYn(i10);
    }

    public void e6J7pX(int i10) {
        this.xINpNt2d.qLLw0g(i10);
    }

    public final void fUgw8K(boolean z10) {
        MenuItem menuItem = this.egwiL;
        if (menuItem != null) {
            menuItem.setVisible(z10);
            this.mmRtg = z10;
        }
    }

    public final void fdmP9GD() {
        String strJwHWK = GTMLoader.pGHyP().jwHWK();
        HashMap map = new HashMap();
        map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
        map.put("token", net.one97.paytm.utils.O0DWnU.oZ7qYn(getApplicationContext()));
        p601tl.LNd998w.aXYSYCVY(this, strJwHWK, this, map, null, CJRCommonNetworkCall.MethodType.POST, null, new LogoutModel(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.USER_FACING).performNetworkRequest();
    }

    public void fuOP47Cb() {
        int iRJCQt16 = net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext()).rJCQt16("cart_item_qty", 0, false);
        if (iRJCQt16 > 0) {
            rpQQ1bZ(String.valueOf(iRJCQt16));
        } else {
            e6J7pX(8);
        }
    }

    public void gWHlGdCk(CJRFrequentOrderList cJRFrequentOrderList) {
        new net.one97.paytm.utils.GMtmhHQ(this, new MY3jR(), 112, cJRFrequentOrderList, p497q7.SFMiYa.FILE_HEADER_FREQUENT_ORDER_LIST).execute(new Void[0]);
        this.xnFvJEz = true;
    }

    public final void gmzPK() {
        LNd998w lNd998w = new LNd998w(this, this.sRtu3PUY, R.string.drawer_open, R.string.drawer_close, this);
        this.qLTwSRg = lNd998w;
        DrawerLayout drawerLayout = this.sRtu3PUY;
        if (drawerLayout != null) {
            drawerLayout.setDrawerListener(lNd998w);
        }
    }

    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        if (p497q7.IJQvNt.aXYSYCVY(networkCustomError.getUrl())) {
            return;
        }
        String strJwHWK = GTMLoader.pGHyP().jwHWK();
        if (TextUtils.isEmpty(strJwHWK) || !networkCustomError.getUrl().contains(strJwHWK) || isFinishing()) {
            return;
        }
        xcLzV(networkCustomError);
    }

    public void hideKeyboard() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (inputMethodManager == null || getCurrentFocus() == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        } catch (Exception unused) {
            String str = p497q7.Lx1jI.eszJ2B0a;
        }
    }

    public boolean i2VlO(CJRRechargeCart cJRRechargeCart) {
        return net.one97.paytm.utils.PGzD6265.osx7Pl0E(cJRRechargeCart, this);
    }

    public void iKLSkMU1(String str) {
        this.xINpNt2d.dUI84(str);
    }

    public void j22Ow9vN(boolean z10) {
        MenuItem menuItem = this.nhkrxQ;
        if (menuItem != null) {
            menuItem.setVisible(z10);
            this.gWHlGdCk = z10;
            this.xINpNt2d.qLLw0g(z10 ? 0 : 8);
            fuOP47Cb();
        }
    }

    public void jLPNJQ(boolean z10) {
        d2pAT(z10);
        MenuItem menuItem = this.lxTJQA;
        if (menuItem != null) {
            menuItem.setVisible(z10);
            this.xINpNt2d.uYRSwDm(z10 ? 0 : 8);
        }
    }

    public void jMJwZ(CJRCommonNetworkCall cJRCommonNetworkCall) {
        net.one97.paytm.utils.UvR31Td.sMxPLer(cJRCommonNetworkCall, this, this);
    }

    public void jac3rpKK() {
        if (p497q7.VVpVRy.osx7Pl0E(this)) {
            String strSMxPLer = net.one97.paytm.recharge.di.helper.GTMLoader.eszJ2B0a.sMxPLer();
            this.bBHqyf = strSMxPLer;
            if (strSMxPLer == null) {
                return;
            }
            this.bBHqyf = strSMxPLer + p497q7.Bv3FS.eLbhX59K(this, false);
            if (this.xnFvJEz) {
                p497q7.LNd998w.rCZ0V("PVN", "----->>>>>>Frequent Order List Call Already Made");
                return;
            }
            p497q7.LNd998w.aXYSYCVY(new HashMap(), this);
            this.xnFvJEz = true;
            new CJRCommonNetworkCallBuilder().setContext(this).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setUrl(this.bBHqyf).setDefaultParamsNeeded(false).setRequestHeaders(p497q7.Lx1jI.nZaGFW(this)).setScreenName("CJRActionBarBaseActivity").setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setModel(new CJRFrequentOrderList()).setPaytmCommonApiListener(new AAnYcst()).setShouldSkipCache(true).setType(CJRCommonNetworkCall.MethodType.GET).build().performNetworkRequest();
        }
    }

    public final void kZTVc() {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT", getString(R.string.share_inbox_sbjct));
            intent.putExtra("android.intent.extra.TEXT", getString(R.string.share_inbox) + " http://m.p-y.tm/updt");
            Intent intentCreateChooser = Intent.createChooser(intent, getString(R.string.inbox_share_title));
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(this, getString(R.string.no_app_found), 1).show();
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public void lMYBjm1Z(boolean z10) {
        MenuItem menuItem = this.hPPIn;
        if (menuItem != null) {
            this.vzUOf = z10;
            menuItem.setVisible(z10);
        }
    }

    public final void nhkrxQ() {
        if (this.tsE7SX) {
            onBackPressed();
        } else if (this.sRtu3PUY.wtGiK9b(8388611)) {
            this.sRtu3PUY.zDWsfFRp(8388611);
        } else {
            this.sRtu3PUY.myMyVU(8388611);
        }
    }

    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        LogoutModel logoutModel;
        if (!(iJRPaytmDataModel instanceof CJRShoppingCart)) {
            if (!(iJRPaytmDataModel instanceof LogoutModel) || (logoutModel = (LogoutModel) iJRPaytmDataModel) == null || isFinishing()) {
                return;
            }
            if (logoutModel.isLoggedOut()) {
                xcLzV(null);
                return;
            } else {
                uvpAZ();
                return;
            }
        }
        CJRShoppingCart cJRShoppingCart = (CJRShoppingCart) iJRPaytmDataModel;
        if (cJRShoppingCart == null || cJRShoppingCart.getCart() == null || cJRShoppingCart.getCart().getCartItems() == null) {
            net.one97.paytm.utils.O0DWnU.jAM6dcNA(this, "0");
            net.one97.paytm.utils.O0DWnU.yxejkub(this, 0);
            return;
        }
        net.one97.paytm.utils.O0DWnU.jAM6dcNA(this, cJRShoppingCart.getCart().getFinalPrice());
        net.one97.paytm.utils.O0DWnU.yxejkub(this, cJRShoppingCart.getCart().getCartItems().size());
        net.one97.paytm.utils.O0DWnU.mTWLV(this, cJRShoppingCart.getCart().getmCartId());
        p497q7.LNd998w.rCZ0V("CJRActionBarBaseActivity", "cart id " + cJRShoppingCart.getCart().getmCartId());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SearchView searchView = this.vskcqLTQ;
        if (searchView != null) {
            searchView.setIconified(true);
        }
        super.onBackPressed();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        removeProgressDialog();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.qLTwSRg.eLbhX59K(configuration);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.action_bar_layout);
        this.sRtu3PUY = (DrawerLayout) findViewById(R.id.drawer_layout);
        gmzPK();
        setUpActionBar();
        net.one97.paytm.utils.PGzD6265.zPJpxWz(getClass().getSimpleName(), "Activity Created");
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.action_bar_menu, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.action_notifivation);
        this.nhkrxQ = menuItemFindItem;
        this.xINpNt2d.zDWsfFRp(this, (NotificationView) androidx.core.view.PGzD6265.aXYSYCVY(menuItemFindItem));
        MenuItem menuItemFindItem2 = menu.findItem(R.id.action_updates_notification);
        this.gzG2nSGx = menuItemFindItem2;
        this.xINpNt2d.osx7Pl0E(this, (NotificationView) androidx.core.view.PGzD6265.aXYSYCVY(menuItemFindItem2));
        x1WJE9FH(this.iAc5tE);
        this.unpHX = menu.findItem(R.id.action_share);
        MenuItem menuItemFindItem3 = menu.findItem(R.id.action_edit);
        this.aunfN = menuItemFindItem3;
        this.xINpNt2d.eLbhX59K(this, (EditView) androidx.core.view.PGzD6265.aXYSYCVY(menuItemFindItem3));
        MenuItem menuItemFindItem4 = menu.findItem(R.id.action_search);
        this.kEFka3 = menuItemFindItem4;
        SearchView searchView = (SearchView) androidx.core.view.PGzD6265.aXYSYCVY(menuItemFindItem4);
        this.vskcqLTQ = searchView;
        searchView.setQueryHint(getResources().getString(R.string.search));
        MenuItem menuItemFindItem5 = menu.findItem(R.id.action_sign_in);
        this.lxTJQA = menuItemFindItem5;
        this.xINpNt2d.ivfTYNl(this, (SignInMenuView) androidx.core.view.PGzD6265.aXYSYCVY(menuItemFindItem5));
        jLPNJQ(false);
        MenuItem menuItemFindItem6 = menu.findItem(R.id.action_menu_icon);
        this.c7YX1WU9 = menuItemFindItem6;
        this.xINpNt2d.aXYSYCVY(this, (IconMenuView) androidx.core.view.PGzD6265.aXYSYCVY(menuItemFindItem6));
        this.jac3rpKK = menu.findItem(R.id.qr_img);
        this.egwiL = menu.findItem(R.id.profile);
        this.hPPIn = menu.findItem(R.id.inbox_share);
        MenuItem menuItemFindItem7 = menu.findItem(R.id.action_bbps);
        this.tEbMphw = menuItemFindItem7;
        this.xINpNt2d.eszJ2B0a(this, (IconMenuView) androidx.core.view.PGzD6265.aXYSYCVY(menuItemFindItem7));
        fuOP47Cb();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // net.one97.paytm.widget.EditView.AAnYcst
    public void onEditViewClick(View view) {
        if (this.sRtu3PUY.wtGiK9b(8388611)) {
            this.sRtu3PUY.zDWsfFRp(8388611);
        }
    }

    @Override // net.one97.paytm.landingpage.widgets.IconMenuView.AAnYcst
    public void onIconMenuClick(View view) {
        if (this.sRtu3PUY.wtGiK9b(8388611)) {
            this.sRtu3PUY.zDWsfFRp(8388611);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (this.qLTwSRg.zDWsfFRp(menuItem)) {
            jjhZYMmG(this, Ac.RFQ3AA8.GTM_KEY_LEFT_NAV_EVENT_CATEGORY, "top_nav_clicked", null);
            return true;
        }
        switch (menuItem.getItemId()) {
            case android.R.id.home:
                hideKeyboard();
                try {
                    onBackPressed();
                } catch (IllegalStateException unused) {
                }
                break;
            case R.id.action_search /* 2131362087 */:
                if (ytgMq()) {
                    return true;
                }
                break;
            case R.id.inbox_share /* 2131365702 */:
                kZTVc();
                break;
            case R.id.profile /* 2131368642 */:
                vzUOf("profile");
                p745yi.MY3jR.eszJ2B0a(this, "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiI/IiwicGF0aCI6Ii9oNS1zZXR0aW5nc3Z1ZS92Mi9pbmRleC5odG1sIy9oNS1zZXR0aW5ncy9wcm9maWxlLXNldHRpbmdzP2xhbmRpbmc9dHJ1ZSIsInNwYXJhbXMiOnsicHVsbFJlZnJlc2giOmZhbHNlLCJjYW5QdWxsRG93biI6ZmFsc2UsInNob3dUaXRsZUJhciI6dHJ1ZSwic2hvd0Nyb3NzQnV0dG9uIjpmYWxzZSwiY2xvc2VCdXR0b25WaXNpYmxlIjpmYWxzZSwicGF5dG1DaGFuZ2VCYWNrQnV0dG9uQ29sb3IiOiIjMDAwMDAwIiwiZGVmYXVsdFRpdGxlIjoiICJ9fQ==");
                break;
            case R.id.qr_img /* 2131368825 */:
                if (p497q7.LNd998w.fk0tr(this) == null) {
                    Toast.makeText(this, getResources().getString(R.string.profile_qr_code_msg), 0).show();
                } else {
                    try {
                        net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_KEY_QR_WALLET_CLICKED_ACCOUNT, new HashMap(), getApplicationContext());
                    } catch (Exception e10) {
                        if (p497q7.Lx1jI.jAM6dcNA) {
                            e10.getMessage();
                        }
                    }
                }
                break;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        p497q7.LNd998w.ivfTYNl();
        removeProgressDialog();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        androidx.appcompat.app.MY3jR mY3jR = this.qLTwSRg;
        if (mY3jR != null) {
            mY3jR.zPJpxWz();
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        boolean zWtGiK9b = this.sRtu3PUY.wtGiK9b(8388611);
        if (this.xDFeab8G) {
            qOG2riO(!zWtGiK9b);
        } else {
            setSearchButtonVisibility(false);
        }
        if (this.kTQyJgB) {
            fUgw8K(!zWtGiK9b);
        } else {
            vuQglJb(false);
        }
        if (this.qfNLGfG) {
            j22Ow9vN(!zWtGiK9b);
        } else {
            setNotificationViewVisibility(false);
        }
        if (this.lw3QOa) {
            MenuItem menuItem = this.unpHX;
            if (menuItem != null) {
                menuItem.setVisible(true);
            }
        } else {
            MenuItem menuItem2 = this.unpHX;
            if (menuItem2 != null) {
                menuItem2.setVisible(false);
            }
        }
        if (this.dUMDR3) {
            pLwVUFgf(!zWtGiK9b);
        } else {
            rVVCuD(false);
        }
        if (this.vzUOf) {
            pJRO5(!zWtGiK9b);
        } else {
            lMYBjm1Z(false);
        }
        if (this.iKLSkMU1 && p497q7.LNd998w.iQPti(this)) {
            v5dmPkk(!zWtGiK9b);
        } else {
            wF4dOnYr(false);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        ZTkvew3 zTkvew3 = this.i2VlO;
        if (zTkvew3 != null) {
            zTkvew3.dUI84();
        }
        fuOP47Cb();
        super.onResume();
        ssvz6b3.MY3jR.eszJ2B0a(this);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    @Override // net.one97.paytm.landingpage.widgets.SignInMenuView.AAnYcst
    public void onSignInMenuClick(View view) {
        if (this.sRtu3PUY.wtGiK9b(8388611)) {
            this.sRtu3PUY.zDWsfFRp(8388611);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        try {
            super.onStop();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public void pJRO5(boolean z10) {
        MenuItem menuItem = this.hPPIn;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
    }

    public void pLwVUFgf(boolean z10) {
        MenuItem menuItem = this.c7YX1WU9;
        if (menuItem != null) {
            menuItem.setVisible(z10);
            this.xINpNt2d.rjljd6i(z10 ? 0 : 8);
        }
    }

    public void qLTwSRg() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().uTIfLNK0();
        }
    }

    public final void qOG2riO(boolean z10) {
        MenuItem menuItem = this.kEFka3;
        if (menuItem != null) {
            menuItem.setVisible(z10);
            this.rNBr2J6 = z10;
        }
    }

    public void qfNLGfG(boolean z10) {
        androidx.appcompat.app.MY3jR mY3jR = this.qLTwSRg;
        if (mY3jR != null) {
            this.tsE7SX = z10;
            mY3jR.osx7Pl0E(!z10);
            t6vEnjR(!z10);
        }
    }

    public void rIHX3(boolean z10, int i10) {
        this.zYD7SXW6 = z10;
        if (z10) {
            this.fdmP9GD.z3luKc(i10);
            this.fdmP9GD.fk0tr(i10);
            return;
        }
        ActionBar actionBar = this.fdmP9GD;
        if (actionBar != null) {
            actionBar.z3luKc(R.drawable.no_home_icon);
            this.fdmP9GD.fk0tr(R.drawable.no_home_icon);
        }
        this.sRtu3PUY.setDrawerLockMode(1);
    }

    public void rNBr2J6() {
        androidx.appcompat.app.MY3jR mY3jR = this.qLTwSRg;
        if (mY3jR != null) {
            mY3jR.dUI84(R.drawable.fake_home_up_enabled);
        }
    }

    public void rVVCuD(boolean z10) {
        MenuItem menuItem = this.c7YX1WU9;
        if (menuItem != null) {
            menuItem.setVisible(z10);
            this.dUMDR3 = z10;
            this.xINpNt2d.rjljd6i(z10 ? 0 : 8);
        }
    }

    public void removeProgressDialog() {
        try {
            ProgressDialog progressDialog = this.zigsCJW;
            if (progressDialog == null || !progressDialog.isShowing() || isFinishing()) {
                return;
            }
            this.zigsCJW.dismiss();
            this.zigsCJW = null;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public void rpQQ1bZ(String str) {
        this.xINpNt2d.zPJpxWz(str);
    }

    public void sRtu3PUY() {
        if (isFinishing()) {
            return;
        }
        try {
            if (getApplication() != null && (getApplication() instanceof CJRJarvisApplication)) {
                this.pz7TsV = p740yc.JQAVH.eLbhX59K.eszJ2B0a();
            }
            if (this.pz7TsV == null) {
                new XbU7b(this).execute(new Void[0]);
                return;
            }
            if (isFinishing()) {
                return;
            }
            androidx.appcompat.app.MY3jR mY3jR = this.qLTwSRg;
            if (mY3jR != null && mY3jR.aXYSYCVY()) {
                xnFvJEz();
            }
            tsE7SX();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public void setEditViewVisibility(boolean z10) {
        MenuItem menuItem = this.aunfN;
        if (menuItem != null) {
            menuItem.setVisible(z10);
            this.jjhZYMmG = z10;
            setTitle(this.ytgMq);
            this.pl7gz = z10;
        }
    }

    @Override // net.one97.paytm.widget.NotificationView.AAnYcst
    public void setNotificationViewClick(View view) {
        if (this.sRtu3PUY.wtGiK9b(8388611)) {
            this.sRtu3PUY.zDWsfFRp(8388611);
        }
        try {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
            androidx.core.view.PGzD6265.eszJ2B0a(this.kEFka3);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        net.one97.paytm.gtm.LNd998w.xAepMXB(Ac.RFQ3AA8.GTM_EVENT_PRODUCT_CART_BUTTON_CLICKED, Ac.RFQ3AA8.GTM_KEY_SCREEN_PRODUCT_SCREEN, this);
        p594te.MY3jR.c1pvtY();
    }

    public void setNotificationViewVisibility(boolean z10) {
        MenuItem menuItem = this.nhkrxQ;
        if (menuItem != null) {
            this.qfNLGfG = z10;
            menuItem.setVisible(z10);
            this.gWHlGdCk = z10;
            setTitle(this.ytgMq);
            this.xINpNt2d.qLLw0g(z10 ? 0 : 8);
        }
    }

    public void setSearchButtonVisibility(boolean z10) {
        try {
            if (this.kEFka3 != null) {
                this.xDFeab8G = z10;
                if (14 <= p497q7.Lx1jI.wzitIAJ8() && !z10 && this.kEFka3.isActionViewExpanded()) {
                    this.kEFka3.collapseActionView();
                }
                this.kEFka3.setVisible(z10);
                this.rNBr2J6 = z10;
                setTitle(this.ytgMq);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.ytgMq = charSequence;
        String string = charSequence.toString();
        if (string != null && string.length() > 0) {
            string = string.substring(0, 1).toUpperCase() + string.substring(1);
        }
        TextView textView = this.vo5p9AUA;
        if (textView != null) {
            int i10 = this.jjhZYMmG ? 40 : 45;
            if (this.rNBr2J6) {
                i10 -= 5;
            }
            if (this.gWHlGdCk) {
                i10 -= 5;
            }
            boolean z10 = this instanceof AJRAuthActivity;
            if (z10) {
                textView.setTypeface(Typeface.create("sans-serif-medium", 0));
            }
            if (this instanceof AJREmbedWebView) {
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                if (string.length() < i10) {
                    this.vo5p9AUA.setTextSize(2, 17.0f);
                } else {
                    string = string.substring(0, i10 - 8);
                    if (string.trim().length() > 0) {
                        string = string + p497q7.SFMiYa.ELLIPSIZE;
                    }
                }
                this.vo5p9AUA.setText(string);
                return;
            }
            if (z10 && c7YX1WU9()) {
                i10 -= 5;
            }
            int iAXYSYCVY = net.one97.paytm.utils.KeEzd6Yp.aXYSYCVY(this, i10);
            if (string.length() > iAXYSYCVY) {
                string = string.substring(0, iAXYSYCVY - 3);
                if (string.trim().length() > 0) {
                    string = string + p497q7.SFMiYa.ELLIPSIZE;
                }
            }
            this.vo5p9AUA.setText(string);
        }
    }

    public void setUpActionBar() {
        p497q7.LNd998w.f4bPf(this);
        ActionBar supportActionBar = getSupportActionBar();
        this.fdmP9GD = supportActionBar;
        if (supportActionBar != null) {
            supportActionBar.sMxPLer(true);
            this.fdmP9GD.mK94T(false);
            this.fdmP9GD.eImdmIyv(true);
            utI2b6(true);
            this.fdmP9GD.c1pvtY(true);
            this.fdmP9GD.n84TFkA9(R.layout.action_bar_title);
            this.fdmP9GD.eTQUrp(2.0f);
            TextView textView = (TextView) findViewById(R.id.text1);
            this.vo5p9AUA = textView;
            textView.setInputType(524288);
            this.vo5p9AUA.setEllipsize(TextUtils.TruncateAt.END);
            this.vo5p9AUA.setTextSize(19.0f);
            this.vo5p9AUA.setMaxLines(1);
            TextView textView2 = this.vo5p9AUA;
            Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
            textView2.setTextColor(xbU7b.zDWsfFRp(textView2, R.attr.textNeutralStrong, fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.black)));
            TextView textView3 = (TextView) findViewById(R.id.text2);
            this.gmzPK = textView3;
            textView3.setTextColor(xbU7b.zDWsfFRp(this.vo5p9AUA, R.attr.textPrimaryStrong, fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.black)));
            this.vo5p9AUA.setOnClickListener(new RFQ3AA8());
            p497q7.Lx1jI.eeLOeo0r(this, this.vo5p9AUA, 0);
            this.fdmP9GD.oyaOvpOs(new ColorDrawable(xbU7b.zDWsfFRp(this.vo5p9AUA, R.attr.surface1, fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.white))));
        }
    }

    public void showProgressDialog(Context context, String str) {
        if (context != null || isFinishing()) {
            ProgressDialog progressDialog = this.zigsCJW;
            if (progressDialog == null || !progressDialog.isShowing()) {
                ProgressDialog progressDialog2 = new ProgressDialog(context);
                this.zigsCJW = progressDialog2;
                try {
                    progressDialog2.setProgressStyle(0);
                    this.zigsCJW.setMessage(str);
                    this.zigsCJW.setCancelable(false);
                    this.zigsCJW.setCanceledOnTouchOutside(false);
                    this.zigsCJW.show();
                } catch (IllegalArgumentException e10) {
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e10.getMessage();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void t6vEnjR(boolean z10) {
        DrawerLayout drawerLayout = this.sRtu3PUY;
        if (drawerLayout != null) {
            if (z10) {
                drawerLayout.setDrawerLockMode(0);
            } else {
                drawerLayout.setDrawerLockMode(1);
            }
        }
    }

    public void tEbMphw(String str, IJRDataModel iJRDataModel, String str2, int i10, ArrayList arrayList, boolean z10, String str3) {
        if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase("nolink")) {
            ProgressBar progressBar = this.cOkM2;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            net.one97.paytm.utils.H8UuVVi.rJCQt16(this, str, iJRDataModel, str2, i10, arrayList, z10, str3, this.i2VlO);
        }
    }

    public abstract void tsE7SX();

    public void unpHX(Activity activity) {
        HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(new HashMap(), this);
        String strELbhX59K = net.one97.paytm.utils.O0DWnU.eLbhX59K(this);
        String strZ3luKc = GTMLoader.pGHyP().z3luKc();
        net.one97.paytm.utils.O0DWnU.oZ7qYn(this);
        String strELbhX59K2 = p497q7.Bv3FS.eLbhX59K(getBaseContext(), false);
        if (strELbhX59K != null) {
            strZ3luKc = strZ3luKc + "/" + strELbhX59K;
        }
        String str = strZ3luKc + strELbhX59K2;
        if (p497q7.LNd998w.dhljW(this)) {
            new CJRCommonNetworkCallBuilder().setContext(this).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setUrl(str).setScreenName("CJRActionBarBaseActivity.").setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setModel(new CJRShoppingCart()).setPaytmCommonApiListener(this).setShouldSkipCache(true).setType(CJRCommonNetworkCall.MethodType.GET).build().performNetworkRequest();
        } else {
            jMJwZ(p601tl.LNd998w.aXYSYCVY(this, str, this, mapAXYSYCVY, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRShoppingCart(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT));
        }
    }

    public void utI2b6(boolean z10) {
        rIHX3(z10, R.drawable.action_bar_logo_with_bg_cjr);
    }

    public final void uvpAZ() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        String string = getResources().getString(R.string.retry);
        builder.setTitle(string).setMessage(getResources().getString(R.string.please_retry_now)).setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.f3883ok), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.CWlPQz9u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.cancel();
            }
        });
        builder.show();
    }

    public void v5dmPkk(boolean z10) {
        MenuItem menuItem = this.jac3rpKK;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
    }

    public void v8p4FNN(NetworkCustomError networkCustomError) {
        if (!TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(getApplicationContext()))) {
            fdmP9GD();
        } else {
            if (isFinishing()) {
                return;
            }
            xcLzV(networkCustomError);
        }
    }

    public void vuQglJb(boolean z10) {
        try {
            MenuItem menuItem = this.egwiL;
            if (menuItem != null) {
                this.kTQyJgB = z10;
                menuItem.setVisible(z10);
                this.mmRtg = z10;
                setTitle(this.ytgMq);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public void vzUOf(String str) {
        try {
            HashMap map = new HashMap();
            map.put("ITEM_NAME", str);
            map.put(Ac.RFQ3AA8.GTM_KEY_CURRENT_SCREEN_NAME, "/");
            net.one97.paytm.gtm.LNd998w.jwHWK("top_nav_clicked", map, this);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public void wF4dOnYr(boolean z10) {
        MenuItem menuItem = this.jac3rpKK;
        if (menuItem != null) {
            this.iKLSkMU1 = z10;
            menuItem.setVisible(z10);
        }
    }

    public void x1WJE9FH(boolean z10) {
        MenuItem menuItem = this.gzG2nSGx;
        if (menuItem != null) {
            menuItem.setVisible(z10);
            this.iAc5tE = z10;
        }
    }

    public final void xDFeab8G(NetworkCustomError networkCustomError) {
        p227hc.LNd998w.oyaOvpOs(this, true, networkCustomError);
        Intent intent = new Intent(this, (Class<?>) AJRAuthActivity.class);
        intent.putExtra("authError", true);
        intent.putExtra("VERTICAL_NAME", "marketplace");
        startActivityForResult(intent, 3);
    }

    public final void xINpNt2d() {
        ArrayList arrayList;
        p497q7.SFMiYa.isBranerImpressionFired = true;
        try {
            String strBsO5Vo = net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext()).bsO5Vo(p497q7.SFMiYa.BANNER_DATA, "", true);
            if (TextUtils.isEmpty(strBsO5Vo) || (arrayList = (ArrayList) new Gson().fromJson(strBsO5Vo, new TypeToken<List<CJRHomePageItem>>() { // from class: net.one97.paytm.CJRActionBarBaseActivity.8
            }.getType())) == null || arrayList.isEmpty()) {
                return;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                net.one97.paytm.gtm.LNd998w.e0iijGfH((CJRHomePageItem) arrayList.get(i10), this, i10, p497q7.SFMiYa.URL_TYPE_FLYOUT);
            }
        } catch (Exception unused) {
        }
    }

    public void xnFvJEz() {
        if (this.pz7TsV != null) {
            CJRCatalog cJRCatalog = new CJRCatalog();
            cJRCatalog.setSearchQueryUrl(this.pz7TsV.getSearchQueryUrl());
            cJRCatalog.setAllCatalogList(this.pz7TsV.getAllCatalogList());
            this.i2VlO = new ZTkvew3(this, cJRCatalog, this.sRtu3PUY);
        }
    }

    public boolean ytgMq() {
        closeSearchView();
        startActivity(new Intent(this, (Class<?>) p594te.MY3jR.uYRSwDm()));
        return true;
    }

    @Override // net.one97.paytm.LV4CzgpJ
    public void zYD7SXW6(IJRPaytmDataModel iJRPaytmDataModel, String str) {
        if (iJRPaytmDataModel != null && p497q7.SFMiYa.FILE_CATALOG_LIST.equals(str)) {
            this.i2VlO = new ZTkvew3(this, (CJRCatalog) iJRPaytmDataModel, this.sRtu3PUY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class MY3jR implements LV4CzgpJ {
        public MY3jR() {
        }

        @Override // net.one97.paytm.LV4CzgpJ
        public void cC1u7(String str) {
        }

        @Override // net.one97.paytm.LV4CzgpJ
        public void zYD7SXW6(IJRPaytmDataModel iJRPaytmDataModel, String str) {
        }
    }

    @Override // net.one97.paytm.LV4CzgpJ
    public void cC1u7(String str) {
    }
}
