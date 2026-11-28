package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class KpPYc30 {
    public static final AAnYcst aXYSYCVY = new AAnYcst(null);
    public static final giothpj5.MY3jR.RFQ3AA8 eLbhX59K;
    public final giothpj5.W7Cnq5 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ KpPYc30 eLbhX59K(AAnYcst aAnYcst, PNhZ1c pNhZ1c, RFQ3AA8 rfq3aa8, giothpj5.MY3jR mY3jR, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                rfq3aa8 = bwv65fs.LNd998w.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                mY3jR = giothpj5.MY3jR.AAnYcst.eLbhX59K;
            }
            return aAnYcst.eszJ2B0a(pNhZ1c, rfq3aa8, mY3jR);
        }

        public static /* synthetic */ KpPYc30 zDWsfFRp(AAnYcst aAnYcst, VaiTyLF vaiTyLF, RFQ3AA8 rfq3aa8, giothpj5.MY3jR mY3jR, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                rfq3aa8 = bwv65fs.GU39Hcg.eszJ2B0a.zDWsfFRp(vaiTyLF);
            }
            if ((i10 & 4) != 0) {
                mY3jR = bwv65fs.GU39Hcg.eszJ2B0a.eLbhX59K(vaiTyLF);
            }
            return aAnYcst.aXYSYCVY(vaiTyLF, rfq3aa8, mY3jR);
        }

        public final KpPYc30 aXYSYCVY(VaiTyLF owner, RFQ3AA8 factory, giothpj5.MY3jR extras) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new KpPYc30(owner.getViewModelStore(), factory, extras);
        }

        public final KpPYc30 eszJ2B0a(PNhZ1c store, RFQ3AA8 factory, giothpj5.MY3jR extras) {
            Intrinsics.checkNotNullParameter(store, "store");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new KpPYc30(store, factory, extras);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements RFQ3AA8 {
        public static final MY3jR Companion = new MY3jR(null);
        public static final giothpj5.MY3jR.RFQ3AA8 VIEW_MODEL_KEY = KpPYc30.eLbhX59K;
        private static LNd998w _instance;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final LNd998w eszJ2B0a() {
                if (LNd998w._instance == null) {
                    LNd998w._instance = new LNd998w();
                }
                LNd998w lNd998w = LNd998w._instance;
                Intrinsics.checkNotNull(lNd998w);
                return lNd998w;
            }

            public MY3jR() {
            }
        }

        public static final LNd998w getInstance() {
            return Companion.eszJ2B0a();
        }

        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public Q5YIo create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return bwv65fs.N1vNRFSd.eszJ2B0a.eszJ2B0a(modelClass);
        }

        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public <T extends Q5YIo> T create(Class<T> modelClass, giothpj5.MY3jR extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(modelClass);
        }

        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public <T extends Q5YIo> T create(KClass<T> modelClass, giothpj5.MY3jR extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(JvmClassMappingKt.getJavaClass((KClass) modelClass), extras);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public abstract void eszJ2B0a(Q5YIo q5YIo);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
        }

        default Q5YIo create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return bwv65fs.GU39Hcg.eszJ2B0a.osx7Pl0E();
        }

        default Q5YIo create(Class modelClass, giothpj5.MY3jR extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return create(modelClass);
        }

        default Q5YIo create(KClass modelClass, giothpj5.MY3jR extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return create(JvmClassMappingKt.getJavaClass(modelClass), extras);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements giothpj5.MY3jR.RFQ3AA8 {
    }

    static {
        giothpj5.MY3jR.C1383MY3jR c1383MY3jR = giothpj5.MY3jR.aXYSYCVY;
        eLbhX59K = new XbU7b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KpPYc30(PNhZ1c store, RFQ3AA8 factory) {
        this(store, factory, null, 4, null);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    public Q5YIo aXYSYCVY(String key, Class modelClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return this.eszJ2B0a.zDWsfFRp(JvmClassMappingKt.getKotlinClass(modelClass), key);
    }

    public final Q5YIo eLbhX59K(String key, KClass modelClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return this.eszJ2B0a.zDWsfFRp(modelClass, key);
    }

    public Q5YIo eszJ2B0a(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return zDWsfFRp(JvmClassMappingKt.getKotlinClass(modelClass));
    }

    public final Q5YIo zDWsfFRp(KClass modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return giothpj5.W7Cnq5.ivfTYNl(this.eszJ2B0a, modelClass, null, 2, null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends LNd998w {
        public static final giothpj5.MY3jR.RFQ3AA8 APPLICATION_KEY;
        public static final C0606MY3jR Companion = new C0606MY3jR(null);
        private static MY3jR _instance;
        private final Application application;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements giothpj5.MY3jR.RFQ3AA8 {
        }

        /* JADX INFO: renamed from: androidx.lifecycle.KpPYc30$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0606MY3jR {
            public /* synthetic */ C0606MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MY3jR eszJ2B0a(Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                if (MY3jR._instance == null) {
                    MY3jR._instance = new MY3jR(application);
                }
                MY3jR mY3jR = MY3jR._instance;
                Intrinsics.checkNotNull(mY3jR);
                return mY3jR;
            }

            public C0606MY3jR() {
            }
        }

        static {
            giothpj5.MY3jR.C1383MY3jR c1383MY3jR = giothpj5.MY3jR.aXYSYCVY;
            APPLICATION_KEY = new AAnYcst();
        }

        public MY3jR(Application application, int i10) {
            this.application = application;
        }

        @JvmStatic
        public static final MY3jR getInstance(Application application) {
            return Companion.eszJ2B0a(application);
        }

        @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
        public <T extends Q5YIo> T create(Class<T> modelClass, giothpj5.MY3jR extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            if (this.application != null) {
                return (T) create(modelClass);
            }
            Application application = (Application) extras.eszJ2B0a(APPLICATION_KEY);
            if (application != null) {
                return (T) eszJ2B0a(modelClass, application);
            }
            if (AndroidViewModel.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.create(modelClass);
        }

        public final Q5YIo eszJ2B0a(Class cls, Application application) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            try {
                Q5YIo q5YIo = (Q5YIo) cls.getConstructor(Application.class).newInstance(application);
                Intrinsics.checkNotNull(q5YIo);
                return q5YIo;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        public MY3jR() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MY3jR(Application application) {
            this(application, 0);
            Intrinsics.checkNotNullParameter(application, "application");
        }

        @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
        public Q5YIo create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Application application = this.application;
            if (application != null) {
                return eszJ2B0a(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    public KpPYc30(giothpj5.W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5;
    }

    public /* synthetic */ KpPYc30(PNhZ1c pNhZ1c, RFQ3AA8 rfq3aa8, giothpj5.MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(pNhZ1c, rfq3aa8, (i10 & 4) != 0 ? giothpj5.MY3jR.AAnYcst.eLbhX59K : mY3jR);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KpPYc30(PNhZ1c store, RFQ3AA8 factory, giothpj5.MY3jR defaultCreationExtras) {
        this(new giothpj5.W7Cnq5(store, factory, defaultCreationExtras));
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KpPYc30(VaiTyLF owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        PNhZ1c viewModelStore = owner.getViewModelStore();
        bwv65fs.GU39Hcg gU39Hcg = bwv65fs.GU39Hcg.eszJ2B0a;
        this(viewModelStore, gU39Hcg.zDWsfFRp(owner), gU39Hcg.eLbhX59K(owner));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KpPYc30(VaiTyLF owner, RFQ3AA8 factory) {
        this(owner.getViewModelStore(), factory, bwv65fs.GU39Hcg.eszJ2B0a.eLbhX59K(owner));
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }
}
