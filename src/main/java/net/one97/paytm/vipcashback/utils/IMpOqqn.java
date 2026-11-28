package net.one97.paytm.vipcashback.utils;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class IMpOqqn {
    public static final IMpOqqn eszJ2B0a = new IMpOqqn();
    public static final int aXYSYCVY = Mp.W7Cnq5.accessibility_action_reveal_scratch_card;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.core.view.MY3jR {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(String str, Function0 function0) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = function0;
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(IMpOqqn.aXYSYCVY, this.eszJ2B0a));
        }

        @Override // androidx.core.view.MY3jR
        public boolean performAccessibilityAction(View host, int i10, Bundle bundle) {
            Intrinsics.checkNotNullParameter(host, "host");
            if (i10 != IMpOqqn.aXYSYCVY) {
                return super.performAccessibilityAction(host, i10, bundle);
            }
            this.aXYSYCVY.invoke();
            return true;
        }
    }

    public static final boolean zDWsfFRp(Function0 function0, View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1) {
            return false;
        }
        if (i10 != 66 && i10 != 160 && i10 != 23) {
            return false;
        }
        function0.invoke();
        return true;
    }

    public final void eLbhX59K(View view, String actionLabel, final Function0 onReveal) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(actionLabel, "actionLabel");
        Intrinsics.checkNotNullParameter(onReveal, "onReveal");
        view.setFocusable(true);
        view.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.vipcashback.utils.RkdvoZ
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i10, KeyEvent keyEvent) {
                return IMpOqqn.zDWsfFRp(onReveal, view2, i10, keyEvent);
            }
        });
        androidx.core.view.B7egvu.iQPti(view, new MY3jR(actionLabel, onReveal));
    }
}
