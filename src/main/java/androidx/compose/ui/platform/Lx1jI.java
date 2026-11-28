package androidx.compose.ui.platform;

import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final CharSequence aXYSYCVY(androidx.compose.ui.text.LNd998w lNd998w) {
        if (lNd998w.dUI84().isEmpty()) {
            return lNd998w.qLLw0g();
        }
        SpannableString spannableString = new SpannableString(lNd998w.qLLw0g());
        ROakya rOakya = new ROakya();
        List listDUI84 = lNd998w.dUI84();
        int size = listDUI84.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) listDUI84.get(i10);
            androidx.compose.ui.text.EY5bX eY5bX = (androidx.compose.ui.text.EY5bX) rfq3aa8.eszJ2B0a();
            int iAXYSYCVY = rfq3aa8.aXYSYCVY();
            int iELbhX59K = rfq3aa8.eLbhX59K();
            rOakya.rJCQt16();
            rOakya.ivfTYNl(eY5bX);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", rOakya.mTWLV()), iAXYSYCVY, iELbhX59K, 33);
        }
        return spannableString;
    }

    public static final androidx.compose.ui.text.LNd998w eszJ2B0a(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new androidx.compose.ui.text.LNd998w(charSequence.toString(), null, null, 6, null);
        }
        Spanned spanned = (Spanned) charSequence;
        int i10 = 0;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, charSequence.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int lastIndex = ArraysKt.getLastIndex(annotationArr);
        if (lastIndex >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i10];
                if (Intrinsics.areEqual(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    arrayList.add(new androidx.compose.ui.text.LNd998w.RFQ3AA8(new IJQvNt(annotation.getValue()).qLLw0g(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return new androidx.compose.ui.text.LNd998w(charSequence.toString(), arrayList, null, 4, null);
    }
}
