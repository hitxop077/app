package Ft;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        CRONET_SOURCE_UNSPECIFIED,
        CRONET_SOURCE_STATICALLY_LINKED,
        CRONET_SOURCE_PLAY_SERVICES,
        CRONET_SOURCE_FALLBACK,
        CRONET_SOURCE_PLATFORM,
        CRONET_SOURCE_FAKE
    }

    /* JADX INFO: renamed from: Ft.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0050MY3jR {
        public EnumC0051MY3jR aXYSYCVY;
        public RFQ3AA8 dUI84;
        public long eszJ2B0a;
        public Boolean ivfTYNl;
        public int oZ7qYn;
        public RFQ3AA8 osx7Pl0E;
        public int eLbhX59K = -1;
        public AAnYcst zDWsfFRp = AAnYcst.CRONET_SOURCE_UNSPECIFIED;

        /* JADX INFO: renamed from: Ft.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public enum EnumC0051MY3jR {
            API,
            IMPL
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int zDWsfFRp;

        public RFQ3AA8(String str) {
            String[] strArrSplit = str.split("\\.");
            this.eszJ2B0a = Integer.parseInt(strArrSplit[0]);
            this.aXYSYCVY = Integer.parseInt(strArrSplit[1]);
            this.eLbhX59K = Integer.parseInt(strArrSplit[2]);
            this.zDWsfFRp = Integer.parseInt(strArrSplit[3]);
        }

        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public int eLbhX59K() {
            return this.aXYSYCVY;
        }

        public int eszJ2B0a() {
            return this.eLbhX59K;
        }

        public String toString() {
            return this.eszJ2B0a + "." + this.aXYSYCVY + "." + this.eLbhX59K + "." + this.zDWsfFRp;
        }

        public int zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    public abstract void eszJ2B0a(C0050MY3jR c0050MY3jR);
}
