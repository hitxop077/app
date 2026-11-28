package izbzua8;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends RecyclerView.GMtmhHQ {
    public AAnYcst(FrameLayout frameLayout) {
        super(frameLayout);
    }

    public static AAnYcst n84TFkA9(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(B7egvu.qLLw0g());
        frameLayout.setSaveEnabled(false);
        return new AAnYcst(frameLayout);
    }

    public FrameLayout bsO5Vo() {
        return (FrameLayout) this.itemView;
    }
}
