package b23ek3;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public abstract boolean aXYSYCVY();

        public abstract void eLbhX59K(boolean z10);

        public abstract InputFilter[] eszJ2B0a(InputFilter[] inputFilterArr);

        public abstract TransformationMethod ivfTYNl(TransformationMethod transformationMethod);

        public abstract void zDWsfFRp(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AAnYcst {
        public final LNd998w aXYSYCVY;
        public boolean eLbhX59K = true;
        public final TextView eszJ2B0a;

        public MY3jR(TextView textView) {
            this.eszJ2B0a = textView;
            this.aXYSYCVY = new LNd998w(textView);
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final SparseArray dUI84(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof LNd998w) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public void eLbhX59K(boolean z10) {
            if (z10) {
                q1ORKN();
            }
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public InputFilter[] eszJ2B0a(InputFilter[] inputFilterArr) {
            return !this.eLbhX59K ? oZ7qYn(inputFilterArr) : osx7Pl0E(inputFilterArr);
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public TransformationMethod ivfTYNl(TransformationMethod transformationMethod) {
            return this.eLbhX59K ? uTIfLNK0(transformationMethod) : zPJpxWz(transformationMethod);
        }

        public final InputFilter[] oZ7qYn(InputFilter[] inputFilterArr) {
            SparseArray sparseArrayDUI84 = dUI84(inputFilterArr);
            if (sparseArrayDUI84.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayDUI84.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArrayDUI84.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        public final InputFilter[] osx7Pl0E(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.aXYSYCVY) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.aXYSYCVY;
            return inputFilterArr2;
        }

        public void q1ORKN() {
            this.eszJ2B0a.setTransformationMethod(ivfTYNl(this.eszJ2B0a.getTransformationMethod()));
        }

        public final void qLLw0g() {
            this.eszJ2B0a.setFilters(eszJ2B0a(this.eszJ2B0a.getFilters()));
        }

        public void rjljd6i(boolean z10) {
            this.eLbhX59K = z10;
        }

        public final TransformationMethod uTIfLNK0(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof GU39Hcg) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new GU39Hcg(transformationMethod);
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public void zDWsfFRp(boolean z10) {
            this.eLbhX59K = z10;
            q1ORKN();
            qLLw0g();
        }

        public final TransformationMethod zPJpxWz(TransformationMethod transformationMethod) {
            return transformationMethod instanceof GU39Hcg ? ((GU39Hcg) transformationMethod).eszJ2B0a() : transformationMethod;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends AAnYcst {
        public final MY3jR eszJ2B0a;

        public RFQ3AA8(TextView textView) {
            this.eszJ2B0a = new MY3jR(textView);
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public boolean aXYSYCVY() {
            return this.eszJ2B0a.aXYSYCVY();
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public void eLbhX59K(boolean z10) {
            if (osx7Pl0E()) {
                return;
            }
            this.eszJ2B0a.eLbhX59K(z10);
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public InputFilter[] eszJ2B0a(InputFilter[] inputFilterArr) {
            return osx7Pl0E() ? inputFilterArr : this.eszJ2B0a.eszJ2B0a(inputFilterArr);
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public TransformationMethod ivfTYNl(TransformationMethod transformationMethod) {
            return osx7Pl0E() ? transformationMethod : this.eszJ2B0a.ivfTYNl(transformationMethod);
        }

        public final boolean osx7Pl0E() {
            return !androidx.emoji2.text.RFQ3AA8.qLLw0g();
        }

        @Override // b23ek3.XbU7b.AAnYcst
        public void zDWsfFRp(boolean z10) {
            if (osx7Pl0E()) {
                this.eszJ2B0a.rjljd6i(z10);
            } else {
                this.eszJ2B0a.zDWsfFRp(z10);
            }
        }
    }

    public XbU7b(TextView textView, boolean z10) {
        HicDZW.oZ7qYn(textView, "textView cannot be null");
        if (z10) {
            this.eszJ2B0a = new MY3jR(textView);
        } else {
            this.eszJ2B0a = new RFQ3AA8(textView);
        }
    }

    public boolean aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public void eLbhX59K(boolean z10) {
        this.eszJ2B0a.eLbhX59K(z10);
    }

    public InputFilter[] eszJ2B0a(InputFilter[] inputFilterArr) {
        return this.eszJ2B0a.eszJ2B0a(inputFilterArr);
    }

    public TransformationMethod ivfTYNl(TransformationMethod transformationMethod) {
        return this.eszJ2B0a.ivfTYNl(transformationMethod);
    }

    public void zDWsfFRp(boolean z10) {
        this.eszJ2B0a.zDWsfFRp(z10);
    }
}
