package Q2;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.B7egvu;
import kotlin.jvm.internal.Intrinsics;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements RFQ3AA8 {

    /* JADX INFO: renamed from: Q2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0166MY3jR extends androidx.core.view.MY3jR {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ String zDWsfFRp;

        public C0166MY3jR(String str, boolean z10, String str2, String str3) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = z10;
            this.eLbhX59K = str2;
            this.zDWsfFRp = str3;
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(event, "event");
            super.onInitializeAccessibilityEvent(host, event);
            event.setContentDescription(this.eszJ2B0a);
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View v10, LksRT6 info) {
            Intrinsics.checkNotNullParameter(v10, "v");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(v10, info);
            String str = this.eszJ2B0a;
            boolean z10 = this.aXYSYCVY;
            String str2 = this.eLbhX59K;
            String str3 = this.zDWsfFRp;
            info.pv6OM(str);
            if (z10) {
                info.aXYSYCVY(new LksRT6.MY3jR(16, str2));
            }
            if (str3 == null || str3.length() == 0) {
                return;
            }
            info.aXYSYCVY(new LksRT6.MY3jR(32, str3));
        }
    }

    @Override // Q2.RFQ3AA8
    public void aXYSYCVY(View view, String contentDescription, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        eszJ2B0a(view, contentDescription, contentDescription, z10, str);
    }

    @Override // Q2.RFQ3AA8
    public void eszJ2B0a(View view, String contentDescription, String label, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(label, "label");
        B7egvu.iQPti(view, new C0166MY3jR(contentDescription, z10, label, str));
    }
}
