package net.one97.paytm.oauth.sprint.login.action;

import android.content.Context;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final String eszJ2B0a(Context context, GU39Hcg.MY3jR pageOpen) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageOpen, "pageOpen");
        String sSOToken = OauthModule.uTIfLNK0().getSSOToken();
        String str = (sSOToken == null || StringsKt.isBlank(sSOToken)) ? "0" : "1";
        String strOyaOvpOs = OAuthPreferenceHelper.eszJ2B0a.oyaOvpOs();
        String str2 = (strOyaOvpOs == null || StringsKt.isBlank(strOyaOvpOs)) ? "0" : "1";
        String str3 = pageOpen.aXYSYCVY() ? "1" : "0";
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{"at_present_in_local_cache:" + str, "rt_present_in_local_cache:" + str2, "login_page_opened:" + pageOpen.eszJ2B0a(), "fresh_login:" + str3}), "/", null, null, 0, null, null, 62, null);
    }
}
