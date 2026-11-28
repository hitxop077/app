package com.bumptech.glide.load.model;

import com.bumptech.glide.GU39Hcg;
import d14g6x.Gyx10a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import wjvz9nzo.Lx1jI;
import wodoxfe.XbU7b;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements AAnYcst {
    public final XbU7b aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements com.bumptech.glide.load.data.LNd998w, com.bumptech.glide.load.data.LNd998w.MY3jR {
        public List fdmP9GD;
        public int gmzPK;
        public final List njNibPNp;
        public final XbU7b vo5p9AUA;
        public boolean vskcqLTQ;
        public com.bumptech.glide.load.data.LNd998w.MY3jR xINpNt2d;
        public GU39Hcg zYD7SXW6;

        public MY3jR(List list, XbU7b xbU7b) {
            this.vo5p9AUA = xbU7b;
            Lx1jI.eLbhX59K(list);
            this.njNibPNp = list;
            this.gmzPK = 0;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public wtq3v5k.MY3jR aXYSYCVY() {
            return ((com.bumptech.glide.load.data.LNd998w) this.njNibPNp.get(0)).aXYSYCVY();
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cancel() {
            this.vskcqLTQ = true;
            Iterator it2 = this.njNibPNp.iterator();
            while (it2.hasNext()) {
                ((com.bumptech.glide.load.data.LNd998w) it2.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cleanup() {
            List list = this.fdmP9GD;
            if (list != null) {
                this.vo5p9AUA.eszJ2B0a(list);
            }
            this.fdmP9GD = null;
            Iterator it2 = this.njNibPNp.iterator();
            while (it2.hasNext()) {
                ((com.bumptech.glide.load.data.LNd998w) it2.next()).cleanup();
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void eLbhX59K(GU39Hcg gU39Hcg, com.bumptech.glide.load.data.LNd998w.MY3jR mY3jR) {
            this.zYD7SXW6 = gU39Hcg;
            this.xINpNt2d = mY3jR;
            this.fdmP9GD = (List) this.vo5p9AUA.acquire();
            ((com.bumptech.glide.load.data.LNd998w) this.njNibPNp.get(this.gmzPK)).eLbhX59K(gU39Hcg, this);
            if (this.vskcqLTQ) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public Class eszJ2B0a() {
            return ((com.bumptech.glide.load.data.LNd998w) this.njNibPNp.get(0)).eszJ2B0a();
        }

        @Override // com.bumptech.glide.load.data.LNd998w.MY3jR
        public void ivfTYNl(Exception exc) {
            ((List) Lx1jI.zDWsfFRp(this.fdmP9GD)).add(exc);
            osx7Pl0E();
        }

        public final void osx7Pl0E() {
            if (this.vskcqLTQ) {
                return;
            }
            if (this.gmzPK < this.njNibPNp.size() - 1) {
                this.gmzPK++;
                eLbhX59K(this.zYD7SXW6, this.xINpNt2d);
            } else {
                Lx1jI.zDWsfFRp(this.fdmP9GD);
                this.xINpNt2d.ivfTYNl(new Gyx10a("Fetch failed", new ArrayList(this.fdmP9GD)));
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w.MY3jR
        public void zDWsfFRp(Object obj) {
            if (obj != null) {
                this.xINpNt2d.zDWsfFRp(obj);
            } else {
                osx7Pl0E();
            }
        }
    }

    public RFQ3AA8(List list, XbU7b xbU7b) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = xbU7b;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    public boolean aXYSYCVY(Object obj) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            if (((AAnYcst) it2.next()).aXYSYCVY(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    public AAnYcst.MY3jR eszJ2B0a(Object obj, int i10, int i11, HicDZW hicDZW) {
        AAnYcst.MY3jR mY3jREszJ2B0a;
        int size = this.eszJ2B0a.size();
        ArrayList arrayList = new ArrayList(size);
        wtq3v5k.XbU7b xbU7b = null;
        for (int i12 = 0; i12 < size; i12++) {
            AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.get(i12);
            if (aAnYcst.aXYSYCVY(obj) && (mY3jREszJ2B0a = aAnYcst.eszJ2B0a(obj, i10, i11, hicDZW)) != null) {
                xbU7b = mY3jREszJ2B0a.eszJ2B0a;
                arrayList.add(mY3jREszJ2B0a.eLbhX59K);
            }
        }
        if (arrayList.isEmpty() || xbU7b == null) {
            return null;
        }
        return new AAnYcst.MY3jR(xbU7b, new MY3jR(arrayList, this.aXYSYCVY));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.eszJ2B0a.toArray()) + '}';
    }
}
