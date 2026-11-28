package org.bouncycastle.jcajce.provider.util;

import java.util.HashMap;
import java.util.Map;
import p211gr.JmXmcSi;
import p243hs.MY3jR;
import p427nr.AAnYcst;
import p486pr.SFMiYa;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class SecretKeyUtil {
    private static Map keySizes;

    static {
        HashMap map = new HashMap();
        keySizes = map;
        map.put(SFMiYa.oFBLnx7.d3penA(), HicDZW.ivfTYNl(192));
        keySizes.put(AAnYcst.eImdmIyv, HicDZW.ivfTYNl(128));
        keySizes.put(AAnYcst.egsKh, HicDZW.ivfTYNl(192));
        keySizes.put(AAnYcst.sVizei, HicDZW.ivfTYNl(256));
        keySizes.put(MY3jR.eszJ2B0a, HicDZW.ivfTYNl(128));
        keySizes.put(MY3jR.aXYSYCVY, HicDZW.ivfTYNl(192));
        keySizes.put(MY3jR.eLbhX59K, HicDZW.ivfTYNl(256));
    }

    public static int getKeySize(JmXmcSi jmXmcSi) {
        Integer num = (Integer) keySizes.get(jmXmcSi);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
