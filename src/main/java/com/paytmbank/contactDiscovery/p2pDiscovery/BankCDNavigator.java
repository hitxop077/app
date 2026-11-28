package com.paytmbank.contactDiscovery.p2pDiscovery;

import android.content.Context;
import android.content.Intent;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/paytmbank/contactDiscovery/p2pDiscovery/BankCDNavigator;", "", "<init>", "()V", "lastLaunchTime", "", "startCDFromDeeplink", "", "context", "Landroid/content/Context;", "deepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/contactDiscovery/p2plibalias/P2PDeepLinkData;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "canLaunch", "", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankCDNavigator {
    public static final BankCDNavigator INSTANCE = new BankCDNavigator();
    private static long lastLaunchTime;

    private BankCDNavigator() {
    }

    private final boolean canLaunch() {
        ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
        int integerFromGTM = contactDiscoveryCommunicator != null ? contactDiscoveryCommunicator.getIntegerFromGTM("bankContactPayDebounceTime", 1000) : 1000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastLaunchTime <= integerFromGTM) {
            return false;
        }
        lastLaunchTime = jCurrentTimeMillis;
        return true;
    }

    public final void startCDFromDeeplink(Context context, DeepLinkData deepLinkData, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.addFlags(603979776);
        if (canLaunch()) {
            context.startActivity(intent);
        }
    }
}
