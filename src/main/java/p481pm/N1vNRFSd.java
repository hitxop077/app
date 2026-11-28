package p481pm;

import android.os.AsyncTask;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd extends AsyncTask {
    public final Function0 eszJ2B0a;

    public N1vNRFSd(Function0 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.eszJ2B0a = handler;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.eszJ2B0a.invoke();
        return null;
    }
}
