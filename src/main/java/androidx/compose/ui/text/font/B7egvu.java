package androidx.compose.ui.text.font;

import androidx.compose.runtime.QwG7ExJ;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface B7egvu extends QwG7ExJ {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7egvu, QwG7ExJ {
        public final GU39Hcg njNibPNp;

        public MY3jR(GU39Hcg gU39Hcg) {
            this.njNibPNp = gU39Hcg;
        }

        @Override // androidx.compose.runtime.QwG7ExJ
        public Object getValue() {
            return this.njNibPNp.getValue();
        }

        @Override // androidx.compose.ui.text.font.B7egvu
        public boolean osx7Pl0E() {
            return this.njNibPNp.yxejkub();
        }
    }

    boolean osx7Pl0E();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7egvu {
        public final Object njNibPNp;
        public final boolean vo5p9AUA;

        public AAnYcst(Object obj, boolean z10) {
            this.njNibPNp = obj;
            this.vo5p9AUA = z10;
        }

        @Override // androidx.compose.runtime.QwG7ExJ
        public Object getValue() {
            return this.njNibPNp;
        }

        @Override // androidx.compose.ui.text.font.B7egvu
        public boolean osx7Pl0E() {
            return this.vo5p9AUA;
        }

        public /* synthetic */ AAnYcst(Object obj, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i10 & 2) != 0 ? true : z10);
        }
    }
}
