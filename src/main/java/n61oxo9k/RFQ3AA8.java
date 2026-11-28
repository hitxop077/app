package n61oxo9k;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements AccessibilityManager.TouchExplorationStateChangeListener {
        public final MY3jR eszJ2B0a;

        public AAnYcst(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AAnYcst) {
                return this.eszJ2B0a.equals(((AAnYcst) obj).eszJ2B0a);
            }
            return false;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z10) {
            this.eszJ2B0a.onTouchExplorationStateChanged(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void onTouchExplorationStateChanged(boolean z10);
    }

    public static boolean aXYSYCVY(AccessibilityManager accessibilityManager, MY3jR mY3jR) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new AAnYcst(mY3jR));
    }

    public static boolean eszJ2B0a(AccessibilityManager accessibilityManager, MY3jR mY3jR) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new AAnYcst(mY3jR));
    }
}
