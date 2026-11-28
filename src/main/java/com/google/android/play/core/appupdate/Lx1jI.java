package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements uqdv3pcz.MY3jR {
    public final /* synthetic */ Activity eszJ2B0a;

    public Lx1jI(Bv3FS bv3FS, Activity activity) {
        this.eszJ2B0a = activity;
    }

    @Override // uqdv3pcz.MY3jR
    public final void eszJ2B0a(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        this.eszJ2B0a.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }
}
