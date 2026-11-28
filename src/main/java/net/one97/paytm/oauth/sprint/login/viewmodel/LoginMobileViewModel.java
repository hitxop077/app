package net.one97.paytm.oauth.sprint.login.viewmodel;

import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.Q5YIo;
import com.appsflyer.AdRevenueScheme;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import hby71.NwCF.cGjUweLtXwkulA;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ku.XbU7b;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;
import p596tg.AAnYcst;
import p596tg.Bv3FS;
import p596tg.GU39Hcg;
import p596tg.Gyx10a;
import p596tg.LNd998w;
import p596tg.Lx1jI;
import p596tg.N1vNRFSd;
import p596tg.NUIvmoc;
import p596tg.U080F;
import p596tg.VI3TfJlk;
import p596tg.VVpVRy;
import p596tg.W7Cnq5;
import p656vg.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b;\b\u0007\u0018\u0000 \u0085\u00012\u00020\u0001:\u0002\u0086\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u00020\t2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\t¢\u0006\u0004\b-\u0010\u000bJ\r\u0010.\u001a\u00020\t¢\u0006\u0004\b.\u0010\u000bJ\u001f\u00101\u001a\u00020\t2\u0006\u0010/\u001a\u00020\r2\b\b\u0002\u00100\u001a\u00020\u000f¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\t2\u0006\u00103\u001a\u00020\r2\b\b\u0002\u00104\u001a\u00020\u000f¢\u0006\u0004\b5\u00102J\r\u00106\u001a\u00020\t¢\u0006\u0004\b6\u0010\u000bJ\r\u00107\u001a\u00020\t¢\u0006\u0004\b7\u0010\u000bJ\r\u00108\u001a\u00020\t¢\u0006\u0004\b8\u0010\u000bJ\u0017\u0010;\u001a\u00020\t2\b\b\u0002\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\tH\u0000¢\u0006\u0004\b=\u0010\u000bJ\u000f\u0010>\u001a\u00020\tH\u0000¢\u0006\u0004\b>\u0010\u000bJ\u0019\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\"¢\u0006\u0004\b?\u0010@J\r\u0010B\u001a\u00020A¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\r¢\u0006\u0004\bD\u0010EJ\u0015\u0010H\u001a\u00020\t2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\t¢\u0006\u0004\bJ\u0010\u000bJ\u000f\u0010K\u001a\u00020\tH\u0000¢\u0006\u0004\bK\u0010\u000bJ\r\u0010M\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u000f¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020\u000f¢\u0006\u0004\bQ\u0010PJ\r\u0010R\u001a\u00020\t¢\u0006\u0004\bR\u0010\u000bJ\r\u0010S\u001a\u00020\t¢\u0006\u0004\bS\u0010\u000bJ\r\u0010T\u001a\u00020\t¢\u0006\u0004\bT\u0010\u000bJ\r\u0010U\u001a\u00020\t¢\u0006\u0004\bU\u0010\u000bJ\r\u0010V\u001a\u00020\u000f¢\u0006\u0004\bV\u0010PJ\u0015\u0010X\u001a\u00020\t2\u0006\u0010W\u001a\u00020\r¢\u0006\u0004\bX\u0010\u001dJ\u0015\u0010Z\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\r¢\u0006\u0004\bZ\u0010\u001dJ\u0015\u0010[\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\r¢\u0006\u0004\b[\u0010\u001dJ\u0015\u0010\\\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\r¢\u0006\u0004\b\\\u0010\u001dJ\r\u0010]\u001a\u00020\r¢\u0006\u0004\b]\u0010EJ\r\u0010^\u001a\u00020\r¢\u0006\u0004\b^\u0010EJ\u0015\u0010`\u001a\u00020\t2\u0006\u0010_\u001a\u00020\r¢\u0006\u0004\b`\u0010\u001dJ\u000f\u0010a\u001a\u0004\u0018\u00010\r¢\u0006\u0004\ba\u0010EJ\u0015\u0010b\u001a\u00020\t2\u0006\u0010_\u001a\u00020\r¢\u0006\u0004\bb\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010l\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010o\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0016\u0010t\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010v\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010nR\u0016\u0010x\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010kR\u0016\u0010z\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010kR\u0016\u0010|\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010kR\u0016\u0010~\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010nR/\u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\b\u007f\u0010f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0087\u0001"}, d2 = {"Lnet/one97/paytm/oauth/sprint/login/viewmodel/LoginMobileViewModel;", "Landroidx/lifecycle/Q5YIo;", "Landroid/content/Context;", "appContext", "Lkotlin/Function0;", "Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "stateProvider", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "", "vY04b", "()V", "provider", "", "key", "", "defaultTrue", "ahxwvx7", "(Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;Ljava/lang/String;Z)Ljava/lang/String;", "bbHLTg0", "rJZoEBN", "localizationKey", "xaBTL6e", "(Ljava/lang/String;)Ljava/lang/String;", "clearNumber", "mdZSo", "(Z)V", "newRaw", "n40GqHTQ", "(Ljava/lang/String;)V", "Ltg/Bv3FS;", "row", "pRC4y", "(Ltg/Bv3FS;)V", "", "values", "hOufK", "(Ljava/util/Map;)V", "value", "t6NhO2", "(Z)Ljava/lang/String;", "Ltg/LNd998w$MY3jR;", "ctx", "eeGvX4e", "(Ltg/LNd998w$MY3jR;)V", "ueK9oLv", "m8rcW6", "displayOrRaw", "fromKeyBoard", "rGuJugJ", "(Ljava/lang/String;Z)V", "iso", "changeCountryClicked", "vtWRdB6", "lRish", "kwniG", "dQccS3", "", "durationMs", "hk3cm", "(J)V", "znIff", "eGN7m5", "kHUok5hr", "()Ljava/util/Map;", "Ltg/U080F;", "mbqfW", "()Ltg/U080F;", "aJzbOa5L", "()Ljava/lang/String;", "Ltg/U080F$MY3jR;", "result", "jcL6PiUV", "(Ltg/U080F$MY3jR;)V", "mO2eijT", "nTsRtF9", "Ltg/W7Cnq5;", "uGNMI", "()Ltg/W7Cnq5;", "mnnFu", "()Z", "lAA5v0F", "gUh8W", "pYrsb", "kYt7w", "lLajV96G", "zqwV0", "digits", "hdY4U1I", "mobile", "q621agW", "wsnPLH", "i8UtiT", "fxjjp3L", "zY0gbzI", "code", "cS1hSU", "lJEvO", "vZ7b2", "njNibPNp", "Landroid/content/Context;", "vo5p9AUA", "Lkotlin/jvm/functions/Function0;", "gmzPK", "Ltg/W7Cnq5;", AdRevenueScheme.COUNTRY, "zYD7SXW6", "Ljava/lang/String;", "rawDigits", "xINpNt2d", "Z", "countryPickerEnabled", "fdmP9GD", "proceedHandoffLatch", "vskcqLTQ", "J", "handoffResumeGuardUntilUptimeMs", "pz7TsV", "phoneHintConsumed", "dNE3s", "handoffMobileSource", "i2VlO", "handoffMobileFieldState", "zigsCJW", "pendingReferralCode", "ca3iT", "suppressFillSourceOnNextInput", "bBHqyf", "getOnReturnedFromH5Overlay", "()Lkotlin/jvm/functions/Function0;", "o8XBpFs", "(Lkotlin/jvm/functions/Function0;)V", "onReturnedFromH5Overlay", "xnFvJEz", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginMobileViewModel extends Q5YIo {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Function0 onReturnedFromH5Overlay;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean suppressFillSourceOnNextInput;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String handoffMobileSource;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean proceedHandoffLatch;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public W7Cnq5 country;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String handoffMobileFieldState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean phoneHintConsumed;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Function0 stateProvider;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public long handoffResumeGuardUntilUptimeMs;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean countryPickerEnabled;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String rawDigits;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String pendingReferralCode;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int cOkM2 = 8;

    /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.viewmodel.LoginMobileViewModel$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(Map args) {
            Intrinsics.checkNotNullParameter(args, "args");
            String str = (String) args.get("value");
            if (str != null || (str = (String) args.get("text")) != null || (str = (String) args.get("mobile")) != null) {
                return str;
            }
            String str2 = (String) args.get("realValue");
            return str2 == null ? "" : str2;
        }

        public final boolean eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return GU39Hcg.eszJ2B0a.eszJ2B0a(context);
        }

        public Companion() {
        }
    }

    public LoginMobileViewModel(Context appContext, Function0<DefaultStateProvider> stateProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        this.appContext = appContext;
        this.stateProvider = stateProvider;
        this.country = W7Cnq5.oZ7qYn.aXYSYCVY();
        this.rawDigits = "";
        this.handoffMobileSource = SFMiYa.COUNTLY_KEY_MOBILE_NUMBER;
        this.handoffMobileFieldState = DataTraceBuffer.STATUS_EMPTY;
        this.pendingReferralCode = "";
    }

    public static /* synthetic */ void aaT6EaG(LoginMobileViewModel loginMobileViewModel, String str, boolean z10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        loginMobileViewModel.rGuJugJ(str, z10);
    }

    public static /* synthetic */ void p5ixf7A(LoginMobileViewModel loginMobileViewModel, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 750;
        }
        loginMobileViewModel.hk3cm(j10);
    }

    public static /* synthetic */ void rOicYIrx(LoginMobileViewModel loginMobileViewModel, String str, boolean z10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        loginMobileViewModel.vtWRdB6(str, z10);
    }

    /* JADX INFO: renamed from: aJzbOa5L, reason: from getter */
    public final String getRawDigits() {
        return this.rawDigits;
    }

    public final String ahxwvx7(DefaultStateProvider provider, String key, boolean defaultTrue) {
        String lowerCase;
        String string;
        Object value = provider.getValue(key);
        if (value == null || (string = value.toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase, "true")) {
            return "true";
        }
        return (!Intrinsics.areEqual(lowerCase, SDKConstants.FALSE) && defaultTrue) ? "true" : SDKConstants.FALSE;
    }

    public final void cS1hSU(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        String string = StringsKt.trim((CharSequence) code).toString();
        this.pendingReferralCode = string;
        hOufK(MapsKt.mapOf(TuplesKt.to("referralCode", string)));
    }

    public final void dQccS3() {
        if (this.proceedHandoffLatch && SystemClock.uptimeMillis() >= this.handoffResumeGuardUntilUptimeMs) {
            gUh8W();
            kYt7w();
            Function0 function0 = this.onReturnedFromH5Overlay;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void eGN7m5() {
        DefaultStateProvider defaultStateProvider = (DefaultStateProvider) this.stateProvider.invoke();
        if (defaultStateProvider == null) {
            return;
        }
        hOufK(MapsKt.plus(kHUok5hr(), MapsKt.mapOf(TuplesKt.to("ups_consent_checked", ahxwvx7(defaultStateProvider, "ups_consent_checked", true)), TuplesKt.to("credit_consent_checked", ahxwvx7(defaultStateProvider, "credit_consent_checked", true)), TuplesKt.to("upsConsentExpanded", ahxwvx7(defaultStateProvider, "upsConsentExpanded", true)))));
    }

    public final void eeGvX4e(LNd998w.MY3jR ctx) throws IOException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.countryPickerEnabled = ctx.eLbhX59K();
        this.country = ctx.eszJ2B0a();
        mdZSo(false);
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final String getHandoffMobileSource() {
        return this.handoffMobileSource;
    }

    public final void gUh8W() {
        this.proceedHandoffLatch = false;
        hOufK(MapsKt.mapOf(TuplesKt.to("blockSystemBack", SDKConstants.FALSE)));
    }

    public final void hOufK(Map values) {
        DefaultStateProvider defaultStateProvider = (DefaultStateProvider) this.stateProvider.invoke();
        if (defaultStateProvider == null) {
            return;
        }
        for (Map.Entry entry : values.entrySet()) {
            defaultStateProvider.setValue((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final void hdY4U1I(String digits) throws IOException {
        Intrinsics.checkNotNullParameter(digits, "digits");
        lLajV96G();
        pRC4y(Bv3FS.PHONE_HINT_PICKER);
        this.suppressFillSourceOnNextInput = true;
        aaT6EaG(this, digits, false, 2, null);
    }

    public final void hk3cm(long durationMs) {
        this.handoffResumeGuardUntilUptimeMs = SystemClock.uptimeMillis() + durationMs;
    }

    public final void i8UtiT(String mobile) throws IOException {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        gUh8W();
        kYt7w();
        Function0 function0 = this.onReturnedFromH5Overlay;
        if (function0 != null) {
            function0.invoke();
        }
        lLajV96G();
        pRC4y(Bv3FS.CACHED_LEFT_ALONE);
        if (StringsKt.isBlank(mobile)) {
            return;
        }
        this.suppressFillSourceOnNextInput = true;
        aaT6EaG(this, mobile, false, 2, null);
    }

    public final void jcL6PiUV(U080F.MY3jR result) {
        Intrinsics.checkNotNullParameter(result, "result");
        hOufK(MapsKt.mapOf(TuplesKt.to("showMobileError", "true"), TuplesKt.to("mobileErrorMessage", xaBTL6e(result.eszJ2B0a())), TuplesKt.to("isProceeding", SDKConstants.FALSE)));
    }

    public final Map kHUok5hr() {
        p261ig.LNd998w lNd998wBsO5Vo = p261ig.LNd998w.bsO5Vo();
        boolean zEquals = StringsKt.equals(this.country.zDWsfFRp(), "IN", true);
        return MapsKt.mapOf(TuplesKt.to("showUpsConsent", t6NhO2(zEquals && lNd998wBsO5Vo.leZeY())), TuplesKt.to("showCreditConsent", t6NhO2(zEquals && lNd998wBsO5Vo.pe41HzYS())));
    }

    public final void kYt7w() {
        znIff();
        hOufK(MapsKt.mapOf(TuplesKt.to("isProceeding", SDKConstants.FALSE)));
    }

    public final void kwniG() throws IOException {
        dQccS3();
        mdZSo(false);
        eGN7m5();
        hOufK(MapsKt.mapOf(TuplesKt.to("languageLabel", MY3jR.eszJ2B0a.eszJ2B0a(this.appContext))));
        nTsRtF9();
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final boolean getProceedHandoffLatch() {
        return this.proceedHandoffLatch;
    }

    public final String lJEvO() {
        String str = this.pendingReferralCode;
        if (str.length() > 0) {
            return str;
        }
        return null;
    }

    public final void lLajV96G() {
        this.phoneHintConsumed = true;
    }

    public final void lRish() {
        eGN7m5();
    }

    public final void m8rcW6() throws IOException {
        this.country = N1vNRFSd.eszJ2B0a.eszJ2B0a(this.country.zDWsfFRp());
        mdZSo(false);
        rJZoEBN();
    }

    public final void mO2eijT() {
        hOufK(MapsKt.mapOf(TuplesKt.to("showMobileError", SDKConstants.FALSE), TuplesKt.to("mobileErrorMessage", "")));
    }

    public final U080F mbqfW() throws IOException {
        String string;
        Object value;
        DefaultStateProvider defaultStateProvider = (DefaultStateProvider) this.stateProvider.invoke();
        if (defaultStateProvider == null || (value = defaultStateProvider.getValue("mobileRaw")) == null || (string = value.toString()) == null) {
            string = this.rawDigits;
        }
        String strELbhX59K = VVpVRy.eszJ2B0a.eLbhX59K(string, this.country, !this.countryPickerEnabled);
        this.rawDigits = strELbhX59K;
        return VI3TfJlk.eLbhX59K(VI3TfJlk.eszJ2B0a, strELbhX59K, this.country, false, false, 12, null);
    }

    public final void mdZSo(boolean clearNumber) throws IOException {
        String strAXYSYCVY;
        if (clearNumber) {
            strAXYSYCVY = "";
            this.rawDigits = "";
        } else {
            strAXYSYCVY = VVpVRy.eszJ2B0a.aXYSYCVY(this.rawDigits, this.country);
        }
        hOufK(MapsKt.plus(MapsKt.mapOf(TuplesKt.to("countryIso", this.country.zDWsfFRp()), TuplesKt.to("countryPrefix", XbU7b.ANY_NON_NULL_MARKER + this.country.eLbhX59K()), TuplesKt.to("mobileMaxLength", String.valueOf(this.country.ivfTYNl())), TuplesKt.to("mobileDisplayMaxLength", String.valueOf(Lx1jI.eszJ2B0a.eszJ2B0a(this.country))), TuplesKt.to("mobileRaw", this.rawDigits), TuplesKt.to("mobileDisplay", strAXYSYCVY), TuplesKt.to("showCountryPicker", t6NhO2(this.countryPickerEnabled))), kHUok5hr()));
    }

    public final boolean mnnFu() {
        if (this.proceedHandoffLatch) {
            return false;
        }
        this.proceedHandoffLatch = true;
        hOufK(MapsKt.mapOf(TuplesKt.to("blockSystemBack", "true")));
        return true;
    }

    public final void n40GqHTQ(String newRaw) {
        if (this.suppressFillSourceOnNextInput) {
            this.suppressFillSourceOnNextInput = false;
            return;
        }
        if (newRaw.length() == 0) {
            return;
        }
        if (Intrinsics.areEqual(this.handoffMobileSource, SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE) || Intrinsics.areEqual(this.handoffMobileSource, "auto_mobile_number") || Intrinsics.areEqual(this.handoffMobileSource, "auto_mobile_number_keyboard") || Intrinsics.areEqual(this.handoffMobileFieldState, "pre-filled") || Intrinsics.areEqual(this.handoffMobileFieldState, SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE)) {
            pRC4y(Bv3FS.CACHED_THEN_EDITED);
        }
    }

    public final void nTsRtF9() throws IOException {
        bbHLTg0();
        rJZoEBN();
    }

    public final void o8XBpFs(Function0 function0) {
        this.onReturnedFromH5Overlay = function0;
    }

    public final void pRC4y(Bv3FS row) {
        this.handoffMobileSource = row.getMobileNumberSource();
        this.handoffMobileFieldState = row.getMobileFieldState();
    }

    public final void pYrsb() {
        hOufK(MapsKt.mapOf(TuplesKt.to("isProceeding", "true")));
    }

    public final void q621agW(String mobile) throws IOException {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        if (StringsKt.isBlank(mobile)) {
            return;
        }
        pRC4y(Bv3FS.CACHED_LEFT_ALONE);
        this.suppressFillSourceOnNextInput = true;
        aaT6EaG(this, mobile, false, 2, null);
    }

    public final void rGuJugJ(String displayOrRaw, boolean fromKeyBoard) throws IOException {
        Intrinsics.checkNotNullParameter(displayOrRaw, "displayOrRaw");
        VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
        String strELbhX59K = vVpVRy.eLbhX59K(displayOrRaw, this.country, !this.countryPickerEnabled);
        if (Intrinsics.areEqual(strELbhX59K, this.rawDigits)) {
            return;
        }
        if (fromKeyBoard) {
            pRC4y(Bv3FS.FROM_KEYBOARD);
        } else {
            n40GqHTQ(strELbhX59K);
        }
        this.rawDigits = strELbhX59K;
        String strAXYSYCVY = vVpVRy.aXYSYCVY(strELbhX59K, this.country);
        mO2eijT();
        hOufK(MapsKt.mapOf(TuplesKt.to("mobileRaw", this.rawDigits), TuplesKt.to("mobileDisplay", strAXYSYCVY)));
    }

    public final void rJZoEBN() throws IOException {
        DefaultStateProvider defaultStateProvider = (DefaultStateProvider) this.stateProvider.invoke();
        if (Intrinsics.areEqual(defaultStateProvider != null ? defaultStateProvider.getValue("showMobileError") : null, "true")) {
            U080F u080fMbqfW = mbqfW();
            if (u080fMbqfW instanceof U080F.AAnYcst) {
                mO2eijT();
            } else {
                if (!(u080fMbqfW instanceof U080F.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                jcL6PiUV((U080F.MY3jR) u080fMbqfW);
            }
        }
    }

    public final String t6NhO2(boolean value) {
        return value ? "true" : SDKConstants.FALSE;
    }

    /* JADX INFO: renamed from: uGNMI, reason: from getter */
    public final W7Cnq5 getCountry() {
        return this.country;
    }

    public final void ueK9oLv() throws IOException {
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        List listELbhX59K = n1vNRFSd.eLbhX59K();
        String strEszJ2B0a = Gyx10a.eszJ2B0a.eszJ2B0a(this.appContext);
        NUIvmoc.MY3jR mY3jREszJ2B0a = NUIvmoc.eszJ2B0a.eszJ2B0a(this.appContext);
        if (strEszJ2B0a == null || StringsKt.isBlank(strEszJ2B0a)) {
            if (mY3jREszJ2B0a != null) {
                strEszJ2B0a = mY3jREszJ2B0a.eszJ2B0a();
            } else {
                strEszJ2B0a = this.countryPickerEnabled ? AAnYcst.eszJ2B0a.aXYSYCVY(this.appContext, listELbhX59K) : "IN";
            }
        }
        this.country = n1vNRFSd.eszJ2B0a(strEszJ2B0a);
        mdZSo(false);
    }

    public final void vY04b() {
        hOufK(MapsKt.mapOf(TuplesKt.to("ups_consent_checked", t6NhO2(p261ig.LNd998w.bsO5Vo().tF6en9aP())), TuplesKt.to("credit_consent_checked", "true"), TuplesKt.to("upsConsentExpanded", "true")));
    }

    public final void vZ7b2(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (StringsKt.isBlank(code)) {
            return;
        }
        String string = StringsKt.trim((CharSequence) code).toString();
        this.pendingReferralCode = string;
        hOufK(MapsKt.mapOf(TuplesKt.to("referralCode", string)));
    }

    public final void vtWRdB6(String iso, boolean changeCountryClicked) throws IOException {
        Intrinsics.checkNotNullParameter(iso, "iso");
        this.country = N1vNRFSd.eszJ2B0a.eszJ2B0a(iso);
        if (changeCountryClicked) {
            this.rawDigits = "";
        }
        mO2eijT();
        mdZSo(changeCountryClicked);
        if (StringsKt.equals(this.country.zDWsfFRp(), "IN", true)) {
            vY04b();
        }
        eGN7m5();
    }

    public final void wsnPLH(String mobile) throws IOException {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        if (StringsKt.isBlank(mobile)) {
            return;
        }
        pRC4y(Bv3FS.CALLER_PREFILLED);
        this.suppressFillSourceOnNextInput = true;
        aaT6EaG(this, mobile, false, 2, null);
    }

    public final String xaBTL6e(String localizationKey) {
        String strEszJ2B0a = p565sg.XbU7b.eszJ2B0a.eszJ2B0a(localizationKey);
        if (strEszJ2B0a == null) {
            strEszJ2B0a = localizationKey;
        }
        return p565sg.W7Cnq5.eszJ2B0a.eszJ2B0a(localizationKey, strEszJ2B0a);
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final String getHandoffMobileFieldState() {
        return this.handoffMobileFieldState;
    }

    public final void znIff() {
        this.handoffResumeGuardUntilUptimeMs = 0L;
    }

    public final boolean zqwV0() {
        return !this.phoneHintConsumed && this.rawDigits.length() == 0;
    }

    public final void bbHLTg0() {
        hOufK(MapsKt.mapOf(TuplesKt.to(cGjUweLtXwkulA.XoLD, String.valueOf(System.nanoTime()))));
    }
}
