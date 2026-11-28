package p021ai.protectt.app.security.main;

import Bu.EY5bX;
import Bu.GMtmhHQ;
import Bu.GU39Hcg;
import Bu.I1KGSb0S;
import Bu.Jg4Z0Io9;
import Bu.JmXmcSi;
import Bu.UjGBKKw;
import Ib.MY3jR;
import T9.AAnYcst;
import U9.RFQ3AA8;
import V9.CuakH3s9;
import V9.D4KLUvX;
import Z9.ANa7XE;
import Z9.BcXKTU;
import Z9.DrXCNOo9;
import Z9.KeEzd6Yp;
import Z9.MYv3LMK;
import Z9.MwFCYRl;
import Z9.Ncz6mJ;
import Z9.S104V;
import Z9.WK4bFH;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.auth.AuthFlows;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;
import p497q7.SFMiYa;
import tf9n8a5.AliKj1I;
import tf9n8a5.I8loLBkM;
import tf9n8a5.MHwrO;
import tf9n8a5.O5Z56VT6;
import vu.LksRT6;
import vu.NUIvmoc;
import vu.U080F;
import vu.XbU7b;
import zu.AL02fFI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJL\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nJL\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0003J\u000e\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001c"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractor;", "", "application", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getApplication", "()Landroid/content/Context;", "clearAppDataFromDex", "", "msg", "", "initAppProtectt", "launcherActivityName", "alertViewLayout", "", "launcherIcon", "style", "buildType", "dialogType", "buildFlavour", "buildTime", "initOfflineProtecttSDK", "isConnectedToInternetCall", "", "context", "skipVulnerableRuleId", "ruleId", "Companion", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppProtecttInteractor {
    private static Activity currentActivity;
    private static boolean triggerCheck;
    private final Context application;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String BaseAppFlavors = "";
    private static List<Activity> addRunningActivity = new CopyOnWriteArrayList();
    private static final Qq2TyU2J eventa = Lx1jI.eszJ2B0a(N5ObrQe.zp0Hv);
    private static final Qq2TyU2J eventb = Lx1jI.eszJ2B0a(N5ObrQe.iTBbNIvs);
    private static final Qq2TyU2J eventc = Lx1jI.eszJ2B0a(N5ObrQe.gOvlLNo);
    private static final Qq2TyU2J eventd = Lx1jI.eszJ2B0a(N5ObrQe.x2vAwiG2);
    private static final Qq2TyU2J evente = Lx1jI.eszJ2B0a(N5ObrQe.xsLK);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J'\u0010&\u001a\u00020\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010)\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001b\u00109\u001a\u00020\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b07¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00062\u0006\u0010@\u001a\u00020?H\u0007¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0000H\u0007¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u000b¢\u0006\u0004\bF\u0010GJ%\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010H\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010JJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010KJ\u0015\u0010O\u001a\u00020N2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u001a¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u001a¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\u0006¢\u0006\u0004\bV\u0010\u0003J\u0015\u0010Y\u001a\u00020\u00062\u0006\u0010X\u001a\u00020W¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\u00020\u00062\u0006\u0010X\u001a\u00020W¢\u0006\u0004\b[\u0010ZJ\r\u0010\\\u001a\u00020\u0006¢\u0006\u0004\b\\\u0010\u0003J\u0015\u0010_\u001a\u00020\u00062\u0006\u0010^\u001a\u00020]¢\u0006\u0004\b_\u0010`J\u0015\u0010a\u001a\u00020\u00062\u0006\u0010^\u001a\u00020]¢\u0006\u0004\ba\u0010`J\u0015\u0010d\u001a\u00020\u00062\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bd\u0010eJ\u0015\u0010f\u001a\u00020\u00062\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bf\u0010eJ\u0015\u0010i\u001a\u00020\u00062\u0006\u0010h\u001a\u00020g¢\u0006\u0004\bi\u0010jJ\u0015\u0010k\u001a\u00020\u00062\u0006\u0010h\u001a\u00020g¢\u0006\u0004\bk\u0010jJ\u0015\u0010n\u001a\u00020\u00062\u0006\u0010m\u001a\u00020l¢\u0006\u0004\bn\u0010oJ\u0015\u0010p\u001a\u00020\u00062\u0006\u0010m\u001a\u00020l¢\u0006\u0004\bp\u0010oJ\u0017\u0010q\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bq\u0010KJ\r\u0010r\u001a\u00020\u0006¢\u0006\u0004\br\u0010\u0003J\u0015\u0010t\u001a\u00020\u00062\u0006\u0010s\u001a\u00020\u000b¢\u0006\u0004\bt\u0010GJ\r\u0010u\u001a\u00020\u001a¢\u0006\u0004\bu\u0010UJ\u0015\u0010v\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020\u0006¢\u0006\u0004\bx\u0010\u0003J\r\u0010y\u001a\u00020\u0006¢\u0006\u0004\by\u0010\u0003J\r\u0010z\u001a\u00020\u0006¢\u0006\u0004\bz\u0010\u0003J\u0019\u0010~\u001a\u000e\u0012\u0004\u0012\u00020|\u0012\u0004\u0012\u00020}0{¢\u0006\u0004\b~\u0010\u007fJ\u0017\u0010\u0080\u0001\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0005\b\u0080\u0001\u0010GJ\u000f\u0010\u0081\u0001\u001a\u00020\u001a¢\u0006\u0005\b\u0081\u0001\u0010UJ\u0012\u0010\u0082\u0001\u001a\u0004\u0018\u00010(¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0012\u0010\u0084\u0001\u001a\u0004\u0018\u00010,¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001a\u0010\u0088\u0001\u001a\u00020\u00062\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001a\u0010\u008b\u0001\u001a\u00020\u00062\t\b\u0002\u0010\u008a\u0001\u001a\u00020\u001a¢\u0006\u0005\b\u008b\u0001\u0010SJ \u0010\u008e\u0001\u001a\u00020\u00062\u000e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0\u008c\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001R*\u0010\u0090\u0001\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0005\b\u0094\u0001\u0010ZR'\u0010\u0095\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010U\"\u0005\b\u0098\u0001\u0010SR(\u0010\u0099\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0005\b\u009d\u0001\u0010GR0\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020W0\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010\u008f\u0001R\"\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b078\u0006¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R\"\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b078\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¤\u0001\u001a\u0006\b¨\u0001\u0010¦\u0001R\"\u0010©\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b078\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010¤\u0001\u001a\u0006\bª\u0001\u0010¦\u0001R\"\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006078\u0006¢\u0006\u0010\n\u0006\b«\u0001\u0010¤\u0001\u001a\u0006\b¬\u0001\u0010¦\u0001R#\u0010®\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ad\u0001078\u0006¢\u0006\u0010\n\u0006\b®\u0001\u0010¤\u0001\u001a\u0006\b¯\u0001\u0010¦\u0001¨\u0006°\u0001"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractor$Companion;", "", "<init>", "()V", "", "timeoutMillis", "", "addRuleIds", "(Ljava/lang/Long;)V", "Landroid/content/Context;", "context", "", "key", "languageCode", "setUserLanguage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "defaultLanguage", "getUserLanguage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "clearUserLanguage", "(Landroid/content/Context;Ljava/lang/String;)V", "Lai/protectt/app/security/main/AppProtecttInteractorContract$LocationPermissionCallBack;", "initalizeCallBackForLocation", "()Lai/protectt/app/security/main/AppProtecttInteractorContract$LocationPermissionCallBack;", "input", "flavor", "", "isRetry", "getProtecttTrustOld", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Z)Ljava/lang/String;", "getProtecttTrust", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Lai/protectt/app/security/main/AppProtecttInteractorContract$VulnerabilityCallBack;", "vulnerabilityCallBack", "setVulnerabilityCallBack", "(Lai/protectt/app/security/main/AppProtecttInteractorContract$VulnerabilityCallBack;)V", "Landroid/app/Application;", "application", "registerCallbackActivities", "(Landroid/app/Application;Landroid/content/Context;)V", "Lai/protectt/app/security/main/AppProtecttInteractorContract$EventNotified;", "passCallBackToBaseApp", "recevieEventCallback", "(Lai/protectt/app/security/main/AppProtecttInteractorContract$EventNotified;)V", "Lai/protectt/app/security/main/AppProtecttInteractorContract$MonitorEventNotified;", "receiveMonitorEventCallback", "(Lai/protectt/app/security/main/AppProtecttInteractorContract$MonitorEventNotified;)V", "Lai/protectt/app/security/main/AppProtecttInteractorContract$PlayIntegrity;", "getIntegrity", "setIntegrityCallback", "(Lai/protectt/app/security/main/AppProtecttInteractorContract$PlayIntegrity;)V", "Lai/protectt/app/security/main/AppProtecttInteractorContract$SdkCallBacks;", "sdkCallBack", "receiveSdkCallBack", "(Lai/protectt/app/security/main/AppProtecttInteractorContract$SdkCallBacks;)V", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "emitter", "setSignalLogs", "(Lkotlinx/coroutines/flow/Qq2TyU2J;)V", "Lai/protectt/app/security/main/AppProtecttInteractorContract$IntegrationErrorCallBack;", "integrationErrorCallBack", "setIntegrationErrorCallBack", "(Lai/protectt/app/security/main/AppProtecttInteractorContract$IntegrationErrorCallBack;)V", "Lai/protectt/app/security/shouldnotobfuscated/dto/ClientInfo;", "clientInfo", "setClientInfo", "(Lai/protectt/app/security/shouldnotobfuscated/dto/ClientInfo;)V", "getInstance", "()Lai/protectt/app/security/main/AppProtecttInteractor$Companion;", "jsonData", "setIntegrityJson", "(Ljava/lang/String;)V", "multiLangSupported", "langCode", "(Landroid/content/Context;ZLjava/lang/String;)V", "(Landroid/content/Context;)Ljava/lang/String;", "Ljava/io/InputStream;", "myInputStream", "Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails;", "validateFeatureFile", "(Ljava/io/InputStream;)Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails;", "flag", "disableScreenShotPrevention", "(Z)V", "isDisableScreenShotPreventionActivated", "()Z", "unregisterAllCallBacks", "Landroid/app/Activity;", "activity", "enableScreenShort", "(Landroid/app/Activity;)V", "disableScreenShort", "isAppAlreadyInForeground", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "bottomSheetDialogSSPreventionEnable", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "bottomSheetDialogSSPreventionDisable", "Landroid/app/AlertDialog;", "alertDialog", "alertDialogSSPreventionEnable", "(Landroid/app/AlertDialog;)V", "alertDialogSSPreventionDisable", "Landroid/widget/EditText;", "editText", "dialogKeyloggerPreventionEnable", "(Landroid/widget/EditText;)V", "dialogKeyloggerPreventionDisable", "Landroid/view/View;", SFConstants.VIEW, "composeDialogKeyloggerPreventionEnable", "(Landroid/view/View;)V", "composeDialogKeyloggerPreventionDisable", "getTrust", "clearCache", "cID", "updateCustRefIdAPI", "isVulnerabilityPresent", "getHashValueOfInpStr", "(Ljava/lang/String;)Ljava/lang/String;", "uiFlowKV", "uiFlowAx", "uiFlowBan", "Ljava/util/HashMap;", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/Response;", "getListOfVulnerableRuleID", "()Ljava/util/HashMap;", "setParamID", "isInitDone", "eventCallBack", "()Lai/protectt/app/security/main/AppProtecttInteractorContract$EventNotified;", "monitorEventCallBack", "()Lai/protectt/app/security/main/AppProtecttInteractorContract$MonitorEventNotified;", "Lai/protectt/app/security/auth/AuthFlows;", "authFlow", "authCollector", "(Lai/protectt/app/security/auth/AuthFlows;)V", "retryOnEveryLaunch", "callDeviceValidation", "", SFMiYa.INTENT_EXTRA_AMENITY_KEY_LIST, "saveTrustedClient", "(Ljava/util/List;)V", "currentActivity", "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "setCurrentActivity", "triggerCheck", "Z", "getTriggerCheck", "setTriggerCheck", "BaseAppFlavors", "Ljava/lang/String;", "getBaseAppFlavors", "()Ljava/lang/String;", "setBaseAppFlavors", "addRunningActivity", "Ljava/util/List;", "getAddRunningActivity", "()Ljava/util/List;", "setAddRunningActivity", "eventa", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "getEventa", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "eventb", "getEventb", "eventc", "getEventc", "eventd", "getEventd", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanProgress;", "evente", "getEvente", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void addRuleIds$default(Companion companion, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                l10 = null;
            }
            companion.addRuleIds(l10);
        }

        public static /* synthetic */ void callDeviceValidation$default(Companion companion, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            companion.callDeviceValidation(z10);
        }

        public static /* synthetic */ String getProtecttTrustOld$default(Companion companion, String str, Context context, String str2, boolean z10, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                z10 = false;
            }
            return companion.getProtecttTrustOld(str, context, str2, z10);
        }

        public static /* synthetic */ void registerCallbackActivities$default(Companion companion, Application application, Context context, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                application = null;
            }
            if ((i10 & 2) != 0) {
                context = null;
            }
            companion.registerCallbackActivities(application, context);
        }

        public final void addRuleIds(Long timeoutMillis) {
            if (timeoutMillis != null) {
                long jLongValue = timeoutMillis.longValue();
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                N5ObrQe.mtSuTx = jLongValue;
            }
        }

        public final void alertDialogSSPreventionDisable(AlertDialog alertDialog) {
            Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            Intrinsics.checkNotNullParameter(alertDialog, "view");
            try {
                Window window = alertDialog.getWindow();
                if (window != null) {
                    window.clearFlags(8192);
                }
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
            }
        }

        public final void alertDialogSSPreventionEnable(AlertDialog alertDialog) {
            Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            Intrinsics.checkNotNullParameter(alertDialog, "view");
            try {
                Window window = alertDialog.getWindow();
                if (window != null) {
                    window.setFlags(8192, 8192);
                }
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
            }
        }

        public final void authCollector(AuthFlows authFlow) {
            Intrinsics.checkNotNullParameter(authFlow, "authFlow");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(authFlow, "authFlow");
            N5ObrQe.hSmIs = authFlow.getBlockEvent();
        }

        public final void bottomSheetDialogSSPreventionDisable(BottomSheetDialog bottomSheetDialog) {
            Intrinsics.checkNotNullParameter(bottomSheetDialog, "bottomSheetDialog");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(bottomSheetDialog, "bottomSheetDialog");
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            Intrinsics.checkNotNullParameter(bottomSheetDialog, "view");
            try {
                Window window = bottomSheetDialog.getWindow();
                if (window != null) {
                    window.clearFlags(8192);
                }
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
            }
        }

        public final void bottomSheetDialogSSPreventionEnable(BottomSheetDialog bottomSheetDialog) {
            Intrinsics.checkNotNullParameter(bottomSheetDialog, "bottomSheetDialog");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(bottomSheetDialog, "bottomSheetDialog");
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            Intrinsics.checkNotNullParameter(bottomSheetDialog, "view");
            try {
                Window window = bottomSheetDialog.getWindow();
                if (window != null) {
                    window.setFlags(8192, 8192);
                }
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
            }
        }

        public final void callDeviceValidation(boolean retryOnEveryLaunch) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            try {
                LogUtil logUtil = LogUtil.INSTANCE;
                String.valueOf(3 - N5ObrQe.vmuH);
                logUtil.getClass();
                if (N5ObrQe.vmuH >= 3 || N5ObrQe.cCFdJ) {
                    String.valueOf(3 - N5ObrQe.vmuH);
                } else if (retryOnEveryLaunch) {
                    ANa7XE.bsO5Vo(1);
                } else {
                    ANa7XE.bsO5Vo(3);
                }
            } catch (Exception e10) {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                e10.toString();
                logUtil2.getClass();
            }
        }

        public final void clearCache() {
            N5ObrQe.vBdd.clear();
            N5ObrQe.jN7PT.clear();
        }

        public final void clearUserLanguage(Context context, String key) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            XbU7b.zDWsfFRp(context);
            String key2 = "lang:" + key;
            Intrinsics.checkNotNullParameter(key2, "key");
            XbU7b.eLbhX59K.remove(key2);
            if (LksRT6.zDWsfFRp()) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(XbU7b.zDWsfFRp, null, null, new NUIvmoc(key2, null), 3, null);
            }
        }

        public final void composeDialogKeyloggerPreventionDisable(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(view, "view");
            ANa7XE.fk0tr(view);
        }

        public final void composeDialogKeyloggerPreventionEnable(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(view, "view");
            ANa7XE.mdZSo(view);
        }

        public final void dialogKeyloggerPreventionDisable(EditText editText) {
            Intrinsics.checkNotNullParameter(editText, "editText");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(editText, "editText");
            ANa7XE.z3luKc(editText);
        }

        public final void dialogKeyloggerPreventionEnable(EditText editText) {
            Intrinsics.checkNotNullParameter(editText, "editText");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(editText, "editText");
            ANa7XE.pRC4y(editText);
        }

        public final void disableScreenShort(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(activity, "activity");
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                activity.runOnUiThread(new MYv3LMK(activity));
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
            }
        }

        public final void disableScreenShotPrevention(boolean flag) {
            N5ObrQe.zTQU = flag;
        }

        public final void enableScreenShort(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(activity, "activity");
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                activity.runOnUiThread(new S104V(activity));
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
            }
        }

        public final AppProtecttInteractorContract.EventNotified eventCallBack() {
            return N5ObrQe.uWCO1;
        }

        public final List<Activity> getAddRunningActivity() {
            return AppProtecttInteractor.addRunningActivity;
        }

        public final String getBaseAppFlavors() {
            return AppProtecttInteractor.BaseAppFlavors;
        }

        public final Activity getCurrentActivity() {
            return AppProtecttInteractor.currentActivity;
        }

        public final Qq2TyU2J getEventa() {
            return AppProtecttInteractor.eventa;
        }

        public final Qq2TyU2J getEventb() {
            return AppProtecttInteractor.eventb;
        }

        public final Qq2TyU2J getEventc() {
            return AppProtecttInteractor.eventc;
        }

        public final Qq2TyU2J getEventd() {
            return AppProtecttInteractor.eventd;
        }

        public final Qq2TyU2J getEvente() {
            return AppProtecttInteractor.evente;
        }

        public final String getHashValueOfInpStr(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            return NVYHbAY.ihueSqAL(input);
        }

        @JvmStatic
        public final Companion getInstance() {
            return AppProtecttInteractor.INSTANCE;
        }

        public final HashMap<Integer, Response> getListOfVulnerableRuleID() {
            return N5ObrQe.vSq6IVW;
        }

        public final String getProtecttTrust(String input, Context context, String flavor) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(flavor, "flavor");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(flavor, "flavor");
            AppProtecttInteractor.INSTANCE.setBaseAppFlavors(flavor);
            if (AliKj1I.eszJ2B0a == null) {
                AliKj1I.eszJ2B0a = new AliKj1I();
            }
            AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
            Intrinsics.checkNotNull(aliKj1I);
            return aliKj1I.aXYSYCVY(context, input);
        }

        public final boolean getTriggerCheck() {
            return AppProtecttInteractor.triggerCheck;
        }

        public final String getTrust(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(context, "context");
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String packageName = context.getApplicationContext().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            ArrayList arrayListEszJ2B0a = AAnYcst.eszJ2B0a(packageManager, packageName);
            Intrinsics.checkNotNull(arrayListEszJ2B0a);
            return (String) arrayListEszJ2B0a.get(0);
        }

        public final String getUserLanguage(Context context, String key, String defaultLanguage) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(defaultLanguage, "defaultLanguage");
            XbU7b.zDWsfFRp(context);
            String strDUI84 = XbU7b.dUI84("lang:" + key);
            if (strDUI84 != null) {
                if (StringsKt.isBlank(strDUI84)) {
                    strDUI84 = null;
                }
                if (strDUI84 != null) {
                    return strDUI84;
                }
            }
            return defaultLanguage;
        }

        public final AppProtecttInteractorContract.LocationPermissionCallBack initalizeCallBackForLocation() {
            if (N5ObrQe.ewJcJR) {
                RFQ3AA8.eszJ2B0a();
                N5ObrQe.trFkvRJ = N5ObrQe.fih7CMk != null ? new MY3jR() : null;
            }
            return N5ObrQe.trFkvRJ;
        }

        public final void isAppAlreadyInForeground() {
            N5ObrQe.oWKBR = true;
        }

        public final boolean isDisableScreenShotPreventionActivated() {
            return N5ObrQe.zTQU;
        }

        public final boolean isInitDone() {
            return N5ObrQe.moak7X0;
        }

        public final boolean isVulnerabilityPresent() {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (!ANa7XE.pGHyP()) {
                LogUtil logUtil = LogUtil.INSTANCE;
                String.valueOf(N5ObrQe.qrcgs);
                logUtil.getClass();
                return N5ObrQe.qrcgs > 0;
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ArrayList arrayList = CuakH3s9.eLbhX59K;
            String.valueOf(D4KLUvX.zDWsfFRp());
            logUtil2.getClass();
            return D4KLUvX.zDWsfFRp() > 0;
        }

        public final AppProtecttInteractorContract.MonitorEventNotified monitorEventCallBack() {
            return N5ObrQe.oGgjOmYz;
        }

        public final void receiveMonitorEventCallback(AppProtecttInteractorContract.MonitorEventNotified passCallBackToBaseApp) {
            Intrinsics.checkNotNullParameter(passCallBackToBaseApp, "passCallBackToBaseApp");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(passCallBackToBaseApp, "passCallBackToBaseApp");
            N5ObrQe.oGgjOmYz = passCallBackToBaseApp;
        }

        public final void receiveSdkCallBack(AppProtecttInteractorContract.SdkCallBacks sdkCallBack) {
            Intrinsics.checkNotNullParameter(sdkCallBack, "sdkCallBack");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(sdkCallBack, "sdkCallBack");
            HashMap map = MwFCYRl.aXYSYCVY;
            WK4bFH.eszJ2B0a().eszJ2B0a = sdkCallBack;
        }

        public final void recevieEventCallback(AppProtecttInteractorContract.EventNotified passCallBackToBaseApp) {
            Intrinsics.checkNotNullParameter(passCallBackToBaseApp, "passCallBackToBaseApp");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(passCallBackToBaseApp, "passCallBackToBaseApp");
            N5ObrQe.uWCO1 = passCallBackToBaseApp;
        }

        @JvmStatic
        public final void registerCallbackActivities(Application application, Context context) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            NVYHbAY.ihueSqAL(application, context);
        }

        public final void saveTrustedClient(List<String> keyList) {
            Intrinsics.checkNotNullParameter(keyList, "keyList");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(keyList, "keyList");
            ArrayList arrayList = new ArrayList();
            for (Object obj : keyList) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            N5ObrQe.k5fMb4 = !CollectionsKt.toMutableList((Collection) arrayList).isEmpty();
            Intrinsics.checkNotNullParameter(keyList, "<set-?>");
            N5ObrQe.qsdkq6T = keyList;
        }

        public final void setAddRunningActivity(List<Activity> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            AppProtecttInteractor.addRunningActivity = list;
        }

        public final void setBaseAppFlavors(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            AppProtecttInteractor.BaseAppFlavors = str;
        }

        @JvmStatic
        public final void setClientInfo(ClientInfo clientInfo) {
            Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
            N5ObrQe.tJtGp6b = clientInfo;
        }

        public final void setCurrentActivity(Activity activity) {
            AppProtecttInteractor.currentActivity = activity;
        }

        @JvmStatic
        public final void setIntegrationErrorCallBack(AppProtecttInteractorContract.IntegrationErrorCallBack integrationErrorCallBack) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(integrationErrorCallBack, "integrationErrorCallBack");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(integrationErrorCallBack, "integrationErrorCallBack");
            AppProtecttInteractorContract.IntegrationErrorCallBack integrationErrorCallBack2 = SIEW.ihueSqAL;
            Intrinsics.checkNotNullParameter(integrationErrorCallBack, "callBack");
            LinkedHashMap linkedHashMap2 = SIEW.zhrt;
            synchronized (linkedHashMap2) {
                try {
                    SIEW.ihueSqAL = integrationErrorCallBack;
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        if (!SIEW.yDLVZ.contains(Integer.valueOf(((Number) entry.getKey()).intValue()))) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    SIEW.yDLVZ.addAll(linkedHashMap.keySet());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                SIEW.ihueSqAL(integrationErrorCallBack, ((Number) entry2.getKey()).intValue(), (String) entry2.getValue());
            }
        }

        public final void setIntegrityCallback(AppProtecttInteractorContract.PlayIntegrity getIntegrity) {
            AppProtecttInteractorContract.PlayIntegrity playIntegrity;
            Intrinsics.checkNotNullParameter(getIntegrity, "getIntegrity");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(getIntegrity, "getIntegrity");
            if (N5ObrQe.ewJcJR) {
                RFQ3AA8.eszJ2B0a();
                if (N5ObrQe.fih7CMk != null) {
                    Intrinsics.checkNotNullParameter(getIntegrity, "getIntegrity");
                    AL02fFI.eLbhX59K = getIntegrity;
                    String string = U080F.aXYSYCVY("", "app_protectt_Device_Info").toString();
                    if (string == null || string.length() == 0 || (playIntegrity = AL02fFI.eLbhX59K) == null) {
                        return;
                    }
                    playIntegrity.getIntegrityStatus(string);
                }
            }
        }

        public final void setIntegrityJson(String jsonData) {
            Intrinsics.checkNotNullParameter(jsonData, "jsonData");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(jsonData, "jsonData");
            if (N5ObrQe.ewJcJR) {
                N5ObrQe.dCfMKJGh = jsonData;
            }
        }

        public final void setParamID(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(input, "input");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new GU39Hcg(input, null), 2, null);
        }

        public final void setSignalLogs(Qq2TyU2J emitter) {
            Intrinsics.checkNotNullParameter(emitter, "emitter");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(emitter, "emitter");
            IDClkQ0 iDClkQ0 = N5ObrQe.jy5Wq;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            N5ObrQe.jy5Wq = kotlinx.coroutines.Lx1jI.zDWsfFRp(N5ObrQe.yDLVZ, null, null, new Jg4Z0Io9(emitter, null), 3, null);
        }

        public final void setTriggerCheck(boolean z10) {
            AppProtecttInteractor.triggerCheck = z10;
        }

        public final void setUserLanguage(Context context, String key, String languageCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, fhlIYZ.WUVvONrHcmGX);
            Intrinsics.checkNotNullParameter(languageCode, "languageCode");
            XbU7b.zDWsfFRp(context);
            XbU7b.q1ORKN("lang:" + key, languageCode);
        }

        public final void setVulnerabilityCallBack(AppProtecttInteractorContract.VulnerabilityCallBack vulnerabilityCallBack) {
            Intrinsics.checkNotNullParameter(vulnerabilityCallBack, "vulnerabilityCallBack");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(vulnerabilityCallBack, "vulnerabilityCallBack");
            N5ObrQe.geak = vulnerabilityCallBack;
        }

        public final void uiFlowAx() {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            N5ObrQe.ihliwny = Boolean.TRUE;
        }

        public final void uiFlowBan() {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            N5ObrQe.p40js = Boolean.TRUE;
        }

        public final void uiFlowKV() {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            N5ObrQe.jg89 = Boolean.TRUE;
        }

        public final void unregisterAllCallBacks() {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            NVYHbAY.qrcgs();
        }

        public final void updateCustRefIdAPI(String cID) {
            Intrinsics.checkNotNullParameter(cID, "cID");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(cID, "cID");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new I1KGSb0S(cID, null), 2, null);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b7 A[PHI: r1 r2
  0x00b7: PHI (r1v4 ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails) = 
  (r1v7 ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails)
  (r1v6 ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails)
 binds: [B:30:0x00b5, B:16:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x00b7: PHI (r2v3 java.io.File) = (r2v2 java.io.File), (r2v4 java.io.File) binds: [B:30:0x00b5, B:16:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:46:? A[SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 2, insn: 0x0057: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:88), block:B:9:0x0056 */
        public final ChannelDetails validateFeatureFile(InputStream myInputStream) throws Throwable {
            Throwable th2;
            Exception exc;
            File file;
            File file2;
            Intrinsics.checkNotNullParameter(myInputStream, "myInputStream");
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(myInputStream, "myInputStream");
            Intrinsics.checkNotNullParameter(myInputStream, "myInputStream");
            File file3 = null;
            channelDtls = null;
            ChannelDetails channelDtls = null;
            try {
                try {
                    file = new File(NVYHbAY.yDLVZ().getDir("dex", 0), "ChannelDetails.json");
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(MHwrO.eLbhX59K(MHwrO.aXYSYCVY(myInputStream))));
                        bufferedInputStream.available();
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                        byte[] bArr = new byte[8192];
                        Ref.IntRef intRef = new Ref.IntRef();
                        while (true) {
                            int i10 = bufferedInputStream.read(bArr);
                            intRef.element = i10;
                            if (i10 == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i10);
                        }
                        bufferedOutputStream.close();
                        bufferedInputStream.close();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                        try {
                            String text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                            channelDtls = ((RulesConfigResponse) new Gson().fromJson(text, RulesConfigResponse.class)).getChannelDtls();
                            if (file.exists()) {
                                file.delete();
                            }
                            Intrinsics.checkNotNull(channelDtls);
                            return channelDtls;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(bufferedReader, th3);
                                throw th4;
                            }
                        }
                    } catch (Exception e10) {
                        exc = e10;
                        LogUtil.error$default(LogUtil.INSTANCE, "JsonFileLoader", exc.toString(), null, 4, null);
                        Intrinsics.checkNotNull(file);
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                } catch (Exception e11) {
                    exc = e11;
                    file = null;
                } catch (Throwable th5) {
                    th2 = th5;
                    Intrinsics.checkNotNull(file3);
                    if (file3.exists()) {
                        throw th2;
                    }
                    file3.delete();
                    throw th2;
                }
            } catch (Throwable th6) {
                th2 = th6;
                file3 = file2;
                Intrinsics.checkNotNull(file3);
                if (file3.exists()) {
                    throw th2;
                }
                file3.delete();
                throw th2;
            }
        }

        private Companion() {
        }

        public final String getProtecttTrustOld(String input, Context context, String flavor, boolean isRetry) {
            Intrinsics.checkNotNullParameter(input, YXAkFhvmrjl.xiRhbk);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(flavor, "flavor");
            return N5ObrQe.zhrt.ihueSqAL(input, context, flavor, false);
        }

        public final void setUserLanguage(Context context, boolean multiLangSupported, String langCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(langCode, "langCode");
            XbU7b.zDWsfFRp(context);
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(langCode, "lan");
            try {
                Intrinsics.checkNotNullParameter(langCode, "langCode");
                U080F.uTIfLNK0(Boolean.valueOf(multiLangSupported), "app_protectt_multi_lang_supported");
                U080F.qLLw0g(langCode);
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "setUserKnownLanguage", e10.toString(), null, 4, null);
            }
        }

        public final String getUserLanguage(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            XbU7b.zDWsfFRp(context);
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Object objAXYSYCVY = U080F.aXYSYCVY("en", "app_protectt_Knwon_User_Language");
            String str = objAXYSYCVY instanceof String ? (String) objAXYSYCVY : null;
            return str == null ? "en" : str;
        }
    }

    public AppProtecttInteractor(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
    }

    @JvmStatic
    public static final Companion getInstance() {
        return INSTANCE.getInstance();
    }

    public static /* synthetic */ void initAppProtectt$default(AppProtecttInteractor appProtecttInteractor, String str, int i10, int i11, int i12, String str2, int i13, String str3, String str4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            i11 = 0;
        }
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        if ((i14 & 32) != 0) {
            i13 = 1;
        }
        appProtecttInteractor.initAppProtectt(str, i10, i11, i12, str2, i13, str3, str4);
    }

    public static /* synthetic */ void initOfflineProtecttSDK$default(AppProtecttInteractor appProtecttInteractor, String str, int i10, int i11, int i12, String str2, int i13, String str3, String str4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            i11 = 0;
        }
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        if ((i14 & 32) != 0) {
            i13 = 1;
        }
        appProtecttInteractor.initOfflineProtecttSDK(str, i10, i11, i12, str2, i13, str3, str4);
    }

    @JvmStatic
    public static final void registerCallbackActivities(Application application, Context context) {
        INSTANCE.registerCallbackActivities(application, context);
    }

    @JvmStatic
    public static final void setClientInfo(ClientInfo clientInfo) {
        INSTANCE.setClientInfo(clientInfo);
    }

    @JvmStatic
    public static final void setIntegrationErrorCallBack(AppProtecttInteractorContract.IntegrationErrorCallBack integrationErrorCallBack) {
        INSTANCE.setIntegrationErrorCallBack(integrationErrorCallBack);
    }

    public final void clearAppDataFromDex(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Ncz6mJ.gA0EO(msg);
    }

    public final Context getApplication() {
        return this.application;
    }

    public final void initAppProtectt(String launcherActivityName, int alertViewLayout, int launcherIcon, int style, String buildType, int dialogType, String buildFlavour, String buildTime) {
        Intrinsics.checkNotNullParameter(launcherActivityName, "launcherActivityName");
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(buildFlavour, "buildFlavour");
        Intrinsics.checkNotNullParameter(buildTime, "buildTime");
        int i10 = Bu.RFQ3AA8.eszJ2B0a;
        Context context = this.application;
        N5ObrQe n5ObrQe = new N5ObrQe(context);
        Intrinsics.checkNotNullParameter(launcherActivityName, "launcherActivityName");
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(buildFlavour, "buildFlavour");
        Intrinsics.checkNotNullParameter(buildTime, "buildTime");
        BcXKTU.aXYSYCVY();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(cflp1x3.MY3jR.eLbhX59K, null, null, new cflp1x3.AAnYcst(null), 3, null);
        OhhnIqrf ohhnIqrf = OhhnIqrf.njNibPNp;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new JmXmcSi(null), 2, null);
        N5ObrQe.ewJcJR = true;
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        N5ObrQe.lDX89 = context;
        N5ObrQe.oj9tly = buildType;
        N5ObrQe.t2Bo = dialogType;
        INSTANCE.setBaseAppFlavors(buildFlavour);
        boolean z10 = KeEzd6Yp.eszJ2B0a;
        Intrinsics.checkNotNullParameter(buildTime, "<set-?>");
        KeEzd6Yp.zPJpxWz = buildTime;
        if (N5ObrQe.wIiYl != 0) {
            try {
                NativeInteractor.INSTANCE.getthrdContl(0);
                QLaNltKD qLaNltKD = O5Z56VT6.eszJ2B0a;
                O5Z56VT6.osx7Pl0E(new I8loLBkM(null));
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                ArrayList list = new ArrayList();
                Intrinsics.checkNotNullParameter(list, "list");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new DrXCNOo9(list, null), 2, null);
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "reInitAppProtect", e10.toString(), null, 4, null);
            }
        }
        OhhnIqrf ohhnIqrf2 = OhhnIqrf.njNibPNp;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf2, Q5YIo.eLbhX59K(), null, new EY5bX(n5ObrQe, null), 2, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf2, Q5YIo.aXYSYCVY(), null, new Bu.O5Z56VT6(n5ObrQe, launcherActivityName, alertViewLayout, launcherIcon, style, null), 2, null);
    }

    public final void initOfflineProtecttSDK(String launcherActivityName, int alertViewLayout, int launcherIcon, int style, String buildType, int dialogType, String buildFlavour, String buildTime) {
        Intrinsics.checkNotNullParameter(launcherActivityName, "launcherActivityName");
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(buildFlavour, "buildFlavour");
        Intrinsics.checkNotNullParameter(buildTime, "buildTime");
        Context context = this.application;
        N5ObrQe n5ObrQe = new N5ObrQe(context);
        Intrinsics.checkNotNullParameter(launcherActivityName, "launcherActivityName");
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(buildFlavour, "buildFlavour");
        Intrinsics.checkNotNullParameter(buildTime, "buildTime");
        OhhnIqrf ohhnIqrf = OhhnIqrf.njNibPNp;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new GMtmhHQ(null), 2, null);
        N5ObrQe.ewJcJR = false;
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        N5ObrQe.lDX89 = context;
        N5ObrQe.oj9tly = buildType;
        N5ObrQe.t2Bo = dialogType;
        INSTANCE.setBaseAppFlavors(buildFlavour);
        boolean z10 = KeEzd6Yp.eszJ2B0a;
        Intrinsics.checkNotNullParameter(buildTime, "<set-?>");
        KeEzd6Yp.zPJpxWz = buildTime;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.eLbhX59K(), null, new UjGBKKw(n5ObrQe, null), 2, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new Bu.NUIvmoc(n5ObrQe, launcherActivityName, alertViewLayout, launcherIcon, style, null), 2, null);
    }

    public final boolean isConnectedToInternetCall(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Intrinsics.checkNotNullParameter(context, "context");
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        if (((AudioManager) systemService).getMode() == 3) {
            LogUtil.INSTANCE.getClass();
            return true;
        }
        LogUtil.INSTANCE.getClass();
        return false;
    }

    public final void skipVulnerableRuleId(int ruleId) {
        CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.vBdd;
        if (!copyOnWriteArrayList.contains(Integer.valueOf(ruleId))) {
            copyOnWriteArrayList.add(Integer.valueOf(ruleId));
        }
        Integer numValueOf = Integer.valueOf(ruleId);
        HashMap map = N5ObrQe.vSq6IVW;
        if (map.containsKey(numValueOf)) {
            map.remove(Integer.valueOf(ruleId));
        }
    }
}
