package p470pb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.XbU7b;
import kotlinx.datetime.internal.format.parser.Bv3FS;
import kotlinx.datetime.internal.format.parser.JQAVH;
import kotlinx.datetime.internal.format.parser.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements SFMiYa {
    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract XbU7b aXYSYCVY();

    public abstract RFQ3AA8 eLbhX59K();

    @Override // p470pb.SFMiYa
    public Object eszJ2B0a(CharSequence input) {
        CharSequence charSequence;
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            charSequence = input;
            try {
                try {
                    return zDWsfFRp(Bv3FS.eLbhX59K(Bv3FS.eszJ2B0a(aXYSYCVY().aXYSYCVY()), charSequence, eLbhX59K(), 0, 4, null));
                } catch (IllegalArgumentException e10) {
                    String message = e10.getMessage();
                    if (message == null) {
                        str = "The value parsed from '" + ((Object) charSequence) + "' is invalid";
                    } else {
                        str = message + " (when parsing '" + ((Object) charSequence) + "')";
                    }
                    throw new p440ob.RFQ3AA8(str, e10);
                }
            } catch (JQAVH e11) {
                e = e11;
                throw new p440ob.RFQ3AA8("Failed to parse value from '" + ((Object) charSequence) + '\'', e);
            }
        } catch (JQAVH e12) {
            e = e12;
            charSequence = input;
        }
    }

    public abstract Object zDWsfFRp(RFQ3AA8 rfq3aa8);

    public MY3jR() {
    }
}
