package p307k0;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends H8UuVVi implements FsJiNjAN {
    private static final MY3jR DEFAULT_INSTANCE;
    public static final int PACKAGE_NAME_FIELD_NUMBER = 1;
    private static volatile DrXCNOo9 PARSER = null;
    public static final int SDK_VERSION_FIELD_NUMBER = 2;
    public static final int VERSION_NAME_FIELD_NUMBER = 3;
    private int bitField0_;
    private String packageName_ = "";
    private String sdkVersion_ = "";
    private String versionName_ = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ AAnYcst(C1486MY3jR c1486MY3jR) {
            this();
        }

        public AAnYcst eTQUrp(String str) {
            n84TFkA9();
            ((MY3jR) this.vo5p9AUA).oFBLnx7(str);
            return this;
        }

        public AAnYcst mK94T(String str) {
            n84TFkA9();
            ((MY3jR) this.vo5p9AUA).zlPyDfl(str);
            return this;
        }

        public AAnYcst nyeBEo(String str) {
            n84TFkA9();
            ((MY3jR) this.vo5p9AUA).gbFHS2(str);
            return this;
        }

        public AAnYcst() {
            super(MY3jR.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class C1486MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[H8UuVVi.LNd998w.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[H8UuVVi.LNd998w.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        MY3jR mY3jR = new MY3jR();
        DEFAULT_INSTANCE = mY3jR;
        H8UuVVi.gOqrBax(MY3jR.class, mY3jR);
    }

    public static AAnYcst baBvqf() {
        return (AAnYcst) DEFAULT_INSTANCE.sMxPLer();
    }

    public static MY3jR htsFy() {
        return DEFAULT_INSTANCE;
    }

    public boolean dhljW() {
        return (this.bitField0_ & 1) != 0;
    }

    public final void gbFHS2(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.versionName_ = str;
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        C1486MY3jR c1486MY3jR = null;
        switch (C1486MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new MY3jR();
            case 2:
                return new AAnYcst(c1486MY3jR);
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"bitField0_", "packageName_", "sdkVersion_", "versionName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                DrXCNOo9 drXCNOo9 = PARSER;
                if (drXCNOo9 != null) {
                    return drXCNOo9;
                }
                synchronized (MY3jR.class) {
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

    public final void oFBLnx7(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.sdkVersion_ = str;
    }

    public boolean pXVfQS() {
        return (this.bitField0_ & 2) != 0;
    }

    public final void zlPyDfl(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.packageName_ = str;
    }
}
