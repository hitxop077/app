package Bc;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.exoplayer2.OTtpwH;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.common.utils.shareDeeplink.ShareBroadcastReceiver;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.gtm.LNd998w;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public static final String zPJpxWz = "NativeShare";
    public IDClkQ0 eszJ2B0a;
    public final String aXYSYCVY = "text";
    public final String eLbhX59K = "share_deeplink_fired";
    public final String zDWsfFRp = "Deeplink for Share Screen";
    public final String ivfTYNl = "content_shared";
    public final String osx7Pl0E = "Content Shared on other social media platforms";
    public final String dUI84 = SFConstants.ITEM_TYPE_INTERSTITIAL_BS;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Lx1jI {
        @Override // com.paytm.eventflux.sdk.Lx1jI
        public String getSubscriberName() {
            return CJRCommonNetworkCall.VerticalId.JARVIS + "SHARE";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public static /* synthetic */ void dUI84(RFQ3AA8 rfq3aa8, Context context, String str, String str2, String str3, String str4, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        String str5 = str3;
        if ((i10 & 16) != 0) {
            str4 = "";
        }
        String str6 = str4;
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        rfq3aa8.osx7Pl0E(context, str, str2, str5, str6, z10);
    }

    public static final boolean qLLw0g(RFQ3AA8 rfq3aa8, Context context, String str, String str2, com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event.eszJ2B0a() instanceof p289jd.RFQ3AA8)) {
            return true;
        }
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        HicDZW hicDZWELbhX59K = event.eLbhX59K();
        Objects.toString(gU39HcgEszJ2B0a);
        Objects.toString(hicDZWELbhX59K);
        GU39Hcg gU39HcgEszJ2B0a2 = event.eszJ2B0a();
        Intrinsics.checkNotNull(gU39HcgEszJ2B0a2, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.CommonModel");
        dUI84(rfq3aa8, context, str, str2, null, ((p289jd.RFQ3AA8) gU39HcgEszJ2B0a2).eszJ2B0a(), true, 8, null);
        rfq3aa8.q1ORKN();
        return true;
    }

    public static final boolean zPJpxWz(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public final IDClkQ0 eLbhX59K() {
        IDClkQ0 iDClkQ0 = this.eszJ2B0a;
        if (iDClkQ0 != null) {
            return iDClkQ0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        return null;
    }

    public final void ivfTYNl(Context context, String str, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.SEND");
        if (Intrinsics.areEqual(str2, this.aXYSYCVY)) {
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        context.startActivity(Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, OTtpwH.ERROR_CODE_DECODER_INIT_FAILED, new Intent(context, (Class<?>) ShareBroadcastReceiver.class), 167772160).getIntentSender()));
        dUI84(this, context, this.aXYSYCVY, String.valueOf(str), str3, null, false, 48, null);
    }

    public final void oZ7qYn(IDClkQ0 iDClkQ0) {
        Intrinsics.checkNotNullParameter(iDClkQ0, "<set-?>");
        this.eszJ2B0a = iDClkQ0;
    }

    public final void osx7Pl0E(Context context, String str, String str2, String str3, String str4, boolean z10) {
        if (z10) {
            LNd998w.dSqtT(context, "", this.ivfTYNl, this.osx7Pl0E, str, str2, str4, "", this.dUI84, "");
        } else {
            LNd998w.dSqtT(context, "", this.eLbhX59K, this.zDWsfFRp, str, str2, str4, "", str3, "");
        }
    }

    public final void q1ORKN() {
        IDClkQ0.MY3jR.eszJ2B0a(eLbhX59K(), null, 1, null);
    }

    public final void rjljd6i(final Context context, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        oZ7qYn(N1vNRFSd.eszJ2B0a.mTWLV(new AAnYcst(), EventType.NATIVE_SHARE, new Function1() { // from class: Bc.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RFQ3AA8.zPJpxWz((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: Bc.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RFQ3AA8.qLLw0g(this.njNibPNp, context, str, str2, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }));
    }

    public final void zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        String queryParameter = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("type") : null;
        String queryParameter2 = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("content") : null;
        String queryParameter3 = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("source") : null;
        rjljd6i(context, queryParameter, queryParameter2);
        ivfTYNl(context, queryParameter2, queryParameter, queryParameter3);
    }
}
