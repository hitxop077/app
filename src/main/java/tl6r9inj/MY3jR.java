package tl6r9inj;

import hd07qwtb.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final MY3jR ivfTYNl = new C2268MY3jR().aXYSYCVY();
    public final List aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final XbU7b eszJ2B0a;
    public final String zDWsfFRp;

    /* JADX INFO: renamed from: tl6r9inj.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2268MY3jR {
        public XbU7b eszJ2B0a = null;
        public List aXYSYCVY = new ArrayList();
        public AAnYcst eLbhX59K = null;
        public String zDWsfFRp = "";

        public MY3jR aXYSYCVY() {
            return new MY3jR(this.eszJ2B0a, Collections.unmodifiableList(this.aXYSYCVY), this.eLbhX59K, this.zDWsfFRp);
        }

        public C2268MY3jR eLbhX59K(String str) {
            this.zDWsfFRp = str;
            return this;
        }

        public C2268MY3jR eszJ2B0a(LNd998w lNd998w) {
            this.aXYSYCVY.add(lNd998w);
            return this;
        }

        public C2268MY3jR ivfTYNl(XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
            return this;
        }

        public C2268MY3jR zDWsfFRp(AAnYcst aAnYcst) {
            this.eLbhX59K = aAnYcst;
            return this;
        }
    }

    public MY3jR(XbU7b xbU7b, List list, AAnYcst aAnYcst, String str) {
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = list;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = str;
    }

    public static C2268MY3jR ivfTYNl() {
        return new C2268MY3jR();
    }

    public AAnYcst aXYSYCVY() {
        return this.eLbhX59K;
    }

    public List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public byte[] osx7Pl0E() {
        return VVpVRy.eszJ2B0a(this);
    }

    public XbU7b zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
