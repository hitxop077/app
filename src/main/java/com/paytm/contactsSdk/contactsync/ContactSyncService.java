package com.paytm.contactsSdk.contactsync;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytm/contactsSdk/contactsync/ContactSyncService;", "Landroid/app/Service;", "<init>", "()V", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactSyncService extends Service {
    public static ContactSyncAdapter sContactSyncAdapter;
    public static final Object sSyncAdapterLock = new Object();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        ContactSyncAdapter contactSyncAdapter = sContactSyncAdapter;
        IBinder syncAdapterBinder = contactSyncAdapter != null ? contactSyncAdapter.getSyncAdapterBinder() : null;
        if (syncAdapterBinder != null) {
            return syncAdapterBinder;
        }
        throw new IllegalStateException();
    }

    @Override // android.app.Service
    public final void onCreate() {
        synchronized (sSyncAdapterLock) {
            try {
                ContactSyncAdapter contactSyncAdapter = sContactSyncAdapter;
                if (contactSyncAdapter == null) {
                    Context applicationContext = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    contactSyncAdapter = new ContactSyncAdapter(applicationContext);
                }
                sContactSyncAdapter = contactSyncAdapter;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
