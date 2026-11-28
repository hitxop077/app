package p021ai.protectt.app.security.main;

import Bu.AfGFIA;
import Bu.CWlPQz9u;
import Bu.LNd998w;
import Bu.LksRT6;
import Bu.O0DWnU;
import Bu.PGzD6265;
import Bu.RFQ3AA8;
import Bu.RkdvoZ;
import Bu.UvR31Td;
import Bu.VI3TfJlk;
import Bu.W7Cnq5;
import Bu.XbU7b;
import Bu.ZKBAd;
import Ib.MY3jR;
import T9.AAnYcst;
import V9.CuakH3s9;
import Z9.ANa7XE;
import Z9.C0PPI;
import Z9.DrXCNOo9;
import Z9.Ic4QO;
import Z9.KeEzd6Yp;
import Z9.L6ItbIS;
import Z9.MwFCYRl;
import Z9.Ncz6mJ;
import Z9.WK4bFH;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.paytm.sprint.sdk.SprintConfig;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import klo.yui.bnm.LoggingService;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.DismissAlert;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p497q7.SFMiYa;
import tf9n8a5.CPitRVD;
import tf9n8a5.Ctz0A;
import tf9n8a5.O5Z56VT6;
import tf9n8a5.QChIE25g;
import vu.U080F;
import xu.N1vNRFSd;
import zu.AL02fFI;
import zu.D4KLUvX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N5ObrQe implements CWlPQz9u {
    public static Ic4QO b21f;
    public static boolean bjuYH;
    public static boolean cCFdJ;
    public static String dCfMKJGh;
    public static String drc1I;
    public static boolean esfD;
    public static boolean ewJcJR;
    public static final V8oir ex9atC;
    public static D4KLUvX fih7CMk;
    public static final ArrayList fpKzjeE6;
    public static boolean g7XfShe;
    public static final ArrayList gDixC;
    public static final AliKj1I gOvlLNo;
    public static String gZeCnsKO;
    public static AppProtecttInteractorContract.VulnerabilityCallBack geak;
    public static Qq2TyU2J hSmIs;
    public static AL02fFI hVQe;
    public static boolean hqct5;
    public static final ArrayList iAkQv61;
    public static final AliKj1I iTBbNIvs;
    public static Boolean ihliwny;
    public static N5ObrQe jEgI;
    public static List jSq7;
    public static final ArrayList jVotww;
    public static Boolean jg89;
    public static IDClkQ0 jy5Wq;
    public static boolean k5fMb4;
    public static Context lDX89;
    public static String lQFGBD;
    public static boolean m0dJLJ4;
    public static final ArrayList m3HE3A8F;
    public static long m4aa5ctU;
    public static Rule mF08x5;
    public static Boolean mKiB;
    public static String miZT;
    public static boolean moak7X0;
    public static volatile long mtSuTx;
    public static boolean o5piwL4;
    public static AppProtecttInteractorContract.MonitorEventNotified oGgjOmYz;
    public static boolean oWKBR;
    public static String ocNj;
    public static String oj9tly;
    public static Boolean p40js;
    public static boolean pCIH4;
    public static final AtomicBoolean qUqFYY;
    public static String qfRG;
    public static int qrcgs;
    public static List qsdkq6T;
    public static long quDsF;
    public static String r4NySYz7;
    public static boolean rAPBlpE;
    public static final CopyOnWriteArraySet rIzZLI;
    public static String rlMzNOjN;
    public static ChannelDetails sf5h;
    public static int t2Bo;
    public static ClientInfo tJtGp6b;
    public static String toknQ2;
    public static MY3jR trFkvRJ;
    public static final ArrayList tyOfme;
    public static String uNh1;
    public static AppProtecttInteractorContract.EventNotified uWCO1;
    public static final HashMap vSq6IVW;
    public static N5ObrQe vfj4A;
    public static boolean vgNhciv;
    public static int vmuH;
    public static boolean w0jNEBUB;
    public static boolean wETBUi;
    public static int wIiYl;
    public static final ArrayList wOqb;
    public static List wPAy;
    public static volatile AttestationResponse wcGR8U;
    public static final ArrayList weTnm;
    public static String wiUay;
    public static final AliKj1I x2vAwiG2;
    public static final AtomicBoolean xgRk6;
    public static int xqdx76rP;
    public static final AliKj1I xsLK;
    public static volatile boolean y6h7upOh;
    public static final ArrayList yEAdAh;
    public static int yfQ3r;
    public static boolean zEOlKnWY;
    public static boolean zTQU;
    public static ArrayList zdpdaY;
    public static final AliKj1I zp0Hv;
    public final Context ihueSqAL;
    public static final NVYHbAY zhrt = new NVYHbAY();
    public static final QLaNltKD yDLVZ = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY()));
    public static final CopyOnWriteArrayList vBdd = new CopyOnWriteArrayList();
    public static final CopyOnWriteArrayList jN7PT = new CopyOnWriteArrayList();
    public static final ArrayList rFDFpmYt = new ArrayList();

    static {
        new ArrayList();
        m3HE3A8F = new ArrayList();
        jVotww = new ArrayList();
        o5piwL4 = true;
        xgRk6 = new AtomicBoolean(false);
        pCIH4 = true;
        zdpdaY = new ArrayList();
        t2Bo = 1;
        fpKzjeE6 = new ArrayList();
        gZeCnsKO = "";
        gDixC = new ArrayList();
        iAkQv61 = new ArrayList();
        wOqb = new ArrayList();
        weTnm = new ArrayList();
        rIzZLI = new CopyOnWriteArraySet();
        uNh1 = "";
        vSq6IVW = new HashMap();
        toknQ2 = "";
        qfRG = "";
        ocNj = "";
        yEAdAh = new ArrayList();
        lQFGBD = "";
        ewJcJR = true;
        miZT = "";
        qUqFYY = new AtomicBoolean(false);
        zp0Hv = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        iTBbNIvs = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        gOvlLNo = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        x2vAwiG2 = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        xsLK = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        mtSuTx = 50000L;
        ex9atC = new V8oir();
        rlMzNOjN = "";
        tyOfme = new ArrayList();
        qsdkq6T = new ArrayList();
    }

    public N5ObrQe(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.ihueSqAL = application;
    }

    public static final void jy5Wq(Response response) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Ic4QO ic4QO = b21f;
        if (ic4QO != null) {
            ic4QO.wtGiK9b(response);
        }
    }

    public final void g7XfShe() {
        if (ewJcJR) {
            rFDFpmYt.clear();
            if (fih7CMk != null) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type ai.protectt.app.security.main.AppProtecttInteractorContractInternal.View");
                Intrinsics.checkNotNullParameter(this, "view");
                hVQe = new AL02fFI(this);
            }
            if (U080F.aXYSYCVY("", "app_protectt_custRefIdAPI").toString().length() > 0) {
                ClientInfo clientInfo = tJtGp6b;
                Intrinsics.checkNotNull(clientInfo);
                clientInfo.setCustRefId(U080F.aXYSYCVY("", "app_protectt_custRefIdAPI").toString());
            }
        }
    }

    public final void ihueSqAL(boolean z10, Runnable runnable) {
        int identifier;
        try {
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            if (StringsKt.equals(companion.getBaseAppFlavors(), "nonprod", true)) {
                Resources resources = NVYHbAY.yDLVZ().getResources();
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                identifier = resources.getIdentifier(nativeInteractor.str22(), nativeInteractor.str27(), NVYHbAY.yDLVZ().getPackageName());
            } else if (StringsKt.equals(companion.getBaseAppFlavors(), "prod", true)) {
                Resources resources2 = NVYHbAY.yDLVZ().getResources();
                NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
                identifier = resources2.getIdentifier(nativeInteractor2.str25(), nativeInteractor2.str27(), NVYHbAY.yDLVZ().getPackageName());
            } else {
                identifier = 0;
            }
            InputStream inputStreamOpenRawResource = NVYHbAY.yDLVZ().getResources().openRawResource(identifier);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            Ctz0A.aXYSYCVY(inputStreamOpenRawResource);
            if (runnable != null) {
                runnable.run();
            }
            yDLVZ(z10);
        } catch (Exception e10) {
            if (StringsKt.contains((CharSequence) e10.toString(), (CharSequence) "NotFoundException: File res/raw/feature", true) || StringsKt.contains((CharSequence) e10.toString(), (CharSequence) "NotFoundException: Resource ID #0x0", true)) {
                vgNhciv = true;
                String errorMessage = NativeInteractor.INSTANCE.str29();
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                SIEW.ihueSqAL(SearchTransactionHistory.SEARCH_REQUEST_CODE, errorMessage);
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                currentActivity.runOnUiThread(new Runnable() { // from class: jvw9lf70.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        N5ObrQe.ihueSqAL();
                    }
                });
            }
            new AAnYcst().eLbhX59K(NVYHbAY.yDLVZ(), KeEzd6Yp.zPJpxWz);
            LogUtil.INSTANCE.error("AppProtecttInteractor", ">>>>>>>>> Error:callJsonDecryption() " + e10, e10);
        }
    }

    public final void qrcgs(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lx1jI.zDWsfFRp(QChIE25g.njNibPNp, null, null, new LNd998w(this, activity, null, false), 3, null);
        LogUtil logUtil = LogUtil.INSTANCE;
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        logUtil.getClass();
        if (!Ncz6mJ.ivfTYNl && O5Z56VT6.zPJpxWz().zhrt) {
            OhhnIqrf ohhnIqrf = OhhnIqrf.njNibPNp;
            Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new XbU7b(null), 2, null);
            Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new XiI8A(this, null), 2, null);
            return;
        }
        try {
            if (geak != null) {
                CopyOnWriteArrayList copyOnWriteArrayList = jN7PT;
                Objects.toString(copyOnWriteArrayList);
                AppProtecttInteractorContract.VulnerabilityCallBack vulnerabilityCallBack = geak;
                if (vulnerabilityCallBack != null) {
                    vulnerabilityCallBack.onVulnerabilityReceive(copyOnWriteArrayList);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            e10.toString();
            logUtil2.getClass();
        }
    }

    public final void xqdx76rP(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Lx1jI.zDWsfFRp(yDLVZ, null, null, new RJVOmM0(response, this, null), 3, null);
    }

    public final void yDLVZ(final Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            String statusDesc = response.getStatusDesc();
            Intrinsics.checkNotNull(statusDesc);
            if (!StringsKt.contains((CharSequence) statusDesc, (CharSequence) "503", true)) {
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    currentActivity.runOnUiThread(new Runnable() { // from class: jvw9lf70.MY3jR
                        @Override // java.lang.Runnable
                        public final void run() {
                            N5ObrQe.jy5Wq(response);
                        }
                    });
                    return;
                }
                return;
            }
            LogUtil.error$default(LogUtil.INSTANCE, "AppProtecttInteractor", "Api failure happen set serverUnavailable" + new Gson().toJson(response), null, 4, null);
            Ncz6mJ.ivfTYNl = true;
            zhrt();
            Ncz6mJ.zlPyDfl("onError::" + new Gson().toJson(response));
            ihueSqAL(true);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", "onError: Error: " + e10, e10);
        }
    }

    public final void yfQ3r() {
        try {
            g7XfShe();
            if (O5Z56VT6.zPJpxWz().zhrt) {
                LogUtil.INSTANCE.getClass();
                Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new VI3TfJlk(this, null), 2, null);
            } else {
                Intrinsics.checkNotNullParameter("No Internet or Internet Disconnected", SFMiYa.KEY_SEATS_INFO);
                Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new O0DWnU("No Internet or Internet Disconnected", this, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", "ERROR" + e10, e10);
        }
    }

    public final void zhrt(List rules) {
        List<Rule> listSortedWith;
        Object next;
        if (rules != null) {
            Intrinsics.checkNotNullParameter(rules, "rules");
            listSortedWith = CollectionsKt.sortedWith(rules, ComparisonsKt.compareBy(Bu.AAnYcst.ihueSqAL, Bu.YcaGN.ihueSqAL));
        } else {
            listSortedWith = null;
        }
        try {
            List list = jSq7;
            if (list != null) {
                Intrinsics.checkNotNull(list);
                if (!list.isEmpty()) {
                    new Gson().toJson(jSq7);
                    if (listSortedWith != null) {
                        for (Rule rule : listSortedWith) {
                            List list2 = jSq7;
                            Intrinsics.checkNotNull(list2);
                            Iterator it2 = list2.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((Rule) next).getRuleid() != rule.getRuleid());
                            Rule rule2 = (Rule) next;
                            if (rule2 != null) {
                                LogUtil logUtil = LogUtil.INSTANCE;
                                rule.getTitle();
                                rule.getRuleid();
                                rule2.getRuleid();
                                logUtil.getClass();
                                rule.setMsg(rule2.getMsg());
                                rule.setTitle(rule2.getTitle());
                            } else {
                                LogUtil logUtil2 = LogUtil.INSTANCE;
                                rule.getTitle();
                                rule.getRuleid();
                                logUtil2.getClass();
                                rule.setMsg("Identified a threat with threat ID - " + rule.getRuleid() + ", Please contact the support team to know more details.");
                                rule.setTitle("Threat Identified");
                            }
                        }
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", "Error: " + e10, e10);
        }
        ihueSqAL(listSortedWith);
    }

    public final void jy5Wq(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            AppProtecttInteractor.INSTANCE.setCurrentActivity(activity);
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(activity);
            logUtil.getClass();
            ANa7XE.nyeBEo(activity, "RESUME");
            ANa7XE.mK94T(activity);
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new W7Cnq5(this, activity, null, xgRk6.getAndSet(false)), 2, null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", ">>>>>>>>>>>> onActivityResumed Error: " + e10, e10);
        }
    }

    public final void xqdx76rP(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LogUtil logUtil = LogUtil.INSTANCE;
        Objects.toString(activity);
        logUtil.getClass();
    }

    public final void xqdx76rP() {
        LogUtil.INSTANCE.getClass();
        Ncz6mJ.oyaOvpOs(233, null);
        CPitRVD cPitRVD = CPitRVD.eszJ2B0a;
        if (CPitRVD.aXYSYCVY != tf9n8a5.IDClkQ0.FRESH) {
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new Ncpmrysb(this, null), 2, null);
        }
        if (zEOlKnWY || !O5Z56VT6.zPJpxWz().zhrt) {
            return;
        }
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new Bu.MY3jR(this, null), 2, null);
    }

    public static final void yfQ3r(Response response) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Ic4QO ic4QO = b21f;
        if (ic4QO != null) {
            ic4QO.wtGiK9b(response);
        }
    }

    public final void jy5Wq() {
        if (Ncz6mJ.osx7Pl0E) {
            return;
        }
        try {
            ocNj = ocNj + "|Activity-C" + Ncz6mJ.aNB31q();
            Ncz6mJ.osx7Pl0E = true;
            long j10 = !Boolean.parseBoolean(U080F.aXYSYCVY(Boolean.FALSE, "app_protectt_handshake").toString()) ? 8000L : SprintConfig.DEFAULT_CACHE_TIMEOUT;
            new Timer().schedule(new AfGFIA(this, j10), j10);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", String.valueOf(e10), e10);
        }
    }

    public final void g7XfShe(final Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            response.getVulnerabilityCode();
            logUtil.getClass();
            Lx1jI.zDWsfFRp(yDLVZ, null, null, new ZKBAd(response, null), 3, null);
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.runOnUiThread(new Runnable() { // from class: jvw9lf70.AAnYcst
                    @Override // java.lang.Runnable
                    public final void run() {
                        N5ObrQe.yfQ3r(response);
                    }
                });
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", "Error: " + e10, e10);
        }
    }

    public final void yDLVZ(List list) {
        LogUtil logUtil = LogUtil.INSTANCE;
        list.size();
        logUtil.getClass();
        if (Intrinsics.areEqual(KeEzd6Yp.aXYSYCVY, "NOT_YET_START")) {
            Intrinsics.checkNotNullParameter("START", "<set-?>");
            KeEzd6Yp.aXYSYCVY = "START";
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new LksRT6(this, list, null), 2, null);
            return;
        }
        boolean z10 = KeEzd6Yp.eszJ2B0a;
    }

    public final void qrcgs(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            response.getVulnerabilityCode();
            logUtil.getClass();
            response.getVulnerabilityResponse();
            Lx1jI.zDWsfFRp(yDLVZ, null, null, new PGzD6265(response, null), 3, null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", "Error: " + e10, e10);
        }
    }

    public final void yDLVZ() {
        if (rAPBlpE) {
            return;
        }
        rAPBlpE = true;
        LogUtil.INSTANCE.getClass();
        if (ewJcJR) {
            yfQ3r();
        } else {
            Intrinsics.checkNotNullParameter("OfflineSDK Scan Start", SFMiYa.KEY_SEATS_INFO);
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new O0DWnU("OfflineSDK Scan Start", this, null), 2, null);
        }
    }

    public final void zhrt() {
        try {
            tf9n8a5.SFMiYa sFMiYa = tf9n8a5.SFMiYa.eszJ2B0a;
            Context applicationContext = this.ihueSqAL.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            sFMiYa.zDWsfFRp(applicationContext);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", "Error: " + e10, e10);
        }
    }

    public static void qrcgs() {
        if (ANa7XE.pGHyP()) {
            N1vNRFSd n1vNRFSd = CuakH3s9.akPTh9t;
            if (n1vNRFSd == null) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            Intrinsics.checkNotNull(n1vNRFSd);
            ArrayList arrayList = n1vNRFSd.fdmP9GD;
            LogUtil logUtil = LogUtil.INSTANCE;
            arrayList.size();
            new Gson().toJson(arrayList);
            logUtil.getClass();
            if (arrayList.isEmpty()) {
                return;
            }
            zdpdaY = arrayList;
            return;
        }
        Ic4QO ic4QO = b21f;
        Intrinsics.checkNotNull(ic4QO);
        if (ic4QO.oZ7qYn == null) {
            return;
        }
        Ic4QO ic4QO2 = b21f;
        Intrinsics.checkNotNull(ic4QO2);
        N1vNRFSd n1vNRFSd2 = ic4QO2.oZ7qYn;
        Intrinsics.checkNotNull(n1vNRFSd2);
        ArrayList arrayList2 = n1vNRFSd2.fdmP9GD;
        if (arrayList2.isEmpty()) {
            return;
        }
        zdpdaY = arrayList2;
    }

    public static final void zhrt(Response response) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Ic4QO ic4QO = b21f;
        if (ic4QO != null) {
            ic4QO.wtGiK9b(response);
        }
    }

    public final void yDLVZ(boolean z10) {
        try {
            if (z10) {
                if (Ncz6mJ.cn2fu()) {
                    LogUtil.INSTANCE.getClass();
                    yDLVZ();
                    Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), "BUILD_DATE");
                    Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), "BUILD_HASH");
                    return;
                }
                LogUtil.INSTANCE.getClass();
                return;
            }
            LogUtil.INSTANCE.getClass();
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new RkdvoZ(this, null), 2, null);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppProtecttInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void zhrt(Activity activity) {
        AlertDialog vulnerabilityAlert;
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(activity);
            logUtil.getClass();
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            if (t2Bo == 4001) {
                return;
            }
            int i10 = 0;
            if (!ANa7XE.pGHyP()) {
                Ic4QO ic4QO = b21f;
                Intrinsics.checkNotNull(ic4QO);
                ArrayList arrayList = (ArrayList) ic4QO.osx7Pl0E.get(activity.getLocalClassName());
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        DismissAlert dismissAlert = (DismissAlert) obj;
                        AlertDialog vulnerabilityAlert2 = dismissAlert.getVulnerabilityAlert();
                        if (vulnerabilityAlert2 != null && vulnerabilityAlert2.isShowing() && (vulnerabilityAlert = dismissAlert.getVulnerabilityAlert()) != null) {
                            vulnerabilityAlert.dismiss();
                        }
                    }
                    return;
                }
                return;
            }
            for (Map.Entry entry : CuakH3s9.oZ7qYn.entrySet()) {
                CharSequence charSequence = (CharSequence) entry.getKey();
                String name = activity.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.contains$default(charSequence, (CharSequence) name, false, 2, (Object) null) && ((BottomSheetDialog) entry.getValue()).isShowing()) {
                    ((BottomSheetDialog) entry.getValue()).dismiss();
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", ">>>>>>>>>>>> onActivityDestroyed: Error: " + e10, e10);
        }
    }

    public static final void ihueSqAL(N5ObrQe n5ObrQe, String str) {
        n5ObrQe.getClass();
        try {
            if (!Boolean.parseBoolean(U080F.aXYSYCVY(Boolean.FALSE, "app_protectt_handshake").toString())) {
                AL02fFI aL02fFI = hVQe;
                Intrinsics.checkNotNull(aL02fFI);
                aL02fFI.eszJ2B0a();
            } else {
                AL02fFI aL02fFI2 = hVQe;
                Intrinsics.checkNotNull(aL02fFI2);
                aL02fFI2.zDWsfFRp(NativeInteractor.INSTANCE.getGetpublickey(), str);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppProtecttInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void ihueSqAL(int i10, int i11, int i12) {
        int i13 = RFQ3AA8.eszJ2B0a;
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        companion.getBaseAppFlavors();
        if (companion.getTriggerCheck()) {
            return;
        }
        companion.setTriggerCheck(true);
        vfj4A = this;
        xqdx76rP = i12;
        jEgI = this;
        b21f = new Ic4QO(i10, i11);
        if ((this.ihueSqAL.getApplicationInfo().flags & 2) != 0) {
            yfQ3r = this.ihueSqAL.getApplicationInfo().flags & 2;
            g7XfShe = true;
            LogUtil.INSTANCE.getClass();
        } else {
            g7XfShe = false;
            NativeInteractor.INSTANCE.strV25();
            LogUtil.INSTANCE.getClass();
        }
        if (oWKBR && qUqFYY.compareAndSet(false, true) && !moak7X0) {
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new UvR31Td(this, null), 2, null);
        }
    }

    public final void yDLVZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LogUtil logUtil = LogUtil.INSTANCE;
        Objects.toString(activity);
        logUtil.getClass();
        ANa7XE.nyeBEo(activity, "PAUSE");
        ANa7XE.mK94T(activity);
        NVYHbAY.yDLVZ().stopService(new Intent(NVYHbAY.yDLVZ(), (Class<?>) LoggingService.class));
        if (t2Bo == 4001) {
            return;
        }
        qrcgs();
    }

    public final void zhrt(boolean z10) {
        Rule rule;
        Rule ruleGA0EO;
        if (!z10) {
            try {
                if (hVQe != null) {
                    Context contextYDLVZ = NVYHbAY.yDLVZ();
                    if (Ncz6mJ.qCP0O(contextYDLVZ) || Ncz6mJ.pGHyP(contextYDLVZ) || Ncz6mJ.sVizei(contextYDLVZ) == 1) {
                        AL02fFI aL02fFI = hVQe;
                        if (aL02fFI != null) {
                            aL02fFI.zPJpxWz();
                        }
                    }
                }
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("AppProtecttInteractor", "onNetworkAvailable failed: " + e10, e10);
                return;
            }
        }
        if (y6h7upOh) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            if (Ncz6mJ.pGHyP(NVYHbAY.yDLVZ()) && b21f != null && (ruleGA0EO = Ic4QO.gA0EO(24)) != null) {
                Ncz6mJ.xAepMXB(ruleGA0EO, "");
            }
        }
        if (b21f == null || (rule = Ic4QO.gA0EO(10)) == null) {
            return;
        }
        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
        Context context = NVYHbAY.yDLVZ();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C0PPI(rule, context, null), 3, null);
    }

    public final void ihueSqAL(ChannelDetails channelDetails) {
        Intrinsics.checkNotNullParameter(channelDetails, "channelDetails");
        LogUtil logUtil = LogUtil.INSTANCE;
        channelDetails.getBaseurl();
        logUtil.getClass();
        URL url = new URL(channelDetails.getBaseurl());
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        String baseurl = channelDetails.getBaseurl();
        Intrinsics.checkNotNull(baseurl);
        nativeInteractor.setBaseUrl(baseurl);
        String enckey = channelDetails.getEnckey();
        Intrinsics.checkNotNull(enckey);
        nativeInteractor.setGetGcmKey(enckey);
        String iv = channelDetails.getIv();
        Intrinsics.checkNotNull(iv);
        nativeInteractor.setGetIvKey(iv);
        String host = url.getHost();
        Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
        nativeInteractor.setSslEndPoint(host);
        String publickey = channelDetails.getPublickey();
        Intrinsics.checkNotNull(publickey);
        nativeInteractor.setGetpublickey(publickey);
        String exttrustpublickey = channelDetails.getExttrustpublickey();
        Intrinsics.checkNotNull(exttrustpublickey);
        nativeInteractor.setGetTrustpublickey(exttrustpublickey);
        String sslpublickey = channelDetails.getSslpublickey();
        String sslexpirydate = channelDetails.getSslexpirydate();
        if (sslpublickey != null && sslpublickey.length() != 0) {
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new Bu.SFMiYa(sslpublickey, sslexpirydate, null), 2, null);
        } else {
            m0dJLJ4 = true;
        }
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.util.List] */
    public final void ihueSqAL(List rules) {
        try {
            r4NySYz7 = "online";
            Intrinsics.checkNotNull("online");
            U080F.uTIfLNK0("online", "app_protectt_threatDetectedFlag");
            if (rules != null && !rules.isEmpty()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Intrinsics.checkNotNullParameter(rules, "rules");
                objectRef.element = CollectionsKt.sortedWith(rules, ComparisonsKt.compareBy(Bu.AAnYcst.ihueSqAL, Bu.YcaGN.ihueSqAL));
                HashMap map = MwFCYRl.aXYSYCVY;
                MwFCYRl mwFCYRlEszJ2B0a = WK4bFH.eszJ2B0a();
                List list = (List) objectRef.element;
                mwFCYRlEszJ2B0a.getClass();
                ?? AXYSYCVY = MwFCYRl.aXYSYCVY(list);
                objectRef.element = AXYSYCVY;
                wPAy = AXYSYCVY;
                for (Rule rule : AXYSYCVY) {
                    if (pu.MY3jR.eLbhX59K == null) {
                        pu.MY3jR.eLbhX59K = new pu.MY3jR();
                    }
                    pu.MY3jR mY3jR = pu.MY3jR.eLbhX59K;
                    Intrinsics.checkNotNull(mY3jR);
                    mY3jR.eszJ2B0a.put(Integer.valueOf(rule.getRuleid()), rule);
                }
                L6ItbIS l6ItbIS = L6ItbIS.eszJ2B0a;
                Context context = NVYHbAY.yDLVZ();
                Intrinsics.checkNotNullParameter(context, "context");
                L6ItbIS.eLbhX59K = context;
                if (L6ItbIS.eszJ2B0a == null) {
                    L6ItbIS.eszJ2B0a = new L6ItbIS();
                }
                L6ItbIS l6ItbIS2 = L6ItbIS.eszJ2B0a;
                Intrinsics.checkNotNull(l6ItbIS2);
                l6ItbIS2.oZ7qYn((List) objectRef.element);
                Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new Bu.QLaNltKD(objectRef, this, null), 2, null);
                return;
            }
            LogUtil.error$default(LogUtil.INSTANCE, "AppProtecttInteractor", "Server rule is empty", null, 4, null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", "Error: " + e10.getMessage(), e10);
        }
    }

    public final void ihueSqAL(boolean z10) {
        r4NySYz7 = SFMiYa.STORE_DISCOVERABILITY_OFFLINE;
        LogUtil.INSTANCE.getClass();
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new Bu.AliKj1I(z10, this, null), 2, null);
    }

    public static final void ihueSqAL() {
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        Ncz6mJ.rxiMtKDl(nativeInteractor.str1(), nativeInteractor.str29());
    }

    public static void ihueSqAL(final Response response) {
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new Runnable() { // from class: jvw9lf70.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    N5ObrQe.zhrt(response);
                }
            });
        }
    }

    public final void ihueSqAL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            companion.setCurrentActivity(activity);
            LogUtil logUtil = LogUtil.INSTANCE;
            Activity currentActivity = companion.getCurrentActivity();
            Objects.toString(activity);
            Objects.toString(currentActivity);
            logUtil.getClass();
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            if (t2Bo == 4001) {
                return;
            }
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            ArrayList list = new ArrayList();
            Intrinsics.checkNotNullParameter(list, "list");
            OhhnIqrf ohhnIqrf = OhhnIqrf.njNibPNp;
            Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new DrXCNOo9(list, null), 2, null);
            Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new Vb95l(activity, this, null), 2, null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtecttInteractor", ">>>>>>>>>>>> onActivityCreated Error: " + e10, e10);
        }
    }
}
