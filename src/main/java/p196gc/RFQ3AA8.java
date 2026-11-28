package p196gc;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.paytm.sprint.sdk.SprintSDK;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.oauth.sprint.login.host.CWlPQz9u;
import net.one97.paytm.oauth.sprint.login.host.HicDZW;
import net.one97.paytm.oauth.sprint.login.host.N1vNRFSd;
import net.one97.paytm.oauth.sprint.login.host.PGzD6265;
import net.one97.paytm.oauth.sprint.login.host.QChIE25g;
import net.one97.paytm.oauth.sprint.login.host.XbU7b;
import net.one97.paytm.oauth.sprint.login.layout.EY5bX;
import net.one97.paytm.oauth.utils.OAuthUtils;
import org.json.JSONObject;
import p261ig.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p535rg.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 implements XbU7b, N1vNRFSd, HicDZW {
    public boolean gmzPK;
    public final AJRAuthActivity njNibPNp;
    public Boolean vo5p9AUA;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(Context context, boolean z10, boolean z11, String minVersionGate, boolean z12) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(minVersionGate, "minVersionGate");
            if (!z10 || z11) {
                N1vNRFSd.eszJ2B0a.aXYSYCVY("native_gate_decision", "eligible=false reason=not_fullscreen_or_signed_in");
                return false;
            }
            if (z12) {
                N1vNRFSd.eszJ2B0a.aXYSYCVY("native_gate_decision", "eligible=false reason=excluded_deeplink");
                return false;
            }
            if (StringsKt.isBlank(minVersionGate)) {
                minVersionGate = "999.0.0";
            }
            if (Intrinsics.areEqual(minVersionGate, "999.0.0")) {
                N1vNRFSd.eszJ2B0a.aXYSYCVY("native_gate_decision", "eligible=false reason=min_version_off");
                return false;
            }
            String strANB31q = Lx1jI.aNB31q(context);
            if (strANB31q == null) {
                strANB31q = "";
            }
            boolean zNyeBEo = OAuthUtils.nyeBEo(context, minVersionGate);
            if (zNyeBEo) {
                str = "native_sprint";
            } else {
                str = "app_version_below_min (need app>=" + minVersionGate + ")";
            }
            N1vNRFSd.eszJ2B0a.aXYSYCVY("native_gate_decision", "eligible=" + zNyeBEo + " appVersion=" + strANB31q + " minVersion=" + minVersionGate + " reason=" + str + " fullscreen=" + z10 + " excludedDl=" + z12);
            return zNyeBEo;
        }

        public final boolean eLbhX59K(Intent intent, String str) {
            Bundle bundleExtra;
            String stringExtra;
            String stringExtra2;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (intent != null && (stringExtra2 = intent.getStringExtra("deeplink")) != null) {
                linkedHashSet.add(stringExtra2);
            }
            if (intent != null && (stringExtra = intent.getStringExtra(SFMiYa.BRANCH_DEEPLINK_KEY)) != null) {
                linkedHashSet.add(stringExtra);
            }
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    str = "";
                }
                linkedHashSet.add(str);
            }
            if (intent != null && (bundleExtra = intent.getBundleExtra(SFMiYa.DEEPLINK_BUNDLE)) != null) {
                String string = bundleExtra.getString("deeplink");
                if (string != null) {
                    linkedHashSet.add(string);
                }
                if (StringsKt.equals(bundleExtra.getString("origin", ""), SFMiYa.ORIGIN_PUSH_NOTIFICATION, true)) {
                    return true;
                }
            }
            if (linkedHashSet.isEmpty()) {
                return false;
            }
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                if (RFQ3AA8.zYD7SXW6.ivfTYNl((String) it2.next())) {
                    return true;
                }
            }
            return false;
        }

        public final String eszJ2B0a(String str) {
            Object objM429constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                String queryParameter = Uri.parse(str).getQueryParameter("data");
                if (queryParameter == null) {
                    return null;
                }
                byte[] bArrDecode = Base64.decode(queryParameter, 0);
                Intrinsics.checkNotNull(bArrDecode);
                objM429constructorimpl = Result.m429constructorimpl(new JSONObject(new String(bArrDecode, Charsets.UTF_8)).optString("path", ""));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return (String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }

        public final boolean ivfTYNl(String str) {
            if (StringsKt.isBlank(str)) {
                return false;
            }
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(str, "paytmmp://mini-app?aId=86b957da98ca491aa8ca8a49fcfdfdcf&data=eyJzcGFyYW1zIjp7ImxvYWRlcl9vcGFxdWVuZXNzIjowfSwicGF0aCI6Ii9oNS9sb2dpbi8jL3NpbGVudERlYiJ9") || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "silentdeb", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "/redeb", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "re_deb", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "re-deb", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "qrlogin", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "qr_login", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "/qrlogin", false, 2, (Object) null)) {
                return true;
            }
            String strEszJ2B0a = eszJ2B0a(str);
            if (strEszJ2B0a != null) {
                return StringsKt.contains((CharSequence) strEszJ2B0a, (CharSequence) "silentdeb", true) || StringsKt.contains((CharSequence) strEszJ2B0a, (CharSequence) "redeb", true) || StringsKt.contains((CharSequence) strEszJ2B0a, (CharSequence) "qrlogin", true);
            }
            return false;
        }

        public final String osx7Pl0E() {
            String strOFBLnx7 = LNd998w.bsO5Vo().oFBLnx7();
            Intrinsics.checkNotNullExpressionValue(strOFBLnx7, "getOauthNativeLandingMinVersion(...)");
            return strOFBLnx7;
        }

        public final boolean zDWsfFRp() {
            boolean zIsInitialized = SprintSDK.INSTANCE.isInitialized();
            AAnYcst.osx7Pl0E("await_sprint_end", "ready=" + zIsInitialized);
            return zIsInitialized;
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(AJRAuthActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.njNibPNp = activity;
    }

    public static final void oZ7qYn(RFQ3AA8 rfq3aa8, net.one97.paytm.oauth.sprint.login.handoff.LNd998w lNd998w, Ref.BooleanRef booleanRef) {
        rfq3aa8.ivfTYNl();
        net.one97.paytm.oauth.sprint.login.handoff.RFQ3AA8 rfq3aa9 = net.one97.paytm.oauth.sprint.login.handoff.RFQ3AA8.eszJ2B0a;
        AJRAuthActivity aJRAuthActivity = rfq3aa8.njNibPNp;
        Intent intent = aJRAuthActivity.getIntent();
        rfq3aa9.aXYSYCVY(aJRAuthActivity, lNd998w, intent != null ? intent.getExtras() : null);
        rfq3aa8.njNibPNp.ujRx4Hw0();
        booleanRef.element = true;
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.XbU7b
    public void bYzRfh(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.njNibPNp.nTsRtF9(true);
        this.njNibPNp.hdY4U1I();
        N1vNRFSd.eszJ2B0a.aXYSYCVY("native_unavailable", "reason=" + reason);
        AAnYcst.aXYSYCVY(reason, this.njNibPNp);
        this.njNibPNp.zQo6G();
    }

    public final void dUI84() {
        QChIE25g.eszJ2B0a.aXYSYCVY(this.njNibPNp);
        this.njNibPNp.bglEEIR();
        N1vNRFSd.eszJ2B0a.aXYSYCVY("launchNativeScreen_enter", "sprintInit=" + SprintSDK.INSTANCE.isInitialized());
        AAnYcst.dUI84("launchNativeScreen_enter", null, 2, null);
        AAnYcst.dUI84("await_sprint_start", null, 2, null);
        if (zYD7SXW6.zDWsfFRp()) {
            eLbhX59K();
            return;
        }
        this.njNibPNp.nTsRtF9(true);
        this.njNibPNp.hdY4U1I();
        bYzRfh("sprint_not_initialized");
    }

    public final void eLbhX59K() {
        FragmentManager supportFragmentManager = this.njNibPNp.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.iQPti("oauth_native_login_screen") != null) {
            AAnYcst.osx7Pl0E("fragment_commit_skipped", "already_tagged");
            return;
        }
        p656vg.AAnYcst aAnYcstAXYSYCVY = p656vg.AAnYcst.zDWsfFRp.aXYSYCVY(this.njNibPNp.getIntent());
        LNd998w lNd998wBsO5Vo = LNd998w.bsO5Vo();
        EY5bX eY5bXAXYSYCVY = EY5bX.eszJ2B0a.aXYSYCVY(lNd998wBsO5Vo.gOqrBax(), lNd998wBsO5Vo.yiLiUsMh());
        N1vNRFSd.eszJ2B0a.aXYSYCVY("launchNativeScreen_commit", "layoutSource=" + eY5bXAXYSYCVY);
        AAnYcst.osx7Pl0E("launch_layout_source", "source=" + eY5bXAXYSYCVY);
        AAnYcst.dUI84("ensure_container_start", null, 2, null);
        int iTGEOvI2 = this.njNibPNp.tGEOvI2();
        AAnYcst.osx7Pl0E("ensure_container_end", "containerId=" + iTGEOvI2);
        ViewGroup viewGroup = (ViewGroup) this.njNibPNp.findViewById(iTGEOvI2);
        if (viewGroup != null) {
            CWlPQz9u.eszJ2B0a.eLbhX59K(this.njNibPNp, viewGroup);
            p535rg.LNd998w.eszJ2B0a.eLbhX59K(this.njNibPNp, viewGroup);
        }
        PGzD6265 pGzD6265ELbhX59K = PGzD6265.INSTANCE.eLbhX59K(eY5bXAXYSYCVY, aAnYcstAXYSYCVY);
        AAnYcst.dUI84("fragment_commit_start", null, 2, null);
        UvR31Td uvR31TdRtsRj = supportFragmentManager.rtsRj();
        uvR31TdRtsRj.n84TFkA9(iTGEOvI2, pGzD6265ELbhX59K, "oauth_native_login_screen");
        uvR31TdRtsRj.uTIfLNK0();
        AAnYcst.dUI84("fragment_commit_end", null, 2, null);
    }

    public final void ivfTYNl() {
        if (this.gmzPK) {
            return;
        }
        this.gmzPK = true;
        this.njNibPNp.egPsQi(false);
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.HicDZW
    public void nZaGFW() {
        this.njNibPNp.setResult(0, new Intent().putExtra("error_msg", "LOGIN_SKIPPED_OR_CANCELLED"));
        this.njNibPNp.finish();
    }

    public final boolean osx7Pl0E() {
        return this.njNibPNp.getSupportFragmentManager().iQPti("oauth_native_login_screen") != null;
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.N1vNRFSd
    public boolean qCP0O(final net.one97.paytm.oauth.sprint.login.handoff.LNd998w payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (net.one97.paytm.oauth.sprint.login.handoff.N1vNRFSd.eszJ2B0a.eszJ2B0a()) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        OAuthUtils.q1ORKN(this.njNibPNp, new OAuthUtils.XbU7b() { // from class: gc.MY3jR
            @Override // net.one97.paytm.oauth.utils.OAuthUtils.XbU7b
            public final void eszJ2B0a() {
                RFQ3AA8.oZ7qYn(this.eszJ2B0a, payload, booleanRef);
            }
        }, new OAuthUtils.W7Cnq5() { // from class: gc.AAnYcst
            @Override // net.one97.paytm.oauth.utils.OAuthUtils.W7Cnq5
            public final void eszJ2B0a() {
                RFQ3AA8.rjljd6i();
            }
        });
        return booleanRef.element;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean qLLw0g() {
        Boolean bool = this.vo5p9AUA;
        if (bool != null) {
            return bool.booleanValue();
        }
        MY3jR mY3jR = zYD7SXW6;
        AJRAuthActivity aJRAuthActivity = this.njNibPNp;
        boolean zAXYSYCVY = mY3jR.aXYSYCVY(aJRAuthActivity, aJRAuthActivity.oTNo2(), p497q7.LNd998w.iQPti(this.njNibPNp), mY3jR.osx7Pl0E(), mY3jR.eLbhX59K(this.njNibPNp.getIntent(), AJRAuthActivity.awwDYus()));
        this.vo5p9AUA = Boolean.valueOf(zAXYSYCVY);
        return zAXYSYCVY;
    }

    public final void zDWsfFRp() {
        FragmentManager supportFragmentManager = this.njNibPNp.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentIQPti = supportFragmentManager.iQPti("oauth_native_login_screen");
        if (fragmentIQPti != null) {
            UvR31Td uvR31TdRtsRj = supportFragmentManager.rtsRj();
            uvR31TdRtsRj.rtsRj(fragmentIQPti);
            uvR31TdRtsRj.uTIfLNK0();
        }
    }

    public final void zPJpxWz() {
        if (osx7Pl0E()) {
            net.one97.paytm.oauth.sprint.login.host.UvR31Td.eszJ2B0a.eszJ2B0a(this.njNibPNp);
        }
    }

    public static final void rjljd6i() {
    }
}
