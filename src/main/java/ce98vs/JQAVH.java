package ce98vs;

import com.google.android.exoplayer2.LzHtV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface JQAVH {
    public static final JQAVH eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JQAVH {
        @Override // ce98vs.JQAVH
        public boolean aXYSYCVY(LzHtV lzHtV) {
            String str = lzHtV.ca3iT;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || "text/x-exoplayer-cues".equals(str);
        }

        @Override // ce98vs.JQAVH
        public GU39Hcg eLbhX59K(LzHtV lzHtV) {
            String str = lzHtV.ca3iT;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new jo8yzlz.MY3jR(lzHtV.xnFvJEz);
                    case "application/pgs":
                        return new sj81are.MY3jR();
                    case "application/x-mp4-vtt":
                        return new ohz1s7.MY3jR();
                    case "text/vtt":
                        return new ohz1s7.GU39Hcg();
                    case "application/x-quicktime-tx3g":
                        return new decofa.MY3jR(lzHtV.xnFvJEz);
                    case "text/x-ssa":
                        return new fn9tk1.MY3jR(lzHtV.xnFvJEz);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new e2ock.MY3jR(str, lzHtV.tEbMphw, 16000L);
                    case "text/x-exoplayer-cues":
                        return new N1vNRFSd();
                    case "application/cea-708":
                        return new e2ock.RFQ3AA8(lzHtV.tEbMphw, lzHtV.xnFvJEz);
                    case "application/x-subrip":
                        return new a3ews.MY3jR();
                    case "application/ttml+xml":
                        return new plmyuea.RFQ3AA8();
                }
            }
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    boolean aXYSYCVY(LzHtV lzHtV);

    GU39Hcg eLbhX59K(LzHtV lzHtV);
}
