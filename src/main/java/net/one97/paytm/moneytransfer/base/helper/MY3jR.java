package net.one97.paytm.moneytransfer.base.helper;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements p684wf.AAnYcst {
    public static final C1647MY3jR aXYSYCVY = new C1647MY3jR(null);
    public static final int eLbhX59K = 8;
    public static volatile boolean zDWsfFRp;
    public final Application eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.base.helper.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1647MY3jR {
        public /* synthetic */ C1647MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Application context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (MY3jR.zDWsfFRp) {
                return;
            }
            p684wf.MY3jR mY3jR = p684wf.MY3jR.eszJ2B0a;
            if (mY3jR.osx7Pl0E()) {
                return;
            }
            mY3jR.ivfTYNl(new MY3jR(context, null));
            MY3jR.zDWsfFRp = true;
        }

        public C1647MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(Application application, DefaultConstructorMarker defaultConstructorMarker) {
        this(application);
    }

    public static final int qLLw0g(String str, String str2, Resources resources) {
        return resources.getIdentifier(str, "string", str2);
    }

    public static final String zPJpxWz(Object[] objArr, Ref.IntRef intRef, Context context) {
        String string = objArr.length == 0 ? context.getString(intRef.element) : context.getString(intRef.element, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p684wf.AAnYcst
    public String aXYSYCVY(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String stringfromGTM = SvaBAkIt.aXYSYCVY.eLbhX59K().getStringfromGTM(key, str == null ? "" : str);
            return stringfromGTM == null ? str : stringfromGTM;
        } catch (Exception unused) {
        }
    }

    @Override // p684wf.AAnYcst
    public void dUI84(String message1, String message2, String flow, String screenName) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(message1, "message1");
        Intrinsics.checkNotNullParameter(message2, "message2");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        new CLlibHawkeyeEventBuilder().setCustomMessage(message1).setScreenName(screenName).setFlow(flow).setVerticalId("TPAP_MONEYTRANSFER").pushHawkEyeEvent(this.eszJ2B0a);
    }

    @Override // p684wf.AAnYcst
    public boolean eLbhX59K() {
        return UpiGTMLoader.pv6OM().nimiGA();
    }

    @Override // p684wf.AAnYcst
    public void eszJ2B0a(String str, String action, String screenName, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        new AnalyticsEventBuilder("KMM Analytics Interface").action(action).category(str).screenName(screenName).label(1, str2).label(2, str3).label(3, str4).label(4, str5).label(5, str6).label(6, str7).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p684wf.AAnYcst
    public Boolean ivfTYNl(String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Boolean.valueOf(SvaBAkIt.aXYSYCVY.eLbhX59K().getBooleanfromGTM(key, bool != null ? bool.booleanValue() : false));
        } catch (Exception unused) {
            return bool;
        }
    }

    @Override // p684wf.AAnYcst
    public String osx7Pl0E(String key, Object... args) {
        ContextWrapper baseContext;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            String packageName = this.eszJ2B0a.getPackageName();
            try {
                baseContext = SvaBAkIt.aXYSYCVY.eLbhX59K().getBaseContext(this.eszJ2B0a);
            } catch (Exception unused) {
                baseContext = null;
            }
            Ref.IntRef intRef = new Ref.IntRef();
            Resources resources = this.eszJ2B0a.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            int iQLLw0g = qLLw0g(key, packageName, resources);
            intRef.element = iQLLw0g;
            if (iQLLw0g == 0 && baseContext != null) {
                Resources resources2 = baseContext.getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                intRef.element = qLLw0g(key, packageName, resources2);
            }
            String localizedString = net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().getLocalizedString(key);
            if (localizedString != null) {
                return localizedString;
            }
            if (intRef.element == 0) {
                return key;
            }
            if (baseContext == null) {
                return zPJpxWz(args, intRef, this.eszJ2B0a);
            }
            try {
                key = zPJpxWz(args, intRef, baseContext);
                return key;
            } catch (Exception unused2) {
                return zPJpxWz(args, intRef, this.eszJ2B0a);
            }
        } catch (Exception unused3) {
            return key;
        }
    }

    @Override // p684wf.AAnYcst
    public String zDWsfFRp(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        try {
            return SvaBAkIt.aXYSYCVY.eLbhX59K().rtsRj(raw);
        } catch (Exception unused) {
            return null;
        }
    }

    public MY3jR(Application application) {
        this.eszJ2B0a = application;
    }
}
