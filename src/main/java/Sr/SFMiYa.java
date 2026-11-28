package Sr;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SFMiYa {
    public static final Map eszJ2B0a;

    static {
        HashMap map = new HashMap();
        map.put("RIPEMD128", wt.HicDZW.ivfTYNl(13004));
        map.put("RIPEMD160", wt.HicDZW.ivfTYNl(12748));
        map.put("SHA-1", wt.HicDZW.ivfTYNl(13260));
        map.put("SHA-224", wt.HicDZW.ivfTYNl(14540));
        map.put("SHA-256", wt.HicDZW.ivfTYNl(13516));
        map.put("SHA-384", wt.HicDZW.ivfTYNl(14028));
        map.put("SHA-512", wt.HicDZW.ivfTYNl(13772));
        map.put("SHA-512/224", wt.HicDZW.ivfTYNl(14796));
        map.put("SHA-512/256", wt.HicDZW.ivfTYNl(15052));
        map.put("Whirlpool", wt.HicDZW.ivfTYNl(14284));
        eszJ2B0a = Collections.unmodifiableMap(map);
    }

    public static Integer eszJ2B0a(LksRT6 lksRT6) {
        return (Integer) eszJ2B0a.get(lksRT6.getAlgorithmName());
    }
}
