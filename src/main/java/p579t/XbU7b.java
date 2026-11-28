package p579t;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import p669w.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public AAnYcst aXYSYCVY = null;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public AAnYcst() {
            int iMTWLV = HicDZW.mTWLV(XbU7b.this.eszJ2B0a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iMTWLV == 0) {
                if (!XbU7b.this.eLbhX59K("flutter_assets/NOTICES.Z")) {
                    this.eszJ2B0a = null;
                    this.aXYSYCVY = null;
                    return;
                } else {
                    this.eszJ2B0a = "Flutter";
                    this.aXYSYCVY = null;
                    W7Cnq5.osx7Pl0E().rjljd6i("Development platform is: Flutter");
                    return;
                }
            }
            this.eszJ2B0a = "Unity";
            String string = XbU7b.this.eszJ2B0a.getResources().getString(iMTWLV);
            this.aXYSYCVY = string;
            W7Cnq5.osx7Pl0E().rjljd6i("Unity Editor version is: " + string);
        }
    }

    public XbU7b(Context context) {
        this.eszJ2B0a = context;
    }

    public final boolean eLbhX59K(String str) {
        if (this.eszJ2B0a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.eszJ2B0a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public String ivfTYNl() {
        return osx7Pl0E().aXYSYCVY;
    }

    public final AAnYcst osx7Pl0E() {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new AAnYcst();
        }
        return this.aXYSYCVY;
    }

    public String zDWsfFRp() {
        return osx7Pl0E().eszJ2B0a;
    }
}
