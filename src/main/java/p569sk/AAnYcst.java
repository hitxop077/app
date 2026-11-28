package p569sk;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import p394mp.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends RecyclerView.GMtmhHQ {
    public final SFMiYa njNibPNp;
    public final Lx1jI vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(SFMiYa binding, Lx1jI listener) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = binding;
        this.vo5p9AUA = listener;
    }

    public static final void bsO5Vo(AAnYcst aAnYcst, View view) {
        aAnYcst.vo5p9AUA.aXYSYCVY();
    }

    public final void bind() {
        this.njNibPNp.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: sk.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.bsO5Vo(this.njNibPNp, view);
            }
        });
    }
}
