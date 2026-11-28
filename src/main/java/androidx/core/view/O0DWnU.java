package androidx.core.view;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class O0DWnU {
    public final LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements LNd998w {
        public final ScrollFeedbackProvider eszJ2B0a;

        public AAnYcst(View view) {
            this.eszJ2B0a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // androidx.core.view.O0DWnU.LNd998w
        public void aXYSYCVY(int i10, int i11, int i12, int i13) {
            this.eszJ2B0a.onScrollProgress(i10, i11, i12, i13);
        }

        @Override // androidx.core.view.O0DWnU.LNd998w
        public void eszJ2B0a(int i10, int i11, int i12, boolean z10) {
            this.eszJ2B0a.onScrollLimit(i10, i11, i12, z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void aXYSYCVY(int i10, int i11, int i12, int i13);

        void eszJ2B0a(int i10, int i11, int i12, boolean z10);
    }

    public O0DWnU(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.eszJ2B0a = new AAnYcst(view);
        } else {
            this.eszJ2B0a = new RFQ3AA8();
        }
    }

    public static O0DWnU eszJ2B0a(View view) {
        return new O0DWnU(view);
    }

    public void aXYSYCVY(int i10, int i11, int i12, boolean z10) {
        this.eszJ2B0a.eszJ2B0a(i10, i11, i12, z10);
    }

    public void eLbhX59K(int i10, int i11, int i12, int i13) {
        this.eszJ2B0a.aXYSYCVY(i10, i11, i12, i13);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements LNd998w {
        public RFQ3AA8() {
        }

        @Override // androidx.core.view.O0DWnU.LNd998w
        public void aXYSYCVY(int i10, int i11, int i12, int i13) {
        }

        @Override // androidx.core.view.O0DWnU.LNd998w
        public void eszJ2B0a(int i10, int i11, int i12, boolean z10) {
        }
    }
}
