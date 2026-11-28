package Pt;

import java.util.prefs.AbstractPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class MY3jR {
    public static final C0162MY3jR aXYSYCVY;
    public static final MY3jR eszJ2B0a;

    static {
        MY3jR mY3jR = new MY3jR();
        eszJ2B0a = mY3jR;
        aXYSYCVY = mY3jR.new C0162MY3jR();
    }

    public static String aXYSYCVY(byte[] bArr) {
        C0162MY3jR c0162MY3jR = aXYSYCVY;
        c0162MY3jR.putByteArray("aKey", bArr);
        return c0162MY3jR.eszJ2B0a();
    }

    public static String eszJ2B0a(String str) {
        C0162MY3jR c0162MY3jR = aXYSYCVY;
        c0162MY3jR.putByteArray("akey", str.getBytes());
        return c0162MY3jR.eszJ2B0a();
    }

    /* JADX INFO: renamed from: Pt.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0162MY3jR extends AbstractPreferences {
        public String eszJ2B0a;

        public C0162MY3jR() {
            super(null, "");
            this.eszJ2B0a = null;
        }

        @Override // java.util.prefs.AbstractPreferences
        public AbstractPreferences childSpi(String str) {
            return null;
        }

        @Override // java.util.prefs.AbstractPreferences
        public String[] childrenNamesSpi() {
            return null;
        }

        public String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // java.util.prefs.AbstractPreferences
        public String getSpi(String str) {
            return null;
        }

        @Override // java.util.prefs.AbstractPreferences
        public String[] keysSpi() {
            return null;
        }

        @Override // java.util.prefs.AbstractPreferences
        public void putSpi(String str, String str2) {
            this.eszJ2B0a = str2;
        }

        @Override // java.util.prefs.AbstractPreferences
        public void flushSpi() {
        }

        @Override // java.util.prefs.AbstractPreferences
        public void removeNodeSpi() {
        }

        @Override // java.util.prefs.AbstractPreferences
        public void syncSpi() {
        }

        @Override // java.util.prefs.AbstractPreferences
        public void removeSpi(String str) {
        }
    }
}
