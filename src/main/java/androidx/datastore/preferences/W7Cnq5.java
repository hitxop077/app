package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.FsJiNjAN;
import androidx.datastore.preferences.protobuf.H8UuVVi;
import androidx.datastore.preferences.protobuf.RkdvoZ;
import androidx.datastore.preferences.protobuf.ZnYtB8l;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends H8UuVVi implements FsJiNjAN {
    private static final W7Cnq5 DEFAULT_INSTANCE;
    private static volatile ZnYtB8l PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private RkdvoZ.AAnYcst strings_ = H8UuVVi.oyaOvpOs();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ MY3jR(N1vNRFSd n1vNRFSd) {
            this();
        }

        public MY3jR oyaOvpOs(Iterable iterable) {
            uYRSwDm();
            ((W7Cnq5) this.vo5p9AUA).sVizei(iterable);
            return this;
        }

        public MY3jR() {
            super(W7Cnq5.DEFAULT_INSTANCE);
        }
    }

    static {
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        DEFAULT_INSTANCE = w7Cnq5;
        H8UuVVi.myMyVU(W7Cnq5.class, w7Cnq5);
    }

    public static W7Cnq5 rrOpSI() {
        return DEFAULT_INSTANCE;
    }

    public static MY3jR yiLiUsMh() {
        return (MY3jR) DEFAULT_INSTANCE.mTWLV();
    }

    public List hOK23P5() {
        return this.strings_;
    }

    public final void m7KrVcu() {
        RkdvoZ.AAnYcst aAnYcst = this.strings_;
        if (aAnYcst.rJCQt16()) {
            return;
        }
        this.strings_ = H8UuVVi.fk0tr(aAnYcst);
    }

    @Override // androidx.datastore.preferences.protobuf.H8UuVVi
    public final Object rtsRj(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        ZnYtB8l aAnYcst;
        N1vNRFSd n1vNRFSd = null;
        switch (N1vNRFSd.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new W7Cnq5();
            case 2:
                return new MY3jR(n1vNRFSd);
            case 3:
                return H8UuVVi.egsKh(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ZnYtB8l znYtB8l = PARSER;
                if (znYtB8l != null) {
                    return znYtB8l;
                }
                synchronized (W7Cnq5.class) {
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

    public final void sVizei(Iterable iterable) {
        m7KrVcu();
        androidx.datastore.preferences.protobuf.MY3jR.ivfTYNl(iterable, this.strings_);
    }
}
