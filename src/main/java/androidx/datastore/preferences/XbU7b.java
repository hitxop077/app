package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.Ctz0A;
import androidx.datastore.preferences.protobuf.FsJiNjAN;
import androidx.datastore.preferences.protobuf.H8UuVVi;
import androidx.datastore.preferences.protobuf.QChIE25g;
import androidx.datastore.preferences.protobuf.UjGBKKw;
import androidx.datastore.preferences.protobuf.ZnYtB8l;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends H8UuVVi implements FsJiNjAN {
    private static final XbU7b DEFAULT_INSTANCE;
    private static volatile ZnYtB8l PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private QChIE25g preferences_ = QChIE25g.emptyMapField();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final UjGBKKw eszJ2B0a = UjGBKKw.zDWsfFRp(Ctz0A.AAnYcst.STRING, "", Ctz0A.AAnYcst.MESSAGE, GU39Hcg.wZvYQ());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ MY3jR(N1vNRFSd n1vNRFSd) {
            this();
        }

        public MY3jR oyaOvpOs(String str, GU39Hcg gU39Hcg) {
            str.getClass();
            gU39Hcg.getClass();
            uYRSwDm();
            ((XbU7b) this.vo5p9AUA).sVizei().put(str, gU39Hcg);
            return this;
        }

        public MY3jR() {
            super(XbU7b.DEFAULT_INSTANCE);
        }
    }

    static {
        XbU7b xbU7b = new XbU7b();
        DEFAULT_INSTANCE = xbU7b;
        H8UuVVi.myMyVU(XbU7b.class, xbU7b);
    }

    public static XbU7b gOqrBax(InputStream inputStream) {
        return (XbU7b) H8UuVVi.d3penA(DEFAULT_INSTANCE, inputStream);
    }

    public static MY3jR yiLiUsMh() {
        return (MY3jR) DEFAULT_INSTANCE.mTWLV();
    }

    public final QChIE25g hOK23P5() {
        return this.preferences_;
    }

    public Map m7KrVcu() {
        return Collections.unmodifiableMap(hOK23P5());
    }

    public final QChIE25g rrOpSI() {
        if (!this.preferences_.isMutable()) {
            this.preferences_ = this.preferences_.mutableCopy();
        }
        return this.preferences_;
    }

    @Override // androidx.datastore.preferences.protobuf.H8UuVVi
    public final Object rtsRj(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        ZnYtB8l aAnYcst;
        N1vNRFSd n1vNRFSd = null;
        switch (N1vNRFSd.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new XbU7b();
            case 2:
                return new MY3jR(n1vNRFSd);
            case 3:
                return H8UuVVi.egsKh(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AAnYcst.eszJ2B0a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ZnYtB8l znYtB8l = PARSER;
                if (znYtB8l != null) {
                    return znYtB8l;
                }
                synchronized (XbU7b.class) {
                    try {
                        aAnYcst = PARSER;
                        if (aAnYcst == null) {
                            aAnYcst = new H8UuVVi.AAnYcst(DEFAULT_INSTANCE);
                            PARSER = aAnYcst;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return aAnYcst;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map sVizei() {
        return rrOpSI();
    }
}
