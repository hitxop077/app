package p714xg;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.color.SprintColorDelegate;
import com.paytm.sprint.sdk.color.SprintColorDelegateKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nozcevf.LNd998w;
import p261ig.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final boolean aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public final ANa7XE eLbhX59K(Context context, String token) {
        SprintColorDelegate colorDelegate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        String strRemovePrefix = StringsKt.removePrefix(StringsKt.removePrefix(token, (CharSequence) SprintColorDelegateKt.COLOR_TOKEN_PREFIX), (CharSequence) SprintColorDelegateKt.COLOR_TOKEN_PREFIX);
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        if (config == null || (colorDelegate = config.getColorDelegate()) == null) {
            return null;
        }
        Object objResolveColorToken = colorDelegate.resolveColorToken(strRemovePrefix);
        if (objResolveColorToken == null) {
            objResolveColorToken = colorDelegate.resolveColorToken(SprintColorDelegateKt.COLOR_TOKEN_PREFIX + strRemovePrefix);
        }
        return osx7Pl0E(objResolveColorToken);
    }

    public final boolean eszJ2B0a(Context context) {
        SprintColorDelegate colorDelegate;
        Intrinsics.checkNotNullParameter(context, "context");
        SprintSDK sprintSDK = SprintSDK.INSTANCE;
        if (!sprintSDK.isInitialized()) {
            return aXYSYCVY(context);
        }
        SprintConfig config = sprintSDK.getConfig();
        return (config == null || (colorDelegate = config.getColorDelegate()) == null) ? aXYSYCVY(context) : colorDelegate.isDarkMode();
    }

    public final Context ivfTYNl(Context base, boolean z10) {
        Intrinsics.checkNotNullParameter(base, "base");
        Context applicationContext = base.getApplicationContext();
        Configuration configuration = new Configuration(applicationContext.getResources().getConfiguration());
        configuration.uiMode = (z10 ? 32 : 16) | (configuration.uiMode & (-49));
        return new LNd998w(applicationContext.createConfigurationContext(configuration), O5Z56VT6.OauthSprintLoginTheme);
    }

    public final ANa7XE osx7Pl0E(Object obj) {
        if (obj instanceof ANa7XE) {
            return (ANa7XE) obj;
        }
        if (obj instanceof Integer) {
            return ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(((Number) obj).intValue()));
        }
        return null;
    }

    public final Integer zDWsfFRp(Context context, String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        ANa7XE aNa7XEELbhX59K = eLbhX59K(context, token);
        if (aNa7XEELbhX59K != null) {
            return Integer.valueOf(IvVqPzQ.qLLw0g(aNa7XEELbhX59K.sMxPLer()));
        }
        return null;
    }
}
