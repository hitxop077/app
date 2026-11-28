package com.paytmbank.contactDiscovery.contact.communicator;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import p072c8.S9Hj6Bxi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/paytmbank/contactDiscovery/contact/communicator/ContactCommManager;", "", "<init>", "()V", "contactCommunicator", "Lcom/paytmbank/contactDiscovery/contact/communicator/ContactInterface;", "contactDiscoveryCommunicator", "getContactDiscoveryCommunicator$annotations", "getContactDiscoveryCommunicator", "()Lcom/paytmbank/contactDiscovery/contact/communicator/ContactInterface;", "initContactDiscoveryCommunicator", "", "isSampleApp", "", "initData", "initDataSample", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactCommManager {
    public static final ContactCommManager INSTANCE = new ContactCommManager();
    private static volatile ContactInterface contactCommunicator;

    private ContactCommManager() {
    }

    public static final ContactInterface getContactDiscoveryCommunicator() {
        if (contactCommunicator == null) {
            synchronized (ContactCommManager.class) {
                try {
                    if (contactCommunicator == null) {
                        INSTANCE.initContactDiscoveryCommunicator(false);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return contactCommunicator;
    }

    private final void initContactDiscoveryCommunicator(boolean isSampleApp) {
        if (contactCommunicator == null) {
            try {
                Object objNewInstance = (isSampleApp ? Class.forName(S9Hj6Bxi.eszJ2B0a.eszJ2B0a()) : Class.forName(S9Hj6Bxi.eszJ2B0a.eszJ2B0a())).newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contact.communicator.ContactInterface");
                contactCommunicator = (ContactInterface) objNewInstance;
            } catch (Exception e10) {
                e10.toString();
            } catch (Throwable th2) {
                th2.toString();
            }
        }
    }

    public final void initData() {
        initContactDiscoveryCommunicator(false);
    }

    public final void initDataSample() {
        initContactDiscoveryCommunicator(true);
    }

    @JvmStatic
    public static /* synthetic */ void getContactDiscoveryCommunicator$annotations() {
    }
}
