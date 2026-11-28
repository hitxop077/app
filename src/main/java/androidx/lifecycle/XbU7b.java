package androidx.lifecycle;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements XR9Xco {
    public final N1vNRFSd njNibPNp;
    public final XR9Xco vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[VI3TfJlk.MY3jR.values().length];
            try {
                iArr[VI3TfJlk.MY3jR.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VI3TfJlk.MY3jR.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VI3TfJlk.MY3jR.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VI3TfJlk.MY3jR.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VI3TfJlk.MY3jR.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VI3TfJlk.MY3jR.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VI3TfJlk.MY3jR.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            eszJ2B0a = iArr;
        }
    }

    public XbU7b(N1vNRFSd defaultLifecycleObserver, XR9Xco xR9Xco) {
        Intrinsics.checkNotNullParameter(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.njNibPNp = defaultLifecycleObserver;
        this.vo5p9AUA = xR9Xco;
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (MY3jR.eszJ2B0a[event.ordinal()]) {
            case 1:
                this.njNibPNp.onCreate(source);
                break;
            case 2:
                this.njNibPNp.onStart(source);
                break;
            case 3:
                this.njNibPNp.onResume(source);
                break;
            case 4:
                this.njNibPNp.onPause(source);
                break;
            case 5:
                this.njNibPNp.onStop(source);
                break;
            case 6:
                this.njNibPNp.onDestroy(source);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new NoWhenBranchMatchedException();
        }
        XR9Xco xR9Xco = this.vo5p9AUA;
        if (xR9Xco != null) {
            xR9Xco.onStateChanged(source, event);
        }
    }
}
