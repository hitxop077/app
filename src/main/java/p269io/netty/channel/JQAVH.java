package p269io.netty.channel;

import Ia.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface JQAVH extends JmXmcSi {
    public static final JQAVH eszJ2B0a = new MY3jR();
    public static final JQAVH aXYSYCVY = new AAnYcst();
    public static final JQAVH eLbhX59K = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements JQAVH {
        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(HicDZW hicDZW) {
            if (hicDZW.jAM6dcNA()) {
                return;
            }
            hicDZW.dUI84().close();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements JQAVH {
        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(HicDZW hicDZW) {
            hicDZW.dUI84().close();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements JQAVH {
        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(HicDZW hicDZW) {
            if (hicDZW.jAM6dcNA()) {
                return;
            }
            hicDZW.dUI84().pipeline().eTQUrp(hicDZW.osx7Pl0E());
        }
    }
}
