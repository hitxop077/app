package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F implements GMtmhHQ {
    public final Function1 aXYSYCVY;
    public final Function0 eLbhX59K;
    public final IMpOqqn eszJ2B0a;
    public static final AAnYcst zDWsfFRp = new AAnYcst(null);
    public static final Set ivfTYNl = new LinkedHashSet();
    public static final Object osx7Pl0E = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object aXYSYCVY() {
            return U080F.osx7Pl0E;
        }

        public final Set eszJ2B0a() {
            return U080F.ivfTYNl;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final AXWzg4r invoke(File it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return Jg4Z0Io9.eszJ2B0a(it2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ File $file;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(File file) {
            super(0);
            this.$file = file;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m292invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m292invoke() {
            AAnYcst aAnYcst = U080F.zDWsfFRp;
            Object objAXYSYCVY = aAnYcst.aXYSYCVY();
            File file = this.$file;
            synchronized (objAXYSYCVY) {
                aAnYcst.eszJ2B0a().remove(file.getAbsolutePath());
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public U080F(IMpOqqn serializer, Function1 coordinatorProducer, Function0 produceFile) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinatorProducer, "coordinatorProducer");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        this.eszJ2B0a = serializer;
        this.aXYSYCVY = coordinatorProducer;
        this.eLbhX59K = produceFile;
    }

    @Override // androidx.datastore.core.GMtmhHQ
    public ZKBAd eszJ2B0a() throws IOException {
        File file = ((File) this.eLbhX59K.invoke()).getCanonicalFile();
        synchronized (osx7Pl0E) {
            String path = file.getAbsolutePath();
            Set set = ivfTYNl;
            if (set.contains(path)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            Intrinsics.checkNotNullExpressionValue(path, "path");
            set.add(path);
        }
        Intrinsics.checkNotNullExpressionValue(file, "file");
        return new VI3TfJlk(file, this.eszJ2B0a, (AXWzg4r) this.aXYSYCVY.invoke(file), new RFQ3AA8(file));
    }

    public /* synthetic */ U080F(IMpOqqn iMpOqqn, Function1 function1, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(iMpOqqn, (i10 & 2) != 0 ? MY3jR.INSTANCE : function1, function0);
    }
}
