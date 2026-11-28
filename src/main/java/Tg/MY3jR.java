package Tg;

import Qg.CategoryBudgetItem;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public final double aXYSYCVY;
    public final List eLbhX59K;
    public final boolean eszJ2B0a;
    public static final C0192MY3jR zDWsfFRp = new C0192MY3jR(null);
    public static final int ivfTYNl = 8;
    public static final MY3jR osx7Pl0E = new MY3jR(false, 0.0d, CollectionsKt.emptyList());

    /* JADX INFO: renamed from: Tg.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0192MY3jR {
        public /* synthetic */ C0192MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a() {
            return MY3jR.osx7Pl0E;
        }

        public C0192MY3jR() {
        }
    }

    public MY3jR(boolean z10, double d10, List categoryBudgets) {
        Intrinsics.checkNotNullParameter(categoryBudgets, "categoryBudgets");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = d10;
        this.eLbhX59K = categoryBudgets;
    }

    public final Double aXYSYCVY(String tagName) {
        Object next;
        Double amount;
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Iterator it2 = this.eLbhX59K.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!dUI84(((CategoryBudgetItem) next).getTag(), tagName));
        CategoryBudgetItem categoryBudgetItem = (CategoryBudgetItem) next;
        if (categoryBudgetItem == null || (amount = categoryBudgetItem.getAmount()) == null || amount.doubleValue() <= 0.0d) {
            return null;
        }
        return amount;
    }

    public final boolean dUI84(String str, String str2) {
        return oZ7qYn(str).length() > 0 && Intrinsics.areEqual(oZ7qYn(str), oZ7qYn(str2));
    }

    public final List eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Double.compare(this.aXYSYCVY, mY3jR.aXYSYCVY) == 0 && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.eszJ2B0a) * 31) + Double.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
    }

    public final boolean ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E() {
        return this.aXYSYCVY > 0.0d;
    }

    public String toString() {
        return "BudgetSnapshot(resolved=" + this.eszJ2B0a + ", overallAmount=" + this.aXYSYCVY + ", categoryBudgets=" + this.eLbhX59K + ")";
    }

    public final double zDWsfFRp() {
        return this.aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    public static final String oZ7qYn(String str) throws IOException {
        String lowerCase;
        if (str != null) {
            StringBuilder sb2 = new StringBuilder();
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            String string = sb2.toString();
            if (string != null) {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
        } else {
            lowerCase = null;
        }
        return lowerCase == null ? unxpZGuGQEiNMG.suUIbVIWS : lowerCase;
    }
}
