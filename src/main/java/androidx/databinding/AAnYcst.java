package androidx.databinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst extends androidx.databinding.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends HicDZW.MY3jR {
        public MY3jR() {
        }

        @Override // androidx.databinding.HicDZW.MY3jR
        public void onPropertyChanged(HicDZW hicDZW, int i10) {
            AAnYcst.this.notifyChange();
        }
    }

    public AAnYcst() {
    }

    public AAnYcst(HicDZW... hicDZWArr) {
        if (hicDZWArr == null || hicDZWArr.length == 0) {
            return;
        }
        MY3jR mY3jR = new MY3jR();
        for (HicDZW hicDZW : hicDZWArr) {
            hicDZW.addOnPropertyChangedCallback(mY3jR);
        }
    }
}
