package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd extends ContextWrapper {
    public static final SFMiYa qLLw0g = new AAnYcst();
    public final wjvz9nzo.XbU7b.AAnYcst aXYSYCVY;
    public final d14g6x.Lx1jI dUI84;
    public final as0iydu.W7Cnq5 eLbhX59K;
    public final hw7y7j.AAnYcst eszJ2B0a;
    public final List ivfTYNl;
    public final XbU7b oZ7qYn;
    public final Map osx7Pl0E;
    public final int rjljd6i;
    public final RFQ3AA8.MY3jR zDWsfFRp;
    public m4vzy.GU39Hcg zPJpxWz;

    public N1vNRFSd(Context context, hw7y7j.AAnYcst aAnYcst, wjvz9nzo.XbU7b.AAnYcst aAnYcst2, as0iydu.W7Cnq5 w7Cnq5, RFQ3AA8.MY3jR mY3jR, Map map, List list, d14g6x.Lx1jI lx1jI, XbU7b xbU7b, int i10) {
        super(context.getApplicationContext());
        this.eszJ2B0a = aAnYcst;
        this.eLbhX59K = w7Cnq5;
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = list;
        this.osx7Pl0E = map;
        this.dUI84 = lx1jI;
        this.oZ7qYn = xbU7b;
        this.rjljd6i = i10;
        this.aXYSYCVY = wjvz9nzo.XbU7b.eszJ2B0a(aAnYcst2);
    }

    public hw7y7j.AAnYcst aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public XbU7b dUI84() {
        return this.oZ7qYn;
    }

    public List eLbhX59K() {
        return this.ivfTYNl;
    }

    public as0iydu.Lx1jI eszJ2B0a(ImageView imageView, Class cls) {
        return this.eLbhX59K.eszJ2B0a(imageView, cls);
    }

    public SFMiYa ivfTYNl(Class cls) {
        SFMiYa sFMiYa = (SFMiYa) this.osx7Pl0E.get(cls);
        if (sFMiYa == null) {
            for (Map.Entry entry : this.osx7Pl0E.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    sFMiYa = (SFMiYa) entry.getValue();
                }
            }
        }
        return sFMiYa == null ? qLLw0g : sFMiYa;
    }

    public int oZ7qYn() {
        return this.rjljd6i;
    }

    public d14g6x.Lx1jI osx7Pl0E() {
        return this.dUI84;
    }

    public JQAVH rjljd6i() {
        return (JQAVH) this.aXYSYCVY.get();
    }

    public synchronized m4vzy.GU39Hcg zDWsfFRp() {
        try {
            if (this.zPJpxWz == null) {
                this.zPJpxWz = (m4vzy.GU39Hcg) this.zDWsfFRp.build().oqgjooY();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.zPJpxWz;
    }
}
