package com.paytmbank.contactDiscovery;

import android.content.Context;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum Gyx10a {
    INSTANCE;


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f1720d = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MY3jR f1717a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            XR9Xco.MY3jR mY3jR = XR9Xco.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return mY3jR.eszJ2B0a(applicationContext).qLLw0g("pbWalletHasContactPermissionAskedBefore", false, false);
        }

        public final void eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            XR9Xco.MY3jR mY3jR = XR9Xco.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            mY3jR.eszJ2B0a(applicationContext).eImdmIyv("pbWalletHasContactPermissionAskedBefore", true, false);
        }

        public final Boolean eszJ2B0a() {
            Context context;
            Context applicationContext;
            ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
            C6.AAnYcst aAnYcstEszJ2B0a = (contactDiscoveryCommunicator == null || (context = contactDiscoveryCommunicator.getContext()) == null || (applicationContext = context.getApplicationContext()) == null) ? null : XR9Xco.eszJ2B0a.eszJ2B0a(applicationContext);
            if (aAnYcstEszJ2B0a != null) {
                return Boolean.valueOf(aAnYcstEszJ2B0a.qLLw0g("pbContactSycnConcentAsked", false, false));
            }
            return null;
        }

        public MY3jR() {
        }
    }
}
