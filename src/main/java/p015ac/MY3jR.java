package p015ac;

import Ac.HicDZW;
import Yb.ItemTable;
import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.appManager.utility.AppManagerHelper;
import p550s0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static AAnYcst.N1vNRFSd aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final AAnYcst.N1vNRFSd aXYSYCVY(byte[] byteArray, Context context) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (aXYSYCVY == null) {
                p550s0.MY3jR mY3jR = new p550s0.MY3jR();
                mY3jR.qLLw0g(byteArray, 0, byteArray.length);
                aXYSYCVY = AAnYcst.dUI84(mY3jR).dUI84();
            }
            return aXYSYCVY;
        } catch (Exception unused) {
            long jZDWsfFRp = Zb.MY3jR.eszJ2B0a.zDWsfFRp(context);
            if (AppManagerHelper.getImplListener().isDebug()) {
                throw new NullPointerException("APP MANAGER: Binary File Parsing Failed - Version " + jZDWsfFRp);
            }
            HicDZW.zDWsfFRp(new NullPointerException("APP MANAGER: Binary File Parsing Failed - Version " + jZDWsfFRp));
            return null;
        }
    }

    public final List eszJ2B0a(AAnYcst.N1vNRFSd buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        AAnYcst.LNd998w lNd998wRjljd6i = buffer.rjljd6i();
        AAnYcst.Lx1jI lx1jIZPJpxWz = buffer.zPJpxWz();
        int iAXYSYCVY = buffer.aXYSYCVY();
        if (iAXYSYCVY >= 0) {
            int i10 = 0;
            while (true) {
                String string = lNd998wRjljd6i.eszJ2B0a(i10).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (string.length() > 0) {
                    String string2 = lNd998wRjljd6i.eszJ2B0a(i10).toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    String strOZ7qYn = lx1jIZPJpxWz.zDWsfFRp(i10).oZ7qYn();
                    Intrinsics.checkNotNullExpressionValue(strOZ7qYn, "asString(...)");
                    listCreateListBuilder.add(new ItemTable(null, string2, strOZ7qYn, 1, null));
                }
                if (i10 == iAXYSYCVY) {
                    break;
                }
                i10++;
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }
}
