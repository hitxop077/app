package n61oxo9k;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RkdvoZ {
    public final Object eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends MY3jR {
        public AAnYcst(RkdvoZ rkdvoZ) {
            super(rkdvoZ);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.eszJ2B0a.eszJ2B0a(i10, LksRT6.iqeJCB(accessibilityNodeInfo), str, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AccessibilityNodeProvider {
        public final RkdvoZ eszJ2B0a;

        public MY3jR(RkdvoZ rkdvoZ) {
            this.eszJ2B0a = rkdvoZ;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            LksRT6 lksRT6AXYSYCVY = this.eszJ2B0a.aXYSYCVY(i10);
            if (lksRT6AXYSYCVY == null) {
                return null;
            }
            return lksRT6AXYSYCVY.pe41HzYS();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i10) {
            List listELbhX59K = this.eszJ2B0a.eLbhX59K(str, i10);
            if (listELbhX59K == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listELbhX59K.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(((LksRT6) listELbhX59K.get(i11)).pe41HzYS());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            LksRT6 lksRT6ZDWsfFRp = this.eszJ2B0a.zDWsfFRp(i10);
            if (lksRT6ZDWsfFRp == null) {
                return null;
            }
            return lksRT6ZDWsfFRp.pe41HzYS();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.eszJ2B0a.osx7Pl0E(i10, i11, bundle);
        }
    }

    public RkdvoZ() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.eszJ2B0a = new AAnYcst(this);
        } else {
            this.eszJ2B0a = new MY3jR(this);
        }
    }

    public LksRT6 aXYSYCVY(int i10) {
        return null;
    }

    public List eLbhX59K(String str, int i10) {
        return null;
    }

    public Object ivfTYNl() {
        return this.eszJ2B0a;
    }

    public boolean osx7Pl0E(int i10, int i11, Bundle bundle) {
        return false;
    }

    public LksRT6 zDWsfFRp(int i10) {
        return null;
    }

    public RkdvoZ(Object obj) {
        this.eszJ2B0a = obj;
    }

    public void eszJ2B0a(int i10, LksRT6 lksRT6, String str, Bundle bundle) {
    }
}
