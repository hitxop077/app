package p503qe;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.R;
import net.one97.paytm.TransparentClearCacheRequestActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRLocaleData;
import net.one97.paytm.common.entity.LangEntity;
import net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.locale.storage.LocaleDBContract;
import net.one97.paytm.locale.storage.LocaleDBQuery;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.YcaGN;
import p497q7.BgOcqi;
import p497q7.IJQvNt;
import p497q7.LNd998w;
import p497q7.SFMiYa;
import p533re.N1vNRFSd;
import p563se.GU39Hcg;
import p563se.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class HicDZW implements N1vNRFSd.RFQ3AA8, PaytmCommonApiListener {
    public static volatile Lx1jI lw3QOa = new Lx1jI();
    public static String qLTwSRg;
    public boolean bBHqyf;
    public AAnYcst cOkM2;
    public String fdmP9GD;
    public N1vNRFSd gmzPK;
    public long i2VlO;
    public final JQAVH njNibPNp;
    public Handler pz7TsV;
    public PaytmDebugDeeplinkHandler.DebuggingRequest sRtu3PUY;
    public Activity vo5p9AUA;
    public HandlerThread vskcqLTQ;
    public String xINpNt2d;
    public FragmentManager zYD7SXW6;
    public String zigsCJW;
    public volatile boolean ca3iT = false;
    public volatile boolean xnFvJEz = false;
    public volatile int ytgMq = 0;
    public Handler dNE3s = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public interface AAnYcst {
        void eszJ2B0a(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class MY3jR implements DialogInterface.OnClickListener {
        public final /* synthetic */ Activity njNibPNp;
        public final /* synthetic */ CJRCommonNetworkCall vo5p9AUA;

        public MY3jR(Activity activity, CJRCommonNetworkCall cJRCommonNetworkCall) {
            this.njNibPNp = activity;
            this.vo5p9AUA = cJRCommonNetworkCall;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (LNd998w.dhljW(this.njNibPNp)) {
                this.vo5p9AUA.performNetworkRequest();
            } else {
                HicDZW.this.d3penA(this.njNibPNp, this.vo5p9AUA);
            }
        }
    }

    public HicDZW(AAnYcst aAnYcst, Activity activity, JQAVH jqavh) {
        this.vo5p9AUA = activity;
        this.njNibPNp = jqavh;
        this.cOkM2 = aAnYcst;
    }

    public static void ceTXybVl(String str) {
        qLTwSRg = str;
    }

    public static void rJCQt16() {
        lw3QOa = new Lx1jI();
    }

    @Override // re.N1vNRFSd.RFQ3AA8
    public void aXYSYCVY(String str) {
        rJCQt16();
        this.ca3iT = false;
        N1vNRFSd n1vNRFSd = this.gmzPK;
        if (n1vNRFSd != null) {
            n1vNRFSd.nZA6mbkU(N1vNRFSd.EnumC2218N1vNRFSd.LOADING);
        }
        uTIfLNK0(str);
    }

    public final /* synthetic */ void bsO5Vo(String str) {
        nyeBEo(str);
        wtGiK9b(str);
        myMyVU(true);
    }

    public final /* synthetic */ void c1pvtY(DialogInterface dialogInterface) {
        this.dNE3s.post(new Runnable() { // from class: qe.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.sMxPLer();
            }
        });
    }

    public void d3penA(Activity activity, CJRCommonNetworkCall cJRCommonNetworkCall) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(activity.getResources().getString(R.string.no_connection));
        builder.setMessage(activity.getResources().getString(R.string.no_internet));
        builder.setPositiveButton(activity.getResources().getString(R.string.network_retry_yes), new MY3jR(activity, cJRCommonNetworkCall));
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: qe.N1vNRFSd
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.njNibPNp.c1pvtY(dialogInterface);
            }
        });
        builder.setCancelable(true);
        builder.show();
    }

    public final /* synthetic */ void eImdmIyv() {
        if (this.ytgMq < 40) {
            f4bPf();
        }
    }

    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public final void rtsRj(CJRLocaleData cJRLocaleData) {
        boolean z10;
        ArrayList<LangEntity> arrayList = new ArrayList<>();
        if (cJRLocaleData != null) {
            arrayList = cJRLocaleData.getData();
            z10 = cJRLocaleData.hasNext;
        } else {
            z10 = false;
        }
        final int languageIdFromLocale = LocaleDBContract.getLanguageIdFromLocale(this.fdmP9GD);
        if (arrayList != null) {
            this.xnFvJEz = true;
            LocaleDBQuery.getDB().saveData(languageIdFromLocale, arrayList, (N1vNRFSd.LNd998w) null);
            this.xnFvJEz = false;
            if (this.ca3iT) {
                return;
            }
            if (z10) {
                lw3QOa.aXYSYCVY();
                uTIfLNK0(this.fdmP9GD);
                return;
            }
            if (this.sRtu3PUY != null && this.bBHqyf) {
                GU39Hcg.eszJ2B0a.aXYSYCVY();
                Resources resources = this.vo5p9AUA.getResources();
                if (resources instanceof U080F) {
                    ((U080F) resources).zDWsfFRp().oZ7qYn();
                }
                Boolean bool = Boolean.TRUE;
                if (bool.equals(this.sRtu3PUY.getForceRefresh())) {
                    PaytmDebugDeeplinkHandler.eszJ2B0a.d3penA(this.vo5p9AUA.getApplicationContext(), this.sRtu3PUY.getDeeplink(), null, bool, bool, "forcing screen refresh");
                    this.dNE3s.post(new Runnable() { // from class: qe.XbU7b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.oyaOvpOs();
                        }
                    });
                } else {
                    PaytmDebugDeeplinkHandler.eszJ2B0a.d3penA(this.vo5p9AUA.getApplicationContext(), this.sRtu3PUY.getDeeplink(), null, Boolean.FALSE, bool, "Localisation cache refreshed, screen not forcefully refreshed");
                }
            }
            this.dNE3s.post(new Runnable() { // from class: qe.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.n84TFkA9(languageIdFromLocale);
                }
            });
        }
    }

    public void egsKh(String str) {
        this.xINpNt2d = str;
    }

    @Override // re.N1vNRFSd.RFQ3AA8
    public void eszJ2B0a(String str) {
        AAnYcst aAnYcst = this.cOkM2;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a(false);
        }
        qLLw0g();
    }

    public void f4bPf() {
        if (this.ytgMq < 40) {
            this.ytgMq++;
        }
        N1vNRFSd n1vNRFSd = this.gmzPK;
        if (n1vNRFSd != null && n1vNRFSd.isVisible()) {
            this.gmzPK.sxFvHXY(this.ytgMq);
        }
        if (this.ytgMq >= 40 || this.ca3iT || this.vo5p9AUA.isFinishing()) {
            return;
        }
        this.dNE3s.postDelayed(new Runnable() { // from class: qe.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.eImdmIyv();
            }
        }, 20L);
    }

    public void fk0tr(final String str) {
        if (!LNd998w.dhljW(CJRJarvisApplication.getAppContext())) {
            AAnYcst aAnYcst = this.cOkM2;
            if (aAnYcst != null) {
                aAnYcst.eszJ2B0a(false);
                return;
            }
            return;
        }
        this.ca3iT = false;
        this.i2VlO = LocaleDBQuery.getLastUpdatedTimeStamp(LocaleDBContract.getLanguageIdFromLocale(str));
        this.fdmP9GD = str;
        long jYxejkub = yxejkub();
        if (this.sRtu3PUY == null && System.currentTimeMillis() < this.i2VlO + jYxejkub && !LocaleDBQuery.isToUpdateLangByPush()) {
            if (this.bBHqyf) {
                return;
            }
            if (!jAM6dcNA(str)) {
                q1ORKN(str);
            }
            this.dNE3s.postDelayed(new Runnable() { // from class: qe.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.bsO5Vo(str);
                }
            }, 50L);
            return;
        }
        rJCQt16();
        this.zigsCJW = uYRSwDm(this.i2VlO, SFMiYa.TIME_FORMAT_MSGID);
        if (this.bBHqyf) {
            uTIfLNK0(str);
            return;
        }
        if (!IJQvNt.aXYSYCVY(this.xINpNt2d) && this.xINpNt2d.equalsIgnoreCase(str) && !LNd998w.dhljW(this.vo5p9AUA)) {
            myMyVU(true);
        } else if (this.xnFvJEz) {
            Activity activity = this.vo5p9AUA;
            Toast.makeText(activity, activity.getString(R.string.please_wait), 0).show();
        } else {
            q1ORKN(str);
            uTIfLNK0(str);
        }
    }

    public void gA0EO(PaytmDebugDeeplinkHandler.DebuggingRequest debuggingRequest) {
        this.sRtu3PUY = debuggingRequest;
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        Activity activity;
        NetworkResponse networkResponse;
        LocaleDBQuery.savePushReceivedToUpdateLang(false);
        if (!this.bBHqyf) {
            myMyVU(false);
        }
        if (this.sRtu3PUY == null || (activity = this.vo5p9AUA) == null) {
            return;
        }
        int i11 = (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null) ? -1 : networkResponse.statusCode;
        PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler = PaytmDebugDeeplinkHandler.eszJ2B0a;
        Context applicationContext = activity.getApplicationContext();
        String strEszJ2B0a = this.sRtu3PUY.getDeeplink();
        Boolean bool = Boolean.FALSE;
        paytmDebugDeeplinkHandler.d3penA(applicationContext, strEszJ2B0a, null, bool, bool, "localisation api error: " + i11);
    }

    public final boolean jAM6dcNA(String str) {
        String strELbhX59K = BgOcqi.eLbhX59K(this.vo5p9AUA);
        if (IJQvNt.aXYSYCVY(strELbhX59K)) {
            return false;
        }
        return strELbhX59K.equalsIgnoreCase(str);
    }

    public void jdF33N(FragmentManager fragmentManager) {
        this.zYD7SXW6 = fragmentManager;
    }

    public final /* synthetic */ Unit mK94T(boolean z10) {
        if (!z10) {
            this.gmzPK.kizXFy();
            return null;
        }
        N1vNRFSd n1vNRFSd = this.gmzPK;
        if (n1vNRFSd != null) {
            n1vNRFSd.awwDYus();
            this.gmzPK.dismissAllowingStateLoss();
        }
        AAnYcst aAnYcst = this.cOkM2;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a(true);
        }
        this.njNibPNp.eszJ2B0a(true, false);
        return null;
    }

    public final void mTWLV() {
        HandlerThread handlerThread = new HandlerThread(HicDZW.class.getName(), 5);
        this.vskcqLTQ = handlerThread;
        handlerThread.start();
        this.pz7TsV = new Handler(this.vskcqLTQ.getLooper());
        if (this.dNE3s == null) {
            this.dNE3s = new Handler(Looper.getMainLooper());
        }
    }

    public void myMyVU(final boolean z10) {
        net.one97.paytm.phoenix.MY3jR.eszJ2B0a.osx7Pl0E(2500L, new Function0() { // from class: qe.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.njNibPNp.mK94T(z10);
            }
        });
    }

    public final /* synthetic */ void n84TFkA9(int i10) {
        if (!this.bBHqyf) {
            GU39Hcg.eszJ2B0a.aXYSYCVY();
            myMyVU(true);
            nyeBEo(this.fdmP9GD);
            wtGiK9b(this.fdmP9GD);
        }
        LocaleDBQuery.saveLastUpdatedTimeStamp(i10);
        LocaleDBQuery.getDB().insertLanguageAndServiceIdTimestamp(this.fdmP9GD, LocaleDBContract.DEFAULT_SERVICE_ID);
    }

    public void nyeBEo(String str) {
        this.xINpNt2d = str;
        CPitRVD.eszJ2B0a(this.vo5p9AUA.getApplicationContext()).wtGiK9b(SFMiYa.USER_SET_LANGUAGE, Resources.getSystem().getConfiguration().locale.getLanguage(), false);
        Resources.getSystem().getConfiguration().locale.getLanguage();
        BgOcqi.qLLw0g(this.vo5p9AUA, str);
        if (!this.bBHqyf) {
            Bv3FS.ivfTYNl(this.vo5p9AUA, str);
            Activity activity = this.vo5p9AUA;
            Bv3FS.osx7Pl0E(activity, Bv3FS.aXYSYCVY(activity));
        }
        p624ud.AAnYcst.eszJ2B0a.oZ7qYn(true);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        if (this.ca3iT) {
            return;
        }
        LocaleDBQuery.savePushReceivedToUpdateLang(false);
        if (iJRPaytmDataModel instanceof CJRLocaleData) {
            final CJRLocaleData cJRLocaleData = (CJRLocaleData) iJRPaytmDataModel;
            String str = cJRLocaleData.ERROR;
            String str2 = cJRLocaleData.ERROR;
            if (str2 == null) {
                if (this.pz7TsV == null) {
                    mTWLV();
                }
                this.ytgMq = 40;
                f4bPf();
                this.pz7TsV.post(new Runnable() { // from class: qe.MY3jR
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.rtsRj(cJRLocaleData);
                    }
                });
                return;
            }
            boolean z10 = "514".equals(str2) || ("516".equals(cJRLocaleData.ERROR) && "en".equalsIgnoreCase(this.fdmP9GD));
            if (!this.bBHqyf) {
                if (!z10) {
                    this.njNibPNp.eszJ2B0a(true, false);
                    myMyVU(false);
                    return;
                } else {
                    myMyVU(true);
                    nyeBEo(this.fdmP9GD);
                    wtGiK9b(this.fdmP9GD);
                    return;
                }
            }
            if (this.sRtu3PUY == null || z10) {
                return;
            }
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler = PaytmDebugDeeplinkHandler.eszJ2B0a;
            Context applicationContext = this.vo5p9AUA.getApplicationContext();
            String strEszJ2B0a = this.sRtu3PUY.getDeeplink();
            Boolean bool = Boolean.FALSE;
            paytmDebugDeeplinkHandler.d3penA(applicationContext, strEszJ2B0a, null, bool, bool, "localisation api error: " + cJRLocaleData.MESSAGE);
        }
    }

    public final /* synthetic */ void oyaOvpOs() {
        Activity activity = this.vo5p9AUA;
        if (activity instanceof AJRMainActivity) {
            ((AJRMainActivity) activity).dmQvF(true);
            return;
        }
        if (activity instanceof TransparentClearCacheRequestActivity) {
            Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(activity);
            intentELbhX59K.setFlags(67108864);
            intentELbhX59K.putExtra("key_restart_AjrMainActivity", true);
            this.vo5p9AUA.startActivity(intentELbhX59K);
            this.vo5p9AUA.finish();
        }
    }

    public final void q1ORKN(String str) {
        if (this.gmzPK == null) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            this.gmzPK = n1vNRFSd;
            n1vNRFSd.zQo6G(this);
            this.gmzPK.setCancelable(false);
            Bundle bundle = new Bundle();
            bundle.putString("languageCode", str);
            this.gmzPK.setArguments(bundle);
            UvR31Td uvR31TdRtsRj = this.zYD7SXW6.rtsRj();
            N1vNRFSd n1vNRFSd2 = this.gmzPK;
            uvR31TdRtsRj.ivfTYNl(n1vNRFSd2, n1vNRFSd2.getTag()).qLLw0g();
        }
    }

    public final void qLLw0g() {
        this.ca3iT = true;
        N1vNRFSd n1vNRFSd = this.gmzPK;
        if (n1vNRFSd != null) {
            n1vNRFSd.awwDYus();
            this.gmzPK.dismissAllowingStateLoss();
        }
    }

    public final /* synthetic */ void sMxPLer() {
        myMyVU(false);
    }

    public final void uTIfLNK0(String str) {
        if (this.vo5p9AUA.isFinishing() || this.ca3iT) {
            return;
        }
        this.ytgMq = 0;
        f4bPf();
        this.fdmP9GD = str;
        String str2 = GTMLoader.pGHyP().nZaGFW() + "&language=" + str + "-IN&page=" + lw3QOa.eszJ2B0a() + "&pageSize=" + SDKConstants.DEFAULT_TIMEOUT_15;
        if (this.i2VlO != 0 && this.sRtu3PUY == null) {
            str2 = str2 + "&timestamp=" + this.zigsCJW;
        }
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.setContext(this.vo5p9AUA);
        cJRCommonNetworkCallBuilder.setUrl(str2);
        cJRCommonNetworkCallBuilder.setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
        cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.HOME);
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(this);
        cJRCommonNetworkCallBuilder.setModel(new CJRLocaleData());
        cJRCommonNetworkCallBuilder.setType(CJRCommonNetworkCall.MethodType.GET);
        cJRCommonNetworkCallBuilder.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuilder.setScreenName(HicDZW.class.getSimpleName());
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = cJRCommonNetworkCallBuilder.build();
        if (LNd998w.dhljW(this.vo5p9AUA)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
            return;
        }
        if (this.bBHqyf) {
            return;
        }
        d3penA(this.vo5p9AUA, cJRCommonNetworkCallBuild);
        AAnYcst aAnYcst = this.cOkM2;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a(false);
        }
    }

    public final String uYRSwDm(long j10, String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.ENGLISH);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j10);
            return simpleDateFormat.format(calendar.getTime());
        } catch (Exception unused) {
            return "";
        }
    }

    public final void wtGiK9b(String str) {
        Activity activity = this.vo5p9AUA;
        if (activity == null || activity.isFinishing() || !LNd998w.dhljW(this.vo5p9AUA) || this.bBHqyf) {
            return;
        }
        IJQvNt.aXYSYCVY(LNd998w.d3penA(this.vo5p9AUA));
    }

    public final long yxejkub() {
        long jR5PETn = GTMLoader.pGHyP().r5PETn("localeDataFetchDelayThreshold", 12L);
        return TimeUnit.HOURS.toMillis(jR5PETn >= 1 ? jR5PETn : 12L);
    }

    public void z3luKc(String str, boolean z10) {
        if (str.equalsIgnoreCase(qLTwSRg) && !LocaleDBQuery.isToUpdateLangByPush() && this.sRtu3PUY == null) {
            return;
        }
        if (this.sRtu3PUY == null) {
            ceTXybVl(str);
        }
        this.bBHqyf = z10;
        fk0tr(str);
    }

    public HicDZW(Activity activity, JQAVH jqavh) {
        this.vo5p9AUA = activity;
        this.njNibPNp = jqavh;
    }
}
