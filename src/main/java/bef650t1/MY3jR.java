package bef650t1;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wjevkne.XbU7b;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements com.bumptech.glide.load.model.AAnYcst {
    public final XbU7b aXYSYCVY;
    public final com.bumptech.glide.load.model.AAnYcst eszJ2B0a;

    public MY3jR(com.bumptech.glide.load.model.AAnYcst aAnYcst, XbU7b xbU7b) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = xbU7b;
    }

    public static List eLbhX59K(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(new wjevkne.AAnYcst((String) it2.next()));
        }
        return arrayList;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    public com.bumptech.glide.load.model.AAnYcst.MY3jR eszJ2B0a(Object obj, int i10, int i11, HicDZW hicDZW) {
        XbU7b xbU7b = this.aXYSYCVY;
        wjevkne.AAnYcst aAnYcst = xbU7b != null ? (wjevkne.AAnYcst) xbU7b.eszJ2B0a(obj, i10, i11) : null;
        if (aAnYcst == null) {
            String strOsx7Pl0E = osx7Pl0E(obj, i10, i11, hicDZW);
            if (TextUtils.isEmpty(strOsx7Pl0E)) {
                return null;
            }
            wjevkne.AAnYcst aAnYcst2 = new wjevkne.AAnYcst(strOsx7Pl0E, ivfTYNl(obj, i10, i11, hicDZW));
            XbU7b xbU7b2 = this.aXYSYCVY;
            if (xbU7b2 != null) {
                xbU7b2.aXYSYCVY(obj, i10, i11, aAnYcst2);
            }
            aAnYcst = aAnYcst2;
        }
        List listZDWsfFRp = zDWsfFRp(obj, i10, i11, hicDZW);
        com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jREszJ2B0a = this.eszJ2B0a.eszJ2B0a(aAnYcst, i10, i11, hicDZW);
        return (mY3jREszJ2B0a == null || listZDWsfFRp.isEmpty()) ? mY3jREszJ2B0a : new com.bumptech.glide.load.model.AAnYcst.MY3jR(mY3jREszJ2B0a.eszJ2B0a, eLbhX59K(listZDWsfFRp), mY3jREszJ2B0a.eLbhX59K);
    }

    public abstract wjevkne.RFQ3AA8 ivfTYNl(Object obj, int i10, int i11, HicDZW hicDZW);

    public abstract String osx7Pl0E(Object obj, int i10, int i11, HicDZW hicDZW);

    public List zDWsfFRp(Object obj, int i10, int i11, HicDZW hicDZW) {
        return Collections.EMPTY_LIST;
    }
}
