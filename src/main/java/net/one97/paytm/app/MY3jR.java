package net.one97.paytm.app;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements com.paytm.android.chat.managers.connectivity.VVpVRy {
    public volatile boolean aXYSYCVY;
    public final AliKj1I eszJ2B0a = RNKsLmd.aXYSYCVY(0, 64, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 1, null);

    /* JADX INFO: renamed from: net.one97.paytm.app.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1584MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.lifecycle.VI3TfJlk.MY3jR.values().length];
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    @Override // com.paytm.android.chat.managers.connectivity.VVpVRy
    public kotlinx.coroutines.flow.HicDZW aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final void eLbhX59K(androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i10 = C1584MY3jR.eszJ2B0a[event.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.aXYSYCVY = true;
        } else if (i10 == 3) {
            this.aXYSYCVY = false;
        }
        this.eszJ2B0a.eLbhX59K(event);
    }

    @Override // com.paytm.android.chat.managers.connectivity.VVpVRy
    public boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
