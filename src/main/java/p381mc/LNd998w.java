package p381mc;

import android.app.Activity;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final boolean aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NUIvmoc.eszJ2B0a.yxejkub();
    }

    public final void eszJ2B0a(Activity activity, Function0 onDownloadComplete, Function1 onDownloadFailed) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onDownloadComplete, "onDownloadComplete");
        Intrinsics.checkNotNullParameter(onDownloadFailed, "onDownloadFailed");
        NUIvmoc.eszJ2B0a.rjljd6i(activity, new AAnYcst(onDownloadComplete, onDownloadFailed));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements NUIvmoc.MY3jR {
        public final /* synthetic */ Function1 aXYSYCVY;
        public final /* synthetic */ Function0 eszJ2B0a;

        public AAnYcst(Function0 function0, Function1 function1) {
            this.eszJ2B0a = function0;
            this.aXYSYCVY = function1;
        }

        @Override // mc.NUIvmoc.MY3jR
        public void aXYSYCVY(int i10) {
            AXWzg4r.eszJ2B0a.aXYSYCVY("CallingDfmDownloadManager", "downloadDfm failed with code " + i10);
            this.aXYSYCVY.invoke(Integer.valueOf(i10));
        }

        @Override // mc.NUIvmoc.MY3jR
        public void eLbhX59K() {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingDfmDownloadManager", "downloadDfm - waiting for the user to confirm Play's install prompt");
        }

        @Override // mc.NUIvmoc.MY3jR
        public void eszJ2B0a() {
            this.eszJ2B0a.invoke();
        }

        @Override // mc.NUIvmoc.MY3jR
        public void onCancelled() {
            this.aXYSYCVY.invoke(Integer.MIN_VALUE);
        }

        @Override // mc.NUIvmoc.MY3jR
        public void zDWsfFRp(int i10) {
        }
    }
}
