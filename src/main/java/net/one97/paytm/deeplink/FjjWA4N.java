package net.one97.paytm.deeplink;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p482pn.ConsentMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class FjjWA4N {
    public static final FjjWA4N eszJ2B0a = new FjjWA4N();

    public final JmXmcSi aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (!(context instanceof FragmentActivity)) {
            return new JmXmcSi.MY3jR("Sms deeplink to show consent dialog failed");
        }
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        String queryParameter = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter(p497q7.SFMiYa.SMS_CONSENT_PREF_ARRAY_KEY) : null;
        Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
        String queryParameter2 = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter("screen_name") : null;
        ArrayList arrayListEszJ2B0a = net.one97.paytm.smssdk.U080F.eszJ2B0a.eszJ2B0a(queryParameter);
        ConsentMetaData consentMetaData = new ConsentMetaData(false, true, arrayListEszJ2B0a.isEmpty() ? null : arrayListEszJ2B0a, queryParameter2);
        consentMetaData.setSmsInvocationSource(p542rn.AAnYcst.DEEPLINK);
        net.one97.paytm.smssdk.JQAVH.eszJ2B0a.m7KrVcu((FragmentActivity) context, consentMetaData, new MY3jR());
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals$default(deepLinkData.getUrlType(), "global-sms-wa-consent", false, 2, null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements net.one97.paytm.smssdk.consent.LNd998w {
        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void aXYSYCVY(boolean z10, int i10, String str, String str2, String str3) {
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void eszJ2B0a(Map map, int i10, String str, String str2, String str3) {
        }
    }
}
