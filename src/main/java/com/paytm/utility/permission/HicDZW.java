package com.paytm.utility.permission;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.permission.PermissionEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW implements com.paytm.eventflux.sdk.JQAVH {
    public static volatile boolean gmzPK;
    public static final HicDZW njNibPNp = new HicDZW();
    public static final EventType vo5p9AUA = EventType.PERMISSIONS_STATE_CHANGE;
    public static final int zYD7SXW6 = 8;

    public final synchronized void aXYSYCVY() {
        if (!gmzPK) {
            com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, CollectionsKt.listOf(vo5p9AUA));
            gmzPK = true;
        }
    }

    public final void eszJ2B0a(PermissionEvent.EventType eventType, List permissions) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        aXYSYCVY();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, vo5p9AUA, new PermissionEvent(eventType, permissions));
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return "UTILITY";
    }
}
