package ypmo8tp;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends N1vNRFSd {
        public final ActivityOptions eszJ2B0a;

        public MY3jR(ActivityOptions activityOptions) {
            this.eszJ2B0a = activityOptions;
        }

        @Override // ypmo8tp.N1vNRFSd
        public Bundle eLbhX59K() {
            return this.eszJ2B0a.toBundle();
        }
    }

    public static N1vNRFSd aXYSYCVY(Activity activity, View view, String str) {
        return new MY3jR(ActivityOptions.makeSceneTransitionAnimation(activity, view, str));
    }

    public static N1vNRFSd eszJ2B0a(Context context, int i10, int i11) {
        return new MY3jR(ActivityOptions.makeCustomAnimation(context, i10, i11));
    }

    public abstract Bundle eLbhX59K();
}
