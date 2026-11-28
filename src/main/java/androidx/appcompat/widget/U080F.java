package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F {
    public TextClassifier aXYSYCVY;
    public TextView eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR {
        public static TextClassifier eszJ2B0a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    public U080F(TextView textView) {
        this.eszJ2B0a = (TextView) wodoxfe.HicDZW.dUI84(textView);
    }

    public void aXYSYCVY(TextClassifier textClassifier) {
        this.aXYSYCVY = textClassifier;
    }

    public TextClassifier eszJ2B0a() {
        TextClassifier textClassifier = this.aXYSYCVY;
        return textClassifier == null ? MY3jR.eszJ2B0a(this.eszJ2B0a) : textClassifier;
    }
}
