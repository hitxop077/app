package zo31g;

import com.google.android.exoplayer2.LzHtV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface AAnYcst {
    public static final AAnYcst eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AAnYcst {
        @Override // zo31g.AAnYcst
        public boolean aXYSYCVY(LzHtV lzHtV) {
            String str = lzHtV.ca3iT;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // zo31g.AAnYcst
        public zo31g.MY3jR eLbhX59K(LzHtV lzHtV) {
            String str = lzHtV.ca3iT;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new plf9c.MY3jR();
                    case "application/x-icy":
                        return new bcdvmd.MY3jR();
                    case "application/id3":
                        return new ac4fz.AAnYcst();
                    case "application/x-emsg":
                        return new zvuu85k0.MY3jR();
                    case "application/x-scte35":
                        return new wc8yqyp.MY3jR();
                }
            }
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    boolean aXYSYCVY(LzHtV lzHtV);

    zo31g.MY3jR eLbhX59K(LzHtV lzHtV);
}
