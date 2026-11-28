package G8;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HUx1xD extends izbzua8.MY3jR {
    public PI2oT3rO i2VlO;
    public PI2oT3rO zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HUx1xD(FragmentActivity fa2) {
        super(fa2);
        Intrinsics.checkNotNullParameter(fa2, "fa");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return 2;
    }

    @Override // izbzua8.MY3jR
    public Fragment qLLw0g(int i10) {
        if (i10 == 0) {
            if (this.i2VlO == null) {
                this.i2VlO = new PI2oT3rO();
            }
            PI2oT3rO pI2oT3rO = this.i2VlO;
            Intrinsics.checkNotNull(pI2oT3rO);
            return pI2oT3rO;
        }
        if (i10 != 1) {
            return new PI2oT3rO();
        }
        if (this.zigsCJW == null) {
            this.zigsCJW = new PI2oT3rO();
        }
        PI2oT3rO pI2oT3rO2 = this.zigsCJW;
        Intrinsics.checkNotNull(pI2oT3rO2);
        return pI2oT3rO2;
    }
}
