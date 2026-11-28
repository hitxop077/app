package C2;

import com.paytm.android.chat.data.models.messages.ComposeList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final ComposeList aXYSYCVY;
    public final androidx.compose.ui.text.LNd998w eszJ2B0a;

    public RFQ3AA8(androidx.compose.ui.text.LNd998w annotatedMessage, ComposeList listOfAnnotatedStringRanges) {
        Intrinsics.checkNotNullParameter(annotatedMessage, "annotatedMessage");
        Intrinsics.checkNotNullParameter(listOfAnnotatedStringRanges, "listOfAnnotatedStringRanges");
        this.eszJ2B0a = annotatedMessage;
        this.aXYSYCVY = listOfAnnotatedStringRanges;
    }

    public final ComposeList aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
    }

    public final androidx.compose.ui.text.LNd998w eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        androidx.compose.ui.text.LNd998w lNd998w = this.eszJ2B0a;
        return "UIAnnotatedMessage(annotatedMessage=" + ((Object) lNd998w) + ", listOfAnnotatedStringRanges=" + this.aXYSYCVY + ")";
    }
}
