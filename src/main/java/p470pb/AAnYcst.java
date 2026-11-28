package p470pb;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.AXWzg4r;
import kotlinx.datetime.internal.format.JQAVH;
import kotlinx.datetime.internal.format.LNd998w;
import kotlinx.datetime.internal.format.RFQ3AA8;
import kotlinx.datetime.internal.format.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface AAnYcst extends U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void aXYSYCVY(AAnYcst aAnYcst, String onZero, Function1 format) {
            Intrinsics.checkNotNullParameter(onZero, "onZero");
            Intrinsics.checkNotNullParameter(format, "format");
            LNd998w lNd998wOZ7qYn = aAnYcst.oZ7qYn();
            AAnYcst aAnYcstYxejkub = aAnYcst.yxejkub();
            format.invoke(aAnYcstYxejkub);
            Unit unit = Unit.INSTANCE;
            lNd998wOZ7qYn.eszJ2B0a(new AXWzg4r(onZero, aAnYcstYxejkub.oZ7qYn().aXYSYCVY()));
        }

        public static XbU7b eLbhX59K(AAnYcst aAnYcst) {
            return new XbU7b(aAnYcst.oZ7qYn().aXYSYCVY().eLbhX59K());
        }

        public static void eszJ2B0a(AAnYcst aAnYcst, Function1[] otherFormats, Function1 mainFormat) {
            Intrinsics.checkNotNullParameter(otherFormats, "otherFormats");
            Intrinsics.checkNotNullParameter(mainFormat, "mainFormat");
            ArrayList arrayList = new ArrayList(otherFormats.length);
            for (Function1 function1 : otherFormats) {
                AAnYcst aAnYcstYxejkub = aAnYcst.yxejkub();
                function1.invoke(aAnYcstYxejkub);
                arrayList.add(aAnYcstYxejkub.oZ7qYn().aXYSYCVY());
            }
            AAnYcst aAnYcstYxejkub2 = aAnYcst.yxejkub();
            mainFormat.invoke(aAnYcstYxejkub2);
            aAnYcst.oZ7qYn().eszJ2B0a(new RFQ3AA8(aAnYcstYxejkub2.oZ7qYn().aXYSYCVY(), arrayList));
        }

        public static void zDWsfFRp(AAnYcst aAnYcst, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            aAnYcst.oZ7qYn().eszJ2B0a(new JQAVH(value));
        }
    }

    LNd998w oZ7qYn();

    void qLLw0g(Function1[] function1Arr, Function1 function1);

    void rjljd6i(String str, Function1 function1);

    AAnYcst yxejkub();
}
