package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.core.ROakya;
import androidx.compose.animation.tooling.ComposeAnimation;
import androidx.compose.animation.tooling.ComposeAnimationType;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements ComposeAnimation, JQAVH {
    public static boolean dUI84;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public final Set aXYSYCVY;
    public final String eLbhX59K;
    public final ROakya eszJ2B0a;
    public final ComposeAnimationType zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst aXYSYCVY(ROakya rOakya) {
            Object objOZ7qYn;
            Set of2;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!eszJ2B0a() || (objOZ7qYn = rOakya.oZ7qYn()) == null) {
                return null;
            }
            Object[] enumConstants = objOZ7qYn.getClass().getEnumConstants();
            if (enumConstants == null || (of2 = ArraysKt.toSet(enumConstants)) == null) {
                of2 = SetsKt.setOf(objOZ7qYn);
            }
            String strZPJpxWz = rOakya.zPJpxWz();
            if (strZPJpxWz == null) {
                strZPJpxWz = Reflection.getOrCreateKotlinClass(objOZ7qYn.getClass()).getSimpleName();
            }
            return new AAnYcst(rOakya, of2, strZPJpxWz, defaultConstructorMarker);
        }

        public final boolean eszJ2B0a() {
            return AAnYcst.dUI84;
        }

        public MY3jR() {
        }
    }

    static {
        boolean z10 = false;
        for (ComposeAnimationType composeAnimationType : ComposeAnimationType.values()) {
            if (Intrinsics.areEqual(composeAnimationType.name(), "ANIMATED_CONTENT")) {
                z10 = true;
                break;
            }
        }
        dUI84 = z10;
    }

    public /* synthetic */ AAnYcst(ROakya rOakya, Set set, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(rOakya, set, str);
    }

    @Override // androidx.compose.ui.tooling.animation.JQAVH
    public ROakya eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public AAnYcst(ROakya rOakya, Set set, String str) {
        this.eszJ2B0a = rOakya;
        this.aXYSYCVY = set;
        this.eLbhX59K = str;
        this.zDWsfFRp = ComposeAnimationType.ANIMATED_CONTENT;
    }
}
