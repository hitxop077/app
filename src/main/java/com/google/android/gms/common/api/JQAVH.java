package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class JQAVH extends ApiException {
    public JQAVH(Status status) {
        super(status);
    }

    public PendingIntent getResolution() {
        return getStatus().q1ORKN();
    }

    public void startResolutionForResult(Activity activity, int i10) throws IntentSender.SendIntentException {
        getStatus().aB0u11(activity, i10);
    }
}
