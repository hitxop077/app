package androidx.compose.foundation.text;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class NUIvmoc {
    public static /* synthetic */ void aXYSYCVY(androidx.compose.ui.text.LNd998w.MY3jR mY3jR, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "�";
        }
        eszJ2B0a(mY3jR, str, str2);
    }

    public static final void eszJ2B0a(androidx.compose.ui.text.LNd998w.MY3jR mY3jR, String str, String str2) {
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("alternateText can't be an empty string.");
        }
        mY3jR.yxejkub("androidx.compose.foundation.text.inlineContent", str);
        mY3jR.zPJpxWz(str2);
        mY3jR.q1ORKN();
    }
}
