package yse280u;

import android.content.res.Configuration;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public final HashMap eszJ2B0a = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final Resources.Theme eszJ2B0a;

        public AAnYcst(Resources.Theme theme, int i10) {
            this.eszJ2B0a = theme;
            this.aXYSYCVY = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "Key(theme=" + this.eszJ2B0a + ", id=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final androidx.compose.ui.graphics.vector.LNd998w eszJ2B0a;

        public MY3jR(androidx.compose.ui.graphics.vector.LNd998w lNd998w, int i10) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = i10;
        }

        public final androidx.compose.ui.graphics.vector.LNd998w aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "ImageVectorEntry(imageVector=" + this.eszJ2B0a + ", configFlags=" + this.aXYSYCVY + ')';
        }
    }

    public final MY3jR aXYSYCVY(AAnYcst aAnYcst) {
        WeakReference weakReference = (WeakReference) this.eszJ2B0a.get(aAnYcst);
        if (weakReference != null) {
            return (MY3jR) weakReference.get();
        }
        return null;
    }

    public final void eLbhX59K(int i10) {
        Iterator it2 = this.eszJ2B0a.entrySet().iterator();
        while (it2.hasNext()) {
            MY3jR mY3jR = (MY3jR) ((WeakReference) ((Map.Entry) it2.next()).getValue()).get();
            if (mY3jR == null || Configuration.needNewResources(i10, mY3jR.eszJ2B0a())) {
                it2.remove();
            }
        }
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.clear();
    }

    public final void zDWsfFRp(AAnYcst aAnYcst, MY3jR mY3jR) {
        this.eszJ2B0a.put(aAnYcst, new WeakReference(mY3jR));
    }
}
