package rc50y;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final C2217AAnYcst zDWsfFRp;

    /* JADX INFO: renamed from: rc50y.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2217AAnYcst {
        public final String aXYSYCVY;
        public final List eLbhX59K;
        public final String eszJ2B0a;

        public C2217AAnYcst(String str, String str2, List list) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = list;
        }

        public Bundle eszJ2B0a() {
            Bundle bundle = new Bundle();
            bundle.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.eszJ2B0a);
            bundle.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.aXYSYCVY);
            if (this.eLbhX59K != null) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                Iterator it2 = this.eLbhX59K.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((MY3jR) it2.next()).eszJ2B0a());
                }
                bundle.putParcelableArrayList("androidx.browser.trusted.sharing.KEY_FILES", arrayList);
            }
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final List aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String str, List list) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = Collections.unmodifiableList(list);
        }

        public Bundle eszJ2B0a() {
            Bundle bundle = new Bundle();
            bundle.putString("androidx.browser.trusted.sharing.KEY_FILE_NAME", this.eszJ2B0a);
            bundle.putStringArrayList("androidx.browser.trusted.sharing.KEY_ACCEPTED_TYPES", new ArrayList<>(this.aXYSYCVY));
            return bundle;
        }
    }

    public AAnYcst(String str, String str2, String str3, C2217AAnYcst c2217AAnYcst) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = c2217AAnYcst;
    }

    public Bundle eszJ2B0a() {
        Bundle bundle = new Bundle();
        bundle.putString("androidx.browser.trusted.sharing.KEY_ACTION", this.eszJ2B0a);
        bundle.putString("androidx.browser.trusted.sharing.KEY_METHOD", this.aXYSYCVY);
        bundle.putString("androidx.browser.trusted.sharing.KEY_ENCTYPE", this.eLbhX59K);
        bundle.putBundle("androidx.browser.trusted.sharing.KEY_PARAMS", this.zDWsfFRp.eszJ2B0a());
        return bundle;
    }
}
