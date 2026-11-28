package p487ps;

import p211gr.JmXmcSi;
import p334kr.AAnYcst;
import p577ss.RFQ3AA8;
import p725xr.GU39Hcg;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static RFQ3AA8 eszJ2B0a(String str) {
        GU39Hcg gU39HcgRjljd6i = AAnYcst.rjljd6i(str);
        if (gU39HcgRjljd6i == null) {
            try {
                gU39HcgRjljd6i = AAnYcst.qLLw0g(new JmXmcSi(str));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        if (gU39HcgRjljd6i == null) {
            return null;
        }
        return new RFQ3AA8(str, gU39HcgRjljd6i.zDWsfFRp(), gU39HcgRjljd6i.ivfTYNl(), gU39HcgRjljd6i.q1ORKN(), gU39HcgRjljd6i.dUI84(), gU39HcgRjljd6i.yxejkub());
    }
}
