package net.one97.paytm.savedPaymentItem;

import Yc.XbU7b;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.core.view.ZIAa4n;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.PublicKeyRequest;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.Utils.TopSnackbar;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.savedCardProfile.models.SavedCardVault;
import net.one97.paytm.savedPaymentItem.AJRSavedPaymentActivity;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.utils.XaeRKn;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p563se.W7Cnq5;
import xg1i86h.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AJRSavedPaymentActivity extends ThemedPaytmActivity implements PaytmCommonApiListener, RFQ3AA8.N1vNRFSd, ActivityInteractor {
    public NestedScrollView fdmP9GD;
    public RelativeLayout gmzPK;
    public byte njNibPNp = 0;
    public RelativeLayout vo5p9AUA;
    public boolean xINpNt2d;
    public CoordinatorLayout zYD7SXW6;

    private void fdmP9GD(boolean z10) {
        DirectPaymentBL.getInstance().setTransactionProcessing(z10);
        this.xINpNt2d = z10;
        findViewById(R.id.disableClickView).setVisibility(z10 ? 0 : 8);
        findViewById(R.id.disableClickView).setClickable(z10);
        RFQ3AA8 rfq3aa8QLTwSRg = qLTwSRg();
        if (rfq3aa8QLTwSRg != null) {
            rfq3aa8QLTwSRg.y2LsG(z10);
        }
    }

    private void gWHlGdCk(final CJRCommonNetworkCall cJRCommonNetworkCall) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.no_connection));
        builder.setMessage(getResources().getString(R.string.no_internet));
        builder.setPositiveButton(getResources().getString(R.string.network_retry_yes), new DialogInterface.OnClickListener() { // from class: ym.SFMiYa
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.njNibPNp.vzUOf(cJRCommonNetworkCall, dialogInterface, i10);
            }
        });
        builder.show();
    }

    public static /* synthetic */ HTDmd gmzPK(View view, HTDmd hTDmd) {
        N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.dUI84() | HTDmd.VI3TfJlk.aXYSYCVY());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            int i10 = marginLayoutParams.topMargin;
            int i11 = n1vNRFSdOsx7Pl0E.aXYSYCVY;
            if (i10 != i11) {
                marginLayoutParams.topMargin = i11;
                view.setLayoutParams(marginLayoutParams);
            }
        }
        return hTDmd;
    }

    public static /* synthetic */ HTDmd ldrPnFf5(View view, HTDmd hTDmd) {
        int iMax = Math.max(hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K()).zDWsfFRp, hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.osx7Pl0E()).zDWsfFRp);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams != null && layoutParams.bottomMargin != iMax) {
            layoutParams.bottomMargin = iMax;
            view.setLayoutParams(layoutParams);
        }
        return hTDmd;
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(W7Cnq5.osx7Pl0E(context));
    }

    public final /* synthetic */ void c7YX1WU9(NetworkCustomError networkCustomError) {
        if (networkCustomError != null) {
            if (networkCustomError.getMessage() != null && networkCustomError.getMessage().equalsIgnoreCase("parsing_error")) {
                Lx1jI.dalcauvV(this, networkCustomError.getUrl(), String.valueOf(networkCustomError.getStatusCode()));
                return;
            }
            Lx1jI.iu8f9oI(this, getResources().getString(R.string.network_error_heading), getResources().getString(R.string.network_error_message) + " " + networkCustomError.getUrl());
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableUiInteraction() {
        fdmP9GD(true);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void enableUiInteraction() {
        fdmP9GD(false);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.STATUS_BAR;
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, final NetworkCustomError networkCustomError) {
        if (isFinishing()) {
            return;
        }
        jjhZYMmG(false);
        this.vo5p9AUA.setVisibility(8);
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) getSupportFragmentManager().iQPti(RFQ3AA8.class.getSimpleName());
        if (rfq3aa8 != null) {
            rfq3aa8.closeBottomSheet();
            rfq3aa8.zLvhw(rfq3aa8.unpHX);
        }
        getString(R.string.network_error_message);
        networkCustomError.getUrl();
        if (networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 403) {
            UvR31Td.wtGiK9b(this, null, null, networkCustomError, false, true);
        } else if (networkCustomError.getMessage() == null || UvR31Td.ivfTYNl(this, networkCustomError)) {
            p778zm.RFQ3AA8 rfq3aa9 = new p778zm.RFQ3AA8();
            rfq3aa9.setMSavedCardList(new ArrayList<>());
            xDFeab8G(rfq3aa9);
        } else {
            runOnUiThread(new Runnable() { // from class: ym.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.c7YX1WU9(networkCustomError);
                }
            });
        }
        new PublicKeyRequest().executePTCRequest(this);
    }

    public final void i2VlO() {
        byte b10 = this.njNibPNp;
        if (b10 == 0) {
            jjhZYMmG(true);
        } else if (b10 == 2) {
            Lx1jI.iu8f9oI(this, getResources().getString(R.string.savedcard_error_heading), getResources().getString(R.string.savedcard_error_message));
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public boolean isUIEnable() {
        return !this.xINpNt2d;
    }

    public final /* synthetic */ void jac3rpKK(RFQ3AA8 rfq3aa8, boolean z10) {
        enableUiInteraction();
        if (rfq3aa8.lw3QOa == null) {
            tsE7SX(rfq3aa8.c7YX1WU9);
        } else {
            rfq3aa8.closeBottomSheet();
        }
        if (z10) {
            runOnUiThread(new Runnable() { // from class: ym.U080F
                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException {
                    this.njNibPNp.unpHX();
                }
            });
        }
        if (rfq3aa8.lw3QOa != null) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_EXISTING_CARD, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_EXISTING_PAYMMENT_FAILED));
        } else {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_NEW_CARD, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_ADD_NEW_CARD_PAYMENT_FAILED));
        }
        rfq3aa8.lw3QOa = null;
    }

    public final void jjhZYMmG(boolean z10) {
        if (this.vo5p9AUA == null || isFinishing()) {
            return;
        }
        if (z10) {
            this.vo5p9AUA.setVisibility(0);
        } else {
            this.vo5p9AUA.setVisibility(8);
        }
    }

    @Override // net.one97.paytm.savedPaymentItem.RFQ3AA8.N1vNRFSd
    public void lRish() {
        this.fdmP9GD.postDelayed(new Runnable() { // from class: ym.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.tEbMphw();
            }
        }, 5L);
    }

    public final void nhkrxQ() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH, 9)));
        map.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_PAYMENT_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL));
        map.put(SDKConstants.GTM_KEY_PG_SCS_IS_VAULT_SEPARATION_REQUIRED, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.GTM_KEY_PG_SCS_IS_VAULT_SEPARATION_REQUIRED, 1)));
        map.put(SDKConstants.GTM_KEY_PREF_PK_TIME_DAYS, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.GTM_KEY_PREF_PK_TIME_DAYS, 7)));
        map.put(SDKConstants.GTM_KEY_PREF_ENC_ENABLE, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.GTM_KEY_PREF_ENC_ENABLE, true)));
        map.put(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, ""));
        map.put(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, ""));
        DirectPaymentBL.getInstance().setGTMStringValues(map);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 104) {
            tsE7SX(SavedCardVault.OCL);
            return;
        }
        if (i10 == InstrumentActivity.PAYACTIVITY_REQUEST_CODE) {
            rNBr2J6(i11 == SDKConstants.SHOW_ALERT);
        } else if (i10 == 3 && i11 == -1) {
            tsE7SX(SavedCardVault.OCL);
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof p778zm.RFQ3AA8) {
            this.njNibPNp = (byte) 1;
            xDFeab8G((p778zm.RFQ3AA8) iJRPaytmDataModel);
        } else if (iJRPaytmDataModel instanceof p778zm.AAnYcst) {
        }
        new PublicKeyRequest().executePTCRequest(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.xINpNt2d) {
            return;
        }
        RFQ3AA8 rfq3aa8QLTwSRg = qLTwSRg();
        if (rfq3aa8QLTwSRg == null || rfq3aa8QLTwSRg.oTNo2() == null) {
            super.onBackPressed();
        } else {
            rfq3aa8QLTwSRg.closeBottomSheet();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ZIAa4n.eLbhX59K(getWindow(), false);
        setContentView(R.layout.activity_saved_payment);
        SdkThemeUtils.applyStatusBar(this);
        int iEszJ2B0a = XbU7b.eszJ2B0a.eszJ2B0a(this, R.attr.surface1, fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.white));
        getWindow().setBackgroundDrawable(new ColorDrawable(iEszJ2B0a));
        Lx1jI.uYRSwDm(this);
        setSupportActionBar((Toolbar) findViewById(R.id.toolbar));
        getSupportActionBar().sMxPLer(true);
        this.gmzPK = (RelativeLayout) findViewById(R.id.rl_ps_parent);
        this.zYD7SXW6 = (CoordinatorLayout) findViewById(R.id.coordinate_layout);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.header);
        collapsingToolbarLayout.setTitle(getString(R.string.saved_payment_method));
        collapsingToolbarLayout.setContentScrimColor(iEszJ2B0a);
        this.fdmP9GD = (NestedScrollView) findViewById(R.id.nested_scroll_view);
        this.vo5p9AUA = (RelativeLayout) findViewById(R.id.lyt_progress_bar);
        xINpNt2d();
        nhkrxQ();
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) getSupportFragmentManager().iQPti(RFQ3AA8.class.getSimpleName());
        if (rfq3aa8 == null) {
            rfq3aa8 = new RFQ3AA8();
            rfq3aa8.setArguments(new Bundle());
        }
        getSupportFragmentManager().rtsRj().n84TFkA9(R.id.activity_profile_lyt_frame, rfq3aa8, RFQ3AA8.class.getSimpleName()).zPJpxWz();
        tsE7SX(SavedCardVault.OCL);
        i2VlO();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void onPaymentFailed(String str, String str2, TransactionProcessor transactionProcessor) {
        rNBr2J6(true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    public RFQ3AA8 qLTwSRg() {
        return (RFQ3AA8) getSupportFragmentManager().iQPti(RFQ3AA8.class.getSimpleName());
    }

    public final void rNBr2J6(final boolean z10) {
        final RFQ3AA8 rfq3aa8 = (RFQ3AA8) getSupportFragmentManager().iQPti(RFQ3AA8.class.getSimpleName());
        if (rfq3aa8 != null) {
            new Handler().postDelayed(new Runnable() { // from class: ym.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.jac3rpKK(rfq3aa8, z10);
                }
            }, GTMLoader.pGHyP().r5PETn(SDKConstants.KEY_GTM_DELAY_COFT_PENNY_DROP_TRANSACTION, SprintConfig.DEFAULT_CACHE_TIMEOUT));
        }
    }

    @Override // net.one97.paytm.savedPaymentItem.RFQ3AA8.N1vNRFSd
    public void rxiMtKDl(SavedCardVault savedCardVault) {
        tsE7SX(savedCardVault);
    }

    public void sRtu3PUY() {
        if (getWindow() == null) {
            return;
        }
        ZIAa4n.eLbhX59K(getWindow(), false);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.fl_grid_bottomsheet);
        if (frameLayout != null) {
            B7egvu.oG3PNj(frameLayout, new RNKsLmd() { // from class: ym.VVpVRy
                @Override // androidx.core.view.RNKsLmd
                public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                    return AJRSavedPaymentActivity.ldrPnFf5(view, hTDmd);
                }
            });
            B7egvu.e13FQ6(frameLayout);
        }
    }

    public final /* synthetic */ void tEbMphw() {
        this.fdmP9GD.mTWLV(0);
        this.fdmP9GD.m7KrVcu(0, 0);
        this.fdmP9GD.rJCQt16(33);
    }

    public void tsE7SX(SavedCardVault savedCardVault) {
        if (p480pl.MY3jR.mTWLV()) {
            NativeSdkGtmLoader.setServerUrl(Server.STAGING);
        } else {
            NativeSdkGtmLoader.setServerUrl(Server.PRODUCTION);
        }
        if (!p497q7.LNd998w.dhljW(this)) {
            gWHlGdCk(p601tl.LNd998w.aXYSYCVY(this, ytgMq(savedCardVault), this, null, null, CJRCommonNetworkCall.MethodType.GET, null, new p778zm.RFQ3AA8(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT));
            return;
        }
        HashMap map = new HashMap();
        String strYtgMq = ytgMq(savedCardVault);
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put(SDKConstants.CLIENT_ID, "C11");
            jSONObject2.put(SDKConstants.VERSION, "v1");
            jSONObject2.put("channelId", "WAP");
            jSONObject2.put("tokenType", SDKConstants.SSO);
            jSONObject2.put("token", O0DWnU.oZ7qYn(this));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("userId", p497q7.LNd998w.gOqrBax(this));
            jSONObject.put(PGzD6265.eszJ2B0a, jSONObject2);
            jSONObject.put(PGzD6265.aXYSYCVY, jSONObject3);
        } catch (JSONException e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        p601tl.LNd998w.aXYSYCVY(this, strYtgMq, this, null, map, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new p778zm.RFQ3AA8(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public final /* synthetic */ void unpHX() throws IllegalAccessException {
        new TopSnackbar().showSaveNewCardSnackBar(this.gmzPK, getString(R.string.ps_your_card_is_not_successfully_secured), 10000L, Integer.valueOf(R.color.pg_background_negative_strong), null);
    }

    public final /* synthetic */ void vzUOf(CJRCommonNetworkCall cJRCommonNetworkCall, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCall.performNetworkRequest();
        } else {
            gWHlGdCk(cJRCommonNetworkCall);
        }
    }

    public void xDFeab8G(p778zm.RFQ3AA8 rfq3aa8) {
        if (this.njNibPNp == 1) {
            jjhZYMmG(false);
        }
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(RFQ3AA8.class.getSimpleName());
        if (fragmentIQPti instanceof RFQ3AA8) {
            ((RFQ3AA8) fragmentIQPti).yx4qN1St(rfq3aa8);
        }
    }

    public final void xINpNt2d() {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        View viewFindViewById = findViewById(android.R.id.content);
        B7egvu.oG3PNj(viewFindViewById, new RNKsLmd() { // from class: ym.Bv3FS
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return AJRSavedPaymentActivity.gmzPK(view, hTDmd);
            }
        });
        B7egvu.e13FQ6(viewFindViewById);
    }

    public void xnFvJEz() {
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.fl_grid_bottomsheet);
        if (frameLayout != null) {
            B7egvu.oG3PNj(frameLayout, null);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams != null && layoutParams.bottomMargin != 0) {
                layoutParams.bottomMargin = 0;
                frameLayout.setLayoutParams(layoutParams);
            }
        }
        if (getWindow() != null) {
            ZIAa4n.eLbhX59K(getWindow(), false);
        }
    }

    public final String ytgMq(SavedCardVault savedCardVault) {
        String settingSavedCardNewUrl = NativeSdkGtmLoader.getSettingSavedCardNewUrl();
        boolean zMK94T = GTMLoader.pGHyP().mK94T(SDKConstants.KEY_GTM_PS_PENNY_DROP_RETURN_TOKEN, true);
        try {
            String string = Uri.parse(settingSavedCardNewUrl).buildUpon().appendQueryParameter("returnToken", zMK94T + "").build().toString();
            return GTMLoader.pGHyP().pIeOLUO0(SDKConstants.GTM_KEY_PG_SCS_IS_VAULT_SEPARATION_REQUIRED, 1) != 1 ? Uri.parse(string).buildUpon().appendQueryParameter(SDKConstants.KEY_VAULT_IDENTIFIER, savedCardVault.name()).build().toString() : Uri.parse(string).buildUpon().appendQueryParameter(SDKConstants.KEY_VAULT_IDENTIFIER, "ALL").build().toString();
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
            return null;
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableUpiWalletPayOption() {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void enableUiAndHidePaymentsLoader() {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableSelectedUpiPayOption(String str) {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void wrongPinEnteredListener(UpiCheckStatusResponse upiCheckStatusResponse) {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void showUpiEncouragementStrip(boolean z10, String str, boolean z11, String str2, UpiEncouragementStripListener upiEncouragementStripListener) {
    }
}
