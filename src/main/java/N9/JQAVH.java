package N9;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import com.travel.train.viewmodel.CJRTrainIrctcPageViewModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH implements KpPYc30.RFQ3AA8 {
    public MY3jR aXYSYCVY;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        IRCTC_PAGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public H9.MY3jR aXYSYCVY;
        public AAnYcst eszJ2B0a;

        public MY3jR(AAnYcst type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.eszJ2B0a = type;
        }

        public final AAnYcst aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final MY3jR eLbhX59K(H9.MY3jR repository) {
            Intrinsics.checkNotNullParameter(repository, "repository");
            this.aXYSYCVY = repository;
            return this;
        }

        public final H9.MY3jR eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.IRCTC_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    public JQAVH(MY3jR builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.aXYSYCVY = builder;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (RFQ3AA8.eszJ2B0a[this.aXYSYCVY.aXYSYCVY().ordinal()] != 1) {
            throw new RuntimeException("Cannot create an instance of " + modelClass);
        }
        if (!modelClass.isAssignableFrom(CJRTrainIrctcPageViewModel.class)) {
            throw new IllegalArgumentException("ViewModel Not Found");
        }
        H9.MY3jR mY3jREszJ2B0a = this.aXYSYCVY.eszJ2B0a();
        CJRTrainIrctcPageViewModel cJRTrainIrctcPageViewModel = mY3jREszJ2B0a != null ? new CJRTrainIrctcPageViewModel(mY3jREszJ2B0a) : null;
        Intrinsics.checkNotNull(cJRTrainIrctcPageViewModel, "null cannot be cast to non-null type T of com.travel.train.viewmodel.CJRTrainViewModelFactory.create");
        return cJRTrainIrctcPageViewModel;
    }
}
