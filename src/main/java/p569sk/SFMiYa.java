package p569sk;

import android.view.View;
import android.widget.CheckBox;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import p394mp.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class SFMiYa extends RecyclerView.GMtmhHQ {
    public final Gyx10a njNibPNp;
    public final Lx1jI vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMiYa(Gyx10a binding, Lx1jI listener) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = binding;
        this.vo5p9AUA = listener;
    }

    public static final void c1pvtY(SFMiYa sFMiYa, View view) {
        sFMiYa.vo5p9AUA.zDWsfFRp(sFMiYa.njNibPNp.vo5p9AUA.isChecked());
    }

    public static final void eImdmIyv(SFMiYa sFMiYa, View view) {
        CheckBox checkBox = sFMiYa.njNibPNp.vo5p9AUA;
        checkBox.setChecked(!checkBox.isChecked());
        sFMiYa.vo5p9AUA.zDWsfFRp(sFMiYa.njNibPNp.vo5p9AUA.isChecked());
    }

    public final void sMxPLer(boolean z10) {
        this.njNibPNp.vo5p9AUA.setChecked(z10);
        this.njNibPNp.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: sk.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFMiYa.c1pvtY(this.njNibPNp, view);
            }
        });
        this.njNibPNp.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: sk.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFMiYa.eImdmIyv(this.njNibPNp, view);
            }
        });
    }
}
